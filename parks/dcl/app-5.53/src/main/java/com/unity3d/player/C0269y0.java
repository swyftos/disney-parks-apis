package com.unity3d.player;

import android.graphics.Rect;

/* JADX INFO: renamed from: com.unity3d.player.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class C0269y0 extends V0 {
    final /* synthetic */ Rect b;
    final /* synthetic */ UnityPlayer c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0269y0(UnityPlayer unityPlayer, Rect rect) {
        super(unityPlayer);
        this.c = unityPlayer;
        this.b = rect;
    }

    @Override // com.unity3d.player.V0
    public final void a() {
        UnityPlayer unityPlayer = this.c;
        Rect rect = this.b;
        unityPlayer.nativeSetInputArea(rect.left, rect.top, rect.right, rect.bottom);
    }
}
