package p112x;

import androidx.camera.core.impl.k;
import java.util.List;

/* JADX INFO: compiled from: RequestProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface l0 {

    /* JADX INFO: compiled from: RequestProcessor.java */
    public interface b {
        k getParameters();

        List<Integer> getTargetOutputConfigIds();

        int getTemplateId();
    }

    void a();

    void b();

    int c(b bVar, a aVar);

    int d(List<b> list, a aVar);

    int e(b bVar, a aVar);

    /* JADX INFO: compiled from: RequestProcessor.java */
    public interface a {
        default void onCaptureSequenceAborted(int i5) {
        }

        default void onCaptureCompleted(b bVar, r rVar) {
        }

        default void onCaptureFailed(b bVar, C1449j c1449j) {
        }

        default void onCaptureProgressed(b bVar, r rVar) {
        }

        default void onCaptureSequenceCompleted(int i5, long j5) {
        }

        default void onCaptureBufferLost(b bVar, long j5, int i5) {
        }

        default void onCaptureStarted(b bVar, long j5, long j6) {
        }
    }
}
