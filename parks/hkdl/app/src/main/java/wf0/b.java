package wf0;

import android.view.View;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.ocrResult.OcrResultCharsView;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class b implements e {
    private OcrResultCharsView b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(qg0.a aVar) {
        this.b.a(aVar);
    }

    @Override // wf0.e
    public void a(DisplayablePointsDetection displayablePointsDetection) {
    }

    @Override // wf0.e
    public View b(RecognizerRunnerView recognizerRunnerView, kg0.b bVar) {
        this.b = new OcrResultCharsView(recognizerRunnerView.getContext(), null, recognizerRunnerView.getHostScreenOrientation());
        bVar.m(new qg0.b() { // from class: wf0.a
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
        this.b.b();
    }
}
