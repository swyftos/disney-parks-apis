package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: PickerFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class p<S> extends Fragment {
    protected final LinkedHashSet<o<S>> a = new LinkedHashSet<>();

    p() {
    }

    boolean t(o<S> oVar) {
        return this.a.add(oVar);
    }

    void u() {
        this.a.clear();
    }
}
