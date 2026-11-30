package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class DialogPreference extends Preference {
    private Drawable mDialogIcon;
    private int mDialogLayoutResId;
    private CharSequence mDialogMessage;
    private CharSequence mDialogTitle;
    private CharSequence mNegativeButtonText;
    private CharSequence mPositiveButtonText;

    public interface a {
        <T extends Preference> T findPreference(CharSequence charSequence);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.j, i, i2);
        String strM = l4.l.m(typedArrayObtainStyledAttributes, s.t, s.k);
        this.mDialogTitle = strM;
        if (strM == null) {
            this.mDialogTitle = E();
        }
        this.mDialogMessage = l4.l.m(typedArrayObtainStyledAttributes, s.s, s.l);
        this.mDialogIcon = l4.l.c(typedArrayObtainStyledAttributes, s.q, s.m);
        this.mPositiveButtonText = l4.l.m(typedArrayObtainStyledAttributes, s.v, s.n);
        this.mNegativeButtonText = l4.l.m(typedArrayObtainStyledAttributes, s.u, s.o);
        this.mDialogLayoutResId = l4.l.l(typedArrayObtainStyledAttributes, s.r, s.p, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public Drawable I0() {
        return this.mDialogIcon;
    }

    public int J0() {
        return this.mDialogLayoutResId;
    }

    public CharSequence K0() {
        return this.mDialogMessage;
    }

    public CharSequence L0() {
        return this.mDialogTitle;
    }

    public CharSequence M0() {
        return this.mNegativeButtonText;
    }

    public CharSequence N0() {
        return this.mPositiveButtonText;
    }

    public void O0(Drawable drawable) {
        this.mDialogIcon = drawable;
    }

    public void P0(int i) {
        this.mDialogLayoutResId = i;
    }

    public void Q0(int i) {
        R0(j().getString(i));
    }

    public void R0(CharSequence charSequence) {
        this.mNegativeButtonText = charSequence;
    }

    public void S0(int i) {
        T0(j().getString(i));
    }

    @Override // androidx.preference.Preference
    protected void T() {
        A().u(this);
    }

    public void T0(CharSequence charSequence) {
        this.mPositiveButtonText = charSequence;
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, l4.l.a(context, m.b, R.attr.dialogPreferenceStyle));
    }
}
