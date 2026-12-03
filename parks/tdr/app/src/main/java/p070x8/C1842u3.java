package p070x8;

import A8.a0;
import Ca.e;
import T7.f;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: x8.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RecommendFoodsDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lx8/u3;", "", "Ll8/b;", "recommendFoodsLogic", "LT7/f;", "facilityLogic", "<init>", "(Ll8/b;LT7/f;)V", "", "menuId", "Lw8/b;", "d", "(Ljava/lang/String;)Lw8/b;", "", "facilityCodes", "c", "(Ljava/util/List;)Lw8/b;", "a", "Ll8/b;", "b", "LT7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1842u3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l8.b recommendFoodsLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: x8.u3$a */
    /* JADX INFO: compiled from: RecommendFoodsDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RecommendFoodsDetailScreenActionCreator$hasMobileOrderFacility$1", f = "RecommendFoodsDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<String> k;
        final /* synthetic */ C1842u3 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<String> list, C1842u3 c1842u3, e<? super a> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = c1842u3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new a(this.k, this.l, eVar);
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
            List<String> list = this.k;
            C1842u3 c1842u3 = this.l;
            boolean z = false;
            if (list == null || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Restaurant restaurantC = c1842u3.facilityLogic.C((String) it.next());
                    if (restaurantC != null && restaurantC.hn()) {
                        z = true;
                        break;
                    }
                }
            }
            return new a0.HasMobileOrderFacility(z);
        }
    }

    /* JADX INFO: renamed from: x8.u3$b */
    /* JADX INFO: compiled from: RecommendFoodsDetailScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RecommendFoodsDetailScreenActionCreator$initialize$1", f = "RecommendFoodsDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ C1842u3 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, C1842u3 c1842u3, e<? super b> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = c1842u3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String str = this.k;
            if (str == null) {
                throw new DataNotFoundException();
            }
            RecommendFoodsInfo recommendFoodsInfoB = this.l.recommendFoodsLogic.b(str);
            if (recommendFoodsInfoB != null) {
                return new a0.Initialized(recommendFoodsInfoB);
            }
            throw new DataNotFoundException();
        }
    }

    public C1842u3(l8.b recommendFoodsLogic, f facilityLogic) {
        C1346t.f(recommendFoodsLogic, "recommendFoodsLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        this.recommendFoodsLogic = recommendFoodsLogic;
        this.facilityLogic = facilityLogic;
    }

    public final ActionCreate c(List<String> facilityCodes) {
        C1346t.f(facilityCodes, "facilityCodes");
        return new ActionCreate(new a(facilityCodes, this, null));
    }

    public final ActionCreate d(String menuId) {
        return new ActionCreate(new b(menuId, this, null));
    }
}
