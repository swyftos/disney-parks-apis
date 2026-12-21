package U0;

import J0.r;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.ImageDecoderException;

/* JADX INFO: compiled from: ImageDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface c extends P0.d<DecoderInputBuffer, d, ImageDecoderException> {

    /* JADX INFO: compiled from: ImageDecoder.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11555a = new U0.a.c();

        c a();

        int c(r rVar);
    }

    @Override // P0.d
    d b() throws ImageDecoderException;

    void g(DecoderInputBuffer decoderInputBuffer) throws ImageDecoderException;
}
