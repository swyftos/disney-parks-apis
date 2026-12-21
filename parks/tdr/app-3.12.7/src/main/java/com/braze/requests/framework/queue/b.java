package com.braze.requests.framework.queue;

import java.util.Comparator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Ba.a.d(Long.valueOf(((com.braze.requests.framework.h) obj).f24486b), Long.valueOf(((com.braze.requests.framework.h) obj2).f24486b));
    }
}
