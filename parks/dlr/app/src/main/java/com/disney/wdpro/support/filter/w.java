package com.disney.wdpro.support.filter;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface w extends Serializable {
    default String f2() {
        return getId();
    }

    String getId();

    String getValue();
}
