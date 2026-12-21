package E3;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.r;
import p291w3.g;
import p291w3.h;
import p291w3.i;

/* JADX INFO: compiled from: DefaultOnHeaderDecodedListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements ImageDecoder.OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f1834a = r.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p291w3.b f1837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f1838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f1840g;

    /* JADX INFO: renamed from: E3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultOnHeaderDecodedListener.java */
    class C0031a implements ImageDecoder.OnPartialImageListener {
        C0031a() {
        }

        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public a(int i10, int i11, h hVar) {
        this.f1835b = i10;
        this.f1836c = i11;
        this.f1837d = (p291w3.b) hVar.c(m.f25422f);
        this.f1838e = (l) hVar.c(l.f25417h);
        g<Boolean> gVar = m.f25426j;
        this.f1839f = hVar.c(gVar) != null && ((Boolean) hVar.c(gVar)).booleanValue();
        this.f1840g = (i) hVar.c(m.f25423g);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f1834a.f(this.f1835b, this.f1836c, this.f1839f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f1837d == p291w3.b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new C0031a());
        Size size = imageInfo.getSize();
        int width = this.f1835b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f1836c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f1838e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        i iVar = this.f1840g;
        if (iVar != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((iVar == i.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        }
    }
}
