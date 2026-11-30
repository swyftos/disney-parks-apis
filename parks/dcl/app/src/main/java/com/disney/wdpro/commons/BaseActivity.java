package com.disney.wdpro.commons;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import com.disney.wdpro.aligator.AligatorComponentsProvider;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.screenreporter.ScreenReporter;
import com.disney.wdpro.commons.screenreporter.ScreenReporterLifecycleObserver;
import com.disney.wdpro.commons.screenreporter.ScreenReportingData;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sticky.StickyEventListener;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.squareup.otto.StickyEventBus;
import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasAndroidInjector;
import java.util.Optional;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public abstract class BaseActivity extends AppCompatActivity implements StickyEventListener, NavigationExecutor, ApptentiveActivityInfo, HasAndroidInjector, ScreenReportingData, TraceFieldInterface {
    public static final Integer REQUEST_SIGNIN = 99;
    public Trace _nr_trace;

    @Inject
    public AdobeNotificationTrackingHelper adobeNotificationTrackingHelper;

    @Inject
    public AnalyticsHelper analyticsHelper;

    @Inject
    DispatchingAndroidInjector<Object> androidInjector;

    @Inject
    public AuthenticationManager authenticationManager;

    @Inject
    public StickyEventBus bus;

    @Inject
    public CrashHelper crashHelper;
    private String dynamicScreenId;
    private String dynamicScreenKey;
    private boolean isScreenNameAutoSent = true;

    @Inject
    public Navigator.NavigationListener navigationListener;
    public Navigator navigator;
    private String screenKey;

    @Inject
    protected Optional<ScreenReporter> screenReporter;

    @Inject
    ScreenReporterLifecycleObserver screenReporterLifecycleObserver;

    @Inject
    SecretConfig secretConfig;
    private String stickyListenerId;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    protected boolean isManualInjectionNeeded() {
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    private void inject() {
        ComponentCallbacks2 application = getApplication();
        if (application == null) {
            return;
        }
        CommonsComponent commonsComponent = ((CommonsComponentProvider) application).getCommonsComponent();
        this.bus = commonsComponent.getStickyEventBus();
        this.authenticationManager = commonsComponent.getAuthenticationManager();
        this.navigationListener = commonsComponent.getNavigationListener();
        this.analyticsHelper = commonsComponent.getAnalyticsHelper();
        this.crashHelper = commonsComponent.getCrashHelper();
        this.adobeNotificationTrackingHelper = commonsComponent.getAdobeNotificationTrackingHelper();
        this.screenReporter = commonsComponent.getScreenReporter();
        this.screenReporterLifecycleObserver = commonsComponent.getScreenReporterLifecycleObserver();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        context.getResources().getConfiguration().fontScale = 1.0f;
        super.attachBaseContext(context);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BaseActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BaseActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "BaseActivity#onCreate", null);
        }
        if (isManualInjectionNeeded()) {
            inject();
        } else {
            AndroidInjection.inject(this);
        }
        super.onCreate(bundle);
        this.adobeNotificationTrackingHelper.handleLocalPushTracking(getIntent());
        this.crashHelper.sendBreadcrumb(getClass().getSimpleName());
        this.navigator = new Navigator(this, bundle, R$id.fragment_container, this.navigationListener);
        if (getApplication() instanceof AligatorComponentsProvider) {
            ((AligatorComponentsProvider) getApplication()).setNavigator(this.navigator);
        }
        if (bundle == null) {
            this.stickyListenerId = getClass().getSimpleName() + ":" + System.currentTimeMillis();
        } else {
            this.stickyListenerId = bundle.getString("STICKY_LISTENER_ID");
        }
        getLifecycle().addObserver(this.screenReporterLifecycleObserver);
        TraceMachine.exitMethod();
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.adobeNotificationTrackingHelper.handleLocalPushTracking(getIntent());
    }

    @Override // androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("STICKY_LISTENER_ID", this.stickyListenerId);
        this.navigator.saveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Integer num = REQUEST_SIGNIN;
        if (i != num.intValue()) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        if (i2 == -1) {
            NavigationEntry<?> pendingNavigation = this.navigator.getPendingNavigation(num.toString());
            if ((pendingNavigation instanceof IntentNavigationEntry) && ((IntentNavigationEntry) pendingNavigation).hasSharedElementTransition()) {
                final ViewTreeObserver viewTreeObserver = getWindow().getDecorView().getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.commons.BaseActivity.1
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnPreDrawListener(this);
                        }
                        BaseActivity.this.navigator.executePendingNavigation(BaseActivity.REQUEST_SIGNIN.toString());
                        return true;
                    }
                });
                return;
            } else {
                this.navigator.executePendingNavigation(num.toString());
                return;
            }
        }
        this.navigator.removePendingNavigation(num.toString());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.bus.register(this);
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.bus.unregister(this);
        Apptentive.unregisterApptentiveActivityInfoCallback();
    }

    @Override // com.disney.wdpro.sticky.StickyEventListener
    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String str, NavigationEntry navigationEntry) {
        this.navigator.navigateTo((NavigationEntry<?>) navigationEntry);
    }

    @Override // dagger.android.HasAndroidInjector
    public AndroidInjector<Object> androidInjector() {
        return this.androidInjector;
    }

    @Override // com.disney.wdpro.commons.screenreporter.ScreenReportingData
    public String getScreenKey() {
        return this.screenKey;
    }

    @Override // com.disney.wdpro.commons.screenreporter.ScreenReportingData
    public String getDynamicScreenKey() {
        return this.dynamicScreenKey;
    }

    @Override // com.disney.wdpro.commons.screenreporter.ScreenReportingData
    public String getDynamicScreenId() {
        return this.dynamicScreenId;
    }

    @Override // com.disney.wdpro.commons.screenreporter.ScreenReportingData
    public boolean isScreenNameAutoSent() {
        return this.isScreenNameAutoSent;
    }
}
