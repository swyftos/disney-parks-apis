package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005k0.m1;
import p005k0.o1;
import p005k0.p1;
import p005k0.r1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001b'\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B2\b\u0017\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u0002\u0010\u000bJ<\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u001b\b\u0002\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u0017\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u001b\b\u0002\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\tH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R/\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001b\u0010$\u0012\u0004\b%\u0010\u0003R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R*\u00102\u001a\u0004\u0018\u00010*8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b1\u0010\u0003\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00108\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010:\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u00103\u001a\u0004\b'\u00105\"\u0004\b9\u00107R\"\u0010<\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u00103\u001a\u0004\b+\u00105\"\u0004\b;\u00107¨\u0006="}, d2 = {"Landroidx/compose/foundation/lazy/layout/j;", "", "<init>", "()V", "Lk0/r1;", "prefetchScheduler", "Lkotlin/Function1;", "Lk0/m1;", "", "Lkotlin/ExtensionFunctionType;", "onNestedPrefetch", "(Lk0/r1;Lkotlin/jvm/functions/Function1;)V", "", "index", "Lx3/b;", "constraints", "Landroidx/compose/foundation/lazy/layout/j$c;", "onItemPremeasured", "Landroidx/compose/foundation/lazy/layout/j$b;", "g", "(IJLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/j$b;", "", "isHighPriority", "i", "(IJZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/j$b;", "", "Lk0/p1;", "b", "()Ljava/util/List;", "a", "Lk0/r1;", "f", "()Lk0/r1;", "setPrefetchScheduler$foundation_release", "(Lk0/r1;)V", "getPrefetchScheduler$foundation_release$annotations", "Lkotlin/jvm/functions/Function1;", "getOnNestedPrefetch$annotations", "Lk0/o1;", "c", "Lk0/o1;", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/v;", "d", "Landroidx/compose/foundation/lazy/layout/v;", "e", "()Landroidx/compose/foundation/lazy/layout/v;", "k", "(Landroidx/compose/foundation/lazy/layout/v;)V", "getPrefetchHandleProvider$foundation_release$annotations", "prefetchHandleProvider", "I", "getRealizedNestedPrefetchCount$foundation_release", "()I", "l", "(I)V", "realizedNestedPrefetchCount", "j", "idealNestedPrefetchCount", "setLastNumberOfNestedPrefetchItems$foundation_release", "lastNumberOfNestedPrefetchItems", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private r1 prefetchScheduler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super m1, Unit> onNestedPrefetch;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o1 prefetchMetrics;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v prefetchHandleProvider;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int realizedNestedPrefetchCount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int idealNestedPrefetchCount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int lastNumberOfNestedPrefetchItems;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/layout/j$a;", "Lk0/m1;", "", "nestedPrefetchItemCount", "<init>", "(Landroidx/compose/foundation/lazy/layout/j;I)V", "index", "", "a", "(I)V", "I", "b", "()I", "", "Lk0/p1;", "Ljava/util/List;", "_requests", "", "c", "()Ljava/util/List;", "requests", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int nestedPrefetchItemCount;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final List<p1> _requests = new ArrayList();

        public a(int i6) {
            this.nestedPrefetchItemCount = i6;
        }

        @Override // p005k0.m1
        public void a(int index) {
            v prefetchHandleProvider = j.this.getPrefetchHandleProvider();
            if (prefetchHandleProvider == null) {
                return;
            }
            this._requests.add(prefetchHandleProvider.d(index, j.this.prefetchMetrics));
        }

        @Override // p005k0.m1
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getNestedPrefetchItemCount() {
            return this.nestedPrefetchItemCount;
        }

        @NotNull
        public final List<p1> c() {
            return this._requests;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004\u0082\u0001\u0002\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/j$b;", "", "", "cancel", "()V", "d", "Landroidx/compose/foundation/lazy/layout/c;", "Landroidx/compose/foundation/lazy/layout/v$a;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        void cancel();

        void d();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/j$c;", "", "", "placeableIndex", "Lx3/r;", "c", "(I)J", "b", "()I", "placeablesCount", "Landroidx/compose/foundation/lazy/layout/v$a;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c {
        int b();

        long c(int placeableIndex);
    }

    public j() {
        this.prefetchMetrics = new o1();
        this.realizedNestedPrefetchCount = -1;
        this.idealNestedPrefetchCount = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b h(j jVar, int i6, long j6, Function1 function1, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            function1 = null;
        }
        return jVar.g(i6, j6, function1);
    }

    @NotNull
    public final List<p1> b() {
        Function1<? super m1, Unit> function1 = this.onNestedPrefetch;
        if (function1 == null) {
            return CollectionsKt.emptyList();
        }
        a aVar = new a(this.realizedNestedPrefetchCount);
        function1.invoke(aVar);
        List<p1> listC = aVar.c();
        this.lastNumberOfNestedPrefetchItems = listC.size();
        return listC;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getIdealNestedPrefetchCount() {
        return this.idealNestedPrefetchCount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getLastNumberOfNestedPrefetchItems() {
        return this.lastNumberOfNestedPrefetchItems;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final v getPrefetchHandleProvider() {
        return this.prefetchHandleProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final r1 getPrefetchScheduler() {
        return this.prefetchScheduler;
    }

    @NotNull
    public final b g(int index, long constraints, @Nullable Function1<? super c, Unit> onItemPremeasured) {
        return i(index, constraints, true, onItemPremeasured);
    }

    @NotNull
    public final b i(int index, long constraints, boolean isHighPriority, @Nullable Function1<? super c, Unit> onItemPremeasured) {
        b bVarH;
        v vVar = this.prefetchHandleProvider;
        return (vVar == null || (bVarH = vVar.h(index, constraints, this.prefetchMetrics, isHighPriority, onItemPremeasured)) == null) ? androidx.compose.foundation.lazy.layout.c.f4069a : bVarH;
    }

    public final void j(int i6) {
        this.idealNestedPrefetchCount = i6;
    }

    public final void k(@Nullable v vVar) {
        this.prefetchHandleProvider = vVar;
    }

    public final void l(int i6) {
        this.realizedNestedPrefetchCount = i6;
    }

    @Deprecated(message = "Please use overload without Prefetch Scheduler.")
    public j(@Nullable r1 r1Var, @Nullable Function1<? super m1, Unit> function1) {
        this();
        this.prefetchScheduler = r1Var;
        this.onNestedPrefetch = function1;
    }
}
