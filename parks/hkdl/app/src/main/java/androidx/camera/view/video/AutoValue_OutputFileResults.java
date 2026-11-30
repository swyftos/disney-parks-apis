package androidx.camera.view.video;

import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class AutoValue_OutputFileResults extends OutputFileResults {
    private final Uri savedUri;

    AutoValue_OutputFileResults(Uri uri) {
        this.savedUri = uri;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OutputFileResults)) {
            return false;
        }
        OutputFileResults outputFileResults = (OutputFileResults) obj;
        Uri uri = this.savedUri;
        if (uri == null) {
            return outputFileResults.getSavedUri() == null;
        }
        return uri.equals(outputFileResults.getSavedUri());
    }

    @Override // androidx.camera.view.video.OutputFileResults
    public Uri getSavedUri() {
        return this.savedUri;
    }

    public int hashCode() {
        Uri uri = this.savedUri;
        return (uri == null ? 0 : uri.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "OutputFileResults{savedUri=" + this.savedUri + "}";
    }
}
