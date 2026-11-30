package com.disney.wdpro.share_lib;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.hybrid_framework.bridge.BridgeUtil;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001:\u00029:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aJ&\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fJ&\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fJ\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010$\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010%\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\"J&\u0010)\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020,J\u0018\u0010-\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u0005J\u001a\u0010/\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u0005H\u0002J\u001a\u00101\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u0005H\u0002J\u0018\u00103\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\u0006\u00104\u001a\u00020\u0005H\u0002J\u0018\u00105\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u00106\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u00107\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u00108\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/disney/wdpro/share_lib/BaseShare;", "", "<init>", "()V", "notInstalledAppErrorCode", "", "getNotInstalledAppErrorCode", "()I", "imageCompressionErrorCode", "getImageCompressionErrorCode", "maxImageSizeInKB", "getMaxImageSizeInKB", "maxThumbDataSizeInKB", "getMaxThumbDataSizeInKB", "fileProviderName", "", "fileChild", "shareFileName", "compressedShareImage", "imageTypeJpg", "getAppAuthorities", "context", "Landroid/content/Context;", "checkPermission", "", "callback", "Lcom/disney/wdpro/share_lib/BaseShare$CheckPermissionCallback;", "saveImageToGallery", "", "bitmap", "Landroid/graphics/Bitmap;", "title", "description", "imageFile", "Ljava/io/File;", "deleteAllCachedFiles", "saveBitmapToFile", "saveBitmapToUri", "Landroid/net/Uri;", "getFileUri", "file", "compressImageInBackground", "originalBitmap", "sizeInKB", "Lcom/disney/wdpro/share_lib/BaseShare$CompressionCallback;", "handleBitmapCompress", "targetSizeMB", "handleCompressBitmapToFile", "targetSizeKB", "zoomBitmap", "srcBitmap", "checkCompressImageFile", "maxSizeInKB", "formatBitmapToFile", "buildShareBitmapFileDirectory", "hasPermission", "showSettingPermissionDialog", "CompressionCallback", "CheckPermissionCallback", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseShare {
    private final int notInstalledAppErrorCode = 434;
    private final int imageCompressionErrorCode = 433;
    private final int maxImageSizeInKB = BmLocated.HALF_LEFT_TOP;
    private final int maxThumbDataSizeInKB = 500;
    private final String fileProviderName = ".v2.fileprovider";
    private final String fileChild = "share_images";
    private final String shareFileName = "share_image.jpg";
    private final String compressedShareImage = "compressed_share_image";
    private final String imageTypeJpg = FacialPassConstants.PICTURE_FORMAT;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/share_lib/BaseShare$CheckPermissionCallback;", "", "approved", "", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface CheckPermissionCallback {
        void approved();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/share_lib/BaseShare$CompressionCallback;", "", "onCompressionComplete", "", "imageFile", "Ljava/io/File;", "onCompressionError", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface CompressionCallback {
        void onCompressionComplete(File imageFile);

        void onCompressionError();
    }

    private final File buildShareBitmapFileDirectory(Context context) {
        return new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), this.fileChild);
    }

    private final boolean checkCompressImageFile(File imageFile, int maxSizeInKB) {
        return ((double) imageFile.length()) / 1024.0d > ((double) maxSizeInKB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$1(BaseShare baseShare, Context context, CheckPermissionCallback checkPermissionCallback, List list) {
        if (baseShare.hasPermission(context)) {
            checkPermissionCallback.approved();
        } else if (AndPermission.hasAlwaysDeniedPermission(context, (List<String>) list)) {
            baseShare.showSettingPermissionDialog(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void compressImageInBackground$lambda$9(BaseShare baseShare, Context context, Bitmap bitmap, int i, CompressionCallback compressionCallback) throws IOException {
        File bitmapToFile = baseShare.formatBitmapToFile(context, bitmap);
        if (!baseShare.checkCompressImageFile(bitmapToFile, i)) {
            compressionCallback.onCompressionComplete(bitmapToFile);
            return;
        }
        File fileHandleCompressBitmapToFile = baseShare.handleCompressBitmapToFile(bitmap, i);
        if (fileHandleCompressBitmapToFile == null) {
            compressionCallback.onCompressionError();
        } else {
            compressionCallback.onCompressionComplete(fileHandleCompressBitmapToFile);
        }
    }

    private final File formatBitmapToFile(Context context, Bitmap bitmap) {
        File fileBuildShareBitmapFileDirectory = buildShareBitmapFileDirectory(context);
        if (!fileBuildShareBitmapFileDirectory.exists()) {
            fileBuildShareBitmapFileDirectory.mkdirs();
        }
        File file = new File(fileBuildShareBitmapFileDirectory, System.currentTimeMillis() + BridgeUtil.UNDERLINE_STR + this.shareFileName);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            return file;
        }
    }

    private final File handleCompressBitmapToFile(Bitmap bitmap, int targetSizeKB) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 <= i && i3 < 6) {
            i3++;
            int i5 = (i2 + i) / 2;
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i5, byteArrayOutputStream);
            if (byteArrayOutputStream.size() <= targetSizeKB * 1024) {
                i2 = i5 + 5;
                i4 = i5;
            } else {
                i = i5 - 5;
            }
        }
        if (byteArrayOutputStream.size() <= targetSizeKB * 1024) {
            File fileCreateTempFile = File.createTempFile(this.compressedShareImage, this.imageTypeJpg);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i4, fileOutputStream);
                byteArrayOutputStream.close();
                fileOutputStream.close();
                return fileCreateTempFile;
            } catch (IOException e) {
                ExceptionHandler.normal(e).handleException();
                return fileCreateTempFile;
            }
        }
        byteArrayOutputStream.reset();
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
            byteArrayOutputStream.close();
        } catch (IOException e2) {
            ExceptionHandler.normal(e2).handleException();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length);
        Intrinsics.checkNotNull(bitmapDecodeByteArray);
        return zoomBitmap(bitmapDecodeByteArray, targetSizeKB);
    }

    private final boolean hasPermission(Context context) {
        return context.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    private final void showSettingPermissionDialog(final Context context) {
        new MulanStyleDialog.Builder(context).setMulanTitle(context.getString(com.disney.wdpro.support.R.string.accessibility_pop_up_title)).setMulanMessage(context.getString(R.string.share_poster_svae_permission_tip)).setMulanCancelable(true).setPositiveButton(context.getString(com.disney.wdpro.support.R.string.mulan_dialog_positive)).setNegativeButton(context.getString(com.disney.wdpro.support.R.string.dialog_cancel)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.share_lib.BaseShare.showSettingPermissionDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                com.disney.wdpro.support.util.Utils.goToSettingPage(context);
            }
        }).show();
    }

    private final File zoomBitmap(Bitmap srcBitmap, int targetSizeKB) throws IOException {
        int i = targetSizeKB * 1024;
        Bitmap bitmapCreateBitmap = srcBitmap;
        while (true) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            bitmapCreateBitmap.compress(compressFormat, 100, byteArrayOutputStream);
            if (byteArrayOutputStream.size() <= i) {
                File fileCreateTempFile = File.createTempFile(this.compressedShareImage, this.imageTypeJpg);
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    bitmapCreateBitmap.compress(compressFormat, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    return fileCreateTempFile;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            }
            float fSqrt = (float) Math.sqrt(i / byteArrayOutputStream.size());
            Matrix matrix = new Matrix();
            matrix.postScale(fSqrt, fSqrt);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
        }
    }

    public final void checkPermission(final Context context, final CheckPermissionCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AndPermission.with(context).permission((String[][]) Arrays.copyOf(new String[][]{AndroidVersionUtil.isTiramisuOrAbove() ? Permission.Group.IMAGE : Permission.Group.STORAGE}, 1)).onGranted(new Action() { // from class: com.disney.wdpro.share_lib.BaseShare$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.support.permission.action.Action
            public final void onAction(List list) {
                callback.approved();
            }
        }).onDenied(new Action() { // from class: com.disney.wdpro.share_lib.BaseShare$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.support.permission.action.Action
            public final void onAction(List list) {
                BaseShare.checkPermission$lambda$1(this.f$0, context, callback, list);
            }
        }).setWithoutPermissionModel(true).start();
    }

    public final void compressImageInBackground(final Context context, final Bitmap originalBitmap, final int sizeInKB, final CompressionCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new Thread(new Runnable() { // from class: com.disney.wdpro.share_lib.BaseShare$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                BaseShare.compressImageInBackground$lambda$9(this.f$0, context, originalBitmap, sizeInKB, callback);
            }
        }).start();
    }

    public final boolean deleteAllCachedFiles(Context context) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(context, "context");
        File fileBuildShareBitmapFileDirectory = buildShareBitmapFileDirectory(context);
        if (!fileBuildShareBitmapFileDirectory.exists() || !fileBuildShareBitmapFileDirectory.isDirectory() || (fileArrListFiles = fileBuildShareBitmapFileDirectory.listFiles()) == null || fileArrListFiles.length == 0) {
            return false;
        }
        Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
        while (it.hasNext()) {
            if (!((File) it.next()).delete()) {
                return false;
            }
        }
        return true;
    }

    public final String getAppAuthorities(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageName() + this.fileProviderName;
    }

    public final Uri getFileUri(Context context, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        Uri uriForFile = FileProvider.getUriForFile(context, getAppAuthorities(context), file);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    public final int getImageCompressionErrorCode() {
        return this.imageCompressionErrorCode;
    }

    protected final int getMaxImageSizeInKB() {
        return this.maxImageSizeInKB;
    }

    protected final int getMaxThumbDataSizeInKB() {
        return this.maxThumbDataSizeInKB;
    }

    public final int getNotInstalledAppErrorCode() {
        return this.notInstalledAppErrorCode;
    }

    public final Bitmap handleBitmapCompress(Bitmap bitmap, int targetSizeMB) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        int i2 = 0;
        int i3 = 0;
        while (i2 <= i) {
            int i4 = (i2 + i) / 2;
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
            if (byteArrayOutputStream.size() <= 1048576 * targetSizeMB) {
                i2 = i4 + 5;
                i3 = i4;
            } else {
                i = i4 - 5;
            }
        }
        byteArrayOutputStream.reset();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return NBSBitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length);
    }

    public final String saveBitmapToFile(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String absolutePath = formatBitmapToFile(context, bitmap).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final Uri saveBitmapToUri(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Uri uriForFile = FileProvider.getUriForFile(context, getAppAuthorities(context), formatBitmapToFile(context, bitmap));
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    public final boolean saveImageToGallery(Context context, Bitmap bitmap, String title, String description) {
        Uri uriInsert;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", title);
        contentValues.put("_display_name", title);
        contentValues.put("description", description);
        contentValues.put("mime_type", "image/jpeg");
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis() / ((long) 1000)));
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = null;
        if (contentResolver != null && (uriInsert = contentResolver.insert(contentUri, contentValues)) != null) {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream != null) {
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                        throw th2;
                    }
                }
            }
            uri = uriInsert;
        }
        if (uri == null) {
            return false;
        }
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
        return true;
    }

    public final boolean saveImageToGallery(Context context, File imageFile, String title, String description) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", title);
        contentValues.put("description", description);
        contentValues.put("mime_type", "image/jpeg");
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            return false;
        }
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            try {
                FileInputStream fileInputStream = new FileInputStream(imageFile);
                try {
                    Intrinsics.checkNotNull(outputStreamOpenOutputStream);
                    ByteStreamsKt.copyTo$default(fileInputStream, outputStreamOpenOutputStream, 0, 2, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                    return true;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
