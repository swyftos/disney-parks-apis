package dh;

import android.graphics.Bitmap;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class c implements ug.l<Bitmap> {
    public static final ug.h<Integer> b = ug.h.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final ug.h<Bitmap.CompressFormat> c = ug.h.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    private final xg.b a;

    public c(xg.b bVar) {
        this.a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, ug.i iVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) iVar.c(c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // ug.l
    public ug.c b(ug.i iVar) {
        return ug.c.TRANSFORMED;
    }

    @Override // ug.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(wg.v<Bitmap> vVar, File file, ug.i iVar) {
        boolean z;
        Bitmap bitmap = vVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, iVar);
        qh.b.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = ph.g.b();
            int iIntValue = ((Integer) iVar.c(b)).intValue();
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
                    LogInstrumentation.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + ph.l.h(bitmap) + " in " + ph.g.a(jB) + ", options format: " + iVar.c(c) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                qh.b.e();
                return z;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            qh.b.e();
            throw th4;
        }
    }
}
