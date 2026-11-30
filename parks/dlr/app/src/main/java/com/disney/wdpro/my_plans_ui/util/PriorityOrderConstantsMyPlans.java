package com.disney.wdpro.my_plans_ui.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/PriorityOrderConstantsMyPlans;", "", "<init>", "()V", "RESORT_ORDER_LEVEL", "", "PARK_RESERVATION_ORDER_LEVEL", "FASTPASS_STANDARD_ORDER_LEVEL", "DINING_ORDER_LEVEL", "EEC_ORDER_LEVEL", "FASTPASS_NON_STANDARD_ORDER_LEVEL", "NON_BOOKABLE_ORDER_LEVEL", "PERSONAL_SCHEDULE_ITINERARY_LEVEL", "FDS_ORDER_LEVEL", "LINE_ENTITLEMENT_ORDER_LEVEL", "DEFAULT", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PriorityOrderConstantsMyPlans {
    public static final int DEFAULT = 20;
    public static final int DINING_ORDER_LEVEL = 5;
    public static final int EEC_ORDER_LEVEL = 6;
    public static final int FASTPASS_NON_STANDARD_ORDER_LEVEL = 7;
    public static final int FASTPASS_STANDARD_ORDER_LEVEL = 4;
    public static final int FDS_ORDER_LEVEL = 10;

    @NotNull
    public static final PriorityOrderConstantsMyPlans INSTANCE = new PriorityOrderConstantsMyPlans();
    public static final int LINE_ENTITLEMENT_ORDER_LEVEL = 11;
    public static final int NON_BOOKABLE_ORDER_LEVEL = 8;
    public static final int PARK_RESERVATION_ORDER_LEVEL = 3;
    public static final int PERSONAL_SCHEDULE_ITINERARY_LEVEL = 9;
    public static final int RESORT_ORDER_LEVEL = 2;

    private PriorityOrderConstantsMyPlans() {
    }
}
