package pf0;

import android.content.Intent;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public a(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public void a(Intent intent) {
        intent.putExtra("MB_BC_RESULT_CARD_NUMBER", this.a);
        intent.putExtra("MB_BC_RESULT_OWNER", this.b);
        intent.putExtra("MB_BC_RESULT_CVV", this.c);
        intent.putExtra("MB_BC_RESULT_EXPIRY_DATE", this.d);
        intent.putExtra("MB_BC_RESULT_IBAN", this.e);
    }
}
