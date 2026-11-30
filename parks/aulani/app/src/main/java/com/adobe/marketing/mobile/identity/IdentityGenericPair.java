package com.adobe.marketing.mobile.identity;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class IdentityGenericPair<T, S> {
    private final T first;
    private final S second;

    IdentityGenericPair(T t, S s) {
        this.first = t;
        this.second = s;
    }

    T getFirst() {
        return this.first;
    }

    S getSecond() {
        return this.second;
    }
}
