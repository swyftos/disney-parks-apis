package com.disney.wdpro.mstemplate.bean;

import com.meicam.sdk.NvsObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class TrackInfo<T extends com.meicam.sdk.NvsObject> extends NvsObject<T> implements Cloneable {
    private int index;
    private boolean show;
    private String type;
    private float volume;
    private float zValue;

    public TrackInfo(com.meicam.sdk.NvsObject nvsObject, String str, int i) {
        super(nvsObject);
        this.show = true;
        this.volume = 1.0f;
        this.type = str;
        this.index = i;
    }

    public int getIndex() {
        return this.index;
    }

    public String getType() {
        return this.type;
    }

    public float getVolume() {
        return this.volume;
    }

    public float getzValue() {
        return this.zValue;
    }

    public boolean isShow() {
        return this.show;
    }

    public void setShow(boolean z) {
        this.show = z;
    }

    public void setVolume(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        this.volume = f;
    }

    public void setZValue(float f) {
        this.zValue = f;
    }
}
