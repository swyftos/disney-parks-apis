package com.disney.wdpro.media_player_lib.render;

import android.view.View;
import com.disney.wdpro.media_player_lib.player.AbstractPlayer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface IRenderView {
    void attachToPlayer(AbstractPlayer abstractPlayer);

    View getView();

    void release();

    void setScaleType(int i);

    void setVideoRotation(int i);

    void setVideoSize(int i, int i2);
}
