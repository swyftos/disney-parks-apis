package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: EndIconDelegate.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextInputLayout f31575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f31576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CheckableImageButton f31577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f31578d;

    e(TextInputLayout textInputLayout, int i10) {
        this.f31575a = textInputLayout;
        this.f31576b = textInputLayout.getContext();
        this.f31577c = textInputLayout.getEndIconView();
        this.f31578d = i10;
    }

    abstract void a();

    boolean b(int i10) {
        return true;
    }

    boolean d() {
        return false;
    }

    void c(boolean z10) {
    }
}
