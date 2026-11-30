package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class f0 implements j0 {
    private final String a;
    private final dc0.a b;
    private final com.google.crypto.tink.shaded.protobuf.h c;
    private final zb0.e0.c d;
    private final o0 e;
    private final Integer f;

    private f0(String str, dc0.a aVar, com.google.crypto.tink.shaded.protobuf.h hVar, zb0.e0.c cVar, o0 o0Var, Integer num) {
        this.a = str;
        this.b = aVar;
        this.c = hVar;
        this.d = cVar;
        this.e = o0Var;
        this.f = num;
    }

    public static f0 b(String str, com.google.crypto.tink.shaded.protobuf.h hVar, zb0.e0.c cVar, o0 o0Var, Integer num) throws GeneralSecurityException {
        if (o0Var == o0.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new f0(str, m0.b(str), hVar, cVar, o0Var, num);
    }

    @Override // com.google.crypto.tink.internal.j0
    public dc0.a a() {
        return this.b;
    }

    public Integer c() {
        return this.f;
    }

    public zb0.e0.c d() {
        return this.d;
    }

    public o0 e() {
        return this.e;
    }

    public String f() {
        return this.a;
    }

    public com.google.crypto.tink.shaded.protobuf.h g() {
        return this.c;
    }
}
