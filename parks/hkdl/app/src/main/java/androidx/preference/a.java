package androidx.preference;

import android.R;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a extends f {
    private EditText a;
    private CharSequence b;
    private final Runnable c = new RunnableC0029a();
    private long d = -1;

    /* JADX INFO: renamed from: androidx.preference.a$a, reason: collision with other inner class name */
    class RunnableC0029a implements Runnable {
        RunnableC0029a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.A2();
        }
    }

    private void B2(boolean z) {
        this.d = z ? SystemClock.currentThreadTimeMillis() : -1L;
    }

    private EditTextPreference x2() {
        return (EditTextPreference) p2();
    }

    private boolean y2() {
        long j = this.d;
        return j != -1 && j + 1000 > SystemClock.currentThreadTimeMillis();
    }

    public static a z2(String str) {
        a aVar = new a();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        aVar.setArguments(bundle);
        return aVar;
    }

    void A2() {
        if (y2()) {
            EditText editText = this.a;
            if (editText == null || !editText.isFocused()) {
                B2(false);
            } else if (((InputMethodManager) this.a.getContext().getSystemService("input_method")).showSoftInput(this.a, 0)) {
                B2(false);
            } else {
                this.a.removeCallbacks(this.c);
                this.a.postDelayed(this.c, 50L);
            }
        }
    }

    @Override // androidx.preference.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.b = x2().V0();
        } else {
            this.b = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.f
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.b);
    }

    @Override // androidx.preference.f
    protected boolean q2() {
        return true;
    }

    @Override // androidx.preference.f
    protected void r2(View view) {
        super.r2(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.a = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.a.setText(this.b);
        EditText editText2 = this.a;
        editText2.setSelection(editText2.getText().length());
        if (x2().U0() != null) {
            x2().U0().a(this.a);
        }
    }

    @Override // androidx.preference.f
    public void t2(boolean z) {
        if (z) {
            String string = this.a.getText().toString();
            EditTextPreference editTextPreferenceX2 = x2();
            if (editTextPreferenceX2.c(string)) {
                editTextPreferenceX2.X0(string);
            }
        }
    }

    @Override // androidx.preference.f
    protected void w2() {
        B2(true);
        A2();
    }
}
