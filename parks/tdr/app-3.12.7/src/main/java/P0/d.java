package P0;

import androidx.media3.decoder.DecoderException;

/* JADX INFO: compiled from: Decoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface d<I, O, E extends DecoderException> {
    void a();

    O b() throws DecoderException;

    void d(I i10) throws DecoderException;

    void e(long j10);

    I f() throws DecoderException;

    void flush();
}
