package p296w8;

import Ca.e;
import Q7.f;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.a0;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: RecommendFoodsDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lw8/U3;", "", "Lk8/b;", "recommendFoodsLogic", "LQ7/f;", "facilityLogic", "<init>", "(Lk8/b;LQ7/f;)V", "", "menuId", "Lv8/b;", "d", "(Ljava/lang/String;)Lv8/b;", "", "facilityCodes", "c", "(Ljava/util/List;)Lv8/b;", "a", "Lk8/b;", "b", "LQ7/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p140k8.b recommendFoodsLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: compiled from: RecommendFoodsDetailScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RecommendFoodsDetailScreenActionCreator$hasMobileOrderFacility$1", f = "RecommendFoodsDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58900j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ List<String> f58901k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ U3 f58902l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<String> list, U3 u10, e<? super a> eVar) {
            super(1, eVar);
            this.f58901k = list;
            this.f58902l = u10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new a(this.f58901k, this.f58902l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f58900j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List<String> list = this.f58901k;
            U3 u10 = this.f58902l;
            boolean z10 = false;
            if (list == null || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Restaurant restaurantE = u10.facilityLogic.E((String) it.next());
                    if (restaurantE != null && restaurantE.Nn()) {
                        z10 = true;
                        break;
                    }
                }
            }
            return new a0.HasMobileOrderFacility(z10);
        }
    }

    /* JADX INFO: compiled from: RecommendFoodsDetailScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.RecommendFoodsDetailScreenActionCreator$initialize$1", f = "RecommendFoodsDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58903j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f58904k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ U3 f58905l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, U3 u10, e<? super b> eVar) {
            super(1, eVar);
            this.f58904k = str;
            this.f58905l = u10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(this.f58904k, this.f58905l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            Da.b.f();
            if (this.f58903j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String str = this.f58904k;
            if (str == null) {
                throw new DataNotFoundException();
            }
            RecommendFoodsInfo recommendFoodsInfoB = this.f58905l.recommendFoodsLogic.b(str);
            if (recommendFoodsInfoB != null) {
                return new a0.Initialized(recommendFoodsInfoB);
            }
            throw new DataNotFoundException();
        }
    }

    public U3(p140k8.b recommendFoodsLogic, f facilityLogic) {
        C4448t.f(recommendFoodsLogic, "recommendFoodsLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        this.recommendFoodsLogic = recommendFoodsLogic;
        this.facilityLogic = facilityLogic;
    }

    public final ActionCreate c(List<String> facilityCodes) {
        C4448t.f(facilityCodes, "facilityCodes");
        return new ActionCreate(new a(facilityCodes, this, null));
    }

    public final ActionCreate d(String menuId) {
        return new ActionCreate(new b(menuId, this, null));
    }
}
