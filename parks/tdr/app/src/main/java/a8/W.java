package A8;

import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PremierAccessScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:%\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'(B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001%)*+,-./0123456789:;<=>?@ABCDEFGHIJKLM¨\u0006N"}, d2 = {"LA8/W;", "Lw8/a;", "<init>", "()V", "E", "o", "v", "I", "C", "B", "u", "F", "K", "A", "k", "l", "j", "h", "J", "t", "H", "i", "g", "p", "m", "G", "d", "b", "a", "c", "r", "q", "x", "y", "z", "w", "f", "e", "D", "s", "n", "LA8/W$a;", "LA8/W$b;", "LA8/W$c;", "LA8/W$d;", "LA8/W$e;", "LA8/W$f;", "LA8/W$g;", "LA8/W$h;", "LA8/W$i;", "LA8/W$j;", "LA8/W$k;", "LA8/W$l;", "LA8/W$m;", "LA8/W$n;", "LA8/W$o;", "LA8/W$p;", "LA8/W$q;", "LA8/W$r;", "LA8/W$s;", "LA8/W$t;", "LA8/W$u;", "LA8/W$v;", "LA8/W$w;", "LA8/W$x;", "LA8/W$y;", "LA8/W$z;", "LA8/W$A;", "LA8/W$B;", "LA8/W$C;", "LA8/W$D;", "LA8/W$E;", "LA8/W$F;", "LA8/W$G;", "LA8/W$H;", "LA8/W$I;", "LA8/W$J;", "LA8/W$K;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class W implements p066w8.a {

    /* JADX INFO: renamed from: A8.W$A, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$A;", "LA8/W;", "LG7/B;", "checkoutAuthorizeResponse", "<init>", "(LG7/B;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/B;", "()LG7/B;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessCheckoutAuthorizedRequest extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.B checkoutAuthorizeResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessCheckoutAuthorizedRequest(G7.B checkoutAuthorizeResponse) {
            super(null);
            C1346t.f(checkoutAuthorizeResponse, "checkoutAuthorizeResponse");
            this.checkoutAuthorizeResponse = checkoutAuthorizeResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.B getCheckoutAuthorizeResponse() {
            return this.checkoutAuthorizeResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessCheckoutAuthorizedRequest) && C1346t.a(this.checkoutAuthorizeResponse, ((PremierAccessCheckoutAuthorizedRequest) other).checkoutAuthorizeResponse);
        }

        public int hashCode() {
            return this.checkoutAuthorizeResponse.hashCode();
        }

        public String toString() {
            return "PremierAccessCheckoutAuthorizedRequest(checkoutAuthorizeResponse=" + this.checkoutAuthorizeResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$B, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$B;", "LA8/W;", "LG7/c;", "getCreditCardEmailResponse", "<init>", "(LG7/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/c;", "()LG7/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessCreditCardEmailRequested extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.c getCreditCardEmailResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessCreditCardEmailRequested(G7.c getCreditCardEmailResponse) {
            super(null);
            C1346t.f(getCreditCardEmailResponse, "getCreditCardEmailResponse");
            this.getCreditCardEmailResponse = getCreditCardEmailResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.c getGetCreditCardEmailResponse() {
            return this.getCreditCardEmailResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessCreditCardEmailRequested) && C1346t.a(this.getCreditCardEmailResponse, ((PremierAccessCreditCardEmailRequested) other).getCreditCardEmailResponse);
        }

        public int hashCode() {
            return this.getCreditCardEmailResponse.hashCode();
        }

        public String toString() {
            return "PremierAccessCreditCardEmailRequested(getCreditCardEmailResponse=" + this.getCreditCardEmailResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$C, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$C;", "LA8/W;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "creditCard", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessCreditCardRequested extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final CreditCardResponse creditCard;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessCreditCardRequested(CreditCardResponse creditCard) {
            super(null);
            C1346t.f(creditCard, "creditCard");
            this.creditCard = creditCard;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CreditCardResponse getCreditCard() {
            return this.creditCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessCreditCardRequested) && C1346t.a(this.creditCard, ((PremierAccessCreditCardRequested) other).creditCard);
        }

        public int hashCode() {
            return this.creditCard.hashCode();
        }

        public String toString() {
            return "PremierAccessCreditCardRequested(creditCard=" + this.creditCard + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$D, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$D;", "LA8/W;", "LG7/C;", "premierAccessEntertainmentOfferResponse", "<init>", "(LG7/C;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/C;", "()LG7/C;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessEntertainmentOfferResponseGot extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.C premierAccessEntertainmentOfferResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessEntertainmentOfferResponseGot(G7.C premierAccessEntertainmentOfferResponse) {
            super(null);
            C1346t.f(premierAccessEntertainmentOfferResponse, "premierAccessEntertainmentOfferResponse");
            this.premierAccessEntertainmentOfferResponse = premierAccessEntertainmentOfferResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.C getPremierAccessEntertainmentOfferResponse() {
            return this.premierAccessEntertainmentOfferResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessEntertainmentOfferResponseGot) && C1346t.a(this.premierAccessEntertainmentOfferResponse, ((PremierAccessEntertainmentOfferResponseGot) other).premierAccessEntertainmentOfferResponse);
        }

        public int hashCode() {
            return this.premierAccessEntertainmentOfferResponse.hashCode();
        }

        public String toString() {
            return "PremierAccessEntertainmentOfferResponseGot(premierAccessEntertainmentOfferResponse=" + this.premierAccessEntertainmentOfferResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$E, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/W$E;", "LA8/W;", "", "Lh8/d;", "facilityList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessFacilityRequested extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<h8.d> facilityList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessFacilityRequested(List<? extends h8.d> facilityList) {
            super(null);
            C1346t.f(facilityList, "facilityList");
            this.facilityList = facilityList;
        }

        public final List<h8.d> a() {
            return this.facilityList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessFacilityRequested) && C1346t.a(this.facilityList, ((PremierAccessFacilityRequested) other).facilityList);
        }

        public int hashCode() {
            return this.facilityList.hashCode();
        }

        public String toString() {
            return "PremierAccessFacilityRequested(facilityList=" + this.facilityList + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$F, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, d2 = {"LA8/W$F;", "LA8/W;", "", "httpUserAgent", "httpAccept", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessHttpUserAgentAndAcceptUpdated extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String httpUserAgent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String httpAccept;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessHttpUserAgentAndAcceptUpdated(String httpUserAgent, String httpAccept) {
            super(null);
            C1346t.f(httpUserAgent, "httpUserAgent");
            C1346t.f(httpAccept, "httpAccept");
            this.httpUserAgent = httpUserAgent;
            this.httpAccept = httpAccept;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getHttpAccept() {
            return this.httpAccept;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getHttpUserAgent() {
            return this.httpUserAgent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierAccessHttpUserAgentAndAcceptUpdated)) {
                return false;
            }
            PremierAccessHttpUserAgentAndAcceptUpdated premierAccessHttpUserAgentAndAcceptUpdated = (PremierAccessHttpUserAgentAndAcceptUpdated) other;
            return C1346t.a(this.httpUserAgent, premierAccessHttpUserAgentAndAcceptUpdated.httpUserAgent) && C1346t.a(this.httpAccept, premierAccessHttpUserAgentAndAcceptUpdated.httpAccept);
        }

        public int hashCode() {
            return (this.httpUserAgent.hashCode() * 31) + this.httpAccept.hashCode();
        }

        public String toString() {
            return "PremierAccessHttpUserAgentAndAcceptUpdated(httpUserAgent=" + this.httpUserAgent + ", httpAccept=" + this.httpAccept + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$G, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$G;", "LA8/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "premierAccessMaster", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessMasterGot extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PremierAccessMasterV3 premierAccessMaster;

        public PremierAccessMasterGot(PremierAccessMasterV3 premierAccessMasterV3) {
            super(null);
            this.premierAccessMaster = premierAccessMasterV3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PremierAccessMasterV3 getPremierAccessMaster() {
            return this.premierAccessMaster;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessMasterGot) && C1346t.a(this.premierAccessMaster, ((PremierAccessMasterGot) other).premierAccessMaster);
        }

        public int hashCode() {
            PremierAccessMasterV3 premierAccessMasterV3 = this.premierAccessMaster;
            if (premierAccessMasterV3 == null) {
                return 0;
            }
            return premierAccessMasterV3.hashCode();
        }

        public String toString() {
            return "PremierAccessMasterGot(premierAccessMaster=" + this.premierAccessMaster + ")";
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$H;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class H extends W {
        public static final H a = new H();

        private H() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$I, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"LA8/W$I;", "LA8/W;", "Ljava/util/Date;", "targetTime", "LG7/E;", "offerResponse", "<init>", "(Ljava/util/Date;LG7/E;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "b", "()Ljava/util/Date;", "LG7/E;", "()LG7/E;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessOfferRequested extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Date targetTime;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final G7.E offerResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessOfferRequested(Date targetTime, G7.E offerResponse) {
            super(null);
            C1346t.f(targetTime, "targetTime");
            C1346t.f(offerResponse, "offerResponse");
            this.targetTime = targetTime;
            this.offerResponse = offerResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.E getOfferResponse() {
            return this.offerResponse;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Date getTargetTime() {
            return this.targetTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierAccessOfferRequested)) {
                return false;
            }
            PremierAccessOfferRequested premierAccessOfferRequested = (PremierAccessOfferRequested) other;
            return C1346t.a(this.targetTime, premierAccessOfferRequested.targetTime) && C1346t.a(this.offerResponse, premierAccessOfferRequested.offerResponse);
        }

        public int hashCode() {
            return (this.targetTime.hashCode() * 31) + this.offerResponse.hashCode();
        }

        public String toString() {
            return "PremierAccessOfferRequested(targetTime=" + this.targetTime + ", offerResponse=" + this.offerResponse + ")";
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$J;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class J extends W {
        public static final J a = new J();

        private J() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$K, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"LA8/W$K;", "LA8/W;", "", "destinationId", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessScreenTimeOutRequested extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int destinationId;

        public PremierAccessScreenTimeOutRequested(int i) {
            super(null);
            this.destinationId = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getDestinationId() {
            return this.destinationId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessScreenTimeOutRequested) && this.destinationId == ((PremierAccessScreenTimeOutRequested) other).destinationId;
        }

        public int hashCode() {
            return Integer.hashCode(this.destinationId);
        }

        public String toString() {
            return "PremierAccessScreenTimeOutRequested(destinationId=" + this.destinationId + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$a;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0255a extends W {
        public static final C0255a a = new C0255a();

        private C0255a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$b;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0256b extends W {
        public static final C0256b a = new C0256b();

        private C0256b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$c;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0257c extends W {
        public static final C0257c a = new C0257c();

        private C0257c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$d, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/W$d;", "LA8/W;", "", "additionalSeat", "<init>", "(Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AdditionalSeatSet extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Integer additionalSeat;

        public AdditionalSeatSet(Integer num) {
            super(null);
            this.additionalSeat = num;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getAdditionalSeat() {
            return this.additionalSeat;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdditionalSeatSet) && C1346t.a(this.additionalSeat, ((AdditionalSeatSet) other).additionalSeat);
        }

        public int hashCode() {
            Integer num = this.additionalSeat;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "AdditionalSeatSet(additionalSeat=" + this.additionalSeat + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$e;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0259e extends W {
        public static final C0259e a = new C0259e();

        private C0259e() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$f, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$f;", "LA8/W;", "LO7/b0;", "selectedAreaItem", "<init>", "(LO7/b0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/b0;", "()LO7/b0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AreaItemSelected extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.b0 selectedAreaItem;

        public AreaItemSelected(O7.b0 b0Var) {
            super(null);
            this.selectedAreaItem = b0Var;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.b0 getSelectedAreaItem() {
            return this.selectedAreaItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AreaItemSelected) && C1346t.a(this.selectedAreaItem, ((AreaItemSelected) other).selectedAreaItem);
        }

        public int hashCode() {
            O7.b0 b0Var = this.selectedAreaItem;
            if (b0Var == null) {
                return 0;
            }
            return b0Var.hashCode();
        }

        public String toString() {
            return "AreaItemSelected(selectedAreaItem=" + this.selectedAreaItem + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$g;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0261g extends W {
        public static final C0261g a = new C0261g();

        private C0261g() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$h, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/W$h;", "LA8/W;", "", "authenticationErrorMessage", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AuthenticationErrorMessaged extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String authenticationErrorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AuthenticationErrorMessaged(String authenticationErrorMessage) {
            super(null);
            C1346t.f(authenticationErrorMessage, "authenticationErrorMessage");
            this.authenticationErrorMessage = authenticationErrorMessage;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAuthenticationErrorMessage() {
            return this.authenticationErrorMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AuthenticationErrorMessaged) && C1346t.a(this.authenticationErrorMessage, ((AuthenticationErrorMessaged) other).authenticationErrorMessage);
        }

        public int hashCode() {
            return this.authenticationErrorMessage.hashCode();
        }

        public String toString() {
            return "AuthenticationErrorMessaged(authenticationErrorMessage=" + this.authenticationErrorMessage + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$i;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0263i extends W {
        public static final C0263i a = new C0263i();

        private C0263i() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$j, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/W$j;", "LA8/W;", "", "checkoutRequestId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CheckoutRequested extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String checkoutRequestId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutRequested(String checkoutRequestId) {
            super(null);
            C1346t.f(checkoutRequestId, "checkoutRequestId");
            this.checkoutRequestId = checkoutRequestId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCheckoutRequestId() {
            return this.checkoutRequestId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckoutRequested) && C1346t.a(this.checkoutRequestId, ((CheckoutRequested) other).checkoutRequestId);
        }

        public int hashCode() {
            return this.checkoutRequestId.hashCode();
        }

        public String toString() {
            return "CheckoutRequested(checkoutRequestId=" + this.checkoutRequestId + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$k, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/W$k;", "LA8/W;", "", "LP7/e;", "conflictedReservations", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ConflictChecked extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<P7.e> conflictedReservations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictChecked(List<? extends P7.e> conflictedReservations) {
            super(null);
            C1346t.f(conflictedReservations, "conflictedReservations");
            this.conflictedReservations = conflictedReservations;
        }

        public final List<P7.e> a() {
            return this.conflictedReservations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConflictChecked) && C1346t.a(this.conflictedReservations, ((ConflictChecked) other).conflictedReservations);
        }

        public int hashCode() {
            return this.conflictedReservations.hashCode();
        }

        public String toString() {
            return "ConflictChecked(conflictedReservations=" + this.conflictedReservations + ")";
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$l;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class l extends W {
        public static final l a = new l();

        private l() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$m, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/W$m;", "LA8/W;", "", "Lh8/n;", "list", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ConflictTicketListGot extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<h8.n> list;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictTicketListGot(List<h8.n> list) {
            super(null);
            C1346t.f(list, "list");
            this.list = list;
        }

        public final List<h8.n> a() {
            return this.list;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConflictTicketListGot) && C1346t.a(this.list, ((ConflictTicketListGot) other).list);
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public String toString() {
            return "ConflictTicketListGot(list=" + this.list + ")";
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$n;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class n extends W {
        public static final n a = new n();

        private n() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$o, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$o;", "LA8/W;", "Lh8/d;", "facilityInfo", "<init>", "(Lh8/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lh8/d;", "()Lh8/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FacilitySelected extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final h8.d facilityInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilitySelected(h8.d facilityInfo) {
            super(null);
            C1346t.f(facilityInfo, "facilityInfo");
            this.facilityInfo = facilityInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final h8.d getFacilityInfo() {
            return this.facilityInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FacilitySelected) && C1346t.a(this.facilityInfo, ((FacilitySelected) other).facilityInfo);
        }

        public int hashCode() {
            return this.facilityInfo.hashCode();
        }

        public String toString() {
            return "FacilitySelected(facilityInfo=" + this.facilityInfo + ")";
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$p;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class p extends W {
        public static final p a = new p();

        private p() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$q;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class q extends W {
        public static final q a = new q();

        private q() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$r, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$r;", "LA8/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "offerOption", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class OfferOptionSelected extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PremierAccessOfferOption offerOption;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferOptionSelected(PremierAccessOfferOption offerOption) {
            super(null);
            C1346t.f(offerOption, "offerOption");
            this.offerOption = offerOption;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PremierAccessOfferOption getOfferOption() {
            return this.offerOption;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferOptionSelected) && C1346t.a(this.offerOption, ((OfferOptionSelected) other).offerOption);
        }

        public int hashCode() {
            return this.offerOption.hashCode();
        }

        public String toString() {
            return "OfferOptionSelected(offerOption=" + this.offerOption + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$s, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$s;", "LA8/W;", "Ljava/util/Date;", "showStartDateTime", "<init>", "(Ljava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "()Ljava/util/Date;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PerformanceTimeSelected extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Date showStartDateTime;

        public PerformanceTimeSelected(Date date) {
            super(null);
            this.showStartDateTime = date;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Date getShowStartDateTime() {
            return this.showStartDateTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PerformanceTimeSelected) && C1346t.a(this.showStartDateTime, ((PerformanceTimeSelected) other).showStartDateTime);
        }

        public int hashCode() {
            Date date = this.showStartDateTime;
            if (date == null) {
                return 0;
            }
            return date.hashCode();
        }

        public String toString() {
            return "PerformanceTimeSelected(showStartDateTime=" + this.showStartDateTime + ")";
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$t;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class t extends W {
        public static final t a = new t();

        private t() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$u, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$u;", "LA8/W;", "LG7/y;", "authorizeResponse", "<init>", "(LG7/y;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/y;", "()LG7/y;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessAuthorizedRequest extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.y authorizeResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessAuthorizedRequest(G7.y authorizeResponse) {
            super(null);
            C1346t.f(authorizeResponse, "authorizeResponse");
            this.authorizeResponse = authorizeResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.y getAuthorizeResponse() {
            return this.authorizeResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessAuthorizedRequest) && C1346t.a(this.authorizeResponse, ((PremierAccessAuthorizedRequest) other).authorizeResponse);
        }

        public int hashCode() {
            return this.authorizeResponse.hashCode();
        }

        public String toString() {
            return "PremierAccessAuthorizedRequest(authorizeResponse=" + this.authorizeResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$v, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001a\u0010\u001e¨\u0006\u001f"}, d2 = {"LA8/W$v;", "LA8/W;", "Ljava/util/Date;", "targetTime", "", "LO7/c0;", "availableHours", "LP7/d;", "offerResponse", "<init>", "(Ljava/util/Date;Ljava/util/List;LP7/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "c", "()Ljava/util/Date;", "b", "Ljava/util/List;", "()Ljava/util/List;", "LP7/d;", "()LP7/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessAvailableHoursAndOfferRequested extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Date targetTime;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List<O7.c0> availableHours;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final P7.d offerResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessAvailableHoursAndOfferRequested(Date date, List<O7.c0> availableHours, P7.d dVar) {
            super(null);
            C1346t.f(availableHours, "availableHours");
            this.targetTime = date;
            this.availableHours = availableHours;
            this.offerResponse = dVar;
        }

        public final List<O7.c0> a() {
            return this.availableHours;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final P7.d getOfferResponse() {
            return this.offerResponse;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Date getTargetTime() {
            return this.targetTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierAccessAvailableHoursAndOfferRequested)) {
                return false;
            }
            PremierAccessAvailableHoursAndOfferRequested premierAccessAvailableHoursAndOfferRequested = (PremierAccessAvailableHoursAndOfferRequested) other;
            return C1346t.a(this.targetTime, premierAccessAvailableHoursAndOfferRequested.targetTime) && C1346t.a(this.availableHours, premierAccessAvailableHoursAndOfferRequested.availableHours) && C1346t.a(this.offerResponse, premierAccessAvailableHoursAndOfferRequested.offerResponse);
        }

        public int hashCode() {
            Date date = this.targetTime;
            int iHashCode = (((date == null ? 0 : date.hashCode()) * 31) + this.availableHours.hashCode()) * 31;
            P7.d dVar = this.offerResponse;
            return iHashCode + (dVar != null ? dVar.hashCode() : 0);
        }

        public String toString() {
            return "PremierAccessAvailableHoursAndOfferRequested(targetTime=" + this.targetTime + ", availableHours=" + this.availableHours + ", offerResponse=" + this.offerResponse + ")";
        }
    }

    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/W$w;", "LA8/W;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class w extends W {
        public static final w a = new w();

        private w() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.W$x, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$x;", "LA8/W;", "LG7/A;", "premierAccessAvailablePerformanceResponse", "<init>", "(LG7/A;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/A;", "()LG7/A;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessAvailablePerformanceRequested extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.A premierAccessAvailablePerformanceResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessAvailablePerformanceRequested(G7.A premierAccessAvailablePerformanceResponse) {
            super(null);
            C1346t.f(premierAccessAvailablePerformanceResponse, "premierAccessAvailablePerformanceResponse");
            this.premierAccessAvailablePerformanceResponse = premierAccessAvailablePerformanceResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.A getPremierAccessAvailablePerformanceResponse() {
            return this.premierAccessAvailablePerformanceResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessAvailablePerformanceRequested) && C1346t.a(this.premierAccessAvailablePerformanceResponse, ((PremierAccessAvailablePerformanceRequested) other).premierAccessAvailablePerformanceResponse);
        }

        public int hashCode() {
            return this.premierAccessAvailablePerformanceResponse.hashCode();
        }

        public String toString() {
            return "PremierAccessAvailablePerformanceRequested(premierAccessAvailablePerformanceResponse=" + this.premierAccessAvailablePerformanceResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$y, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/W$y;", "LA8/W;", "LO7/d0;", "premierAccessAvailablePerformance", "<init>", "(LO7/d0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/d0;", "()LO7/d0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessAvailablePerformanceSelected extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.d0 premierAccessAvailablePerformance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessAvailablePerformanceSelected(O7.d0 premierAccessAvailablePerformance) {
            super(null);
            C1346t.f(premierAccessAvailablePerformance, "premierAccessAvailablePerformance");
            this.premierAccessAvailablePerformance = premierAccessAvailablePerformance;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.d0 getPremierAccessAvailablePerformance() {
            return this.premierAccessAvailablePerformance;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessAvailablePerformanceSelected) && C1346t.a(this.premierAccessAvailablePerformance, ((PremierAccessAvailablePerformanceSelected) other).premierAccessAvailablePerformance);
        }

        public int hashCode() {
            return this.premierAccessAvailablePerformance.hashCode();
        }

        public String toString() {
            return "PremierAccessAvailablePerformanceSelected(premierAccessAvailablePerformance=" + this.premierAccessAvailablePerformance + ")";
        }
    }

    /* JADX INFO: renamed from: A8.W$z, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LA8/W$z;", "LA8/W;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO7/d0;", "a", "LO7/d0;", "()LO7/d0;", "premierAccessAvailablePerformance", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessAvailablePerformanceUpdated extends W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.d0 premierAccessAvailablePerformance;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.d0 getPremierAccessAvailablePerformance() {
            return this.premierAccessAvailablePerformance;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PremierAccessAvailablePerformanceUpdated) && C1346t.a(this.premierAccessAvailablePerformance, ((PremierAccessAvailablePerformanceUpdated) other).premierAccessAvailablePerformance);
        }

        public int hashCode() {
            return this.premierAccessAvailablePerformance.hashCode();
        }

        public String toString() {
            return "PremierAccessAvailablePerformanceUpdated(premierAccessAvailablePerformance=" + this.premierAccessAvailablePerformance + ")";
        }
    }

    public /* synthetic */ W(C1338k c1338k) {
        this();
    }

    private W() {
    }
}
