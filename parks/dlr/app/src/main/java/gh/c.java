package gh;

import android.graphics.Bitmap;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class c implements xg.k<Bitmap> {
    public static final xg.g<Integer> b = xg.g.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final xg.g<Bitmap.CompressFormat> c = xg.g.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    private final ah.b a;

    public c(ah.b bVar) {
        this.a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, xg.h hVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) hVar.c(c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // xg.k
    public xg.c a(xg.h hVar) {
        return xg.c.TRANSFORMED;
    }

    @Override // xg.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(zg.v<Bitmap> vVar, File file, xg.h hVar) {
        boolean z;
        Bitmap bitmap = vVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, hVar);
        th.b.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = sh.g.b();
            int iIntValue = ((Integer) hVar.c(b)).intValue();
            OutputStream cVar = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        cVar = this.a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.a) : fileOutputStream;
                        bitmap.compress(compressFormatD, iIntValue, cVar);
                        cVar.close();
                        try {
                            cVar.close();
                        } catch (IOException unused) {
                        }
                        z = true;
                    } catch (IOException e) {
                        e = e;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            LogInstrumentation.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z = false;
                    } catch (Throwable th2) {
                        th = th2;
                        cVar = fileOutputStream;
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    LogInstrumentation.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + sh.l.h(bitmap) + " in " + sh.g.a(jB) + ", options format: " + hVar.c(c) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                th.b.e();
                return z;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th.b.e();
            throw th4;
        }
    }
}
