package kg0;

import android.view.View;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.ocrResult.OcrResultDotsView;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: classes3.dex */
public class d implements e {
    private OcrResultDotsView b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(eh0.a aVar) {
        this.b.d(aVar);
    }

    @Override // kg0.e
    public void a(DisplayablePointsDetection displayablePointsDetection) {
        if (displayablePointsDetection.c() == ah0.b.OCR_RESULT) {
            this.b.c(displayablePointsDetection);
        }
    }

    @Override // kg0.e
    public View b(RecognizerRunnerView recognizerRunnerView, yg0.b bVar) {
        OcrResultDotsView ocrResultDotsView = new OcrResultDotsView(recognizerRunnerView.getContext(), recognizerRunnerView.getHostScreenOrientation(), recognizerRunnerView.getInitialOrientation());
        this.b = ocrResultDotsView;
        recognizerRunnerView.i(ocrResultDotsView);
        bVar.m(new eh0.b() { // from class: kg0.c
            @Override // eh0.b
            public final void a(eh0.a aVar) {
                this.a.e(aVar);
            }
        });
        return this.b;
    }

    @Override // kg0.e
    public void c(int i) {
        this.b.setHostActivityOrientation(i);
    }

    @Override // kg0.e
    public void clear() {
        this.b.e();
    }
}
