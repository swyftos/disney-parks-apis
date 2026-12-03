package Q0;

import androidx.media3.decoder.DecoderException;

/* JADX INFO: compiled from: Decoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface d<I, O, E extends DecoderException> {
    void a();

    O b() throws DecoderException;

    void d(I i5) throws DecoderException;

    void e(long j5);

    I f() throws DecoderException;

    void flush();
}
