package org.jivesoftware.smack.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class Pair<F, S> {
    private final F first;
    private final HashCode.Cache hashCodeCache = new HashCode.Cache();
    private final S second;

    private Pair(F f, S s) {
        this.first = f;
        this.second = s;
    }

    public static <F, S> Pair<F, S> create(F f, S s) {
        return new Pair<>(f, s);
    }

    public static <F, S> Pair<F, S> createAndInitHashCode(F f, S s) {
        Pair<F, S> pair = new Pair<>(f, s);
        pair.hashCode();
        return pair;
    }

    public F getFirst() {
        return this.first;
    }

    public S getSecond() {
        return this.second;
    }

    public int hashCode() {
        return this.hashCodeCache.getHashCode(new HashCode.Calculator() { // from class: org.jivesoftware.smack.util.Pair$$ExternalSyntheticLambda0
            @Override // org.jivesoftware.smack.util.HashCode.Calculator
            public final void calculateHash(HashCode.Builder builder) {
                Pair pair = this.f$0;
                builder.append(pair.first).append(pair.second);
            }
        });
    }

    public boolean equals(Object obj) {
        return EqualsUtil.equals(this, obj, new EqualsUtil.EqualsComperator() { // from class: org.jivesoftware.smack.util.Pair$$ExternalSyntheticLambda1
            @Override // org.jivesoftware.smack.util.EqualsUtil.EqualsComperator
            public final void compare(EqualsUtil.Builder builder, Object obj2) {
                Pair pair = this.f$0;
                Pair pair2 = (Pair) obj2;
                builder.append(pair.first, pair2.first).append(pair.second, pair2.second);
            }
        });
    }
}
