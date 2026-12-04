package io.realm;

import java.util.Locale;

/* JADX INFO: compiled from: OrderedCollectionChangeSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface F {

    /* JADX INFO: compiled from: OrderedCollectionChangeSet.java */
    public static class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            return String.format(Locale.ENGLISH, "startIndex: %d, length: %d", Integer.valueOf(this.a), Integer.valueOf(this.b));
        }
    }

    /* JADX INFO: compiled from: OrderedCollectionChangeSet.java */
    public enum b {
        INITIAL,
        UPDATE,
        ERROR
    }
}
