package com.disney.id.android.error;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDError;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b<\b\u0080\u0081\u0002\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001>B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=¨\u0006?"}, d2 = {"Lcom/disney/id/android/error/TelemetryErrorCode;", C4Constants.LogDomain.DEFAULT, "description", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "ERROR_CODE_ACCESS_DENIED", "ERROR_CODE_ALREADY_LOGGED_IN", "ERROR_CODE_ALREADY_OPTED_IN", "ERROR_CODE_AGE_GATED", "ERROR_CODE_AUTHORIZATION_CREDENTIALS", "ERROR_CODE_BIOMETRICS_ERROR", "ERROR_CODE_CONFIG_LOAD_ERROR", "ERROR_CODE_CONFIG_READ_ERROR", "ERROR_CODE_CRYPTOGRAPHY_ERROR", "ERROR_CODE_DEVICE_NOT_FOUND", "ERROR_CODE_EVENT_NOT_CLOSED", "ERROR_CODE_FORBIDDEN", "ERROR_CODE_GRAPHQL_VALIDATION_FAILED", "ERROR_CODE_GUEST_HANDLER_ERROR", "ERROR_CODE_GUEST_MISSING", "ERROR_CODE_IDENTITY_BLOCKED", "ERROR_CODE_IDENTITY_NOT_FOUND", "ERROR_CODE_INVALID_ACTION", "ERROR_CODE_INVALID_CLIENT", "ERROR_CODE_INVALID_CONFIG", "ERROR_CODE_INVALID_CREDENTIALS", "ERROR_CODE_INVALID_EMAIL", "ERROR_CODE_INVALID_GUEST_DATA", "ERROR_CODE_INVALID_HEADER", "ERROR_CODE_INVALID_JSON", "ERROR_CODE_INVALID_LOCATION", "ERROR_CODE_INVALID_PARAMETER", "ERROR_CODE_INVALID_PROMOTION_ID", "ERROR_CODE_INVALID_RESPONSE", "ERROR_CODE_INVALID_SCOPE", "ERROR_CODE_INVALID_STATE", "ERROR_CODE_INVALID_VALUE", "ERROR_CODE_INVALID_VALUE_PASSWORD_SIZE", "ERROR_CODE_EMAIL_MISMATCH", "ERROR_CODE_MISSING_ACCOUNT", "ERROR_CODE_MISSING_CONSENT_TOKEN", "ERROR_CODE_MISSING_GUEST", "ERROR_CODE_MISSING_REGISTERED_DEVICE", "ERROR_CODE_MISSING_TOKEN", "ERROR_CODE_MISSING_VALUE", "ERROR_CODE_NO_CONNECTION", "ERROR_CODE_NO_VALID_CAMPAIGN", "ERROR_CODE_NOT_INITIALIZED", "ERROR_CODE_NOT_LOGGED_IN", "ERROR_CODE_PROFILE_EXISTS", "ERROR_CODE_RECAPTCHA_ERROR", "ERROR_CODE_UNAUTHORIZED_CLIENT", "ERROR_CODE_UNEXPECTED_RESPONSE", "ERROR_CODE_UNSUPPORTED_GRANT_TYPE", "ERROR_CODE_USER_LOGGED_OUT", "ERROR_CODE_WRITE_ERROR", "ERROR_CODE_BROWSER_LAUNCH_FAILURE", "ERROR_CODE_USER_CANCELLED", "ERROR_CODE_UXPROXY", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum TelemetryErrorCode {
    ERROR_CODE_ACCESS_DENIED("ACCESS_DENIED"),
    ERROR_CODE_ALREADY_LOGGED_IN("ALREADY_LOGGED_IN"),
    ERROR_CODE_ALREADY_OPTED_IN("ALREADY_OPTED_IN"),
    ERROR_CODE_AGE_GATED("AGE_GATED"),
    ERROR_CODE_AUTHORIZATION_CREDENTIALS("AUTHORIZATION_CREDENTIALS"),
    ERROR_CODE_BIOMETRICS_ERROR(OneIDTrackerEvent.ERROR_CODE_BIOMETRICS_ERROR),
    ERROR_CODE_CONFIG_LOAD_ERROR("CONFIG_LOAD_ERROR"),
    ERROR_CODE_CONFIG_READ_ERROR("CONFIG_READ_ERROR"),
    ERROR_CODE_CRYPTOGRAPHY_ERROR(OneIDTrackerEvent.ERROR_CODE_CRYPTOGRAPHY_ERROR),
    ERROR_CODE_DEVICE_NOT_FOUND("DEVICE_NOT_FOUND"),
    ERROR_CODE_EVENT_NOT_CLOSED("EVENT_NOT_CLOSED"),
    ERROR_CODE_FORBIDDEN("FORBIDDEN"),
    ERROR_CODE_GRAPHQL_VALIDATION_FAILED("GRAPHQL_VALIDATION_FAILED"),
    ERROR_CODE_GUEST_HANDLER_ERROR(OneIDTrackerEvent.ERROR_CODE_GUEST_HANDLER_ERROR),
    ERROR_CODE_GUEST_MISSING("GUEST_MISSING"),
    ERROR_CODE_IDENTITY_BLOCKED(InternalSDKError.ErrorCodeNames.IDENTITY_BLOCKED),
    ERROR_CODE_IDENTITY_NOT_FOUND(InternalSDKError.ErrorCodeNames.IDENTITY_NOT_FOUND),
    ERROR_CODE_INVALID_ACTION("INVALID_ACTION"),
    ERROR_CODE_INVALID_CLIENT("INVALID_CLIENT"),
    ERROR_CODE_INVALID_CONFIG(OneIDError.INVALID_CONFIG),
    ERROR_CODE_INVALID_CREDENTIALS("INVALID_CREDENTIALS"),
    ERROR_CODE_INVALID_EMAIL("INVALID_EMAIL"),
    ERROR_CODE_INVALID_GUEST_DATA("INVALID_GUEST_DATA"),
    ERROR_CODE_INVALID_HEADER("INVALID_HEADER"),
    ERROR_CODE_INVALID_JSON("INVALID_JSON"),
    ERROR_CODE_INVALID_LOCATION("INVALID_LOCATION"),
    ERROR_CODE_INVALID_PARAMETER("INVALID_PARAMETER"),
    ERROR_CODE_INVALID_PROMOTION_ID("INVALID_PROMOTION_ID"),
    ERROR_CODE_INVALID_RESPONSE(OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE),
    ERROR_CODE_INVALID_SCOPE("INVALID_SCOPE"),
    ERROR_CODE_INVALID_STATE(OneIDError.INVALID_STATE),
    ERROR_CODE_INVALID_VALUE("INVALID_VALUE"),
    ERROR_CODE_INVALID_VALUE_PASSWORD_SIZE("INVALID_VALUE_PASSWORD_SIZE"),
    ERROR_CODE_EMAIL_MISMATCH("EMAIL_MISMATCH"),
    ERROR_CODE_MISSING_ACCOUNT("MISSING_ACCOUNT"),
    ERROR_CODE_MISSING_CONSENT_TOKEN("MISSING_CONSENT_TOKEN"),
    ERROR_CODE_MISSING_GUEST("MISSING_GUEST"),
    ERROR_CODE_MISSING_REGISTERED_DEVICE("MISSING_REGISTERED_DEVICE"),
    ERROR_CODE_MISSING_TOKEN("MISSING_TOKEN"),
    ERROR_CODE_MISSING_VALUE("MISSING_VALUE"),
    ERROR_CODE_NO_CONNECTION("NO_CONNECTION"),
    ERROR_CODE_NO_VALID_CAMPAIGN("NO_VALID_CAMPAIGN"),
    ERROR_CODE_NOT_INITIALIZED(InternalSDKError.ErrorCodeNames.NOT_INITIALIZED),
    ERROR_CODE_NOT_LOGGED_IN("NOT_LOGGED_IN"),
    ERROR_CODE_PROFILE_EXISTS("PROFILE_EXISTS"),
    ERROR_CODE_RECAPTCHA_ERROR(UXProxyConstants.SemanticAction.RECAPTCHA_ERROR),
    ERROR_CODE_UNAUTHORIZED_CLIENT("UNAUTHORIZED_CLIENT"),
    ERROR_CODE_UNEXPECTED_RESPONSE(OneIDTrackerEvent.ERROR_CODE_UNEXPECTED_RESPONSE),
    ERROR_CODE_UNSUPPORTED_GRANT_TYPE("UNSUPPORTED_GRANT_TYPE"),
    ERROR_CODE_USER_LOGGED_OUT(OneIDError.USER_LOGGED_OUT),
    ERROR_CODE_WRITE_ERROR("WRITE_ERROR"),
    ERROR_CODE_BROWSER_LAUNCH_FAILURE(OneIDTrackerEvent.ERROR_CODE_BROWSER_LAUNCH_FAILURE),
    ERROR_CODE_USER_CANCELLED("USER_CANCELLED"),
    ERROR_CODE_UXPROXY("UXPROXY");


    @NotNull
    private static final String TAG = "TelemetryErrorCode";

    @NotNull
    private final String description;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/TelemetryErrorCode$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "getByDescription", "Lcom/disney/id/android/error/TelemetryErrorCode;", "description", "getByDescription$IdentitySDK_release", "findByDescription", "findByDescription$IdentitySDK_release", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nTelemetryErrors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryErrors.kt\ncom/disney/id/android/error/TelemetryErrorCode$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n295#2,2:158\n*S KotlinDebug\n*F\n+ 1 TelemetryErrors.kt\ncom/disney/id/android/error/TelemetryErrorCode$Companion\n*L\n87#1:158,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final TelemetryErrorCode findByDescription$IdentitySDK_release(@Nullable String description) {
            Object next;
            Iterator it = TelemetryErrorCode.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((TelemetryErrorCode) next).getDescription(), description)) {
                    return (TelemetryErrorCode) next;
                }
            }
            next = null;
            return (TelemetryErrorCode) next;
        }

        @NotNull
        public final TelemetryErrorCode getByDescription$IdentitySDK_release(@Nullable String description) {
            TelemetryErrorCode telemetryErrorCodeFindByDescription$IdentitySDK_release = findByDescription$IdentitySDK_release(description);
            if (telemetryErrorCodeFindByDescription$IdentitySDK_release != null) {
                return telemetryErrorCodeFindByDescription$IdentitySDK_release;
            }
            Stumper.Companion.e$default(Stumper.INSTANCE, TelemetryErrorCode.TAG, "Unknown error code: " + description, null, null, 12, null);
            return TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE;
        }

        private Companion() {
        }
    }

    TelemetryErrorCode(String str) {
        this.description = str;
    }

    @NotNull
    public static EnumEntries<TelemetryErrorCode> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }
}
