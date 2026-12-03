package p070x8;

import Ca.e;
import D7.v;
import D7.y;
import D7.z;
import G7.x;
import Ka.p;
import M7.b;
import N7.a;
import O7.L0;
import O7.c;
import O7.d;
import O7.r;
import P9.PhotoDownloadProcess;
import S9.PhotoItem;
import S9.PhotoOrderPaymentInformation;
import S9.Q0;
import S9.R0;
import Xa.C0540i;
import Xa.C0574z0;
import Xa.InterfaceC0568w0;
import Xa.InterfaceC0571y;
import android.net.Uri;
import androidx.lifecycle.t;
import f8.i;
import f8.j;
import f8.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetPhotosResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.s;
import p079za.w;
import retrofit2.Response;
import t8.f;

/* JADX INFO: renamed from: x8.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u009c\u00012\u00020\u0001:\u0002\u009d\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u0016J\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0016J\u0015\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0012¢\u0006\u0004\b)\u0010\u0016J\u0015\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0010¢\u0006\u0004\b+\u0010\u0014J#\u0010.\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00102\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u0010¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00122\u0006\u00101\u001a\u000200¢\u0006\u0004\b5\u00106J'\u00108\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u0010¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020:2\u0006\u00101\u001a\u000200¢\u0006\u0004\b<\u0010=J#\u0010@\u001a\u00020\u00122\u0006\u0010?\u001a\u00020>2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0012¢\u0006\u0004\bB\u0010\u0016J\r\u0010C\u001a\u00020\u0012¢\u0006\u0004\bC\u0010\u0016J\r\u0010D\u001a\u00020\u0012¢\u0006\u0004\bD\u0010\u0016J\r\u0010E\u001a\u00020\u0012¢\u0006\u0004\bE\u0010\u0016J\r\u0010F\u001a\u00020\u0012¢\u0006\u0004\bF\u0010\u0016J\u0015\u0010H\u001a\u00020\u00122\u0006\u0010G\u001a\u00020\u0010¢\u0006\u0004\bH\u0010\u0014J\u0015\u0010K\u001a\u00020\u00122\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u0012¢\u0006\u0004\bM\u0010\u0016J\r\u0010N\u001a\u00020\u0012¢\u0006\u0004\bN\u0010\u0016J\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u0010\u0016J\u0015\u0010R\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00122\b\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\bV\u0010WJ\u0015\u0010Z\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020\u0012¢\u0006\u0004\b\\\u0010\u0016J\r\u0010]\u001a\u00020\u0012¢\u0006\u0004\b]\u0010\u0016J=\u0010b\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u0001002\u0006\u0010_\u001a\u00020I2\u0006\u0010`\u001a\u00020P2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bb\u0010cJ\r\u0010d\u001a\u00020\u0012¢\u0006\u0004\bd\u0010\u0016J\u0015\u0010f\u001a\u00020\u00122\u0006\u0010e\u001a\u000200¢\u0006\u0004\bf\u00106J\u0015\u0010i\u001a\u00020\u00122\u0006\u0010h\u001a\u00020g¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020\u0012¢\u0006\u0004\bk\u0010\u0016J\u0015\u0010n\u001a\u00020\u00122\u0006\u0010m\u001a\u00020l¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020\u0012¢\u0006\u0004\bp\u0010\u0016JM\u0010y\u001a\u00020\u00122\u0006\u0010^\u001a\u0002002\u0006\u0010r\u001a\u00020q2\u0006\u0010s\u001a\u00020g2\u0006\u0010t\u001a\u00020g2\u0006\u0010u\u001a\u00020l2\u0006\u0010v\u001a\u0002002\u0006\u0010w\u001a\u0002002\u0006\u0010x\u001a\u000200¢\u0006\u0004\by\u0010zJ\r\u0010{\u001a\u00020\u0012¢\u0006\u0004\b{\u0010\u0016J\u0015\u0010|\u001a\u00020\u00122\u0006\u0010^\u001a\u000200¢\u0006\u0004\b|\u00106J\r\u0010}\u001a\u00020\u0012¢\u0006\u0004\b}\u0010\u0016J\r\u0010~\u001a\u00020\u0012¢\u0006\u0004\b~\u0010\u0016J\u0019\u0010\u0081\u0001\u001a\u00020\u00122\u0007\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001JB\u0010\u0083\u0001\u001a\u00020\u00122\u0006\u0010^\u001a\u0002002\u0006\u0010r\u001a\u00020q2\u0006\u0010s\u001a\u00020g2\u0006\u0010t\u001a\u00020g2\u0006\u0010u\u001a\u00020l2\b\u0010Y\u001a\u0004\u0018\u00010X¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J:\u0010\u0087\u0001\u001a\u00020\u00122\u0006\u0010^\u001a\u0002002\u0006\u0010r\u001a\u00020q2\u0006\u0010s\u001a\u00020g2\u0007\u0010\u0085\u0001\u001a\u0002002\u0007\u0010\u0086\u0001\u001a\u000200¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u000f\u0010\u0089\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0089\u0001\u0010\u0016J\u000f\u0010\u008a\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u008a\u0001\u0010\u0016JJ\u0010\u008f\u0001\u001a\u00020\u00122\u0006\u0010J\u001a\u00020I2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00012\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010T2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010X2\u000e\u0010a\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0018\u0010\u0092\u0001\u001a\u00020\u00122\u0007\u0010\u0091\u0001\u001a\u00020\u0010¢\u0006\u0005\b\u0092\u0001\u0010\u0014J!\u0010\u0093\u0001\u001a\u00020\u00122\u0006\u0010^\u001a\u0002002\u0007\u0010\u0085\u0001\u001a\u000200¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0018\u0010\u0095\u0001\u001a\u00020\u00122\u0007\u0010\u0085\u0001\u001a\u000200¢\u0006\u0005\b\u0095\u0001\u00106J\"\u0010\u0096\u0001\u001a\u00020\u00122\u0007\u0010\u0086\u0001\u001a\u0002002\u0007\u0010\u0085\u0001\u001a\u000200¢\u0006\u0006\b\u0096\u0001\u0010\u0094\u0001J\u001e\u0010\u0098\u0001\u001a\u00020\u00122\r\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0005\b\u0098\u0001\u0010\u001bJ\u000f\u0010\u0099\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0099\u0001\u0010\u0016J\u0018\u0010\u009b\u0001\u001a\u00020\u00122\u0007\u0010\u009a\u0001\u001a\u000200¢\u0006\u0005\b\u009b\u0001\u00106J\u0018\u0010\u009c\u0001\u001a\u00020\u00122\u0007\u0010\u009a\u0001\u001a\u000200¢\u0006\u0005\b\u009c\u0001\u00106R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R1\u0010¯\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0010\u0018\u00010©\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bN\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001¨\u0006°\u0001"}, d2 = {"Lx8/h3;", "", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "LN7/a;", "creditLogic", "Lt8/f;", "userInformationLogic", "Lf8/l;", "photoDownloadLogic", "Lf8/j;", "photoBillingLogic", "LM7/b;", "clientGeneralLogLogic", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;LN7/a;Lt8/f;Lf8/l;Lf8/j;LM7/b;)V", "", "withRideShot", "Lw8/b;", "Z", "(Z)Lw8/b;", "M", "()Lw8/b;", "", "LS9/M;", "photoItems", "D", "(Ljava/util/List;)Lw8/b;", "A", "k0", "LS9/R0;", "type", "m", "(LS9/R0;)Lw8/b;", "LS9/Q0;", "thumbnailType", "r", "(LS9/Q0;)Lw8/b;", "photoItem", "J", "(LS9/M;)Lw8/b;", "o", "isRequired", "p", "isChecked", "photos", "l", "(ZLjava/util/List;)Lw8/b;", "", "ridePhotoNumber", "isOK", "E", "(Ljava/lang/String;Z)Lw8/b;", "d0", "(Ljava/lang/String;)Lw8/b;", "isRestorePhoto", "F", "(Ljava/lang/String;ZZ)Lw8/b;", "LO7/b;", "scene", "C", "(LO7/b;Ljava/lang/String;)Lw8/b;", "Landroid/net/Uri;", "uri", "H", "(Landroid/net/Uri;Ljava/util/List;)Lw8/b;", "j", "V", "y", "S", "T", "entered", "I", "LO7/U;", "photoCategory", "n", "(LO7/U;)Lw8/b;", "z", "g", "m0", "", "quantity", "k", "(I)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "paymentMethod", "g0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "convenienceStore", "e0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)Lw8/b;", "B", "u", "orderUniqueId", "orderCategory", "cdProductSetCount", "selectedPhotos", "W", "(Ljava/lang/String;LO7/U;ILjava/util/List;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)Lw8/b;", "c0", "postalCode", "N", "Lf8/i;", "addressInfo", "i", "(Lf8/i;)Lw8/b;", "w", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "deliveryTimeBand", "f0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;)Lw8/b;", "n0", "LG7/O;", "userInfo", "billingAddressInfo", "shippingAddressInfo", "selectedDeliveryTimeBand", "httpAccept", "httpUserAgent", "emailAddress", "O", "(Ljava/lang/String;LG7/O;Lf8/i;Lf8/i;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "s", "R", "U", "L", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;", "photoOrderHistory", "h0", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;)Lw8/b;", "P", "(Ljava/lang/String;LG7/O;Lf8/i;Lf8/i;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)Lw8/b;", "purchaseToken", "productId", "Q", "(Ljava/lang/String;LG7/O;Lf8/i;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "x", "t", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "checkoutResponse", "selectedPaymentMethod", "selectedConvenienceStore", "l0", "(LO7/U;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;Ljava/util/List;)Lw8/b;", "isReorder", "q", "b0", "(Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "X", "Y", "downloadPhotoList", "j0", "v", "qrCodeText", "G", "h", "a", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "b", "LN7/a;", "c", "Lt8/f;", "d", "Lf8/l;", "e", "Lf8/j;", "f", "LM7/b;", "Landroidx/lifecycle/t;", "Landroidx/lifecycle/t;", "K", "()Landroidx/lifecycle/t;", "i0", "(Landroidx/lifecycle/t;)V", "canceledLiveData", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1741h3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final OnlinePhotoLogic photoLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a creditLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f userInformationLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final l photoDownloadLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final j photoBillingLogic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final b clientGeneralLogLogic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private t<Boolean> canceledLiveData;

    /* JADX INFO: renamed from: x8.h3$A */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$decideRideShotAuto$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class A extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ boolean l;
        final /* synthetic */ C1741h3 m;
        final /* synthetic */ boolean n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        A(String str, boolean z, C1741h3 c1741h3, boolean z2, e<? super A> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = z;
            this.m = c1741h3;
            this.n = z2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new A(this.k, this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((A) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (this.k == null) {
                throw new IllegalArgumentException();
            }
            if (this.l) {
                return this.n ? new A8.S.RestoreRideShotDecided(this.k) : new A8.S.RideShotDecided(new PhotoItem(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, this.k, null, null, null, 983039, null), true, this.m.photoLogic.C(new D7.E(this.k)));
            }
            this.m.photoLogic.A(new D7.C(this.k));
            this.m.photoLogic.O(this.k);
            return new A8.S.RideShotDecided(new PhotoItem(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, this.k, null, null, null, 983039, null), false, new x((PhotoImageV2) null, (PhotoFacility) null, 3, (C1338k) null));
        }
    }

    /* JADX INFO: renamed from: x8.h3$B */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$determineQrCode$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class B extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        B(String str, e<? super B> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new B(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((B) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.QrCodeDetermined(w.a(C1741h3.this.photoLogic.p(new D7.w(this.l)), this.l));
        }
    }

    /* JADX INFO: renamed from: x8.h3$C */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$downloadPhotos$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<PhotoItem> l;
        final /* synthetic */ Uri m;

        /* JADX INFO: renamed from: x8.h3$C$a */
        /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
        @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$downloadPhotos$1$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class a extends p032kotlin.coroutines.jvm.internal.l implements p<Xa.J, e<? super p079za.G>, Object> {
            int j;
            final /* synthetic */ List<PhotoItem> k;
            final /* synthetic */ t<Exception> l;
            final /* synthetic */ C1741h3 m;
            final /* synthetic */ Uri n;
            final /* synthetic */ List<String> o;
            final /* synthetic */ t<Integer> p;
            final /* synthetic */ InterfaceC0571y q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(List<PhotoItem> list, t<Exception> tVar, C1741h3 c1741h3, Uri uri, List<String> list2, t<Integer> tVar2, InterfaceC0571y interfaceC0571y, e<? super a> eVar) {
                super(2, eVar);
                this.k = list;
                this.l = tVar;
                this.m = c1741h3;
                this.n = uri;
                this.o = list2;
                this.p = tVar2;
                this.q = interfaceC0571y;
            }

            private static final void f(final C1741h3 c1741h3, InterfaceC0571y interfaceC0571y, final List<String> list) {
                jp.tokyodisneyresort.portalapp.utils.O.c("PhotoScreenActionCreator", new Ka.a() { // from class: x8.i3
                    @Override // Ka.a
                    public final Object invoke() {
                        return C1741h3.C.a.h(list, c1741h3);
                    }
                });
                c1741h3.i0(null);
                InterfaceC0568w0.a.a(interfaceC0571y, null, 1, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final p079za.G h(List list, C1741h3 c1741h3) {
                if (!list.isEmpty()) {
                    c1741h3.photoLogic.w(new D7.x(list));
                }
                return p079za.G.a;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final e<p079za.G> create(Object obj, e<?> eVar) {
                return new a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, eVar);
            }

            @Override // Ka.p
            public final Object invoke(Xa.J j, e<? super p079za.G> eVar) {
                return ((a) create(j, eVar)).invokeSuspend(p079za.G.a);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                if (this.k.isEmpty()) {
                    this.l.m(new IllegalArgumentException("photos is empty"));
                }
                List<PhotoItem> list = this.k;
                C1741h3 c1741h3 = this.m;
                Uri uri = this.n;
                List<String> list2 = this.o;
                t<Integer> tVar = this.p;
                t<Exception> tVar2 = this.l;
                InterfaceC0571y interfaceC0571y = this.q;
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        C1321q.u();
                    }
                    PhotoItem photoItem = (PhotoItem) obj2;
                    t<Boolean> tVarK = c1741h3.K();
                    if (tVarK != null ? C1346t.a(tVarK.e(), p032kotlin.coroutines.jvm.internal.b.a(true)) : false) {
                        f(c1741h3, interfaceC0571y, list2);
                        return p079za.G.a;
                    }
                    try {
                        String downloadImageUrl = photoItem.getDownloadImageUrl();
                        if (downloadImageUrl == null) {
                            throw new IllegalArgumentException("downloadImageUrl is null");
                        }
                        String photoId = photoItem.getPhotoId();
                        if (photoId == null) {
                            throw new IllegalArgumentException("photoId is null");
                        }
                        c1741h3.photoDownloadLogic.a(uri, downloadImageUrl);
                        list2.add(photoId);
                        tVar.m(p032kotlin.coroutines.jvm.internal.b.b(i2));
                        i = i2;
                    } catch (Exception e) {
                        tVar2.m(e);
                        f(c1741h3, interfaceC0571y, list2);
                        return p079za.G.a;
                    }
                }
                f(this.m, this.q, this.o);
                return p079za.G.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C(List<PhotoItem> list, Uri uri, e<? super C> eVar) {
            super(1, eVar);
            this.l = list;
            this.m = uri;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new C(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            t tVar = new t();
            tVar.m(p032kotlin.coroutines.jvm.internal.b.b(0));
            if (C1741h3.this.K() == null) {
                C1741h3.this.i0(new t<>());
            }
            t tVar2 = new t();
            ArrayList arrayList = new ArrayList();
            InterfaceC0571y interfaceC0571yB = C0574z0.b(null, 1, null);
            C0540i.d(Xa.K.a(interfaceC0571yB), null, null, new a(this.l, tVar2, C1741h3.this, this.m, arrayList, tVar, interfaceC0571yB, null), 3, null);
            t<Boolean> tVarK = C1741h3.this.K();
            if (tVarK == null) {
                tVarK = new t<>();
            }
            return new A8.S.PhotoDownloaded(new PhotoDownloadProcess(tVar, tVarK, tVar2));
        }
    }

    /* JADX INFO: renamed from: x8.h3$D */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$enteredCreditCardEmail$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class D extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        D(boolean z, e<? super D> eVar) {
            super(1, eVar);
            this.k = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new D(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((D) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.CreditCardEmailEntered(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$E */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$focusPhoto$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class E extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ PhotoItem k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        E(PhotoItem photoItem, e<? super E> eVar) {
            super(1, eVar);
            this.k = photoItem;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new E(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((E) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PhotoFocused(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$F */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$getOrderHistories$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class F extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        F(e<? super F> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new F(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((F) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            PhotoOrderResponse photoOrderResponseK = C1741h3.this.photoLogic.k();
            if (photoOrderResponseK == null) {
                photoOrderResponseK = new PhotoOrderResponse((io.realm.W) null, 1, (C1338k) null);
            }
            return new A8.S.OrderHistoryRequested(photoOrderResponseK);
        }
    }

    /* JADX INFO: renamed from: x8.h3$G */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$getPhotos$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class G extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        G(e<? super G> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new G(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((G) create(eVar)).invokeSuspend(p079za.G.a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x006d  */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listK;
            PhotoItem photoItemA;
            Object next;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV2M = C1741h3.this.photoLogic.m();
            io.realm.W<PhotoImageV2> wAn = photoGetPhotosResponseV2M != null ? photoGetPhotosResponseV2M.an() : null;
            io.realm.W wZm = photoGetPhotosResponseV2M != null ? photoGetPhotosResponseV2M.Zm() : null;
            if (wAn != null) {
                listK = new ArrayList();
                for (PhotoImageV2 photoImageV2 : wAn) {
                    if (wZm != null) {
                        Iterator it = wZm.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!C1346t.a(((PhotoFacility) next).a4(), photoImageV2.a4()));
                        PhotoFacility photoFacility = (PhotoFacility) next;
                        if (photoFacility != null) {
                            PhotoItem.Companion companion = PhotoItem.INSTANCE;
                            C1346t.c(photoImageV2);
                            photoItemA = companion.a(photoImageV2, photoFacility, null);
                        } else {
                            photoItemA = null;
                        }
                    } else {
                        photoItemA = null;
                    }
                    if (photoItemA != null) {
                        listK.add(photoItemA);
                    }
                }
            } else {
                listK = C1321q.k();
            }
            return new A8.S.PhotoRequested(listK, C1321q.k(), null, null, 12, null);
        }
    }

    /* JADX INFO: renamed from: x8.h3$H */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestAddress$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class H extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        H(String str, e<? super H> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new H(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((H) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.AddressRequested(C1741h3.this.photoLogic.q(this.l));
        }
    }

    /* JADX INFO: renamed from: x8.h3$I */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestAuthorizeForCheckout$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class I extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ G7.O k;
        final /* synthetic */ i l;
        final /* synthetic */ i m;
        final /* synthetic */ PhotoDeliveryTimeBand n;
        final /* synthetic */ String o;
        final /* synthetic */ String p;
        final /* synthetic */ String q;
        final /* synthetic */ C1741h3 r;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        I(G7.O o, i iVar, i iVar2, PhotoDeliveryTimeBand photoDeliveryTimeBand, String str, String str2, String str3, C1741h3 c1741h3, String str4, e<? super I> eVar) {
            super(1, eVar);
            this.k = o;
            this.l = iVar;
            this.m = iVar2;
            this.n = photoDeliveryTimeBand;
            this.o = str;
            this.p = str2;
            this.q = str3;
            this.r = c1741h3;
            this.s = str4;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new I(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((I) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String strL;
            Date date;
            r rVarF;
            O7.W wA;
            String strB;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            L0 l0A = this.k.a();
            String str = "";
            if (l0A == null || (strL = l0A.l()) == null) {
                strL = "";
            }
            L0 l0A2 = this.k.a();
            if (l0A2 == null || (date = l0A2.c()) == null) {
                date = new Date(0L);
            }
            L0 l0A3 = this.k.a();
            if (l0A3 != null && (rVarF = l0A3.f()) != null && (wA = U7.r.a(rVarF)) != null && (strB = wA.b()) != null) {
                str = strB;
            }
            return new A8.S.AuthorizeRequested(this.r.photoLogic.r(this.s, new y(new O7.V(strL, date, str), this.l.v(), this.m.l(), this.n.an(), new O7.S(this.o, this.p, this.q))));
        }
    }

    /* JADX INFO: renamed from: x8.h3$J */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestCheckout$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class J extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ G7.O k;
        final /* synthetic */ i l;
        final /* synthetic */ i m;
        final /* synthetic */ PhotoDeliveryTimeBand n;
        final /* synthetic */ PhotoPaymentConvenienceStore o;
        final /* synthetic */ C1741h3 p;
        final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        J(G7.O o, i iVar, i iVar2, PhotoDeliveryTimeBand photoDeliveryTimeBand, PhotoPaymentConvenienceStore photoPaymentConvenienceStore, C1741h3 c1741h3, String str, e<? super J> eVar) {
            super(1, eVar);
            this.k = o;
            this.l = iVar;
            this.m = iVar2;
            this.n = photoDeliveryTimeBand;
            this.o = photoPaymentConvenienceStore;
            this.p = c1741h3;
            this.q = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new J(this.k, this.l, this.m, this.n, this.o, this.p, this.q, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((J) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String strL;
            Date date;
            r rVarF;
            O7.W wA;
            String strB;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            L0 l0A = this.k.a();
            String str = "";
            if (l0A == null || (strL = l0A.l()) == null) {
                strL = "";
            }
            L0 l0A2 = this.k.a();
            if (l0A2 == null || (date = l0A2.c()) == null) {
                date = new Date(0L);
            }
            L0 l0A3 = this.k.a();
            if (l0A3 != null && (rVarF = l0A3.f()) != null && (wA = U7.r.a(rVarF)) != null && (strB = wA.b()) != null) {
                str = strB;
            }
            O7.V v = new O7.V(strL, date, str);
            O7.Y yW = this.l.w(O7.U.b);
            PhotoShippingAddress photoShippingAddressL = this.m.l();
            String strAn = this.n.an();
            PhotoPaymentConvenienceStore photoPaymentConvenienceStore = this.o;
            return new A8.S.CheckoutRequestedForCD(this.p.photoLogic.s(this.q, new z(v, yW, photoShippingAddressL, strAn, photoPaymentConvenienceStore != null ? photoPaymentConvenienceStore.Zm() : null, (String) null, (String) null, (O7.X) null, 224, (C1338k) null)));
        }
    }

    /* JADX INFO: renamed from: x8.h3$K */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestCheckout$2", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class K extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ G7.O k;
        final /* synthetic */ i l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ C1741h3 o;
        final /* synthetic */ String p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        K(G7.O o, i iVar, String str, String str2, C1741h3 c1741h3, String str3, e<? super K> eVar) {
            super(1, eVar);
            this.k = o;
            this.l = iVar;
            this.m = str;
            this.n = str2;
            this.o = c1741h3;
            this.p = str3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new K(this.k, this.l, this.m, this.n, this.o, this.p, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((K) create(eVar)).invokeSuspend(p079za.G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.UnavailableException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws UnavailableException {
            String strL;
            Date date;
            r rVarF;
            O7.W wA;
            String strB;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            L0 l0A = this.k.a();
            String str = "";
            if (l0A == null || (strL = l0A.l()) == null) {
                strL = "";
            }
            L0 l0A2 = this.k.a();
            if (l0A2 == null || (date = l0A2.c()) == null) {
                date = new Date(0L);
            }
            L0 l0A3 = this.k.a();
            if (l0A3 != null && (rVarF = l0A3.f()) != null && (wA = U7.r.a(rVarF)) != null && (strB = wA.b()) != null) {
                str = strB;
            }
            PhotoOrderCheckoutResponse photoOrderCheckoutResponseS = this.o.photoLogic.s(this.p, new z(new O7.V(strL, date, str), this.l.w(O7.U.c), (PhotoShippingAddress) null, (String) null, (String) null, (String) null, (String) null, new O7.X(this.m, this.n), 124, (C1338k) null));
            if (S8.e.a.d()) {
                throw new UnavailableException();
            }
            this.o.clientGeneralLogLogic.b(b.a.a, "Order Confirmation: photo order flow");
            return new A8.S.CheckoutRequestedForDL(photoOrderCheckoutResponseS, this.m);
        }
    }

    /* JADX INFO: renamed from: x8.h3$L */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestCheckoutAuthorized$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class L extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        L(String str, e<? super L> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new L(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((L) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.CheckoutAuthorizedRequested(C1741h3.this.photoLogic.t(this.l));
        }
    }

    /* JADX INFO: renamed from: x8.h3$M */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestCreditCard$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class M extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        M(e<? super M> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new M(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((M) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.CreditCardRequested(C1741h3.this.creditLogic.f());
        }
    }

    /* JADX INFO: renamed from: x8.h3$N */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestCreditCardEmail$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class N extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        N(e<? super N> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new N(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((N) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.CreditCardEmailRequested(C1741h3.this.creditLogic.e(O7.b.i));
        }
    }

    /* JADX INFO: renamed from: x8.h3$O */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestOrderHistories$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class O extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        O(e<? super O> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new O(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((O) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            PhotoOrderResponse photoOrderResponseU = C1741h3.this.photoLogic.u();
            C1741h3.this.photoLogic.E(photoOrderResponseU);
            return new A8.S.OrderHistoryRequested(photoOrderResponseU);
        }
    }

    /* JADX INFO: renamed from: x8.h3$P */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestPhotoMaster$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class P extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        P(e<? super P> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new P(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((P) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            PhotoMasterResponse photoMasterResponseY = C1741h3.this.photoLogic.y();
            C1741h3.this.photoLogic.I(photoMasterResponseY);
            return new A8.S.PhotoMasterRequested(photoMasterResponseY);
        }
    }

    /* JADX INFO: renamed from: x8.h3$Q */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestPhotoOrderRegister$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class Q extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ O7.U k;
        final /* synthetic */ int l;
        final /* synthetic */ PhotoPaymentMethodEnum m;
        final /* synthetic */ String n;
        final /* synthetic */ C1741h3 o;
        final /* synthetic */ List<PhotoItem> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        Q(O7.U u, int i, PhotoPaymentMethodEnum photoPaymentMethodEnum, String str, C1741h3 c1741h3, List<PhotoItem> list, e<? super Q> eVar) {
            super(1, eVar);
            this.k = u;
            this.l = i;
            this.m = photoPaymentMethodEnum;
            this.n = str;
            this.o = c1741h3;
            this.p = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new Q(this.k, this.l, this.m, this.n, this.o, this.p, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((Q) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            O7.U u = this.k;
            int i = u == O7.U.b ? this.l : 1;
            String strB = u.b();
            io.realm.W w = new io.realm.W();
            List<PhotoItem> list = this.p;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String photoId = ((PhotoItem) it.next()).getPhotoId();
                if (photoId != null) {
                    arrayList.add(photoId);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                w.add(new RealmString((String) it2.next()));
            }
            p079za.G g = p079za.G.a;
            D7.A a = new D7.A(new PhotoOrderItem(strB, i, w), this.m.b());
            return new A8.S.PhotoOrderRegisterRequested(this.n == null ? this.o.photoLogic.v(a) : this.o.photoLogic.requestOrderUpdate(this.n, a));
        }
    }

    /* JADX INFO: renamed from: x8.h3$R */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestPhotoPendingPayment$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class R extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        R(String str, e<? super R> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new R(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((R) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PhotoPendingPaymentGot(C1741h3.this.photoBillingLogic.a(this.l));
        }
    }

    /* JADX INFO: renamed from: x8.h3$S */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestPhotoPurchaseTokenInfo$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class S extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        S(String str, String str2, e<? super S> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new S(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((S) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PhotoPurchaseInfoRequested(C1741h3.this.photoBillingLogic.b(this.l, this.m));
        }
    }

    /* JADX INFO: renamed from: x8.h3$T */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestPhotos$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class T extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        T(boolean z, e<? super T> eVar) {
            super(1, eVar);
            this.l = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.ArrayList, java.util.Collection] */
        public static final p079za.G h(boolean z, p032kotlin.jvm.internal.N n, List list, C1741h3 c1741h3) {
            if (z) {
                ArrayList<PhotoItem> arrayList = new ArrayList();
                for (Object obj : list) {
                    PhotoItem photoItem = (PhotoItem) obj;
                    if (photoItem.A() && !C1346t.a(photoItem.getCancelRidePhotoLink(), Boolean.TRUE)) {
                        arrayList.add(obj);
                    }
                }
                ?? arrayList2 = new ArrayList();
                for (PhotoItem photoItem2 : arrayList) {
                    String ridePhotoNumber = photoItem2.getRidePhotoNumber();
                    if (ridePhotoNumber == null) {
                        throw new IllegalStateException();
                    }
                    G7.w wVarB = c1741h3.photoLogic.B(O7.b.g, new D7.D(ridePhotoNumber));
                    PhotoItem photoItemB = null;
                    if ((wVarB.d() ? c1741h3 : null) != null) {
                        String strA = wVarB.a();
                        if (strA == null) {
                            strA = "";
                        }
                        photoItemB = PhotoItem.b(photoItem2, null, null, null, false, null, null, null, null, strA, null, null, null, null, null, null, null, null, null, wVarB.c(), null, 786175, null);
                    }
                    if (photoItemB != null) {
                        arrayList2.add(photoItemB);
                    }
                }
                n.a = arrayList2;
            }
            return p079za.G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
        public static final p079za.G i(C1741h3 c1741h3) throws ServerErrorException, IOException {
            Response responseExecute = c1741h3.photoLogic.j().requestPhotos().execute();
            if (responseExecute.code() != 200) {
                responseExecute = null;
            }
            if (responseExecute != null) {
                PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) responseExecute.body();
                if (photoGetPhotosResponseV2 == null) {
                    throw new ServerErrorException();
                }
                c1741h3.photoLogic.K(photoGetPhotosResponseV2);
            }
            return p079za.G.a;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new T(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((T) create(eVar)).invokeSuspend(p079za.G.a);
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [T, java.util.List] */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object next;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            final C1741h3 c1741h3 = C1741h3.this;
            Exception excC = jp.tokyodisneyresort.portalapp.utils.O.c("PhotoScreenActionCreator", new Ka.a() { // from class: x8.j3
                @Override // Ka.a
                public final Object invoke() {
                    return C1741h3.T.i(c1741h3);
                }
            });
            PhotoGetPhotosResponseV2 photoGetPhotosResponseV2M = C1741h3.this.photoLogic.m();
            Exception exc = null;
            if (photoGetPhotosResponseV2M == null) {
                photoGetPhotosResponseV2M = new PhotoGetPhotosResponseV2((io.realm.W) null, (io.realm.W) null, 3, (C1338k) null);
            }
            io.realm.W<PhotoImageV2> wAn = photoGetPhotosResponseV2M.an();
            io.realm.W wZm = photoGetPhotosResponseV2M.Zm();
            final ArrayList arrayList = new ArrayList(C1321q.v(wAn, 10));
            for (PhotoImageV2 photoImageV2 : wAn) {
                Iterator it = wZm.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!C1346t.a(((PhotoFacility) next).a4(), photoImageV2.a4()));
                PhotoItem.Companion companion = PhotoItem.INSTANCE;
                C1346t.c(photoImageV2);
                arrayList.add(companion.a(photoImageV2, (PhotoFacility) next, null));
            }
            final p032kotlin.jvm.internal.N n = new p032kotlin.jvm.internal.N();
            n.a = C1321q.k();
            final boolean z = this.l;
            final C1741h3 c1741h4 = C1741h3.this;
            Exception excC2 = jp.tokyodisneyresort.portalapp.utils.O.c("PhotoScreenActionCreator", new Ka.a() { // from class: x8.k3
                @Override // Ka.a
                public final Object invoke() {
                    return C1741h3.T.h(z, n, arrayList, c1741h4);
                }
            });
            if (excC2 != null && excC == null) {
                exc = excC2;
            }
            return new A8.S.PhotoRequested(arrayList, (List) n.a, excC, exc);
        }
    }

    /* JADX INFO: renamed from: x8.h3$U */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestRegisterPhotoPendingPayment$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class U extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        U(String str, String str2, e<? super U> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new U(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((U) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C1741h3.this.photoBillingLogic.c(this.l, this.m);
            C1741h3.this.clientGeneralLogLogic.b(b.a.a, "Order Confirmation: photo order flow");
            return A8.S.O.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$V */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$requestUserInfo$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class V extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        V(e<? super V> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new V(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((V) create(eVar)).invokeSuspend(p079za.G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException {
            c cVar;
            O7.P p;
            String strL;
            String strE;
            String strH;
            String strJ;
            String strC;
            String strD;
            String strA;
            String strA2;
            String strB;
            io.realm.W wI;
            Object next;
            io.realm.W wA;
            Object next2;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            G7.O o = (G7.O) C1741h3.this.userInformationLogic.l().requestUserProfile().execute().body();
            if (o == null) {
                throw new ServerErrorException();
            }
            C1741h3.this.userInformationLogic.p(o);
            L0 l0A = o.a();
            if (l0A == null || (wA = l0A.a()) == null) {
                cVar = null;
            } else {
                Iterator it = wA.iterator();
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
                } while (((O7.P) next).b() != O7.Q.e);
                p = (O7.P) next;
            }
            L0 l0A3 = o.a();
            if (l0A3 == null || (strL = l0A3.l()) == null) {
                strL = "";
            }
            L0 l0A4 = o.a();
            if (l0A4 == null || (strE = l0A4.e()) == null) {
                strE = "";
            }
            L0 l0A5 = o.a();
            if (l0A5 == null || (strH = l0A5.h()) == null) {
                strH = "";
            }
            L0 l0A6 = o.a();
            if (l0A6 == null || (strJ = l0A6.j()) == null) {
                strJ = "";
            }
            L0 l0A7 = o.a();
            String strG = l0A7 != null ? l0A7.g() : null;
            L0 l0A8 = o.a();
            Date dateC = l0A8 != null ? l0A8.c() : null;
            if (cVar == null || (strC = cVar.c()) == null) {
                strC = "";
            }
            f8.t tVar = new f8.t(strC);
            if (cVar == null || (strD = cVar.d()) == null) {
                strD = "";
            }
            if (cVar == null || (strA = cVar.a()) == null) {
                strA = "";
            }
            String str = (cVar == null || (strB = cVar.b()) == null) ? "" : strB;
            String str2 = (p == null || (strA2 = p.a()) == null) ? "" : strA2;
            L0 l0A9 = o.a();
            return new A8.S.UserInfoRequested(o, new i(strL, strE, strH, strJ, strG, dateC, tVar, strD, strA, str, str2, l0A9 != null ? l0A9.d() : null));
        }
    }

    /* JADX INFO: renamed from: x8.h3$W */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$restorePhotos$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class W extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        W(String str, e<? super W> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new W(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((W) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.RideShotAutoRestorePhotos(C1741h3.this.photoLogic.B(O7.b.g, new D7.D(this.l)));
        }
    }

    /* JADX INFO: renamed from: x8.h3$X */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$selectConvenienceStore$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class X extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ PhotoPaymentConvenienceStore k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        X(PhotoPaymentConvenienceStore photoPaymentConvenienceStore, e<? super X> eVar) {
            super(1, eVar);
            this.k = photoPaymentConvenienceStore;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new X(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((X) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.ConvenienceStoreSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$Y */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$selectDeliveryTimeBand$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class Y extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ PhotoDeliveryTimeBand k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        Y(PhotoDeliveryTimeBand photoDeliveryTimeBand, e<? super Y> eVar) {
            super(1, eVar);
            this.k = photoDeliveryTimeBand;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new Y(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((Y) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.DeliveryTimeBandSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$Z */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$selectPaymentMethod$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class Z extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ PhotoPaymentMethodEnum k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        Z(PhotoPaymentMethodEnum photoPaymentMethodEnum, e<? super Z> eVar) {
            super(1, eVar);
            this.k = photoPaymentMethodEnum;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new Z(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((Z) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PaymentMethodSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$a0 */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$selectPhotoOrderHistory$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a0 extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ PhotoOrderHistory k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a0(PhotoOrderHistory photoOrderHistory, e<? super a0> eVar) {
            super(1, eVar);
            this.k = photoOrderHistory;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new a0(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((a0) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.OrderHistorySelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$addCdProductSetCount$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1743b extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1743b(e<? super C1743b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1743b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1743b) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.CdProductSetAdded(1);
        }
    }

    /* JADX INFO: renamed from: x8.h3$b0 */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$setDownloadPhotoList$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b0 extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<PhotoItem> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b0(List<PhotoItem> list, e<? super b0> eVar) {
            super(1, eVar);
            this.k = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new b0(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((b0) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.DownloadPhotoListSet(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$addPhotoKey$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1744c extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1744c(String str, e<? super C1744c> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new C1744c(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1744c) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C1741h3.this.photoLogic.o(new v(this.l));
            return new A8.S.PhotoKeyAdded(true);
        }
    }

    /* JADX INFO: renamed from: x8.h3$c0 */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$setPhotoDuplicatedState$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c0 extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        c0(e<? super c0> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new c0(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((c0) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.D.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$applyInstantDeliveryDestination$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1745d extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ i k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1745d(i iVar, e<? super C1745d> eVar) {
            super(1, eVar);
            this.k = iVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1745d(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1745d) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.InstantAddressInfoApplied(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$d0 */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$storeOrderPaymentInformation$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d0 extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ O7.U k;
        final /* synthetic */ PhotoOrderCheckoutResponse l;
        final /* synthetic */ PhotoPaymentMethodEnum m;
        final /* synthetic */ PhotoPaymentConvenienceStore n;
        final /* synthetic */ List<PhotoItem> o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d0(O7.U u, PhotoOrderCheckoutResponse photoOrderCheckoutResponse, PhotoPaymentMethodEnum photoPaymentMethodEnum, PhotoPaymentConvenienceStore photoPaymentConvenienceStore, List<PhotoItem> list, e<? super d0> eVar) {
            super(1, eVar);
            this.k = u;
            this.l = photoOrderCheckoutResponse;
            this.m = photoPaymentMethodEnum;
            this.n = photoPaymentConvenienceStore;
            this.o = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new d0(this.k, this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((d0) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.OrderPaymentInformationStored(new PhotoOrderPaymentInformation(this.k, this.l, this.m, this.n, this.o));
        }
    }

    /* JADX INFO: renamed from: x8.h3$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$cancelDownLoadPhotos$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1746e extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1746e(e<? super C1746e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new C1746e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1746e) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            t<Boolean> tVarK = C1741h3.this.K();
            if (tVarK != null) {
                tVarK.m(p032kotlin.coroutines.jvm.internal.b.a(true));
            } else {
                C1741h3.this.i0(new t<>(p032kotlin.coroutines.jvm.internal.b.a(true)));
            }
            return A8.S.C0247r.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$e0 */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$subtractCdProductSetCount$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e0 extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        e0(e<? super e0> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new e0(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((e0) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.CdProductSetAdded(-1);
        }
    }

    /* JADX INFO: renamed from: x8.h3$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$changeCdProductSetCount$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1747f extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1747f(int i, e<? super C1747f> eVar) {
            super(1, eVar);
            this.k = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1747f(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1747f) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.CdProductSetChanged(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$f0 */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$updatePhotoKey$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f0 extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        f0(e<? super f0> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return C1741h3.this.new f0(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((f0) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            p058ta.d error;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            try {
                C1741h3.this.photoLogic.G(C1741h3.this.photoLogic.x());
                error = ta.d.c.a;
            } catch (Exception e) {
                error = new p058ta.d.ERROR(e);
            }
            return new A8.S.PhotoKeyUpdated(error);
        }
    }

    /* JADX INFO: renamed from: x8.h3$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$changePhotoCheckState$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1748g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;
        final /* synthetic */ List<PhotoItem> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1748g(boolean z, List<PhotoItem> list, e<? super C1748g> eVar) {
            super(1, eVar);
            this.k = z;
            this.l = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1748g(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1748g) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PhotoCheckStateChanged(this.k, this.l);
        }
    }

    /* JADX INFO: renamed from: x8.h3$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$changePhotoListType$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1749h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ R0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1749h(R0 r0, e<? super C1749h> eVar) {
            super(1, eVar);
            this.k = r0;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1749h(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1749h) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PhotoListTypeChanged(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$changePhotoOrderCategory$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1750i extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ O7.U k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1750i(O7.U u, e<? super C1750i> eVar) {
            super(1, eVar);
            this.k = u;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1750i(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1750i) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PhotoCategoryChanged(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$changePhotoSelectMode$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1751j extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1751j(e<? super C1751j> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1751j(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1751j) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.Q.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$changePurchasedPhotoDownloadRequired$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1752k extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1752k(boolean z, e<? super C1752k> eVar) {
            super(1, eVar);
            this.k = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1752k(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1752k) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PurchasedPhotoDownloadRequired(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$changeReorderConfirmed$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1753l extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1753l(boolean z, e<? super C1753l> eVar) {
            super(1, eVar);
            this.k = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1753l(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1753l) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.ReorderConfirmChanged(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$changeThumbnailType$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1754m extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Q0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1754m(Q0 q0, e<? super C1754m> eVar) {
            super(1, eVar);
            this.k = q0;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1754m(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1754m) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.ThumbnailTypeChanged(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.h3$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearAuthorizeResponse$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1755n extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1755n(e<? super C1755n> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1755n(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1755n) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.C0232c.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearCheckoutResponses$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1756o extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1756o(e<? super C1756o> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1756o(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1756o) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.C0238i.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearConvenienceStore$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1757p extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1757p(e<? super C1757p> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1757p(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1757p) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.C0239j.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearDownloadPhotoList$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1758q extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1758q(e<? super C1758q> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1758q(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1758q) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.C0245p.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearInstantDeliveryDestination$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1759r extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1759r(e<? super C1759r> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1759r(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1759r) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.C0248t.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearOrderRegistResponse$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1760s extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1760s(e<? super C1760s> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1760s(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1760s) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.C0252x.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearPhotoMaster$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1761t extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1761t(e<? super C1761t> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1761t(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1761t) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.J.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearPhotoOrderCategory$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1762u extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1762u(e<? super C1762u> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1762u(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1762u) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PhotoCategoryChanged(O7.U.c);
        }
    }

    /* JADX INFO: renamed from: x8.h3$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearPhotos$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1763v extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1763v(e<? super C1763v> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1763v(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1763v) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.C.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$clearSelectedPaymentMethodInfo$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1764w extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        C1764w(e<? super C1764w> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1764w(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1764w) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return A8.S.C0253y.a;
        }
    }

    /* JADX INFO: renamed from: x8.h3$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$confirmRideShot$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1765x extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ C1741h3 l;
        final /* synthetic */ O7.b m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1765x(String str, C1741h3 c1741h3, O7.b bVar, e<? super C1765x> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = c1741h3;
            this.m = bVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1765x(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1765x) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.RideShotConfirmed(this.l.photoLogic.B(this.m, new D7.D(this.k)));
        }
    }

    /* JADX INFO: renamed from: x8.h3$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$createPhotos$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1766y extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<PhotoItem> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1766y(List<PhotoItem> list, e<? super C1766y> eVar) {
            super(1, eVar);
            this.k = list;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1766y(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1766y) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new A8.S.PhotoRequested(this.k, C1321q.k(), null, null, 12, null);
        }
    }

    /* JADX INFO: renamed from: x8.h3$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoScreenActionCreator$decideRideShot$1", f = "PhotoScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C1767z extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ boolean l;
        final /* synthetic */ C1741h3 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1767z(String str, boolean z, C1741h3 c1741h3, e<? super C1767z> eVar) {
            super(1, eVar);
            this.k = str;
            this.l = z;
            this.m = c1741h3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<p079za.G> create(e<?> eVar) {
            return new C1767z(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((C1767z) create(eVar)).invokeSuspend(p079za.G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String str = this.k;
            if (str == null) {
                throw new IllegalArgumentException();
            }
            D7.E e = new D7.E(str);
            if (this.l) {
                return new A8.S.RideShotDecided(new PhotoItem(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, this.k, null, null, null, 983039, null), true, this.m.photoLogic.C(e));
            }
            this.m.photoLogic.z(e);
            this.m.photoLogic.h(this.k);
            return new A8.S.RideShotDecided(new PhotoItem(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, this.k, null, null, null, 983039, null), false, new x((PhotoImageV2) null, (PhotoFacility) null, 3, (C1338k) null));
        }
    }

    public C1741h3(OnlinePhotoLogic photoLogic, a creditLogic, f userInformationLogic, l photoDownloadLogic, j photoBillingLogic, b clientGeneralLogLogic) {
        C1346t.f(photoLogic, "photoLogic");
        C1346t.f(creditLogic, "creditLogic");
        C1346t.f(userInformationLogic, "userInformationLogic");
        C1346t.f(photoDownloadLogic, "photoDownloadLogic");
        C1346t.f(photoBillingLogic, "photoBillingLogic");
        C1346t.f(clientGeneralLogLogic, "clientGeneralLogLogic");
        this.photoLogic = photoLogic;
        this.creditLogic = creditLogic;
        this.userInformationLogic = userInformationLogic;
        this.photoDownloadLogic = photoDownloadLogic;
        this.photoBillingLogic = photoBillingLogic;
        this.clientGeneralLogLogic = clientGeneralLogLogic;
    }

    public static /* synthetic */ ActionCreate a0(C1741h3 c1741h3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return c1741h3.Z(z);
    }

    public final ActionCreate A() {
        return new ActionCreate(new C1763v(null));
    }

    public final ActionCreate B() {
        return new ActionCreate(new C1764w(null));
    }

    public final ActionCreate C(O7.b scene, String ridePhotoNumber) {
        C1346t.f(scene, "scene");
        C1346t.f(ridePhotoNumber, "ridePhotoNumber");
        return new ActionCreate(new C1765x(ridePhotoNumber, this, scene, null));
    }

    public final ActionCreate D(List<PhotoItem> photoItems) {
        C1346t.f(photoItems, "photoItems");
        return new ActionCreate(new C1766y(photoItems, null));
    }

    public final ActionCreate E(String ridePhotoNumber, boolean isOK) {
        return new ActionCreate(new C1767z(ridePhotoNumber, isOK, this, null));
    }

    public final ActionCreate F(String ridePhotoNumber, boolean isOK, boolean isRestorePhoto) {
        return new ActionCreate(new A(ridePhotoNumber, isOK, this, isRestorePhoto, null));
    }

    public final ActionCreate G(String qrCodeText) {
        C1346t.f(qrCodeText, "qrCodeText");
        return new ActionCreate(new B(qrCodeText, null));
    }

    public final ActionCreate H(Uri uri, List<PhotoItem> photos) {
        C1346t.f(uri, "uri");
        C1346t.f(photos, "photos");
        return new ActionCreate(new C(photos, uri, null));
    }

    public final ActionCreate I(boolean entered) {
        return new ActionCreate(new D(entered, null));
    }

    public final ActionCreate J(PhotoItem photoItem) {
        return new ActionCreate(new E(photoItem, null));
    }

    public final t<Boolean> K() {
        return this.canceledLiveData;
    }

    public final ActionCreate L() {
        return new ActionCreate(new F(null));
    }

    public final ActionCreate M() {
        return new ActionCreate(new G(null));
    }

    public final ActionCreate N(String postalCode) {
        C1346t.f(postalCode, "postalCode");
        return new ActionCreate(new H(postalCode, null));
    }

    public final ActionCreate O(String orderUniqueId, G7.O userInfo, i billingAddressInfo, i shippingAddressInfo, PhotoDeliveryTimeBand selectedDeliveryTimeBand, String httpAccept, String httpUserAgent, String emailAddress) {
        C1346t.f(orderUniqueId, "orderUniqueId");
        C1346t.f(userInfo, "userInfo");
        C1346t.f(billingAddressInfo, "billingAddressInfo");
        C1346t.f(shippingAddressInfo, "shippingAddressInfo");
        C1346t.f(selectedDeliveryTimeBand, "selectedDeliveryTimeBand");
        C1346t.f(httpAccept, "httpAccept");
        C1346t.f(httpUserAgent, "httpUserAgent");
        C1346t.f(emailAddress, "emailAddress");
        return new ActionCreate(new I(userInfo, billingAddressInfo, shippingAddressInfo, selectedDeliveryTimeBand, httpAccept, httpUserAgent, emailAddress, this, orderUniqueId, null));
    }

    public final ActionCreate P(String orderUniqueId, G7.O userInfo, i billingAddressInfo, i shippingAddressInfo, PhotoDeliveryTimeBand selectedDeliveryTimeBand, PhotoPaymentConvenienceStore convenienceStore) {
        C1346t.f(orderUniqueId, "orderUniqueId");
        C1346t.f(userInfo, "userInfo");
        C1346t.f(billingAddressInfo, "billingAddressInfo");
        C1346t.f(shippingAddressInfo, "shippingAddressInfo");
        C1346t.f(selectedDeliveryTimeBand, "selectedDeliveryTimeBand");
        return new ActionCreate(new J(userInfo, billingAddressInfo, shippingAddressInfo, selectedDeliveryTimeBand, convenienceStore, this, orderUniqueId, null));
    }

    public final ActionCreate Q(String orderUniqueId, G7.O userInfo, i billingAddressInfo, String purchaseToken, String productId) {
        C1346t.f(orderUniqueId, "orderUniqueId");
        C1346t.f(userInfo, "userInfo");
        C1346t.f(billingAddressInfo, "billingAddressInfo");
        C1346t.f(purchaseToken, "purchaseToken");
        C1346t.f(productId, "productId");
        return new ActionCreate(new K(userInfo, billingAddressInfo, purchaseToken, productId, this, orderUniqueId, null));
    }

    public final ActionCreate R(String orderUniqueId) {
        C1346t.f(orderUniqueId, "orderUniqueId");
        return new ActionCreate(new L(orderUniqueId, null));
    }

    public final ActionCreate S() {
        return new ActionCreate(new M(null));
    }

    public final ActionCreate T() {
        return new ActionCreate(new N(null));
    }

    public final ActionCreate U() {
        return new ActionCreate(new O(null));
    }

    public final ActionCreate V() {
        return new ActionCreate(new P(null));
    }

    public final ActionCreate W(String orderUniqueId, O7.U orderCategory, int cdProductSetCount, List<PhotoItem> selectedPhotos, PhotoPaymentMethodEnum paymentMethod) {
        C1346t.f(orderCategory, "orderCategory");
        C1346t.f(selectedPhotos, "selectedPhotos");
        C1346t.f(paymentMethod, "paymentMethod");
        return new ActionCreate(new Q(orderCategory, cdProductSetCount, paymentMethod, orderUniqueId, this, selectedPhotos, null));
    }

    public final ActionCreate X(String purchaseToken) {
        C1346t.f(purchaseToken, "purchaseToken");
        return new ActionCreate(new R(purchaseToken, null));
    }

    public final ActionCreate Y(String productId, String purchaseToken) {
        C1346t.f(productId, "productId");
        C1346t.f(purchaseToken, "purchaseToken");
        return new ActionCreate(new S(productId, purchaseToken, null));
    }

    public final ActionCreate Z(boolean withRideShot) {
        return new ActionCreate(new T(withRideShot, null));
    }

    public final ActionCreate b0(String orderUniqueId, String purchaseToken) {
        C1346t.f(orderUniqueId, "orderUniqueId");
        C1346t.f(purchaseToken, "purchaseToken");
        return new ActionCreate(new U(orderUniqueId, purchaseToken, null));
    }

    public final ActionCreate c0() {
        return new ActionCreate(new V(null));
    }

    public final ActionCreate d0(String ridePhotoNumber) {
        C1346t.f(ridePhotoNumber, "ridePhotoNumber");
        return new ActionCreate(new W(ridePhotoNumber, null));
    }

    public final ActionCreate e0(PhotoPaymentConvenienceStore convenienceStore) {
        C1346t.f(convenienceStore, "convenienceStore");
        return new ActionCreate(new X(convenienceStore, null));
    }

    public final ActionCreate f0(PhotoDeliveryTimeBand deliveryTimeBand) {
        C1346t.f(deliveryTimeBand, "deliveryTimeBand");
        return new ActionCreate(new Y(deliveryTimeBand, null));
    }

    public final ActionCreate g() {
        return new ActionCreate(new C1743b(null));
    }

    public final ActionCreate g0(PhotoPaymentMethodEnum paymentMethod) {
        return new ActionCreate(new Z(paymentMethod, null));
    }

    public final ActionCreate h(String qrCodeText) {
        C1346t.f(qrCodeText, "qrCodeText");
        return new ActionCreate(new C1744c(qrCodeText, null));
    }

    public final ActionCreate h0(PhotoOrderHistory photoOrderHistory) {
        C1346t.f(photoOrderHistory, "photoOrderHistory");
        return new ActionCreate(new a0(photoOrderHistory, null));
    }

    public final ActionCreate i(i addressInfo) {
        C1346t.f(addressInfo, "addressInfo");
        return new ActionCreate(new C1745d(addressInfo, null));
    }

    public final void i0(t<Boolean> tVar) {
        this.canceledLiveData = tVar;
    }

    public final ActionCreate j() {
        return new ActionCreate(new C1746e(null));
    }

    public final ActionCreate j0(List<PhotoItem> downloadPhotoList) {
        C1346t.f(downloadPhotoList, "downloadPhotoList");
        return new ActionCreate(new b0(downloadPhotoList, null));
    }

    public final ActionCreate k(int quantity) {
        return new ActionCreate(new C1747f(quantity, null));
    }

    public final ActionCreate k0() {
        return new ActionCreate(new c0(null));
    }

    public final ActionCreate l(boolean isChecked, List<PhotoItem> photos) {
        C1346t.f(photos, "photos");
        return new ActionCreate(new C1748g(isChecked, photos, null));
    }

    public final ActionCreate l0(O7.U photoCategory, PhotoOrderCheckoutResponse checkoutResponse, PhotoPaymentMethodEnum selectedPaymentMethod, PhotoPaymentConvenienceStore selectedConvenienceStore, List<PhotoItem> selectedPhotos) {
        C1346t.f(photoCategory, "photoCategory");
        return new ActionCreate(new d0(photoCategory, checkoutResponse, selectedPaymentMethod, selectedConvenienceStore, selectedPhotos, null));
    }

    public final ActionCreate m(R0 type) {
        C1346t.f(type, "type");
        return new ActionCreate(new C1749h(type, null));
    }

    public final ActionCreate m0() {
        return new ActionCreate(new e0(null));
    }

    public final ActionCreate n(O7.U photoCategory) {
        C1346t.f(photoCategory, "photoCategory");
        return new ActionCreate(new C1750i(photoCategory, null));
    }

    public final ActionCreate n0() {
        return new ActionCreate(new f0(null));
    }

    public final ActionCreate o() {
        return new ActionCreate(new C1751j(null));
    }

    public final ActionCreate p(boolean isRequired) {
        return new ActionCreate(new C1752k(isRequired, null));
    }

    public final ActionCreate q(boolean isReorder) {
        return new ActionCreate(new C1753l(isReorder, null));
    }

    public final ActionCreate r(Q0 thumbnailType) {
        C1346t.f(thumbnailType, "thumbnailType");
        return new ActionCreate(new C1754m(thumbnailType, null));
    }

    public final ActionCreate s() {
        return new ActionCreate(new C1755n(null));
    }

    public final ActionCreate t() {
        return new ActionCreate(new C1756o(null));
    }

    public final ActionCreate u() {
        return new ActionCreate(new C1757p(null));
    }

    public final ActionCreate v() {
        return new ActionCreate(new C1758q(null));
    }

    public final ActionCreate w() {
        return new ActionCreate(new C1759r(null));
    }

    public final ActionCreate x() {
        return new ActionCreate(new C1760s(null));
    }

    public final ActionCreate y() {
        return new ActionCreate(new C1761t(null));
    }

    public final ActionCreate z() {
        return new ActionCreate(new C1762u(null));
    }
}
