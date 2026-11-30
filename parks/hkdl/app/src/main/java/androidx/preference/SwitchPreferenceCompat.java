package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    private final a f;
    private CharSequence g;
    private CharSequence h;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (SwitchPreferenceCompat.this.c(Boolean.valueOf(z))) {
                SwitchPreferenceCompat.this.J0(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.Z0, i, i2);
        M0(h4.l.m(typedArrayObtainStyledAttributes, s.h1, s.a1));
        L0(h4.l.m(typedArrayObtainStyledAttributes, s.g1, s.b1));
        Q0(h4.l.m(typedArrayObtainStyledAttributes, s.j1, s.d1));
        P0(h4.l.m(typedArrayObtainStyledAttributes, s.i1, s.e1));
        K0(h4.l.b(typedArrayObtainStyledAttributes, s.f1, s.c1, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R0(View view) {
        boolean z = view instanceof SwitchCompat;
        if (z) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.a);
        }
        if (z) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.g);
            switchCompat.setTextOff(this.h);
            switchCompat.setOnCheckedChangeListener(this.f);
        }
    }

    private void S0(View view) {
        if (((AccessibilityManager) l().getSystemService("accessibility")).isEnabled()) {
            R0(view.findViewById(o.f));
            N0(view.findViewById(R.id.summary));
        }
    }

    public void P0(CharSequence charSequence) {
        this.h = charSequence;
        M();
    }

    public void Q0(CharSequence charSequence) {
        this.g = charSequence;
        M();
    }

    @Override // androidx.preference.Preference
    public void S(l lVar) {
        super.S(lVar);
        R0(lVar.f(o.f));
        O0(lVar);
    }

    @Override // androidx.preference.Preference
    protected void e0(View view) {
        super.e0(view);
        S0(view);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m.k);
    }
}
