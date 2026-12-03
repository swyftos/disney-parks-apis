package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ModuleCapability.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class ModuleCapability<T> {
    private final String name;

    public ModuleCapability(String name) {
        C1346t.f(name, "name");
        this.name = name;
    }

    public String toString() {
        return this.name;
    }
}
