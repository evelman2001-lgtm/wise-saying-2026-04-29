package wiseSaying.domain.wiseSaying.controller.wiseSaying;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import wiseSaying.AppTestRunner;

import static org.assertj.core.api.Assertions.assertThat;

public class controller {
    @Test
    @DisplayName("등록")
    void t3() {
        final String out = AppTestRunner.run("""
        등록
        나의 죽음을 적들에게 알리지 말라.
        이순신
        """);

        assertThat(out)
                .contains("명언 :")
                .contains("작가 :")
                .contains("1번 명언이 등록되었습니다.");
    }

    // ...
}

