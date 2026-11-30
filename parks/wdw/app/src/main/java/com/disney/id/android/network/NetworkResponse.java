package com.disney.id.android.network;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.error.InternalSDKError;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \b*\n\b\u0000\u0010\u0001 \u0001*\u00020\u0002*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00022\u00020\u0002:\u0003\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/network/NetworkResponse;", "T", C4Constants.LogDomain.DEFAULT, "U", "<init>", "()V", "Success", "Failure", "Companion", "Lcom/disney/id/android/network/NetworkResponse$Failure;", "Lcom/disney/id/android/network/NetworkResponse$Success;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class NetworkResponse<T, U> {
    public static final int $stable = 0;

    @NotNull
    public static final String TAG = "NetworkResponse";

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/network/NetworkResponse$Failure;", "Lcom/disney/id/android/network/NetworkResponse;", C4Constants.LogDomain.DEFAULT, "error", "Lcom/disney/id/android/error/InternalSDKError;", SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/Integer;)V", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/Integer;)Lcom/disney/id/android/network/NetworkResponse$Failure;", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Failure extends NetworkResponse {
        public static final int $stable = 0;

        @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
        @Nullable
        private final Integer code;

        @SerializedName("error")
        @NotNull
        private final InternalSDKError error;

        public /* synthetic */ Failure(InternalSDKError internalSDKError, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(internalSDKError, (i & 2) != 0 ? null : num);
        }

        public static /* synthetic */ Failure copy$default(Failure failure, InternalSDKError internalSDKError, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                internalSDKError = failure.error;
            }
            if ((i & 2) != 0) {
                num = failure.code;
            }
            return failure.copy(internalSDKError, num);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InternalSDKError getError() {
            return this.error;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCode() {
            return this.code;
        }

        @NotNull
        public final Failure copy(@NotNull InternalSDKError error, @Nullable Integer code) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failure(error, code);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.error, failure.error) && Intrinsics.areEqual(this.code, failure.code);
        }

        @Nullable
        public final Integer getCode() {
            return this.code;
        }

        @NotNull
        public final InternalSDKError getError() {
            return this.error;
        }

        public int hashCode() {
            int iHashCode = this.error.hashCode() * 31;
            Integer num = this.code;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Failure(error=" + this.error + ", code=" + this.code + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(@NotNull InternalSDKError internalSDKError, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(internalSDKError, "error");
            this.error = internalSDKError;
            this.code = num;
        }
    }

    public /* synthetic */ NetworkResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00040\u0003B/\u0012\u0006\u0010\u0005\u001a\u00028\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J@\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\nHÖ\u0001R\u0018\u0010\u0005\u001a\u00028\u00028\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/network/NetworkResponse$Success;", "T", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/network/NetworkResponse;", C4Constants.LogDomain.DEFAULT, "body", SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Object;Ljava/lang/Integer;Ljava/util/Map;)V", "getBody", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/lang/Integer;Ljava/util/Map;)Lcom/disney/id/android/network/NetworkResponse$Success;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Success<T> extends NetworkResponse {
        public static final int $stable = 8;

        @SerializedName("body")
        @NotNull
        private final T body;

        @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
        @Nullable
        private final Integer code;

        @SerializedName(C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS)
        @NotNull
        private final Map<String, String> headers;

        public /* synthetic */ Success(Object obj, Integer num, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, num, (i & 4) != 0 ? MapsKt.emptyMap() : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, Integer num, Map map, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = success.body;
            }
            if ((i & 2) != 0) {
                num = success.code;
            }
            if ((i & 4) != 0) {
                map = success.headers;
            }
            return success.copy(obj, num, map);
        }

        @NotNull
        public final T component1() {
            return this.body;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCode() {
            return this.code;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.headers;
        }

        @NotNull
        public final Success<T> copy(@NotNull T body, @Nullable Integer code, @NotNull Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(headers, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS);
            return new Success<>(body, code, headers);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.body, success.body) && Intrinsics.areEqual(this.code, success.code) && Intrinsics.areEqual(this.headers, success.headers);
        }

        @NotNull
        public final T getBody() {
            return this.body;
        }

        @Nullable
        public final Integer getCode() {
            return this.code;
        }

        @NotNull
        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public int hashCode() {
            int iHashCode = this.body.hashCode() * 31;
            Integer num = this.code;
            return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.headers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(body=" + this.body + ", code=" + this.code + ", headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull T t, @Nullable Integer num, @NotNull Map<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(t, "body");
            Intrinsics.checkNotNullParameter(map, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS);
            this.body = t;
            this.code = num;
            this.headers = map;
        }
    }

    private NetworkResponse() {
    }
}
