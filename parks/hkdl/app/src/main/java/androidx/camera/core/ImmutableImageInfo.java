package androidx.camera.core;

import androidx.camera.core.impl.TagBundle;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
abstract class ImmutableImageInfo implements ImageInfo {
    ImmutableImageInfo() {
    }

    public static ImageInfo create(TagBundle tagBundle, long j6, int i6) {
        return new AutoValue_ImmutableImageInfo(tagBundle, j6, i6);
    }

    @Override // androidx.camera.core.ImageInfo
    public abstract int getRotationDegrees();

    @Override // androidx.camera.core.ImageInfo
    public abstract TagBundle getTagBundle();

    @Override // androidx.camera.core.ImageInfo
    public abstract long getTimestamp();

    @Override // androidx.camera.core.ImageInfo
    public void populateExifData(ExifData.Builder builder) {
        builder.setOrientationDegrees(getRotationDegrees());
    }
}
