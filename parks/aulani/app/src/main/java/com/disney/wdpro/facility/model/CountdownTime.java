package com.disney.wdpro.facility.model;

import java.io.Serializable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CountdownTime implements Serializable {
    private TextProperties digits;
    private TextProperties label;

    @Nullable
    public TextProperties getLabel() {
        return this.label;
    }

    @Nullable
    public TextProperties getDigits() {
        return this.digits;
    }
}
