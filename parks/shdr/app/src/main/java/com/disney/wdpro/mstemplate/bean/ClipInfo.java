package com.disney.wdpro.mstemplate.bean;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ClipInfo<T> extends NvsObject<T> implements Comparable<ClipInfo<?>>, Serializable {
    long inPoint;
    private int index;
    long outPoint;
    private int trackIndex;
    protected String type;
    protected float zValue;

    public ClipInfo(Object obj, String str) {
        super(obj);
        this.index = -1;
        this.trackIndex = -1;
        this.type = str;
    }

    public Object clone() {
        return clone(true);
    }

    public Object clone(boolean z) {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return new Object();
        }
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(ClipInfo clipInfo) {
        if (this.inPoint < clipInfo.getInPoint()) {
            return -1;
        }
        return this.inPoint > clipInfo.getInPoint() ? 1 : 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ClipInfo<?> clipInfo) {
        return compareTo2((ClipInfo) clipInfo);
    }

    public long getInPoint() {
        return this.inPoint;
    }

    public int getIndex() {
        return this.index;
    }

    public long getOutPoint() {
        return this.outPoint;
    }

    public int getTrackIndex() {
        return this.trackIndex;
    }

    public String getType() {
        return this.type;
    }

    public float getZValue() {
        return this.zValue;
    }

    public boolean invalidFloat(float f) {
        return Float.isNaN(f) || Float.isInfinite(f);
    }

    public void setInPoint(long j) {
        this.inPoint = j;
    }

    void setIndex(int i) {
        this.index = i;
    }

    public void setOutPoint(long j) {
        this.outPoint = j;
    }

    void setTrackIndex(int i) {
        this.trackIndex = i;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setZValue(float f) {
        this.zValue = f;
    }
}
