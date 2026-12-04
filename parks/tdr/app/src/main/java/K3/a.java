package K3;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p116x3.h;

/* JADX INFO: compiled from: BitmapBytesTranscoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements e<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f2658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2659b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // K3.e
    public p126z3.c<byte[]> a(p126z3.c<Bitmap> cVar, h hVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        cVar.get().compress(this.f2658a, this.f2659b, byteArrayOutputStream);
        cVar.b();
        return new G3.b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i5) {
        this.f2658a = compressFormat;
        this.f2659b = i5;
    }
}
