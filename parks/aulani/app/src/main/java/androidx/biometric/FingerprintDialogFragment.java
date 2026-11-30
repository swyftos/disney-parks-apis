package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class FingerprintDialogFragment extends DialogFragment {
    private static final int MESSAGE_DISPLAY_TIME_MS = 2000;
    static final int STATE_FINGERPRINT = 1;
    static final int STATE_FINGERPRINT_AUTHENTICATED = 3;
    static final int STATE_FINGERPRINT_ERROR = 2;
    static final int STATE_NONE = 0;
    private static final String TAG = "FingerprintFragment";
    private int mErrorTextColor;
    private ImageView mFingerprintIcon;
    final Handler mHandler;
    TextView mHelpMessageView;
    private int mNormalTextColor;
    final Runnable mResetDialogRunnable;
    BiometricViewModel mViewModel;

    private static class Api21Impl {
        private Api21Impl() {
        }

        static void startAnimation(Drawable r1) {
            if ((r1 instanceof AnimatedVectorDrawable) == false) goto L6;
            ((AnimatedVectorDrawable) r1).start();
            return;
        }
    }

    private static class Api26Impl {
        private Api26Impl() {
        }

        static int getColorErrorAttr() {
            return R.attr.colorError;
        }
    }

    private boolean shouldAnimateForTransition(int r3, int r4) {
        if (r3 != 0) goto L7;
        if (r4 != 1) goto L7;
        return false;
    L7:
        if (r3 != 1) goto L10;
        if (r4 != 2) goto L10;
        return true;
    L10:
        if (r3 != 2) goto L13;
        if (r4 != 1) goto L13;
        return true;
    L13:
        return false;
    }

    public FingerprintDialogFragment() {
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mResetDialogRunnable = new AnonymousClass1(this);
    }

    static FingerprintDialogFragment newInstance() {
        return new FingerprintDialogFragment();
    }

    public void onCreate(Bundle r1) {
        super.onCreate(r1);
        connectViewModel();
        this.mErrorTextColor = getThemedColorFor(Api26Impl.getColorErrorAttr());
        this.mNormalTextColor = getThemedColorFor(android.R.attr.textColorSecondary);
    }

    public Dialog onCreateDialog(Bundle r7) {
        AlertDialog.Builder r8 = new AlertDialog.Builder(requireContext());
        r8.setTitle(this.mViewModel.getTitle());
        View r0 = LayoutInflater.from(r8.getContext()).inflate(R.layout.fingerprint_dialog_layout, null);
        TextView r1 = (TextView) r0.findViewById(R.id.fingerprint_subtitle);
        if (r1 == null) goto L8;
        CharSequence r4 = this.mViewModel.getSubtitle();
        if (TextUtils.isEmpty(r4) == false) goto L7;
        r1.setVisibility(8);
        goto L8
    L7:
        r1.setVisibility(0);
        r1.setText(r4);
    L8:
        TextView r2 = (TextView) r0.findViewById(R.id.fingerprint_description);
        if (r2 == null) goto L14;
        CharSequence r5 = this.mViewModel.getDescription();
        if (TextUtils.isEmpty(r5) == false) goto L13;
        r2.setVisibility(8);
        goto L14
    L13:
        r2.setVisibility(0);
        r2.setText(r5);
    L14:
        this.mFingerprintIcon = (ImageView) r0.findViewById(R.id.fingerprint_icon);
        this.mHelpMessageView = (TextView) r0.findViewById(R.id.fingerprint_error);
        if (AuthenticatorUtils.isDeviceCredentialAllowed(this.mViewModel.getAllowedAuthenticators()) == false) goto L17;
        CharSequence r3 = getString(R.string.confirm_device_credential_password);
    L18:
        r8.setNegativeButton(r3, new AnonymousClass2(this));
        r8.setView(r0);
        AlertDialog r6 = r8.create();
        r6.setCanceledOnTouchOutside(false);
        return r6;
    L17:
        r3 = this.mViewModel.getNegativeButtonText();
        goto L18
    }

    public void onResume() {
        super.onResume();
        this.mViewModel.setFingerprintDialogPreviousState(0);
        this.mViewModel.setFingerprintDialogState(1);
        this.mViewModel.setFingerprintDialogHelpMessage(getString(R.string.fingerprint_dialog_touch_sensor));
    }

    public void onPause() {
        super.onPause();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public void onCancel(DialogInterface r1) {
        super.onCancel(r1);
        this.mViewModel.setFingerprintDialogCancelPending(true);
    }

    private void connectViewModel() {
        FragmentActivity r0 = getActivity();
        if (r0 != null) goto L5;
        return;
    L5:
        BiometricViewModel r1 = (BiometricViewModel) new ViewModelProvider(r0).get(BiometricViewModel.class);
        this.mViewModel = r1;
        r1.getFingerprintDialogState().observe(this, new AnonymousClass3(this));
        this.mViewModel.getFingerprintDialogHelpMessage().observe(this, new AnonymousClass4(this));
    }

    void updateFingerprintIcon(int r4) {
        if (this.mFingerprintIcon == null) goto L13;
        int r0 = this.mViewModel.getFingerprintDialogPreviousState();
        Drawable r1 = getAssetForTransition(r0, r4);
        if (r1 != null) goto L8;
        return;
    L8:
        this.mFingerprintIcon.setImageDrawable(r1);
        if (shouldAnimateForTransition(r0, r4) == false) goto L11;
        Api21Impl.startAnimation(r1);
    L11:
        this.mViewModel.setFingerprintDialogPreviousState(r4);
        return;
    }

    void updateHelpMessageColor(int r3) {
        TextView r0 = this.mHelpMessageView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 != 2) goto L7;
        boolean r4 = true;
    L8:
        if (r4 == false) goto L10;
        int r2 = this.mErrorTextColor;
    L11:
        r0.setTextColor(r2);
        return;
    L10:
        r2 = this.mNormalTextColor;
        goto L11
    L7:
        r4 = false;
        goto L8
    }

    void updateHelpMessageText(CharSequence r1) {
        TextView r0 = this.mHelpMessageView;
        if (r0 == null) goto L6;
        r0.setText(r1);
        return;
    }

    void resetDialog() {
        Context r0 = getContext();
        if (r0 != null) goto L6;
        Log.w(TAG, "Not resetting the dialog. Context is null.");
        return;
    L6:
        this.mViewModel.setFingerprintDialogState(1);
        this.mViewModel.setFingerprintDialogHelpMessage(r0.getString(R.string.fingerprint_dialog_touch_sensor));
    }

    private int getThemedColorFor(int r5) {
        Context r0 = getContext();
        FragmentActivity r4 = getActivity();
        if (r0 == null) goto L8;
        if (r4 == null) goto L8;
        TypedValue r2 = new TypedValue();
        r0.getTheme().resolveAttribute(r5, r2, true);
        TypedArray r6 = r4.obtainStyledAttributes(r2.data, new int[]{r5});
        int r7 = r6.getColor(0, 0);
        r6.recycle();
        return r7;
    L8:
        Log.w(TAG, "Unable to get themed color. Context or activity is null.");
        return 0;
    }

    private Drawable getAssetForTransition(int r4, int r5) {
        Context r3 = getContext();
        if (r3 != null) goto L7;
        Log.w(TAG, "Unable to get asset. Context is null.");
        return null;
    L7:
        if (r4 != 0) goto L11;
        if (r5 != 1) goto L11;
        int r6 = R.drawable.fingerprint_dialog_fp_icon;
    L22:
        return ContextCompat.getDrawable(r3, r6);
    L11:
        if (r4 != 1) goto L14;
        if (r5 != 2) goto L14;
        r6 = R.drawable.fingerprint_dialog_error;
    L14:
        if (r4 != 2) goto L17;
        if (r5 != 1) goto L17;
        r6 = R.drawable.fingerprint_dialog_fp_icon;
    L17:
        if (r4 == 1) goto L19;
    L23:
        return null;
    L19:
        if (r5 != 3) goto L23;
        r6 = R.drawable.fingerprint_dialog_fp_icon;
        goto L22
    }
}
