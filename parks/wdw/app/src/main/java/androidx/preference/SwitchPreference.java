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

/* JADX INFO: loaded from: classes13.dex */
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
                SwitchPreference.this.L0(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.SwitchPreference, i, i2);
        O0(l4.l.m(typedArrayObtainStyledAttributes, s.SwitchPreference_summaryOn, s.SwitchPreference_android_summaryOn));
        N0(l4.l.m(typedArrayObtainStyledAttributes, s.SwitchPreference_summaryOff, s.SwitchPreference_android_summaryOff));
        S0(l4.l.m(typedArrayObtainStyledAttributes, s.SwitchPreference_switchTextOn, s.SwitchPreference_android_switchTextOn));
        R0(l4.l.m(typedArrayObtainStyledAttributes, s.SwitchPreference_switchTextOff, s.SwitchPreference_android_switchTextOff));
        M0(l4.l.b(typedArrayObtainStyledAttributes, s.SwitchPreference_disableDependentsState, s.SwitchPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void T0(View view) {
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

    private void U0(View view) {
        if (((AccessibilityManager) j().getSystemService("accessibility")).isEnabled()) {
            T0(view.findViewById(R.id.switch_widget));
            P0(view.findViewById(R.id.summary));
        }
    }

    public void R0(CharSequence charSequence) {
        this.h = charSequence;
        M();
    }

    @Override // androidx.preference.Preference
    public void S(l lVar) {
        super.S(lVar);
        T0(lVar.c(R.id.switch_widget));
        Q0(lVar);
    }

    public void S0(CharSequence charSequence) {
        this.g = charSequence;
        M();
    }

    @Override // androidx.preference.Preference
    protected void e0(View view) {
        super.e0(view);
        U0(view);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, l4.l.a(context, m.switchPreferenceStyle, R.attr.switchPreferenceStyle));
    }
}
