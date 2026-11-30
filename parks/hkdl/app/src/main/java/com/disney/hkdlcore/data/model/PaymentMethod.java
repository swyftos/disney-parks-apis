package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003J\u0083\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u000eHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010 ¨\u00062"}, d2 = {"Lcom/disney/hkdlcore/data/model/PaymentMethod;", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_PAYMENT_METHOD, C4Constants.LogDomain.DEFAULT, "nameEn", "nameTc", "nameSc", "nameJa", "nameKo", "nameTh", "nameMs", "nameId", "imageUrl", "displayOrder", C4Constants.LogDomain.DEFAULT, "isOfficialPartner", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getPaymentMethod", "()Ljava/lang/String;", "getNameEn", "getNameTc", "getNameSc", "getNameJa", "getNameKo", "getNameTh", "getNameMs", "getNameId", "getImageUrl", "getDisplayOrder", "()I", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PaymentMethod {
    public static final int $stable = 0;
    private final int displayOrder;
    private final String imageUrl;
    private final boolean isOfficialPartner;
    private final String nameEn;
    private final String nameId;
    private final String nameJa;
    private final String nameKo;
    private final String nameMs;
    private final String nameSc;
    private final String nameTc;
    private final String nameTh;
    private final String paymentMethod;

    public PaymentMethod(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, WebPaymentActivity.INTENT_KEY_PAYMENT_METHOD);
        Intrinsics.checkNotNullParameter(str2, "nameEn");
        Intrinsics.checkNotNullParameter(str3, "nameTc");
        Intrinsics.checkNotNullParameter(str4, "nameSc");
        Intrinsics.checkNotNullParameter(str5, "nameJa");
        Intrinsics.checkNotNullParameter(str6, "nameKo");
        Intrinsics.checkNotNullParameter(str7, "nameTh");
        Intrinsics.checkNotNullParameter(str8, "nameMs");
        Intrinsics.checkNotNullParameter(str9, "nameId");
        this.paymentMethod = str;
        this.nameEn = str2;
        this.nameTc = str3;
        this.nameSc = str4;
        this.nameJa = str5;
        this.nameKo = str6;
        this.nameTh = str7;
        this.nameMs = str8;
        this.nameId = str9;
        this.imageUrl = str10;
        this.displayOrder = i;
        this.isOfficialPartner = z;
    }

    public static /* synthetic */ PaymentMethod copy$default(PaymentMethod paymentMethod, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = paymentMethod.paymentMethod;
        }
        if ((i2 & 2) != 0) {
            str2 = paymentMethod.nameEn;
        }
        if ((i2 & 4) != 0) {
            str3 = paymentMethod.nameTc;
        }
        if ((i2 & 8) != 0) {
            str4 = paymentMethod.nameSc;
        }
        if ((i2 & 16) != 0) {
            str5 = paymentMethod.nameJa;
        }
        if ((i2 & 32) != 0) {
            str6 = paymentMethod.nameKo;
        }
        if ((i2 & 64) != 0) {
            str7 = paymentMethod.nameTh;
        }
        if ((i2 & 128) != 0) {
            str8 = paymentMethod.nameMs;
        }
        if ((i2 & 256) != 0) {
            str9 = paymentMethod.nameId;
        }
        if ((i2 & 512) != 0) {
            str10 = paymentMethod.imageUrl;
        }
        if ((i2 & 1024) != 0) {
            i = paymentMethod.displayOrder;
        }
        if ((i2 & 2048) != 0) {
            z = paymentMethod.isOfficialPartner;
        }
        int i3 = i;
        boolean z2 = z;
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return paymentMethod.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12, i3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsOfficialPartner() {
        return this.isOfficialPartner;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNameEn() {
        return this.nameEn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameTc() {
        return this.nameTc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNameSc() {
        return this.nameSc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNameJa() {
        return this.nameJa;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNameKo() {
        return this.nameKo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNameTh() {
        return this.nameTh;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNameMs() {
        return this.nameMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    public final PaymentMethod copy(String paymentMethod, String nameEn, String nameTc, String nameSc, String nameJa, String nameKo, String nameTh, String nameMs, String nameId, String imageUrl, int displayOrder, boolean isOfficialPartner) {
        Intrinsics.checkNotNullParameter(paymentMethod, WebPaymentActivity.INTENT_KEY_PAYMENT_METHOD);
        Intrinsics.checkNotNullParameter(nameEn, "nameEn");
        Intrinsics.checkNotNullParameter(nameTc, "nameTc");
        Intrinsics.checkNotNullParameter(nameSc, "nameSc");
        Intrinsics.checkNotNullParameter(nameJa, "nameJa");
        Intrinsics.checkNotNullParameter(nameKo, "nameKo");
        Intrinsics.checkNotNullParameter(nameTh, "nameTh");
        Intrinsics.checkNotNullParameter(nameMs, "nameMs");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        return new PaymentMethod(paymentMethod, nameEn, nameTc, nameSc, nameJa, nameKo, nameTh, nameMs, nameId, imageUrl, displayOrder, isOfficialPartner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethod)) {
            return false;
        }
        PaymentMethod paymentMethod = (PaymentMethod) other;
        return Intrinsics.areEqual(this.paymentMethod, paymentMethod.paymentMethod) && Intrinsics.areEqual(this.nameEn, paymentMethod.nameEn) && Intrinsics.areEqual(this.nameTc, paymentMethod.nameTc) && Intrinsics.areEqual(this.nameSc, paymentMethod.nameSc) && Intrinsics.areEqual(this.nameJa, paymentMethod.nameJa) && Intrinsics.areEqual(this.nameKo, paymentMethod.nameKo) && Intrinsics.areEqual(this.nameTh, paymentMethod.nameTh) && Intrinsics.areEqual(this.nameMs, paymentMethod.nameMs) && Intrinsics.areEqual(this.nameId, paymentMethod.nameId) && Intrinsics.areEqual(this.imageUrl, paymentMethod.imageUrl) && this.displayOrder == paymentMethod.displayOrder && this.isOfficialPartner == paymentMethod.isOfficialPartner;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getNameEn() {
        return this.nameEn;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final String getNameJa() {
        return this.nameJa;
    }

    public final String getNameKo() {
        return this.nameKo;
    }

    public final String getNameMs() {
        return this.nameMs;
    }

    public final String getNameSc() {
        return this.nameSc;
    }

    public final String getNameTc() {
        return this.nameTc;
    }

    public final String getNameTh() {
        return this.nameTh;
    }

    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.paymentMethod.hashCode() * 31) + this.nameEn.hashCode()) * 31) + this.nameTc.hashCode()) * 31) + this.nameSc.hashCode()) * 31) + this.nameJa.hashCode()) * 31) + this.nameKo.hashCode()) * 31) + this.nameTh.hashCode()) * 31) + this.nameMs.hashCode()) * 31) + this.nameId.hashCode()) * 31;
        String str = this.imageUrl;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Boolean.hashCode(this.isOfficialPartner);
    }

    public final boolean isOfficialPartner() {
        return this.isOfficialPartner;
    }

    public String toString() {
        return "PaymentMethod(paymentMethod=" + this.paymentMethod + ", nameEn=" + this.nameEn + ", nameTc=" + this.nameTc + ", nameSc=" + this.nameSc + ", nameJa=" + this.nameJa + ", nameKo=" + this.nameKo + ", nameTh=" + this.nameTh + ", nameMs=" + this.nameMs + ", nameId=" + this.nameId + ", imageUrl=" + this.imageUrl + ", displayOrder=" + this.displayOrder + ", isOfficialPartner=" + this.isOfficialPartner + ")";
    }
}
