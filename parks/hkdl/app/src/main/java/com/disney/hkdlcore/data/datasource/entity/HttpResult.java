package com.disney.hkdlcore.data.datasource.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/entity/HttpResult;", "R", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "toString", C4Constants.LogDomain.DEFAULT, "Success", "Failure", "Lcom/disney/hkdlcore/data/datasource/entity/HttpResult$Failure;", "Lcom/disney/hkdlcore/data/datasource/entity/HttpResult$Success;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class HttpResult<R> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/entity/HttpResult$Failure;", "Lcom/disney/hkdlcore/data/datasource/entity/HttpResult;", C4Constants.LogDomain.DEFAULT, "exception", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "<init>", "(Lcom/disney/hkdlcore/data/datasource/entity/CustomError;)V", "getException", "()Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Failure extends HttpResult {
        public static final int $stable = 8;
        private final CustomError exception;

        public Failure(CustomError customError) {
            super(null);
            this.exception = customError;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, CustomError customError, int i, Object obj) {
            if ((i & 1) != 0) {
                customError = failure.exception;
            }
            return failure.copy(customError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CustomError getException() {
            return this.exception;
        }

        public final Failure copy(CustomError exception) {
            return new Failure(exception);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.exception, ((Failure) other).exception);
        }

        public final CustomError getException() {
            return this.exception;
        }

        public int hashCode() {
            CustomError customError = this.exception;
            if (customError == null) {
                return 0;
            }
            return customError.hashCode();
        }

        @Override // com.disney.hkdlcore.data.datasource.entity.HttpResult
        public String toString() {
            return "Failure(exception=" + this.exception + ")";
        }
    }

    public /* synthetic */ HttpResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public String toString() throws NoWhenBranchMatchedException {
        if (this instanceof Success) {
            return "Success[data=" + ((Success) this).getData() + "]";
        }
        if (!(this instanceof Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        return "Error[exception=" + ((Failure) this).getException() + "]";
    }

    private HttpResult() {
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B-\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000f\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005HÆ\u0003J<\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/entity/HttpResult$Success;", "T", "Lcom/disney/hkdlcore/data/datasource/entity/HttpResult;", MethodChannelParams.DATA, C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Object;Ljava/util/Map;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/util/Map;)Lcom/disney/hkdlcore/data/datasource/entity/HttpResult$Success;", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Success<T> extends HttpResult<T> {
        public static final int $stable = 8;
        private final T data;
        private final Map<String, List<String>> headers;

        /* JADX WARN: Multi-variable type inference failed */
        public Success(T t, Map<String, ? extends List<String>> map) {
            super(null);
            this.data = t;
            this.headers = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, Map map, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = success.data;
            }
            if ((i & 2) != 0) {
                map = success.headers;
            }
            return success.copy(obj, map);
        }

        public final T component1() {
            return this.data;
        }

        public final Map<String, List<String>> component2() {
            return this.headers;
        }

        public final Success<T> copy(T data, Map<String, ? extends List<String>> headers) {
            return new Success<>(data, headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.data, success.data) && Intrinsics.areEqual(this.headers, success.headers);
        }

        public final T getData() {
            return this.data;
        }

        public final Map<String, List<String>> getHeaders() {
            return this.headers;
        }

        public int hashCode() {
            T t = this.data;
            int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
            Map<String, List<String>> map = this.headers;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        @Override // com.disney.hkdlcore.data.datasource.entity.HttpResult
        public String toString() {
            return "Success(data=" + this.data + ", headers=" + this.headers + ")";
        }

        public /* synthetic */ Success(Object obj, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i & 2) != 0 ? null : map);
        }
    }
}
