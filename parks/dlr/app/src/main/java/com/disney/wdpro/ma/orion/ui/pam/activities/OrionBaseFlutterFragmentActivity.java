package com.disney.wdpro.ma.orion.ui.pam.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.d0;
import androidx.core.view.l1;
import androidx.core.view.r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.activities.BaseFlutterFragmentActivity;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterFragment;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapData;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapHeader;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapPinModel;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionRecommenderMapProvider;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.pam.CheckoutSucceededEvent;
import com.disney.wdpro.ma.orion.ui.pam.MagicAccessFlutterConstants;
import com.disney.wdpro.ma.orion.ui.pam.PamViewModel;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.OrionPamPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.OrionPamPaymentsSheetContract;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.OrionPaymentCancelledException;
import com.disney.wdpro.ma.support.core.common.MAEdgeToEdgeActivityPreferences;
import com.disney.wdpro.ma.support.core.common.MAEdgeToEdgeExt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \u007f2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u007fB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00172\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010#\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0013¢\u0006\u0004\b0\u00101J;\u00108\u001a\u00020\b\"\n\b\u0000\u00103*\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u00132\u000e\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020206H\u0004¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0013H\u0014¢\u0006\u0004\b:\u00101J\u000f\u0010;\u001a\u00020\bH\u0014¢\u0006\u0004\b;\u0010\u0007J-\u0010?\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010\u00132\b\u0010=\u001a\u0004\u0018\u00010\u00132\b\u0010>\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010\u0007J\u0019\u0010C\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bC\u0010DJ\u0011\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020%H\u0016¢\u0006\u0004\bH\u0010'J\u000f\u0010I\u001a\u00020%H\u0016¢\u0006\u0004\bI\u0010'R(\u0010L\u001a\b\u0012\u0004\u0012\u00020K0J8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010n\u001a\u0004\u0018\u00010E8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010G\"\u0004\bq\u0010rR\u001b\u0010w\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0014\u0010y\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020|0{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~¨\u0006\u0080\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionBaseFlutterFragmentActivity;", "Lcom/disney/wdpro/flutter/commons/activities/BaseFlutterFragmentActivity;", "Landroidx/lifecycle/e0;", "Lio/flutter/plugin/common/EventChannel$EventSink;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/support/core/common/MAEdgeToEdgeActivityPreferences;", "<init>", "()V", "", "applyBottomInsetsToNavigationBar", "hideBottomNavigationBar", "Landroid/view/View;", "findTabContainer", "()Landroid/view/View;", "setupMethodChannels", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "state", "handleState", "(Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;)V", "", OrionDeepLinkConstants.ORDER_ID_KEY, "", "offerRemainingSeconds", "", "flutterAnalyticsData", "", "flutterAnalyticsValues", "launchOneClickPaymentSheet", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;)V", "mapTitle", "mapSubtitle", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel;", "mapPinsList", "parkId", "launchViewMyMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "", "isFoundationActivity", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "getDartEntrypointFunctionName", "()Ljava/lang/String;", "Lio/flutter/embedding/android/FlutterFragment;", "T", OrionBaseFlutterFragmentActivity.ROUTE_KEY, "entrypoint", "Ljava/lang/Class;", "fragmentClass", "displayFlutterRouteWithPooledEngine", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V", "getUniqueEngineId", "onDestroy", "code", "message", OrionDeepLinkConstants.TRIPS_DETAILS, "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "endOfStream", "event", "success", "(Ljava/lang/Object;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "shouldSkipTopPadding", "shouldSkipBottomPadding", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$orion_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "orionFlutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "getOrionFlutterEngineManager", "()Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "setOrionFlutterEngineManager", "(Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;)V", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "orionInternalDeepLinks", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "getOrionInternalDeepLinks", "()Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "setOrionInternalDeepLinks", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionRecommenderMapProvider;", "genieMapDetailsProvider", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionRecommenderMapProvider;", "getGenieMapDetailsProvider", "()Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionRecommenderMapProvider;", "setGenieMapDetailsProvider", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionRecommenderMapProvider;)V", "myNavigator", "Lcom/disney/wdpro/aligator/c;", "getMyNavigator", "setMyNavigator", "(Lcom/disney/wdpro/aligator/c;)V", "pamViewModel$delegate", "Lkotlin/Lazy;", "getPamViewModel", "()Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel;", "pamViewModel", "Lkotlinx/coroutines/p0;", "activityScope", "Lkotlinx/coroutines/p0;", "Lg/c;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$OrionUiPaymentSheetData;", "oneClickPaymentActivityLauncher", "Lg/c;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBaseFlutterFragmentActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBaseFlutterFragmentActivity.kt\ncom/disney/wdpro/ma/orion/ui/pam/activities/OrionBaseFlutterFragmentActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,493:1\n1#2:494\n808#3,11:495\n16#4,3:506\n19#4:510\n16#5:509\n161#6,8:511\n*S KotlinDebug\n*F\n+ 1 OrionBaseFlutterFragmentActivity.kt\ncom/disney/wdpro/ma/orion/ui/pam/activities/OrionBaseFlutterFragmentActivity\n*L\n136#1:495,11\n81#1:506,3\n81#1:510\n81#1:509\n167#1:511,8\n*E\n"})
public class OrionBaseFlutterFragmentActivity extends BaseFlutterFragmentActivity implements e0, EventChannel.EventSink, ScreenNavigationHelper, MAEdgeToEdgeActivityPreferences {

