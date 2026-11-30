package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config;

import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridCommonConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0005¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridCommonConfiguration;", "ucHelpDeskPhoneNumber", "", "getUcHelpDeskPhoneNumber", "()Ljava/lang/String;", "bypassPayment", "", "getBypassPayment", "()Ljava/lang/Boolean;", "useMock", "getUseMock", "isScreenRecordingEnabled", AdmissionOverviewConstants.ANALYTICS_CONVERSATION_ID, "getConversationId", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UniversalCheckoutConfiguration extends CommerceHybridCommonConfiguration {
    @Nullable
    Boolean getBypassPayment();

    @Nullable
    String getConversationId();

    @Nullable
    String getUcHelpDeskPhoneNumber();

    @Nullable
    Boolean getUseMock();

    @Nullable
    Boolean isScreenRecordingEnabled();
}
