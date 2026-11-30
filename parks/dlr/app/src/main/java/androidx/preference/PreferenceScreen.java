package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class PreferenceScreen extends PreferenceGroup {
    private boolean i;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, l4.l.a(context, m.g, R.attr.preferenceScreenStyle));
        this.i = true;
    }

    @Override // androidx.preference.PreferenceGroup
    protected boolean P0() {
        return false;
    }

    @Override // androidx.preference.Preference
    protected void T() {
        j.b bVarG;
        if (q() != null || o() != null || O0() == 0 || (bVarG = A().g()) == null) {
            return;
        }
        bVarG.onNavigateToScreen(this);
    }

    public boolean U0() {
        return this.i;
    }
}
