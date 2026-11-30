package com.disney.wdpro.opp.dine.mvvm.restaurant.presentation;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import au.x;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.common.a;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.squareup.otto.Subscribe;
import ft.i;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ls.n2;
import mv.j;
import p70.e;
import qt.m;
import ry.h;
import ux.f;
import uy.d;
import zs.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 m2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00042\u00020\u0006:\u0001nB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0017\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0017\u0010\bJ\u000f\u0010\u0018\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\bJ\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J'\u0010;\u001a\u00020\u000e2\f\u00108\u001a\b\u0012\u0002\b\u0003\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J)\u0010A\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010e\u001a\u0004\u0018\u00010b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR(\u0010g\u001a\b\u0012\u0004\u0012\u00020R0f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity;", "Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity;", "Lp00/b$a;", "Lcom/disney/wdpro/opp/dine/common/a$a;", "", "Lry/h$b;", "Luy/d$b;", "<init>", "()V", "", "tag", "", "j2", "(Ljava/lang/String;)Z", "", "n2", "overlapToolbar", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onResumeFragments", "onPause", "Lqt/m$d;", "finderItemEvent", "onFinderItemResponse", "(Lqt/m$d;)V", "Ldt/c$a;", "event", "handleFindOnMapEvent", "(Ldt/c$a;)V", "onBackPressed", "La00/a;", "onArrivalWindowSelected", "(La00/a;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lq00/b;", "C", "()Lq00/b;", "Lcom/disney/wdpro/support/views/j;", "callToAction", "q0", "(Lcom/disney/wdpro/support/views/j;)V", "Lau/x;", "finderItem", "l2", "(Lau/x;)V", "Lux/f;", "F0", "()Lux/f;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "c1", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/commons/adapter/g;)V", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lqy/b;", "f0", "()Lqy/b;", "orderFoodCtaText", "Ljava/lang/String;", "Lqt/m;", "facilityUIManager", "Lqt/m;", "f2", "()Lqt/m;", "setFacilityUIManager", "(Lqt/m;)V", "Lzz/b;", "viewModel$delegate", "Lkotlin/Lazy;", "g2", "()Lzz/b;", "viewModel", "Lzs/k;", "finderDetailFragment", "Lzs/k;", "Lau/x;", "Liy/d;", "binding", "Liy/d;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lft/i;", "c2", "()Lft/i;", "arrivalWindowSectionItem", "Lpu/i;", "viewModelFactory", "Lpu/i;", "i2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFinderDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFinderDetailsActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n*L\n1#1,683:1\n1#2:684\n65#3,2:685\n50#3:687\n67#3:688\n65#3,2:689\n50#3:691\n67#3:692\n40#3,3:693\n43#3:697\n40#4:696\n*S KotlinDebug\n*F\n+ 1 MobileOrderFinderDetailsActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity\n*L\n154#1:685,2\n154#1:687\n154#1:688\n155#1:689,2\n155#1:691\n155#1:692\n94#1:693,3\n94#1:697\n94#1:696\n*E\n"})
public final class MobileOrderFinderDetailsActivity extends FinderDetailsActivity implements p00.b.a, a.InterfaceC0011a, h.b, d.b {
    private iy.d binding;

