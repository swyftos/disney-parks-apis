package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import androidx.coroutines.f0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b extends Preference {
    private long a;

    b(Context context, List<Preference> list, long j) {
        super(context);
        I0();
        J0(list);
        this.a = j + 1000000;
    }

    private void I0() {
        t0(p.a);
        q0(n.a);
        A0(q.b);
        x0(f0.MAX_BIND_PARAMETER_CNT);
    }

    private void J0(List<Preference> list) {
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
                string = string == null ? charSequenceE : l().getString(q.e, string, charSequenceE);
            }
        }
        y0(string);
    }

    @Override // androidx.preference.Preference
    public void S(l lVar) {
        super.S(lVar);
        lVar.j(false);
    }

    @Override // androidx.preference.Preference
    long p() {
        return this.a;
    }
}
