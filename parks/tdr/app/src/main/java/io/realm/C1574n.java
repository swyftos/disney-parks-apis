package io.realm;

import io.realm.internal.CheckedRow;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectStore;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.OsSharedRealm;
import io.realm.internal.Table;

/* JADX INFO: renamed from: io.realm.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DynamicRealm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1574n extends AbstractC1477a {
    private final AbstractC1514g0 l;

    /* JADX INFO: renamed from: io.realm.n$a */
    /* JADX INFO: compiled from: DynamicRealm.java */
    class a implements S.b {
        final /* synthetic */ S a;

        a(S s) {
            this.a = s;
        }

        @Override // io.realm.S.b
        public void a(int i) {
            if (i <= 0 && !this.a.i().s() && OsObjectStore.d(C1574n.this.e) == -1) {
                C1574n.this.e.beginTransaction();
                if (OsObjectStore.d(C1574n.this.e) == -1) {
                    OsObjectStore.f(C1574n.this.e, -1L);
                }
                C1574n.this.e.commitTransaction();
            }
        }
    }

    private C1574n(S s, OsSharedRealm.a aVar) {
        super(s, (OsSchemaInfo) null, aVar);
        S.m(s.i(), new a(s));
        this.l = new A(this);
    }

    static C1574n E0(S s, OsSharedRealm.a aVar) {
        return new C1574n(s, aVar);
    }

    static C1574n F0(OsSharedRealm osSharedRealm) {
        return new C1574n(osSharedRealm);
    }

    public DynamicRealmObject K0(String str, Object obj) {
        return new DynamicRealmObject(this, CheckedRow.h(OsObject.createWithPrimaryKey(this.l.n(str), obj)));
    }

    public RealmQuery<DynamicRealmObject> L0(String str) {
        i();
        if (this.e.hasTable(Table.u(str))) {
            return RealmQuery.h(this, str);
        }
        throw new IllegalArgumentException("Class does not exist in the Realm and cannot be queried: " + str);
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ U U() {
        return super.U();
    }

    @Override // io.realm.AbstractC1477a
    public AbstractC1514g0 Y() {
        return this.l;
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ boolean b0() {
        return super.b0();
    }

    @Override // io.realm.AbstractC1477a, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ String getPath() {
        return super.getPath();
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ boolean j0() {
        return super.j0();
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ boolean q0() {
        return super.q0();
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ void w0() {
        super.w0();
    }

    private C1574n(OsSharedRealm osSharedRealm) {
        super(osSharedRealm);
        this.l = new A(this);
    }
}
