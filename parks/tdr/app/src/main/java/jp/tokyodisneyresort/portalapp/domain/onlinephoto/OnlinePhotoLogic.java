package jp.tokyodisneyresort.portalapp.domain.onlinephoto;

import D7.PhotoAddPhotokeyRequest;
import D7.PhotoDetermineQrCodeRequest;
import D7.PhotoDownloadCountForm;
import D7.PhotoOrderAuthorizeRequest;
import D7.PhotoOrderCheckoutRequest;
import D7.PhotoOrderRegistForm;
import D7.PhotoRideCancelAutoLinkRequest;
import D7.PhotoRideConfirmRequest;
import D7.PhotoRideForm;
import G7.PhotoDetermineQrCodeResponse;
import G7.PhotoRideConfirmResponseV2;
import G7.PhotoRideDecideResponseV2;
import Ia.b;
import O7.EnumC0699b;
import io.realm.M;
import io.realm.W;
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
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p042o7.a;
import p065v7.f;
import retrofit2.http.PUT;
import za.G;

/* JADX INFO: compiled from: OnlinePhotoLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u0015¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u001d\u00104\u001a\u0002032\u0006\u00101\u001a\u0002002\u0006\u0010\u001a\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u0002072\u0006\u0010\u0011\u001a\u000206¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020&2\u0006\u0010\u0011\u001a\u000206¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020<¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020&2\u0006\u0010B\u001a\u00020\n¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020&2\u0006\u0010B\u001a\u00020-¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020&2\u0006\u0010B\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020&2\u0006\u0010J\u001a\u00020\u0015¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020&2\u0006\u0010B\u001a\u00020?¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020&2\u0006\u0010B\u001a\u00020\r¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020&2\u0006\u0010J\u001a\u00020\u0015¢\u0006\u0004\bQ\u0010LJ\u000f\u0010R\u001a\u0004\u0018\u00010-¢\u0006\u0004\bR\u0010/J\u000f\u0010S\u001a\u0004\u0018\u00010G¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u0004\u0018\u00010?¢\u0006\u0004\bU\u0010AJ\u000f\u0010V\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bV\u0010\u000fJ\u0015\u0010Y\u001a\u00020X2\u0006\u0010\u001a\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ\u0015\u0010\\\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020[¢\u0006\u0004\b\\\u0010]R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e¨\u0006f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;", "onlinePhotoService", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "ctokenOnlinePhotoService", "Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;", "etagOnlinePhotoService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "y", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "u", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "LD7/A;", "form", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "v", "(LD7/A;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "", "orderUniqueId", "requestOrderUpdate", "(Ljava/lang/String;LD7/A;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "LD7/y;", "request", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "r", "(Ljava/lang/String;LD7/y;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "t", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "LD7/z;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "s", "(Ljava/lang/String;LD7/z;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "LD7/x;", "Lza/G;", "w", "(LD7/x;)V", "postalCode", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "q", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse;", "x", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse;", "LO7/b;", "scene", "LD7/D;", "LG7/w;", "B", "(LO7/b;LD7/D;)LG7/w;", "LD7/E;", "LG7/x;", "C", "(LD7/E;)LG7/x;", "z", "(LD7/E;)V", "LD7/C;", "A", "(LD7/C;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "D", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "response", "I", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;)V", "G", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2;", "K", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2;)V", "ridePhotoNumber", "O", "(Ljava/lang/String;)V", "M", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;)V", "E", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;)V", "h", "l", "m", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2;", "n", "k", "LD7/w;", "LG7/t;", "p", "(LD7/w;)LG7/t;", "LD7/v;", "o", "(LD7/v;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;", "j", "()Ljp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlinePhotoLogic {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final OnlinePhotoService onlinePhotoService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CtokenOnlinePhotoService ctokenOnlinePhotoService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final EtagOnlinePhotoService etagOnlinePhotoService;

    @a
    public OnlinePhotoLogic(OnlinePhotoService onlinePhotoService, CtokenOnlinePhotoService ctokenOnlinePhotoService, EtagOnlinePhotoService etagOnlinePhotoService) {
        t.f(onlinePhotoService, "onlinePhotoService");
        t.f(ctokenOnlinePhotoService, "ctokenOnlinePhotoService");
        t.f(etagOnlinePhotoService, "etagOnlinePhotoService");
        this.onlinePhotoService = onlinePhotoService;
        this.ctokenOnlinePhotoService = ctokenOnlinePhotoService;
        this.etagOnlinePhotoService = etagOnlinePhotoService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(M m, PhotoOrderResponse photoOrderResponse, M m2) {
        W<RealmString> wAn;
        PhotoOrderResponse photoOrderResponse2 = (PhotoOrderResponse) m.x1(PhotoOrderResponse.class).x();
        if (photoOrderResponse2 != null) {
            for (PhotoOrderHistory photoOrderHistory : photoOrderResponse2.Zm()) {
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
            photoOrderResponse2.Zm().n();
            photoOrderResponse2.Tm();
        }
        m.r1(photoOrderResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(M m, PhotoGetKeyResponse photoGetKeyResponse, M m2) {
        PhotoGetKeyResponse photoGetKeyResponse2 = (PhotoGetKeyResponse) m.x1(PhotoGetKeyResponse.class).x();
        if (photoGetKeyResponse2 != null) {
            photoGetKeyResponse2.Tm();
        }
        m.r1(photoGetKeyResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(M m, PhotoMasterResponse photoMasterResponse, M m2) {
        PhotoMasterResponse photoMasterResponse2 = (PhotoMasterResponse) m.x1(PhotoMasterResponse.class).x();
        if (photoMasterResponse2 != null) {
            W<PhotoProduct> wCn = photoMasterResponse2.cn();
            Iterator<PhotoProduct> it = wCn.iterator();
            while (it.hasNext()) {
                it.next().cn().n();
            }
            wCn.n();
            photoMasterResponse2.Zm().n();
            photoMasterResponse2.an().n();
        }
        m.r1(photoMasterResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(M m, PhotoGetPhotosResponseV2 photoGetPhotosResponseV2, M m2) {
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV3 = (PhotoGetPhotosResponseV2) m.x1(PhotoGetPhotosResponseV2.class).x();
        if (photoGetPhotosResponseV3 != null) {
            photoGetPhotosResponseV3.an().n();
            photoGetPhotosResponseV3.Zm().n();
            photoGetPhotosResponseV3.Tm();
        }
        m.r1(photoGetPhotosResponseV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(M m, PhotoNewImageResponse photoNewImageResponse, M m2) {
        PhotoNewImageResponse photoNewImageResponse2 = (PhotoNewImageResponse) m.x1(PhotoNewImageResponse.class).x();
        if (photoNewImageResponse2 == null) {
            photoNewImageResponse2 = (PhotoNewImageResponse) m.g1(PhotoNewImageResponse.class);
        }
        photoNewImageResponse2.an(photoNewImageResponse.Zm());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(M m, String str, M m2) {
        W<PhotoImageV2> wAn;
        PhotoImageV2 next;
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) m.x1(PhotoGetPhotosResponseV2.class).x();
        if (photoGetPhotosResponseV2 == null || (wAn = photoGetPhotosResponseV2.an()) == null) {
            return;
        }
        Iterator<PhotoImageV2> it = wAn.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!t.a(next.on(), str));
        PhotoImageV2 photoImageV2 = next;
        if (photoImageV2 != null) {
            photoImageV2.rn(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(M m, String str, M m2) {
        W<PhotoImageV2> wAn;
        PhotoImageV2 next;
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) m.x1(PhotoGetPhotosResponseV2.class).x();
        if (photoGetPhotosResponseV2 == null || (wAn = photoGetPhotosResponseV2.an()) == null) {
            return;
        }
        Iterator<PhotoImageV2> it = wAn.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!t.a(next.on(), str));
        PhotoImageV2 photoImageV2 = next;
        if (photoImageV2 != null) {
            wAn.remove(photoImageV2);
            photoImageV2.Tm();
        }
    }

    public final void A(PhotoRideCancelAutoLinkRequest request) {
        t.f(request, "request");
        this.ctokenOnlinePhotoService.requestPhotoRideCancelAutoLink(request).execute();
    }

    public final PhotoRideConfirmResponseV2 B(EnumC0699b scene, PhotoRideConfirmRequest request) throws ServerErrorException {
        t.f(scene, "scene");
        t.f(request, "request");
        PhotoRideConfirmResponseV2 photoRideConfirmResponseV2 = (PhotoRideConfirmResponseV2) this.ctokenOnlinePhotoService.requestPhotoRideConfirm(scene, request).execute().body();
        if (photoRideConfirmResponseV2 != null) {
            return photoRideConfirmResponseV2;
        }
        throw new ServerErrorException();
    }

    public final PhotoRideDecideResponseV2 C(PhotoRideForm form) throws ServerErrorException {
        t.f(form, "form");
        PhotoRideDecideResponseV2 xVar = (PhotoRideDecideResponseV2) this.ctokenOnlinePhotoService.requestPhotoRideDecide(form).execute().body();
        if (xVar != null) {
            return xVar;
        }
        throw new ServerErrorException();
    }

    public final PhotoNewImageResponse D() throws ServerErrorException {
        PhotoNewImageResponse photoNewImageResponse = (PhotoNewImageResponse) this.ctokenOnlinePhotoService.requestPhotosNew().execute().body();
        if (photoNewImageResponse != null) {
            return photoNewImageResponse;
        }
        throw new ServerErrorException();
    }

    public final void E(final PhotoOrderResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: f8.f
                @Override // io.realm.M.a
                public final void a(M m) {
                    OnlinePhotoLogic.F(mC, response, m);
                }
            });
            G g = G.a;
            b.a(mC, (Throwable) null);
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
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: f8.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    OnlinePhotoLogic.H(mC, response, m);
                }
            });
            G g = G.a;
            b.a(mC, (Throwable) null);
            f.a.a1(jp.tokyodisneyresort.portalapp.utils.a.b(jp.tokyodisneyresort.portalapp.utils.a.a(response.an())));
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
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: f8.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    OnlinePhotoLogic.J(mC, response, m);
                }
            });
            G g = G.a;
            b.a(mC, (Throwable) null);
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
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: f8.g
                @Override // io.realm.M.a
                public final void a(M m) {
                    OnlinePhotoLogic.L(mC, response, m);
                }
            });
            G g = G.a;
            b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void M(final PhotoNewImageResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: f8.c
                @Override // io.realm.M.a
                public final void a(M m) {
                    OnlinePhotoLogic.N(mC, response, m);
                }
            });
            G g = G.a;
            b.a(mC, (Throwable) null);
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
        t.f(ridePhotoNumber, "ridePhotoNumber");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: f8.b
                @Override // io.realm.M.a
                public final void a(M m) {
                    OnlinePhotoLogic.P(mC, ridePhotoNumber, m);
                }
            });
            G g = G.a;
            b.a(mC, (Throwable) null);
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
        t.f(ridePhotoNumber, "ridePhotoNumber");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: f8.e
                @Override // io.realm.M.a
                public final void a(M m) {
                    OnlinePhotoLogic.i(mC, ridePhotoNumber, m);
                }
            });
            G g = G.a;
            b.a(mC, (Throwable) null);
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
        M mC = z0.a.c();
        try {
            PhotoOrderResponse photoOrderResponse = (PhotoOrderResponse) mC.x1(PhotoOrderResponse.class).x();
            PhotoOrderResponse photoOrderResponse2 = photoOrderResponse != null ? (PhotoOrderResponse) mC.U0(photoOrderResponse) : null;
            b.a(mC, (Throwable) null);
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

    public final PhotoGetKeyResponse l() {
        M mC = z0.a.c();
        try {
            PhotoGetKeyResponse photoGetKeyResponse = (PhotoGetKeyResponse) mC.x1(PhotoGetKeyResponse.class).x();
            PhotoGetKeyResponse photoGetKeyResponse2 = photoGetKeyResponse != null ? (PhotoGetKeyResponse) mC.U0(photoGetKeyResponse) : null;
            b.a(mC, (Throwable) null);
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
        M mC = z0.a.c();
        try {
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) mC.x1(PhotoGetPhotosResponseV2.class).x();
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV3 = photoGetPhotosResponseV2 != null ? (PhotoGetPhotosResponseV2) mC.U0(photoGetPhotosResponseV2) : null;
            b.a(mC, (Throwable) null);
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

    public final PhotoNewImageResponse n() {
        M mC = z0.a.c();
        try {
            PhotoNewImageResponse photoNewImageResponse = (PhotoNewImageResponse) mC.x1(PhotoNewImageResponse.class).x();
            PhotoNewImageResponse photoNewImageResponse2 = photoNewImageResponse != null ? (PhotoNewImageResponse) mC.U0(photoNewImageResponse) : null;
            b.a(mC, (Throwable) null);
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
        t.f(request, "request");
        this.ctokenOnlinePhotoService.requestAddPhotoKey(request).execute();
    }

    public final PhotoDetermineQrCodeResponse p(PhotoDetermineQrCodeRequest request) throws ServerErrorException {
        t.f(request, "request");
        PhotoDetermineQrCodeResponse photoDetermineQrCodeResponse = (PhotoDetermineQrCodeResponse) this.ctokenOnlinePhotoService.requestPhotoDetermineQR(request).execute().body();
        if (photoDetermineQrCodeResponse != null) {
            return photoDetermineQrCodeResponse;
        }
        throw new ServerErrorException();
    }

    public final PhotoAddressResponse q(String postalCode) throws ServerErrorException {
        t.f(postalCode, "postalCode");
        PhotoAddressResponse photoAddressResponse = (PhotoAddressResponse) this.onlinePhotoService.requestAddresses(postalCode).execute().body();
        if (photoAddressResponse != null) {
            return photoAddressResponse;
        }
        throw new ServerErrorException();
    }

    public final PhotoOrderAuthorizeResponse r(String orderUniqueId, PhotoOrderAuthorizeRequest request) throws ServerErrorException {
        t.f(orderUniqueId, "orderUniqueId");
        t.f(request, "request");
        PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse = (PhotoOrderAuthorizeResponse) this.ctokenOnlinePhotoService.requestOrderAuthorize(orderUniqueId, request).execute().body();
        if (photoOrderAuthorizeResponse != null) {
            return photoOrderAuthorizeResponse;
        }
        throw new ServerErrorException();
    }

    @PUT("rest/v1/photo/orders/{orderUniqueId}")
    public final PhotoOrderRegistResponse requestOrderUpdate(String orderUniqueId, PhotoOrderRegistForm form) throws ServerErrorException {
        t.f(orderUniqueId, "orderUniqueId");
        t.f(form, "form");
        PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) this.ctokenOnlinePhotoService.requestOrderUpdate(orderUniqueId, form).execute().body();
        if (photoOrderRegistResponse != null) {
            return photoOrderRegistResponse;
        }
        throw new ServerErrorException();
    }

    public final PhotoOrderCheckoutResponse s(String orderUniqueId, PhotoOrderCheckoutRequest request) throws ServerErrorException {
        t.f(orderUniqueId, "orderUniqueId");
        t.f(request, "request");
        PhotoOrderCheckoutResponse photoOrderCheckoutResponse = (PhotoOrderCheckoutResponse) this.ctokenOnlinePhotoService.requestOrderCheckout(orderUniqueId, request).execute().body();
        if (photoOrderCheckoutResponse != null) {
            return photoOrderCheckoutResponse;
        }
        throw new ServerErrorException();
    }

    public final PhotoOrderCheckoutAuthorizeResponse t(String orderUniqueId) throws ServerErrorException {
        t.f(orderUniqueId, "orderUniqueId");
        PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse = (PhotoOrderCheckoutAuthorizeResponse) this.ctokenOnlinePhotoService.requestOrderCheckoutAuthorized(orderUniqueId).execute().body();
        if (photoOrderCheckoutAuthorizeResponse != null) {
            return photoOrderCheckoutAuthorizeResponse;
        }
        throw new ServerErrorException();
    }

    public final PhotoOrderResponse u() throws ServerErrorException {
        PhotoOrderResponse photoOrderResponse = (PhotoOrderResponse) this.ctokenOnlinePhotoService.requestOrderHistories().execute().body();
        if (photoOrderResponse != null) {
            return photoOrderResponse;
        }
        throw new ServerErrorException();
    }

    public final PhotoOrderRegistResponse v(PhotoOrderRegistForm form) throws ServerErrorException {
        t.f(form, "form");
        PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) this.ctokenOnlinePhotoService.requestOrderRegister(form).execute().body();
        if (photoOrderRegistResponse != null) {
            return photoOrderRegistResponse;
        }
        throw new ServerErrorException();
    }

    public final void w(PhotoDownloadCountForm form) {
        t.f(form, "form");
        this.ctokenOnlinePhotoService.requestPhotoDownloadCount(form).execute();
    }

    public final PhotoGetKeyResponse x() throws ServerErrorException {
        PhotoGetKeyResponse photoGetKeyResponse = (PhotoGetKeyResponse) this.ctokenOnlinePhotoService.requestPhotoKeys().execute().body();
        if (photoGetKeyResponse != null) {
            return photoGetKeyResponse;
        }
        throw new ServerErrorException();
    }

    public final PhotoMasterResponse y() throws ServerErrorException {
        PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) this.onlinePhotoService.requestPhotoMaster().execute().body();
        if (photoMasterResponse != null) {
            return photoMasterResponse;
        }
        throw new ServerErrorException();
    }

    public final void z(PhotoRideForm form) {
        t.f(form, "form");
        this.ctokenOnlinePhotoService.requestPhotoRideCancel(form).execute().body();
    }
}
