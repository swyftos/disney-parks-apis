package com.onetrust.otpublishers.headless.UI.Helper;

import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c extends C0202c {
    public int o;
    public String p;
    public String q;
    public C0202c r;
    public int s;
    public int t = 8;

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.C0202c
    public final void a(int i) {
        this.o = i;
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.C0202c
    public final String d() {
        String str = this.g;
        return str == null ? "" : str;
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.C0202c
    public final String e() {
        String str = this.c;
        return str != null ? str : "#E8E8E8";
    }

    @Override // com.onetrust.otpublishers.headless.UI.UIProperty.C0202c
    public final int f() {
        return this.o;
    }
}
