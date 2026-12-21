package p296w8;

import Q7.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import p009a8.MobileOrderConflictReserveInfo;
import p009a8.i;
import p023b8.e;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p311xa.C5737p;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: MobileOrderConflictScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lw8/Y1;", "", "Lb8/e;", "myPlanLogic", "LQ7/f;", "facilityLogic", "<init>", "(Lb8/e;LQ7/f;)V", "", "orderId", "facilityCode", "Ljava/util/Date;", "planStartDate", "planEndDate", "Lv8/b;", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)Lv8/b;", "c", "(Ljava/lang/String;)Lv8/b;", "a", "Lb8/e;", "b", "LQ7/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e myPlanLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: compiled from: MobileOrderConflictScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MobileOrderConflictScreenActionCreator$findRestaurant$1", f = "MobileOrderConflictScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59008j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59010l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.f59010l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return Y1.this.new a(this.f59010l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59008j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new p335z8.G.RestaurantFound(Y1.this.facilityLogic.E(this.f59010l));
        }
    }

    /* JADX INFO: compiled from: MobileOrderConflictScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MobileOrderConflictScreenActionCreator$requestConflictInfo$1", f = "MobileOrderConflictScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59011j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59013l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Date f59014m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Date f59015n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ String f59016o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Date date, Date date2, String str2, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.f59013l = str;
            this.f59014m = date;
            this.f59015n = date2;
            this.f59016o = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return Y1.this.new b(this.f59013l, this.f59014m, this.f59015n, this.f59016o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Date date;
            Date date2;
            Da.b.f();
            if (this.f59011j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Restaurant restaurantE = Y1.this.facilityLogic.E(this.f59013l);
            List<M7.e> listK = (this.f59013l == null || (date = this.f59014m) == null || (date2 = this.f59015n) == null) ? C4423q.k() : Y1.this.myPlanLogic.e(C5737p.c(date, date2));
            String str = this.f59016o;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listK) {
                M7.e eVar = (M7.e) obj2;
                if (!(eVar instanceof i) || str.length() == 0 || !C4448t.a(((i) eVar).getOrderId(), str)) {
                    arrayList.add(obj2);
                }
            }
            return new p335z8.G.ConflictInfoGot(new MobileOrderConflictReserveInfo(restaurantE, this.f59014m, this.f59015n, this.f59016o, arrayList));
        }
    }

    @p139k7.a
    public Y1(e myPlanLogic, f facilityLogic) {
        C4448t.f(myPlanLogic, "myPlanLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        this.myPlanLogic = myPlanLogic;
        this.facilityLogic = facilityLogic;
    }

    public final ActionCreate c(String facilityCode) {
        return new ActionCreate(new a(facilityCode, null));
    }

    public final ActionCreate d(String orderId, String facilityCode, Date planStartDate, Date planEndDate) {
        C4448t.f(orderId, "orderId");
        return new ActionCreate(new b(facilityCode, planStartDate, planEndDate, orderId, null));
    }
}
