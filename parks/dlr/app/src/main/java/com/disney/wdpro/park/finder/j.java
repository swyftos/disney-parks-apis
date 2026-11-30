package com.disney.wdpro.park.finder;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import androidx.lifecycle.f0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.fragments.f2;
import com.disney.wdpro.park.activities.HubCampaignActivity;
import com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.settings.b0;
import com.disney.wdpro.park.settings.n;
import com.disney.wdpro.park.settings.o;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.bottombar.a0;
import com.disney.wdpro.support.bottombar.i0;
import com.disney.wdpro.support.bottombar.k0;
import com.disney.wdpro.support.bottombar.l0;
import com.disney.wdpro.support.bottombar.q0;
import com.disney.wdpro.support.bottombar.w;
import com.disney.wdpro.support.bottombar.x;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0086\u00012\u00020\u00012\u00020\u0002:\u0002\u0087\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0019\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0019\u0010 \u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010\u0004J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u001eH\u0016¢\u0006\u0004\b.\u0010!J\u0015\u0010/\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b/\u00100JE\u00108\u001a\u00020\u000f2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\b2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\b2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\b052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\b05¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u000f2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u000f¢\u0006\u0004\b=\u0010\u0004J\r\u0010>\u001a\u00020\u000f¢\u0006\u0004\b>\u0010\u0004J\u0015\u0010A\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u000202H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R,\u0010~\u001a\b\u0012\u0004\u0012\u00020}0|8\u0000@\u0000X\u0081.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0084\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/disney/wdpro/park/finder/j;", "Lcom/disney/wdpro/commons/f;", "Lim/a;", "<init>", "()V", "", "position", "Lkotlin/Pair;", "", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "s0", "(I)Lkotlin/Pair;", "currentPosition", "newPosition", "", "E0", "(Ljava/lang/Integer;I)V", HubCampaignActivity.TAB_ID, "legacyPosition", "f0", "(Ljava/lang/String;I)I", "o0", "e0", "()I", "x0", "fragment", "r0", "(Landroidx/fragment/app/Fragment;)V", "n0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "outState", "onSaveInstanceState", "y0", "(I)V", "locationId", "", "showList", ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM, "", "filterNameList", "filterIdList", "z0", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "searchTerm", "A0", "(Ljava/lang/String;)V", "C0", "B0", "Landroid/net/Uri;", "uri", "D0", "(Landroid/net/Uri;)V", "onBackPressed", "()Z", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "m0", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory$park_lib_release", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/park/finder/a;", "viewModel", "Lcom/disney/wdpro/park/finder/a;", "Lcom/disney/wdpro/park/morescreen/viewmodels/e;", "viewModelBadge", "Lcom/disney/wdpro/park/morescreen/viewmodels/e;", "content", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/support/bottombar/b;", "bar", "Lcom/disney/wdpro/support/bottombar/b;", "Lcom/disney/wdpro/support/bottombar/i0;", "navigationBarStrategy", "Lcom/disney/wdpro/support/bottombar/i0;", "j0", "()Lcom/disney/wdpro/support/bottombar/i0;", "setNavigationBarStrategy$park_lib_release", "(Lcom/disney/wdpro/support/bottombar/i0;)V", "Lcom/disney/wdpro/support/bottombar/x;", "configSource", "Lcom/disney/wdpro/support/bottombar/x;", "g0", "()Lcom/disney/wdpro/support/bottombar/x;", "setConfigSource$park_lib_release", "(Lcom/disney/wdpro/support/bottombar/x;)V", "Lcom/disney/wdpro/park/settings/x;", "searchConfig", "Lcom/disney/wdpro/park/settings/x;", "l0", "()Lcom/disney/wdpro/park/settings/x;", "setSearchConfig$park_lib_release", "(Lcom/disney/wdpro/park/settings/x;)V", "Lcom/disney/wdpro/park/settings/o;", "homeFragmentProvider", "Lcom/disney/wdpro/park/settings/o;", "i0", "()Lcom/disney/wdpro/park/settings/o;", "setHomeFragmentProvider$park_lib_release", "(Lcom/disney/wdpro/park/settings/o;)V", "Lcom/disney/wdpro/park/settings/n;", "featureMenuFragmentProvider", "Lcom/disney/wdpro/park/settings/n;", "h0", "()Lcom/disney/wdpro/park/settings/n;", "setFeatureMenuFragmentProvider$park_lib_release", "(Lcom/disney/wdpro/park/settings/n;)V", "Ljava/util/Optional;", "Lcom/disney/wdpro/park/settings/b0;", "optionalTripExploreTripsFragmentProvider", "Ljava/util/Optional;", "k0", "()Ljava/util/Optional;", "setOptionalTripExploreTripsFragmentProvider$park_lib_release", "(Ljava/util/Optional;)V", "hasSelectedInitialTab", "Z", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderTabFragment.kt\ncom/disney/wdpro/park/finder/FinderTabFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,463:1\n360#2,7:464\n360#2,7:471\n*S KotlinDebug\n*F\n+ 1 FinderTabFragment.kt\ncom/disney/wdpro/park/finder/FinderTabFragment\n*L\n338#1:464,7\n407#1:471,7\n*E\n"})
public final class j extends com.disney.wdpro.commons.f implements im.a {

