package com.disney.wdpro.mstemplate.bean;

import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamMaskInfo implements Serializable, TimelineDataParserAdapter {
    private float featherWidth;
    private MeicamMaskRegionInfo maskRegionInfo;
    private boolean revert;

    public float getFeatherWidth() {
        return this.featherWidth;
    }

    public MeicamMaskRegionInfo getMaskRegionInfo() {
        return this.maskRegionInfo;
    }

    public boolean isRevert() {
        return this.revert;
    }
}
