package com.wanderpool.be.global.response;

import static org.assertj.core.api.Assertions.assertThat;

import com.wanderpool.be.global.code.CommonSuccessCode;
import org.junit.jupiter.api.Test;

class ApiResponseTest {

    @Test
    void successWrapsPayloadWithSuccessCode() {
        // given
        Long data = 1L;

        // when
        ApiResponse<Long> response = ApiResponse.success(CommonSuccessCode.SUCCESS_READ, data);

        // then
        assertThat(response.success()).isTrue();
        assertThat(response.code()).isEqualTo("S001");
        assertThat(response.message()).isEqualTo("조회에 성공했습니다.");
        assertThat(response.data()).isEqualTo(data);
        assertThat(response.timestamp()).isNotNull();
    }

    @Test
    void successCanOmitPayload() {
        // when
        ApiResponse<String> response = ApiResponse.success(CommonSuccessCode.SUCCESS_READ);

        // then
        assertThat(response.success()).isTrue();
        assertThat(response.code()).isEqualTo("S001");
        assertThat(response.message()).isEqualTo("조회에 성공했습니다.");
        assertThat(response.data()).isNull();
        assertThat(response.timestamp()).isNotNull();
    }

    @Test
    void successWithMessageCanOverrideMessageWithPayload() {
        // given
        String data = "created-id";

        // when
        ApiResponse<String> response = ApiResponse.successWithMessage(
                CommonSuccessCode.SUCCESS_CREATE,
                "회원 생성 완료",
                data
        );

        // then
        assertThat(response.success()).isTrue();
        assertThat(response.code()).isEqualTo("S100");
        assertThat(response.message()).isEqualTo("회원 생성 완료");
        assertThat(response.data()).isEqualTo(data);
        assertThat(response.timestamp()).isNotNull();
    }

    @Test
    void successWithMessageCanOverrideMessageWithoutPayload() {
        // when
        ApiResponse<String> response = ApiResponse.successWithMessage(CommonSuccessCode.SUCCESS_DELETE, "삭제 완료");

        // then
        assertThat(response.success()).isTrue();
        assertThat(response.code()).isEqualTo("S300");
        assertThat(response.message()).isEqualTo("삭제 완료");
        assertThat(response.data()).isNull();
        assertThat(response.timestamp()).isNotNull();
    }

    @Test
    void okUsesReadSuccessCode() {
        // when
        ApiResponse<String> response = ApiResponse.ok();

        // then
        assertThat(response.success()).isTrue();
        assertThat(response.code()).isEqualTo("S001");
        assertThat(response.message()).isEqualTo("조회에 성공했습니다.");
        assertThat(response.data()).isNull();
        assertThat(response.timestamp()).isNotNull();
    }

    @Test
    void createdWrapsPayloadWithCreateSuccessCode() {
        // given
        Long data = 1L;

        // when
        ApiResponse<Long> response = ApiResponse.created(data);

        // then
        assertThat(response.success()).isTrue();
        assertThat(response.code()).isEqualTo("S100");
        assertThat(response.message()).isEqualTo("생성에 성공했습니다.");
        assertThat(response.data()).isEqualTo(data);
        assertThat(response.timestamp()).isNotNull();
    }

    @Test
    void createdCanOmitPayload() {
        // when
        ApiResponse<String> response = ApiResponse.created();

        // then
        assertThat(response.success()).isTrue();
        assertThat(response.code()).isEqualTo("S100");
        assertThat(response.message()).isEqualTo("생성에 성공했습니다.");
        assertThat(response.data()).isNull();
        assertThat(response.timestamp()).isNotNull();
    }
}