    @NotNull
    public static final String DASHBOARD_FRAGMENT_KEY = "DASHBOARD_FRAGMENT";

    @NotNull
    public static final String MORE_FRAGMENT_KEY = "MORE_FRAGMENT";

    @NotNull
    public static final String STATE_VIEWMODEL = "viewmodel";
    public static final int TAB_ACTION_SHEET = 2;
    public static final int TAB_FINDER = 1;
    public static final int TAB_HOME = 0;
    public static final int TAB_MORE = 4;
    public static final int TAB_SEARCH = 3;

    @NotNull
    public static final String TRIPS_DEEPLINK_URI_KEY = "TRIPS_DEEPLINK_URI";
    private com.disney.wdpro.support.bottombar.b bar;

    @Inject
    public x configSource;

    @Nullable
    private Fragment content;

    @Inject
    public n featureMenuFragmentProvider;
    private boolean hasSelectedInitialTab;

    @Inject
    public o homeFragmentProvider;

    @Inject
    public i0 navigationBarStrategy;

    @Inject
    public Optional<b0> optionalTripExploreTripsFragmentProvider;

    @Inject
    public com.disney.wdpro.park.settings.x searchConfig;
    private a viewModel;
    private com.disney.wdpro.park.morescreen.viewmodels.e viewModelBadge;

