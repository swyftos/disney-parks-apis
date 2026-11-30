package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d extends f {
    Set<String> a = new HashSet();
    boolean b;
    CharSequence[] c;
    CharSequence[] d;

    class a implements DialogInterface.OnMultiChoiceClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i, boolean z) {
            if (z) {
                d dVar = d.this;
                dVar.b |= dVar.a.add(dVar.d[i].toString());
            } else {
                d dVar2 = d.this;
                dVar2.b |= dVar2.a.remove(dVar2.d[i].toString());
            }
        }
    }

    private MultiSelectListPreference x2() {
        return (MultiSelectListPreference) p2();
    }

    public static d y2(String str) {
        d dVar = new d();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        dVar.setArguments(bundle);
        return dVar;
    }

    @Override // androidx.preference.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.a.clear();
            this.a.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.b = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.c = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.d = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreferenceX2 = x2();
        if (multiSelectListPreferenceX2.U0() == null || multiSelectListPreferenceX2.V0() == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.a.clear();
        this.a.addAll(multiSelectListPreferenceX2.W0());
        this.b = false;
        this.c = multiSelectListPreferenceX2.U0();
        this.d = multiSelectListPreferenceX2.V0();
    }

    @Override // androidx.preference.f
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.a));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.b);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.c);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.d);
    }

    @Override // androidx.preference.f
    public void t2(boolean z) {
        if (z && this.b) {
            MultiSelectListPreference multiSelectListPreferenceX2 = x2();
            if (multiSelectListPreferenceX2.c(this.a)) {
                multiSelectListPreferenceX2.X0(this.a);
            }
        }
        this.b = false;
    }

    @Override // androidx.preference.f
    protected void u2(androidx.appcompat.app.c.a aVar) {
        super.u2(aVar);
        int length = this.d.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = this.a.contains(this.d[i].toString());
        }
        aVar.j(this.c, zArr, new a());
    }
}
