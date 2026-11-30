package cf0;

import android.view.View;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: classes8.dex */
public interface e {
    public static final e a = new a();

    public class a implements e {
        a() {
        }

        @Override // cf0.e
        public void a(DisplayablePointsDetection displayablePointsDetection) {
        }

        @Override // cf0.e
        public View b(RecognizerRunnerView recognizerRunnerView, qf0.b bVar) {
            return null;
        }

        @Override // cf0.e
        public void c(int i) {
        }

        @Override // cf0.e
        public void clear() {
        }
    }

    void a(DisplayablePointsDetection displayablePointsDetection);

    View b(RecognizerRunnerView recognizerRunnerView, qf0.b bVar);

    void c(int i);

    void clear();
}
