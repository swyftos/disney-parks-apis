package p257t8;

import C3.k;
import D7.UserResponseV3;
import Ia.b;
import L7.UserProfile;
import M3.h;
import N3.i;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.GlideException;
import io.realm.C3483f0;
import io.realm.M;
import io.realm.W;
import io.realm.Z;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p337za.G;

/* JADX INFO: compiled from: UserInformationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lt8/f;", "LU7/a;", "Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;", "userService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "m", "()Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatar", "Lza/G;", "n", "(Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;)V", "LD7/O;", "userResponse", "p", "(LD7/O;)V", "LL7/L0;", "userProfile", "q", "(LL7/L0;)V", "f", "()V", "Landroid/content/Context;", "context", "", "animationUrl", "Lkotlin/Function0;", "onCompletedCallback", "i", "(Landroid/content/Context;Ljava/lang/String;LKa/a;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;", "l", "()Ljp/tokyodisneyresort/portalapp/domain/apis/UserService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements U7.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final UserService userService;

    /* JADX INFO: compiled from: UserInformationLogic.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"t8/f$a", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LN3/i;", "target", "", "isFirstResource", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "resource", "Lw3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements h<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ka.a<G> f54457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f54458b;

        a(Ka.a<G> aVar, String str) {
            this.f54457a = aVar;
            this.f54458b = str;
        }

        @Override // M3.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable resource, Object model, i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
            C4448t.f(resource, "resource");
            C4448t.f(model, "model");
            C4448t.f(dataSource, "dataSource");
            g gVar = g.f51057a;
            List<String> listE1 = C4423q.e1(gVar.k());
            listE1.add(this.f54458b);
            gVar.D0(listE1);
            this.f54457a.invoke();
            return true;
        }

        @Override // M3.h
        public boolean d(GlideException e10, Object model, i<Drawable> target, boolean isFirstResource) {
            C4448t.f(target, "target");
            this.f54457a.invoke();
            return true;
        }
    }

    @p139k7.a
    public f(UserService userService) {
        C4448t.f(userService, "userService");
        this.userService = userService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m10, f fVar, M m11) {
        W<RealmString> wGn;
        m10.x1(UserInfoRealmObject.class).w().a();
        fVar.h(m10);
        C3483f0 c3483f0W = m10.x1(TicketGroupV3.class).w();
        C4448t.c(c3483f0W);
        Iterator<E> it = c3483f0W.iterator();
        while (it.hasNext()) {
            ((TicketGroupV3) it.next()).Gn().n();
        }
        c3483f0W.a();
        C3483f0<TicketInfoV7> c3483f0W2 = m10.x1(TicketInfoV7.class).w();
        C4448t.c(c3483f0W2);
        for (TicketInfoV7 ticketInfoV7 : c3483f0W2) {
            TicketUsedStatusResponseV3 ticketUsedStatusResponseV3Ho = ticketInfoV7.ho();
            if (ticketUsedStatusResponseV3Ho != null) {
                ticketUsedStatusResponseV3Ho.zn();
            }
            ticketInfoV7.In().n();
            ticketInfoV7.Wn().n();
        }
        c3483f0W2.a();
        m10.x1(TicketUsedStatusResponseV3.class).w().a();
        C3483f0<EntryRequestOfferHistoryV2> c3483f0W3 = m10.x1(EntryRequestOfferHistoryV2.class).w();
        C4448t.c(c3483f0W3);
        for (EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 : c3483f0W3) {
            entryRequestOfferHistoryV2.Tn().n();
            entryRequestOfferHistoryV2.Zn().n();
            entryRequestOfferHistoryV2.In().n();
            entryRequestOfferHistoryV2.Yn().n();
        }
        c3483f0W3.a();
        C3483f0<SmartKeyRealmObject> c3483f0W4 = m10.x1(SmartKeyRealmObject.class).w();
        C4448t.c(c3483f0W4);
        for (SmartKeyRealmObject smartKeyRealmObject : c3483f0W4) {
            smartKeyRealmObject.Mn().n();
            smartKeyRealmObject.Yn().n();
            W<HotelRoomGuideRoute> wSn = smartKeyRealmObject.Sn();
            Iterator<HotelRoomGuideRoute> it2 = wSn.iterator();
            while (it2.hasNext()) {
                it2.next().Fn().n();
            }
            wSn.n();
        }
        c3483f0W4.a();
        m10.x1(OnlineCheckInNoticeInfo.class).w().a();
        m10.x1(OnlineCheckinGroup.class).w().a();
        m10.x1(HotelRoomGuideRoute.class).w().a();
        m10.x1(HotelRoomGuideRouteStep.class).w().a();
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m10.x1(LastModifiedRealmObject.class).n("url", "rest/v5/onlinecheckin/statuses").x();
        if (lastModifiedRealmObject != null) {
            lastModifiedRealmObject.zn();
        }
        C3483f0 c3483f0W5 = m10.x1(LastModifiedRealmObject.class).e("url", "rest/v6/onlinecheckin/key/").w();
        if (c3483f0W5 != null) {
            c3483f0W5.a();
        }
        ETagRealmObject eTagRealmObject = (ETagRealmObject) m10.x1(ETagRealmObject.class).n("url", "rest/v5/onlinecheckin/statuses").x();
        if (eTagRealmObject != null) {
            eTagRealmObject.zn();
        }
        C3483f0 c3483f0W6 = m10.x1(FastPassStandardV2.class).w();
        C4448t.c(c3483f0W6);
        Iterator<E> it3 = c3483f0W6.iterator();
        while (it3.hasNext()) {
            ((FastPassStandardV2) it3.next()).Hn().n();
        }
        c3483f0W6.a();
        C3483f0<FastPassNonStandardV3> c3483f0W7 = m10.x1(FastPassNonStandardV3.class).w();
        C4448t.c(c3483f0W7);
        for (FastPassNonStandardV3 fastPassNonStandardV3 : c3483f0W7) {
            fastPassNonStandardV3.In().n();
            fastPassNonStandardV3.Fn().n();
            Iterator<FastPassNonStandardAvailableFacility> it4 = fastPassNonStandardV3.Gn().iterator();
            while (it4.hasNext()) {
                it4.next().mn().n();
            }
            fastPassNonStandardV3.Gn().n();
        }
        c3483f0W7.a();
        C3483f0<PremierAccessContentV3> c3483f0W8 = m10.x1(PremierAccessContentV3.class).w();
        C4448t.c(c3483f0W8);
        for (PremierAccessContentV3 premierAccessContentV3 : c3483f0W8) {
            premierAccessContentV3.In().n();
            PremierAccessAvailableFacility premierAccessAvailableFacilityGn = premierAccessContentV3.Gn();
            if (premierAccessAvailableFacilityGn != null) {
                premierAccessAvailableFacilityGn.zn();
            }
        }
        c3483f0W8.a();
        m10.x1(AvatarImageRealmObject.class).w().a();
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) m10.x1(PhotoGetPhotosResponseV2.class).x();
        if (photoGetPhotosResponseV2 != null) {
            photoGetPhotosResponseV2.Gn().n();
            photoGetPhotosResponseV2.Fn().n();
            photoGetPhotosResponseV2.zn();
        }
        m10.x1(PhotoNewImageResponse.class).w().a();
        ETagRealmObject eTagRealmObject2 = (ETagRealmObject) m10.x1(ETagRealmObject.class).n("url", "rest/v2/photo/photos").x();
        if (eTagRealmObject2 != null) {
            eTagRealmObject2.zn();
        }
        PhotoOrderResponse photoOrderResponse = (PhotoOrderResponse) m10.x1(PhotoOrderResponse.class).x();
        if (photoOrderResponse != null) {
            for (PhotoOrderHistory photoOrderHistory : photoOrderResponse.Fn()) {
                PhotoOrderItem photoOrderItemJn = photoOrderHistory.Jn();
                if (photoOrderItemJn != null && (wGn = photoOrderItemJn.Gn()) != null) {
                    wGn.n();
                }
                PhotoOrderItem photoOrderItemJn2 = photoOrderHistory.Jn();
                if (photoOrderItemJn2 != null) {
                    photoOrderItemJn2.zn();
                }
                PhotoHistoryBillingAddress photoHistoryBillingAddressFn = photoOrderHistory.Fn();
                if (photoHistoryBillingAddressFn != null) {
                    photoHistoryBillingAddressFn.zn();
                }
                PhotoHistoryShippingAddress photoHistoryShippingAddressRn = photoOrderHistory.Rn();
                if (photoHistoryShippingAddressRn != null) {
                    photoHistoryShippingAddressRn.zn();
                }
            }
            photoOrderResponse.Fn().n();
            photoOrderResponse.zn();
        }
        C3483f0<PartyGroupListResponse> c3483f0W9 = m10.x1(PartyGroupListResponse.class).w();
        C4448t.c(c3483f0W9);
        for (PartyGroupListResponse partyGroupListResponse : c3483f0W9) {
            Iterator<PartyGroup> it5 = partyGroupListResponse.Fn().iterator();
            while (it5.hasNext()) {
                it5.next().Hn().n();
            }
            partyGroupListResponse.Fn().n();
        }
        c3483f0W9.a();
        C3483f0 c3483f0W10 = m10.x1(MobileOrderGetOrderResponse.class).w();
        Iterator<E> it6 = c3483f0W10.iterator();
        while (it6.hasNext()) {
            ((MobileOrderGetOrderResponse) it6.next()).Fn().n();
        }
        c3483f0W10.a();
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) m10.x1(RadioNodeTokenRealmObject.class).x();
        if (radioNodeTokenRealmObject != null) {
            radioNodeTokenRealmObject.Fn().n();
            radioNodeTokenRealmObject.zn();
        }
        jp.tokyodisneyresort.portalapp.ui.a.INSTANCE.g(false);
        m10.x1(PhotoGetKeyResponse.class).w().a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(f fVar, Context context, String str, Ka.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = new Ka.a() { // from class: t8.e
                @Override // Ka.a
                public final Object invoke() {
                    return f.k();
                }
            };
        }
        fVar.i(context, str, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(M m10, Avatar avatar, M m11) {
        UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) m10.x1(UserInfoRealmObject.class).x();
        if (userInfoRealmObject != null) {
            userInfoRealmObject.Mn(avatar.getId());
            userInfoRealmObject.Nn(avatar.Gn());
            userInfoRealmObject.Ln(avatar.Fn());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(M m10, UserResponseV3 userResponseV3, M m11) {
        String firstName;
        Avatar avatar;
        Avatar avatar2;
        String strGn;
        Avatar avatar3;
        UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) m10.x1(UserInfoRealmObject.class).x();
        if (userInfoRealmObject == null) {
            userInfoRealmObject = (UserInfoRealmObject) m10.g1(UserInfoRealmObject.class);
        }
        UserProfile userProfile = userResponseV3.getUserProfile();
        String str = "";
        if (userProfile == null || (firstName = userProfile.getFirstName()) == null) {
            firstName = "";
        }
        userInfoRealmObject.Pn(firstName);
        UserProfile userProfile2 = userResponseV3.getUserProfile();
        userInfoRealmObject.Mn((userProfile2 == null || (avatar3 = userProfile2.getAvatar()) == null) ? -1L : avatar3.getId());
        UserProfile userProfile3 = userResponseV3.getUserProfile();
        if (userProfile3 != null && (avatar2 = userProfile3.getAvatar()) != null && (strGn = avatar2.Gn()) != null) {
            str = strGn;
        }
        userInfoRealmObject.Nn(str);
        UserProfile userProfile4 = userResponseV3.getUserProfile();
        String strFn = null;
        userInfoRealmObject.Qn(userProfile4 != null ? userProfile4.getSwid() : null);
        UserProfile userProfile5 = userResponseV3.getUserProfile();
        if (userProfile5 != null && (avatar = userProfile5.getAvatar()) != null) {
            strFn = avatar.Fn();
        }
        userInfoRealmObject.Ln(strFn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(M m10, UserProfile userProfile, M m11) {
        String strGn;
        UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) m10.x1(UserInfoRealmObject.class).x();
        if (userInfoRealmObject == null) {
            userInfoRealmObject = (UserInfoRealmObject) m10.g1(UserInfoRealmObject.class);
        }
        String firstName = userProfile.getFirstName();
        String str = "";
        if (firstName == null) {
            firstName = "";
        }
        userInfoRealmObject.Pn(firstName);
        Avatar avatar = userProfile.getAvatar();
        userInfoRealmObject.Mn(avatar != null ? avatar.getId() : -1L);
        Avatar avatar2 = userProfile.getAvatar();
        if (avatar2 != null && (strGn = avatar2.Gn()) != null) {
            str = strGn;
        }
        userInfoRealmObject.Nn(str);
        userInfoRealmObject.Qn(userProfile.getSwid());
        Avatar avatar3 = userProfile.getAvatar();
        userInfoRealmObject.Ln(avatar3 != null ? avatar3.Fn() : null);
    }

    public final void f() throws IOException {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: t8.b
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.g(mC, this, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
            g.f51057a.a1(null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public void h(M m10) {
        U7.a.b.a(this, m10);
    }

    public final void i(Context context, String animationUrl, Ka.a<G> onCompletedCallback) {
        C4448t.f(context, "context");
        C4448t.f(animationUrl, "animationUrl");
        C4448t.f(onCompletedCallback, "onCompletedCallback");
        k.a aVar = new k.a();
        g gVar = g.f51057a;
        C3.h hVar = new C3.h(animationUrl, aVar.b("Cookie", gVar.V()).c());
        List<String> listE1 = C4423q.e1(gVar.k());
        listE1.remove(animationUrl);
        gVar.D0(listE1);
        c.u(context).t(hVar).Q0(new a(onCompletedCallback, animationUrl)).X0();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final UserService getUserService() {
        return this.userService;
    }

    public final UserInfoRealmObject m() {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) mC.x1(UserInfoRealmObject.class).x();
            if (userInfoRealmObject != null) {
                zN0 = mC.N0(userInfoRealmObject);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            b.a(mC, null);
            return (UserInfoRealmObject) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void n(final Avatar avatar) throws IOException {
        C4448t.f(avatar, "avatar");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: t8.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.o(mC, avatar, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void p(final UserResponseV3 userResponse) {
        C4448t.f(userResponse, "userResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: t8.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.r(mC, userResponse, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void q(final UserProfile userProfile) throws IOException {
        C4448t.f(userProfile, "userProfile");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: t8.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.s(mC, userProfile, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }
}
