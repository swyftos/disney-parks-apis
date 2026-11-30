package me;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public interface d extends Closeable {
    String d1();

    String e0();

    InputStream h1() throws IOException;

    boolean isSuccessful();
}
