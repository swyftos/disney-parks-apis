package com.disney.wdpro.support.filter;

import java.io.Serializable;

/* JADX INFO: loaded from: classes12.dex */
public interface w extends Serializable {
    default String Z1() {
        return getId();
    }

    String getId();

    String getValue();
}
