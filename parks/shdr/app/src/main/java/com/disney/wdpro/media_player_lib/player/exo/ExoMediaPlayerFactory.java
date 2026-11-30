package com.disney.wdpro.media_player_lib.player.exo;

import android.content.Context;
import com.disney.wdpro.media_player_lib.player.PlayerFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ExoMediaPlayerFactory extends PlayerFactory {
    public static ExoMediaPlayerFactory create() {
        return new ExoMediaPlayerFactory();
    }

    @Override // com.disney.wdpro.media_player_lib.player.PlayerFactory
    public ExoMediaPlayer createPlayer(Context context) {
        return new ExoMediaPlayer(context);
    }
}
