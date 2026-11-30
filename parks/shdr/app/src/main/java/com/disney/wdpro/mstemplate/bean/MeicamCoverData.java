package com.disney.wdpro.mstemplate.bean;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MeicamCoverData implements Serializable, Cloneable {
    private long coverPoint;
    private String filePath;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MeicamCoverData m2382clone() {
        try {
            return (MeicamCoverData) super.clone();
        } catch (Exception unused) {
            return new MeicamCoverData();
        }
    }

    public long getCoverPoint() {
        return this.coverPoint;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setCoverPoint(long j) {
        this.coverPoint = j;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }
}
