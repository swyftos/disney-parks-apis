package jp.tokyodisneyresort.portalapp.domain.onlinephoto;

import A7.PhotoAddPhotokeyRequest;
import A7.PhotoDetermineQrCodeRequest;
import A7.PhotoDownloadCountForm;
import A7.PhotoOrderAuthorizeRequest;
import A7.PhotoOrderCheckoutRequest;
import A7.PhotoOrderRegistForm;
import A7.PhotoRideCancelAutoLinkRequest;
import A7.PhotoRideConfirmRequest;
import A7.PhotoRideForm;
import D7.PhotoDetermineQrCodeResponse;
import D7.PhotoRideConfirmResponseV2;
import D7.PhotoRideDecideResponseV2;
import Ia.b;
import L7.EnumC1431b;
import io.realm.M;
import io.realm.W;
import java.io.IOException;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.EtagOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.OnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoHistoryShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.C4364c;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p337za.G;
import retrofit2.http.PUT;

/* JADX INFO: compiled from: OnlinePhotoLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u0015¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u001d\u00104\u001a\u0002032\u0006\u00101\u001a\u0002002\u0006\u0010\u001a\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u0002072\u0006\u0010\u0011\u001a\u000206¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020&2\u0006\u0010\u0011\u001a\u000206¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020<¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020&2\u0006\u0010B\u001a\u00020\n¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020&2\u0006\u0010B\u001a\u00020-¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020&2\u0006\u0010B\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020&2\u0006\u0010J\u001a\u00020\u0015¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020&2\u0006\u0010B\u001a\u00020?¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020&2\u0006\u0010B\u001a\u00020\r¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020&2\u0006\u0010J\u001a\u00020\u0015¢\u0006\u0004\bQ\u0010LJ\u000f\u0010R\u001a\u0004\u0018\u00010-¢\u0006\u0004\bR\u0010/J\u000f\u0010S\u001a\u0004\u0018\u00010G¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u0004\u0018\u00010?¢\u0006\u0004\bU\u0010AJ\u000f\u0010V\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bV\u0010\u000fJ\u0015\u0010Y\u001a\u00020X2\u0006\u0010\u001a\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ\u0015\u0010\\\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020[¢\u0006\u0004\b\\\u0010]R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e¨\u0006f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;", "onlinePhotoService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "ctokenOnlinePhotoService", "Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;", "etagOnlinePhotoService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "y", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "u", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "LA7/A;", "form", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "v", "(LA7/A;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "", "orderUniqueId", "requestOrderUpdate", "(Ljava/lang/String;LA7/A;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "LA7/y;", "request", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "r", "(Ljava/lang/String;LA7/y;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "t", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "LA7/z;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "s", "(Ljava/lang/String;LA7/z;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "LA7/x;", "Lza/G;", "w", "(LA7/x;)V", "postalCode", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "q", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse;", "x", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse;", "LL7/b;", "scene", "LA7/D;", "LD7/w;", "B", "(LL7/b;LA7/D;)LD7/w;", "LA7/E;", "LD7/x;", "C", "(LA7/E;)LD7/x;", "z", "(LA7/E;)V", "LA7/C;", "A", "(LA7/C;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "D", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "response", "I", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;)V", "G", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2;", "K", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2;)V", "ridePhotoNumber", "O", "(Ljava/lang/String;)V", "M", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;)V", "E", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;)V", "h", "l", "m", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2;", "n", "k", "LA7/w;", "LD7/t;", "p", "(LA7/w;)LD7/t;", "LA7/v;", "o", "(LA7/v;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;", "j", "()Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlinePhotoLogic {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final OnlinePhotoService onlinePhotoService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CtokenOnlinePhotoService ctokenOnlinePhotoService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final EtagOnlinePhotoService etagOnlinePhotoService;

    @a
    public OnlinePhotoLogic(OnlinePhotoService onlinePhotoService, CtokenOnlinePhotoService ctokenOnlinePhotoService, EtagOnlinePhotoService etagOnlinePhotoService) {
        C4448t.f(onlinePhotoService, "onlinePhotoService");
        C4448t.f(ctokenOnlinePhotoService, "ctokenOnlinePhotoService");
        C4448t.f(etagOnlinePhotoService, "etagOnlinePhotoService");
        this.onlinePhotoService = onlinePhotoService;
        this.ctokenOnlinePhotoService = ctokenOnlinePhotoService;
        this.etagOnlinePhotoService = etagOnlinePhotoService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(M m10, PhotoOrderResponse photoOrderResponse, M m11) {
        W<RealmString> wGn;
        PhotoOrderResponse photoOrderResponse2 = (PhotoOrderResponse) m10.x1(PhotoOrderResponse.class).x();
        if (photoOrderResponse2 != null) {
            for (PhotoOrderHistory photoOrderHistory : photoOrderResponse2.Fn()) {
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
            photoOrderResponse2.Fn().n();
            photoOrderResponse2.zn();
        }
        m10.r1(photoOrderResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(M m10, PhotoGetKeyResponse photoGetKeyResponse, M m11) {
        PhotoGetKeyResponse photoGetKeyResponse2 = (PhotoGetKeyResponse) m10.x1(PhotoGetKeyResponse.class).x();
        if (photoGetKeyResponse2 != null) {
            photoGetKeyResponse2.zn();
        }
        m10.r1(photoGetKeyResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(M m10, PhotoMasterResponse photoMasterResponse, M m11) {
        PhotoMasterResponse photoMasterResponse2 = (PhotoMasterResponse) m10.x1(PhotoMasterResponse.class).x();
        if (photoMasterResponse2 != null) {
            W<PhotoProduct> wIn = photoMasterResponse2.In();
            Iterator<PhotoProduct> it = wIn.iterator();
            while (it.hasNext()) {
                it.next().In().n();
            }
            wIn.n();
            photoMasterResponse2.Fn().n();
            photoMasterResponse2.Gn().n();
        }
        m10.r1(photoMasterResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(M m10, PhotoGetPhotosResponseV2 photoGetPhotosResponseV2, M m11) {
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV3 = (PhotoGetPhotosResponseV2) m10.x1(PhotoGetPhotosResponseV2.class).x();
        if (photoGetPhotosResponseV3 != null) {
            photoGetPhotosResponseV3.Gn().n();
            photoGetPhotosResponseV3.Fn().n();
            photoGetPhotosResponseV3.zn();
        }
        m10.r1(photoGetPhotosResponseV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(M m10, PhotoNewImageResponse photoNewImageResponse, M m11) {
        PhotoNewImageResponse photoNewImageResponse2 = (PhotoNewImageResponse) m10.x1(PhotoNewImageResponse.class).x();
        if (photoNewImageResponse2 == null) {
            photoNewImageResponse2 = (PhotoNewImageResponse) m10.g1(PhotoNewImageResponse.class);
        }
        photoNewImageResponse2.Gn(photoNewImageResponse.Fn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(M m10, String str, M m11) {
        W<PhotoImageV2> wGn;
        PhotoImageV2 next;
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) m10.x1(PhotoGetPhotosResponseV2.class).x();
        if (photoGetPhotosResponseV2 == null || (wGn = photoGetPhotosResponseV2.Gn()) == null) {
            return;
        }
        Iterator<PhotoImageV2> it = wGn.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C4448t.a(next.Un(), str));
        PhotoImageV2 photoImageV2 = next;
        if (photoImageV2 != null) {
            photoImageV2.Xn(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(M m10, String str, M m11) {
        W<PhotoImageV2> wGn;
        PhotoImageV2 next;
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) m10.x1(PhotoGetPhotosResponseV2.class).x();
        if (photoGetPhotosResponseV2 == null || (wGn = photoGetPhotosResponseV2.Gn()) == null) {
            return;
        }
        Iterator<PhotoImageV2> it = wGn.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C4448t.a(next.Un(), str));
        PhotoImageV2 photoImageV2 = next;
        if (photoImageV2 != null) {
            wGn.remove(photoImageV2);
            photoImageV2.zn();
        }
    }

    public final void A(PhotoRideCancelAutoLinkRequest request) {
        C4448t.f(request, "request");
        this.ctokenOnlinePhotoService.requestPhotoRideCancelAutoLink(request).execute();
    }

    public final PhotoRideConfirmResponseV2 B(EnumC1431b scene, PhotoRideConfirmRequest request) {
        C4448t.f(scene, "scene");
        C4448t.f(request, "request");
        PhotoRideConfirmResponseV2 photoRideConfirmResponseV2Body = this.ctokenOnlinePhotoService.requestPhotoRideConfirm(scene, request).execute().body();
        if (photoRideConfirmResponseV2Body != null) {
            return photoRideConfirmResponseV2Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoRideDecideResponseV2 C(PhotoRideForm form) {
        C4448t.f(form, "form");
        PhotoRideDecideResponseV2 photoRideDecideResponseV2Body = this.ctokenOnlinePhotoService.requestPhotoRideDecide(form).execute().body();
        if (photoRideDecideResponseV2Body != null) {
            return photoRideDecideResponseV2Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoNewImageResponse D() throws ServerErrorException {
        PhotoNewImageResponse photoNewImageResponseBody = this.ctokenOnlinePhotoService.requestPhotosNew().execute().body();
        if (photoNewImageResponseBody != null) {
            return photoNewImageResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void E(final PhotoOrderResponse response) {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: e8.e
                @Override // io.realm.M.a
                public final void a(M m10) {
                    OnlinePhotoLogic.F(mC, response, m10);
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

    public final void G(final PhotoGetKeyResponse response) {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: e8.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    OnlinePhotoLogic.H(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
            g.f51057a.a1(C4364c.b(C4364c.a(response.Gn())));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void I(final PhotoMasterResponse response) {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: e8.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    OnlinePhotoLogic.J(mC, response, m10);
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

    public final void K(final PhotoGetPhotosResponseV2 response) {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: e8.g
                @Override // io.realm.M.a
                public final void a(M m10) {
                    OnlinePhotoLogic.L(mC, response, m10);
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

    public final void M(final PhotoNewImageResponse response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: e8.f
                @Override // io.realm.M.a
                public final void a(M m10) {
                    OnlinePhotoLogic.N(mC, response, m10);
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

    public final void O(final String ridePhotoNumber) {
        C4448t.f(ridePhotoNumber, "ridePhotoNumber");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: e8.b
                @Override // io.realm.M.a
                public final void a(M m10) {
                    OnlinePhotoLogic.P(mC, ridePhotoNumber, m10);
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

    public final void h(final String ridePhotoNumber) {
        C4448t.f(ridePhotoNumber, "ridePhotoNumber");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: e8.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    OnlinePhotoLogic.i(mC, ridePhotoNumber, m10);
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

    /* JADX INFO: renamed from: j, reason: from getter */
    public final EtagOnlinePhotoService getEtagOnlinePhotoService() {
        return this.etagOnlinePhotoService;
    }

    public final PhotoOrderResponse k() {
        M mC = B0.f46809a.c();
        try {
            PhotoOrderResponse photoOrderResponse = (PhotoOrderResponse) mC.x1(PhotoOrderResponse.class).x();
            PhotoOrderResponse photoOrderResponse2 = photoOrderResponse != null ? (PhotoOrderResponse) mC.N0(photoOrderResponse) : null;
            b.a(mC, null);
            return photoOrderResponse2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final PhotoGetKeyResponse l() throws IOException {
        M mC = B0.f46809a.c();
        try {
            PhotoGetKeyResponse photoGetKeyResponse = (PhotoGetKeyResponse) mC.x1(PhotoGetKeyResponse.class).x();
            PhotoGetKeyResponse photoGetKeyResponse2 = photoGetKeyResponse != null ? (PhotoGetKeyResponse) mC.N0(photoGetKeyResponse) : null;
            b.a(mC, null);
            return photoGetKeyResponse2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final PhotoGetPhotosResponseV2 m() {
        M mC = B0.f46809a.c();
        try {
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) mC.x1(PhotoGetPhotosResponseV2.class).x();
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV3 = photoGetPhotosResponseV2 != null ? (PhotoGetPhotosResponseV2) mC.N0(photoGetPhotosResponseV2) : null;
            b.a(mC, null);
            return photoGetPhotosResponseV3;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final PhotoNewImageResponse n() throws IOException {
        M mC = B0.f46809a.c();
        try {
            PhotoNewImageResponse photoNewImageResponse = (PhotoNewImageResponse) mC.x1(PhotoNewImageResponse.class).x();
            PhotoNewImageResponse photoNewImageResponse2 = photoNewImageResponse != null ? (PhotoNewImageResponse) mC.N0(photoNewImageResponse) : null;
            b.a(mC, null);
            return photoNewImageResponse2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void o(PhotoAddPhotokeyRequest request) {
        C4448t.f(request, "request");
        this.ctokenOnlinePhotoService.requestAddPhotoKey(request).execute();
    }

    public final PhotoDetermineQrCodeResponse p(PhotoDetermineQrCodeRequest request) throws ServerErrorException {
        C4448t.f(request, "request");
        PhotoDetermineQrCodeResponse photoDetermineQrCodeResponseBody = this.ctokenOnlinePhotoService.requestPhotoDetermineQR(request).execute().body();
        if (photoDetermineQrCodeResponseBody != null) {
            return photoDetermineQrCodeResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoAddressResponse q(String postalCode) throws ServerErrorException {
        C4448t.f(postalCode, "postalCode");
        PhotoAddressResponse photoAddressResponseBody = this.onlinePhotoService.requestAddresses(postalCode).execute().body();
        if (photoAddressResponseBody != null) {
            return photoAddressResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoOrderAuthorizeResponse r(String orderUniqueId, PhotoOrderAuthorizeRequest request) throws ServerErrorException {
        C4448t.f(orderUniqueId, "orderUniqueId");
        C4448t.f(request, "request");
        PhotoOrderAuthorizeResponse photoOrderAuthorizeResponseBody = this.ctokenOnlinePhotoService.requestOrderAuthorize(orderUniqueId, request).execute().body();
        if (photoOrderAuthorizeResponseBody != null) {
            return photoOrderAuthorizeResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    @PUT("rest/v1/photo/orders/{orderUniqueId}")
    public final PhotoOrderRegistResponse requestOrderUpdate(String orderUniqueId, PhotoOrderRegistForm form) throws ServerErrorException {
        C4448t.f(orderUniqueId, "orderUniqueId");
        C4448t.f(form, "form");
        PhotoOrderRegistResponse photoOrderRegistResponseBody = this.ctokenOnlinePhotoService.requestOrderUpdate(orderUniqueId, form).execute().body();
        if (photoOrderRegistResponseBody != null) {
            return photoOrderRegistResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoOrderCheckoutResponse s(String orderUniqueId, PhotoOrderCheckoutRequest request) {
        C4448t.f(orderUniqueId, "orderUniqueId");
        C4448t.f(request, "request");
        PhotoOrderCheckoutResponse photoOrderCheckoutResponseBody = this.ctokenOnlinePhotoService.requestOrderCheckout(orderUniqueId, request).execute().body();
        if (photoOrderCheckoutResponseBody != null) {
            return photoOrderCheckoutResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoOrderCheckoutAuthorizeResponse t(String orderUniqueId) throws ServerErrorException {
        C4448t.f(orderUniqueId, "orderUniqueId");
        PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponseBody = this.ctokenOnlinePhotoService.requestOrderCheckoutAuthorized(orderUniqueId).execute().body();
        if (photoOrderCheckoutAuthorizeResponseBody != null) {
            return photoOrderCheckoutAuthorizeResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoOrderResponse u() {
        PhotoOrderResponse photoOrderResponseBody = this.ctokenOnlinePhotoService.requestOrderHistories().execute().body();
        if (photoOrderResponseBody != null) {
            return photoOrderResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoOrderRegistResponse v(PhotoOrderRegistForm form) throws ServerErrorException {
        C4448t.f(form, "form");
        PhotoOrderRegistResponse photoOrderRegistResponseBody = this.ctokenOnlinePhotoService.requestOrderRegister(form).execute().body();
        if (photoOrderRegistResponseBody != null) {
            return photoOrderRegistResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void w(PhotoDownloadCountForm form) {
        C4448t.f(form, "form");
        this.ctokenOnlinePhotoService.requestPhotoDownloadCount(form).execute();
    }

    public final PhotoGetKeyResponse x() {
        PhotoGetKeyResponse photoGetKeyResponseBody = this.ctokenOnlinePhotoService.requestPhotoKeys().execute().body();
        if (photoGetKeyResponseBody != null) {
            return photoGetKeyResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoMasterResponse y() {
        PhotoMasterResponse photoMasterResponseBody = this.onlinePhotoService.requestPhotoMaster().execute().body();
        if (photoMasterResponseBody != null) {
            return photoMasterResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void z(PhotoRideForm form) {
        C4448t.f(form, "form");
        this.ctokenOnlinePhotoService.requestPhotoRideCancel(form).execute().body();
    }
}
