package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1115c implements p116x3.k<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p116x3.g<Integer> f15921b = p116x3.g.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p116x3.g<Bitmap.CompressFormat> f15922c = p116x3.g.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A3.b f15923a;

    public C1115c(A3.b bVar) {
        this.f15923a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, p116x3.h hVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) hVar.c(f15922c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // p116x3.k
    public p116x3.c a(p116x3.h hVar) {
        return p116x3.c.TRANSFORMED;
    }

    @Override // p116x3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(p126z3.c<Bitmap> cVar, File file, p116x3.h hVar) {
        boolean z4;
        Bitmap bitmap = cVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, hVar);
        S3.b.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = R3.g.b();
            int iIntValue = ((Integer) hVar.c(f15921b)).intValue();
            OutputStream cVar2 = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        cVar2 = this.f15923a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f15923a) : fileOutputStream;
                        bitmap.compress(compressFormatD, iIntValue, cVar2);
                        cVar2.close();
                        try {
                            cVar2.close();
                        } catch (IOException unused) {
                        }
                        z4 = true;
                    } catch (IOException e5) {
                        e = e5;
                        cVar2 = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar2 != null) {
                            try {
                                cVar2.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z4 = false;
                    } catch (Throwable th) {
                        th = th;
                        cVar2 = fileOutputStream;
                        if (cVar2 != null) {
                            try {
                                cVar2.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e6) {
                    e = e6;
                }
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + R3.l.i(bitmap) + " in " + R3.g.a(jB) + ", options format: " + hVar.c(f15922c) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                S3.b.e();
                return z4;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            S3.b.e();
            throw th3;
        }
    }
}
