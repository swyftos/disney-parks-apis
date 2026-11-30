package androidx.camera.core.impl;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface RequestProcessor {

    public interface Callback {
        default void onCaptureBufferLost(Request request, long j6, int i6) {
        }

        default void onCaptureCompleted(Request request, CameraCaptureResult cameraCaptureResult) {
        }

        default void onCaptureFailed(Request request, CameraCaptureFailure cameraCaptureFailure) {
        }

        default void onCaptureProgressed(Request request, CameraCaptureResult cameraCaptureResult) {
        }

        default void onCaptureSequenceAborted(int i6) {
        }

        default void onCaptureSequenceCompleted(int i6, long j6) {
        }

        default void onCaptureStarted(Request request, long j6, long j7) {
        }
    }

    public interface Request {
        Config getParameters();

        List<Integer> getTargetOutputConfigIds();

        int getTemplateId();
    }

    void abortCaptures();

    int setRepeating(Request request, Callback callback);

    void stopRepeating();

    int submit(Request request, Callback callback);

    int submit(List<Request> list, Callback callback);
}
