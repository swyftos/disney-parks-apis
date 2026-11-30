package com.unity3d.player;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class AudioVolumeHandler implements InterfaceC0080p {
    private C0082q a;

    AudioVolumeHandler(Context context) {
        C0082q c0082q = new C0082q(context);
        this.a = c0082q;
        c0082q.a(this);
    }

    public final void a() {
        this.a.a();
        this.a = null;
    }

    @Override // com.unity3d.player.InterfaceC0080p
    public final native void onAudioVolumeChanged(int i);
}
