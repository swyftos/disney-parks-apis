package com.assaabloy.seos.access.domain;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface WritableSeosObject extends SeosObject {
    AmrObjectPriority amrObjectPriority();

    byte[] tlvEncode();

    boolean writeEmpty();
}
