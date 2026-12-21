package p088g8;

import L7.EnumC1451l;
import L7.EnumC1457q;
import L7.H0;
import R7.a;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: g8.c, reason: from toString */
/* JADX INFO: compiled from: PremierAccessEntitlementInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b4\b\u0086\b\u0018\u0000 N2\u00020\u0001:\u0001\u001fBu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001aR\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010.R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u0018\"\u0004\b1\u0010.R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010\r\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b9\u0010\u0018\"\u0004\b:\u0010.R\"\u0010\u000e\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u0010.R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010+\u001a\u0004\bE\u0010\u0018\"\u0004\bF\u0010.R$\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010+\u001a\u0004\bH\u0010\u0018\"\u0004\bI\u0010.R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lg8/c;", "LR7/a;", "", "canCancel", "Ljava/util/Date;", "nextSelectionTime", "", "nextSelectionTimeResId", "", "ticketNo", "ticketName", "LL7/H0;", "ageDiv", "ageDivName", "entitlementId", "LL7/q;", "useStatus", "nickname", "qrCode", "LL7/l;", "facilityCategory", "<init>", "(ZLjava/util/Date;ILjava/lang/String;Ljava/lang/String;LL7/H0;Ljava/lang/String;Ljava/lang/String;LL7/q;Ljava/lang/String;Ljava/lang/String;LL7/l;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getCanCancel", "()Z", "b", "Ljava/util/Date;", "G9", "()Ljava/util/Date;", "c", "I", "sj", "d", "Ljava/lang/String;", "zh", "setTicketNo", "(Ljava/lang/String;)V", "e", "De", "setTicketName", "f", "LL7/H0;", "Pk", "()LL7/H0;", "setAgeDiv", "(LL7/H0;)V", "g", "xk", "setAgeDivName", "h", "Ul", "setEntitlementId", "i", "LL7/q;", "T8", "()LL7/q;", "setUseStatus", "(LL7/q;)V", "j", "ej", "setNickname", "k", "O9", "setQrCode", "l", "LL7/l;", "getFacilityCategory", "()LL7/l;", "m", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessEntitlementInfo implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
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

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: g8.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PremierAccessEntitlementInfo.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lg8/c$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;", "entitlement", "LL7/l;", "facilityCategory", "", "canCancel", "Ljava/util/Date;", "nextSelectionTime", "Lg8/c;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2;LL7/l;ZLjava/util/Date;)Lg8/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final PremierAccessEntitlementInfo a(PremierAccessEntitlementV2 entitlement, EnumC1451l facilityCategory, boolean canCancel, Date nextSelectionTime) {
            C4448t.f(entitlement, "entitlement");
            C4448t.f(facilityCategory, "facilityCategory");
            return new PremierAccessEntitlementInfo(canCancel, nextSelectionTime, R$string.label_premier_access_select_ticket_next_selection, entitlement.getTicketNo(), entitlement.getTicketName(), entitlement.getAgeDiv(), entitlement.getAgeDivName(), entitlement.getEntitlementId(), entitlement.getUseStatus(), entitlement.getNickname(), entitlement.getQrCode(), facilityCategory);
        }

        private Companion() {
        }
    }

    public PremierAccessEntitlementInfo(boolean z10, Date date, int i10, String ticketNo, String str, H0 h10, String str2, String entitlementId, EnumC1457q enumC1457q, String str3, String str4, EnumC1451l facilityCategory) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(entitlementId, "entitlementId");
        C4448t.f(facilityCategory, "facilityCategory");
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
        this.facilityCategory = facilityCategory;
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
        if (!(other instanceof PremierAccessEntitlementInfo)) {
            return false;
        }
        PremierAccessEntitlementInfo premierAccessEntitlementInfo = (PremierAccessEntitlementInfo) other;
        return this.canCancel == premierAccessEntitlementInfo.canCancel && C4448t.a(this.nextSelectionTime, premierAccessEntitlementInfo.nextSelectionTime) && this.nextSelectionTimeResId == premierAccessEntitlementInfo.nextSelectionTimeResId && C4448t.a(this.ticketNo, premierAccessEntitlementInfo.ticketNo) && C4448t.a(this.ticketName, premierAccessEntitlementInfo.ticketName) && this.ageDiv == premierAccessEntitlementInfo.ageDiv && C4448t.a(this.ageDivName, premierAccessEntitlementInfo.ageDivName) && C4448t.a(this.entitlementId, premierAccessEntitlementInfo.entitlementId) && this.useStatus == premierAccessEntitlementInfo.useStatus && C4448t.a(this.nickname, premierAccessEntitlementInfo.nickname) && C4448t.a(this.qrCode, premierAccessEntitlementInfo.qrCode) && this.facilityCategory == premierAccessEntitlementInfo.facilityCategory;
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
        return ((iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.facilityCategory.hashCode();
    }

    @Override // R7.a
    /* JADX INFO: renamed from: sj, reason: from getter */
    public int getNextSelectionTimeResId() {
        return this.nextSelectionTimeResId;
    }

    public String toString() {
        return "PremierAccessEntitlementInfo(canCancel=" + this.canCancel + ", nextSelectionTime=" + this.nextSelectionTime + ", nextSelectionTimeResId=" + this.nextSelectionTimeResId + ", ticketNo=" + this.ticketNo + ", ticketName=" + this.ticketName + ", ageDiv=" + this.ageDiv + ", ageDivName=" + this.ageDivName + ", entitlementId=" + this.entitlementId + ", useStatus=" + this.useStatus + ", nickname=" + this.nickname + ", qrCode=" + this.qrCode + ", facilityCategory=" + this.facilityCategory + ")";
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
