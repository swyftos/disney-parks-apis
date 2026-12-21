package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.util.ConsentTokenData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConsentTokenResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", "", "<init>", "()V", "Success", "NetworkError", "HttpError", "InvalidResponseError", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult$HttpError;", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult$InvalidResponseError;", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult$NetworkError;", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult$Success;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class ConsentTokenResult {
    public static final int $stable = 0;

    public /* synthetic */ ConsentTokenResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ConsentTokenResult() {
    }

    /* JADX INFO: compiled from: ConsentTokenResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult$Success;", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", "data", "Lcom/go/disney/disneycruise/util/ConsentTokenData;", "<init>", "(Lcom/go/disney/disneycruise/util/ConsentTokenData;)V", "getData", "()Lcom/go/disney/disneycruise/util/ConsentTokenData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Success extends ConsentTokenResult {
        public static final int $stable = ConsentTokenData.$stable;
        private final ConsentTokenData data;

        public static /* synthetic */ Success copy$default(Success success, ConsentTokenData consentTokenData, int i, Object obj) {
            if ((i & 1) != 0) {
                consentTokenData = success.data;
            }
            return success.copy(consentTokenData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConsentTokenData getData() {
            return this.data;
        }

        public final Success copy(ConsentTokenData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Success(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(ConsentTokenData consentTokenData) {
            super(null);
            Intrinsics.checkNotNullParameter(consentTokenData, "data");
            this.data = consentTokenData;
        }

        public final ConsentTokenData getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: ConsentTokenResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult$NetworkError;", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class NetworkError extends ConsentTokenResult {
        public static final int $stable = 8;
        private final Throwable cause;

        public static /* synthetic */ NetworkError copy$default(NetworkError networkError, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                th = networkError.cause;
            }
            return networkError.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        public final NetworkError copy(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new NetworkError(cause);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NetworkError) && Intrinsics.areEqual(this.cause, ((NetworkError) other).cause);
        }

        public int hashCode() {
            return this.cause.hashCode();
        }

        public String toString() {
            return "NetworkError(cause=" + this.cause + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkError(Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "cause");
            this.cause = th;
        }

        public final Throwable getCause() {
            return this.cause;
        }
    }

    /* JADX INFO: compiled from: ConsentTokenResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult$HttpError;", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", "statusCode", "", "message", "", "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HttpError extends ConsentTokenResult {
        public static final int $stable = 0;
        private final String message;
        private final int statusCode;

        public static /* synthetic */ HttpError copy$default(HttpError httpError, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = httpError.statusCode;
            }
            if ((i2 & 2) != 0) {
                str = httpError.message;
            }
            return httpError.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStatusCode() {
            return this.statusCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final HttpError copy(int statusCode, String message) {
            return new HttpError(statusCode, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HttpError)) {
                return false;
            }
            HttpError httpError = (HttpError) other;
            return this.statusCode == httpError.statusCode && Intrinsics.areEqual(this.message, httpError.message);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.statusCode) * 31;
            String str = this.message;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "HttpError(statusCode=" + this.statusCode + ", message=" + this.message + ")";
        }

        public HttpError(int i, String str) {
            super(null);
            this.statusCode = i;
            this.message = str;
        }

        public /* synthetic */ HttpError(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : str);
        }

        public final String getMessage() {
            return this.message;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }
    }

    /* JADX INFO: compiled from: ConsentTokenResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult$InvalidResponseError;", "Lcom/go/disney/disneycruise/athome/ewcs/ConsentTokenResult;", AnalyticsConstants.REASON_EVENT_ATTRIBUTE, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class InvalidResponseError extends ConsentTokenResult {
        public static final int $stable = 0;
        private final String reason;

        public static /* synthetic */ InvalidResponseError copy$default(InvalidResponseError invalidResponseError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invalidResponseError.reason;
            }
            return invalidResponseError.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final InvalidResponseError copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, AnalyticsConstants.REASON_EVENT_ATTRIBUTE);
            return new InvalidResponseError(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InvalidResponseError) && Intrinsics.areEqual(this.reason, ((InvalidResponseError) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "InvalidResponseError(reason=" + this.reason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidResponseError(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, AnalyticsConstants.REASON_EVENT_ATTRIBUTE);
            this.reason = str;
        }

        public final String getReason() {
            return this.reason;
        }
    }
}
