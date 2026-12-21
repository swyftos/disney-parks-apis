package com.microblink.blinkcard.view.viewfinder.points;

import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.viewfinder.IDetectionView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface IDisplayablePointsView extends IDetectionView {
    void addDisplayablePointsDetection(DisplayablePointsDetection displayablePointsDetection);

    void setDisplayablePointsDetection(DisplayablePointsDetection displayablePointsDetection);
}
