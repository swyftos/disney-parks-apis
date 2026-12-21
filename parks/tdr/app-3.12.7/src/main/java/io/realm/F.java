package io.realm;

import java.util.Locale;

/* JADX INFO: compiled from: OrderedCollectionChangeSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface F {

    /* JADX INFO: compiled from: OrderedCollectionChangeSet.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f34525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f34526b;

        public a(int i10, int i11) {
            this.f34525a = i10;
            this.f34526b = i11;
        }

        public String toString() {
            return String.format(Locale.ENGLISH, "startIndex: %d, length: %d", Integer.valueOf(this.f34525a), Integer.valueOf(this.f34526b));
        }
    }

    /* JADX INFO: compiled from: OrderedCollectionChangeSet.java */
    public enum b {
        INITIAL,
        UPDATE,
        ERROR
    }
}
