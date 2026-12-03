package ab;

import Da.b;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.t;
import p123z0.e;
import za.s;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lw0/m;", "T", "Lw0/x;", "Ljava/io/File;", "file", "Lw0/z;", "serializer", "<init>", "(Ljava/io/File;Lw0/z;)V", "d", "(LCa/e;)Ljava/lang/Object;", "Lza/G;", "close", "()V", "f", "a", "Ljava/io/File;", "g", "()Ljava/io/File;", "b", "Lw0/z;", "h", "()Lw0/z;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public class m<T> implements x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final File file;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z<T> serializer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean closed;

    /* JADX INFO: compiled from: FileStorage.kt */
    @f(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", l = {169, 178}, m = "readData$suspendImpl")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class a<T> extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20786j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20787k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f20788l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ m<T> f20789m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f20790n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m<T> mVar, Ca.e<? super a> eVar) {
            super(eVar);
            this.f20789m = mVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20788l = obj;
            this.f20790n |= Integer.MIN_VALUE;
            return m.i(this.f20789m, this);
        }
    }

    public m(File file, z<T> zVar) {
        t.f(file, "file");
        t.f(zVar, "serializer");
        this.file = file;
        this.serializer = zVar;
        this.closed = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [w0.m] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v21 */
    static /* synthetic */ <T> Object i(m<T> mVar, Ca.e<? super T> eVar) {
        a aVar;
        Throwable th;
        Closeable closeable;
        Closeable closeable2;
        Throwable th2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i5 = aVar.f20790n;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                aVar.f20790n = i5 - Integer.MIN_VALUE;
            } else {
                aVar = new a(mVar, eVar);
            }
        } else {
            aVar = new a(mVar, eVar);
        }
        Object obj = aVar.f20788l;
        Object objF = b.f();
        ?? r5 = aVar.f20790n;
        try {
            if (r5 != 0) {
                if (r5 == 1) {
                    closeable2 = (Closeable) aVar.f20787k;
                    r5 = (m) aVar.f20786j;
                    try {
                        s.b(obj);
                        Ia.b.a(closeable2, (Throwable) null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            Ia.b.a(closeable2, th2);
                            throw th4;
                        }
                    }
                }
                if (r5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.f20786j;
                try {
                    s.b(obj);
                    Ia.b.a(closeable, (Throwable) null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        Ia.b.a(closeable, th);
                        throw th6;
                    }
                }
            }
            s.b(obj);
            mVar.f();
            try {
                FileInputStream fileInputStream = new FileInputStream(((m) mVar).file);
                try {
                    z<T> zVar = ((m) mVar).serializer;
                    aVar.f20786j = mVar;
                    aVar.f20787k = fileInputStream;
                    aVar.f20790n = 1;
                    Object objB = zVar.b(fileInputStream, aVar);
                    if (objB != objF) {
                        closeable2 = fileInputStream;
                        obj = objB;
                        Ia.b.a(closeable2, (Throwable) null);
                        return obj;
                    }
                } catch (Throwable th7) {
                    r5 = mVar;
                    closeable2 = fileInputStream;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!((m) mVar).file.exists()) {
                    return ((m) mVar).serializer.c();
                }
                FileInputStream fileInputStream2 = new FileInputStream(((m) mVar).file);
                try {
                    z<T> zVar2 = ((m) mVar).serializer;
                    aVar.f20786j = fileInputStream2;
                    aVar.f20787k = null;
                    aVar.f20790n = 2;
                    Object objB2 = zVar2.b(fileInputStream2, aVar);
                    if (objB2 != objF) {
                        obj = objB2;
                        closeable = fileInputStream2;
                        Ia.b.a(closeable, (Throwable) null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream2;
                    throw th;
                }
            }
            return objF;
        } catch (FileNotFoundException unused2) {
            mVar = (m<T>) r5;
        }
    }

    @Override // ab.InterfaceC1432c
    public void close() {
        this.closed.set(true);
    }

    @Override // ab.x
    public Object d(Ca.e<? super T> eVar) {
        return i(this, eVar);
    }

    protected final void f() {
        if (this.closed.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    protected final File getFile() {
        return this.file;
    }

    protected final z<T> h() {
        return this.serializer;
    }
}
