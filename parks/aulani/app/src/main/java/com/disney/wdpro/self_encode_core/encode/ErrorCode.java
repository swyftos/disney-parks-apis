package com.disney.wdpro.self_encode_core.encode;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/ErrorCode;", "", "code", "", "desc", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDesc", "toString", "NoNfcTagConnection", "NoNfcTagResponse", "IncompatibleNfcTag", "CouldNotAuthenticate", "FirstAuthCommandFailed", "SecondAuthCommandFailed", "AuthSymmetricDecryptionFailed", "CouldNotComputeAuthEncryption", "EncodeFailed", "EncodeWriteFailed", "UnknownError", "NoActivity", "NfcDisable", "NetworkError", "RX", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum ErrorCode {
    NoNfcTagConnection("S1", "Unable to establish a connection with the NFC tag"),
    NoNfcTagResponse("S2", "The NFC tag did not respond with the expected status"),
    IncompatibleNfcTag("S3", "The NFC tag is not compatible with ISO-DEP communication."),
    CouldNotAuthenticate("A1", "Unable to complete authenticate process"),
    FirstAuthCommandFailed("A2", "First communication command could not be completed (AUTH_ONE_CMD_APDU)"),
    SecondAuthCommandFailed("A3", "Second communication command could not be completed"),
    AuthSymmetricDecryptionFailed("A4", "Symmetric decryption for authenticate process fails"),
    CouldNotComputeAuthEncryption("A5", "Unable to complete computed encryption"),
    EncodeFailed("E1", "Unable to complete encode process"),
    EncodeWriteFailed("E2", "Write process failed, last expected bit value is: 00, current value: {bits}"),
    UnknownError(ErrorCodeUtils.ERROR_CODE_C_1, "There was an unexpected error {exception}"),
    NoActivity(ErrorCodeUtils.ERROR_CODE_C_2, "There is no activity to attach the Nfc Adapter"),
    NfcDisable(ErrorCodeUtils.ERROR_CODE_C_3, "The Nfc is disabled"),
    NetworkError(ErrorCodeUtils.ERROR_CODE_C_4, "Network Error"),
    RX(CoreConstants.Wrapper.Type.REACT_NATIVE, "Services error code");

    private final String code;
    private final String desc;

    ErrorCode(String str, String str2) {
        this.code = str;
        this.desc = str2;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDesc() {
        return this.desc;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.code + " - " + this.desc;
    }
}
