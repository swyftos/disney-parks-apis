package co.ujet.android.app.common;

import co.ujet.android.UjetPreferredChannel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class SessionEventData {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final int h;
    public final MenuData i;
    public final UjetPreferredChannel j;

    public SessionEventData(MenuData menuData, String str, String str2, String str3, int i, int i2, String str4, String str5, String str6, UjetPreferredChannel ujetPreferredChannel) {
        this.a = str;
        this.c = str2;
        this.d = str3;
        this.h = i;
        this.g = i2;
        this.b = str4;
        this.e = str5;
        this.f = str6;
        this.j = ujetPreferredChannel;
        this.i = menuData;
    }
}
