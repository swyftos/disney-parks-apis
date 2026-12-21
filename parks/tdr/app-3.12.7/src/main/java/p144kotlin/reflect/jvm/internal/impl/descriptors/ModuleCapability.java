package p144kotlin.reflect.jvm.internal.impl.descriptors;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ModuleCapability.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ModuleCapability<T> {
    private final String name;

    public ModuleCapability(String name) {
        C4448t.f(name, "name");
        this.name = name;
    }

    public String toString() {
        return this.name;
    }
}
