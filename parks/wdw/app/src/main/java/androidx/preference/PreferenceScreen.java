package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes13.dex */
public final class PreferenceScreen extends PreferenceGroup {
    private boolean i;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, l4.l.a(context, m.preferenceScreenStyle, R.attr.preferenceScreenStyle));
        this.i = true;
    }

    @Override // androidx.preference.PreferenceGroup
    protected boolean R0() {
        return false;
    }

    @Override // androidx.preference.Preference
    protected void T() {
        j.b bVarG;
        if (q() != null || o() != null || Q0() == 0 || (bVarG = A().g()) == null) {
            return;
        }
        bVarG.S(this);
    }

    public boolean W0() {
        return this.i;
    }
}
