package com.disney.wdpro.zootopia_ui_lib.acp;

import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.ZootopiaMailBoxSetting;
import com.disney.wdpro.support.acp.model.ZootopiaShareSetting;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\t\n\u000b\f\rB\u001d\b\u0004\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils;", "", "map", "", "", "<init>", "(Ljava/util/Map;)V", "getMap", "()Ljava/util/Map;", "TicketListAcp", "ActivateErrorAcp", "Common", "ShareSettingAcp", "MailBoxAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$Common;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$MailBoxAcp;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ShareSettingAcp;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$TicketListAcp;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ZootopiaExpansionAcpUtils {
    private final Map<String, String> map;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "errorTitle", "", "getErrorTitle", "()Ljava/lang/String;", "invalidTicket", "getInvalidTicket", "nonParkEntry", "getNonParkEntry", "ticketUsed", "getTicketUsed", "zidNotFound", "getZidNotFound", "zidActivated", "getZidActivated", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActivateErrorAcp extends ZootopiaExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public ActivateErrorAcp(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> zootopiaTicketList = acpUtils.getZootopiaTicketList();
            Intrinsics.checkNotNullExpressionValue(zootopiaTicketList, "getZootopiaTicketList(...)");
            super(zootopiaTicketList, null);
        }

        public final String getErrorTitle() {
            String str = getMap().get("zootopia.activate.error.common.title");
            return str == null ? "" : str;
        }

        public final String getInvalidTicket() {
            String str = getMap().get("zootopia.activate.error.invalidTicket");
            return str == null ? "" : str;
        }

        public final String getNonParkEntry() {
            String str = getMap().get("zootopia.activate.error.nonParkEntry");
            return str == null ? "" : str;
        }

        public final String getTicketUsed() {
            String str = getMap().get("zootopia.activate.error.ticketUsed");
            return str == null ? "" : str;
        }

        public final String getZidActivated() {
            String str = getMap().get("zootopia.activate.error.zidActivated");
            return str == null ? "" : str;
        }

        public final String getZidNotFound() {
            String str = getMap().get("zootopia.activate.error.zidNotFound");
            return str == null ? "" : str;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$Common;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "errorBannerTitle", "", "getErrorBannerTitle", "()Ljava/lang/String;", "errorBannerMessage", "getErrorBannerMessage", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Common extends ZootopiaExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public Common(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> zootopiaTicketList = acpUtils.getZootopiaTicketList();
            Intrinsics.checkNotNullExpressionValue(zootopiaTicketList, "getZootopiaTicketList(...)");
            super(zootopiaTicketList, null);
        }

        public final String getErrorBannerMessage() {
            String str = getMap().get("zootopia.common.error.banner.message");
            return str == null ? "" : str;
        }

        public final String getErrorBannerTitle() {
            String str = getMap().get("zootopia.common.error.banner.title");
            return str == null ? "" : str;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$MailBoxAcp;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "zootopiaMailBoxSetting", "Lcom/disney/wdpro/support/acp/model/ZootopiaMailBoxSetting;", "getMailBoxBackground", "", "speciesShortName", "getMailBoxSpeciesClaw", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MailBoxAcp extends ZootopiaExpansionAcpUtils {
        private final ZootopiaMailBoxSetting zootopiaMailBoxSetting;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MailBoxAcp(ACPUtils acpUtils) {
            super(MapsKt.emptyMap(), null);
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            this.zootopiaMailBoxSetting = acpUtils.getZootopiaNativeContentProperties().getZootopiaMailBoxSetting();
        }

        public final String getMailBoxBackground(String speciesShortName) {
            Map<String, String> mailBoxBackground;
            ZootopiaMailBoxSetting zootopiaMailBoxSetting = this.zootopiaMailBoxSetting;
            if (zootopiaMailBoxSetting == null || (mailBoxBackground = zootopiaMailBoxSetting.getMailBoxBackground()) == null) {
                return null;
            }
            return mailBoxBackground.get("mailbox_background_" + speciesShortName);
        }

        public final String getMailBoxSpeciesClaw(String speciesShortName) {
            Map<String, String> mailBoxSpeciesClaw;
            ZootopiaMailBoxSetting zootopiaMailBoxSetting = this.zootopiaMailBoxSetting;
            if (zootopiaMailBoxSetting == null || (mailBoxSpeciesClaw = zootopiaMailBoxSetting.getMailBoxSpeciesClaw()) == null) {
                return null;
            }
            return mailBoxSpeciesClaw.get("mailbox_claw_" + speciesShortName);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ShareSettingAcp;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "zootopiaShareSetting", "Lcom/disney/wdpro/support/acp/model/ZootopiaShareSetting;", "miniprogramID", "", "getMiniprogramID", "()Ljava/lang/String;", "thumb", "getThumb", "webpageUrl", "getWebpageUrl", "miniProgramType", "getMiniProgramType", "shareErrorContent", "getShareErrorContent", "ztvShareTitle", "getZtvShareTitle", "ztvShareThumb", "getZtvShareThumb", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShareSettingAcp extends ZootopiaExpansionAcpUtils {
        private final ZootopiaShareSetting zootopiaShareSetting;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareSettingAcp(ACPUtils acpUtils) {
            super(MapsKt.emptyMap(), null);
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            this.zootopiaShareSetting = acpUtils.getZootopiaShareSetting();
        }

        public final String getMiniProgramType() {
            String miniprogramType;
            ZootopiaShareSetting zootopiaShareSetting = this.zootopiaShareSetting;
            return (zootopiaShareSetting == null || (miniprogramType = zootopiaShareSetting.getMiniprogramType()) == null) ? "" : miniprogramType;
        }

        public final String getMiniprogramID() {
            String miniprogramID;
            ZootopiaShareSetting zootopiaShareSetting = this.zootopiaShareSetting;
            return (zootopiaShareSetting == null || (miniprogramID = zootopiaShareSetting.getMiniprogramID()) == null) ? "" : miniprogramID;
        }

        public final String getShareErrorContent() {
            String shareErrorContent;
            ZootopiaShareSetting zootopiaShareSetting = this.zootopiaShareSetting;
            return (zootopiaShareSetting == null || (shareErrorContent = zootopiaShareSetting.getShareErrorContent()) == null) ? "" : shareErrorContent;
        }

        public final String getThumb() {
            String thumb;
            ZootopiaShareSetting zootopiaShareSetting = this.zootopiaShareSetting;
            return (zootopiaShareSetting == null || (thumb = zootopiaShareSetting.getThumb()) == null) ? "" : thumb;
        }

        public final String getWebpageUrl() {
            String webpageUrl;
            ZootopiaShareSetting zootopiaShareSetting = this.zootopiaShareSetting;
            return (zootopiaShareSetting == null || (webpageUrl = zootopiaShareSetting.getWebpageUrl()) == null) ? "" : webpageUrl;
        }

        public final String getZtvShareThumb() {
            String zootopiaZTVWechatImage;
            ZootopiaShareSetting zootopiaShareSetting = this.zootopiaShareSetting;
            return (zootopiaShareSetting == null || (zootopiaZTVWechatImage = zootopiaShareSetting.getZootopiaZTVWechatImage()) == null) ? "" : zootopiaZTVWechatImage;
        }

        public final String getZtvShareTitle() {
            String zootopiaZTVWechatTitle;
            ZootopiaShareSetting zootopiaShareSetting = this.zootopiaShareSetting;
            return (zootopiaShareSetting == null || (zootopiaZTVWechatTitle = zootopiaShareSetting.getZootopiaZTVWechatTitle()) == null) ? "" : zootopiaZTVWechatTitle;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$TicketListAcp;", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "pageName", "", "getPageName", "()Ljava/lang/String;", "linkTicket", "getLinkTicket", "notInPark", "getNotInPark", "usedTag", "getUsedTag", "usedHint", "getUsedHint", "activeConfirmButton", "getActiveConfirmButton", "invalidTag", "getInvalidTag", "invalidHint", "getInvalidHint", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TicketListAcp extends ZootopiaExpansionAcpUtils {
        /* JADX WARN: Illegal instructions before constructor call */
        public TicketListAcp(ACPUtils acpUtils) {
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
            Map<String, String> zootopiaTicketList = acpUtils.getZootopiaTicketList();
            Intrinsics.checkNotNullExpressionValue(zootopiaTicketList, "getZootopiaTicketList(...)");
            super(zootopiaTicketList, null);
        }

        public final String getActiveConfirmButton() {
            String str = getMap().get("zootopia.ticketList.confirmBtn");
            return str == null ? "" : str;
        }

        public final String getInvalidHint() {
            String str = getMap().get("zootopia.ticketList.invalid.hint");
            return str == null ? "" : str;
        }

        public final String getInvalidTag() {
            String str = getMap().get("zootopia.ticketList.invalid.tag");
            return str == null ? "" : str;
        }

        public final String getLinkTicket() {
            String str = getMap().get("zootopia.ticketList.bindTicketBtn");
            return str == null ? "" : str;
        }

        public final String getNotInPark() {
            String str = getMap().get("zootopia.ticketList.notInPark.tag");
            return str == null ? "" : str;
        }

        public final String getPageName() {
            String str = getMap().get("zootopia.ticketList.pageName");
            return str == null ? "" : str;
        }

        public final String getUsedHint() {
            String str = getMap().get("zootopia.ticketList.used.hint");
            return str == null ? "" : str;
        }

        public final String getUsedTag() {
            String str = getMap().get("zootopia.ticketList.used.tag");
            return str == null ? "" : str;
        }
    }

    private ZootopiaExpansionAcpUtils(Map<String, String> map) {
        this.map = map;
    }

    public /* synthetic */ ZootopiaExpansionAcpUtils(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    protected final Map<String, String> getMap() {
        return this.map;
    }
}
