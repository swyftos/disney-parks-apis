package cf0;

import android.view.View;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.ocrResult.OcrResultCharsView;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: classes8.dex */
public class b implements e {
    private OcrResultCharsView b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(wf0.a aVar) {
        this.b.a(aVar);
    }

    @Override // cf0.e
    public void a(DisplayablePointsDetection displayablePointsDetection) {
    }

    @Override // cf0.e
    public View b(RecognizerRunnerView recognizerRunnerView, qf0.b bVar) {
        this.b = new OcrResultCharsView(recognizerRunnerView.getContext(), null, recognizerRunnerView.getHostScreenOrientation());
        bVar.m(new wf0.b() { // from class: cf0.a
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
        this.b.b();
    }
}
