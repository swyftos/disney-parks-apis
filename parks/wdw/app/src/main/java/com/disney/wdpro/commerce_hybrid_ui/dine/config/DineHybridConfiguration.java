package com.disney.wdpro.commerce_hybrid_ui.dine.config;

import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridCommonConfiguration;
import java.util.Locale;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/config/DineHybridConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridCommonConfiguration;", "dineHelpDeskPhoneNumber", "", "getDineHelpDeskPhoneNumber", "()Ljava/lang/String;", AdmissionOverviewConstants.ANALYTICS_CONVERSATION_ID, "getConversationId", "originalDeviceLocale", "Ljava/util/Locale;", "getOriginalDeviceLocale", "()Ljava/util/Locale;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineHybridConfiguration extends CommerceHybridCommonConfiguration {
    @Nullable
    String getConversationId();

    @Nullable
    String getDineHelpDeskPhoneNumber();

    @Nullable
    Locale getOriginalDeviceLocale();
}
