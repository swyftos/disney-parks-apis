package com.disney.cruise.disneycruise.deeplink;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.activities.SplashScreenActivity;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.notifications.NotificationActionManager;
import com.go.disney.disneycruise.analytics.AdobePushNotificationsAnalytics;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.um.AtHomePNAnalyticsManager;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.braze.DclPushNotificationData;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.analytics.OnBoardPNAnalyticsManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider;
import com.go.disney.disneycruise.onboard.feature.notifications.OnBoardPNHelper;
import com.google.common.base.Strings;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.Serializable;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkDispatcherActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/cruise/disneycruise/deeplink/DeepLinkDispatcherActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "trackAtHomePushNotification", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;", "deepLinkDispatcher", "Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;", "getDeepLinkDispatcher", "()Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;", "setDeepLinkDispatcher", "(Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;)V", "Lcom/go/disney/disneycruise/athome/um/AtHomePNAnalyticsManager;", "atHomePNAnalyticsManager", "Lcom/go/disney/disneycruise/athome/um/AtHomePNAnalyticsManager;", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardPNAnalyticsManager;", "onBoardPNAnalyticsManager", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardPNAnalyticsManager;", "Lcom/go/disney/disneycruise/onboard/feature/notifications/OnBoardPNHelper;", "onBoardPNHelper", "Lcom/go/disney/disneycruise/onboard/feature/notifications/OnBoardPNHelper;", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "brazeNewRelicAnalytics", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "Lcom/disney/cruise/disneycruise/notifications/NotificationActionManager;", "notificationActionManager", "Lcom/disney/cruise/disneycruise/notifications/NotificationActionManager;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class DeepLinkDispatcherActivity extends FragmentActivity implements TraceFieldInterface {
    public Trace _nr_trace;
    private AtHomeAnalytics atHomeAnalytics;
    private AtHomePNAnalyticsManager atHomePNAnalyticsManager;
    private BrazeNewRelicAnalytics brazeNewRelicAnalytics;

    @Inject
    public DeepLinkDispatcher deepLinkDispatcher;
    private NotificationActionManager notificationActionManager;
    private OnBoardPNAnalyticsManager onBoardPNAnalyticsManager;
    private OnBoardPNHelper onBoardPNHelper;

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public final DeepLinkDispatcher getDeepLinkDispatcher() {
        DeepLinkDispatcher deepLinkDispatcher = this.deepLinkDispatcher;
        if (deepLinkDispatcher != null) {
            return deepLinkDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deepLinkDispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        AtHomeAnalytics atHomeAnalytics;
        AtHomePNAnalyticsManager atHomePNAnalyticsManager;
        BrazeNewRelicAnalytics brazeNewRelicAnalytics;
        OnBoardPNAnalyticsManager onBoardPNAnalyticsManager;
        OnBoardPNHelper onBoardPNHelper;
        TraceMachine.startTracing("DeepLinkDispatcherActivity");
        NotificationActionManager notificationActionManager = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "DeepLinkDispatcherActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DeepLinkDispatcherActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.di.DclAppComponentProvider");
        ((DclAppComponentProvider) application).getDclAppComponent().inject(this);
        AtHomeComponentProvider application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        this.atHomeAnalytics = application2.getAtHomeComponent().provideAtHomeAnalytics();
        AtHomeComponentProvider application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        this.atHomePNAnalyticsManager = application3.getAtHomeComponent().provideAtHomePNAnalyticsManager();
        DclOnBoardCommonsComponentProvider application4 = getApplication();
        Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        this.onBoardPNAnalyticsManager = application4.getDclOnBoardCommonsComponent().provideOnBoardPNAnalyticsManager();
        DclCommonsComponentProvider application5 = getApplication();
        Intrinsics.checkNotNull(application5, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        this.brazeNewRelicAnalytics = application5.getDclCommonsComponent().provideBrazeNewRelicAnalytics();
        DclOnBoardComponentProvider application6 = getApplication();
        Intrinsics.checkNotNull(application6, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider");
        this.onBoardPNHelper = application6.getDclOnBoardComponent().provideOnBoardPNHelper();
        AtHomeAnalytics atHomeAnalytics2 = this.atHomeAnalytics;
        if (atHomeAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atHomeAnalytics");
            atHomeAnalytics = null;
        } else {
            atHomeAnalytics = atHomeAnalytics2;
        }
        AtHomePNAnalyticsManager atHomePNAnalyticsManager2 = this.atHomePNAnalyticsManager;
        if (atHomePNAnalyticsManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atHomePNAnalyticsManager");
            atHomePNAnalyticsManager = null;
        } else {
            atHomePNAnalyticsManager = atHomePNAnalyticsManager2;
        }
        BrazeNewRelicAnalytics brazeNewRelicAnalytics2 = this.brazeNewRelicAnalytics;
        if (brazeNewRelicAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("brazeNewRelicAnalytics");
            brazeNewRelicAnalytics = null;
        } else {
            brazeNewRelicAnalytics = brazeNewRelicAnalytics2;
        }
        OnBoardPNAnalyticsManager onBoardPNAnalyticsManager2 = this.onBoardPNAnalyticsManager;
        if (onBoardPNAnalyticsManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardPNAnalyticsManager");
            onBoardPNAnalyticsManager = null;
        } else {
            onBoardPNAnalyticsManager = onBoardPNAnalyticsManager2;
        }
        OnBoardPNHelper onBoardPNHelper2 = this.onBoardPNHelper;
        if (onBoardPNHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardPNHelper");
            onBoardPNHelper = null;
        } else {
            onBoardPNHelper = onBoardPNHelper2;
        }
        this.notificationActionManager = new NotificationActionManager(atHomeAnalytics, atHomePNAnalyticsManager, brazeNewRelicAnalytics, onBoardPNAnalyticsManager, onBoardPNHelper);
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_deep_link_flag", true);
        Serializable serializableExtra = getIntent().getSerializableExtra("push_notification_data");
        if (serializableExtra != null) {
            bundle.putSerializable("push_notification_data", serializableExtra);
        }
        final DclPushNotificationData serializableExtra2 = getIntent().getSerializableExtra("push_notification_data");
        if (serializableExtra2 != null && Intrinsics.areEqual("inAppMessage", serializableExtra2.getType())) {
            new Handler().postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.deeplink.DeepLinkDispatcherActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DeepLinkDispatcherActivity.onCreate$lambda$1(this.f$0, serializableExtra2);
                }
            }, 4000L);
        }
        Uri data = getIntent().getData();
        if (data != null) {
            getDeepLinkDispatcher().setDeepLinkData(new DeepLinkData(data, bundle));
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        trackAtHomePushNotification(intent);
        String stringExtra = getIntent().getStringExtra("mobileEventKey");
        if (!Strings.isNullOrEmpty(stringExtra)) {
            DclCommonsComponentProvider application7 = getApplication();
            Intrinsics.checkNotNull(application7, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
            AdobePushNotificationsAnalytics adobePushNotificationsAnalyticsProvideAdobePushNotificationsAnalytics = application7.getDclCommonsComponent().provideAdobePushNotificationsAnalytics();
            if (stringExtra == null) {
                stringExtra = "";
            }
            adobePushNotificationsAnalyticsProvideAdobePushNotificationsAnalytics.trackMobileEventKeyReceivedAction(stringExtra);
        }
        if (getIntent().getBooleanExtra("is_adobe_notification", false) && serializableExtra2 != null) {
            NotificationActionManager notificationActionManager2 = this.notificationActionManager;
            if (notificationActionManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager2 = null;
            }
            notificationActionManager2.handlePushNotificationAnalytics(serializableExtra2);
            NotificationActionManager notificationActionManager3 = this.notificationActionManager;
            if (notificationActionManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager3 = null;
            }
            notificationActionManager3.handlePushNotificationStatusTapped(serializableExtra2);
            NotificationActionManager notificationActionManager4 = this.notificationActionManager;
            if (notificationActionManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
            } else {
                notificationActionManager = notificationActionManager4;
            }
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            notificationActionManager.handleAdobePushTracking(intent2, true);
        }
        Bundle deepLinkExtras = getDeepLinkDispatcher().getDeepLinkExtras();
        if (isTaskRoot()) {
            Intent intent3 = new Intent((Context) this, (Class<?>) SplashScreenActivity.class);
            intent3.setFlags(268435456);
            if (deepLinkExtras != null && deepLinkExtras.getBoolean("foundation")) {
                intent3.putExtras(deepLinkExtras);
            }
            startActivity(intent3);
        }
        finish();
        TraceMachine.exitMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(DeepLinkDispatcherActivity deepLinkDispatcherActivity, DclPushNotificationData dclPushNotificationData) {
        AtHomeAnalytics atHomeAnalytics = deepLinkDispatcherActivity.atHomeAnalytics;
        if (atHomeAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atHomeAnalytics");
            atHomeAnalytics = null;
        }
        atHomeAnalytics.createBasicAnalytics().trackAction(String.valueOf(dclPushNotificationData.getMobileEventKey()));
    }

    private final void trackAtHomePushNotification(Intent intent) {
        AtHomePNAnalyticsManager atHomePNAnalyticsManager;
        if (intent.getBooleanExtra("pushTrack", false)) {
            Bundle bundleExtra = intent.getBundleExtra("trackInfo");
            String string = bundleExtra != null ? bundleExtra.getString("trackAction", "") : null;
            String str = string == null ? "" : string;
            String string2 = bundleExtra != null ? bundleExtra.getString("trackMessage", "") : null;
            String str2 = string2 == null ? "" : string2;
            AtHomePNAnalyticsManager atHomePNAnalyticsManager2 = this.atHomePNAnalyticsManager;
            if (atHomePNAnalyticsManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("atHomePNAnalyticsManager");
                atHomePNAnalyticsManager = null;
            } else {
                atHomePNAnalyticsManager = atHomePNAnalyticsManager2;
            }
            AtHomePNAnalyticsManager.trackNotification$default(atHomePNAnalyticsManager, str2, str, (String) null, 4, (Object) null);
        }
    }
}
