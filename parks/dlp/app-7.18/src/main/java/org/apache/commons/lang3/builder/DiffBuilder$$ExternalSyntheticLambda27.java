package org.apache.commons.lang3.builder;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public final /* synthetic */ class DiffBuilder$$ExternalSyntheticLambda27 implements DiffBuilder.SerializableSupplier, Serializable {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DiffBuilder$$ExternalSyntheticLambda27(Object obj) {
        this.f$0 = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return DiffBuilder.lambda$append$9e3d8e65$1(this.f$0);
    }
}
