package com.newrelic.agent.android.payload;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class NullPayloadStore<T> implements PayloadStore<T> {
    @Override // com.newrelic.agent.android.payload.PayloadStore
    public void clear() {
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public int count() {
        return 0;
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public void delete(T t) {
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public boolean store(T t) {
        return true;
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public List<T> fetchAll() {
        return new ArrayList();
    }
}
