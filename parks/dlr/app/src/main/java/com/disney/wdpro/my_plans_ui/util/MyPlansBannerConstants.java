package com.disney.wdpro.my_plans_ui.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/MyPlansBannerConstants;", "", "<init>", "()V", MyPlansBannerConstants.LOADING_MY_PLANS_LANDING, "", MyPlansBannerConstants.CANCELLING_EEC_RESERVATION, MyPlansBannerConstants.RESERVATION_CANCELLED_SUCCESSFULLY, MyPlansBannerConstants.LOADING_EEC_PLAN_FROM_DATABASE, "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansBannerConstants {

    @NotNull
    public static final String CANCELLING_EEC_RESERVATION = "CANCELLING_EEC_RESERVATION";

    @NotNull
    public static final MyPlansBannerConstants INSTANCE = new MyPlansBannerConstants();

    @NotNull
    public static final String LOADING_EEC_PLAN_FROM_DATABASE = "LOADING_EEC_PLAN_FROM_DATABASE";

    @NotNull
    public static final String LOADING_MY_PLANS_LANDING = "LOADING_MY_PLANS_LANDING";

    @NotNull
    public static final String RESERVATION_CANCELLED_SUCCESSFULLY = "RESERVATION_CANCELLED_SUCCESSFULLY";

    private MyPlansBannerConstants() {
    }
}
