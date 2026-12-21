package co.ujet.android.activity;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import co.ujet.android.R;
import co.ujet.android.UjetPreferredChannel;
import co.ujet.android.api.lib.Authenticator;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.call.inappivr.incall.UjetInAppIvrActivity;
import co.ujet.android.app.call.incall.UjetCallActivity;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment;
import co.ujet.android.app.call.scheduled.call.UjetScheduledCallActivity;
import co.ujet.android.app.channel.ChannelFragment;
import co.ujet.android.app.chat.UjetChatActivity;
import co.ujet.android.app.confirmation.ConfirmationDialogFragment;
import co.ujet.android.app.csat.UjetCsatActivity;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.app.loadingstate.LoadingStateFragment;
import co.ujet.android.app.survey.UjetSurveyActivity;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.inappivrcall.usecase.InvalidateInAppIvrCallArgs;
import co.ujet.android.clean.domain.inappivrcall.usecase.SaveInAppIvrCallArgs;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.email.EmailFragment;
import co.ujet.android.clean.presentation.email.EmailPresenter;
import co.ujet.android.clean.presentation.entry.EntryFragment;
import co.ujet.android.clean.presentation.menu.MenuFragment;
import co.ujet.android.clean.presentation.psa.PsaFragment;
import co.ujet.android.clean.presentation.webpage.WebPageFragment;
import co.ujet.android.common.util.NotificationPermissionUtil;
import co.ujet.android.common.util.PermissionUtil;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.common.util.SessionManagerUtil;
import co.ujet.android.common.util.VoipAvailability;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallCreateType;
import co.ujet.android.extensions.UjetBaseActivityExtensionsKt$registerOnBackPressedCallback$onBackPressedCallback$1;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.service.UjetInAppIvrCallService;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/activity/UjetActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "Lco/ujet/android/activity/UjetActivityContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nUjetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UjetActivity.kt\nco/ujet/android/activity/UjetActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,612:1\n1#2:613\n*E\n"})
public final class UjetActivity extends UjetBaseActivity implements UjetActivityContract.View {
    public static final /* synthetic */ int p = 0;
    public UjetActivityPresenter g;
    public Authenticator h;
    public String i;
    public Integer j;
    public Boolean k;
    public Boolean l;
    public Boolean m;
    public VoipAvailability n;
    public boolean o;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0007¨\u0006\r"}, d2 = {"Lco/ujet/android/activity/UjetActivity$Companion;", "", "", "CALL_PERMISSIONS_REQUEST_CODE", "I", "", "EXTRA_IVR_MODE", "Ljava/lang/String;", "EXTRA_NEW_COMM_STATE", "EXTRA_PSTN_CALL_ID", "READ_PHONE_STATE_PERMISSION_REQUEST_CODE", "REQUEST_CODE_CONFIRMATION_DIALOG_RESPONSE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static void a(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (bundle != null) {
                a(context, bundle.getBoolean("ivr_mode", false));
            } else {
                a(context, false);
            }
        }

