package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.p;

/* JADX INFO: compiled from: BottomSheetDialogFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b extends p {
    private boolean q;

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        if (this.q) {
            super/*androidx.fragment.app.o*/.x();
        } else {
            super/*androidx.fragment.app.o*/.w();
        }
    }

    private void Q(BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.q = z;
        if (bottomSheetBehavior.j0() == 5) {
            P();
            return;
        }
        if (A() instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) A()).p();
        }
        bottomSheetBehavior.W(new C0059b());
        bottomSheetBehavior.H0(5);
    }

    private boolean R(boolean z) {
        Object objA = A();
        if (!(objA instanceof com.google.android.material.bottomsheet.a)) {
            return false;
        }
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) objA;
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorN = aVar.n();
        if (!bottomSheetBehaviorN.n0() || !aVar.o()) {
            return false;
        }
        Q(bottomSheetBehaviorN, z);
        return true;
    }

    public Dialog C(Bundle bundle) {
        return new com.google.android.material.bottomsheet.a(getContext(), B());
    }

    public void w() {
        if (R(false)) {
            return;
        }
        super/*androidx.fragment.app.o*/.w();
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomSheetDialogFragment.java */
    private class C0059b extends BottomSheetBehavior.f {
        private C0059b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i) {
            if (i == 5) {
                b.this.P();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f) {
        }
    }
}
