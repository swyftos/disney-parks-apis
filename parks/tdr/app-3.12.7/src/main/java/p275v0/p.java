package p275v0;

import Da.b;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lv0/p;", "T", "Lv0/m;", "Lv0/J;", "Ljava/io/File;", "file", "Lv0/z;", "serializer", "<init>", "(Ljava/io/File;Lv0/z;)V", "value", "Lza/G;", "b", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class p<T> extends m<T> implements J<T> {

    /* JADX INFO: compiled from: FileStorage.kt */
    @f(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", l = {201}, m = "writeData")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f57048j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f57049k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f57050l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ p<T> f57051m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f57052n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p<T> pVar, Ca.e<? super a> eVar) {
            super(eVar);
            this.f57051m = pVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57050l = obj;
            this.f57052n |= Integer.MIN_VALUE;
            return this.f57051m.b(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(File file, z<T> serializer) {
        super(file, serializer);
        C4448t.f(file, "file");
        C4448t.f(serializer, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p275v0.J
    public Object b(T t10, Ca.e<? super G> eVar) throws IOException {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f57052n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f57052n = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f57050l;
        Object objF = b.f();
        int i11 = aVar.f57052n;
        if (i11 == 0) {
            s.b(obj);
            f();
            FileOutputStream fileOutputStream2 = new FileOutputStream(getFile());
            try {
                z<T> zVarH = h();
                H h10 = new H(fileOutputStream2);
                aVar.f57048j = fileOutputStream2;
                aVar.f57049k = fileOutputStream2;
                aVar.f57052n = 1;
                if (zVarH.a(t10, h10, aVar) == objF) {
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
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) aVar.f57049k;
            closeable = (Closeable) aVar.f57048j;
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
        G g10 = G.f62060a;
        Ia.b.a(closeable, null);
        return G.f62060a;
    }
}
