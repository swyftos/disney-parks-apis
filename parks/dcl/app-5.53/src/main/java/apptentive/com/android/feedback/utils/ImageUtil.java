package apptentive.com.android.feedback.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.util.Size;
import android.webkit.URLUtil;
import androidx.exifinterface.media.ExifInterface;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTag;
import apptentive.com.android.util.LogTags;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ImageUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002J.\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J \u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fJ\"\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/utils/ImageUtil;", "", "()V", "MAX_SENT_IMAGE_EDGE", "", "THUMBNAIL_SIZE", "calculateBitmapScaleFactor", "", "width", "height", "createLightweightScaledBitmap", "Landroid/graphics/Bitmap;", "activity", "Landroid/app/Activity;", "filePath", "", "fileUri", "Landroid/net/Uri;", "orientation", "createScaledBitmapFromLocalImageSource", "inputStream", "Ljava/io/InputStream;", "imageUri", "createTempBitmap", "getImageThumbnailBitmap", "loadAvatar", "imageUrl", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class ImageUtil {
    public static final ImageUtil INSTANCE = new ImageUtil();
    private static final int MAX_SENT_IMAGE_EDGE = 2048;
    private static final int THUMBNAIL_SIZE = 256;

    private ImageUtil() {
    }

    public final synchronized Bitmap createScaledBitmapFromLocalImageSource(Activity activity, InputStream inputStream, String imageUri) throws NullPointerException, FileNotFoundException {
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            Bitmap bitmapCreateTempBitmap = createTempBitmap(activity, imageUri, new ExifInterface(inputStream).getAttributeInt("Orientation", 1));
            if (bitmapCreateTempBitmap == null) {
                return null;
            }
            int width = bitmapCreateTempBitmap.getWidth();
            int height = bitmapCreateTempBitmap.getHeight();
            float fCalculateBitmapScaleFactor = calculateBitmapScaleFactor(width, height);
            if (fCalculateBitmapScaleFactor < 1.0f) {
                int i = (int) (width * fCalculateBitmapScaleFactor);
                int i2 = (int) (fCalculateBitmapScaleFactor * height);
                LogTag logTag = LogTags.UTIL;
                Log.v(logTag, "Scaling image further down to " + i + " x " + i2);
                try {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateTempBitmap, i, i2, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "{\n                Bitmap…ight, true)\n            }");
                    Log.v(logTag, "Final bitmap dimensions: " + bitmapCreateScaledBitmap.getWidth() + " x " + bitmapCreateScaledBitmap.getHeight());
                    bitmapCreateTempBitmap.recycle();
                    bitmapCreateTempBitmap = bitmapCreateScaledBitmap;
                } catch (IllegalArgumentException unused) {
                    throw new IllegalArgumentException("Failed to create scaled bitmap");
                }
            }
            return bitmapCreateTempBitmap;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final Bitmap createTempBitmap(Activity activity, String filePath, int orientation) throws FileNotFoundException {
        if (URLUtil.isContentUrl(filePath)) {
            try {
                return createLightweightScaledBitmap(activity, null, Uri.parse(filePath), orientation);
            } catch (NullPointerException unused) {
                throw new NullPointerException("Failed to create scaled bitmap");
            }
        }
        if (new File(filePath).exists()) {
            try {
                return createLightweightScaledBitmap(activity, filePath, null, orientation);
            } catch (NullPointerException unused2) {
                throw new NullPointerException("Failed to create scaled bitmap");
            }
        }
        throw new FileNotFoundException("Source file does not exist any more");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final Bitmap createLightweightScaledBitmap(Activity activity, String filePath, Uri fileUri, int orientation) throws Throwable {
        Object[] objArr;
        int i;
        int i2;
        InputStream inputStreamOpenInputStream;
        InputStream inputStreamOpenInputStream2;
        Throwable th;
        InputStream inputStream = null;
        inputStream = null;
        InputStream inputStream2 = null;
        Bitmap bitmapDecodeStream = null;
        if (fileUri != null) {
            objArr = true;
        } else {
            if (filePath == null || filePath.length() == 0) {
                return null;
            }
            objArr = false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inScaled = false;
        if (objArr == true) {
            if (fileUri != null) {
                try {
                    try {
                        inputStreamOpenInputStream2 = activity.getContentResolver().openInputStream(fileUri);
                    } catch (FileNotFoundException unused) {
                        throw new FileNotFoundException("Failed to decode image");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    FileUtil.INSTANCE.ensureClosed(inputStream2);
                    throw th;
                }
            } else {
                inputStreamOpenInputStream2 = null;
            }
            try {
                BitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream2, (Rect) null, options);
                FileUtil.INSTANCE.ensureClosed(inputStreamOpenInputStream2);
            } catch (FileNotFoundException unused2) {
                inputStream2 = inputStreamOpenInputStream2;
                throw new FileNotFoundException("Failed to decode image");
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStreamOpenInputStream2;
                FileUtil.INSTANCE.ensureClosed(inputStream2);
                throw th;
            }
        } else if (objArr == false) {
            BitmapFactoryInstrumentation.decodeFile(filePath, options);
        }
        if (orientation == 90 || orientation == 270) {
            i = options.outHeight;
            i2 = options.outWidth;
        } else {
            i = options.outWidth;
            i2 = options.outHeight;
        }
        LogTag logTag = LogTags.UTIL;
        Log.v(logTag, "Original bitmap dimensions: " + i + " x " + i2);
        int iMin = Math.min(i / MAX_SENT_IMAGE_EDGE, i2 / MAX_SENT_IMAGE_EDGE);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        if (iMin >= 2) {
            options2.inSampleSize = iMin;
        }
        options2.inScaled = false;
        options2.inJustDecodeBounds = false;
        Log.v(logTag, "Bitmap sample size = " + options2.inSampleSize);
        if (objArr == true) {
            try {
                if (fileUri != null) {
                    try {
                        inputStreamOpenInputStream = activity.getContentResolver().openInputStream(fileUri);
                    } catch (FileNotFoundException unused3) {
                        throw new FileNotFoundException("Failed to decode image");
                    }
                } else {
                    inputStreamOpenInputStream = null;
                }
                try {
                    bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream, (Rect) null, options2);
                    FileUtil.INSTANCE.ensureClosed(inputStreamOpenInputStream);
                } catch (FileNotFoundException unused4) {
                    throw new FileNotFoundException("Failed to decode image");
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = inputStreamOpenInputStream;
                    FileUtil.INSTANCE.ensureClosed(inputStream);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } else if (objArr == false) {
            bitmapDecodeStream = BitmapFactoryInstrumentation.decodeFile(filePath, options2);
        }
        Bitmap bitmapCreateBitmap = bitmapDecodeStream;
        Log.v(logTag, "Sampled bitmap size = " + options2.outWidth + " X " + options2.outHeight);
        if (orientation != 0 && orientation != -1 && bitmapCreateBitmap != null) {
            Matrix matrix = new Matrix();
            if (orientation == 3) {
                matrix.postRotate(180.0f);
            } else if (orientation == 6) {
                matrix.postRotate(90.0f);
            } else if (orientation == 8) {
                matrix.postRotate(270.0f);
            }
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Failed to decode image", e);
            }
        }
        if (bitmapCreateBitmap != null) {
            return bitmapCreateBitmap;
        }
        throw new NullPointerException("Failed to decode image");
    }

    private final float calculateBitmapScaleFactor(int width, int height) {
        return Math.min(1.0f, Math.min(2048.0f / width, 2048.0f / height));
    }

    public final Bitmap getImageThumbnailBitmap(String filePath) throws FileNotFoundException {
        if (filePath != null && !StringsKt.isBlank(filePath)) {
            return ThumbnailUtils.createImageThumbnail(new File(filePath), new Size(THUMBNAIL_SIZE, THUMBNAIL_SIZE), null);
        }
        throw new FileNotFoundException("File path is empty");
    }

    public final Bitmap loadAvatar(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        try {
            return BitmapFactoryInstrumentation.decodeStream(new URL(imageUrl).openStream());
        } catch (Exception e) {
            Log.w(LogTags.INSTANCE.getMESSAGE_CENTER(), "Cannot fetch Avatar image due to " + e);
            return null;
        }
    }
}
