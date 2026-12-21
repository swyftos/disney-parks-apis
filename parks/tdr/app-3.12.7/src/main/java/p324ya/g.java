package p324ya;

import Ca.e;
import Ka.l;
import Ua.s;
import android.os.SystemClock;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.K;
import p144kotlin.jvm.internal.N;

/* JADX INFO: compiled from: OperationLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u009a\u0001\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\b\b\u0002\u0010\u0010\u001a\u00020\f2\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0087\u0001\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\b\b\u0002\u0010\u0010\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lya/g;", "", "<init>", "()V", "T", "", "tag", "operationName", "Lkotlin/Function0;", "startDetails", "Lkotlin/Function1;", "resultDetails", "", "isError", "", "elapsedRealtime", "isEnabled", "LCa/e;", "block", "l", "(Ljava/lang/String;Ljava/lang/String;LKa/a;LKa/l;LKa/l;LKa/a;ZLKa/l;LCa/e;)Ljava/lang/Object;", "g", "(Ljava/lang/String;Ljava/lang/String;LKa/a;LKa/l;LKa/l;LKa/a;ZLKa/a;)Ljava/lang/Object;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f60977a = new g();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: OperationLogger.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a extends C4446q implements Ka.a<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f60978a = new a();

        a() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    /* JADX INFO: compiled from: OperationLogger.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.utils.logging.OperationLogger", f = "OperationLogger.kt", l = {23, 35}, m = "executeSuspend")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b<T> extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f60979j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f60980k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f60981l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f60982m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f60983n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f60984o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f60985p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f60986q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f60987r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f60988s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        long f60989t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f60990u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f60992w;

        b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f60990u = obj;
            this.f60992w |= Integer.MIN_VALUE;
            return g.this.l(null, null, null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: OperationLogger.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends C4446q implements Ka.a<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f60993a = new c();

        c() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // Ka.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    private g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object h(g gVar, String str, String str2, Ka.a aVar, l lVar, l lVar2, Ka.a aVar2, boolean z10, Ka.a aVar3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = new Ka.a() { // from class: ya.d
                @Override // Ka.a
                public final Object invoke() {
                    return g.i();
                }
            };
        }
        Ka.a aVar4 = aVar;
        if ((i10 & 8) != 0) {
            lVar = new l() { // from class: ya.e
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return g.j(obj2);
                }
            };
        }
        l lVar3 = lVar;
        if ((i10 & 16) != 0) {
            lVar2 = new l() { // from class: ya.f
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(g.k(obj2));
                }
            };
        }
        return gVar.g(str, str2, aVar4, lVar3, lVar2, (i10 & 32) != 0 ? a.f60978a : aVar2, (i10 & 64) != 0 ? false : z10, aVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(Object obj) {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(Object obj) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object m(g gVar, String str, String str2, Ka.a aVar, l lVar, l lVar2, Ka.a aVar2, boolean z10, l lVar3, e eVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = new Ka.a() { // from class: ya.a
                @Override // Ka.a
                public final Object invoke() {
                    return g.n();
                }
            };
        }
        Ka.a aVar3 = aVar;
        if ((i10 & 8) != 0) {
            lVar = new l() { // from class: ya.b
                @Override // Ka.l
                public final Object invoke(Object obj2) {
                    return g.o(obj2);
                }
            };
        }
        return gVar.l(str, str2, aVar3, lVar, (i10 & 16) != 0 ? new l() { // from class: ya.c
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(g.p(obj2));
            }
        } : lVar2, (i10 & 32) != 0 ? c.f60993a : aVar2, (i10 & 64) != 0 ? false : z10, lVar3, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String n() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(Object obj) {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(Object obj) {
        return false;
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Object] */
    public final <T> T g(String tag, String operationName, Ka.a<String> startDetails, l<? super T, String> resultDetails, l<? super T, Boolean> isError, Ka.a<Long> elapsedRealtime, boolean isEnabled, Ka.a<? extends T> block) {
        String str;
        String strInvoke;
        boolean zBooleanValue;
        String str2;
        C4448t.f(tag, "tag");
        C4448t.f(operationName, "operationName");
        C4448t.f(startDetails, "startDetails");
        C4448t.f(resultDetails, "resultDetails");
        C4448t.f(isError, "isError");
        C4448t.f(elapsedRealtime, "elapsedRealtime");
        C4448t.f(block, "block");
        if (!isEnabled) {
            return block.invoke();
        }
        long jLongValue = elapsedRealtime.invoke().longValue();
        String str3 = null;
        try {
            String strInvoke2 = startDetails.invoke();
            if (s.i0(strInvoke2)) {
                strInvoke2 = null;
            }
            String str4 = strInvoke2;
            if (str4 != null) {
                str2 = " " + str4;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            str = "";
            try {
                jc.a.INSTANCE.h(tag).f("[START] " + operationName + str2, new Object[0]);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = "";
        }
        try {
            T tInvoke = block.invoke();
            try {
                strInvoke = resultDetails.invoke(tInvoke);
            } catch (Throwable unused3) {
                strInvoke = str;
            }
            try {
                zBooleanValue = isError.invoke(tInvoke).booleanValue();
            } catch (Throwable unused4) {
                zBooleanValue = false;
            }
            try {
                long jLongValue2 = elapsedRealtime.invoke().longValue() - jLongValue;
                if (s.i0(strInvoke)) {
                    strInvoke = null;
                }
                String str5 = strInvoke;
                if (str5 != null) {
                    str3 = " " + str5;
                }
                String str6 = "[COMPLETE] " + operationName + " succeeded=true [durationMs=" + jLongValue2 + "]" + (str3 == null ? str : str3);
                if (zBooleanValue) {
                    jc.a.INSTANCE.h(tag).b(str6, new Object[0]);
                } else {
                    jc.a.INSTANCE.h(tag).f(str6, new Object[0]);
                }
            } catch (Throwable unused5) {
            }
            return tInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    long jLongValue3 = elapsedRealtime.invoke().longValue() - jLongValue;
                    String str7 = !s.i0(str) ? str : null;
                    if (str7 != null) {
                        str3 = " " + str7;
                    }
                    jc.a.INSTANCE.h(tag).d(th, "[COMPLETE] " + operationName + " succeeded=false [durationMs=" + jLongValue3 + "]" + (str3 == null ? str : str3), new Object[0]);
                } catch (Throwable unused6) {
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:61:0x018b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0191 A[Catch: all -> 0x01fe, TryCatch #10 {all -> 0x01fe, blocks: (B:58:0x0173, B:62:0x018d, B:64:0x0191, B:68:0x01a5, B:70:0x01d0, B:71:0x01e1, B:73:0x01e5, B:74:0x01f2), top: B:127:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0 A[Catch: all -> 0x01fe, TryCatch #10 {all -> 0x01fe, blocks: (B:58:0x0173, B:62:0x018d, B:64:0x0191, B:68:0x01a5, B:70:0x01d0, B:71:0x01e1, B:73:0x01e5, B:74:0x01f2), top: B:127:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e1 A[Catch: all -> 0x01fe, TryCatch #10 {all -> 0x01fe, blocks: (B:58:0x0173, B:62:0x018d, B:64:0x0191, B:68:0x01a5, B:70:0x01d0, B:71:0x01e1, B:73:0x01e5, B:74:0x01f2), top: B:127:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e5 A[Catch: all -> 0x01fe, TryCatch #10 {all -> 0x01fe, blocks: (B:58:0x0173, B:62:0x018d, B:64:0x0191, B:68:0x01a5, B:70:0x01d0, B:71:0x01e1, B:73:0x01e5, B:74:0x01f2), top: B:127:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f2 A[Catch: all -> 0x01fe, TRY_LEAVE, TryCatch #10 {all -> 0x01fe, blocks: (B:58:0x0173, B:62:0x018d, B:64:0x0191, B:68:0x01a5, B:70:0x01d0, B:71:0x01e1, B:73:0x01e5, B:74:0x01f2), top: B:127:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0191, please report this as an issue */
    public final <T> Object l(String str, String str2, Ka.a<String> aVar, l<? super T, String> lVar, l<? super T, Boolean> lVar2, Ka.a<Long> aVar2, boolean z10, l<? super e<? super T>, ? extends Object> lVar3, e<? super T> eVar) {
        b bVar;
        long jLongValue;
        String str3;
        String str4;
        N n10;
        K k10;
        N n11;
        Ka.a<Long> aVar3;
        String str5;
        String str6;
        Ka.a<Long> aVar4;
        K k11;
        String str7;
        N n12;
        l<? super T, String> lVar4;
        String str8;
        N n13;
        l<? super T, Boolean> lVar5;
        String str9;
        T t10;
        String str10;
        String str11;
        String str12 = str2;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f60992w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f60992w = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f60990u;
        Object objF = Da.b.f();
        int i11 = bVar.f60992w;
        String str13 = "";
        String str14 = null;
        if (i11 == 0) {
            p337za.s.b(obj);
            if (z10) {
                jLongValue = aVar2.invoke().longValue();
                try {
                    String strInvoke = aVar.invoke();
                    if (s.i0(strInvoke)) {
                        strInvoke = null;
                    }
                    String str15 = strInvoke;
                    if (str15 != null) {
                        str9 = " " + str15;
                    } else {
                        str9 = null;
                    }
                    if (str9 == null) {
                        str9 = "";
                    }
                    jc.a.b bVarH = jc.a.INSTANCE.h(str);
                    str4 = "]";
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        str3 = " [durationMs=";
                        try {
                            sb2.append("[START] ");
                            sb2.append(str12);
                            sb2.append(str9);
                            bVarH.f(sb2.toString(), new Object[0]);
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        str3 = " [durationMs=";
                    }
                } catch (Throwable unused3) {
                    str3 = " [durationMs=";
                    str4 = "]";
                }
                n10 = new N();
                n10.f47257a = "";
                k10 = new K();
                K k12 = new K();
                n11 = new N();
                try {
                    bVar.f60979j = this;
                    bVar.f60980k = str;
                    bVar.f60981l = str12;
                    bVar.f60982m = lVar;
                    bVar.f60983n = lVar2;
                    aVar3 = aVar2;
                    try {
                        bVar.f60984o = aVar3;
                        bVar.f60985p = n10;
                        bVar.f60986q = k10;
                        bVar.f60987r = k12;
                        bVar.f60988s = n11;
                        bVar.f60989t = jLongValue;
                        bVar.f60992w = 2;
                        Object objInvoke = lVar3.invoke(bVar);
                        if (objInvoke != objF) {
                            aVar4 = aVar3;
                            k11 = k12;
                            n12 = n11;
                            str7 = str;
                            lVar4 = lVar;
                            str8 = str12;
                            n13 = n10;
                            obj = objInvoke;
                            lVar5 = lVar2;
                            n13.f47257a = (T) lVar4.invoke(obj);
                            k10.f47254a = lVar5.invoke(obj).booleanValue();
                            k11.f47254a = true;
                            long jLongValue2 = aVar4.invoke().longValue() - jLongValue;
                            t10 = n13.f47257a;
                            if (!s.i0((String) t10)) {
                                t10 = (T) null;
                            }
                            str10 = t10;
                            if (str10 != null) {
                                str14 = " " + str10;
                            }
                            if (str14 == null) {
                                str13 = str14;
                            }
                            str11 = "[COMPLETE] " + str8 + " succeeded=" + k11.f47254a + str3 + jLongValue2 + str4 + str13;
                            if (n12.f47257a != null) {
                                jc.a.INSTANCE.h(str7).d((Throwable) n12.f47257a, str11, new Object[0]);
                            } else if (k10.f47254a) {
                                jc.a.INSTANCE.h(str7).b(str11, new Object[0]);
                            } else {
                                jc.a.INSTANCE.h(str7).f(str11, new Object[0]);
                            }
                            return obj;
                        }
                    } catch (Throwable 
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                        	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        */
                    /*
                        Method dump skipped, instruction units count: 676
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p324ya.g.l(java.lang.String, java.lang.String, Ka.a, Ka.l, Ka.l, Ka.a, boolean, Ka.l, Ca.e):java.lang.Object");
                }
            }
