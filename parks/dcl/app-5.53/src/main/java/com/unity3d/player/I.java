package com.unity3d.player;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class I implements Runnable {
    private IPermissionRequestCallbacks a;
    private String b;
    private int c;
    private boolean d;

    I(IPermissionRequestCallbacks iPermissionRequestCallbacks, String str, int i, boolean z) {
        this.a = iPermissionRequestCallbacks;
        this.b = str;
        this.c = i;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i == -1) {
            this.a.onPermissionDenied(this.b);
        } else if (i == 0) {
            this.a.onPermissionGranted(this.b);
        }
    }
}
