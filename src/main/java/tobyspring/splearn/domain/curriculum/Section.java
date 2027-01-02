package tobyspring.splearn.domain.curriculum;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import tobyspring.splearn.domain.AbstractEntity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Entity
@Getter
@ToString(callSuper = true, exclude = {"curriculum", "lessons"})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Section extends AbstractEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    private Curriculum curriculum;

    @Column(length = 200)
    private String title;

    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL)
    @OrderColumn(name = "lesson_order")
    @Getter(AccessLevel.NONE)
    private List<Lesson> lessons = new ArrayList<>();

    Section(Curriculum curriculum, String title) {
        this.curriculum = curriculum;
        this.title = Objects.requireNonNull(title);
    }

    public List<Lesson> getLessons() {
        return Collections.unmodifiableList(lessons);
    }

    public Lesson addLesson(String title) {
        Lesson lesson = new Lesson(this, title);

        lessons.add(lesson);

        return lesson;
    }

    public void updateTitle(String title) {
        this.title = Objects.requireNonNull(title);
    }

    public void updateLessonTitle(int lessonIndex, String title) {
        this.lessons.get(lessonIndex).updateTitle(title);
    }

    public Lesson removeLesson(int lessonIndex) {
        return this.lessons.remove(lessonIndex);
    }

    public void moveAllLessonsTo(Section target, int insertIndex) {
        while(!this.lessons.isEmpty()) {
            target.addLesson(insertIndex++, this.lessons.getFirst());
            this.lessons.removeFirst();
        }
    }

    void addLesson(int insertIndex, Lesson lesson) {
        lesson.moveTo(this);
        this.lessons.add(insertIndex, lesson);
    }
}
