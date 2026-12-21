package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.view.viewfinder.quadview.QuadViewPreset;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract /* synthetic */ class IIIlllIIlI {
    public static final /* synthetic */ int[] llIIlIlIIl;

    static {
        int[] iArr = new int[QuadViewPreset.values().length];
        llIIlIlIIl = iArr;
        try {
            iArr[QuadViewPreset.DEFAULT_CORNERS_FROM_PHOTOPAY_ACTIVITY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            llIIlIlIIl[QuadViewPreset.DEFAULT_CORNERS_FROM_BARCODE_SCAN_ACTIVITY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            llIIlIlIIl[QuadViewPreset.DEFAULT_FROM_OCR_LINE_SCAN_ACTIVITY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            llIIlIlIIl[QuadViewPreset.DEFAULT_FROM_OCR_LINE_SCAN_ACTIVITY_WITH_INFO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            llIIlIlIIl[QuadViewPreset.DEFAULT_FROM_DOCUMENT_SCAN_ACTIVITY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            llIIlIlIIl[QuadViewPreset.DEFAULT_DOCUMENT_DETECTION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
