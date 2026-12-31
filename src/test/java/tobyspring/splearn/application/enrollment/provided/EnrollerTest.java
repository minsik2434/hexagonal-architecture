package tobyspring.splearn.application.enrollment.provided;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tobyspring.splearn.domain.course.Course;
import tobyspring.splearn.domain.enrollment.Enrollment;
import tobyspring.splearn.domain.enrollment.EnrollmentStatus;
import tobyspring.splearn.domain.member.Member;
import tobyspring.support.stereotype.ApplicationServiceTest;
import tobyspring.support.test.BaseApplicationServiceTest;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ApplicationServiceTest
@RequiredArgsConstructor
class EnrollerTest extends BaseApplicationServiceTest {
    final Enroller enroller;

    @Test
    void enroll() {
        Member member = prepareActiveMember();
        Course course = preparePublishedCourse();

        Enrollment enrollment = enroller.enroll(new EnrollRequest(member.getId(), course.getId()));

        assertThat(enrollment.getId()).isNotNull();
    }

    @Test
    void enrollFailDuplicate() {
        prepareEnrollment();
        
        assertThatThrownBy(() -> enroller.enroll(new EnrollRequest(enrollment.getMember().getId(), enrollment.getCourse().getId())))
                .isInstanceOf(IllegalArgumentException.class);

    }

    @Test
    void startStudying() {
        prepareEnrollment();

        Enrollment enrollmentStudying = enroller.startStudying(enrollment.getId());

        assertThat(enrollmentStudying.getStatus()).isEqualTo(EnrollmentStatus.STUDYING);
    }

    @Test
    void complete() {
        prepareEnrollment();
        enroller.startStudying(enrollment.getId());

        Enrollment enrollmentStudying = enroller.complete(enrollment.getId());

        assertThat(enrollmentStudying.getStatus()).isEqualTo(EnrollmentStatus.COMPLETED);
    }
}