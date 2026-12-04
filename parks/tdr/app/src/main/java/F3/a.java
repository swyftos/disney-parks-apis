package F3;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.r;
import p116x3.g;
import p116x3.h;
import p116x3.i;

/* JADX INFO: compiled from: DefaultOnHeaderDecodedListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements ImageDecoder.OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f930a = r.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p116x3.b f933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f936g;

    /* JADX INFO: renamed from: F3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultOnHeaderDecodedListener.java */
    class C0019a implements ImageDecoder.OnPartialImageListener {
        C0019a() {
        }

        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public a(int i5, int i6, h hVar) {
        this.f931b = i5;
        this.f932c = i6;
        this.f933d = (p116x3.b) hVar.c(m.f15944f);
        this.f934e = (l) hVar.c(l.f15939h);
        g<Boolean> gVar = m.f15948j;
        this.f935f = hVar.c(gVar) != null && ((Boolean) hVar.c(gVar)).booleanValue();
        this.f936g = (i) hVar.c(m.f15945g);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f930a.f(this.f931b, this.f932c, this.f935f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f933d == p116x3.b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new C0019a());
        Size size = imageInfo.getSize();
        int width = this.f931b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f932c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f934e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        i iVar = this.f936g;
        if (iVar != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((iVar == i.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        }
    }
}
