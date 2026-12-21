package apptentive.com.android.feedback;

import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Apptentive.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/EngagementResult;", "", "()V", "Error", "Exception", "InteractionNotShown", "InteractionShown", "Lapptentive/com/android/feedback/EngagementResult$Error;", "Lapptentive/com/android/feedback/EngagementResult$Exception;", "Lapptentive/com/android/feedback/EngagementResult$InteractionNotShown;", "Lapptentive/com/android/feedback/EngagementResult$InteractionShown;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class EngagementResult {
    public /* synthetic */ EngagementResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: Apptentive.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/EngagementResult$InteractionShown;", "Lapptentive/com/android/feedback/EngagementResult;", "interactionId", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "(Ljava/lang/String;)V", "getInteractionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class InteractionShown extends EngagementResult {
        private final String interactionId;

        public static /* synthetic */ InteractionShown copy$default(InteractionShown interactionShown, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = interactionShown.interactionId;
            }
            return interactionShown.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInteractionId() {
            return this.interactionId;
        }

        public final InteractionShown copy(String interactionId) {
            Intrinsics.checkNotNullParameter(interactionId, "interactionId");
            return new InteractionShown(interactionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InteractionShown) && Intrinsics.areEqual(this.interactionId, ((InteractionShown) other).interactionId);
        }

        public int hashCode() {
            return this.interactionId.hashCode();
        }

        public String toString() {
            return "InteractionShown(interactionId=" + this.interactionId + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InteractionShown(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "interactionId");
            this.interactionId = str;
            Log.d(LogTags.INSTANCE.getINTERACTIONS(), "Interaction Engaged => interactionID: " + str);
        }

        public final String getInteractionId() {
            return this.interactionId;
        }
    }

    private EngagementResult() {
    }

    /* JADX INFO: compiled from: Apptentive.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/EngagementResult$InteractionNotShown;", "Lapptentive/com/android/feedback/EngagementResult;", "description", "", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class InteractionNotShown extends EngagementResult {
        private final String description;

        public static /* synthetic */ InteractionNotShown copy$default(InteractionNotShown interactionNotShown, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = interactionNotShown.description;
            }
            return interactionNotShown.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final InteractionNotShown copy(String description) {
            Intrinsics.checkNotNullParameter(description, "description");
            return new InteractionNotShown(description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InteractionNotShown) && Intrinsics.areEqual(this.description, ((InteractionNotShown) other).description);
        }

        public int hashCode() {
            return this.description.hashCode();
        }

        public String toString() {
            return "InteractionNotShown(description=" + this.description + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InteractionNotShown(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "description");
            this.description = str;
            Log.d(LogTags.INSTANCE.getINTERACTIONS(), "Interaction NOT Engaged => " + str);
        }

        public final String getDescription() {
            return this.description;
        }
    }

    /* JADX INFO: compiled from: Apptentive.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/EngagementResult$Error;", "Lapptentive/com/android/feedback/EngagementResult;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Error extends EngagementResult {
        private final String message;

        public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.message;
            }
            return error.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.message + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
            Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Interaction Engage Error => " + str);
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: Apptentive.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/EngagementResult$Exception;", "Lapptentive/com/android/feedback/EngagementResult;", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;)V", "getError", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Exception extends EngagementResult {
        private final java.lang.Exception error;

        public static /* synthetic */ Exception copy$default(Exception exception, java.lang.Exception exc, int i, Object obj) {
            if ((i & 1) != 0) {
                exc = exception.error;
            }
            return exception.copy(exc);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.Exception getError() {
            return this.error;
        }

        public final Exception copy(java.lang.Exception error) {
            Intrinsics.checkNotNullParameter(error, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
            return new Exception(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Exception) && Intrinsics.areEqual(this.error, ((Exception) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Exception(error=" + this.error + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Exception(java.lang.Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(exc, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
            this.error = exc;
            Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Interaction Engage Exception => " + exc.getMessage(), exc);
        }

        public final java.lang.Exception getError() {
            return this.error;
        }
    }
}
