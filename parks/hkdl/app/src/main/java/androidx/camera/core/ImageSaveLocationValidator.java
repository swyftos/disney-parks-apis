package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import androidx.camera.core.internal.compat.quirk.DeviceQuirks;
import androidx.camera.core.internal.compat.quirk.HuaweiMediaStoreLocationValidationQuirk;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class ImageSaveLocationValidator {
    private static final String TAG = "SaveLocationValidator";

    private ImageSaveLocationValidator() {
    }

    private static boolean canSaveToFile(File file) {
        try {
            new FileOutputStream(file).close();
            return true;
        } catch (IOException e7) {
            Logger.e(TAG, "Failed to open a write stream to " + file.toString(), e7);
            return false;
        }
    }

    private static boolean canSaveToMediaStore(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        try {
            Uri uriInsert = contentResolver.insert(uri, contentValues);
            if (uriInsert == null) {
                return false;
            }
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                boolean z6 = outputStreamOpenOutputStream != null;
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
                try {
                    return z6;
                } catch (IllegalArgumentException e7) {
                    return z6;
                }
            } catch (IOException e8) {
                Logger.e(TAG, "Failed to open a write stream to" + uriInsert.toString(), e8);
                return false;
            } finally {
                try {
                    contentResolver.delete(uriInsert, null, null);
                } catch (IllegalArgumentException e9) {
                    Logger.e(TAG, "Failed to delete inserted row at " + uriInsert.toString(), e9);
                }
            }
        } catch (IllegalArgumentException e10) {
            Logger.e(TAG, "Failed to insert into " + uri.toString(), e10);
            return false;
        }
    }

    private static boolean isSaveToFile(ImageCapture.OutputFileOptions outputFileOptions) {
        return outputFileOptions.getFile() != null;
    }

    private static boolean isSaveToMediaStore(ImageCapture.OutputFileOptions outputFileOptions) {
        return (outputFileOptions.getSaveCollection() == null || outputFileOptions.getContentResolver() == null || outputFileOptions.getContentValues() == null) ? false : true;
    }

    static boolean isValid(ImageCapture.OutputFileOptions outputFileOptions) {
        if (isSaveToFile(outputFileOptions)) {
            return canSaveToFile(outputFileOptions.getFile());
        }
        if (!isSaveToMediaStore(outputFileOptions)) {
            return true;
        }
        HuaweiMediaStoreLocationValidationQuirk huaweiMediaStoreLocationValidationQuirk = (HuaweiMediaStoreLocationValidationQuirk) DeviceQuirks.get(HuaweiMediaStoreLocationValidationQuirk.class);
        return huaweiMediaStoreLocationValidationQuirk != null ? huaweiMediaStoreLocationValidationQuirk.canSaveToMediaStore() : canSaveToMediaStore(outputFileOptions.getContentResolver(), outputFileOptions.getSaveCollection(), outputFileOptions.getContentValues());
    }
}
