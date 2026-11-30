package me;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes24.dex */
public interface d extends Closeable {
    String Z0();

    String c0();

    InputStream c1() throws IOException;

    boolean isSuccessful();
}
