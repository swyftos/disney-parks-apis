package jp.tokyodisneyresort.portalapp.flux.stores;

import P9.PhotoDownloadProcess;
import S9.PhotoItem;
import S9.PhotoOrderPaymentInformation;
import U7.C1940p;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoCareerCharSet;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPrice;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoProduct;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00130\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR%\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00130\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u001b\u0010\fR#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\fR#\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b!\u0010\fR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b%\u0010\fR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\n\u001a\u0004\b)\u0010\fR\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020+0\u00068\u0006¢\u0006\f\n\u0004\b,\u0010\n\u001a\u0004\b-\u0010\fR\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u00068\u0006¢\u0006\f\n\u0004\b0\u0010\n\u001a\u0004\b1\u0010\fR\u001f\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00068\u0006¢\u0006\f\n\u0004\b3\u0010\n\u001a\u0004\b4\u0010\fR\u001d\u00109\u001a\b\u0012\u0004\u0012\u0002060\u00068\u0006¢\u0006\f\n\u0004\b7\u0010\n\u001a\u0004\b8\u0010\fR\u001d\u0010<\u001a\b\u0012\u0004\u0012\u0002060\u00068\u0006¢\u0006\f\n\u0004\b:\u0010\n\u001a\u0004\b;\u0010\fR#\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b=\u0010\n\u001a\u0004\b>\u0010\fR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020@0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\nR\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006¢\u0006\f\n\u0004\bD\u0010\n\u001a\u0004\bE\u0010\fR!\u0010I\u001a\f\u0012\b\u0012\u00060\u0012j\u0002`\u00130\u00068\u0006¢\u0006\f\n\u0004\bG\u0010\n\u001a\u0004\bH\u0010\fR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00068\u0006¢\u0006\f\n\u0004\bJ\u0010\n\u001a\u0004\bK\u0010\fR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u0002060\u00068\u0006¢\u0006\f\n\u0004\bM\u0010\n\u001a\u0004\bN\u0010\fR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020P0\u00068\u0006¢\u0006\f\n\u0004\bQ\u0010\n\u001a\u0004\bR\u0010\fR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020T0\u00068\u0006¢\u0006\f\n\u0004\bU\u0010\n\u001a\u0004\bV\u0010\fR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020X0\u00068\u0006¢\u0006\f\n\u0004\bY\u0010\n\u001a\u0004\bZ\u0010\fR(\u0010`\u001a\b\u0012\u0004\u0012\u0002060\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010\n\u001a\u0004\b]\u0010\f\"\u0004\b^\u0010_R\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020a0\u00068\u0006¢\u0006\f\n\u0004\bb\u0010\n\u001a\u0004\bc\u0010\fR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020e0\u00068\u0006¢\u0006\f\n\u0004\bf\u0010\n\u001a\u0004\bg\u0010\fR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006¢\u0006\f\n\u0004\bi\u0010\n\u001a\u0004\bj\u0010\fR\u001c\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010l0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010\nR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006¢\u0006\f\n\u0004\bo\u0010\n\u001a\u0004\bp\u0010\fR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006¢\u0006\f\n\u0004\br\u0010\n\u001a\u0004\bs\u0010\fR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006¢\u0006\f\n\u0004\bu\u0010\n\u001a\u0004\bv\u0010\fR\u001f\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0\u00068\u0006¢\u0006\f\n\u0004\bx\u0010\n\u001a\u0004\by\u0010\fR\u001f\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00068\u0006¢\u0006\f\n\u0004\b{\u0010\n\u001a\u0004\b|\u0010\fR!\u0010\u0081\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010~0\u00068\u0006¢\u0006\r\n\u0004\b\u007f\u0010\n\u001a\u0005\b\u0080\u0001\u0010\fR!\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\n\u001a\u0005\b\u0084\u0001\u0010\fR!\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\n\u001a\u0005\b\u0088\u0001\u0010\fR!\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010\n\u001a\u0005\b\u008c\u0001\u0010\fR!\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\n\u001a\u0005\b\u0090\u0001\u0010\fR\u001d\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\nR!\u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010\n\u001a\u0005\b\u0095\u0001\u0010\fR!\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0097\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010\n\u001a\u0005\b\u0099\u0001\u0010\fR)\u0010\u009d\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0097\u0001\u0018\u00010\u00070\u00068\u0006¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010\n\u001a\u0005\b\u009c\u0001\u0010\fR!\u0010¡\u0001\u001a\t\u0012\u0005\u0012\u00030\u009e\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\n\u001a\u0005\b \u0001\u0010\fR)\u0010¤\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010\u00070\u00068\u0006¢\u0006\u000e\n\u0005\b¢\u0001\u0010\n\u001a\u0005\b£\u0001\u0010\fR!\u0010¨\u0001\u001a\t\u0012\u0005\u0012\u00030¥\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b¦\u0001\u0010\n\u001a\u0005\b§\u0001\u0010\fR#\u0010¬\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010©\u00010\u00068\u0006¢\u0006\u000e\n\u0005\bª\u0001\u0010\n\u001a\u0005\b«\u0001\u0010\fR!\u0010°\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b®\u0001\u0010\n\u001a\u0005\b¯\u0001\u0010\fR\u001d\u0010³\u0001\u001a\t\u0012\u0005\u0012\u00030±\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b²\u0001\u0010\nR'\u0010·\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030´\u00010\u00070\u00068\u0006¢\u0006\u000e\n\u0005\bµ\u0001\u0010\n\u001a\u0005\b¶\u0001\u0010\fR!\u0010º\u0001\u001a\t\u0012\u0005\u0012\u00030´\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b¸\u0001\u0010\n\u001a\u0005\b¹\u0001\u0010\fR!\u0010¾\u0001\u001a\t\u0012\u0005\u0012\u00030»\u00010\u00068\u0006¢\u0006\u000e\n\u0005\b¼\u0001\u0010\n\u001a\u0005\b½\u0001\u0010\fR!\u0010Â\u0001\u001a\t\u0012\u0005\u0012\u00030¿\u00010\u00068\u0006¢\u0006\u000e\n\u0005\bÀ\u0001\u0010\n\u001a\u0005\bÁ\u0001\u0010\fR \u0010Å\u0001\u001a\b\u0012\u0004\u0012\u0002060\u00068\u0006¢\u0006\u000e\n\u0005\bÃ\u0001\u0010\n\u001a\u0005\bÄ\u0001\u0010\fR \u0010È\u0001\u001a\b\u0012\u0004\u0012\u0002060\u00068\u0006¢\u0006\u000e\n\u0005\bÆ\u0001\u0010\n\u001a\u0005\bÇ\u0001\u0010\fR \u0010Ë\u0001\u001a\b\u0012\u0004\u0012\u00020#0\u00068\u0006¢\u0006\u000e\n\u0005\bÉ\u0001\u0010\n\u001a\u0005\bÊ\u0001\u0010\fR!\u0010Ï\u0001\u001a\t\u0012\u0005\u0012\u00030Ì\u00010\u00068\u0006¢\u0006\u000e\n\u0005\bÍ\u0001\u0010\n\u001a\u0005\bÎ\u0001\u0010\fR&\u0010Ò\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\u000e\n\u0005\bÐ\u0001\u0010\n\u001a\u0005\bÑ\u0001\u0010\fR.\u0010×\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030Ô\u0001\u0012\u0004\u0012\u00020#0Ó\u00010\u00068\u0006¢\u0006\u000e\n\u0005\bÕ\u0001\u0010\n\u001a\u0005\bÖ\u0001\u0010\fR \u0010Ú\u0001\u001a\b\u0012\u0004\u0012\u0002060\u00068\u0006¢\u0006\u000e\n\u0005\bØ\u0001\u0010\n\u001a\u0005\bÙ\u0001\u0010\f¨\u0006Û\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "Lw8/g;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Landroidx/lifecycle/LiveData;", "", "LS9/M;", "h", "Landroidx/lifecycle/LiveData;", "h3", "()Landroidx/lifecycle/LiveData;", "photos", "LG7/w;", "i", "o3", "rideShotAutoRestorePhotos", "Ljava/lang/Exception;", "Lkotlin/Exception;", "j", "l3", "requestPhotosException", "k", "m3", "requestRideShotConfirmException", "l", "i3", "purchasablePhotos", "m", "R2", "downloadablePhotos", "n", "q3", "rideShotPhotos", "", "o", "n3", "restoreRideShotDecided", "LG7/x;", "p", "f3", "photoRideDecideResponse", "LS9/R0;", "q", "Y2", "photoListType", "LS9/Q0;", "r", "y3", "thumbnailType", "s", "V2", "focusedPhoto", "", "t", "g3", "photoSelectMode", "u", "j3", "purchasedPhotoDownloadRequired", "v", "v3", "selectedPhotos", "LP9/h;", "w", "downloadProcess", "", "x", "N2", "downloadCompleteCount", "y", "O2", "downloadError", "z", "r3", "scannedRideShotPhoto", "A", "p3", "rideShotDecided", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "B", "Z2", "photoMaster", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "C", "K2", "creditCardInfo", "LG7/c;", "D", "U2", "emailAddressResponse", "E", "T2", "setEmailAddressEntered", "(Landroidx/lifecycle/LiveData;)V", "emailAddressEntered", "LO7/U;", "F", "a3", "photoOrderCategory", "Lta/d;", "G", "k3", "requestPhotoKeyResultEnum", "H", "F2", "cdProductSetCount", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPrice;", "I", "downloadPrice", "J", "Q2", "downloadSumPrice", "K", "S2", "downloadableSizeSamePrice", "L", "H2", "cdSumPrice", "M", "G2", "cdSamePriceRemainingCount", "N", "E2", "cdImageUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "O", "u3", "selectedPaymentMethod", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "P", "s3", "selectedConvenienceStore", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "Q", "c3", "photoOrderRegistResponse", "LG7/O;", "R", "z3", "userInfo", "Lf8/i;", "S", "C2", "billingAddressInfo", "T", "instantShippingAddressInfo", "U", "w3", "shippingAddressInfo", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "V", "t3", "selectedDeliveryTimeBand", "W", "L2", "deliveryTimeBands", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "X", "A2", "addressResponse", "Y", "X2", "paymentConvenienceStores", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "Z", "B2", "authorizeResponse", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoCareerCharSet;", "a0", "D2", "careerCharSet", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "b0", "I2", "checkoutAuthorizeResponse", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "c0", "photoOrderHistoryResponse", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;", "d0", "W2", "orderHistories", "e0", "b3", "photoOrderHistory", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "f0", "J2", "checkoutResponse", "LS9/S0;", "g0", "x3", "storeOrderPaymentInformation", "h0", "G3", "isReorderConfirmChanged", "i0", "E3", "isPhotoRegistPendingPaymentSucceeded", "j0", "d3", "photoPendingOrderUniqueId", "LG7/v;", "k0", "e3", "photoPurchaseInfoResponse", "l0", "P2", "downloadPhotoList", "Lza/q;", "LG7/t;", "m0", "M2", "determinedQrCodeData", "n0", "z2", "addPhotoKeyFlg", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoScreenStore extends p066w8.g {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<Boolean> rideShotDecided;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final LiveData<PhotoMasterResponse> photoMaster;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final LiveData<CreditCardResponse> creditCardInfo;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final LiveData<G7.c> emailAddressResponse;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private LiveData<Boolean> emailAddressEntered;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final LiveData<O7.U> photoOrderCategory;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final LiveData<p058ta.d> requestPhotoKeyResultEnum;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final LiveData<Integer> cdProductSetCount;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final LiveData<PhotoPrice> downloadPrice;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final LiveData<Integer> downloadSumPrice;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final LiveData<Integer> downloadableSizeSamePrice;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final LiveData<Integer> cdSumPrice;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final LiveData<Integer> cdSamePriceRemainingCount;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final LiveData<String> cdImageUrl;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final LiveData<PhotoPaymentMethodEnum> selectedPaymentMethod;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final LiveData<PhotoPaymentConvenienceStore> selectedConvenienceStore;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<PhotoOrderRegistResponse> photoOrderRegistResponse;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final LiveData<G7.O> userInfo;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final LiveData<f8.i> billingAddressInfo;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final LiveData<f8.i> instantShippingAddressInfo;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final LiveData<f8.i> shippingAddressInfo;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final LiveData<PhotoDeliveryTimeBand> selectedDeliveryTimeBand;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<List<PhotoDeliveryTimeBand>> deliveryTimeBands;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<PhotoAddressResponse> addressResponse;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final LiveData<List<PhotoPaymentConvenienceStore>> paymentConvenienceStores;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final LiveData<PhotoOrderAuthorizeResponse> authorizeResponse;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private final LiveData<PhotoCareerCharSet> careerCharSet;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private final LiveData<PhotoOrderCheckoutAuthorizeResponse> checkoutAuthorizeResponse;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private final LiveData<PhotoOrderResponse> photoOrderHistoryResponse;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private final LiveData<List<PhotoOrderHistory>> orderHistories;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private final LiveData<PhotoOrderHistory> photoOrderHistory;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private final LiveData<PhotoOrderCheckoutResponse> checkoutResponse;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private final LiveData<PhotoOrderPaymentInformation> storeOrderPaymentInformation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LiveData<List<PhotoItem>> photos;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private final LiveData<Boolean> isReorderConfirmChanged;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LiveData<G7.w> rideShotAutoRestorePhotos;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final LiveData<Boolean> isPhotoRegistPendingPaymentSucceeded;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LiveData<Exception> requestPhotosException;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final LiveData<String> photoPendingOrderUniqueId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final LiveData<Exception> requestRideShotConfirmException;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final LiveData<G7.v> photoPurchaseInfoResponse;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final LiveData<List<PhotoItem>> purchasablePhotos;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private final LiveData<List<PhotoItem>> downloadPhotoList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final LiveData<List<PhotoItem>> downloadablePhotos;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private final LiveData<p079za.q<G7.t, String>> determinedQrCodeData;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final LiveData<List<PhotoItem>> rideShotPhotos;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private final LiveData<Boolean> addPhotoKeyFlg;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final LiveData<String> restoreRideShotDecided;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LiveData<G7.x> photoRideDecideResponse;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final LiveData<S9.R0> photoListType;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final LiveData<S9.Q0> thumbnailType;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final LiveData<PhotoItem> focusedPhoto;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final LiveData<Boolean> photoSelectMode;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final LiveData<Boolean> purchasedPhotoDownloadRequired;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final LiveData<List<PhotoItem>> selectedPhotos;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final LiveData<PhotoDownloadProcess> downloadProcess;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final LiveData<Integer> downloadCompleteCount;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final LiveData<Exception> downloadError;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final LiveData<G7.w> scannedRideShotPhoto;

    /* JADX INFO: compiled from: PhotoScreenStore.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PhotoPaymentMethodEnum.values().length];
            try {
                iArr[PhotoPaymentMethodEnum.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoPaymentMethodEnum.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScreenStore(p066w8.d dispatcher) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        final androidx.lifecycle.r rVar = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD = dispatcher.d();
        rVar.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photos$lambda$4$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photos$lambda$4$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photos$lambda$4$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photos$lambda$4$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.c4((List) obj, (A8.S.PhotoRequested) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.g4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.d4(rVar, (List) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD2 = dispatcher.d();
        rVar.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photos$lambda$4$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photos$lambda$4$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photos$lambda$4$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photos$lambda$4$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD2.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.e4((A8.S.C) obj, (A8.S.C) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.f4(rVar, (A8.S.C) obj);
            }
        }));
        p079za.G g = p079za.G.a;
        this.photos = rVar;
        final p002ab.t<p066w8.a> tVarD3 = dispatcher.d();
        this.rideShotAutoRestorePhotos = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.RideShotAutoRestorePhotos) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD3.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.R4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.m4((G7.w) obj, (A8.S.RideShotAutoRestorePhotos) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD4 = dispatcher.d();
        this.requestPhotosException = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD4.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.d5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.j4((Exception) obj, (A8.S.PhotoRequested) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD5 = dispatcher.d();
        this.requestRideShotConfirmException = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$3$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD5.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.p5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.k4((Exception) obj, (A8.S.PhotoRequested) obj2);
            }
        }, 2, null);
        this.purchasablePhotos = androidx.lifecycle.H.b(rVar, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.B5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.g4((List) obj);
            }
        });
        this.downloadablePhotos = androidx.lifecycle.H.b(rVar, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.s2((List) obj);
            }
        });
        final androidx.lifecycle.r rVar2 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD6 = dispatcher.d();
        rVar2.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$rideShotPhotos$lambda$24$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$rideShotPhotos$lambda$24$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$rideShotPhotos$lambda$24$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$rideShotPhotos$lambda$24$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD6.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.U3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.o4((List) obj, (A8.S.PhotoRequested) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.R5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.p4(rVar2, (List) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD7 = dispatcher.d();
        rVar2.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$rideShotPhotos$lambda$24$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$rideShotPhotos$lambda$24$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$rideShotPhotos$lambda$24$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$rideShotPhotos$lambda$24$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.RideShotDecided) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD7.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.X3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.q4((String) obj, (A8.S.RideShotDecided) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Y3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.r4(rVar2, (String) obj);
            }
        }));
        this.rideShotPhotos = rVar2;
        final p002ab.t<p066w8.a> tVarD8 = dispatcher.d();
        this.restoreRideShotDecided = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$4

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$4$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$4$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.RestoreRideShotDecided) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD8.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Z3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.l4((String) obj, (A8.S.RestoreRideShotDecided) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD9 = dispatcher.d();
        this.photoRideDecideResponse = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$5

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$5$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$5$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.RideShotDecided) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD9.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.a4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.a4((G7.x) obj, (A8.S.RideShotDecided) obj2);
            }
        }, 2, null);
        final androidx.lifecycle.r rVar3 = new androidx.lifecycle.r();
        rVar3.q(rVar, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.b4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.K3(rVar3, (List) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD10 = dispatcher.d();
        rVar3.q(U7.C.a(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoListType$lambda$30$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoListType$lambda$30$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoListType$lambda$30$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoListType$lambda$30$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoListTypeChanged) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD10.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, S9.R0.PURCHASE, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.c4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.L3((S9.R0) obj, (A8.S.PhotoListTypeChanged) obj2);
            }
        }), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.d4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.M3(rVar3, (S9.R0) obj);
            }
        }));
        this.photoListType = rVar3;
        final p002ab.t<p066w8.a> tVarD11 = dispatcher.d();
        this.thumbnailType = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$6

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$6$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$6$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.ThumbnailTypeChanged) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD11.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.e4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.P4((S9.Q0) obj, (A8.S.ThumbnailTypeChanged) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD12 = dispatcher.d();
        this.focusedPhoto = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$7

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$7$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$7$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoFocused) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD12.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.f4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.y2((PhotoItem) obj, (A8.S.PhotoFocused) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD13 = dispatcher.d();
        p002ab.d<Object> dVar = new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$8

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$8$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$8$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.Q) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD13.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        };
        Boolean bool = Boolean.FALSE;
        LiveData<Boolean> liveDataA = U7.C.a(dVar, this, bool, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.i4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhotoScreenStore.b4((Boolean) obj, (A8.S.Q) obj2));
            }
        });
        this.photoSelectMode = liveDataA;
        final p002ab.t<p066w8.a> tVarD14 = dispatcher.d();
        this.purchasedPhotoDownloadRequired = U7.C.a(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$9

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$9$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$9$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$9$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PurchasedPhotoDownloadRequired) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD14.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, bool, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.j4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhotoScreenStore.h4((Boolean) obj, (A8.S.PurchasedPhotoDownloadRequired) obj2));
            }
        });
        final androidx.lifecycle.r rVar4 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD15 = dispatcher.d();
        rVar4.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD15.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.k4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.F4((List) obj, (A8.S.PhotoRequested) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.l4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.G4(rVar4, (List) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD16 = dispatcher.d();
        rVar4.q(U7.C.a(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoCheckStateChanged) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD16.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, C1321q.k(), new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.m4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.H4(rVar4, (List) obj, (A8.S.PhotoCheckStateChanged) obj2);
            }
        }), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.n4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.I4(rVar4, (List) obj);
            }
        }));
        rVar4.q(liveDataA, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.o4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.J4(rVar4, (Boolean) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD17 = dispatcher.d();
        rVar4.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPhotos$lambda$47$$inlined$subscribe$3$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.D) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD17.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.p4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.K4((p079za.G) obj, (A8.S.D) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.q4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.L4(rVar4, (p079za.G) obj);
            }
        }));
        this.selectedPhotos = rVar4;
        final p002ab.t<p066w8.a> tVarD18 = dispatcher.d();
        LiveData<PhotoDownloadProcess> liveDataB = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$10

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$10$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$10$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$10$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoDownloaded) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD18.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.r4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.q2((PhotoDownloadProcess) obj, (A8.S.PhotoDownloaded) obj2);
            }
        }, 2, null);
        this.downloadProcess = liveDataB;
        this.downloadCompleteCount = androidx.lifecycle.H.c(liveDataB, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.l2((PhotoDownloadProcess) obj);
            }
        });
        this.downloadError = androidx.lifecycle.H.c(liveDataB, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.m2((PhotoDownloadProcess) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD19 = dispatcher.d();
        this.scannedRideShotPhoto = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$11

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$11$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$11$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$11$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.RideShotConfirmed) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD19.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.w4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.s4((G7.w) obj, (A8.S.RideShotConfirmed) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD20 = dispatcher.d();
        this.rideShotDecided = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$12

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$12$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$12$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$12$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.RideShotDecided) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD20.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.x4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhotoScreenStore.n4((Boolean) obj, (A8.S.RideShotDecided) obj2));
            }
        }, 2, null);
        final androidx.lifecycle.r rVar5 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD21 = dispatcher.d();
        rVar5.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoMaster$lambda$57$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoMaster$lambda$57$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoMaster$lambda$57$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoMaster$lambda$57$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.J) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD21.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.y4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.N3((A8.S.J) obj, (A8.S.J) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.z4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.O3(rVar5, (A8.S.J) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD22 = dispatcher.d();
        rVar5.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoMaster$lambda$57$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoMaster$lambda$57$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoMaster$lambda$57$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoMaster$lambda$57$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoMasterRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD22.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.A4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.P3((A8.S.PhotoMasterRequested) obj, (A8.S.PhotoMasterRequested) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.B4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.Q3(rVar5, (A8.S.PhotoMasterRequested) obj);
            }
        }));
        this.photoMaster = rVar5;
        final p002ab.t<p066w8.a> tVarD23 = dispatcher.d();
        this.creditCardInfo = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$13

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$13$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$13$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$13$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.CreditCardRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD23.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.C4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.i2((CreditCardResponse) obj, (A8.S.CreditCardRequested) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD24 = dispatcher.d();
        this.emailAddressResponse = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$14

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$14$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$14$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$14$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.CreditCardEmailRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD24.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.x2((G7.c) obj, (A8.S.CreditCardEmailRequested) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD25 = dispatcher.d();
        this.emailAddressEntered = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$15

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$15$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$15$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$15$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.CreditCardEmailEntered) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD25.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhotoScreenStore.w2((Boolean) obj, (A8.S.CreditCardEmailEntered) obj2));
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD26 = dispatcher.d();
        this.photoOrderCategory = U7.C.a(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$16

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$16$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$16$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$16$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoCategoryChanged) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD26.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, O7.U.c, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.R3((O7.U) obj, (A8.S.PhotoCategoryChanged) obj2);
            }
        });
        final p002ab.t<p066w8.a> tVarD27 = dispatcher.d();
        this.requestPhotoKeyResultEnum = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$17

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$17$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$17$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$17$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoKeyUpdated) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD27.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.i4((p058ta.d) obj, (A8.S.PhotoKeyUpdated) obj2);
            }
        }, 2, null);
        final androidx.lifecycle.r rVar6 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD28 = dispatcher.d();
        rVar6.q(U7.C.a(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$cdProductSetCount$lambda$67$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$cdProductSetCount$lambda$67$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$cdProductSetCount$lambda$67$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$cdProductSetCount$lambda$67$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.CdProductSetAdded) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD28.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, 1, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(PhotoScreenStore.Q1(rVar6, (Integer) obj, (A8.S.CdProductSetAdded) obj2));
            }
        }), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.R1(rVar6, (Integer) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD29 = dispatcher.d();
        rVar6.q(U7.C.a(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$cdProductSetCount$lambda$67$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$cdProductSetCount$lambda$67$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$cdProductSetCount$lambda$67$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$cdProductSetCount$lambda$67$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.CdProductSetChanged) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD29.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, 1, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(PhotoScreenStore.S1((Integer) obj, (A8.S.CdProductSetChanged) obj2));
            }
        }), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.T1(rVar6, (Integer) obj);
            }
        }));
        this.cdProductSetCount = rVar6;
        final androidx.lifecycle.r rVar7 = new androidx.lifecycle.r();
        rVar7.q(rVar5, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.p2(this.a, rVar7, (PhotoMasterResponse) obj);
            }
        }));
        this.downloadPrice = rVar7;
        this.downloadSumPrice = androidx.lifecycle.H.b(rVar7, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(PhotoScreenStore.r2((PhotoPrice) obj));
            }
        });
        this.downloadableSizeSamePrice = androidx.lifecycle.H.b(rVar7, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(PhotoScreenStore.v2(this.a, (PhotoPrice) obj));
            }
        });
        final androidx.lifecycle.r rVar8 = new androidx.lifecycle.r();
        final p032kotlin.jvm.internal.M m = new p032kotlin.jvm.internal.M();
        rVar8.q(rVar5, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.S4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.W1(rVar8, m, this, (PhotoMasterResponse) obj);
            }
        }));
        rVar8.q(rVar6, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.T4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.X1(m, rVar8, this, (Integer) obj);
            }
        }));
        this.cdSumPrice = rVar8;
        final androidx.lifecycle.r rVar9 = new androidx.lifecycle.r();
        rVar9.q(rVar5, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.U4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.U1(this.a, rVar9, (PhotoMasterResponse) obj);
            }
        }));
        this.cdSamePriceRemainingCount = rVar9;
        final androidx.lifecycle.r rVar10 = new androidx.lifecycle.r();
        rVar10.q(rVar5, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.V4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.P1(rVar10, (PhotoMasterResponse) obj);
            }
        }));
        this.cdImageUrl = rVar10;
        final androidx.lifecycle.r rVar11 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD30 = dispatcher.d();
        rVar11.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPaymentMethod$lambda$92$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPaymentMethod$lambda$92$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPaymentMethod$lambda$92$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPaymentMethod$lambda$92$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PaymentMethodSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD30.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.W4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.B4((PhotoPaymentMethodEnum) obj, (A8.S.PaymentMethodSelected) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.X4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.C4(rVar11, (PhotoPaymentMethodEnum) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD31 = dispatcher.d();
        rVar11.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPaymentMethod$lambda$92$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPaymentMethod$lambda$92$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPaymentMethod$lambda$92$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedPaymentMethod$lambda$92$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C0253y) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD31.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Y4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.D4((A8.S.C0253y) obj, (A8.S.C0253y) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.a5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.E4(rVar11, (A8.S.C0253y) obj);
            }
        }));
        this.selectedPaymentMethod = rVar11;
        final androidx.lifecycle.r rVar12 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD32 = dispatcher.d();
        rVar12.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedConvenienceStore$lambda$97$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedConvenienceStore$lambda$97$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedConvenienceStore$lambda$97$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedConvenienceStore$lambda$97$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.ConvenienceStoreSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD32.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.b5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.t4((PhotoPaymentConvenienceStore) obj, (A8.S.ConvenienceStoreSelected) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.c5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.u4(rVar12, (PhotoPaymentConvenienceStore) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD33 = dispatcher.d();
        rVar12.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedConvenienceStore$lambda$97$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedConvenienceStore$lambda$97$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedConvenienceStore$lambda$97$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedConvenienceStore$lambda$97$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C0239j) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD33.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.e5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.v4((A8.S.C0239j) obj, (A8.S.C0239j) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.f5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.w4(rVar12, (A8.S.C0239j) obj);
            }
        }));
        this.selectedConvenienceStore = rVar12;
        final androidx.lifecycle.r rVar13 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD34 = dispatcher.d();
        rVar13.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoOrderRegistResponse$lambda$102$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoOrderRegistResponse$lambda$102$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoOrderRegistResponse$lambda$102$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoOrderRegistResponse$lambda$102$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoOrderRegisterRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD34.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.g5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.W3((PhotoOrderRegistResponse) obj, (A8.S.PhotoOrderRegisterRequested) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.h5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.X3(rVar13, (PhotoOrderRegistResponse) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD35 = dispatcher.d();
        rVar13.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoOrderRegistResponse$lambda$102$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoOrderRegistResponse$lambda$102$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoOrderRegistResponse$lambda$102$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$photoOrderRegistResponse$lambda$102$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C0252x) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD35.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.i5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.U3((A8.S.C0252x) obj, (A8.S.C0252x) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.j5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.V3(rVar13, (A8.S.C0252x) obj);
            }
        }));
        this.photoOrderRegistResponse = rVar13;
        final p002ab.t<p066w8.a> tVarD36 = dispatcher.d();
        this.userInfo = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$18

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$18$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$18$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$18$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.UserInfoRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD36.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.l5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.Q4((G7.O) obj, (A8.S.UserInfoRequested) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD37 = dispatcher.d();
        LiveData<f8.i> liveDataB2 = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$19

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$19$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$19$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$19$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.UserInfoRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD37.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.m5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.N1((f8.i) obj, (A8.S.UserInfoRequested) obj2);
            }
        }, 2, null);
        this.billingAddressInfo = liveDataB2;
        final androidx.lifecycle.r rVar14 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD38 = dispatcher.d();
        rVar14.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$instantShippingAddressInfo$lambda$109$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$instantShippingAddressInfo$lambda$109$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$instantShippingAddressInfo$lambda$109$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$instantShippingAddressInfo$lambda$109$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.InstantAddressInfoApplied) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD38.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.n5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.A3((f8.i) obj, (A8.S.InstantAddressInfoApplied) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.o5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.B3(rVar14, (f8.i) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD39 = dispatcher.d();
        rVar14.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$instantShippingAddressInfo$lambda$109$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$instantShippingAddressInfo$lambda$109$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$instantShippingAddressInfo$lambda$109$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$instantShippingAddressInfo$lambda$109$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C0248t) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD39.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.q5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.C3((A8.S.C0248t) obj, (A8.S.C0248t) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.r5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.D3(rVar14, (A8.S.C0248t) obj);
            }
        }));
        this.instantShippingAddressInfo = rVar14;
        final androidx.lifecycle.r rVar15 = new androidx.lifecycle.r();
        rVar15.q(rVar14, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.s5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.M4(rVar15, (f8.i) obj);
            }
        }));
        rVar15.q(liveDataB2, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.t5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.N4(this.a, rVar15, (f8.i) obj);
            }
        }));
        this.shippingAddressInfo = rVar15;
        final androidx.lifecycle.r rVar16 = new androidx.lifecycle.r();
        rVar16.q(androidx.lifecycle.H.b(rVar5, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.u5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.x4((PhotoMasterResponse) obj);
            }
        }), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.w5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.y4(rVar16, (PhotoDeliveryTimeBand) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD40 = dispatcher.d();
        rVar16.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedDeliveryTimeBand$lambda$118$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedDeliveryTimeBand$lambda$118$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedDeliveryTimeBand$lambda$118$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$selectedDeliveryTimeBand$lambda$118$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.DeliveryTimeBandSelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD40.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.x5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.z4((PhotoDeliveryTimeBand) obj, (A8.S.DeliveryTimeBandSelected) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.y5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.A4(rVar16, (PhotoDeliveryTimeBand) obj);
            }
        }));
        this.selectedDeliveryTimeBand = rVar16;
        final androidx.lifecycle.r rVar17 = new androidx.lifecycle.r();
        rVar17.q(rVar5, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.z5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.j2(rVar17, (PhotoMasterResponse) obj);
            }
        }));
        this.deliveryTimeBands = rVar17;
        final p002ab.t<p066w8.a> tVarD41 = dispatcher.d();
        this.addressResponse = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$20

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$20$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$20$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$20$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.AddressRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD41.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.A5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.I1((PhotoAddressResponse) obj, (A8.S.AddressRequested) obj2);
            }
        }, 2, null);
        final androidx.lifecycle.r rVar18 = new androidx.lifecycle.r();
        rVar18.q(rVar5, new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.C5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.J3(rVar18, (PhotoMasterResponse) obj);
            }
        }));
        this.paymentConvenienceStores = rVar18;
        final androidx.lifecycle.r rVar19 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD42 = dispatcher.d();
        rVar19.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$authorizeResponse$lambda$130$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$authorizeResponse$lambda$130$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$authorizeResponse$lambda$130$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$authorizeResponse$lambda$130$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.AuthorizeRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD42.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.D5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.J1((PhotoOrderAuthorizeResponse) obj, (A8.S.AuthorizeRequested) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.E5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.K1(rVar19, (PhotoOrderAuthorizeResponse) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD43 = dispatcher.d();
        rVar19.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$authorizeResponse$lambda$130$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$authorizeResponse$lambda$130$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$authorizeResponse$lambda$130$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$authorizeResponse$lambda$130$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C0232c) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD43.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.F5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.L1((A8.S.C0232c) obj, (A8.S.C0232c) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.H5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.M1(rVar19, (A8.S.C0232c) obj);
            }
        }));
        this.authorizeResponse = rVar19;
        this.careerCharSet = androidx.lifecycle.H.b(rVar11, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.I5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.O1(this.a, (PhotoPaymentMethodEnum) obj);
            }
        });
        final androidx.lifecycle.r rVar20 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD44 = dispatcher.d();
        rVar20.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutAuthorizeResponse$lambda$139$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutAuthorizeResponse$lambda$139$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutAuthorizeResponse$lambda$139$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutAuthorizeResponse$lambda$139$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.CheckoutAuthorizedRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD44.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.J5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.Y1((PhotoOrderCheckoutAuthorizeResponse) obj, (A8.S.CheckoutAuthorizedRequested) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.K5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.Z1(rVar20, (PhotoOrderCheckoutAuthorizeResponse) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD45 = dispatcher.d();
        rVar20.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutAuthorizeResponse$lambda$139$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutAuthorizeResponse$lambda$139$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutAuthorizeResponse$lambda$139$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutAuthorizeResponse$lambda$139$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C0238i) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD45.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.L5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.a2((A8.S.C0238i) obj, (A8.S.C0238i) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.M5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.b2(rVar20, (A8.S.C0238i) obj);
            }
        }));
        this.checkoutAuthorizeResponse = rVar20;
        final p002ab.t<p066w8.a> tVarD46 = dispatcher.d();
        LiveData<PhotoOrderResponse> liveDataB3 = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$21

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$21$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$21$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$21$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.OrderHistoryRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD46.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.T3((PhotoOrderResponse) obj, (A8.S.OrderHistoryRequested) obj2);
            }
        }, 2, null);
        this.photoOrderHistoryResponse = liveDataB3;
        this.orderHistories = androidx.lifecycle.H.b(liveDataB3, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.I3((PhotoOrderResponse) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD47 = dispatcher.d();
        this.photoOrderHistory = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$22

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$22$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$22$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$22$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.OrderHistorySelected) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD47.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.S3((PhotoOrderHistory) obj, (A8.S.OrderHistorySelected) obj2);
            }
        }, 2, null);
        final androidx.lifecycle.r rVar21 = new androidx.lifecycle.r();
        final p002ab.t<p066w8.a> tVarD48 = dispatcher.d();
        rVar21.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.CheckoutRequestedForCD) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD48.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.N3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.c2((PhotoOrderCheckoutResponse) obj, (A8.S.CheckoutRequestedForCD) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.d2(rVar21, (PhotoOrderCheckoutResponse) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD49 = dispatcher.d();
        rVar21.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.CheckoutRequestedForDL) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD49.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.P3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.e2((PhotoOrderCheckoutResponse) obj, (A8.S.CheckoutRequestedForDL) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Q3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.f2(rVar21, (PhotoOrderCheckoutResponse) obj);
            }
        }));
        final p002ab.t<p066w8.a> tVarD50 = dispatcher.d();
        rVar21.q(U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$3

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$3$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$checkoutResponse$lambda$150$$inlined$subscribe$3$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C0238i) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD50.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.R3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.g2((A8.S.C0238i) obj, (A8.S.C0238i) obj2);
            }
        }, 2, null), new PhotoScreenStore$sam$androidx_lifecycle_Observer$0(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.S3
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.h2(rVar21, (A8.S.C0238i) obj);
            }
        }));
        this.checkoutResponse = rVar21;
        final p002ab.t<p066w8.a> tVarD51 = dispatcher.d();
        this.storeOrderPaymentInformation = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$23

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$23$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$23$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$23$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.OrderPaymentInformationStored) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD51.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.T3
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.O4((PhotoOrderPaymentInformation) obj, (A8.S.OrderPaymentInformationStored) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD52 = dispatcher.d();
        this.isReorderConfirmChanged = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$24

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$24$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$24$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$24$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.ReorderConfirmChanged) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD52.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.h4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhotoScreenStore.H3((Boolean) obj, (A8.S.ReorderConfirmChanged) obj2));
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD53 = dispatcher.d();
        this.isPhotoRegistPendingPaymentSucceeded = U7.C.c(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$25

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$25$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$25$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$25$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.O) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD53.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, bool, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.s4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhotoScreenStore.F3((Boolean) obj, (A8.S.O) obj2));
            }
        });
        final p002ab.t<p066w8.a> tVarD54 = dispatcher.d();
        this.photoPendingOrderUniqueId = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$26

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$26$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$26$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$26$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoPendingPaymentGot) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD54.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.D4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.Y3((String) obj, (A8.S.PhotoPendingPaymentGot) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD55 = dispatcher.d();
        this.photoPurchaseInfoResponse = U7.C.d(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$27

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$27$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$27$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$27$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoPurchaseInfoRequested) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD55.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.O4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.Z3((G7.v) obj, (A8.S.PhotoPurchaseInfoRequested) obj2);
            }
        }, 2, null);
        final jp.tokyodisneyresort.portalapp.utils.G0 g0 = new jp.tokyodisneyresort.portalapp.utils.G0(this);
        final p002ab.t<p066w8.a> tVarD56 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$downloadPhotoList$lambda$158$$inlined$subscribe$1

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$downloadPhotoList$lambda$158$$inlined$subscribe$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$downloadPhotoList$lambda$158$$inlined$subscribe$1$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$downloadPhotoList$lambda$158$$inlined$subscribe$1$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.DownloadPhotoListSet) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD56.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.Z4
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.n2(g0, (A8.S.DownloadPhotoListSet) obj);
            }
        });
        final p002ab.t<p066w8.a> tVarD57 = dispatcher.d();
        g0.s(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$downloadPhotoList$lambda$158$$inlined$subscribe$2

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$downloadPhotoList$lambda$158$$inlined$subscribe$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$downloadPhotoList$lambda$158$$inlined$subscribe$2$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$downloadPhotoList$lambda$158$$inlined$subscribe$2$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.C0245p) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD57.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.k5
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoScreenStore.o2(g0, (A8.S.C0245p) obj);
            }
        });
        this.downloadPhotoList = g0;
        final p002ab.t<p066w8.a> tVarD58 = dispatcher.d();
        this.determinedQrCodeData = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$28

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$28$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$28$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$28$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.QrCodeDetermined) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD58.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.v5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return PhotoScreenStore.k2((p079za.q) obj, (A8.S.QrCodeDetermined) obj2);
            }
        }, 2, null);
        final p002ab.t<p066w8.a> tVarD59 = dispatcher.d();
        this.addPhotoKeyFlg = U7.C.b(new p002ab.d<Object>() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$29

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$29$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class AnonymousClass2<T> implements p002ab.e {
                final /* synthetic */ p002ab.e a;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$29$2$1, reason: invalid class name */
                @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$special$$inlined$subscribe$29$2", f = "PhotoScreenStore.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class AnonymousClass1 extends p032kotlin.coroutines.jvm.internal.d {
                    /* synthetic */ Object j;
                    int k;

                    public AnonymousClass1(Ca.e eVar) {
                        super(eVar);
                    }

                    @Override // p032kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.j = obj;
                        this.k |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(p002ab.e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p002ab.e
                public final Object emit(Object obj, Ca.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    if (eVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) eVar;
                        int i = anonymousClass1.k;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.k = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(eVar);
                    }
                    Object obj2 = anonymousClass1.j;
                    Object objF = Da.b.f();
                    int i2 = anonymousClass1.k;
                    if (i2 == 0) {
                        p079za.s.b(obj2);
                        p002ab.e eVar2 = this.a;
                        if (obj instanceof A8.S.PhotoKeyAdded) {
                            anonymousClass1.k = 1;
                            if (eVar2.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p079za.s.b(obj2);
                    }
                    return p079za.G.a;
                }
            }

            @Override // p002ab.d
            public Object collect(p002ab.e<? super Object> eVar, Ca.e eVar2) {
                Object objCollect = tVarD59.collect(new AnonymousClass2(eVar), eVar2);
                return objCollect == Da.b.f() ? objCollect : p079za.G.a;
            }
        }, this, null, new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.G5
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhotoScreenStore.H1((Boolean) obj, (A8.S.PhotoKeyAdded) obj2));
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f8.i A3(f8.i iVar, A8.S.InstantAddressInfoApplied action) {
        C1346t.f(action, "action");
        return action.getAddressInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G A4(androidx.lifecycle.r rVar, PhotoDeliveryTimeBand photoDeliveryTimeBand) {
        rVar.p(photoDeliveryTimeBand);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G B3(androidx.lifecycle.r rVar, f8.i iVar) {
        rVar.p(iVar);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoPaymentMethodEnum B4(PhotoPaymentMethodEnum photoPaymentMethodEnum, A8.S.PaymentMethodSelected action) {
        C1346t.f(action, "action");
        return action.getPaymentMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.C0248t C3(A8.S.C0248t c0248t, A8.S.C0248t action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G C4(androidx.lifecycle.r rVar, PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        rVar.p(photoPaymentMethodEnum);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G D3(androidx.lifecycle.r rVar, A8.S.C0248t c0248t) {
        rVar.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.C0253y D4(A8.S.C0253y c0253y, A8.S.C0253y action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G E4(androidx.lifecycle.r rVar, A8.S.C0253y c0253y) {
        rVar.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F3(Boolean bool, A8.S.O o) {
        C1346t.f(o, "<unused var>");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List F4(List list, A8.S.PhotoRequested action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G G4(androidx.lifecycle.r rVar, List list) {
        PhotoItem photoItem;
        Set setR0;
        List listK = (List) rVar.e();
        if (listK == null) {
            listK = C1321q.k();
        }
        List<PhotoItem> listC1 = (list == null || (setR0 = C1321q.r0(list, listK)) == null) ? null : C1321q.c1(setR0);
        if (listC1 != null) {
            for (PhotoItem photoItem2 : listC1) {
                Iterator it = listK.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    photoItem = (PhotoItem) it.next();
                } while (!C1346t.a(photoItem, photoItem2));
                photoItem2.B(photoItem.q());
            }
        }
        rVar.p(listC1);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H1(Boolean bool, A8.S.PhotoKeyAdded action) {
        C1346t.f(action, "action");
        return action.getAddKeySuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H3(Boolean bool, A8.S.ReorderConfirmChanged action) {
        C1346t.f(action, "action");
        return action.getIsReorder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List H4(androidx.lifecycle.r rVar, List list, A8.S.PhotoCheckStateChanged action) {
        List listF0;
        C1346t.f(action, "action");
        List listK = (List) rVar.e();
        if (listK == null) {
            listK = C1321q.k();
        }
        List<PhotoItem> listA = action.a();
        if (action.getIsChecked()) {
            listF0 = C1321q.J0(listK, listA);
        } else {
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                ((PhotoItem) it.next()).B(false);
            }
            listF0 = C1321q.F0(listK, listA);
        }
        return C1321q.b0(listF0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoAddressResponse I1(PhotoAddressResponse photoAddressResponse, A8.S.AddressRequested action) {
        C1346t.f(action, "action");
        return action.getAddressResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List I3(PhotoOrderResponse orderResponse) {
        C1346t.f(orderResponse, "orderResponse");
        return C1321q.T0(C1321q.c1(orderResponse.Zm()), new Comparator() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$orderHistories$lambda$142$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(((PhotoOrderHistory) t2).fn(), ((PhotoOrderHistory) t).fn());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G I4(androidx.lifecycle.r rVar, List list) {
        rVar.p(list);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoOrderAuthorizeResponse J1(PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse, A8.S.AuthorizeRequested action) {
        C1346t.f(action, "action");
        return action.getOrderAuthorizeResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J3(androidx.lifecycle.r rVar, PhotoMasterResponse photoMasterResponse) {
        io.realm.W wAn;
        rVar.p((photoMasterResponse == null || (wAn = photoMasterResponse.an()) == null) ? null : C1321q.T0(wAn, new Comparator() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$paymentConvenienceStores$lambda$125$lambda$124$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(Integer.valueOf(((PhotoPaymentConvenienceStore) t).bn()), Integer.valueOf(((PhotoPaymentConvenienceStore) t2).bn()));
            }
        }));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G J4(androidx.lifecycle.r rVar, Boolean bool) {
        List list = (List) rVar.e();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((PhotoItem) it.next()).B(false);
            }
        }
        if (C1346t.a(bool, Boolean.FALSE)) {
            rVar.p(C1321q.k());
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K1(androidx.lifecycle.r rVar, PhotoOrderAuthorizeResponse photoOrderAuthorizeResponse) {
        rVar.p(photoOrderAuthorizeResponse);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K3(androidx.lifecycle.r rVar, List list) {
        S9.R0 r0;
        if (list == null || !(!list.isEmpty())) {
            r0 = S9.R0.EMPTY;
        } else {
            r0 = rVar.e() == S9.R0.EMPTY ? S9.R0.PURCHASE : (S9.R0) rVar.e();
        }
        rVar.p(r0);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G K4(p079za.G g, A8.S.D d) {
        C1346t.f(d, "<unused var>");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.C0232c L1(A8.S.C0232c c0232c, A8.S.C0232c action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S9.R0 L3(S9.R0 r0, A8.S.PhotoListTypeChanged action) {
        C1346t.f(action, "action");
        return action.getType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G L4(androidx.lifecycle.r rVar, p079za.G g) {
        List list = (List) rVar.e();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((PhotoItem) it.next()).B(true);
            }
        } else {
            list = null;
        }
        rVar.p(list);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G M1(androidx.lifecycle.r rVar, A8.S.C0232c c0232c) {
        rVar.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G M3(androidx.lifecycle.r rVar, S9.R0 r0) {
        rVar.p(r0);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G M4(androidx.lifecycle.r rVar, f8.i iVar) {
        if (iVar != null) {
            rVar.p(iVar);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f8.i N1(f8.i iVar, A8.S.UserInfoRequested action) {
        C1346t.f(action, "action");
        return action.getAddressInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.J N3(A8.S.J j, A8.S.J action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G N4(PhotoScreenStore photoScreenStore, androidx.lifecycle.r rVar, f8.i iVar) {
        if (photoScreenStore.instantShippingAddressInfo.e() == null) {
            rVar.p(iVar);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoCareerCharSet O1(PhotoScreenStore photoScreenStore, PhotoPaymentMethodEnum photoPaymentMethodEnum) {
        PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) photoScreenStore.photoMaster.e();
        Object obj = null;
        io.realm.W wBn = photoMasterResponse != null ? photoMasterResponse.bn() : null;
        int i = photoPaymentMethodEnum == null ? -1 : WhenMappings.a[photoPaymentMethodEnum.ordinal()];
        if (i == 1) {
            if (wBn == null) {
                return null;
            }
            for (Object obj2 : wBn) {
                if (((PhotoCareerCharSet) obj2).Zm() == O7.T.b) {
                    obj = obj2;
                    break;
                }
            }
            return (PhotoCareerCharSet) obj;
        }
        if (i == 2) {
            if (wBn == null) {
                return null;
            }
            for (Object obj3 : wBn) {
                if (((PhotoCareerCharSet) obj3).Zm() == O7.T.d) {
                    obj = obj3;
                    break;
                }
            }
            return (PhotoCareerCharSet) obj;
        }
        if (i != 3 || wBn == null) {
            return null;
        }
        for (Object obj4 : wBn) {
            if (((PhotoCareerCharSet) obj4).Zm() == O7.T.c) {
                obj = obj4;
                break;
            }
        }
        return (PhotoCareerCharSet) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G O3(androidx.lifecycle.r rVar, A8.S.J j) {
        rVar.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoOrderPaymentInformation O4(PhotoOrderPaymentInformation photoOrderPaymentInformation, A8.S.OrderPaymentInformationStored action) {
        C1346t.f(action, "action");
        return action.getOrderPaymentInformation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G P1(androidx.lifecycle.r rVar, PhotoMasterResponse photoMasterResponse) {
        io.realm.W wCn;
        Object next;
        String strAn = null;
        if (photoMasterResponse != null && (wCn = photoMasterResponse.cn()) != null) {
            Iterator it = wCn.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((PhotoProduct) next).Zm() != O7.U.b);
            PhotoProduct photoProduct = (PhotoProduct) next;
            if (photoProduct != null) {
                strAn = photoProduct.an();
            }
        }
        rVar.p(strAn);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.PhotoMasterRequested P3(A8.S.PhotoMasterRequested photoMasterRequested, A8.S.PhotoMasterRequested action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S9.Q0 P4(S9.Q0 q0, A8.S.ThumbnailTypeChanged action) {
        C1346t.f(action, "action");
        return action.getThumbnailType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q1(androidx.lifecycle.r rVar, Integer num, A8.S.CdProductSetAdded action) {
        C1346t.f(action, "action");
        Integer num2 = (Integer) rVar.e();
        return (num2 != null ? num2.intValue() : 0) + action.getAddValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Q3(androidx.lifecycle.r rVar, A8.S.PhotoMasterRequested photoMasterRequested) {
        rVar.p(photoMasterRequested != null ? photoMasterRequested.getPhotoMaster() : null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G7.O Q4(G7.O o, A8.S.UserInfoRequested action) {
        C1346t.f(action, "action");
        return action.getUserInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G R1(androidx.lifecycle.r rVar, Integer num) {
        rVar.p(num);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O7.U R3(O7.U u, A8.S.PhotoCategoryChanged action) {
        C1346t.f(action, "action");
        return action.getPhotoCategory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int S1(Integer num, A8.S.CdProductSetChanged action) {
        C1346t.f(action, "action");
        return action.getQuantity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoOrderHistory S3(PhotoOrderHistory photoOrderHistory, A8.S.OrderHistorySelected action) {
        C1346t.f(action, "action");
        return action.getPhotoOrderHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G T1(androidx.lifecycle.r rVar, Integer num) {
        rVar.p(num);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoOrderResponse T3(PhotoOrderResponse photoOrderResponse, A8.S.OrderHistoryRequested action) {
        C1346t.f(action, "action");
        return action.getPhotoOrderResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G U1(PhotoScreenStore photoScreenStore, androidx.lifecycle.r rVar, PhotoMasterResponse photoMasterResponse) {
        io.realm.W wCn;
        Object obj;
        Object next;
        io.realm.W wCn2;
        Object next2;
        List list = (List) photoScreenStore.selectedPhotos.e();
        if (list == null) {
            return p079za.G.a;
        }
        int size = list.size();
        if (photoMasterResponse != null && (wCn = photoMasterResponse.cn()) != null) {
            Iterator it = wCn.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((PhotoProduct) next).Zm() != O7.U.b);
            PhotoProduct photoProduct = (PhotoProduct) next;
            if (photoProduct != null && (wCn2 = photoProduct.cn()) != null) {
                Iterator it2 = wCn2.iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        int iBn = ((PhotoPrice) next2).bn();
                        do {
                            Object next3 = it2.next();
                            int iBn2 = ((PhotoPrice) next3).bn();
                            if (iBn < iBn2) {
                                next2 = next3;
                                iBn = iBn2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next2 = null;
                }
                PhotoPrice photoPrice = (PhotoPrice) next2;
                if (photoPrice == null) {
                    return p079za.G.a;
                }
                int iBn3 = size % photoPrice.bn();
                for (Object obj2 : wCn2) {
                    PhotoPrice photoPrice2 = (PhotoPrice) obj2;
                    int iCn = photoPrice2.cn();
                    if (iBn3 <= photoPrice2.bn() && iCn <= iBn3) {
                        obj = obj2;
                        break;
                    }
                }
                PhotoPrice photoPrice3 = (PhotoPrice) obj;
                if (photoPrice3 == null) {
                    return p079za.G.a;
                }
                rVar.p(Integer.valueOf(photoPrice3.bn() - iBn3));
                return p079za.G.a;
            }
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.C0252x U3(A8.S.C0252x c0252x, A8.S.C0252x action) {
        C1346t.f(action, "action");
        return action;
    }

    private static final int V1(PhotoScreenStore photoScreenStore, int i) {
        io.realm.W wCn;
        Object obj;
        Object next;
        io.realm.W wCn2;
        Object next2;
        PhotoMasterResponse photoMasterResponse = (PhotoMasterResponse) photoScreenStore.photoMaster.e();
        if (photoMasterResponse != null && (wCn = photoMasterResponse.cn()) != null) {
            Iterator it = wCn.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((PhotoProduct) next).Zm() != O7.U.b);
            PhotoProduct photoProduct = (PhotoProduct) next;
            if (photoProduct != null && (wCn2 = photoProduct.cn()) != null) {
                List list = (List) photoScreenStore.selectedPhotos.e();
                int size = list != null ? list.size() : 0;
                Iterator it2 = wCn2.iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        int iBn = ((PhotoPrice) next2).bn();
                        do {
                            Object next3 = it2.next();
                            int iBn2 = ((PhotoPrice) next3).bn();
                            if (iBn < iBn2) {
                                next2 = next3;
                                iBn = iBn2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next2 = null;
                }
                PhotoPrice photoPrice = (PhotoPrice) next2;
                if (photoPrice == null) {
                    return 0;
                }
                int iZm = photoPrice.Zm();
                int iBn3 = photoPrice.bn();
                int i2 = size / iBn3;
                int i3 = size % iBn3;
                for (Object obj2 : wCn2) {
                    PhotoPrice photoPrice2 = (PhotoPrice) obj2;
                    int iCn = photoPrice2.cn();
                    if (i3 <= photoPrice2.bn() && iCn <= i3) {
                        obj = obj2;
                        break;
                    }
                }
                PhotoPrice photoPrice3 = (PhotoPrice) obj;
                return ((i2 * iZm) + (photoPrice3 != null ? photoPrice3.Zm() : 0)) * i;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G V3(androidx.lifecycle.r rVar, A8.S.C0252x c0252x) {
        rVar.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G W1(androidx.lifecycle.r rVar, p032kotlin.jvm.internal.M m, PhotoScreenStore photoScreenStore, PhotoMasterResponse photoMasterResponse) {
        rVar.p(Integer.valueOf(V1(photoScreenStore, m.a)));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoOrderRegistResponse W3(PhotoOrderRegistResponse photoOrderRegistResponse, A8.S.PhotoOrderRegisterRequested action) {
        C1346t.f(action, "action");
        return action.getPhotoOrderRegistResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X1(p032kotlin.jvm.internal.M m, androidx.lifecycle.r rVar, PhotoScreenStore photoScreenStore, Integer num) {
        int iIntValue = num != null ? num.intValue() : m.a;
        m.a = iIntValue;
        rVar.p(Integer.valueOf(V1(photoScreenStore, iIntValue)));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X3(androidx.lifecycle.r rVar, PhotoOrderRegistResponse photoOrderRegistResponse) {
        rVar.p(photoOrderRegistResponse);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoOrderCheckoutAuthorizeResponse Y1(PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse, A8.S.CheckoutAuthorizedRequested action) {
        C1346t.f(action, "action");
        return action.getOrderCheckoutAuthorizeResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Y3(String str, A8.S.PhotoPendingPaymentGot action) {
        C1346t.f(action, "action");
        return action.getOrderUniqueId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Z1(androidx.lifecycle.r rVar, PhotoOrderCheckoutAuthorizeResponse photoOrderCheckoutAuthorizeResponse) {
        rVar.p(photoOrderCheckoutAuthorizeResponse);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G7.v Z3(G7.v vVar, A8.S.PhotoPurchaseInfoRequested action) {
        C1346t.f(action, "action");
        return action.getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.C0238i a2(A8.S.C0238i c0238i, A8.S.C0238i action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G7.x a4(G7.x xVar, A8.S.RideShotDecided action) {
        C1346t.f(action, "action");
        return action.getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b2(androidx.lifecycle.r rVar, A8.S.C0238i c0238i) {
        rVar.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b4(Boolean bool, A8.S.Q q) {
        C1346t.f(q, "<unused var>");
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoOrderCheckoutResponse c2(PhotoOrderCheckoutResponse photoOrderCheckoutResponse, A8.S.CheckoutRequestedForCD action) {
        C1346t.f(action, "action");
        return action.getOrderCheckoutResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c4(List list, A8.S.PhotoRequested action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d2(androidx.lifecycle.r rVar, PhotoOrderCheckoutResponse photoOrderCheckoutResponse) {
        rVar.p(photoOrderCheckoutResponse);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G d4(androidx.lifecycle.r rVar, List list) {
        rVar.p(list);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoOrderCheckoutResponse e2(PhotoOrderCheckoutResponse photoOrderCheckoutResponse, A8.S.CheckoutRequestedForDL action) {
        C1346t.f(action, "action");
        return action.getOrderCheckoutResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.C e4(A8.S.C c, A8.S.C action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G f2(androidx.lifecycle.r rVar, PhotoOrderCheckoutResponse photoOrderCheckoutResponse) {
        rVar.p(photoOrderCheckoutResponse);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G f4(androidx.lifecycle.r rVar, A8.S.C c) {
        rVar.p(C1321q.k());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.C0238i g2(A8.S.C0238i c0238i, A8.S.C0238i action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g4(List photos) {
        C1346t.f(photos, "photos");
        ArrayList arrayList = new ArrayList();
        for (Object obj : photos) {
            if (((PhotoItem) obj).getExpiration()) {
                arrayList.add(obj);
            }
        }
        List listT0 = C1321q.T0(arrayList, new Comparator() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$purchasablePhotos$lambda$12$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(Long.valueOf(-((PhotoItem) t).getShootingDateTime().getTime()), Long.valueOf(-((PhotoItem) t2).getShootingDateTime().getTime()));
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : listT0) {
            PhotoItem photoItem = (PhotoItem) obj2;
            String str = C1940p.j(photoItem.getShootingDateTime()).getTime() + photoItem.getFacilityName();
            Object arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            C1321q.B(arrayList3, (Iterable) ((Map.Entry) it.next()).getValue());
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G h2(androidx.lifecycle.r rVar, A8.S.C0238i c0238i) {
        rVar.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h4(Boolean bool, A8.S.PurchasedPhotoDownloadRequired action) {
        C1346t.f(action, "action");
        return action.getIsRequired();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreditCardResponse i2(CreditCardResponse creditCardResponse, A8.S.CreditCardRequested action) {
        C1346t.f(action, "action");
        return action.getCreditCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p058ta.d i4(p058ta.d dVar, A8.S.PhotoKeyUpdated action) {
        C1346t.f(action, "action");
        return action.getResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G j2(androidx.lifecycle.r rVar, PhotoMasterResponse photoMasterResponse) {
        io.realm.W wZm;
        rVar.p((photoMasterResponse == null || (wZm = photoMasterResponse.Zm()) == null) ? null : C1321q.T0(wZm, new Comparator() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore$deliveryTimeBands$lambda$121$lambda$120$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d(Integer.valueOf(((PhotoDeliveryTimeBand) t).bn()), Integer.valueOf(((PhotoDeliveryTimeBand) t2).bn()));
            }
        }));
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Exception j4(Exception exc, A8.S.PhotoRequested action) {
        C1346t.f(action, "action");
        return action.getRequestPhotosException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q k2(p079za.q qVar, A8.S.QrCodeDetermined action) {
        C1346t.f(action, "action");
        return action.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Exception k4(Exception exc, A8.S.PhotoRequested action) {
        C1346t.f(action, "action");
        return action.getRequestRideShotConfirmException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData l2(PhotoDownloadProcess it) {
        C1346t.f(it, "it");
        return it.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l4(String str, A8.S.RestoreRideShotDecided action) {
        C1346t.f(action, "action");
        return action.getRidePhotoNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData m2(PhotoDownloadProcess it) {
        C1346t.f(it, "it");
        return it.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G7.w m4(G7.w wVar, A8.S.RideShotAutoRestorePhotos action) {
        C1346t.f(action, "action");
        return action.getPhotoRideConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G n2(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.S.DownloadPhotoListSet it) {
        C1346t.f(it, "it");
        g0.p(it.a());
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n4(Boolean bool, A8.S.RideShotDecided action) {
        C1346t.f(action, "action");
        return action.getIsOk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G o2(jp.tokyodisneyresort.portalapp.utils.G0 g0, A8.S.C0245p it) {
        C1346t.f(it, "it");
        g0.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o4(List list, A8.S.PhotoRequested action) {
        C1346t.f(action, "action");
        return action.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G p2(PhotoScreenStore photoScreenStore, androidx.lifecycle.r rVar, PhotoMasterResponse photoMasterResponse) {
        io.realm.W wCn;
        Object next;
        io.realm.W wCn2;
        List list = (List) photoScreenStore.selectedPhotos.e();
        int size = list != null ? list.size() : 0;
        Object obj = null;
        if (photoMasterResponse != null && (wCn = photoMasterResponse.cn()) != null) {
            Iterator it = wCn.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((PhotoProduct) next).Zm() != O7.U.c);
            PhotoProduct photoProduct = (PhotoProduct) next;
            if (photoProduct != null && (wCn2 = photoProduct.cn()) != null) {
                for (Object obj2 : wCn2) {
                    PhotoPrice photoPrice = (PhotoPrice) obj2;
                    int iCn = photoPrice.cn();
                    if (size <= photoPrice.bn() && iCn <= size) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (PhotoPrice) obj;
            }
        }
        rVar.p(obj);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G p4(androidx.lifecycle.r rVar, List list) {
        if (list == null || list.isEmpty()) {
            list = null;
        }
        rVar.p(list);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoDownloadProcess q2(PhotoDownloadProcess photoDownloadProcess, A8.S.PhotoDownloaded action) {
        C1346t.f(action, "action");
        return action.getProcess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q4(String str, A8.S.RideShotDecided action) {
        C1346t.f(action, "action");
        return action.getPhoto().getRidePhotoNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r2(PhotoPrice photoPrice) {
        if (photoPrice != null) {
            return photoPrice.Zm();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G r4(androidx.lifecycle.r rVar, String str) {
        ArrayList arrayList;
        if (str != null) {
            List list = (List) rVar.e();
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!C1346t.a(((PhotoItem) obj).getRidePhotoNumber(), str)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            rVar.p(arrayList);
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s2(List photos) {
        C1346t.f(photos, "photos");
        ArrayList arrayList = new ArrayList();
        for (Object obj : photos) {
            if (C1346t.a(((PhotoItem) obj).getDownloadExpiration(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return C1321q.T0(arrayList, Ba.a.b(new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.V3
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return PhotoScreenStore.t2((PhotoItem) obj2);
            }
        }, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.flux.stores.W3
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return PhotoScreenStore.u2((PhotoItem) obj2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G7.w s4(G7.w wVar, A8.S.RideShotConfirmed action) {
        C1346t.f(action, "action");
        return action.getPhoto();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable t2(PhotoItem it) {
        Date dateJ;
        C1346t.f(it, "it");
        Date downloadOrderDateTime = it.getDownloadOrderDateTime();
        return Long.valueOf(-((downloadOrderDateTime == null || (dateJ = C1940p.j(downloadOrderDateTime)) == null) ? 0L : dateJ.getTime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoPaymentConvenienceStore t4(PhotoPaymentConvenienceStore photoPaymentConvenienceStore, A8.S.ConvenienceStoreSelected action) {
        C1346t.f(action, "action");
        return action.getConvenienceStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable u2(PhotoItem it) {
        C1346t.f(it, "it");
        return Long.valueOf(-it.getShootingDateTime().getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G u4(androidx.lifecycle.r rVar, PhotoPaymentConvenienceStore photoPaymentConvenienceStore) {
        rVar.p(photoPaymentConvenienceStore);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v2(PhotoScreenStore photoScreenStore, PhotoPrice photoPrice) {
        List list = (List) photoScreenStore.selectedPhotos.e();
        return (photoPrice != null ? photoPrice.bn() : 0) - (list != null ? list.size() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A8.S.C0239j v4(A8.S.C0239j c0239j, A8.S.C0239j action) {
        C1346t.f(action, "action");
        return action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w2(Boolean bool, A8.S.CreditCardEmailEntered action) {
        C1346t.f(action, "action");
        return action.getEntered();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G w4(androidx.lifecycle.r rVar, A8.S.C0239j c0239j) {
        rVar.p((Object) null);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G7.c x2(G7.c cVar, A8.S.CreditCardEmailRequested action) {
        C1346t.f(action, "action");
        return action.getGetCreditCardEmailResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoDeliveryTimeBand x4(PhotoMasterResponse it) {
        Object next;
        C1346t.f(it, "it");
        Iterator it2 = it.Zm().iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (((PhotoDeliveryTimeBand) next).Zm()) {
                return (PhotoDeliveryTimeBand) next;
            }
        }
        next = null;
        return (PhotoDeliveryTimeBand) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoItem y2(PhotoItem photoItem, A8.S.PhotoFocused action) {
        C1346t.f(action, "action");
        return action.getPhoto();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G y4(androidx.lifecycle.r rVar, PhotoDeliveryTimeBand photoDeliveryTimeBand) {
        rVar.p(photoDeliveryTimeBand);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoDeliveryTimeBand z4(PhotoDeliveryTimeBand photoDeliveryTimeBand, A8.S.DeliveryTimeBandSelected action) {
        C1346t.f(action, "action");
        return action.getDeliveryTimeBand();
    }

    public final LiveData<PhotoAddressResponse> A2() {
        return this.addressResponse;
    }

    public final LiveData<PhotoOrderAuthorizeResponse> B2() {
        return this.authorizeResponse;
    }

    public final LiveData<f8.i> C2() {
        return this.billingAddressInfo;
    }

    public final LiveData<PhotoCareerCharSet> D2() {
        return this.careerCharSet;
    }

    public final LiveData<String> E2() {
        return this.cdImageUrl;
    }

    public final LiveData<Boolean> E3() {
        return this.isPhotoRegistPendingPaymentSucceeded;
    }

    public final LiveData<Integer> F2() {
        return this.cdProductSetCount;
    }

    public final LiveData<Integer> G2() {
        return this.cdSamePriceRemainingCount;
    }

    public final LiveData<Boolean> G3() {
        return this.isReorderConfirmChanged;
    }

    public final LiveData<Integer> H2() {
        return this.cdSumPrice;
    }

    public final LiveData<PhotoOrderCheckoutAuthorizeResponse> I2() {
        return this.checkoutAuthorizeResponse;
    }

    public final LiveData<PhotoOrderCheckoutResponse> J2() {
        return this.checkoutResponse;
    }

    public final LiveData<CreditCardResponse> K2() {
        return this.creditCardInfo;
    }

    public final LiveData<List<PhotoDeliveryTimeBand>> L2() {
        return this.deliveryTimeBands;
    }

    public final LiveData<p079za.q<G7.t, String>> M2() {
        return this.determinedQrCodeData;
    }

    public final LiveData<Integer> N2() {
        return this.downloadCompleteCount;
    }

    public final LiveData<Exception> O2() {
        return this.downloadError;
    }

    public final LiveData<List<PhotoItem>> P2() {
        return this.downloadPhotoList;
    }

    public final LiveData<Integer> Q2() {
        return this.downloadSumPrice;
    }

    public final LiveData<List<PhotoItem>> R2() {
        return this.downloadablePhotos;
    }

    public final LiveData<Integer> S2() {
        return this.downloadableSizeSamePrice;
    }

    public final LiveData<Boolean> T2() {
        return this.emailAddressEntered;
    }

    public final LiveData<G7.c> U2() {
        return this.emailAddressResponse;
    }

    public final LiveData<PhotoItem> V2() {
        return this.focusedPhoto;
    }

    public final LiveData<List<PhotoOrderHistory>> W2() {
        return this.orderHistories;
    }

    public final LiveData<List<PhotoPaymentConvenienceStore>> X2() {
        return this.paymentConvenienceStores;
    }

    public final LiveData<S9.R0> Y2() {
        return this.photoListType;
    }

    public final LiveData<PhotoMasterResponse> Z2() {
        return this.photoMaster;
    }

    public final LiveData<O7.U> a3() {
        return this.photoOrderCategory;
    }

    public final LiveData<PhotoOrderHistory> b3() {
        return this.photoOrderHistory;
    }

    public final LiveData<PhotoOrderRegistResponse> c3() {
        return this.photoOrderRegistResponse;
    }

    public final LiveData<String> d3() {
        return this.photoPendingOrderUniqueId;
    }

    public final LiveData<G7.v> e3() {
        return this.photoPurchaseInfoResponse;
    }

    public final LiveData<G7.x> f3() {
        return this.photoRideDecideResponse;
    }

    public final LiveData<Boolean> g3() {
        return this.photoSelectMode;
    }

    public final LiveData<List<PhotoItem>> h3() {
        return this.photos;
    }

    public final LiveData<List<PhotoItem>> i3() {
        return this.purchasablePhotos;
    }

    public final LiveData<Boolean> j3() {
        return this.purchasedPhotoDownloadRequired;
    }

    public final LiveData<p058ta.d> k3() {
        return this.requestPhotoKeyResultEnum;
    }

    public final LiveData<Exception> l3() {
        return this.requestPhotosException;
    }

    public final LiveData<Exception> m3() {
        return this.requestRideShotConfirmException;
    }

    public final LiveData<String> n3() {
        return this.restoreRideShotDecided;
    }

    public final LiveData<G7.w> o3() {
        return this.rideShotAutoRestorePhotos;
    }

    public final LiveData<Boolean> p3() {
        return this.rideShotDecided;
    }

    public final LiveData<List<PhotoItem>> q3() {
        return this.rideShotPhotos;
    }

    public final LiveData<G7.w> r3() {
        return this.scannedRideShotPhoto;
    }

    public final LiveData<PhotoPaymentConvenienceStore> s3() {
        return this.selectedConvenienceStore;
    }

    public final LiveData<PhotoDeliveryTimeBand> t3() {
        return this.selectedDeliveryTimeBand;
    }

    public final LiveData<PhotoPaymentMethodEnum> u3() {
        return this.selectedPaymentMethod;
    }

    public final LiveData<List<PhotoItem>> v3() {
        return this.selectedPhotos;
    }

    public final LiveData<f8.i> w3() {
        return this.shippingAddressInfo;
    }

    public final LiveData<PhotoOrderPaymentInformation> x3() {
        return this.storeOrderPaymentInformation;
    }

    public final LiveData<S9.Q0> y3() {
        return this.thumbnailType;
    }

    public final LiveData<Boolean> z2() {
        return this.addPhotoKeyFlg;
    }

    public final LiveData<G7.O> z3() {
        return this.userInfo;
    }
}
