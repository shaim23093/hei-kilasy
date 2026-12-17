package hei.school;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class LateSubmissionTest {

    private final LocalDate deadline = LocalDate.of(2025, 3, 10);

    @Test
    void countsOnlyTimeAfterEndOfDeadlineDay() {
        assertEquals(0, LateSubmission.startedDays(deadline, LocalDateTime.of(2025, 3, 11, 0, 0)));
        assertEquals(1, LateSubmission.startedDays(deadline, LocalDateTime.of(2025, 3, 11, 0, 1)));
        assertEquals(1, LateSubmission.startedDays(deadline, LocalDateTime.of(2025, 3, 12, 0, 0)));
        assertEquals(2, LateSubmission.startedDays(deadline, LocalDateTime.of(2025, 3, 12, 0, 1)));
    }

    @Test
    void hasNoLateDaysWithoutDeadline() {
        assertEquals(0, LateSubmission.startedDays(null, LocalDateTime.of(2025, 3, 12, 0, 1)));
    }
}
