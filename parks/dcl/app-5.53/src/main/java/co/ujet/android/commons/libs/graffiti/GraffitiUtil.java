package co.ujet.android.commons.libs.graffiti;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GraffitiUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004J\"\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\nJ&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0007¨\u0006\u001a"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/GraffitiUtil;", "", "()V", "getCacheKey", "", "path", "width", "", "height", "getCompressFormat", "Landroid/graphics/Bitmap$CompressFormat;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "resolveFile", "Ljava/io/File;", "dir", "cacheKey", "compressFormat", "writeFile", "", "bitmap", "Landroid/graphics/Bitmap;", "file", "quality", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraffitiUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraffitiUtil.kt\nco/ujet/android/commons/libs/graffiti/GraffitiUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n11345#2:93\n11680#2,3:94\n2661#3,7:97\n*S KotlinDebug\n*F\n+ 1 GraffitiUtil.kt\nco/ujet/android/commons/libs/graffiti/GraffitiUtil\n*L\n84#1:93\n84#1:94,3\n86#1:97,7\n*E\n"})
public final class GraffitiUtil {
    public static final GraffitiUtil INSTANCE = new GraffitiUtil();

    private GraffitiUtil() {
    }

    public final Bitmap.CompressFormat getCompressFormat(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(path);
        Intrinsics.checkNotNullExpressionValue(fileExtensionFromUrl, "getFileExtensionFromUrl(path)");
        if (StringsKt.endsWith$default(fileExtensionFromUrl, "jpg", false, 2, (Object) null)) {
            return Bitmap.CompressFormat.JPEG;
        }
        return Bitmap.CompressFormat.PNG;
    }

    public final Bitmap.CompressFormat getCompressFormat(Context context, Uri uri) {
        ContentResolver contentResolver;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(uri.getScheme(), MessagingConstants.ContentCard.UIKeys.CONTENT)) {
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType((context == null || (contentResolver = context.getContentResolver()) == null) ? null : contentResolver.getType(uri));
            if (extensionFromMimeType != null && StringsKt.endsWith$default(extensionFromMimeType, "jpg", false, 2, (Object) null)) {
                return Bitmap.CompressFormat.JPEG;
            }
            return Bitmap.CompressFormat.PNG;
        }
        String scheme = uri.getScheme();
        if ((scheme != null && StringsKt.startsWith$default(scheme, "http", false, 2, (Object) null)) || Intrinsics.areEqual(uri.getScheme(), "file")) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            return getCompressFormat(string);
        }
        return Bitmap.CompressFormat.PNG;
    }

    public final File resolveFile(File dir, String cacheKey, Bitmap.CompressFormat compressFormat) {
        String str;
        Intrinsics.checkNotNullParameter(compressFormat, "compressFormat");
        if (compressFormat == Bitmap.CompressFormat.PNG) {
            str = cacheKey + ".png";
        } else {
            str = cacheKey + ".jpg";
        }
        return new File(dir, str);
    }

    public final boolean writeFile(Bitmap bitmap, File file, Bitmap.CompressFormat compressFormat, int quality) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(compressFormat, "compressFormat");
        Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.WEBP;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(compressFormat, quality, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                Logger.INSTANCE.d("Succeed to write a bitmap to file: %s", file.getAbsolutePath());
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            Logger.INSTANCE.w(e, "saveTempFile failed", new Object[0]);
            return false;
        }
    }

    public final String getCacheKey(String path, int width, int height) {
        Intrinsics.checkNotNullParameter(path, "path");
        return getCacheKey(path + "_" + width + "x" + height);
    }

    public final String getCacheKey(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = path.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest.digest()");
            ArrayList arrayList = new ArrayList(bArrDigest.length);
            for (byte b : bArrDigest) {
                String string = Integer.toString(b & 255, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
                arrayList.add(StringsKt.padStart(string, 2, '0'));
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                next = ((String) next) + ((String) it.next());
            }
            return (String) next;
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(path.hashCode());
        }
    }
}
