package wiseSaying;
import org.junit.jupiter.api.*;

import static org.assertj.core.api.Assertions.assertThat;


public class controllor {
    @Nested
    class WiseSayingControllerTest {
        @Test
        @DisplayName("==명언 앱 == 출력")
        void t1() {
            final String out = AppTestRunner.run("""
                등록
                현재를 사랑하라.
                작자미상
                """);

            assertThat(out)
                    .contains("==명언 앱==");
        }
        @Test
        @DisplayName("명언 ) 출력")
        void t2() {
            final String out = AppTestRunner.run("""
                등록
                현재를 사랑하라.
                작자미상
                """);

            assertThat(out)
                    .contains("명령 )");
        }


    }
}
