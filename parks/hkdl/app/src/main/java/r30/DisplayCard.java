package r30;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.Serializable;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r30.b, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b9\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u00102R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b3\u00102R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00100\u001a\u0004\b4\u00102\"\u0004\b5\u00106R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010(\u001a\u0004\b7\u0010 \"\u0004\b8\u00109R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b:\u0010 R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010;\u001a\u0004\b@\u0010=\"\u0004\bA\u0010?R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00100\u001a\u0004\bL\u00102\"\u0004\bM\u00106R\"\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00100\u001a\u0004\bN\u00102\"\u0004\bO\u00106R\"\u0010\u0016\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00100\u001a\u0004\b\u0016\u00102\"\u0004\bP\u00106R\"\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00100\u001a\u0004\bQ\u00102\"\u0004\bR\u00106R\"\u0010\u0018\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010;\u001a\u0004\bS\u0010=\"\u0004\bT\u0010?R\"\u0010\u0019\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u00100\u001a\u0004\bU\u00102\"\u0004\bV\u00106R\"\u0010\u001a\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u00100\u001a\u0004\bW\u00102\"\u0004\bX\u00106R\"\u0010\u001b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00100\u001a\u0004\bY\u00102\"\u0004\bZ\u00106R\"\u0010\u001c\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u00100\u001a\u0004\b[\u00102\"\u0004\b\\\u00106¨\u0006]"}, d2 = {"Lr30/b;", "Ljava/io/Serializable;", "", "displayNumber", "Lg30/b;", "issuer", "Lcom/disney/wdpro/payments/models/c;", "details", "", "isDisneyVisa", "isCardOnFile", "validated", "phoneCountry", "cardArtName", "", "balance", "appliedAmount", "", "localEditCardTimeStamp", "creditLimit", "isLocked", "touched", "isSelected", "isDeclined", "originalAmountOnCard", "wasRemoved", "adjustingBalance", "shouldEnable", "applyAmount", "<init>", "(Ljava/lang/String;Lg30/b;Lcom/disney/wdpro/payments/models/c;ZZZLjava/lang/String;Ljava/lang/String;DDJLjava/lang/Double;ZZZZDZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "Lg30/b;", "h", "()Lg30/b;", "Lcom/disney/wdpro/payments/models/c;", "f", "()Lcom/disney/wdpro/payments/models/c;", "Z", "q", "()Z", "o", "m", "B", "(Z)V", "k", "y", "(Ljava/lang/String;)V", "d", "D", "c", "()D", "setBalance", "(D)V", "a", "t", "J", "i", "()J", "setLocalEditCardTimeStamp", "(J)V", "Ljava/lang/Double;", "e", "()Ljava/lang/Double;", "setCreditLimit", "(Ljava/lang/Double;)V", "r", "w", "l", "A", "z", "p", "v", "j", "x", "n", "C", "getAdjustingBalance", "s", "getShouldEnable", "setShouldEnable", "b", "u", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DisplayCard implements Serializable {
    private boolean adjustingBalance;
    private double appliedAmount;
    private boolean applyAmount;
    private double balance;
    private final String cardArtName;
    private Double creditLimit;
    private final com.disney.wdpro.payments.models.c details;
    private final String displayNumber;
    private final boolean isCardOnFile;
    private boolean isDeclined;
    private final boolean isDisneyVisa;
    private boolean isLocked;
    private boolean isSelected;
    private final g30.b issuer;
    private long localEditCardTimeStamp;
    private double originalAmountOnCard;
    private String phoneCountry;
    private boolean shouldEnable;
    private boolean touched;
    private boolean validated;
    private boolean wasRemoved;

    public DisplayCard(String str, g30.b bVar, com.disney.wdpro.payments.models.c cVar, boolean z, boolean z2, boolean z3, String str2, String str3, double d, double d2, long j, Double d3, boolean z4, boolean z5, boolean z6, boolean z7, double d4, boolean z8, boolean z9, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(str, "displayNumber");
        Intrinsics.checkNotNullParameter(cVar, "details");
        Intrinsics.checkNotNullParameter(str2, "phoneCountry");
        this.displayNumber = str;
        this.issuer = bVar;
        this.details = cVar;
        this.isDisneyVisa = z;
        this.isCardOnFile = z2;
        this.validated = z3;
        this.phoneCountry = str2;
        this.cardArtName = str3;
        this.balance = d;
        this.appliedAmount = d2;
        this.localEditCardTimeStamp = j;
        this.creditLimit = d3;
        this.isLocked = z4;
        this.touched = z5;
        this.isSelected = z6;
        this.isDeclined = z7;
        this.originalAmountOnCard = d4;
        this.wasRemoved = z8;
        this.adjustingBalance = z9;
        this.shouldEnable = z11;
        this.applyAmount = z12;
    }

    public final void A(boolean z) {
        this.touched = z;
    }

    public final void B(boolean z) {
        this.validated = z;
    }

    public final void C(boolean z) {
        this.wasRemoved = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getAppliedAmount() {
        return this.appliedAmount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getApplyAmount() {
        return this.applyAmount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCardArtName() {
        return this.cardArtName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Double getCreditLimit() {
        return this.creditLimit;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayCard)) {
            return false;
        }
        DisplayCard displayCard = (DisplayCard) other;
        return Intrinsics.areEqual(this.displayNumber, displayCard.displayNumber) && this.issuer == displayCard.issuer && Intrinsics.areEqual(this.details, displayCard.details) && this.isDisneyVisa == displayCard.isDisneyVisa && this.isCardOnFile == displayCard.isCardOnFile && this.validated == displayCard.validated && Intrinsics.areEqual(this.phoneCountry, displayCard.phoneCountry) && Intrinsics.areEqual(this.cardArtName, displayCard.cardArtName) && Double.compare(this.balance, displayCard.balance) == 0 && Double.compare(this.appliedAmount, displayCard.appliedAmount) == 0 && this.localEditCardTimeStamp == displayCard.localEditCardTimeStamp && Intrinsics.areEqual(this.creditLimit, displayCard.creditLimit) && this.isLocked == displayCard.isLocked && this.touched == displayCard.touched && this.isSelected == displayCard.isSelected && this.isDeclined == displayCard.isDeclined && Double.compare(this.originalAmountOnCard, displayCard.originalAmountOnCard) == 0 && this.wasRemoved == displayCard.wasRemoved && this.adjustingBalance == displayCard.adjustingBalance && this.shouldEnable == displayCard.shouldEnable && this.applyAmount == displayCard.applyAmount;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final com.disney.wdpro.payments.models.c getDetails() {
        return this.details;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDisplayNumber() {
        return this.displayNumber;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final g30.b getIssuer() {
        return this.issuer;
    }

    public int hashCode() {
        int iHashCode = this.displayNumber.hashCode() * 31;
        g30.b bVar = this.issuer;
        int iHashCode2 = (((((((((((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.details.hashCode()) * 31) + Boolean.hashCode(this.isDisneyVisa)) * 31) + Boolean.hashCode(this.isCardOnFile)) * 31) + Boolean.hashCode(this.validated)) * 31) + this.phoneCountry.hashCode()) * 31;
        String str = this.cardArtName;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Double.hashCode(this.balance)) * 31) + Double.hashCode(this.appliedAmount)) * 31) + Long.hashCode(this.localEditCardTimeStamp)) * 31;
        Double d = this.creditLimit;
        return ((((((((((((((((((iHashCode3 + (d != null ? d.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLocked)) * 31) + Boolean.hashCode(this.touched)) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isDeclined)) * 31) + Double.hashCode(this.originalAmountOnCard)) * 31) + Boolean.hashCode(this.wasRemoved)) * 31) + Boolean.hashCode(this.adjustingBalance)) * 31) + Boolean.hashCode(this.shouldEnable)) * 31) + Boolean.hashCode(this.applyAmount);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getLocalEditCardTimeStamp() {
        return this.localEditCardTimeStamp;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final double getOriginalAmountOnCard() {
        return this.originalAmountOnCard;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPhoneCountry() {
        return this.phoneCountry;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getTouched() {
        return this.touched;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getValidated() {
        return this.validated;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getWasRemoved() {
        return this.wasRemoved;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getIsCardOnFile() {
        return this.isCardOnFile;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsDeclined() {
        return this.isDeclined;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsDisneyVisa() {
        return this.isDisneyVisa;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    public final void s(boolean z) {
        this.adjustingBalance = z;
    }

    public final void t(double d) {
        this.appliedAmount = d;
    }

    public String toString() {
        return "DisplayCard(displayNumber=" + this.displayNumber + ", issuer=" + this.issuer + ", details=" + this.details + ", isDisneyVisa=" + this.isDisneyVisa + ", isCardOnFile=" + this.isCardOnFile + ", validated=" + this.validated + ", phoneCountry=" + this.phoneCountry + ", cardArtName=" + this.cardArtName + ", balance=" + this.balance + ", appliedAmount=" + this.appliedAmount + ", localEditCardTimeStamp=" + this.localEditCardTimeStamp + ", creditLimit=" + this.creditLimit + ", isLocked=" + this.isLocked + ", touched=" + this.touched + ", isSelected=" + this.isSelected + ", isDeclined=" + this.isDeclined + ", originalAmountOnCard=" + this.originalAmountOnCard + ", wasRemoved=" + this.wasRemoved + ", adjustingBalance=" + this.adjustingBalance + ", shouldEnable=" + this.shouldEnable + ", applyAmount=" + this.applyAmount + ")";
    }

    public final void u(boolean z) {
        this.applyAmount = z;
    }

    public final void v(boolean z) {
        this.isDeclined = z;
    }

    public final void w(boolean z) {
        this.isLocked = z;
    }

    public final void x(double d) {
        this.originalAmountOnCard = d;
    }

    public final void y(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phoneCountry = str;
    }

    public final void z(boolean z) {
        this.isSelected = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DisplayCard(String str, g30.b bVar, com.disney.wdpro.payments.models.c cVar, boolean z, boolean z2, boolean z3, String str2, String str3, double d, double d2, long j, Double d3, boolean z4, boolean z5, boolean z6, boolean z7, double d4, boolean z8, boolean z9, boolean z11, boolean z12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        boolean z13 = (i & 8) != 0 ? false : z;
        boolean z14 = (i & 16) != 0 ? false : z2;
        boolean z15 = (i & 32) != 0 ? false : z3;
        if ((i & 64) != 0) {
            String country = Locale.US.getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
            str4 = country;
        } else {
            str4 = str2;
        }
        this(str, bVar, cVar, z13, z14, z15, str4, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? 0.0d : d, (i & 512) != 0 ? 0.0d : d2, (i & 1024) != 0 ? 0L : j, (i & 2048) != 0 ? null : d3, (i & 4096) != 0 ? false : z4, (i & 8192) != 0 ? false : z5, (i & 16384) != 0 ? false : z6, (32768 & i) != 0 ? false : z7, (65536 & i) != 0 ? 0.0d : d4, (131072 & i) != 0 ? false : z8, (262144 & i) != 0 ? false : z9, (524288 & i) != 0 ? false : z11, (i & 1048576) != 0 ? true : z12);
    }
}