    @NotNull
    private static final String CHECKOUT_SUCCEEDED_EVENT = "checkoutSucceeded";

    @NotNull
    private static final String FLUTTER_FRAGMENT_TAG = "flutter_fragment";

    @NotNull
    public static final String IS_FOUNDATION_ACTIVITY_KEY = "is_foundation_activity";

    @NotNull
    private static final String PAYMENT_SCREEN_CLOSED_EVENT = "paymentScreenClosed";

    @NotNull
    private static final String PAYMENT_SCREEN_COMPLETE_EVENT = "paymentScreenComplete";

    @NotNull
    private static final String PAYMENT_SCREEN_RUNNING_EVENT = "paymentScreenRunning";

    @NotNull
    public static final String ROUTE_KEY = "route";

    @Inject
    public o crashHelper;

    @Inject
    public OrionRecommenderMapProvider genieMapDetailsProvider;

    @Nullable
    private com.disney.wdpro.aligator.c myNavigator;

    @Inject
    public FlutterParkEngineManager orionFlutterEngineManager;

    @Inject
    public OrionInternalDeepLinks orionInternalDeepLinks;

    @Inject
    public MAViewModelFactory<PamViewModel> viewModelFactory;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: pamViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pamViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pam.activities.e
        public final Object invoke() {
            return OrionBaseFlutterFragmentActivity.pamViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final p0 activityScope = q0.a(g1.c().plus(i2.b((f2) null, 1, (Object) null)));

    @NotNull
    private final g.c<OrionPamPaymentsBottomSheetActivity.OrionUiPaymentSheetData> oneClickPaymentActivityLauncher = registerForActivityResult(new OrionPamPaymentsSheetContract(), new g.a() { // from class: com.disney.wdpro.ma.orion.ui.pam.activities.f
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(Object obj) throws NoWhenBranchMatchedException {
            OrionBaseFlutterFragmentActivity.oneClickPaymentActivityLauncher$lambda$0(this.a, (Result) obj);
        }
    });

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity$handleState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity$handleState$1", f = "OrionBaseFlutterFragmentActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionBaseFlutterFragmentActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionBaseFlutterFragmentActivity.this.getPamViewModel().addMethodCallHandlers();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity$handleState$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity$handleState$2", f = "OrionBaseFlutterFragmentActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $route;
        int label;
        final /* synthetic */ OrionBaseFlutterFragmentActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$route = str;
            this.this$0 = orionBaseFlutterFragmentActivity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$route, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.getPamViewModel().launchPamFlow(this.$route);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void applyBottomInsetsToNavigationBar() {
        View viewFindTabContainer = findTabContainer();
        if (viewFindTabContainer == null) {
            return;
        }
        r0.A0(viewFindTabContainer, new d0() { // from class: com.disney.wdpro.ma.orion.ui.pam.activities.a
            public final l1 a(View view, l1 l1Var) {
                return OrionBaseFlutterFragmentActivity.applyBottomInsetsToNavigationBar$lambda$0(this.a, view, l1Var);
            }
        });
        r0.k0(viewFindTabContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final l1 applyBottomInsetsToNavigationBar$lambda$0(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, View view, l1 l1Var) {
        m4.e eVarG;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        l1 l1VarG = r0.G(orionBaseFlutterFragmentActivity.getWindow().getDecorView());
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), (l1VarG == null || (eVarG = l1VarG.g(l1.r.g())) == null) ? 0 : eVarG.d);
        return l1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayFlutterRouteWithPooledEngine$lambda$0(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, String str, Class cls, String str2, String str3, FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "engine");
        orionBaseFlutterFragmentActivity.setFlutterEngine(flutterEngine);
        orionBaseFlutterFragmentActivity.setCacheEngineId(str);
        FlutterFragment flutterFragmentBuild = new FlutterFragment.CachedEngineFragmentBuilder(cls, str).renderMode(RenderMode.surface).transparencyMode(TransparencyMode.opaque).shouldAttachEngineToActivity(true).shouldDelayFirstAndroidViewDraw(true).destroyEngineWithFragment(true).shouldAutomaticallyHandleOnBackPressed(true).build();
        Intrinsics.checkNotNullExpressionValue(flutterFragmentBuild, "build(...)");
        Bundle arguments = flutterFragmentBuild.getArguments();
        if (arguments != null) {
            arguments.putString("DART_ENTRY_POINT", str2);
        }
        ((com.disney.wdpro.commons.d) orionBaseFlutterFragmentActivity).navigator.v(flutterFragmentBuild).m().navigate();
        flutterEngine.getNavigationChannel().pushRoute(str3);
        return Unit.INSTANCE;
    }

    private final View findTabContainer() {
        View viewFindViewById = findViewById(R.id.tabContainer);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        getCrashHelper$orion_ui_release().recordHandledException(new IllegalStateException("tabContainer not found; global nav bar cannot be inset above the system navigation bar"));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PamViewModel getPamViewModel() {
        return (PamViewModel) this.pamViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void handleState(PamViewModel.UiState state) throws NoWhenBranchMatchedException {
        Objects.toString(state);
        if (state instanceof PamViewModel.UiState.FragmentAttached) {
            i.d(this.activityScope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
            return;
        }
        if (state instanceof PamViewModel.UiState.CallHandlersAdded) {
            String stringExtra = getIntent().getStringExtra(ROUTE_KEY);
            if (stringExtra == null) {
                finish();
                return;
            } else {
                i.d(this.activityScope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(stringExtra, this, null), 3, (Object) null);
                return;
            }
        }
        if (state instanceof PamViewModel.UiState.PamFlowLaunched) {
            return;
        }
        if (state instanceof PamViewModel.UiState.MethodDismiss) {
            finish();
            return;
        }
        if (state instanceof PamViewModel.UiState.MethodLaunchOneClick) {
            PamViewModel.UiState.MethodLaunchOneClick methodLaunchOneClick = (PamViewModel.UiState.MethodLaunchOneClick) state;
            methodLaunchOneClick.getOrderId();
            methodLaunchOneClick.getOfferRemainingSeconds();
            Objects.toString(methodLaunchOneClick.getFlutterAnalyticsData());
            launchOneClickPaymentSheet(methodLaunchOneClick.getOrderId(), methodLaunchOneClick.getOfferRemainingSeconds(), methodLaunchOneClick.getFlutterAnalyticsData(), methodLaunchOneClick.getFlutterAnalyticsValues());
            return;
        }
        if (state instanceof PamViewModel.UiState.MethodLaunchViewMyMap) {
            PamViewModel.UiState.MethodLaunchViewMyMap methodLaunchViewMyMap = (PamViewModel.UiState.MethodLaunchViewMyMap) state;
            Objects.toString(methodLaunchViewMyMap.getMapPinsList());
            launchViewMyMap(methodLaunchViewMyMap.getMapTitle(), methodLaunchViewMyMap.getMapSubtitle(), methodLaunchViewMyMap.getMapPinsList(), methodLaunchViewMyMap.getParkId());
            return;
        }
        if (state instanceof PamViewModel.UiState.Error) {
            Objects.toString(((PamViewModel.UiState.Error) state).getException());
            return;
        }
        if (state instanceof PamViewModel.UiState.PaymentFailed) {
            EventChannel.EventSink eventSink = getPamViewModel().getEventSink();
            if (eventSink != null) {
                eventSink.success(PAYMENT_SCREEN_CLOSED_EVENT);
                return;
            }
            return;
        }
        if (!(state instanceof PamViewModel.UiState.PaymentSuccess)) {
            if (!(state instanceof PamViewModel.UiState.StartOver)) {
                throw new NoWhenBranchMatchedException();
            }
            getPamViewModel().startOver();
        } else {
            EventChannel.EventSink eventSink2 = getPamViewModel().getEventSink();
            if (eventSink2 != null) {
                eventSink2.success(PAYMENT_SCREEN_COMPLETE_EVENT);
            }
        }
    }

    private final void hideBottomNavigationBar() {
        View viewFindTabContainer = findTabContainer();
        if (viewFindTabContainer != null) {
            viewFindTabContainer.setVisibility(8);
        }
    }

    private final void launchOneClickPaymentSheet(String orderId, Integer offerRemainingSeconds, Map<String, String> flutterAnalyticsData, Map<String, ? extends Object> flutterAnalyticsValues) {
        CheckoutSucceededEvent.INSTANCE.register(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pam.activities.g
            public final Object invoke() {
                return OrionBaseFlutterFragmentActivity.launchOneClickPaymentSheet$lambda$0(this.a);
            }
        });
        this.oneClickPaymentActivityLauncher.a(new OrionPamPaymentsBottomSheetActivity.OrionUiPaymentSheetData(new OrionPamPaymentsBottomSheetActivity.PamReviewSelectionPassThroughData(getOrionInternalDeepLinks().getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null))), new OrionPamPaymentsSheetActivity.PaymentSheetConfiguration(orderId, offerRemainingSeconds, flutterAnalyticsData, flutterAnalyticsValues, (Boolean) null, 16, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchOneClickPaymentSheet$lambda$0(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity) {
        EventChannel.EventSink eventSink = orionBaseFlutterFragmentActivity.getPamViewModel().getEventSink();
        if (eventSink != null) {
            eventSink.success(CHECKOUT_SUCCEEDED_EVENT);
        } else {
            orionBaseFlutterFragmentActivity.getPamViewModel().getPendingEvents$orion_ui_release().add(CHECKOUT_SUCCEEDED_EVENT);
        }
        return Unit.INSTANCE;
    }

    private final void launchViewMyMap(String mapTitle, String mapSubtitle, List<OrionMapPinModel> mapPinsList, String parkId) {
        getGenieMapDetailsProvider().updateRecommenderMapFromOrion(new OrionMapData(new OrionMapHeader(new Text(mapTitle, mapTitle, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), new Text(mapSubtitle, mapSubtitle, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), (ImageDefinition) null, 4, (DefaultConstructorMarker) null), mapPinsList, parkId));
        navigate(getOrionInternalDeepLinks().getString(new OrionInternalDeepLinks.Links.ViewMyMap(OrionDeepLinkConstants.MY_RECOMMENDER_MAP)));
    }

    static /* synthetic */ void launchViewMyMap$default(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, String str, String str2, List list, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchViewMyMap");
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        orionBaseFlutterFragmentActivity.launchViewMyMap(str, str2, list, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.getTag();
        if (fragment instanceof BaseFlutterFragment) {
            orionBaseFlutterFragmentActivity.setupMethodChannels();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void oneClickPaymentActivityLauncher$lambda$0(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, Result result) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof Result.Success)) {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            EventChannel.EventSink eventSink = orionBaseFlutterFragmentActivity.getPamViewModel().getEventSink();
            if (eventSink != null) {
                eventSink.success(PAYMENT_SCREEN_CLOSED_EVENT);
            }
            Result.Failure failure = (Result.Failure) result;
            if (!(failure.getException() instanceof OrionPaymentCancelledException)) {
                Objects.toString(failure.getException());
                orionBaseFlutterFragmentActivity.getCrashHelper$orion_ui_release().recordHandledException(failure.getException());
            }
            Object data = com.disney.wdpro.ma.support.core.result.ResultKt.getData(result);
            failure.getException().getMessage();
            Objects.toString(data);
            return;
        }
        EventChannel.EventSink eventSink2 = orionBaseFlutterFragmentActivity.getPamViewModel().getEventSink();
        if (eventSink2 != null) {
            eventSink2.success(PAYMENT_SCREEN_RUNNING_EVENT);
        }
        Result.Success success = (Result.Success) result;
        if (success.getData() instanceof OrionPamPaymentsSheetActivity.PaymentSheetResult.TimerExpired) {
            orionBaseFlutterFragmentActivity.handleState(PamViewModel.UiState.StartOver.INSTANCE);
        }
        if (success.getData() instanceof OrionPamPaymentsSheetActivity.PaymentSheetResult.BookingFail) {
            orionBaseFlutterFragmentActivity.handleState(PamViewModel.UiState.StartOver.INSTANCE);
        }
        if (success.getData() instanceof OrionPamPaymentsSheetActivity.PaymentSheetResult.BookingSuccess) {
            EventChannel.EventSink eventSink3 = orionBaseFlutterFragmentActivity.getPamViewModel().getEventSink();
            if (eventSink3 != null) {
                eventSink3.success(CHECKOUT_SUCCEEDED_EVENT);
            } else {
                orionBaseFlutterFragmentActivity.getPamViewModel().getPendingEvents$orion_ui_release().add(CHECKOUT_SUCCEEDED_EVENT);
            }
            orionBaseFlutterFragmentActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PamViewModel pamViewModel_delegate$lambda$0(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity) {
        return (PamViewModel) v1.f(orionBaseFlutterFragmentActivity, orionBaseFlutterFragmentActivity.getViewModelFactory$orion_ui_release()).a(PamViewModel.class);
    }

    private final void setupMethodChannels() {
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine != null) {
            getPamViewModel().fragmentAttached(flutterEngine);
        }
        getPamViewModel().getState().observe(this, new s0() { // from class: com.disney.wdpro.ma.orion.ui.pam.activities.d
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionBaseFlutterFragmentActivity.setupMethodChannels$lambda$1(this.a, (PamViewModel.UiState) obj);
            }
        });
        getPamViewModel().onListen(null, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setupMethodChannels$lambda$1(OrionBaseFlutterFragmentActivity orionBaseFlutterFragmentActivity, PamViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(uiState);
        orionBaseFlutterFragmentActivity.handleState(uiState);
    }

    protected final <T extends FlutterFragment> void displayFlutterRouteWithPooledEngine(@NotNull final String route, @NotNull final String entrypoint, @NotNull final Class<? extends FlutterFragment> fragmentClass) {
        Intrinsics.checkNotNullParameter(route, ROUTE_KEY);
        Intrinsics.checkNotNullParameter(entrypoint, "entrypoint");
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        final String uniqueEngineId = getUniqueEngineId();
        FlutterParkEngineManager.createEngine$default(getOrionFlutterEngineManager(), uniqueEngineId, entrypoint, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pam.activities.c
            public final Object invoke(Object obj) {
                return OrionBaseFlutterFragmentActivity.displayFlutterRouteWithPooledEngine$lambda$0(this.a, uniqueEngineId, fragmentClass, entrypoint, route, (FlutterEngine) obj);
            }
        }, 4, (Object) null);
    }

    public void endOfStream() {
        EventChannel.EventSink eventSink = getPamViewModel().getEventSink();
        if (eventSink != null) {
            eventSink.endOfStream();
        }
    }

    public void error(@Nullable String code, @Nullable String message, @Nullable Object details) {
        Objects.toString(details);
        EventChannel.EventSink eventSink = getPamViewModel().getEventSink();
        if (eventSink != null) {
            eventSink.error(code, message, details);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void finishContainingActivity() {
        super.finishContainingActivity();
    }

    @NotNull
    public final o getCrashHelper$orion_ui_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final String getDartEntrypointFunctionName() {
        return MagicAccessFlutterConstants.ENTRY_POINT;
    }

    @NotNull
    public final OrionRecommenderMapProvider getGenieMapDetailsProvider() {
        OrionRecommenderMapProvider orionRecommenderMapProvider = this.genieMapDetailsProvider;
        if (orionRecommenderMapProvider != null) {
            return orionRecommenderMapProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genieMapDetailsProvider");
        return null;
    }

    @Nullable
    protected final com.disney.wdpro.aligator.c getMyNavigator() {
        return this.myNavigator;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @NotNull
    public final FlutterParkEngineManager getOrionFlutterEngineManager() {
        FlutterParkEngineManager flutterParkEngineManager = this.orionFlutterEngineManager;
        if (flutterParkEngineManager != null) {
            return flutterParkEngineManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orionFlutterEngineManager");
        return null;
    }

    @NotNull
    public final OrionInternalDeepLinks getOrionInternalDeepLinks() {
        OrionInternalDeepLinks orionInternalDeepLinks = this.orionInternalDeepLinks;
        if (orionInternalDeepLinks != null) {
            return orionInternalDeepLinks;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orionInternalDeepLinks");
        return null;
    }

    @NotNull
    protected String getUniqueEngineId() {
        return "orion_" + getClass().getSimpleName() + "_" + Integer.toHexString(hashCode());
    }

    @NotNull
    public final MAViewModelFactory<PamViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<PamViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isFoundationActivity() {
        if (!getIntent().hasExtra(IS_FOUNDATION_ACTIVITY_KEY)) {
            getCrashHelper$orion_ui_release().recordHandledException(new IllegalStateException("IS_FOUNDATION_ACTIVITY_KEY extra missing"));
        }
        return getIntent().getBooleanExtra(IS_FOUNDATION_ACTIVITY_KEY, false);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void navigateOneStepBack() {
        super.navigateOneStepBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        MAEdgeToEdgeExt mAEdgeToEdgeExt = MAEdgeToEdgeExt.INSTANCE;
        mAEdgeToEdgeExt.configureEdgeToEdgeWindow(this);
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        View viewFindViewById = findViewById(R.id.toolbar_container);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        mAEdgeToEdgeExt.installEdgeToEdgeInsetListener(this);
        if (isFoundationActivity()) {
            applyBottomInsetsToNavigationBar();
        } else {
            hideBottomNavigationBar();
        }
        isFoundationActivity();
        this.myNavigator = new com.disney.wdpro.aligator.c(this, (Bundle) null);
        getSupportFragmentManager().l(new h0() { // from class: com.disney.wdpro.ma.orion.ui.pam.activities.b
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                OrionBaseFlutterFragmentActivity.onCreate$lambda$3(this.a, fragmentManager, fragment);
            }
        });
        if (savedInstanceState != null) {
            List listE0 = getSupportFragmentManager().E0();
            Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE0) {
                if (obj instanceof BaseFlutterFragment) {
                    arrayList.add(obj);
                }
            }
            BaseFlutterFragment baseFlutterFragment = (BaseFlutterFragment) CollectionsKt.firstOrNull(arrayList);
            if (baseFlutterFragment != null) {
                setFlutterEngine(baseFlutterFragment.getFlutterEngine());
                setupMethodChannels();
            }
        }
    }

    protected void onDestroy() {
        try {
            super/*androidx.appcompat.app.d*/.onDestroy();
        } catch (RuntimeException e) {
            getCrashHelper$orion_ui_release().recordHandledException(e);
            e.getMessage();
        }
        CheckoutSucceededEvent.INSTANCE.clear();
        q0.f(this.activityScope, (CancellationException) null, 1, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        finish();
        startActivity(intent);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void openUrlLink(@NotNull String str) {
        super.openUrlLink(str);
    }

    public final void setCrashHelper$orion_ui_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setGenieMapDetailsProvider(@NotNull OrionRecommenderMapProvider orionRecommenderMapProvider) {
        Intrinsics.checkNotNullParameter(orionRecommenderMapProvider, "<set-?>");
        this.genieMapDetailsProvider = orionRecommenderMapProvider;
    }

    protected final void setMyNavigator(@Nullable com.disney.wdpro.aligator.c cVar) {
        this.myNavigator = cVar;
    }

    public final void setOrionFlutterEngineManager(@NotNull FlutterParkEngineManager flutterParkEngineManager) {
        Intrinsics.checkNotNullParameter(flutterParkEngineManager, "<set-?>");
        this.orionFlutterEngineManager = flutterParkEngineManager;
    }

    public final void setOrionInternalDeepLinks(@NotNull OrionInternalDeepLinks orionInternalDeepLinks) {
        Intrinsics.checkNotNullParameter(orionInternalDeepLinks, "<set-?>");
        this.orionInternalDeepLinks = orionInternalDeepLinks;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultCodeAndFinishContainingActivity(int i) {
        super.setResultCodeAndFinishContainingActivity(i);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper
    public /* bridge */ void setResultOkAndFinishContainingActivity() {
        super.setResultOkAndFinishContainingActivity();
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<PamViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    public boolean shouldSkipBottomPadding() {
        return isFoundationActivity();
    }

    public boolean shouldSkipTopPadding() {
        return false;
    }

    public void success(@Nullable Object event) {
    }
}
