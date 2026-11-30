package wk;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.couchbase.lite.internal.core.C4Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\b*\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroid/content/Context;", "Landroid/net/Uri;", "uri", C4Constants.LogDomain.DEFAULT, "mimeType", C4Constants.LogDomain.DEFAULT, "b", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)V", "Ljava/io/File;", "file", "c", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)Landroid/net/Uri;", "Landroid/graphics/Bitmap;", "bitmap", "a", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Ljava/io/File;", "ar-plus-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@JvmName(name = "Contexts")
public final class a {
    @NotNull
    public static final File a(@NotNull Context context, @NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        File file = new File(context.getCacheDir(), UUID.randomUUID() + ".jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            return file;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void b(@NotNull Context context, @NotNull Uri uri, @NotNull String str) {
        String string;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(str);
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (Intrinsics.areEqual(str, "image/jpeg")) {
            string = context.getString(l1.share_image);
        } else {
            if (!Intrinsics.areEqual(str, "video/mp4")) {
                throw new IllegalArgumentException("Unexpected media [" + uri + "] with type [" + str + "]");
            }
            string = context.getString(l1.share_video);
        }
        Intrinsics.checkNotNull(string);
        context.startActivity(Intent.createChooser(intent, string));
    }

    @Nullable
    public static final Uri c(@NotNull Context context, @NotNull File file, @NotNull String str) {
        String str2;
        Uri contentUri;
        OutputStream outputStreamOpenOutputStream;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", file.getName());
        contentValues.put("mime_type", str);
        if (Intrinsics.areEqual(str, "image/jpeg")) {
            str2 = Environment.DIRECTORY_PICTURES + "/CameraKit";
        } else {
            if (!Intrinsics.areEqual(str, "video/mp4")) {
                throw new IllegalArgumentException("Cannot determine relative path for media [" + file + "] with type [" + str + "]");
            }
            str2 = Environment.DIRECTORY_MOVIES + "/CameraKit";
        }
        if (Intrinsics.areEqual(str, "image/jpeg")) {
            contentUri = MediaStore.Images.Media.getContentUri("external_primary");
        } else {
            if (!Intrinsics.areEqual(str, "video/mp4")) {
                throw new IllegalArgumentException("Cannot determine collection for media [" + file + "] with type [" + str + "]");
            }
            contentUri = MediaStore.Video.Media.getContentUri("external_primary");
        }
        contentValues.put("relative_path", str2);
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = context.getContentResolver().insert(contentUri, contentValues);
        if (uriInsert == null || (outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert)) == null) {
            return uriInsert;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteStreamsKt.copyTo$default(fileInputStream, outputStreamOpenOutputStream, 0, 2, (Object) null);
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                contentValues.clear();
                contentValues.put("is_pending", (Integer) 0);
                context.getContentResolver().update(uriInsert, contentValues, null, null);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStreamOpenOutputStream, (Throwable) null);
                return uriInsert;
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
    }
}
