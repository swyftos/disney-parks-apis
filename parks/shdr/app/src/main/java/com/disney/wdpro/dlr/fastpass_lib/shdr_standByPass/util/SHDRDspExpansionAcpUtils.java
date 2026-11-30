package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.support.acp.ACPUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\t\n\u000b\f\rB\u001d\b\u0004\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils;", "", "map", "", "", "<init>", "(Ljava/util/Map;)V", "getMap", "()Ljava/util/Map;", "CreateParty", "ChooseAnExperience", "ReviewAndConfirm", "DSPExperienceDetailCopy", "Common", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ChooseAnExperience;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$Common;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$CreateParty;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$DSPExperienceDetailCopy;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ReviewAndConfirm;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRDspExpansionAcpUtils {
    private final Map<String, String> map;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u0011\u0010\u001c\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ChooseAnExperience;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "pageName", "", "getPageName", "()Ljava/lang/String;", FacialPassConstants.KEY_REQUEST_GUEST_NUMBER, "getGuestNumber", "editParty", "getEditParty", "exchangeCategory", "getExchangeCategory", "notAvailableNotice", "getNotAvailableNotice", "dpaTitle", "getDpaTitle", "dpaContent", "getDpaContent", "conflictDialogTitle", "getConflictDialogTitle", "conflictDialogMessage", "getConflictDialogMessage", "conflictDialogActiveButton", "getConflictDialogActiveButton", "conflictDialogInactiveButton", "getConflictDialogInactiveButton", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChooseAnExperience extends SHDRDspExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public ChooseAnExperience(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> standByPassCopy = acpUtils.getStandByPassCopy();
            Intrinsics.checkNotNullExpressionValue(standByPassCopy, "getStandByPassCopy(...)");
            super(standByPassCopy, null);
        }

        public final String getConflictDialogActiveButton() {
            String str = getMap().get("sbp.chooseAnExperience.conflictDialog.activeButton");
            return str == null ? "" : str;
        }

        public final String getConflictDialogInactiveButton() {
            String str = getMap().get("sbp.chooseAnExperience.conflictDialog.inactiveButton");
            return str == null ? "" : str;
        }

        public final String getConflictDialogMessage() {
            String str = getMap().get("sbp.chooseAnExperience.conflictDialog.message");
            return str == null ? "" : str;
        }

        public final String getConflictDialogTitle() {
            String str = getMap().get("sbp.chooseAnExperience.conflictDialog.title");
            return str == null ? "" : str;
        }

        public final String getDpaContent() {
            String str = getMap().get("sbp.chooseAnExperience.dpa.content");
            return str == null ? "" : str;
        }

        public final String getDpaTitle() {
            String str = getMap().get("sbp.chooseAnExperience.dpa.title");
            return str == null ? "" : str;
        }

        public final String getEditParty() {
            String str = getMap().get("sbp.chooseAnExperience.editParty");
            return str == null ? "" : str;
        }

        public final String getExchangeCategory() {
            String str = getMap().get("sbp.chooseAnExperience.exchangeCategory");
            return str == null ? "" : str;
        }

        public final String getGuestNumber() {
            String str = getMap().get("sbp.chooseAnExperience.guestNumber");
            return str == null ? "" : str;
        }

        public final String getNotAvailableNotice() {
            String str = getMap().get("sbp.chooseAnExperience.notAvailableNotice");
            return str == null ? "" : str;
        }

        public final String getPageName() {
            String str = getMap().get("sbp.chooseAnExperience.pageName");
            return str == null ? "" : str;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$Common;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "errorBannerTitle", "", "getErrorBannerTitle", "()Ljava/lang/String;", "errorBannerMessage", "getErrorBannerMessage", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Common extends SHDRDspExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public Common(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> standByPassCopy = acpUtils.getStandByPassCopy();
            Intrinsics.checkNotNullExpressionValue(standByPassCopy, "getStandByPassCopy(...)");
            super(standByPassCopy, null);
        }

        public final String getErrorBannerMessage() {
            String str = getMap().get("sbp.common.error.banner.message");
            return str == null ? "" : str;
        }

        public final String getErrorBannerTitle() {
            String str = getMap().get("sbp.common.error.banner.title");
            return str == null ? "" : str;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$CreateParty;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "pageName", "", "getPageName", "()Ljava/lang/String;", "linkTicket", "getLinkTicket", "notInPark", "getNotInPark", "nextSelection", "getNextSelection", "nextSelectionNotice", "getNextSelectionNotice", "nextSelectionLimit", "getNextSelectionLimit", "nextSelectionLimitNotice", "getNextSelectionLimitNotice", "activeConfirmButton", "getActiveConfirmButton", "inactiveConfirmButton", "getInactiveConfirmButton", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CreateParty extends SHDRDspExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public CreateParty(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> standByPassCopy = acpUtils.getStandByPassCopy();
            Intrinsics.checkNotNullExpressionValue(standByPassCopy, "getStandByPassCopy(...)");
            super(standByPassCopy, null);
        }

        public final String getActiveConfirmButton() {
            String str = getMap().get("sbp.createParty.confirmButton.active");
            return str == null ? "" : str;
        }

        public final String getInactiveConfirmButton() {
            String str = getMap().get("sbp.createParty.confirmButton.inactive");
            return str == null ? "" : str;
        }

        public final String getLinkTicket() {
            String str = getMap().get("sbp.createParty.linkTicket");
            return str == null ? "" : str;
        }

        public final String getNextSelection() {
            String str = getMap().get("sbp.createParty.nextSelection");
            return str == null ? "" : str;
        }

        public final String getNextSelectionLimit() {
            String str = getMap().get("sbp.createParty.nextSelectionLimit");
            return str == null ? "" : str;
        }

        public final String getNextSelectionLimitNotice() {
            String str = getMap().get("sbp.createParty.nextSelectionLimit.notice");
            return str == null ? "" : str;
        }

        public final String getNextSelectionNotice() {
            String str = getMap().get("sbp.createParty.nextSelection.notice");
            return str == null ? "" : str;
        }

        public final String getNotInPark() {
            String str = getMap().get("sbp.createParty.notInPark");
            return str == null ? "" : str;
        }

        public final String getPageName() {
            String str = getMap().get("sbp.createParty.pageName");
            return str == null ? "" : str;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$DSPExperienceDetailCopy;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "pageName", "", "getPageName", "()Ljava/lang/String;", "title", "getTitle", "message", "getMessage", "notAvailableNotice", "getNotAvailableNotice", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DSPExperienceDetailCopy extends SHDRDspExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public DSPExperienceDetailCopy(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> standByPassCopy = acpUtils.getStandByPassCopy();
            Intrinsics.checkNotNullExpressionValue(standByPassCopy, "getStandByPassCopy(...)");
            super(standByPassCopy, null);
        }

        public final String getMessage() {
            String str = getMap().get("sbp.experienceDetail.banner.message");
            return str == null ? "" : str;
        }

        public final String getNotAvailableNotice() {
            String str = getMap().get("sbp.experienceDetail.notAvailableNotice");
            return str == null ? "" : str;
        }

        public final String getPageName() {
            String str = getMap().get("sbp.experienceDetail.pageName");
            return str == null ? "" : str;
        }

        public final String getTitle() {
            String str = getMap().get("sbp.experienceDetail.banner.title");
            return str == null ? "" : str;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ReviewAndConfirm;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "pageName", "", "getPageName", "()Ljava/lang/String;", "partyTitle", "getPartyTitle", "confirmButton", "getConfirmButton", "nextSelectionNotice", "getNextSelectionNotice", "notAvailableNotice", "getNotAvailableNotice", "dialogTitle", "getDialogTitle", "dialogMessage", "getDialogMessage", "dialogActiveButton", "getDialogActiveButton", "dialogInactiveButton", "getDialogInactiveButton", "bottomNotice", "getBottomNotice", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ReviewAndConfirm extends SHDRDspExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public ReviewAndConfirm(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> standByPassCopy = acpUtils.getStandByPassCopy();
            Intrinsics.checkNotNullExpressionValue(standByPassCopy, "getStandByPassCopy(...)");
            super(standByPassCopy, null);
        }

        public final String getBottomNotice() {
            String str = getMap().get("sbp.reviewAndConfirm.bottomNotice");
            return str == null ? "" : str;
        }

        public final String getConfirmButton() {
            String str = getMap().get("sbp.reviewAndConfirm.confirmButton");
            return str == null ? "" : str;
        }

        public final String getDialogActiveButton() {
            String str = getMap().get("sbp.reviewAndConfirm.successDialog.activeButton");
            return str == null ? "" : str;
        }

        public final String getDialogInactiveButton() {
            String str = getMap().get("sbp.reviewAndConfirm.successDialog.inactiveButton");
            return str == null ? "" : str;
        }

        public final String getDialogMessage() {
            String str = getMap().get("sbp.reviewAndConfirm.successDialog.message");
            return str == null ? "" : str;
        }

        public final String getDialogTitle() {
            String str = getMap().get("sbp.reviewAndConfirm.successDialog.title");
            return str == null ? "" : str;
        }

        public final String getNextSelectionNotice() {
            String str = getMap().get("sbp.reviewAndConfirm.nextSelectionNotice");
            return str == null ? "" : str;
        }

        public final String getNotAvailableNotice() {
            String str = getMap().get("sbp.reviewAndConfirm.notAvailableNotice");
            return str == null ? "" : str;
        }

        public final String getPageName() {
            String str = getMap().get("sbp.reviewAndConfirm.pageName");
            return str == null ? "" : str;
        }

        public final String getPartyTitle() {
            String str = getMap().get("sbp.reviewAndConfirm.partyTitle");
            return str == null ? "" : str;
        }
    }

    private SHDRDspExpansionAcpUtils(Map<String, String> map) {
        this.map = map;
    }

    public /* synthetic */ SHDRDspExpansionAcpUtils(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    protected final Map<String, String> getMap() {
        return this.map;
    }
}
