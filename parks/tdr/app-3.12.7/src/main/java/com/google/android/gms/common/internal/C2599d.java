package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2599d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f26673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f26674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f26675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f26676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f26677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f26678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f26679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f26680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final T4.a f26681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f26682j;

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.d$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f26683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private S.b f26684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f26685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f26686d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final T4.a f26687e = T4.a.f11299k;

        public C2599d a() {
            return new C2599d(this.f26683a, this.f26684b, null, 0, null, this.f26685c, this.f26686d, this.f26687e, false);
        }

        public a b(String str) {
            this.f26685c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f26684b == null) {
                this.f26684b = new S.b();
            }
            this.f26684b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f26683a = account;
            return this;
        }

        public final a e(String str) {
            this.f26686d = str;
            return this;
        }
    }

    public C2599d(Account account, Set set, Map map, int i10, View view, String str, String str2, T4.a aVar, boolean z10) {
        this.f26673a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f26674b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f26676d = map;
        this.f26678f = view;
        this.f26677e = i10;
        this.f26679g = str;
        this.f26680h = str2;
        this.f26681i = aVar == null ? T4.a.f11299k : aVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((C2619y) it.next()).f26774a);
        }
        this.f26675c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f26673a;
    }

    public Account b() {
        Account account = this.f26673a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set<Scope> c() {
        return this.f26675c;
    }

    public String d() {
        return this.f26679g;
    }

    public Set<Scope> e() {
        return this.f26674b;
    }

    public final T4.a f() {
        return this.f26681i;
    }

    public final Integer g() {
        return this.f26682j;
    }

    public final String h() {
        return this.f26680h;
    }

    public final void i(Integer num) {
        this.f26682j = num;
    }
}
