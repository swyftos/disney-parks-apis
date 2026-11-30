package com.looksery.sdk.io;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface ResourceResolver {
    InputStream openResource(Uri uri);

    AssetFileDescriptor openResourceFd(Uri uri);
}
