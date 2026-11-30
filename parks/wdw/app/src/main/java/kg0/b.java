package kg0;

import android.view.View;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.ocrResult.OcrResultCharsView;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: classes3.dex */
public class b implements e {
    private OcrResultCharsView b;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(eh0.a aVar) {
        this.b.a(aVar);
    }

    @Override // kg0.e
    public void a(DisplayablePointsDetection displayablePointsDetection) {
    }

    @Override // kg0.e
    public View b(RecognizerRunnerView recognizerRunnerView, yg0.b bVar) {
        this.b = new OcrResultCharsView(recognizerRunnerView.getContext(), null, recognizerRunnerView.getHostScreenOrientation());
        bVar.m(new eh0.b() { // from class: kg0.a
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
        this.b.b();
    }
}
