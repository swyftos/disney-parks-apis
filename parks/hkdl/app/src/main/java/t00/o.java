package t00;

import com.disney.wdpro.service.util.CreditCardUtils;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class o extends ru.b {
    private final dy.d ccPayment;
    private final Boolean isDisneyVisaComplianceArtUpdateEnabled;
    private final List<dy.d> svcPayments;

    public CreditCardUtils.BrandName c() {
        if (!h()) {
            return null;
        }
        this.ccPayment.a();
        return CreditCardUtils.BrandName.getBrandNameFromCCType(v00.n.c("", ""));
    }

    public n d() {
        return null;
    }

    public String e() {
        if (!h()) {
            return "".replaceAll("[-|*]", "");
        }
        this.ccPayment.a();
        throw null;
    }

    public String f() {
        if (!h()) {
            return "";
        }
        this.ccPayment.a();
        throw null;
    }

    public List<dy.d> g() {
        return this.svcPayments;
    }

    public int getViewType() {
        return 2402;
    }

    public boolean h() {
        return this.ccPayment != null;
    }

    public Boolean j() {
        return Boolean.valueOf(!this.svcPayments.isEmpty());
    }

    public boolean l() {
        if (!h()) {
            return false;
        }
        this.ccPayment.a();
        throw null;
    }

    public Boolean m() {
        return this.isDisneyVisaComplianceArtUpdateEnabled;
    }
}
