package io.realm;

/* JADX INFO: renamed from: io.realm.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmObject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC3465c0 implements Z {
    public static <E extends Z> void An(E e10) {
        if (!(e10 instanceof io.realm.internal.o)) {
            throw new IllegalArgumentException("Object not managed by Realm, so it cannot be removed.");
        }
        io.realm.internal.o oVar = (io.realm.internal.o) e10;
        if (oVar.Kd().f() == null) {
            throw new IllegalStateException("Object malformed: missing object in Realm. Make sure to instantiate RealmObjects with Realm.createObject()");
        }
        if (oVar.Kd().e() == null) {
            throw new IllegalStateException("Object malformed: missing Realm. Make sure to instantiate RealmObjects with Realm.createObject()");
        }
        oVar.Kd().e().i();
        io.realm.internal.q qVarF = oVar.Kd().f();
        qVarF.b().D(qVarF.S());
        oVar.Kd().n(io.realm.internal.f.INSTANCE);
    }

    public static <E extends Z> boolean Bn(E e10) {
        if (e10 instanceof io.realm.internal.o) {
            return ((io.realm.internal.o) e10).Kd().e().c0();
        }
        return false;
    }

    public static <E extends Z> boolean Cn(E e10) {
        return e10 instanceof io.realm.internal.o;
    }

    public static <E extends Z> boolean En(E e10) {
        if (!(e10 instanceof io.realm.internal.o)) {
            return e10 != null;
        }
        io.realm.internal.q qVarF = ((io.realm.internal.o) e10).Kd().f();
        return qVarF != null && qVarF.v();
    }

    public final boolean Dn() {
        return En(this);
    }

    public final void zn() {
        An(this);
    }
}
