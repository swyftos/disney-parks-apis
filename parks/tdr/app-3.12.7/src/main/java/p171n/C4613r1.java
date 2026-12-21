package p171n;

import java.util.ArrayList;
import java.util.List;
import p300x.t0;
import p300x.u0;

/* JADX INFO: renamed from: n.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GuaranteedConfigurationsUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C4613r1 {
    public static List<t0> a(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f());
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            arrayList.addAll(h());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(e());
        }
        if (z10) {
            arrayList.addAll(j());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(c());
        }
        if (i10 == 3) {
            arrayList.addAll(g());
        }
        return arrayList;
    }

    public static List<t0> b() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        u0.a aVar = u0.a.MAXIMUM;
        t0Var.a(u0.a(bVar, aVar));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        u0.b bVar2 = u0.b.YUV;
        t0Var2.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        u0.a aVar2 = u0.a.PREVIEW;
        t0Var3.a(u0.a(bVar, aVar2));
        u0.b bVar3 = u0.b.JPEG;
        t0Var3.a(u0.a(bVar3, aVar));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        t0Var4.a(u0.a(bVar, aVar2));
        t0Var4.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        t0Var5.a(u0.a(bVar2, aVar2));
        t0Var5.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.a(bVar, aVar2));
        u0.a aVar3 = u0.a.RECORD;
        t0Var6.a(u0.a(bVar, aVar3));
        arrayList.add(t0Var6);
        t0 t0Var7 = new t0();
        t0Var7.a(u0.a(bVar, aVar2));
        t0Var7.a(u0.a(bVar, aVar3));
        t0Var7.a(u0.a(bVar2, aVar3));
        arrayList.add(t0Var7);
        t0 t0Var8 = new t0();
        t0Var8.a(u0.a(bVar, aVar2));
        t0Var8.a(u0.a(bVar, aVar3));
        t0Var8.a(u0.a(bVar3, aVar3));
        arrayList.add(t0Var8);
        return arrayList;
    }

    public static List<t0> c() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        u0.a aVar = u0.a.PREVIEW;
        t0Var.a(u0.a(bVar, aVar));
        u0.a aVar2 = u0.a.MAXIMUM;
        t0Var.a(u0.a(bVar, aVar2));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        t0Var2.a(u0.a(bVar, aVar));
        u0.b bVar2 = u0.b.YUV;
        t0Var2.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        t0Var3.a(u0.a(bVar2, aVar));
        t0Var3.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var3);
        return arrayList;
    }

    public static List<t0> d() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.YUV;
        u0.a aVar = u0.a.s1440p;
        t0Var.a(u0.a(bVar, aVar));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        u0.b bVar2 = u0.b.PRIV;
        t0Var2.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        u0.b bVar3 = u0.b.JPEG;
        t0Var3.a(u0.a(bVar3, aVar));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        u0.a aVar2 = u0.a.s720p;
        t0Var4.a(u0.a(bVar, aVar2));
        t0Var4.a(u0.a(bVar3, aVar));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        t0Var5.a(u0.a(bVar2, aVar2));
        t0Var5.a(u0.a(bVar3, aVar));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.a(bVar, aVar2));
        t0Var6.a(u0.a(bVar, aVar));
        arrayList.add(t0Var6);
        t0 t0Var7 = new t0();
        t0Var7.a(u0.a(bVar, aVar2));
        t0Var7.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var7);
        t0 t0Var8 = new t0();
        t0Var8.a(u0.a(bVar2, aVar2));
        t0Var8.a(u0.a(bVar, aVar));
        arrayList.add(t0Var8);
        t0 t0Var9 = new t0();
        t0Var9.a(u0.a(bVar2, aVar2));
        t0Var9.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var9);
        return arrayList;
    }

    public static List<t0> e() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        u0.a aVar = u0.a.PREVIEW;
        t0Var.a(u0.a(bVar, aVar));
        u0.a aVar2 = u0.a.MAXIMUM;
        t0Var.a(u0.a(bVar, aVar2));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        t0Var2.a(u0.a(bVar, aVar));
        u0.b bVar2 = u0.b.YUV;
        t0Var2.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        t0Var3.a(u0.a(bVar2, aVar));
        t0Var3.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        t0Var4.a(u0.a(bVar, aVar));
        t0Var4.a(u0.a(bVar, aVar));
        t0Var4.a(u0.a(u0.b.JPEG, aVar2));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        u0.a aVar3 = u0.a.VGA;
        t0Var5.a(u0.a(bVar2, aVar3));
        t0Var5.a(u0.a(bVar, aVar));
        t0Var5.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.a(bVar2, aVar3));
        t0Var6.a(u0.a(bVar2, aVar));
        t0Var6.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var6);
        return arrayList;
    }

    public static List<t0> f() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        u0.a aVar = u0.a.MAXIMUM;
        t0Var.a(u0.a(bVar, aVar));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        u0.b bVar2 = u0.b.JPEG;
        t0Var2.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        u0.b bVar3 = u0.b.YUV;
        t0Var3.a(u0.a(bVar3, aVar));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        u0.a aVar2 = u0.a.PREVIEW;
        t0Var4.a(u0.a(bVar, aVar2));
        t0Var4.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        t0Var5.a(u0.a(bVar3, aVar2));
        t0Var5.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.a(bVar, aVar2));
        t0Var6.a(u0.a(bVar, aVar2));
        arrayList.add(t0Var6);
        t0 t0Var7 = new t0();
        t0Var7.a(u0.a(bVar, aVar2));
        t0Var7.a(u0.a(bVar3, aVar2));
        arrayList.add(t0Var7);
        t0 t0Var8 = new t0();
        t0Var8.a(u0.a(bVar, aVar2));
        t0Var8.a(u0.a(bVar3, aVar2));
        t0Var8.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var8);
        return arrayList;
    }

    public static List<t0> g() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        u0.a aVar = u0.a.PREVIEW;
        t0Var.a(u0.a(bVar, aVar));
        u0.a aVar2 = u0.a.VGA;
        t0Var.a(u0.a(bVar, aVar2));
        u0.b bVar2 = u0.b.YUV;
        u0.a aVar3 = u0.a.MAXIMUM;
        t0Var.a(u0.a(bVar2, aVar3));
        u0.b bVar3 = u0.b.RAW;
        t0Var.a(u0.a(bVar3, aVar3));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        t0Var2.a(u0.a(bVar, aVar));
        t0Var2.a(u0.a(bVar, aVar2));
        t0Var2.a(u0.a(u0.b.JPEG, aVar3));
        t0Var2.a(u0.a(bVar3, aVar3));
        arrayList.add(t0Var2);
        return arrayList;
    }

    public static List<t0> h() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        u0.a aVar = u0.a.PREVIEW;
        t0Var.a(u0.a(bVar, aVar));
        u0.a aVar2 = u0.a.RECORD;
        t0Var.a(u0.a(bVar, aVar2));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        t0Var2.a(u0.a(bVar, aVar));
        u0.b bVar2 = u0.b.YUV;
        t0Var2.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        t0Var3.a(u0.a(bVar2, aVar));
        t0Var3.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        t0Var4.a(u0.a(bVar, aVar));
        t0Var4.a(u0.a(bVar, aVar2));
        u0.b bVar3 = u0.b.JPEG;
        t0Var4.a(u0.a(bVar3, aVar2));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        t0Var5.a(u0.a(bVar, aVar));
        t0Var5.a(u0.a(bVar2, aVar2));
        t0Var5.a(u0.a(bVar3, aVar2));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.a(bVar2, aVar));
        t0Var6.a(u0.a(bVar2, aVar));
        t0Var6.a(u0.a(bVar3, u0.a.MAXIMUM));
        arrayList.add(t0Var6);
        return arrayList;
    }

    public static List<t0> i() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        u0.a aVar = u0.a.s1440p;
        t0Var.a(u0.a(bVar, aVar));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        u0.b bVar2 = u0.b.YUV;
        t0Var2.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        t0Var3.a(u0.a(bVar, aVar));
        u0.b bVar3 = u0.b.JPEG;
        u0.a aVar2 = u0.a.MAXIMUM;
        t0Var3.a(u0.a(bVar3, aVar2));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        t0Var4.a(u0.a(bVar2, aVar));
        t0Var4.a(u0.a(bVar3, aVar2));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        t0Var5.a(u0.a(bVar, aVar));
        t0Var5.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.a(bVar2, aVar));
        t0Var6.a(u0.a(bVar2, aVar2));
        arrayList.add(t0Var6);
        t0 t0Var7 = new t0();
        u0.a aVar3 = u0.a.PREVIEW;
        t0Var7.a(u0.a(bVar, aVar3));
        t0Var7.a(u0.a(bVar, aVar));
        arrayList.add(t0Var7);
        t0 t0Var8 = new t0();
        t0Var8.a(u0.a(bVar2, aVar3));
        t0Var8.a(u0.a(bVar, aVar));
        arrayList.add(t0Var8);
        t0 t0Var9 = new t0();
        t0Var9.a(u0.a(bVar, aVar3));
        t0Var9.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var9);
        t0 t0Var10 = new t0();
        t0Var10.a(u0.a(bVar2, aVar3));
        t0Var10.a(u0.a(bVar2, aVar));
        arrayList.add(t0Var10);
        return arrayList;
    }

    public static List<t0> j() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.RAW;
        u0.a aVar = u0.a.MAXIMUM;
        t0Var.a(u0.a(bVar, aVar));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        u0.b bVar2 = u0.b.PRIV;
        u0.a aVar2 = u0.a.PREVIEW;
        t0Var2.a(u0.a(bVar2, aVar2));
        t0Var2.a(u0.a(bVar, aVar));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        u0.b bVar3 = u0.b.YUV;
        t0Var3.a(u0.a(bVar3, aVar2));
        t0Var3.a(u0.a(bVar, aVar));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        t0Var4.a(u0.a(bVar2, aVar2));
        t0Var4.a(u0.a(bVar2, aVar2));
        t0Var4.a(u0.a(bVar, aVar));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        t0Var5.a(u0.a(bVar2, aVar2));
        t0Var5.a(u0.a(bVar3, aVar2));
        t0Var5.a(u0.a(bVar, aVar));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.a(bVar3, aVar2));
        t0Var6.a(u0.a(bVar3, aVar2));
        t0Var6.a(u0.a(bVar, aVar));
        arrayList.add(t0Var6);
        t0 t0Var7 = new t0();
        t0Var7.a(u0.a(bVar2, aVar2));
        u0.b bVar4 = u0.b.JPEG;
        t0Var7.a(u0.a(bVar4, aVar));
        t0Var7.a(u0.a(bVar, aVar));
        arrayList.add(t0Var7);
        t0 t0Var8 = new t0();
        t0Var8.a(u0.a(bVar3, aVar2));
        t0Var8.a(u0.a(bVar4, aVar));
        t0Var8.a(u0.a(bVar, aVar));
        arrayList.add(t0Var8);
        return arrayList;
    }

    public static List<t0> k() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.PRIV;
        u0.a aVar = u0.a.s1440p;
        t0Var.a(u0.b(bVar, aVar, 4L));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        u0.b bVar2 = u0.b.YUV;
        t0Var2.a(u0.b(bVar2, aVar, 4L));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        u0.a aVar2 = u0.a.RECORD;
        t0Var3.a(u0.b(bVar, aVar2, 3L));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        t0Var4.a(u0.b(bVar2, aVar2, 3L));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        u0.b bVar3 = u0.b.JPEG;
        u0.a aVar3 = u0.a.MAXIMUM;
        t0Var5.a(u0.b(bVar3, aVar3, 2L));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.b(bVar2, aVar3, 2L));
        arrayList.add(t0Var6);
        t0 t0Var7 = new t0();
        u0.a aVar4 = u0.a.PREVIEW;
        t0Var7.a(u0.b(bVar, aVar4, 1L));
        t0Var7.a(u0.b(bVar3, aVar3, 2L));
        arrayList.add(t0Var7);
        t0 t0Var8 = new t0();
        t0Var8.a(u0.b(bVar, aVar4, 1L));
        t0Var8.a(u0.b(bVar2, aVar3, 2L));
        arrayList.add(t0Var8);
        t0 t0Var9 = new t0();
        t0Var9.a(u0.b(bVar, aVar4, 1L));
        t0Var9.a(u0.b(bVar, aVar2, 3L));
        arrayList.add(t0Var9);
        t0 t0Var10 = new t0();
        t0Var10.a(u0.b(bVar, aVar4, 1L));
        t0Var10.a(u0.b(bVar2, aVar2, 3L));
        arrayList.add(t0Var10);
        t0 t0Var11 = new t0();
        t0Var11.a(u0.b(bVar, aVar4, 1L));
        t0Var11.a(u0.b(bVar2, aVar4, 1L));
        arrayList.add(t0Var11);
        t0 t0Var12 = new t0();
        t0Var12.a(u0.b(bVar, aVar4, 1L));
        t0Var12.a(u0.b(bVar, aVar2, 3L));
        t0Var12.a(u0.b(bVar3, aVar2, 2L));
        arrayList.add(t0Var12);
        t0 t0Var13 = new t0();
        t0Var13.a(u0.b(bVar, aVar4, 1L));
        t0Var13.a(u0.b(bVar2, aVar2, 3L));
        t0Var13.a(u0.b(bVar3, aVar2, 2L));
        arrayList.add(t0Var13);
        t0 t0Var14 = new t0();
        t0Var14.a(u0.b(bVar, aVar4, 1L));
        t0Var14.a(u0.b(bVar2, aVar4, 1L));
        t0Var14.a(u0.b(bVar3, aVar3, 2L));
        arrayList.add(t0Var14);
        return arrayList;
    }

    public static List<t0> l() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.JPEG_R;
        u0.a aVar = u0.a.MAXIMUM;
        t0Var.a(u0.a(bVar, aVar));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        t0Var2.a(u0.a(u0.b.PRIV, u0.a.PREVIEW));
        t0Var2.a(u0.a(bVar, aVar));
        arrayList.add(t0Var2);
        return arrayList;
    }

    public static List<t0> m() {
        ArrayList arrayList = new ArrayList();
        t0 t0Var = new t0();
        u0.b bVar = u0.b.YUV;
        u0.a aVar = u0.a.ULTRA_MAXIMUM;
        t0Var.a(u0.a(bVar, aVar));
        u0.b bVar2 = u0.b.PRIV;
        u0.a aVar2 = u0.a.PREVIEW;
        t0Var.a(u0.a(bVar2, aVar2));
        u0.a aVar3 = u0.a.RECORD;
        t0Var.a(u0.a(bVar2, aVar3));
        arrayList.add(t0Var);
        t0 t0Var2 = new t0();
        u0.b bVar3 = u0.b.JPEG;
        t0Var2.a(u0.a(bVar3, aVar));
        t0Var2.a(u0.a(bVar2, aVar2));
        t0Var2.a(u0.a(bVar2, aVar3));
        arrayList.add(t0Var2);
        t0 t0Var3 = new t0();
        u0.b bVar4 = u0.b.RAW;
        t0Var3.a(u0.a(bVar4, aVar));
        t0Var3.a(u0.a(bVar2, aVar2));
        t0Var3.a(u0.a(bVar2, aVar3));
        arrayList.add(t0Var3);
        t0 t0Var4 = new t0();
        t0Var4.a(u0.a(bVar, aVar));
        t0Var4.a(u0.a(bVar2, aVar2));
        u0.a aVar4 = u0.a.MAXIMUM;
        t0Var4.a(u0.a(bVar3, aVar4));
        arrayList.add(t0Var4);
        t0 t0Var5 = new t0();
        t0Var5.a(u0.a(bVar3, aVar));
        t0Var5.a(u0.a(bVar2, aVar2));
        t0Var5.a(u0.a(bVar3, aVar4));
        arrayList.add(t0Var5);
        t0 t0Var6 = new t0();
        t0Var6.a(u0.a(bVar4, aVar));
        t0Var6.a(u0.a(bVar2, aVar2));
        t0Var6.a(u0.a(bVar3, aVar4));
        arrayList.add(t0Var6);
        t0 t0Var7 = new t0();
        t0Var7.a(u0.a(bVar, aVar));
        t0Var7.a(u0.a(bVar2, aVar2));
        t0Var7.a(u0.a(bVar, aVar4));
        arrayList.add(t0Var7);
        t0 t0Var8 = new t0();
        t0Var8.a(u0.a(bVar3, aVar));
        t0Var8.a(u0.a(bVar2, aVar2));
        t0Var8.a(u0.a(bVar, aVar4));
        arrayList.add(t0Var8);
        t0 t0Var9 = new t0();
        t0Var9.a(u0.a(bVar4, aVar));
        t0Var9.a(u0.a(bVar2, aVar2));
        t0Var9.a(u0.a(bVar, aVar4));
        arrayList.add(t0Var9);
        t0 t0Var10 = new t0();
        t0Var10.a(u0.a(bVar, aVar));
        t0Var10.a(u0.a(bVar2, aVar2));
        t0Var10.a(u0.a(bVar4, aVar4));
        arrayList.add(t0Var10);
        t0 t0Var11 = new t0();
        t0Var11.a(u0.a(bVar3, aVar));
        t0Var11.a(u0.a(bVar2, aVar2));
        t0Var11.a(u0.a(bVar4, aVar4));
        arrayList.add(t0Var11);
        t0 t0Var12 = new t0();
        t0Var12.a(u0.a(bVar4, aVar));
        t0Var12.a(u0.a(bVar2, aVar2));
        t0Var12.a(u0.a(bVar4, aVar4));
        arrayList.add(t0Var12);
        return arrayList;
    }
}
