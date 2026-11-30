package com.baidu.mapauto.auth.net;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public Integer a;
    public String b;
    public String c;
    public Exception d = null;

    public final String toString() {
        StringBuilder sbA = com.baidu.mapauto.auth.b.a("NetBodyStringResponse{httpCode=");
        sbA.append(this.a);
        sbA.append(", httpMessage='");
        sbA.append(this.b);
        sbA.append('\'');
        sbA.append(", body='");
        sbA.append(this.c);
        sbA.append('\'');
        sbA.append(", httpException=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
