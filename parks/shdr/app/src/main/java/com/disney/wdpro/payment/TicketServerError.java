package com.disney.wdpro.payment;

import androidx.annotation.Keep;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
public class TicketServerError implements Serializable {
    private static final long serialVersionUID = 1;
    private String category;
    private int errorCode;
    private String errorText;
    private String timestamp;

    public String getCategory() {
        return this.category;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorText() {
        return this.errorText;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public String toString() {
        return String.format("errorCode[%s] errorText[%s] category[%s] timestamp[%s]", Integer.valueOf(this.errorCode), this.errorText, this.category, this.timestamp);
    }
}
