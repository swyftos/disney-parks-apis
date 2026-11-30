package androidx.preference;

import android.R;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a extends f {
    private EditText a;
    private CharSequence b;
    private final Runnable c = new RunnableC0036a();
    private long d = -1;

    /* JADX INFO: renamed from: androidx.preference.a$a, reason: collision with other inner class name */
    class RunnableC0036a implements Runnable {
        RunnableC0036a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f0();
        }
    }

    private EditTextPreference b0() {
        return (EditTextPreference) R();
    }

    private boolean c0() {
        long j = this.d;
        return j != -1 && j + 1000 > SystemClock.currentThreadTimeMillis();
    }

    public static a e0(String str) {
        a aVar = new a();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        aVar.setArguments(bundle);
        return aVar;
    }

    private void g0(boolean z) {
        this.d = z ? SystemClock.currentThreadTimeMillis() : -1L;
    }

    @Override // androidx.preference.f
    protected boolean S() {
        return true;
    }

    @Override // androidx.preference.f
    protected void T(View view) {
        super.T(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.a = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.a.setText(this.b);
        EditText editText2 = this.a;
        editText2.setSelection(editText2.getText().length());
        if (b0().U0() != null) {
            b0().U0().a(this.a);
        }
    }

    @Override // androidx.preference.f
    public void V(boolean z) {
        if (z) {
            String string = this.a.getText().toString();
            EditTextPreference editTextPreferenceB0 = b0();
            if (editTextPreferenceB0.c(string)) {
                editTextPreferenceB0.X0(string);
            }
        }
    }

    @Override // androidx.preference.f
    protected void a0() {
        g0(true);
        f0();
    }

    void f0() {
        if (c0()) {
            EditText editText = this.a;
            if (editText == null || !editText.isFocused()) {
                g0(false);
            } else if (((InputMethodManager) this.a.getContext().getSystemService("input_method")).showSoftInput(this.a, 0)) {
                g0(false);
            } else {
                this.a.removeCallbacks(this.c);
                this.a.postDelayed(this.c, 50L);
            }
        }
    }

    @Override // androidx.preference.f, androidx.fragment.app.l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.b = b0().V0();
        } else {
            this.b = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.f, androidx.fragment.app.l, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.b);
    }
}
