package org.apache.commons.lang3.builder;

import java.io.Serializable;
import org.apache.commons.lang3.ArrayUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public final /* synthetic */ class DiffBuilder$$ExternalSyntheticLambda32 implements DiffBuilder.SerializableSupplier, Serializable {
    public final /* synthetic */ boolean[] f$0;

    public /* synthetic */ DiffBuilder$$ExternalSyntheticLambda32(boolean[] zArr) {
        this.f$0 = zArr;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return ArrayUtils.toObject(this.f$0);
    }
}
