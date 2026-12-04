package ab;

import Ka.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p123z0.e;
import za.G;
import za.s;

/* JADX INFO: renamed from: w0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataMigrationInitializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lw0/g;", "T", "", "a", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class C1436g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w0.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DataMigrationInitializer.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000b\u001a\u00020\n\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJI\u0010\u000f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lw0/g$a;", "", "<init>", "()V", "T", "", "Lw0/f;", "migrations", "Lw0/r;", "api", "Lza/G;", "c", "(Ljava/util/List;Lw0/r;LCa/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "LCa/e;", "b", "(Ljava/util/List;)LKa/p;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: w0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", l = {33}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lw0/r;", "api", "Lza/G;", "<anonymous>", "(Lw0/r;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
        static final class C0219a extends l implements p<r<T>, Ca.e<? super G>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f20614j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f20615k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ List<InterfaceC1435f<T>> f20616l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0219a(List<? extends InterfaceC1435f<T>> list, Ca.e<? super C0219a> eVar) {
                super(2, eVar);
                this.f20616l = list;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r<T> rVar, Ca.e<? super G> eVar) {
                return create(rVar, eVar).invokeSuspend(G.a);
            }

            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                C0219a c0219a = new C0219a(this.f20616l, eVar);
                c0219a.f20615k = obj;
                return c0219a;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = Da.b.f();
                int i5 = this.f20614j;
                if (i5 == 0) {
                    s.b(obj);
                    r rVar = (r) this.f20615k;
                    Companion companion = C1436g.INSTANCE;
                    List<InterfaceC1435f<T>> list = this.f20616l;
                    this.f20614j = 1;
                    if (companion.c(list, rVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return G.a;
            }
        }

        /* JADX INFO: renamed from: w0.g$a$b */
        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", l = {42, 57}, m = "runMigrations")
        @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        static final class b<T> extends d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f20617j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f20618k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            /* synthetic */ Object f20619l;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            int f20621n;

            b(Ca.e<? super b> eVar) {
                super(eVar);
            }

            public final Object invokeSuspend(Object obj) {
                this.f20619l = obj;
                this.f20621n |= Integer.MIN_VALUE;
                return Companion.this.c(null, null, this);
            }
        }

        /* JADX INFO: renamed from: w0.g$a$c */
        /* JADX INFO: compiled from: DataMigrationInitializer.kt */
        @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, d2 = {"<anonymous>", "T", "startingData"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        static final class c extends l implements p<T, Ca.e<? super T>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f20622j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f20623k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f20624l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f20625m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f20626n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ List<InterfaceC1435f<T>> f20627o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ List<Ka.l<Ca.e<? super G>, Object>> f20628p;

            /* JADX INFO: renamed from: w0.g$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DataMigrationInitializer.kt */
            @f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
            static final class C0220a extends l implements Ka.l<Ca.e<? super G>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f20629j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ InterfaceC1435f<T> f20630k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0220a(InterfaceC1435f<T> interfaceC1435f, Ca.e<? super C0220a> eVar) {
                    super(1, eVar);
                    this.f20630k = interfaceC1435f;
                }

                public final Ca.e<G> create(Ca.e<?> eVar) {
                    return new C0220a(this.f20630k, eVar);
                }

                public final Object invoke(Ca.e<? super G> eVar) {
                    return create(eVar).invokeSuspend(G.a);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = Da.b.f();
                    int i5 = this.f20629j;
                    if (i5 == 0) {
                        s.b(obj);
                        InterfaceC1435f<T> interfaceC1435f = this.f20630k;
                        this.f20629j = 1;
                        if (interfaceC1435f.c(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj);
                    }
                    return G.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(List<? extends InterfaceC1435f<T>> list, List<Ka.l<Ca.e<? super G>, Object>> list2, Ca.e<? super c> eVar) {
                super(2, eVar);
                this.f20627o = list;
                this.f20628p = list2;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t5, Ca.e<? super T> eVar) {
                return create(t5, eVar).invokeSuspend(G.a);
            }

            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                c cVar = new c(this.f20627o, this.f20628p, eVar);
                cVar.f20626n = obj;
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
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = Da.b.f()
                    int r1 = r9.f20625m
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f20622j
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f20626n
                    java.util.List r4 = (java.util.List) r4
                    za.s.b(r10)
                    goto L44
                L1a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L22:
                    java.lang.Object r1 = r9.f20624l
                    java.lang.Object r4 = r9.f20623k
                    w0.f r4 = (ab.InterfaceC1435f) r4
                    java.lang.Object r5 = r9.f20622j
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f20626n
                    java.util.List r6 = (java.util.List) r6
                    za.s.b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L66
                L37:
                    za.s.b(r10)
                    java.lang.Object r10 = r9.f20626n
                    java.util.List<w0.f<T>> r1 = r9.f20627o
                    java.util.List<Ka.l<Ca.e<? super za.G>, java.lang.Object>> r4 = r9.f20628p
                    java.util.Iterator r1 = r1.iterator()
                L44:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8c
                    java.lang.Object r5 = r1.next()
                    w0.f r5 = (ab.InterfaceC1435f) r5
                    r9.f20626n = r4
                    r9.f20622j = r1
                    r9.f20623k = r5
                    r9.f20624l = r10
                    r9.f20625m = r3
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
                    w0.g$a$c$a r10 = new w0.g$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f20626n = r4
                    r9.f20622j = r5
                    r9.f20623k = r7
                    r9.f20624l = r7
                    r9.f20625m = r2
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
                throw new UnsupportedOperationException("Method not decompiled: ab.C1436g.Companion.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x0070  */
        /* JADX WARN: Code duplicated, block: B:37:0x0099  */
        /* JADX WARN: Code duplicated, block: B:39:0x009c  */
        /* JADX WARN: Code duplicated, block: B:43:0x0082 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006a->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0087 -> B:25:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008a -> B:25:0x006a). Please report as a decompilation issue!!! */
        public final <T> Object c(List<? extends InterfaceC1435f<T>> list, r<T> rVar, Ca.e<? super G> eVar) throws Throwable {
            b bVar;
            List list2;
            Iterator<T> it;
            N n5;
            Throwable th;
            Ka.l lVar;
            if (eVar instanceof b) {
                bVar = (b) eVar;
                int i5 = bVar.f20621n;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    bVar.f20621n = i5 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(eVar);
                }
            } else {
                bVar = new b(eVar);
            }
            Object obj = bVar.f20619l;
            Object objF = Da.b.f();
            int i6 = bVar.f20621n;
            if (i6 == 0) {
                s.b(obj);
                ArrayList arrayList = new ArrayList();
                c cVar = new c(list, arrayList, null);
                bVar.f20617j = arrayList;
                bVar.f20621n = 1;
                if (rVar.a(cVar, bVar) != objF) {
                    list2 = arrayList;
                }
                return objF;
            }
            if (i6 == 1) {
                list2 = (List) bVar.f20617j;
                s.b(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f20618k;
                n5 = (N) bVar.f20617j;
                try {
                    s.b(obj);
                } catch (Throwable th2) {
                    Object obj2 = n5.a;
                    if (obj2 == null) {
                        n5.a = th2;
                    } else {
                        t.c(obj2);
                        za.e.a((Throwable) obj2, th2);
                    }
                }
            }
            while (it.hasNext()) {
                lVar = (Ka.l) it.next();
                bVar.f20617j = n5;
                bVar.f20618k = it;
                bVar.f20621n = 2;
                if (lVar.invoke(bVar) == objF) {
                    return objF;
                }
            }
            th = (Throwable) n5.a;
            if (th == null) {
                return G.a;
            }
            throw th;
            N n6 = new N();
            it = list2.iterator();
            n5 = n6;
            while (it.hasNext()) {
                lVar = (Ka.l) it.next();
                bVar.f20617j = n5;
                bVar.f20618k = it;
                bVar.f20621n = 2;
                if (lVar.invoke(bVar) == objF) {
                    return objF;
                }
            }
            th = (Throwable) n5.a;
            if (th == null) {
                return G.a;
            }
            throw th;
        }

        public final <T> p<r<T>, Ca.e<? super G>, Object> b(List<? extends InterfaceC1435f<T>> migrations) {
            t.f(migrations, "migrations");
            return new C0219a(migrations, null);
        }

        private Companion() {
        }
    }
}
