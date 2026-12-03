package A0;

import Ka.p;
import ab.InterfaceC1437h;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: compiled from: Preferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a>\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002H\u0086@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lw0/h;", "LA0/f;", "Lkotlin/Function2;", "LA0/c;", "LCa/e;", "Lza/G;", "", "transform", "a", "(Lw0/h;LKa/p;LCa/e;)Ljava/lang/Object;", "datastore-preferences-core_release"}, k = 2, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class j {

    /* JADX INFO: compiled from: Preferences.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {358}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LA0/f;", "it", "<anonymous>", "(LA0/f;)LA0/f;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class a extends l implements p<f, Ca.e<? super f>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f66j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f67k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p<c, Ca.e<? super G>, Object> f68l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super c, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.f68l = pVar;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, Ca.e<? super f> eVar) {
            return create(fVar, eVar).invokeSuspend(G.a);
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            a aVar = new a(this.f68l, eVar);
            aVar.f67k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i5 = this.f66j;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c cVar = (c) this.f67k;
                s.b(obj);
                return cVar;
            }
            s.b(obj);
            c cVarD = ((f) this.f67k).d();
            p<c, Ca.e<? super G>, Object> pVar = this.f68l;
            this.f67k = cVarD;
            this.f66j = 1;
            return pVar.invoke(cVarD, this) == objF ? objF : cVarD;
        }
    }

    public static final Object a(InterfaceC1437h<f> interfaceC1437h, p<? super c, ? super Ca.e<? super G>, ? extends Object> pVar, Ca.e<? super f> eVar) {
        return interfaceC1437h.a(new a(pVar, null), eVar);
    }
}
