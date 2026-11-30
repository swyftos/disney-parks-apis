package com.onetrust.otpublishers.headless.UI.Helper;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class d extends com.onetrust.otpublishers.headless.UI.UIProperty.h {
    public int o;
    public String p;
    public String q;
    public com.onetrust.otpublishers.headless.UI.UIProperty.h r;
    public int s;
    public int t = 8;

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.h
    public final void b(int i) {
        this.o = i;
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.h
    public final String e() {
        String str = this.g;
        return str == null ? "" : str;
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.h
    public final String f() {
        String str = this.c;
        return str != null ? str : "#E8E8E8";
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.h
    public final int g() {
        return this.o;
    }
}
