package t8;

import D3.k;
import G7.UserResponseV3;
import N3.h;
import O3.i;
import O7.UserProfile;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.GlideException;
import io.realm.C1508f0;
import io.realm.M;
import io.realm.W;
import io.realm.Z;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.UserService;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderGetOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupListResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3;
import jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: compiled from: UserInformationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lt8/f;", "LX7/a;", "Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;", "userService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "m", "()Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatar", "Lza/G;", "n", "(Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;)V", "LG7/O;", "userResponse", "p", "(LG7/O;)V", "LO7/L0;", "userProfile", "q", "(LO7/L0;)V", "f", "()V", "Landroid/content/Context;", "context", "", "animationUrl", "Lkotlin/Function0;", "onCompletedCallback", "i", "(Landroid/content/Context;Ljava/lang/String;LKa/a;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;", "l", "()Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements X7.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final UserService userService;

    /* JADX INFO: compiled from: UserInformationLogic.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"t8/f$a", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements h<Drawable> {
        final /* synthetic */ Ka.a<G> a;
        final /* synthetic */ String b;

        a(Ka.a<G> aVar, String str) {
            this.a = aVar;
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean f(Drawable resource, Object model, i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
            t.f(resource, "resource");
            t.f(model, "model");
            t.f(dataSource, "dataSource");
            p065v7.f fVar = p065v7.f.a;
            List<String> listE1 = q.e1(fVar.k());
            listE1.add(this.b);
            fVar.D0(listE1);
            this.a.invoke();
            return true;
        }

        public boolean k(GlideException e, Object model, i<Drawable> target, boolean isFirstResource) {
            t.f(target, "target");
            this.a.invoke();
            return true;
        }
    }

    @p042o7.a
    public f(UserService userService) {
        t.f(userService, "userService");
        this.userService = userService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m, f fVar, M m2) {
        W<RealmString> wAn;
        m.x1(UserInfoRealmObject.class).w().a();
        fVar.h(m);
        C1508f0 c1508f0W = m.x1(TicketGroupV3.class).w();
        t.c(c1508f0W);
        Iterator<E> it = c1508f0W.iterator();
        while (it.hasNext()) {
            ((TicketGroupV3) it.next()).an().n();
        }
        c1508f0W.a();
        C1508f0<TicketInfoV7> c1508f0W2 = m.x1(TicketInfoV7.class).w();
        t.c(c1508f0W2);
        for (TicketInfoV7 ticketInfoV7 : c1508f0W2) {
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3An = ticketInfoV7.An();
            if (ticketUsedStatusResponseV3An != null) {
                ticketUsedStatusResponseV3An.Tm();
            }
            ticketInfoV7.cn().n();
            ticketInfoV7.qn().n();
        }
        c1508f0W2.a();
        m.x1(TicketUsedStatusResponseV3.class).w().a();
        C1508f0<EntryRequestOfferHistoryV2> c1508f0W3 = m.x1(EntryRequestOfferHistoryV2.class).w();
        t.c(c1508f0W3);
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : c1508f0W3) {
            entryRequestOfferHistoryV2.nn().n();
            entryRequestOfferHistoryV2.tn().n();
            entryRequestOfferHistoryV2.cn().n();
            entryRequestOfferHistoryV2.sn().n();
        }
        c1508f0W3.a();
        C1508f0<SmartKeyRealmObject> c1508f0W4 = m.x1(SmartKeyRealmObject.class).w();
        t.c(c1508f0W4);
        for (SmartKeyRealmObject smartKeyRealmObject : c1508f0W4) {
            smartKeyRealmObject.gn().n();
            smartKeyRealmObject.sn().n();
            W<HotelRoomGuideRoute> wMn = smartKeyRealmObject.mn();
            Iterator<HotelRoomGuideRoute> it2 = wMn.iterator();
            while (it2.hasNext()) {
                it2.next().Zm().n();
            }
            wMn.n();
        }
        c1508f0W4.a();
        m.x1(OnlineCheckInNoticeInfo.class).w().a();
        m.x1(OnlineCheckinGroup.class).w().a();
        m.x1(HotelRoomGuideRoute.class).w().a();
        m.x1(HotelRoomGuideRouteStep.class).w().a();
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m.x1(LastModifiedRealmObject.class).n("url", "rest/v5/onlinecheckin/statuses").x();
        if (lastModifiedRealmObject != null) {
            lastModifiedRealmObject.Tm();
        }
        C1508f0 c1508f0W5 = m.x1(LastModifiedRealmObject.class).e("url", "rest/v6/onlinecheckin/key/").w();
        if (c1508f0W5 != null) {
            c1508f0W5.a();
        }
        ETagRealmObject eTagRealmObject = (ETagRealmObject) m.x1(ETagRealmObject.class).n("url", "rest/v5/onlinecheckin/statuses").x();
        if (eTagRealmObject != null) {
            eTagRealmObject.Tm();
        }
        C1508f0 c1508f0W6 = m.x1(FastPassStandardV2.class).w();
        t.c(c1508f0W6);
        Iterator<E> it3 = c1508f0W6.iterator();
        while (it3.hasNext()) {
            ((FastPassStandardV2) it3.next()).bn().n();
        }
        c1508f0W6.a();
        C1508f0<FastPassNonStandardV3> c1508f0W7 = m.x1(FastPassNonStandardV3.class).w();
        t.c(c1508f0W7);
        for (FastPassNonStandardV3 fastPassNonStandardV3 : c1508f0W7) {
            fastPassNonStandardV3.cn().n();
            fastPassNonStandardV3.Zm().n();
            Iterator<FastPassNonStandardAvailableFacility> it4 = fastPassNonStandardV3.an().iterator();
            while (it4.hasNext()) {
                it4.next().Hm().n();
            }
            fastPassNonStandardV3.an().n();
        }
        c1508f0W7.a();
        C1508f0<PremierAccessContentV3> c1508f0W8 = m.x1(PremierAccessContentV3.class).w();
        t.c(c1508f0W8);
        for (PremierAccessContentV3 premierAccessContentV3 : c1508f0W8) {
            premierAccessContentV3.cn().n();
            PremierAccessAvailableFacility premierAccessAvailableFacilityAn = premierAccessContentV3.an();
            if (premierAccessAvailableFacilityAn != null) {
                premierAccessAvailableFacilityAn.Tm();
            }
        }
        c1508f0W8.a();
        m.x1(AvatarImageRealmObject.class).w().a();
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) m.x1(PhotoGetPhotosResponseV2.class).x();
        if (photoGetPhotosResponseV2 != null) {
            photoGetPhotosResponseV2.an().n();
            photoGetPhotosResponseV2.Zm().n();
            photoGetPhotosResponseV2.Tm();
        }
        m.x1(PhotoNewImageResponse.class).w().a();
        ETagRealmObject eTagRealmObject2 = (ETagRealmObject) m.x1(ETagRealmObject.class).n("url", "rest/v2/photo/photos").x();
        if (eTagRealmObject2 != null) {
            eTagRealmObject2.Tm();
        }
        PhotoOrderResponse photoOrderResponse = (PhotoOrderResponse) m.x1(PhotoOrderResponse.class).x();
        if (photoOrderResponse != null) {
            for (PhotoOrderHistory photoOrderHistory : photoOrderResponse.Zm()) {
                PhotoOrderItem photoOrderItemDn = photoOrderHistory.dn();
                if (photoOrderItemDn != null && (wAn = photoOrderItemDn.an()) != null) {
                    wAn.n();
                }
                PhotoOrderItem photoOrderItemDn2 = photoOrderHistory.dn();
                if (photoOrderItemDn2 != null) {
                    photoOrderItemDn2.Tm();
                }
                PhotoHistoryBillingAddress photoHistoryBillingAddressZm = photoOrderHistory.Zm();
                if (photoHistoryBillingAddressZm != null) {
                    photoHistoryBillingAddressZm.Tm();
                }
                PhotoHistoryShippingAddress photoHistoryShippingAddressLn = photoOrderHistory.ln();
                if (photoHistoryShippingAddressLn != null) {
                    photoHistoryShippingAddressLn.Tm();
                }
            }
            photoOrderResponse.Zm().n();
            photoOrderResponse.Tm();
        }
        C1508f0<PartyGroupListResponse> c1508f0W9 = m.x1(PartyGroupListResponse.class).w();
        t.c(c1508f0W9);
        for (PartyGroupListResponse partyGroupListResponse : c1508f0W9) {
            Iterator<PartyGroup> it5 = partyGroupListResponse.Zm().iterator();
            while (it5.hasNext()) {
                it5.next().bn().n();
            }
            partyGroupListResponse.Zm().n();
        }
        c1508f0W9.a();
        C1508f0 c1508f0W10 = m.x1(MobileOrderGetOrderResponse.class).w();
        Iterator<E> it6 = c1508f0W10.iterator();
        while (it6.hasNext()) {
            ((MobileOrderGetOrderResponse) it6.next()).Zm().n();
        }
        c1508f0W10.a();
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) m.x1(RadioNodeTokenRealmObject.class).x();
        if (radioNodeTokenRealmObject != null) {
            radioNodeTokenRealmObject.Zm().n();
            radioNodeTokenRealmObject.Tm();
        }
        jp.tokyodisneyresort.portalapp.ui.a.b.g(false);
        m.x1(PhotoGetKeyResponse.class).w().a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(f fVar, Context context, String str, Ka.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar = new Ka.a() { // from class: t8.a
                public final Object invoke() {
                    return f.k();
                }
            };
        }
        fVar.i(context, str, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(M m, Avatar avatar, M m2) {
        UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) m.x1(UserInfoRealmObject.class).x();
        if (userInfoRealmObject != null) {
            userInfoRealmObject.gn(avatar.getId());
            userInfoRealmObject.hn(avatar.an());
            userInfoRealmObject.fn(avatar.Zm());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(M m, UserResponseV3 userResponseV3, M m2) {
        String firstName;
        Avatar avatar;
        Avatar avatar2;
        String strAn;
        Avatar avatar3;
        UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) m.x1(UserInfoRealmObject.class).x();
        if (userInfoRealmObject == null) {
            userInfoRealmObject = (UserInfoRealmObject) m.g1(UserInfoRealmObject.class);
        }
        UserProfile userProfile = userResponseV3.getUserProfile();
        String str = "";
        if (userProfile == null || (firstName = userProfile.getFirstName()) == null) {
            firstName = "";
        }
        userInfoRealmObject.jn(firstName);
        UserProfile userProfile2 = userResponseV3.getUserProfile();
        userInfoRealmObject.gn((userProfile2 == null || (avatar3 = userProfile2.getAvatar()) == null) ? -1L : avatar3.getId());
        UserProfile userProfile3 = userResponseV3.getUserProfile();
        if (userProfile3 != null && (avatar2 = userProfile3.getAvatar()) != null && (strAn = avatar2.an()) != null) {
            str = strAn;
        }
        userInfoRealmObject.hn(str);
        UserProfile userProfile4 = userResponseV3.getUserProfile();
        String strZm = null;
        userInfoRealmObject.kn(userProfile4 != null ? userProfile4.getSwid() : null);
        UserProfile userProfile5 = userResponseV3.getUserProfile();
        if (userProfile5 != null && (avatar = userProfile5.getAvatar()) != null) {
            strZm = avatar.Zm();
        }
        userInfoRealmObject.fn(strZm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(M m, UserProfile userProfile, M m2) {
        String strAn;
        UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) m.x1(UserInfoRealmObject.class).x();
        if (userInfoRealmObject == null) {
            userInfoRealmObject = (UserInfoRealmObject) m.g1(UserInfoRealmObject.class);
        }
        String firstName = userProfile.getFirstName();
        String str = "";
        if (firstName == null) {
            firstName = "";
        }
        userInfoRealmObject.jn(firstName);
        Avatar avatar = userProfile.getAvatar();
        userInfoRealmObject.gn(avatar != null ? avatar.getId() : -1L);
        Avatar avatar2 = userProfile.getAvatar();
        if (avatar2 != null && (strAn = avatar2.an()) != null) {
            str = strAn;
        }
        userInfoRealmObject.hn(str);
        userInfoRealmObject.kn(userProfile.getSwid());
        Avatar avatar3 = userProfile.getAvatar();
        userInfoRealmObject.fn(avatar3 != null ? avatar3.Zm() : null);
    }

    public final void f() {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: t8.c
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.g(mC, this, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            p065v7.f.a.a1(null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public void h(M m) {
        X7.a.b.a(this, m);
    }

    public final void i(Context context, String animationUrl, Ka.a<G> onCompletedCallback) {
        t.f(context, "context");
        t.f(animationUrl, "animationUrl");
        t.f(onCompletedCallback, "onCompletedCallback");
        k.a aVar = new k.a();
        p065v7.f fVar = p065v7.f.a;
        D3.h hVar = new D3.h(animationUrl, aVar.b("Cookie", fVar.V()).c());
        List<String> listE1 = q.e1(fVar.k());
        listE1.remove(animationUrl);
        fVar.D0(listE1);
        com.bumptech.glide.c.u(context).t(hVar).Q0(new a(onCompletedCallback, animationUrl)).X0();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final UserService getUserService() {
        return this.userService;
    }

    public final UserInfoRealmObject m() {
        Z zU0;
        M mC = z0.a.c();
        try {
            UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) mC.x1(UserInfoRealmObject.class).x();
            if (userInfoRealmObject != null) {
                zU0 = mC.U0(userInfoRealmObject);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (UserInfoRealmObject) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void n(final Avatar avatar) {
        t.f(avatar, "avatar");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: t8.e
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.o(mC, avatar, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void p(final UserResponseV3 userResponse) {
        t.f(userResponse, "userResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: t8.b
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.r(mC, userResponse, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void q(final UserProfile userProfile) {
        t.f(userProfile, "userProfile");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: t8.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.s(mC, userProfile, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
