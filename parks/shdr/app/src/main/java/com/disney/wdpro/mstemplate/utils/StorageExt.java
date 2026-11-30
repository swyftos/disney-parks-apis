package com.disney.wdpro.mstemplate.utils;

import android.graphics.Bitmap;
import android.os.Environment;
import android.os.StatFs;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\b2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mstemplate/utils/StorageExt;", "", "<init>", "()V", "", "getAvailableStorageBytes", "()J", "requiredBytes", "", "hasEnoughSpace", "(J)Z", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Bitmap$CompressFormat;", "format", "", "quality", "extraBytes", "canSaveBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$CompressFormat;IJ)Z", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "isNoSpaceError", "(Ljava/lang/Exception;)Z", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StorageExt {
    public static final StorageExt INSTANCE = new StorageExt();

    private StorageExt() {
    }

    public static /* synthetic */ boolean canSaveBitmap$default(StorageExt storageExt, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, long j, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            j = 104857600;
        }
        return storageExt.canSaveBitmap(bitmap, compressFormat, i, j);
    }

    public final boolean canSaveBitmap(Bitmap bitmap, Bitmap.CompressFormat format, int quality, long extraBytes) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(format, "format");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(format, quality, byteArrayOutputStream);
        return hasEnoughSpace(((long) byteArrayOutputStream.size()) + extraBytes);
    }

    public final long getAvailableStorageBytes() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public final boolean hasEnoughSpace(long requiredBytes) {
        return getAvailableStorageBytes() > requiredBytes;
    }

    public final boolean isNoSpaceError(Exception e) {
        String message;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!(e instanceof FileNotFoundException) && !(e instanceof IOException)) {
            return false;
        }
        String message2 = e.getMessage();
        return (message2 != null && StringsKt.contains((CharSequence) message2, (CharSequence) "ENOSPC", true)) || ((message = e.getMessage()) != null && StringsKt.contains((CharSequence) message, (CharSequence) "No space left on device", true));
    }
}
