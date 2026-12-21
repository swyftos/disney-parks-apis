package p144kotlin.reflect.jvm.internal.impl.descriptors;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Visibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class Visibility {
    private final boolean isPublicAPI;
    private final String name;

    protected Visibility(String name, boolean z10) {
        C4448t.f(name, "name");
        this.name = name;
        this.isPublicAPI = z10;
    }

    public Integer compareTo(Visibility visibility) {
        C4448t.f(visibility, "visibility");
        return Visibilities.INSTANCE.compareLocal$compiler_common(this, visibility);
    }

    public String getInternalDisplayName() {
        return this.name;
    }

    public final boolean isPublicAPI() {
        return this.isPublicAPI;
    }

    public final String toString() {
        return getInternalDisplayName();
    }

    public Visibility normalize() {
        return this;
    }
}
