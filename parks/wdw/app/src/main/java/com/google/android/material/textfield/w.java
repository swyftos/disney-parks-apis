package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: loaded from: classes30.dex */
class w extends r {
    private int e;
    private EditText f;
    private final View.OnClickListener g;

    w(EndCompoundLayout endCompoundLayout, int i) {
        super(endCompoundLayout);
        this.e = qa0.f.design_password_eye;
        this.g = new View.OnClickListener() { // from class: com.google.android.material.textfield.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.v(this.a, view);
            }
        };
        if (i != 0) {
            this.e = i;
        }
    }

    public static /* synthetic */ void v(w wVar, View view) {
        EditText editText = wVar.f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (wVar.w()) {
            wVar.f.setTransformationMethod(null);
        } else {
            wVar.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            wVar.f.setSelection(selectionEnd);
        }
        wVar.r();
    }

    private boolean w() {
        EditText editText = this.f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.r
    void b(CharSequence charSequence, int i, int i2, int i3) {
        r();
    }

    @Override // com.google.android.material.textfield.r
    int c() {
        return qa0.k.password_toggle_content_description;
    }

    @Override // com.google.android.material.textfield.r
    int d() {
        return this.e;
    }

    @Override // com.google.android.material.textfield.r
    View.OnClickListener f() {
        return this.g;
    }

    @Override // com.google.android.material.textfield.r
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.r
    boolean m() {
        return !w();
    }

    @Override // com.google.android.material.textfield.r
    void n(EditText editText) {
        this.f = editText;
        r();
    }

    @Override // com.google.android.material.textfield.r
    void s() {
        if (x(this.f)) {
            this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.r
    void u() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
