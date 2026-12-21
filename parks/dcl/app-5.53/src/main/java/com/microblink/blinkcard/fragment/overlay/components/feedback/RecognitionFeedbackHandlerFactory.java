package com.microblink.blinkcard.fragment.overlay.components.feedback;

import com.microblink.blinkcard.uisettings.options.OcrResultDisplayMode;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RecognitionFeedbackHandlerFactory {

    /* JADX INFO: renamed from: com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandlerFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: line */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] llIIlIlIIl;

        static {
            int[] iArr = new int[OcrResultDisplayMode.values().length];
            llIIlIlIIl = iArr;
            try {
                iArr[OcrResultDisplayMode.STATIC_CHARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                llIIlIlIIl[OcrResultDisplayMode.ANIMATED_DOTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                llIIlIlIIl[OcrResultDisplayMode.NOTHING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static RecognitionFeedbackHandler create(OcrResultDisplayMode ocrResultDisplayMode) {
        int i = AnonymousClass1.llIIlIlIIl[ocrResultDisplayMode.ordinal()];
        if (i != 1) {
            return i != 2 ? RecognitionFeedbackHandler.EMPTY : new OcrDotsFeedbackHandler();
        }
        return new OcrCharsFeedbackHandler();
    }
}
