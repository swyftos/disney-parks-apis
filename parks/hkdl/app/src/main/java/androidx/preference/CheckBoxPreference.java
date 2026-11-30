package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class CheckBoxPreference extends TwoStatePreference {
    private final a f;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (CheckBoxPreference.this.c(Boolean.valueOf(z))) {
                CheckBoxPreference.this.J0(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void P0(View view) {
        boolean z = view instanceof CompoundButton;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.a);
        }
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f);
        }
    }

    private void Q0(View view) {
        if (((AccessibilityManager) l().getSystemService("accessibility")).isEnabled()) {
            P0(view.findViewById(R.id.checkbox));
            N0(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    public void S(l lVar) {
        super.S(lVar);
        P0(lVar.f(R.id.checkbox));
        O0(lVar);
    }

    @Override // androidx.preference.Preference
    protected void e0(View view) {
        super.e0(view);
        Q0(view);
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.c, i, i2);
        M0(h4.l.m(typedArrayObtainStyledAttributes, s.i, s.d));
        L0(h4.l.m(typedArrayObtainStyledAttributes, s.h, s.e));
        K0(h4.l.b(typedArrayObtainStyledAttributes, s.g, s.f, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h4.l.a(context, m.a, R.attr.checkBoxPreferenceStyle));
    }
}
