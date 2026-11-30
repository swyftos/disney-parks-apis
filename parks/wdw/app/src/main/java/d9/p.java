package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002\f\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u00060\u0010R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Ld9/p;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Ld9/w;", "loadType", "Lpo0/i;", "Ld9/h1;", "c", "(Ld9/w;)Lpo0/i;", "viewportHint", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/w;Ld9/h1;)V", "d", "(Ld9/h1;)V", "Ld9/p$b;", "Ld9/p$b;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "Ld9/h1$a;", "b", "()Ld9/h1$a;", "lastAccessHint", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b state = new b();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, d2 = {"Ld9/p$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ld9/p;)V", "Ld9/h1;", "value", "a", "Ld9/h1;", "b", "()Ld9/h1;", "c", "(Ld9/h1;)V", "Lpo0/c0;", "Lpo0/c0;", "_flow", "Lpo0/i;", "()Lpo0/i;", "flow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private h1 value;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final po0.c0<h1> _flow = po0.j0.b(1, 0, oo0.a.DROP_OLDEST, 2, (Object) null);

        public a() {
        }

        @NotNull
        public final po0.i<h1> a() {
            return this._flow;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final h1 getValue() {
            return this.value;
        }

        public final void c(@Nullable h1 h1Var) {
            this.value = h1Var;
            if (h1Var != null) {
                this._flow.h(h1Var);
            }
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u000f\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042>\u0010\u000e\u001a:\u0012\u0017\u0012\u00150\u0007R\u00020\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0017\u0012\u00150\u0007R\u00020\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u000b\u001a\u00060\u0007R\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\f\u001a\u00060\u0007R\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R(\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0018\u0010\u001c\u001a\u00060\u0019j\u0002`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001fR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001f¨\u0006\""}, d2 = {"Ld9/p$b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ld9/p;)V", "Ld9/h1$a;", "accessHint", "Lkotlin/Function2;", "Ld9/p$a;", "Ld9/p;", "Lkotlin/ParameterName;", "name", "prepend", "append", ResidentOffersDataFactory.EMPTY_STRING, "block", "d", "(Ld9/h1$a;Lkotlin/jvm/functions/Function2;)V", "a", "Ld9/p$a;", "b", "<set-?>", "c", "Ld9/h1$a;", "()Ld9/h1$a;", "lastAccessHint", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/paging/internal/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Lpo0/i;", "Ld9/h1;", "()Lpo0/i;", "prependFlow", "appendFlow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHintHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HintHandler.kt\nandroidx/paging/HintHandler$State\n+ 2 Atomics.kt\nandroidx/paging/internal/AtomicsKt\n*L\n1#1,168:1\n54#2,6:169\n*S KotlinDebug\n*F\n+ 1 HintHandler.kt\nandroidx/paging/HintHandler$State\n*L\n118#1:169,6\n*E\n"})
    private final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final a prepend;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final a append;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private h1.a lastAccessHint;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final ReentrantLock lock = new ReentrantLock();

        public b() {
            this.prepend = p.this.new a();
            this.append = p.this.new a();
        }

        @NotNull
        public final po0.i<h1> a() {
            return this.append.a();
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final h1.a getLastAccessHint() {
            return this.lastAccessHint;
        }

        @NotNull
        public final po0.i<h1> c() {
            return this.prepend.a();
        }

        public final void d(@Nullable h1.a accessHint, @NotNull Function2<? super a, ? super a, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            ReentrantLock reentrantLock = this.lock;
            try {
                reentrantLock.lock();
                if (accessHint != null) {
                    this.lastAccessHint = accessHint;
                }
                block.invoke(this.prepend, this.append);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\n\u0010\u0002\u001a\u00060\u0000R\u00020\u00012\n\u0010\u0003\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ld9/p$a;", "Ld9/p;", "prependHint", "appendHint", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/p$a;Ld9/p$a;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function2<a, a, Unit> {
        final /* synthetic */ w l;
        final /* synthetic */ h1 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(w wVar, h1 h1Var) {
            super(2);
            this.l = wVar;
            this.p = h1Var;
        }

        public final void a(@NotNull a aVar, @NotNull a aVar2) {
            Intrinsics.checkNotNullParameter(aVar, "prependHint");
            Intrinsics.checkNotNullParameter(aVar2, "appendHint");
            if (this.l == w.PREPEND) {
                aVar.c(this.p);
            } else {
                aVar2.c(this.p);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((a) obj, (a) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\n\u0010\u0002\u001a\u00060\u0000R\u00020\u00012\n\u0010\u0003\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ld9/p$a;", "Ld9/p;", "prependHint", "appendHint", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/p$a;Ld9/p$a;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function2<a, a, Unit> {
        final /* synthetic */ h1 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(h1 h1Var) {
            super(2);
            this.l = h1Var;
        }

        public final void a(@NotNull a aVar, @NotNull a aVar2) {
            Intrinsics.checkNotNullParameter(aVar, "prependHint");
            Intrinsics.checkNotNullParameter(aVar2, "appendHint");
            if (q.a(this.l, aVar.getValue(), w.PREPEND)) {
                aVar.c(this.l);
            }
            if (q.a(this.l, aVar2.getValue(), w.APPEND)) {
                aVar2.c(this.l);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((a) obj, (a) obj2);
            return Unit.INSTANCE;
        }
    }

    public final void a(@NotNull w loadType, @NotNull h1 viewportHint) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        if (loadType == w.PREPEND || loadType == w.APPEND) {
            this.state.d(null, new d(loadType, viewportHint));
            return;
        }
        throw new IllegalArgumentException(("invalid load type for reset: " + loadType).toString());
    }

    @Nullable
    public final h1.a b() {
        return this.state.getLastAccessHint();
    }

    @NotNull
    public final po0.i<h1> c(@NotNull w loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i = c.a[loadType.ordinal()];
        if (i == 1) {
            return this.state.c();
        }
        if (i == 2) {
            return this.state.a();
        }
        throw new IllegalArgumentException("invalid load type for hints");
    }

    public final void d(@NotNull h1 viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        this.state.d(viewportHint instanceof h1.a ? (h1.a) viewportHint : null, new e(viewportHint));
    }
}
