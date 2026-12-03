package ab;

import Ka.p;
import Ka.q;
import gb.g;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.t;
import p123z0.e;
import za.G;
import za.s;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\n*\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0019\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00122.\u0010\u0018\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0013H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010\u001d\u001a\u00020\n2(\u0010\u0018\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,¨\u0006."}, d2 = {"Lw0/o;", "T", "Lw0/E;", "Ljava/io/File;", "file", "Lw0/z;", "serializer", "Lw0/s;", "coordinator", "Lkotlin/Function0;", "Lza/G;", "onClose", "<init>", "(Ljava/io/File;Lw0/z;Lw0/s;LKa/a;)V", "f", "()V", "g", "(Ljava/io/File;)V", "R", "Lkotlin/Function3;", "Lw0/x;", "", "LCa/e;", "", "block", "a", "(LKa/q;LCa/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lw0/J;", "e", "(LKa/p;LCa/e;)Ljava/lang/Object;", "close", "Ljava/io/File;", "b", "Lw0/z;", "c", "Lw0/s;", "()Lw0/s;", "d", "LKa/a;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Lgb/a;", "Lgb/a;", "transactionMutex", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class o<T> implements E<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final File file;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z<T> serializer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final s coordinator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onClose;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean closed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final gb.a transactionMutex;

    /* JADX INFO: compiled from: FileStorage.kt */
    @f(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {101}, m = "readScope")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class a<R> extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20805j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20806k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f20807l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f20808m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ o<T> f20809n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f20810o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o<T> oVar, Ca.e<? super a> eVar) {
            super(eVar);
            this.f20809n = oVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20808m = obj;
            this.f20810o |= Integer.MIN_VALUE;
            return this.f20809n.a(null, this);
        }
    }

    /* JADX INFO: compiled from: FileStorage.kt */
    @f(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {214, 118}, m = "writeScope")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class b extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20811j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20812k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f20813l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f20814m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f20815n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ o<T> f20816o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f20817p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o<T> oVar, Ca.e<? super b> eVar) {
            super(eVar);
            this.f20816o = oVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20815n = obj;
            this.f20817p |= Integer.MIN_VALUE;
            return this.f20816o.e(null, this);
        }
    }

    public o(File file, z<T> zVar, s sVar, Ka.a<G> aVar) {
        t.f(file, "file");
        t.f(zVar, "serializer");
        t.f(sVar, "coordinator");
        t.f(aVar, "onClose");
        this.file = file;
        this.serializer = zVar;
        this.coordinator = sVar;
        this.onClose = aVar;
        this.closed = new AtomicBoolean(false);
        this.transactionMutex = g.b(false, 1, (Object) null);
    }

    private final void f() {
        if (this.closed.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    private final void g(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x008f */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:55:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ab.E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <R> Object a(q<? super x<T>, ? super Boolean, ? super Ca.e<? super R>, ? extends Object> qVar, Ca.e<? super R> eVar) throws Throwable {
        a aVar;
        boolean zA;
        Throwable th;
        InterfaceC1432c interfaceC1432c;
        o<T> oVar;
        boolean z4;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i5 = aVar.f20810o;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                aVar.f20810o = i5 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f20808m;
        Object objF = Da.b.f();
        int i6 = aVar.f20810o;
        if (i6 == 0) {
            s.b(obj);
            f();
            zA = gb.a.a.a(this.transactionMutex, (Object) null, 1, (Object) null);
            m mVar = new m(this.file, this.serializer);
            try {
                Boolean boolA = kotlin.coroutines.jvm.internal.b.a(zA);
                aVar.f20805j = this;
                aVar.f20806k = mVar;
                aVar.f20807l = zA;
                aVar.f20810o = 1;
                Object objInvoke = qVar.invoke(mVar, boolA, aVar);
                if (objInvoke == objF) {
                    return objF;
                }
                oVar = this;
                z4 = zA;
                obj = objInvoke;
                interfaceC1432c = mVar;
                interfaceC1432c.close();
                th = null;
                if (th != null) {
                    throw th;
                }
                if (z4) {
                    gb.a.a.b(oVar.transactionMutex, (Object) null, 1, (Object) null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                interfaceC1432c = mVar;
                interfaceC1432c.close();
                throw th;
            }
        }
        if (i6 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z4 = aVar.f20807l;
        interfaceC1432c = (InterfaceC1432c) aVar.f20806k;
        oVar = (o) aVar.f20805j;
        try {
            s.b(obj);
            try {
                interfaceC1432c.close();
                th = null;
            } catch (Throwable th3) {
                th = th3;
            }
            if (th != null) {
                if (z4) {
                    gb.a.a.b(oVar.transactionMutex, (Object) null, 1, (Object) null);
                }
                return obj;
            }
            try {
                throw th;
            } catch (Throwable th4) {
                th = th4;
                zA = z4;
                this = oVar;
            }
        } catch (Throwable th5) {
            zA = z4;
            this = oVar;
            th = th5;
            try {
                interfaceC1432c.close();
                throw th;
            } catch (Throwable th6) {
                za.e.a(th, th6);
                throw th;
            }
        }
        if (zA) {
            gb.a.a.b(this.transactionMutex, (Object) null, 1, (Object) null);
        }
        throw th;
    }

    @Override // ab.E
    /* JADX INFO: renamed from: c, reason: from getter */
    public s getCoordinator() {
        return this.coordinator;
    }

    @Override // ab.InterfaceC1432c
    public void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b9 A[Catch: all -> 0x00ee, IOException -> 0x00f1, TRY_ENTER, TryCatch #2 {IOException -> 0x00f1, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00ed, B:48:0x00fd, B:55:0x010b, B:54:0x0108), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd A[Catch: all -> 0x00ee, IOException -> 0x00f1, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00f1, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00ed, B:48:0x00fd, B:55:0x010b, B:54:0x0108), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // ab.E
    public Object e(p<? super J<T>, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super G> eVar) throws Throwable {
        b bVar;
        p<? super J<T>, ? super Ca.e<? super G>, ? extends Object> file;
        gb.a aVar;
        p pVar2;
        Throwable th;
        InterfaceC1432c interfaceC1432c;
        o<T> oVar;
        gb.a aVar2;
        p<? super J<T>, ? super Ca.e<? super G>, ? extends Object> pVar3;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i5 = bVar.f20817p;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                bVar.f20817p = i5 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, eVar);
            }
        } else {
            bVar = new b(this, eVar);
        }
        gb.a aVar3 = bVar.f20815n;
        Object objF = Da.b.f();
        int i6 = bVar.f20817p;
        try {
            try {
                try {
                    try {
                        try {
                            if (i6 == 0) {
                                s.b((Object) aVar3);
                                f();
                                g(this.file);
                                aVar = this.transactionMutex;
                                bVar.f20811j = this;
                                bVar.f20812k = pVar;
                                bVar.f20813l = aVar;
                                bVar.f20817p = 1;
                                if (aVar.d((Object) null, bVar) != objF) {
                                }
                                return objF;
                            }
                            if (i6 != 1) {
                                if (i6 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC1432c = (InterfaceC1432c) bVar.f20814m;
                                pVar3 = (File) bVar.f20813l;
                                aVar2 = (gb.a) bVar.f20812k;
                                oVar = (o) bVar.f20811j;
                                try {
                                    s.b((Object) aVar3);
                                    G g5 = G.a;
                                    try {
                                        interfaceC1432c.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (pVar3.exists() && !l.a(pVar3, oVar.file)) {
                                        throw new IOException("Unable to rename " + pVar3 + " to " + oVar.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                    G g6 = G.a;
                                    aVar2.g((Object) null);
                                    return G.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        interfaceC1432c.close();
                                    } catch (Throwable th4) {
                                        za.e.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            gb.a aVar4 = (gb.a) bVar.f20813l;
                            pVar = (p) bVar.f20812k;
                            o<T> oVar2 = (o) bVar.f20811j;
                            s.b((Object) aVar3);
                            aVar = aVar4;
                            this = oVar2;
                            bVar.f20811j = this;
                            bVar.f20812k = aVar;
                            bVar.f20813l = file;
                            bVar.f20814m = pVar2;
                            bVar.f20817p = 2;
                            if (pVar.invoke(pVar2, bVar) != objF) {
                                oVar = this;
                                aVar2 = aVar;
                                pVar3 = file;
                                interfaceC1432c = pVar2;
                                G g7 = G.a;
                                interfaceC1432c.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (pVar3.exists()) {
                                    throw new IOException("Unable to rename " + pVar3 + " to " + oVar.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                                G g8 = G.a;
                                aVar2.g((Object) null);
                                return G.a;
                            }
                            return objF;
                        } catch (Throwable th5) {
                            th = th5;
                            interfaceC1432c = pVar2;
                            interfaceC1432c.close();
                            throw th;
                        }
                        pVar2 = new p(file, this.serializer);
                    } catch (IOException e5) {
                        e = e5;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File<>(this.file.getAbsolutePath() + ".tmp");
                } catch (IOException e6) {
                    e = e6;
                    file = pVar;
                }
            } catch (Throwable th6) {
                th = th6;
                aVar3.g((Object) null);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            aVar3 = objF;
            aVar3.g((Object) null);
            throw th;
        }
    }
}
