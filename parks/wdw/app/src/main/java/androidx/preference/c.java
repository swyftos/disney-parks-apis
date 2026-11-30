package androidx.preference;

import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes13.dex */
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

    private ListPreference r0() {
        return (ListPreference) h0();
    }

    public static c s0(String str) {
        c cVar = new c();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // androidx.preference.f
    public void m0(boolean z) {
        int i;
        if (!z || (i = this.a) < 0) {
            return;
        }
        String string = this.c[i].toString();
        ListPreference listPreferenceR0 = r0();
        if (listPreferenceR0.c(string)) {
            listPreferenceR0.e1(string);
        }
    }

    @Override // androidx.preference.f
    protected void o0(androidx.appcompat.app.c.a aVar) {
        super.o0(aVar);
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
        ListPreference listPreferenceR0 = r0();
        if (listPreferenceR0.X0() == null || listPreferenceR0.Z0() == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.a = listPreferenceR0.W0(listPreferenceR0.a1());
        this.b = listPreferenceR0.X0();
        this.c = listPreferenceR0.Z0();
    }

    @Override // androidx.preference.f, androidx.fragment.app.l, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.a);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.b);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.c);
    }
}
