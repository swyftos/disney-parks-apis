package com.go.disney.disneycruise.app.navigation;

import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.p001activity.OnBackPressedCallback;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.DclBaseHybridFragment;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.common.DclNavigationProvider;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.di.DclCommonsActivityModule;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.disneycruise.util.BackPressedUtils;
import com.go.disney.disneycruise.util.BannerHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclBaseActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0004*\u0002\u0013I\b\u0017\u0018\u0000 K2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001KB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0016H\u0014J\b\u0010\u001a\u001a\u00020\u0016H\u0014J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0017J\u0012\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001cH\u0016J\u001a\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001c2\b\b\u0001\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001cH\u0016J\u0018\u0010'\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\"H\u0016J\"\u0010'\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001c2\b\b\u0001\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020\"H\u0016J*\u0010'\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001c2\b\b\u0001\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"H\u0002J\u0018\u0010*\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020-H\u0016J\u0018\u0010.\u001a\u00020\u00162\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020&H\u0016J\b\u00100\u001a\u00020\u0016H\u0016J\b\u00101\u001a\u00020\u0016H\u0016J\u0016\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000204J\b\u00106\u001a\u00020\u0016H\u0016J \u00107\u001a\u00020\u00162\b\u00108\u001a\u0004\u0018\u0001092\f\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u00010;H\u0016J\u0018\u0010<\u001a\u00020\u00162\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020&H\u0016J\u0012\u0010=\u001a\u00020\u00162\b\b\u0001\u0010>\u001a\u00020&H\u0016J\b\u0010?\u001a\u00020&H\u0016J\u0012\u0010@\u001a\u00020\u00162\b\b\u0001\u0010A\u001a\u00020&H\u0016J\b\u0010B\u001a\u00020&H\u0016J\b\u0010C\u001a\u00020\u0016H\u0016J\b\u0010D\u001a\u00020\u0016H\u0016J\b\u0010E\u001a\u00020\u0016H\u0002J\b\u0010F\u001a\u00020\u0016H\u0002J\b\u0010G\u001a\u00020\u0016H\u0002R\u001e\u0010\u0006\u001a\u00020\u00078\u0016@\u0016X\u0097.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0004\n\u0002\u0010J¨\u0006L"}, d2 = {"Lcom/go/disney/disneycruise/app/navigation/DclBaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/go/disney/disneycruise/common/DclNavigationProvider;", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "<init>", "()V", "bannerHelper", "Lcom/go/disney/disneycruise/util/BannerHelper;", "getBannerHelper", "()Lcom/go/disney/disneycruise/util/BannerHelper;", "setBannerHelper", "(Lcom/go/disney/disneycruise/util/BannerHelper;)V", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "setNavigator", "(Lcom/disney/wdpro/aligator/Navigator;)V", "backPressedCallback", "com/go/disney/disneycruise/app/navigation/DclBaseActivity$backPressedCallback$1", "Lcom/go/disney/disneycruise/app/navigation/DclBaseActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "getCurrentFragment", "Landroidx/fragment/app/Fragment;", "onBackPressed", "onRefresh", "data", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "onDeepLinkShouldRefresh", "", "addFragment", "fragment", "containerId", "", "replaceFragment", "addToBackStack", "withAnimation", "replaceFragmentWithNoAnimation", "startSecondLevelActivity", "intent", "Landroid/content/Intent;", "startSecondLevelActivityForResult", "requestCode", "showNetworkErrorBanner", "hideNetworkErrorBanner", "showServiceErrorBanner", "message", "", "title", "hideServiceErrorBanner", WebConstants.HYBRID_PLUGIN_CMD_NAVIGATE, "id", "", "entry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "startActivityForResult", "setStatusBarColor", "color", "getStatusBarColor", "setStatusBarColorByColorInt", "colorInt", "getSystemUiVisibility", "setLightStatusBarMode", "setDarkStatusBarMode", "handleSaveFromLaunch", "showMbleScreen", "setupBroadcastReceiver", "broadcastReciever", "com/go/disney/disneycruise/app/navigation/DclBaseActivity$broadcastReciever$1", "Lcom/go/disney/disneycruise/app/navigation/DclBaseActivity$broadcastReciever$1;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
public class DclBaseActivity extends AppCompatActivity implements DclNavigationProvider, NavigationExecutor, TraceFieldInterface {
    public static final String DCL_FLUTTER_ONBOARD_SDUI_FRAGMENT = "DclFlutterOnboardSDUIFragment";
    public static final String EXTRA_LEVEL_2_FLAG = "level2Flag";
    public static final String EXTRA_NO_ANIMATION_FLAG = "noAnimationFlag";
    public static final String MBLE_DEEPLINK = "dcl://more/magicBLE";
    public Trace _nr_trace;

