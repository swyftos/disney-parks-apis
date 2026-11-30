package com.disney.wdpro.support.bottombar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$plurals;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.databinding.BottomNavigationLayoutBinding;
import com.disney.wdpro.support.views.BottomBarImageView;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.google.android.material.tabs.TabLayout;
import java.util.Arrays;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: BottomNavigationFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 N2\u00020\u0001:\u0003NOPB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010*R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020(028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b=\u0010>\u0012\u0004\bC\u0010\u0003\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "", "badgeListener", "", "index", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "item", "itemCount", "Landroid/view/View;", "getTabView", "(ILcom/disney/wdpro/support/bottombar/BottomTabBarItem;I)Landroid/view/View;", "Landroid/content/Context;", "context", "getView", "(Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;Landroid/content/Context;II)Landroid/view/View;", "", "getBadgeMessageForAccessibility", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "", "suppressBadgeIfSelected", "Z", "Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", "viewModel", "Lcom/disney/wdpro/support/bottombar/BottomBarViewModel;", "Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Navigator;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Navigator;", "shouldAnimateItems", "Lkotlinx/coroutines/flow/MutableStateFlow;", "wasBadgeSet", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/GlueTextUtil;)V", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getIoDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setIoDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "getIoDispatcher$annotations", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/support/databinding/BottomNavigationLayoutBinding;", "binding", "Lcom/disney/wdpro/support/databinding/BottomNavigationLayoutBinding;", "Companion", "DefaultNavigator", "Navigator", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomNavigationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigationFragment.kt\ncom/disney/wdpro/support/bottombar/BottomNavigationFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,319:1\n1#2:320\n256#3,2:321\n256#3,2:323\n*S KotlinDebug\n*F\n+ 1 BottomNavigationFragment.kt\ncom/disney/wdpro/support/bottombar/BottomNavigationFragment\n*L\n256#1:321,2\n263#1:323,2\n*E\n"})
public final class BottomNavigationFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int currentTabPosition;
    private BottomNavigationLayoutBinding binding;

    @Inject
    public GlueTextUtil glueTextUtil;

    @Inject
    public CoroutineDispatcher ioDispatcher;
    private boolean shouldAnimateItems;
    private boolean suppressBadgeIfSelected;
    private BottomBarViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private Navigator navigator = new DefaultNavigator();
    private final MutableStateFlow<Boolean> wasBadgeSet = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Navigator;", "", "navigateToTab", "", "item", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Navigator {
        void navigateToTab(Pair<Integer, BottomTabBarItem> item);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.BottomNavigationFragment$getBadgeMessageForAccessibility$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment", f = "BottomNavigationFragment.kt", i = {0, 1, 1, 2, 2, 2}, l = {279, 280, 281}, m = "getBadgeMessageForAccessibility", n = {"this", "this", "msgCountAsync", "this", "msgCountAsync", "msgCountVPW"}, s = {"L$0", "L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class C12911 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12911(Continuation<? super C12911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BottomNavigationFragment.this.getBadgeMessageForAccessibility(this);
        }
    }

    @Named("ioDispatcher")
    public static /* synthetic */ void getIoDispatcher$annotations() {
    }

    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$DefaultNavigator;", "Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Navigator;", "(Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment;)V", "navigateToTab", "", "item", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class DefaultNavigator implements Navigator {
        public DefaultNavigator() {
        }

        @Override // com.disney.wdpro.support.bottombar.BottomNavigationFragment.Navigator
        public void navigateToTab(Pair<Integer, BottomTabBarItem> item) {
            Intrinsics.checkNotNullParameter(item, "item");
            int iIntValue = item.getFirst().intValue();
            NavigationEntry<?> navigationEntry = item.getSecond().getNavigationEntry();
            if (navigationEntry instanceof IntentNavigationEntry) {
                Intent target = ((IntentNavigationEntry) navigationEntry).getTarget();
                Intrinsics.checkNotNull(target, "null cannot be cast to non-null type android.content.Intent");
                target.putExtra("TAB_POSITION", iIntValue);
            }
            KeyEventDispatcher.Component activity = BottomNavigationFragment.this.getActivity();
            NavigationExecutor navigationExecutor = activity instanceof NavigationExecutor ? (NavigationExecutor) activity : null;
            if (navigationExecutor != null) {
                navigationExecutor.navigate(null, navigationEntry);
            }
        }
    }

    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR(\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010\r\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\rR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\rR\u0014\u0010\u001f\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment$Companion;", "", "<init>", "()V", "", "position", "", "animateItems", "suppressBadgeIfSelected", "Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment;", "newInstance", "(IZZ)Lcom/disney/wdpro/support/bottombar/BottomNavigationFragment;", "currentTabPosition", "I", "getCurrentTabPosition", "()I", "setCurrentTabPosition", "(I)V", "getCurrentTabPosition$annotations", "", "ANIMATE_ITEMS", "Ljava/lang/String;", "", "DOUBLE_TAP_PROTECTION", "J", "STATE_VIEWMODEL", "SUPPRESS_BADGE_IF_SELECTED", "TAB_ACTION_SHEET", "TAB_FINDER", "TAB_HOME", "TAB_MORE", "TAB_POSITION", "TAB_SEARCH", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getCurrentTabPosition() {
            return BottomNavigationFragment.currentTabPosition;
        }

        public final void setCurrentTabPosition(int i) {
            BottomNavigationFragment.currentTabPosition = i;
        }

        public static /* synthetic */ BottomNavigationFragment newInstance$default(Companion companion, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = companion.getCurrentTabPosition();
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return companion.newInstance(i, z, z2);
        }

        @JvmOverloads
        public final BottomNavigationFragment newInstance(int position, boolean animateItems, boolean suppressBadgeIfSelected) {
            BottomNavigationFragment bottomNavigationFragment = new BottomNavigationFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("TAB_POSITION", position);
            bundle.putBoolean("ANIMATE_ITEMS", animateItems);
            bundle.putBoolean("SUPPRESS_BADGE_IF_SELECTED", suppressBadgeIfSelected);
            bottomNavigationFragment.setArguments(bundle);
            return bottomNavigationFragment;
        }
    }

    public final GlueTextUtil getGlueTextUtil() {
        GlueTextUtil glueTextUtil = this.glueTextUtil;
        if (glueTextUtil != null) {
            return glueTextUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final CoroutineDispatcher getIoDispatcher() {
        CoroutineDispatcher coroutineDispatcher = this.ioDispatcher;
        if (coroutineDispatcher != null) {
            return coroutineDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.viewModel = (BottomBarViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(BottomBarViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BottomNavigationLayoutBinding bottomNavigationLayoutBindingInflate = BottomNavigationLayoutBinding.inflate(inflater, container, false);
        this.binding = bottomNavigationLayoutBindingInflate;
        LinearLayout root = bottomNavigationLayoutBindingInflate != null ? bottomNavigationLayoutBindingInflate.getRoot() : null;
        return root != null ? root : inflater.inflate(R$layout.bottom_navigation_layout, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final BottomNavigationLayoutBinding bottomNavigationLayoutBinding = this.binding;
        BottomBarViewModel bottomBarViewModel = null;
        if (bottomNavigationLayoutBinding != null) {
            BottomBarViewModel bottomBarViewModel2 = this.viewModel;
            if (bottomBarViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bottomBarViewModel2 = null;
            }
            manage(bottomBarViewModel2.items()).observe(getViewLifecycleOwner(), new BottomNavigationFragment$sam$androidx_lifecycle_Observer$0(new BottomNavigationFragment$onViewCreated$1$1(bottomNavigationLayoutBinding, this, view)));
            BottomBarViewModel bottomBarViewModel3 = this.viewModel;
            if (bottomBarViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bottomBarViewModel3 = null;
            }
            manage(bottomBarViewModel3.tabBarItemSelected()).observe(getViewLifecycleOwner(), new BottomNavigationFragment$sam$androidx_lifecycle_Observer$0(new Function1<Pair<? extends Integer, ? extends BottomTabBarItem>, Unit>() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$onViewCreated$1$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends BottomTabBarItem> pair) {
                    invoke2((Pair<Integer, BottomTabBarItem>) pair);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Pair<Integer, BottomTabBarItem> pair) {
                    TabLayout tabLayout = bottomNavigationLayoutBinding.bottomTabBar;
                    BottomNavigationFragment.Companion companion = BottomNavigationFragment.INSTANCE;
                    TabLayout.Tab tabAt = tabLayout.getTabAt(companion.getCurrentTabPosition());
                    View customView = tabAt != null ? tabAt.getCustomView() : null;
                    if (customView != null) {
                        customView.setSelected(false);
                    }
                    Intrinsics.checkNotNull(pair);
                    companion.setCurrentTabPosition(pair.getFirst().intValue());
                    TabLayout.Tab tabAt2 = bottomNavigationLayoutBinding.bottomTabBar.getTabAt(companion.getCurrentTabPosition());
                    View customView2 = tabAt2 != null ? tabAt2.getCustomView() : null;
                    if (customView2 == null) {
                        return;
                    }
                    customView2.setSelected(true);
                }
            }));
        }
        BottomBarViewModel bottomBarViewModel4 = this.viewModel;
        if (bottomBarViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel4 = null;
        }
        manage(bottomBarViewModel4.navigateToSelectedItem()).observe(getViewLifecycleOwner(), new BottomNavigationFragment$sam$androidx_lifecycle_Observer$0(new Function1<Pair<? extends Integer, ? extends BottomTabBarItem>, Unit>() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment.onViewCreated.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends BottomTabBarItem> pair) {
                invoke2((Pair<Integer, BottomTabBarItem>) pair);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<Integer, BottomTabBarItem> pair) {
                Intrinsics.checkNotNull(pair);
                if (pair.getFirst().intValue() != 2) {
                    BottomNavigationFragment.this.navigator.navigateToTab(pair);
                } else {
                    BottomNavigationFragment.this.new DefaultNavigator().navigateToTab(pair);
                }
            }
        }));
        Bundle arguments = getArguments();
        this.shouldAnimateItems = arguments != null ? arguments.getBoolean("ANIMATE_ITEMS", false) : false;
        Bundle arguments2 = getArguments();
        this.suppressBadgeIfSelected = arguments2 != null ? arguments2.getBoolean("SUPPRESS_BADGE_IF_SELECTED", false) : false;
        if (savedInstanceState == null) {
            BottomBarViewModel bottomBarViewModel5 = this.viewModel;
            if (bottomBarViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bottomBarViewModel = bottomBarViewModel5;
            }
            Bundle arguments3 = getArguments();
            bottomBarViewModel.setSelectedTabPosition(arguments3 != null ? arguments3.getInt("TAB_POSITION", 0) : currentTabPosition, false);
            return;
        }
        Bundle bundle = savedInstanceState.getBundle("BottomBarViewModelState");
        if (bundle != null) {
            BottomBarViewModel bottomBarViewModel6 = this.viewModel;
            if (bottomBarViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bottomBarViewModel = bottomBarViewModel6;
            }
            bottomBarViewModel.restoreState(bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void badgeListener() {
        BottomBarViewModel bottomBarViewModel = this.viewModel;
        BottomBarViewModel bottomBarViewModel2 = null;
        if (bottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel = null;
        }
        bottomBarViewModel.badgeInBottomBar().removeObservers(getViewLifecycleOwner());
        BottomBarViewModel bottomBarViewModel3 = this.viewModel;
        if (bottomBarViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bottomBarViewModel2 = bottomBarViewModel3;
        }
        manage(bottomBarViewModel2.badgeInBottomBar()).observe(getViewLifecycleOwner(), new BottomNavigationFragment$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment.badgeListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                TabLayout tabLayout;
                TabLayout.Tab tabAt;
                BottomNavigationLayoutBinding bottomNavigationLayoutBinding = BottomNavigationFragment.this.binding;
                View customView = (bottomNavigationLayoutBinding == null || (tabLayout = bottomNavigationLayoutBinding.bottomTabBar) == null || (tabAt = tabLayout.getTabAt(4)) == null) ? null : tabAt.getCustomView();
                boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
                if (customView != null) {
                    BottomNavigationFragment bottomNavigationFragment = BottomNavigationFragment.this;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(bottomNavigationFragment), bottomNavigationFragment.getIoDispatcher(), null, new BottomNavigationFragment$badgeListener$1$1$1(customView, bottomNavigationFragment, zAreEqual, null), 2, null);
                }
            }
        }));
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        BottomBarViewModel bottomBarViewModel = this.viewModel;
        if (bottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel = null;
        }
        outState.putBundle("BottomBarViewModelState", bottomBarViewModel.saveState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getTabView(final int index, final BottomTabBarItem item, int itemCount) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        View view = getView(item, contextRequireContext, index, itemCount);
        view.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment.getTabView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(700L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                String animationAsset = item.getAnimationAsset();
                if (animationAsset != null && animationAsset.length() != 0 && (view2 instanceof LottieAnimationView)) {
                    ((LottieAnimationView) view2).cancelAnimation();
                }
                BottomBarViewModel bottomBarViewModel = this.viewModel;
                if (bottomBarViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    bottomBarViewModel = null;
                }
                bottomBarViewModel.setSelectedTabPosition(index, true);
            }
        });
        return view;
    }

    @SuppressLint({"InflateParams"})
    private final View getView(BottomTabBarItem item, Context context, int index, int itemCount) {
        String animationAsset = item.getAnimationAsset();
        if (animationAsset != null && animationAsset.length() != 0) {
            View view = LayoutInflater.from(context).inflate(R$layout.tab_animated_item_bottom, (ViewGroup) null);
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R$id.tab_animated_icon);
            lottieAnimationView.setAnimation(item.getAnimationAsset());
            lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (this.shouldAnimateItems) {
                lottieAnimationView.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        lottieAnimationView.playAnimation();
                    }
                }, item.getAnimationDelay());
            }
            String string = view.getContext().getString(R$string.accessibility_bottombar_format);
            Intrinsics.checkNotNullExpressionValue(string, "view.context.getString(R…ibility_bottombar_format)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = getGlueTextUtil().getString(string);
            GlueTextUtil glueTextUtil = getGlueTextUtil();
            String string3 = view.getContext().getString(item.getTxt());
            Intrinsics.checkNotNullExpressionValue(string3, "view.context.getString(item.textResource())");
            String string4 = glueTextUtil.getString(string3);
            GlueTextUtil glueTextUtil2 = getGlueTextUtil();
            String string5 = view.getContext().getString(R$string.accessibility_tab_suffix);
            Intrinsics.checkNotNullExpressionValue(string5, "view.context.getString(R…accessibility_tab_suffix)");
            String str = String.format(string2, Arrays.copyOf(new Object[]{string4, glueTextUtil2.getString(string5), Integer.valueOf(index + 1), view.getContext().getString(R$string.accessibility_of_suffix), Integer.valueOf(itemCount)}, 5));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            if (item.getAccessibilityHint() != -1) {
                str = str + ", " + view.getContext().getString(item.getAccessibilityHint());
            }
            view.setContentDescription(str);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            view.setVisibility(item.getIsTabVisible() ? 0 : 8);
            return view;
        }
        BottomBarImageView bottomBarImageView = new BottomBarImageView(context);
        bottomBarImageView.setSuppressBadgeIfSelected(this.suppressBadgeIfSelected);
        bottomBarImageView.setId(R$id.tab_icon);
        bottomBarImageView.setImageResource(item.getIcon());
        bottomBarImageView.setVisibility(item.getIsTabVisible() ? 0 : 8);
        if (index == 4) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), getIoDispatcher(), null, new AnonymousClass2(bottomBarImageView, index, item, itemCount, null), 2, null);
            return bottomBarImageView;
        }
        BottomBarImageView.setContentDescription$default(bottomBarImageView, index, item, itemCount, null, 8, null);
        return bottomBarImageView;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.BottomNavigationFragment$getView$2, reason: invalid class name */
    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment$getView$2", f = "BottomNavigationFragment.kt", i = {}, l = {266, 267}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $index;
        final /* synthetic */ BottomTabBarItem $item;
        final /* synthetic */ int $itemCount;
        final /* synthetic */ BottomBarImageView $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(BottomBarImageView bottomBarImageView, int i, BottomTabBarItem bottomTabBarItem, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$view = bottomBarImageView;
            this.$index = i;
            this.$item = bottomTabBarItem;
            this.$itemCount = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BottomNavigationFragment.this.new AnonymousClass2(this.$view, this.$index, this.$item, this.$itemCount, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r12, r3, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BottomNavigationFragment bottomNavigationFragment = BottomNavigationFragment.this;
                this.label = 1;
                obj = bottomNavigationFragment.getBadgeMessageForAccessibility(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String str = (String) obj;
            CoroutineContext coroutineContext = LifecycleOwnerKt.getLifecycleScope(BottomNavigationFragment.this).getCoroutineContext();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$index, this.$item, this.$itemCount, str, BottomNavigationFragment.this, null);
            this.label = 2;
        }

        /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.BottomNavigationFragment$getView$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BottomNavigationFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment$getView$2$1", f = "BottomNavigationFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $badgeMessage;
            final /* synthetic */ int $index;
            final /* synthetic */ BottomTabBarItem $item;
            final /* synthetic */ int $itemCount;
            final /* synthetic */ BottomBarImageView $view;
            int label;
            final /* synthetic */ BottomNavigationFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(BottomBarImageView bottomBarImageView, int i, BottomTabBarItem bottomTabBarItem, int i2, String str, BottomNavigationFragment bottomNavigationFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$view = bottomBarImageView;
                this.$index = i;
                this.$item = bottomTabBarItem;
                this.$itemCount = i2;
                this.$badgeMessage = str;
                this.this$0 = bottomNavigationFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$view, this.$index, this.$item, this.$itemCount, this.$badgeMessage, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$view.setContentDescription(this.$index, this.$item, this.$itemCount, this.$badgeMessage);
                this.this$0.wasBadgeSet.setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getBadgeMessageForAccessibility(Continuation<? super String> continuation) {
        C12911 c12911;
        int i;
        Integer num;
        int iIntValue;
        BottomBarViewModel bottomBarViewModel;
        Object objFirstOrNull;
        BottomNavigationFragment bottomNavigationFragment;
        int i2;
        int i3;
        int iIntValue2;
        if (continuation instanceof C12911) {
            c12911 = (C12911) continuation;
            int i4 = c12911.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c12911.label = i4 - Integer.MIN_VALUE;
            } else {
                c12911 = new C12911(continuation);
            }
        } else {
            c12911 = new C12911(continuation);
        }
        Object objFirstOrNull2 = c12911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c12911.label;
        BottomBarViewModel bottomBarViewModel2 = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objFirstOrNull2);
            BottomBarViewModel bottomBarViewModel3 = this.viewModel;
            if (bottomBarViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bottomBarViewModel3 = null;
            }
            Flow<Integer> messages = bottomBarViewModel3.getMessages("BADGE_IN_LIVE_CHAT");
            c12911.L$0 = this;
            c12911.label = 1;
            objFirstOrNull2 = FlowKt.firstOrNull(messages, c12911);
            if (objFirstOrNull2 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            this = (BottomNavigationFragment) c12911.L$0;
            ResultKt.throwOnFailure(objFirstOrNull2);
        } else {
            if (i5 == 2) {
                int i6 = c12911.I$0;
                BottomNavigationFragment bottomNavigationFragment2 = (BottomNavigationFragment) c12911.L$0;
                ResultKt.throwOnFailure(objFirstOrNull2);
                i = i6;
                this = bottomNavigationFragment2;
                num = (Integer) objFirstOrNull2;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                bottomBarViewModel = this.viewModel;
                if (bottomBarViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bottomBarViewModel2 = bottomBarViewModel;
                }
                Flow<Integer> messages2 = bottomBarViewModel2.getMessages("BADGE_IN_NOTIFICATION_CENTER");
                c12911.L$0 = this;
                c12911.I$0 = i;
                c12911.I$1 = iIntValue;
                c12911.label = 3;
                objFirstOrNull = FlowKt.firstOrNull(messages2, c12911);
                if (objFirstOrNull != coroutine_suspended) {
                    bottomNavigationFragment = this;
                    i2 = iIntValue;
                    objFirstOrNull2 = objFirstOrNull;
                    i3 = i;
                }
                return coroutine_suspended;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c12911.I$1;
            i3 = c12911.I$0;
            bottomNavigationFragment = (BottomNavigationFragment) c12911.L$0;
            ResultKt.throwOnFailure(objFirstOrNull2);
        }
        Integer num2 = (Integer) objFirstOrNull2;
        iIntValue2 = i3 + i2 + (num2 != null ? num2.intValue() : 0);
        if (iIntValue2 > 0) {
            String string = bottomNavigationFragment.getResources().getString(R$string.badge_accessibility_text);
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…badge_accessibility_text)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(GlueTextUtilKt.asGlueText(string), Arrays.copyOf(new Object[]{Boxing.boxInt(iIntValue2), bottomNavigationFragment.getResources().getQuantityString(R$plurals.new_notification, iIntValue2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "";
        Integer num3 = (Integer) objFirstOrNull2;
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        BottomBarViewModel bottomBarViewModel4 = this.viewModel;
        if (bottomBarViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bottomBarViewModel4 = null;
        }
        Flow<Integer> messages3 = bottomBarViewModel4.getMessages("BADGE_IN_VPW");
        c12911.L$0 = this;
        c12911.I$0 = iIntValue3;
        c12911.label = 2;
        Object objFirstOrNull3 = FlowKt.firstOrNull(messages3, c12911);
        if (objFirstOrNull3 != coroutine_suspended) {
            i = iIntValue3;
            objFirstOrNull2 = objFirstOrNull3;
            num = (Integer) objFirstOrNull2;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            bottomBarViewModel = this.viewModel;
            if (bottomBarViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bottomBarViewModel2 = bottomBarViewModel;
            }
            Flow<Integer> messages4 = bottomBarViewModel2.getMessages("BADGE_IN_NOTIFICATION_CENTER");
            c12911.L$0 = this;
            c12911.I$0 = i;
            c12911.I$1 = iIntValue;
            c12911.label = 3;
            objFirstOrNull = FlowKt.firstOrNull(messages4, c12911);
            if (objFirstOrNull != coroutine_suspended) {
                bottomNavigationFragment = this;
                i2 = iIntValue;
                objFirstOrNull2 = objFirstOrNull;
                i3 = i;
                Integer num4 = (Integer) objFirstOrNull2;
                iIntValue2 = i3 + i2 + (num4 != null ? num4.intValue() : 0);
                if (iIntValue2 > 0) {
                    String string2 = bottomNavigationFragment.getResources().getString(R$string.badge_accessibility_text);
                    Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st…badge_accessibility_text)");
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str2 = String.format(GlueTextUtilKt.asGlueText(string2), Arrays.copyOf(new Object[]{Boxing.boxInt(iIntValue2), bottomNavigationFragment.getResources().getQuantityString(R$plurals.new_notification, iIntValue2)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    return str2;
                }
                return "";
            }
        }
        return coroutine_suspended;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }
}
