package com.disney.wdpro.payments.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class c extends b implements Serializable {
    private static final long serialVersionUID = -1480464192045448616L;
    private com.disney.wdpro.payments.models.a billingAddress;
    private String cardClass;
    private String cardDisplayNumber;
    private String cardProductName;
    private String cardToken;
    private String cardholderName;
    private String checkoutType;
    private String email;

    @SerializedName("expiration")
    private String exprDate;
    private boolean isBackup;
    private boolean isFromChargeAccount;
    private boolean isStoredCard;
    private boolean isWalletDefault;
    private String nickname;
    private Boolean nicknameValid;
    private i profileName;
    private l profilePhone;
    private j scheduled;
    private String securityCode;
    private List<f> terms;
    private String tokenVault;
    private boolean obtainedFromCamera = false;
    private boolean isWalletEdit = false;
    private Boolean removable = Boolean.TRUE;
    private Boolean balanceFailure = Boolean.FALSE;

    public static class a {
        private Double amount;
        private Boolean balanceFailure;
        private com.disney.wdpro.payments.models.a billingAddress;
        private String cardClass;
        private String cardDisplayNumber;
        private String cardProductName;
        private String cardToken;
        private String cardholderName;
        private String checkoutType;
        private String exprDate;
        private boolean isBackup;
        private boolean isFromChargeAccount;
        private boolean isStoredCard;
        private boolean isWalletDefault;
        private g30.b issuer;
        private String nickname;
        private Boolean nicknameValid;
        private String profileEmail;
        private i profileName;
        private l profilePhone;
        private j scheduled;
        private String securityCode;
        private List<f> terms;
        private String tokenVault;
        private g30.a type;
        private boolean saveToProfile = false;
        private boolean obtainedFromCamera = false;
        private boolean isWalletEdit = false;
        private Boolean removable = Boolean.TRUE;

        public a() {
            Boolean bool = Boolean.FALSE;
            this.nicknameValid = bool;
            this.balanceFailure = bool;
        }

        public c a() {
            c cVar = new c();
            cVar.g(this.amount);
            cVar.H(this.billingAddress);
            cVar.M(this.cardholderName);
            cVar.L(this.cardToken);
            cVar.c0(this.tokenVault);
            cVar.P(this.exprDate);
            cVar.T(this.obtainedFromCamera);
            cVar.V(this.profileName);
            cVar.W(this.profilePhone);
            cVar.U(this.profileEmail);
            cVar.j(this.saveToProfile);
            cVar.Z(this.securityCode);
            cVar.j(this.saveToProfile);
            cVar.Y(this.scheduled);
            cVar.d0(this.type);
            cVar.e0(this.isWalletDefault);
            cVar.g0(this.isWalletEdit);
            cVar.a0(this.isStoredCard);
            cVar.F(this.isBackup);
            cVar.Q(this.isFromChargeAccount);
            cVar.K(this.cardProductName);
            cVar.J(this.cardDisplayNumber);
            cVar.i(this.issuer);
            cVar.b0(this.terms);
            cVar.N(this.checkoutType);
            cVar.X(this.removable);
            cVar.R(this.nickname);
            cVar.S(this.nicknameValid);
            cVar.I(this.cardClass);
            cVar.G(this.balanceFailure);
            return cVar;
        }

        public a b(Double d) {
            this.amount = d;
            return this;
        }

        public a c(boolean z) {
            this.isBackup = z;
            return this;
        }

        public a d(com.disney.wdpro.payments.models.a aVar) {
            this.billingAddress = aVar;
            return this;
        }

        public a e(String str) {
            this.cardDisplayNumber = str;
            return this;
        }

        public a f(String str) {
            this.cardProductName = str;
            return this;
        }

        public a g(String str) {
            this.cardToken = str;
            return this;
        }

        public a h(String str) {
            this.cardholderName = str;
            return this;
        }

        public a i(String str) {
            this.exprDate = str;
            return this;
        }

        public a j(boolean z) {
            this.isFromChargeAccount = z;
            return this;
        }

        public a k(g30.b bVar) {
            this.issuer = bVar;
            return this;
        }

        public a l(boolean z) {
            this.obtainedFromCamera = z;
            return this;
        }

        public a m(String str) {
            this.profileEmail = str;
            return this;
        }

        public a n(i iVar) {
            this.profileName = iVar;
            return this;
        }

        public a o(l lVar) {
            this.profilePhone = lVar;
            return this;
        }

        public a p(Boolean bool) {
            this.removable = bool;
            return this;
        }

        public a q(boolean z) {
            this.saveToProfile = z;
            return this;
        }

        public a r(j jVar) {
            this.scheduled = jVar;
            return this;
        }

        public a s(String str) {
            this.securityCode = str;
            return this;
        }

        public a t(boolean z) {
            this.isStoredCard = z;
            return this;
        }

        public a u(String str) {
            this.tokenVault = str;
            return this;
        }

        public a v(g30.a aVar) {
            this.type = aVar;
            return this;
        }

        public a w(boolean z) {
            this.isWalletDefault = z;
            return this;
        }

        public a x(boolean z) {
            this.isWalletEdit = z;
            return this;
        }
    }

    c() {
    }

    public boolean A() {
        return this.isFromChargeAccount;
    }

    public boolean B() {
        return this.obtainedFromCamera;
    }

    public boolean C() {
        return this.isStoredCard;
    }

    public boolean D() {
        return this.isWalletDefault;
    }

    public boolean E() {
        return this.isWalletEdit;
    }

    public void F(boolean z) {
        this.isBackup = z;
    }

    public void G(Boolean bool) {
        this.balanceFailure = bool;
    }

    public void H(com.disney.wdpro.payments.models.a aVar) {
        this.billingAddress = aVar;
    }

    public void I(String str) {
        this.cardClass = str;
    }

    public void J(String str) {
        this.cardDisplayNumber = str;
    }

    public void K(String str) {
        this.cardProductName = str;
    }

    public void L(String str) {
        this.cardToken = str;
    }

    public void M(String str) {
        this.cardholderName = str;
    }

    public void N(String str) {
        this.checkoutType = str;
    }

    public void P(String str) {
        this.exprDate = str;
    }

    public void Q(boolean z) {
        this.isFromChargeAccount = z;
    }

    public void R(String str) {
        this.nickname = str;
    }

    public void S(Boolean bool) {
        this.nicknameValid = bool;
    }

    public void T(boolean z) {
        this.obtainedFromCamera = z;
    }

    public void U(String str) {
        this.email = str;
    }

    public void V(i iVar) {
        this.profileName = iVar;
    }

    public void W(l lVar) {
        this.profilePhone = lVar;
    }

    public void X(Boolean bool) {
        this.removable = bool;
    }

    public void Y(j jVar) {
        this.scheduled = jVar;
    }

    public void Z(String str) {
        this.securityCode = str;
    }

    public void a0(boolean z) {
        this.isStoredCard = z;
    }

    public void b0(List<f> list) {
        this.terms = list;
    }

    public void c0(String str) {
        this.tokenVault = str;
    }

    public void d0(g30.a aVar) {
        this.type = aVar;
    }

    public void e0(boolean z) {
        this.isWalletDefault = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.obtainedFromCamera == cVar.obtainedFromCamera && Objects.equals(this.cardToken, cVar.cardToken) && Objects.equals(this.securityCode, cVar.securityCode) && this.type == cVar.type && Objects.equals(this.cardholderName, cVar.cardholderName) && Objects.equals(this.exprDate, cVar.exprDate) && Objects.equals(this.billingAddress, cVar.billingAddress) && Objects.equals(this.profileName, cVar.profileName) && Objects.equals(this.email, cVar.email) && Objects.equals(this.profilePhone, cVar.profilePhone) && Objects.equals(this.scheduled, cVar.scheduled)) {
                return true;
            }
        }
        return false;
    }

    public void g0(boolean z) {
        this.isWalletEdit = z;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.obtainedFromCamera), this.cardToken, this.securityCode, this.type, this.cardholderName, this.exprDate, this.billingAddress, this.profileName, this.email, this.profilePhone, this.scheduled);
    }

    public Boolean k() {
        return this.balanceFailure;
    }

    public com.disney.wdpro.payments.models.a l() {
        return this.billingAddress;
    }

    public String m() {
        return this.cardDisplayNumber;
    }

    public String n() {
        return this.cardProductName;
    }

    public String o() {
        return this.cardToken;
    }

    public String p() {
        return this.cardholderName;
    }

    public String q() {
        return this.exprDate;
    }

    public String r() {
        return this.nickname;
    }

    public String s() {
        return this.email;
    }

    public i t() {
        return this.profileName;
    }

    public l u() {
        return this.profilePhone;
    }

    public Boolean v() {
        return this.removable;
    }

    public j w() {
        return this.scheduled;
    }

    public String x() {
        return this.securityCode;
    }

    public String y() {
        return this.tokenVault;
    }

    public boolean z() {
        return this.isBackup;
    }
}
