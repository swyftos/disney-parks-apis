package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkResponse.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u0002*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00022\u00020\u0002:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/network/NetworkResponse;", "T", "", CoreConstants.Wrapper.Type.UNITY, "<init>", "()V", "Success", "Failure", "Lcom/disney/id/android/network/NetworkResponse$Failure;", "Lcom/disney/id/android/network/NetworkResponse$Success;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class NetworkResponse<T, U> {
    public static final int $stable = 0;

    public /* synthetic */ NetworkResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private NetworkResponse() {
    }

    /* JADX INFO: compiled from: NetworkResponse.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00040\u0003B\u0019\u0012\u0006\u0010\u0005\u001a\u00028\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0005\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/network/NetworkResponse$Success;", "T", "", "Lcom/disney/id/android/network/NetworkResponse;", "", "body", "code", "", "<init>", "(Ljava/lang/Object;Ljava/lang/Integer;)V", "getBody", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Integer;)Lcom/disney/id/android/network/NetworkResponse$Success;", "equals", "", "other", "hashCode", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Success<T> extends NetworkResponse {
        public static final int $stable = 0;
        private final T body;
        private final Integer code;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, Integer num, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = success.body;
            }
            if ((i & 2) != 0) {
                num = success.code;
            }
            return success.copy(obj, num);
        }

        public final T component1() {
            return this.body;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCode() {
            return this.code;
        }

        public final Success<T> copy(T body, Integer code) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new Success<>(body, code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.body, success.body) && Intrinsics.areEqual(this.code, success.code);
        }

        public int hashCode() {
            int iHashCode = this.body.hashCode() * 31;
            Integer num = this.code;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "Success(body=" + this.body + ", code=" + this.code + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(T t, Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(t, "body");
            this.body = t;
            this.code = num;
        }

        public final T getBody() {
            return this.body;
        }

        public final Integer getCode() {
            return this.code;
        }
    }

    /* JADX INFO: compiled from: NetworkResponse.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/network/NetworkResponse$Failure;", "Lcom/disney/id/android/network/NetworkResponse;", "", "error", "Lcom/disney/id/android/error/InternalSDKError;", "code", "", "<init>", "(Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/Integer;)V", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/Integer;)Lcom/disney/id/android/network/NetworkResponse$Failure;", "equals", "", "other", "", "hashCode", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Failure extends NetworkResponse {
        public static final int $stable = 0;
        private final Integer code;
        private final InternalSDKError error;

        public static /* synthetic */ Failure copy$default(Failure failure, InternalSDKError internalSDKError, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                internalSDKError = failure.error;
            }
            if ((i & 2) != 0) {
                num = failure.code;
            }
            return failure.copy(internalSDKError, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InternalSDKError getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCode() {
            return this.code;
        }

        public final Failure copy(InternalSDKError error, Integer code) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(error, code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.error, failure.error) && Intrinsics.areEqual(this.code, failure.code);
        }

        public int hashCode() {
            int iHashCode = this.error.hashCode() * 31;
            Integer num = this.code;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "Failure(error=" + this.error + ", code=" + this.code + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(InternalSDKError internalSDKError, Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(internalSDKError, "error");
            this.error = internalSDKError;
            this.code = num;
        }

        public /* synthetic */ Failure(InternalSDKError internalSDKError, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(internalSDKError, (i & 2) != 0 ? null : num);
        }

        public final Integer getCode() {
            return this.code;
        }

        public final InternalSDKError getError() {
            return this.error;
        }
    }
}
