package tobyspring.splearn.application.enrollment.required;

import org.springframework.data.repository.Repository;
import tobyspring.splearn.domain.enrollment.Enrollment;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends Repository<Enrollment, Long> {
    Enrollment save(Enrollment enrollment);

    Optional<Enrollment> findById(Long id);

    List<Enrollment> findByMemberId(Long id);

    Optional<Enrollment> findByMemberIdAndCourseId(Long memberId, Long courseId);
}
