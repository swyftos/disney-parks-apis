package com.google.crypto.tink.subtle.prf;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface StreamingPrf {
    InputStream computePrf(final byte[] input);
}
