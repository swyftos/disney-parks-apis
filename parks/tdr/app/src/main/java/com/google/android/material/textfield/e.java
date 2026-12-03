package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: EndIconDelegate.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class e {
    TextInputLayout a;
    Context b;
    CheckableImageButton c;
    final int d;

    e(TextInputLayout textInputLayout, int i) {
        this.a = textInputLayout;
        this.b = textInputLayout.getContext();
        this.c = textInputLayout.getEndIconView();
        this.d = i;
    }

    abstract void a();

    boolean b(int i) {
        return true;
    }

    boolean d() {
        return false;
    }

    void c(boolean z) {
    }
}
