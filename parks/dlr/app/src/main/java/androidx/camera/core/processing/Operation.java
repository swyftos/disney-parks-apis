package androidx.camera.core.processing;

import androidx.camera.core.ImageCaptureException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface Operation<I, O> {
    O apply(I i6) throws ImageCaptureException;
}
