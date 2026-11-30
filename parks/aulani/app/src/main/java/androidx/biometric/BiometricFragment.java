package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class BiometricFragment extends Fragment {
    static final int CANCELED_FROM_CLIENT = 3;
    static final int CANCELED_FROM_INTERNAL = 0;
    static final int CANCELED_FROM_NEGATIVE_BUTTON = 2;
    static final int CANCELED_FROM_USER = 1;
    private static final int DISMISS_INSTANTLY_DELAY_MS = 500;
    private static final String FINGERPRINT_DIALOG_FRAGMENT_TAG = "androidx.biometric.FingerprintDialogFragment";
    private static final int HIDE_DIALOG_DELAY_MS = 2000;
    private static final int REQUEST_CONFIRM_CREDENTIAL = 1;
    private static final int SHOW_PROMPT_DELAY_MS = 600;
    private static final String TAG = "BiometricFragment";
    Handler mHandler;
    BiometricViewModel mViewModel;

    private static class Api21Impl {
        private Api21Impl() {
        }

        static Intent createConfirmDeviceCredentialIntent(KeyguardManager r0, CharSequence r1, CharSequence r2) {
            return r0.createConfirmDeviceCredentialIntent(r1, r2);
        }
    }

    private static class Api28Impl {
        private Api28Impl() {
        }

        static android.hardware.biometrics.BiometricPrompt.Builder createPromptBuilder(Context r1) {
            return new android.hardware.biometrics.BiometricPrompt.Builder(r1);
        }

        static void setTitle(android.hardware.biometrics.BiometricPrompt.Builder r0, CharSequence r1) {
            r0.setTitle(r1);
        }

        static void setSubtitle(android.hardware.biometrics.BiometricPrompt.Builder r0, CharSequence r1) {
            r0.setSubtitle(r1);
        }

        static void setDescription(android.hardware.biometrics.BiometricPrompt.Builder r0, CharSequence r1) {
            r0.setDescription(r1);
        }

        static void setNegativeButton(android.hardware.biometrics.BiometricPrompt.Builder r0, CharSequence r1, Executor r2, DialogInterface.OnClickListener r3) {
            r0.setNegativeButton(r1, r2, r3);
        }

        static android.hardware.biometrics.BiometricPrompt buildPrompt(android.hardware.biometrics.BiometricPrompt.Builder r0) {
            return r0.build();
        }

        static void authenticate(android.hardware.biometrics.BiometricPrompt r0, CancellationSignal r1, Executor r2, android.hardware.biometrics.BiometricPrompt.AuthenticationCallback r3) {
            r0.authenticate(r1, r2, r3);
        }

        static void authenticate(android.hardware.biometrics.BiometricPrompt r0, android.hardware.biometrics.BiometricPrompt.CryptoObject r1, CancellationSignal r2, Executor r3, android.hardware.biometrics.BiometricPrompt.AuthenticationCallback r4) {
            r0.authenticate(r1, r2, r3, r4);
        }
    }

    private static class Api29Impl {
        private Api29Impl() {
        }

        static void setConfirmationRequired(android.hardware.biometrics.BiometricPrompt.Builder r0, boolean r1) {
            r0.setConfirmationRequired(r1);
        }

        static void setDeviceCredentialAllowed(android.hardware.biometrics.BiometricPrompt.Builder r0, boolean r1) {
            r0.setDeviceCredentialAllowed(r1);
        }
    }

    private static class Api30Impl {
        private Api30Impl() {
        }

        static void setAllowedAuthenticators(android.hardware.biometrics.BiometricPrompt.Builder r0, int r1) {
            r0.setAllowedAuthenticators(r1);
        }
    }

    private static class PromptExecutor implements Executor {
        private final Handler mPromptHandler;

        PromptExecutor() {
            this.mPromptHandler = new Handler(Looper.getMainLooper());
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r1) {
            this.mPromptHandler.post(r1);
        }
    }

    private static class ShowPromptForAuthenticationRunnable implements Runnable {
        private final WeakReference<BiometricFragment> mFragmentRef;

        ShowPromptForAuthenticationRunnable(BiometricFragment r2) {
            this.mFragmentRef = new WeakReference(r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mFragmentRef.get() == null) goto L6;
            this.mFragmentRef.get().showPromptForAuthentication();
            return;
        }
    }

    private static class StopDelayingPromptRunnable implements Runnable {
        private final WeakReference<BiometricViewModel> mViewModelRef;

        StopDelayingPromptRunnable(BiometricViewModel r2) {
            this.mViewModelRef = new WeakReference(r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mViewModelRef.get() == null) goto L6;
            this.mViewModelRef.get().setDelayingPrompt(false);
            return;
        }
    }

    private static class StopIgnoringCancelRunnable implements Runnable {
        private final WeakReference<BiometricViewModel> mViewModelRef;

        StopIgnoringCancelRunnable(BiometricViewModel r2) {
            this.mViewModelRef = new WeakReference(r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mViewModelRef.get() == null) goto L6;
            this.mViewModelRef.get().setIgnoringCancel(false);
            return;
        }
    }

    private boolean isFingerprintDialogNeededForErrorHandling() {
        return false;
    }

    boolean isManagingDeviceCredentialButton() {
        return false;
    }

    public BiometricFragment() {
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    static BiometricFragment newInstance() {
        return new BiometricFragment();
    }

    public void onCreate(Bundle r1) {
        super.onCreate(r1);
        connectViewModel();
    }

    public void onStart() {
        super.onStart();
    }

    public void onStop() {
        super.onStop();
    }

    public void onActivityResult(int r1, int r2, Intent r3) {
        super.onActivityResult(r1, r2, r3);
        if (r1 != 1) goto L6;
        this.mViewModel.setConfirmingDeviceCredential(false);
        handleConfirmCredentialResult(r2);
        return;
    }

    private void connectViewModel() {
        if (getActivity() != null) goto L5;
        return;
    L5:
        BiometricViewModel r0 = (BiometricViewModel) new ViewModelProvider(getActivity()).get(BiometricViewModel.class);
        this.mViewModel = r0;
        r0.getAuthenticationResult().observe(this, new AnonymousClass1(this));
        this.mViewModel.getAuthenticationError().observe(this, new AnonymousClass2(this));
        this.mViewModel.getAuthenticationHelpMessage().observe(this, new AnonymousClass3(this));
        this.mViewModel.isAuthenticationFailurePending().observe(this, new AnonymousClass4(this));
        this.mViewModel.isNegativeButtonPressPending().observe(this, new AnonymousClass5(this));
        this.mViewModel.isFingerprintDialogCancelPending().observe(this, new AnonymousClass6(this));
    }

    void authenticate(BiometricPrompt.PromptInfo r3, BiometricPrompt.CryptoObject r4) {
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L6;
        Log.e(TAG, "Not launching prompt. Client activity was null.");
        return;
    L6:
        this.mViewModel.setPromptInfo(r3);
        AuthenticatorUtils.getConsolidatedAuthenticators(r3, r4);
        this.mViewModel.setCryptoObject(r4);
        if (isManagingDeviceCredentialButton() == false) goto L9;
        this.mViewModel.setNegativeButtonTextOverride(getString(R.string.confirm_device_credential_password));
    L11:
        if (isManagingDeviceCredentialButton() == false) goto L17;
        if (BiometricManager.from(r0).canAuthenticate(255) == 0) goto L17;
        this.mViewModel.setAwaitingResult(true);
        launchConfirmCredentialActivity();
        return;
    L17:
        if (this.mViewModel.isDelayingPrompt() == false) goto L20;
        this.mHandler.postDelayed(new ShowPromptForAuthenticationRunnable(this), 600);
        return;
    L20:
        showPromptForAuthentication();
        return;
    L9:
        this.mViewModel.setNegativeButtonTextOverride(null);
        goto L11
    }

    void showPromptForAuthentication() {
        if (this.mViewModel.isPromptShowing() == false) goto L5;
        return;
    L5:
        if (getContext() != null) goto L8;
        Log.w(TAG, "Not showing biometric prompt. Context is null.");
        return;
    L8:
        this.mViewModel.setPromptShowing(true);
        this.mViewModel.setAwaitingResult(true);
        if (isUsingFingerprintDialog() == false) goto L12;
        showFingerprintDialogForAuthentication();
        return;
    L12:
        showBiometricPromptForAuthentication();
    }

    private void showFingerprintDialogForAuthentication() {
        Context r0 = requireContext().getApplicationContext();
        FingerprintManagerCompat r1 = FingerprintManagerCompat.from(r0);
        int r2 = checkForFingerprintPreAuthenticationErrors(r1);
        if (r2 == 0) goto L7;
        sendErrorAndDismiss(r2, ErrorUtils.getFingerprintErrorString(r0, r2));
        return;
    L7:
        if (isAdded() == false) goto L13;
        this.mViewModel.setFingerprintDialogDismissedInstantly(true);
        if (DeviceUtils.shouldHideFingerprintDialog(r0, Build.MODEL) == true) goto L11;
        this.mHandler.postDelayed(new AnonymousClass7(this), 500);
        FingerprintDialogFragment.newInstance().show(getParentFragmentManager(), FINGERPRINT_DIALOG_FRAGMENT_TAG);
    L11:
        this.mViewModel.setCanceledFrom(0);
        authenticateWithFingerprint(r1, r0);
        return;
    }

    private void showBiometricPromptForAuthentication() {
        android.hardware.biometrics.BiometricPrompt.Builder r0 = Api28Impl.createPromptBuilder(requireContext().getApplicationContext());
        CharSequence r1 = this.mViewModel.getTitle();
        CharSequence r2 = this.mViewModel.getSubtitle();
        CharSequence r3 = this.mViewModel.getDescription();
        if (r1 == null) goto L5;
        Api28Impl.setTitle(r0, r1);
    L5:
        if (r2 == null) goto L7;
        Api28Impl.setSubtitle(r0, r2);
    L7:
        if (r3 == null) goto L9;
        Api28Impl.setDescription(r0, r3);
    L9:
        CharSequence r4 = this.mViewModel.getNegativeButtonText();
        if (TextUtils.isEmpty(r4) == true) goto L12;
        Api28Impl.setNegativeButton(r0, r4, this.mViewModel.getClientExecutor(), this.mViewModel.getNegativeButtonListener());
    L12:
        Api29Impl.setConfirmationRequired(r0, this.mViewModel.isConfirmationRequired());
        Api30Impl.setAllowedAuthenticators(r0, this.mViewModel.getAllowedAuthenticators());
        authenticateWithBiometricPrompt(Api28Impl.buildPrompt(r0), getContext());
    }

    void authenticateWithFingerprint(FingerprintManagerCompat r8, Context r9) {
        r8.authenticate(CryptoObjectUtils.wrapForFingerprintManager(this.mViewModel.getCryptoObject()), 0, this.mViewModel.getCancellationSignalProvider().getFingerprintCancellationSignal(), this.mViewModel.getAuthenticationCallbackProvider().getFingerprintCallback(), null);     // Catch: NullPointerException -> L5
        return;
    L5:
        e = move-exception;
        Log.e(TAG, "Got NPE while authenticating with fingerprint.", e);
        sendErrorAndDismiss(1, ErrorUtils.getFingerprintErrorString(r9, 1));
    }

    void authenticateWithBiometricPrompt(android.hardware.biometrics.BiometricPrompt r5, Context r6) {
        android.hardware.biometrics.BiometricPrompt.CryptoObject r0 = CryptoObjectUtils.wrapForBiometricPrompt(this.mViewModel.getCryptoObject());
        CancellationSignal r1 = this.mViewModel.getCancellationSignalProvider().getBiometricCancellationSignal();
        PromptExecutor r2 = new PromptExecutor();
        android.hardware.biometrics.BiometricPrompt.AuthenticationCallback r3 = this.mViewModel.getAuthenticationCallbackProvider().getBiometricCallback();
        if (r0 != null) goto L6;
        Api28Impl.authenticate(r5, r1, r2, r3);     // Catch: NullPointerException -> L8
        return;
    L6:
        Api28Impl.authenticate(r5, r0, r1, r2, r3);     // Catch: NullPointerException -> L8
        return;
    L8:
        e = move-exception;
        Log.e(TAG, "Got NPE while authenticating with biometric prompt.", e);
        if (r6 == null) goto L12;
        String r7 = r6.getString(R.string.default_error_msg);
    L13:
        sendErrorAndDismiss(1, r7);
        return;
    L12:
        r7 = "";
        goto L13
    }

    void cancelAuthentication(int r2) {
        if (r2 == 3) goto L8;
        if (this.mViewModel.isIgnoringCancel() == false) goto L8;
        return;
    L8:
        if (isUsingFingerprintDialog() == false) goto L12;
        this.mViewModel.setCanceledFrom(r2);
        if (r2 != 1) goto L12;
        sendErrorToClient(10, ErrorUtils.getFingerprintErrorString(getContext(), 10));
    L12:
        this.mViewModel.getCancellationSignalProvider().cancel();
    }

    void dismiss() {
        this.mViewModel.setPromptShowing(false);
        dismissFingerprintDialog();
        if (this.mViewModel.isConfirmingDeviceCredential() == false) goto L5;
    L7:
        Context r0 = getContext();
        if (r0 != null) goto L10;
        return;
    L10:
        if (DeviceUtils.shouldDelayShowingPrompt(r0, Build.MODEL) == false) goto L14;
        this.mViewModel.setDelayingPrompt(true);
        this.mHandler.postDelayed(new StopDelayingPromptRunnable(this.mViewModel), 600);
        return;
    L14:
        return;
    L5:
        if (isAdded() == false) goto L7;
        getParentFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        goto L7
    }

    private void dismissFingerprintDialog() {
        this.mViewModel.setPromptShowing(false);
        if (isAdded() == false) goto L12;
        FragmentManager r2 = getParentFragmentManager();
        FingerprintDialogFragment r0 = r2.findFragmentByTag(FINGERPRINT_DIALOG_FRAGMENT_TAG);
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isAdded() == false) goto L10;
        r0.dismissAllowingStateLoss();
        return;
    L10:
        r2.beginTransaction().remove(r0).commitAllowingStateLoss();
        return;
    }

    void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult r1) {
        sendSuccessAndDismiss(r1);
    }

    void onAuthenticationError(final int r3, final CharSequence r4) {
        if (ErrorUtils.isKnownError(r3) == true) goto L6;
        r3 = 8;
    L6:
        getContext();
        if (isUsingFingerprintDialog() == false) goto L26;
        if (r4 != null) goto L12;
        r4 = ErrorUtils.getFingerprintErrorString(getContext(), r3);
    L12:
        if (r3 != 5) goto L21;
        int r0 = this.mViewModel.getCanceledFrom();
        if (r0 != 0) goto L16;
    L17:
        sendErrorToClient(r3, r4);
    L18:
        dismiss();
        return;
    L16:
        if (r0 != 3) goto L18;
    L21:
        if (this.mViewModel.isFingerprintDialogDismissedInstantly() == false) goto L23;
        sendErrorAndDismiss(r3, r4);
    L24:
        this.mViewModel.setFingerprintDialogDismissedInstantly(true);
        return;
    L23:
        showFingerprintErrorMessage(r4);
        this.mHandler.postDelayed(new AnonymousClass8(this, r3, r4), getDismissDialogDelay());
        goto L24
    L26:
        if (r4 != null) goto L29;
        r4 = getString(R.string.default_error_msg) + " " + r3;
    L29:
        sendErrorAndDismiss(r3, r4);
    }

    void onAuthenticationHelp(CharSequence r2) {
        if (isUsingFingerprintDialog() == false) goto L6;
        showFingerprintErrorMessage(r2);
        return;
    }

    void onAuthenticationFailed() {
        if (isUsingFingerprintDialog() == false) goto L5;
        showFingerprintErrorMessage(getString(R.string.fingerprint_not_recognized));
    L5:
        sendFailureToClient();
    }

    void onDeviceCredentialButtonPressed() {
        launchConfirmCredentialActivity();
    }

    void onCancelButtonPressed() {
        CharSequence r0 = this.mViewModel.getNegativeButtonText();
        if (r0 != null) goto L6;
        r0 = getString(R.string.default_error_msg);
    L6:
        sendErrorAndDismiss(13, r0);
        cancelAuthentication(2);
    }

    private void launchConfirmCredentialActivity() {
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L6;
        Log.e(TAG, "Failed to check device credential. Client FragmentActivity not found.");
        return;
    L6:
        KeyguardManager r1 = KeyguardUtils.getKeyguardManager(r0);
        if (r1 != null) goto L10;
        sendErrorAndDismiss(12, getString(R.string.generic_error_no_keyguard));
        return;
    L10:
        CharSequence r2 = this.mViewModel.getTitle();
        CharSequence r3 = this.mViewModel.getSubtitle();
        CharSequence r4 = this.mViewModel.getDescription();
        if (r3 != null) goto L14;
        r3 = r4;
    L14:
        Intent r5 = Api21Impl.createConfirmDeviceCredentialIntent(r1, r2, r3);
        if (r5 != null) goto L18;
        sendErrorAndDismiss(14, getString(R.string.generic_error_no_device_credential));
        return;
    L18:
        this.mViewModel.setConfirmingDeviceCredential(true);
        if (isUsingFingerprintDialog() == false) goto L21;
        dismissFingerprintDialog();
    L21:
        r5.setFlags(134742016);
        startActivityForResult(r5, 1);
    }

    private void handleConfirmCredentialResult(int r3) {
        if (r3 != (-1)) goto L6;
        sendSuccessAndDismiss(new BiometricPrompt.AuthenticationResult(null, 1));
        return;
    L6:
        sendErrorAndDismiss(10, getString(R.string.generic_error_user_canceled));
    }

    private void showFingerprintErrorMessage(CharSequence r3) {
        if (r3 != null) goto L5;
        r3 = getString(R.string.default_error_msg);
    L5:
        this.mViewModel.setFingerprintDialogState(2);
        this.mViewModel.setFingerprintDialogHelpMessage(r3);
    }

    private void sendSuccessAndDismiss(BiometricPrompt.AuthenticationResult r1) {
        sendSuccessToClient(r1);
        dismiss();
    }

    void sendErrorAndDismiss(int r1, CharSequence r2) {
        sendErrorToClient(r1, r2);
        dismiss();
    }

    private void sendSuccessToClient(final BiometricPrompt.AuthenticationResult r3) {
        if (this.mViewModel.isAwaitingResult() == true) goto L6;
        Log.w(TAG, "Success not sent to client. Client is not awaiting a result.");
        return;
    L6:
        this.mViewModel.setAwaitingResult(false);
        this.mViewModel.getClientExecutor().execute(new AnonymousClass9(this, r3));
    }

    private void sendErrorToClient(final int r3, final CharSequence r4) {
        if (this.mViewModel.isConfirmingDeviceCredential() == false) goto L7;
        Log.v(TAG, "Error not sent to client. User is confirming their device credential.");
        return;
    L7:
        if (this.mViewModel.isAwaitingResult() == true) goto L10;
        Log.w(TAG, "Error not sent to client. Client is not awaiting a result.");
        return;
    L10:
        this.mViewModel.setAwaitingResult(false);
        this.mViewModel.getClientExecutor().execute(new AnonymousClass10(this, r3, r4));
    }

    private void sendFailureToClient() {
        if (this.mViewModel.isAwaitingResult() == true) goto L6;
        Log.w(TAG, "Failure not sent to client. Client is not awaiting a result.");
        return;
    L6:
        this.mViewModel.getClientExecutor().execute(new AnonymousClass11(this));
    }

    private static int checkForFingerprintPreAuthenticationErrors(FingerprintManagerCompat r1) {
        if (r1.isHardwareDetected() == true) goto L7;
        return 12;
    L7:
        if (r1.hasEnrolledFingerprints() == true) goto L10;
        return 11;
    L10:
        return 0;
    }

    private boolean isUsingFingerprintDialog() {
        if (isFingerprintDialogNeededForCrypto() == false) goto L5;
        return true;
    L5:
        if (isFingerprintDialogNeededForErrorHandling() == true) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean isFingerprintDialogNeededForCrypto() {
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.mViewModel.getCryptoObject() != null) goto L7;
        return false;
    L7:
        if (DeviceUtils.shouldUseFingerprintForCrypto(r0, Build.MANUFACTURER, Build.MODEL) == false) goto L13;
        return true;
    L13:
        return false;
    }

    private boolean isChangingConfigurations() {
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isChangingConfigurations() == false) goto L10;
        return true;
    L10:
        return false;
    }

    private int getDismissDialogDelay() {
        Context r1 = getContext();
        if (r1 != null) goto L5;
        return HIDE_DIALOG_DELAY_MS;
    L5:
        if (DeviceUtils.shouldHideFingerprintDialog(r1, Build.MODEL) == false) goto L10;
        return 0;
    L10:
        return HIDE_DIALOG_DELAY_MS;
    }
}
