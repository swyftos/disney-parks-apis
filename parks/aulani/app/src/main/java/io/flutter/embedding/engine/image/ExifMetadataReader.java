package io.flutter.embedding.engine.image;

import androidx.exifinterface.media.ExifInterface;
import io.flutter.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class ExifMetadataReader {
    private static final String TAG = "ExifMetadataReader";

    ExifMetadataReader() {
    }

    static void read(byte[] bArr, Metadata metadata) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                metadata.orientation = new ExifInterface(byteArrayInputStream).getAttributeInt("Orientation", 1);
                byteArrayInputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            Log.e(TAG, "Failed to read EXIF metadata", e);
        }
    }
}
