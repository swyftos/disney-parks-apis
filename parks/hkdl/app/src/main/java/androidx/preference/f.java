package androidx.preference;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class f extends androidx.fragment.app.l implements DialogInterface.OnClickListener {
    private BitmapDrawable mDialogIcon;
    private int mDialogLayoutRes;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence mNegativeButtonText;
    private CharSequence mPositiveButtonText;
    private DialogPreference mPreference;
    private int mWhichButtonClicked;

    private static class a {
        static void a(Window window) {
            window.getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
        }
    }

    private void v2(Dialog dialog) {
        Window window = dialog.getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            a.a(window);
        } else {
            w2();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.mWhichButtonClicked = i;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DialogPreference.a targetFragment = getTargetFragment();
        if (!(targetFragment instanceof DialogPreference.a)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.a aVar = targetFragment;
        String string = requireArguments().getString("key");
        if (bundle != null) {
            this.mDialogTitle = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.mPositiveButtonText = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.mNegativeButtonText = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.mDialogMessage = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.mDialogLayoutRes = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.mDialogIcon = new BitmapDrawable(getResources(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) aVar.r0(string);
        this.mPreference = dialogPreference;
        this.mDialogTitle = dialogPreference.L0();
        this.mPositiveButtonText = this.mPreference.N0();
        this.mNegativeButtonText = this.mPreference.M0();
        this.mDialogMessage = this.mPreference.K0();
        this.mDialogLayoutRes = this.mPreference.J0();
        Drawable drawableI0 = this.mPreference.I0();
        if (drawableI0 == null || (drawableI0 instanceof BitmapDrawable)) {
            this.mDialogIcon = (BitmapDrawable) drawableI0;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableI0.getIntrinsicWidth(), drawableI0.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableI0.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableI0.draw(canvas);
        this.mDialogIcon = new BitmapDrawable(getResources(), bitmapCreateBitmap);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        this.mWhichButtonClicked = -2;
        androidx.appcompat.app.c.a aVarK = new androidx.appcompat.app.c.a(requireContext()).setTitle(this.mDialogTitle).e(this.mDialogIcon).p(this.mPositiveButtonText, this).k(this.mNegativeButtonText, this);
        View viewS2 = s2(requireContext());
        if (viewS2 != null) {
            r2(viewS2);
            aVarK.setView(viewS2);
        } else {
            aVarK.i(this.mDialogMessage);
        }
        u2(aVarK);
        androidx.appcompat.app.c cVarCreate = aVarK.create();
        if (q2()) {
            v2(cVarCreate);
        }
        return cVarCreate;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        t2(this.mWhichButtonClicked == -1);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.mDialogTitle);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.mPositiveButtonText);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.mNegativeButtonText);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.mDialogMessage);
        bundle.putInt("PreferenceDialogFragment.layout", this.mDialogLayoutRes);
        BitmapDrawable bitmapDrawable = this.mDialogIcon;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    public DialogPreference p2() {
        if (this.mPreference == null) {
            this.mPreference = (DialogPreference) getTargetFragment().r0(requireArguments().getString("key"));
        }
        return this.mPreference;
    }

    protected boolean q2() {
        return false;
    }

    protected void r2(View view) {
        int i;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.mDialogMessage;
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i = 0;
            }
            if (viewFindViewById.getVisibility() != i) {
                viewFindViewById.setVisibility(i);
            }
        }
    }

    protected View s2(Context context) {
        int i = this.mDialogLayoutRes;
        if (i == 0) {
            return null;
        }
        return getLayoutInflater().inflate(i, (ViewGroup) null);
    }

    public abstract void t2(boolean z);

    protected void u2(androidx.appcompat.app.c.a aVar) {
    }

    protected void w2() {
    }
}
