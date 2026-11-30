package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.commons.t;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public abstract class ArrivalWindowResponseEvent<T> extends t<T> {
    protected int errorCode;
    protected String errorMessage;
    protected String errorStatus;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getErrorStatus() {
        return this.errorStatus;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void setErrorStatus(String str) {
        this.errorStatus = str;
    }
}