    @Inject
    public BannerHelper bannerHelper;
    public Navigator navigator;
    public static final int $stable = 8;
    private final DclBaseActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.go.disney.disneycruise.app.navigation.DclBaseActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.p001activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            BackPressHandler fragmentBackKeyPressHandled = BackPressedUtils.INSTANCE.getFragmentBackKeyPressHandled(this.this$0);
            if (fragmentBackKeyPressHandled != null) {
                fragmentBackKeyPressHandled.onBackPressed();
            }
            Fragment currentFragment = this.this$0.getCurrentFragment();
            if (currentFragment instanceof DclBaseHybridFragment) {
                DclBaseHybridFragment dclBaseHybridFragment = (DclBaseHybridFragment) currentFragment;
                if (Intrinsics.areEqual(dclBaseHybridFragment.getFlutterFragmentId(), DclBaseActivity.DCL_FLUTTER_ONBOARD_SDUI_FRAGMENT)) {
                    dclBaseHybridFragment.onBackPressed();
                    return;
                } else if (dclBaseHybridFragment.shouldHandleBackPress()) {
                    dclBaseHybridFragment.onBackPressed();
                    return;
                } else {
                    this.this$0.finish();
                    return;
                }
            }
            setEnabled(false);
            this.this$0.getDispatcher().onBackPressed();
            setEnabled(true);
        }
    };
    private final DclBaseActivity$broadcastReciever$1 broadcastReciever = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.app.navigation.DclBaseActivity$broadcastReciever$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action;
            if (intent == null || (action = intent.getAction()) == null || action.hashCode() != 1308787925 || !action.equals("actionLaunchCountUpdated")) {
                return;
            }
            this.this$0.showMbleScreen();
        }
    };

    public boolean onDeepLinkShouldRefresh() {
        return false;
    }

    public void onRefresh(DeepLinkData data) {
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

    public BannerHelper getBannerHelper() {
        BannerHelper bannerHelper = this.bannerHelper;
        if (bannerHelper != null) {
            return bannerHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
        return null;
    }

    public void setBannerHelper(BannerHelper bannerHelper) {
        Intrinsics.checkNotNullParameter(bannerHelper, "<set-?>");
        this.bannerHelper = bannerHelper;
    }

    public final Navigator getNavigator() {
        Navigator navigator = this.navigator;
        if (navigator != null) {
            return navigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ChildPermissionToggleViewModel.KEY_APP_NAME);
        return null;
    }

    public final void setNavigator(Navigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "<set-?>");
        this.navigator = navigator;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("DclBaseActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "DclBaseActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DclBaseActivity#onCreate", null);
        }
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) application).getDclCommonsComponent();
        setNavigator(new Navigator(this, savedInstanceState, R$id.fragment_container, dclCommonsComponent.provideNavigationListener()));
        dclCommonsComponent.inject(this);
        dclCommonsComponent.plus(new DclCommonsActivityModule(this)).inject(this);
        getDispatcher().addCallback(this, this.backPressedCallback);
        handleSaveFromLaunch();
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        getBannerHelper().hideNetworkErrorBanner();
        super.onPause();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.broadcastReciever);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        setupBroadcastReceiver();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R$id.fragment_container);
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Use onBackPressedDispatcher instead")
    public void onBackPressed() {
        super.onBackPressed();
    }

    public void addFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        addFragment(fragment, R$id.fragment_container);
    }

    public void addFragment(Fragment fragment, int containerId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(containerId, fragment);
        fragmentTransactionBeginTransaction.commit();
    }

    public void replaceFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        replaceFragment(fragment, R$id.fragment_container, true);
    }

    public void replaceFragment(Fragment fragment, boolean addToBackStack) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        replaceFragment(fragment, R$id.fragment_container, addToBackStack);
    }

    public void replaceFragment(Fragment fragment, int containerId, boolean addToBackStack) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        replaceFragment(fragment, containerId, addToBackStack, true);
    }

    private final void replaceFragment(Fragment fragment, int containerId, boolean addToBackStack, boolean withAnimation) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (withAnimation) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right);
        }
        fragmentTransactionBeginTransaction.replace(containerId, fragment);
        if (addToBackStack) {
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public void replaceFragmentWithNoAnimation(Fragment fragment, int containerId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        replaceFragment(fragment, containerId, false, false);
    }

    public void startSecondLevelActivity(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        startSecondLevelActivityForResult(intent, -1);
    }

    public void startSecondLevelActivityForResult(Intent intent, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(EXTRA_LEVEL_2_FLAG, true);
        startActivityForResult(intent, requestCode);
        overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
    }

    public void showNetworkErrorBanner() {
        BannerHelper.showNetworkErrorBanner$default(getBannerHelper(), this, null, null, null, null, null, 60, null);
    }

    public void hideNetworkErrorBanner() {
        getBannerHelper().hideNetworkErrorBanner();
    }

    public final void showServiceErrorBanner(CharSequence message, CharSequence title) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        BannerHelper bannerHelper = getBannerHelper();
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner(this, message, title, bool, bool, null, Boolean.TRUE, null, null, null);
    }

    public void hideServiceErrorBanner() {
        getBannerHelper().hideServiceErrorBanner();
    }

    public void navigate(String id, NavigationEntry<?> entry) {
        getBannerHelper().hideCurrentErrorBanner();
        getNavigator().navigateTo(entry);
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.resolveActivity(getPackageManager()) != null) {
            super.startActivityForResult(intent, requestCode);
            if (intent.getBooleanExtra("is_deep_link_flag", false) && Intrinsics.areEqual("qrcode", intent.getStringExtra("source"))) {
                if (intent.getBooleanExtra("foundation", false)) {
                    if (intent.getBooleanExtra(EXTRA_LEVEL_2_FLAG, false)) {
                        overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
                        return;
                    } else {
                        int i = R$anim.do_nothing;
                        overridePendingTransition(i, i);
                        return;
                    }
                }
                if (intent.getBooleanExtra(EXTRA_NO_ANIMATION_FLAG, false)) {
                    return;
                }
                if (intent.getBooleanExtra(EXTRA_LEVEL_2_FLAG, false)) {
                    overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
                } else {
                    overridePendingTransition(R$anim.slide_in_from_left, R$anim.slide_out_to_right);
                }
            }
        }
    }

    public void setStatusBarColor(int color) {
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(ContextCompat.getColor(this, color));
    }

    public int getStatusBarColor() {
        getWindow().addFlags(Integer.MIN_VALUE);
        return getWindow().getStatusBarColor();
    }

    public void setStatusBarColorByColorInt(int colorInt) {
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(colorInt);
    }

    public int getSystemUiVisibility() {
        return getWindow().getDecorView().getSystemUiVisibility();
    }

    public void setLightStatusBarMode() {
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    public void setDarkStatusBarMode() {
        getWindow().getDecorView().setSystemUiVisibility(0);
    }

    private final void handleSaveFromLaunch() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        DclSettings dclSettingsProvideDclSettings = ((DclCommonsComponentProvider) application).getDclCommonsComponent().provideDclSettings();
        Boolean bool = Boolean.FALSE;
        if (dclSettingsProvideDclSettings.getBoolean("fromLaunch", bool).booleanValue()) {
            showMbleScreen();
            dclSettingsProvideDclSettings.putBoolean("fromLaunch", bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMbleScreen() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(MBLE_DEEPLINK));
        startActivity(intent);
    }

    private final void setupBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("actionLaunchCountUpdated");
        LocalBroadcastManager.getInstance(this).registerReceiver(this.broadcastReciever, intentFilter);
    }
}
