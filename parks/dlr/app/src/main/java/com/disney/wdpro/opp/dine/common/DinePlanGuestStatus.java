package com.disney.wdpro.opp.dine.common;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface DinePlanGuestStatus {
    public static final int ACCEPTED = 4;
    public static final int DENIED = 3;
    public static final int MULTIPLE_RESERVATIONS = 5;
    public static final int NO_DINE_PLAN = 1;
    public static final int UNKNOWN = 0;
    public static final int ZERO_BALANCE = 2;
}
