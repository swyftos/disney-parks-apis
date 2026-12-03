package com.braze.models;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f14763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14764b;

    public b(LinkedHashSet linkedHashSet) {
        t.f(linkedHashSet, "eventsList");
        this.f14763a = linkedHashSet;
        this.f14764b = linkedHashSet.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && t.a(this.f14763a, ((b) obj).f14763a);
    }

    public final int hashCode() {
        return this.f14763a.hashCode();
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return this.f14764b;
    }

    public final String toString() {
        return "BrazeEventContainer(eventsList=" + this.f14763a + ")";
    }
}
