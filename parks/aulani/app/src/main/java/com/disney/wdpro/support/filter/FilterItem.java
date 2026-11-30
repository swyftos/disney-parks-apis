package com.disney.wdpro.support.filter;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface FilterItem extends Serializable {
    String getId();

    String getValue();

    boolean isDefault();

    default String getInternalId() {
        return getId();
    }
}
