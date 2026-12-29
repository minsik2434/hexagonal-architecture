package tobyspring.splearn.application.course.provided;

import jakarta.validation.Valid;
import tobyspring.splearn.domain.course.Course;

public interface CourseCreator {
    Course create(@Valid CourseCreateRequest createRequest);

    Course updateInfo(Long courseId, @Valid CourseInfoUpdateRequest infoUpdateRequest);
}
