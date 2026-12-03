package p070x8;

import A8.U;
import Ca.e;
import O7.N;
import T7.f;
import U7.C1939o0;
import U7.C1944r;
import U7.I;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: x8.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlayTabScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lx8/l3;", "", "LT7/f;", "facilityLogic", "<init>", "(LT7/f;)V", "LO7/N;", "parkType", "Lg8/a;", "openState", "Lw8/b;", "b", "(LO7/N;Lg8/a;)Lw8/b;", "c", "(LO7/N;)Lw8/b;", "a", "LT7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1787l3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: x8.l3$a */
    /* JADX INFO: compiled from: PlayTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PlayTabScreenActionCreator$loadSortedFacilities$1", f = "PlayTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ g8.a k;
        final /* synthetic */ N l;
        final /* synthetic */ C1787l3 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g8.a aVar, N n, C1787l3 c1787l3, e<? super a> eVar) {
            super(1, eVar);
            this.k = aVar;
            this.l = n;
            this.m = c1787l3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new a(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            boolean zD = this.k.d(this.l);
            List listN = this.m.facilityLogic.n(this.l);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listN) {
                if (C1944r.D((Entertainment) obj2, zD)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (!((Entertainment) obj3).ib()) {
                    arrayList2.add(obj3);
                }
            }
            List<Entertainment> listA0 = C1939o0.a0(arrayList2, this.k);
            List listZ = this.m.facilityLogic.z(this.l);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : listZ) {
                if (I.x((Greeting) obj4, zD)) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : arrayList3) {
                if (!((Greeting) obj5).ib()) {
                    arrayList4.add(obj5);
                }
            }
            return new U.SortedFacilitiesLoaded(listA0, C1939o0.g0(arrayList4, this.k));
        }
    }

    /* JADX INFO: renamed from: x8.l3$b */
    /* JADX INFO: compiled from: PlayTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PlayTabScreenActionCreator$selectPark$1", f = "PlayTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ N k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(N n, e<? super b> eVar) {
            super(1, eVar);
            this.k = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new U.SelectedParkTypeUpdated(this.k);
        }
    }

    public C1787l3(f facilityLogic) {
        C1346t.f(facilityLogic, "facilityLogic");
        this.facilityLogic = facilityLogic;
    }

    public final ActionCreate b(N parkType, g8.a openState) {
        C1346t.f(parkType, "parkType");
        C1346t.f(openState, "openState");
        return new ActionCreate(new a(openState, parkType, this, null));
    }

    public final ActionCreate c(N parkType) {
        C1346t.f(parkType, "parkType");
        return new ActionCreate(new b(parkType, null));
    }
}
