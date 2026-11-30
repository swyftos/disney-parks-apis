package androidx.camera.core;

import android.content.ContentValues;
import android.net.Uri;
import androidx.camera.core.impl.utils.Exif;
import androidx.camera.core.internal.compat.workaround.ExifRotationAvailability;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class ImageSaver implements Runnable {
    private static final int COPY_BUFFER_SIZE = 1024;
    private static final int NOT_PENDING = 0;
    private static final int PENDING = 1;
    private static final String TAG = "ImageSaver";
    private static final String TEMP_FILE_PREFIX = "CameraX";
    private static final String TEMP_FILE_SUFFIX = ".tmp";
    private final OnImageSavedCallback mCallback;
    private final ImageProxy mImage;
    private final int mOrientation;
    private final ImageCapture.OutputFileOptions mOutputFileOptions;
    private final Executor mSequentialIoExecutor;
    private final Executor mUserCallbackExecutor;

    /* JADX INFO: renamed from: androidx.camera.core.ImageSaver$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType;

        static {
            int[] iArr = new int[ImageUtil.CodecFailedException.FailureType.values().length];
            $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType = iArr;
            try {
                iArr[ImageUtil.CodecFailedException.FailureType.ENCODE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.DECODE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface OnImageSavedCallback {
        void onError(SaveError saveError, String str, Throwable th);

        void onImageSaved(ImageCapture.OutputFileResults outputFileResults);
    }

    public enum SaveError {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    ImageSaver(ImageProxy imageProxy, ImageCapture.OutputFileOptions outputFileOptions, int i6, Executor executor, Executor executor2, OnImageSavedCallback onImageSavedCallback) {
        this.mImage = imageProxy;
        this.mOutputFileOptions = outputFileOptions;
        this.mOrientation = i6;
        this.mCallback = onImageSavedCallback;
        this.mUserCallbackExecutor = executor;
        this.mSequentialIoExecutor = executor2;
    }

    private void copyTempFileToOutputStream(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[COPY_BUFFER_SIZE];
            while (true) {
                int i6 = fileInputStream.read(bArr);
                if (i6 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i6);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private boolean copyTempFileToUri(File file, Uri uri) throws IOException {
        OutputStream outputStreamOpenOutputStream = this.mOutputFileOptions.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream == null) {
            if (outputStreamOpenOutputStream != null) {
                outputStreamOpenOutputStream.close();
            }
            return false;
        }
        try {
            copyTempFileToOutputStream(file, outputStreamOpenOutputStream);
            outputStreamOpenOutputStream.close();
            return true;
        } catch (Throwable th) {
            try {
                outputStreamOpenOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private boolean isSaveToFile() {
        return this.mOutputFileOptions.getFile() != null;
    }

    private boolean isSaveToMediaStore() {
        return (this.mOutputFileOptions.getSaveCollection() == null || this.mOutputFileOptions.getContentResolver() == null || this.mOutputFileOptions.getContentValues() == null) ? false : true;
    }

    private boolean isSaveToOutputStream() {
        return this.mOutputFileOptions.getOutputStream() != null;
    }

    private void postError(final SaveError saveError, final String str, final Throwable th) {
        try {
            this.mUserCallbackExecutor.execute(new Runnable() { // from class: androidx.camera.core.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2242a.mCallback.onError(saveError, str, th);
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.e(TAG, "Application executor rejected executing OnImageSavedCallback.onError callback. Skipping.");
        }
    }

    private void postSuccess(final Uri uri) {
        try {
            this.mUserCallbackExecutor.execute(new Runnable() { // from class: androidx.camera.core.u0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2256a.mCallback.onImageSaved(new ImageCapture.OutputFileResults(uri));
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.e(TAG, "Application executor rejected executing OnImageSavedCallback.onImageSaved callback. Skipping.");
        }
    }

    private File saveImageToTempFile() {
        SaveError saveError;
        String str;
        Throwable th;
        try {
            File fileCreateTempFile = File.createTempFile(TEMP_FILE_PREFIX, TEMP_FILE_SUFFIX);
            try {
                try {
                    ImageProxy imageProxy = this.mImage;
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            fileOutputStream.write(ImageUtil.imageToJpegByteArray(this.mImage));
                            Exif exifCreateFromFile = Exif.createFromFile(fileCreateTempFile);
                            exifCreateFromFile.attachTimestamp();
                            if (new ExifRotationAvailability().shouldUseExifOrientation(this.mImage)) {
                                ByteBuffer buffer = this.mImage.getPlanes()[0].getBuffer();
                                buffer.rewind();
                                byte[] bArr = new byte[buffer.capacity()];
                                buffer.get(bArr);
                                exifCreateFromFile.setOrientation(Exif.createFromInputStream(new ByteArrayInputStream(bArr)).getOrientation());
                            } else {
                                exifCreateFromFile.rotate(this.mOrientation);
                            }
                            ImageCapture.Metadata metadata = this.mOutputFileOptions.getMetadata();
                            if (metadata.isReversedHorizontal()) {
                                exifCreateFromFile.flipHorizontally();
                            }
                            if (metadata.isReversedVertical()) {
                                exifCreateFromFile.flipVertically();
                            }
                            if (metadata.getLocation() != null) {
                                exifCreateFromFile.attachLocation(this.mOutputFileOptions.getMetadata().getLocation());
                            }
                            exifCreateFromFile.save();
                            fileOutputStream.close();
                            if (imageProxy != null) {
                                imageProxy.close();
                            }
                            th = null;
                            saveError = null;
                            str = null;
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        if (imageProxy != null) {
                            try {
                                imageProxy.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                        }
                        throw th4;
                    }
                } catch (ImageUtil.CodecFailedException e7) {
                    int i6 = AnonymousClass1.$SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[e7.getFailureType().ordinal()];
                    if (i6 == 1) {
                        saveError = SaveError.ENCODE_FAILED;
                        str = "Failed to encode mImage";
                    } else if (i6 != 2) {
                        saveError = SaveError.UNKNOWN;
                        str = "Failed to transcode mImage";
                    } else {
                        saveError = SaveError.CROP_FAILED;
                        str = "Failed to crop mImage";
                    }
                }
            } catch (IOException | IllegalArgumentException e8) {
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e8;
            }
            if (saveError == null) {
                th = e7;
                th = e7;
                th = e7;
                return fileCreateTempFile;
            }
            th = e7;
            th = e7;
            th = e7;
            postError(saveError, str, th);
            fileCreateTempFile.delete();
            return null;
        } catch (IOException e9) {
            postError(SaveError.FILE_IO_FAILED, "Failed to create temp file", e9);
            return null;
        }
    }

    private void setContentValuePending(ContentValues contentValues, int i6) {
        contentValues.put("is_pending", Integer.valueOf(i6));
    }

    private void setUriNotPending(Uri uri) {
        ContentValues contentValues = new ContentValues();
        setContentValuePending(contentValues, 0);
        this.mOutputFileOptions.getContentResolver().update(uri, contentValues, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void copyTempFileToDestination(File file) {
        Uri uriInsert;
        SaveError saveError;
        String str;
        t4.j.j(file);
        Throwable e7 = null;
        try {
            try {
                if (isSaveToMediaStore()) {
                    ContentValues contentValues = this.mOutputFileOptions.getContentValues() != null ? new ContentValues(this.mOutputFileOptions.getContentValues()) : new ContentValues();
                    setContentValuePending(contentValues, 1);
                    uriInsert = this.mOutputFileOptions.getContentResolver().insert(this.mOutputFileOptions.getSaveCollection(), contentValues);
                    try {
                        if (uriInsert == null) {
                            saveError = SaveError.FILE_IO_FAILED;
                            str = "Failed to insert URI.";
                        } else {
                            if (copyTempFileToUri(file, uriInsert)) {
                                saveError = null;
                                str = null;
                            } else {
                                saveError = SaveError.FILE_IO_FAILED;
                                str = "Failed to save to URI.";
                            }
                            setUriNotPending(uriInsert);
                        }
                    } catch (IOException | IllegalArgumentException e8) {
                        e7 = e8;
                        saveError = SaveError.FILE_IO_FAILED;
                        str = "Failed to write destination file.";
                    }
                } else {
                    if (isSaveToOutputStream()) {
                        copyTempFileToOutputStream(file, this.mOutputFileOptions.getOutputStream());
                    } else if (isSaveToFile()) {
                        FileOutputStream fileOutputStream = new FileOutputStream(this.mOutputFileOptions.getFile());
                        try {
                            FileLock fileLockLock = fileOutputStream.getChannel().lock();
                            copyTempFileToOutputStream(file, fileOutputStream);
                            fileLockLock.release();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    uriInsert = null;
                    saveError = null;
                    str = null;
                }
            } catch (IOException | IllegalArgumentException e9) {
                uriInsert = null;
                e7 = e9;
            }
            file.delete();
            if (saveError != null) {
                postError(saveError, str, e7);
            } else {
                postSuccess(uriInsert);
            }
        } catch (Throwable th3) {
            file.delete();
            throw th3;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        final File fileSaveImageToTempFile = saveImageToTempFile();
        if (fileSaveImageToTempFile != null) {
            this.mSequentialIoExecutor.execute(new Runnable() { // from class: androidx.camera.core.t0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2251a.copyTempFileToDestination(fileSaveImageToTempFile);
                }
            });
        }
    }
}
