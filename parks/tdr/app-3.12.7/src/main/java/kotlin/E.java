package kotlin;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import p012ab.f;
import p012ab.p;
import p012ab.x;
import p012ab.z;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: NavigatorState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\"\u0010'\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001b0(8\u0006¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b\u001c\u0010*R#\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f0(8\u0006¢\u0006\f\n\u0004\b\u0014\u0010)\u001a\u0004\b \u0010*¨\u0006-"}, d2 = {"LN1/E;", "", "<init>", "()V", "LN1/j;", "backStackEntry", "Lza/G;", "h", "(LN1/j;)V", "LN1/r;", "destination", "Landroid/os/Bundle;", "arguments", "a", "(LN1/r;Landroid/os/Bundle;)LN1/j;", "popUpTo", "", "saveState", "g", "(LN1/j;Z)V", "f", "entry", "e", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "backStackLock", "Lab/p;", "", "b", "Lab/p;", "_backStack", "", "c", "_transitionsInProgress", "d", "Z", "()Z", "i", "(Z)V", "isNavigating", "Lab/x;", "Lab/x;", "()Lab/x;", "backStack", "transitionsInProgress", "navigation-common_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ReentrantLock backStackLock = new ReentrantLock(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<List<j>> _backStack;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p<Set<j>> _transitionsInProgress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isNavigating;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final x<List<j>> backStack;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final x<Set<j>> transitionsInProgress;

    public E() {
        p<List<j>> pVarA = z.a(C4423q.k());
        this._backStack = pVarA;
        p<Set<j>> pVarA2 = z.a(U.d());
        this._transitionsInProgress = pVarA2;
        this.backStack = f.b(pVarA);
        this.transitionsInProgress = f.b(pVarA2);
    }

    public abstract j a(r destination, Bundle arguments);

    public final x<List<j>> b() {
        return this.backStack;
    }

    public final x<Set<j>> c() {
        return this.transitionsInProgress;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsNavigating() {
        return this.isNavigating;
    }

    public void e(j entry) {
        C4448t.f(entry, "entry");
        p<Set<j>> pVar = this._transitionsInProgress;
        pVar.setValue(U.i(pVar.getValue(), entry));
    }

    public void f(j backStackEntry) {
        C4448t.f(backStackEntry, "backStackEntry");
        p<List<j>> pVar = this._backStack;
        pVar.setValue(C4423q.K0(C4423q.G0(pVar.getValue(), C4423q.x0(this._backStack.getValue())), backStackEntry));
    }

    public void g(j popUpTo, boolean saveState) {
        C4448t.f(popUpTo, "popUpTo");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            p<List<j>> pVar = this._backStack;
            List<j> value = pVar.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (C4448t.a((j) obj, popUpTo)) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            pVar.setValue(arrayList);
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void h(j backStackEntry) {
        C4448t.f(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            p<List<j>> pVar = this._backStack;
            pVar.setValue(C4423q.K0(pVar.getValue(), backStackEntry));
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void i(boolean z10) {
        this.isNavigating = z10;
    }
}