    @Inject
    public u1.c viewModelFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.finder.FinderTabFragment$observeConfigurationAndSelectDefaultTab$1", f = "FinderTabFragment.kt", i = {}, l = {377}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ q0 $parkLibConfigSource;
        int label;
        final /* synthetic */ j this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements zm0.j {
            final /* synthetic */ j this$0;

            a(j jVar) {
                this.this$0 = jVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(w wVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                if (!this.this$0.hasSelectedInitialTab && !wVar.b().isEmpty()) {
                    int iE0 = this.this$0.e0();
                    com.disney.wdpro.park.finder.a aVar = this.this$0.viewModel;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        aVar = null;
                    }
                    com.disney.wdpro.park.finder.a.u(aVar, iE0, null, 2, null);
                    this.this$0.hasSelectedInitialTab = true;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q0 q0Var, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$parkLibConfigSource = q0Var;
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
                zm0.i<w> configuration = this.$parkLibConfigSource.getConfiguration();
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

    private final void E0(Integer currentPosition, int newPosition) {
        Fragment fragment;
        if (currentPosition != null && currentPosition.intValue() == newPosition) {
            n0(this.content);
            return;
        }
        n0 n0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        if (j0().getType() == i0.a.TRIP_EXPLORE) {
            int i = s6.tabs_fade_in;
            int i2 = s6.tabs_fade_out;
            n0VarR.y(i, i2, i, i2);
        }
        if (currentPosition != null && (fragment = this.content) != null) {
            n0VarR.s(fragment);
        }
        Pair<String, Function0<Fragment>> pairS0 = s0(newPosition);
        String str = (String) pairS0.component1();
        Function0 function0 = (Function0) pairS0.component2();
        Fragment fragmentO0 = getChildFragmentManager().o0(str);
        if (fragmentO0 != null) {
            Intrinsics.checkNotNull(n0VarR.C(fragmentO0));
        } else {
            fragmentO0 = function0 != null ? (Fragment) function0.invoke() : null;
            if (fragmentO0 != null) {
                n0VarR.c(w6.fragmentContainer, fragmentO0, str);
            }
        }
        this.content = fragmentO0;
        n0VarR.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x004a A[RETURN] */
    public final int e0() {
        List listEmptyList;
        w wVarO;
        if (j0().getType() == i0.a.TRIP_EXPLORE) {
            x xVarG0 = g0();
            q0 q0Var = xVarG0 instanceof q0 ? (q0) xVarG0 : null;
            if (q0Var == null || (wVarO = q0Var.o()) == null || (listEmptyList = wVarO.b()) == null) {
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

    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    private final int f0(String tabId, int legacyPosition) {
        List listEmptyList;
        w wVarO;
        if (j0().getType() == i0.a.TRIP_EXPLORE) {
            x xVarG0 = g0();
            q0 q0Var = xVarG0 instanceof q0 ? (q0) xVarG0 : null;
            if (q0Var == null || (wVarO = q0Var.o()) == null || (listEmptyList = wVarO.b()) == null) {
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

    private final void n0(Fragment fragment) {
        l0 l0Var = fragment instanceof l0 ? (l0) fragment : null;
        if (l0Var != null) {
            l0Var.onTabReselected();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o0() throws NoWhenBranchMatchedException {
        x xVarG0 = g0();
        q0 q0Var = xVarG0 instanceof q0 ? (q0) xVarG0 : null;
        if (q0Var != null) {
            f0.a(this).d(new b(q0Var, this, null));
            return;
        }
        int iE0 = e0();
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        a.u(aVar, iE0, null, 2, null);
        this.hasSelectedInitialTab = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(j jVar, int i) {
        jVar.y0(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void q0(j jVar, a.TabSelectionEvent tabSelectionEvent) throws NoWhenBranchMatchedException {
        b0 b0VarOrElse;
        Intrinsics.checkNotNull(tabSelectionEvent);
        Integer currentPosition = tabSelectionEvent.getCurrentPosition();
        int newPosition = tabSelectionEvent.getNewPosition();
        com.disney.wdpro.support.bottombar.b bVar = jVar.bar;
        com.disney.wdpro.park.morescreen.viewmodels.e eVar = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bar");
            bVar = null;
        }
        bVar.g(newPosition);
        jVar.E0(currentPosition, newPosition);
        a.AbstractC0014a arguments = tabSelectionEvent.getArguments();
        if (arguments != null) {
            if (arguments instanceof a.AbstractC0014a.FinderCategoryDeepLink) {
                f2 f2Var = jVar.content;
                f2 f2Var2 = f2Var instanceof f2 ? f2Var : null;
                if (f2Var2 != null) {
                    a.AbstractC0014a.FinderCategoryDeepLink finderCategoryDeepLink = (a.AbstractC0014a.FinderCategoryDeepLink) arguments;
                    f2Var2.s0(finderCategoryDeepLink.getLocationId(), finderCategoryDeepLink.getShowList(), finderCategoryDeepLink.getCategory(), finderCategoryDeepLink.c(), finderCategoryDeepLink.b());
                }
            } else if (arguments instanceof a.AbstractC0014a.SearchDeepLink) {
                jVar.l0().a(jVar.content, ((a.AbstractC0014a.SearchDeepLink) arguments).getSearchTerm());
            } else {
                if (!(arguments instanceof a.AbstractC0014a.TripsDeepLink)) {
                    throw new NoWhenBranchMatchedException();
                }
                Fragment fragment = jVar.content;
                if (fragment != null && (b0VarOrElse = jVar.k0().orElse(null)) != null) {
                    b0VarOrElse.b(fragment, ((a.AbstractC0014a.TripsDeepLink) arguments).getUri());
                }
            }
        }
        com.disney.wdpro.park.morescreen.viewmodels.e eVar2 = jVar.viewModelBadge;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelBadge");
        } else {
            eVar = eVar2;
        }
        eVar.S();
    }

    private final void r0(Fragment fragment) {
        if (((com.disney.wdpro.commons.f) this).screenReporter.isPresent()) {
            com.disney.wdpro.commons.f fVar = fragment instanceof com.disney.wdpro.commons.f ? (com.disney.wdpro.commons.f) fragment : null;
            if (fVar != null) {
                Object obj = ((com.disney.wdpro.commons.f) this).screenReporter.get();
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                km.b.b((km.b) obj, fVar.getScreenKey(), (String) null, (String) null, 6, (Object) null);
            }
        }
    }

    private final Pair<String, Function0<Fragment>> s0(int position) {
        w wVarO;
        List listB;
        k0 k0Var;
        Function0 function0 = null;
        if (j0().getType() != i0.a.TRIP_EXPLORE) {
            if (position == 0) {
                function0 = new Function0() { // from class: com.disney.wdpro.park.finder.f
                    public final Object invoke() {
                        return j.t0(this.a);
                    }
                };
            } else if (position == 1) {
                function0 = new Function0() { // from class: com.disney.wdpro.park.finder.g
                    public final Object invoke() {
                        return j.u0();
                    }
                };
            } else if (position == 3) {
                function0 = new Function0() { // from class: com.disney.wdpro.park.finder.h
                    public final Object invoke() {
                        return j.v0(this.a);
                    }
                };
            } else if (position == 4) {
                function0 = new Function0() { // from class: com.disney.wdpro.park.finder.i
                    public final Object invoke() {
                        return j.w0(this.a);
                    }
                };
            }
            return TuplesKt.to("Tab:" + position, function0);
        }
        x xVarG0 = g0();
        q0 q0Var = xVarG0 instanceof q0 ? (q0) xVarG0 : null;
        if (q0Var == null || (wVarO = q0Var.o()) == null || (listB = wVarO.b()) == null || (k0Var = (k0) CollectionsKt.getOrNull(listB, position)) == null) {
            return TuplesKt.to("Tab:" + position, (Object) null);
        }
        return TuplesKt.to("Tab:" + k0Var.e(), k0Var.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment t0(j jVar) {
        return jVar.i0().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f2 u0() {
        return f2.a.b(f2.Companion, "FinderMap", (String) null, false, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment v0(j jVar) {
        return jVar.l0().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment w0(j jVar) {
        return jVar.h0().a();
    }

    private final void x0() {
        View viewFindViewById;
        View view = getView();
        if (view == null || (viewFindViewById = view.findViewById(w6.tabContainer)) == null) {
            return;
        }
        viewFindViewById.setAlpha(1.0f);
    }

    public final void A0(@Nullable String searchTerm) {
        int iF0 = f0("explore", 3);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.t(iF0, new a.AbstractC0014a.SearchDeepLink(searchTerm));
    }

    public final void B0() {
        int iF0 = f0(q0.TAB_TYPE_HOME, 0);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        a.u(aVar, iF0, null, 2, null);
    }

    public final void C0() {
        int iF0 = f0(q0.TAB_TYPE_MORE, 4);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        a.u(aVar, iF0, null, 2, null);
    }

    public final void D0(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        int iF0 = f0(q0.TAB_TYPE_TRIP, 0);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        aVar.t(iF0, new a.AbstractC0014a.TripsDeepLink(string));
    }

    @NotNull
    public final x g0() {
        x xVar = this.configSource;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configSource");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final n h0() {
        n nVar = this.featureMenuFragmentProvider;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureMenuFragmentProvider");
        return null;
    }

    @NotNull
    public final o i0() {
        o oVar = this.homeFragmentProvider;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("homeFragmentProvider");
        return null;
    }

    @NotNull
    public final i0 j0() {
        i0 i0Var = this.navigationBarStrategy;
        if (i0Var != null) {
            return i0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationBarStrategy");
        return null;
    }

    @NotNull
    public final Optional<b0> k0() {
        Optional<b0> optional = this.optionalTripExploreTripsFragmentProvider;
        if (optional != null) {
            return optional;
        }
        Intrinsics.throwUninitializedPropertyAccessException("optionalTripExploreTripsFragmentProvider");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.settings.x l0() {
        com.disney.wdpro.park.settings.x xVar = this.searchConfig;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchConfig");
        return null;
    }

    @NotNull
    public final u1.c m0() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        im.a aVar = this.content;
        im.a aVar2 = aVar instanceof im.a ? aVar : null;
        return aVar2 != null && aVar2.onBackPressed();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onCreate(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Bundle bundle;
        super.onCreate(savedInstanceState);
        this.viewModel = (a) v1.d(this, m0()).a(a.class);
        this.viewModelBadge = (com.disney.wdpro.park.morescreen.viewmodels.e) v1.d(this, m0()).a(com.disney.wdpro.park.morescreen.viewmodels.e.class);
        if (savedInstanceState == null || (bundle = savedInstanceState.getBundle(STATE_VIEWMODEL)) == null) {
            return;
        }
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.r(bundle);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(y6.baymax_fragment_tab, container, false);
    }

    public void onResume() {
        super.onResume();
        x0();
        r0(this.content);
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        outState.putBundle(STATE_VIEWMODEL, aVar.s());
        if (isResumed()) {
            r0(this.content);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        a aVar = null;
        if (savedInstanceState == null) {
            com.disney.wdpro.support.bottombar.b bVarCreateFragment = j0().createFragment();
            Intrinsics.checkNotNull(bVarCreateFragment, "null cannot be cast to non-null type com.disney.wdpro.support.bottombar.BottomNavigationBar");
            this.bar = bVarCreateFragment;
            n0 n0VarR = getChildFragmentManager().r();
            int i = w6.tabContainer;
            com.disney.wdpro.support.bottombar.b bVar = this.bar;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bar");
                bVar = null;
            }
            n0VarR.b(i, (Fragment) bVar).k();
            if (j0().getType() == i0.a.TRIP_EXPLORE) {
                o0();
            } else {
                int iE0 = e0();
                a aVar2 = this.viewModel;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar2 = null;
                }
                a.u(aVar2, iE0, null, 2, null);
                this.hasSelectedInitialTab = true;
            }
        } else {
            com.disney.wdpro.support.bottombar.b bVarN0 = getChildFragmentManager().n0(w6.tabContainer);
            Intrinsics.checkNotNull(bVarN0, "null cannot be cast to non-null type com.disney.wdpro.support.bottombar.BottomNavigationBar");
            this.bar = bVarN0;
            this.content = getChildFragmentManager().n0(w6.fragmentContainer);
            this.hasSelectedInitialTab = true;
        }
        a0 a0Var = a0.INSTANCE;
        i0.a type = j0().getType();
        ViewGroup viewGroup = (ViewGroup) view.findViewById(w6.fragmentContainer);
        View viewFindViewById = view.findViewById(w6.tabContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        a0Var.e(type, viewGroup, (FrameLayout) viewFindViewById, this);
        com.disney.wdpro.support.bottombar.b bVar2 = this.bar;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bar");
            bVar2 = null;
        }
        bVar2.y(new com.disney.wdpro.support.bottombar.b.a() { // from class: com.disney.wdpro.park.finder.d
            public final void a(int i2) {
                j.p0(this.a, i2);
            }
        });
        a aVar3 = this.viewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar = aVar3;
        }
        aVar.v().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.park.finder.e
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                j.q0(this.a, (a.TabSelectionEvent) obj);
            }
        });
    }

    public final void y0(int position) {
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        a.u(aVar, position, null, 2, null);
    }

    public final void z0(@Nullable String locationId, boolean showList, @NotNull String category, @NotNull List<String> filterNameList, @NotNull List<String> filterIdList) {
        Intrinsics.checkNotNullParameter(category, ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM);
        Intrinsics.checkNotNullParameter(filterNameList, "filterNameList");
        Intrinsics.checkNotNullParameter(filterIdList, "filterIdList");
        int iF0 = f0(q0.TAB_TYPE_FINDER, 1);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.t(iF0, new a.AbstractC0014a.FinderCategoryDeepLink(locationId, showList, category, filterNameList, filterIdList));
    }
}
