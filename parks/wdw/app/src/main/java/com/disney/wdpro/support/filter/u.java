package com.disney.wdpro.support.filter;

import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public interface u extends Serializable {
    List<w> K1();

    default List<String> N0() {
        return q1.i();
    }

    e getCategory();

    String h1();
}
