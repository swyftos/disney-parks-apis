package com.disney.wdpro.zootopia_ui_lib.http;

import com.disney.wdpro.zootopia_ui_lib.acp.ZootopiaExpansionAcpUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u0003H&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle;", "", "defaultErrorMessage", "", "activateErrorAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;)V", "getDefaultErrorMessage", "()Ljava/lang/String;", "getActivateErrorAcp", "()Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "getErrorMessage", "NonParkEntry", "InvalidTicket", "TicketAlreadyUsed", "ZidNotFound", "ZidHasActivated", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$InvalidTicket;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$NonParkEntry;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$TicketAlreadyUsed;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$ZidHasActivated;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$ZidNotFound;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ZootopiaApiErrorCodeStyle {
    private final ZootopiaExpansionAcpUtils.ActivateErrorAcp activateErrorAcp;
    private final String defaultErrorMessage;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$InvalidTicket;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle;", "defaultErrorMessage", "", "acpUtils", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;)V", "getErrorMessage", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InvalidTicket extends ZootopiaApiErrorCodeStyle {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidTicket(String defaultErrorMessage, ZootopiaExpansionAcpUtils.ActivateErrorAcp acpUtils) {
            super(defaultErrorMessage, acpUtils, null);
            Intrinsics.checkNotNullParameter(defaultErrorMessage, "defaultErrorMessage");
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiErrorCodeStyle
        public String getErrorMessage() {
            String invalidTicket = getActivateErrorAcp().getInvalidTicket();
            return invalidTicket.length() == 0 ? getDefaultErrorMessage() : invalidTicket;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$NonParkEntry;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle;", "defaultErrorMessage", "", "acpUtils", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;)V", "getErrorMessage", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NonParkEntry extends ZootopiaApiErrorCodeStyle {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NonParkEntry(String defaultErrorMessage, ZootopiaExpansionAcpUtils.ActivateErrorAcp acpUtils) {
            super(defaultErrorMessage, acpUtils, null);
            Intrinsics.checkNotNullParameter(defaultErrorMessage, "defaultErrorMessage");
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiErrorCodeStyle
        public String getErrorMessage() {
            String nonParkEntry = getActivateErrorAcp().getNonParkEntry();
            return nonParkEntry.length() == 0 ? getDefaultErrorMessage() : nonParkEntry;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$TicketAlreadyUsed;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle;", "defaultErrorMessage", "", "acpUtils", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;)V", "getErrorMessage", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TicketAlreadyUsed extends ZootopiaApiErrorCodeStyle {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketAlreadyUsed(String defaultErrorMessage, ZootopiaExpansionAcpUtils.ActivateErrorAcp acpUtils) {
            super(defaultErrorMessage, acpUtils, null);
            Intrinsics.checkNotNullParameter(defaultErrorMessage, "defaultErrorMessage");
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiErrorCodeStyle
        public String getErrorMessage() {
            String ticketUsed = getActivateErrorAcp().getTicketUsed();
            return ticketUsed.length() == 0 ? getDefaultErrorMessage() : ticketUsed;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$ZidHasActivated;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle;", "defaultErrorMessage", "", "acpUtils", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;)V", "getErrorMessage", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ZidHasActivated extends ZootopiaApiErrorCodeStyle {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZidHasActivated(String defaultErrorMessage, ZootopiaExpansionAcpUtils.ActivateErrorAcp acpUtils) {
            super(defaultErrorMessage, acpUtils, null);
            Intrinsics.checkNotNullParameter(defaultErrorMessage, "defaultErrorMessage");
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiErrorCodeStyle
        public String getErrorMessage() {
            String zidActivated = getActivateErrorAcp().getZidActivated();
            return zidActivated.length() == 0 ? getDefaultErrorMessage() : zidActivated;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle$ZidNotFound;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCodeStyle;", "defaultErrorMessage", "", "acpUtils", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$ActivateErrorAcp;)V", "getErrorMessage", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ZidNotFound extends ZootopiaApiErrorCodeStyle {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZidNotFound(String defaultErrorMessage, ZootopiaExpansionAcpUtils.ActivateErrorAcp acpUtils) {
            super(defaultErrorMessage, acpUtils, null);
            Intrinsics.checkNotNullParameter(defaultErrorMessage, "defaultErrorMessage");
            Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiErrorCodeStyle
        public String getErrorMessage() {
            String zidNotFound = getActivateErrorAcp().getZidNotFound();
            return zidNotFound.length() == 0 ? getDefaultErrorMessage() : zidNotFound;
        }
    }

    private ZootopiaApiErrorCodeStyle(String str, ZootopiaExpansionAcpUtils.ActivateErrorAcp activateErrorAcp) {
        this.defaultErrorMessage = str;
        this.activateErrorAcp = activateErrorAcp;
    }

    public /* synthetic */ ZootopiaApiErrorCodeStyle(String str, ZootopiaExpansionAcpUtils.ActivateErrorAcp activateErrorAcp, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, activateErrorAcp);
    }

    protected final ZootopiaExpansionAcpUtils.ActivateErrorAcp getActivateErrorAcp() {
        return this.activateErrorAcp;
    }

    protected final String getDefaultErrorMessage() {
        return this.defaultErrorMessage;
    }

    public abstract String getErrorMessage();
}
