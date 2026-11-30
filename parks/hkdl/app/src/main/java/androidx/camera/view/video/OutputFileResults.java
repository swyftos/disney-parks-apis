package androidx.camera.view.video;

import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@ExperimentalVideo
public abstract class OutputFileResults {
    OutputFileResults() {
    }

    public static OutputFileResults create(Uri uri) {
        return new AutoValue_OutputFileResults(uri);
    }

    public abstract Uri getSavedUri();
}
