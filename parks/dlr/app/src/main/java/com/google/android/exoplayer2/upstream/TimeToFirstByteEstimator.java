package com.google.android.exoplayer2.upstream;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface TimeToFirstByteEstimator {
    long getTimeToFirstByteEstimateUs();

    void onTransferInitializing(DataSpec dataSpec);

    void onTransferStart(DataSpec dataSpec);

    void reset();
}
