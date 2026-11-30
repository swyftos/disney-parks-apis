package com.disney.wdpro.park.dashboard;

import android.os.Handler;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0010B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00040\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/park/dashboard/x0;", "Lcom/disney/wdpro/park/dashboard/k;", "Landroid/os/Handler;", "handler", "", "Lcom/disney/wdpro/support/dashboard/CardSource;", "sources", "Lcom/disney/wdpro/park/dashboard/h;", "cache", "Lcom/disney/wdpro/park/dashboard/f;", "refresher", "<init>", "(Landroid/os/Handler;Ljava/util/List;Lcom/disney/wdpro/park/dashboard/h;Lcom/disney/wdpro/park/dashboard/f;)V", "Lcom/disney/wdpro/support/dashboard/Constraints;", "new", "", "a", "(Lcom/disney/wdpro/support/dashboard/Constraints;)V", "c", "()V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "getAll", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/dashboard/p0;", "d", "b", "Landroid/os/Handler;", "Ljava/util/List;", "Lcom/disney/wdpro/park/dashboard/h;", "Lcom/disney/wdpro/park/dashboard/f;", "", "sequenceNumber", "J", "Landroidx/lifecycle/r0;", "loadState", "Landroidx/lifecycle/r0;", "Ljava/util/concurrent/atomic/AtomicInteger;", "taskCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashboardProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardProvider.kt\ncom/disney/wdpro/park/dashboard/SourcesImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,323:1\n1869#2,2:324\n1869#2,2:326\n1869#2,2:328\n*S KotlinDebug\n*F\n+ 1 DashboardProvider.kt\ncom/disney/wdpro/park/dashboard/SourcesImpl\n*L\n274#1:324,2\n250#1:326,2\n263#1:328,2\n*E\n"})
public final class x0 implements k {
    public static final int $stable = 8;

    @NotNull
    private final h cache;

    @NotNull
    private final Handler handler;

    @NotNull
    private final androidx.lifecycle.r0<p0> loadState;

    @NotNull
    private final f refresher;
    private long sequenceNumber;

    @NotNull
    private final List<CardSource> sources;

    @NotNull
    private AtomicInteger taskCount;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/dashboard/x0$a;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "Lcom/disney/wdpro/park/dashboard/h;", "cache", "", "seq", "<init>", "(Lcom/disney/wdpro/park/dashboard/x0;Lcom/disney/wdpro/park/dashboard/h;J)V", "Lcom/disney/wdpro/support/dashboard/CardItem;", "item", "", "upsert", "(Lcom/disney/wdpro/support/dashboard/CardItem;)V", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "id", "delete", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;)V", "", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/park/dashboard/h;", "J", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class a implements CardsWriter {

        @NotNull
        private final h cache;
        private final long seq;
        final /* synthetic */ x0 this$0;

        public a(@NotNull x0 x0Var, h hVar, long j) {
            Intrinsics.checkNotNullParameter(hVar, "cache");
            this.this$0 = x0Var;
            this.cache = hVar;
            this.seq = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(a aVar, x0 x0Var, CardItem.Module module) {
            if (aVar.seq != x0Var.sequenceNumber) {
                return;
            }
            aVar.cache.a(module);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(a aVar, x0 x0Var, String str) {
            if (aVar.seq != x0Var.sequenceNumber) {
                return;
            }
            aVar.cache.remove(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(a aVar, x0 x0Var, CardItem cardItem) {
            if (aVar.seq != x0Var.sequenceNumber) {
                return;
            }
            aVar.cache.upsert(cardItem);
        }

        public void delete(@NotNull final CardItem.Module id) {
            Intrinsics.checkNotNullParameter(id, "id");
            Handler handler = this.this$0.handler;
            final x0 x0Var = this.this$0;
            handler.post(new Runnable() { // from class: com.disney.wdpro.park.dashboard.u0
                @Override // java.lang.Runnable
                public final void run() {
                    x0.a.d(this.a, x0Var, id);
                }
            });
        }

        public void upsert(@NotNull final CardItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Handler handler = this.this$0.handler;
            final x0 x0Var = this.this$0;
            handler.post(new Runnable() { // from class: com.disney.wdpro.park.dashboard.w0
                @Override // java.lang.Runnable
                public final void run() {
                    x0.a.f(this.a, x0Var, item);
                }
            });
        }

        public void delete(@NotNull final String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            Handler handler = this.this$0.handler;
            final x0 x0Var = this.this$0;
            handler.post(new Runnable() { // from class: com.disney.wdpro.park.dashboard.v0
                @Override // java.lang.Runnable
                public final void run() {
                    x0.a.e(this.a, x0Var, id);
                }
            });
        }
    }

    public x0(@NotNull Handler handler, @NotNull List<? extends CardSource> list, @NotNull h hVar, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(list, "sources");
        Intrinsics.checkNotNullParameter(hVar, "cache");
        Intrinsics.checkNotNullParameter(fVar, "refresher");
        this.handler = handler;
        this.sources = list;
        this.cache = hVar;
        this.refresher = fVar;
        androidx.lifecycle.r0<p0> r0Var = new androidx.lifecycle.r0<>();
        r0Var.setValue(p0.INITIALIZED);
        this.loadState = r0Var;
        this.taskCount = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(final x0 x0Var, Constraints constraints) {
        x0Var.sequenceNumber++;
        Iterator<T> it = x0Var.sources.iterator();
        while (it.hasNext()) {
            x0Var.refresher.a((CardSource) it.next(), new a(x0Var, x0Var.cache, x0Var.sequenceNumber), constraints, new Function0() { // from class: com.disney.wdpro.park.dashboard.t0
                public final Object invoke() {
                    return x0.k(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(x0 x0Var) {
        if (x0Var.taskCount.decrementAndGet() == 0) {
            x0Var.loadState.postValue(p0.COMPLETE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(x0 x0Var) {
        Iterator<T> it = x0Var.sources.iterator();
        while (it.hasNext()) {
            ((CardSource) it.next()).onStopRefresh();
        }
    }

    @Override // com.disney.wdpro.park.dashboard.k
    public void a(@NotNull final Constraints constraints) {
        Intrinsics.checkNotNullParameter(constraints, "new");
        this.taskCount.getAndAdd(this.sources.size());
        this.loadState.setValue(p0.LOADING);
        this.handler.post(new Runnable() { // from class: com.disney.wdpro.park.dashboard.s0
            @Override // java.lang.Runnable
            public final void run() {
                x0.j(this.a, constraints);
            }
        });
    }

    @Override // com.disney.wdpro.park.dashboard.k
    public void b() {
        Iterator it = CollectionsKt.listOf(new CardItem.Module[]{CardItem.Module.NEXT_PLAN, CardItem.Module.OFFER_LOB_1, CardItem.Module.OFFER_LOB_2, CardItem.Module.RESORT_RESERVATION}).iterator();
        while (it.hasNext()) {
            this.cache.a((CardItem.Module) it.next());
        }
    }

    @Override // com.disney.wdpro.park.dashboard.k
    public void c() {
        this.handler.post(new Runnable() { // from class: com.disney.wdpro.park.dashboard.r0
            @Override // java.lang.Runnable
            public final void run() {
                x0.l(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.park.dashboard.k
    @NotNull
    public androidx.lifecycle.m0<p0> d() {
        return this.loadState;
    }

    @Override // com.disney.wdpro.park.dashboard.k
    @NotNull
    public androidx.lifecycle.m0<List<CardItem>> getAll() {
        return this.cache.getAll();
    }
}
