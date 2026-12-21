package p296w8;

import Ca.e;
import L7.N;
import Q7.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p311xa.C5738p0;
import p311xa.J;
import p311xa.r;
import p335z8.U;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: PlayTabScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lw8/L3;", "", "LQ7/f;", "facilityLogic", "<init>", "(LQ7/f;)V", "LL7/N;", "parkType", "Lf8/a;", "openState", "Lv8/b;", "b", "(LL7/N;Lf8/a;)Lv8/b;", "c", "(LL7/N;)Lv8/b;", "a", "LQ7/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class L3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: compiled from: PlayTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PlayTabScreenActionCreator$loadSortedFacilities$1", f = "PlayTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58390j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ OpenState f58391k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ N f58392l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ L3 f58393m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(OpenState openState, N n10, L3 l10, e<? super a> eVar) {
            super(1, eVar);
            this.f58391k = openState;
            this.f58392l = n10;
            this.f58393m = l10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new a(this.f58391k, this.f58392l, this.f58393m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f58390j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            boolean zD = this.f58391k.d(this.f58392l);
            List<Entertainment> listP = this.f58393m.facilityLogic.p(this.f58392l);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listP) {
                if (r.D((Entertainment) obj2, zD)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (!((Entertainment) obj3).sb()) {
                    arrayList2.add(obj3);
                }
            }
            List<Entertainment> listA0 = C5738p0.a0(arrayList2, this.f58391k);
            List<Greeting> listB = this.f58393m.facilityLogic.B(this.f58392l);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : listB) {
                if (J.x((Greeting) obj4, zD)) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : arrayList3) {
                if (!((Greeting) obj5).sb()) {
                    arrayList4.add(obj5);
                }
            }
            return new U.SortedFacilitiesLoaded(listA0, C5738p0.g0(arrayList4, this.f58391k));
        }
    }

    /* JADX INFO: compiled from: PlayTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PlayTabScreenActionCreator$selectPark$1", f = "PlayTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58394j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ N f58395k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(N n10, e<? super b> eVar) {
            super(1, eVar);
            this.f58395k = n10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(this.f58395k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58394j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new U.SelectedParkTypeUpdated(this.f58395k);
        }
    }

    public L3(f facilityLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        this.facilityLogic = facilityLogic;
    }

    public final ActionCreate b(N parkType, OpenState openState) {
        C4448t.f(parkType, "parkType");
        C4448t.f(openState, "openState");
        return new ActionCreate(new a(openState, parkType, this, null));
    }

    public final ActionCreate c(N parkType) {
        C4448t.f(parkType, "parkType");
        return new ActionCreate(new b(parkType, null));
    }
}
