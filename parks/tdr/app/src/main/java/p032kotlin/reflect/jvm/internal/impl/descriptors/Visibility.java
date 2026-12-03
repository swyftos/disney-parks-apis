package p032kotlin.reflect.jvm.internal.impl.descriptors;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Visibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class Visibility {
    private final boolean isPublicAPI;
    private final String name;

    protected Visibility(String name, boolean z) {
        C1346t.f(name, "name");
        this.name = name;
        this.isPublicAPI = z;
    }

    public Integer compareTo(Visibility visibility) {
        C1346t.f(visibility, "visibility");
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
