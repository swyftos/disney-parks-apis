package co.ujet.android.commons.libs.graffiti.loader;

import android.content.Context;
import android.graphics.Bitmap;
import co.ujet.android.commons.libs.graffiti.GraffitiUtil;
import co.ujet.android.commons.util.FileUtil;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UrlLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/loader/UrlLoader;", "Lco/ujet/android/commons/libs/graffiti/loader/ImageLoader;", "context", "Landroid/content/Context;", "urlString", "", "cacheKey", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "load", "Ljava/io/File;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class UrlLoader implements ImageLoader {
    private final String cacheKey;
    private final Context context;
    private final String urlString;

    public UrlLoader(Context context, String str, String str2) {
        this.context = context;
        this.urlString = str;
        this.cacheKey = str2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // co.ujet.android.commons.libs.graffiti.loader.ImageLoader
    public File load() throws Throwable {
        HttpURLConnection httpURLConnection;
        GraffitiUtil graffitiUtil = GraffitiUtil.INSTANCE;
        String str = this.urlString;
        ?? r2 = 0;
        if (str == null) {
            return null;
        }
        Bitmap.CompressFormat compressFormat = graffitiUtil.getCompressFormat(str);
        Context context = this.context;
        File fileResolveFile = graffitiUtil.resolveFile(context != null ? context.getCacheDir() : null, this.cacheKey, compressFormat);
        try {
            try {
                URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(this.urlString).openConnection());
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        Intrinsics.checkNotNullExpressionValue(inputStream, "it");
                        FileUtil.copyInputStreamToFile(inputStream, fileResolveFile);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        httpURLConnection.disconnect();
                        if (fileResolveFile.exists()) {
                            return fileResolveFile;
                        }
                        return null;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                r2 = this;
                if (r2 != 0) {
                    r2.disconnect();
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            if (r2 != 0) {
                r2.disconnect();
            }
            throw th;
        }
    }
}
