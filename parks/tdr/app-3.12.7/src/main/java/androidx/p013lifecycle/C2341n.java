package androidx.p013lifecycle;

import android.annotation.SuppressLint;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p105i.c;
import p118j.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LifecycleRegistry.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \f2\u00020\u0001:\u0002\"%B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010)R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010&R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\t03j\b\u0012\u0004\u0012\u00020\t`48\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00108R$\u0010<\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010:\"\u0004\b;\u0010\r¨\u0006="}, d2 = {"Landroidx/lifecycle/n;", "Landroidx/lifecycle/h;", "Landroidx/lifecycle/m;", "provider", "", "enforceMainThread", "<init>", "(Landroidx/lifecycle/m;Z)V", "(Landroidx/lifecycle/m;)V", "Landroidx/lifecycle/h$b;", "next", "Lza/G;", "j", "(Landroidx/lifecycle/h$b;)V", "Landroidx/lifecycle/l;", "observer", "e", "(Landroidx/lifecycle/l;)Landroidx/lifecycle/h$b;", "k", "()V", "state", "l", "lifecycleOwner", "g", "d", "n", "", "methodName", "f", "(Ljava/lang/String;)V", "Landroidx/lifecycle/h$a;", "event", "h", "(Landroidx/lifecycle/h$a;)V", "a", "(Landroidx/lifecycle/l;)V", "c", "b", "Z", "Lj/a;", "Landroidx/lifecycle/n$b;", "Lj/a;", "observerMap", "Landroidx/lifecycle/h$b;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "", "I", "addingObserverCounter", "handlingEvent", "newEventOccurred", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "i", "Ljava/util/ArrayList;", "parentStates", "()Z", "isSynced", "()Landroidx/lifecycle/h$b;", "m", "currentState", "lifecycle-runtime_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public class C2341n extends AbstractC2335h {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean enforceMainThread;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a<InterfaceC2339l, b> observerMap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AbstractC2335h.b state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final WeakReference<InterfaceC2340m> lifecycleOwner;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int addingObserverCounter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean handlingEvent;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean newEventOccurred;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ArrayList<AbstractC2335h.b> parentStates;

    /* JADX INFO: renamed from: androidx.lifecycle.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LifecycleRegistry.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/n$a;", "", "<init>", "()V", "Landroidx/lifecycle/h$b;", "state1", "state2", "a", "(Landroidx/lifecycle/h$b;Landroidx/lifecycle/h$b;)Landroidx/lifecycle/h$b;", "lifecycle-runtime_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final AbstractC2335h.b a(AbstractC2335h.b state1, AbstractC2335h.b state2) {
            C4448t.f(state1, "state1");
            return (state2 == null || state2.compareTo(state1) >= 0) ? state1 : state2;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.n$b */
    /* JADX INFO: compiled from: LifecycleRegistry.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/lifecycle/n$b;", "", "Landroidx/lifecycle/l;", "observer", "Landroidx/lifecycle/h$b;", "initialState", "<init>", "(Landroidx/lifecycle/l;Landroidx/lifecycle/h$b;)V", "Landroidx/lifecycle/m;", "owner", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "a", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V", "Landroidx/lifecycle/h$b;", "b", "()Landroidx/lifecycle/h$b;", "setState", "(Landroidx/lifecycle/h$b;)V", "state", "Landroidx/lifecycle/k;", "Landroidx/lifecycle/k;", "getLifecycleObserver", "()Landroidx/lifecycle/k;", "setLifecycleObserver", "(Landroidx/lifecycle/k;)V", "lifecycleObserver", "lifecycle-runtime_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private AbstractC2335h.b state;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private InterfaceC2338k lifecycleObserver;

        public b(InterfaceC2339l interfaceC2339l, AbstractC2335h.b initialState) {
            C4448t.f(initialState, "initialState");
            C4448t.c(interfaceC2339l);
            this.lifecycleObserver = q.f(interfaceC2339l);
            this.state = initialState;
        }

        public final void a(InterfaceC2340m owner, AbstractC2335h.a event) {
            C4448t.f(event, "event");
            AbstractC2335h.b bVarB = event.b();
            this.state = C2341n.INSTANCE.a(this.state, bVarB);
            InterfaceC2338k interfaceC2338k = this.lifecycleObserver;
            C4448t.c(owner);
            interfaceC2338k.h(owner, event);
            this.state = bVarB;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final AbstractC2335h.b getState() {
            return this.state;
        }
    }

    private C2341n(InterfaceC2340m interfaceC2340m, boolean z10) {
        this.enforceMainThread = z10;
        this.observerMap = new a<>();
        this.state = AbstractC2335h.b.INITIALIZED;
        this.parentStates = new ArrayList<>();
        this.lifecycleOwner = new WeakReference<>(interfaceC2340m);
    }

    private final void d(InterfaceC2340m lifecycleOwner) {
        Iterator<Map.Entry<InterfaceC2339l, b>> itDescendingIterator = this.observerMap.descendingIterator();
        C4448t.e(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.newEventOccurred) {
            Map.Entry<InterfaceC2339l, b> next = itDescendingIterator.next();
            C4448t.e(next, "next()");
            InterfaceC2339l key = next.getKey();
            b value = next.getValue();
            while (value.getState().compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.contains(key)) {
                AbstractC2335h.a aVarA = AbstractC2335h.a.INSTANCE.a(value.getState());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + value.getState());
                }
                l(aVarA.b());
                value.a(lifecycleOwner, aVarA);
                k();
            }
        }
    }

    private final AbstractC2335h.b e(InterfaceC2339l observer) {
        b value;
        Map.Entry<InterfaceC2339l, b> entryN = this.observerMap.n(observer);
        AbstractC2335h.b bVar = null;
        AbstractC2335h.b state = (entryN == null || (value = entryN.getValue()) == null) ? null : value.getState();
        if (!this.parentStates.isEmpty()) {
            ArrayList<AbstractC2335h.b> arrayList = this.parentStates;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        Companion companion = INSTANCE;
        return companion.a(companion.a(this.state, state), bVar);
    }

    @SuppressLint({"RestrictedApi"})
    private final void f(String methodName) {
        if (!this.enforceMainThread || c.h().c()) {
            return;
        }
        throw new IllegalStateException(("Method " + methodName + " must be called on the main thread").toString());
    }

    private final void g(InterfaceC2340m lifecycleOwner) {
        p118j.b<InterfaceC2339l, b>.d dVarG = this.observerMap.g();
        C4448t.e(dVarG, "observerMap.iteratorWithAdditions()");
        while (dVarG.hasNext() && !this.newEventOccurred) {
            Map.Entry next = dVarG.next();
            InterfaceC2339l interfaceC2339l = (InterfaceC2339l) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.getState().compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.contains(interfaceC2339l)) {
                l(bVar.getState());
                AbstractC2335h.a aVarB = AbstractC2335h.a.INSTANCE.b(bVar.getState());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.getState());
                }
                bVar.a(lifecycleOwner, aVarB);
                k();
            }
        }
    }

    private final boolean i() {
        if (this.observerMap.size() == 0) {
            return true;
        }
        Map.Entry<InterfaceC2339l, b> entryA = this.observerMap.a();
        C4448t.c(entryA);
        AbstractC2335h.b state = entryA.getValue().getState();
        Map.Entry<InterfaceC2339l, b> entryH = this.observerMap.h();
        C4448t.c(entryH);
        AbstractC2335h.b state2 = entryH.getValue().getState();
        return state == state2 && this.state == state2;
    }

    private final void j(AbstractC2335h.b next) {
        AbstractC2335h.b bVar = this.state;
        if (bVar == next) {
            return;
        }
        if (bVar == AbstractC2335h.b.INITIALIZED && next == AbstractC2335h.b.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.state + " in component " + this.lifecycleOwner.get()).toString());
        }
        this.state = next;
        if (this.handlingEvent || this.addingObserverCounter != 0) {
            this.newEventOccurred = true;
            return;
        }
        this.handlingEvent = true;
        n();
        this.handlingEvent = false;
        if (this.state == AbstractC2335h.b.DESTROYED) {
            this.observerMap = new a<>();
        }
    }

    private final void k() {
        ArrayList<AbstractC2335h.b> arrayList = this.parentStates;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void l(AbstractC2335h.b state) {
        this.parentStates.add(state);
    }

    private final void n() {
        InterfaceC2340m interfaceC2340m = this.lifecycleOwner.get();
        if (interfaceC2340m == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.newEventOccurred = false;
            AbstractC2335h.b bVar = this.state;
            Map.Entry<InterfaceC2339l, b> entryA = this.observerMap.a();
            C4448t.c(entryA);
            if (bVar.compareTo(entryA.getValue().getState()) < 0) {
                d(interfaceC2340m);
            }
            Map.Entry<InterfaceC2339l, b> entryH = this.observerMap.h();
            if (!this.newEventOccurred && entryH != null && this.state.compareTo(entryH.getValue().getState()) > 0) {
                g(interfaceC2340m);
            }
        }
        this.newEventOccurred = false;
    }

    @Override // androidx.p013lifecycle.AbstractC2335h
    public void a(InterfaceC2339l observer) {
        InterfaceC2340m interfaceC2340m;
        C4448t.f(observer, "observer");
        f("addObserver");
        AbstractC2335h.b bVar = this.state;
        AbstractC2335h.b bVar2 = AbstractC2335h.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC2335h.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (this.observerMap.j(observer, bVar3) == null && (interfaceC2340m = this.lifecycleOwner.get()) != null) {
            boolean z10 = this.addingObserverCounter != 0 || this.handlingEvent;
            AbstractC2335h.b bVarE = e(observer);
            this.addingObserverCounter++;
            while (bVar3.getState().compareTo(bVarE) < 0 && this.observerMap.contains(observer)) {
                l(bVar3.getState());
                AbstractC2335h.a aVarB = AbstractC2335h.a.INSTANCE.b(bVar3.getState());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.getState());
                }
                bVar3.a(interfaceC2340m, aVarB);
                k();
                bVarE = e(observer);
            }
            if (!z10) {
                n();
            }
            this.addingObserverCounter--;
        }
    }

    @Override // androidx.p013lifecycle.AbstractC2335h
    /* JADX INFO: renamed from: b, reason: from getter */
    public AbstractC2335h.b getState() {
        return this.state;
    }

    @Override // androidx.p013lifecycle.AbstractC2335h
    public void c(InterfaceC2339l observer) {
        C4448t.f(observer, "observer");
        f("removeObserver");
        this.observerMap.k(observer);
    }

    public void h(AbstractC2335h.a event) {
        C4448t.f(event, "event");
        f("handleLifecycleEvent");
        j(event.b());
    }

    public void m(AbstractC2335h.b state) {
        C4448t.f(state, "state");
        f("setCurrentState");
        j(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2341n(InterfaceC2340m provider) {
        this(provider, true);
        C4448t.f(provider, "provider");
    }
}
