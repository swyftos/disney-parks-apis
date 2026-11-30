package com.disney.hkdlprofile.login.views;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.y0;
import androidx.lifecycle.f0;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.k1;
import androidx.navigation.n0;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.apiHelper.HybridLoginResultListener;
import com.disney.hkdlprofile.common.HKDLBaseActivity;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.databinding.ActivitySignInBinding;
import com.disney.hkdlprofile.lightbox.LightBoxCallbacks;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0014\u0010\u0004J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/hkdlprofile/login/views/SignInActivity;", "Lcom/disney/hkdlprofile/common/HKDLBaseActivity;", "Lcom/disney/hkdlprofile/apiHelper/HybridLoginResultListener;", "<init>", "()V", "", "observeMaintenance", "triggerLoginDataEvent", "Lcom/disney/hkdlcore/views/components/HKDLToolbar;", "getToolbar", "()Lcom/disney/hkdlcore/views/components/HKDLToolbar;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "needCleanUpOldToken", "onLoginSucceeded", "(Z)V", "onLoginFailed", "onBackPressed", "navigateToCreateAccountHybrid", "isSuccess", "onHybridLoginResult", "(Ljava/lang/Boolean;)V", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "lightBoxSessionManager", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "getLightBoxSessionManager", "()Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "setLightBoxSessionManager", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;)V", "Lg/b;", "Landroid/content/Intent;", "launcher", "Lg/b;", "Lcom/disney/hkdlprofile/databinding/ActivitySignInBinding;", "binding", "Lcom/disney/hkdlprofile/databinding/ActivitySignInBinding;", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SignInActivity extends HKDLBaseActivity implements HybridLoginResultListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KEY_COMMERCE = "KEY_COMMERCE";
    public static final String KEY_LOGIN_CHANNEL = "KEY_LOGIN_CHANNEL";
    public static final String KEY_MAINTENANCE_DOMAIN = "KEY_MAINTENANCE_DOMAIN";
    public static final String KEY_NEED_CLEAN_UP_OLD_TOKEN = "KEY_NEED_CLEAN_UP_OLD_TOKEN";
    public static final String KEY_SIGN_OUT_IF_NEEDED = "KEY_SIGN_OUT_IF_NEEDED";
    private static LightBoxNavigationEntry lightBoxNavigationEntry;
    private ActivitySignInBinding binding;
    private final g.b<Intent> launcher = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlprofile.login.views.m
        public final void a(Object obj) {
            SignInActivity.launcher$lambda$0(this.a, (ActivityResult) obj);
        }
    });

    @Inject
    public LightBoxSessionManager lightBoxSessionManager;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlprofile/login/views/SignInActivity$Companion;", "", "<init>", "()V", "lightBoxNavigationEntry", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "KEY_LOGIN_CHANNEL", "", SignInActivity.KEY_MAINTENANCE_DOMAIN, SignInActivity.KEY_COMMERCE, SignInActivity.KEY_SIGN_OUT_IF_NEEDED, SignInActivity.KEY_NEED_CLEAN_UP_OLD_TOKEN, "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "navigationEntry", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final IntentNavigationEntry createNavigationEntry(Context context, LightBoxNavigationEntry navigationEntry) {
            SignInActivity.lightBoxNavigationEntry = navigationEntry;
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(new Intent(context, (Class<?>) SignInActivity.class)).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MaintenanceDomain.values().length];
            try {
                iArr[MaintenanceDomain.COMMERCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MaintenanceDomain.FULFILLMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final IntentNavigationEntry createNavigationEntry(Context context, LightBoxNavigationEntry lightBoxNavigationEntry2) {
        return INSTANCE.createNavigationEntry(context, lightBoxNavigationEntry2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void launcher$lambda$0(SignInActivity signInActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, UXProxyConstants.Telemetry.RESULT_KEY);
        signInActivity.finish();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:12:0x002b, B:22:0x0076, B:21:0x0061, B:17:0x0054, B:18:0x0059), top: B:30:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0059 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:12:0x002b, B:22:0x0076, B:21:0x0061, B:17:0x0054, B:18:0x0059), top: B:30:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:12:0x002b, B:22:0x0076, B:21:0x0061, B:17:0x0054, B:18:0x0059), top: B:30:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:30:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final void observeMaintenance() {
        MaintenanceDomain maintenanceDomain;
        MaintenanceDomain serializableExtra;
        Object obj;
        Throwable th;
        MaintenanceUseCase maintenanceUseCase;
        int i;
        StateFlow stateFlow;
        StateFlow stateFlowIsCommerceMaintenance = null;
        if (Build.VERSION.SDK_INT < 33) {
            MaintenanceDomain serializableExtra2 = getIntent().getSerializableExtra(KEY_MAINTENANCE_DOMAIN);
            if (serializableExtra2 instanceof MaintenanceDomain) {
                serializableExtra = serializableExtra2;
            } else {
                maintenanceDomain = null;
            }
            if (maintenanceDomain == null) {
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                HKDLCoreComponentProvider applicationContext = getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
                maintenanceUseCase = applicationContext.getHKDLCoreComponent().manager().getMaintenanceUseCase();
                i = WhenMappings.$EnumSwitchMapping$0[maintenanceDomain.ordinal()];
                if (i != 1) {
                    stateFlowIsCommerceMaintenance = maintenanceUseCase.isCommerceMaintenance();
                } else if (i == 2) {
                    stateFlowIsCommerceMaintenance = maintenanceUseCase.isFulfillmentMaintenance();
                }
                stateFlow = stateFlowIsCommerceMaintenance;
                if (stateFlow == null) {
                    kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new SignInActivity$observeMaintenance$1$1(this, stateFlow, this, maintenanceDomain, null), 3, (Object) null);
                }
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                th.getLocalizedMessage();
            }
        }
        serializableExtra = getIntent().getSerializableExtra(KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.class);
        maintenanceDomain = serializableExtra;
        if (maintenanceDomain == null) {
            return;
        }
        Result.Companion companion3 = Result.Companion;
        HKDLCoreComponentProvider applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        maintenanceUseCase = applicationContext2.getHKDLCoreComponent().manager().getMaintenanceUseCase();
        i = WhenMappings.$EnumSwitchMapping$0[maintenanceDomain.ordinal()];
        if (i != 1) {
            stateFlowIsCommerceMaintenance = maintenanceUseCase.isCommerceMaintenance();
        } else if (i == 2) {
            stateFlowIsCommerceMaintenance = maintenanceUseCase.isFulfillmentMaintenance();
        }
        stateFlow = stateFlowIsCommerceMaintenance;
        if (stateFlow == null) {
            kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new SignInActivity$observeMaintenance$1$1(this, stateFlow, this, maintenanceDomain, null), 3, (Object) null);
        }
        obj = Result.constructor-impl(Unit.INSTANCE);
        th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            th.getLocalizedMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0$0(final SignInActivity signInActivity, n0 n0Var, k1 k1Var, Bundle bundle) {
        Intrinsics.checkNotNullParameter(n0Var, "<unused var>");
        Intrinsics.checkNotNullParameter(k1Var, "destination");
        final boolean z = k1Var.o() == R.id.loginFragment;
        ActivitySignInBinding activitySignInBinding = signInActivity.binding;
        if (activitySignInBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySignInBinding = null;
        }
        activitySignInBinding.toolbarSignIn.setLeftImageButton(new Function1() { // from class: com.disney.hkdlprofile.login.views.n
            public final Object invoke(Object obj) {
                return SignInActivity.onCreate$lambda$0$0$0(this.a, z, (ImageButton) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$0$0$0(SignInActivity signInActivity, boolean z, ImageButton imageButton) {
        Intrinsics.checkNotNullParameter(imageButton, "$this$setLeftImageButton");
        imageButton.setImageDrawable(androidx.core.content.a.getDrawable(signInActivity, z ? R.drawable.ic_cross : R.drawable.ic_back));
        return Unit.INSTANCE;
    }

    private final void triggerLoginDataEvent() {
        LightBoxCallbacks callbacks;
        getLightBoxSessionManager().triggerLoginDataEvent("SUCCESS_STATUS", new Throwable());
        LightBoxNavigationEntry lightBoxNavigationEntry2 = lightBoxNavigationEntry;
        if (lightBoxNavigationEntry2 == null || lightBoxNavigationEntry2 == null || (callbacks = lightBoxNavigationEntry2.getCallbacks()) == null) {
            return;
        }
        callbacks.onSuccess();
    }

    public final LightBoxSessionManager getLightBoxSessionManager() {
        LightBoxSessionManager lightBoxSessionManager = this.lightBoxSessionManager;
        if (lightBoxSessionManager != null) {
            return lightBoxSessionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lightBoxSessionManager");
        return null;
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseActivity
    public HKDLToolbar getToolbar() {
        ActivitySignInBinding activitySignInBinding = this.binding;
        if (activitySignInBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySignInBinding = null;
        }
        HKDLToolbar hKDLToolbar = activitySignInBinding.toolbarSignIn;
        Intrinsics.checkNotNullExpressionValue(hKDLToolbar, "toolbarSignIn");
        return hKDLToolbar;
    }

    public final void navigateToCreateAccountHybrid() {
        com.disney.wdpro.aligator.c cVar = this.navigator;
        cVar.o(HKDLProfileWebServices.INSTANCE.createNavigationEntry(cVar.h(), "REGISTRATION", lightBoxNavigationEntry, this));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() throws NoWhenBranchMatchedException {
        int i;
        Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(this);
        if (Intrinsics.areEqual(boolIsLoggedIn, Boolean.TRUE)) {
            i = -1;
        } else {
            if (!Intrinsics.areEqual(boolIsLoggedIn, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            i = 0;
        }
        setResult(i);
        super/*androidx.activity.s*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.d
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySignInBinding activitySignInBindingInflate = ActivitySignInBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySignInBindingInflate, "inflate(...)");
        this.binding = activitySignInBindingInflate;
        if (activitySignInBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySignInBindingInflate = null;
        }
        setContentView(activitySignInBindingInflate.getRoot());
        EdgeToEdge.d(this, (y0) null, (y0) null, 3, (Object) null);
        bp.k.e(this, false, 1, null);
        NavHostFragment navHostFragmentN0 = getSupportFragmentManager().n0(R.id.nav_host_fragment);
        NavHostFragment navHostFragment = navHostFragmentN0 instanceof NavHostFragment ? navHostFragmentN0 : null;
        if (navHostFragment != null) {
            androidx.navigation.fragment.c.a(navHostFragment).c0(R.navigation.nav_sign_in);
            androidx.navigation.fragment.c.a(navHostFragment).i(new n0.c() { // from class: com.disney.hkdlprofile.login.views.l
                public final void onDestinationChanged(n0 n0Var, k1 k1Var, Bundle bundle) {
                    SignInActivity.onCreate$lambda$0$0(this.a, n0Var, k1Var, bundle);
                }
            });
        }
        observeMaintenance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlprofile.apiHelper.HybridLoginResultListener
    public void onHybridLoginResult(Boolean isSuccess) {
        if (Intrinsics.areEqual(isSuccess, Boolean.TRUE)) {
            setResult(-1);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onLoginFailed(boolean needCleanUpOldToken) {
        Intent intent = new Intent();
        intent.putExtra(KEY_NEED_CLEAN_UP_OLD_TOKEN, needCleanUpOldToken);
        setResult(0, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onLoginSucceeded(boolean needCleanUpOldToken) {
        triggerLoginDataEvent();
        Intent intent = new Intent();
        intent.putExtra(HKDLProfileConstants.PreferenceKey.PREFERENCE_KEY_PROFILE_A2S_ACCESS_TOKEN, HKDLProfileUtils.getProfileAccessToken(this));
        intent.putExtra(KEY_NEED_CLEAN_UP_OLD_TOKEN, needCleanUpOldToken);
        setResult(-1, intent);
        finish();
    }

    public final void setLightBoxSessionManager(LightBoxSessionManager lightBoxSessionManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "<set-?>");
        this.lightBoxSessionManager = lightBoxSessionManager;
    }
}
