package D8;

import O7.K0;
import P9.PhotoPendingPurchaseData;
import android.os.Bundle;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;
import p070x8.NoticeSmartKeyData;

/* JADX INFO: renamed from: D8.A, reason: from toString */
/* JADX INFO: compiled from: MyTabContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\bx\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0003\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0018\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u00106\u001a\u00020\u0018\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010A\u001a\u00020\u00182\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bC\u0010GR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010I\u001a\u0004\b[\u0010K\"\u0004\b\\\u0010MR(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010I\u001a\u0004\b^\u0010K\"\u0004\b_\u0010MR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010I\u001a\u0004\ba\u0010K\"\u0004\bb\u0010MR6\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bH\u0010k\"\u0004\bl\u0010mR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010I\u001a\u0004\b`\u0010K\"\u0004\bo\u0010MR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010>\"\u0004\bs\u0010tR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010X\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\"\u0010\u001a\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bz\u0010X\u001a\u0004\b{\u0010w\"\u0004\b|\u0010yR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010I\u001a\u0004\b}\u0010K\"\u0004\b~\u0010MR$\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\bE\u0010\u007f\u001a\u0004\bn\u0010<\"\u0006\b\u0080\u0001\u0010\u0081\u0001R%\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010X\u001a\u0005\b\u0083\u0001\u0010w\"\u0005\b\u0084\u0001\u0010yR&\u0010!\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\br\u0010\u0085\u0001\u001a\u0005\bp\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R(\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bJ\u0010\u0089\u0001\u001a\u0005\bc\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R)\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b[\u0010\u008d\u0001\u001a\u0006\b\u0082\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R)\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\bV\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R)\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b}\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R(\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0005\bT\u0010\u009d\u0001\"\u0005\bq\u0010\u009e\u0001R(\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b^\u0010\u009f\u0001\u001a\u0005\bu\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R)\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b\u0097\u0001\u0010£\u0001\u001a\u0005\bN\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R(\u00100\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bP\u0010£\u0001\u001a\u0005\b]\u0010¤\u0001\"\u0006\b§\u0001\u0010¦\u0001R)\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\ba\u0010¨\u0001\u001a\u0006\b\u009b\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R)\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010¬\u0001\u001a\u0005\bz\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R'\u00105\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b°\u0001\u0010\u007f\u001a\u0004\bi\u0010<\"\u0006\b±\u0001\u0010\u0081\u0001R$\u00106\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b{\u0010X\u001a\u0005\b°\u0001\u0010w\"\u0005\b²\u0001\u0010yR(\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\bv\u0010³\u0001\u001a\u0005\bZ\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001¨\u0006·\u0001"}, d2 = {"LD8/A;", "Lw8/j;", "Lw8/t;", "requestStatus", "", "LP7/e;", "reservationList", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "Ljava/util/Date;", "selectedDate", "selectableUseDateList", "Lta/l;", "ticketDeleteTypes", "LO7/K0;", "ticketSpecificCategories", "Lza/q;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "registeredTicketInfo", "LB8/a;", "actionsError", "newReservations", "", "reservationAddPosition", "", "isReservationExisted", "isNeededTicketNotice", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeyList", "", "photoImageUrl", "isShowPhotoNewBadge", "Lta/d;", "photoKeyRequestResult", "Lx8/V2;", "noticeSmartKeyDataList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservation", "Landroid/os/Bundle;", "tvc2Data", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "ticketEntryHistories", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "fastPassEntitlement", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "photoNews", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "experienceShareGroup", "invitedExperienceShareGroup", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "spotlightResponse", "LP9/i;", "photoPendingPurchaseData", "pendingPurchaseToken", "isEnabledRadioNodeOptIn", "LU7/o;", "fastPassNonStandardInfo", "<init>", "(Lw8/t;Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;Ljava/util/Date;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lza/q;LB8/a;Ljava/util/List;IZZLjava/util/List;Ljava/lang/String;ZLta/d;Lx8/V2;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;Landroid/os/Bundle;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;LP9/i;Ljava/lang/String;ZLU7/o;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/t;", "o", "()Lw8/t;", "(Lw8/t;)V", "b", "Ljava/util/List;", "r", "()Ljava/util/List;", "X", "(Ljava/util/List;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "y", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "f0", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "d", "Ljava/util/Date;", "t", "()Ljava/util/Date;", "Z", "(Ljava/util/Date;)V", "e", "s", "Y", "f", "w", "d0", "g", "z", "g0", "h", "Lza/q;", "n", "()Lza/q;", "T", "(Lza/q;)V", "i", "LB8/a;", "()LB8/a;", "F", "(LB8/a;)V", "j", "M", "k", "I", "q", "V", "(I)V", "l", "D", "()Z", "W", "(Z)V", "m", "C", "L", "u", "b0", "Ljava/lang/String;", "P", "(Ljava/lang/String;)V", "p", "E", "a0", "Lta/d;", "()Lta/d;", "Q", "(Lta/d;)V", "Lx8/V2;", "()Lx8/V2;", "N", "(Lx8/V2;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "U", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;)V", "Landroid/os/Bundle;", "A", "()Landroid/os/Bundle;", "h0", "(Landroid/os/Bundle;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "x", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "e0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;)V", "v", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "R", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "H", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "K", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "c0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;)V", "LP9/i;", "()LP9/i;", "S", "(LP9/i;)V", "B", "O", "G", "LU7/o;", "()LU7/o;", "J", "(LU7/o;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class MyTabContent implements p066w8.j {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private PhotoPendingPurchaseData photoPendingPurchaseData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    private String pendingPurchaseToken;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    private boolean isEnabledRadioNodeOptIn;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    private U7.o fastPassNonStandardInfo;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private List<? extends P7.e> reservationList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private Date selectedDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private List<? extends Date> selectableUseDateList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private List<? extends p058ta.l> ticketDeleteTypes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private List<? extends K0> ticketSpecificCategories;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private p079za.q<? extends Date, ? extends List<? extends TicketInfoV7>> registeredTicketInfo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private B8.a<MyTabContent> actionsError;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private List<? extends P7.e> newReservations;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private int reservationAddPosition;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private boolean isReservationExisted;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private boolean isNeededTicketNotice;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private List<? extends SmartKeyRealmObject> smartKeyList;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private String photoImageUrl;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private boolean isShowPhotoNewBadge;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private p058ta.d photoKeyRequestResult;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private NoticeSmartKeyData noticeSmartKeyDataList;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private ReservationHistoriesResponseV2 reservation;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private Bundle tvc2Data;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    private GetEntryRequestOfferHistoriesResponseV2 ticketEntryHistories;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    private FastPassEntitlementResponseV6 fastPassEntitlement;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    private PhotoNewImageResponse photoNews;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    private PartyGroup experienceShareGroup;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    private PartyGroup invitedExperienceShareGroup;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    private SpotlightResponse spotlightResponse;

    public MyTabContent() {
        this(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Bundle getTvc2Data() {
        return this.tvc2Data;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getIsEnabledRadioNodeOptIn() {
        return this.isEnabledRadioNodeOptIn;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final boolean getIsNeededTicketNotice() {
        return this.isNeededTicketNotice;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getIsReservationExisted() {
        return this.isReservationExisted;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getIsShowPhotoNewBadge() {
        return this.isShowPhotoNewBadge;
    }

    public final void F(B8.a<MyTabContent> aVar) {
        this.actionsError = aVar;
    }

    public final void G(boolean z) {
        this.isEnabledRadioNodeOptIn = z;
    }

    public final void H(PartyGroup partyGroup) {
        this.experienceShareGroup = partyGroup;
    }

    public final void I(FastPassEntitlementResponseV6 fastPassEntitlementResponseV6) {
        this.fastPassEntitlement = fastPassEntitlementResponseV6;
    }

    public final void J(U7.o oVar) {
        this.fastPassNonStandardInfo = oVar;
    }

    public final void K(PartyGroup partyGroup) {
        this.invitedExperienceShareGroup = partyGroup;
    }

    public final void L(boolean z) {
        this.isNeededTicketNotice = z;
    }

    public final void M(List<? extends P7.e> list) {
        C1346t.f(list, "<set-?>");
        this.newReservations = list;
    }

    public final void N(NoticeSmartKeyData noticeSmartKeyData) {
        this.noticeSmartKeyDataList = noticeSmartKeyData;
    }

    public final void O(String str) {
        this.pendingPurchaseToken = str;
    }

    public final void P(String str) {
        C1346t.f(str, "<set-?>");
        this.photoImageUrl = str;
    }

    public final void Q(p058ta.d dVar) {
        C1346t.f(dVar, "<set-?>");
        this.photoKeyRequestResult = dVar;
    }

    public final void R(PhotoNewImageResponse photoNewImageResponse) {
        this.photoNews = photoNewImageResponse;
    }

    public final void S(PhotoPendingPurchaseData photoPendingPurchaseData) {
        this.photoPendingPurchaseData = photoPendingPurchaseData;
    }

    public final void T(p079za.q<? extends Date, ? extends List<? extends TicketInfoV7>> qVar) {
        this.registeredTicketInfo = qVar;
    }

    public final void U(ReservationHistoriesResponseV2 reservationHistoriesResponseV2) {
        this.reservation = reservationHistoriesResponseV2;
    }

    public final void V(int i) {
        this.reservationAddPosition = i;
    }

    public final void W(boolean z) {
        this.isReservationExisted = z;
    }

    public final void X(List<? extends P7.e> list) {
        C1346t.f(list, "<set-?>");
        this.reservationList = list;
    }

    public final void Y(List<? extends Date> list) {
        C1346t.f(list, "<set-?>");
        this.selectableUseDateList = list;
    }

    public final void Z(Date date) {
        this.selectedDate = date;
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final void a0(boolean z) {
        this.isShowPhotoNewBadge = z;
    }

    public final B8.a<MyTabContent> b() {
        return this.actionsError;
    }

    public final void b0(List<? extends SmartKeyRealmObject> list) {
        C1346t.f(list, "<set-?>");
        this.smartKeyList = list;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PartyGroup getExperienceShareGroup() {
        return this.experienceShareGroup;
    }

    public final void c0(SpotlightResponse spotlightResponse) {
        this.spotlightResponse = spotlightResponse;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final FastPassEntitlementResponseV6 getFastPassEntitlement() {
        return this.fastPassEntitlement;
    }

    public final void d0(List<? extends p058ta.l> list) {
        C1346t.f(list, "<set-?>");
        this.ticketDeleteTypes = list;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final U7.o getFastPassNonStandardInfo() {
        return this.fastPassNonStandardInfo;
    }

    public final void e0(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2) {
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyTabContent)) {
            return false;
        }
        MyTabContent myTabContent = (MyTabContent) other;
        return C1346t.a(this.requestStatus, myTabContent.requestStatus) && C1346t.a(this.reservationList, myTabContent.reservationList) && C1346t.a(this.ticketGroup, myTabContent.ticketGroup) && C1346t.a(this.selectedDate, myTabContent.selectedDate) && C1346t.a(this.selectableUseDateList, myTabContent.selectableUseDateList) && C1346t.a(this.ticketDeleteTypes, myTabContent.ticketDeleteTypes) && C1346t.a(this.ticketSpecificCategories, myTabContent.ticketSpecificCategories) && C1346t.a(this.registeredTicketInfo, myTabContent.registeredTicketInfo) && C1346t.a(this.actionsError, myTabContent.actionsError) && C1346t.a(this.newReservations, myTabContent.newReservations) && this.reservationAddPosition == myTabContent.reservationAddPosition && this.isReservationExisted == myTabContent.isReservationExisted && this.isNeededTicketNotice == myTabContent.isNeededTicketNotice && C1346t.a(this.smartKeyList, myTabContent.smartKeyList) && C1346t.a(this.photoImageUrl, myTabContent.photoImageUrl) && this.isShowPhotoNewBadge == myTabContent.isShowPhotoNewBadge && C1346t.a(this.photoKeyRequestResult, myTabContent.photoKeyRequestResult) && C1346t.a(this.noticeSmartKeyDataList, myTabContent.noticeSmartKeyDataList) && C1346t.a(this.reservation, myTabContent.reservation) && C1346t.a(this.tvc2Data, myTabContent.tvc2Data) && C1346t.a(this.ticketEntryHistories, myTabContent.ticketEntryHistories) && C1346t.a(this.fastPassEntitlement, myTabContent.fastPassEntitlement) && C1346t.a(this.photoNews, myTabContent.photoNews) && C1346t.a(this.experienceShareGroup, myTabContent.experienceShareGroup) && C1346t.a(this.invitedExperienceShareGroup, myTabContent.invitedExperienceShareGroup) && C1346t.a(this.spotlightResponse, myTabContent.spotlightResponse) && C1346t.a(this.photoPendingPurchaseData, myTabContent.photoPendingPurchaseData) && C1346t.a(this.pendingPurchaseToken, myTabContent.pendingPurchaseToken) && this.isEnabledRadioNodeOptIn == myTabContent.isEnabledRadioNodeOptIn && C1346t.a(this.fastPassNonStandardInfo, myTabContent.fastPassNonStandardInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final PartyGroup getInvitedExperienceShareGroup() {
        return this.invitedExperienceShareGroup;
    }

    public final void f0(TicketGroupV3 ticketGroupV3) {
        this.ticketGroup = ticketGroupV3;
    }

    public final List<P7.e> g() {
        return this.newReservations;
    }

    public final void g0(List<? extends K0> list) {
        C1346t.f(list, "<set-?>");
        this.ticketSpecificCategories = list;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final NoticeSmartKeyData getNoticeSmartKeyDataList() {
        return this.noticeSmartKeyDataList;
    }

    public final void h0(Bundle bundle) {
        this.tvc2Data = bundle;
    }

    public int hashCode() {
        int iHashCode = ((this.requestStatus.hashCode() * 31) + this.reservationList.hashCode()) * 31;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        int iHashCode2 = (iHashCode + (ticketGroupV3 == null ? 0 : ticketGroupV3.hashCode())) * 31;
        Date date = this.selectedDate;
        int iHashCode3 = (((((((iHashCode2 + (date == null ? 0 : date.hashCode())) * 31) + this.selectableUseDateList.hashCode()) * 31) + this.ticketDeleteTypes.hashCode()) * 31) + this.ticketSpecificCategories.hashCode()) * 31;
        p079za.q<? extends Date, ? extends List<? extends TicketInfoV7>> qVar = this.registeredTicketInfo;
        int iHashCode4 = (iHashCode3 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        B8.a<MyTabContent> aVar = this.actionsError;
        int iHashCode5 = (((((((((((((((((iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31) + this.newReservations.hashCode()) * 31) + Integer.hashCode(this.reservationAddPosition)) * 31) + Boolean.hashCode(this.isReservationExisted)) * 31) + Boolean.hashCode(this.isNeededTicketNotice)) * 31) + this.smartKeyList.hashCode()) * 31) + this.photoImageUrl.hashCode()) * 31) + Boolean.hashCode(this.isShowPhotoNewBadge)) * 31) + this.photoKeyRequestResult.hashCode()) * 31;
        NoticeSmartKeyData noticeSmartKeyData = this.noticeSmartKeyDataList;
        int iHashCode6 = (iHashCode5 + (noticeSmartKeyData == null ? 0 : noticeSmartKeyData.hashCode())) * 31;
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = this.reservation;
        int iHashCode7 = (iHashCode6 + (reservationHistoriesResponseV2 == null ? 0 : reservationHistoriesResponseV2.hashCode())) * 31;
        Bundle bundle = this.tvc2Data;
        int iHashCode8 = (iHashCode7 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2 = this.ticketEntryHistories;
        int iHashCode9 = (iHashCode8 + (getEntryRequestOfferHistoriesResponseV2 == null ? 0 : getEntryRequestOfferHistoriesResponseV2.hashCode())) * 31;
        FastPassEntitlementResponseV6 fastPassEntitlementResponseV6 = this.fastPassEntitlement;
        int iHashCode10 = (iHashCode9 + (fastPassEntitlementResponseV6 == null ? 0 : fastPassEntitlementResponseV6.hashCode())) * 31;
        PhotoNewImageResponse photoNewImageResponse = this.photoNews;
        int iHashCode11 = (iHashCode10 + (photoNewImageResponse == null ? 0 : photoNewImageResponse.hashCode())) * 31;
        PartyGroup partyGroup = this.experienceShareGroup;
        int iHashCode12 = (iHashCode11 + (partyGroup == null ? 0 : partyGroup.hashCode())) * 31;
        PartyGroup partyGroup2 = this.invitedExperienceShareGroup;
        int iHashCode13 = (iHashCode12 + (partyGroup2 == null ? 0 : partyGroup2.hashCode())) * 31;
        SpotlightResponse spotlightResponse = this.spotlightResponse;
        int iHashCode14 = (iHashCode13 + (spotlightResponse == null ? 0 : spotlightResponse.hashCode())) * 31;
        PhotoPendingPurchaseData photoPendingPurchaseData = this.photoPendingPurchaseData;
        int iHashCode15 = (iHashCode14 + (photoPendingPurchaseData == null ? 0 : photoPendingPurchaseData.hashCode())) * 31;
        String str = this.pendingPurchaseToken;
        int iHashCode16 = (((iHashCode15 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isEnabledRadioNodeOptIn)) * 31;
        U7.o oVar = this.fastPassNonStandardInfo;
        return iHashCode16 + (oVar != null ? oVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPendingPurchaseToken() {
        return this.pendingPurchaseToken;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPhotoImageUrl() {
        return this.photoImageUrl;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final p058ta.d getPhotoKeyRequestResult() {
        return this.photoKeyRequestResult;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final PhotoNewImageResponse getPhotoNews() {
        return this.photoNews;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final PhotoPendingPurchaseData getPhotoPendingPurchaseData() {
        return this.photoPendingPurchaseData;
    }

    public final p079za.q<Date, List<TicketInfoV7>> n() {
        return this.registeredTicketInfo;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ReservationHistoriesResponseV2 getReservation() {
        return this.reservation;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getReservationAddPosition() {
        return this.reservationAddPosition;
    }

    public final List<P7.e> r() {
        return this.reservationList;
    }

    public final List<Date> s() {
        return this.selectableUseDateList;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    public String toString() {
        return "MyTabContent(requestStatus=" + this.requestStatus + ", reservationList=" + this.reservationList + ", ticketGroup=" + this.ticketGroup + ", selectedDate=" + this.selectedDate + ", selectableUseDateList=" + this.selectableUseDateList + ", ticketDeleteTypes=" + this.ticketDeleteTypes + ", ticketSpecificCategories=" + this.ticketSpecificCategories + ", registeredTicketInfo=" + this.registeredTicketInfo + ", actionsError=" + this.actionsError + ", newReservations=" + this.newReservations + ", reservationAddPosition=" + this.reservationAddPosition + ", isReservationExisted=" + this.isReservationExisted + ", isNeededTicketNotice=" + this.isNeededTicketNotice + ", smartKeyList=" + this.smartKeyList + ", photoImageUrl=" + this.photoImageUrl + ", isShowPhotoNewBadge=" + this.isShowPhotoNewBadge + ", photoKeyRequestResult=" + this.photoKeyRequestResult + ", noticeSmartKeyDataList=" + this.noticeSmartKeyDataList + ", reservation=" + this.reservation + ", tvc2Data=" + this.tvc2Data + ", ticketEntryHistories=" + this.ticketEntryHistories + ", fastPassEntitlement=" + this.fastPassEntitlement + ", photoNews=" + this.photoNews + ", experienceShareGroup=" + this.experienceShareGroup + ", invitedExperienceShareGroup=" + this.invitedExperienceShareGroup + ", spotlightResponse=" + this.spotlightResponse + ", photoPendingPurchaseData=" + this.photoPendingPurchaseData + ", pendingPurchaseToken=" + this.pendingPurchaseToken + ", isEnabledRadioNodeOptIn=" + this.isEnabledRadioNodeOptIn + ", fastPassNonStandardInfo=" + this.fastPassNonStandardInfo + ")";
    }

    public final List<SmartKeyRealmObject> u() {
        return this.smartKeyList;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final SpotlightResponse getSpotlightResponse() {
        return this.spotlightResponse;
    }

    public final List<p058ta.l> w() {
        return this.ticketDeleteTypes;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final GetEntryRequestOfferHistoriesResponseV2 getTicketEntryHistories() {
        return this.ticketEntryHistories;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final TicketGroupV3 getTicketGroup() {
        return this.ticketGroup;
    }

    public final List<K0> z() {
        return this.ticketSpecificCategories;
    }

    public MyTabContent(RequestStatus requestStatus, List<? extends P7.e> reservationList, TicketGroupV3 ticketGroupV3, Date date, List<? extends Date> selectableUseDateList, List<? extends p058ta.l> ticketDeleteTypes, List<? extends K0> ticketSpecificCategories, p079za.q<? extends Date, ? extends List<? extends TicketInfoV7>> qVar, B8.a<MyTabContent> aVar, List<? extends P7.e> newReservations, int i, boolean z, boolean z2, List<? extends SmartKeyRealmObject> smartKeyList, String photoImageUrl, boolean z3, p058ta.d photoKeyRequestResult, NoticeSmartKeyData noticeSmartKeyData, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, Bundle bundle, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, PhotoNewImageResponse photoNewImageResponse, PartyGroup partyGroup, PartyGroup partyGroup2, SpotlightResponse spotlightResponse, PhotoPendingPurchaseData photoPendingPurchaseData, String str, boolean z4, U7.o oVar) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(reservationList, "reservationList");
        C1346t.f(selectableUseDateList, "selectableUseDateList");
        C1346t.f(ticketDeleteTypes, "ticketDeleteTypes");
        C1346t.f(ticketSpecificCategories, "ticketSpecificCategories");
        C1346t.f(newReservations, "newReservations");
        C1346t.f(smartKeyList, "smartKeyList");
        C1346t.f(photoImageUrl, "photoImageUrl");
        C1346t.f(photoKeyRequestResult, "photoKeyRequestResult");
        this.requestStatus = requestStatus;
        this.reservationList = reservationList;
        this.ticketGroup = ticketGroupV3;
        this.selectedDate = date;
        this.selectableUseDateList = selectableUseDateList;
        this.ticketDeleteTypes = ticketDeleteTypes;
        this.ticketSpecificCategories = ticketSpecificCategories;
        this.registeredTicketInfo = qVar;
        this.actionsError = aVar;
        this.newReservations = newReservations;
        this.reservationAddPosition = i;
        this.isReservationExisted = z;
        this.isNeededTicketNotice = z2;
        this.smartKeyList = smartKeyList;
        this.photoImageUrl = photoImageUrl;
        this.isShowPhotoNewBadge = z3;
        this.photoKeyRequestResult = photoKeyRequestResult;
        this.noticeSmartKeyDataList = noticeSmartKeyData;
        this.reservation = reservationHistoriesResponseV2;
        this.tvc2Data = bundle;
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
        this.fastPassEntitlement = fastPassEntitlementResponseV6;
        this.photoNews = photoNewImageResponse;
        this.experienceShareGroup = partyGroup;
        this.invitedExperienceShareGroup = partyGroup2;
        this.spotlightResponse = spotlightResponse;
        this.photoPendingPurchaseData = photoPendingPurchaseData;
        this.pendingPurchaseToken = str;
        this.isEnabledRadioNodeOptIn = z4;
        this.fastPassNonStandardInfo = oVar;
    }

    public /* synthetic */ MyTabContent(RequestStatus requestStatus, List list, TicketGroupV3 ticketGroupV3, Date date, List list2, List list3, List list4, p079za.q qVar, B8.a aVar, List list5, int i, boolean z, boolean z2, List list6, String str, boolean z3, p058ta.d dVar, NoticeSmartKeyData noticeSmartKeyData, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, Bundle bundle, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, PhotoNewImageResponse photoNewImageResponse, PartyGroup partyGroup, PartyGroup partyGroup2, SpotlightResponse spotlightResponse, PhotoPendingPurchaseData photoPendingPurchaseData, String str2, boolean z4, U7.o oVar, int i2, C1338k c1338k) {
        this((i2 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i2 & 2) != 0 ? C1321q.k() : list, (i2 & 4) != 0 ? null : ticketGroupV3, (i2 & 8) != 0 ? null : date, (i2 & 16) != 0 ? C1321q.k() : list2, (i2 & 32) != 0 ? C1321q.k() : list3, (i2 & 64) != 0 ? C1321q.k() : list4, (i2 & 128) != 0 ? null : qVar, (i2 & 256) != 0 ? null : aVar, (i2 & 512) != 0 ? C1321q.k() : list5, (i2 & 1024) != 0 ? -1 : i, (i2 & 2048) != 0 ? false : z, (i2 & 4096) != 0 ? true : z2, (i2 & 8192) != 0 ? C1321q.k() : list6, (i2 & 16384) != 0 ? "" : str, (i2 & 32768) != 0 ? false : z3, (i2 & 65536) != 0 ? ta.d.b.a : dVar, (i2 & 131072) != 0 ? null : noticeSmartKeyData, (i2 & 262144) != 0 ? null : reservationHistoriesResponseV2, (i2 & 524288) != 0 ? null : bundle, (i2 & 1048576) != 0 ? null : getEntryRequestOfferHistoriesResponseV2, (i2 & 2097152) != 0 ? null : fastPassEntitlementResponseV6, (i2 & 4194304) != 0 ? null : photoNewImageResponse, (i2 & 8388608) != 0 ? null : partyGroup, (i2 & 16777216) != 0 ? null : partyGroup2, (i2 & 33554432) != 0 ? null : spotlightResponse, (i2 & 67108864) != 0 ? null : photoPendingPurchaseData, (i2 & 134217728) != 0 ? null : str2, (i2 & 268435456) != 0 ? false : z4, (i2 & 536870912) != 0 ? null : oVar);
    }
}
