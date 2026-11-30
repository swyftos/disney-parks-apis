package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
public interface zzpc {
    void close();

    InputStream zzcj(String str) throws IOException;
}
