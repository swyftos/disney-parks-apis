package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    private ListPreference b0() {
        return (ListPreference) R();
    }

    public static c c0(String str) {
        c cVar = new c();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // androidx.preference.f
    public void V(boolean z) {
        int i;
        if (!z || (i = this.a) < 0) {
            return;
        }
        String string = this.c[i].toString();
        ListPreference listPreferenceB0 = b0();
        if (listPreferenceB0.c(string)) {
            listPreferenceB0.c1(string);
        }
    }

    @Override // androidx.preference.f
    protected void X(androidx.appcompat.app.c.a aVar) {
        super.X(aVar);
        aVar.q(this.b, this.a, new a());
        aVar.o((CharSequence) null, (DialogInterface.OnClickListener) null);
    }

    @Override // androidx.preference.f, androidx.fragment.app.l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.a = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.b = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.c = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreferenceB0 = b0();
        if (listPreferenceB0.V0() == null || listPreferenceB0.X0() == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.a = listPreferenceB0.U0(listPreferenceB0.Y0());
        this.b = listPreferenceB0.V0();
        this.c = listPreferenceB0.X0();
    }

    @Override // androidx.preference.f, androidx.fragment.app.l, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.a);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.b);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.c);
    }
}
