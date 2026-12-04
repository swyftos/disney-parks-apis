package io.realm.internal;

import io.realm.RealmFieldType;
import io.realm.internal.core.NativeRealmAny;
import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: compiled from: InvalidRow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public enum f implements q {
    INSTANCE;

    private RuntimeException U() {
        return new IllegalStateException("Object is no longer managed by Realm. Has it been deleted?");
    }

    @Override // io.realm.internal.q
    public String[] C() {
        throw U();
    }

    @Override // io.realm.internal.q
    public boolean D(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public long E(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public OsList G(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public Date H(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public void J(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public long K(String str) {
        throw U();
    }

    @Override // io.realm.internal.q
    public OsMap L(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public boolean N(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public String O(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public OsMap P(long j, RealmFieldType realmFieldType) {
        throw U();
    }

    @Override // io.realm.internal.q
    public RealmFieldType Q(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public void R(long j, double d) {
        throw U();
    }

    @Override // io.realm.internal.q
    public long T() {
        throw U();
    }

    @Override // io.realm.internal.q
    public void a(long j, String str) {
        throw U();
    }

    @Override // io.realm.internal.q
    public Table b() {
        throw U();
    }

    @Override // io.realm.internal.q
    public UUID g(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public void i(long j, long j2) {
        throw U();
    }

    @Override // io.realm.internal.q
    public void j(long j, long j2) {
        throw U();
    }

    @Override // io.realm.internal.q
    public boolean k(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public OsSet l(long j, RealmFieldType realmFieldType) {
        throw U();
    }

    @Override // io.realm.internal.q
    public NativeRealmAny m(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public void n(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public byte[] o(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public double p(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public long q(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public float r(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public OsList s(long j, RealmFieldType realmFieldType) {
        throw U();
    }

    @Override // io.realm.internal.q
    public void t(long j, Date date) {
        throw U();
    }

    @Override // io.realm.internal.q
    public void u(long j, byte[] bArr) {
        throw U();
    }

    @Override // io.realm.internal.q
    public boolean v() {
        return false;
    }

    @Override // io.realm.internal.q
    public Decimal128 w(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public void x(long j, boolean z) {
        throw U();
    }

    @Override // io.realm.internal.q
    public OsSet y(long j) {
        throw U();
    }

    @Override // io.realm.internal.q
    public ObjectId z(long j) {
        throw U();
    }
}
