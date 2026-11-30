package com.disney.wdpro.sag.base;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.i0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.common.header.HeaderManager;
import com.disney.wdpro.sag.di.ScanAndGoComponent;
import com.disney.wdpro.sag.di.ScanAndGoComponentProvider;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000b\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015Jc\u0010\u0018\u001a\u00020\u00072\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00132\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\u0003R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00107\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010U\u001a\u0004\u0018\u00010T8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0016\u0010^\u001a\u0004\u0018\u00010[8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Lkotlin/Function0;", "", "onLoginSuccessful", "onLoginError", "onLoginCancel", "signInAndNavigate", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "initVibrator", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "finishActivity", "", "isAccessibilityServiceEnabled", "()Z", "requireHighTrust", "onRequireLogin", "navigate", "(Lcom/disney/wdpro/aligator/NavigationEntry;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "text", "added", "addLoaderFragment", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "removeLoaderFragment", CBSpecialEventsConstants.MESSAGE, "announceForAccessibility", "(Ljava/lang/String;)V", "performHapticFeedback", "Lcom/disney/wdpro/sag/common/header/HeaderManager;", "headerManager", "Lcom/disney/wdpro/sag/common/header/HeaderManager;", "getHeaderManager", "()Lcom/disney/wdpro/sag/common/header/HeaderManager;", "setHeaderManager", "(Lcom/disney/wdpro/sag/common/header/HeaderManager;)V", "Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "scanAndGoComponent", "Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "getScanAndGoComponent", "()Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "setScanAndGoComponent", "(Lcom/disney/wdpro/sag/di/ScanAndGoComponent;)V", "Lcom/disney/wdpro/aligator/c;", "navigator$delegate", "Lkotlin/Lazy;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "identityManager", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "getIdentityManager", "()Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "setIdentityManager", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "getProfileEnvironment", "()Lcom/disney/wdpro/service/model/ProfileEnvironment;", "setProfileEnvironment", "(Lcom/disney/wdpro/service/model/ProfileEnvironment;)V", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "getSession", "()Lcom/disney/wdpro/sag/ScanAndGoSession;", "setSession", "(Lcom/disney/wdpro/sag/ScanAndGoSession;)V", "Landroid/os/Vibrator;", "vibrator", "Landroid/os/Vibrator;", "getVibrator", "()Landroid/os/Vibrator;", "setVibrator", "(Landroid/os/Vibrator;)V", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nScanAndGoBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoBaseFragment.kt\ncom/disney/wdpro/sag/base/ScanAndGoBaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public abstract class ScanAndGoBaseFragment extends Fragment implements TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    @Inject
    public AuthenticationManager authenticationManager;
    public HeaderManager headerManager;

    @Inject
    public IdentityManager identityManager;

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navigator = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.base.m
        public final Object invoke() {
            return ScanAndGoBaseFragment.navigator_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public ProfileEnvironment profileEnvironment;
    public ScanAndGoComponent scanAndGoComponent;

    @Inject
    public ScanAndGoSession session;

    @Nullable
    private Vibrator vibrator;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addLoaderFragment$default(ScanAndGoBaseFragment scanAndGoBaseFragment, String str, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addLoaderFragment");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        scanAndGoBaseFragment.addLoaderFragment(str, function0);
    }

    private final void initVibrator() {
        Vibrator defaultVibrator;
        Context context = getContext();
        if (context != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                Object systemService = context.getSystemService("vibrator_manager");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                defaultVibrator = l.a(systemService).getDefaultVibrator();
            } else {
                Object systemService2 = context.getSystemService("vibrator");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                defaultVibrator = (Vibrator) systemService2;
            }
            this.vibrator = defaultVibrator;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void navigate$default(ScanAndGoBaseFragment scanAndGoBaseFragment, NavigationEntry navigationEntry, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.sag.base.n
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function4 = function0;
        if ((i & 8) != 0) {
            function1 = new Function0() { // from class: com.disney.wdpro.sag.base.o
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function5 = function1;
        if ((i & 16) != 0) {
            function2 = new Function0() { // from class: com.disney.wdpro.sag.base.p
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function6 = function2;
        if ((i & 32) != 0) {
            function3 = new Function0() { // from class: com.disney.wdpro.sag.base.q
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        scanAndGoBaseFragment.navigate(navigationEntry, z2, function4, function5, function6, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.aligator.c navigator_delegate$lambda$0(ScanAndGoBaseFragment scanAndGoBaseFragment) {
        ScanAndGoBaseActivity activity = scanAndGoBaseFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.sag.base.ScanAndGoBaseActivity");
        return activity.getNavigator();
    }

    private final void signInAndNavigate(final NavigationEntry<?> navigationEntry, final Function0<Unit> onLoginSuccessful, final Function0<Unit> onLoginError, final Function0<Unit> onLoginCancel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("LightBoxCallbacks", new LightBoxCallbacks() { // from class: com.disney.wdpro.sag.base.ScanAndGoBaseFragment$signInAndNavigate$lightBoxCallbacks$1
            public boolean onCancel() {
                onLoginCancel.invoke();
                return true;
            }

            public boolean onError() {
                onLoginError.invoke();
                return true;
            }

            public boolean onSuccess() {
                onLoginSuccessful.invoke();
                this.getNavigator().o(navigationEntry);
                return true;
            }
        });
        getNavigator().o(new DeepLinkNavigationEntry.b("//" + i0.LOGIN.getLink()).m(ScanAndGoUtilsKt.getSiteOrEmpty(getProfileEnvironment())).o(bundle).k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void signInAndNavigate$default(ScanAndGoBaseFragment scanAndGoBaseFragment, NavigationEntry navigationEntry, Function0 function0, Function0 function1, Function0 function2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: signInAndNavigate");
        }
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.sag.base.r
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function1 = new Function0() { // from class: com.disney.wdpro.sag.base.s
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 8) != 0) {
            function2 = new Function0() { // from class: com.disney.wdpro.sag.base.t
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        scanAndGoBaseFragment.signInAndNavigate(navigationEntry, function0, function1, function2);
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public final void addLoaderFragment(@Nullable String text, @Nullable Function0<Unit> added) {
        FullScreenLoaderDialogFragment fullScreenLoader = getFullScreenLoader();
        if (fullScreenLoader != null) {
            fullScreenLoader.setText(text);
            if (getChildFragmentManager().p0(FullScreenLoaderDialogFragment.TAG) == null) {
                getChildFragmentManager().r().u(fullScreenLoader).k();
                fullScreenLoader.show(getChildFragmentManager(), FullScreenLoaderDialogFragment.TAG);
                if (added != null) {
                    added.invoke();
                }
            }
        }
    }

    public final void announceForAccessibility(@Nullable String message) {
        View view = getView();
        if (view != null) {
            view.announceForAccessibility(message);
        }
    }

    public final void finishActivity() {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    @Nullable
    public abstract FullScreenLoaderDialogFragment getFullScreenLoader();

    @NotNull
    public final HeaderManager getHeaderManager() {
        HeaderManager headerManager = this.headerManager;
        if (headerManager != null) {
            return headerManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerManager");
        return null;
    }

    @NotNull
    public final IdentityManager getIdentityManager() {
        IdentityManager identityManager = this.identityManager;
        if (identityManager != null) {
            return identityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityManager");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.aligator.c getNavigator() {
        return (com.disney.wdpro.aligator.c) this.navigator.getValue();
    }

    @NotNull
    public final ProfileEnvironment getProfileEnvironment() {
        ProfileEnvironment profileEnvironment = this.profileEnvironment;
        if (profileEnvironment != null) {
            return profileEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileEnvironment");
        return null;
    }

    @NotNull
    public final ScanAndGoComponent getScanAndGoComponent() {
        ScanAndGoComponent scanAndGoComponent = this.scanAndGoComponent;
        if (scanAndGoComponent != null) {
            return scanAndGoComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanAndGoComponent");
        return null;
    }

    @NotNull
    public final ScanAndGoSession getSession() {
        ScanAndGoSession scanAndGoSession = this.session;
        if (scanAndGoSession != null) {
            return scanAndGoSession;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    @Nullable
    protected final Vibrator getVibrator() {
        return this.vibrator;
    }

    public final boolean isAccessibilityServiceEnabled() {
        androidx.fragment.app.r activity = getActivity();
        AccessibilityManager accessibilityManager = (AccessibilityManager) (activity != null ? activity.getSystemService("accessibility") : null);
        if (accessibilityManager != null) {
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    public final void navigate(@NotNull NavigationEntry<?> navigationEntry, boolean requireHighTrust, @NotNull Function0<Unit> onLoginSuccessful, @NotNull Function0<Unit> onLoginError, @NotNull Function0<Unit> onRequireLogin, @NotNull Function0<Unit> onLoginCancel) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        Intrinsics.checkNotNullParameter(onLoginSuccessful, "onLoginSuccessful");
        Intrinsics.checkNotNullParameter(onLoginError, "onLoginError");
        Intrinsics.checkNotNullParameter(onRequireLogin, "onRequireLogin");
        Intrinsics.checkNotNullParameter(onLoginCancel, "onLoginCancel");
        if (!getIdentityManager().getTrustLevel().isNotHigh() || !requireHighTrust) {
            getNavigator().o(navigationEntry);
        } else {
            onRequireLogin.invoke();
            signInAndNavigate(navigationEntry, onLoginSuccessful, onLoginError, onLoginCancel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.sag.di.ScanAndGoComponentProvider");
        setScanAndGoComponent(((ScanAndGoComponentProvider) applicationContext).getScanAndGoComponent());
        try {
            setHeaderManager((HeaderManager) context);
        } catch (Exception unused) {
            LogInstrumentation.e(getClass().getSimpleName(), "Activity does not implement HeaderManager");
        }
        initVibrator();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void performHapticFeedback() {
        Vibrator vibrator = this.vibrator;
        if (vibrator != null) {
            vibrator.vibrate(VibrationEffect.createWaveform(ScanAndGoConstantsKt.getVIBRATION_SOFT(), -1));
        }
    }

    public final void removeLoaderFragment() {
        FullScreenLoaderDialogFragment fullScreenLoader = getFullScreenLoader();
        if (fullScreenLoader == null || !fullScreenLoader.isAdded()) {
            return;
        }
        fullScreenLoader.dismiss();
        if (getChildFragmentManager().p0(FullScreenLoaderDialogFragment.TAG) != null) {
            getChildFragmentManager().r().u(fullScreenLoader).k();
        }
    }

    public final void setAuthenticationManager(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setHeaderManager(@NotNull HeaderManager headerManager) {
        Intrinsics.checkNotNullParameter(headerManager, "<set-?>");
        this.headerManager = headerManager;
    }

    public final void setIdentityManager(@NotNull IdentityManager identityManager) {
        Intrinsics.checkNotNullParameter(identityManager, "<set-?>");
        this.identityManager = identityManager;
    }

    public final void setProfileEnvironment(@NotNull ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "<set-?>");
        this.profileEnvironment = profileEnvironment;
    }

    public final void setScanAndGoComponent(@NotNull ScanAndGoComponent scanAndGoComponent) {
        Intrinsics.checkNotNullParameter(scanAndGoComponent, "<set-?>");
        this.scanAndGoComponent = scanAndGoComponent;
    }

    public final void setSession(@NotNull ScanAndGoSession scanAndGoSession) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "<set-?>");
        this.session = scanAndGoSession;
    }

    protected final void setVibrator(@Nullable Vibrator vibrator) {
        this.vibrator = vibrator;
    }
}
