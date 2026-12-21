package p275v0;

import Da.b;
import Ka.q;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: StorageConnection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"T", "Lv0/E;", "a", "(Lv0/E;LCa/e;)Ljava/lang/Object;", "datastore-core_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class F {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: StorageConnection.kt */
    @f(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", l = {74}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@"}, d2 = {"T", "Lv0/x;", "", "it", "<anonymous>"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a<T> extends l implements q<x<T>, Boolean, Ca.e<? super T>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56830j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f56831k;

        a(Ca.e<? super a> eVar) {
            super(3, eVar);
        }

        public final Object b(x<T> xVar, boolean z10, Ca.e<? super T> eVar) {
            a aVar = new a(eVar);
            aVar.f56831k = xVar;
            return aVar.invokeSuspend(G.f62060a);
        }

        @Override // Ka.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Object obj2) {
            return b((x) obj, bool.booleanValue(), (Ca.e) obj2);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i10 = this.f56830j;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            x xVar = (x) this.f56831k;
            this.f56830j = 1;
            Object objD = xVar.d(this);
            return objD == objF ? objF : objD;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Object a(E<T> e10, Ca.e<? super T> eVar) {
        return e10.a(new a(null), eVar);
    }
}
