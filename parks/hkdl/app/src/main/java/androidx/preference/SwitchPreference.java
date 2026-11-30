package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class SwitchPreference extends TwoStatePreference {
    private final a f;
    private CharSequence g;
    private CharSequence h;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (SwitchPreference.this.c(Boolean.valueOf(z))) {
                SwitchPreference.this.J0(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.O0, i, i2);
        M0(h4.l.m(typedArrayObtainStyledAttributes, s.W0, s.P0));
        L0(h4.l.m(typedArrayObtainStyledAttributes, s.V0, s.Q0));
        Q0(h4.l.m(typedArrayObtainStyledAttributes, s.Y0, s.S0));
        P0(h4.l.m(typedArrayObtainStyledAttributes, s.X0, s.T0));
        K0(h4.l.b(typedArrayObtainStyledAttributes, s.U0, s.R0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R0(View view) {
        boolean z = view instanceof Switch;
        if (z) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.a);
        }
        if (z) {
            Switch r4 = (Switch) view;
            r4.setTextOn(this.g);
            r4.setTextOff(this.h);
            r4.setOnCheckedChangeListener(this.f);
        }
    }

    private void S0(View view) {
        if (((AccessibilityManager) l().getSystemService("accessibility")).isEnabled()) {
            R0(view.findViewById(R.id.switch_widget));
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
        R0(lVar.f(R.id.switch_widget));
        O0(lVar);
    }

    @Override // androidx.preference.Preference
    protected void e0(View view) {
        super.e0(view);
        S0(view);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h4.l.a(context, m.l, R.attr.switchPreferenceStyle));
    }
}
