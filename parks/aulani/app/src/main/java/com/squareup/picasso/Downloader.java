package com.squareup.picasso;

import java.io.IOException;
import okhttp3.Response;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface Downloader {
    Response load(okhttp3.Request request) throws IOException;

    void shutdown();
}
