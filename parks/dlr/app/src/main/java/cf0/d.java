package cf0;

import android.view.View;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.ocrResult.OcrResultDotsView;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: classes8.dex */
public class d implements e {
    private OcrResultDotsView b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(wf0.a aVar) {
        this.b.d(aVar);
    }

    @Override // cf0.e
    public void a(DisplayablePointsDetection displayablePointsDetection) {
        if (displayablePointsDetection.c() == sf0.b.OCR_RESULT) {
            this.b.c(displayablePointsDetection);
        }
    }

    @Override // cf0.e
    public View b(RecognizerRunnerView recognizerRunnerView, qf0.b bVar) {
        OcrResultDotsView ocrResultDotsView = new OcrResultDotsView(recognizerRunnerView.getContext(), recognizerRunnerView.getHostScreenOrientation(), recognizerRunnerView.getInitialOrientation());
        this.b = ocrResultDotsView;
        recognizerRunnerView.i(ocrResultDotsView);
        bVar.m(new wf0.b() { // from class: cf0.c
            @Override // wf0.b
            public final void a(wf0.a aVar) {
                this.a.e(aVar);
            }
        });
        return this.b;
    }

    @Override // cf0.e
    public void c(int i) {
        this.b.setHostActivityOrientation(i);
    }

    @Override // cf0.e
    public void clear() {
        this.b.e();
    }
}
