package com.unity3d.player;

import android.content.Context;
import android.widget.EditText;

/* JADX INFO: renamed from: com.unity3d.player.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class C0225c0 extends S {
    U h;

    public C0225c0(Context context, UnityPlayer unityPlayer) {
        super(context, unityPlayer);
    }

    @Override // com.unity3d.player.S
    public final void a(String str, int i, boolean z, boolean z2, boolean z3, boolean z4, String str2, int i2, boolean z5, boolean z6) {
        U u = new U(this.a, this.b);
        this.h = u;
        u.a(this, z5, z6);
        this.h.setOnDismissListener(new Y(this));
        super.a(str, i, z, z2, z3, z4, str2, i2, z5, z6);
        this.b.getViewTreeObserver().addOnGlobalLayoutListener(new Z(this));
        this.c.requestFocus();
        this.h.setOnCancelListener(new DialogInterfaceOnCancelListenerC0221a0(this));
    }

    @Override // com.unity3d.player.S
    public final void a(boolean z) {
        this.d = z;
        this.h.a(z);
    }

    @Override // com.unity3d.player.S
    public final void c() {
        this.h.dismiss();
    }

    @Override // com.unity3d.player.S
    protected EditText createEditText(S s) {
        return new C0223b0(this, this.a, s);
    }

    @Override // com.unity3d.player.S
    public final void e() {
        this.h.show();
    }

    protected void reportSoftInputArea() {
        if (this.h.isShowing()) {
            this.b.reportSoftInputArea(this.h.a());
        }
    }
}