        public static void a(Context context, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) UjetActivity.class);
            intent.putExtra("ivr_mode", z);
            intent.addFlags(268435456);
            intent.addFlags(131072);
            context.startActivity(intent);
        }

        public static void a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) UjetActivity.class);
            intent.putExtra("new_comm_state", true);
            intent.addFlags(268435456);
            intent.addFlags(131072);
            context.startActivity(intent);
        }
    }

    public static final void a(ActivityResult activityResult) {
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void B() {
        FragmentHelper.a(this, new EntryFragment(), "EntryFragment");
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void B1() {
        CallCreateType callCreateType = CallCreateType.InAppIvrCall;
        Intrinsics.checkNotNullParameter(callCreateType, "callCreateType");
        int i = PhoneNumberInputFragment.q;
        Intrinsics.checkNotNullParameter(callCreateType, "callCreateType");
        Bundle bundle = new Bundle();
        bundle.putString("call_create_type", "InAppIvrCall");
        bundle.putString("phone_deflection_type", null);
        bundle.putSerializable("scheduled_date", null);
        PhoneNumberInputFragment phoneNumberInputFragment = new PhoneNumberInputFragment();
        phoneNumberInputFragment.setArguments(bundle);
        FragmentHelper.a(this, phoneNumberInputFragment, "PhoneNumberInputFragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final boolean F1() {
        return ServiceUtil.a(this, UjetChatService.class) && !UjetChatService.J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void H0() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
        boolean z = UjetChatService.J;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent((Context) this, (Class<?>) UjetChatService.class);
        intent.putExtra("is_dap_with_preferred_channel_enabled", true);
        ContextCompat.startForegroundService(this, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void H1() {
        if (!Configuration.Companion.a().s && ContextCompat.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.READ_PHONE_STATE"}, 1);
            return;
        }
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent((Context) this, (Class<?>) UjetInAppIvrActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(131072);
        startActivity(intent);
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void L(boolean z) {
        MenuFragment menuFragment = new MenuFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("menu_id", 0);
        bundle.putBoolean("faq_status", z);
        bundle.putBoolean("fetch_audible_messages", true);
        menuFragment.setArguments(bundle);
        FragmentHelper.a(this, menuFragment, MenuFragment.Companion.a(0));
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void N0() {
        ChannelFragment channelFragment = new ChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("fetch_menu_details", true);
        channelFragment.setArguments(bundle);
        FragmentHelper.a(this, channelFragment, "ChannelFragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void O0() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
        UjetCsatActivity.Companion.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void W() {
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO", "android.permission.BLUETOOTH_CONNECT"}, 10010);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final boolean W1() {
        return PermissionUtil.a((Context) this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void X1() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
        UjetChatActivity.Companion.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void Y0() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
        int i = UjetCallService.K;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent((Context) this, (Class<?>) UjetCallService.class);
        intent.putExtra("is_dap_with_preferred_channel_enabled", true);
        ContextCompat.startForegroundService(this, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void Z1() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
        Intrinsics.checkNotNullParameter(this, "activity");
        Intent intent = new Intent((Context) this, (Class<?>) UjetScheduledCallActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(131072);
        if (getIntent().getExtras() != null) {
            intent.putExtra("ujet_activity_extras", getIntent().getExtras());
        }
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void a0() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent((Context) this, (Class<?>) UjetCallActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(131072);
        startActivity(intent);
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final boolean a2() {
        return getSupportFragmentManager().getBackStackEntryCount() == 0;
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void b(ChannelType channelType) {
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        int i = LoadingStateFragment.i;
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        LoadingStateFragment loadingStateFragment = new LoadingStateFragment();
        Bundle bundle = new Bundle();
        bundle.putString("channel_type", channelType.name());
        bundle.putBoolean("fetch_menu_details", true);
        loadingStateFragment.setArguments(bundle);
        FragmentHelper.a(this, loadingStateFragment, "LoadingStateFragment");
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void c2() {
        FragmentHelper.a(this, new PsaFragment(), "PSA Fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void d(int i) {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
        int i2 = UjetCallService.K;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent((Context) this, (Class<?>) UjetCallService.class);
        intent.putExtra("call_id", i);
        ContextCompat.startForegroundService(this, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void e2() {
        stopService(new Intent((Context) this, (Class<?>) UjetInAppIvrCallService.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.BaseView
    public final boolean isActive() {
        return (isFinishing() || isDestroyed()) ? false : true;
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final boolean isEmpty() {
        return FragmentHelper.a(this);
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void k1() {
        Authenticator authenticator = this.h;
        if (authenticator != null) {
            synchronized (authenticator) {
                TextUtils.isEmpty(null);
                authenticator.q = null;
                authenticator.p = 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k2() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        if (supportFragmentManager.getBackStackEntryCount() <= 1) {
            super/*android.app.Activity*/.finish();
            overridePendingTransition(0, 0);
            return;
        }
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        accessibilityUtil.setBackButtonClicked(true);
        if (supportFragmentManager.findFragmentByTag("LanguageFragment") != null) {
            accessibilityUtil.setIgnoreNextButtonFocus(true);
        }
        supportFragmentManager.popBackStack();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x015f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        Integer num;
        Authenticator authenticator;
        super.onCreate(bundle);
        setContentView(R.layout.ujet_activity_main);
        Toolbar toolbarFindViewById = findViewById(R.id.toolbar);
        toolbarFindViewById.setBackgroundColor(i2().getColorPrimary());
        setSupportActionBar(toolbarFindViewById);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            String string = getString(R.string.ujet_greeting_navigation_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_greeting_navigation_title)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            supportActionBar.setTitle(upperCase);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.setDisplayHomeAsUpEnabled(true);
        }
        getWindow().setStatusBarColor(i2().getColorPrimary());
        this.h = Injection.c(this);
        if (a(getIntent()) && (num = this.j) != null) {
            int iIntValue = num.intValue();
            Authenticator authenticator2 = this.h;
            if (authenticator2 != null) {
                authenticator2.d();
            }
            String str = this.i;
            if (str != null && (authenticator = this.h) != null) {
                synchronized (authenticator) {
                    if (TextUtils.isEmpty(str)) {
                        str = null;
                    }
                    authenticator.q = str;
                    authenticator.p = iIntValue;
                }
            }
            Authenticator authenticator3 = this.h;
            if (authenticator3 != null) {
                authenticator3.a();
            }
        }
        UjetContext ujetContextM = Injection.m(this);
        Intrinsics.checkNotNullParameter(this, "context");
        LocalRepository localRepository = LocalRepository.getInstance(this, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(this, "context");
        SaveInAppIvrCallArgs saveInAppIvrCallArgs = new SaveInAppIvrCallArgs(Injection.h(this));
        Intrinsics.checkNotNullParameter(this, "context");
        InvalidateInAppIvrCallArgs invalidateInAppIvrCallArgs = new InvalidateInAppIvrCallArgs(Injection.h(this));
        Intrinsics.checkNotNullParameter(this, "context");
        this.g = new UjetActivityPresenter(this, ujetContextM, localRepository, useCaseHandlerD, saveInAppIvrCallArgs, invalidateInAppIvrCallArgs, new GetMenus(Injection.k(this), Injection.i(this)), this.j, this.k, this.l, this.m);
        WebViewUtil.a = false;
        SessionManagerUtil.a = null;
        VoipAvailability voipAvailability = new VoipAvailability(this, Injection.a(this), Injection.a().a);
        this.n = voipAvailability;
        voipAvailability.b();
        AccessibilityUtil.INSTANCE.setBackButtonClicked(false);
        if (PermissionUtil.b((Context) this)) {
            this.o = true;
        } else {
            Intrinsics.checkNotNullParameter(this, "context");
            SharedPreferences sharedPreferences = getSharedPreferences("co.ujet.android.preferences.app.internal_data", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            String string2 = sharedPreferences.getString("notification_permission_status", "notification_permission_not_asked");
            if (string2 == null || string2.length() == 0) {
                string2 = "notification_permission_not_asked";
            }
            if (Intrinsics.areEqual(string2, "notification_permission_denied")) {
                this.o = true;
            } else {
                this.o = false;
                Intrinsics.checkNotNullParameter(this, "activity");
                ActivityCompat.requestPermissions(this, (String[]) CollectionsKt.listOf("android.permission.POST_NOTIFICATIONS").toArray(new String[0]), 5);
            }
        }
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: co.ujet.android.activity.UjetActivity$$ExternalSyntheticLambda0
            public final void onActivityResult(Object obj) {
                UjetActivity.a((ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…ult: ActivityResult? -> }");
        a(activityResultLauncherRegisterForActivityResult);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.ujet.android.activity.UjetActivity.onCreate.2
            public final Object invoke() {
                UjetActivity ujetActivity = UjetActivity.this;
                int i = UjetActivity.p;
                ujetActivity.k2();
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(function0, "callback");
        getOnBackPressedDispatcher().addCallback(new UjetBaseActivityExtensionsKt$registerOnBackPressedCallback$onBackPressedCallback$1(function0));
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onDestroy() {
        VoipAvailability voipAvailability = this.n;
        if (voipAvailability != null) {
            voipAvailability.a = null;
            voipAvailability.b = null;
            voipAvailability.c = null;
            WebView webView = voipAvailability.d;
            if ((webView != null ? webView.getParent() : null) instanceof ViewGroup) {
                WebView webView2 = voipAvailability.d;
                ViewParent parent = webView2 != null ? webView2.getParent() : null;
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(voipAvailability.d);
            }
            voipAvailability.d = null;
            voipAvailability.l = null;
        }
        this.n = null;
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        EmailPresenter emailPresenter;
        Intrinsics.checkNotNullParameter(keyEvent, TextModalViewModel.CODE_POINT_EVENT);
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        accessibilityUtil.setBackButtonClicked(true);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        if (supportFragmentManager.findFragmentByTag("LanguageFragment") != null) {
            accessibilityUtil.setIgnoreNextButtonFocus(true);
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("EmailFragment");
        Fragment fragmentFindFragmentByTag2 = supportFragmentManager.findFragmentByTag("PSA Fragment");
        if (supportFragmentManager.findFragmentByTag("LoadingStateFragment") != null) {
            super/*android.app.Activity*/.finish();
            overridePendingTransition(0, 0);
        } else if (fragmentFindFragmentByTag != null) {
            EmailFragment emailFragment = (EmailFragment) fragmentFindFragmentByTag;
            if (i == 4 && (emailPresenter = emailFragment.e) != null) {
                emailPresenter.e();
            }
        } else if (fragmentFindFragmentByTag2 != null) {
            PsaFragment psaFragment = (PsaFragment) fragmentFindFragmentByTag2;
            if (i == 4) {
                psaFragment.O(false);
            }
        } else {
            k2();
        }
        return true;
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onNewIntent(Intent intent) {
        UjetActivityPresenter ujetActivityPresenter;
        Authenticator authenticator;
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (a(intent)) {
            Integer num = this.j;
            if (num != null) {
                int iIntValue = num.intValue();
                Authenticator authenticator2 = this.h;
                if (authenticator2 != null) {
                    authenticator2.d();
                }
                String str = this.i;
                if (str != null && (authenticator = this.h) != null) {
                    synchronized (authenticator) {
                        if (TextUtils.isEmpty(str)) {
                            str = null;
                        }
                        authenticator.q = str;
                        authenticator.p = iIntValue;
                    }
                }
                Authenticator authenticator3 = this.h;
                if (authenticator3 != null) {
                    authenticator3.a();
                }
                UjetActivityPresenter ujetActivityPresenter2 = this.g;
                if (ujetActivityPresenter2 != null) {
                    ujetActivityPresenter2.h = Integer.valueOf(iIntValue);
                    ujetActivityPresenter2.c.a(ujetActivityPresenter2.d, new SaveInAppIvrCallArgs.RequestValues(new InAppIvrCallArgs(iIntValue, false)));
                    if (ujetActivityPresenter2.g.isActive() && !ujetActivityPresenter2.g.t1()) {
                        ujetActivityPresenter2.g.H1();
                    }
                }
                Boolean bool = this.k;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    UjetActivityPresenter ujetActivityPresenter3 = this.g;
                    if (ujetActivityPresenter3 != null) {
                        ujetActivityPresenter3.h = Integer.valueOf(iIntValue);
                        ujetActivityPresenter3.c.a(ujetActivityPresenter3.d, new SaveInAppIvrCallArgs.RequestValues(new InAppIvrCallArgs(iIntValue, zBooleanValue)));
                        if (ujetActivityPresenter3.g.isActive() && !ujetActivityPresenter3.g.t1()) {
                            ujetActivityPresenter3.g.H1();
                        }
                    }
                }
            }
            Boolean bool2 = this.l;
            if (bool2 == null || (ujetActivityPresenter = this.g) == null) {
                return;
            }
            ujetActivityPresenter.i = bool2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onPause() {
        super.onPause();
        overridePendingTransition(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            if ((iArr.length == 0) || iArr[0] != 0) {
                return;
            }
            H1();
            return;
        }
        if (i != 5) {
            if (i != 10010) {
                return;
            }
            if (!PermissionUtil.a((Context) this)) {
                Toast.makeText((Context) this, R.string.ujet_error_ujet_audio_permission_denied_android, 1).show();
                super/*android.app.Activity*/.finish();
                overridePendingTransition(0, 0);
                return;
            } else {
                UjetActivityPresenter ujetActivityPresenter = this.g;
                if (ujetActivityPresenter == null || ujetActivityPresenter.a.f != UjetPreferredChannel.UjetPreferredChannelCall) {
                    return;
                }
                ujetActivityPresenter.g.Y0();
                return;
            }
        }
        if (iArr.length == 0) {
            return;
        }
        int i2 = iArr[0];
        if (i2 != -1) {
            if (i2 == 0) {
                this.o = true;
                return;
            }
            return;
        }
        int i3 = ConfirmationDialogFragment.x;
        String string = getString(R.string.ujet_permission_push_title);
        String string2 = getString(R.string.ujet_permission_push_message);
        String string3 = getString(R.string.ujet_support_permission_settings);
        Intrinsics.checkNotNullExpressionValue(string3, "activity.getString(R.str…port_permission_settings)");
        String string4 = getString(R.string.ujet_support_permission_proceed);
        Intrinsics.checkNotNullExpressionValue(string4, "activity.getString(R.str…pport_permission_proceed)");
        ConfirmationDialogFragment.Companion.a("UjetActivity", 1008, string, string2, string3, string4).show(getSupportFragmentManager(), "Confirmation Dialog Fragment");
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onResume() {
        UjetActivityPresenter ujetActivityPresenter;
        super.onResume();
        if (!this.o || (ujetActivityPresenter = this.g) == null) {
            return;
        }
        ujetActivityPresenter.b();
    }

    public final boolean onSupportNavigateUp() {
        k2();
        return true;
    }

    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void q() {
        FragmentHelper.a(this, new WebPageFragment(), WebPageFragment.Companion.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final boolean t(String str) {
        ActionBar supportActionBar;
        boolean zT = super.t(str);
        if (zT && (supportActionBar = getSupportActionBar()) != null) {
            String string = getString(R.string.ujet_greeting_navigation_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_greeting_navigation_title)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            supportActionBar.setTitle(upperCase);
        }
        return zT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final boolean t1() {
        return ServiceUtil.a(this, UjetInAppIvrCallService.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final boolean w0() {
        return ServiceUtil.a(this, UjetCallService.class);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054 A[Catch: NumberFormatException -> 0x0059, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0059, blocks: (B:19:0x004c, B:21:0x0054), top: B:36:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    public final boolean a(Intent intent) {
        Bundle extras;
        int i;
        int i2;
        String queryParameter = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.m = null;
        if (intent == null) {
            return false;
        }
        if (intent.hasExtra("ivr_mode")) {
            this.l = Boolean.valueOf(intent.getBooleanExtra("ivr_mode", false));
        }
        if (intent.hasExtra("new_comm_state")) {
            this.m = Boolean.valueOf(intent.getBooleanExtra("new_comm_state", false));
        }
        if (intent.getData() == null) {
            extras = intent.getExtras();
            if (extras != null || (i = extras.getInt("pstn_call_id", 0)) <= 0) {
                return false;
            }
            this.j = Integer.valueOf(i);
            this.k = Boolean.FALSE;
        } else {
            this.k = Boolean.TRUE;
            Uri data = intent.getData();
            String queryParameter2 = data != null ? data.getQueryParameter("nonce") : null;
            if (data != null) {
                try {
                    queryParameter = data.getQueryParameter("call_id");
                    if (queryParameter != null) {
                        i2 = Integer.parseInt(queryParameter);
                    } else {
                        i2 = 0;
                    }
                } catch (NumberFormatException unused) {
                }
            } else if (queryParameter != null) {
                i2 = Integer.parseInt(queryParameter);
            } else {
                i2 = 0;
            }
            if (i2 <= 0 || queryParameter2 == null) {
                extras = intent.getExtras();
                if (extras != null) {
                    return false;
                }
                this.j = Integer.valueOf(i);
                this.k = Boolean.FALSE;
            } else {
                this.j = Integer.valueOf(i2);
                this.i = queryParameter2;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.activity.UjetActivityContract.View
    public final void b() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(0, 0);
        UjetSurveyActivity.Companion.a(this);
    }

    public final void a(final ActivityResultLauncher activityResultLauncher) {
        getSupportFragmentManager().setFragmentResultListener("UjetActivity", this, new FragmentResultListener() { // from class: co.ujet.android.activity.UjetActivity$$ExternalSyntheticLambda1
            public final void onFragmentResult(String str, Bundle bundle) {
                UjetActivity.a(this.f$0, activityResultLauncher, str, bundle);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(UjetActivity ujetActivity, ActivityResultLauncher activityResultLauncher, String str, Bundle bundle) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(ujetActivity, "this$0");
        Intrinsics.checkNotNullParameter(activityResultLauncher, "$activityResultLauncher");
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual("UjetActivity", str)) {
            int i = bundle.getInt("request_code");
            int i2 = bundle.getInt("result_code");
            if (i == 1008) {
                if (i2 == -1) {
                    if (bundle.getBoolean("extras_first_button_clicked", false)) {
                        ujetActivity.getClass();
                        Intent intent = new Intent();
                        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                        intent.putExtra("android.provider.extra.APP_PACKAGE", ujetActivity.getPackageName());
                        try {
                            activityResultLauncher.launch(intent);
                        } catch (ActivityNotFoundException unused) {
                            activityResultLauncher.launch(new Intent("android.settings.SETTINGS"));
                        }
                    } else if (bundle.getBoolean("extras_second_button_clicked", false) && (applicationContext = ujetActivity.getApplicationContext()) != null) {
                        NotificationPermissionUtil.a(applicationContext);
                    }
                }
                ujetActivity.o = true;
                UjetActivityPresenter ujetActivityPresenter = ujetActivity.g;
                if (ujetActivityPresenter != null) {
                    ujetActivityPresenter.c();
                }
            }
        }
    }
}
