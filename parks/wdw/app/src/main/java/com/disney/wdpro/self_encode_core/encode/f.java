package com.disney.wdpro.self_encode_core.encode;

import b80.ErrorModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/f;", "", "<init>", "()V", "b", "c", "a", "Lcom/disney/wdpro/self_encode_core/encode/f$a;", "Lcom/disney/wdpro/self_encode_core/encode/f$b;", "Lcom/disney/wdpro/self_encode_core/encode/f$c;", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class f {

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.f$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/f$a;", "Lcom/disney/wdpro/self_encode_core/encode/f;", "Lb80/b;", "error", "<init>", "(Lb80/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lb80/b;", "a", "()Lb80/b;", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error extends f {

        @NotNull
        private final ErrorModel error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull ErrorModel errorModel) {
            super(null);
            Intrinsics.checkNotNullParameter(errorModel, "error");
            this.error = errorModel;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ErrorModel getError() {
            return this.error;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(error=" + this.error + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/f$b;", "Lcom/disney/wdpro/self_encode_core/encode/f;", "<init>", "()V", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends f {

        @NotNull
        public static final b INSTANCE = new b();

        private b() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/f$c;", "Lcom/disney/wdpro/self_encode_core/encode/f;", "<init>", "()V", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends f {

        @NotNull
        public static final c INSTANCE = new c();

        private c() {
            super(null);
        }
    }

    public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private f() {
    }
}
