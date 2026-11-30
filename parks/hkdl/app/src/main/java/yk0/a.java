package yk0;

import com.google.gson.annotations.SerializedName;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {

    @SerializedName("tokenCookieName")
    public String a;

    @SerializedName("walletLocaleCookieName")
    public String b;

    @SerializedName("authCookieExpiredKey")
    public String c;

    @SerializedName("walletTokenExpiredKey")
    public String d;

    @SerializedName("hybridConfig")
    public HybridWebConfig e;

    protected boolean a(Object obj) {
        return obj instanceof a;
    }

    public String b() {
        return this.c;
    }

    public HybridWebConfig c() {
        return this.e;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!aVar.a(this)) {
            return false;
        }
        String strD = d();
        String strD2 = aVar.d();
        if (strD != null ? !strD.equals(strD2) : strD2 != null) {
            return false;
        }
        String strE = e();
        String strE2 = aVar.e();
        if (strE != null ? !strE.equals(strE2) : strE2 != null) {
            return false;
        }
        String strB = b();
        String strB2 = aVar.b();
        if (strB != null ? !strB.equals(strB2) : strB2 != null) {
            return false;
        }
        String strF = f();
        String strF2 = aVar.f();
        if (strF != null ? !strF.equals(strF2) : strF2 != null) {
            return false;
        }
        HybridWebConfig hybridWebConfigC = c();
        HybridWebConfig hybridWebConfigC2 = aVar.c();
        return hybridWebConfigC != null ? hybridWebConfigC.equals(hybridWebConfigC2) : hybridWebConfigC2 == null;
    }

    public String f() {
        return this.d;
    }

    public int hashCode() {
        String strD = d();
        int iHashCode = strD == null ? 43 : strD.hashCode();
        String strE = e();
        int iHashCode2 = ((iHashCode + 59) * 59) + (strE == null ? 43 : strE.hashCode());
        String strB = b();
        int iHashCode3 = (iHashCode2 * 59) + (strB == null ? 43 : strB.hashCode());
        String strF = f();
        int i = iHashCode3 * 59;
        int iHashCode4 = strF == null ? 43 : strF.hashCode();
        HybridWebConfig hybridWebConfigC = c();
        return ((i + iHashCode4) * 59) + (hybridWebConfigC != null ? hybridWebConfigC.hashCode() : 43);
    }

    public String toString() {
        return "WalletHybridConfig(tokenCookieName=" + d() + ", walletLocaleCookieName=" + e() + ", authCookieExpiredKey=" + b() + ", walletTokenExpiredKey=" + f() + ", hybridWebConfig=" + c() + ")";
    }
}
