package b20;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m0;
import androidx.lifecycle.f0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.fragments.f2;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import s70.i0;
import s70.k0;
import s70.l0;
import s70.s;
import s70.x;
import w00.g6;
import w00.k6;
import w00.m6;
import y20.a0;
import y20.n;
import y20.o;
import y20.w;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0086\u00012\u00020\u00012\u00020\u0002:\u0002\u0087\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0019\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0019\u0010 \u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010\u0004J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u001eH\u0016¢\u0006\u0004\b.\u0010!J\u0015\u0010/\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b/\u00100JE\u00108\u001a\u00020\u000f2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\b2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\b052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\b05¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u000f2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u000f¢\u0006\u0004\b=\u0010\u0004J\r\u0010>\u001a\u00020\u000f¢\u0006\u0004\b>\u0010\u0004J\u0015\u0010A\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u000202H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R,\u0010~\u001a\b\u0012\u0004\u0012\u00020}0|8\u0000@\u0000X\u0081.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0084\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0088\u0001"}, d2 = {"Lb20/j;", "Lcom/disney/wdpro/commons/f;", "Lvo/a;", "<init>", "()V", "", "position", "Lkotlin/Pair;", "", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "N2", "(I)Lkotlin/Pair;", "currentPosition", "newPosition", "", "Z2", "(Ljava/lang/Integer;I)V", "tabId", "legacyPosition", "A2", "(Ljava/lang/String;I)I", "J2", "z2", "()I", "S2", "fragment", "M2", "(Landroidx/fragment/app/Fragment;)V", "I2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "outState", "onSaveInstanceState", "T2", "(I)V", "locationId", "", "showList", "category", "", "filterNameList", "filterIdList", "U2", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "searchTerm", "V2", "(Ljava/lang/String;)V", "X2", "W2", "Landroid/net/Uri;", "uri", "Y2", "(Landroid/net/Uri;)V", "onBackPressed", "()Z", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "H2", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory$park_lib_release", "(Landroidx/lifecycle/u1$c;)V", "Lb20/a;", "viewModel", "Lb20/a;", "Lv20/e;", "viewModelBadge", "Lv20/e;", "content", "Landroidx/fragment/app/Fragment;", "Ls70/b;", "bar", "Ls70/b;", "Ls70/i0;", "navigationBarStrategy", "Ls70/i0;", "E2", "()Ls70/i0;", "setNavigationBarStrategy$park_lib_release", "(Ls70/i0;)V", "Ls70/x;", "configSource", "Ls70/x;", "B2", "()Ls70/x;", "setConfigSource$park_lib_release", "(Ls70/x;)V", "Ly20/w;", "searchConfig", "Ly20/w;", "G2", "()Ly20/w;", "setSearchConfig$park_lib_release", "(Ly20/w;)V", "Ly20/o;", "homeFragmentProvider", "Ly20/o;", "D2", "()Ly20/o;", "setHomeFragmentProvider$park_lib_release", "(Ly20/o;)V", "Ly20/n;", "featureMenuFragmentProvider", "Ly20/n;", "C2", "()Ly20/n;", "setFeatureMenuFragmentProvider$park_lib_release", "(Ly20/n;)V", "Ljava/util/Optional;", "Ly20/a0;", "optionalTripExploreTripsFragmentProvider", "Ljava/util/Optional;", "F2", "()Ljava/util/Optional;", "setOptionalTripExploreTripsFragmentProvider$park_lib_release", "(Ljava/util/Optional;)V", "hasSelectedInitialTab", "Z", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderTabFragment.kt\ncom/disney/wdpro/park/finder/FinderTabFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,463:1\n360#2,7:464\n360#2,7:471\n*S KotlinDebug\n*F\n+ 1 FinderTabFragment.kt\ncom/disney/wdpro/park/finder/FinderTabFragment\n*L\n338#1:464,7\n407#1:471,7\n*E\n"})
public final class j extends com.disney.wdpro.commons.f implements vo.a {
    private s70.b bar;

    @Inject
    public x configSource;
    private Fragment content;

    @Inject
    public n featureMenuFragmentProvider;
    private boolean hasSelectedInitialTab;

    @Inject
    public o homeFragmentProvider;

    @Inject
    public i0 navigationBarStrategy;

    @Inject
    public Optional<a0> optionalTripExploreTripsFragmentProvider;

    @Inject
    public w searchConfig;
    private a viewModel;
    private v20.e viewModelBadge;

