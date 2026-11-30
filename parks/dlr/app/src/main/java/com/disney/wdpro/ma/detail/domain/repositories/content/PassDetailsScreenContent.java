package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003J\t\u00102\u001a\u00020\u0013HÆ\u0003J\t\u00103\u001a\u00020\u0013HÆ\u0003Jm\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020:HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "", "parkPass", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/ParkPassTypeContent;", MADetailCMSLabelInfo.DAS, "Lcom/disney/wdpro/ma/detail/domain/repositories/content/DASTypeContent;", MADetailCMSLabelInfo.FDS, "Lcom/disney/wdpro/ma/detail/domain/repositories/content/FDSTypeContent;", MADetailCMSLabelInfo.RDS, "Lcom/disney/wdpro/ma/detail/domain/repositories/content/RDSTypeContent;", MADetailCMSLabelInfo.LRT, "Lcom/disney/wdpro/ma/detail/domain/repositories/content/LRTTypeContent;", MADetailCMSLabelInfo.RHB, "Lcom/disney/wdpro/ma/detail/domain/repositories/content/RHBTypeContent;", MADetailCMSLabelInfo.OTHER, "Lcom/disney/wdpro/ma/detail/domain/repositories/content/OTHERTypeContent;", "common", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;", "whatsThisSection", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/WhatsThisContent;", "whatsThisRHBSection", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/repositories/content/ParkPassTypeContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/DASTypeContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/FDSTypeContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/RDSTypeContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/LRTTypeContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/RHBTypeContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/OTHERTypeContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/WhatsThisContent;Lcom/disney/wdpro/ma/detail/domain/repositories/content/WhatsThisContent;)V", "getParkPass", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/ParkPassTypeContent;", "getDas", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/DASTypeContent;", "getFds", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/FDSTypeContent;", "getRds", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/RDSTypeContent;", "getLrt", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/LRTTypeContent;", "getRhb", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/RHBTypeContent;", "getOther", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/OTHERTypeContent;", "getCommon", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;", "getWhatsThisSection", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/WhatsThisContent;", "getWhatsThisRHBSection", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class PassDetailsScreenContent {

    @NotNull
    private final PassDetailsCommonContent common;

    @NotNull
    private final DASTypeContent das;

    @NotNull
    private final FDSTypeContent fds;

    @NotNull
    private final LRTTypeContent lrt;

    @NotNull
    private final OTHERTypeContent other;

    @NotNull
    private final ParkPassTypeContent parkPass;

    @NotNull
    private final RDSTypeContent rds;

    @NotNull
    private final RHBTypeContent rhb;

    @NotNull
    private final WhatsThisContent whatsThisRHBSection;

    @NotNull
    private final WhatsThisContent whatsThisSection;

    public PassDetailsScreenContent(@NotNull ParkPassTypeContent parkPassTypeContent, @NotNull DASTypeContent dASTypeContent, @NotNull FDSTypeContent fDSTypeContent, @NotNull RDSTypeContent rDSTypeContent, @NotNull LRTTypeContent lRTTypeContent, @NotNull RHBTypeContent rHBTypeContent, @NotNull OTHERTypeContent oTHERTypeContent, @NotNull PassDetailsCommonContent passDetailsCommonContent, @NotNull WhatsThisContent whatsThisContent, @NotNull WhatsThisContent whatsThisContent2) {
        Intrinsics.checkNotNullParameter(parkPassTypeContent, "parkPass");
        Intrinsics.checkNotNullParameter(dASTypeContent, MADetailCMSLabelInfo.DAS);
        Intrinsics.checkNotNullParameter(fDSTypeContent, MADetailCMSLabelInfo.FDS);
        Intrinsics.checkNotNullParameter(rDSTypeContent, MADetailCMSLabelInfo.RDS);
        Intrinsics.checkNotNullParameter(lRTTypeContent, MADetailCMSLabelInfo.LRT);
        Intrinsics.checkNotNullParameter(rHBTypeContent, MADetailCMSLabelInfo.RHB);
        Intrinsics.checkNotNullParameter(oTHERTypeContent, MADetailCMSLabelInfo.OTHER);
        Intrinsics.checkNotNullParameter(passDetailsCommonContent, "common");
        Intrinsics.checkNotNullParameter(whatsThisContent, "whatsThisSection");
        Intrinsics.checkNotNullParameter(whatsThisContent2, "whatsThisRHBSection");
        this.parkPass = parkPassTypeContent;
        this.das = dASTypeContent;
        this.fds = fDSTypeContent;
        this.rds = rDSTypeContent;
        this.lrt = lRTTypeContent;
        this.rhb = rHBTypeContent;
        this.other = oTHERTypeContent;
        this.common = passDetailsCommonContent;
        this.whatsThisSection = whatsThisContent;
        this.whatsThisRHBSection = whatsThisContent2;
    }

    public static /* synthetic */ PassDetailsScreenContent copy$default(PassDetailsScreenContent passDetailsScreenContent, ParkPassTypeContent parkPassTypeContent, DASTypeContent dASTypeContent, FDSTypeContent fDSTypeContent, RDSTypeContent rDSTypeContent, LRTTypeContent lRTTypeContent, RHBTypeContent rHBTypeContent, OTHERTypeContent oTHERTypeContent, PassDetailsCommonContent passDetailsCommonContent, WhatsThisContent whatsThisContent, WhatsThisContent whatsThisContent2, int i, Object obj) {
        if ((i & 1) != 0) {
            parkPassTypeContent = passDetailsScreenContent.parkPass;
        }
        if ((i & 2) != 0) {
            dASTypeContent = passDetailsScreenContent.das;
        }
        if ((i & 4) != 0) {
            fDSTypeContent = passDetailsScreenContent.fds;
        }
        if ((i & 8) != 0) {
            rDSTypeContent = passDetailsScreenContent.rds;
        }
        if ((i & 16) != 0) {
            lRTTypeContent = passDetailsScreenContent.lrt;
        }
        if ((i & 32) != 0) {
            rHBTypeContent = passDetailsScreenContent.rhb;
        }
        if ((i & 64) != 0) {
            oTHERTypeContent = passDetailsScreenContent.other;
        }
        if ((i & 128) != 0) {
            passDetailsCommonContent = passDetailsScreenContent.common;
        }
        if ((i & 256) != 0) {
            whatsThisContent = passDetailsScreenContent.whatsThisSection;
        }
        if ((i & 512) != 0) {
            whatsThisContent2 = passDetailsScreenContent.whatsThisRHBSection;
        }
        WhatsThisContent whatsThisContent3 = whatsThisContent;
        WhatsThisContent whatsThisContent4 = whatsThisContent2;
        OTHERTypeContent oTHERTypeContent2 = oTHERTypeContent;
        PassDetailsCommonContent passDetailsCommonContent2 = passDetailsCommonContent;
        LRTTypeContent lRTTypeContent2 = lRTTypeContent;
        RHBTypeContent rHBTypeContent2 = rHBTypeContent;
        return passDetailsScreenContent.copy(parkPassTypeContent, dASTypeContent, fDSTypeContent, rDSTypeContent, lRTTypeContent2, rHBTypeContent2, oTHERTypeContent2, passDetailsCommonContent2, whatsThisContent3, whatsThisContent4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ParkPassTypeContent getParkPass() {
        return this.parkPass;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final WhatsThisContent getWhatsThisRHBSection() {
        return this.whatsThisRHBSection;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DASTypeContent getDas() {
        return this.das;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FDSTypeContent getFds() {
        return this.fds;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RDSTypeContent getRds() {
        return this.rds;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LRTTypeContent getLrt() {
        return this.lrt;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RHBTypeContent getRhb() {
        return this.rhb;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OTHERTypeContent getOther() {
        return this.other;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PassDetailsCommonContent getCommon() {
        return this.common;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WhatsThisContent getWhatsThisSection() {
        return this.whatsThisSection;
    }

    @NotNull
    public final PassDetailsScreenContent copy(@NotNull ParkPassTypeContent parkPass, @NotNull DASTypeContent das, @NotNull FDSTypeContent fds, @NotNull RDSTypeContent rds, @NotNull LRTTypeContent lrt, @NotNull RHBTypeContent rhb, @NotNull OTHERTypeContent other, @NotNull PassDetailsCommonContent common, @NotNull WhatsThisContent whatsThisSection, @NotNull WhatsThisContent whatsThisRHBSection) {
        Intrinsics.checkNotNullParameter(parkPass, "parkPass");
        Intrinsics.checkNotNullParameter(das, MADetailCMSLabelInfo.DAS);
        Intrinsics.checkNotNullParameter(fds, MADetailCMSLabelInfo.FDS);
        Intrinsics.checkNotNullParameter(rds, MADetailCMSLabelInfo.RDS);
        Intrinsics.checkNotNullParameter(lrt, MADetailCMSLabelInfo.LRT);
        Intrinsics.checkNotNullParameter(rhb, MADetailCMSLabelInfo.RHB);
        Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
        Intrinsics.checkNotNullParameter(common, "common");
        Intrinsics.checkNotNullParameter(whatsThisSection, "whatsThisSection");
        Intrinsics.checkNotNullParameter(whatsThisRHBSection, "whatsThisRHBSection");
        return new PassDetailsScreenContent(parkPass, das, fds, rds, lrt, rhb, other, common, whatsThisSection, whatsThisRHBSection);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassDetailsScreenContent)) {
            return false;
        }
        PassDetailsScreenContent passDetailsScreenContent = (PassDetailsScreenContent) other;
        return Intrinsics.areEqual(this.parkPass, passDetailsScreenContent.parkPass) && Intrinsics.areEqual(this.das, passDetailsScreenContent.das) && Intrinsics.areEqual(this.fds, passDetailsScreenContent.fds) && Intrinsics.areEqual(this.rds, passDetailsScreenContent.rds) && Intrinsics.areEqual(this.lrt, passDetailsScreenContent.lrt) && Intrinsics.areEqual(this.rhb, passDetailsScreenContent.rhb) && Intrinsics.areEqual(this.other, passDetailsScreenContent.other) && Intrinsics.areEqual(this.common, passDetailsScreenContent.common) && Intrinsics.areEqual(this.whatsThisSection, passDetailsScreenContent.whatsThisSection) && Intrinsics.areEqual(this.whatsThisRHBSection, passDetailsScreenContent.whatsThisRHBSection);
    }

    @NotNull
    public final PassDetailsCommonContent getCommon() {
        return this.common;
    }

    @NotNull
    public final DASTypeContent getDas() {
        return this.das;
    }

    @NotNull
    public final FDSTypeContent getFds() {
        return this.fds;
    }

    @NotNull
    public final LRTTypeContent getLrt() {
        return this.lrt;
    }

    @NotNull
    public final OTHERTypeContent getOther() {
        return this.other;
    }

    @NotNull
    public final ParkPassTypeContent getParkPass() {
        return this.parkPass;
    }

    @NotNull
    public final RDSTypeContent getRds() {
        return this.rds;
    }

    @NotNull
    public final RHBTypeContent getRhb() {
        return this.rhb;
    }

    @NotNull
    public final WhatsThisContent getWhatsThisRHBSection() {
        return this.whatsThisRHBSection;
    }

    @NotNull
    public final WhatsThisContent getWhatsThisSection() {
        return this.whatsThisSection;
    }

    public int hashCode() {
        return (((((((((((((((((this.parkPass.hashCode() * 31) + this.das.hashCode()) * 31) + this.fds.hashCode()) * 31) + this.rds.hashCode()) * 31) + this.lrt.hashCode()) * 31) + this.rhb.hashCode()) * 31) + this.other.hashCode()) * 31) + this.common.hashCode()) * 31) + this.whatsThisSection.hashCode()) * 31) + this.whatsThisRHBSection.hashCode();
    }

    @NotNull
    public String toString() {
        return "PassDetailsScreenContent(parkPass=" + this.parkPass + ", das=" + this.das + ", fds=" + this.fds + ", rds=" + this.rds + ", lrt=" + this.lrt + ", rhb=" + this.rhb + ", other=" + this.other + ", common=" + this.common + ", whatsThisSection=" + this.whatsThisSection + ", whatsThisRHBSection=" + this.whatsThisRHBSection + ")";
    }
}
