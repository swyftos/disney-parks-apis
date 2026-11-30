package com.assaabloy.mobilekeys.api.network;

import android.net.Uri;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface NetworkReaderController {
    NetworkParameters networkConfiguration();

    void openNetworkReader(Uri uri);

    boolean openNetworkReaderSynchronous(Uri uri);
}
