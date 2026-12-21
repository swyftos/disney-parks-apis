package p300x;

import androidx.camera.core.impl.k;
import java.util.List;

/* JADX INFO: compiled from: RequestProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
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
        default void onCaptureSequenceAborted(int i10) {
        }

        default void onCaptureCompleted(b bVar, r rVar) {
        }

        default void onCaptureFailed(b bVar, C5662j c5662j) {
        }

        default void onCaptureProgressed(b bVar, r rVar) {
        }

        default void onCaptureSequenceCompleted(int i10, long j10) {
        }

        default void onCaptureBufferLost(b bVar, long j10, int i10) {
        }

        default void onCaptureStarted(b bVar, long j10, long j11) {
        }
    }
}
