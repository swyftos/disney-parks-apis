package com.disney.wdpro.mstemplate.bean;

import com.disney.wdpro.mstemplate.adapter.TimelineDataParserAdapter;
import com.disney.wdpro.mstemplate.engine.util.DeepCopyUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamPosition2D implements Serializable, TimelineDataParserAdapter {
    public float x;
    public float y;

    public MeicamPosition2D(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MeicamPosition2D m2388clone() {
        return (MeicamPosition2D) DeepCopyUtil.deepClone(this);
    }
}
