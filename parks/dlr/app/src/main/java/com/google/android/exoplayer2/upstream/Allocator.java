package com.google.android.exoplayer2.upstream;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface Allocator {
    Allocation allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(Allocation allocation);

    void release(Allocation[] allocationArr);

    void trim();
}
