package com.microblink.blinkcard.view.ocrResult;

import com.microblink.blinkcard.metadata.ocr.DisplayableOcrResult;
import com.microblink.blinkcard.view.viewfinder.IDetectionView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface IOcrResultView extends IDetectionView {
    void addOcrResult(DisplayableOcrResult displayableOcrResult);

    void setOcrResult(DisplayableOcrResult displayableOcrResult);
}
