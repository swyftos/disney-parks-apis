package com.go.disney.disneycruise.athome.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.content.ContextCompat;
import androidx.core.content.IntentCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.navigation.SystemBarScrims;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.MyPlansFragment;
import com.go.disney.disneycruise.athome.model.hybrid.HybridResponse;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ItemStateroom;
import com.go.disney.disneycruise.athome.model.reservation.ResAsset;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.widget.composables.ContentLoadingKt;
import com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt;
import com.go.disney.disneycruise.widget.composables.text.TextAvenir;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointDetails;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DclWebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J#\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0013H\u0014J\b\u0010\u001d\u001a\u00020\u0013H\u0014J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0016J\n\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010#\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0010H\u0016J/\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/H\u0016J\b\u00102\u001a\u00020\u0013H\u0002J\b\u00103\u001a\u00020\u0013H\u0014J\b\u00104\u001a\u00020\u0013H\u0014J\b\u00105\u001a\u00020\u0013H\u0016J\u0010\u00106\u001a\u00020\u00132\u0006\u00107\u001a\u00020*H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069²\u0006\n\u0010:\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010;\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/DclWebViewActivity;", "Lcom/go/disney/disneycruise/athome/activity/WebViewBaseActivity;", "<init>", "()V", "entryPoints", "", "entryPointDetails", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointDetails;", "start", "", "end", AnalyticsConstants.LOAD_TIME_WEB, AnalyticsConstants.WEB_FLOW_ERROR, "item", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "confirmationResultDelivered", "", "shouldOverrideTheme", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "DclWebViewScreen", "modifier", "Landroidx/compose/ui/Modifier;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "(Landroidx/compose/ui/Modifier;Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;Landroidx/compose/runtime/Composer;II)V", "onStart", "onResume", "loadWebFlow", "onAuthenticationSuccess", "onAuthenticationError", "creatingAccount", "getEntryPointDetails", "shipName", "showProgressDialog", "show", "handleErrorFlow", "correlationId", "description", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "showConfirmation", "data", "", "isClosing", "isImmediateFinish", "finishHandoffToConfirmation", "applyCloseTransition", "finishImmediately", "finish", "applyStatusBar", "colorRes", "Companion", "dcl-athome_release", "visibleState", "showLoading"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nDclWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclWebViewActivity.kt\ncom/go/disney/disneycruise/athome/activity/DclWebViewActivity\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,534:1\n28#2:535\n75#3:536\n1247#4,6:537\n1247#4,6:543\n1247#4,6:549\n1#5:555\n85#6:556\n85#6:557\n*S KotlinDebug\n*F\n+ 1 DclWebViewActivity.kt\ncom/go/disney/disneycruise/athome/activity/DclWebViewActivity\n*L\n177#1:535\n204#1:536\n206#1:537,6\n217#1:543,6\n218#1:549,6\n202#1:556\n203#1:557\n*E\n"})
public final class DclWebViewActivity extends WebViewBaseActivity {
    public static final String ACTIVITY_TYPE = "ACTIVITY_TYPE";
    public static final String CARD_ITEM = "CARD_ITEM";
    public static final String CONFIRMATION_NO = "CONFIRMATION_NO";
    public static final String DATE = "DATE";
    public static final String ENTRY_POINT = "ENTRY_POINT";
    public static final String PORT_CODE = "PORT_CODE";
    public static final String SHIP_CODE = "SHIP_CODE";
    public static final String URL = "URL";
    private boolean confirmationResultDelivered;
    private long end;
    private EntryPointDetails entryPointDetails;
    private String entryPoints = "";
    private String error;
    private boolean isClosing;
    private boolean isImmediateFinish;
    private Item item;
    private long loadTimeWeb;
    private long start;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DclWebViewScreen$lambda$8(DclWebViewActivity dclWebViewActivity, Modifier modifier, HybridCoordinator hybridCoordinator, int i, int i2, Composer composer, int i3) {
        dclWebViewActivity.DclWebViewScreen(modifier, hybridCoordinator, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity
    @Deprecated
    public /* bridge */ /* synthetic */ void onReceivedData(WebAnalyticsPlugin webAnalyticsPlugin, String str) {
        super.onReceivedData(webAnalyticsPlugin, str);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    protected boolean shouldOverrideTheme() {
        return false;
    }

    /* JADX INFO: compiled from: DclWebViewActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005JD\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005J(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J(\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J \u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/DclWebViewActivity$Companion;", "", "<init>", "()V", "CARD_ITEM", "", "ENTRY_POINT", "CONFIRMATION_NO", "ACTIVITY_TYPE", "DATE", "SHIP_CODE", "PORT_CODE", "URL", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "entryPoint", MyPlansFragment.CONFIRMATION_NO, "activityType", WebConstants.DATE, "shipCode", AnalyticsConstants.PORT_CODE, "url", "getHybridBookableNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getAnyHybridNavigationEntry", "getBabHybridNavigationEntry", WebConstants.X_BAND_REQUEST_ID, "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent createIntent(Context context, Item item, String entryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
            intent.setFlags(67108864);
            intent.putExtra("CARD_ITEM", item);
            intent.putExtra("ENTRY_POINT", entryPoint);
            return intent;
        }

        public final Intent createIntent(Context context, String confirmationNo, String activityType, String date, String shipCode, String portCode, String entryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(confirmationNo, MyPlansFragment.CONFIRMATION_NO);
            Intrinsics.checkNotNullParameter(activityType, "activityType");
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
            intent.setFlags(67108864);
            intent.putExtra("CONFIRMATION_NO", confirmationNo);
            intent.putExtra("ACTIVITY_TYPE", activityType);
            intent.putExtra("DATE", date);
            intent.putExtra("SHIP_CODE", shipCode);
            intent.putExtra("PORT_CODE", portCode);
            intent.putExtra("ENTRY_POINT", entryPoint);
            return intent;
        }

        public final Intent createIntent(Context context, String confirmationNo, String activityType, String entryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(confirmationNo, MyPlansFragment.CONFIRMATION_NO);
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
            intent.setFlags(67108864);
            intent.putExtra("CONFIRMATION_NO", confirmationNo);
            intent.putExtra("ACTIVITY_TYPE", activityType);
            intent.putExtra("ENTRY_POINT", entryPoint);
            return intent;
        }

        public final Intent createIntent(Context context, String entryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
            intent.setFlags(67108864);
            intent.putExtra("ENTRY_POINT", entryPoint);
            return intent;
        }

        public final Intent createIntent(Context context, String entryPoint, String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
            intent.setFlags(67108864);
            intent.putExtra("URL", url);
            intent.putExtra("ENTRY_POINT", entryPoint);
            return intent;
        }

        public final IntentNavigationEntry getHybridBookableNavigationEntry(Context context, String confirmationNo, String activityType, String entryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(confirmationNo, MyPlansFragment.CONFIRMATION_NO);
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(createIntent(context, confirmationNo, activityType, entryPoint)).withRequestCode(WebConstants.WEB_REQUEST).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }

        public final IntentNavigationEntry getAnyHybridNavigationEntry(Context context, String entryPoint, String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(createIntent(context, entryPoint, url)).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }

        public final IntentNavigationEntry getBabHybridNavigationEntry(Context context, String entryPoint, String xBandRequestId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            Intent intentCreateIntent = createIntent(context, entryPoint);
            intentCreateIntent.putExtra(WebConstants.X_BAND_REQUEST_ID, xBandRequestId);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intentCreateIntent).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DclWebViewScreen$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DclWebViewScreen$lambda$2(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setBackground(new ColorDrawable(0));
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R$color.white));
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString("ENTRY_POINT")) == null) {
            string = "";
        }
        this.entryPoints = string;
        getEntryPointDetails();
        setPageTitle(this.entryPoints);
        getAtHomeStackBaseActivityViewModel().isInHighTrust().observe(this, new DclWebViewActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return DclWebViewActivity.onCreate$lambda$0(this.f$0, (Boolean) obj);
            }
        }));
        ComponentActivityKt.setContent$default(this, (CompositionContext) null, ComposableLambdaKt.composableLambdaInstance(-699837669, true, new Function2<Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity.onCreate.2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) != 2 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-699837669, i, -1, "com.go.disney.disneycruise.athome.activity.DclWebViewActivity.onCreate.<anonymous> (DclWebViewActivity.kt:190)");
                    }
                    DclWebViewActivity dclWebViewActivity = DclWebViewActivity.this;
                    dclWebViewActivity.DclWebViewScreen(null, dclWebViewActivity.coordinator, composer, 0, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }
        }), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(DclWebViewActivity dclWebViewActivity, Boolean bool) {
        if (bool.booleanValue()) {
            dclWebViewActivity.loadWebFlow();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169  */
    /* JADX WARN: Code duplicated, block: B:71:0x0173  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public final void DclWebViewScreen(Modifier modifier, HybridCoordinator hybridCoordinator, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        HybridCoordinator hybridCoordinator2;
        int i4;
        Modifier modifier3;
        HybridCoordinator hybridCoordinator3;
        State stateCollectAsStateWithLifecycle;
        State stateCollectAsStateWithLifecycle2;
        boolean zChanged;
        Object objRememberedValue;
        final HybridCoordinator hybridCoordinator4;
        boolean zChangedInstance;
        Object objRememberedValue2;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2086975818);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                hybridCoordinator2 = hybridCoordinator;
                i3 |= composerStartRestartGroup.changedInstance(hybridCoordinator2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(this)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    hybridCoordinator3 = null;
                } else {
                    hybridCoordinator3 = hybridCoordinator2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2086975818, i3, -1, "com.go.disney.disneycruise.athome.activity.DclWebViewActivity.DclWebViewScreen (DclWebViewActivity.kt:200)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(getWebViewBaseViewModel().getFragmentVisibility(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(getWebViewBaseViewModel().getShowContentLoading(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Boolean boolValueOf = Boolean.valueOf(DclWebViewScreen$lambda$2(stateCollectAsStateWithLifecycle2));
                composerStartRestartGroup.startReplaceGroup(635004556);
                zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle2) | composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new DclWebViewActivity$DclWebViewScreen$1$1(this, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2) objRememberedValue, composerStartRestartGroup, 0);
                Modifier modifier5 = modifier3;
                hybridCoordinator4 = hybridCoordinator3;
                Modifier modifier6 = BackgroundKt.background-bw27NRU$default(modifier5, Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null);
                boolean zDclWebViewScreen$lambda$1 = DclWebViewScreen$lambda$1(stateCollectAsStateWithLifecycle);
                composerStartRestartGroup.startReplaceGroup(635015896);
                zChangedInstance = composerStartRestartGroup.changedInstance(this);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return DclWebViewActivity.DclWebViewScreen$lambda$5$lambda$4(this.f$0);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function0 function0 = (Function0) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(635018137);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return DclWebViewActivity.DclWebViewScreen$lambda$7$lambda$6(this.f$0);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                DclAnimatedStackKt.DclAnimatedStack(modifier6, zDclWebViewScreen$lambda$1, function0, (Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(320972176, true, new AnonymousClass4(hybridCoordinator4, stateCollectAsStateWithLifecycle2), composerStartRestartGroup, 54), composerStartRestartGroup, 24576, 0);
                composerStartRestartGroup = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
                hybridCoordinator4 = hybridCoordinator2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj, Object obj2) {
                        return DclWebViewActivity.DclWebViewScreen$lambda$8(this.f$0, modifier4, hybridCoordinator4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        hybridCoordinator2 = hybridCoordinator;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(this)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & 147) == 146) {
            if (i5 != 0) {
                modifier3 = Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                hybridCoordinator3 = null;
            } else {
                hybridCoordinator3 = hybridCoordinator2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2086975818, i3, -1, "com.go.disney.disneycruise.athome.activity.DclWebViewActivity.DclWebViewScreen (DclWebViewActivity.kt:200)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(getWebViewBaseViewModel().getFragmentVisibility(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(getWebViewBaseViewModel().getShowContentLoading(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Boolean boolValueOf2 = Boolean.valueOf(DclWebViewScreen$lambda$2(stateCollectAsStateWithLifecycle2));
            composerStartRestartGroup.startReplaceGroup(635004556);
            zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle2) | composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = new DclWebViewActivity$DclWebViewScreen$1$1(this, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new DclWebViewActivity$DclWebViewScreen$1$1(this, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            Modifier modifier7 = modifier3;
            hybridCoordinator4 = hybridCoordinator3;
            Modifier modifier8 = BackgroundKt.background-bw27NRU$default(modifier7, Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null);
            boolean zDclWebViewScreen$lambda$2 = DclWebViewScreen$lambda$1(stateCollectAsStateWithLifecycle);
            composerStartRestartGroup.startReplaceGroup(635015896);
            zChangedInstance = composerStartRestartGroup.changedInstance(this);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return DclWebViewActivity.DclWebViewScreen$lambda$5$lambda$4(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return DclWebViewActivity.DclWebViewScreen$lambda$5$lambda$4(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function1 = (Function0) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(635018137);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                objRememberedValue3 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return DclWebViewActivity.DclWebViewScreen$lambda$7$lambda$6(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return DclWebViewActivity.DclWebViewScreen$lambda$7$lambda$6(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            DclAnimatedStackKt.DclAnimatedStack(modifier8, zDclWebViewScreen$lambda$2, function1, (Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(320972176, true, new AnonymousClass4(hybridCoordinator4, stateCollectAsStateWithLifecycle2), composerStartRestartGroup, 54), composerStartRestartGroup, 24576, 0);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier7;
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                hybridCoordinator3 = null;
            } else {
                hybridCoordinator3 = hybridCoordinator2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2086975818, i3, -1, "com.go.disney.disneycruise.athome.activity.DclWebViewActivity.DclWebViewScreen (DclWebViewActivity.kt:200)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(getWebViewBaseViewModel().getFragmentVisibility(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(getWebViewBaseViewModel().getShowContentLoading(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Boolean boolValueOf3 = Boolean.valueOf(DclWebViewScreen$lambda$2(stateCollectAsStateWithLifecycle2));
            composerStartRestartGroup.startReplaceGroup(635004556);
            zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle2) | composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = new DclWebViewActivity$DclWebViewScreen$1$1(this, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new DclWebViewActivity$DclWebViewScreen$1$1(this, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf3, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            Modifier modifier9 = modifier3;
            hybridCoordinator4 = hybridCoordinator3;
            Modifier modifier10 = BackgroundKt.background-bw27NRU$default(modifier9, Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null);
            boolean zDclWebViewScreen$lambda$3 = DclWebViewScreen$lambda$1(stateCollectAsStateWithLifecycle);
            composerStartRestartGroup.startReplaceGroup(635015896);
            zChangedInstance = composerStartRestartGroup.changedInstance(this);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return DclWebViewActivity.DclWebViewScreen$lambda$5$lambda$4(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return DclWebViewActivity.DclWebViewScreen$lambda$5$lambda$4(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function2 = (Function0) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(635018137);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                objRememberedValue3 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return DclWebViewActivity.DclWebViewScreen$lambda$7$lambda$6(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return DclWebViewActivity.DclWebViewScreen$lambda$7$lambda$6(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            DclAnimatedStackKt.DclAnimatedStack(modifier10, zDclWebViewScreen$lambda$3, function2, (Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(320972176, true, new AnonymousClass4(hybridCoordinator4, stateCollectAsStateWithLifecycle2), composerStartRestartGroup, 54), composerStartRestartGroup, 24576, 0);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier9;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return DclWebViewActivity.DclWebViewScreen$lambda$8(this.f$0, modifier4, hybridCoordinator4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DclWebViewScreen$lambda$5$lambda$4(DclWebViewActivity dclWebViewActivity) {
        dclWebViewActivity.getWebViewBaseViewModel().setFragmentVisibility(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$DclWebViewScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: DclWebViewActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nDclWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclWebViewActivity.kt\ncom/go/disney/disneycruise/athome/activity/DclWebViewActivity$DclWebViewScreen$4\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,534:1\n70#2:535\n67#2,9:536\n77#2:581\n79#3,6:545\n86#3,3:560\n89#3,2:569\n93#3:580\n347#4,9:551\n356#4:571\n357#4,2:578\n4206#5,6:563\n1247#6,6:572\n*S KotlinDebug\n*F\n+ 1 DclWebViewActivity.kt\ncom/go/disney/disneycruise/athome/activity/DclWebViewActivity$DclWebViewScreen$4\n*L\n248#1:535\n248#1:536,9\n248#1:581\n248#1:545,6\n248#1:560,3\n248#1:569,2\n248#1:580\n248#1:551,9\n248#1:571\n248#1:578,2\n248#1:563,6\n258#1:572,6\n*E\n"})
    static final class AnonymousClass4 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
        final /* synthetic */ HybridCoordinator $coordinator;
        final /* synthetic */ State<Boolean> $showLoading$delegate;

        AnonymousClass4(HybridCoordinator hybridCoordinator, State<Boolean> state) {
            this.$coordinator = hybridCoordinator;
            this.$showLoading$delegate = state;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$DclWebViewScreen$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: DclWebViewActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @SourceDebugExtension({"SMAP\nDclWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclWebViewActivity.kt\ncom/go/disney/disneycruise/athome/activity/DclWebViewActivity$DclWebViewScreen$4$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,534:1\n1247#2,6:535\n1247#2,6:541\n*S KotlinDebug\n*F\n+ 1 DclWebViewActivity.kt\ncom/go/disney/disneycruise/athome/activity/DclWebViewActivity$DclWebViewScreen$4$1\n*L\n223#1:535,6\n233#1:541,6\n*E\n"})
        static final class AnonymousClass1 implements Function3<PaddingValues, Composer, Integer, Unit> {
            final /* synthetic */ HybridCoordinator $coordinator;
            final /* synthetic */ DclWebViewActivity this$0;

            AnonymousClass1(DclWebViewActivity dclWebViewActivity, HybridCoordinator hybridCoordinator) {
                this.this$0 = dclWebViewActivity;
                this.$coordinator = hybridCoordinator;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(PaddingValues paddingValues, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(paddingValues, "it");
                if ((i & 17) != 16 || !composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-963393951, i, -1, "com.go.disney.disneycruise.athome.activity.DclWebViewActivity.DclWebViewScreen.<anonymous>.<anonymous> (DclWebViewActivity.kt:220)");
                    }
                    Modifier.Companion companion = Modifier.Companion;
                    composer.startReplaceGroup(-1054580123);
                    boolean zChangedInstance = composer.changedInstance(this.this$0);
                    final DclWebViewActivity dclWebViewActivity = this.this$0;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$DclWebViewScreen$4$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return DclWebViewActivity.AnonymousClass4.AnonymousClass1.invoke$lambda$2$lambda$1(dclWebViewActivity, (Context) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    Function1 function1 = (Function1) objRememberedValue;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1054569103);
                    boolean zChangedInstance2 = composer.changedInstance(this.$coordinator) | composer.changedInstance(this.this$0);
                    final HybridCoordinator hybridCoordinator = this.$coordinator;
                    final DclWebViewActivity dclWebViewActivity2 = this.this$0;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$DclWebViewScreen$4$1$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return DclWebViewActivity.AnonymousClass4.AnonymousClass1.invoke$lambda$5$lambda$4(hybridCoordinator, dclWebViewActivity2, (FrameLayout) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    AndroidView_androidKt.AndroidView(function1, companion, (Function1) objRememberedValue2, composer, 48, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final FrameLayout invoke$lambda$2$lambda$1(DclWebViewActivity dclWebViewActivity, Context context) {
                Intrinsics.checkNotNullParameter(context, "ctx");
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setId(View.generateViewId());
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                dclWebViewActivity.setContainer(frameLayout);
                return frameLayout;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(HybridCoordinator hybridCoordinator, DclWebViewActivity dclWebViewActivity, FrameLayout frameLayout) {
                Intrinsics.checkNotNullParameter(frameLayout, "view");
                if (hybridCoordinator != null && dclWebViewActivity.getSupportFragmentManager().findFragmentById(frameLayout.getId()) == null) {
                    dclWebViewActivity.getSupportFragmentManager().beginTransaction().replace(frameLayout.getId(), hybridCoordinator.getHybridFragment()).commitNow();
                }
                return Unit.INSTANCE;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(animatedVisibilityScope, "$this$DclAnimatedStack");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(320972176, i, -1, "com.go.disney.disneycruise.athome.activity.DclWebViewActivity.DclWebViewScreen.<anonymous> (DclWebViewActivity.kt:219)");
            }
            DclWebViewActivityKt.WebFlowScaffoldHost(null, ComposableLambdaKt.rememberComposableLambda(-963393951, true, new AnonymousClass1(DclWebViewActivity.this, this.$coordinator), composer, 54), composer, 48, 1);
            if (DclWebViewActivity.DclWebViewScreen$lambda$2(this.$showLoading$delegate)) {
                Modifier modifierStatusBarsPadding = WindowInsetsPadding_androidKt.statusBarsPadding(Modifier.Companion);
                final DclWebViewActivity dclWebViewActivity = DclWebViewActivity.this;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierStatusBarsPadding);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                Function0 constructor = companion.getConstructor();
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composer2 = Updater.constructor-impl(composer);
                Updater.set-impl(composer2, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier, companion.getSetModifier());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                long jColorResource = ColorResources_androidKt.colorResource(R$color.snowball_blue_native, composer, 0);
                Color.Companion companion2 = Color.Companion;
                long j = companion2.getWhite-0d7_KjU();
                long j2 = companion2.getWhite-0d7_KjU();
                long jColorResource2 = ColorResources_androidKt.colorResource(R$color.snowball_blue_native, composer, 0);
                String strStringResource = StringResources_androidKt.stringResource(R$string.loading_ellipsis, composer, 0);
                TextStyle n = TextAvenir.INSTANCE.getS().getIV().getN();
                long jColorResource3 = ColorResources_androidKt.colorResource(R$color.luxlite_button_up_navigation_icon_color, composer, 0);
                composer.startReplaceGroup(-1054533920);
                boolean zChangedInstance = composer.changedInstance(dclWebViewActivity);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$DclWebViewScreen$4$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return DclWebViewActivity.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(dclWebViewActivity);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ContentLoadingKt.m1795ContentLoadingW9aPv4k(null, strStringResource, jColorResource, j, j2, jColorResource2, jColorResource3, null, 0.0f, true, n, (Function0) objRememberedValue, composer, 805334016, 0, 385);
                composer.endNode();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(DclWebViewActivity dclWebViewActivity) {
            dclWebViewActivity.finish();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DclWebViewScreen$lambda$7$lambda$6(DclWebViewActivity dclWebViewActivity) {
        dclWebViewActivity.getWebViewBaseViewModel().setFragmentVisibility(false);
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onStart() {
        super.onStart();
        this.start = System.currentTimeMillis();
    }

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        super.onResume();
        if (getAuthenticationManager().isUserAuthenticated()) {
            getAtHomeStackBaseActivityViewModel().performHighTrustCheck();
        }
    }

    private final void loadWebFlow() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            String str = this.entryPoints;
            EntryPointDetails entryPointDetails = this.entryPointDetails;
            hybridCoordinator.load(str, entryPointDetails != null ? entryPointDetails.getUrlTokens() : null);
        }
    }

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationSuccess() {
        loadWebFlow();
        return super.onAuthenticationSuccess();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationError(boolean creatingAccount) {
        if (!getAuthenticationManager().isUserAuthenticated() || getAtHomeStackBaseActivityViewModel().isLowTrust()) {
            return super.onAuthenticationError(creatingAccount);
        }
        String string = getString(R$string.banner_general_service_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.banner_general_service_error_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setErrorResult(string, string2);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f7  */
    /* JADX WARN: Multi-variable type inference failed */
    private final EntryPointDetails getEntryPointDetails() {
        EntryPointDetails entryPointDetails;
        String string;
        String confirmationNumber;
        String sailingId;
        String string2;
        String string3;
        String string4;
        Item item;
        ItemStateroom itemStateroom;
        String number;
        ItemStateroom itemStateroom2;
        Item item2;
        String confirmationNumber2;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        this.item = (Item) IntentCompat.getSerializableExtra(getIntent(), "CARD_ITEM", Item.class);
        this.entryPointDetails = new EntryPointDetails();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.entryPoints;
        String str2 = "";
        switch (str.hashCode()) {
            case -1647635001:
                if (str.equals(WebConstants.ENTRY_POINT_ID_PREPAID_GRATUITY)) {
                    item2 = this.item;
                    if (item2 != null && (confirmationNumber2 = item2.getConfirmationNumber()) != null) {
                        str2 = confirmationNumber2;
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, str2);
                }
                break;
            case -1646685628:
                if (str.equals(WebConstants.ENTRY_POINT_ID_BUILD_A_BAND)) {
                    Bundle extras = getIntent().getExtras();
                    if (extras != null && (string = extras.getString(WebConstants.X_BAND_REQUEST_ID)) != null) {
                        str2 = string;
                    }
                    linkedHashMap.put(WebConstants.X_BAND_REQUEST_ID, str2);
                }
                break;
            case -1465315147:
                if (str.equals(WebConstants.ENTRY_POINT_ID_MAKE_PAYMENT)) {
                    item2 = this.item;
                    if (item2 != null) {
                        str2 = confirmationNumber2;
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, str2);
                }
                break;
            case -1418074201:
                if (str.equals(WebConstants.ENTRY_POINT_ID_MODIFY_STATEROOM)) {
                    Item item3 = this.item;
                    if (item3 == null || (confirmationNumber = item3.getConfirmationNumber()) == null) {
                        confirmationNumber = "";
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, confirmationNumber);
                    Item item4 = this.item;
                    if (item4 != null && (sailingId = item4.getSailingId()) != null) {
                        str2 = sailingId;
                    }
                    linkedHashMap.put(WebConstants.SAILING_ID, str2);
                }
                break;
            case -1331701063:
                if (str.equals("dining")) {
                    item2 = this.item;
                    if (item2 != null) {
                        str2 = confirmationNumber2;
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, str2);
                }
                break;
            case -551334631:
                if (str.equals(WebConstants.ENTRY_POINT_ID_EXPLORE_ACTIVITIES)) {
                    Bundle extras2 = getIntent().getExtras();
                    if (extras2 == null || (string2 = extras2.getString("CONFIRMATION_NO")) == null) {
                        string2 = "";
                    }
                    linkedHashMap.put(WebConstants.RESERVATION_ID, string2);
                    Bundle extras3 = getIntent().getExtras();
                    if (extras3 != null && (string3 = extras3.getString("ACTIVITY_TYPE")) != null) {
                        str2 = string3;
                    }
                    linkedHashMap.put("activity-type", str2);
                }
                break;
            case -355765871:
                if (str.equals(WebConstants.ENTRY_POINT_ID_ANY_HYBRID)) {
                    Bundle extras4 = getIntent().getExtras();
                    if (extras4 != null && (string4 = extras4.getString("URL")) != null) {
                        str2 = string4;
                    }
                    linkedHashMap.put(WebConstants.ANY_URL, str2);
                }
                break;
            case 65408136:
                str.equals(WebConstants.ENTRY_POINT_ID_DUMMY);
                break;
            case 396413183:
                if (str.equals(WebConstants.ENTRY_POINT_ID_DECK_PLAN)) {
                    linkedHashMap.put(WebConstants.SHIP_NAME, shipName(this.item));
                    Item item5 = this.item;
                    if (!Intrinsics.areEqual((item5 == null || (itemStateroom2 = item5.getItemStateroom()) == null) ? null : itemStateroom2.getNumber(), Constants.GUARANTEE_STATEROOM) && (item = this.item) != null && (itemStateroom = item.getItemStateroom()) != null && (number = itemStateroom.getNumber()) != null) {
                        str2 = number;
                    }
                    linkedHashMap.put(WebConstants.STATEROOM_NO, str2);
                }
                break;
            case 739965333:
                if (str.equals(WebConstants.ENTRY_POINT_ID_MODIFY_INSURANCE)) {
                    item2 = this.item;
                    if (item2 != null) {
                        str2 = confirmationNumber2;
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, str2);
                }
                break;
            case 1046221065:
                if (str.equals(WebConstants.ENTRY_POINT_ID_SPECIAL_REQUEST)) {
                    item2 = this.item;
                    if (item2 != null) {
                        str2 = confirmationNumber2;
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, str2);
                }
                break;
            case 1049114493:
                if (str.equals(WebConstants.ENTRY_POINT_ID_AIR_VIEW_DETAILS)) {
                    item2 = this.item;
                    if (item2 != null) {
                        str2 = confirmationNumber2;
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, str2);
                }
                break;
            case 1609253903:
                if (str.equals(WebConstants.ENTRY_POINT_ID_DINING_LEGACY)) {
                    item2 = this.item;
                    if (item2 != null) {
                        str2 = confirmationNumber2;
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, str2);
                }
                break;
            case 1673451427:
                if (str.equals(WebConstants.ENTRY_POINT_ID_GROUND_TRANSFER)) {
                    item2 = this.item;
                    if (item2 != null) {
                        str2 = confirmationNumber2;
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, str2);
                }
                break;
            case 2090211915:
                if (str.equals(WebConstants.ENTRY_POINT_ID_ADD_ACTIVITIES)) {
                    Bundle extras5 = getIntent().getExtras();
                    if (extras5 == null || (string5 = extras5.getString("CONFIRMATION_NO")) == null) {
                        string5 = "";
                    }
                    linkedHashMap.put(WebConstants.CONFIRMATION_NO, string5);
                    Bundle extras6 = getIntent().getExtras();
                    if (extras6 == null || (string6 = extras6.getString("ACTIVITY_TYPE")) == null) {
                        string6 = "";
                    }
                    linkedHashMap.put("activity-type", string6);
                    Bundle extras7 = getIntent().getExtras();
                    if (extras7 == null || (string7 = extras7.getString("DATE")) == null) {
                        string7 = "";
                    }
                    linkedHashMap.put(WebConstants.DATE, string7);
                    Bundle extras8 = getIntent().getExtras();
                    if (extras8 == null || (string8 = extras8.getString("SHIP_CODE")) == null) {
                        string8 = "";
                    }
                    linkedHashMap.put(WebConstants.SHIP_CODE, string8);
                    Bundle extras9 = getIntent().getExtras();
                    if (extras9 != null && (string9 = extras9.getString("PORT_CODE")) != null) {
                        str2 = string9;
                    }
                    linkedHashMap.put(WebConstants.PORT_CODE, str2);
                }
                break;
        }
        if (!linkedHashMap.isEmpty() && (entryPointDetails = this.entryPointDetails) != null) {
            entryPointDetails.setUrlTokens(linkedHashMap);
        }
        EntryPointDetails entryPointDetails2 = this.entryPointDetails;
        if (entryPointDetails2 != null) {
            entryPointDetails2.setEntryPointId(this.entryPoints);
        }
        return this.entryPointDetails;
    }

    private final String shipName(Item item) {
        ResAsset sailingAsset;
        ResShip resShip;
        String name;
        if (item != null && (sailingAsset = item.getSailingAsset()) != null && (resShip = sailingAsset.getResShip()) != null && (name = resShip.getName()) != null && name.length() > 0 && !StringsKt.equals(Constants.GUARANTEE_STATEROOM, name, true)) {
            String strSubstring = name.substring(StringsKt.indexOf$default(name, " ", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strSubstring.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void showProgressDialog(boolean show) {
        String str;
        String string;
        Bundle extras = getIntent().getExtras();
        if (extras != null && (string = extras.getString("ACTIVITY_TYPE")) != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%s.%s", Arrays.copyOf(new Object[]{this.entryPoints, string}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = this.entryPoints;
        }
        if (!show) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.end = jCurrentTimeMillis;
            this.loadTimeWeb = jCurrentTimeMillis - this.start;
            getAtHomeAnalytics().recordPageLoadingWebFlows(str, this.loadTimeWeb, this.error);
        }
        setPageTitle(str);
        super.showProgressDialog(show);
    }

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void handleErrorFlow(String correlationId, String description, Integer errorCode, String url) {
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        this.error = description;
        super.handleErrorFlow(correlationId, description, errorCode, url);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void showConfirmation(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HybridResponse hybridResponse = (HybridResponse) GsonInstrumentation.fromJson(new Gson(), data.toString(), HybridResponse.class);
        Intent intentCreateIntent = ConfirmationActivity.createIntent(getApplicationContext(), hybridResponse.getSuccess().getMessage(), hybridResponse.getSuccess().getType());
        intentCreateIntent.putExtra(WebConstants.CARD_TYPE_ID, getIntent().getIntExtra(WebConstants.CARD_TYPE_ID, -1));
        intentCreateIntent.putExtra(WebConstants.CARD_BUTTON_ACTION_ID, getIntent().getStringExtra(WebConstants.CARD_BUTTON_ACTION_ID));
        intentCreateIntent.putExtra(WebConstants.CARD_TEXT_ACTION_ID, getIntent().getStringExtra(WebConstants.CARD_TEXT_ACTION_ID));
        this.confirmationResultDelivered = true;
        getNavigator().to(intentCreateIntent).addFlags(33554432).navigate();
        finishHandoffToConfirmation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void finishHandoffToConfirmation() {
        if (isFinishing() || this.isImmediateFinish) {
            return;
        }
        this.isClosing = true;
        this.isImmediateFinish = true;
        setResult(-1);
        Utils.hideSoftKeyboard(this);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04941(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$finishHandoffToConfirmation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DclWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.activity.DclWebViewActivity$finishHandoffToConfirmation$1", f = "DclWebViewActivity.kt", i = {}, l = {444}, m = "invokeSuspend", n = {}, s = {})
    static final class C04941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04941(Continuation<? super C04941> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclWebViewActivity.this.new C04941(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(550L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DclWebViewActivity.super.finish();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.app.DclActivity
    protected void applyCloseTransition() {
        if (this.isImmediateFinish) {
            overrideActivityTransition(1, 0, 0);
        } else {
            super.applyCloseTransition();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity
    protected void finishImmediately() {
        if (this.isImmediateFinish) {
            return;
        }
        this.isImmediateFinish = true;
        this.isClosing = true;
        Utils.hideSoftKeyboard(this);
        super.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.app.DclActivity
    public void finish() {
        if (this.isImmediateFinish || this.isClosing) {
            return;
        }
        this.isClosing = true;
        Utils.hideSoftKeyboard(this);
        if (this.error != null) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
            return;
        }
        if (!this.confirmationResultDelivered) {
            setResult(-1);
        }
        getWebViewBaseViewModel().setFragmentVisibility(false);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$finish$1, reason: invalid class name */
    /* JADX INFO: compiled from: DclWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.activity.DclWebViewActivity$finish$1", f = "DclWebViewActivity.kt", i = {}, l = {478}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclWebViewActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!DclWebViewActivity.this.isImmediateFinish) {
                DclWebViewActivity.this.isImmediateFinish = true;
                DclWebViewActivity.super.finish();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.activity.DclWebViewActivity$finish$2, reason: invalid class name */
    /* JADX INFO: compiled from: DclWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.activity.DclWebViewActivity$finish$2", f = "DclWebViewActivity.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclWebViewActivity.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(550L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DclWebViewActivity.this.isImmediateFinish = true;
            DclWebViewActivity.super.finish();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void applyStatusBar(int colorRes) {
        int color = ContextCompat.getColor(this, colorRes);
        SystemBarScrims.applyEdgeToEdgeSystemBarScrims((Activity) this, color, -16777216);
        new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView()).setAppearanceLightStatusBars(DclWebViewActivityKt.isLightStatusBarColor(color));
    }
}
