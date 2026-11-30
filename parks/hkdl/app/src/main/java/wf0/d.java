package wf0;

import android.view.View;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.ocrResult.OcrResultDotsView;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class d implements e {
    private OcrResultDotsView b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(qg0.a aVar) {
        this.b.d(aVar);
    }

    @Override // wf0.e
    public void a(DisplayablePointsDetection displayablePointsDetection) {
        if (displayablePointsDetection.c() == mg0.b.OCR_RESULT) {
            this.b.c(displayablePointsDetection);
        }
    }

    @Override // wf0.e
    public View b(RecognizerRunnerView recognizerRunnerView, kg0.b bVar) {
        OcrResultDotsView ocrResultDotsView = new OcrResultDotsView(recognizerRunnerView.getContext(), recognizerRunnerView.getHostScreenOrientation(), recognizerRunnerView.getInitialOrientation());
        this.b = ocrResultDotsView;
        recognizerRunnerView.i(ocrResultDotsView);
        bVar.m(new qg0.b() { // from class: wf0.c
            @Override // qg0.b
            public final void a(qg0.a aVar) {
                this.a.e(aVar);
            }
        });
        return this.b;
    }

    @Override // wf0.e
    public void c(int i) {
        this.b.setHostActivityOrientation(i);
    }

    @Override // wf0.e
    public void clear() {
        this.b.e();
    }
}
