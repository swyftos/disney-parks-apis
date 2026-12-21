package R7;

import L7.EnumC1457q;
import L7.H0;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: R7.n, reason: from toString */
/* JADX INFO: compiled from: FastPassNonStandardEntitlementInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b0\b\u0086\b\u0018\u0000 H2\u00020\u0001:\u0001\u001dBm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0018R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010,R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010)\u001a\u0004\b.\u0010\u0016\"\u0004\b/\u0010,R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\r\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010)\u001a\u0004\b7\u0010\u0016\"\u0004\b8\u0010,R\"\u0010\u000e\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010)\u001a\u0004\b:\u0010\u0016\"\u0004\b;\u0010,R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010)\u001a\u0004\bC\u0010\u0016\"\u0004\bD\u0010,R$\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010)\u001a\u0004\bF\u0010\u0016\"\u0004\bG\u0010,¨\u0006I"}, d2 = {"LR7/n;", "LR7/a;", "", "canCancel", "Ljava/util/Date;", "nextSelectionTime", "", "nextSelectionTimeResId", "", "ticketNo", "ticketName", "LL7/H0;", "ageDiv", "ageDivName", "entitlementId", "LL7/q;", "useStatus", "nickname", "qrCode", "<init>", "(ZLjava/util/Date;ILjava/lang/String;Ljava/lang/String;LL7/H0;Ljava/lang/String;Ljava/lang/String;LL7/q;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getCanCancel", "()Z", "b", "Ljava/util/Date;", "G9", "()Ljava/util/Date;", "c", "I", "sj", "d", "Ljava/lang/String;", "zh", "setTicketNo", "(Ljava/lang/String;)V", "e", "De", "setTicketName", "f", "LL7/H0;", "Pk", "()LL7/H0;", "setAgeDiv", "(LL7/H0;)V", "g", "xk", "setAgeDivName", "h", "Ul", "setEntitlementId", "i", "LL7/q;", "T8", "()LL7/q;", "setUseStatus", "(LL7/q;)V", "j", "ej", "setNickname", "k", "O9", "setQrCode", "l", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FastPassNonStandardEntitlementInfo implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean canCancel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date nextSelectionTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int nextSelectionTimeResId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String ticketNo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String ticketName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private H0 ageDiv;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private String ageDivName;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private String entitlementId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private EnumC1457q useStatus;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private String nickname;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private String qrCode;

    /* JADX INFO: renamed from: R7.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassNonStandardEntitlementInfo.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LR7/n$a;", "", "<init>", "()V", "LM7/b;", "entitlement", "", "canCancel", "Ljava/util/Date;", "nextSelectionTime", "LR7/n;", "a", "(LM7/b;ZLjava/util/Date;)LR7/n;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final FastPassNonStandardEntitlementInfo a(M7.b entitlement, boolean canCancel, Date nextSelectionTime) {
            C4448t.f(entitlement, "entitlement");
            return new FastPassNonStandardEntitlementInfo(canCancel, nextSelectionTime, R$string.label_fastpass_select_ticket_next_selection, entitlement.getTicketNo(), entitlement.getTicketName(), entitlement.getAgeDiv(), entitlement.getAgeDivName(), entitlement.getEntitlementId(), entitlement.getUseStatus(), entitlement.getNickname(), entitlement.getQrCode());
        }

        private Companion() {
        }
    }

    public FastPassNonStandardEntitlementInfo(boolean z10, Date date, int i10, String ticketNo, String str, H0 h10, String str2, String entitlementId, EnumC1457q enumC1457q, String str3, String str4) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(entitlementId, "entitlementId");
        this.canCancel = z10;
        this.nextSelectionTime = date;
        this.nextSelectionTimeResId = i10;
        this.ticketNo = ticketNo;
        this.ticketName = str;
        this.ageDiv = h10;
        this.ageDivName = str2;
        this.entitlementId = entitlementId;
        this.useStatus = enumC1457q;
        this.nickname = str3;
        this.qrCode = str4;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: De, reason: from getter */
    public String getTicketName() {
        return this.ticketName;
    }

    @Override // R7.a
    /* JADX INFO: renamed from: G9, reason: from getter */
    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    @Override // R7.a
    public String Nh(Context context) {
        return a.C0112a.a(this, context);
    }

    @Override // M7.b
    /* JADX INFO: renamed from: O9, reason: from getter */
    public String getQrCode() {
        return this.qrCode;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: Pk, reason: from getter */
    public H0 getAgeDiv() {
        return this.ageDiv;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: T8, reason: from getter */
    public EnumC1457q getUseStatus() {
        return this.useStatus;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: Ul, reason: from getter */
    public String getEntitlementId() {
        return this.entitlementId;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: ej, reason: from getter */
    public String getNickname() {
        return this.nickname;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardEntitlementInfo)) {
            return false;
        }
        FastPassNonStandardEntitlementInfo fastPassNonStandardEntitlementInfo = (FastPassNonStandardEntitlementInfo) other;
        return this.canCancel == fastPassNonStandardEntitlementInfo.canCancel && C4448t.a(this.nextSelectionTime, fastPassNonStandardEntitlementInfo.nextSelectionTime) && this.nextSelectionTimeResId == fastPassNonStandardEntitlementInfo.nextSelectionTimeResId && C4448t.a(this.ticketNo, fastPassNonStandardEntitlementInfo.ticketNo) && C4448t.a(this.ticketName, fastPassNonStandardEntitlementInfo.ticketName) && this.ageDiv == fastPassNonStandardEntitlementInfo.ageDiv && C4448t.a(this.ageDivName, fastPassNonStandardEntitlementInfo.ageDivName) && C4448t.a(this.entitlementId, fastPassNonStandardEntitlementInfo.entitlementId) && this.useStatus == fastPassNonStandardEntitlementInfo.useStatus && C4448t.a(this.nickname, fastPassNonStandardEntitlementInfo.nickname) && C4448t.a(this.qrCode, fastPassNonStandardEntitlementInfo.qrCode);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.canCancel) * 31;
        Date date = this.nextSelectionTime;
        int iHashCode2 = (((((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + Integer.hashCode(this.nextSelectionTimeResId)) * 31) + this.ticketNo.hashCode()) * 31;
        String str = this.ticketName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        H0 h10 = this.ageDiv;
        int iHashCode4 = (iHashCode3 + (h10 == null ? 0 : h10.hashCode())) * 31;
        String str2 = this.ageDivName;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.entitlementId.hashCode()) * 31;
        EnumC1457q enumC1457q = this.useStatus;
        int iHashCode6 = (iHashCode5 + (enumC1457q == null ? 0 : enumC1457q.hashCode())) * 31;
        String str3 = this.nickname;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.qrCode;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // R7.a
    /* JADX INFO: renamed from: sj, reason: from getter */
    public int getNextSelectionTimeResId() {
        return this.nextSelectionTimeResId;
    }

    public String toString() {
        return "FastPassNonStandardEntitlementInfo(canCancel=" + this.canCancel + ", nextSelectionTime=" + this.nextSelectionTime + ", nextSelectionTimeResId=" + this.nextSelectionTimeResId + ", ticketNo=" + this.ticketNo + ", ticketName=" + this.ticketName + ", ageDiv=" + this.ageDiv + ", ageDivName=" + this.ageDivName + ", entitlementId=" + this.entitlementId + ", useStatus=" + this.useStatus + ", nickname=" + this.nickname + ", qrCode=" + this.qrCode + ")";
    }

    @Override // M7.b
    /* JADX INFO: renamed from: xk, reason: from getter */
    public String getAgeDivName() {
        return this.ageDivName;
    }

    @Override // M7.b
    /* JADX INFO: renamed from: zh, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }
}
