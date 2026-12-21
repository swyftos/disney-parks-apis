package io.realm.internal;

import io.realm.RealmFieldType;
import io.realm.internal.core.NativeRealmAny;
import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: compiled from: InvalidRow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public enum f implements q {
    INSTANCE;

    private RuntimeException T() {
        return new IllegalStateException("Object is no longer managed by Realm. Has it been deleted?");
    }

    @Override // io.realm.internal.q
    public ObjectId B(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public String[] C() {
        throw T();
    }

    @Override // io.realm.internal.q
    public boolean D(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public long F(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public OsList G(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public Date H(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public void I(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public long J(String str) {
        throw T();
    }

    @Override // io.realm.internal.q
    public OsMap K(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public boolean M(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public String O(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public OsMap P(long j10, RealmFieldType realmFieldType) {
        throw T();
    }

    @Override // io.realm.internal.q
    public RealmFieldType Q(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public void R(long j10, double d10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public long S() {
        throw T();
    }

    @Override // io.realm.internal.q
    public void a(long j10, String str) {
        throw T();
    }

    @Override // io.realm.internal.q
    public Table b() {
        throw T();
    }

    @Override // io.realm.internal.q
    public UUID g(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public void i(long j10, long j11) {
        throw T();
    }

    @Override // io.realm.internal.q
    public void j(long j10, long j11) {
        throw T();
    }

    @Override // io.realm.internal.q
    public boolean k(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public OsSet l(long j10, RealmFieldType realmFieldType) {
        throw T();
    }

    @Override // io.realm.internal.q
    public NativeRealmAny m(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public void n(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public byte[] o(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public double p(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public long q(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public float r(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public OsList s(long j10, RealmFieldType realmFieldType) {
        throw T();
    }

    @Override // io.realm.internal.q
    public void t(long j10, Date date) {
        throw T();
    }

    @Override // io.realm.internal.q
    public void u(long j10, byte[] bArr) {
        throw T();
    }

    @Override // io.realm.internal.q
    public boolean v() {
        return false;
    }

    @Override // io.realm.internal.q
    public Decimal128 w(long j10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public void x(long j10, boolean z10) {
        throw T();
    }

    @Override // io.realm.internal.q
    public OsSet y(long j10) {
        throw T();
    }
}
