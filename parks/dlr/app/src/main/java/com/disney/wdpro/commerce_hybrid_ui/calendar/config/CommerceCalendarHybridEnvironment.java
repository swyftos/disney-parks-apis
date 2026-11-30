package com.disney.wdpro.commerce_hybrid_ui.calendar.config;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridCommonEnvironment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/config/CommerceCalendarHybridEnvironment;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridCommonEnvironment;", "hybridAdmissionCalendarUrl", "", "getHybridAdmissionCalendarUrl", "()Ljava/lang/String;", "hybridReservationViewCancelUrl", "getHybridReservationViewCancelUrl", "hybridReservationReserveDaysUrl", "getHybridReservationReserveDaysUrl", "hybridReservationInjectionUrl", "getHybridReservationInjectionUrl", "hybridReservationTokenUrl", "getHybridReservationTokenUrl", "hybridReservationBaseUrl", "getHybridReservationBaseUrl", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CommerceCalendarHybridEnvironment extends CommerceHybridCommonEnvironment {
    @Nullable
    String getHybridAdmissionCalendarUrl();

    @Nullable
    String getHybridReservationBaseUrl();

    @Nullable
    String getHybridReservationInjectionUrl();

    @Nullable
    String getHybridReservationReserveDaysUrl();

    @Nullable
    String getHybridReservationTokenUrl();

    @Nullable
    String getHybridReservationViewCancelUrl();
}
