package com.disney.wdpro.tangram.util.gson;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0016\u0010\b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/tangram/util/gson/IgnoreAnnotationExclusionStrategy;", "Lcom/google/gson/ExclusionStrategy;", "<init>", "()V", "shouldSkipField", "", "p0", "Lcom/google/gson/FieldAttributes;", "shouldSkipClass", "Ljava/lang/Class;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IgnoreAnnotationExclusionStrategy implements ExclusionStrategy {
    @Override // com.google.gson.ExclusionStrategy
    public boolean shouldSkipClass(Class<?> p0) {
        return (p0 != null ? (Ignore) p0.getAnnotation(Ignore.class) : null) != null;
    }

    @Override // com.google.gson.ExclusionStrategy
    public boolean shouldSkipField(FieldAttributes p0) {
        return (p0 != null ? (Ignore) p0.getAnnotation(Ignore.class) : null) != null;
    }
}
