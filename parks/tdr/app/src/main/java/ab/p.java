package ab;

import Da.b;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.t;
import p123z0.e;
import za.G;
import za.s;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lw0/p;", "T", "Lw0/m;", "Lw0/J;", "Ljava/io/File;", "file", "Lw0/z;", "serializer", "<init>", "(Ljava/io/File;Lw0/z;)V", "value", "Lza/G;", "b", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class p<T> extends m<T> implements J<T> {

    /* JADX INFO: compiled from: FileStorage.kt */
    @f(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", l = {201}, m = "writeData")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f20818j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f20819k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f20820l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ p<T> f20821m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f20822n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p<T> pVar, Ca.e<? super a> eVar) {
            super(eVar);
            this.f20821m = pVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f20820l = obj;
            this.f20822n |= Integer.MIN_VALUE;
            return this.f20821m.b(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(File file, z<T> zVar) {
        super(file, zVar);
        t.f(file, "file");
        t.f(zVar, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ab.J
    public Object b(T t5, Ca.e<? super G> eVar) {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i5 = aVar.f20822n;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                aVar.f20822n = i5 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f20820l;
        Object objF = b.f();
        int i6 = aVar.f20822n;
        if (i6 == 0) {
            s.b(obj);
            f();
            FileOutputStream fileOutputStream2 = new FileOutputStream(getFile());
            try {
                z<T> zVarH = h();
                H h5 = new H(fileOutputStream2);
                aVar.f20818j = fileOutputStream2;
                aVar.f20819k = fileOutputStream2;
                aVar.f20822n = 1;
                if (zVarH.a(t5, h5, aVar) == objF) {
                    return objF;
                }
                fileOutputStream = fileOutputStream2;
                closeable = fileOutputStream;
            } catch (Throwable th) {
                th = th;
                closeable = fileOutputStream2;
                throw th;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) aVar.f20819k;
            closeable = (Closeable) aVar.f20818j;
            try {
                s.b(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    Ia.b.a(closeable, th);
                    throw th3;
                }
            }
        }
        fileOutputStream.getFD().sync();
        G g5 = G.a;
        Ia.b.a(closeable, (Throwable) null);
        return G.a;
    }
}
