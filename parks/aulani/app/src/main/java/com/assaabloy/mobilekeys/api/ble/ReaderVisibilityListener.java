package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ReaderVisibilityListener {
    void onReaderAppeared(Reader reader);

    void onReaderDisappeared(Reader reader);

    void onReaderUpdated(Reader reader);
}
