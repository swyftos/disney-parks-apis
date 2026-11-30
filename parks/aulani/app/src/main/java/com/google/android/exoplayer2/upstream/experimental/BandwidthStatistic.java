package com.google.android.exoplayer2.upstream.experimental;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public interface BandwidthStatistic {
    void addSample(long j, long j2);

    long getBandwidthEstimate();

    void reset();
}
