package com.assaabloy.mobilekeys.api.network;

import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface NetworkConnectionListener {
    void onNetworkSessionClosed(String str);

    void onNetworkSessionInfo(String str, ReaderConnectionInfoType readerConnectionInfoType);

    void onNetworkSessionOpened(String str);
}
