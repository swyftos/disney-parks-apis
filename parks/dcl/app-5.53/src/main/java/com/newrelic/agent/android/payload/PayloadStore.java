package com.newrelic.agent.android.payload;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface PayloadStore<T> {
    void clear();

    int count();

    void delete(T t);

    List<T> fetchAll();

    boolean store(T t);
}
