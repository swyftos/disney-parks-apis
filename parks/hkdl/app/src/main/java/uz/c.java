package uz;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.SnowballHeader;
import iy.h;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.a$g;
import mv.k;
import s70.b0;
import ux.f;
import v00.i;
import vz.g;
import vz.j;
import vz.m;
import vz.p;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 x2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002yzB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\t2\b\b\u0001\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\bJ\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\bJ1\u00103\u001a\u00020\t2\u0006\u0010/\u001a\u00020(2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u0010\bJ\u0017\u00107\u001a\u00020\t2\u0006\u00106\u001a\u00020(H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\b9\u0010\bJ\u0017\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\t2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ+\u0010G\u001a\u00020F2\u0006\u0010C\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bG\u0010HJ!\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020F2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010L\u001a\u00020>H\u0016¢\u0006\u0004\bM\u0010AJ\u0017\u0010N\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bN\u0010\u001dJ\u0019\u0010O\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bO\u0010\u001dJ\u000f\u0010P\u001a\u00020\tH\u0016¢\u0006\u0004\bP\u0010\bJ\u0015\u0010R\u001a\b\u0012\u0004\u0012\u00020F0QH\u0016¢\u0006\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR(\u0010r\u001a\b\u0012\u0004\u0012\u00020T0q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010w¨\u0006{"}, d2 = {"Luz/c;", "Luy/d;", "Lvz/g$c;", "Lvz/d$a;", "Lvz/p$b;", "Lvz/m$b;", "Ls70/b0;", "<init>", "()V", "", "N2", "Y2", "Luz/d$b;", "state", "W2", "(Luz/d$b;)V", "Luz/d$a;", "event", "V2", "(Luz/d$a;)V", "S2", "hideLoader", "Lvz/k;", "myOrdersViewModelWrapper", "d3", "(Lvz/k;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/g;", "oppOrder", "e3", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/g;)V", "f3", "Lxz/b;", "oldRecyclerModel", "newRecyclerModel", "g3", "(Lxz/b;Lxz/b;)V", "", "errorRes", "Q2", "(I)V", "", "title", "message", "b3", "(Ljava/lang/String;Ljava/lang/String;)V", "X2", "Z2", "errorInfo", "Lkotlin/Function0;", "onRetry", "errorTitle", "R2", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "a3", "header", "c3", "(Ljava/lang/String;)V", "P2", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "B1", "Z0", "H", "", "getInsetTargetViews", "()Ljava/util/List;", "Luz/d;", "viewModel$delegate", "Lkotlin/Lazy;", "T2", "()Luz/d;", "viewModel", "Luz/c$b;", "listener", "Luz/c$b;", "Landroidx/recyclerview/widget/RecyclerView;", "myOrdersRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "loader", "Landroid/view/View;", "Lcom/disney/wdpro/opp/dine/common/view/OppErrorView;", "errorView", "Lcom/disney/wdpro/opp/dine/common/view/OppErrorView;", "Lvz/j;", "adapter", "Lvz/j;", "Landroid/widget/ImageView;", "plusButton", "Landroid/widget/ImageView;", "Liy/h;", "binding", "Liy/h;", "", "errorBannerAlreadyShown", "Z", "Lpu/i;", "viewModelFactory", "Lpu/i;", "U2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMyOrdersFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMyOrdersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,348:1\n65#2,2:349\n50#2:351\n67#2:352\n65#2,2:353\n50#2:355\n67#2:356\n34#2,3:357\n37#2:361\n34#3:360\n*S KotlinDebug\n*F\n+ 1 MobileOrderMyOrdersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment\n*L\n116#1:349,2\n116#1:351\n116#1:352\n117#1:353,2\n117#1:355\n117#1:356\n68#1:357,3\n68#1:361\n68#1:360\n*E\n"})
public final class c extends uy.d implements g.c, vz.d.a, p.b, m.b, b0 {
    private j adapter;
    private h binding;
    private boolean errorBannerAlreadyShown;
    private OppErrorView errorView;
    private b listener;
    private View loader;
    private RecyclerView myOrdersRecyclerView;
    private ImageView plusButton;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: uz.a
        public final Object invoke() {
            return c.h3(this.a);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: uz.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Luz/c$a;", "", "<init>", "()V", "", "clearHistory", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "customAnimations", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "b", "(ZLcom/disney/wdpro/aligator/NavigationEntry$b;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "BANNER_TAG", "Ljava/lang/String;", "ARG_ERROR_MSG_TO_SHOW", "KEY_ERROR_MSG_SHOWN", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry c(Companion companion, boolean z, NavigationEntry.b bVar, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                bVar = null;
            }
            return companion.b(z, bVar);
        }

        @JvmStatic
        @JvmOverloads
        public final FragmentNavigationEntry a(boolean z) {
            return c(this, z, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        public final FragmentNavigationEntry b(boolean clearHistory, NavigationEntry.b customAnimations) {
            FragmentNavigationEntry.b bVarWithLoginCheck = new FragmentNavigationEntry.b(new c()).m().withLoginCheck();
            if (clearHistory) {
                bVarWithLoginCheck.l();
            }
            if (customAnimations != null) {
                bVarWithLoginCheck.withAnimations(customAnimations);
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarWithLoginCheck.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Luz/c$b;", "", "Lcom/disney/wdpro/opp/dine/data/services/order/model/g;", "oppOrder", "", "A", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/g;)V", "Z0", "z", "()V", "Ltz/b;", "P", "()Ltz/b;", "mobileOrderMyOrdersFragmentSubcomponent", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void A(com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder);

        tz.b P();

        void Z0(com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder);

        void z();
    }

    /* JADX INFO: renamed from: uz.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"uz/c$c", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0075c implements ErrorBannerFragment.d {
        final /* synthetic */ Function0<Unit> $onRetry;

        C0075c(Function0<Unit> function0) {
            this.$onRetry = function0;
        }

        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
            Function0<Unit> function0 = this.$onRetry;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 MobileOrderMyOrdersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment\n*L\n1#1,67:1\n116#2:68\n*E\n"})
    public static final class d implements Function1<uz.d.b, Unit> {
        public d() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(uz.d.b bVar) throws NoWhenBranchMatchedException {
            c.this.W2(bVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 MobileOrderMyOrdersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/MobileOrderMyOrdersFragment\n*L\n1#1,67:1\n117#2:68\n*E\n"})
    public static final class e implements Function1<uz.d.a, Unit> {
        public e() {
        }

        public final void a(uz.d.a aVar) {
            c.this.V2(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    private final void N2() {
        f fVarT2 = t2();
        SnowballHeader snowballHeader = fVarT2 != null ? fVarT2.getSnowballHeader() : null;
        if (snowballHeader == null || snowballHeader.getRightViewContainer().findViewById(R.id.show_add_a_card_cta_btn) != null) {
            return;
        }
        ImageView imageViewA = i.a(getContext(), new View.OnClickListener() { // from class: uz.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.O2(this.a, view);
            }
        });
        this.plusButton = imageViewA;
        snowballHeader.e(imageViewA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(c cVar, View view) {
        cVar.T2().H();
    }

    private final void P2() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("ErrorMessageToShow")) {
            return;
        }
        T2().K(arguments.getInt("ErrorMessageToShow"));
    }

    private final void Q2(int errorRes) {
        f fVarT2 = t2();
        if (fVarT2 != null) {
            String string = getString(errorRes);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            fVarT2.e(string, null, "MyOrdersLandingFragmentErrorBannerTag", com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR, false, null);
        }
    }

    private final void R2(String errorInfo, Function0<Unit> onRetry, String errorTitle) {
        hideLoader();
        f fVarT2 = t2();
        if (fVarT2 != null) {
            fVarT2.e(errorInfo, errorTitle, "MyOrdersLandingFragmentErrorBannerTag", com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR, onRetry != null, new C0075c(onRetry));
        }
    }

    private final void S2() {
        View view = this.loader;
        if (view != null) {
            ViewExtKt.g(view);
        }
    }

    private final uz.d T2() {
        return (uz.d) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V2(uz.d.a event) {
        if (event instanceof uz.d.a.C0076a) {
            uz.d.a.C0076a c0076a = (uz.d.a.C0076a) event;
            R2(c0076a.a(), c0076a.b(), c0076a.c());
            return;
        }
        if (event instanceof uz.d.a.b) {
            if (!((uz.d.a.b) event).a()) {
                hideLoader();
                return;
            } else {
                X2();
                S2();
                return;
            }
        }
        if (Intrinsics.areEqual(event, uz.d.a.c.INSTANCE)) {
            Z2();
            return;
        }
        if (Intrinsics.areEqual(event, uz.d.a.C0077d.INSTANCE)) {
            a3();
            return;
        }
        if (event instanceof uz.d.a.e) {
            Q2(((uz.d.a.e) event).getResString());
            return;
        }
        if (!(event instanceof uz.d.a.f)) {
            if (event instanceof uz.d.a.g) {
                uz.d.a.g gVar = (uz.d.a.g) event;
                g3(gVar.b(), gVar.a());
                return;
            }
            return;
        }
        uz.d.a.f fVar = (uz.d.a.f) event;
        if (fVar.b()) {
            f3(fVar.a());
        } else {
            e3(fVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void W2(uz.d.b state) throws NoWhenBranchMatchedException {
        if (state instanceof uz.d.b.a) {
            c3(((uz.d.b.a) state).getHeader());
            return;
        }
        if (state instanceof uz.d.b.c) {
            ((uz.d.b.c) state).a();
            d3(null);
        } else if (state instanceof uz.d.b.C0078b) {
            uz.d.b.C0078b c0078b = (uz.d.b.C0078b) state;
            b3(c0078b.b(), c0078b.a());
        }
    }

    private final void X2() {
        ConstraintLayout constraintLayout = this.errorView;
        if (constraintLayout != null) {
            ViewExtKt.f(constraintLayout);
        }
        RecyclerView recyclerView = this.myOrdersRecyclerView;
        if (recyclerView != null) {
            ViewExtKt.g(recyclerView);
        }
    }

    private final void Y2() {
        getLifecycle().a(T2());
        m0<uz.d.b> m0VarF = T2().F();
        mv.a.a(this, m0VarF);
        m0VarF.observe(this, new a$g(new d()));
        m0<uz.d.a> m0VarE = T2().E();
        mv.a.a(this, m0VarE);
        m0VarE.observe(this, new a$g(new e()));
        T2().G(this.errorBannerAlreadyShown);
    }

    private final void Z2() {
        b bVar = this.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.z();
    }

    private final void a3() {
        ViewExtKt.c(this.myOrdersRecyclerView);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void b3(String title, String message) throws NoWhenBranchMatchedException {
        com.disney.wdpro.opp.dine.common.view.a.b bVar = new com.disney.wdpro.opp.dine.common.view.a.b();
        bVar.d(com.disney.wdpro.opp.dine.common.view.a.EnumC0013a.WARNING);
        bVar.c(title);
        bVar.e(message);
        ConstraintLayout constraintLayout = this.errorView;
        if (constraintLayout != null) {
            ViewExtKt.g(constraintLayout);
        }
        OppErrorView oppErrorView = this.errorView;
        if (oppErrorView != null) {
            oppErrorView.f(bVar.b());
        }
        RecyclerView recyclerView = this.myOrdersRecyclerView;
        if (recyclerView != null) {
            ViewExtKt.f(recyclerView);
        }
    }

    private final void c3(String header) {
        f fVarT2 = t2();
        if (fVarT2 != null) {
            fVarT2.setHeaderTitle(header);
        }
    }

    private final void d3(vz.k myOrdersViewModelWrapper) {
        X2();
        j jVar = this.adapter;
        if (jVar != null) {
            jVar.I(myOrdersViewModelWrapper);
        }
    }

    private final void e3(com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder) {
        b bVar = this.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.A(oppOrder);
    }

    private final void f3(com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder) {
        b bVar = this.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.Z0(oppOrder);
    }

    private final void g3(xz.b oldRecyclerModel, xz.b newRecyclerModel) {
        j jVar = this.adapter;
        if (jVar != null) {
            jVar.J(oldRecyclerModel, newRecyclerModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uz.d h3(c cVar) {
        cVar.U2();
        return (uz.d) v1.c(cVar, (u1.c) null).a(uz.d.class);
    }

    private final void hideLoader() {
        View view = this.loader;
        if (view != null) {
            ViewExtKt.f(view);
        }
    }

    @Override // vz.g.c
    public void B1(com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder) {
        Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
        T2().J(oppOrder);
    }

    @Override // vz.p.b, vz.m.b
    public void H() {
        T2().H();
    }

    public final pu.i<uz.d> U2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // vz.d.a
    public void Z0(com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder) {
        T2().I(oppOrder);
    }

    public List<View> getInsetTargetViews() {
        h hVar = this.binding;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        return CollectionsKt.listOf(hVar.oppRecyclerView);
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
        super.onCreate(savedInstanceState);
        b bVar = this.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.P();
        P2();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        h hVarC = h.c(inflater);
        Intrinsics.checkNotNullExpressionValue(hVarC, "inflate(...)");
        this.binding = hVarC;
        if (hVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVarC = null;
        }
        FrameLayout root = hVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("ERROR_MSG_SHOWN", this.errorBannerAlreadyShown);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.errorBannerAlreadyShown = savedInstanceState != null ? savedInstanceState.getBoolean("ERROR_MSG_SHOWN") : false;
        Y2();
        h hVar = this.binding;
        h hVar2 = null;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        this.myOrdersRecyclerView = hVar.oppRecyclerView;
        h hVar3 = this.binding;
        if (hVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar3 = null;
        }
        this.loader = hVar3.oppLoader;
        h hVar4 = this.binding;
        if (hVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hVar2 = hVar4;
        }
        this.errorView = hVar2.oppDineErrorMessageView;
        RecyclerView recyclerView = this.myOrdersRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        j jVar = new j(this, this, this, this);
        this.adapter = jVar;
        RecyclerView recyclerView2 = this.myOrdersRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(jVar);
        }
        RecyclerView recyclerView3 = this.myOrdersRecyclerView;
        if (recyclerView3 != null) {
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            recyclerView3.s(new wz.a(resources));
        }
        N2();
    }
}
