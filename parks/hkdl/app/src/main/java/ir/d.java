package ir;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lir/d;", "", "<init>", "()V", "e", "h", "f", "c", "a", "b", "d", "g", "Lir/d$a;", "Lir/d$b;", "Lir/d$c;", "Lir/d$d;", "Lir/d$e;", "Lir/d$f;", "Lir/d$g;", "Lir/d$h;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class d {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lir/d$a;", "Lir/d;", "Lir/a;", "model", "Lir/a;", "a", "()Lir/a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends d {
        public final ir.a a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lir/d$b;", "Lir/d;", "Lcom/disney/wdpro/commons/adapter/g;", "model", "Lcom/disney/wdpro/commons/adapter/g;", "a", "()Lcom/disney/wdpro/commons/adapter/g;", "", "title", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends d {
        public final com.disney.wdpro.commons.adapter.g a() {
            throw null;
        }

        public final String b() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lir/d$c;", "Lir/d;", "Lcom/disney/wdpro/commons/adapter/g;", "model", "<init>", "(Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/commons/adapter/g;", "a", "()Lcom/disney/wdpro/commons/adapter/g;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends d {
        private final com.disney.wdpro.commons.adapter.g model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.disney.wdpro.commons.adapter.g gVar) {
            super(null);
            Intrinsics.checkNotNullParameter(gVar, "model");
            this.model = gVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final com.disney.wdpro.commons.adapter.g getModel() {
            return this.model;
        }
    }

    /* JADX INFO: renamed from: ir.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lir/d$d;", "Lir/d;", "Lcq/a;", "model", "Lcq/a;", "a", "()Lcq/a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0090d extends d {
        public final cq.a a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lir/d$e;", "Lir/d;", "Lir/c;", "model", "Lir/c;", "a", "()Lir/c;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends d {
        private final ir.c model;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ir.c getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lir/d$f;", "Lir/d;", "", "errorTitle", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "errorMessage", "a", "Lir/c;", "model", "Lir/c;", "c", "()Lir/c;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends d {
        public final String a() {
            throw null;
        }

        public final String b() {
            throw null;
        }

        public final ir.c c() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lir/d$g;", "Lir/d;", "", "idleTimeLimit", "I", "a", "()I", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g extends d {
        public final int a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lir/d$h;", "Lir/d;", "Lir/c;", "model", "Lir/c;", "a", "()Lir/c;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h extends d {
        public final ir.c a() {
            throw null;
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private d() {
    }
}
