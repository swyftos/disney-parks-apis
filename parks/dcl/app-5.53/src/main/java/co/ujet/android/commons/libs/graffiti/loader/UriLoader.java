package co.ujet.android.commons.libs.graffiti.loader;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import co.ujet.android.commons.libs.graffiti.GraffitiUtil;
import co.ujet.android.commons.util.FileUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UriLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/loader/UriLoader;", "Lco/ujet/android/commons/libs/graffiti/loader/ImageLoader;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "cacheKey", "", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)V", "load", "Ljava/io/File;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UriLoader implements ImageLoader {
    private final String cacheKey;
    private final Context context;
    private final Uri uri;

    public UriLoader(Context context, Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.context = context;
        this.uri = uri;
        this.cacheKey = str;
    }

    @Override // co.ujet.android.commons.libs.graffiti.loader.ImageLoader
    public File load() {
        ContentResolver contentResolver;
        InputStream inputStreamOpenInputStream;
        GraffitiUtil graffitiUtil = GraffitiUtil.INSTANCE;
        Bitmap.CompressFormat compressFormat = graffitiUtil.getCompressFormat(this.context, this.uri);
        Context context = this.context;
        File fileResolveFile = graffitiUtil.resolveFile(context != null ? context.getCacheDir() : null, this.cacheKey, compressFormat);
        try {
            Context context2 = this.context;
            if (context2 != null && (contentResolver = context2.getContentResolver()) != null && (inputStreamOpenInputStream = contentResolver.openInputStream(this.uri)) != null) {
                try {
                    FileUtil.copyInputStreamToFile(inputStreamOpenInputStream, fileResolveFile);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStreamOpenInputStream, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (fileResolveFile.exists()) {
            return fileResolveFile;
        }
        return null;
    }
}
