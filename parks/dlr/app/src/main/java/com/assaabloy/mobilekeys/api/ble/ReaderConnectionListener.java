package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface ReaderConnectionListener {
    void onReaderConnectionClosed(Reader reader, OpeningResult openingResult);

    void onReaderConnectionFailed(Reader reader, OpeningType openingType, OpeningStatus openingStatus);

    void onReaderConnectionOpened(Reader reader, OpeningType openingType);
}
