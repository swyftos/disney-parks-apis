package com.disney.id.android.error;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDError;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\b\u0080\u0081\u0002\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001+B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0012\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*¨\u0006,"}, d2 = {"Lcom/disney/id/android/error/GraphErrorCode;", C4Constants.LogDomain.DEFAULT, "description", C4Constants.LogDomain.DEFAULT, "publicCode", "Lcom/disney/id/android/error/IdentitySDKErrorCode;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/disney/id/android/error/IdentitySDKErrorCode;)V", "telemetryCode", "Lcom/disney/id/android/error/TelemetryErrorCode;", "(Ljava/lang/String;ILcom/disney/id/android/error/TelemetryErrorCode;Lcom/disney/id/android/error/IdentitySDKErrorCode;)V", "getDescription", "()Ljava/lang/String;", "getPublicCode", "()Lcom/disney/id/android/error/IdentitySDKErrorCode;", "ACCESS_DENIED", "AGE_GATED", "ALREADY_LOGGED_IN", "ALREADY_OPTED_IN", "DEVICE_MISSING", "DEVICE_REQUIRED", "EMAIL_MISMATCH", "GUEST_MISSING", InternalSDKError.ErrorCodeNames.IDENTITY_BLOCKED, InternalSDKError.ErrorCodeNames.IDENTITY_NOT_FOUND, OneIDError.INVALID_CONFIG, "INVALID_EMAIL", "INVALID_JSON", "INVALID_LOCATION", "INVALID_PROMOTION_ID", OneIDError.INVALID_STATE, "INVALID_VALUE", OneIDError.LOW_TRUST, "MISSING_VALUE", "NO_VALID_CAMPAIGN", "NOT_LOGGED_IN", "SERVICE_FAILURE", "SLOW_DOWN", "TIMED_OUT", "UNAUTHORIZED_CLIENT", InternalSDKError.ErrorCodeNames.UNKNOWN, "USER_CANCELLED", OneIDError.USER_LOGGED_OUT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum GraphErrorCode {
    ACCESS_DENIED(TelemetryErrorCode.ERROR_CODE_ACCESS_DENIED, IdentitySDKErrorCode.ACCESS_DENIED),
    AGE_GATED(TelemetryErrorCode.ERROR_CODE_AGE_GATED, IdentitySDKErrorCode.AGE_GATED),
    ALREADY_LOGGED_IN(TelemetryErrorCode.ERROR_CODE_ALREADY_LOGGED_IN, IdentitySDKErrorCode.ALREADY_LOGGED_IN),
    ALREADY_OPTED_IN(TelemetryErrorCode.ERROR_CODE_ALREADY_OPTED_IN, IdentitySDKErrorCode.ALREADY_OPTED_IN),
    DEVICE_MISSING("DEVICE_MISSING", IdentitySDKErrorCode.DEVICE_MISSING),
    DEVICE_REQUIRED("DEVICE_REQUIRED", IdentitySDKErrorCode.DEVICE_REQUIRED),
    EMAIL_MISMATCH(TelemetryErrorCode.ERROR_CODE_EMAIL_MISMATCH, IdentitySDKErrorCode.EMAIL_MISMATCH),
    GUEST_MISSING(TelemetryErrorCode.ERROR_CODE_GUEST_MISSING, IdentitySDKErrorCode.GUEST_MISSING),
    IDENTITY_BLOCKED(TelemetryErrorCode.ERROR_CODE_IDENTITY_BLOCKED, IdentitySDKErrorCode.IDENTITY_BLOCKED),
    IDENTITY_NOT_FOUND(TelemetryErrorCode.ERROR_CODE_IDENTITY_NOT_FOUND, IdentitySDKErrorCode.IDENTITY_NOT_FOUND),
    INVALID_CONFIG(TelemetryErrorCode.ERROR_CODE_INVALID_CONFIG, IdentitySDKErrorCode.INVALID_CONFIG),
    INVALID_EMAIL(TelemetryErrorCode.ERROR_CODE_INVALID_EMAIL, IdentitySDKErrorCode.INVALID_EMAIL),
    INVALID_JSON(TelemetryErrorCode.ERROR_CODE_INVALID_JSON, IdentitySDKErrorCode.INVALID_JSON),
    INVALID_LOCATION(TelemetryErrorCode.ERROR_CODE_INVALID_LOCATION, IdentitySDKErrorCode.INVALID_LOCATION),
    INVALID_PROMOTION_ID(TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, IdentitySDKErrorCode.INVALID_PROMOTION_ID),
    INVALID_STATE(TelemetryErrorCode.ERROR_CODE_INVALID_STATE, IdentitySDKErrorCode.INVALID_STATE),
    INVALID_VALUE(TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, IdentitySDKErrorCode.INVALID_VALUE),
    LOW_TRUST(OneIDError.LOW_TRUST, IdentitySDKErrorCode.LOW_TRUST),
    MISSING_VALUE(TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, IdentitySDKErrorCode.MISSING_VALUE),
    NO_VALID_CAMPAIGN(TelemetryErrorCode.ERROR_CODE_NO_VALID_CAMPAIGN, IdentitySDKErrorCode.NO_VALID_CAMPAIGN),
    NOT_LOGGED_IN(TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, IdentitySDKErrorCode.NOT_LOGGED_IN),
    SERVICE_FAILURE("SERVICE_FAILURE", IdentitySDKErrorCode.SERVICE_FAILURE),
    SLOW_DOWN("SLOW_DOWN", IdentitySDKErrorCode.SLOW_DOWN),
    TIMED_OUT("TIMED_OUT", IdentitySDKErrorCode.TIMED_OUT),
    UNAUTHORIZED_CLIENT(TelemetryErrorCode.ERROR_CODE_UNAUTHORIZED_CLIENT, IdentitySDKErrorCode.UNAUTHORIZED_CLIENT),
    UNKNOWN(InternalSDKError.ErrorCodeNames.UNKNOWN, IdentitySDKErrorCode.UNKNOWN_ERROR),
    USER_CANCELLED(TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, IdentitySDKErrorCode.USER_CANCELLED),
    USER_LOGGED_OUT(TelemetryErrorCode.ERROR_CODE_USER_LOGGED_OUT, IdentitySDKErrorCode.USER_LOGGED_OUT);


    @NotNull
    private final String description;

    @NotNull
    private final IdentitySDKErrorCode publicCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/error/GraphErrorCode$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getByDescription", "Lcom/disney/id/android/error/GraphErrorCode;", "description", C4Constants.LogDomain.DEFAULT, "getByDescription$IdentitySDK_release", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nGraphErrorCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphErrorCode.kt\ncom/disney/id/android/error/GraphErrorCode$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n295#2,2:116\n*S KotlinDebug\n*F\n+ 1 GraphErrorCode.kt\ncom/disney/id/android/error/GraphErrorCode$Companion\n*L\n51#1:116,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final GraphErrorCode getByDescription$IdentitySDK_release(@Nullable String description) {
            Object next;
            Iterator it = GraphErrorCode.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((GraphErrorCode) next).getDescription(), description)) {
                    return (GraphErrorCode) next;
                }
            }
            next = null;
            return (GraphErrorCode) next;
        }

        private Companion() {
        }
    }

    GraphErrorCode(String str, IdentitySDKErrorCode identitySDKErrorCode) {
        this.description = str;
        this.publicCode = identitySDKErrorCode;
    }

    @NotNull
    public static EnumEntries<GraphErrorCode> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final IdentitySDKErrorCode getPublicCode() {
        return this.publicCode;
    }

    GraphErrorCode(TelemetryErrorCode telemetryErrorCode, IdentitySDKErrorCode identitySDKErrorCode) {
        this(telemetryErrorCode.getDescription(), identitySDKErrorCode);
    }
}
