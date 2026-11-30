package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.payload.PayloadStore;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface SessionReplayStore<T> extends PayloadStore<T> {
    @Override // com.newrelic.agent.android.payload.PayloadStore
    void clear();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    int count();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    void delete(T t);

    @Override // com.newrelic.agent.android.payload.PayloadStore
    List<T> fetchAll();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    boolean store(T t);
}
