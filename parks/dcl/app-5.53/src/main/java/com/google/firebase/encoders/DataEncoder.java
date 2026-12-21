package com.google.firebase.encoders;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: com.google.firebase:firebase-encoders-json@@16.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface DataEncoder {
    String encode(Object obj) throws EncodingException;

    void encode(Object obj, Writer writer) throws EncodingException, IOException;
}
