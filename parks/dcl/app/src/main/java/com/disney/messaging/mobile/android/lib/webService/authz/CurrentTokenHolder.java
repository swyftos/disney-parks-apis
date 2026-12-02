package com.disney.messaging.mobile.android.lib.webService.authz;

import com.disney.messaging.mobile.android.lib.model.Token;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class CurrentTokenHolder {
    private static final Integer DELTA_IN_SECONDS = 10;
    private Token currentToken;
    private Date expirationDate;

    public boolean isCurrentTokenValid() {
        Date date;
        if (this.currentToken == null || (date = this.expirationDate) == null) {
            return false;
        }
        return date.after(new Date());
    }

    public void updateCurrentToken(Token token) {
        this.currentToken = token;
        this.expirationDate = createExpirationDate(token.getExpires_in());
    }

    private Date createExpirationDate(String str) {
        return new Date(new Date().getTime() + ((long) ((Integer.valueOf(str).intValue() - DELTA_IN_SECONDS.intValue()) * 1000)));
    }

    public Token getCurrentToken() {
        return this.currentToken;
    }
}
