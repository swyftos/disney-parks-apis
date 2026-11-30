package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import androidx.coroutines.f0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
final class b extends Preference {
    private long a;

    b(Context context, List<Preference> list, long j) {
        super(context);
        K0();
        L0(list);
        this.a = j + 1000000;
    }

    private void K0() {
        v0(p.expand_button);
        r0(n.ic_arrow_down_24dp);
        C0(q.expand_button_title);
        z0(f0.MAX_BIND_PARAMETER_CNT);
    }

    private void L0(List<Preference> list) {
        ArrayList arrayList = new ArrayList();
        CharSequence string = null;
        for (Preference preference : list) {
            CharSequence charSequenceE = preference.E();
            boolean z = preference instanceof PreferenceGroup;
            if (z && !TextUtils.isEmpty(charSequenceE)) {
                arrayList.add((PreferenceGroup) preference);
            }
            if (arrayList.contains(preference.u())) {
                if (z) {
                    arrayList.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequenceE)) {
                string = string == null ? charSequenceE : j().getString(q.summary_collapsed_preference_list, string, charSequenceE);
            }
        }
        A0(string);
    }

    @Override // androidx.preference.Preference
    public void S(l lVar) {
        super.S(lVar);
        lVar.g(false);
    }

    @Override // androidx.preference.Preference
    long p() {
        return this.a;
    }
}