    @Inject
    public u1.c viewModelFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.finder.FinderTabFragment$observeConfigurationAndSelectDefaultTab$1", f = "FinderTabFragment.kt", i = {}, l = {377}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ s $parkLibConfigSource;
        int label;
        final /* synthetic */ j this$0;

        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements ln0.j {
            final /* synthetic */ j this$0;

            a(j jVar) {
                this.this$0 = jVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(s70.w wVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                if (!this.this$0.hasSelectedInitialTab && !wVar.b().isEmpty()) {
                    int iZ2 = this.this$0.z2();
                    b20.a aVar = this.this$0.viewModel;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        aVar = null;
                    }
                    b20.a.H(aVar, iZ2, null, 2, null);
                    this.this$0.hasSelectedInitialTab = true;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(s sVar, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$parkLibConfigSource = sVar;
            this.this$0 = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$parkLibConfigSource, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<s70.w> configuration = this.$parkLibConfigSource.getConfiguration();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (configuration.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    private final int A2(String tabId, int legacyPosition) {
        List listEmptyList;
        s70.w wVarO;
        if (E2().getType() == i0.a.TRIP_EXPLORE) {
            x xVarB2 = B2();
            s sVar = xVarB2 instanceof s ? (s) xVarB2 : null;
            if (sVar == null || (wVarO = sVar.o()) == null || (listEmptyList = wVarO.b()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Iterator it = listEmptyList.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(((k0) it.next()).e(), tabId)) {
                    i++;
                } else if (i >= 0) {
                    return i;
                }
            }
            i = -1;
            if (i >= 0) {
                return i;
            }
        }
        return legacyPosition;
    }

    private final void I2(Fragment fragment) {
        l0 l0Var = fragment instanceof l0 ? (l0) fragment : null;
        if (l0Var != null) {
            l0Var.onTabReselected();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void J2() throws NoWhenBranchMatchedException {
        x xVarB2 = B2();
        s sVar = xVarB2 instanceof s ? (s) xVarB2 : null;
        if (sVar != null) {
            f0.a(this).c(new b(sVar, this, null));
            return;
        }
        int iZ2 = z2();
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        a.H(aVar, iZ2, null, 2, null);
        this.hasSelectedInitialTab = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K2(j jVar, int i) {
        jVar.T2(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void L2(j jVar, a.TabSelectionEvent tabSelectionEvent) throws NoWhenBranchMatchedException {
        a0 a0VarOrElse;
        Intrinsics.checkNotNull(tabSelectionEvent);
        Integer currentPosition = tabSelectionEvent.getCurrentPosition();
        int newPosition = tabSelectionEvent.getNewPosition();
        s70.b bVar = jVar.bar;
        v20.e eVar = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bar");
            bVar = null;
        }
        bVar.S(newPosition);
        jVar.Z2(currentPosition, newPosition);
        a.AbstractC0004a arguments = tabSelectionEvent.getArguments();
        if (arguments != null) {
            if (arguments instanceof a.AbstractC0004a.FinderCategoryDeepLink) {
                f2 f2Var = jVar.content;
                f2 f2Var2 = f2Var instanceof f2 ? f2Var : null;
                if (f2Var2 != null) {
                    a.AbstractC0004a.FinderCategoryDeepLink finderCategoryDeepLink = (a.AbstractC0004a.FinderCategoryDeepLink) arguments;
                    f2Var2.O2(finderCategoryDeepLink.getLocationId(), finderCategoryDeepLink.getShowList(), finderCategoryDeepLink.getCategory(), finderCategoryDeepLink.c(), finderCategoryDeepLink.b());
                }
            } else if (arguments instanceof a.AbstractC0004a.SearchDeepLink) {
                jVar.G2().a(jVar.content, ((a.AbstractC0004a.SearchDeepLink) arguments).getSearchTerm());
            } else {
                if (!(arguments instanceof a.AbstractC0004a.TripsDeepLink)) {
                    throw new NoWhenBranchMatchedException();
                }
                Fragment fragment = jVar.content;
                if (fragment != null && (a0VarOrElse = jVar.F2().orElse(null)) != null) {
                    a0VarOrElse.b(fragment, ((a.AbstractC0004a.TripsDeepLink) arguments).getUri());
                }
            }
        }
        v20.e eVar2 = jVar.viewModelBadge;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelBadge");
        } else {
            eVar = eVar2;
        }
        eVar.e0();
    }

    private final void M2(Fragment fragment) {
        if (((com.disney.wdpro.commons.f) this).screenReporter.isPresent()) {
            com.disney.wdpro.commons.f fVar = fragment instanceof com.disney.wdpro.commons.f ? (com.disney.wdpro.commons.f) fragment : null;
            if (fVar != null) {
                Object obj = ((com.disney.wdpro.commons.f) this).screenReporter.get();
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                zo.b.b((zo.b) obj, fVar.getScreenKey(), (String) null, (String) null, 6, (Object) null);
            }
        }
    }

    private final Pair<String, Function0<Fragment>> N2(int position) {
        s70.w wVarO;
        List listB;
        k0 k0Var;
        Function0 function0 = null;
        if (E2().getType() != i0.a.TRIP_EXPLORE) {
            if (position == 0) {
                function0 = new Function0() { // from class: b20.f
                    public final Object invoke() {
                        return j.O2(this.a);
                    }
                };
            } else if (position == 1) {
                function0 = new Function0() { // from class: b20.g
                    public final Object invoke() {
                        return j.P2();
                    }
                };
            } else if (position == 3) {
                function0 = new Function0() { // from class: b20.h
                    public final Object invoke() {
                        return j.Q2(this.a);
                    }
                };
            } else if (position == 4) {
                function0 = new Function0() { // from class: b20.i
                    public final Object invoke() {
                        return j.R2(this.a);
                    }
                };
            }
            return TuplesKt.to("Tab:" + position, function0);
        }
        x xVarB2 = B2();
        s sVar = xVarB2 instanceof s ? (s) xVarB2 : null;
        if (sVar == null || (wVarO = sVar.o()) == null || (listB = wVarO.b()) == null || (k0Var = (k0) CollectionsKt.getOrNull(listB, position)) == null) {
            return TuplesKt.to("Tab:" + position, (Object) null);
        }
        return TuplesKt.to("Tab:" + k0Var.e(), k0Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment O2(j jVar) {
        return jVar.D2().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f2 P2() {
        return f2.a.b(f2.Companion, "FinderMap", (String) null, false, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment Q2(j jVar) {
        return jVar.G2().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment R2(j jVar) {
        return jVar.C2().a();
    }

    private final void S2() {
        View viewFindViewById;
        View view = getView();
        if (view == null || (viewFindViewById = view.findViewById(k6.tabContainer)) == null) {
            return;
        }
        viewFindViewById.setAlpha(1.0f);
    }

    private final void Z2(Integer currentPosition, int newPosition) {
        Fragment fragment;
        if (currentPosition != null && currentPosition.intValue() == newPosition) {
            I2(this.content);
            return;
        }
        m0 m0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction(...)");
        if (E2().getType() == i0.a.TRIP_EXPLORE) {
            int i = g6.tabs_fade_in;
            int i2 = g6.tabs_fade_out;
            m0VarR.x(i, i2, i, i2);
        }
        if (currentPosition != null && (fragment = this.content) != null) {
            m0VarR.s(fragment);
        }
        Pair<String, Function0<Fragment>> pairN2 = N2(newPosition);
        String str = (String) pairN2.component1();
        Function0 function0 = (Function0) pairN2.component2();
        Fragment fragmentO0 = getChildFragmentManager().o0(str);
        if (fragmentO0 != null) {
            Intrinsics.checkNotNull(m0VarR.B(fragmentO0));
        } else {
            fragmentO0 = function0 != null ? (Fragment) function0.invoke() : null;
            if (fragmentO0 != null) {
                m0VarR.c(k6.fragmentContainer, fragmentO0, str);
            }
        }
        this.content = fragmentO0;
        m0VarR.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x004a A[RETURN] */
    public final int z2() {
        List listEmptyList;
        s70.w wVarO;
        if (E2().getType() == i0.a.TRIP_EXPLORE) {
            x xVarB2 = B2();
            s sVar = xVarB2 instanceof s ? (s) xVarB2 : null;
            if (sVar == null || (wVarO = sVar.o()) == null || (listEmptyList = wVarO.b()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Iterator it = listEmptyList.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (!((k0) it.next()).p()) {
                    i++;
                } else if (i >= 0) {
                    return i;
                }
            }
            i = -1;
            if (i >= 0) {
                return i;
            }
        }
        return 0;
    }

    public final x B2() {
        x xVar = this.configSource;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configSource");
        return null;
    }

    public final n C2() {
        n nVar = this.featureMenuFragmentProvider;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureMenuFragmentProvider");
        return null;
    }

    public final o D2() {
        o oVar = this.homeFragmentProvider;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("homeFragmentProvider");
        return null;
    }

    public final i0 E2() {
        i0 i0Var = this.navigationBarStrategy;
        if (i0Var != null) {
            return i0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationBarStrategy");
        return null;
    }

    public final Optional<a0> F2() {
        Optional<a0> optional = this.optionalTripExploreTripsFragmentProvider;
        if (optional != null) {
            return optional;
        }
        Intrinsics.throwUninitializedPropertyAccessException("optionalTripExploreTripsFragmentProvider");
        return null;
    }

    public final w G2() {
        w wVar = this.searchConfig;
        if (wVar != null) {
            return wVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchConfig");
        return null;
    }

    public final u1.c H2() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void T2(int position) {
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        a.H(aVar, position, null, 2, null);
    }

    public final void U2(String locationId, boolean showList, String category, List<String> filterNameList, List<String> filterIdList) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(filterNameList, "filterNameList");
        Intrinsics.checkNotNullParameter(filterIdList, "filterIdList");
        int iA2 = A2("finder", 1);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.G(iA2, new a.AbstractC0004a.FinderCategoryDeepLink(locationId, showList, category, filterNameList, filterIdList));
    }

    public final void V2(String searchTerm) {
        int iA2 = A2("explore", 3);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.G(iA2, new a.AbstractC0004a.SearchDeepLink(searchTerm));
    }

    public final void W2() {
        int iA2 = A2("home", 0);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        a.H(aVar, iA2, null, 2, null);
    }

    public final void X2() {
        int iA2 = A2("more", 4);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        a.H(aVar, iA2, null, 2, null);
    }

    public final void Y2(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        int iA2 = A2("trip", 0);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        aVar.G(iA2, new a.AbstractC0004a.TripsDeepLink(string));
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public boolean onBackPressed() {
        vo.a aVar = this.content;
        vo.a aVar2 = aVar instanceof vo.a ? aVar : null;
        return aVar2 != null && aVar2.onBackPressed();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Bundle bundle;
        super.onCreate(savedInstanceState);
        this.viewModel = (a) v1.c(this, H2()).a(a.class);
        this.viewModelBadge = (v20.e) v1.c(this, H2()).a(v20.e.class);
        if (savedInstanceState == null || (bundle = savedInstanceState.getBundle("viewmodel")) == null) {
            return;
        }
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.E(bundle);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(m6.baymax_fragment_tab, container, false);
    }

    public void onResume() {
        super.onResume();
        S2();
        M2(this.content);
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        outState.putBundle("viewmodel", aVar.F());
        if (isResumed()) {
            M2(this.content);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        a aVar = null;
        if (savedInstanceState == null) {
            s70.b bVarCreateFragment = E2().createFragment();
            Intrinsics.checkNotNull(bVarCreateFragment, "null cannot be cast to non-null type com.disney.wdpro.support.bottombar.BottomNavigationBar");
            this.bar = bVarCreateFragment;
            m0 m0VarR = getChildFragmentManager().r();
            int i = k6.tabContainer;
            s70.b bVar = this.bar;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bar");
                bVar = null;
            }
            m0VarR.b(i, (Fragment) bVar).k();
            if (E2().getType() == i0.a.TRIP_EXPLORE) {
                J2();
            } else {
                int iZ2 = z2();
                a aVar2 = this.viewModel;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar2 = null;
                }
                a.H(aVar2, iZ2, null, 2, null);
                this.hasSelectedInitialTab = true;
            }
        } else {
            s70.b bVarN0 = getChildFragmentManager().n0(k6.tabContainer);
            Intrinsics.checkNotNull(bVarN0, "null cannot be cast to non-null type com.disney.wdpro.support.bottombar.BottomNavigationBar");
            this.bar = bVarN0;
            this.content = getChildFragmentManager().n0(k6.fragmentContainer);
            this.hasSelectedInitialTab = true;
        }
        s70.a0 a0Var = s70.a0.INSTANCE;
        i0.a type = E2().getType();
        ViewGroup viewGroup = (ViewGroup) view.findViewById(k6.fragmentContainer);
        View viewFindViewById = view.findViewById(k6.tabContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        a0Var.e(type, viewGroup, (FrameLayout) viewFindViewById, this);
        s70.b bVar2 = this.bar;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bar");
            bVar2 = null;
        }
        bVar2.v1(new s70.b.a() { // from class: b20.d
            public final void a(int i2) {
                j.K2(this.a, i2);
            }
        });
        a aVar3 = this.viewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar = aVar3;
        }
        aVar.I().observe(getViewLifecycleOwner(), new s0() { // from class: b20.e
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                j.L2(this.a, (a.TabSelectionEvent) obj);
            }
        });
    }
}
