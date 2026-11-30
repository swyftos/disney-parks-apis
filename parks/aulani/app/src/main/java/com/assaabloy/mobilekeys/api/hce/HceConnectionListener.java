package com.assaabloy.mobilekeys.api.hce;

import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface HceConnectionListener {
    void onHceSessionClosed(int i);

    void onHceSessionInfo(ReaderConnectionInfoType readerConnectionInfoType);

    void onHceSessionOpened();
}
