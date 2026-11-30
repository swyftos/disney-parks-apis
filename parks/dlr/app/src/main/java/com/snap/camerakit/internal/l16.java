package com.snap.camerakit.internal;

import android.content.Context;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l16 implements qk0 {
    public final Context a;
    public final LensesComponent.Hints.View b;

    public l16(Context context, LensesComponent.Hints.View view) {
        this.a = context;
        this.b = view;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        qa0 qa0Var = (qa0) obj;
        vc0.j(qa0Var, "model");
        if (qa0Var instanceof m00) {
            this.b.accept(LensesComponent.Hints.View.Model.Hidden.INSTANCE);
            return;
        }
        if (qa0Var instanceof nf) {
            nf nfVar = (nf) qa0Var;
            this.b.accept(new LensesComponent.Hints.View.Model.Displayed(nfVar.a.a, nfVar.b, nfVar.c));
        } else if (qa0Var instanceof l5) {
            l5 l5Var = (l5) qa0Var;
            int identifier = this.a.getResources().getIdentifier(l5Var.a.a, "string", this.a.getPackageName());
            if (identifier == 0) {
                fu0.a.f("DefaultLensHintsView", vd5.a(new StringBuilder("Failed to find translation for hint with ID: ["), l5Var.a.a, ']'), new Object[0]);
                return;
            }
            String string = this.a.getResources().getString(identifier);
            vc0.i(string, "context.resources.getString(stringId)");
            this.b.accept(new LensesComponent.Hints.View.Model.Displayed(l5Var.a.a, string, l5Var.b));
        }
    }
}
