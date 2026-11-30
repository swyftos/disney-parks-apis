package com.assaabloy.seos.c.c;

import com.assaabloy.seos.c.j.r;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface d {
    List<com.assaabloy.seos.c.d.a> a();

    void b();

    default boolean b(byte[] bArr) {
        return e(bArr).b();
    }

    g.b c(g gVar);

    i c();

    e d();

    a e();

    r<com.assaabloy.seos.c.d.a> e(byte[] bArr);

    default g f() {
        return new g();
    }

    default boolean g() {
        return true;
    }

    default void j() {
    }
}
