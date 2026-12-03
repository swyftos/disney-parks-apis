package p070x8;

import A8.Y;
import Ca.e;
import D7.z;
import G7.O;
import O7.L0;
import O7.P;
import O7.Q;
import O7.U;
import O7.V;
import O7.W;
import O7.X;
import O7.c;
import O7.d;
import O7.r;
import P9.PhotoPendingPurchaseData;
import f8.i;
import f8.j;
import f8.t;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import t8.f;

/* JADX INFO: renamed from: x8.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PurchaseHistoryActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001f¨\u0006 "}, d2 = {"Lx8/r3;", "", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "Lf8/j;", "photoBillingLogic", "Lt8/f;", "userInformationLogic", "LM7/b;", "clientGeneralLogLogic", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Lf8/j;Lt8/f;LM7/b;)V", "", "purchaseToken", "product", "Lw8/b;", "f", "(Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "LP9/i;", "photoPendingPurchaseData", "e", "(LP9/i;)Lw8/b;", "a", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "c", "()Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "b", "Lf8/j;", "Lt8/f;", "d", "()Lt8/f;", "LM7/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1827r3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final OnlinePhotoLogic photoLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final j photoBillingLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f userInformationLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final M7.b clientGeneralLogLogic;

    /* JADX INFO: renamed from: x8.r3$a */
    /* JADX INFO: compiled from: PurchaseHistoryActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PurchaseHistoryActionCreator$requestCheckout$1", f = "PurchaseHistoryActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ PhotoPendingPurchaseData l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(PhotoPendingPurchaseData photoPendingPurchaseData, e<? super a> eVar) {
            super(1, eVar);
            this.l = photoPendingPurchaseData;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C1827r3.this.new a(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            c cVar;
            P p;
            String strC;
            String strL;
            Date date;
            String strB;
            r rVarF;
            W wA;
            String strA;
            String strB2;
            String strA2;
            String strD;
            String strJ;
            String strH;
            String strE;
            String strL2;
            io.realm.W wI;
            Object next;
            io.realm.W wA2;
            Object next2;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            O o = (O) C1827r3.this.getUserInformationLogic().l().requestUserProfile().execute().body();
            if (o == null) {
                throw new ServerErrorException();
            }
            C1827r3.this.getUserInformationLogic().p(o);
            L0 l0A = o.a();
            if (l0A == null || (wA2 = l0A.a()) == null) {
                cVar = null;
            } else {
                Iterator it = wA2.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (((c) next2).e() != d.c);
                cVar = (c) next2;
            }
            L0 l0A2 = o.a();
            if (l0A2 == null || (wI = l0A2.i()) == null) {
                p = null;
            } else {
                Iterator it2 = wI.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((P) next).b() != Q.e);
                p = (P) next;
            }
            L0 l0A3 = o.a();
            String str = (l0A3 == null || (strL2 = l0A3.l()) == null) ? "" : strL2;
            L0 l0A4 = o.a();
            String str2 = (l0A4 == null || (strE = l0A4.e()) == null) ? "" : strE;
            L0 l0A5 = o.a();
            String str3 = (l0A5 == null || (strH = l0A5.h()) == null) ? "" : strH;
            L0 l0A6 = o.a();
            String str4 = (l0A6 == null || (strJ = l0A6.j()) == null) ? "" : strJ;
            L0 l0A7 = o.a();
            String strG = l0A7 != null ? l0A7.g() : null;
            L0 l0A8 = o.a();
            Date dateC = l0A8 != null ? l0A8.c() : null;
            if (cVar == null || (strC = cVar.c()) == null) {
                strC = "";
            }
            t tVar = new t(strC);
            String str5 = (cVar == null || (strD = cVar.d()) == null) ? "" : strD;
            String str6 = (cVar == null || (strA2 = cVar.a()) == null) ? "" : strA2;
            String str7 = (cVar == null || (strB2 = cVar.b()) == null) ? "" : strB2;
            String str8 = (p == null || (strA = p.a()) == null) ? "" : strA;
            L0 l0A9 = o.a();
            i iVar = new i(str, str2, str3, str4, strG, dateC, tVar, str5, str6, str7, str8, l0A9 != null ? l0A9.d() : null);
            L0 l0A10 = o.a();
            if (l0A10 == null || (strL = l0A10.l()) == null) {
                strL = "";
            }
            L0 l0A11 = o.a();
            if (l0A11 == null || (date = l0A11.c()) == null) {
                date = new Date(0L);
            }
            L0 l0A12 = o.a();
            if (l0A12 == null || (rVarF = l0A12.f()) == null || (wA = U7.r.a(rVarF)) == null || (strB = wA.b()) == null) {
                strB = "";
            }
            C1827r3.this.getPhotoLogic().s(this.l.getOrderUniqueId(), new z(new V(strL, date, strB), iVar.w(U.c), (PhotoShippingAddress) null, (String) null, (String) null, (String) null, (String) null, new X(this.l.getPurchaseToken(), this.l.getProductId()), 124, (C1338k) null));
            C1827r3.this.clientGeneralLogLogic.b(M7.b.a.a, "Order Confirmation: order history deferred payment");
            return new Y.CheckoutRequested(this.l.getPurchaseToken());
        }
    }

    /* JADX INFO: renamed from: x8.r3$b */
    /* JADX INFO: compiled from: PurchaseHistoryActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PurchaseHistoryActionCreator$requestPendingPurchase$1", f = "PurchaseHistoryActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, e<? super b> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C1827r3.this.new b(this.l, this.m, eVar);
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
            return new Y.PhotoPendingPurchaseRequested(new PhotoPendingPurchaseData(C1827r3.this.photoBillingLogic.a(this.l), this.l, this.m));
        }
    }

    @o7.a
    public C1827r3(OnlinePhotoLogic photoLogic, j photoBillingLogic, f userInformationLogic, M7.b clientGeneralLogLogic) {
        C1346t.f(photoLogic, "photoLogic");
        C1346t.f(photoBillingLogic, "photoBillingLogic");
        C1346t.f(userInformationLogic, "userInformationLogic");
        C1346t.f(clientGeneralLogLogic, "clientGeneralLogLogic");
        this.photoLogic = photoLogic;
        this.photoBillingLogic = photoBillingLogic;
        this.userInformationLogic = userInformationLogic;
        this.clientGeneralLogLogic = clientGeneralLogLogic;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final OnlinePhotoLogic getPhotoLogic() {
        return this.photoLogic;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final f getUserInformationLogic() {
        return this.userInformationLogic;
    }

    public final ActionCreate e(PhotoPendingPurchaseData photoPendingPurchaseData) {
        C1346t.f(photoPendingPurchaseData, "photoPendingPurchaseData");
        return new ActionCreate(new a(photoPendingPurchaseData, null));
    }

    public final ActionCreate f(String purchaseToken, String product) {
        C1346t.f(purchaseToken, "purchaseToken");
        C1346t.f(product, "product");
        return new ActionCreate(new b(purchaseToken, product, null));
    }
}
