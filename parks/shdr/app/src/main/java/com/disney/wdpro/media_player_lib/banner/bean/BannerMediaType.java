package com.disney.wdpro.media_player_lib.banner.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public enum BannerMediaType {
    IMAGE(1),
    VIDEO(2),
    GRAVITY_IMAGE(3),
    CAROUSEL_IMAGE(4);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int code;

    BannerMediaType(int i) {
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }
}
