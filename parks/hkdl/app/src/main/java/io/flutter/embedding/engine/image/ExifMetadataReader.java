package io.flutter.embedding.engine.image;

import io.flutter.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class ExifMetadataReader {
    private static final String TAG = "ExifMetadataReader";

    ExifMetadataReader() {
    }

    static void read(byte[] bArr, Metadata metadata) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                metadata.orientation = new k5.a(byteArrayInputStream).m("Orientation", 1);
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
