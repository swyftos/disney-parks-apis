package com.assaabloy.mobilekeys.endpointApi.dto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class RunCdmSession extends SetupCommand {
    private String transactionId;

    public RunCdmSession() {
        super(SetupCommandType.CDM);
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public void setTransactionId(String str) {
        this.transactionId = str;
    }

    public RunCdmSession withTransactionId(String str) {
        setTransactionId(str);
        return this;
    }
}
