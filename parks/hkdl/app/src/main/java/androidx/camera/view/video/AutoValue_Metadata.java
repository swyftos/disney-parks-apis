package androidx.camera.view.video;

import android.location.Location;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class AutoValue_Metadata extends Metadata {
    private final Location location;

    static final class Builder extends Metadata.Builder {
        private Location location;

        Builder() {
        }

        @Override // androidx.camera.view.video.Metadata.Builder
        public Metadata build() {
            return new AutoValue_Metadata(this.location);
        }

        @Override // androidx.camera.view.video.Metadata.Builder
        public Metadata.Builder setLocation(Location location) {
            this.location = location;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Metadata)) {
            return false;
        }
        Metadata metadata = (Metadata) obj;
        Location location = this.location;
        if (location == null) {
            return metadata.getLocation() == null;
        }
        return location.equals(metadata.getLocation());
    }

    @Override // androidx.camera.view.video.Metadata
    public Location getLocation() {
        return this.location;
    }

    public int hashCode() {
        Location location = this.location;
        return (location == null ? 0 : location.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "Metadata{location=" + this.location + "}";
    }

    private AutoValue_Metadata(Location location) {
        this.location = location;
    }
}
