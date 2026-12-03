package A0;

import Ka.p;
import ab.InterfaceC1437h;
import com.disney.id.android.Guest;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.t;
import za.G;
import za.s;

/* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\n\u001a\u00020\u00022\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LA0/d;", "Lw0/h;", "LA0/f;", "delegate", "<init>", "(Lw0/h;)V", "Lkotlin/Function2;", "LCa/e;", "", "transform", "a", "(LKa/p;LCa/e;)Ljava/lang/Object;", "Lw0/h;", "Lab/d;", "getData", "()Lab/d;", Guest.DATA, "datastore-preferences-core_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class d implements InterfaceC1437h<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1437h<f> delegate;

    /* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {94}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LA0/f;", "it", "<anonymous>", "(LA0/f;)LA0/f;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class a extends l implements p<f, Ca.e<? super f>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f57k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p<f, Ca.e<? super f>, Object> f58l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super f, ? super Ca.e<? super f>, ? extends Object> pVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.f58l = pVar;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, Ca.e<? super f> eVar) {
            return create(fVar, eVar).invokeSuspend(G.a);
        }

        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            a aVar = new a(this.f58l, eVar);
            aVar.f57k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i5 = this.f56j;
            if (i5 == 0) {
                s.b(obj);
                f fVar = (f) this.f57k;
                p<f, Ca.e<? super f>, Object> pVar = this.f58l;
                this.f56j = 1;
                obj = pVar.invoke(fVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            f fVar2 = (f) obj;
            t.d(fVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((c) fVar2).h();
            return fVar2;
        }
    }

    public d(InterfaceC1437h<f> interfaceC1437h) {
        t.f(interfaceC1437h, "delegate");
        this.delegate = interfaceC1437h;
    }

    @Override // ab.InterfaceC1437h
    public Object a(p<? super f, ? super Ca.e<? super f>, ? extends Object> pVar, Ca.e<? super f> eVar) {
        return this.delegate.a(new a(pVar, null), eVar);
    }

    @Override // ab.InterfaceC1437h
    public ab.d<f> getData() {
        return this.delegate.getData();
    }
}
