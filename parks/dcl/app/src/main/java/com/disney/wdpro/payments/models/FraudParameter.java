package com.disney.wdpro.payments.models;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public class FraudParameter implements Serializable {
    private static final long serialVersionUID = -1560200574888453347L;
    private String group;
    private Map<String, String> params;

    public FraudParameter(String str, Map<String, String> map) {
        new HashMap();
        this.group = str;
        this.params = map;
    }
}
