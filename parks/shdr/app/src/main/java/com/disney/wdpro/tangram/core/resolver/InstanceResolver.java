package com.disney.wdpro.tangram.core.resolver;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00010\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/tangram/core/resolver/InstanceResolver;", "T", "Lcom/disney/wdpro/tangram/core/resolver/BaseResolver;", "<init>", "()V", "create", "type", "", "(Ljava/lang/String;)Ljava/lang/Object;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class InstanceResolver<T> extends BaseResolver<T, T> {
    @Override // com.disney.wdpro.tangram.core.resolver.Resolver
    public T create(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return getMSparseArray().get(type);
    }
}
