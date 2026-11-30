package com.disney.wdpro.dlr.fastpass_lib.common.model;

import com.disney.wdpro.httpclient.authentication.model.ServiceError;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassTimeAndExperienceOffersErrorModel extends ServiceError {
    public static final int GET_OFFERS_NO_INVENTORY_ERROR = 7001;
    private static final long serialVersionUID = 1;
    private int code;

    public int getErrorCode() {
        return this.code;
    }
}
