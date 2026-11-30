package com.disney.hkdlprofile.profile.views;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.activity.result.ActivityResult;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r0;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.common.HKDLBaseFragment;
import com.disney.hkdlprofile.databinding.FragmentProfileViewQrCodeBinding;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.network.ApiStatus;
import com.disney.hkdlprofile.profile.apimodels.GetQrCodeResponse;
import com.disney.hkdlprofile.profile.viewmodels.ProfileQrCodeViewModel;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import h.i;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\"\u0010/\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010-0-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/disney/hkdlprofile/profile/views/ProfileViewQrCodeFragment;", "Lcom/disney/hkdlprofile/common/HKDLBaseFragment;", "<init>", "()V", "", "refreshQrCode", "runCountdownTimer", "", "isMax", "setScreenBrightness", "(Z)V", "openSignIn", "Lcom/disney/hkdlcore/views/components/NavbarType$Back;", "getNavbarType", "()Lcom/disney/hkdlcore/views/components/NavbarType$Back;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "setStringResources", "observeViewModel", "onDestroyView", "Lcom/disney/hkdlprofile/databinding/FragmentProfileViewQrCodeBinding;", "_binding", "Lcom/disney/hkdlprofile/databinding/FragmentProfileViewQrCodeBinding;", "Lcom/disney/hkdlprofile/profile/viewmodels/ProfileQrCodeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/hkdlprofile/profile/viewmodels/ProfileQrCodeViewModel;", "viewModel", "isFirstTime", "Z", "Landroid/os/CountDownTimer;", "timer", "Landroid/os/CountDownTimer;", "", "previousBrightness", "F", "Lg/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "signInIntentLauncher", "Lg/b;", "getBinding", "()Lcom/disney/hkdlprofile/databinding/FragmentProfileViewQrCodeBinding;", "binding", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nProfileViewQrCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewQrCodeFragment.kt\ncom/disney/hkdlprofile/profile/views/ProfileViewQrCodeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,189:1\n106#2,15:190\n*S KotlinDebug\n*F\n+ 1 ProfileViewQrCodeFragment.kt\ncom/disney/hkdlprofile/profile/views/ProfileViewQrCodeFragment\n*L\n33#1:190,15\n*E\n"})
public final class ProfileViewQrCodeFragment extends HKDLBaseFragment {
    private static final float MAX_BRIGHTNESS = 1.0f;
    private FragmentProfileViewQrCodeBinding _binding;
    private boolean isFirstTime;
    private float previousBrightness;
    private final g.b<Intent> signInIntentLauncher;
    private CountDownTimer timer;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public ProfileViewQrCodeFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.disney.hkdlprofile.profile.views.ProfileViewQrCodeFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m55invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<x1>() { // from class: com.disney.hkdlprofile.profile.views.ProfileViewQrCodeFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m56invoke() {
                return (x1) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = r0.b(this, Reflection.getOrCreateKotlinClass(ProfileQrCodeViewModel.class), new Function0<w1>() { // from class: com.disney.hkdlprofile.profile.views.ProfileViewQrCodeFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m57invoke() {
                return r0.a(lazy).getViewModelStore();
            }
        }, new Function0<t5.a>() { // from class: com.disney.hkdlprofile.profile.views.ProfileViewQrCodeFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function2 = function1;
                if (function2 != null && (aVar = (t5.a) function2.invoke()) != null) {
                    return aVar;
                }
                s sVarA = r0.a(lazy);
                s sVar = sVarA instanceof s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : t5.a.b.c;
            }
        }, new Function0<u1.c>() { // from class: com.disney.hkdlprofile.profile.views.ProfileViewQrCodeFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m59invoke() {
                u1.c defaultViewModelProviderFactory;
                s sVarA = r0.a(lazy);
                s sVar = sVarA instanceof s ? sVarA : null;
                if (sVar != null && (defaultViewModelProviderFactory = sVar.getDefaultViewModelProviderFactory()) != null) {
                    return defaultViewModelProviderFactory;
                }
                u1.c defaultViewModelProviderFactory2 = this.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory2;
            }
        });
        this.isFirstTime = true;
        this.previousBrightness = 1.0f;
        g.b<Intent> bVarRegisterForActivityResult = registerForActivityResult(new i(), new g.a() { // from class: com.disney.hkdlprofile.profile.views.d
            public final void a(Object obj) {
                ProfileViewQrCodeFragment.signInIntentLauncher$lambda$0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.signInIntentLauncher = bVarRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentProfileViewQrCodeBinding getBinding() {
        FragmentProfileViewQrCodeBinding fragmentProfileViewQrCodeBinding = this._binding;
        Intrinsics.checkNotNull(fragmentProfileViewQrCodeBinding);
        return fragmentProfileViewQrCodeBinding;
    }

    private final ProfileQrCodeViewModel getViewModel() {
        return (ProfileQrCodeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$0(ProfileViewQrCodeFragment profileViewQrCodeFragment, String str) {
        profileViewQrCodeFragment.getBinding().tvIdNumber.setText(profileViewQrCodeFragment.getViewModel().localizedString("view_qr_page_mydisneyid_label") + " " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit observeViewModel$lambda$1(ProfileViewQrCodeFragment profileViewQrCodeFragment, ApiStatus apiStatus) throws NoWhenBranchMatchedException {
        Object obj;
        if (apiStatus instanceof ApiStatus.Loading) {
            if (profileViewQrCodeFragment.isFirstTime) {
                profileViewQrCodeFragment.getLoadingView().setVisibility(0);
            }
        } else if (apiStatus instanceof ApiStatus.Success) {
            profileViewQrCodeFragment.getLoadingView().setVisibility(8);
            profileViewQrCodeFragment.isFirstTime = false;
            ApiStatus.Success success = (ApiStatus.Success) apiStatus;
            byte[] bArrDecode = Base64.decode(((GetQrCodeResponse) success.getData()).getBase64(), 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "decodeByteArray(...)");
            profileViewQrCodeFragment.getBinding().ivQrCode.setImageBitmap(bitmapDecodeByteArray);
            profileViewQrCodeFragment.getBinding().ivQrCode.setAlpha(1.0f);
            profileViewQrCodeFragment.getViewModel().setDisneyId(((GetQrCodeResponse) success.getData()).getMyDisneyFansId());
            profileViewQrCodeFragment.setScreenBrightness(true);
            profileViewQrCodeFragment.runCountdownTimer();
        } else {
            if (!(apiStatus instanceof ApiStatus.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            profileViewQrCodeFragment.getLoadingView().setVisibility(8);
            ApiStatus.Error error = (ApiStatus.Error) apiStatus;
            String message = error.getMessage();
            if (error.getError() instanceof SessionExpiredError) {
                try {
                    Result.Companion companion = Result.Companion;
                    profileViewQrCodeFragment.openSignIn();
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.exceptionOrNull-impl(obj) != null) {
                    HKDLBaseFragment.showErrorBanner$default(profileViewQrCodeFragment, null, message, 1, null);
                }
                Result.box-impl(obj);
            } else {
                HKDLBaseFragment.showErrorBanner$default(profileViewQrCodeFragment, null, message, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void openSignIn() {
        Intent target = SignInActivity.INSTANCE.createNavigationEntry(requireContext(), null).getTarget();
        target.putExtra("KEY_LOGIN_CHANNEL", "profile");
        this.signInIntentLauncher.a(target);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshQrCode() {
        getBinding().ivQrRefresh.setVisibility(8);
        getBinding().ivQrCode.setImageResource(R.drawable.ic_placeholder);
        getBinding().ivQrCode.setAlpha(1.0f);
        ProfileQrCodeViewModel viewModel = getViewModel();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        viewModel.getQrCode(contextRequireContext);
    }

    private final void runCountdownTimer() {
        final String strLocalizedString = getViewModel().localizedString("generic_countdown_minute");
        final String strLocalizedString2 = getViewModel().localizedString("generic_countdown_second");
        HKDLCoreComponentProvider applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        this.timer = new CountDownTimer(((long) applicationContext.getHKDLCoreComponent().manager().getCommonResource().getFeatureConfig().getAppQrCountDown()) * ((long) 1000)) { // from class: com.disney.hkdlprofile.profile.views.ProfileViewQrCodeFragment.runCountdownTimer.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                this.getBinding().tvCountdownTime.setText("00 " + strLocalizedString + " 00 " + strLocalizedString2);
                this.setScreenBrightness(false);
                if (this.getViewLifecycleOwner().getLifecycle().b() == u.b.RESUMED) {
                    this.refreshQrCode();
                } else {
                    this.getBinding().ivQrRefresh.setVisibility(0);
                    this.getBinding().ivQrCode.setAlpha(0.1f);
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                long j = millisUntilFinished / ((long) 1000);
                long j2 = 60;
                this.getBinding().tvCountdownTime.setText(StringsKt.padStart(String.valueOf(j / j2), 2, '0') + " " + strLocalizedString + " " + StringsKt.padStart(String.valueOf(j % j2), 2, '0') + " " + strLocalizedString2);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScreenBrightness(boolean isMax) {
        androidx.appcompat.app.d activity = getActivity();
        androidx.appcompat.app.d dVar = activity instanceof androidx.appcompat.app.d ? activity : null;
        if (dVar != null) {
            WindowManager.LayoutParams attributes = dVar.getWindow().getAttributes();
            if (isMax) {
                this.previousBrightness = attributes.screenBrightness;
                attributes.screenBrightness = 1.0f;
            } else {
                attributes.screenBrightness = this.previousBrightness;
            }
            dVar.getWindow().setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signInIntentLauncher$lambda$0(ProfileViewQrCodeFragment profileViewQrCodeFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (activityResult.b() == -1) {
            profileViewQrCodeFragment.refreshQrCode();
            return;
        }
        Context context = profileViewQrCodeFragment.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseFragment
    public void observeViewModel() {
        getViewModel().getDisneyId().observe(getViewLifecycleOwner(), new ProfileViewQrCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.hkdlprofile.profile.views.a
            public final Object invoke(Object obj) {
                return ProfileViewQrCodeFragment.observeViewModel$lambda$0(this.a, (String) obj);
            }
        }));
        getViewModel().getApiStatus().observe(getViewLifecycleOwner(), new ProfileViewQrCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.hkdlprofile.profile.views.b
            public final Object invoke(Object obj) {
                return ProfileViewQrCodeFragment.observeViewModel$lambda$1(this.a, (ApiStatus) obj);
            }
        }));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentProfileViewQrCodeBinding.inflate(inflater, container, false);
        getBinding().ivQrRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlprofile.profile.views.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.refreshQrCode();
            }
        });
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        setScreenBrightness(false);
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this._binding = null;
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseFragment
    public void setStringResources() {
        FragmentProfileViewQrCodeBinding binding = getBinding();
        binding.tvCountdownTitle.setText(getViewModel().localizedString("view_qr_page_refresh_countdown_label"));
        binding.btnScanQrCode.setVisibility(8);
        binding.btnScanQrCode.setText(getViewModel().localizedString("scan_qr_page_title"));
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseFragment
    /* JADX INFO: renamed from: getNavbarType, reason: merged with bridge method [inline-methods] */
    public NavbarType.Back mo44getNavbarType() {
        return new NavbarType.Back(getViewModel().localizedString("view_qr_page_title"), false, (Function0) null, 6, (DefaultConstructorMarker) null);
    }
}
