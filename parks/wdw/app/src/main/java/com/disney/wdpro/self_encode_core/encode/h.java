package com.disney.wdpro.self_encode_core.encode;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\u000b\u0010\bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/h;", "", "", "code", "desc", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getCode", "getDesc", "NoNfcTagConnection", "NoNfcTagResponse", "IncompatibleNfcTag", "CouldNotAuthenticate", "FirstAuthCommandFailed", "SecondAuthCommandFailed", "AuthSymmetricDecryptionFailed", "CouldNotComputeAuthEncryption", "EncodeFailed", "EncodeWriteFailed", "UnknownError", "NoActivity", "NfcDisable", "NetworkError", "RX", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum h {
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
    UnknownError("C1", "There was an unexpected error {exception}"),
    NoActivity("C2", "There is no activity to attach the Nfc Adapter"),
    NfcDisable("C3", "The Nfc is disabled"),
    NetworkError("C4", "Network Error"),
    RX("R", "Services error code");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String code;

    @NotNull
    private final String desc;

    h(String str, String str2) {
        this.code = str;
        this.desc = str2;
    }

    @NotNull
    public static EnumEntries<h> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.code + " - " + this.desc;
    }
}
