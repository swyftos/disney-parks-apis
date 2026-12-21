package J3;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p291w3.h;

/* JADX INFO: compiled from: BitmapBytesTranscoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements e<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f4213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4214b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // J3.e
    public p317y3.c<byte[]> a(p317y3.c<Bitmap> cVar, h hVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        cVar.get().compress(this.f4213a, this.f4214b, byteArrayOutputStream);
        cVar.b();
        return new F3.b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i10) {
        this.f4213a = compressFormat;
        this.f4214b = i10;
    }
}
