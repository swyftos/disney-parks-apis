package b9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.s0;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0003J\u001d\u0010\u0010\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\r2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\u0017\u0010\u0011J%\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010 \u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ'\u0010#\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020(0+8\u0006¢\u0006\f\n\u0004\b\u001a\u0010,\u001a\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010)R\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002000+8\u0006¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b2\u0010.R\u001e\u00106\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00105R\u001e\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00105R\u001c\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00108R\u001c\u0010<\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0017\u0010:\u0012\u0004\b;\u0010\u0003R\u0018\u0010>\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00180?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00180?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00180?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010@R\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0016\u0010L\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010G¨\u0006M"}, d2 = {"Lb9/i;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "direction", "Lb9/e;", "j", "(I)Lb9/e;", ResidentOffersDataFactory.EMPTY_STRING, "Lb9/g;", "i", "()Ljava/util/List;", ResidentOffersDataFactory.EMPTY_STRING, "g", "handler", "l", "(Lb9/e;)V", "Lb9/c;", "dispatcher", "priority", "a", "(Lb9/c;Lb9/e;I)V", "h", "Lb9/h;", "input", "b", "(Lb9/c;Lb9/h;I)V", "Lb9/b;", "event", "f", "(Lb9/h;ILb9/b;)V", "e", "Lb9/l;", "onBackCompletedFallback", "d", "(Lb9/h;ILb9/l;)V", "c", "(Lb9/h;I)V", "Lpo0/d0;", "Lb9/j;", "Lpo0/d0;", "_transitionState", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "getTransitionState", "()Lkotlinx/coroutines/flow/StateFlow;", "transitionState", "Lb9/f;", "_history", "getHistory", "history", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/ArrayDeque;", "overlayHandlers", "defaultHandlers", "Lb9/e;", "inProgressHandler", "I", "getInProgressDirection$annotations", "inProgressDirection", "Lb9/h;", "inProgressInput", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/Set;", "unspecifiedInputs", "k", "defaultInputs", "overlayInputs", ResidentOffersDataFactory.EMPTY_STRING, "m", "Z", "hasEnabledDefaultHandlers", "n", "hasEnabledOverlayHandlers", "o", "hasEnabledAnyHandlers", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationEventProcessor.kt\nandroidx/navigationevent/NavigationEventProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,626:1\n577#1:633\n577#1:636\n577#1:639\n1755#2,3:627\n1755#2,3:630\n295#2,2:634\n295#2,2:637\n295#2,2:640\n295#2,2:642\n*S KotlinDebug\n*F\n+ 1 NavigationEventProcessor.kt\nandroidx/navigationevent/NavigationEventProcessor\n*L\n555#1:633\n556#1:636\n557#1:639\n173#1:627,3\n174#1:630,3\n555#1:634,2\n556#1:637,2\n557#1:640,2\n577#1:642,2\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d0<j> _transitionState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<j> transitionState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final d0<NavigationEventHistory> _history;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<NavigationEventHistory> history;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final ArrayDeque<e<?>> overlayHandlers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final ArrayDeque<e<?>> defaultHandlers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private e<?> inProgressHandler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int inProgressDirection;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private h inProgressInput;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Set<h> unspecifiedInputs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Set<h> defaultInputs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final Set<h> overlayInputs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean hasEnabledDefaultHandlers;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean hasEnabledOverlayHandlers;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean hasEnabledAnyHandlers;

    public i() {
        d0<j> d0VarA = s0.a(j.b.b);
        this._transitionState = d0VarA;
        this.transitionState = po0.k.c(d0VarA);
        d0<NavigationEventHistory> d0VarA2 = s0.a(new NavigationEventHistory());
        this._history = d0VarA2;
        this.history = po0.k.c(d0VarA2);
        this.overlayHandlers = new ArrayDeque<>();
        this.defaultHandlers = new ArrayDeque<>();
        this.unspecifiedInputs = new LinkedHashSet();
        this.defaultInputs = new LinkedHashSet();
        this.overlayInputs = new LinkedHashSet();
    }

    private final List<g> i() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.overlayHandlers.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.m() && !eVar.i().isEmpty()) {
                arrayList.addAll(eVar.i());
            }
        }
        Iterator it2 = this.defaultHandlers.iterator();
        while (it2.hasNext()) {
            e eVar2 = (e) it2.next();
            if (eVar2.m() && !eVar2.i().isEmpty()) {
                arrayList.addAll(eVar2.i());
            }
        }
        return arrayList;
    }

    private final e<?> j(int direction) {
        Object next;
        Object next2;
        e eVar;
        Object next3;
        Object obj = null;
        if (direction == -1) {
            Iterator it = this.overlayHandlers.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((e) next).m());
            e<?> eVar2 = (e) next;
            if (eVar2 != null) {
                return eVar2;
            }
            for (Object obj2 : this.defaultHandlers) {
                if (((e) obj2).m()) {
                    obj = obj2;
                    break;
                }
            }
            return (e) obj;
        }
        if (direction == 0) {
            Iterator it2 = this.overlayHandlers.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                eVar = (e) next2;
                if (eVar.m()) {
                    break;
                }
            } while (!eVar.n());
            e<?> eVar3 = (e) next2;
            if (eVar3 != null) {
                return eVar3;
            }
            for (Object obj3 : this.defaultHandlers) {
                e eVar4 = (e) obj3;
                if (eVar4.m() || eVar4.n()) {
                    obj = obj3;
                    break;
                }
            }
            return (e) obj;
        }
        if (direction != 1) {
            throw new IllegalStateException(("Unsupported direction: '" + direction + "'.").toString());
        }
        Iterator it3 = this.overlayHandlers.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!((e) next3).n());
        e<?> eVar5 = (e) next3;
        if (eVar5 != null) {
            return eVar5;
        }
        for (Object obj4 : this.defaultHandlers) {
            if (((e) obj4).n()) {
                obj = obj4;
                break;
            }
        }
        return (e) obj;
    }

    static /* synthetic */ e k(i iVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return iVar.j(i);
    }

    public final void a(@NotNull c dispatcher, @NotNull e<?> handler, int priority) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (handler.getDispatcher() != null) {
            throw new IllegalArgumentException(("Handler '" + handler + "' is already registered with a dispatcher").toString());
        }
        if (priority == 0) {
            this.overlayHandlers.addFirst(handler);
        } else {
            if (priority != 1) {
                throw new IllegalArgumentException("Unsupported priority value: " + priority);
            }
            this.defaultHandlers.addFirst(handler);
        }
        handler.y(dispatcher);
        g();
    }

    public final void b(@NotNull c dispatcher, @NotNull h input, int priority) {
        Set<h> set;
        boolean z;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.getDispatcher() != null) {
            throw new IllegalArgumentException(("Input '" + input + "' is already added to dispatcher " + input.getDispatcher() + '.').toString());
        }
        if (priority != 0) {
            set = priority != 1 ? this.unspecifiedInputs : this.defaultInputs;
        } else {
            set = this.overlayInputs;
        }
        set.add(input);
        input.l(dispatcher);
        input.e(dispatcher);
        input.g((NavigationEventHistory) this.history.getValue());
        if (priority != 0) {
            z = priority != 1 ? this.hasEnabledAnyHandlers : this.hasEnabledDefaultHandlers;
        } else {
            z = this.hasEnabledOverlayHandlers;
        }
        input.f(z);
    }

    public final void c(@NotNull h input, int direction) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.areEqual(input, this.inProgressInput) && direction == this.inProgressDirection) {
            e<?> eVarJ = this.inProgressHandler;
            if (eVarJ == null) {
                eVarJ = j(direction);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (direction != -1) {
                if (direction == 1 && eVarJ != null) {
                    eVarJ.e();
                }
            } else if (eVarJ != null) {
                eVarJ.a();
            }
            this._transitionState.setValue(j.b.b);
        }
    }

    public final void d(@NotNull h input, int direction, @Nullable l onBackCompletedFallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.areEqual(input, this.inProgressInput) && direction == this.inProgressDirection) {
            e<?> eVarJ = this.inProgressHandler;
            if (eVarJ == null) {
                eVarJ = j(direction);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (direction != -1) {
                if (direction == 1 && eVarJ != null) {
                    eVarJ.f();
                }
            } else if (eVarJ != null) {
                eVarJ.b();
            } else if (onBackCompletedFallback != null) {
                onBackCompletedFallback.a();
            }
            this._transitionState.setValue(j.b.b);
        }
    }

    public final void e(@NotNull h input, int direction, @NotNull NavigationEvent event) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(input, this.inProgressInput) && direction == this.inProgressDirection) {
            e<?> eVarJ = this.inProgressHandler;
            if (eVarJ == null) {
                eVarJ = j(direction);
            }
            if (direction != -1) {
                if (direction == 1 && eVarJ != null) {
                    eVarJ.g(event);
                }
            } else if (eVarJ != null) {
                eVarJ.c(event);
            }
            this._transitionState.setValue(new j.InProgress(event, direction));
        }
    }

    public final void f(@NotNull h input, int direction, @Nullable NavigationEvent event) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.inProgressDirection != 0) {
            return;
        }
        e<?> eVarJ = j(direction);
        this.inProgressHandler = eVarJ;
        this.inProgressDirection = direction;
        this.inProgressInput = input;
        if (event != null) {
            if (direction != -1) {
                if (direction == 1 && eVarJ != null) {
                    eVarJ.h(event);
                }
            } else if (eVarJ != null) {
                eVarJ.d(event);
            }
            this._transitionState.setValue(new j.InProgress(event, direction));
        }
    }

    public final void g() {
        boolean z;
        boolean z2;
        ArrayDeque<e<?>> arrayDeque = this.overlayHandlers;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator it = arrayDeque.iterator();
            while (true) {
                if (it.hasNext()) {
                    e eVar = (e) it.next();
                    if (eVar.m() || eVar.n()) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        ArrayDeque<e<?>> arrayDeque2 = this.defaultHandlers;
        if (arrayDeque2 == null || !arrayDeque2.isEmpty()) {
            Iterator it2 = arrayDeque2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    e eVar2 = (e) it2.next();
                    if (eVar2.m() || eVar2.n()) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        } else {
            z2 = false;
        }
        boolean z3 = z || z2;
        boolean z4 = this.hasEnabledOverlayHandlers != z;
        boolean z10 = this.hasEnabledDefaultHandlers != z2;
        boolean z11 = this.hasEnabledAnyHandlers != z3;
        if (z4) {
            Iterator<h> it3 = this.overlayInputs.iterator();
            while (it3.hasNext()) {
                it3.next().f(z);
            }
        }
        if (z10) {
            Iterator<h> it4 = this.defaultInputs.iterator();
            while (it4.hasNext()) {
                it4.next().f(z2);
            }
        }
        if (z11) {
            Iterator<h> it5 = this.unspecifiedInputs.iterator();
            while (it5.hasNext()) {
                it5.next().f(z3);
            }
        }
        this.hasEnabledOverlayHandlers = z;
        this.hasEnabledDefaultHandlers = z2;
        this.hasEnabledAnyHandlers = z3;
        e<?> eVarK = this.inProgressHandler;
        if (eVarK == null) {
            eVarK = k(this, 0, 1, null);
        }
        l(eVarK);
    }

    public final void h(@NotNull e<?> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (Intrinsics.areEqual(handler, this.inProgressHandler)) {
            int i = this.inProgressDirection;
            if (i == -1) {
                handler.a();
            } else if (i == 1) {
                handler.e();
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
        }
        this.overlayHandlers.remove(handler);
        this.defaultHandlers.remove(handler);
        handler.y(null);
        g();
    }

    public final void l(@Nullable e<?> handler) {
        NavigationEventHistory navigationEventHistory;
        e<?> eVarK = this.inProgressHandler;
        if (eVarK == null) {
            eVarK = k(this, 0, 1, null);
        }
        if (Intrinsics.areEqual(eVarK, handler)) {
            if (eVarK == null) {
                navigationEventHistory = new NavigationEventHistory();
            } else {
                navigationEventHistory = new NavigationEventHistory(eVarK.j(), i(), eVarK.l());
            }
            if (Intrinsics.areEqual((NavigationEventHistory) this._history.getValue(), navigationEventHistory)) {
                return;
            }
            this._history.setValue(navigationEventHistory);
            Iterator<h> it = this.overlayInputs.iterator();
            while (it.hasNext()) {
                it.next().g(navigationEventHistory);
            }
            Iterator<h> it2 = this.defaultInputs.iterator();
            while (it2.hasNext()) {
                it2.next().g(navigationEventHistory);
            }
            Iterator<h> it3 = this.unspecifiedInputs.iterator();
            while (it3.hasNext()) {
                it3.next().g(navigationEventHistory);
            }
        }
    }
}
