package com.disney.wdpro.commons;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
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
import java.util.ArrayList;
import java.util.Optional;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    protected boolean isManualInjectionNeeded() {
        return false;
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    public void attachBaseContext(Context context) {
        context.getResources().getConfiguration().fontScale = 1.0f;
        super.attachBaseContext(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BaseActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BaseActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BaseActivity#onCreate", (ArrayList) null);
        }
        if (isManualInjectionNeeded()) {
            inject();
        } else {
            AndroidInjection.inject(this);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        this.adobeNotificationTrackingHelper.handleLocalPushTracking(getIntent());
        this.crashHelper.sendBreadcrumb(getClass().getSimpleName());
        this.navigator = new Navigator((FragmentActivity) this, bundle, R$id.fragment_container, this.navigationListener);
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

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        this.adobeNotificationTrackingHelper.handleLocalPushTracking(getIntent());
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
        bundle.putString("STICKY_LISTENER_ID", this.stickyListenerId);
        this.navigator.saveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        Integer num = REQUEST_SIGNIN;
        if (i != num.intValue()) {
            super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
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

    protected void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        this.bus.register(this);
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }

    protected void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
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
