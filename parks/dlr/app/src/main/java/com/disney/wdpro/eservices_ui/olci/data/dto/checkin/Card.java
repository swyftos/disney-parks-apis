package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.service.util.CreditCardUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0097\b\u0018\u0000 j2\u00020\u0001:\u0001jBÙ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010N\u001a\u00020OH\u0016J\n\u0010P\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0005HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010b\u001a\u00020\u0018HÆ\u0003Jà\u0001\u0010c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001¢\u0006\u0002\u0010dJ\u0013\u0010e\u001a\u00020\u00182\b\u0010f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010g\u001a\u00020hHÖ\u0001J\t\u0010i\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\f\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010!\"\u0004\b7\u0010#R\u001a\u0010\u0010\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010\u0011\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010!\"\u0004\b=\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010!\"\u0004\b?\u0010#R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010!\"\u0004\bA\u0010#R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010!\"\u0004\bC\u0010#R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010!\"\u0004\bE\u0010#R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010!\"\u0004\bG\u0010#R\u001a\u0010\u0017\u001a\u00020\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0016\u0010L\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010!¨\u0006k"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "", "paymentMethodId", "", "number", "", "name", "nameType", "type", "brandName", "expiration", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardExpiration;", "address", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardAddress;", "retrievalReferenceNumber", "retrievalReferenceNumberKey", "authAmount", "authCurrency", "appTransactionRef", "authorizationCode", "authorizationType", "creditCardMerchantNumber", "stratusTermId", "processed", "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardExpiration;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardAddress;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getPaymentMethodId", "()Ljava/lang/Long;", "setPaymentMethodId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getNumber", "()Ljava/lang/String;", "setNumber", "(Ljava/lang/String;)V", "getName", "setName", "getNameType", "setNameType", "getType", "setType", "getBrandName", "setBrandName", "getExpiration", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardExpiration;", "setExpiration", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardExpiration;)V", "getAddress", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardAddress;", "setAddress", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardAddress;)V", "getRetrievalReferenceNumber", "setRetrievalReferenceNumber", "getRetrievalReferenceNumberKey", "setRetrievalReferenceNumberKey", "getAuthAmount", "()J", "setAuthAmount", "(J)V", "getAuthCurrency", "setAuthCurrency", "getAppTransactionRef", "setAppTransactionRef", "getAuthorizationCode", "setAuthorizationCode", "getAuthorizationType", "setAuthorizationType", "getCreditCardMerchantNumber", "setCreditCardMerchantNumber", "getStratusTermId", "setStratusTermId", "getProcessed", "()Z", "setProcessed", "(Z)V", "cardNumberLastFourDigits", "getCardNumberLastFourDigits", "getCCBrandName", "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "getCCNameType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardExpiration;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardAddress;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "equals", "other", "hashCode", "", "toString", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Card {
    private static final int FOUR_DIGITS = 4;

    @NotNull
    private static final String REPLACEMENT_DINERS = "DC";

    @NotNull
    private static final String TARGET_DINER = "DINER_CLUB";

    @SerializedName("address")
    @Nullable
    private SettlementMethodsCardAddress address;

    @Nullable
    private String appTransactionRef;
    private long authAmount;

    @NotNull
    private String authCurrency;

    @Nullable
    private String authorizationCode;

    @Nullable
    private String authorizationType;

    @Nullable
    private String brandName;

    @Nullable
    private String creditCardMerchantNumber;

    @SerializedName("expiration")
    @Nullable
    private SettlementMethodsCardExpiration expiration;

    @Nullable
    private String name;

    @Nullable
    private String nameType;

    @Nullable
    private String number;

    @Nullable
    private Long paymentMethodId;
    private transient boolean processed;

    @Nullable
    private String retrievalReferenceNumber;

    @Nullable
    private String retrievalReferenceNumberKey;

    @Nullable
    private String stratusTermId;

    @Nullable
    private String type;
    public static final int $stable = 8;

    public Card() {
        this(null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, false, 262143, null);
    }

    public static /* synthetic */ Card copy$default(Card card, Long l, String str, String str2, String str3, String str4, String str5, SettlementMethodsCardExpiration settlementMethodsCardExpiration, SettlementMethodsCardAddress settlementMethodsCardAddress, String str6, String str7, long j, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        return card.copy((i & 1) != 0 ? card.getPaymentMethodId() : l, (i & 2) != 0 ? card.getNumber() : str, (i & 4) != 0 ? card.getName() : str2, (i & 8) != 0 ? card.getNameType() : str3, (i & 16) != 0 ? card.getType() : str4, (i & 32) != 0 ? card.getBrandName() : str5, (i & 64) != 0 ? card.getExpiration() : settlementMethodsCardExpiration, (i & 128) != 0 ? card.getAddress() : settlementMethodsCardAddress, (i & 256) != 0 ? card.getRetrievalReferenceNumber() : str6, (i & 512) != 0 ? card.getRetrievalReferenceNumberKey() : str7, (i & 1024) != 0 ? card.getAuthAmount() : j, (i & 2048) != 0 ? card.getAuthCurrency() : str8, (i & 4096) != 0 ? card.getAppTransactionRef() : str9, (i & 8192) != 0 ? card.getAuthorizationCode() : str10, (i & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? card.getAuthorizationType() : str11, (i & 32768) != 0 ? card.getCreditCardMerchantNumber() : str12, (i & 65536) != 0 ? card.getStratusTermId() : str13, (i & 131072) != 0 ? card.getProcessed() : z);
    }

    @Nullable
    public final Long component1() {
        return getPaymentMethodId();
    }

    @Nullable
    public final String component10() {
        return getRetrievalReferenceNumberKey();
    }

    public final long component11() {
        return getAuthAmount();
    }

    @NotNull
    public final String component12() {
        return getAuthCurrency();
    }

    @Nullable
    public final String component13() {
        return getAppTransactionRef();
    }

    @Nullable
    public final String component14() {
        return getAuthorizationCode();
    }

    @Nullable
    public final String component15() {
        return getAuthorizationType();
    }

    @Nullable
    public final String component16() {
        return getCreditCardMerchantNumber();
    }

    @Nullable
    public final String component17() {
        return getStratusTermId();
    }

    public final boolean component18() {
        return getProcessed();
    }

    @Nullable
    public final String component2() {
        return getNumber();
    }

    @Nullable
    public final String component3() {
        return getName();
    }

    @Nullable
    public final String component4() {
        return getNameType();
    }

    @Nullable
    public final String component5() {
        return getType();
    }

    @Nullable
    public final String component6() {
        return getBrandName();
    }

    @Nullable
    public final SettlementMethodsCardExpiration component7() {
        return getExpiration();
    }

    @Nullable
    public final SettlementMethodsCardAddress component8() {
        return getAddress();
    }

    @Nullable
    public final String component9() {
        return getRetrievalReferenceNumber();
    }

    @NotNull
    public final Card copy(@Nullable Long paymentMethodId, @Nullable String number, @Nullable String name, @Nullable String nameType, @Nullable String type, @Nullable String brandName, @Nullable SettlementMethodsCardExpiration expiration, @Nullable SettlementMethodsCardAddress address, @Nullable String retrievalReferenceNumber, @Nullable String retrievalReferenceNumberKey, long authAmount, @NotNull String authCurrency, @Nullable String appTransactionRef, @Nullable String authorizationCode, @Nullable String authorizationType, @Nullable String creditCardMerchantNumber, @Nullable String stratusTermId, boolean processed) {
        Intrinsics.checkNotNullParameter(authCurrency, "authCurrency");
        return new Card(paymentMethodId, number, name, nameType, type, brandName, expiration, address, retrievalReferenceNumber, retrievalReferenceNumberKey, authAmount, authCurrency, appTransactionRef, authorizationCode, authorizationType, creditCardMerchantNumber, stratusTermId, processed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Card)) {
            return false;
        }
        Card card = (Card) other;
        return Intrinsics.areEqual(getPaymentMethodId(), card.getPaymentMethodId()) && Intrinsics.areEqual(getNumber(), card.getNumber()) && Intrinsics.areEqual(getName(), card.getName()) && Intrinsics.areEqual(getNameType(), card.getNameType()) && Intrinsics.areEqual(getType(), card.getType()) && Intrinsics.areEqual(getBrandName(), card.getBrandName()) && Intrinsics.areEqual(getExpiration(), card.getExpiration()) && Intrinsics.areEqual(getAddress(), card.getAddress()) && Intrinsics.areEqual(getRetrievalReferenceNumber(), card.getRetrievalReferenceNumber()) && Intrinsics.areEqual(getRetrievalReferenceNumberKey(), card.getRetrievalReferenceNumberKey()) && getAuthAmount() == card.getAuthAmount() && Intrinsics.areEqual(getAuthCurrency(), card.getAuthCurrency()) && Intrinsics.areEqual(getAppTransactionRef(), card.getAppTransactionRef()) && Intrinsics.areEqual(getAuthorizationCode(), card.getAuthorizationCode()) && Intrinsics.areEqual(getAuthorizationType(), card.getAuthorizationType()) && Intrinsics.areEqual(getCreditCardMerchantNumber(), card.getCreditCardMerchantNumber()) && Intrinsics.areEqual(getStratusTermId(), card.getStratusTermId()) && getProcessed() == card.getProcessed();
    }

    @Nullable
    public SettlementMethodsCardAddress getAddress() {
        return this.address;
    }

    @Nullable
    public String getAppTransactionRef() {
        return this.appTransactionRef;
    }

    public long getAuthAmount() {
        return this.authAmount;
    }

    @NotNull
    public String getAuthCurrency() {
        return this.authCurrency;
    }

    @Nullable
    public String getAuthorizationCode() {
        return this.authorizationCode;
    }

    @Nullable
    public String getAuthorizationType() {
        return this.authorizationType;
    }

    @Nullable
    public String getBrandName() {
        return this.brandName;
    }

    @NotNull
    public CreditCardUtils.BrandName getCCBrandName() {
        CreditCardUtils.BrandName brandName = CreditCardUtils.BrandName.DISNEY;
        return Intrinsics.areEqual(brandName.getValue(), getBrandName()) ? brandName : CreditCardUtils.BrandName.GENERIC;
    }

    @Nullable
    public String getCCNameType() {
        String nameType = getNameType();
        if (nameType != null) {
            return StringsKt.replace$default(nameType, TARGET_DINER, REPLACEMENT_DINERS, false, 4, (Object) null);
        }
        return null;
    }

    @Nullable
    public String getCardNumberLastFourDigits() {
        String number = getNumber();
        if (number != null) {
            if (number.length() == 4) {
                return number;
            }
            if (number.length() > 4) {
                String strSubstring = number.substring(number.length() - 4, number.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return null;
    }

    @Nullable
    public String getCreditCardMerchantNumber() {
        return this.creditCardMerchantNumber;
    }

    @Nullable
    public SettlementMethodsCardExpiration getExpiration() {
        return this.expiration;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @Nullable
    public String getNameType() {
        return this.nameType;
    }

    @Nullable
    public String getNumber() {
        return this.number;
    }

    @Nullable
    public Long getPaymentMethodId() {
        return this.paymentMethodId;
    }

    public boolean getProcessed() {
        return this.processed;
    }

    @Nullable
    public String getRetrievalReferenceNumber() {
        return this.retrievalReferenceNumber;
    }

    @Nullable
    public String getRetrievalReferenceNumberKey() {
        return this.retrievalReferenceNumberKey;
    }

    @Nullable
    public String getStratusTermId() {
        return this.stratusTermId;
    }

    @Nullable
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((getPaymentMethodId() == null ? 0 : getPaymentMethodId().hashCode()) * 31) + (getNumber() == null ? 0 : getNumber().hashCode())) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (getNameType() == null ? 0 : getNameType().hashCode())) * 31) + (getType() == null ? 0 : getType().hashCode())) * 31) + (getBrandName() == null ? 0 : getBrandName().hashCode())) * 31) + (getExpiration() == null ? 0 : getExpiration().hashCode())) * 31) + (getAddress() == null ? 0 : getAddress().hashCode())) * 31) + (getRetrievalReferenceNumber() == null ? 0 : getRetrievalReferenceNumber().hashCode())) * 31) + (getRetrievalReferenceNumberKey() == null ? 0 : getRetrievalReferenceNumberKey().hashCode())) * 31) + Long.hashCode(getAuthAmount())) * 31) + getAuthCurrency().hashCode()) * 31) + (getAppTransactionRef() == null ? 0 : getAppTransactionRef().hashCode())) * 31) + (getAuthorizationCode() == null ? 0 : getAuthorizationCode().hashCode())) * 31) + (getAuthorizationType() == null ? 0 : getAuthorizationType().hashCode())) * 31) + (getCreditCardMerchantNumber() == null ? 0 : getCreditCardMerchantNumber().hashCode())) * 31) + (getStratusTermId() != null ? getStratusTermId().hashCode() : 0)) * 31) + Boolean.hashCode(getProcessed());
    }

    public void setAddress(@Nullable SettlementMethodsCardAddress settlementMethodsCardAddress) {
        this.address = settlementMethodsCardAddress;
    }

    public void setAppTransactionRef(@Nullable String str) {
        this.appTransactionRef = str;
    }

    public void setAuthAmount(long j) {
        this.authAmount = j;
    }

    public void setAuthCurrency(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authCurrency = str;
    }

    public void setAuthorizationCode(@Nullable String str) {
        this.authorizationCode = str;
    }

    public void setAuthorizationType(@Nullable String str) {
        this.authorizationType = str;
    }

    public void setBrandName(@Nullable String str) {
        this.brandName = str;
    }

    public void setCreditCardMerchantNumber(@Nullable String str) {
        this.creditCardMerchantNumber = str;
    }

    public void setExpiration(@Nullable SettlementMethodsCardExpiration settlementMethodsCardExpiration) {
        this.expiration = settlementMethodsCardExpiration;
    }

    public void setName(@Nullable String str) {
        this.name = str;
    }

    public void setNameType(@Nullable String str) {
        this.nameType = str;
    }

    public void setNumber(@Nullable String str) {
        this.number = str;
    }

    public void setPaymentMethodId(@Nullable Long l) {
        this.paymentMethodId = l;
    }

    public void setProcessed(boolean z) {
        this.processed = z;
    }

    public void setRetrievalReferenceNumber(@Nullable String str) {
        this.retrievalReferenceNumber = str;
    }

    public void setRetrievalReferenceNumberKey(@Nullable String str) {
        this.retrievalReferenceNumberKey = str;
    }

    public void setStratusTermId(@Nullable String str) {
        this.stratusTermId = str;
    }

    public void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "Card(paymentMethodId=" + getPaymentMethodId() + ", number=" + getNumber() + ", name=" + getName() + ", nameType=" + getNameType() + ", type=" + getType() + ", brandName=" + getBrandName() + ", expiration=" + getExpiration() + ", address=" + getAddress() + ", retrievalReferenceNumber=" + getRetrievalReferenceNumber() + ", retrievalReferenceNumberKey=" + getRetrievalReferenceNumberKey() + ", authAmount=" + getAuthAmount() + ", authCurrency=" + getAuthCurrency() + ", appTransactionRef=" + getAppTransactionRef() + ", authorizationCode=" + getAuthorizationCode() + ", authorizationType=" + getAuthorizationType() + ", creditCardMerchantNumber=" + getCreditCardMerchantNumber() + ", stratusTermId=" + getStratusTermId() + ", processed=" + getProcessed() + ")";
    }

    public Card(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable SettlementMethodsCardExpiration settlementMethodsCardExpiration, @Nullable SettlementMethodsCardAddress settlementMethodsCardAddress, @Nullable String str6, @Nullable String str7, long j, @NotNull String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, boolean z) {
        Intrinsics.checkNotNullParameter(str8, "authCurrency");
        this.paymentMethodId = l;
        this.number = str;
        this.name = str2;
        this.nameType = str3;
        this.type = str4;
        this.brandName = str5;
        this.expiration = settlementMethodsCardExpiration;
        this.address = settlementMethodsCardAddress;
        this.retrievalReferenceNumber = str6;
        this.retrievalReferenceNumberKey = str7;
        this.authAmount = j;
        this.authCurrency = str8;
        this.appTransactionRef = str9;
        this.authorizationCode = str10;
        this.authorizationType = str11;
        this.creditCardMerchantNumber = str12;
        this.stratusTermId = str13;
        this.processed = z;
    }

    public /* synthetic */ Card(Long l, String str, String str2, String str3, String str4, String str5, SettlementMethodsCardExpiration settlementMethodsCardExpiration, SettlementMethodsCardAddress settlementMethodsCardAddress, String str6, String str7, long j, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : settlementMethodsCardExpiration, (i & 128) != 0 ? null : settlementMethodsCardAddress, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? 0L : j, (i & 2048) != 0 ? "USD" : str8, (i & 4096) != 0 ? null : str9, (i & 8192) != 0 ? null : str10, (i & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str11, (i & 32768) != 0 ? null : str12, (i & 65536) != 0 ? null : str13, (i & 131072) != 0 ? false : z);
    }
}
