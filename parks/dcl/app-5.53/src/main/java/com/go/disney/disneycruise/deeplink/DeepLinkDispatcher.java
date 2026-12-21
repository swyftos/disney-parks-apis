package com.go.disney.disneycruise.deeplink;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.adobe.marketing.mobile.Assurance;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.commons.livedata.LiveDataFuture;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tagmanager.DataLayer;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DeepLinkDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001bJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;", "", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "deepLinkManager", "Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;", "newRelicAnalyticsHelper", "<init>", "(Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;)V", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "deepLinkData", "Lkotlin/Function1;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "navigationEntry", "", OnBoardMetricsAnalyticsConstants.ACTION, "navigateIfEntryIsValid", "(Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;Lkotlin/jvm/functions/Function1;)V", "data", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "activity", WebConstants.HYBRID_PLUGIN_CMD_NAVIGATE, "(Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;Lcom/disney/wdpro/commons/navigation/NavigationExecutor;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Landroid/app/Activity;", "handle", "(Landroid/app/Activity;)V", "(Landroid/app/Activity;Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;)V", "Landroid/os/Bundle;", "getDeepLinkExtras", "()Landroid/os/Bundle;", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "getDeepLinkData", "()Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "setDeepLinkData", "(Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;)V", "Companion", "LiveDataObserver", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Singleton
@SourceDebugExtension({"SMAP\nDeepLinkDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepLinkDispatcher.kt\ncom/go/disney/disneycruise/deeplink/DeepLinkDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
public final class DeepLinkDispatcher {
    private DeepLinkData deepLinkData;
    private final DeepLinkManager deepLinkManager;
    private final NewRelicAnalyticsHelper newRelicAnalyticsHelper;
    public static final int $stable = 8;

    @Inject
    public DeepLinkDispatcher(DeepLinkManager deepLinkManager, NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(deepLinkManager, "deepLinkManager");
        Intrinsics.checkNotNullParameter(newRelicAnalyticsHelper, "newRelicAnalyticsHelper");
        this.deepLinkManager = deepLinkManager;
        this.newRelicAnalyticsHelper = newRelicAnalyticsHelper;
    }

    public final void setDeepLinkData(DeepLinkData deepLinkData) {
        this.deepLinkData = deepLinkData;
    }

    public final void handle(final Activity activity) {
        DeepLinkData deepLinkData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof NavigationExecutor) && (activity instanceof LifecycleOwner) && (deepLinkData = this.deepLinkData) != null) {
            if (deepLinkData.getUri().getQueryParameter("adb_validation_sessionid") != null) {
                Assurance.startSession(deepLinkData.getUri().toString());
                return;
            }
            final LiveDataObserver liveDataObserver = new LiveDataObserver(this, (NavigationExecutor) activity, deepLinkData);
            final Future<IntentNavigationEntry> deepLinkNavigation = this.deepLinkManager.getDeepLinkNavigation(deepLinkData);
            navigateIfEntryIsValid(deepLinkData, new Function1() { // from class: com.go.disney.disneycruise.deeplink.DeepLinkDispatcher$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return DeepLinkDispatcher.handle$lambda$2$lambda$1(activity, this, liveDataObserver, deepLinkNavigation, (IntentNavigationEntry) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit handle$lambda$2$lambda$1(Activity activity, DeepLinkDispatcher deepLinkDispatcher, final LiveDataObserver liveDataObserver, final Future future, IntentNavigationEntry intentNavigationEntry) {
        DeepLinkData deepLinkData;
        Intrinsics.checkNotNullParameter(intentNavigationEntry, "it");
        if ((activity instanceof DclFoundationBaseActivity) && (deepLinkData = deepLinkDispatcher.deepLinkData) != null) {
            ((DclFoundationBaseActivity) activity).validatePreDeepLink(deepLinkData);
        }
        LiveDataFuture<IntentNavigationEntry> liveDataFuture = new LiveDataFuture<IntentNavigationEntry>(future) { // from class: com.go.disney.disneycruise.deeplink.DeepLinkDispatcher$handle$1$1$liveData$1
            protected void onInactive() {
                removeObserver(liveDataObserver);
            }
        };
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataFuture.observe((LifecycleOwner) activity, liveDataObserver);
        return Unit.INSTANCE;
    }

    public final void handle(Activity activity, DeepLinkData deepLinkData) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (activity instanceof NavigationExecutor) {
            this.deepLinkData = deepLinkData;
            IntentNavigationEntry intentNavigationEntry = this.deepLinkManager.getDeepLinkNavigation(deepLinkData).get();
            Intrinsics.checkNotNull(intentNavigationEntry);
            navigate(deepLinkData, (NavigationExecutor) activity, intentNavigationEntry);
        }
    }

    public final Bundle getDeepLinkExtras() {
        IntentNavigationEntry intentNavigationEntry;
        Intent intent;
        DeepLinkData deepLinkData = this.deepLinkData;
        if (deepLinkData == null || (intentNavigationEntry = this.deepLinkManager.getDeepLinkNavigation(deepLinkData).get()) == null || (intent = (Intent) intentNavigationEntry.getTarget()) == null) {
            return null;
        }
        return intent.getExtras();
    }

    private final void navigateIfEntryIsValid(DeepLinkData deepLinkData, Function1<? super IntentNavigationEntry, Unit> action) {
        IntentNavigationEntry intentNavigationEntry;
        Future<IntentNavigationEntry> deepLinkNavigation = this.deepLinkManager.getDeepLinkNavigation(deepLinkData);
        if (deepLinkNavigation != null && (intentNavigationEntry = deepLinkNavigation.get()) != null) {
            action.invoke(intentNavigationEntry);
        } else {
            this.deepLinkData = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(DeepLinkData data, NavigationExecutor activity, IntentNavigationEntry navigationEntry) {
        if (navigationEntry.getInternalTargetClass() == null && ((Intent) navigationEntry.getTarget()).getData() != null && Intrinsics.areEqual(((Intent) navigationEntry.getTarget()).getAction(), "android.intent.action.VIEW")) {
            try {
                activity.navigate((String) null, navigationEntry);
                this.deepLinkData = null;
                return;
            } catch (ActivityNotFoundException e) {
                this.newRelicAnalyticsHelper.recordHandledException(e);
                DLog.e(e, "No application can handle the Url provided please review url format", new Object[0]);
                return;
            }
        }
        Bundle bundle = data.getBundle();
        if (bundle != null) {
            ((Intent) navigationEntry.getTarget()).putExtras(bundle);
        }
        ((Intent) navigationEntry.getTarget()).setData(data.getUri());
        if (this.deepLinkData != null) {
            ComponentName component = ((Intent) navigationEntry.getTarget()).getComponent();
            if (!Intrinsics.areEqual(component != null ? component.getClassName() : null, activity.getClass().getName())) {
                activity.navigate("DeepLink", navigationEntry);
            } else if (activity instanceof DclBaseActivity) {
                DclBaseActivity dclBaseActivity = (DclBaseActivity) activity;
                if (dclBaseActivity.onDeepLinkShouldRefresh()) {
                    dclBaseActivity.onRefresh(data);
                } else {
                    dclBaseActivity.navigate("DeepLink", navigationEntry);
                }
            }
        }
        this.deepLinkData = null;
    }

    /* JADX INFO: compiled from: DeepLinkDispatcher.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher$LiveDataObserver;", "Landroidx/lifecycle/Observer;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "activity", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "deepLinkData", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "<init>", "(Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;Lcom/disney/wdpro/commons/navigation/NavigationExecutor;Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;)V", "activityRef", "Ljava/lang/ref/WeakReference;", "onChanged", "", DataLayer.EVENT_KEY, "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class LiveDataObserver implements Observer<ResponseEvent<IntentNavigationEntry>> {
        private final WeakReference<NavigationExecutor> activityRef;
        private final DeepLinkData deepLinkData;
        final /* synthetic */ DeepLinkDispatcher this$0;

        public LiveDataObserver(DeepLinkDispatcher deepLinkDispatcher, NavigationExecutor navigationExecutor, DeepLinkData deepLinkData) {
            Intrinsics.checkNotNullParameter(navigationExecutor, "activity");
            Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
            this.this$0 = deepLinkDispatcher;
            this.deepLinkData = deepLinkData;
            this.activityRef = new WeakReference<>(navigationExecutor);
        }

        public void onChanged(ResponseEvent<IntentNavigationEntry> event) {
            Intrinsics.checkNotNullParameter(event, DataLayer.EVENT_KEY);
            if (!event.isSuccess() || this.activityRef.get() == null) {
                return;
            }
            DeepLinkDispatcher deepLinkDispatcher = this.this$0;
            DeepLinkData deepLinkData = this.deepLinkData;
            NavigationExecutor navigationExecutor = this.activityRef.get();
            Intrinsics.checkNotNull(navigationExecutor);
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            deepLinkDispatcher.navigate(deepLinkData, navigationExecutor, (IntentNavigationEntry) payload);
        }
    }
}
