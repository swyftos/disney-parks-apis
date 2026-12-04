package com.braze.requests.framework.queue;

import java.util.Comparator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Ba.a.d(Long.valueOf(((com.braze.requests.framework.h) obj).f15008b), Long.valueOf(((com.braze.requests.framework.h) obj2).f15008b));
    }
}
