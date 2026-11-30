package androidx.camera.view.video;

import android.location.Location;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@ExperimentalVideo
public abstract class Metadata {

    public static abstract class Builder {
        Builder() {
        }

        public abstract Metadata build();

        public abstract Builder setLocation(Location location);
    }

    Metadata() {
    }

    public static Builder builder() {
        return new AutoValue_Metadata.Builder();
    }

    public abstract Location getLocation();
}
