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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
                String string = DropDownPreference.this.X0()[i].toString();
                if (string.equals(DropDownPreference.this.Y0()) || !DropDownPreference.this.c(string)) {
                    return;
                }
                DropDownPreference.this.c1(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m.c);
    }

    private int f1(String str) {
        CharSequence[] charSequenceArrX0 = X0();
        if (str == null || charSequenceArrX0 == null) {
            return -1;
        }
        for (int length = charSequenceArrX0.length - 1; length >= 0; length--) {
            if (TextUtils.equals(charSequenceArrX0[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    private void g1() {
        this.g.clear();
        if (V0() != null) {
            for (CharSequence charSequence : V0()) {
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
        Spinner spinner = (Spinner) lVar.itemView.findViewById(o.e);
        this.h = spinner;
        spinner.setAdapter((SpinnerAdapter) this.g);
        this.h.setOnItemSelectedListener(this.i);
        this.h.setSelection(f1(Y0()));
        super.S(lVar);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    protected void T() {
        this.h.performClick();
    }

    @Override // androidx.preference.ListPreference
    public void a1(CharSequence[] charSequenceArr) {
        super.a1(charSequenceArr);
        g1();
    }

    @Override // androidx.preference.ListPreference
    public void d1(int i) {
        c1(X0()[i].toString());
    }

    protected ArrayAdapter e1() {
        return new ArrayAdapter(this.f, R.layout.simple_spinner_dropdown_item);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = new a();
        this.f = context;
        this.g = e1();
        g1();
    }
}
