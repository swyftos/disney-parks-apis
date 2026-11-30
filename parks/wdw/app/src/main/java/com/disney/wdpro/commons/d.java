package com.disney.wdpro.commons;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sticky.StickyEventListener;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.squareup.otto.StickyEventBus;
import java.util.ArrayList;
import java.util.Optional;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
@Instrumented
public abstract class d extends androidx.appcompat.app.d implements StickyEventListener, bn.b, ApptentiveActivityInfo, dagger.android.h, dn.a, TraceFieldInterface {
    public static final Integer REQUEST_SIGNIN = 99;
    private static final String STICKY_LISTENER_ID = "STICKY_LISTENER_ID";
    public Trace _nr_trace;

    @Inject
    public vm.a adobeNotificationTrackingHelper;

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;

    @Inject
    dagger.android.f<Object> androidInjector;

    @Inject
    public AuthenticationManager authenticationManager;

    @Inject
    public StickyEventBus bus;

    @Inject
    public com.disney.wdpro.analytics.o crashHelper;
    private String dynamicScreenId;
    private String dynamicScreenKey;
    private boolean isScreenNameAutoSent = true;

    @Inject
    public com.disney.wdpro.aligator.c.b navigationListener;
    public com.disney.wdpro.aligator.c navigator;
    private String screenKey;

    @Inject
    protected Optional<dn.b> screenReporter;

    @Inject
    dn.c screenReporterLifecycleObserver;

    @Inject
    com.disney.wdpro.commons.settings.f secretConfig;
    private String stickyListenerId;

    class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ ViewTreeObserver val$observer;

        a(ViewTreeObserver viewTreeObserver) {
            this.val$observer = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (this.val$observer.isAlive()) {
                this.val$observer.removeOnPreDrawListener(this);
            }
            d.this.navigator.e(d.REQUEST_SIGNIN.toString());
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inject() {
        ComponentCallbacks2 application = getApplication();
        if (application == null) {
            return;
        }
        com.disney.wdpro.commons.di.a aVarA = ((com.disney.wdpro.commons.di.b) application).A();
        this.bus = aVarA.getStickyEventBus();
        this.authenticationManager = aVarA.getAuthenticationManager();
        this.navigationListener = aVarA.d();
        this.analyticsHelper = aVarA.getAnalyticsHelper();
        this.crashHelper = aVarA.a();
        this.adobeNotificationTrackingHelper = aVarA.f();
        this.screenReporter = aVarA.c();
        this.screenReporterLifecycleObserver = aVarA.e();
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public dagger.android.b<Object> androidInjector() {
        return this.androidInjector;
    }

    public void attachBaseContext(Context context) {
        context.getResources().getConfiguration().fontScale = 1.0f;
        super.attachBaseContext(context);
    }

    public boolean displayNetworkErrorBanners() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    @Override // dn.a
    public String getDynamicScreenId() {
        return this.dynamicScreenId;
    }

    @Override // dn.a
    public String getDynamicScreenKey() {
        return this.dynamicScreenKey;
    }

    @Override // dn.a
    public String getScreenKey() {
        return this.screenKey;
    }

    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    protected boolean isManualInjectionNeeded() {
        return false;
    }

    @Override // dn.a
    public boolean isScreenNameAutoSent() {
        return this.isScreenNameAutoSent;
    }

    public boolean isUserLoggedIn() {
        return this.authenticationManager.isUserAuthenticated();
    }

    @Override // bn.b
    public void navigate(String str, NavigationEntry navigationEntry) {
        this.navigator.o(navigationEntry);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i, int i2, Intent intent) {
        Integer num = REQUEST_SIGNIN;
        if (i != num.intValue()) {
            super/*androidx.fragment.app.r*/.onActivityResult(i, i2, intent);
            return;
        }
        if (i2 != -1) {
            this.navigator.q(num.toString());
            return;
        }
        IntentNavigationEntry intentNavigationEntryI = this.navigator.i(num.toString());
        if (!(intentNavigationEntryI instanceof IntentNavigationEntry) || !intentNavigationEntryI.q()) {
            this.navigator.e(num.toString());
        } else {
            ViewTreeObserver viewTreeObserver = getWindow().getDecorView().getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new a(viewTreeObserver));
        }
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
            dagger.android.a.a(this);
        }
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        this.adobeNotificationTrackingHelper.d(getIntent());
        this.crashHelper.sendBreadcrumb(getClass().getSimpleName());
        this.navigator = new com.disney.wdpro.aligator.c(this, bundle, q.fragment_container, this.navigationListener);
        if (getApplication() instanceof com.disney.wdpro.aligator.a) {
            getApplication().v(this.navigator);
        }
        if (bundle == null) {
            this.stickyListenerId = getClass().getSimpleName() + AnalyticsContextData.COLON_SYMBOL + System.currentTimeMillis();
        } else {
            this.stickyListenerId = bundle.getString(STICKY_LISTENER_ID);
        }
        getLifecycle().a(this.screenReporterLifecycleObserver);
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        super/*androidx.activity.s*/.onNewIntent(intent);
        this.adobeNotificationTrackingHelper.d(getIntent());
    }

    protected void onPause() {
        super/*androidx.fragment.app.r*/.onPause();
        this.bus.unregister(this);
        Apptentive.unregisterApptentiveActivityInfoCallback();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        this.bus.register(this);
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super/*androidx.activity.s*/.onSaveInstanceState(bundle);
        bundle.putString(STICKY_LISTENER_ID, this.stickyListenerId);
        this.navigator.s(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public void setDynamicScreenId(String str) {
        this.dynamicScreenId = str;
    }

    public void setDynamicScreenKey(String str) {
        this.dynamicScreenKey = str;
    }

    public void setScreenKey(String str) {
        this.screenKey = str;
    }

    public void setScreenNameAutoSent(boolean z) {
        this.isScreenNameAutoSent = z;
    }

    @Override // bn.b
    public void navigate(String str) {
        this.navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str))).m());
    }
}
