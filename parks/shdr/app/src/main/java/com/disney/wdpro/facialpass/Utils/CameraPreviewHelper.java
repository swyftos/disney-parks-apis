package com.disney.wdpro.facialpass.Utils;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import com.disney.wdpro.facialpass.camera.SmartCamera;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ.\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0005J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facialpass/Utils/CameraPreviewHelper;", "", "<init>", "()V", "IDCARD_CAMERA_LENS_WIDTH_WEIGHT", "", "IDCARD_CAMERA_LENS_HEIGHT_WEIGHT", "IDCARD_CAMERA_OVERLAY_SCREEN_WIDTH_PROPORTION", "", "IDCARD_CAMERA_OVERLAY_SCREEN_HEIGHT_PROPORTION", "IDCARD_CAMERA_MARGIN_TOP_PROPORTION", "adjustPictureAngle", "Landroid/graphics/Bitmap;", "bitmap", "smartCamera", "Lcom/disney/wdpro/facialpass/camera/SmartCamera;", "createCroppedBitmap", "originalBitmap", "x", "y", UIProperty.width, UIProperty.height, "getCameraDesignLength", "cardType", "widthType", "", "getScreenDesignLength", "getCameraDesignMarginTop", "getFileInfo", "Lcom/disney/wdpro/facialpass/Utils/CameraPreviewHelper$FileInfo;", "uri", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "FileInfo", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CameraPreviewHelper {
    private static final int IDCARD_CAMERA_LENS_HEIGHT_WEIGHT = 5;
    private static final int IDCARD_CAMERA_LENS_WIDTH_WEIGHT = 8;
    private static final float IDCARD_CAMERA_MARGIN_TOP_PROPORTION = 0.213f;
    private static final float IDCARD_CAMERA_OVERLAY_SCREEN_HEIGHT_PROPORTION = 0.348f;
    private static final float IDCARD_CAMERA_OVERLAY_SCREEN_WIDTH_PROPORTION = 0.8f;
    public static final CameraPreviewHelper INSTANCE = new CameraPreviewHelper();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facialpass/Utils/CameraPreviewHelper$FileInfo;", "", "name", "", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getPath", "setPath", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FileInfo {
        private String name;
        private String path;

        public FileInfo(String str, String str2) {
            this.name = str;
            this.path = str2;
        }

        public static /* synthetic */ FileInfo copy$default(FileInfo fileInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileInfo.name;
            }
            if ((i & 2) != 0) {
                str2 = fileInfo.path;
            }
            return fileInfo.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final FileInfo copy(String name, String path) {
            return new FileInfo(name, path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileInfo)) {
                return false;
            }
            FileInfo fileInfo = (FileInfo) other;
            return Intrinsics.areEqual(this.name, fileInfo.name) && Intrinsics.areEqual(this.path, fileInfo.path);
        }

        public final String getName() {
            return this.name;
        }

        public final String getPath() {
            return this.path;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.path;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setPath(String str) {
            this.path = str;
        }

        public String toString() {
            return "FileInfo(name=" + this.name + ", path=" + this.path + ")";
        }
    }

    private CameraPreviewHelper() {
    }

    public final Bitmap adjustPictureAngle(Bitmap bitmap, SmartCamera smartCamera) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Matrix matrix = new Matrix();
        Float fValueOf = smartCamera != null ? Float.valueOf(smartCamera.getPreviewRotationAngle()) : null;
        Intrinsics.checkNotNull(fValueOf);
        float f = 2;
        matrix.setRotate(fValueOf.floatValue(), bitmap.getWidth() / f, bitmap.getHeight() / f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final Bitmap createCroppedBitmap(Bitmap originalBitmap, int x, int y, int width, int height) {
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        try {
            return Bitmap.createBitmap(originalBitmap, x, y, width, height);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid parameters for cropping bitmap", e);
        }
    }

    public final int getCameraDesignLength(int cardType, boolean widthType) {
        if (cardType == 0 || cardType == 1) {
            return widthType ? 8 : 5;
        }
        throw new IllegalArgumentException("Unsupported card type: " + cardType);
    }

    public final float getCameraDesignMarginTop(int cardType) {
        if (cardType == 0 || cardType == 1) {
            return 0.213f;
        }
        throw new IllegalArgumentException("Unsupported card type: " + cardType);
    }

    public final FileInfo getFileInfo(Uri uri, Context context) throws IOException {
        String strSubstringAfterLast$default;
        String str;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    int columnIndex = cursor2.getColumnIndex("_display_name");
                    if (columnIndex >= 0) {
                        strSubstringAfterLast$default = cursor2.getString(columnIndex);
                    } else {
                        String lastPathSegment = uri.getLastPathSegment();
                        if (lastPathSegment == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(lastPathSegment, '/', (String) null, 2, (Object) null)) == null) {
                            strSubstringAfterLast$default = "file_" + System.currentTimeMillis();
                        }
                    }
                } else {
                    strSubstringAfterLast$default = null;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } else {
            strSubstringAfterLast$default = null;
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            if (strSubstringAfterLast$default == null) {
                try {
                    strSubstringAfterLast$default = "file_" + System.currentTimeMillis();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStreamOpenInputStream, th3);
                        throw th4;
                    }
                }
            }
            File file = new File(context.getCacheDir(), strSubstringAfterLast$default);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                String absolutePath = file.getAbsolutePath();
                String name = file.getName();
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                str = absolutePath;
                strSubstringAfterLast$default = name;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(fileOutputStream, th5);
                    throw th6;
                }
            }
        } else {
            str = "";
        }
        return new FileInfo(strSubstringAfterLast$default, new File(str).getParent());
    }

    public final float getScreenDesignLength(int cardType, boolean widthType) {
        if (cardType == 0 || cardType == 1) {
            return widthType ? 0.8f : 0.348f;
        }
        throw new IllegalArgumentException("Unsupported card type: " + cardType);
    }
}
