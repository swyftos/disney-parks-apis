package V0;

import K0.r;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.ImageDecoderException;

/* JADX INFO: compiled from: ImageDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface c extends Q0.d<DecoderInputBuffer, d, ImageDecoderException> {

    /* JADX INFO: compiled from: ImageDecoder.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4534a = new V0.a.c();

        c a();

        int b(r rVar);
    }

    @Override // Q0.d
    d b() throws ImageDecoderException;

    void g(DecoderInputBuffer decoderInputBuffer) throws ImageDecoderException;
}
