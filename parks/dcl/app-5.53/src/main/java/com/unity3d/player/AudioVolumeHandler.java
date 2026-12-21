package com.unity3d.player;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class AudioVolumeHandler implements InterfaceC0250p {
    private C0252q a;

    AudioVolumeHandler(Context context) {
        C0252q c0252q = new C0252q(context);
        this.a = c0252q;
        c0252q.a(this);
    }

    public final void a() {
        this.a.a();
        this.a = null;
    }

    @Override // com.unity3d.player.InterfaceC0250p
    public final native void onAudioVolumeChanged(int i);
}
