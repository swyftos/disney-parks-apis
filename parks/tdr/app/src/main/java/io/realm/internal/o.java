package io.realm.internal;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.realm.J;
import io.realm.Z;

/* JADX INFO: compiled from: RealmObjectProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface o extends Z {

    /* JADX INFO: compiled from: RealmObjectProxy.java */
    public static class a<E extends Z> {

        @SuppressFBWarnings({"URF_UNREAD_PUBLIC_OR_PROTECTED_FIELD"})
        public int a;
        public final E b;

        public a(int i, E e) {
            this.a = i;
            this.b = e;
        }
    }

    void Ki();

    J wd();
}
