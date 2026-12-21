package p275v0;

import Ka.p;
import Ka.q;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p091gb.g;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.C5826e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\n*\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0019\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00122.\u0010\u0018\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0013H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ:\u0010\u001d\u001a\u00020\n2(\u0010\u0018\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,¨\u0006."}, d2 = {"Lv0/o;", "T", "Lv0/E;", "Ljava/io/File;", "file", "Lv0/z;", "serializer", "Lv0/s;", "coordinator", "Lkotlin/Function0;", "Lza/G;", "onClose", "<init>", "(Ljava/io/File;Lv0/z;Lv0/s;LKa/a;)V", "f", "()V", "g", "(Ljava/io/File;)V", "R", "Lkotlin/Function3;", "Lv0/x;", "", "LCa/e;", "", "block", "a", "(LKa/q;LCa/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lv0/J;", "e", "(LKa/p;LCa/e;)Ljava/lang/Object;", "close", "Ljava/io/File;", "b", "Lv0/z;", "c", "Lv0/s;", "()Lv0/s;", "d", "LKa/a;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Lgb/a;", "Lgb/a;", "transactionMutex", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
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
    private final p091gb.a transactionMutex;

    /* JADX INFO: compiled from: FileStorage.kt */
    @f(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {101}, m = "readScope")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class a<R> extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f57035j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f57036k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f57037l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f57038m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ o<T> f57039n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f57040o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o<T> oVar, Ca.e<? super a> eVar) {
            super(eVar);
            this.f57039n = oVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57038m = obj;
            this.f57040o |= Integer.MIN_VALUE;
            return this.f57039n.a(null, this);
        }
    }

    /* JADX INFO: compiled from: FileStorage.kt */
    @f(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {214, 118}, m = "writeScope")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class b extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f57041j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f57042k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f57043l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f57044m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f57045n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ o<T> f57046o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f57047p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o<T> oVar, Ca.e<? super b> eVar) {
            super(eVar);
            this.f57046o = oVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57045n = obj;
            this.f57047p |= Integer.MIN_VALUE;
            return this.f57046o.e(null, this);
        }
    }

    public o(File file, z<T> serializer, s coordinator, Ka.a<G> onClose) {
        C4448t.f(file, "file");
        C4448t.f(serializer, "serializer");
        C4448t.f(coordinator, "coordinator");
        C4448t.f(onClose, "onClose");
        this.file = file;
        this.serializer = serializer;
        this.coordinator = coordinator;
        this.onClose = onClose;
        this.closed = new AtomicBoolean(false);
        this.transactionMutex = g.b(false, 1, null);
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

    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:55:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p275v0.E
    public <R> Object a(q<? super x<T>, ? super Boolean, ? super Ca.e<? super R>, ? extends Object> qVar, Ca.e<? super R> eVar) throws Throwable {
        a aVar;
        boolean zA;
        Throwable th;
        InterfaceC5343c interfaceC5343c;
        o<T> oVar;
        boolean z10;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f57040o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f57040o = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f57038m;
        Object objF = Da.b.f();
        int i11 = aVar.f57040o;
        if (i11 == 0) {
            s.b(obj);
            f();
            zA = p091gb.a.C0336a.a(this.transactionMutex, null, 1, null);
            try {
                m mVar = new m(this.file, this.serializer);
                try {
                    Boolean boolA = p144kotlin.coroutines.jvm.internal.b.a(zA);
                    aVar.f57035j = this;
                    aVar.f57036k = mVar;
                    aVar.f57037l = zA;
                    aVar.f57040o = 1;
                    Object objInvoke = qVar.invoke(mVar, boolA, aVar);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    oVar = this;
                    z10 = zA;
                    obj = objInvoke;
                    interfaceC5343c = mVar;
                    interfaceC5343c.close();
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                    if (z10) {
                        p091gb.a.C0336a.b(oVar.transactionMutex, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC5343c = mVar;
                    interfaceC5343c.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = aVar.f57037l;
            interfaceC5343c = (InterfaceC5343c) aVar.f57036k;
            oVar = (o) aVar.f57035j;
            try {
                s.b(obj);
                try {
                    interfaceC5343c.close();
                    th = null;
                } catch (Throwable th4) {
                    th = th4;
                }
                if (th != null) {
                    if (z10) {
                        p091gb.a.C0336a.b(oVar.transactionMutex, null, 1, null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th5) {
                    th = th5;
                    zA = z10;
                    this = oVar;
                }
            } catch (Throwable th6) {
                zA = z10;
                this = oVar;
                th = th6;
                try {
                    interfaceC5343c.close();
                    throw th;
                } catch (Throwable th7) {
                    C5826e.a(th, th7);
                    throw th;
                }
            }
        }
        if (zA) {
            p091gb.a.C0336a.b(this.transactionMutex, null, 1, null);
        }
        throw th;
    }

    @Override // p275v0.E
    /* JADX INFO: renamed from: c, reason: from getter */
    public s getCoordinator() {
        return this.coordinator;
    }

    @Override // p275v0.InterfaceC5343c
    public void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b9 A[Catch: all -> 0x00ee, IOException -> 0x00f1, TRY_ENTER, TryCatch #2 {IOException -> 0x00f1, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00ed, B:48:0x00fd, B:55:0x010b, B:54:0x0108), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd A[Catch: all -> 0x00ee, IOException -> 0x00f1, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00f1, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00ed, B:48:0x00fd, B:55:0x010b, B:54:0x0108), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [gb.a] */
    @Override // p275v0.E
    public Object e(p<? super J<T>, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super G> eVar) throws Throwable {
        b bVar;
        ?? file;
        p091gb.a aVar;
        p pVar2;
        Throwable th;
        InterfaceC5343c interfaceC5343c;
        o<T> oVar;
        p091gb.a aVar2;
        ?? r10;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f57047p;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f57047p = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, eVar);
            }
        } else {
            bVar = new b(this, eVar);
        }
        ?? r11 = bVar.f57045n;
        Object objF = Da.b.f();
        int i11 = bVar.f57047p;
        try {
            try {
                try {
                    try {
                        try {
                            if (i11 == 0) {
                                s.b(r11);
                                f();
                                g(this.file);
                                aVar = this.transactionMutex;
                                bVar.f57041j = this;
                                bVar.f57042k = pVar;
                                bVar.f57043l = aVar;
                                bVar.f57047p = 1;
                                if (aVar.d(null, bVar) != objF) {
                                }
                                return objF;
                            }
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC5343c = (InterfaceC5343c) bVar.f57044m;
                                File file2 = (File) bVar.f57043l;
                                aVar2 = (p091gb.a) bVar.f57042k;
                                oVar = (o) bVar.f57041j;
                                try {
                                    s.b(r11);
                                    r10 = file2;
                                    G g10 = G.f62060a;
                                    try {
                                        interfaceC5343c.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r10.exists() && !l.a(r10, oVar.file)) {
                                        throw new IOException("Unable to rename " + r10 + " to " + oVar.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                    G g11 = G.f62060a;
                                    aVar2.g(null);
                                    return G.f62060a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        interfaceC5343c.close();
                                    } catch (Throwable th4) {
                                        C5826e.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            p091gb.a aVar3 = (p091gb.a) bVar.f57043l;
                            pVar = (p) bVar.f57042k;
                            o<T> oVar2 = (o) bVar.f57041j;
                            s.b(r11);
                            aVar = aVar3;
                            this = oVar2;
                            bVar.f57041j = this;
                            bVar.f57042k = aVar;
                            bVar.f57043l = file;
                            bVar.f57044m = pVar2;
                            bVar.f57047p = 2;
                            if (pVar.invoke(pVar2, bVar) != objF) {
                                oVar = this;
                                aVar2 = aVar;
                                r10 = file;
                                interfaceC5343c = pVar2;
                                G g12 = G.f62060a;
                                interfaceC5343c.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r10.exists()) {
                                    throw new IOException("Unable to rename " + r10 + " to " + oVar.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                                G g13 = G.f62060a;
                                aVar2.g(null);
                                return G.f62060a;
                            }
                            return objF;
                        } catch (Throwable th5) {
                            th = th5;
                            interfaceC5343c = pVar2;
                            interfaceC5343c.close();
                            throw th;
                        }
                        pVar2 = new p(file, this.serializer);
                    } catch (IOException e10) {
                        e = e10;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(this.file.getAbsolutePath() + ".tmp");
                } catch (IOException e11) {
                    e = e11;
                    file = pVar;
                }
            } catch (Throwable th6) {
                th = th6;
                r11.g(null);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            r11 = objF;
            r11.g(null);
            throw th;
        }
    }
}
