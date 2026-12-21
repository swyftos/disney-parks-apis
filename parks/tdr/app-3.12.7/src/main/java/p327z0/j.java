package p327z0;

import Da.b;
import Ka.p;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p275v0.InterfaceC5348h;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: Preferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a>\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002H\u0086@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lv0/h;", "Lz0/f;", "Lkotlin/Function2;", "Lz0/c;", "LCa/e;", "Lza/G;", "", "transform", "a", "(Lv0/h;LKa/p;LCa/e;)Ljava/lang/Object;", "datastore-preferences-core_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class j {

    /* JADX INFO: compiled from: Preferences.kt */
    @f(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {358}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz0/f;", "it", "<anonymous>", "(Lz0/f;)Lz0/f;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a extends l implements p<f, Ca.e<? super f>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f61246j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f61247k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p<c, Ca.e<? super G>, Object> f61248l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super c, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.f61248l = pVar;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, Ca.e<? super f> eVar) {
            return ((a) create(fVar, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            a aVar = new a(this.f61248l, eVar);
            aVar.f61247k = obj;
            return aVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i10 = this.f61246j;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c cVar = (c) this.f61247k;
                s.b(obj);
                return cVar;
            }
            s.b(obj);
            c cVarD = ((f) this.f61247k).d();
            p<c, Ca.e<? super G>, Object> pVar = this.f61248l;
            this.f61247k = cVarD;
            this.f61246j = 1;
            return pVar.invoke(cVarD, this) == objF ? objF : cVarD;
        }
    }

    public static final Object a(InterfaceC5348h<f> interfaceC5348h, p<? super c, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super f> eVar) {
        return interfaceC5348h.a(new a(pVar, null), eVar);
    }
}
