package com.disney.wdpro.park.fragments;

import android.animation.ValueAnimator;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.FeatureMenuAnalytics;
import com.disney.wdpro.facility.model.FeatureMenuModule;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import com.disney.wdpro.park.u6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.android.material.appbar.AppBarLayout;
import com.squareup.otto.Subscribe;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J!\u0010\u000f\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020 2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0003J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\tJ\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\u0003R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bB\u0010C\u0012\u0004\bH\u0010\u0003\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lcom/disney/wdpro/park/fragments/d2;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "A0", "", "userAuthenticated", "T0", "(Z)V", "W0", "", "imageUrl", "", "defaultAvatar", "F0", "(Ljava/lang/String;I)V", "B0", "observeLiveData", "U0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "isHidden", "onHiddenChanged", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "logoutDataEvent", "onLogoutEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/park/morescreen/adapters/b;", "moreAdapter", "Lcom/disney/wdpro/park/morescreen/adapters/b;", "z0", "()Lcom/disney/wdpro/park/morescreen/adapters/b;", "setMoreAdapter", "(Lcom/disney/wdpro/park/morescreen/adapters/b;)V", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lkotlinx/coroutines/l0;", "y0", "()Lkotlinx/coroutines/l0;", "setIoDispatcher", "(Lkotlinx/coroutines/l0;)V", "getIoDispatcher$annotations", "Lcom/disney/wdpro/park/morescreen/viewmodels/e;", "moreViewModel", "Lcom/disney/wdpro/park/morescreen/viewmodels/e;", "Lbn/b;", "navigatorExecutor", "Lbn/b;", "Lcom/disney/wdpro/facility/model/FeatureMenuAnalytics;", "featureMenuAnalytics", "Lcom/disney/wdpro/facility/model/FeatureMenuAnalytics;", "firstTime", "Z", "Lg40/f;", "binding", "Lg40/f;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d2 extends com.disney.wdpro.commons.f {

    @NotNull
    public static final String DESTINATION_HKDL = "HKDL";

    @NotNull
    public static final String FEATURE_MENU_SCREEN_REPORTER_KEY = "moreKey";
    public static final double OFFSET_END_ANIMATION_FACTOR = 0.8d;
    public static final double OFFSET_START_ANIMATION_FACTOR = 0.4d;
    public static final long SIGN_OUT_EXPAND_HEADER_DURATION = 1200;

    @Nullable
    private g40.f binding;

    @Nullable
    private FeatureMenuAnalytics featureMenuAnalytics;
    private boolean firstTime = true;

    @Inject
    public kotlinx.coroutines.l0 ioDispatcher;
    private LinearLayoutManager layoutManager;

    @Inject
    public com.disney.wdpro.park.morescreen.adapters.b moreAdapter;
    private com.disney.wdpro.park.morescreen.viewmodels.e moreViewModel;
    private bn.b navigatorExecutor;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.d2$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/fragments/d2$a;", "", "<init>", "()V", "Lcom/disney/wdpro/park/fragments/d2;", "a", "()Lcom/disney/wdpro/park/fragments/d2;", "", "SIGN_OUT_EXPAND_HEADER_DURATION", "J", "", "OFFSET_START_ANIMATION_FACTOR", "D", "OFFSET_END_ANIMATION_FACTOR", "", "FEATURE_MENU_SCREEN_REPORTER_KEY", "Ljava/lang/String;", "DESTINATION_HKDL", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d2 a() {
            return new d2();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/fragments/d2$b", "Lcom/google/android/material/appbar/AppBarLayout$Behavior$a;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "", "a", "(Lcom/google/android/material/appbar/AppBarLayout;)Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends AppBarLayout.Behavior.a {
        b() {
        }

        public boolean a(AppBarLayout appBarLayout) {
            Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.fragments.MoreFragment$observeLiveData$8$1", f = "MoreFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FeatureMenuAnalytics $analytics;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FeatureMenuAnalytics featureMenuAnalytics, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$analytics = featureMenuAnalytics;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d2.this.new c(this.$analytics, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d2.this.featureMenuAnalytics = this.$analytics;
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public d2() {
        setScreenKey(FEATURE_MENU_SCREEN_REPORTER_KEY);
        setScreenNameAutoSent(false);
    }

    private final void A0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.layoutManager = linearLayoutManager;
        g40.f fVar = this.binding;
        if (fVar != null && (recyclerView2 = fVar.moreScreenRecyclerView) != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        g40.f fVar2 = this.binding;
        if (fVar2 != null && (recyclerView = fVar2.moreScreenRecyclerView) != null) {
            recyclerView.setAdapter(z0());
        }
        B0();
    }

    private final void B0() {
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        AppBarLayout appBarLayout;
        z0().h0(new Function1() { // from class: com.disney.wdpro.park.fragments.b2
            public final Object invoke(Object obj) {
                return d2.C0(this.a, (ActionItemWithStringIcon) obj);
            }
        });
        g40.f fVar = this.binding;
        if (fVar != null && (appBarLayout = fVar.appBarLayout) != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.h() { // from class: com.disney.wdpro.park.fragments.c2
                public final void a(AppBarLayout appBarLayout2, int i) {
                    d2.D0(this.a, appBarLayout2, i);
                }
            });
        }
        g40.f fVar2 = this.binding;
        if (fVar2 == null || (recyclerView = fVar2.moreScreenRecyclerView) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.park.fragments.q1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                d2.E0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C0(d2 d2Var, ActionItemWithStringIcon actionItemWithStringIcon) {
        Intrinsics.checkNotNullParameter(actionItemWithStringIcon, "actionItem");
        NavigationEntry<?> navigationEntry = actionItemWithStringIcon.getNavigationEntry();
        if (navigationEntry != null) {
            com.disney.wdpro.park.morescreen.viewmodels.e eVar = d2Var.moreViewModel;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
                eVar = null;
            }
            eVar.b0(actionItemWithStringIcon);
            bn.b bVar = d2Var.navigatorExecutor;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigatorExecutor");
                bVar = null;
            }
            bVar.navigate((String) null, navigationEntry);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(d2 d2Var, AppBarLayout appBarLayout, int i) {
        g40.r rVar;
        RelativeLayout root;
        g40.r rVar2;
        RelativeLayout root2;
        g40.r rVar3;
        RelativeLayout root3;
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        int iAbs = Math.abs(i);
        if (iAbs <= ((double) totalScrollRange) * 0.4d) {
            g40.f fVar = d2Var.binding;
            if (fVar == null || (rVar = fVar.profileHeader) == null || (root = rVar.getRoot()) == null) {
                return;
            }
            root.setAlpha(1.0f);
            return;
        }
        double d2 = iAbs / totalScrollRange;
        if (d2 > 0.8d) {
            g40.f fVar2 = d2Var.binding;
            if (fVar2 == null || (rVar3 = fVar2.profileHeader) == null || (root3 = rVar3.getRoot()) == null) {
                return;
            }
            root3.setAlpha(ActionSheetAnimator.FINAL_POSITION_ZERO);
            return;
        }
        double d3 = (d2 - 0.4d) / 0.4d;
        g40.f fVar3 = d2Var.binding;
        if (fVar3 == null || (rVar2 = fVar3.profileHeader) == null || (root2 = rVar2.getRoot()) == null) {
            return;
        }
        root2.setAlpha((float) (((double) 1) - d3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(d2 d2Var) {
        AppBarLayout appBarLayout;
        int itemCount = d2Var.z0().getItemCount();
        LinearLayoutManager linearLayoutManager = d2Var.layoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        LinearLayoutManager linearLayoutManager2 = d2Var.layoutManager;
        if (linearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager2 = null;
        }
        if ((linearLayoutManager2.findLastCompletelyVisibleItemPosition() - iFindFirstCompletelyVisibleItemPosition) + 1 == itemCount) {
            g40.f fVar = d2Var.binding;
            ViewGroup.LayoutParams layoutParams = (fVar == null || (appBarLayout = fVar.appBarLayout) == null) ? null : appBarLayout.getLayoutParams();
            CoordinatorLayout.f fVar2 = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
            CoordinatorLayout.c cVarF = fVar2 != null ? fVar2.f() : null;
            AppBarLayout.Behavior behavior = cVarF instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) cVarF : null;
            if (behavior != null) {
                behavior.Q(new b());
            }
        }
    }

    private final void F0(String imageUrl, int defaultAvatar) {
        RequestCreator requestCreatorLoad;
        g40.r rVar;
        if (imageUrl == null || imageUrl.length() == 0) {
            requestCreatorLoad = Picasso.get().load(defaultAvatar);
            Intrinsics.checkNotNull(requestCreatorLoad);
        } else {
            requestCreatorLoad = Picasso.get().load(imageUrl);
            Intrinsics.checkNotNull(requestCreatorLoad);
        }
        RequestCreator requestCreatorNoPlaceholder = requestCreatorLoad.fit().noPlaceholder();
        g40.f fVar = this.binding;
        requestCreatorNoPlaceholder.into((fVar == null || (rVar = fVar.profileHeader) == null) ? null : rVar.avatarImage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(d2 d2Var, UserMinimumProfile userMinimumProfile) {
        g40.r rVar;
        TextView textView;
        String imageCharacterBanner = null;
        if (userMinimumProfile != null) {
            g40.f fVar = d2Var.binding;
            if (fVar != null && (rVar = fVar.profileHeader) != null && (textView = rVar.userName) != null) {
                Context context = d2Var.getContext();
                textView.setText(context != null ? context.getString(z6.profile_first_last_name, userMinimumProfile.getFirstName(), userMinimumProfile.getLastName()) : null);
            }
            Avatar avatar = userMinimumProfile.getAvatar();
            if (avatar != null) {
                imageCharacterBanner = avatar.getImageCharacterBanner();
            }
        }
        d2Var.F0(imageCharacterBanner, u6.more_default_avatar_mickey);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K0(d2 d2Var, List list) {
        if (list != null) {
            d2Var.z0().f0(list);
            com.disney.wdpro.park.morescreen.viewmodels.e eVar = d2Var.moreViewModel;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
                eVar = null;
            }
            eVar.j0(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L0(d2 d2Var, Boolean bool) {
        if (bool != null) {
            d2Var.T0(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(d2 d2Var, Void r1) {
        d2Var.U0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(d2 d2Var, String str) {
        g40.r rVar;
        TextView textView;
        g40.f fVar = d2Var.binding;
        if (fVar != null && (rVar = fVar.profileHeader) != null && (textView = rVar.welcomeText) != null) {
            textView.setText(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P0(d2 d2Var, String str) {
        int viewTypePosition = d2Var.z0().getViewTypePosition(new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.park.fragments.r1
            public final int getViewType() {
                return d2.Q0();
            }
        });
        if (viewTypePosition != -1) {
            d2Var.z0().notifyItemChanged(viewTypePosition);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q0() {
        return 1005;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R0(d2 d2Var, com.disney.wdpro.dash.g gVar) {
        com.disney.wdpro.park.morescreen.viewmodels.e eVar = d2Var.moreViewModel;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar = null;
        }
        Intrinsics.checkNotNull(gVar);
        eVar.l0((FeatureMenuModule) CollectionsKt.firstOrNull(gVar));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S0(d2 d2Var, FeatureMenuAnalytics featureMenuAnalytics) {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(d2Var), d2Var.y0(), (kotlinx.coroutines.r0) null, d2Var.new c(featureMenuAnalytics, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    private final void T0(boolean userAuthenticated) {
        g40.r rVar;
        g40.r rVar2;
        ImageView imageView;
        g40.r rVar3;
        ConstraintLayout constraintLayout;
        g40.r rVar4;
        ConstraintLayout constraintLayout2;
        com.disney.wdpro.park.morescreen.viewmodels.e eVar = null;
        if (userAuthenticated) {
            g40.f fVar = this.binding;
            if (fVar != null && (rVar4 = fVar.profileHeader) != null && (constraintLayout2 = rVar4.userDataContainer) != null) {
                constraintLayout2.setVisibility(0);
            }
            com.disney.wdpro.park.morescreen.viewmodels.e eVar2 = this.moreViewModel;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            } else {
                eVar = eVar2;
            }
            eVar.g0();
            if (Intrinsics.areEqual(getParkAppConfiguration().h(), DESTINATION_HKDL)) {
                return;
            }
            W0();
            return;
        }
        g40.f fVar2 = this.binding;
        if (fVar2 != null && (rVar3 = fVar2.profileHeader) != null && (constraintLayout = rVar3.userDataContainer) != null) {
            constraintLayout.setVisibility(8);
        }
        F0(null, u6.more_default_avatar_image);
        g40.f fVar3 = this.binding;
        if (fVar3 != null && (rVar2 = fVar3.profileHeader) != null && (imageView = rVar2.avatarImage) != null) {
            imageView.setOnClickListener(null);
        }
        g40.f fVar4 = this.binding;
        com.disney.wdpro.support.util.b.C((fVar4 == null || (rVar = fVar4.profileHeader) == null) ? null : rVar.avatarImage, new String[]{null});
    }

    private final void U0() {
        final g40.f fVar = this.binding;
        if (fVar != null) {
            CoordinatorLayout.f layoutParams = fVar.appBarLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            AppBarLayout.Behavior behaviorF = layoutParams.f();
            Intrinsics.checkNotNull(behaviorF, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.Behavior");
            final AppBarLayout.Behavior behavior = behaviorF;
            fVar.moreScreenRecyclerView.smoothScrollToPosition(0);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(new int[0]);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.park.fragments.t1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d2.V0(behavior, fVar, valueAnimator);
                }
            });
            valueAnimatorOfInt.setIntValues(fVar.appBarLayout.getTotalScrollRange() * (-1), 0);
            valueAnimatorOfInt.setDuration(SIGN_OUT_EXPAND_HEADER_DURATION);
            valueAnimatorOfInt.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(AppBarLayout.Behavior behavior, g40.f fVar, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        behavior.c(((Integer) animatedValue).intValue());
        fVar.appBarLayout.requestLayout();
    }

    private final void W0() {
        g40.r rVar;
        g40.r rVar2;
        ImageView imageView;
        g40.f fVar = this.binding;
        if (fVar != null && (rVar2 = fVar.profileHeader) != null && (imageView = rVar2.avatarImage) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.s1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d2.X0(this.a, view);
                }
            });
        }
        g40.f fVar2 = this.binding;
        com.disney.wdpro.support.util.b.C((fVar2 == null || (rVar = fVar2.profileHeader) == null) ? null : rVar.avatarImage, new String[]{getString(z6.banner_header_avatar_image_accessibility)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(d2 d2Var, View view) {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) d2Var).childNavigator;
        Context contextRequireContext = d2Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        cVar.t(com.disney.wdpro.commons.deeplink.q0.a(contextRequireContext, com.disney.wdpro.commons.deeplink.i0.AVATAR_SELECTION.getLink())).navigate();
    }

    private final void observeLiveData() {
        com.disney.wdpro.park.morescreen.viewmodels.e eVar = this.moreViewModel;
        com.disney.wdpro.park.morescreen.viewmodels.e eVar2 = null;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar = null;
        }
        eVar.Y().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.p1
            public final Object invoke(Object obj) {
                return d2.G0(this.a, (UserMinimumProfile) obj);
            }
        }));
        com.disney.wdpro.park.morescreen.viewmodels.e eVar3 = this.moreViewModel;
        if (eVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar3 = null;
        }
        eVar3.c0().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.u1
            public final Object invoke(Object obj) {
                return d2.K0(this.a, (List) obj);
            }
        }));
        com.disney.wdpro.park.morescreen.viewmodels.e eVar4 = this.moreViewModel;
        if (eVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar4 = null;
        }
        eVar4.Q().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.v1
            public final Object invoke(Object obj) {
                return d2.L0(this.a, (Boolean) obj);
            }
        }));
        com.disney.wdpro.park.morescreen.viewmodels.e eVar5 = this.moreViewModel;
        if (eVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar5 = null;
        }
        eVar5.P().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.w1
            public final Object invoke(Object obj) {
                return d2.M0(this.a, (Void) obj);
            }
        }));
        com.disney.wdpro.park.morescreen.viewmodels.e eVar6 = this.moreViewModel;
        if (eVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar6 = null;
        }
        eVar6.W().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.x1
            public final Object invoke(Object obj) {
                return d2.O0(this.a, (String) obj);
            }
        }));
        com.disney.wdpro.park.morescreen.viewmodels.e eVar7 = this.moreViewModel;
        if (eVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar7 = null;
        }
        eVar7.X().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.y1
            public final Object invoke(Object obj) {
                return d2.P0(this.a, (String) obj);
            }
        }));
        com.disney.wdpro.park.morescreen.viewmodels.e eVar8 = this.moreViewModel;
        if (eVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar8 = null;
        }
        eVar8.V().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.z1
            public final Object invoke(Object obj) {
                return d2.R0(this.a, (com.disney.wdpro.dash.g) obj);
            }
        }));
        com.disney.wdpro.park.morescreen.viewmodels.e eVar9 = this.moreViewModel;
        if (eVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
        } else {
            eVar2 = eVar9;
        }
        eVar2.T().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.park.fragments.a2
            public final Object invoke(Object obj) {
                return d2.S0(this.a, (FeatureMenuAnalytics) obj);
            }
        }));
    }

    @NotNull
    public String getAnalyticsPageName() {
        FeatureMenuAnalytics featureMenuAnalytics = this.featureMenuAnalytics;
        String loadState = featureMenuAnalytics != null ? featureMenuAnalytics.getLoadState() : null;
        return loadState == null ? "" : loadState;
    }

    @NotNull
    public final com.disney.wdpro.commons.n getParkAppConfiguration() {
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        com.google.common.base.s.F(context instanceof bn.b, "activity must implement " + bn.b.class.getName(), new Object[0]);
        this.navigatorExecutor = (bn.b) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.moreViewModel = (com.disney.wdpro.park.morescreen.viewmodels.e) androidx.lifecycle.v1.d(this, getViewModelFactory()).a(com.disney.wdpro.park.morescreen.viewmodels.e.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        CoordinatorLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g40.f fVarC = g40.f.c(inflater, container, false);
        this.binding = fVarC;
        return (fVarC == null || (root = fVarC.getRoot()) == null) ? inflater.inflate(x6.fragment_baymax_more, container, false) : root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onHiddenChanged(boolean isHidden) {
        com.disney.wdpro.park.morescreen.viewmodels.e eVar;
        super.onHiddenChanged(isHidden);
        if (isHidden || (eVar = this.moreViewModel) == null) {
            return;
        }
        com.disney.wdpro.park.morescreen.viewmodels.e eVar2 = null;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar = null;
        }
        eVar.m0();
        com.disney.wdpro.park.morescreen.viewmodels.e eVar3 = this.moreViewModel;
        if (eVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
        } else {
            eVar2 = eVar3;
        }
        eVar2.h0();
    }

    @Subscribe
    public final void onLogoutEvent(@NotNull ProfileManager.LogoutDataEvent logoutDataEvent) {
        Intrinsics.checkNotNullParameter(logoutDataEvent, "logoutDataEvent");
        com.disney.wdpro.park.morescreen.viewmodels.e eVar = this.moreViewModel;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar = null;
        }
        eVar.e0();
        androidx.fragment.app.r activity = getActivity();
        Object systemService = activity != null ? activity.getSystemService("notification") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancelAll();
    }

    public void onResume() {
        com.disney.wdpro.park.morescreen.viewmodels.e eVar;
        super.onResume();
        com.disney.wdpro.park.morescreen.viewmodels.e eVar2 = this.moreViewModel;
        com.disney.wdpro.park.morescreen.viewmodels.e eVar3 = null;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar2 = null;
        }
        eVar2.S();
        com.disney.wdpro.park.morescreen.viewmodels.e eVar4 = this.moreViewModel;
        if (eVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar4 = null;
        }
        eVar4.R();
        if (isHidden() || (eVar = this.moreViewModel) == null) {
            return;
        }
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar = null;
        }
        eVar.m0();
        if (this.firstTime) {
            com.disney.wdpro.park.morescreen.viewmodels.e eVar5 = this.moreViewModel;
            if (eVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            } else {
                eVar3 = eVar5;
            }
            eVar3.h0();
            this.firstTime = false;
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        observeLiveData();
        A0();
    }

    @NotNull
    public final kotlinx.coroutines.l0 y0() {
        kotlinx.coroutines.l0 l0Var = this.ioDispatcher;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.morescreen.adapters.b z0() {
        com.disney.wdpro.park.morescreen.adapters.b bVar = this.moreAdapter;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("moreAdapter");
        return null;
    }
}
