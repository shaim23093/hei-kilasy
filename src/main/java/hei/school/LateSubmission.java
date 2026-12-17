package hei.school;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

final class LateSubmission {

    private LateSubmission() {
    }

    static long startedDays(LocalDate deadline, LocalDateTime submittedAt) {
        if (deadline == null) {
            return 0;
        }
        long minutesLate = Duration.between(deadline.plusDays(1).atStartOfDay(), submittedAt).toMinutes();
        return minutesLate <= 0 ? 0 : (minutesLate + 1439) / 1440;
    }
}
