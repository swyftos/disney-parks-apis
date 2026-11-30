package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(LDUserTypeAdapter.class)
@Deprecated
public class h implements com.launchdarkly.sdk.json.c {
    final LDValue a;
    final LDValue b;
    final LDValue c;
    final LDValue d;
    final LDValue e;
    final LDValue f;
    final LDValue g;
    final boolean h;
    final LDValue i;
    final Map<UserAttribute, LDValue> j;
    Set<UserAttribute> k;

    @Deprecated
    public static class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private boolean i = false;
        private Map<UserAttribute, LDValue> j;
        private Set<UserAttribute> k;

        public a(String str) {
            this.a = str;
        }

        private a r(UserAttribute userAttribute, LDValue lDValue) {
            if (this.j == null) {
                this.j = new HashMap();
            }
            this.j.put(userAttribute, LDValue.p(lDValue));
            return this;
        }

        void l(UserAttribute userAttribute) {
            if (this.k == null) {
                this.k = new LinkedHashSet();
            }
            this.k.add(userAttribute);
        }

        public a m(boolean z) {
            this.i = z;
            return this;
        }

        public a n(String str) {
            this.g = str;
            return this;
        }

        public h o() {
            return new h(this);
        }

        public a p(String str) {
            this.h = str;
            return this;
        }

        public a q(String str, LDValue lDValue) {
            return str != null ? r(UserAttribute.a(str), lDValue) : this;
        }

        public a s(String str) {
            this.e = str;
            return this;
        }

        public a t(String str) {
            this.c = str;
            return this;
        }

        public a u(String str) {
            this.b = str;
            return this;
        }

        public a v(String str) {
            this.a = str;
            return this;
        }

        public a w(String str) {
            this.d = str;
            return this;
        }

        public a x(String str) {
            this.f = str;
            return this;
        }
    }

    protected h(a aVar) {
        this.a = LDValue.t(aVar.a);
        this.b = LDValue.t(aVar.b);
        this.i = LDValue.t(aVar.h);
        this.f = LDValue.t(aVar.c);
        this.g = LDValue.t(aVar.d);
        this.c = LDValue.t(aVar.e);
        this.d = LDValue.t(aVar.f);
        this.e = LDValue.t(aVar.g);
        this.h = aVar.i;
        this.j = aVar.j == null ? null : Collections.unmodifiableMap(aVar.j);
        this.k = aVar.k != null ? Collections.unmodifiableSet(aVar.k) : null;
    }

    public LDValue a(UserAttribute userAttribute) {
        if (userAttribute.c()) {
            return userAttribute.b.apply(this);
        }
        Map<UserAttribute, LDValue> map = this.j;
        return map == null ? LDValue.v() : LDValue.p(map.get(userAttribute));
    }

    public Iterable<UserAttribute> b() {
        Map<UserAttribute, LDValue> map = this.j;
        return map == null ? Collections.EMPTY_LIST : map.keySet();
    }

    public Iterable<UserAttribute> c() {
        Set<UserAttribute> set = this.k;
        return set == null ? Collections.EMPTY_LIST : set;
    }

    public boolean d() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (Objects.equals(this.a, hVar.a) && Objects.equals(this.b, hVar.b) && Objects.equals(this.c, hVar.c) && Objects.equals(this.d, hVar.d) && Objects.equals(this.e, hVar.e) && Objects.equals(this.f, hVar.f) && Objects.equals(this.g, hVar.g) && Objects.equals(this.i, hVar.i) && this.h == hVar.h && Objects.equals(this.j, hVar.j) && Objects.equals(this.k, hVar.k)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, Boolean.valueOf(this.h), this.i, this.j, this.k);
    }

    public String toString() {
        return "LDUser(" + com.launchdarkly.sdk.json.d.b(this) + ")";
    }
}
