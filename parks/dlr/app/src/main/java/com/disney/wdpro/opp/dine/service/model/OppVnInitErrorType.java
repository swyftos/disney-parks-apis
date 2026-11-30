package com.disney.wdpro.opp.dine.service.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface OppVnInitErrorType {
    public static final int CONNECTION_ERROR = 2;
    public static final int JWT_TOKEN = 6;
    public static final int UNKNOWN = -1;
    public static final int USER_LOGIN_ERROR = 1;
    public static final int VN_CORE_MODULE_ERROR = 3;
    public static final int VN_FM_MODULE_ERROR = 5;
    public static final int VN_LOCATION_MODULE_ERROR = 4;
}
