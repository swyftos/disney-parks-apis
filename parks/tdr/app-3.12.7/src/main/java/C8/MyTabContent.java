package C8;

import L7.K0;
import O9.PhotoPendingPurchaseData;
import R7.FastPassNonStandardInfoV2;
import android.os.Bundle;
import java.util.Date;
import java.util.List;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;
import p296w8.NoticeSmartKeyData;

/* JADX INFO: renamed from: C8.A, reason: from toString */
/* JADX INFO: compiled from: MyTabContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\bx\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0003\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0018\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u00106\u001a\u00020\u0018\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010A\u001a\u00020\u00182\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bC\u0010GR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010I\u001a\u0004\b[\u0010K\"\u0004\b\\\u0010MR(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010I\u001a\u0004\b^\u0010K\"\u0004\b_\u0010MR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010I\u001a\u0004\ba\u0010K\"\u0004\bb\u0010MR6\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bH\u0010k\"\u0004\bl\u0010mR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010I\u001a\u0004\b`\u0010K\"\u0004\bo\u0010MR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010>\"\u0004\bs\u0010tR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010L\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\"\u0010\u001a\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bz\u0010L\u001a\u0004\b{\u0010w\"\u0004\b|\u0010yR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b}\u0010I\u001a\u0004\b~\u0010K\"\u0004\b\u007f\u0010MR%\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\be\u0010\u0080\u0001\u001a\u0004\bn\u0010<\"\u0006\b\u0081\u0001\u0010\u0082\u0001R$\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\bE\u0010L\u001a\u0005\b\u0083\u0001\u0010w\"\u0005\b\u0084\u0001\u0010yR'\u0010!\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\bp\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R(\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\br\u0010\u008a\u0001\u001a\u0005\bc\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\bJ\u0010\u008e\u0001\u001a\u0006\b\u0085\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R)\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\b[\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R)\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\bV\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R(\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b~\u0010\u009c\u0001\u001a\u0005\bT\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R)\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b \u0001\u0010¡\u0001\u001a\u0005\bu\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R'\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b^\u0010¥\u0001\u001a\u0005\bN\u0010¦\u0001\"\u0005\bq\u0010§\u0001R)\u00100\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0006\b\u0098\u0001\u0010¥\u0001\u001a\u0005\b]\u0010¦\u0001\"\u0006\b¨\u0001\u0010§\u0001R)\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0087\u000e¢\u0006\u0017\n\u0005\bP\u0010©\u0001\u001a\u0006\b \u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R(\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\ba\u0010\u00ad\u0001\u001a\u0005\bz\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R(\u00105\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0006\b\u0093\u0001\u0010\u0080\u0001\u001a\u0004\bi\u0010<\"\u0006\b±\u0001\u0010\u0082\u0001R%\u00106\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010L\u001a\u0005\b²\u0001\u0010w\"\u0005\b³\u0001\u0010yR(\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b{\u0010´\u0001\u001a\u0005\bZ\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R/\u0010¾\u0001\u001a\n\u0012\u0005\u0012\u00030¹\u00010¸\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bv\u0010º\u0001\u001a\u0005\b}\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001¨\u0006¿\u0001"}, d2 = {"LC8/A;", "Lv8/k;", "Lv8/u;", "requestStatus", "", "LM7/e;", "reservationList", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "Ljava/util/Date;", "selectedDate", "selectableUseDateList", "Lsa/l;", "ticketDeleteTypes", "LL7/K0;", "ticketSpecificCategories", "Lza/q;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "registeredTicketInfo", "LA8/a;", "actionsError", "newReservations", "", "reservationAddPosition", "", "isReservationExisted", "isNeededTicketNotice", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeyList", "", "photoImageUrl", "isShowPhotoNewBadge", "Lsa/d;", "photoKeyRequestResult", "Lw8/v3;", "noticeSmartKeyDataList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservation", "Landroid/os/Bundle;", "tvc2Data", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "ticketEntryHistories", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "fastPassEntitlement", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "photoNews", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "experienceShareGroup", "invitedExperienceShareGroup", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "spotlightResponse", "LO9/i;", "photoPendingPurchaseData", "pendingPurchaseToken", "isEnabledRadioNodeOptIn", "LR7/o;", "fastPassNonStandardInfo", "<init>", "(Lv8/u;Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;Ljava/util/Date;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lza/q;LA8/a;Ljava/util/List;IZZLjava/util/List;Ljava/lang/String;ZLsa/d;Lw8/v3;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;Landroid/os/Bundle;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;LO9/i;Ljava/lang/String;ZLR7/o;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lv8/u;", "p", "()Lv8/u;", "(Lv8/u;)V", "b", "Ljava/util/List;", "s", "()Ljava/util/List;", "Z", "(Ljava/util/List;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "z", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "h0", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "d", "Ljava/util/Date;", "u", "()Ljava/util/Date;", "b0", "(Ljava/util/Date;)V", "e", "t", "a0", "f", "x", "f0", "g", "A", "i0", "h", "Lza/q;", "o", "()Lza/q;", "V", "(Lza/q;)V", "i", "LA8/a;", "()LA8/a;", "G", "(LA8/a;)V", "j", "N", "k", "I", "r", "X", "(I)V", "l", "E", "()Z", "Y", "(Z)V", "m", "D", "M", "n", "v", "d0", "Ljava/lang/String;", "Q", "(Ljava/lang/String;)V", "F", "c0", "q", "Lsa/d;", "()Lsa/d;", "R", "(Lsa/d;)V", "Lw8/v3;", "()Lw8/v3;", "O", "(Lw8/v3;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "W", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;)V", "Landroid/os/Bundle;", "B", "()Landroid/os/Bundle;", "j0", "(Landroid/os/Bundle;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "y", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;", "g0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "J", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;)V", "w", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "S", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "L", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "e0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;)V", "LO9/i;", "()LO9/i;", "T", "(LO9/i;)V", "P", "C", "H", "LR7/o;", "()LR7/o;", "K", "(LR7/o;)V", "", "LC8/B;", "Ljava/util/Set;", "()Ljava/util/Set;", "U", "(Ljava/util/Set;)V", "refreshUpdatedFields", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MyTabContent implements p283v8.k {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata and from toString */
    private PhotoPendingPurchaseData photoPendingPurchaseData;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata and from toString */
    private String pendingPurchaseToken;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isEnabledRadioNodeOptIn;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata and from toString */
    private FastPassNonStandardInfoV2 fastPassNonStandardInfo;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private transient Set<? extends B> refreshUpdatedFields;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends M7.e> reservationList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private Date selectedDate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends Date> selectableUseDateList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends p246sa.l> ticketDeleteTypes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends K0> ticketSpecificCategories;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private p337za.q<? extends Date, ? extends List<? extends TicketInfoV7>> registeredTicketInfo;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<MyTabContent> actionsError;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends M7.e> newReservations;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private int reservationAddPosition;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isReservationExisted;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isNeededTicketNotice;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends SmartKeyRealmObject> smartKeyList;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private String photoImageUrl;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isShowPhotoNewBadge;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private p246sa.d photoKeyRequestResult;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private NoticeSmartKeyData noticeSmartKeyDataList;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private ReservationHistoriesResponseV2 reservation;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private Bundle tvc2Data;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private GetEntryRequestOfferHistoriesResponseV2 ticketEntryHistories;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private FastPassEntitlementResponseV6 fastPassEntitlement;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private PhotoNewImageResponse photoNews;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private PartyGroup experienceShareGroup;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private PartyGroup invitedExperienceShareGroup;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    private SpotlightResponse spotlightResponse;

    public MyTabContent() {
        this(null, null, null, null, null, null, null, null, null, null, 0, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 1073741823, null);
    }

    public final List<K0> A() {
        return this.ticketSpecificCategories;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final Bundle getTvc2Data() {
        return this.tvc2Data;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final boolean getIsEnabledRadioNodeOptIn() {
        return this.isEnabledRadioNodeOptIn;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getIsNeededTicketNotice() {
        return this.isNeededTicketNotice;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getIsReservationExisted() {
        return this.isReservationExisted;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getIsShowPhotoNewBadge() {
        return this.isShowPhotoNewBadge;
    }

    public final void G(A8.a<MyTabContent> aVar) {
        this.actionsError = aVar;
    }

    public final void H(boolean z10) {
        this.isEnabledRadioNodeOptIn = z10;
    }

    public final void I(PartyGroup partyGroup) {
        this.experienceShareGroup = partyGroup;
    }

    public final void J(FastPassEntitlementResponseV6 fastPassEntitlementResponseV6) {
        this.fastPassEntitlement = fastPassEntitlementResponseV6;
    }

    public final void K(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2) {
        this.fastPassNonStandardInfo = fastPassNonStandardInfoV2;
    }

    public final void L(PartyGroup partyGroup) {
        this.invitedExperienceShareGroup = partyGroup;
    }

    public final void M(boolean z10) {
        this.isNeededTicketNotice = z10;
    }

    public final void N(List<? extends M7.e> list) {
        C4448t.f(list, "<set-?>");
        this.newReservations = list;
    }

    public final void O(NoticeSmartKeyData noticeSmartKeyData) {
        this.noticeSmartKeyDataList = noticeSmartKeyData;
    }

    public final void P(String str) {
        this.pendingPurchaseToken = str;
    }

    public final void Q(String str) {
        C4448t.f(str, "<set-?>");
        this.photoImageUrl = str;
    }

    public final void R(p246sa.d dVar) {
        C4448t.f(dVar, "<set-?>");
        this.photoKeyRequestResult = dVar;
    }

    public final void S(PhotoNewImageResponse photoNewImageResponse) {
        this.photoNews = photoNewImageResponse;
    }

    public final void T(PhotoPendingPurchaseData photoPendingPurchaseData) {
        this.photoPendingPurchaseData = photoPendingPurchaseData;
    }

    public final void U(Set<? extends B> set) {
        C4448t.f(set, "<set-?>");
        this.refreshUpdatedFields = set;
    }

    public final void V(p337za.q<? extends Date, ? extends List<? extends TicketInfoV7>> qVar) {
        this.registeredTicketInfo = qVar;
    }

    public final void W(ReservationHistoriesResponseV2 reservationHistoriesResponseV2) {
        this.reservation = reservationHistoriesResponseV2;
    }

    public final void X(int i10) {
        this.reservationAddPosition = i10;
    }

    public final void Y(boolean z10) {
        this.isReservationExisted = z10;
    }

    public final void Z(List<? extends M7.e> list) {
        C4448t.f(list, "<set-?>");
        this.reservationList = list;
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final void a0(List<? extends Date> list) {
        C4448t.f(list, "<set-?>");
        this.selectableUseDateList = list;
    }

    public final A8.a<MyTabContent> b() {
        return this.actionsError;
    }

    public final void b0(Date date) {
        this.selectedDate = date;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PartyGroup getExperienceShareGroup() {
        return this.experienceShareGroup;
    }

    public final void c0(boolean z10) {
        this.isShowPhotoNewBadge = z10;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final FastPassEntitlementResponseV6 getFastPassEntitlement() {
        return this.fastPassEntitlement;
    }

    public final void d0(List<? extends SmartKeyRealmObject> list) {
        C4448t.f(list, "<set-?>");
        this.smartKeyList = list;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final FastPassNonStandardInfoV2 getFastPassNonStandardInfo() {
        return this.fastPassNonStandardInfo;
    }

    public final void e0(SpotlightResponse spotlightResponse) {
        this.spotlightResponse = spotlightResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyTabContent)) {
            return false;
        }
        MyTabContent myTabContent = (MyTabContent) other;
        return C4448t.a(this.requestStatus, myTabContent.requestStatus) && C4448t.a(this.reservationList, myTabContent.reservationList) && C4448t.a(this.ticketGroup, myTabContent.ticketGroup) && C4448t.a(this.selectedDate, myTabContent.selectedDate) && C4448t.a(this.selectableUseDateList, myTabContent.selectableUseDateList) && C4448t.a(this.ticketDeleteTypes, myTabContent.ticketDeleteTypes) && C4448t.a(this.ticketSpecificCategories, myTabContent.ticketSpecificCategories) && C4448t.a(this.registeredTicketInfo, myTabContent.registeredTicketInfo) && C4448t.a(this.actionsError, myTabContent.actionsError) && C4448t.a(this.newReservations, myTabContent.newReservations) && this.reservationAddPosition == myTabContent.reservationAddPosition && this.isReservationExisted == myTabContent.isReservationExisted && this.isNeededTicketNotice == myTabContent.isNeededTicketNotice && C4448t.a(this.smartKeyList, myTabContent.smartKeyList) && C4448t.a(this.photoImageUrl, myTabContent.photoImageUrl) && this.isShowPhotoNewBadge == myTabContent.isShowPhotoNewBadge && C4448t.a(this.photoKeyRequestResult, myTabContent.photoKeyRequestResult) && C4448t.a(this.noticeSmartKeyDataList, myTabContent.noticeSmartKeyDataList) && C4448t.a(this.reservation, myTabContent.reservation) && C4448t.a(this.tvc2Data, myTabContent.tvc2Data) && C4448t.a(this.ticketEntryHistories, myTabContent.ticketEntryHistories) && C4448t.a(this.fastPassEntitlement, myTabContent.fastPassEntitlement) && C4448t.a(this.photoNews, myTabContent.photoNews) && C4448t.a(this.experienceShareGroup, myTabContent.experienceShareGroup) && C4448t.a(this.invitedExperienceShareGroup, myTabContent.invitedExperienceShareGroup) && C4448t.a(this.spotlightResponse, myTabContent.spotlightResponse) && C4448t.a(this.photoPendingPurchaseData, myTabContent.photoPendingPurchaseData) && C4448t.a(this.pendingPurchaseToken, myTabContent.pendingPurchaseToken) && this.isEnabledRadioNodeOptIn == myTabContent.isEnabledRadioNodeOptIn && C4448t.a(this.fastPassNonStandardInfo, myTabContent.fastPassNonStandardInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final PartyGroup getInvitedExperienceShareGroup() {
        return this.invitedExperienceShareGroup;
    }

    public final void f0(List<? extends p246sa.l> list) {
        C4448t.f(list, "<set-?>");
        this.ticketDeleteTypes = list;
    }

    public final List<M7.e> g() {
        return this.newReservations;
    }

    public final void g0(GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2) {
        this.ticketEntryHistories = getEntryRequestOfferHistoriesResponseV2;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final NoticeSmartKeyData getNoticeSmartKeyDataList() {
        return this.noticeSmartKeyDataList;
    }

    public final void h0(TicketGroupV3 ticketGroupV3) {
        this.ticketGroup = ticketGroupV3;
    }

    public int hashCode() {
        int iHashCode = ((this.requestStatus.hashCode() * 31) + this.reservationList.hashCode()) * 31;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        int iHashCode2 = (iHashCode + (ticketGroupV3 == null ? 0 : ticketGroupV3.hashCode())) * 31;
        Date date = this.selectedDate;
        int iHashCode3 = (((((((iHashCode2 + (date == null ? 0 : date.hashCode())) * 31) + this.selectableUseDateList.hashCode()) * 31) + this.ticketDeleteTypes.hashCode()) * 31) + this.ticketSpecificCategories.hashCode()) * 31;
        p337za.q<? extends Date, ? extends List<? extends TicketInfoV7>> qVar = this.registeredTicketInfo;
        int iHashCode4 = (iHashCode3 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        A8.a<MyTabContent> aVar = this.actionsError;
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
        FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = this.fastPassNonStandardInfo;
        return iHashCode16 + (fastPassNonStandardInfoV2 != null ? fastPassNonStandardInfoV2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPendingPurchaseToken() {
        return this.pendingPurchaseToken;
    }

    public final void i0(List<? extends K0> list) {
        C4448t.f(list, "<set-?>");
        this.ticketSpecificCategories = list;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPhotoImageUrl() {
        return this.photoImageUrl;
    }

    public final void j0(Bundle bundle) {
        this.tvc2Data = bundle;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final p246sa.d getPhotoKeyRequestResult() {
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

    public final Set<B> n() {
        return this.refreshUpdatedFields;
    }

    public final p337za.q<Date, List<TicketInfoV7>> o() {
        return this.registeredTicketInfo;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ReservationHistoriesResponseV2 getReservation() {
        return this.reservation;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getReservationAddPosition() {
        return this.reservationAddPosition;
    }

    public final List<M7.e> s() {
        return this.reservationList;
    }

    public final List<Date> t() {
        return this.selectableUseDateList;
    }

    public String toString() {
        return "MyTabContent(requestStatus=" + this.requestStatus + ", reservationList=" + this.reservationList + ", ticketGroup=" + this.ticketGroup + ", selectedDate=" + this.selectedDate + ", selectableUseDateList=" + this.selectableUseDateList + ", ticketDeleteTypes=" + this.ticketDeleteTypes + ", ticketSpecificCategories=" + this.ticketSpecificCategories + ", registeredTicketInfo=" + this.registeredTicketInfo + ", actionsError=" + this.actionsError + ", newReservations=" + this.newReservations + ", reservationAddPosition=" + this.reservationAddPosition + ", isReservationExisted=" + this.isReservationExisted + ", isNeededTicketNotice=" + this.isNeededTicketNotice + ", smartKeyList=" + this.smartKeyList + ", photoImageUrl=" + this.photoImageUrl + ", isShowPhotoNewBadge=" + this.isShowPhotoNewBadge + ", photoKeyRequestResult=" + this.photoKeyRequestResult + ", noticeSmartKeyDataList=" + this.noticeSmartKeyDataList + ", reservation=" + this.reservation + ", tvc2Data=" + this.tvc2Data + ", ticketEntryHistories=" + this.ticketEntryHistories + ", fastPassEntitlement=" + this.fastPassEntitlement + ", photoNews=" + this.photoNews + ", experienceShareGroup=" + this.experienceShareGroup + ", invitedExperienceShareGroup=" + this.invitedExperienceShareGroup + ", spotlightResponse=" + this.spotlightResponse + ", photoPendingPurchaseData=" + this.photoPendingPurchaseData + ", pendingPurchaseToken=" + this.pendingPurchaseToken + ", isEnabledRadioNodeOptIn=" + this.isEnabledRadioNodeOptIn + ", fastPassNonStandardInfo=" + this.fastPassNonStandardInfo + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    public final List<SmartKeyRealmObject> v() {
        return this.smartKeyList;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final SpotlightResponse getSpotlightResponse() {
        return this.spotlightResponse;
    }

    public final List<p246sa.l> x() {
        return this.ticketDeleteTypes;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final GetEntryRequestOfferHistoriesResponseV2 getTicketEntryHistories() {
        return this.ticketEntryHistories;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final TicketGroupV3 getTicketGroup() {
        return this.ticketGroup;
    }

    public MyTabContent(RequestStatus requestStatus, List<? extends M7.e> reservationList, TicketGroupV3 ticketGroupV3, Date date, List<? extends Date> selectableUseDateList, List<? extends p246sa.l> ticketDeleteTypes, List<? extends K0> ticketSpecificCategories, p337za.q<? extends Date, ? extends List<? extends TicketInfoV7>> qVar, A8.a<MyTabContent> aVar, List<? extends M7.e> newReservations, int i10, boolean z10, boolean z11, List<? extends SmartKeyRealmObject> smartKeyList, String photoImageUrl, boolean z12, p246sa.d photoKeyRequestResult, NoticeSmartKeyData noticeSmartKeyData, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, Bundle bundle, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, PhotoNewImageResponse photoNewImageResponse, PartyGroup partyGroup, PartyGroup partyGroup2, SpotlightResponse spotlightResponse, PhotoPendingPurchaseData photoPendingPurchaseData, String str, boolean z13, FastPassNonStandardInfoV2 fastPassNonStandardInfoV2) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(reservationList, "reservationList");
        C4448t.f(selectableUseDateList, "selectableUseDateList");
        C4448t.f(ticketDeleteTypes, "ticketDeleteTypes");
        C4448t.f(ticketSpecificCategories, "ticketSpecificCategories");
        C4448t.f(newReservations, "newReservations");
        C4448t.f(smartKeyList, "smartKeyList");
        C4448t.f(photoImageUrl, "photoImageUrl");
        C4448t.f(photoKeyRequestResult, "photoKeyRequestResult");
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
        this.reservationAddPosition = i10;
        this.isReservationExisted = z10;
        this.isNeededTicketNotice = z11;
        this.smartKeyList = smartKeyList;
        this.photoImageUrl = photoImageUrl;
        this.isShowPhotoNewBadge = z12;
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
        this.isEnabledRadioNodeOptIn = z13;
        this.fastPassNonStandardInfo = fastPassNonStandardInfoV2;
        this.refreshUpdatedFields = U.d();
    }

    public /* synthetic */ MyTabContent(RequestStatus requestStatus, List list, TicketGroupV3 ticketGroupV3, Date date, List list2, List list3, List list4, p337za.q qVar, A8.a aVar, List list5, int i10, boolean z10, boolean z11, List list6, String str, boolean z12, p246sa.d dVar, NoticeSmartKeyData noticeSmartKeyData, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, Bundle bundle, GetEntryRequestOfferHistoriesResponseV2 getEntryRequestOfferHistoriesResponseV2, FastPassEntitlementResponseV6 fastPassEntitlementResponseV6, PhotoNewImageResponse photoNewImageResponse, PartyGroup partyGroup, PartyGroup partyGroup2, SpotlightResponse spotlightResponse, PhotoPendingPurchaseData photoPendingPurchaseData, String str2, boolean z13, FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i11 & 2) != 0 ? C4423q.k() : list, (i11 & 4) != 0 ? null : ticketGroupV3, (i11 & 8) != 0 ? null : date, (i11 & 16) != 0 ? C4423q.k() : list2, (i11 & 32) != 0 ? C4423q.k() : list3, (i11 & 64) != 0 ? C4423q.k() : list4, (i11 & 128) != 0 ? null : qVar, (i11 & 256) != 0 ? null : aVar, (i11 & 512) != 0 ? C4423q.k() : list5, (i11 & 1024) != 0 ? -1 : i10, (i11 & 2048) != 0 ? false : z10, (i11 & 4096) != 0 ? true : z11, (i11 & 8192) != 0 ? C4423q.k() : list6, (i11 & 16384) != 0 ? "" : str, (i11 & 32768) != 0 ? false : z12, (i11 & 65536) != 0 ? sa.d.b.f51618a : dVar, (i11 & 131072) != 0 ? null : noticeSmartKeyData, (i11 & 262144) != 0 ? null : reservationHistoriesResponseV2, (i11 & 524288) != 0 ? null : bundle, (i11 & 1048576) != 0 ? null : getEntryRequestOfferHistoriesResponseV2, (i11 & 2097152) != 0 ? null : fastPassEntitlementResponseV6, (i11 & 4194304) != 0 ? null : photoNewImageResponse, (i11 & 8388608) != 0 ? null : partyGroup, (i11 & 16777216) != 0 ? null : partyGroup2, (i11 & 33554432) != 0 ? null : spotlightResponse, (i11 & 67108864) != 0 ? null : photoPendingPurchaseData, (i11 & 134217728) != 0 ? null : str2, (i11 & 268435456) != 0 ? false : z13, (i11 & 536870912) != 0 ? null : fastPassNonStandardInfoV2);
    }
}
