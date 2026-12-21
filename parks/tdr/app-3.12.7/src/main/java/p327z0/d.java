package p327z0;

import Da.b;
import Ka.p;
import com.disney.id.android.Guest;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\n\u001a\u00020\u00022\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lz0/d;", "Lv0/h;", "Lz0/f;", "delegate", "<init>", "(Lv0/h;)V", "Lkotlin/Function2;", "LCa/e;", "", "transform", "a", "(LKa/p;LCa/e;)Ljava/lang/Object;", "Lv0/h;", "Lab/d;", "getData", "()Lab/d;", Guest.DATA, "datastore-preferences-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class d implements InterfaceC5348h<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC5348h<f> delegate;

    /* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
    @f(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {94}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz0/f;", "it", "<anonymous>", "(Lz0/f;)Lz0/f;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a extends l implements p<f, Ca.e<? super f>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f61236j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f61237k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p<f, Ca.e<? super f>, Object> f61238l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super f, ? super Ca.e<? super f>, ? extends Object> pVar, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.f61238l = pVar;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, Ca.e<? super f> eVar) {
            return ((a) create(fVar, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            a aVar = new a(this.f61238l, eVar);
            aVar.f61237k = obj;
            return aVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i10 = this.f61236j;
            if (i10 == 0) {
                s.b(obj);
                f fVar = (f) this.f61237k;
                p<f, Ca.e<? super f>, Object> pVar = this.f61238l;
                this.f61236j = 1;
                obj = pVar.invoke(fVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            f fVar2 = (f) obj;
            C4448t.d(fVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((c) fVar2).h();
            return fVar2;
        }
    }

    public d(InterfaceC5348h<f> delegate) {
        C4448t.f(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // p275v0.InterfaceC5348h
    public Object a(p<? super f, ? super Ca.e<? super f>, ? extends Object> pVar, Ca.e<? super f> eVar) {
        return this.delegate.a(new a(pVar, null), eVar);
    }

    @Override // p275v0.InterfaceC5348h
    public p012ab.d<f> getData() {
        return this.delegate.getData();
    }
}
