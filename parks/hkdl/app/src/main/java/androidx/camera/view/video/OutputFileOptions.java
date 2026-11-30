package androidx.camera.view.video;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.camera.core.VideoCapture;
import java.io.File;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@ExperimentalVideo
public abstract class OutputFileOptions {
    private static final Metadata EMPTY_METADATA = Metadata.builder().build();

    public static abstract class Builder {
        Builder() {
        }

        public abstract OutputFileOptions build();

        abstract Builder setContentResolver(ContentResolver contentResolver);

        abstract Builder setContentValues(ContentValues contentValues);

        abstract Builder setFile(File file);

        abstract Builder setFileDescriptor(ParcelFileDescriptor parcelFileDescriptor);

        public abstract Builder setMetadata(Metadata metadata);

        abstract Builder setSaveCollection(Uri uri);
    }

    OutputFileOptions() {
    }

    public static Builder builder(File file) {
        return new AutoValue_OutputFileOptions.Builder().setMetadata(EMPTY_METADATA).setFile(file);
    }

    private boolean isSavingToFile() {
        return getFile() != null;
    }

    private boolean isSavingToFileDescriptor() {
        return getFileDescriptor() != null;
    }

    private boolean isSavingToMediaStore() {
        return (getSaveCollection() == null || getContentResolver() == null || getContentValues() == null) ? false : true;
    }

    abstract ContentResolver getContentResolver();

    abstract ContentValues getContentValues();

    abstract File getFile();

    abstract ParcelFileDescriptor getFileDescriptor();

    public abstract Metadata getMetadata();

    abstract Uri getSaveCollection();

    public VideoCapture.OutputFileOptions toVideoCaptureOutputFileOptions() {
        VideoCapture.OutputFileOptions.Builder builder;
        if (isSavingToFile()) {
            builder = new VideoCapture.OutputFileOptions.Builder((File) j.j(getFile()));
        } else if (isSavingToFileDescriptor()) {
            builder = new VideoCapture.OutputFileOptions.Builder(((ParcelFileDescriptor) j.j(getFileDescriptor())).getFileDescriptor());
        } else {
            j.l(isSavingToMediaStore());
            builder = new VideoCapture.OutputFileOptions.Builder((ContentResolver) j.j(getContentResolver()), (Uri) j.j(getSaveCollection()), (ContentValues) j.j(getContentValues()));
        }
        VideoCapture.Metadata metadata = new VideoCapture.Metadata();
        metadata.location = getMetadata().getLocation();
        builder.setMetadata(metadata);
        return builder.build();
    }

    public static Builder builder(ParcelFileDescriptor parcelFileDescriptor) {
        j.b(true, "Using a ParcelFileDescriptor to record a video is only supported for Android 8.0 or above.");
        return new AutoValue_OutputFileOptions.Builder().setMetadata(EMPTY_METADATA).setFileDescriptor(parcelFileDescriptor);
    }

    public static Builder builder(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        return new AutoValue_OutputFileOptions.Builder().setMetadata(EMPTY_METADATA).setContentResolver(contentResolver).setSaveCollection(uri).setContentValues(contentValues);
    }
}
