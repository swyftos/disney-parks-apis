package androidx.view;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/lifecycle/w;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/lifecycle/u;", "lifecycle", "Landroidx/lifecycle/u$b;", "minState", "Landroidx/lifecycle/l;", "dispatchQueue", "Lkotlinx/coroutines/f2;", "parentJob", "<init>", "(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;Landroidx/lifecycle/l;Lkotlinx/coroutines/f2;)V", ResidentOffersDataFactory.EMPTY_STRING, "b", "()V", "a", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/u$b;", "c", "Landroidx/lifecycle/l;", "Landroidx/lifecycle/b0;", "d", "Landroidx/lifecycle/b0;", "observer", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleController.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleController.jvm.kt\nandroidx/lifecycle/LifecycleController\n*L\n1#1,69:1\n55#1,3:70\n55#1,3:73\n*S KotlinDebug\n*F\n+ 1 LifecycleController.jvm.kt\nandroidx/lifecycle/LifecycleController\n*L\n47#1:70,3\n34#1:73,3\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final u lifecycle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final u.b minState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final l dispatchQueue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b0 observer;

    public w(@NotNull u uVar, @NotNull u.b bVar, @NotNull l lVar, @NotNull final f2 f2Var) {
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        Intrinsics.checkNotNullParameter(bVar, "minState");
        Intrinsics.checkNotNullParameter(lVar, "dispatchQueue");
        Intrinsics.checkNotNullParameter(f2Var, "parentJob");
        this.lifecycle = uVar;
        this.minState = bVar;
        this.dispatchQueue = lVar;
        b0 b0Var = new b0() { // from class: androidx.lifecycle.v
            @Override // androidx.view.b0
            public final void onStateChanged(e0 e0Var, u.a aVar) {
                w.c(this.a, f2Var, e0Var, aVar);
            }
        };
        this.observer = b0Var;
        if (uVar.getState() != u.b.DESTROYED) {
            uVar.a(b0Var);
        } else {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(w wVar, f2 f2Var, e0 e0Var, u.a aVar) {
        Intrinsics.checkNotNullParameter(e0Var, "source");
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        if (e0Var.getLifecycle().getState() == u.b.DESTROYED) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            wVar.b();
        } else if (e0Var.getLifecycle().getState().compareTo(wVar.minState) < 0) {
            wVar.dispatchQueue.h();
        } else {
            wVar.dispatchQueue.i();
        }
    }

    public final void b() {
        this.lifecycle.d(this.observer);
        this.dispatchQueue.g();
    }
}
