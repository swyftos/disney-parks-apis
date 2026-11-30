package com.disney.wdpro.queueit;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public class o {
    private final s _RedirectType;
    private final boolean _isPassedThrough;
    private final String _queueItToken;
    private final String _queueUrl;
    private final String _targetUrl;
    private final int _urlTTLInMinutes;

    public o(String str, String str2, String str3, int i, boolean z, s sVar) {
        this._queueItToken = str;
        this._queueUrl = str2;
        this._targetUrl = str3;
        this._urlTTLInMinutes = i;
        this._isPassedThrough = z;
        this._RedirectType = sVar;
    }

    public String a() {
        return this._queueItToken;
    }

    public String b() {
        return this._queueUrl;
    }

    public s c() {
        return this._RedirectType;
    }

    public String d() {
        return this._targetUrl;
    }
}
