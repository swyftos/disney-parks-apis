package p275v0;

import Ka.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: v0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataMigrationInitializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lv0/g;", "T", "", "a", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C5347g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v0.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DataMigrationInitializer.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000b\u001a\u00020\n\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJI\u0010\u000f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lv0/g$a;", "", "<init>", "()V", "T", "", "Lv0/f;", "migrations", "Lv0/r;", "api", "Lza/G;", "c", "(Ljava/util/List;Lv0/r;LCa/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "LCa/e;", "b", "(Ljava/util/List;)LKa/p;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: v0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", l = {33}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lv0/r;", "api", "Lza/G;", "<anonymous>", "(Lv0/r;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
        static final class C0531a extends l implements p<r<T>, Ca.e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f56844j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f56845k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ List<InterfaceC5346f<T>> f56846l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0531a(List<? extends InterfaceC5346f<T>> list, Ca.e<? super C0531a> eVar) {
                super(2, eVar);
                this.f56846l = list;
            }

            @Override // Ka.p
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r<T> rVar, Ca.e<? super G> eVar) {
                return ((C0531a) create(rVar, eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                C0531a c0531a = new C0531a(this.f56846l, eVar);
                c0531a.f56845k = obj;
                return c0531a;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = Da.b.f();
                int i10 = this.f56844j;
                if (i10 == 0) {
                    s.b(obj);
                    r rVar = (r) this.f56845k;
                    Companion companion = C5347g.INSTANCE;
                    List<InterfaceC5346f<T>> list = this.f56846l;
                    this.f56844j = 1;
                    if (companion.c(list, rVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return G.f62060a;
            }
        }

        /* JADX INFO: renamed from: v0.g$a$b */
        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", l = {42, 57}, m = "runMigrations")
        @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        static final class b<T> extends d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f56847j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f56848k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            /* synthetic */ Object f56849l;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            int f56851n;

            b(Ca.e<? super b> eVar) {
                super(eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f56849l = obj;
                this.f56851n |= Integer.MIN_VALUE;
                return Companion.this.c(null, null, this);
            }
        }

        /* JADX INFO: renamed from: v0.g$a$c */
        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, d2 = {"<anonymous>", "T", "startingData"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        static final class c extends l implements p<T, Ca.e<? super T>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f56852j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f56853k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f56854l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f56855m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f56856n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ List<InterfaceC5346f<T>> f56857o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ List<Ka.l<Ca.e<? super G>, Object>> f56858p;

            /* JADX INFO: renamed from: v0.g$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DataMigrationInitializer.kt */
            @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
            static final class C0532a extends l implements Ka.l<Ca.e<? super G>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f56859j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ InterfaceC5346f<T> f56860k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0532a(InterfaceC5346f<T> interfaceC5346f, Ca.e<? super C0532a> eVar) {
                    super(1, eVar);
                    this.f56860k = interfaceC5346f;
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Ca.e<G> create(Ca.e<?> eVar) {
                    return new C0532a(this.f56860k, eVar);
                }

                @Override // Ka.l
                public final Object invoke(Ca.e<? super G> eVar) {
                    return ((C0532a) create(eVar)).invokeSuspend(G.f62060a);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = Da.b.f();
                    int i10 = this.f56859j;
                    if (i10 == 0) {
                        s.b(obj);
                        InterfaceC5346f<T> interfaceC5346f = this.f56860k;
                        this.f56859j = 1;
                        if (interfaceC5346f.c(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj);
                    }
                    return G.f62060a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(List<? extends InterfaceC5346f<T>> list, List<Ka.l<Ca.e<? super G>, Object>> list2, Ca.e<? super c> eVar) {
                super(2, eVar);
                this.f56857o = list;
                this.f56858p = list2;
            }

            @Override // Ka.p
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t10, Ca.e<? super T> eVar) {
                return ((c) create(t10, eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                c cVar = new c(this.f56857o, this.f56858p, eVar);
                cVar.f56856n = obj;
                return cVar;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x004a  */
            /* JADX WARN: Code duplicated, block: B:16:0x0061  */
            /* JADX WARN: Code duplicated, block: B:19:0x006e  */
            /* JADX WARN: Code duplicated, block: B:22:0x0088  */
            /* JADX WARN: Code duplicated, block: B:23:0x008a  */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // p144kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = Da.b.f()
                    int r1 = r9.f56855m
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f56852j
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f56856n
                    java.util.List r4 = (java.util.List) r4
                    p337za.s.b(r10)
                    goto L44
                L1a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L22:
                    java.lang.Object r1 = r9.f56854l
                    java.lang.Object r4 = r9.f56853k
                    v0.f r4 = (p275v0.InterfaceC5346f) r4
                    java.lang.Object r5 = r9.f56852j
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f56856n
                    java.util.List r6 = (java.util.List) r6
                    p337za.s.b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L66
                L37:
                    p337za.s.b(r10)
                    java.lang.Object r10 = r9.f56856n
                    java.util.List<v0.f<T>> r1 = r9.f56857o
                    java.util.List<Ka.l<Ca.e<? super za.G>, java.lang.Object>> r4 = r9.f56858p
                    java.util.Iterator r1 = r1.iterator()
                L44:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8c
                    java.lang.Object r5 = r1.next()
                    v0.f r5 = (p275v0.InterfaceC5346f) r5
                    r9.f56856n = r4
                    r9.f56852j = r1
                    r9.f56853k = r5
                    r9.f56854l = r10
                    r9.f56855m = r3
                    java.lang.Object r6 = r5.b(r10, r9)
                    if (r6 != r0) goto L61
                    goto L87
                L61:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L66:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8a
                    v0.g$a$c$a r10 = new v0.g$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f56856n = r4
                    r9.f56852j = r5
                    r9.f56853k = r7
                    r9.f56854l = r7
                    r9.f56855m = r2
                    java.lang.Object r10 = r6.a(r1, r9)
                    if (r10 != r0) goto L88
                L87:
                    return r0
                L88:
                    r1 = r5
                    goto L44
                L8a:
                    r10 = r1
                    goto L88
                L8c:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: p275v0.C5347g.Companion.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x0070  */
        /* JADX WARN: Code duplicated, block: B:37:0x0099  */
        /* JADX WARN: Code duplicated, block: B:39:0x009c  */
        /* JADX WARN: Code duplicated, block: B:43:0x0082 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006a->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Throwable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0087 -> B:25:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008a -> B:25:0x006a). Please report as a decompilation issue!!! */
        public final <T> Object c(List<? extends InterfaceC5346f<T>> list, r<T> rVar, Ca.e<? super G> eVar) throws Throwable {
            b bVar;
            List list2;
            Iterator<T> it;
            N n10;
            Throwable th;
            Ka.l lVar;
            if (eVar instanceof b) {
                bVar = (b) eVar;
                int i10 = bVar.f56851n;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f56851n = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(eVar);
                }
            } else {
                bVar = new b(eVar);
            }
            Object obj = bVar.f56849l;
            Object objF = Da.b.f();
            int i11 = bVar.f56851n;
            if (i11 == 0) {
                s.b(obj);
                ArrayList arrayList = new ArrayList();
                p<? super T, ? super Ca.e<? super T>, ? extends Object> cVar = new c(list, arrayList, null);
                bVar.f56847j = arrayList;
                bVar.f56851n = 1;
                if (rVar.a(cVar, bVar) != objF) {
                    list2 = arrayList;
                }
                return objF;
            }
            if (i11 == 1) {
                list2 = (List) bVar.f56847j;
                s.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f56848k;
                n10 = (N) bVar.f56847j;
                try {
                    s.b(obj);
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                    this = this;
                    boolean r0 = r8 instanceof p275v0.C5347g.Companion.b
                    if (r0 == 0) goto L13
                    r0 = r8
                    v0.g$a$b r0 = (p275v0.C5347g.Companion.b) r0
                    int r1 = r0.f56851n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f56851n = r1
                    goto L18
                L13:
                    v0.g$a$b r0 = new v0.g$a$b
                    r0.<init>(r8)
                L18:
                    java.lang.Object r5 = r0.f56849l
                    java.lang.Object r8 = Da.b.f()
                    int r1 = r0.f56851n
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L46
                    if (r1 == r3) goto L3e
                    if (r1 != r2) goto L36
                    java.lang.Object r6 = r0.f56848k
                    java.util.Iterator r6 = (java.util.Iterator) r6
                    java.lang.Object r7 = r0.f56847j
                    kotlin.jvm.internal.N r7 = (p144kotlin.jvm.internal.N) r7
                    p337za.s.b(r5)     // Catch: java.lang.Throwable -> L34
                    goto L6a
                L34:
                    r5 = move-exception
                    goto L83
                L36:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L3e:
                    java.lang.Object r6 = r0.f56847j
                    java.util.List r6 = (java.util.List) r6
                    p337za.s.b(r5)
                    goto L60
                L46:
                    p337za.s.b(r5)
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    v0.g$a$c r1 = new v0.g$a$c
                    r4 = 0
                    r1.<init>(r6, r5, r4)
                    r0.f56847j = r5
                    r0.f56851n = r3
                    java.lang.Object r6 = r7.a(r1, r0)
                    if (r6 != r8) goto L5f
                    goto L82
                L5f:
                    r6 = r5
                L60:
                    kotlin.jvm.internal.N r5 = new kotlin.jvm.internal.N
                    r5.<init>()
                    java.util.Iterator r6 = r6.iterator()
                    r7 = r5
                L6a:
                    boolean r5 = r6.hasNext()
                    if (r5 == 0) goto L93
                    java.lang.Object r5 = r6.next()
                    Ka.l r5 = (Ka.l) r5
                    r0.f56847j = r7     // Catch: java.lang.Throwable -> L34
                    r0.f56848k = r6     // Catch: java.lang.Throwable -> L34
                    r0.f56851n = r2     // Catch: java.lang.Throwable -> L34
                    java.lang.Object r5 = r5.invoke(r0)     // Catch: java.lang.Throwable -> L34
                    if (r5 != r8) goto L6a
                L82:
                    return r8
                L83:
                    T r1 = r7.f47257a
                    if (r1 != 0) goto L8a
                    r7.f47257a = r5
                    goto L6a
                L8a:
                    p144kotlin.jvm.internal.C4448t.c(r1)
                    java.lang.Throwable r1 = (java.lang.Throwable) r1
                    p337za.C5826e.a(r1, r5)
                    goto L6a
                L93:
                    T r5 = r7.f47257a
                    java.lang.Throwable r5 = (java.lang.Throwable) r5
                    if (r5 != 0) goto L9c
                    za.G r5 = p337za.G.f62060a
                    return r5
                L9c:
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: p275v0.C5347g.Companion.c(java.util.List, v0.r, Ca.e):java.lang.Object");
            }

            public final <T> p<r<T>, Ca.e<? super G>, Object> b(List<? extends InterfaceC5346f<T>> migrations) {
                C4448t.f(migrations, "migrations");
                return new C0531a(migrations, null);
            }

            private Companion() {
            }
        }
    }
