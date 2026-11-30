package com.snap.camerakit.internal;

import com.looksery.sdk.audio.AudioTrack;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kc2 implements c74 {
    public final /* synthetic */ pm2 a;

    public kc2(pm2 pm2Var) {
        this.a = pm2Var;
    }

    @Override // com.snap.camerakit.internal.c74
    public final void I(boolean z) {
    }

    @Override // com.snap.camerakit.internal.c74
    public final void K(int i, boolean z) {
        if (i == 4) {
            this.a.c.s(false);
            AudioTrack.Client client = this.a.d;
            vc0.d(client);
            client.notifyPlaybackComplete();
        }
    }

    @Override // com.snap.camerakit.internal.c74
    public final void M(ps2 ps2Var, int i) {
        vc0.j(ps2Var, "timeline");
    }

    @Override // com.snap.camerakit.internal.c74
    public final void b() {
    }

    @Override // com.snap.camerakit.internal.c74
    public final void c(int i) {
    }

    @Override // com.snap.camerakit.internal.c74
    public final void d(int i) {
    }

    @Override // com.snap.camerakit.internal.c74
    public final void m(hb3 hb3Var) {
        vc0.j(hb3Var, "playbackParameters");
    }

    @Override // com.snap.camerakit.internal.c74
    public final void r(ct2 ct2Var, by3 by3Var) {
        vc0.j(ct2Var, "trackGroups");
        vc0.j(by3Var, "trackSelections");
    }

    @Override // com.snap.camerakit.internal.c74
    public final void s(lr2 lr2Var) {
        vc0.j(lr2Var, "error");
        fu0.a.d("ExoPlayerAudioTrack", lr2Var, "onPlayerError:", new Object[0]);
    }

    @Override // com.snap.camerakit.internal.c74
    public final void b(int i) {
    }
}
