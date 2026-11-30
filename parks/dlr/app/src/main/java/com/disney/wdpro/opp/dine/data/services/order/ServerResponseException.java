package com.disney.wdpro.opp.dine.data.services.order;

import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class ServerResponseException extends OrderPlatformApiException {
    public static final int STATUS_CODE_UNDEFINED = 0;
    private final List<String> categories;
    private final int errorCode;
    private final int httpStatusCode;
    private final String serverMessage;

    public ServerResponseException(int i, String[] strArr, String str) {
        this(i, strArr, str, 0);
    }

    public List<String> getCategories() {
        return this.categories;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public String getServerMessage() {
        return this.serverMessage;
    }

    public ServerResponseException(int i, String[] strArr, String str, int i2) {
        this.errorCode = i;
        this.categories = strArr != null ? n1.l(strArr) : n1.i();
        this.serverMessage = str;
        this.httpStatusCode = i2;
    }
}
