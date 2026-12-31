package tobyspring.splearn.domain.course;

import jakarta.validation.Valid;
import org.instancio.Instancio;
import org.junit.jupiter.params.shadow.de.siegmar.fastcsv.util.Nullable;
import tobyspring.splearn.application.course.provided.CourseCreateRequest;
import tobyspring.splearn.application.course.provided.CourseInfoUpdateRequest;
import tobyspring.splearn.domain.instructor.Instructor;
import tobyspring.splearn.domain.instructor.InstructorFixture;

import java.time.LocalDateTime;

import static org.instancio.Select.field;

public class CourseFixture {
    public static Course createCourse(Instructor instructor, @Nullable String title) {
        CourseDetail detail = Instancio.of(CourseDetail.class)
                .ignore(field(Course::getId))
                .generate(field(CourseDetail::getDescription), gen -> gen.string().maxLength(100).nullable())
                .set(field(CourseDetail::getCreatedAt), LocalDateTime.now())
                .create();

        return Instancio.of(Course.class)
                .ignore(field(Course::getId))
                .set(field(Course::getInstructor), instructor == null ? InstructorFixture.createActiveInstructor() : instructor)
                .set(field(Course::getTitle), title == null ? Instancio.gen().string().maxLength(100).minLength(2).get() : title)
                .set(field(Course::getStatus), CourseStatus.DRAFT)
                .set(field(Course::getDetail), detail)
                .create();
    }

    public static Course createCourse() {
        return createCourse(null, null);
    }

    public static @Valid CourseCreateRequest createCourseCreateRequest(Long instructorId, String title) {
        return Instancio.of(CourseCreateRequest.class)
                .set(field(CourseCreateRequest::instructorId), instructorId)
                .set(field(CourseCreateRequest::title), title == null ? Instancio.gen().string().maxLength(100).minLength(2).get() : title)
                .generate(field(CourseCreateRequest::description), gen -> gen.string().maxLength(100).nullable())
                .create();
    }

    public static CourseInfoUpdateRequest createCourseInfoUpdateRequest(String title) {
        return Instancio.of(CourseInfoUpdateRequest.class)
                .set(field(CourseInfoUpdateRequest::title), title == null ? Instancio.gen().string().maxLength(100).minLength(2).get() : title)
                .generate(field(CourseInfoUpdateRequest::description), gen -> gen.string().maxLength(100))
                .create();
    }

    public static Course createPublishedCourse() {
        Course course = createCourse();
        course.updateInfo(createCourseInfoUpdateRequest(course.getTitle()).toInfo());
        course.submitForReview();
        course.publish();
        return course;
    }
}
