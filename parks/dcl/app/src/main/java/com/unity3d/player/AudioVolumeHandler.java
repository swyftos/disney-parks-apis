package com.unity3d.player;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class AudioVolumeHandler implements InterfaceC1544p {
    private C1546q a;

    AudioVolumeHandler(Context context) {
        C1546q c1546q = new C1546q(context);
        this.a = c1546q;
        c1546q.a(this);
    }

    public final void a() {
        this.a.a();
        this.a = null;
    }

    @Override // com.unity3d.player.InterfaceC1544p
    public final native void onAudioVolumeChanged(int i);
}
