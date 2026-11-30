package com.disney.hkdlcore.models.bases;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/disney/hkdlcore/models/bases/S3APIResponse;", "T", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "toString", C4Constants.LogDomain.DEFAULT, "Success", "NotModified", "Error", "Lcom/disney/hkdlcore/models/bases/S3APIResponse$Error;", "Lcom/disney/hkdlcore/models/bases/S3APIResponse$NotModified;", "Lcom/disney/hkdlcore/models/bases/S3APIResponse$Success;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class S3APIResponse<T> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlcore/models/bases/S3APIResponse$Error;", "Lcom/disney/hkdlcore/models/bases/S3APIResponse;", C4Constants.LogDomain.DEFAULT, "error", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Error extends S3APIResponse {
        public static final int $stable = 8;
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(th, "error");
            this.error = th;
        }

        public final Throwable getError() {
            return this.error;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/hkdlcore/models/bases/S3APIResponse$NotModified;", "Lcom/disney/hkdlcore/models/bases/S3APIResponse;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class NotModified extends S3APIResponse {
        public static final int $stable = 0;

        public NotModified() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/hkdlcore/models/bases/S3APIResponse$Success;", "T", "Lcom/disney/hkdlcore/models/bases/S3APIResponse;", MethodChannelParams.DATA, "lastModified", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getLastModified", "()Ljava/lang/String;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Success<T> extends S3APIResponse<T> {
        public static final int $stable = 0;
        private final T data;
        private final String lastModified;

        public Success(T t, String str) {
            super(null);
            this.data = t;
            this.lastModified = str;
        }

        public final T getData() {
            return this.data;
        }

        public final String getLastModified() {
            return this.lastModified;
        }
    }

    public /* synthetic */ S3APIResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public String toString() throws NoWhenBranchMatchedException {
        if (this instanceof Success) {
            return String.valueOf(((Success) this).getData());
        }
        if (this instanceof Error) {
            return ((Error) this).getError().toString();
        }
        if (this instanceof NotModified) {
            return "Not Modified";
        }
        throw new NoWhenBranchMatchedException();
    }

    private S3APIResponse() {
    }
}
