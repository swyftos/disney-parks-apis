package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2531c implements p291w3.k<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p291w3.g<Integer> f25399b = p291w3.g.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p291w3.g<Bitmap.CompressFormat> f25400c = p291w3.g.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p330z3.b f25401a;

    public C2531c(p330z3.b bVar) {
        this.f25401a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, p291w3.h hVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) hVar.c(f25400c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // p291w3.k
    public p291w3.c a(p291w3.h hVar) {
        return p291w3.c.TRANSFORMED;
    }

    @Override // p291w3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(p317y3.c<Bitmap> cVar, File file, p291w3.h hVar) {
        boolean z10;
        Bitmap bitmap = cVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, hVar);
        R3.b.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = Q3.g.b();
            int iIntValue = ((Integer) hVar.c(f25399b)).intValue();
            OutputStream cVar2 = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        cVar2 = this.f25401a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f25401a) : fileOutputStream;
                        bitmap.compress(compressFormatD, iIntValue, cVar2);
                        cVar2.close();
                        try {
                            cVar2.close();
                        } catch (IOException unused) {
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        e = e10;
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
                        z10 = false;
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
                } catch (IOException e11) {
                    e = e11;
                }
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + Q3.l.i(bitmap) + " in " + Q3.g.a(jB) + ", options format: " + hVar.c(f25400c) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                R3.b.e();
                return z10;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            R3.b.e();
            throw th3;
        }
    }
}
