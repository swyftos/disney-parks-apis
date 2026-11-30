package v00;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.Promotions;
import com.disney.wdpro.opp.dine.common.UserPromoSelection;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderTotalRequestWrapper;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.q;
import com.google.common.base.v;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a7\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b \u0010!\u001a\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010(\u001a\u00020#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a!\u0010+\u001a\u00020*2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b+\u0010,\u001a1\u0010.\u001a\u00020-2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010/\u001a\u0015\u00101\u001a\u0002002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b1\u00102\u001a\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107\u001aU\u0010=\u001a\u00020<2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u00109\u001a\u0002082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u00192\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b=\u0010>\u001aw\u0010K\u001a\u00020<2\u0006\u0010?\u001a\u00020\u00122\u0006\u0010A\u001a\u00020@2\u0006\u00109\u001a\u0002082\b\u0010B\u001a\u0004\u0018\u00010\u00122\u0006\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u00192\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\"2\u0006\u0010F\u001a\u00020\u00122\u0006\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\u0012¢\u0006\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lo00/e;", "oppTrustDefenderManager", "Lxx/a;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/data/services/order/model/e;", "c", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lo00/e;Lxx/a;)Lcom/disney/wdpro/opp/dine/data/services/order/model/e;", "Lcom/disney/wdpro/service/model/Profile;", "profile", "Lcom/disney/wdpro/opp/dine/data/services/order/model/d;", "g", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/opp/dine/data/services/order/model/d;", "", "u", "(Lcom/disney/wdpro/service/model/Profile;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/Phone;", "r", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/service/model/Phone;", "phone", "", "q", "(Lcom/disney/wdpro/service/model/Phone;)Z", "Lgy/a;", "e", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lo00/e;Lxx/a;)Lgy/a;", "Lgy/f;", "o", "(Lcom/disney/wdpro/service/model/Profile;)Lgy/f;", "", "Lgy/e;", "j", "(Lcom/disney/wdpro/opp/dine/common/OppSession;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/b;", "entry", "i", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/b;)Lgy/e;", "Lgy/d;", "f", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/commons/x;)Lgy/d;", "Lgy/c;", "h", "(Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lo00/e;Lxx/a;)Lgy/c;", "Ley/c$a;", "d", "(Lcom/disney/wdpro/opp/dine/common/OppSession;)Ley/c$a;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/c;", "facility", "Lgy/h;", "p", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/c;)Lgy/h;", "Ley/c;", "orderTotalRequestPromo", "isPaymentReady", "sessionId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/i;", "l", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Ley/c;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lo00/e;Lxx/a;ZLjava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/i;", "swid", "Lcom/disney/wdpro/opp/dine/data/services/order/model/a;", "cart", "appSessionId", "guestMetadata", "dinePlanOnly", "paymentTypes", "productType", "paymentMethodsCoverFullBalance", "offerId", "emailVerified", "lastModified", "m", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/a;Ley/c;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/e;ZLjava/util/List;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/i;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderTotalRequestUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderTotalRequestUtils.kt\ncom/disney/wdpro/opp/dine/util/OrderTotalRequestUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,313:1\n1869#2,2:314\n1869#2,2:316\n1617#2,9:318\n1869#2:327\n1870#2:329\n1626#2:330\n774#2:331\n865#2,2:332\n1#3:328\n*S KotlinDebug\n*F\n+ 1 OrderTotalRequestUtils.kt\ncom/disney/wdpro/opp/dine/util/OrderTotalRequestUtilsKt\n*L\n219#1:314,2\n226#1:316,2\n232#1:318,9\n232#1:327\n232#1:329\n232#1:330\n238#1:331\n238#1:332,2\n232#1:328\n*E\n"})
public final class m {
    public static final com.disney.wdpro.opp.dine.data.services.order.model.e c(OppSession oppSession, x xVar, AuthenticationManager authenticationManager, o00.e eVar, xx.a aVar) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(eVar, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(aVar, "mobileOrderLiveConfigurations");
        return new com.disney.wdpro.opp.dine.data.services.order.model.e(g(oppSession.k()), e(oppSession, xVar, authenticationManager, eVar, aVar));
    }

    public static final ey.c.a d(OppSession oppSession) {
        Collection<UserPromoSelection> collectionValues;
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        ey.c.a aVar = new ey.c.a();
        if (oppSession.e().a()) {
            Promotions promotionsL = oppSession.l();
            Intrinsics.checkNotNullExpressionValue(promotionsL, "getPromotions(...)");
            Map<String, UserPromoSelection> mapA = promotionsL.a();
            if (mapA != null && (collectionValues = mapA.values()) != null) {
                for (UserPromoSelection userPromoSelection : collectionValues) {
                    if (userPromoSelection.a() != null && userPromoSelection.b()) {
                        aVar.e(userPromoSelection.a().getId());
                    }
                }
            }
            List<String> listB = promotionsL.b();
            if (listB != null) {
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    aVar.e((String) it.next());
                }
            }
        }
        return aVar;
    }

    private static final gy.a e(OppSession oppSession, x xVar, AuthenticationManager authenticationManager, o00.e eVar, xx.a aVar) {
        gy.a.C0043a c0043aJ = new gy.a.C0043a().g(h(oppSession.k(), authenticationManager, eVar, aVar)).h(f(oppSession, xVar)).i(j(oppSession)).j(o(oppSession.k()));
        com.disney.wdpro.opp.dine.data.services.order.model.c cVarC = oppSession.c();
        Intrinsics.checkNotNullExpressionValue(cVarC, "getFacility(...)");
        gy.a aVarF = c0043aJ.k(p(cVarC)).f();
        Intrinsics.checkNotNullExpressionValue(aVarF, "build(...)");
        return aVarF;
    }

    private static final gy.d f(OppSession oppSession, x xVar) {
        Pair pair;
        String strA;
        TimeZone timeZoneT;
        String displayName;
        Profile profileK = oppSession.k();
        Date registrationDate = profileK != null ? profileK.getRegistrationDate() : null;
        if (profileK == null || registrationDate == null) {
            pair = new Pair("", "");
        } else {
            SimpleDateFormat simpleDateFormatQ = xVar != null ? xVar.q() : null;
            SimpleDateFormat simpleDateFormatR = xVar != null ? xVar.r() : null;
            pair = new Pair(simpleDateFormatQ != null ? simpleDateFormatQ.format(registrationDate) : null, simpleDateFormatR != null ? simpleDateFormatR.format(registrationDate) : null);
        }
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        String strI = oppSession.i();
        Intrinsics.checkNotNullExpressionValue(strI, "getOrderUuid(...)");
        oppSession.c();
        return new gy.d(strI, mv.n.a((String) null), (xVar == null || (timeZoneT = xVar.t()) == null || (displayName = timeZoneT.getDisplayName()) == null) ? "" : displayName, str == null ? "" : str, str2 == null ? "" : str2, (xVar == null || (strA = e.a(xVar)) == null) ? "" : strA);
    }

    private static final com.disney.wdpro.opp.dine.data.services.order.model.d g(Profile profile) {
        PersonName personName;
        String email;
        if (profile == null || (personName = profile.getName()) == null) {
            personName = new PersonName("", "", "", "", "");
        }
        Object objF = personName.getFirstName().f("");
        Intrinsics.checkNotNullExpressionValue(objF, "or(...)");
        String str = (String) objF;
        String str2 = (String) personName.getMiddleName().f("");
        Object objF2 = personName.getLastName().f("");
        Intrinsics.checkNotNullExpressionValue(objF2, "or(...)");
        String str3 = (String) objF2;
        String strU = u(profile);
        if (profile == null || (email = profile.getEmail()) == null) {
            email = "";
        }
        return new com.disney.wdpro.opp.dine.data.services.order.model.d(str, str2, str3, strU, email, o.a(profile));
    }

    private static final gy.c h(Profile profile, AuthenticationManager authenticationManager, o00.e eVar, xx.a aVar) {
        String email;
        gy.c.a aVar2 = new gy.c.a();
        if (profile == null || (email = profile.getEmail()) == null) {
            email = "";
        }
        aVar2.a(email).b(mv.b.a(authenticationManager));
        throw null;
    }

    private static final gy.e i(com.disney.wdpro.opp.dine.data.services.order.model.b bVar) {
        bVar.d();
        new gy.e();
        throw null;
    }

    private static final List<gy.e> j(OppSession oppSession) {
        ArrayList arrayList = new ArrayList();
        Collection<com.disney.wdpro.opp.dine.data.services.order.model.b> collectionA = oppSession.b().a();
        Intrinsics.checkNotNullExpressionValue(collectionA, "getCartEntryList(...)");
        Iterator<com.disney.wdpro.opp.dine.data.services.order.model.b> it = collectionA.iterator();
        while (it.hasNext()) {
            arrayList.add(i(it.next()));
        }
        return arrayList;
    }

    @JvmOverloads
    public static final OrderTotalRequestWrapper k(OppSession oppSession, ey.c cVar, x xVar, AuthenticationManager authenticationManager, o00.e eVar, xx.a aVar, boolean z) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(cVar, "orderTotalRequestPromo");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(eVar, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(aVar, "mobileOrderLiveConfigurations");
        return n(oppSession, cVar, xVar, authenticationManager, eVar, aVar, z, null, 128, null);
    }

    @JvmOverloads
    public static final OrderTotalRequestWrapper l(OppSession oppSession, ey.c cVar, x xVar, AuthenticationManager authenticationManager, o00.e eVar, xx.a aVar, boolean z, String str) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(cVar, "orderTotalRequestPromo");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(eVar, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(aVar, "mobileOrderLiveConfigurations");
        String strA = mv.b.a(authenticationManager);
        com.disney.wdpro.opp.dine.data.services.order.model.a aVarB = oppSession.b();
        Intrinsics.checkNotNullExpressionValue(aVarB, "getCart(...)");
        com.disney.wdpro.opp.dine.data.services.order.model.e eVarC = c(oppSession, xVar, authenticationManager, eVar, aVar);
        boolean zN = oppSession.n();
        List<String> listJ = oppSession.j();
        String facilityTypeName = oppSession.d().getFacilityTypeName();
        Intrinsics.checkNotNullExpressionValue(facilityTypeName, "getFacilityTypeName(...)");
        String strG = oppSession.g();
        Intrinsics.checkNotNullExpressionValue(strG, "getOfferIdIfNotNull(...)");
        return m(strA, aVarB, cVar, str, eVarC, zN, listJ, facilityTypeName, z, strG, mv.l.d(oppSession.k()), mv.l.b(oppSession.k(), xVar));
    }

    public static final OrderTotalRequestWrapper m(String str, com.disney.wdpro.opp.dine.data.services.order.model.a aVar, ey.c cVar, String str2, com.disney.wdpro.opp.dine.data.services.order.model.e eVar, boolean z, List<String> list, String str3, boolean z2, String str4, boolean z3, String str5) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(aVar, "cart");
        Intrinsics.checkNotNullParameter(cVar, "orderTotalRequestPromo");
        Intrinsics.checkNotNullParameter(eVar, "guestMetadata");
        Intrinsics.checkNotNullParameter(str3, "productType");
        Intrinsics.checkNotNullParameter(str4, "offerId");
        Intrinsics.checkNotNullParameter(str5, "lastModified");
        return new OrderTotalRequestWrapper(str, aVar, cVar, str2, eVar, z, list, str3, z2, str4, z3, str5);
    }

    public static /* synthetic */ OrderTotalRequestWrapper n(OppSession oppSession, ey.c cVar, x xVar, AuthenticationManager authenticationManager, o00.e eVar, xx.a aVar, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            cVar = d(oppSession).f();
            Intrinsics.checkNotNullExpressionValue(cVar, "build(...)");
        }
        return l(oppSession, cVar, xVar, authenticationManager, eVar, aVar, z, (i & 128) != 0 ? oppSession.a() : str);
    }

    private static final gy.f o(Profile profile) {
        com.google.common.base.m lastName;
        com.google.common.base.m middleName;
        com.google.common.base.m firstName;
        gy.f.a aVar = new gy.f.a();
        PersonName name = profile != null ? profile.getName() : null;
        aVar.g((name == null || (firstName = name.getFirstName()) == null) ? null : (String) firstName.g()).i((name == null || (middleName = name.getMiddleName()) == null) ? null : (String) middleName.g()).h((name == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.g()).f(u(profile));
        Address shippingAddress = profile != null ? profile.getShippingAddress() : null;
        if (shippingAddress != null) {
            aVar.b(shippingAddress.getLine1()).c(shippingAddress.getLine2()).d(shippingAddress.getCity()).e(shippingAddress.getCountry()).j(shippingAddress.getStateOrProvince()).k(shippingAddress.getPostalCode());
        }
        gy.f fVarA = aVar.a();
        Intrinsics.checkNotNullExpressionValue(fVarA, "build(...)");
        return fVarA;
    }

    private static final gy.h p(com.disney.wdpro.opp.dine.data.services.order.model.c cVar) {
        gy.h hVar = new gy.h();
        String strB = cVar.b();
        Intrinsics.checkNotNullExpressionValue(strB, "getStoreId(...)");
        gy.h hVarA = hVar.a(strB);
        String name = cVar.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return hVarA.b(name);
    }

    private static final boolean q(Phone phone) {
        return (phone == null || v.b(phone.getNumber())) ? false : true;
    }

    public static final Phone r(Profile profile) {
        if (profile == null) {
            return null;
        }
        Phone homePhone = profile.getHomePhone();
        if (q(homePhone)) {
            return homePhone;
        }
        Phone mobilePhone = profile.getMobilePhone();
        if (q(mobilePhone)) {
            return mobilePhone;
        }
        com.google.common.collect.x xVarM = com.google.common.collect.x.m(profile.getPhones());
        final Function1 function1 = new Function1() { // from class: v00.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(m.s((Phone) obj));
            }
        };
        com.google.common.base.m mVarJ = xVarM.j(new q() { // from class: v00.l
            public final boolean apply(Object obj) {
                return m.t(function1, obj);
            }
        });
        if (mVarJ.d()) {
            return (Phone) mVarJ.c();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(Phone phone) {
        return q(phone);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final String u(Profile profile) {
        Phone phoneR = r(profile);
        String internationalNumberWithPrefix = phoneR != null ? phoneR.getInternationalNumberWithPrefix() : null;
        return internationalNumberWithPrefix == null ? "" : internationalNumberWithPrefix;
    }
}
