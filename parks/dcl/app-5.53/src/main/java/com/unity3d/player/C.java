package com.unity3d.player;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class C {
    protected Runnable b;
    protected com.unity3d.player.a.c a = null;
    protected boolean c = true;

    protected C(Runnable runnable) {
        this.b = runnable;
    }

    protected void registerOnBackPressedCallback() {
        if (this.a != null) {
            return;
        }
        this.a = new B(this.b);
    }

    protected void unregisterOnBackPressedCallback() {
        this.a = null;
    }
}
