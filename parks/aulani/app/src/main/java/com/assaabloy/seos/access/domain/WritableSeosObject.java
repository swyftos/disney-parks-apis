package com.assaabloy.seos.access.domain;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface WritableSeosObject extends SeosObject {
    AmrObjectPriority amrObjectPriority();

    byte[] tlvEncode();

    boolean writeEmpty();
}
