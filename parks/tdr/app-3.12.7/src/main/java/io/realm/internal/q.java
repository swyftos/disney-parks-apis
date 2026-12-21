package io.realm.internal;

import io.realm.RealmFieldType;
import io.realm.internal.core.NativeRealmAny;
import java.util.Date;
import java.util.UUID;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;

/* JADX INFO: compiled from: Row.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface q {
    ObjectId B(long j10);

    String[] C();

    boolean D(long j10);

    long F(long j10);

    OsList G(long j10);

    Date H(long j10);

    void I(long j10);

    long J(String str);

    OsMap K(long j10);

    boolean M(long j10);

    String O(long j10);

    OsMap P(long j10, RealmFieldType realmFieldType);

    RealmFieldType Q(long j10);

    void R(long j10, double d10);

    long S();

    void a(long j10, String str);

    Table b();

    UUID g(long j10);

    void i(long j10, long j11);

    void j(long j10, long j11);

    boolean k(long j10);

    OsSet l(long j10, RealmFieldType realmFieldType);

    NativeRealmAny m(long j10);

    void n(long j10);

    byte[] o(long j10);

    double p(long j10);

    long q(long j10);

    float r(long j10);

    OsList s(long j10, RealmFieldType realmFieldType);

    void t(long j10, Date date);

    void u(long j10, byte[] bArr);

    boolean v();

    Decimal128 w(long j10);

    void x(long j10, boolean z10);

    OsSet y(long j10);
}
