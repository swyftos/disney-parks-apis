package jp.tokyodisneyresort.portalapp.domain.data;

import L7.J0;
import L7.K0;
import L7.v0;
import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.internal.o;
import io.realm.v4;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: TicketInfoV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0003\b\u0080\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001B«\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010'\u001a\u00020\u0004\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\u00042\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u00100\"\u0004\bF\u0010GR\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010D\u001a\u0004\bI\u00100\"\u0004\bJ\u0010GR\"\u0010\t\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010D\u001a\u0004\bL\u00100\"\u0004\bM\u0010GR$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010D\u001a\u0004\bO\u00100\"\u0004\bP\u0010GR$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010D\u001a\u0004\bR\u00100\"\u0004\bS\u0010GR$\u0010\f\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010D\u001a\u0004\bU\u00100\"\u0004\bV\u0010GR$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010D\u001a\u0004\bX\u00100\"\u0004\bY\u0010GR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010>\u001a\u0004\bg\u0010@\"\u0004\bh\u0010BR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bi\u0010>\u001a\u0004\bj\u0010@\"\u0004\bk\u0010BR$\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bl\u0010a\u001a\u0004\bm\u0010c\"\u0004\bn\u0010eR$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bo\u0010D\u001a\u0004\bp\u00100\"\u0004\bq\u0010GR$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\br\u0010D\u001a\u0004\bs\u00100\"\u0004\bt\u0010GR$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bu\u0010>\u001a\u0004\bv\u0010@\"\u0004\bw\u0010BR(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bx\u0010[\u001a\u0004\by\u0010]\"\u0004\bz\u0010_R%\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R(\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0016\n\u0005\b\u0081\u0001\u0010|\u001a\u0005\b\u0082\u0001\u0010~\"\u0006\b\u0083\u0001\u0010\u0080\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0016\n\u0005\b\u0084\u0001\u0010|\u001a\u0005\b\u0085\u0001\u0010~\"\u0006\b\u0086\u0001\u0010\u0080\u0001R'\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010>\u001a\u0005\b\u0088\u0001\u0010@\"\u0005\b\u0089\u0001\u0010BR'\u0010 \u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010D\u001a\u0005\b\u008b\u0001\u00100\"\u0005\b\u008c\u0001\u0010GR(\u0010!\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0097\u000e¢\u0006\u0016\n\u0005\b\u008d\u0001\u0010|\u001a\u0005\b\u008e\u0001\u0010~\"\u0006\b\u008f\u0001\u0010\u0080\u0001R'\u0010\"\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010D\u001a\u0005\b\u0091\u0001\u00100\"\u0005\b\u0092\u0001\u0010GR'\u0010#\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010D\u001a\u0005\b\u0094\u0001\u00100\"\u0005\b\u0095\u0001\u0010GR'\u0010$\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010D\u001a\u0005\b\u0097\u0001\u00100\"\u0005\b\u0098\u0001\u0010GR'\u0010%\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010D\u001a\u0005\b\u009a\u0001\u00100\"\u0005\b\u009b\u0001\u0010GR'\u0010&\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010>\u001a\u0005\b\u009d\u0001\u0010@\"\u0005\b\u009e\u0001\u0010BR(\u0010'\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R'\u0010(\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u0010D\u001a\u0005\b¦\u0001\u00100\"\u0005\b§\u0001\u0010GR'\u0010)\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010D\u001a\u0005\b©\u0001\u00100\"\u0005\bª\u0001\u0010GR'\u0010*\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010D\u001a\u0005\b¬\u0001\u00100\"\u0005\b\u00ad\u0001\u0010GR'\u0010+\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010>\u001a\u0005\b¯\u0001\u0010@\"\u0005\b°\u0001\u0010BR'\u0010,\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010>\u001a\u0005\b²\u0001\u0010@\"\u0005\b³\u0001\u0010BR0\u0010º\u0001\u001a\u0005\u0018\u00010´\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010´\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R0\u0010À\u0001\u001a\u0005\u0018\u00010»\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010»\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R0\u0010Æ\u0001\u001a\u0005\u0018\u00010Á\u00012\n\u0010µ\u0001\u001a\u0005\u0018\u00010Á\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001¨\u0006Ç\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;", "uses", "", "isAdmitted", "", "ticketNo", "encryptTicketNo", "verificationValue", "ticketName", "ticketCode", "ticketAgeTypeValue", "ageDivName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AvailablePark;", "availableParks", "", "validTermDay", "designatedDateTicket", "annualPass", "ticketPrice", "ticketPrintStatusValue", "ticketSpecificCategoryValue", "ticketUsed", "Ljp/tokyodisneyresort/portalapp/domain/data/SpecifiedUseDate;", "specifiedUseDates", "Ljava/util/Date;", "useValidStartDate", "useValidEndDate", "expirationDate", "isValidTicket", "shoppingUseStatusValue", "shoppingUseDateTime", "buyerName", "nickname", "qrCode", "qrCodeWithMargin", "parkEnterSecurityFlg", "availableAllNight", "annotationHtml", "noticeHtml", "imageUrl", "isLinkedOtherAccount", "fsATicketFlg", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lio/realm/W;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;", "ho", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;", "Vo", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketUsedStatusResponseV3;)V", "b", "Ljava/lang/Boolean;", "ko", "()Ljava/lang/Boolean;", "no", "(Ljava/lang/Boolean;)V", "c", "Ljava/lang/String;", "zh", "No", "(Ljava/lang/String;)V", "d", "Ln", "vo", "e", "jo", "setVerificationValue", "f", "De", "Mo", "g", "Yn", "Lo", "h", "Xn", "Ko", "i", "xk", "oo", "j", "Lio/realm/W;", "In", "()Lio/realm/W;", "so", "(Lio/realm/W;)V", "k", "Ljava/lang/Integer;", "io", "()Ljava/lang/Integer;", "Wo", "(Ljava/lang/Integer;)V", "l", "Kn", "uo", "m", "Gn", "qo", "n", "Zn", "Oo", "o", "ao", "Po", "p", "co", "Ro", "q", "eo", "So", "r", "Wn", "Jo", "s", "Ljava/util/Date;", "go", "()Ljava/util/Date;", "Uo", "(Ljava/util/Date;)V", "t", "fo", "To", "u", "Mn", "wo", "v", "mo", "Xo", "w", "Vn", "Io", "x", "Tn", "Go", "y", "Jn", "to", "z", "ej", "Ao", "A", "O9", "Eo", "B", "Sn", "Fo", "C", "Qn", "Co", "D", "Z", "Hn", "()Z", "ro", "(Z)V", "E", "Fn", "po", "F", "Pn", "Bo", "G", "On", "yo", "H", "lo", "zo", "I", "Nn", "xo", "LL7/J0;", "value", "Rn", "()LL7/J0;", "Do", "(LL7/J0;)V", "printStatus", "LL7/K0;", "bo", "()LL7/K0;", "Qo", "(LL7/K0;)V", "ticketSpecificCategory", "LL7/v0;", "Un", "()LL7/v0;", "Ho", "(LL7/v0;)V", "shoppingUseStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TicketInfoV7 extends AbstractC3465c0 implements v4 {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    @c("qrCode")
    private String qrCode;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    @c("qrCodeWithMargin")
    private String qrCodeWithMargin;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    @c("parkEnterSecurityFlg")
    private Boolean parkEnterSecurityFlg;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    @c("availableAllNight")
    private boolean availableAllNight;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @c("annotationHtml")
    private String annotationHtml;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @c("noticeHtml")
    private String noticeHtml;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @c("isLinkedOtherAccount")
    private Boolean isLinkedOtherAccount;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @c("fsATicketFlg")
    private Boolean fsATicketFlg;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("uses")
    private TicketUsedStatusResponseV3 uses;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("isAdmitted")
    private Boolean isAdmitted;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("encryptTicketNo")
    private String encryptTicketNo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("verificationValue")
    private String verificationValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("ticketName")
    private String ticketName;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("ticketCode")
    private String ticketCode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("ageDiv")
    private String ticketAgeTypeValue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("ageDivName")
    private String ageDivName;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("availableParks")
    private W<AvailablePark> availableParks;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("validTermDay")
    private Integer validTermDay;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("designatedDateTicket")
    private Boolean designatedDateTicket;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("annualPass")
    private Boolean annualPass;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("ticketPrice")
    private Integer ticketPrice;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @c("printStatus")
    private String ticketPrintStatusValue;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @c("ticketSpecificCategory")
    private String ticketSpecificCategoryValue;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @c("ticketUsed")
    private Boolean ticketUsed;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @c("specifiedUseDates")
    private W<SpecifiedUseDate> specifiedUseDates;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @c("useValidStartDate")
    private Date useValidStartDate;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @c("useValidEndDate")
    private Date useValidEndDate;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @c("expirationDate")
    private Date expirationDate;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @c("isValid")
    private Boolean isValidTicket;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @c("shoppingUseStatus")
    private String shoppingUseStatusValue;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @c("shoppingUseDateTime")
    private Date shoppingUseDateTime;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @c("buyerName")
    private String buyerName;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @c("nickname")
    private String nickname;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketInfoV7() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, -1, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    public void Ao(String str) {
        U1(str);
    }

    public void B9(String str) {
        this.ticketPrintStatusValue = str;
    }

    public void Bo(String str) {
        Ig(str);
    }

    /* JADX INFO: renamed from: C9, reason: from getter */
    public Date getUseValidEndDate() {
        return this.useValidEndDate;
    }

    /* JADX INFO: renamed from: Ck, reason: from getter */
    public String getTicketPrintStatusValue() {
        return this.ticketPrintStatusValue;
    }

    public void Co(Boolean bool) {
        Ub(bool);
    }

    public String De() {
        return getTicketName();
    }

    public void Do(J0 j10) {
        Po(j10 != null ? j10.toString() : null);
    }

    /* JADX INFO: renamed from: E5, reason: from getter */
    public Integer getValidTermDay() {
        return this.validTermDay;
    }

    /* JADX INFO: renamed from: E7, reason: from getter */
    public Boolean getIsValidTicket() {
        return this.isValidTicket;
    }

    public void Eo(String str) {
        Z1(str);
    }

    /* JADX INFO: renamed from: Fb, reason: from getter */
    public Boolean getParkEnterSecurityFlg() {
        return this.parkEnterSecurityFlg;
    }

    /* JADX INFO: renamed from: Ff, reason: from getter */
    public String getNoticeHtml() {
        return this.noticeHtml;
    }

    public String Fn() {
        return getAnnotationHtml();
    }

    public void Fo(String str) {
        bg(str);
    }

    /* JADX INFO: renamed from: Gl, reason: from getter */
    public Boolean getAnnualPass() {
        return this.annualPass;
    }

    public Boolean Gn() {
        return getAnnualPass();
    }

    public void Go(Date date) {
        Pa(date);
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public boolean Hn() {
        return getAvailableAllNight();
    }

    public void Ho(v0 v0Var) {
        Io(v0Var != null ? v0Var.toString() : null);
    }

    public void I4(String str) {
        this.verificationValue = str;
    }

    /* JADX INFO: renamed from: I7, reason: from getter */
    public String getQrCodeWithMargin() {
        return this.qrCodeWithMargin;
    }

    public void Ig(String str) {
        this.noticeHtml = str;
    }

    public W<AvailablePark> In() {
        return getAvailableParks();
    }

    public void Io(String str) {
        kl(str);
    }

    public void J6(Date date) {
        this.useValidStartDate = date;
    }

    public void Jm(Boolean bool) {
        this.fsATicketFlg = bool;
    }

    public String Jn() {
        return getBuyerName();
    }

    public void Jo(W<SpecifiedUseDate> w10) {
        C4448t.f(w10, "<set-?>");
        Se(w10);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public void K1(String str) {
        this.ticketName = str;
    }

    public Boolean Kn() {
        return getDesignatedDateTicket();
    }

    public void Ko(String str) {
        Q1(str);
    }

    public void Li(Boolean bool) {
        this.annualPass = bool;
    }

    public String Ln() {
        return getEncryptTicketNo();
    }

    public void Lo(String str) {
        uf(str);
    }

    public Date Mn() {
        return getExpirationDate();
    }

    public void Mo(String str) {
        K1(str);
    }

    public void N1(String str) {
        this.ageDivName = str;
    }

    /* JADX INFO: renamed from: N3, reason: from getter */
    public Date getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: N9, reason: from getter */
    public String getShoppingUseStatusValue() {
        return this.shoppingUseStatusValue;
    }

    public void Na(String str) {
        this.buyerName = str;
    }

    public Boolean Nn() {
        return getFsATicketFlg();
    }

    public void No(String str) {
        C4448t.f(str, "<set-?>");
        H(str);
    }

    /* JADX INFO: renamed from: O1, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
    }

    public void O3(Date date) {
        this.expirationDate = date;
    }

    public String O9() {
        return getQrCode();
    }

    public String On() {
        return getImageUrl();
    }

    public void Oo(Integer num) {
        rk(num);
    }

    public void Pa(Date date) {
        this.shoppingUseDateTime = date;
    }

    public void Pi(Boolean bool) {
        this.ticketUsed = bool;
    }

    public String Pn() {
        return getNoticeHtml();
    }

    public void Po(String str) {
        B9(str);
    }

    public void Q1(String str) {
        this.ticketAgeTypeValue = str;
    }

    /* JADX INFO: renamed from: Q7, reason: from getter */
    public String getTicketSpecificCategoryValue() {
        return this.ticketSpecificCategoryValue;
    }

    public Boolean Qn() {
        return getParkEnterSecurityFlg();
    }

    public void Qo(K0 k10) {
        Ro(k10 != null ? k10.toString() : null);
    }

    /* JADX INFO: renamed from: Rc, reason: from getter */
    public String getAnnotationHtml() {
        return this.annotationHtml;
    }

    public J0 Rn() {
        for (J0 j10 : J0.values()) {
            if (C4448t.a(j10.getValue(), ao())) {
                return j10;
            }
        }
        return null;
    }

    public void Ro(String str) {
        ee(str);
    }

    /* JADX INFO: renamed from: S6, reason: from getter */
    public Boolean getFsATicketFlg() {
        return this.fsATicketFlg;
    }

    public void Se(W w10) {
        this.specifiedUseDates = w10;
    }

    public String Sn() {
        return getQrCodeWithMargin();
    }

    public void So(Boolean bool) {
        Pi(bool);
    }

    public void Tj(boolean z10) {
        this.availableAllNight = z10;
    }

    public Date Tn() {
        return getShoppingUseDateTime();
    }

    public void To(Date date) {
        Vi(date);
    }

    public void U1(String str) {
        this.nickname = str;
    }

    public void Ub(Boolean bool) {
        this.parkEnterSecurityFlg = bool;
    }

    public v0 Un() {
        for (v0 v0Var : v0.values()) {
            if (C4448t.a(v0Var.getValue(), Vn())) {
                return v0Var;
            }
        }
        return null;
    }

    public void Uo(Date date) {
        J6(date);
    }

    /* JADX INFO: renamed from: Va, reason: from getter */
    public TicketUsedStatusResponseV3 getUses() {
        return this.uses;
    }

    public void Vi(Date date) {
        this.useValidEndDate = date;
    }

    public String Vn() {
        return getShoppingUseStatusValue();
    }

    public void Vo(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3) {
        sd(ticketUsedStatusResponseV3);
    }

    public W<SpecifiedUseDate> Wn() {
        return getSpecifiedUseDates();
    }

    public void Wo(Integer num) {
        t5(num);
    }

    /* JADX INFO: renamed from: Xf, reason: from getter */
    public W getAvailableParks() {
        return this.availableParks;
    }

    public String Xn() {
        return getTicketAgeTypeValue();
    }

    public void Xo(Boolean bool) {
        m8(bool);
    }

    public String Yn() {
        return getTicketCode();
    }

    public void Z1(String str) {
        this.qrCode = str;
    }

    public Integer Zn() {
        return getTicketPrice();
    }

    public String ao() {
        return getTicketPrintStatusValue();
    }

    public void bg(String str) {
        this.qrCodeWithMargin = str;
    }

    public K0 bo() {
        for (K0 k10 : K0.values()) {
            if (C4448t.a(k10.getValue(), co())) {
                return k10;
            }
        }
        return null;
    }

    public void c1(String str) {
        this.encryptTicketNo = str;
    }

    public void cn(Boolean bool) {
        this.isLinkedOtherAccount = bool;
    }

    public String co() {
        return getTicketSpecificCategoryValue();
    }

    public void ee(String str) {
        this.ticketSpecificCategoryValue = str;
    }

    public String ej() {
        return getNickname();
    }

    public Boolean eo() {
        return getTicketUsed();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketInfoV7)) {
            return false;
        }
        TicketInfoV7 ticketInfoV7 = (TicketInfoV7) other;
        return C4448t.a(ho(), ticketInfoV7.ho()) && C4448t.a(ko(), ticketInfoV7.ko()) && C4448t.a(zh(), ticketInfoV7.zh()) && C4448t.a(Ln(), ticketInfoV7.Ln()) && C4448t.a(jo(), ticketInfoV7.jo()) && C4448t.a(De(), ticketInfoV7.De()) && C4448t.a(Yn(), ticketInfoV7.Yn()) && C4448t.a(Xn(), ticketInfoV7.Xn()) && C4448t.a(xk(), ticketInfoV7.xk()) && C4448t.a(In(), ticketInfoV7.In()) && C4448t.a(io(), ticketInfoV7.io()) && C4448t.a(Kn(), ticketInfoV7.Kn()) && C4448t.a(Gn(), ticketInfoV7.Gn()) && C4448t.a(Zn(), ticketInfoV7.Zn()) && C4448t.a(ao(), ticketInfoV7.ao()) && C4448t.a(co(), ticketInfoV7.co()) && C4448t.a(eo(), ticketInfoV7.eo()) && C4448t.a(Wn(), ticketInfoV7.Wn()) && C4448t.a(go(), ticketInfoV7.go()) && C4448t.a(fo(), ticketInfoV7.fo()) && C4448t.a(Mn(), ticketInfoV7.Mn()) && C4448t.a(mo(), ticketInfoV7.mo()) && C4448t.a(Vn(), ticketInfoV7.Vn()) && C4448t.a(Tn(), ticketInfoV7.Tn()) && C4448t.a(Jn(), ticketInfoV7.Jn()) && C4448t.a(ej(), ticketInfoV7.ej()) && C4448t.a(O9(), ticketInfoV7.O9()) && C4448t.a(Sn(), ticketInfoV7.Sn()) && C4448t.a(Qn(), ticketInfoV7.Qn()) && Hn() == ticketInfoV7.Hn() && C4448t.a(Fn(), ticketInfoV7.Fn()) && C4448t.a(Pn(), ticketInfoV7.Pn()) && C4448t.a(On(), ticketInfoV7.On()) && C4448t.a(lo(), ticketInfoV7.lo()) && C4448t.a(Nn(), ticketInfoV7.Nn());
    }

    /* JADX INFO: renamed from: f2, reason: from getter */
    public String getNickname() {
        return this.nickname;
    }

    public void fl(String str) {
        this.annotationHtml = str;
    }

    public Date fo() {
        return getUseValidEndDate();
    }

    /* JADX INFO: renamed from: g8, reason: from getter */
    public Date getShoppingUseDateTime() {
        return this.shoppingUseDateTime;
    }

    public Date go() {
        return getUseValidStartDate();
    }

    /* JADX INFO: renamed from: h2, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((ho() == null ? 0 : ho().hashCode()) * 31) + (ko() == null ? 0 : ko().hashCode())) * 31) + zh().hashCode()) * 31) + Ln().hashCode()) * 31) + jo().hashCode()) * 31) + (De() == null ? 0 : De().hashCode())) * 31) + (Yn() == null ? 0 : Yn().hashCode())) * 31) + (Xn() == null ? 0 : Xn().hashCode())) * 31) + (xk() == null ? 0 : xk().hashCode())) * 31) + In().hashCode()) * 31) + (io() == null ? 0 : io().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Zn() == null ? 0 : Zn().hashCode())) * 31) + (ao() == null ? 0 : ao().hashCode())) * 31) + (co() == null ? 0 : co().hashCode())) * 31) + (eo() == null ? 0 : eo().hashCode())) * 31) + Wn().hashCode()) * 31) + (go() == null ? 0 : go().hashCode())) * 31) + (fo() == null ? 0 : fo().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (mo() == null ? 0 : mo().hashCode())) * 31) + (Vn() == null ? 0 : Vn().hashCode())) * 31) + (Tn() == null ? 0 : Tn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (ej() == null ? 0 : ej().hashCode())) * 31) + (O9() == null ? 0 : O9().hashCode())) * 31) + (Sn() == null ? 0 : Sn().hashCode())) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + Boolean.hashCode(Hn())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + (lo() == null ? 0 : lo().hashCode())) * 31) + (Nn() != null ? Nn().hashCode() : 0);
    }

    public void hg(Boolean bool) {
        this.designatedDateTicket = bool;
    }

    public TicketUsedStatusResponseV3 ho() {
        return getUses();
    }

    /* JADX INFO: renamed from: ik, reason: from getter */
    public boolean getAvailableAllNight() {
        return this.availableAllNight;
    }

    public Integer io() {
        return getValidTermDay();
    }

    public String jo() {
        return getVerificationValue();
    }

    /* JADX INFO: renamed from: kd, reason: from getter */
    public Boolean getIsLinkedOtherAccount() {
        return this.isLinkedOtherAccount;
    }

    public void kl(String str) {
        this.shoppingUseStatusValue = str;
    }

    public Boolean ko() {
        return getIsAdmitted();
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public String getEncryptTicketNo() {
        return this.encryptTicketNo;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    public String getTicketAgeTypeValue() {
        return this.ticketAgeTypeValue;
    }

    /* JADX INFO: renamed from: lm, reason: from getter */
    public Boolean getIsAdmitted() {
        return this.isAdmitted;
    }

    public Boolean lo() {
        return getIsLinkedOtherAccount();
    }

    public void m8(Boolean bool) {
        this.isValidTicket = bool;
    }

    public Boolean mo() {
        return getIsValidTicket();
    }

    public void no(Boolean bool) {
        w7(bool);
    }

    public void oc(W w10) {
        this.availableParks = w10;
    }

    public void oo(String str) {
        N1(str);
    }

    public void po(String str) {
        fl(str);
    }

    /* JADX INFO: renamed from: qm, reason: from getter */
    public W getSpecifiedUseDates() {
        return this.specifiedUseDates;
    }

    public void qo(Boolean bool) {
        Li(bool);
    }

    public void rk(Integer num) {
        this.ticketPrice = num;
    }

    public void ro(boolean z10) {
        Tj(z10);
    }

    public void sd(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3) {
        this.uses = ticketUsedStatusResponseV3;
    }

    /* JADX INFO: renamed from: si, reason: from getter */
    public String getTicketCode() {
        return this.ticketCode;
    }

    public void so(W<AvailablePark> w10) {
        C4448t.f(w10, "<set-?>");
        oc(w10);
    }

    public void t5(Integer num) {
        this.validTermDay = num;
    }

    public void to(String str) {
        Na(str);
    }

    public String toString() {
        return "TicketInfoV7(uses=" + ho() + ", isAdmitted=" + ko() + ", ticketNo=" + zh() + ", encryptTicketNo=" + Ln() + ", verificationValue=" + jo() + ", ticketName=" + De() + ", ticketCode=" + Yn() + ", ticketAgeTypeValue=" + Xn() + ", ageDivName=" + xk() + ", availableParks=" + In() + ", validTermDay=" + io() + ", designatedDateTicket=" + Kn() + ", annualPass=" + Gn() + ", ticketPrice=" + Zn() + ", ticketPrintStatusValue=" + ao() + ", ticketSpecificCategoryValue=" + co() + ", ticketUsed=" + eo() + ", specifiedUseDates=" + Wn() + ", useValidStartDate=" + go() + ", useValidEndDate=" + fo() + ", expirationDate=" + Mn() + ", isValidTicket=" + mo() + ", shoppingUseStatusValue=" + Vn() + ", shoppingUseDateTime=" + Tn() + ", buyerName=" + Jn() + ", nickname=" + ej() + ", qrCode=" + O9() + ", qrCodeWithMargin=" + Sn() + ", parkEnterSecurityFlg=" + Qn() + ", availableAllNight=" + Hn() + ", annotationHtml=" + Fn() + ", noticeHtml=" + Pn() + ", imageUrl=" + On() + ", isLinkedOtherAccount=" + lo() + ", fsATicketFlg=" + Nn() + ")";
    }

    /* JADX INFO: renamed from: u4, reason: from getter */
    public String getVerificationValue() {
        return this.verificationValue;
    }

    public void uf(String str) {
        this.ticketCode = str;
    }

    public void uo(Boolean bool) {
        hg(bool);
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    public void vo(String str) {
        C4448t.f(str, "<set-?>");
        c1(str);
    }

    /* JADX INFO: renamed from: w4, reason: from getter */
    public Date getUseValidStartDate() {
        return this.useValidStartDate;
    }

    public void w7(Boolean bool) {
        this.isAdmitted = bool;
    }

    public void wo(Date date) {
        O3(date);
    }

    /* JADX INFO: renamed from: xi, reason: from getter */
    public Integer getTicketPrice() {
        return this.ticketPrice;
    }

    public String xk() {
        return getAgeDivName();
    }

    public void xo(Boolean bool) {
        Jm(bool);
    }

    /* JADX INFO: renamed from: yc, reason: from getter */
    public String getBuyerName() {
        return this.buyerName;
    }

    public void yo(String str) {
        K0(str);
    }

    /* JADX INFO: renamed from: z7, reason: from getter */
    public Boolean getDesignatedDateTicket() {
        return this.designatedDateTicket;
    }

    /* JADX INFO: renamed from: zd, reason: from getter */
    public Boolean getTicketUsed() {
        return this.ticketUsed;
    }

    public String zh() {
        return getTicketNo();
    }

    public void zo(Boolean bool) {
        cn(bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TicketInfoV7(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, W w10, Integer num, Boolean bool2, Boolean bool3, Integer num2, String str8, String str9, Boolean bool4, W w11, Date date, Date date2, Date date3, Boolean bool5, String str10, Date date4, String str11, String str12, String str13, String str14, Boolean bool6, boolean z10, String str15, String str16, String str17, Boolean bool7, Boolean bool8, int i10, int i11, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : ticketUsedStatusResponseV3, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? "" : str2, (i10 & 16) == 0 ? str3 : "", (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & 512) != 0 ? new W() : w10, (i10 & 1024) != 0 ? null : num, (i10 & 2048) != 0 ? null : bool2, (i10 & 4096) != 0 ? null : bool3, (i10 & 8192) != 0 ? null : num2, (i10 & 16384) != 0 ? null : str8, (i10 & 32768) != 0 ? null : str9, (i10 & 65536) != 0 ? null : bool4, (i10 & 131072) != 0 ? new W() : w11, (i10 & 262144) != 0 ? null : date, (i10 & 524288) != 0 ? null : date2, (i10 & 1048576) != 0 ? null : date3, (i10 & 2097152) != 0 ? null : bool5, (i10 & 4194304) != 0 ? null : str10, (i10 & 8388608) != 0 ? null : date4, (i10 & 16777216) != 0 ? null : str11, (i10 & 33554432) != 0 ? null : str12, (i10 & 67108864) != 0 ? null : str13, (i10 & 134217728) != 0 ? null : str14, (i10 & 268435456) != 0 ? null : bool6, (i10 & 536870912) != 0 ? false : z10, (i10 & 1073741824) != 0 ? null : str15, (i10 & Integer.MIN_VALUE) != 0 ? null : str16, (i11 & 1) != 0 ? null : str17, (i11 & 2) != 0 ? null : bool7, (i11 & 4) != 0 ? null : bool8);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TicketInfoV7(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3, Boolean bool, String ticketNo, String encryptTicketNo, String verificationValue, String str, String str2, String str3, String str4, W<AvailablePark> availableParks, Integer num, Boolean bool2, Boolean bool3, Integer num2, String str5, String str6, Boolean bool4, W<SpecifiedUseDate> specifiedUseDates, Date date, Date date2, Date date3, Boolean bool5, String str7, Date date4, String str8, String str9, String str10, String str11, Boolean bool6, boolean z10, String str12, String str13, String str14, Boolean bool7, Boolean bool8) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(encryptTicketNo, "encryptTicketNo");
        C4448t.f(verificationValue, "verificationValue");
        C4448t.f(availableParks, "availableParks");
        C4448t.f(specifiedUseDates, "specifiedUseDates");
        if (this instanceof o) {
            ((o) this).jj();
        }
        sd(ticketUsedStatusResponseV3);
        w7(bool);
        H(ticketNo);
        c1(encryptTicketNo);
        I4(verificationValue);
        K1(str);
        uf(str2);
        Q1(str3);
        N1(str4);
        oc(availableParks);
        t5(num);
        hg(bool2);
        Li(bool3);
        rk(num2);
        B9(str5);
        ee(str6);
        Pi(bool4);
        Se(specifiedUseDates);
        J6(date);
        Vi(date2);
        O3(date3);
        m8(bool5);
        kl(str7);
        Pa(date4);
        Na(str8);
        U1(str9);
        Z1(str10);
        bg(str11);
        Ub(bool6);
        Tj(z10);
        fl(str12);
        Ig(str13);
        K0(str14);
        cn(bool7);
        Jm(bool8);
    }
}
