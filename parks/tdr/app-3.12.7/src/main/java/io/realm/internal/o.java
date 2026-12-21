package io.realm.internal;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.realm.J;
import io.realm.Z;

/* JADX INFO: compiled from: RealmObjectProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface o extends Z {

    /* JADX INFO: compiled from: RealmObjectProxy.java */
    public static class a<E extends Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SuppressFBWarnings({"URF_UNREAD_PUBLIC_OR_PROTECTED_FIELD"})
        public int f34852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final E f34853b;

        public a(int i10, E e10) {
            this.f34852a = i10;
            this.f34853b = e10;
        }
    }

    J Kd();

    void jj();
}
