package com.disney.wdpro.commons;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sticky.StickyEventListener;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BaseActivity extends AppCompatActivity implements StickyEventListener, NavigationExecutor {
    public static final Integer REQUEST_SIGNIN = 99;
    private static final String STICKY_LISTENER_ID = "STICKY_LISTENER_ID";

    @Inject
    protected AnalyticsHelper analyticsHelper;

    @Inject
    protected AuthenticationManager authenticationManager;

    @Inject
    protected StickyEventBus bus;

    @Inject
    protected CrashHelper crashHelper;

    @Inject
    protected Navigator.NavigationListener navigationListener;
    protected Navigator navigator;
    private String stickyListenerId;

    public static /* synthetic */ WindowInsetsCompat $r8$lambda$s5bdHNRd3gW3GNkmoAiYsRGkk9M(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(0, windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars()).top, 0, windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom);
        return windowInsetsCompat;
    }

    private void fitSystemLayout() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), new OnApplyWindowInsetsListener() { // from class: com.disney.wdpro.commons.BaseActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return BaseActivity.$r8$lambda$s5bdHNRd3gW3GNkmoAiYsRGkk9M(view, windowInsetsCompat);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inject() {
        CommonsComponent commonsComponent = ((CommonsComponentProvider) getApplication()).getCommonsComponent();
        this.bus = commonsComponent.getStickyEventBus();
        this.authenticationManager = commonsComponent.getAuthenticationManager();
        this.navigationListener = commonsComponent.getNavigationListener();
        this.analyticsHelper = commonsComponent.getAnalyticsHelper();
        this.crashHelper = commonsComponent.getCrashHelper();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupSystemBars() {
        if (Build.VERSION.SDK_INT >= 35) {
            Window window = getWindow();
            View decorView = window.getDecorView();
            window.setStatusBarColor(-16777216);
            window.setNavigationBarColor(-16777216);
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(LanguageChangeManager.INSTANCE.wrap(context));
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public Resources getResources() {
        Resources resources = super.getResources();
        try {
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            return resources;
        } catch (Exception e) {
            e.getMessage();
            return resources;
        }
    }

    @Override // com.disney.wdpro.sticky.StickyEventListener
    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    public boolean isUserLoggedIn() {
        return this.authenticationManager.isUserAuthenticated();
    }

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String str, NavigationEntry navigationEntry) {
        this.navigator.navigateTo(navigationEntry);
    }

    @Override // androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Integer num = REQUEST_SIGNIN;
        if (i != num.intValue()) {
            super.onActivityResult(i, i2, intent);
        } else if (i2 == -1) {
            this.navigator.executePendingNavigation(num.toString());
        } else {
            this.navigator.removePendingNavigation(num.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onConfigurationChanged(Configuration configuration) {
        getResources();
        super.onConfigurationChanged(configuration);
        LanguageChangeManager.INSTANCE.updateLocale(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        inject();
        setScreenOrientation();
        super.onCreate(bundle);
        this.crashHelper.sendBreadcrumb(getClass().getSimpleName());
        this.navigator = new Navigator(this, bundle, R.id.fragment_container, this.navigationListener);
        if (bundle == null) {
            this.stickyListenerId = getClass().getSimpleName() + ":" + System.currentTimeMillis();
        } else {
            this.stickyListenerId = bundle.getString(STICKY_LISTENER_ID);
        }
        setupSystemBars();
        fitSystemLayout();
        ActivityManager.getInstance().addActivity(this);
        ActivityManager.getInstance().setAnalyticsHelper(this.analyticsHelper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        ActivityManager.getInstance().removeActivity(this);
    }

    @Override // androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        try {
            this.bus.unregister(this);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        LanguageChangeManager.INSTANCE.updateLocale(this);
        try {
            this.bus.register(this);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(STICKY_LISTENER_ID, this.stickyListenerId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void setScreenOrientation() {
        try {
            setRequestedOrientation(1);
        } catch (Exception unused) {
        }
    }
}
