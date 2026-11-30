package com.adobe.marketing.mobile.lifecycle;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class a {
    static final long a;
    static final long b;

    static {
        TimeUnit timeUnit = TimeUnit.DAYS;
        a = timeUnit.toSeconds(7L);
        b = timeUnit.toSeconds(10950L);
    }
}
