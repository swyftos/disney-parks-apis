package io.realm;

import io.realm.internal.CheckedRow;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectStore;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.OsSharedRealm;
import io.realm.internal.Table;

/* JADX INFO: renamed from: io.realm.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DynamicRealm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C3549n extends AbstractC3452a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AbstractC3489g0 f37499l;

    /* JADX INFO: renamed from: io.realm.n$a */
    /* JADX INFO: compiled from: DynamicRealm.java */
    class a implements S.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ S f37500a;

        a(S s10) {
            this.f37500a = s10;
        }

        @Override // io.realm.S.b
        public void a(int i10) {
            if (i10 <= 0 && !this.f37500a.i().s() && OsObjectStore.d(C3549n.this.f34661e) == -1) {
                C3549n.this.f34661e.beginTransaction();
                if (OsObjectStore.d(C3549n.this.f34661e) == -1) {
                    OsObjectStore.f(C3549n.this.f34661e, -1L);
                }
                C3549n.this.f34661e.commitTransaction();
            }
        }
    }

    private C3549n(S s10, OsSharedRealm.a aVar) {
        super(s10, (OsSchemaInfo) null, aVar);
        S.m(s10.i(), new a(s10));
        this.f37499l = new A(this);
    }

    static C3549n G0(OsSharedRealm osSharedRealm) {
        return new C3549n(osSharedRealm);
    }

    static C3549n y0(S s10, OsSharedRealm.a aVar) {
        return new C3549n(s10, aVar);
    }

    public DynamicRealmObject H0(String str, Object obj) {
        return new DynamicRealmObject(this, CheckedRow.h(OsObject.createWithPrimaryKey(this.f37499l.n(str), obj)));
    }

    public RealmQuery<DynamicRealmObject> L0(String str) {
        i();
        if (this.f34661e.hasTable(Table.u(str))) {
            return RealmQuery.h(this, str);
        }
        throw new IllegalArgumentException("Class does not exist in the Realm and cannot be queried: " + str);
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ U U() {
        return super.U();
    }

    @Override // io.realm.AbstractC3452a
    public AbstractC3489g0 W() {
        return this.f37499l;
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ boolean b0() {
        return super.b0();
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ boolean c0() {
        return super.c0();
    }

    @Override // io.realm.AbstractC3452a, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ String getPath() {
        return super.getPath();
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ boolean m0() {
        return super.m0();
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ void t0() {
        super.t0();
    }

    private C3549n(OsSharedRealm osSharedRealm) {
        super(osSharedRealm);
        this.f37499l = new A(this);
    }
}
