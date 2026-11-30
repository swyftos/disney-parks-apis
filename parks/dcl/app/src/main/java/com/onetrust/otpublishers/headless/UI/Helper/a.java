package com.onetrust.otpublishers.headless.UI.Helper;

/* JADX INFO: loaded from: classes6.dex */
public class a extends com.onetrust.otpublishers.headless.UI.UIProperty.c {
    public int m;
    public int n;
    public String o;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c p;
    public int q;
    public int r = 8;

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.c
    public String a() {
        String str = this.g;
        return str == null ? "" : str;
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.c
    public void a(int i) {
        this.m = i;
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.c
    public String b() {
        String str = this.c;
        return str != null ? str : "#E8E8E8";
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.c
    public int c() {
        return this.m;
    }
}
