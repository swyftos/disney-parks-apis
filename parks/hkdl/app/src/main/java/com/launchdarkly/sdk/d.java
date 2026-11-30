package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(ContextKindTypeAdapter.class)
public final class d implements Comparable<d>, com.launchdarkly.sdk.json.c {
    public static final d b = new d("user");
    public static final d c = new d("multi");
    private final String a;

    private d(String str) {
        this.a = str;
    }

    public static d d(String str) {
        if (str == null || str.isEmpty() || str.equals(b.a)) {
            return b;
        }
        d dVar = c;
        return str.equals(dVar.a) ? dVar : new d(str);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        return this.a.compareTo(dVar.a);
    }

    public boolean c() {
        return this == b;
    }

    String e() {
        if (c()) {
            return null;
        }
        if (this == c) {
            return "context of kind \"multi\" must be created with NewMulti or NewMultiBuilder";
        }
        if (this.a.equals("kind")) {
            return "\"kind\" is not a valid context kind";
        }
        for (int i = 0; i < this.a.length(); i++) {
            char cCharAt = this.a.charAt(i);
            if ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '.' || cCharAt == '_' || cCharAt == '-'))) {
                return "context kind contains disallowed characters";
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this == obj || this.a.equals(((d) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
