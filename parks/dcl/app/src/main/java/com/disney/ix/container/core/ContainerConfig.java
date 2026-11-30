package com.disney.ix.container.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: ContainerConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/ix/container/core/ContainerConfig;", "D", "", "data", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "ix-container-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ContainerConfig<D> {
    private final D data;

    public ContainerConfig(D d) {
        this.data = d;
    }

    public final D getData() {
        return this.data;
    }
}
