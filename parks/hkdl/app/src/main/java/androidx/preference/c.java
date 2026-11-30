package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c extends f {
    int a;
    private CharSequence[] b;
    private CharSequence[] c;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            c cVar = c.this;
            cVar.a = i;
            cVar.onClick(dialogInterface, -1);
            dialogInterface.dismiss();
        }
    }

    private ListPreference x2() {
        return (ListPreference) p2();
    }

    public static c y2(String str) {
        c cVar = new c();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // androidx.preference.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.a = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.b = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.c = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreferenceX2 = x2();
        if (listPreferenceX2.V0() == null || listPreferenceX2.X0() == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.a = listPreferenceX2.U0(listPreferenceX2.Y0());
        this.b = listPreferenceX2.V0();
        this.c = listPreferenceX2.X0();
    }

    @Override // androidx.preference.f
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.a);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.b);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.c);
    }

    @Override // androidx.preference.f
    public void t2(boolean z) {
        int i;
        if (!z || (i = this.a) < 0) {
            return;
        }
        String string = this.c[i].toString();
        ListPreference listPreferenceX2 = x2();
        if (listPreferenceX2.c(string)) {
            listPreferenceX2.c1(string);
        }
    }

    @Override // androidx.preference.f
    protected void u2(androidx.appcompat.app.c.a aVar) {
        super.u2(aVar);
        aVar.r(this.b, this.a, new a());
        aVar.p((CharSequence) null, (DialogInterface.OnClickListener) null);
    }
}
