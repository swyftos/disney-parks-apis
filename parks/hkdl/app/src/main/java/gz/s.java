package gz;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import au.x;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.ui.widget.AnimatingLabelView;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.support.widget.Loader;
import java.util.List;
import javax.inject.Inject;
import k1.n3;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import mv.a$b;
import s1.v;
import tu.MobileOrderListAppBarModel;
import tu.MobileOrderListSectionModel;
import tu.MobileOrderLocationCardModel;
import tu.m0;
import zu.k0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 h2\u00020\u0001:\u0002ijB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J-\u0010+\u001a\u0004\u0018\u00010\u001e2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0003R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010IR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR(\u0010[\u001a\b\u0012\u0004\u0012\u0002040Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006k"}, d2 = {"Lgz/s;", "Luy/d;", "<init>", "()V", "Lgz/t$b;", "event", "", "m3", "(Lgz/t$b;)V", "D3", "", "isErrorScreen", "H3", "(Z)V", "K3", "v3", "Lav/j;", "model", "L3", "(Lav/j;)V", "p3", "firstLaunch", "g3", "u3", "o3", "r3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "A2", "Lgz/s$b;", "listener", "Lgz/s$b;", "isDeepLink", "Z", "isQrCode", "Lgz/t;", "viewModel$delegate", "Lkotlin/Lazy;", "k3", "()Lgz/t;", "viewModel", "Lwt/j;", "mapStatus", "Lwt/j;", "i3", "()Lwt/j;", "setMapStatus", "(Lwt/j;)V", "Ljz/b;", "mapScreenFragment", "Ljz/b;", "", "enterExitMapAnimationDelay", "J", "Landroidx/compose/ui/platform/ComposeView;", "appBarContainer", "Landroidx/compose/ui/platform/ComposeView;", "arrivalWindowsFilterContainer", "mapPeakWidget", "Landroid/view/View;", "locationsListView", "mapPeakWidgetSeparator", "mapPeakClickView", "errorScreenView", "Lcom/disney/wdpro/support/widget/Loader;", "loaderView", "Lcom/disney/wdpro/support/widget/Loader;", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView;", "floatingMapIcon", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView;", "Landroid/widget/ScrollView;", "scrollView", "Landroid/widget/ScrollView;", "Lpu/i;", "viewModelFactory", "Lpu/i;", "l3", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Lo00/f;", "orderPlatformInitializer", "Lo00/f;", "j3", "()Lo00/f;", "setOrderPlatformInitializer", "(Lo00/f;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeListFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,399:1\n65#2,2:400\n50#2:402\n67#2:403\n40#2,3:418\n43#2:422\n115#3,7:404\n115#3,7:411\n40#4:421\n1282#5,6:423\n1282#5,6:429\n1282#5,6:435\n1282#5,6:441\n1282#5,6:447\n1282#5,6:453\n1282#5,6:459\n1282#5,6:465\n1282#5,6:471\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeListFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment\n*L\n93#1:400,2\n93#1:402\n93#1:403\n60#1:418,3\n60#1:422\n328#1:404,7\n341#1:411,7\n60#1:421\n186#1:423,6\n187#1:429,6\n221#1:435,6\n260#1:441,6\n263#1:447,6\n280#1:453,6\n283#1:459,6\n269#1:465,6\n286#1:471,6\n*E\n"})
public final class s extends uy.d {
    private ComposeView appBarContainer;
    private ComposeView arrivalWindowsFilterContainer;
    private long enterExitMapAnimationDelay;
    private ComposeView errorScreenView;
    private AnimatingLabelView floatingMapIcon;
    private boolean isDeepLink;
    private boolean isQrCode;
    private b listener;
    private Loader loaderView;
    private ComposeView locationsListView;
    private View mapPeakClickView;
    private View mapPeakWidget;
    private View mapPeakWidgetSeparator;
    private jz.b mapScreenFragment;

    @Inject
    public wt.j mapStatus;
    private ScrollView scrollView;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = mv.k.a(new Function0() { // from class: gz.l
        public final Object invoke() {
            return s.M3(this.a);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: gz.s$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lgz/s$a;", "", "<init>", "()V", "", "isDeepLink", "isQrCode", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(ZZ)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "EXTRA_DEEP_LINK", "Ljava/lang/String;", "EXTRA_QR_CODE", "HOME_LIST_PREFERENCES", "HOME_LIST_AFFILIATIONS_KEY", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FragmentNavigationEntry a(boolean isDeepLink, boolean isQrCode) {
            s sVar = new s();
            Bundle arguments = sVar.getArguments();
            if (arguments != null) {
                arguments.putBoolean("EXTRA_DEEP_LINK", isDeepLink);
                arguments.putBoolean("EXTRA_QR_CODE", isQrCode);
            }
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(sVar).m().l().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H&¢\u0006\u0004\b\u0011\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lgz/s$b;", "", "Liz/a;", "Y", "()Liz/a;", "", "O0", "()V", "S", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "mediaStory", "M0", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;)V", "Lau/x;", "finderItem", "Y0", "(Lau/x;)V", "n0", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void M0(LocationMediaStoryModel mediaStory);

        void O0();

        void S();

        iz.a Y();

        void Y0(x finderItem);

        void n0();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            s.this.u3();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"gz/s$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1\n+ 2 MobileOrderHomeListFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment\n*L\n1#1,201:1\n328#2:202\n*E\n"})
    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ AnimatingLabelView $it$inlined;
        final /* synthetic */ s this$0;

        public d(AnimatingLabelView animatingLabelView, s sVar) {
            this.$it$inlined = animatingLabelView;
            this.this$0 = sVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            this.$it$inlined.setOnClickListener(this.this$0.new c());
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 MobileOrderHomeListFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment\n*L\n1#1,67:1\n93#2:68\n*E\n"})
    public static final class e implements Function1<t.b, Unit> {
        public e() {
        }

        public final void a(t.b bVar) {
            s.this.m3(bVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"gz/s$f", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1\n+ 2 MobileOrderHomeListFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment\n*L\n1#1,201:1\n342#2,4:202\n*E\n"})
    public static final class f extends AnimatorListenerAdapter {
        final /* synthetic */ AnimatingLabelView $it$inlined;
        final /* synthetic */ s this$0;

        public f(AnimatingLabelView animatingLabelView, s sVar) {
            this.$it$inlined = animatingLabelView;
            this.this$0 = sVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            ViewExtKt.f(this.$it$inlined);
            this.this$0.k3().P();
            this.this$0.r3();
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class g implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        g(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function1<av.j, Unit> {
        h(Object obj) {
            super(1, obj, s.class, "updateArrivalWindowType", "updateArrivalWindowType(Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/TabModel;)V", 0);
        }

        public final void a(av.j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "p0");
            ((s) ((CallableReference) this).receiver).L3(jVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((av.j) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A3(s sVar, MobileOrderLocationCardModel mobileOrderLocationCardModel, int i) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "cardModel");
        sVar.k3().L(mobileOrderLocationCardModel, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B3(s sVar, wu.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "filterToggleModel");
        if (sVar.z2(nVar)) {
            sVar.k3().E(nVar);
        } else {
            String strD = nVar.d();
            if (strD != null) {
                sVar.k3().N(strD);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C3(s sVar, tu.n nVar, boolean z) {
        Intrinsics.checkNotNullParameter(nVar, "model");
        sVar.k3().T(z, nVar.e());
        return Unit.INSTANCE;
    }

    private final void D3() {
        ComposeView composeView = this.appBarContainer;
        if (composeView != null) {
            composeView.setContent(v.c(-1984383301, true, new Function2() { // from class: gz.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.E3(this.a, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E3(final s sVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1984383301, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.setUpAppBar.<anonymous>.<anonymous> (MobileOrderHomeListFragment.kt:178)");
            }
            t.MobileOrderHomeState mobileOrderHomeState = (t.MobileOrderHomeState) d0.a(sVar.k3().J(), (CoroutineContext) null, composer, 0, 1).getValue();
            if (mobileOrderHomeState.getLoading()) {
                composer.v(-840949305);
            } else {
                composer.v(-832914725);
                String screenTitle = mobileOrderHomeState.getScreenTitle();
                String screenSubtitle = mobileOrderHomeState.getScreenSubtitle();
                int appBarIcon = mobileOrderHomeState.getAppBarIcon();
                String screenTitleContentDescription = mobileOrderHomeState.getScreenTitleContentDescription();
                String screenSubtitleContentDescription = mobileOrderHomeState.getScreenSubtitleContentDescription();
                String appBarIconContentDescription = mobileOrderHomeState.getAppBarIconContentDescription();
                boolean zR = composer.R(sVar);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: gz.b
                        public final Object invoke() {
                            return s.F3(this.a);
                        }
                    };
                    composer.I(objO);
                }
                Function0 function0 = (Function0) objO;
                boolean zR2 = composer.R(sVar);
                Object objO2 = composer.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: gz.c
                        public final Object invoke() {
                            return s.G3(this.a);
                        }
                    };
                    composer.I(objO2);
                }
                tu.s.g(new MobileOrderListAppBarModel(appBarIcon, screenTitle, screenSubtitle, function0, (Function0) objO2, appBarIconContentDescription, screenTitleContentDescription, screenSubtitleContentDescription, null, 256, null), composer, 0);
            }
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F3(s sVar) {
        b bVar = sVar.listener;
        if (bVar == null) {
            return null;
        }
        bVar.n0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G3(s sVar) {
        androidx.fragment.app.r activity = sVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void H3(boolean isErrorScreen) {
        if (!isErrorScreen) {
            ComposeView composeView = this.errorScreenView;
            if (composeView != null) {
                ViewExtKt.f(composeView);
            }
            ComposeView composeView2 = this.arrivalWindowsFilterContainer;
            if (composeView2 != null) {
                ViewExtKt.g(composeView2);
                composeView2.setContent(v.c(-1784803560, true, new Function2() { // from class: gz.n
                    public final Object invoke(Object obj, Object obj2) {
                        return s.J3(this.a, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }));
                return;
            }
            return;
        }
        Loader loader = this.loaderView;
        if (loader != null) {
            ViewExtKt.f(loader);
        }
        ComposeView composeView3 = this.arrivalWindowsFilterContainer;
        if (composeView3 != null) {
            ViewExtKt.f(composeView3);
        }
        ComposeView composeView4 = this.errorScreenView;
        if (composeView4 != null) {
            ViewExtKt.g(composeView4);
            composeView4.setContent(v.c(380232160, true, new Function2() { // from class: gz.m
                public final Object invoke(Object obj, Object obj2) {
                    return s.I3(this.a, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I3(s sVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(380232160, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.setUpArrivalWindowFilters.<anonymous>.<anonymous> (MobileOrderHomeListFragment.kt:204)");
            }
            vu.e errorScreenModel = ((t.MobileOrderHomeState) d0.a(sVar.k3().J(), (CoroutineContext) null, composer, 0, 1).getValue()).getErrorScreenModel();
            if (errorScreenModel == null) {
                composer.v(1667647318);
            } else {
                composer.v(1667647319);
                vu.d.d((Modifier) null, errorScreenModel, composer, vu.e.$stable << 3, 1);
            }
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J3(s sVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1784803560, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.setUpArrivalWindowFilters.<anonymous>.<anonymous> (MobileOrderHomeListFragment.kt:215)");
            }
            n3 n3VarA = d0.a(sVar.k3().J(), (CoroutineContext) null, composer, 0, 1);
            Loader loader = sVar.loaderView;
            if (loader != null) {
                loader.setVisibility(((t.MobileOrderHomeState) n3VarA.getValue()).getLoading() ? 0 : 8);
            }
            List<av.j> listD = ((t.MobileOrderHomeState) n3VarA.getValue()).d();
            int arrivalWindowToggleSelected = ((t.MobileOrderHomeState) n3VarA.getValue()).getArrivalWindowToggleSelected();
            boolean zR = composer.R(sVar);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new h(sVar);
                composer.I(objO);
            }
            tu.e.e(null, listD, arrivalWindowToggleSelected, (KFunction) objO, composer, 0, 1);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    private final void K3(boolean isErrorScreen) {
        if (isErrorScreen) {
            View view = this.mapPeakWidget;
            if (view != null) {
                ViewExtKt.f(view);
            }
            ViewExtKt.f(this.mapPeakWidgetSeparator);
            return;
        }
        this.mapScreenFragment = jz.b.INSTANCE.a();
        ViewExtKt.g(this.mapPeakWidget);
        ViewExtKt.g(this.mapPeakWidgetSeparator);
        jz.b bVar = this.mapScreenFragment;
        if (bVar != null) {
            getParentFragmentManager().r().w(rx.f.arrival_windows_map_peek_container, bVar, jz.b.class.getName()).k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L3(av.j model) {
        k3().M(model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t M3(s sVar) {
        androidx.fragment.app.r rVarRequireActivity = sVar.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        sVar.l3();
        return (t) v1.d(rVarRequireActivity, (u1.c) null).a(t.class);
    }

    private final void g3(boolean firstLaunch) {
        AnimatingLabelView animatingLabelView = this.floatingMapIcon;
        if (animatingLabelView == null || animatingLabelView.isShown()) {
            return;
        }
        ViewExtKt.g(animatingLabelView);
        if (!firstLaunch) {
            animatingLabelView.j();
            animatingLabelView.setOnClickListener(new View.OnClickListener() { // from class: gz.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s.h3(this.a, view);
                }
            });
        } else {
            AnimatorSet animatorSetN = animatingLabelView.n();
            animatorSetN.addListener(new d(animatingLabelView, this));
            animatorSetN.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(s sVar, View view) {
        sVar.u3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t k3() {
        return (t) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m3(t.b event) {
        b bVar;
        if (event instanceof t.b.C0044b) {
            t.b.C0044b c0044b = (t.b.C0044b) event;
            final String strD = c0044b.getFilter().d();
            if (strD != null) {
                uy.d.v2(this, c0044b.a(), c0044b.getHeader(), new Function0() { // from class: gz.a
                    public final Object invoke() {
                        return s.n3(this.a, strD);
                    }
                }, null, 8, null);
                return;
            }
            return;
        }
        if (event instanceof t.b.d) {
            jz.b bVar2 = this.mapScreenFragment;
            if (bVar2 != null) {
                bVar2.z2();
                return;
            }
            return;
        }
        if (event instanceof t.b.a) {
            g3(((t.b.a) event).getFirstLaunch());
            return;
        }
        if (event instanceof t.b.e) {
            mv.m.INSTANCE.c(getContext(), "HomeListPreferences", "HomeListAffiliationsKey", CollectionsKt.joinToString$default(((t.b.e) event).a(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } else {
            if (!(event instanceof t.b.c) || (bVar = this.listener) == null) {
                return;
            }
            bVar.Y0(((t.b.c) event).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n3(s sVar, String str) {
        sVar.k3().N(str);
        return Unit.INSTANCE;
    }

    private final void o3() {
        AnimatingLabelView animatingLabelView = this.floatingMapIcon;
        if (animatingLabelView == null || !animatingLabelView.isShown()) {
            return;
        }
        animatingLabelView.o().start();
        ViewExtKt.f(animatingLabelView);
    }

    private final void p3() {
        ViewTreeObserver viewTreeObserver;
        final ScrollView scrollView = this.scrollView;
        if (scrollView == null || (viewTreeObserver = scrollView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: gz.o
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                s.q3(scrollView, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q3(ScrollView scrollView, s sVar) {
        Rect rect = new Rect();
        scrollView.getHitRect(rect);
        View view = sVar.mapPeakWidget;
        if (view == null || !view.getLocalVisibleRect(rect)) {
            sVar.k3().F();
        } else {
            sVar.o3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r3() {
        if (!i3().a()) {
            k3().U();
        }
        k3().S();
        b bVar = this.listener;
        if (bVar != null) {
            bVar.O0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(s sVar, View view) {
        sVar.r3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t3(s sVar, Boolean bool) {
        sVar.D3();
        Intrinsics.checkNotNull(bool);
        sVar.H3(bool.booleanValue());
        sVar.K3(bool.booleanValue());
        sVar.v3(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u3() {
        AnimatingLabelView animatingLabelView = this.floatingMapIcon;
        if (animatingLabelView != null) {
            animatingLabelView.setOnClickListener(null);
            AnimatorSet animatorSetO = animatingLabelView.o();
            animatorSetO.addListener(new f(animatingLabelView, this));
            animatorSetO.start();
        }
    }

    private final void v3(boolean isErrorScreen) {
        if (isErrorScreen) {
            ComposeView composeView = this.locationsListView;
            if (composeView != null) {
                ViewExtKt.f(composeView);
            }
            o3();
            return;
        }
        ComposeView composeView2 = this.locationsListView;
        if (composeView2 != null) {
            ViewExtKt.g(composeView2);
            composeView2.setContent(v.c(566223774, true, new Function2() { // from class: gz.q
                public final Object invoke(Object obj, Object obj2) {
                    return s.w3(this.a, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w3(final s sVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(566223774, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.setLocationsList.<anonymous>.<anonymous> (MobileOrderHomeListFragment.kt:253)");
            }
            n3 n3VarA = d0.a(sVar.k3().J(), (CoroutineContext) null, composer, 0, 1);
            List<MobileOrderListSectionModel> listM = ((t.MobileOrderHomeState) n3VarA.getValue()).m();
            String quickFiltersText = ((t.MobileOrderHomeState) n3VarA.getValue()).getQuickFiltersText();
            List<wu.n> listG = ((t.MobileOrderHomeState) n3VarA.getValue()).g();
            boolean zR = composer.R(sVar);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: gz.d
                    public final Object invoke() {
                        return s.x3(this.a);
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean zR2 = composer.R(sVar);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function2() { // from class: gz.e
                    public final Object invoke(Object obj, Object obj2) {
                        return s.y3(this.a, (k0) obj, ((Integer) obj2).intValue());
                    }
                };
                composer.I(objO2);
            }
            Function2 function2 = (Function2) objO2;
            boolean zR3 = composer.R(sVar);
            Object objO3 = composer.O();
            if (zR3 || objO3 == Composer.a.a()) {
                objO3 = new Function1() { // from class: gz.f
                    public final Object invoke(Object obj) {
                        return s.z3(this.a, (k0) obj);
                    }
                };
                composer.I(objO3);
            }
            Function1 function1 = (Function1) objO3;
            boolean zR4 = composer.R(sVar);
            Object objO4 = composer.O();
            if (zR4 || objO4 == Composer.a.a()) {
                objO4 = new Function2() { // from class: gz.g
                    public final Object invoke(Object obj, Object obj2) {
                        return s.A3(this.a, (MobileOrderLocationCardModel) obj, ((Integer) obj2).intValue());
                    }
                };
                composer.I(objO4);
            }
            Function2 function3 = (Function2) objO4;
            boolean zR5 = composer.R(sVar);
            Object objO5 = composer.O();
            if (zR5 || objO5 == Composer.a.a()) {
                objO5 = new Function1() { // from class: gz.h
                    public final Object invoke(Object obj) {
                        return s.B3(this.a, (wu.n) obj);
                    }
                };
                composer.I(objO5);
            }
            Function1 function4 = (Function1) objO5;
            boolean zR6 = composer.R(sVar);
            Object objO6 = composer.O();
            if (zR6 || objO6 == Composer.a.a()) {
                objO6 = new Function2() { // from class: gz.i
                    public final Object invoke(Object obj, Object obj2) {
                        return s.C3(this.a, (tu.n) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.I(objO6);
            }
            m0.e(quickFiltersText, function0, listG, listM, function2, function1, function3, function4, (Function2) objO6, composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x3(s sVar) {
        b bVar = sVar.listener;
        if (bVar != null) {
            bVar.S();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y3(s sVar, k0 k0Var, int i) {
        Intrinsics.checkNotNullParameter(k0Var, "cardModel");
        if (!k0Var.d().d().isEmpty()) {
            sVar.k3().Q(k0Var, i);
            b bVar = sVar.listener;
            if (bVar != null) {
                bVar.M0(k0Var.d());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z3(s sVar, k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        sVar.k3().H(k0Var.b());
        return Unit.INSTANCE;
    }

    @Override // uy.d
    public void A2() {
        k3().O();
        k3().G();
    }

    public final wt.j i3() {
        wt.j jVar = this.mapStatus;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapStatus");
        return null;
    }

    public final o00.f j3() {
        Intrinsics.throwUninitializedPropertyAccessException("orderPlatformInitializer");
        return null;
    }

    public final pu.i<t> l3() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uy.d
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        com.google.common.base.p.F(context instanceof b, "activity must implement " + b.class.getName(), new Object[0]);
        this.listener = (b) context;
    }

    public void onCreate(Bundle savedInstanceState) {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.Y();
        }
        super.onCreate(savedInstanceState);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(rx.h.opp_fragment_home_list, container, false);
        this.appBarContainer = viewInflate != null ? (ComposeView) viewInflate.findViewById(rx.f.store_list_app_bar) : null;
        this.arrivalWindowsFilterContainer = viewInflate != null ? (ComposeView) viewInflate.findViewById(rx.f.arrival_windows_filter_container) : null;
        this.mapPeakWidget = viewInflate != null ? viewInflate.findViewById(rx.f.arrival_windows_map_peek_card) : null;
        this.mapPeakWidgetSeparator = viewInflate != null ? viewInflate.findViewById(rx.f.map_separator) : null;
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(rx.f.arrival_windows_map_click) : null;
        this.mapPeakClickView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: gz.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s.s3(this.a, view);
                }
            });
        }
        this.locationsListView = viewInflate != null ? (ComposeView) viewInflate.findViewById(rx.f.mobile_order_list_container) : null;
        this.errorScreenView = viewInflate != null ? (ComposeView) viewInflate.findViewById(rx.f.error_screen_view) : null;
        this.loaderView = viewInflate != null ? (Loader) viewInflate.findViewById(rx.f.opp_home_screen_loader) : null;
        this.floatingMapIcon = viewInflate != null ? (AnimatingLabelView) viewInflate.findViewById(rx.f.locations_list_map_icon) : null;
        this.enterExitMapAnimationDelay = getResources().getInteger(rx.g.opp_dine_restaurant_enter_exit_animation_delay);
        this.scrollView = viewInflate != null ? (ScrollView) viewInflate.findViewById(rx.f.locations_list_scroll_view) : null;
        p3();
        k3().K().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: gz.k
            public final Object invoke(Object obj) {
                return s.t3(this.a, (Boolean) obj);
            }
        }));
        return viewInflate;
    }

    @Override // uy.d
    public void onResume() {
        super.onResume();
        j3();
        throw null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        x2();
        androidx.lifecycle.m0<t.b> m0VarI = k3().I();
        mv.a.a(this, m0VarI);
        m0VarI.observe(this, new a$b(new e()));
        Bundle arguments = getArguments();
        this.isDeepLink = arguments != null ? arguments.getBoolean("EXTRA_DEEP_LINK", false) : false;
        Bundle arguments2 = getArguments();
        this.isQrCode = arguments2 != null ? arguments2.getBoolean("EXTRA_QR_CODE", false) : false;
    }
}
