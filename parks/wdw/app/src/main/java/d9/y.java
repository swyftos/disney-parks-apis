package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00020\n2#\u0010\t\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0017\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\"\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010#R<\u0010(\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u00040$j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050,8\u0006¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Ld9/y;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lkotlin/Function1;", "Ld9/i;", "Lkotlin/ParameterName;", "name", "currState", "computeNewState", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lkotlin/jvm/functions/Function1;)V", "previousState", "Ld9/v;", "newSource", "newRemote", "c", "(Ld9/i;Ld9/v;Ld9/v;)Ld9/i;", "Ld9/u;", "sourceRefreshState", "sourceState", "remoteState", "b", "(Ld9/u;Ld9/u;Ld9/u;Ld9/u;)Ld9/u;", "sourceLoadStates", "remoteLoadStates", "f", "(Ld9/v;Ld9/v;)V", "Ld9/w;", "type", ResidentOffersDataFactory.EMPTY_STRING, "remote", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "g", "(Ld9/w;ZLd9/u;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/paging/internal/CopyOnWriteArrayList;", "a", "Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "Lpo0/d0;", "Lpo0/d0;", "_stateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "e", "()Lkotlinx/coroutines/flow/StateFlow;", "stateFlow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMutableCombinedLoadStateCollection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableCombinedLoadStateCollection.kt\nandroidx/paging/MutableCombinedLoadStateCollection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1#2:171\n230#3,5:172\n1855#4,2:177\n*S KotlinDebug\n*F\n+ 1 MutableCombinedLoadStateCollection.kt\nandroidx/paging/MutableCombinedLoadStateCollection\n*L\n98#1:172,5\n108#1:177,2\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final CopyOnWriteArrayList<Function1<CombinedLoadStates, Unit>> listeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final po0.d0<CombinedLoadStates> _stateFlow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<CombinedLoadStates> stateFlow;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld9/i;", "currState", "a", "(Ld9/i;)Ld9/i;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<CombinedLoadStates, CombinedLoadStates> {
        final /* synthetic */ LoadStates p;
        final /* synthetic */ LoadStates q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(LoadStates loadStates, LoadStates loadStates2) {
            super(1);
            this.p = loadStates;
            this.q = loadStates2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CombinedLoadStates invoke(@Nullable CombinedLoadStates combinedLoadStates) {
            return y.this.c(combinedLoadStates, this.p, this.q);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld9/i;", "currState", "a", "(Ld9/i;)Ld9/i;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<CombinedLoadStates, CombinedLoadStates> {
        final /* synthetic */ boolean l;
        final /* synthetic */ w p;
        final /* synthetic */ u q;
        final /* synthetic */ y r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, w wVar, u uVar, y yVar) {
            super(1);
            this.l = z;
            this.p = wVar;
            this.q = uVar;
            this.r = yVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CombinedLoadStates invoke(@Nullable CombinedLoadStates combinedLoadStates) throws NoWhenBranchMatchedException {
            LoadStates loadStatesA;
            if (combinedLoadStates == null || (loadStatesA = combinedLoadStates.getSource()) == null) {
                loadStatesA = LoadStates.INSTANCE.a();
            }
            LoadStates mediator = combinedLoadStates != null ? combinedLoadStates.getMediator() : null;
            if (this.l) {
                mediator = LoadStates.INSTANCE.a().i(this.p, this.q);
            } else {
                loadStatesA = loadStatesA.i(this.p, this.q);
            }
            return this.r.c(combinedLoadStates, loadStatesA, mediator);
        }
    }

    public y() {
        po0.d0<CombinedLoadStates> d0VarA = po0.s0.a((Object) null);
        this._stateFlow = d0VarA;
        this.stateFlow = po0.k.c(d0VarA);
    }

    private final u b(u previousState, u sourceRefreshState, u sourceState, u remoteState) {
        if (remoteState == null) {
            return sourceState;
        }
        if (previousState instanceof u.Loading) {
            return (((sourceRefreshState instanceof u.NotLoading) && (remoteState instanceof u.NotLoading)) || (remoteState instanceof u.Error)) ? remoteState : previousState;
        }
        return remoteState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CombinedLoadStates c(CombinedLoadStates previousState, LoadStates newSource, LoadStates newRemote) {
        u uVarB;
        u uVarB2;
        u uVarB3;
        if (previousState == null || (uVarB = previousState.getRefresh()) == null) {
            uVarB = u.NotLoading.INSTANCE.b();
        }
        u uVarB4 = b(uVarB, newSource.getRefresh(), newSource.getRefresh(), newRemote != null ? newRemote.getRefresh() : null);
        if (previousState == null || (uVarB2 = previousState.getPrepend()) == null) {
            uVarB2 = u.NotLoading.INSTANCE.b();
        }
        u uVarB5 = b(uVarB2, newSource.getRefresh(), newSource.getPrepend(), newRemote != null ? newRemote.getPrepend() : null);
        if (previousState == null || (uVarB3 = previousState.getAppend()) == null) {
            uVarB3 = u.NotLoading.INSTANCE.b();
        }
        return new CombinedLoadStates(uVarB4, uVarB5, b(uVarB3, newSource.getRefresh(), newSource.getAppend(), newRemote != null ? newRemote.getAppend() : null), newSource, newRemote);
    }

    private final void d(Function1<? super CombinedLoadStates, CombinedLoadStates> computeNewState) {
        Object value;
        CombinedLoadStates combinedLoadStates;
        po0.d0<CombinedLoadStates> d0Var = this._stateFlow;
        do {
            value = d0Var.getValue();
            CombinedLoadStates combinedLoadStates2 = (CombinedLoadStates) value;
            combinedLoadStates = (CombinedLoadStates) computeNewState.invoke(combinedLoadStates2);
            if (Intrinsics.areEqual(combinedLoadStates2, combinedLoadStates)) {
                return;
            }
        } while (!d0Var.c(value, combinedLoadStates));
        if (combinedLoadStates != null) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(combinedLoadStates);
            }
        }
    }

    @NotNull
    public final StateFlow<CombinedLoadStates> e() {
        return this.stateFlow;
    }

    public final void f(@NotNull LoadStates sourceLoadStates, @Nullable LoadStates remoteLoadStates) {
        Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
        d(new a(sourceLoadStates, remoteLoadStates));
    }

    public final void g(@NotNull w type, boolean remote, @NotNull u state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        d(new b(remote, type, state, this));
    }
}
