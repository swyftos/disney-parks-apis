package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2653b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f27357c;

    public C2653b(String str, long j10, Map map) {
        this.f27355a = str;
        this.f27356b = j10;
        HashMap map2 = new HashMap();
        this.f27357c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public final long a() {
        return this.f27356b;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C2653b clone() {
        return new C2653b(this.f27355a, this.f27356b, new HashMap(this.f27357c));
    }

    public final Object c(String str) {
        if (this.f27357c.containsKey(str)) {
            return this.f27357c.get(str);
        }
        return null;
    }

    public final String d() {
        return this.f27355a;
    }

    public final Map e() {
        return this.f27357c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2653b)) {
            return false;
        }
        C2653b c2653b = (C2653b) obj;
        if (this.f27356b == c2653b.f27356b && this.f27355a.equals(c2653b.f27355a)) {
            return this.f27357c.equals(c2653b.f27357c);
        }
        return false;
    }

    public final void f(String str) {
        this.f27355a = str;
    }

    public final void g(String str, Object obj) {
        Map map = this.f27357c;
        if (obj == null) {
            map.remove(str);
        } else {
            map.put(str, obj);
        }
    }

    public final int hashCode() {
        int iHashCode = this.f27355a.hashCode();
        long j10 = this.f27356b;
        return (((iHashCode * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f27357c.hashCode();
    }

    public final String toString() {
        return "Event{name='" + this.f27355a + "', timestamp=" + this.f27356b + ", params=" + this.f27357c.toString() + "}";
    }
}
