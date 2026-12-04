package io.realm;

/* JADX INFO: renamed from: io.realm.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmObject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1490c0 implements Z {
    public static <E extends Z> void Um(E e) {
        if (!(e instanceof io.realm.internal.o)) {
            throw new IllegalArgumentException("Object not managed by Realm, so it cannot be removed.");
        }
        io.realm.internal.o oVar = (io.realm.internal.o) e;
        if (oVar.wd().f() == null) {
            throw new IllegalStateException("Object malformed: missing object in Realm. Make sure to instantiate RealmObjects with Realm.createObject()");
        }
        if (oVar.wd().e() == null) {
            throw new IllegalStateException("Object malformed: missing Realm. Make sure to instantiate RealmObjects with Realm.createObject()");
        }
        oVar.wd().e().i();
        io.realm.internal.q qVarF = oVar.wd().f();
        qVarF.b().D(qVarF.T());
        oVar.wd().n(io.realm.internal.f.INSTANCE);
    }

    public static <E extends Z> boolean Vm(E e) {
        if (e instanceof io.realm.internal.o) {
            return ((io.realm.internal.o) e).wd().e().j0();
        }
        return false;
    }

    public static <E extends Z> boolean Wm(E e) {
        return e instanceof io.realm.internal.o;
    }

    public static <E extends Z> boolean Ym(E e) {
        if (!(e instanceof io.realm.internal.o)) {
            return e != null;
        }
        io.realm.internal.q qVarF = ((io.realm.internal.o) e).wd().f();
        return qVarF != null && qVarF.v();
    }

    public final void Tm() {
        Um(this);
    }

    public final boolean Xm() {
        return Ym(this);
    }
}
