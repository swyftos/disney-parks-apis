package apptentive.com.android.feedback;

import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INVALID_SUB_CLAIM' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: AuthenticationFailedListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u0013\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/AuthenticationFailedReason;", "", "message", "", "(Ljava/lang/String;ILjava/lang/String;)V", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "getMessage", "()Ljava/lang/String;", "toString", "UNKNOWN", "INVALID_ALGORITHM", "MALFORMED_TOKEN", "INVALID_TOKEN", "MISSING_SUB_CLAIM", "MISMATCHED_SUB_CLAIM", "INVALID_SUB_CLAIM", "EXPIRED_TOKEN", "REVOKED_TOKEN", "MISSING_APP_KEY", "MISSING_APP_SIGNATURE", "INVALID_KEY_SIGNATURE_PAIR", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AuthenticationFailedReason {
    public static final AuthenticationFailedReason INVALID_SUB_CLAIM;
    public static final AuthenticationFailedReason MISSING_APP_SIGNATURE;
    public static final AuthenticationFailedReason REVOKED_TOKEN;
    private String error;
    private final String message;
    public static final AuthenticationFailedReason UNKNOWN = new AuthenticationFailedReason("UNKNOWN", 0, null, 1, null);
    public static final AuthenticationFailedReason INVALID_ALGORITHM = new AuthenticationFailedReason("INVALID_ALGORITHM", 1, null, 1, null);
    public static final AuthenticationFailedReason MALFORMED_TOKEN = new AuthenticationFailedReason("MALFORMED_TOKEN", 2, null, 1, null);
    public static final AuthenticationFailedReason INVALID_TOKEN = new AuthenticationFailedReason("INVALID_TOKEN", 3, null, 1, null);
    public static final AuthenticationFailedReason MISSING_SUB_CLAIM = new AuthenticationFailedReason("MISSING_SUB_CLAIM", 4, null, 1, null);
    public static final AuthenticationFailedReason MISMATCHED_SUB_CLAIM = new AuthenticationFailedReason("MISMATCHED_SUB_CLAIM", 5, null, 1, null);
    public static final AuthenticationFailedReason EXPIRED_TOKEN = new AuthenticationFailedReason("EXPIRED_TOKEN", 7, "TOKEN IS EXPIRED");
    public static final AuthenticationFailedReason MISSING_APP_KEY = new AuthenticationFailedReason("MISSING_APP_KEY", 9, null, 1, null);
    public static final AuthenticationFailedReason INVALID_KEY_SIGNATURE_PAIR = new AuthenticationFailedReason("INVALID_KEY_SIGNATURE_PAIR", 11, null, 1, null);
    private static final /* synthetic */ AuthenticationFailedReason[] $VALUES = $values();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    private static final /* synthetic */ AuthenticationFailedReason[] $values() {
        return new AuthenticationFailedReason[]{UNKNOWN, INVALID_ALGORITHM, MALFORMED_TOKEN, INVALID_TOKEN, MISSING_SUB_CLAIM, MISMATCHED_SUB_CLAIM, INVALID_SUB_CLAIM, EXPIRED_TOKEN, REVOKED_TOKEN, MISSING_APP_KEY, MISSING_APP_SIGNATURE, INVALID_KEY_SIGNATURE_PAIR};
    }

    public static AuthenticationFailedReason valueOf(String str) {
        return (AuthenticationFailedReason) Enum.valueOf(AuthenticationFailedReason.class, str);
    }

    public static AuthenticationFailedReason[] values() {
        return (AuthenticationFailedReason[]) $VALUES.clone();
    }

    private AuthenticationFailedReason(String str, int i, String str2) {
        super(str, i);
        this.message = str2;
    }

    /* synthetic */ AuthenticationFailedReason(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 1) != 0 ? null : str2);
    }

    public final String getMessage() {
        return this.message;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        INVALID_SUB_CLAIM = new AuthenticationFailedReason("INVALID_SUB_CLAIM", 6, str, 1, defaultConstructorMarker);
        REVOKED_TOKEN = new AuthenticationFailedReason("REVOKED_TOKEN", 8, null, 1, str);
        MISSING_APP_SIGNATURE = new AuthenticationFailedReason("MISSING_APP_SIGNATURE", 10, null, 1, defaultConstructorMarker);
    }

    /* JADX INFO: renamed from: error, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "AuthenticationFailedReason{error='" + this.error + "'errorType='" + name() + "'}";
    }

    /* JADX INFO: compiled from: AuthenticationFailedListener.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/AuthenticationFailedReason$Companion;", "", "()V", "parse", "Lapptentive/com/android/feedback/AuthenticationFailedReason;", "errorType", "", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AuthenticationFailedReason parse(String errorType, String error) {
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(error, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
            try {
                if (errorType.length() == 0 && error.length() == 0) {
                    return AuthenticationFailedReason.UNKNOWN;
                }
                int i = 0;
                if (errorType.length() <= 0) {
                    if (error.length() > 0) {
                        AuthenticationFailedReason[] authenticationFailedReasonArrValues = AuthenticationFailedReason.values();
                        int length = authenticationFailedReasonArrValues.length;
                        while (i < length) {
                            AuthenticationFailedReason authenticationFailedReason = authenticationFailedReasonArrValues[i];
                            String message = authenticationFailedReason.getMessage();
                            String upperCase = error.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                            if (Intrinsics.areEqual(message, upperCase)) {
                                authenticationFailedReason.error = error;
                                return authenticationFailedReason;
                            }
                            i++;
                        }
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    return AuthenticationFailedReason.UNKNOWN;
                }
                AuthenticationFailedReason[] authenticationFailedReasonArrValues2 = AuthenticationFailedReason.values();
                int length2 = authenticationFailedReasonArrValues2.length;
                while (i < length2) {
                    AuthenticationFailedReason authenticationFailedReason2 = authenticationFailedReasonArrValues2[i];
                    String message2 = authenticationFailedReason2.getMessage();
                    String upperCase2 = errorType.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    if (Intrinsics.areEqual(message2, upperCase2)) {
                        authenticationFailedReason2.error = error;
                        return authenticationFailedReason2;
                    }
                    i++;
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            } catch (Exception unused) {
                Log.e(LogTags.INSTANCE.getCONVERSATION(), "Error parsing unknown Apptentive.AuthenticationFailedReason: " + errorType);
            }
        }
    }
}