    @Inject
    public m facilityUIManager;
    private k finderDetailFragment;
    private x finderItem;
    private String orderFoodCtaText;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = mv.k.a(new Function0() { // from class: zz.a
        public final Object invoke() {
            return MobileOrderFinderDetailsActivity.o2(this.a);
        }
    });
    private final ErrorBannerFragment.d errorBannerListener = new b();

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lau/x;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lau/x;)Landroid/content/Intent;", "", "headerText", "b", "(Landroid/content/Context;Lau/x;Ljava/lang/String;)Landroid/content/Intent;", "", "hideRelatedLocationArea", "c", "(Landroid/content/Context;Lau/x;Z)Landroid/content/Intent;", "HIDE_RELATED_LOCATION_AREA_PARAM", "Ljava/lang/String;", "PARENT_ACTIVITY_PARAM", "FACILITY_ID_PARAM", "MAP_FRAGMENT_TAG", "DEEP_LINK_CONTEXT", "DEEP_LINK_QR", "COMPLETION_DEEP_LINK", "LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, x facility) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facility, "facility");
            Intent intentB = b(context, facility, bp.m.a(context.getString(n2.mobile_order_restaurant)));
            intentB.putExtra(FinderDetailsActivity.DETAILS_CONTEXT_PARAM, (Serializable) FinderDetailsActivity.b.MOBILE_ORDER);
            return intentB;
        }

        public final Intent b(Context context, x facility, String headerText) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facility, "facility");
            Intent intentC = c(context, facility, false);
            intentC.putExtra(FinderDetailsActivity.RESORT_HEADER_PARAM, headerText);
            return intentC;
        }

        public final Intent c(Context context, x facility, boolean hideRelatedLocationArea) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facility, "facility");
            Intent intent = new Intent(context, (Class<?>) MobileOrderFinderDetailsActivity.class);
            intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, (Serializable) facility);
            intent.putExtra("hideRelatedLocationArea", hideRelatedLocationArea);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity$b", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "s", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMobileOrderFinderDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFinderDetailsActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/restaurant/presentation/MobileOrderFinderDetailsActivity$errorBannerListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,683:1\n1#2:684\n*E\n"})
    public static final class b implements ErrorBannerFragment.d {
        b() {
        }

        public void onErrorBannerDismiss(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        public void onErrorBannerRetry(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            x xVar = MobileOrderFinderDetailsActivity.this.finderItem;
            if (xVar != null) {
                zz.b.L(MobileOrderFinderDetailsActivity.this.g2(), xVar, false, 2, null);
            }
        }
    }

    private final i c2() {
        zs.b bVarL2;
        k kVar = this.finderDetailFragment;
        if (kVar == null || kVar == null || (bVarL2 = kVar.L2()) == null) {
            return null;
        }
        return bVarL2.M(25031);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zz.b g2() {
        return (zz.b) this.viewModel.getValue();
    }

    private final boolean j2(String tag) {
        Fragment fragmentO0 = getSupportFragmentManager().o0(tag);
        return fragmentO0 != null && fragmentO0.isVisible();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n2() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || !intent.getBooleanExtra("MO_DEEP_LINK_CONTEXT", false) || (stringExtra = intent.getStringExtra("facility_id")) == null) {
            return;
        }
        g2().O(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zz.b o2(MobileOrderFinderDetailsActivity mobileOrderFinderDetailsActivity) {
        mobileOrderFinderDetailsActivity.i2();
        return (zz.b) v1.d(mobileOrderFinderDetailsActivity, (u1.c) null).a(zz.b.class);
    }

    @Override // p00.b.a
    public q00.b C() {
        Intrinsics.throwUninitializedPropertyAccessException("activitySubComponent");
        new q00.a();
        throw null;
    }

    @Override // com.disney.wdpro.opp.dine.common.a.InterfaceC0011a
    public f F0() {
        return null;
    }

    public void c1(NavigationEntry<?> navigationEntry, g recyclerViewType) {
        super.c1(navigationEntry, recyclerViewType);
    }

    @Override // ry.h.b
    public qy.b f0() {
        Intrinsics.throwUninitializedPropertyAccessException("activitySubComponent");
        new qy.a();
        throw null;
    }

    public final m f2() {
        m mVar = this.facilityUIManager;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUIManager");
        return null;
    }

    @Override // uy.d.b
    public c getNavigator() {
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    @Subscribe
    public final void handleFindOnMapEvent(dt.c.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        x xVarA = event.a();
        Intrinsics.checkNotNullExpressionValue(xVarA, "getFinderItem(...)");
        l2(xVarA);
    }

    public final pu.i<zz.b> i2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void l2(x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        ((com.disney.wdpro.commons.d) this).navigator.v(v0.newInstance(finderItem, true)).withAnimations(new e()).p("MAP_FRAGMENT_TAG").navigate();
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        v00.d.b(this, requestCode, data);
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Subscribe
    public final void onArrivalWindowSelected(a00.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        ux.b bVarA = j.a(getSupportFragmentManager());
        if (bVarA instanceof ux.b) {
            ux.b bVar = bVarA;
            if (bVar.f2()) {
                bVar.onBackPressed();
                return;
            }
            return;
        }
        zz.b bVarG2 = g2();
        boolean z = false;
        if (getIntent().hasExtra("LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM") && getIntent().getBooleanExtra("LAUNCHED_FROM_ARRIVAL_WINDOW_ERROR_SCREEN_PARAM", false)) {
            z = true;
        }
        bVarG2.I(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        iy.d dVarC = iy.d.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(dVarC, "inflate(...)");
        this.binding = dVarC;
        if (dVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dVarC = null;
        }
        setContentView(dVarC.getRoot());
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        ((jy.b) application).a();
        throw null;
    }

    @Subscribe
    public final void onFinderItemResponse(m.d finderItemEvent) {
        Intrinsics.checkNotNullParameter(finderItemEvent, "finderItemEvent");
        if (!finderItemEvent.isSuccess()) {
            n2();
            return;
        }
        x xVar = (x) finderItemEvent.getPayload();
        this.finderItem = xVar;
        if (xVar != null) {
            g2().E(xVar);
        }
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(FinderDetailsActivity.DETAILS_CONTEXT_PARAM, (Serializable) FinderDetailsActivity.b.MOBILE_ORDER);
        intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, (Serializable) this.finderItem);
        super.onNewIntent(intent);
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        if (this.finderDetailFragment != null) {
            g2().H().setValue(Boolean.FALSE);
        }
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        g2().J();
        g2().M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResumeFragments() {
        super/*androidx.fragment.app.r*/.onResumeFragments();
        String str = p00.b.TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        if (j2(str)) {
            return;
        }
        if (this.finderDetailFragment == null) {
            k kVarO0 = getSupportFragmentManager().o0(k.TAG);
            this.finderDetailFragment = kVarO0 instanceof k ? kVarO0 : null;
        }
        if (this.finderDetailFragment != null) {
            g2().H().setValue(Boolean.TRUE);
        }
        x xVar = this.finderItem;
        if (xVar == null) {
            f2().n(getIntent().getStringExtra("facility_id"));
        } else if (xVar != null) {
            g2().E(xVar);
        }
    }

    public boolean overlapToolbar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q0(com.disney.wdpro.support.views.j callToAction) {
        i iVarC2 = c2();
        List listA = iVarC2 != null ? iVarC2.a() : CollectionsKt.emptyList();
        boolean zA = false;
        if (listA != null && !listA.isEmpty()) {
            zA = v00.g.a(((ft.j) listA.get(0)).getStartTime());
        }
        String str = this.orderFoodCtaText;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderFoodCtaText");
            str = null;
        }
        if (Intrinsics.areEqual(str, callToAction != null ? callToAction.o(this) : null)) {
            g2().G(this.finderItem, zA);
            return;
        }
        if (!Intrinsics.areEqual(getString(rx.j.opp_view_menu), callToAction != null ? callToAction.o(this) : null)) {
            super.q0(callToAction);
        } else {
            g2().P(this.finderItem);
            super.q0(callToAction);
        }
    }
}
