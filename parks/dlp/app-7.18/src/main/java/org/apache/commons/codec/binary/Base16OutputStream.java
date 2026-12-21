package org.apache.commons.codec.binary;

import java.io.OutputStream;
import org.apache.commons.codec.CodecPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class Base16OutputStream extends BaseNCodecOutputStream {
    public Base16OutputStream(OutputStream outputStream) {
        this(outputStream, true);
    }

    public Base16OutputStream(OutputStream outputStream, boolean z) {
        this(outputStream, z, false);
    }

    public Base16OutputStream(OutputStream outputStream, boolean z, boolean z2) {
        this(outputStream, z, z2, CodecPolicy.LENIENT);
    }

    public Base16OutputStream(OutputStream outputStream, boolean z, boolean z2, CodecPolicy codecPolicy) {
        super(outputStream, new Base16(z2, codecPolicy), z);
    }
}
