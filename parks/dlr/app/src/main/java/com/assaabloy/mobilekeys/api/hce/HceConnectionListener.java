package com.assaabloy.mobilekeys.api.hce;

import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface HceConnectionListener {
    void onHceSessionClosed(int i);

    void onHceSessionInfo(ReaderConnectionInfoType readerConnectionInfoType);

    void onHceSessionOpened();
}
