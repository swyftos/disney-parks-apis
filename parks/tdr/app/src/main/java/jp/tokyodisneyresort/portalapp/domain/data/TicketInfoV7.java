package jp.tokyodisneyresort.portalapp.domain.data;

import O7.J0;
import O7.K0;
import O7.v0;
import io.realm.AbstractC1490c0;
import io.realm.W;
import io.realm.internal.o;
import io.realm.q4;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: TicketInfoV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0003\b\u0080\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001B«\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010'\u001a\u00020\u0004\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u00100\"\u0004\bF\u0010GR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010D\u001a\u0004\bI\u00100\"\u0004\bJ\u0010GR\"\u0010\t\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010D\u001a\u0004\bL\u00100\"\u0004\bM\u0010GR$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010D\u001a\u0004\bO\u00100\"\u0004\bP\u0010GR$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010D\u001a\u0004\bR\u00100\"\u0004\bS\u0010GR$\u0010\f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010D\u001a\u0004\bU\u00100\"\u0004\bV\u0010GR$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010D\u001a\u0004\bX\u00100\"\u0004\bY\u0010GR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010>\u001a\u0004\bg\u0010@\"\u0004\bh\u0010BR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010>\u001a\u0004\bj\u0010@\"\u0004\bk\u0010BR$\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010a\u001a\u0004\bm\u0010c\"\u0004\bn\u0010eR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010D\u001a\u0004\bp\u00100\"\u0004\bq\u0010GR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010D\u001a\u0004\bs\u00100\"\u0004\bt\u0010GR$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010>\u001a\u0004\bv\u0010@\"\u0004\bw\u0010BR(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010[\u001a\u0004\by\u0010]\"\u0004\bz\u0010_R%\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R(\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0016\n\u0005\b\u0081\u0001\u0010|\u001a\u0005\b\u0082\u0001\u0010~\"\u0006\b\u0083\u0001\u0010\u0080\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0016\n\u0005\b\u0084\u0001\u0010|\u001a\u0005\b\u0085\u0001\u0010~\"\u0006\b\u0086\u0001\u0010\u0080\u0001R'\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010>\u001a\u0005\b\u0088\u0001\u0010@\"\u0005\b\u0089\u0001\u0010BR'\u0010 \u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010D\u001a\u0005\b\u008b\u0001\u00100\"\u0005\b\u008c\u0001\u0010GR(\u0010!\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0016\n\u0005\b\u008d\u0001\u0010|\u001a\u0005\b\u008e\u0001\u0010~\"\u0006\b\u008f\u0001\u0010\u0080\u0001R'\u0010\"\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010D\u001a\u0005\b\u0091\u0001\u00100\"\u0005\b\u0092\u0001\u0010GR'\u0010#\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010D\u001a\u0005\b\u0094\u0001\u00100\"\u0005\b\u0095\u0001\u0010GR'\u0010$\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010D\u001a\u0005\b\u0097\u0001\u00100\"\u0005\b\u0098\u0001\u0010GR'\u0010%\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010D\u001a\u0005\b\u009a\u0001\u00100\"\u0005\b\u009b\u0001\u0010GR'\u0010&\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010>\u001a\u0005\b\u009d\u0001\u0010@\"\u0005\b\u009e\u0001\u0010BR(\u0010'\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R'\u0010(\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u0010D\u001a\u0005\b¦\u0001\u00100\"\u0005\b§\u0001\u0010GR'\u0010)\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010D\u001a\u0005\b©\u0001\u00100\"\u0005\bª\u0001\u0010GR'\u0010*\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010D\u001a\u0005\b¬\u0001\u00100\"\u0005\b\u00ad\u0001\u0010GR'\u0010+\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010>\u001a\u0005\b¯\u0001\u0010@\"\u0005\b°\u0001\u0010BR'\u0010,\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010>\u001a\u0005\b²\u0001\u0010@\"\u0005\b³\u0001\u0010BR0\u0010º\u0001\u001a\u0005\u0018\u00010´\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010´\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R0\u0010À\u0001\u001a\u0005\u0018\u00010»\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010»\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R0\u0010Æ\u0001\u001a\u0005\u0018\u00010Á\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010Á\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001¨\u0006Ç\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;", "uses", "", "isAdmitted", "", "ticketNo", "encryptTicketNo", "verificationValue", "ticketName", "ticketCode", "ticketAgeTypeValue", "ageDivName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AvailablePark;", "availableParks", "", "validTermDay", "designatedDateTicket", "annualPass", "ticketPrice", "ticketPrintStatusValue", "ticketSpecificCategoryValue", "ticketUsed", "Ljp/tokyodisneyresort/portalapp/domain/data/SpecifiedUseDate;", "specifiedUseDates", "Ljava/util/Date;", "useValidStartDate", "useValidEndDate", "expirationDate", "isValidTicket", "shoppingUseStatusValue", "shoppingUseDateTime", "buyerName", "nickname", "qrCode", "qrCodeWithMargin", "parkEnterSecurityFlg", "availableAllNight", "annotationHtml", "noticeHtml", "imageUrl", "isLinkedOtherAccount", "fsATicketFlg", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lio/realm/W;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;", "An", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;", "po", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;)V", "b", "Ljava/lang/Boolean;", "Dn", "()Ljava/lang/Boolean;", "Gn", "(Ljava/lang/Boolean;)V", "c", "Ljava/lang/String;", "eh", "ho", "(Ljava/lang/String;)V", "d", "fn", "On", "e", "Cn", "setVerificationValue", "f", "oe", "go", "g", "sn", "fo", "h", "rn", "eo", "i", "Xj", "Hn", "j", "Lio/realm/W;", "cn", "()Lio/realm/W;", "Ln", "(Lio/realm/W;)V", "k", "Ljava/lang/Integer;", "Bn", "()Ljava/lang/Integer;", "qo", "(Ljava/lang/Integer;)V", "l", "en", "Nn", "m", "an", "Jn", "n", "tn", "io", "o", "un", "jo", "p", "wn", "lo", "q", "xn", "mo", "r", "qn", "co", "s", "Ljava/util/Date;", "zn", "()Ljava/util/Date;", "oo", "(Ljava/util/Date;)V", "t", "yn", "no", "u", "gn", "Pn", "v", "Fn", "ro", "w", "pn", "bo", "x", "nn", "Zn", "y", "dn", "Mn", "z", "Gi", "Tn", "A", "H9", "Xn", "B", "mn", "Yn", "C", "kn", "Vn", "D", "Z", "bn", "()Z", "Kn", "(Z)V", "E", "Zm", "In", "F", "jn", "Un", "G", "in", "Rn", "H", "En", "Sn", "I", "hn", "Qn", "LO7/J0;", "value", "ln", "()LO7/J0;", "Wn", "(LO7/J0;)V", "printStatus", "LO7/K0;", "vn", "()LO7/K0;", "ko", "(LO7/K0;)V", "ticketSpecificCategory", "LO7/v0;", "on", "()LO7/v0;", "ao", "(LO7/v0;)V", "shoppingUseStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketInfoV7 extends AbstractC1490c0 implements q4 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @c("qrCode")
    private String qrCode;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @c("qrCodeWithMargin")
    private String qrCodeWithMargin;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @c("parkEnterSecurityFlg")
    private Boolean parkEnterSecurityFlg;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @c("availableAllNight")
    private boolean availableAllNight;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @c("annotationHtml")
    private String annotationHtml;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @c("noticeHtml")
    private String noticeHtml;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @c("isLinkedOtherAccount")
    private Boolean isLinkedOtherAccount;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @c("fsATicketFlg")
    private Boolean fsATicketFlg;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("uses")
    private TicketUsedStatusResponseV3 uses;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("isAdmitted")
    private Boolean isAdmitted;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("verificationValue")
    private String verificationValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("ticketName")
    private String ticketName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("ticketCode")
    private String ticketCode;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("ageDiv")
    private String ticketAgeTypeValue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("ageDivName")
    private String ageDivName;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("availableParks")
    private W<AvailablePark> availableParks;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("validTermDay")
    private Integer validTermDay;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("designatedDateTicket")
    private Boolean designatedDateTicket;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("annualPass")
    private Boolean annualPass;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("ticketPrice")
    private Integer ticketPrice;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @c("printStatus")
    private String ticketPrintStatusValue;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @c("ticketSpecificCategory")
    private String ticketSpecificCategoryValue;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @c("ticketUsed")
    private Boolean ticketUsed;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @c("specifiedUseDates")
    private W<SpecifiedUseDate> specifiedUseDates;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @c("useValidStartDate")
    private Date useValidStartDate;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @c("useValidEndDate")
    private Date useValidEndDate;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @c("expirationDate")
    private Date expirationDate;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @c("isValid")
    private Boolean isValidTicket;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @c("shoppingUseStatus")
    private String shoppingUseStatusValue;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @c("shoppingUseDateTime")
    private Date shoppingUseDateTime;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @c("buyerName")
    private String buyerName;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @c("nickname")
    private String nickname;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketInfoV7() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, -1, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    public TicketUsedStatusResponseV3 An() {
        return getUses();
    }

    public Integer Bn() {
        return getValidTermDay();
    }

    /* JADX INFO: renamed from: C7, reason: from getter */
    public Boolean getIsValidTicket() {
        return this.isValidTicket;
    }

    public void Ce(W w) {
        this.specifiedUseDates = w;
    }

    public String Cn() {
        return getVerificationValue();
    }

    public Boolean Dn() {
        return getIsAdmitted();
    }

    /* JADX INFO: renamed from: E5, reason: from getter */
    public Integer getValidTermDay() {
        return this.validTermDay;
    }

    public void Ea(String str) {
        this.buyerName = str;
    }

    /* JADX INFO: renamed from: Ec, reason: from getter */
    public String getAnnotationHtml() {
        return this.annotationHtml;
    }

    public void Ek(String str) {
        this.annotationHtml = str;
    }

    public Boolean En() {
        return getIsLinkedOtherAccount();
    }

    public Boolean Fn() {
        return getIsValidTicket();
    }

    /* JADX INFO: renamed from: G7, reason: from getter */
    public String getQrCodeWithMargin() {
        return this.qrCodeWithMargin;
    }

    /* JADX INFO: renamed from: G9, reason: from getter */
    public String getShoppingUseStatusValue() {
        return this.shoppingUseStatusValue;
    }

    public void Ga(Date date) {
        this.shoppingUseDateTime = date;
    }

    /* JADX INFO: renamed from: Gf, reason: from getter */
    public W getAvailableParks() {
        return this.availableParks;
    }

    public String Gi() {
        return getNickname();
    }

    public void Gn(Boolean bool) {
        v7(bool);
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public String H9() {
        return getQrCode();
    }

    public void Hn(String str) {
        L1(str);
    }

    public void I1(String str) {
        this.ticketName = str;
    }

    public void I4(String str) {
        this.verificationValue = str;
    }

    /* JADX INFO: renamed from: Ij, reason: from getter */
    public boolean getAvailableAllNight() {
        return this.availableAllNight;
    }

    /* JADX INFO: renamed from: Il, reason: from getter */
    public Boolean getIsAdmitted() {
        return this.isAdmitted;
    }

    public void In(String str) {
        Ek(str);
    }

    public void J6(Date date) {
        this.useValidStartDate = date;
    }

    public void Jb(Boolean bool) {
        this.parkEnterSecurityFlg = bool;
    }

    public void Jk(String str) {
        this.shoppingUseStatusValue = str;
    }

    public void Jn(Boolean bool) {
        oi(bool);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public void Kf(String str) {
        this.qrCodeWithMargin = str;
    }

    public void Kn(boolean z) {
        tj(z);
    }

    public void L1(String str) {
        this.ageDivName = str;
    }

    /* JADX INFO: renamed from: La, reason: from getter */
    public TicketUsedStatusResponseV3 getUses() {
        return this.uses;
    }

    public void Ln(W<AvailablePark> w) {
        t.f(w, "<set-?>");
        cc(w);
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
    }

    public void Mn(String str) {
        Ea(str);
    }

    /* JADX INFO: renamed from: N3, reason: from getter */
    public Date getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: N7, reason: from getter */
    public String getTicketSpecificCategoryValue() {
        return this.ticketSpecificCategoryValue;
    }

    /* JADX INFO: renamed from: Nl, reason: from getter */
    public W getSpecifiedUseDates() {
        return this.specifiedUseDates;
    }

    public void Nn(Boolean bool) {
        Qf(bool);
    }

    public void O1(String str) {
        this.ticketAgeTypeValue = str;
    }

    public void O3(Date date) {
        this.expirationDate = date;
    }

    public void On(String str) {
        t.f(str, "<set-?>");
        c1(str);
    }

    public void Pn(Date date) {
        O3(date);
    }

    public void Qd(String str) {
        this.ticketSpecificCategoryValue = str;
    }

    public void Qf(Boolean bool) {
        this.designatedDateTicket = bool;
    }

    public void Qn(Boolean bool) {
        fm(bool);
    }

    public void Rj(Integer num) {
        this.ticketPrice = num;
    }

    public void Rn(String str) {
        K0(str);
    }

    public void S1(String str) {
        this.nickname = str;
    }

    /* JADX INFO: renamed from: S6, reason: from getter */
    public Boolean getFsATicketFlg() {
        return this.fsATicketFlg;
    }

    public void Sn(Boolean bool) {
        ym(bool);
    }

    public void Tn(String str) {
        S1(str);
    }

    public void Un(String str) {
        qg(str);
    }

    public void Vn(Boolean bool) {
        Jb(bool);
    }

    /* JADX INFO: renamed from: Wh, reason: from getter */
    public String getTicketCode() {
        return this.ticketCode;
    }

    public void Wn(J0 j0) {
        jo(j0 != null ? j0.toString() : null);
    }

    /* JADX INFO: renamed from: Xc, reason: from getter */
    public Boolean getIsLinkedOtherAccount() {
        return this.isLinkedOtherAccount;
    }

    public String Xj() {
        return getAgeDivName();
    }

    public void Xn(String str) {
        Y1(str);
    }

    public void Y1(String str) {
        this.qrCode = str;
    }

    public void Yn(String str) {
        Kf(str);
    }

    public String Zm() {
        return getAnnotationHtml();
    }

    public void Zn(Date date) {
        Ga(date);
    }

    public Boolean an() {
        return getAnnualPass();
    }

    public void ao(v0 v0Var) {
        bo(v0Var != null ? v0Var.toString() : null);
    }

    /* JADX INFO: renamed from: bi, reason: from getter */
    public Integer getTicketPrice() {
        return this.ticketPrice;
    }

    public boolean bn() {
        return getAvailableAllNight();
    }

    public void bo(String str) {
        Jk(str);
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    /* JADX INFO: renamed from: c8, reason: from getter */
    public Date getShoppingUseDateTime() {
        return this.shoppingUseDateTime;
    }

    public void cc(W w) {
        this.availableParks = w;
    }

    /* JADX INFO: renamed from: ck, reason: from getter */
    public String getTicketPrintStatusValue() {
        return this.ticketPrintStatusValue;
    }

    public W<AvailablePark> cn() {
        return getAvailableParks();
    }

    public void co(W<SpecifiedUseDate> w) {
        t.f(w, "<set-?>");
        Ce(w);
    }

    public String dn() {
        return getBuyerName();
    }

    /* JADX INFO: renamed from: e2, reason: from getter */
    public String getNickname() {
        return this.nickname;
    }

    public void ed(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3) {
        this.uses = ticketUsedStatusResponseV3;
    }

    public void ef(String str) {
        this.ticketCode = str;
    }

    public String eh() {
        return getTicketNo();
    }

    /* JADX INFO: renamed from: el, reason: from getter */
    public Boolean getAnnualPass() {
        return this.annualPass;
    }

    public Boolean en() {
        return getDesignatedDateTicket();
    }

    public void eo(String str) {
        O1(str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketInfoV7)) {
            return false;
        }
        TicketInfoV7 ticketInfoV7 = (TicketInfoV7) other;
        return t.a(An(), ticketInfoV7.An()) && t.a(Dn(), ticketInfoV7.Dn()) && t.a(eh(), ticketInfoV7.eh()) && t.a(fn(), ticketInfoV7.fn()) && t.a(Cn(), ticketInfoV7.Cn()) && t.a(oe(), ticketInfoV7.oe()) && t.a(sn(), ticketInfoV7.sn()) && t.a(rn(), ticketInfoV7.rn()) && t.a(Xj(), ticketInfoV7.Xj()) && t.a(cn(), ticketInfoV7.cn()) && t.a(Bn(), ticketInfoV7.Bn()) && t.a(en(), ticketInfoV7.en()) && t.a(an(), ticketInfoV7.an()) && t.a(tn(), ticketInfoV7.tn()) && t.a(un(), ticketInfoV7.un()) && t.a(wn(), ticketInfoV7.wn()) && t.a(xn(), ticketInfoV7.xn()) && t.a(qn(), ticketInfoV7.qn()) && t.a(zn(), ticketInfoV7.zn()) && t.a(yn(), ticketInfoV7.yn()) && t.a(gn(), ticketInfoV7.gn()) && t.a(Fn(), ticketInfoV7.Fn()) && t.a(pn(), ticketInfoV7.pn()) && t.a(nn(), ticketInfoV7.nn()) && t.a(dn(), ticketInfoV7.dn()) && t.a(Gi(), ticketInfoV7.Gi()) && t.a(H9(), ticketInfoV7.H9()) && t.a(mn(), ticketInfoV7.mn()) && t.a(kn(), ticketInfoV7.kn()) && bn() == ticketInfoV7.bn() && t.a(Zm(), ticketInfoV7.Zm()) && t.a(jn(), ticketInfoV7.jn()) && t.a(in(), ticketInfoV7.in()) && t.a(En(), ticketInfoV7.En()) && t.a(hn(), ticketInfoV7.hn());
    }

    public void fm(Boolean bool) {
        this.fsATicketFlg = bool;
    }

    public String fn() {
        return getEncryptTicketNo();
    }

    public void fo(String str) {
        ef(str);
    }

    /* JADX INFO: renamed from: g2, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    public Date gn() {
        return getExpirationDate();
    }

    public void go(String str) {
        I1(str);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((An() == null ? 0 : An().hashCode()) * 31) + (Dn() == null ? 0 : Dn().hashCode())) * 31) + eh().hashCode()) * 31) + fn().hashCode()) * 31) + Cn().hashCode()) * 31) + (oe() == null ? 0 : oe().hashCode())) * 31) + (sn() == null ? 0 : sn().hashCode())) * 31) + (rn() == null ? 0 : rn().hashCode())) * 31) + (Xj() == null ? 0 : Xj().hashCode())) * 31) + cn().hashCode()) * 31) + (Bn() == null ? 0 : Bn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (tn() == null ? 0 : tn().hashCode())) * 31) + (un() == null ? 0 : un().hashCode())) * 31) + (wn() == null ? 0 : wn().hashCode())) * 31) + (xn() == null ? 0 : xn().hashCode())) * 31) + qn().hashCode()) * 31) + (zn() == null ? 0 : zn().hashCode())) * 31) + (yn() == null ? 0 : yn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (pn() == null ? 0 : pn().hashCode())) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (Gi() == null ? 0 : Gi().hashCode())) * 31) + (H9() == null ? 0 : H9().hashCode())) * 31) + (mn() == null ? 0 : mn().hashCode())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + Boolean.hashCode(bn())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + (En() == null ? 0 : En().hashCode())) * 31) + (hn() != null ? hn().hashCode() : 0);
    }

    public Boolean hn() {
        return getFsATicketFlg();
    }

    public void ho(String str) {
        t.f(str, "<set-?>");
        H(str);
    }

    public void i8(Boolean bool) {
        this.isValidTicket = bool;
    }

    public String in() {
        return getImageUrl();
    }

    public void io(Integer num) {
        Rj(num);
    }

    public String jn() {
        return getNoticeHtml();
    }

    public void jo(String str) {
        v9(str);
    }

    public Boolean kn() {
        return getParkEnterSecurityFlg();
    }

    public void ko(K0 k0) {
        lo(k0 != null ? k0.toString() : null);
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    public String getTicketAgeTypeValue() {
        return this.ticketAgeTypeValue;
    }

    /* JADX INFO: renamed from: ld, reason: from getter */
    public Boolean getTicketUsed() {
        return this.ticketUsed;
    }

    public J0 ln() {
        for (J0 j0 : J0.values()) {
            if (t.a(j0.getValue(), un())) {
                return j0;
            }
        }
        return null;
    }

    public void lo(String str) {
        Qd(str);
    }

    /* JADX INFO: renamed from: mc, reason: from getter */
    public String getBuyerName() {
        return this.buyerName;
    }

    public String mn() {
        return getQrCodeWithMargin();
    }

    public void mo(Boolean bool) {
        ri(bool);
    }

    public Date nn() {
        return getShoppingUseDateTime();
    }

    public void no(Date date) {
        xi(date);
    }

    public String oe() {
        return getTicketName();
    }

    public void oi(Boolean bool) {
        this.annualPass = bool;
    }

    public v0 on() {
        for (v0 v0Var : v0.values()) {
            if (t.a(v0Var.getValue(), pn())) {
                return v0Var;
            }
        }
        return null;
    }

    public void oo(Date date) {
        J6(date);
    }

    /* JADX INFO: renamed from: pf, reason: from getter */
    public String getNoticeHtml() {
        return this.noticeHtml;
    }

    public String pn() {
        return getShoppingUseStatusValue();
    }

    public void po(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3) {
        ed(ticketUsedStatusResponseV3);
    }

    public void qg(String str) {
        this.noticeHtml = str;
    }

    public W<SpecifiedUseDate> qn() {
        return getSpecifiedUseDates();
    }

    public void qo(Integer num) {
        t5(num);
    }

    public void ri(Boolean bool) {
        this.ticketUsed = bool;
    }

    public String rn() {
        return getTicketAgeTypeValue();
    }

    public void ro(Boolean bool) {
        i8(bool);
    }

    public String sn() {
        return getTicketCode();
    }

    public void t5(Integer num) {
        this.validTermDay = num;
    }

    public void tj(boolean z) {
        this.availableAllNight = z;
    }

    public Integer tn() {
        return getTicketPrice();
    }

    public String toString() {
        return "TicketInfoV7(uses=" + An() + ", isAdmitted=" + Dn() + ", ticketNo=" + eh() + ", encryptTicketNo=" + fn() + ", verificationValue=" + Cn() + ", ticketName=" + oe() + ", ticketCode=" + sn() + ", ticketAgeTypeValue=" + rn() + ", ageDivName=" + Xj() + ", availableParks=" + cn() + ", validTermDay=" + Bn() + ", designatedDateTicket=" + en() + ", annualPass=" + an() + ", ticketPrice=" + tn() + ", ticketPrintStatusValue=" + un() + ", ticketSpecificCategoryValue=" + wn() + ", ticketUsed=" + xn() + ", specifiedUseDates=" + qn() + ", useValidStartDate=" + zn() + ", useValidEndDate=" + yn() + ", expirationDate=" + gn() + ", isValidTicket=" + Fn() + ", shoppingUseStatusValue=" + pn() + ", shoppingUseDateTime=" + nn() + ", buyerName=" + dn() + ", nickname=" + Gi() + ", qrCode=" + H9() + ", qrCodeWithMargin=" + mn() + ", parkEnterSecurityFlg=" + kn() + ", availableAllNight=" + bn() + ", annotationHtml=" + Zm() + ", noticeHtml=" + jn() + ", imageUrl=" + in() + ", isLinkedOtherAccount=" + En() + ", fsATicketFlg=" + hn() + ")";
    }

    /* JADX INFO: renamed from: u4, reason: from getter */
    public String getVerificationValue() {
        return this.verificationValue;
    }

    public String un() {
        return getTicketPrintStatusValue();
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    public void v7(Boolean bool) {
        this.isAdmitted = bool;
    }

    public void v9(String str) {
        this.ticketPrintStatusValue = str;
    }

    /* JADX INFO: renamed from: vb, reason: from getter */
    public Boolean getParkEnterSecurityFlg() {
        return this.parkEnterSecurityFlg;
    }

    public K0 vn() {
        for (K0 k0 : K0.values()) {
            if (t.a(k0.getValue(), wn())) {
                return k0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w4, reason: from getter */
    public Date getUseValidStartDate() {
        return this.useValidStartDate;
    }

    /* JADX INFO: renamed from: w9, reason: from getter */
    public Date getUseValidEndDate() {
        return this.useValidEndDate;
    }

    public String wn() {
        return getTicketSpecificCategoryValue();
    }

    /* JADX INFO: renamed from: x7, reason: from getter */
    public Boolean getDesignatedDateTicket() {
        return this.designatedDateTicket;
    }

    public void xi(Date date) {
        this.useValidEndDate = date;
    }

    public Boolean xn() {
        return getTicketUsed();
    }

    public void ym(Boolean bool) {
        this.isLinkedOtherAccount = bool;
    }

    public Date yn() {
        return getUseValidEndDate();
    }

    public Date zn() {
        return getUseValidStartDate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketInfoV7(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, W w, Integer num, Boolean bool2, Boolean bool3, Integer num2, String str8, String str9, Boolean bool4, W w2, Date date, Date date2, Date date3, Boolean bool5, String str10, Date date4, String str11, String str12, String str13, String str14, Boolean bool6, boolean z, String str15, String str16, String str17, Boolean bool7, Boolean bool8, int i, int i2, k kVar) {
        this((i & 1) != 0 ? null : ticketUsedStatusResponseV3, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2, (i & 16) == 0 ? str3 : "", (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? new W() : w, (i & 1024) != 0 ? null : num, (i & 2048) != 0 ? null : bool2, (i & 4096) != 0 ? null : bool3, (i & 8192) != 0 ? null : num2, (i & 16384) != 0 ? null : str8, (i & 32768) != 0 ? null : str9, (i & 65536) != 0 ? null : bool4, (i & 131072) != 0 ? new W() : w2, (i & 262144) != 0 ? null : date, (i & 524288) != 0 ? null : date2, (i & 1048576) != 0 ? null : date3, (i & 2097152) != 0 ? null : bool5, (i & 4194304) != 0 ? null : str10, (i & 8388608) != 0 ? null : date4, (i & 16777216) != 0 ? null : str11, (i & 33554432) != 0 ? null : str12, (i & 67108864) != 0 ? null : str13, (i & 134217728) != 0 ? null : str14, (i & 268435456) != 0 ? null : bool6, (i & 536870912) != 0 ? false : z, (i & 1073741824) != 0 ? null : str15, (i & Integer.MIN_VALUE) != 0 ? null : str16, (i2 & 1) != 0 ? null : str17, (i2 & 2) != 0 ? null : bool7, (i2 & 4) != 0 ? null : bool8);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketInfoV7(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, W<AvailablePark> w, Integer num, Boolean bool2, Boolean bool3, Integer num2, String str8, String str9, Boolean bool4, W<SpecifiedUseDate> w2, Date date, Date date2, Date date3, Boolean bool5, String str10, Date date4, String str11, String str12, String str13, String str14, Boolean bool6, boolean z, String str15, String str16, String str17, Boolean bool7, Boolean bool8) {
        t.f(str, "ticketNo");
        t.f(str2, "encryptTicketNo");
        t.f(str3, "verificationValue");
        t.f(w, "availableParks");
        t.f(w2, "specifiedUseDates");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        ed(ticketUsedStatusResponseV3);
        v7(bool);
        H(str);
        c1(str2);
        I4(str3);
        I1(str4);
        ef(str5);
        O1(str6);
        L1(str7);
        cc(w);
        t5(num);
        Qf(bool2);
        oi(bool3);
        Rj(num2);
        v9(str8);
        Qd(str9);
        ri(bool4);
        Ce(w2);
        J6(date);
        xi(date2);
        O3(date3);
        i8(bool5);
        Jk(str10);
        Ga(date4);
        Ea(str11);
        S1(str12);
        Y1(str13);
        Kf(str14);
        Jb(bool6);
        tj(z);
        Ek(str15);
        qg(str16);
        K0(str17);
        ym(bool7);
        fm(bool8);
    }
}
