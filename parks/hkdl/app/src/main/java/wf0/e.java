package wf0;

import android.view.View;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface e {
    public static final e a = new a();

    public class a implements e {
        a() {
        }

        @Override // wf0.e
        public void a(DisplayablePointsDetection displayablePointsDetection) {
        }

        @Override // wf0.e
        public View b(RecognizerRunnerView recognizerRunnerView, kg0.b bVar) {
            return null;
        }

        @Override // wf0.e
        public void c(int i) {
        }

        @Override // wf0.e
        public void clear() {
        }
    }

    void a(DisplayablePointsDetection displayablePointsDetection);

    View b(RecognizerRunnerView recognizerRunnerView, kg0.b bVar);

    void c(int i);

    void clear();
}
