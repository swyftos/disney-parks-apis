package com.microblink.blinkcard.fragment.overlay;

import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.secured.llIIllllII;
import com.microblink.blinkcard.view.recognition.DetectionStatus;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public class PingSessionFlowManager {
    private DetectionStatus IlIllIlIIl;
    private Recognizer.Result.State IllIIIllII;
    private final llIIllllII llIIIlllll = llIIllllII.llIIlIlIIl();
    private int llIIlIlIIl;

    public void recordDetectionStatus(DetectionStatus detectionStatus) {
        if (detectionStatus != this.IlIllIlIIl) {
            this.llIIIlllll.llIIlIlIIl("sessionFlow-detectionStatus", Integer.toString(detectionStatus.ordinal()));
        }
        this.IlIllIlIIl = detectionStatus;
    }

    public void recordProcessingStatus(int i) {
        if (i != this.llIIlIlIIl) {
            this.llIIIlllll.llIIlIlIIl("sessionFlow-processingStatus", Integer.toString(i));
        }
        this.llIIlIlIIl = i;
    }

    public void recordResultState(Recognizer.Result.State state) {
        if (state != this.IllIIIllII) {
            this.llIIIlllll.llIIlIlIIl("sessionFlow-recognizerState", Integer.toString(state.ordinal()));
        }
        this.IllIIIllII = state;
    }
}
