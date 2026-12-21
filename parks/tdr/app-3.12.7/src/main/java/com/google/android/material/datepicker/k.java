package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: MaterialTextInputPicker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class k<S> extends p<S> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d<S> f30985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.material.datepicker.a f30986d;

    /* JADX INFO: compiled from: MaterialTextInputPicker.java */
    class a extends o<S> {
        a() {
        }

        @Override // com.google.android.material.datepicker.o
        public void a(S s10) {
            Iterator<o<S>> it = k.this.f31009a.iterator();
            while (it.hasNext()) {
                it.next().a(s10);
            }
        }
    }

    static <T> k<T> v(d<T> dVar, int i10, com.google.android.material.datepicker.a aVar) {
        k<T> kVar = new k<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        kVar.setArguments(bundle);
        return kVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f30984b = bundle.getInt("THEME_RES_ID_KEY");
        this.f30985c = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f30986d = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f30985c.M(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f30984b)), viewGroup, bundle, this.f30986d, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f30984b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f30985c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f30986d);
    }
}
