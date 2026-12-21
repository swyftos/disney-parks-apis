package com.disney.wdpro.payments.models;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class CardsToProcess implements Serializable {
    private static final long serialVersionUID = 8071548981045317573L;
    private final List<CardDetails> cards;
    private List<FraudParameter> fraudParameters;
    private Boolean retry;
    private Long ttp;

    public CardsToProcess(List<CardDetails> list, Boolean bool, Long l, FraudParameter... fraudParameterArr) {
        this.retry = Boolean.FALSE;
        this.ttp = null;
        this.cards = list;
        if (fraudParameterArr.length > 0) {
            this.fraudParameters = Arrays.asList(fraudParameterArr);
        }
        if (l != null) {
            this.ttp = l;
        }
        this.retry = bool;
    }
}
