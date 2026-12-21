package com.braze.models;

import java.util.LinkedHashSet;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f24241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24242b;

    public b(LinkedHashSet eventsList) {
        C4448t.f(eventsList, "eventsList");
        this.f24241a = eventsList;
        this.f24242b = eventsList.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && C4448t.a(this.f24241a, ((b) obj).f24241a);
    }

    public final int hashCode() {
        return this.f24241a.hashCode();
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return this.f24242b;
    }

    public final String toString() {
        return "BrazeEventContainer(eventsList=" + this.f24241a + ")";
    }
}
