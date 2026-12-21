package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.p;

/* JADX INFO: compiled from: BottomSheetDialogFragment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b extends p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f30689q;

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        if (this.f30689q) {
            super.x();
        } else {
            super.w();
        }
    }

    private void O(BottomSheetBehavior<?> bottomSheetBehavior, boolean z10) {
        this.f30689q = z10;
        if (bottomSheetBehavior.j0() == 5) {
            N();
            return;
        }
        if (z() instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) z()).p();
        }
        bottomSheetBehavior.W(new C0293b());
        bottomSheetBehavior.H0(5);
    }

    private boolean Q(boolean z10) {
        Dialog dialogZ = z();
        if (!(dialogZ instanceof com.google.android.material.bottomsheet.a)) {
            return false;
        }
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogZ;
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorN = aVar.n();
        if (!bottomSheetBehaviorN.n0() || !aVar.o()) {
            return false;
        }
        O(bottomSheetBehaviorN, z10);
        return true;
    }

    @Override // androidx.appcompat.app.p, androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public Dialog C(Bundle bundle) {
        return new com.google.android.material.bottomsheet.a(getContext(), A());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o
    public void w() {
        if (Q(false)) {
            return;
        }
        super.w();
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomSheetDialogFragment.java */
    private class C0293b extends BottomSheetBehavior.f {
        private C0293b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            if (i10 == 5) {
                b.this.N();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
        }
    }
}
