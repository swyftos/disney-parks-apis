package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes13.dex */
public abstract class DialogPreference extends Preference {
    private Drawable mDialogIcon;
    private int mDialogLayoutResId;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence mNegativeButtonText;
    private CharSequence mPositiveButtonText;

    public interface a {
        <T extends Preference> T y(CharSequence charSequence);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.DialogPreference, i, i2);
        String strM = l4.l.m(typedArrayObtainStyledAttributes, s.DialogPreference_dialogTitle, s.DialogPreference_android_dialogTitle);
        this.mDialogTitle = strM;
        if (strM == null) {
            this.mDialogTitle = E();
        }
        this.mDialogMessage = l4.l.m(typedArrayObtainStyledAttributes, s.DialogPreference_dialogMessage, s.DialogPreference_android_dialogMessage);
        this.mDialogIcon = l4.l.c(typedArrayObtainStyledAttributes, s.DialogPreference_dialogIcon, s.DialogPreference_android_dialogIcon);
        this.mPositiveButtonText = l4.l.m(typedArrayObtainStyledAttributes, s.DialogPreference_positiveButtonText, s.DialogPreference_android_positiveButtonText);
        this.mNegativeButtonText = l4.l.m(typedArrayObtainStyledAttributes, s.DialogPreference_negativeButtonText, s.DialogPreference_android_negativeButtonText);
        this.mDialogLayoutResId = l4.l.l(typedArrayObtainStyledAttributes, s.DialogPreference_dialogLayout, s.DialogPreference_android_dialogLayout, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public Drawable K0() {
        return this.mDialogIcon;
    }

    public int L0() {
        return this.mDialogLayoutResId;
    }

    public CharSequence M0() {
        return this.mDialogMessage;
    }

    public CharSequence N0() {
        return this.mDialogTitle;
    }

    public CharSequence O0() {
        return this.mNegativeButtonText;
    }

    public CharSequence P0() {
        return this.mPositiveButtonText;
    }

    public void Q0(Drawable drawable) {
        this.mDialogIcon = drawable;
    }

    public void R0(int i) {
        this.mDialogLayoutResId = i;
    }

    public void S0(int i) {
        T0(j().getString(i));
    }

    @Override // androidx.preference.Preference
    protected void T() {
        A().x(this);
    }

    public void T0(CharSequence charSequence) {
        this.mNegativeButtonText = charSequence;
    }

    public void U0(int i) {
        V0(j().getString(i));
    }

    public void V0(CharSequence charSequence) {
        this.mPositiveButtonText = charSequence;
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, l4.l.a(context, m.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }
}
