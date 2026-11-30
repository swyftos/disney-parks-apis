package com.disney.id.android.error;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.Guest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternalSDKError.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0011\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0010\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'(¨\u0006)"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError;", "", "code", "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "ErrorCodeNames", "ConsentTokenMissing", "Error", "GuestMissing", "IdentityDeviceMissing", "Invalid", CoreConstants.Wrapper.Name.NONE, "NoConnectivity", "NotInitialized", "NotLoggedIn", "Request", AnalyticsConstants.EventDataKeys.Analytics.SERVER_HEADER, "SdkError", "TokenMissing", "Unhandled", "Unknown", "UserCancelled", "Lcom/disney/id/android/error/InternalSDKError$ConsentTokenMissing;", "Lcom/disney/id/android/error/InternalSDKError$Error;", "Lcom/disney/id/android/error/InternalSDKError$GuestMissing;", "Lcom/disney/id/android/error/InternalSDKError$IdentityDeviceMissing;", "Lcom/disney/id/android/error/InternalSDKError$Invalid;", "Lcom/disney/id/android/error/InternalSDKError$NoConnectivity;", "Lcom/disney/id/android/error/InternalSDKError$None;", "Lcom/disney/id/android/error/InternalSDKError$NotInitialized;", "Lcom/disney/id/android/error/InternalSDKError$NotLoggedIn;", "Lcom/disney/id/android/error/InternalSDKError$Request;", "Lcom/disney/id/android/error/InternalSDKError$SdkError;", "Lcom/disney/id/android/error/InternalSDKError$Server;", "Lcom/disney/id/android/error/InternalSDKError$TokenMissing;", "Lcom/disney/id/android/error/InternalSDKError$Unhandled;", "Lcom/disney/id/android/error/InternalSDKError$Unknown;", "Lcom/disney/id/android/error/InternalSDKError$UserCancelled;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class InternalSDKError {
    public static final int $stable = 0;
    private final String code;

    public /* synthetic */ InternalSDKError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private InternalSDKError(String str) {
        this.code = str;
    }

    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$ErrorCodeNames;", "", "<init>", "()V", ErrorCodeNames.ERROR_ALREADY_LOGGED_IN, "", ErrorCodeNames.ERROR, ErrorCodeNames.CONSENT_TOKEN_MISSING, "GUEST_MISSING", ErrorCodeNames.IDENTITY_DEVICE_MISSING, ErrorCodeNames.INVALID, ErrorCodeNames.NOT_INITIALIZED, ErrorCodeNames.NONE, "NOT_LOGGED_IN", ErrorCodeNames.UNKNOWN, "USER_CANCELLED", ErrorCodeNames.TOKEN_MISSING, "NO_CONNECTION", ErrorCodeNames.REQUEST, ErrorCodeNames.SDK_ERROR, "SERVERERROR", ErrorCodeNames.UNHANDLED, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    private static final class ErrorCodeNames {
        public static final String CONSENT_TOKEN_MISSING = "CONSENT_TOKEN_MISSING";
        public static final String ERROR = "ERROR";
        public static final String ERROR_ALREADY_LOGGED_IN = "ERROR_ALREADY_LOGGED_IN";
        public static final String GUEST_MISSING = "GUEST_MISSING";
        public static final String IDENTITY_DEVICE_MISSING = "IDENTITY_DEVICE_MISSING";
        public static final ErrorCodeNames INSTANCE = new ErrorCodeNames();
        public static final String INVALID = "INVALID";
        public static final String NONE = "NONE";
        public static final String NOT_INITIALIZED = "NOT_INITIALIZED";
        public static final String NOT_LOGGED_IN = "NOT_LOGGED_IN";
        public static final String NO_CONNECTION = "NO_CONNECTION";
        public static final String REQUEST = "REQUEST";
        public static final String SDK_ERROR = "SDK_ERROR";
        public static final String SERVERERROR = "RESPONSE";
        public static final String TOKEN_MISSING = "TOKEN_MISSING";
        public static final String UNHANDLED = "UNHANDLED";
        public static final String UNKNOWN = "UNKNOWN";
        public static final String USER_CANCELLED = "USER_CANCELLED";

        private ErrorCodeNames() {
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$ConsentTokenMissing;", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class ConsentTokenMissing extends InternalSDKError {
        public static final int $stable = 0;
        public static final ConsentTokenMissing INSTANCE = new ConsentTokenMissing();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConsentTokenMissing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 453932463;
        }

        public String toString() {
            return "ConsentTokenMissing";
        }

        private ConsentTokenMissing() {
            super(ErrorCodeNames.CONSENT_TOKEN_MISSING, null);
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$Error;", "Lcom/disney/id/android/error/InternalSDKError;", "sourceError", "", "<init>", "(Ljava/lang/Throwable;)V", "getSourceError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Error extends InternalSDKError {
        public static final int $stable = 8;
        private final Throwable sourceError;

        public static /* synthetic */ Error copy$default(Error error, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                th = error.sourceError;
            }
            return error.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getSourceError() {
            return this.sourceError;
        }

        public final Error copy(Throwable sourceError) {
            Intrinsics.checkNotNullParameter(sourceError, "sourceError");
            return new Error(sourceError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.sourceError, ((Error) other).sourceError);
        }

        public int hashCode() {
            return this.sourceError.hashCode();
        }

        public String toString() {
            return "Error(sourceError=" + this.sourceError + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th) {
            super(ErrorCodeNames.ERROR, null);
            Intrinsics.checkNotNullParameter(th, "sourceError");
            this.sourceError = th;
        }

        public final Throwable getSourceError() {
            return this.sourceError;
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$GuestMissing;", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class GuestMissing extends InternalSDKError {
        public static final int $stable = 0;
        public static final GuestMissing INSTANCE = new GuestMissing();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestMissing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1823667750;
        }

        public String toString() {
            return "GuestMissing";
        }

        private GuestMissing() {
            super("GUEST_MISSING", null);
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$IdentityDeviceMissing;", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class IdentityDeviceMissing extends InternalSDKError {
        public static final int $stable = 0;
        public static final IdentityDeviceMissing INSTANCE = new IdentityDeviceMissing();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityDeviceMissing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -511782054;
        }

        public String toString() {
            return "IdentityDeviceMissing";
        }

        private IdentityDeviceMissing() {
            super(ErrorCodeNames.IDENTITY_DEVICE_MISSING, null);
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$Invalid;", "Lcom/disney/id/android/error/InternalSDKError;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Invalid extends InternalSDKError {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ Invalid copy$default(Invalid invalid, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invalid.message;
            }
            return invalid.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Invalid copy(String message) {
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            return new Invalid(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Invalid) && Intrinsics.areEqual(this.message, ((Invalid) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Invalid(message=" + this.message + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Invalid(String str) {
            super(ErrorCodeNames.INVALID, null);
            Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$None;", "Lcom/disney/id/android/error/InternalSDKError;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class None extends InternalSDKError {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ None copy$default(None none, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = none.message;
            }
            return none.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final None copy(String message) {
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            return new None(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof None) && Intrinsics.areEqual(this.message, ((None) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "None(message=" + this.message + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public None(String str) {
            super(ErrorCodeNames.NONE, null);
            Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$NoConnectivity;", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class NoConnectivity extends InternalSDKError {
        public static final int $stable = 0;
        public static final NoConnectivity INSTANCE = new NoConnectivity();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoConnectivity)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1081380400;
        }

        public String toString() {
            return "NoConnectivity";
        }

        private NoConnectivity() {
            super("NO_CONNECTION", null);
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$NotInitialized;", "Lcom/disney/id/android/error/InternalSDKError;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class NotInitialized extends InternalSDKError {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ NotInitialized copy$default(NotInitialized notInitialized, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notInitialized.message;
            }
            return notInitialized.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final NotInitialized copy(String message) {
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            return new NotInitialized(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotInitialized) && Intrinsics.areEqual(this.message, ((NotInitialized) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "NotInitialized(message=" + this.message + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotInitialized(String str) {
            super(ErrorCodeNames.NOT_INITIALIZED, null);
            Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$NotLoggedIn;", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class NotLoggedIn extends InternalSDKError {
        public static final int $stable = 0;
        public static final NotLoggedIn INSTANCE = new NotLoggedIn();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotLoggedIn)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1967181186;
        }

        public String toString() {
            return "NotLoggedIn";
        }

        private NotLoggedIn() {
            super("NOT_LOGGED_IN", null);
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$Request;", "T", "Lcom/disney/id/android/error/InternalSDKError;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", Guest.DATA, "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getMessage", "()Ljava/lang/String;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/disney/id/android/error/InternalSDKError$Request;", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Request<T> extends InternalSDKError {
        public static final int $stable = 0;
        private final T data;
        private final String message;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Request copy$default(Request request, String str, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = request.message;
            }
            if ((i & 2) != 0) {
                obj = request.data;
            }
            return request.copy(str, obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final T component2() {
            return this.data;
        }

        public final Request<T> copy(String message, T data) {
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            return new Request<>(message, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return Intrinsics.areEqual(this.message, request.message) && Intrinsics.areEqual(this.data, request.data);
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            T t = this.data;
            return iHashCode + (t == null ? 0 : t.hashCode());
        }

        public String toString() {
            return "Request(message=" + this.message + ", data=" + this.data + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(String str, T t) {
            super(ErrorCodeNames.REQUEST, null);
            Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
            this.message = str;
            this.data = t;
        }

        public /* synthetic */ Request(String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : obj);
        }

        public final T getData() {
            return this.data;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$Server;", "Lcom/disney/id/android/error/InternalSDKError;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Server extends InternalSDKError {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ Server copy$default(Server server, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = server.message;
            }
            return server.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Server copy(String message) {
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            return new Server(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Server) && Intrinsics.areEqual(this.message, ((Server) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Server(message=" + this.message + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Server(String str) {
            super(ErrorCodeNames.SERVERERROR, null);
            Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$SdkError;", "Lcom/disney/id/android/error/InternalSDKError;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class SdkError extends InternalSDKError {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ SdkError copy$default(SdkError sdkError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sdkError.message;
            }
            return sdkError.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final SdkError copy(String message) {
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            return new SdkError(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SdkError) && Intrinsics.areEqual(this.message, ((SdkError) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "SdkError(message=" + this.message + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkError(String str) {
            super(ErrorCodeNames.SDK_ERROR, null);
            Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$TokenMissing;", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class TokenMissing extends InternalSDKError {
        public static final int $stable = 0;
        public static final TokenMissing INSTANCE = new TokenMissing();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TokenMissing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2112900379;
        }

        public String toString() {
            return "TokenMissing";
        }

        private TokenMissing() {
            super(ErrorCodeNames.TOKEN_MISSING, null);
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$Unhandled;", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Unhandled extends InternalSDKError {
        public static final int $stable = 0;
        public static final Unhandled INSTANCE = new Unhandled();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unhandled)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1792530485;
        }

        public String toString() {
            return "Unhandled";
        }

        private Unhandled() {
            super(ErrorCodeNames.UNHANDLED, null);
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$Unknown;", "Lcom/disney/id/android/error/InternalSDKError;", MessagingConstants.Inbox.UIKeys.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Unknown extends InternalSDKError {
        public static final int $stable = 0;
        private final String message;

        public static /* synthetic */ Unknown copy$default(Unknown unknown, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unknown.message;
            }
            return unknown.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Unknown copy(String message) {
            Intrinsics.checkNotNullParameter(message, MessagingConstants.Inbox.UIKeys.MESSAGE);
            return new Unknown(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unknown) && Intrinsics.areEqual(this.message, ((Unknown) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Unknown(message=" + this.message + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(String str) {
            super(ErrorCodeNames.UNKNOWN, null);
            Intrinsics.checkNotNullParameter(str, MessagingConstants.Inbox.UIKeys.MESSAGE);
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: InternalSDKError.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/error/InternalSDKError$UserCancelled;", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class UserCancelled extends InternalSDKError {
        public static final int $stable = 0;
        public static final UserCancelled INSTANCE = new UserCancelled();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserCancelled)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -636134642;
        }

        public String toString() {
            return "UserCancelled";
        }

        private UserCancelled() {
            super("USER_CANCELLED", null);
        }
    }
}
