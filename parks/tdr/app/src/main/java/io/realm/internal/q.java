package io.realm.internal;

import io.realm.RealmFieldType;
import io.realm.internal.core.NativeRealmAny;
import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: compiled from: Row.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface q {
    String[] C();

    boolean D(long j);

    long E(long j);

    OsList G(long j);

    Date H(long j);

    void J(long j);

    long K(String str);

    OsMap L(long j);

    boolean N(long j);

    String O(long j);

    OsMap P(long j, RealmFieldType realmFieldType);

    RealmFieldType Q(long j);

    void R(long j, double d);

    long T();

    void a(long j, String str);

    Table b();

    UUID g(long j);

    void i(long j, long j2);

    void j(long j, long j2);

    boolean k(long j);

    OsSet l(long j, RealmFieldType realmFieldType);

    NativeRealmAny m(long j);

    void n(long j);

    byte[] o(long j);

    double p(long j);

    long q(long j);

    float r(long j);

    OsList s(long j, RealmFieldType realmFieldType);

    void t(long j, Date date);

    void u(long j, byte[] bArr);

    boolean v();

    Decimal128 w(long j);

    void x(long j, boolean z);

    OsSet y(long j);

    ObjectId z(long j);
}
