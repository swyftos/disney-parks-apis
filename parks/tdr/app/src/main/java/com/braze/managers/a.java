package com.braze.managers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f14569a;

    public a(Class cls) {
        kotlin.jvm.internal.t.f(cls, "javaClass");
        this.f14569a = cls;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && kotlin.jvm.internal.t.a(this.f14569a, ((a) obj).f14569a);
    }

    public final int hashCode() {
        return this.f14569a.hashCode();
    }

    public final String toString() {
        return "ActivitySessionWrapper(javaClass=" + this.f14569a + ")";
    }
}
