package androidx.p001lifecycle;

import com.baidu.location.LocationConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.d0;
import ln0.s0;
import p.a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \f2\u00020\u0001:\u0002%\"B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010,R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0016\u00101\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00100R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010&R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\t04j\b\u0012\u0004\u0012\u00020\t`58\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\t088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010<R$\u0010@\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010>\"\u0004\b?\u0010\r¨\u0006A"}, d2 = {"Landroidx/lifecycle/g0;", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/e0;", "provider", "", "enforceMainThread", "<init>", "(Landroidx/lifecycle/e0;Z)V", "(Landroidx/lifecycle/e0;)V", "Landroidx/lifecycle/u$b;", "next", "", "k", "(Landroidx/lifecycle/u$b;)V", "Landroidx/lifecycle/d0;", "observer", "f", "(Landroidx/lifecycle/d0;)Landroidx/lifecycle/u$b;", "l", "()V", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "m", "lifecycleOwner", "h", "e", "o", "", "methodName", "g", "(Ljava/lang/String;)V", "Landroidx/lifecycle/u$a;", "event", "i", "(Landroidx/lifecycle/u$a;)V", "a", "(Landroidx/lifecycle/d0;)V", "d", "b", "Z", "Lp/a;", "Landroidx/lifecycle/g0$b;", "c", "Lp/a;", "observerMap", "Landroidx/lifecycle/u$b;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "", "I", "addingObserverCounter", "handlingEvent", "newEventOccurred", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "parentStates", "Lln0/d0;", "j", "Lln0/d0;", "_currentStateFlow", "()Z", "isSynced", "()Landroidx/lifecycle/u$b;", "n", "currentState", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleRegistry.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleRegistry.jvm.kt\nandroidx/lifecycle/LifecycleRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,346:1\n1#2:347\n*E\n"})
public class g0 extends u {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean enforceMainThread;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a<d0, b> observerMap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private u.b state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final WeakReference<e0> lifecycleOwner;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int addingObserverCounter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean handlingEvent;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean newEventOccurred;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ArrayList<u.b> parentStates;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final d0<u.b> _currentStateFlow;

    /* JADX INFO: renamed from: androidx.lifecycle.g0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/lifecycle/g0$a;", "", "<init>", "()V", "Landroidx/lifecycle/e0;", "owner", "Landroidx/lifecycle/g0;", "a", "(Landroidx/lifecycle/e0;)Landroidx/lifecycle/g0;", "Landroidx/lifecycle/u$b;", "state1", "state2", "b", "(Landroidx/lifecycle/u$b;Landroidx/lifecycle/u$b;)Landroidx/lifecycle/u$b;", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final g0 a(e0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new g0(owner, false, null);
        }

        @JvmStatic
        public final u.b b(u.b state1, u.b state2) {
            Intrinsics.checkNotNullParameter(state1, "state1");
            return (state2 == null || state2.compareTo(state1) >= 0) ? state1 : state2;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/lifecycle/g0$b;", "", "Landroidx/lifecycle/d0;", "observer", "Landroidx/lifecycle/u$b;", "initialState", "<init>", "(Landroidx/lifecycle/d0;Landroidx/lifecycle/u$b;)V", "Landroidx/lifecycle/e0;", "owner", "Landroidx/lifecycle/u$a;", "event", "", "a", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "Landroidx/lifecycle/u$b;", "b", "()Landroidx/lifecycle/u$b;", "setState", "(Landroidx/lifecycle/u$b;)V", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/b0;", "getLifecycleObserver", "()Landroidx/lifecycle/b0;", "setLifecycleObserver", "(Landroidx/lifecycle/b0;)V", "lifecycleObserver", "lifecycle-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private u.b state;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private b0 lifecycleObserver;

        public b(d0 d0Var, u.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "initialState");
            Intrinsics.checkNotNull(d0Var);
            this.lifecycleObserver = l0.f(d0Var);
            this.state = bVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(e0 owner, u.a event) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(event, "event");
            u.b targetState = event.getTargetState();
            this.state = g0.INSTANCE.b(this.state, targetState);
            b0 b0Var = this.lifecycleObserver;
            Intrinsics.checkNotNull(owner);
            b0Var.onStateChanged(owner, event);
            this.state = targetState;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final u.b getState() {
            return this.state;
        }
    }

    public /* synthetic */ g0(e0 e0Var, boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(e0Var, z6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void e(e0 lifecycleOwner) throws NoWhenBranchMatchedException {
        Iterator<Map.Entry<d0, b>> itDescendingIterator = this.observerMap.descendingIterator();
        Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "descendingIterator(...)");
        while (itDescendingIterator.hasNext() && !this.newEventOccurred) {
            Map.Entry<d0, b> next = itDescendingIterator.next();
            Intrinsics.checkNotNull(next);
            d0 key = next.getKey();
            b value = next.getValue();
            while (value.getState().compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.contains(key)) {
                u.a aVarA = u.a.INSTANCE.a(value.getState());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + value.getState());
                }
                m(aVarA.getTargetState());
                value.a(lifecycleOwner, aVarA);
                l();
            }
        }
    }

    private final u.b f(d0 observer) {
        b value;
        Map.Entry<d0, b> entryI = this.observerMap.i(observer);
        u.b bVar = null;
        u.b state = (entryI == null || (value = entryI.getValue()) == null) ? null : value.getState();
        if (!this.parentStates.isEmpty()) {
            ArrayList<u.b> arrayList = this.parentStates;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        Companion companion = INSTANCE;
        return companion.b(companion.b(this.state, state), bVar);
    }

    private final void g(String methodName) {
        if (!this.enforceMainThread || j0.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + methodName + " must be called on the main thread").toString());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void h(e0 lifecycleOwner) throws NoWhenBranchMatchedException {
        p.b<d0, b>.d dVarD = this.observerMap.d();
        Intrinsics.checkNotNullExpressionValue(dVarD, "iteratorWithAdditions(...)");
        while (dVarD.hasNext() && !this.newEventOccurred) {
            Map.Entry next = dVarD.next();
            d0 d0Var = (d0) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.getState().compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.contains(d0Var)) {
                m(bVar.getState());
                u.a aVarC = u.a.INSTANCE.c(bVar.getState());
                if (aVarC == null) {
                    throw new IllegalStateException("no event up from " + bVar.getState());
                }
                bVar.a(lifecycleOwner, aVarC);
                l();
            }
        }
    }

    private final boolean j() {
        if (this.observerMap.size() == 0) {
            return true;
        }
        Map.Entry<d0, b> entryA = this.observerMap.a();
        Intrinsics.checkNotNull(entryA);
        u.b state = entryA.getValue().getState();
        Map.Entry<d0, b> entryE = this.observerMap.e();
        Intrinsics.checkNotNull(entryE);
        u.b state2 = entryE.getValue().getState();
        return state == state2 && this.state == state2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void k(u.b next) throws NoWhenBranchMatchedException {
        if (this.state == next) {
            return;
        }
        h0.a(this.lifecycleOwner.get(), this.state, next);
        this.state = next;
        if (this.handlingEvent || this.addingObserverCounter != 0) {
            this.newEventOccurred = true;
            return;
        }
        this.handlingEvent = true;
        o();
        this.handlingEvent = false;
        if (this.state == u.b.DESTROYED) {
            this.observerMap = new a<>();
        }
    }

    private final void l() {
        ArrayList<u.b> arrayList = this.parentStates;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void m(u.b state) {
        this.parentStates.add(state);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o() throws NoWhenBranchMatchedException {
        e0 e0Var = this.lifecycleOwner.get();
        if (e0Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.newEventOccurred = false;
            u.b bVar = this.state;
            Map.Entry<d0, b> entryA = this.observerMap.a();
            Intrinsics.checkNotNull(entryA);
            if (bVar.compareTo(entryA.getValue().getState()) < 0) {
                e(e0Var);
            }
            Map.Entry<d0, b> entryE = this.observerMap.e();
            if (!this.newEventOccurred && entryE != null && this.state.compareTo(entryE.getValue().getState()) > 0) {
                h(e0Var);
            }
        }
        this.newEventOccurred = false;
        this._currentStateFlow.setValue(getState());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // androidx.p001lifecycle.u
    public void a(d0 observer) throws NoWhenBranchMatchedException {
        e0 e0Var;
        Intrinsics.checkNotNullParameter(observer, "observer");
        g("addObserver");
        u.b bVar = this.state;
        u.b bVar2 = u.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = u.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (this.observerMap.g(observer, bVar3) == null && (e0Var = this.lifecycleOwner.get()) != null) {
            boolean z6 = this.addingObserverCounter != 0 || this.handlingEvent;
            u.b bVarF = f(observer);
            this.addingObserverCounter++;
            while (bVar3.getState().compareTo(bVarF) < 0 && this.observerMap.contains(observer)) {
                m(bVar3.getState());
                u.a aVarC = u.a.INSTANCE.c(bVar3.getState());
                if (aVarC == null) {
                    throw new IllegalStateException("no event up from " + bVar3.getState());
                }
                bVar3.a(e0Var, aVarC);
                l();
                bVarF = f(observer);
            }
            if (!z6) {
                o();
            }
            this.addingObserverCounter--;
        }
    }

    @Override // androidx.p001lifecycle.u
    /* JADX INFO: renamed from: b, reason: from getter */
    public u.b getState() {
        return this.state;
    }

    @Override // androidx.p001lifecycle.u
    public void d(d0 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        g("removeObserver");
        this.observerMap.h(observer);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void i(u.a event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        g("handleLifecycleEvent");
        k(event.getTargetState());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void n(u.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        g("setCurrentState");
        k(bVar);
    }

    private g0(e0 e0Var, boolean z6) {
        this.enforceMainThread = z6;
        this.observerMap = new a<>();
        u.b bVar = u.b.INITIALIZED;
        this.state = bVar;
        this.parentStates = new ArrayList<>();
        this.lifecycleOwner = new WeakReference<>(e0Var);
        this._currentStateFlow = s0.a(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g0(e0 e0Var) {
        this(e0Var, true);
        Intrinsics.checkNotNullParameter(e0Var, "provider");
    }
}
