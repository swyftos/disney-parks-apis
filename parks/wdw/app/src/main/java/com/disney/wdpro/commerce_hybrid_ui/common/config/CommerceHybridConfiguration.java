package com.disney.wdpro.commerce_hybrid_ui.common.config;

import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.config.APHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.dine.config.DineHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.config.ParkReservationsConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0095\u0001\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0016\u0010\n\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0013\u0010#R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/config/APHybridConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/config/EnchantingExtrasConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/config/TicketSalesHybridConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/config/DineHybridConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/config/ParkReservationsConfiguration;", "destinationCode", "", "apHelpDeskPhoneNumber", "eecHelpDeskPhoneNumber", "ticketHelpDeskPhoneNumber", "ticketSalesSellableDate", "Ljava/util/Calendar;", AdmissionOverviewConstants.ANALYTICS_CONVERSATION_ID, "ucHelpDeskPhoneNumber", "bypassPayment", "", "useMock", "isScreenRecordingEnabled", "dineHelpDeskPhoneNumber", "originalDeviceLocale", "Ljava/util/Locale;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Locale;)V", "getDestinationCode", "()Ljava/lang/String;", "getApHelpDeskPhoneNumber", "getEecHelpDeskPhoneNumber", "getTicketHelpDeskPhoneNumber", "getTicketSalesSellableDate", "()Ljava/util/Calendar;", "getConversationId", "getUcHelpDeskPhoneNumber", "getBypassPayment", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUseMock", "getDineHelpDeskPhoneNumber", "getOriginalDeviceLocale", "()Ljava/util/Locale;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceHybridConfiguration implements APHybridConfiguration, EnchantingExtrasConfiguration, TicketSalesHybridConfiguration, UniversalCheckoutConfiguration, DineHybridConfiguration, ParkReservationsConfiguration {

    @Nullable
    private final String apHelpDeskPhoneNumber;

    @Nullable
    private final Boolean bypassPayment;

    @Nullable
    private final String conversationId;

    @NotNull
    private final String destinationCode;

    @Nullable
    private final String dineHelpDeskPhoneNumber;

    @Nullable
    private final String eecHelpDeskPhoneNumber;

    @Nullable
    private final Boolean isScreenRecordingEnabled;

    @Nullable
    private final Locale originalDeviceLocale;

    @Nullable
    private final String ticketHelpDeskPhoneNumber;

    @Nullable
    private final Calendar ticketSalesSellableDate;

    @Nullable
    private final String ucHelpDeskPhoneNumber;

    @Nullable
    private final Boolean useMock;

    public CommerceHybridConfiguration() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.annual_passes.config.APHybridConfiguration
    @Nullable
    public String getApHelpDeskPhoneNumber() {
        return this.apHelpDeskPhoneNumber;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration
    @Nullable
    public Boolean getBypassPayment() {
        return this.bypassPayment;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConfiguration, com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration, com.disney.wdpro.commerce_hybrid_ui.dine.config.DineHybridConfiguration
    @Nullable
    public String getConversationId() {
        return this.conversationId;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridCommonConfiguration
    @NotNull
    public String getDestinationCode() {
        return this.destinationCode;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.config.DineHybridConfiguration
    @Nullable
    public String getDineHelpDeskPhoneNumber() {
        return this.dineHelpDeskPhoneNumber;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConfiguration
    @Nullable
    public String getEecHelpDeskPhoneNumber() {
        return this.eecHelpDeskPhoneNumber;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.config.DineHybridConfiguration
    @Nullable
    public Locale getOriginalDeviceLocale() {
        return this.originalDeviceLocale;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConfiguration
    @Nullable
    public String getTicketHelpDeskPhoneNumber() {
        return this.ticketHelpDeskPhoneNumber;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConfiguration
    @Nullable
    public Calendar getTicketSalesSellableDate() {
        return this.ticketSalesSellableDate;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration
    @Nullable
    public String getUcHelpDeskPhoneNumber() {
        return this.ucHelpDeskPhoneNumber;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration
    @Nullable
    public Boolean getUseMock() {
        return this.useMock;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration
    @Nullable
    /* JADX INFO: renamed from: isScreenRecordingEnabled, reason: from getter */
    public Boolean getIsScreenRecordingEnabled() {
        return this.isScreenRecordingEnabled;
    }

    public CommerceHybridConfiguration(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Calendar calendar, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String str7, @Nullable Locale locale) {
        Intrinsics.checkNotNullParameter(str, "destinationCode");
        this.destinationCode = str;
        this.apHelpDeskPhoneNumber = str2;
        this.eecHelpDeskPhoneNumber = str3;
        this.ticketHelpDeskPhoneNumber = str4;
        this.ticketSalesSellableDate = calendar;
        this.conversationId = str5;
        this.ucHelpDeskPhoneNumber = str6;
        this.bypassPayment = bool;
        this.useMock = bool2;
        this.isScreenRecordingEnabled = bool3;
        this.dineHelpDeskPhoneNumber = str7;
        this.originalDeviceLocale = locale;
    }

    public /* synthetic */ CommerceHybridConfiguration(String str, String str2, String str3, String str4, Calendar calendar, String str5, String str6, Boolean bool, Boolean bool2, Boolean bool3, String str7, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CommerceHybridConstants.WDW_DESTINATION_CODE : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : calendar, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? null : bool2, (i & 512) != 0 ? null : bool3, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : locale);
    }
}
