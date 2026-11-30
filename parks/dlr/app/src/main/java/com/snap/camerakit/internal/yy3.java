package com.snap.camerakit.internal;

import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Currency;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class yy3 {
    public static final ov0 A;
    public static final v5 B;
    public static final mq a = new mq(Class.class, new p00(new ry3()));
    public static final mq b = new mq(BitSet.class, new p00(new xf()));
    public static final op1 c;
    public static final v00 d;
    public static final v00 e;
    public static final v00 f;
    public static final v00 g;
    public static final mq h;
    public static final mq i;
    public static final mq j;
    public static final bf1 k;
    public static final hp1 l;
    public static final fz1 m;
    public static final v00 n;
    public static final qt2 o;
    public static final n33 p;
    public static final mq q;
    public static final mq r;
    public static final mq s;
    public static final mq t;
    public static final mq u;
    public static final ov0 v;
    public static final mq w;
    public static final mq x;
    public static final cb0 y;
    public static final mq z;

    static {
        kf1 kf1Var = new kf1();
        c = new op1();
        d = new v00(Boolean.TYPE, Boolean.class, kf1Var);
        e = new v00(Byte.TYPE, Byte.class, new mz1());
        f = new v00(Short.TYPE, Short.class, new o92());
        g = new v00(Integer.TYPE, Integer.class, new oj2());
        h = new mq(AtomicInteger.class, new p00(new xt2()));
        i = new mq(AtomicBoolean.class, new p00(new w33()));
        j = new mq(AtomicIntegerArray.class, new p00(new b51()));
        k = new bf1();
        l = new hp1();
        m = new fz1();
        n = new v00(Character.TYPE, Character.class, new h92());
        fj2 fj2Var = new fj2();
        o = new qt2();
        p = new n33();
        q = new mq(String.class, fj2Var);
        r = new mq(StringBuilder.class, new od3());
        s = new mq(StringBuffer.class, new mo3());
        t = new mq(URL.class, new j94());
        u = new mq(URI.class, new pl4());
        v = new ov0(InetAddress.class, new lv4());
        w = new mq(UUID.class, new m55());
        x = new mq(Currency.class, new p00(new jf5()));
        y = new cb0(new gp5());
        z = new mq(Locale.class, new mz5());
        A = new ov0(rb2.class, new e96());
        B = new v5();
    }
}
