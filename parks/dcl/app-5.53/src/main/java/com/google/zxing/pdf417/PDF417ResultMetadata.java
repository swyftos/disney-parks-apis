package com.google.zxing.pdf417;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class PDF417ResultMetadata {
    private String fileId;
    private boolean lastSegment;
    private int[] optionalData;
    private int segmentIndex;

    public void setSegmentIndex(int i) {
        this.segmentIndex = i;
    }

    public void setFileId(String str) {
        this.fileId = str;
    }

    public void setOptionalData(int[] iArr) {
        this.optionalData = iArr;
    }

    public void setLastSegment(boolean z) {
        this.lastSegment = z;
    }
}
