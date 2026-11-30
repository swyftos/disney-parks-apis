package com.snap.camerakit.internal;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x54 implements d03 {
    public final yd a;
    public final pm0 b;
    public final pm0 c;
    public final yd1 d;
    public final yd1 e;
    public final yd1 f;
    public final yd1 g;
    public final le h;
    public final pm0 i;
    public final pm0 j;
    public final xu3 k;
    public final pm0 l;
    public final yd1 m;

    public x54(u26 u26Var, yd ydVar, b56 b56Var, j83 j83Var, bd4 bd4Var, Long l, Long l2, Boolean bool, qa4 qa4Var) {
        this.a = ydVar;
        pm0 pm0VarA = pm0.a(b56Var);
        this.b = pm0VarA;
        pm0 pm0VarA2 = pm0.a(j83Var);
        this.c = pm0VarA2;
        z02 z02Var = new z02(ld5.a);
        this.d = z02Var;
        z02 z02Var2 = new z02(new n35(pm0.a(bd4Var)));
        this.e = z02Var2;
        z02 z02Var3 = new z02(new kt4(z02Var2));
        this.f = z02Var3;
        z02 z02Var4 = new z02(new ox5(z02Var2));
        this.g = z02Var4;
        int i = le.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kw.a(3));
        ag0 ag0Var = ag0.ICON;
        if (ag0Var == null) {
            throw new NullPointerException("key");
        }
        linkedHashMap.put(ag0Var, z02Var);
        ag0 ag0Var2 = ag0.CONTENT;
        if (ag0Var2 == null) {
            throw new NullPointerException("key");
        }
        linkedHashMap.put(ag0Var2, z02Var3);
        ag0 ag0Var3 = ag0.ASSET;
        if (ag0Var3 == null) {
            throw new NullPointerException("key");
        }
        linkedHashMap.put(ag0Var3, z02Var4);
        le leVar = new le(linkedHashMap);
        this.h = leVar;
        pm0 pm0VarA3 = pm0.a(l);
        this.i = pm0VarA3;
        pm0 pm0VarA4 = pm0.a(l2);
        this.j = pm0VarA4;
        xu3 xu3Var = new xu3(u26Var);
        this.k = xu3Var;
        pm0 pm0VarA5 = pm0.a(qa4Var);
        this.l = pm0VarA5;
        this.m = new z02(new i76(pm0VarA, pm0VarA2, leVar, pm0VarA3, pm0VarA4, xu3Var, pm0VarA5, pm0.a(bool)));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return k93.a(new qj4(this), null);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }
}
