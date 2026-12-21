package co.ujet.android;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lco/ujet/android/UjetErrorCode;", "", "errorCode", "", "message", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getErrorCode", "()I", "getMessage", "()Ljava/lang/String;", "NETWORK_ERROR", "AUTHENTICATION_ERROR", "AUTHENTICATION_JWT_ERROR", "VOIP_CONNECTION_ERROR", "VOIP_LIBRARY_NOT_FOUND", "CHAT_LIBRARY_NOT_FOUND", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum UjetErrorCode {
    NETWORK_ERROR(1, "Network is not available."),
    AUTHENTICATION_ERROR(100, "Authentication failed."),
    AUTHENTICATION_JWT_ERROR(101, "Authentication failed by JWT."),
    VOIP_CONNECTION_ERROR(1000, "Couldn't establish the connection of VoIP."),
    VOIP_LIBRARY_NOT_FOUND(1001, "Couldn't find VoIP library. Make sure that a UJET VoIP provider module is integrated."),
    CHAT_LIBRARY_NOT_FOUND(1100, "Couldn't find Chat library. Make sure that a UJET chat provider module is integrated.");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private final int errorCode;
    private final String message;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/UjetErrorCode$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nUjetErrorCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UjetErrorCode.kt\nco/ujet/android/UjetErrorCode$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,21:1\n1#2:22\n*E\n"})
    public static final class Companion {
        public static String a(int i) {
            UjetErrorCode ujetErrorCode;
            String message;
            UjetErrorCode[] ujetErrorCodeArrValues = UjetErrorCode.values();
            int length = ujetErrorCodeArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    ujetErrorCode = null;
                    break;
                }
                ujetErrorCode = ujetErrorCodeArrValues[i2];
                if (ujetErrorCode.getErrorCode() == i) {
                    break;
                }
                i2++;
            }
            if (ujetErrorCode != null && (message = ujetErrorCode.getMessage()) != null) {
                return message;
            }
            return "Unknown error code: " + i;
        }
    }

    UjetErrorCode(int i, String str) {
        this.errorCode = i;
        this.message = str;
    }

    @JvmStatic
    public static final String getErrorString(int i) {
        INSTANCE.getClass();
        return Companion.a(i);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001f A[RETURN] */
    @JvmStatic
    public static final boolean hasErrorCode(int i) {
        INSTANCE.getClass();
        for (UjetErrorCode ujetErrorCode : values()) {
            if (ujetErrorCode.getErrorCode() == i) {
                if (ujetErrorCode != null) {
                    return true;
                }
                return false;
            }
        }
        ujetErrorCode = null;
        if (ujetErrorCode != null) {
            return true;
        }
        return false;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getMessage() {
        return this.message;
    }
}
