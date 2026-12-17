package hei.school;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

class GradeReportTest {

    @Test
    void buildCalculatesGradeWithStartedLateDayPenalty() {
        JdbcTemplate jdbc = org.mockito.Mockito.mock(JdbcTemplate.class);
        GradeReport report = new GradeReport();
        org.springframework.test.util.ReflectionTestUtils.setField(report, "jdbcTemplate", jdbc);

        when(jdbc.queryForList("SELECT * FROM student WHERE id = ?", 7L))
                .thenReturn(List.of(Map.of("reference", "S7", "full_name", "Ada", "email", "ada@example.test", "cohort", "A")));
        when(jdbc.queryForList(org.mockito.ArgumentMatchers.startsWith("SELECT e.title"), org.mockito.ArgumentMatchers.eq(7L), org.mockito.ArgumentMatchers.eq(7L)))
                .thenReturn(List.of(Map.ofEntries(
                        Map.entry("title", "Loops"), Map.entry("deadline", Date.valueOf(LocalDate.of(2025, 3, 10))),
                        Map.entry("duration_minutes", 30), Map.entry("max_points", new BigDecimal("20.00")),
                        Map.entry("submission_id", 11L), Map.entry("submitted_at", Timestamp.valueOf(LocalDateTime.of(2025, 3, 11, 0, 1))),
                        Map.entry("raw_points", new BigDecimal("15.00")), Map.entry("feedback", "Good"),
                        Map.entry("started_at", Timestamp.valueOf(LocalDateTime.of(2025, 3, 10, 9, 0))))));

        Map<String, Object> result = report.build(7L);

        @SuppressWarnings("unchecked")
        Map<String, Object> exercise = ((List<Map<String, Object>>) result.get("exercises")).get(0);
        assertEquals(new BigDecimal("13.5"), exercise.get("grade"));
        assertEquals(new BigDecimal("13.50"), result.get("average"));
        assertEquals(true, exercise.get("late"));
    }
}
