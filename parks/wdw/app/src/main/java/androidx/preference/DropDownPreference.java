package androidx.preference;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

/* JADX INFO: loaded from: classes13.dex */
public class DropDownPreference extends ListPreference {
    private final Context f;
    private final ArrayAdapter g;
    private Spinner h;
    private final AdapterView.OnItemSelectedListener i;

    class a implements AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (i >= 0) {
                String string = DropDownPreference.this.Z0()[i].toString();
                if (string.equals(DropDownPreference.this.a1()) || !DropDownPreference.this.c(string)) {
                    return;
                }
                DropDownPreference.this.e1(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m.dropdownPreferenceStyle);
    }

    private int h1(String str) {
        CharSequence[] charSequenceArrZ0 = Z0();
        if (str == null || charSequenceArrZ0 == null) {
            return -1;
        }
        for (int length = charSequenceArrZ0.length - 1; length >= 0; length--) {
            if (TextUtils.equals(charSequenceArrZ0[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    private void i1() {
        this.g.clear();
        if (X0() != null) {
            for (CharSequence charSequence : X0()) {
                this.g.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    protected void M() {
        super.M();
        ArrayAdapter arrayAdapter = this.g;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    public void S(l lVar) {
        Spinner spinner = (Spinner) lVar.itemView.findViewById(o.spinner);
        this.h = spinner;
        spinner.setAdapter((SpinnerAdapter) this.g);
        this.h.setOnItemSelectedListener(this.i);
        this.h.setSelection(h1(a1()));
        super.S(lVar);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    protected void T() {
        this.h.performClick();
    }

    @Override // androidx.preference.ListPreference
    public void c1(CharSequence[] charSequenceArr) {
        super.c1(charSequenceArr);
        i1();
    }

    @Override // androidx.preference.ListPreference
    public void f1(int i) {
        e1(Z0()[i].toString());
    }

    protected ArrayAdapter g1() {
        return new ArrayAdapter(this.f, R.layout.simple_spinner_dropdown_item);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = new a();
        this.f = context;
        this.g = g1();
        i1();
    }
}
