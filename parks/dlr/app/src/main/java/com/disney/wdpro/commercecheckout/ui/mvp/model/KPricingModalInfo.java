package com.disney.wdpro.commercecheckout.ui.mvp.model;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commercecheckout.mvp.models.AgeGroupCount;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 R2\u00020\u0001:\u0002QRB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u00104\u001a\u0004\u0018\u00010\nJ\b\u00105\u001a\u0004\u0018\u00010\nJ\b\u00106\u001a\u0004\u0018\u00010\nJ\b\u00107\u001a\u0004\u0018\u00010\nJ\b\u00108\u001a\u0004\u0018\u00010\nJ\b\u00109\u001a\u0004\u0018\u00010\nJ\b\u0010:\u001a\u0004\u0018\u00010\nJ\b\u0010;\u001a\u0004\u0018\u00010\nJ\b\u0010<\u001a\u0004\u0018\u00010\nJ\b\u0010=\u001a\u0004\u0018\u00010\nJ\b\u0010>\u001a\u0004\u0018\u00010\nJ\b\u0010?\u001a\u0004\u0018\u00010\nJ\b\u0010@\u001a\u0004\u0018\u00010\nJ\b\u0010A\u001a\u0004\u0018\u00010\nJ\b\u0010B\u001a\u0004\u0018\u00010\nJ\r\u0010C\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010DJ\b\u0010E\u001a\u0004\u0018\u00010\u001dJ\b\u0010F\u001a\u0004\u0018\u00010\u001dJ\b\u0010G\u001a\u0004\u0018\u00010 J\b\u0010H\u001a\u0004\u0018\u00010 J\u0010\u0010I\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#J\b\u0010J\u001a\u0004\u0018\u00010(J\b\u0010K\u001a\u0004\u0018\u00010&J\u0018\u0010L\u001a\u00020M2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u001aH\u0016J\b\u0010O\u001a\u00020\u001aH\u0016J\b\u0010P\u001a\u00020\nH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010)\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001c\u00101\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-¨\u0006S"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "Landroid/os/Parcelable;", "builder", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo$Builder;", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo$Builder;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "screenTitle", "", "pricingModalDescription", "newPriceString", "oldPriceString", "secondaryDescriptionString", "acceptPriceChangesString", "declinePriceChangesString", "validOnSingleDayTemplateString", "validOnMultipleDayTemplateString", "newDownPayment", "oldDownPayment", "newMonthlyPayment", "oldMonthlyPayment", "productIcon", "productName", "numberOfDays", "", "Ljava/lang/Integer;", "validityStartDate", "Ljava/util/Date;", "validityEndDate", "oldPricing", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ProductPricing;", "newPricing", "partyMixList", "", "Lcom/disney/wdpro/commercecheckout/mvp/models/AgeGroupCount;", "preCheckoutFlow", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/PreCheckoutFlow;", "priceModalType", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/PriceModalType;", "userAffiliations", "getUserAffiliations", "()Ljava/lang/String;", "setUserAffiliations", "(Ljava/lang/String;)V", "userSwid", "getUserSwid", "setUserSwid", "productString", "getProductString", "setProductString", "getScreenTitle", "getPricingModalDescription", "getNewPriceString", "getNewDownPaymentString", "getOldDownPaymentString", "getNewMonthlyPayment", "getOldMonthlyPayment", "getOldPriceString", "getSecondaryDescriptionString", "getAcceptPriceChangesString", "getDeclinePriceChangesString", "getValidOnSingleDayTemplateString", "getValidOnMultipleDayTemplateString", "getProductIcon", "getProductName", "getNumberOfDays", "()Ljava/lang/Integer;", "getValidityStartDate", "getValidityEndDate", "getOldPricing", "getNewPricing", "getPartyMixList", "getPriceModalType", "getPreCheckoutFlow", "writeToParcel", "", "flags", "describeContents", "toString", "Builder", "CREATOR", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricingModalInfo implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String acceptPriceChangesString;

    @Nullable
    private String declinePriceChangesString;

    @Nullable
    private String newDownPayment;

    @Nullable
    private String newMonthlyPayment;

    @Nullable
    private String newPriceString;

    @Nullable
    private ProductPricing newPricing;

    @Nullable
    private Integer numberOfDays;

    @Nullable
    private String oldDownPayment;

    @Nullable
    private String oldMonthlyPayment;

    @Nullable
    private String oldPriceString;

    @Nullable
    private ProductPricing oldPricing;

    @Nullable
    private List<? extends AgeGroupCount> partyMixList;

    @Nullable
    private PreCheckoutFlow preCheckoutFlow;

    @Nullable
    private PriceModalType priceModalType;

    @Nullable
    private String pricingModalDescription;

    @Nullable
    private String productIcon;

    @Nullable
    private String productName;

    @Nullable
    private String productString;

    @Nullable
    private String screenTitle;

    @Nullable
    private String secondaryDescriptionString;

    @Nullable
    private String userAffiliations;

    @Nullable
    private String userSwid;

    @Nullable
    private String validOnMultipleDayTemplateString;

    @Nullable
    private String validOnSingleDayTemplateString;

    @Nullable
    private Date validityEndDate;

    @Nullable
    private Date validityStartDate;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010)\u001a\u0004\u0018\u00010\u0005J\b\u0010*\u001a\u0004\u0018\u00010\u0005J\b\u0010+\u001a\u0004\u0018\u00010\u0005J\b\u0010,\u001a\u0004\u0018\u00010\u0005J\b\u0010-\u001a\u0004\u0018\u00010\u0005J\b\u0010.\u001a\u0004\u0018\u00010\u0005J\b\u0010/\u001a\u0004\u0018\u00010\u0005J\b\u00100\u001a\u0004\u0018\u00010\u0005J\b\u00101\u001a\u0004\u0018\u00010\u0005J\b\u00102\u001a\u0004\u0018\u00010\u0005J\b\u00103\u001a\u0004\u0018\u00010\u0005J\b\u00104\u001a\u0004\u0018\u00010\u0005J\b\u00105\u001a\u0004\u0018\u00010\u0005J\r\u00106\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u00107J\b\u00108\u001a\u0004\u0018\u00010\u001aJ\b\u00109\u001a\u0004\u0018\u00010\u001aJ\b\u0010:\u001a\u0004\u0018\u00010\u001dJ\b\u0010;\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010<\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010 J\b\u0010=\u001a\u0004\u0018\u00010\u0005J\b\u0010>\u001a\u0004\u0018\u00010\u0005J\b\u0010?\u001a\u0004\u0018\u00010\u0005J\b\u0010@\u001a\u0004\u0018\u00010\u0005J\b\u0010A\u001a\u0004\u0018\u00010#J\b\u0010B\u001a\u0004\u0018\u00010%J\b\u0010C\u001a\u0004\u0018\u00010\u0005J\b\u0010D\u001a\u0004\u0018\u00010\u0005J\b\u0010E\u001a\u0004\u0018\u00010\u0005J\u0006\u0010F\u001a\u00020\u0000J\u0010\u0010G\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010H\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010I\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010J\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010K\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010L\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010M\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010N\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010O\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010P\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010Q\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010R\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u0015\u0010S\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010TJ\u0010\u0010U\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010V\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010W\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010X\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0014\u0010Y\u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 J\u0010\u0010Z\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010[\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\\\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0010\u0010]\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u000e\u0010^\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#J\u000e\u0010_\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%J\u000e\u0010`\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0005J\u0010\u0010a\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0005J\u0010\u0010b\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0005J\u0006\u0010c\u001a\u00020dR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo$Builder;", "", "<init>", "()V", "screenTitle", "", "pricingModalDescription", "newPriceString", "oldPriceString", "secondaryDescriptionString", "acceptPriceChangesString", "declinePriceChangesString", "newPriceTemplateString", "oldPriceTemplateString", "validOnSingleDayTemplateString", "validOnMultipleDayTemplateString", "newDownPayment", "oldDownPayment", "newMonthlyPayment", "oldMonthlyPayment", "productIcon", "productName", "numberOfDays", "", "Ljava/lang/Integer;", "validityStartDate", "Ljava/util/Date;", "validityEndDate", "oldPricing", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ProductPricing;", "newPricing", "partyMixList", "", "Lcom/disney/wdpro/commercecheckout/mvp/models/AgeGroupCount;", "priceModalType", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/PriceModalType;", "preCheckoutFlow", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/PreCheckoutFlow;", "userAffiliations", "userSwid", "productString", "getScreenTitle", "getPricingModalDescription", "getNewPriceString", "getOldPriceString", "getSecondaryDescriptionString", "getAcceptPriceChangesString", "getDeclinePriceChangesString", "getNewPriceTemplateString", "getOldPriceTemplateString", "getValidOnSingleDayTemplateString", "getValidOnMultipleDayTemplateString", "getProductIcon", "getProductName", "getNumberOfDays", "()Ljava/lang/Integer;", "getValidityStartDate", "getValidityEndDate", "getOldPricing", "getNewPricing", "getPartyMixList", "getNewDownPayment", "getOldDownPayment", "getNewMonthlyPayment", "getOldMonthlyPayment", "getPriceModalType", "getPreCheckoutFlow", "getUserAffiliations", "getUserSwid", "getProductString", "setScreenTitle", "setPricingModalDescription", "setNewPriceString", "setOldPriceString", "setSecondaryDescriptionString", "setAcceptPriceChangesString", "setDeclinePriceChangesString", "setNewPriceTemplateString", "setOldPriceTemplateString", "setValidOnSingleDayTemplateString", "setValidOnMultipleDayTemplateString", "setProductIcon", "setProductName", "setNumberOfDays", "(Ljava/lang/Integer;)Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo$Builder;", "setValidityStartDate", "setValidityEndDate", "setOldPricing", "setNewPricing", "setPartyMixList", "setNewDownPaymentString", "setOldDownPaymentString", "setNewMonthlyPayment", "setOldMonthlyPayment", "setPriceModalType", "setPreCheckoutFlow", "setUserAffiliations", "setUserSwid", "setProductString", "build", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private String acceptPriceChangesString;

        @Nullable
        private String declinePriceChangesString;

        @Nullable
        private String newDownPayment;

        @Nullable
        private String newMonthlyPayment;

        @Nullable
        private String newPriceString;

        @Nullable
        private String newPriceTemplateString;

        @Nullable
        private ProductPricing newPricing;

        @Nullable
        private Integer numberOfDays;

        @Nullable
        private String oldDownPayment;

        @Nullable
        private String oldMonthlyPayment;

        @Nullable
        private String oldPriceString;

        @Nullable
        private String oldPriceTemplateString;

        @Nullable
        private ProductPricing oldPricing;

        @Nullable
        private List<? extends AgeGroupCount> partyMixList;

        @Nullable
        private PreCheckoutFlow preCheckoutFlow;

        @Nullable
        private PriceModalType priceModalType = PriceModalType.ANNUAL_PASS;

        @Nullable
        private String pricingModalDescription;

        @Nullable
        private String productIcon;

        @Nullable
        private String productName;

        @Nullable
        private String productString;

        @Nullable
        private String screenTitle;

        @Nullable
        private String secondaryDescriptionString;

        @Nullable
        private String userAffiliations;

        @Nullable
        private String userSwid;

        @Nullable
        private String validOnMultipleDayTemplateString;

        @Nullable
        private String validOnSingleDayTemplateString;

        @Nullable
        private Date validityEndDate;

        @Nullable
        private Date validityStartDate;

        @NotNull
        public final KPricingModalInfo build() {
            return new KPricingModalInfo(this);
        }

        @Nullable
        public final String getAcceptPriceChangesString() {
            return this.acceptPriceChangesString;
        }

        @Nullable
        public final String getDeclinePriceChangesString() {
            return this.declinePriceChangesString;
        }

        @Nullable
        public final String getNewDownPayment() {
            return this.newDownPayment;
        }

        @Nullable
        public final String getNewMonthlyPayment() {
            return this.newMonthlyPayment;
        }

        @Nullable
        public final String getNewPriceString() {
            return this.newPriceString;
        }

        @Nullable
        public final String getNewPriceTemplateString() {
            return this.newPriceTemplateString;
        }

        @Nullable
        public final ProductPricing getNewPricing() {
            return this.newPricing;
        }

        @Nullable
        public final Integer getNumberOfDays() {
            return this.numberOfDays;
        }

        @Nullable
        public final String getOldDownPayment() {
            return this.oldDownPayment;
        }

        @Nullable
        public final String getOldMonthlyPayment() {
            return this.oldMonthlyPayment;
        }

        @Nullable
        public final String getOldPriceString() {
            return this.oldPriceString;
        }

        @Nullable
        public final String getOldPriceTemplateString() {
            return this.oldPriceTemplateString;
        }

        @Nullable
        public final ProductPricing getOldPricing() {
            return this.oldPricing;
        }

        @Nullable
        public final List<AgeGroupCount> getPartyMixList() {
            return this.partyMixList;
        }

        @Nullable
        public final PreCheckoutFlow getPreCheckoutFlow() {
            return this.preCheckoutFlow;
        }

        @Nullable
        public final PriceModalType getPriceModalType() {
            return this.priceModalType;
        }

        @Nullable
        public final String getPricingModalDescription() {
            return this.pricingModalDescription;
        }

        @Nullable
        public final String getProductIcon() {
            return this.productIcon;
        }

        @Nullable
        public final String getProductName() {
            return this.productName;
        }

        @Nullable
        public final String getProductString() {
            return this.productString;
        }

        @Nullable
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        public final String getSecondaryDescriptionString() {
            return this.secondaryDescriptionString;
        }

        @Nullable
        public final String getUserAffiliations() {
            return this.userAffiliations;
        }

        @Nullable
        public final String getUserSwid() {
            return this.userSwid;
        }

        @Nullable
        public final String getValidOnMultipleDayTemplateString() {
            return this.validOnMultipleDayTemplateString;
        }

        @Nullable
        public final String getValidOnSingleDayTemplateString() {
            return this.validOnSingleDayTemplateString;
        }

        @Nullable
        public final Date getValidityEndDate() {
            Date date = this.validityEndDate;
            Object objClone = date != null ? date.clone() : null;
            if (objClone instanceof Date) {
                return (Date) objClone;
            }
            return null;
        }

        @Nullable
        public final Date getValidityStartDate() {
            Date date = this.validityStartDate;
            Object objClone = date != null ? date.clone() : null;
            if (objClone instanceof Date) {
                return (Date) objClone;
            }
            return null;
        }

        @NotNull
        public final Builder setAcceptPriceChangesString(@Nullable String acceptPriceChangesString) {
            this.acceptPriceChangesString = acceptPriceChangesString;
            return this;
        }

        @NotNull
        public final Builder setDeclinePriceChangesString(@Nullable String declinePriceChangesString) {
            this.declinePriceChangesString = declinePriceChangesString;
            return this;
        }

        @NotNull
        public final Builder setNewDownPaymentString(@Nullable String newDownPayment) {
            this.newDownPayment = newDownPayment;
            return this;
        }

        @NotNull
        public final Builder setNewMonthlyPayment(@Nullable String newMonthlyPayment) {
            this.newMonthlyPayment = newMonthlyPayment;
            return this;
        }

        @NotNull
        public final Builder setNewPriceString(@Nullable String newPriceString) {
            this.newPriceString = newPriceString;
            return this;
        }

        @NotNull
        public final Builder setNewPriceTemplateString(@Nullable String newPriceTemplateString) {
            this.newPriceTemplateString = newPriceTemplateString;
            return this;
        }

        @NotNull
        public final Builder setNewPricing(@Nullable ProductPricing newPricing) {
            this.newPricing = newPricing;
            return this;
        }

        @NotNull
        public final Builder setNumberOfDays(@Nullable Integer numberOfDays) {
            this.numberOfDays = numberOfDays;
            return this;
        }

        @NotNull
        public final Builder setOldDownPaymentString(@Nullable String oldDownPayment) {
            this.oldDownPayment = oldDownPayment;
            return this;
        }

        @NotNull
        public final Builder setOldMonthlyPayment(@Nullable String oldMonthlyPayment) {
            this.oldMonthlyPayment = oldMonthlyPayment;
            return this;
        }

        @NotNull
        public final Builder setOldPriceString(@Nullable String oldPriceString) {
            this.oldPriceString = oldPriceString;
            return this;
        }

        @NotNull
        public final Builder setOldPriceTemplateString(@Nullable String oldPriceTemplateString) {
            this.oldPriceTemplateString = oldPriceTemplateString;
            return this;
        }

        @NotNull
        public final Builder setOldPricing(@Nullable ProductPricing oldPricing) {
            this.oldPricing = oldPricing;
            return this;
        }

        @NotNull
        public final Builder setPartyMixList(@NotNull List<? extends AgeGroupCount> partyMixList) {
            Intrinsics.checkNotNullParameter(partyMixList, "partyMixList");
            this.partyMixList = partyMixList;
            return this;
        }

        @NotNull
        public final Builder setPreCheckoutFlow(@NotNull PreCheckoutFlow preCheckoutFlow) {
            Intrinsics.checkNotNullParameter(preCheckoutFlow, "preCheckoutFlow");
            this.preCheckoutFlow = preCheckoutFlow;
            return this;
        }

        @NotNull
        public final Builder setPriceModalType(@NotNull PriceModalType priceModalType) {
            Intrinsics.checkNotNullParameter(priceModalType, "priceModalType");
            this.priceModalType = priceModalType;
            return this;
        }

        @NotNull
        public final Builder setPricingModalDescription(@Nullable String pricingModalDescription) {
            this.pricingModalDescription = pricingModalDescription;
            return this;
        }

        @NotNull
        public final Builder setProductIcon(@Nullable String productIcon) {
            this.productIcon = productIcon;
            return this;
        }

        @NotNull
        public final Builder setProductName(@Nullable String productName) {
            this.productName = productName;
            return this;
        }

        @NotNull
        public final Builder setProductString(@Nullable String productString) {
            this.productString = productString;
            return this;
        }

        @NotNull
        public final Builder setScreenTitle() {
            this.screenTitle = this.screenTitle;
            return this;
        }

        @NotNull
        public final Builder setSecondaryDescriptionString(@Nullable String secondaryDescriptionString) {
            this.secondaryDescriptionString = secondaryDescriptionString;
            return this;
        }

        @NotNull
        public final Builder setUserAffiliations(@NotNull String userAffiliations) {
            Intrinsics.checkNotNullParameter(userAffiliations, "userAffiliations");
            this.userAffiliations = userAffiliations;
            return this;
        }

        @NotNull
        public final Builder setUserSwid(@Nullable String userSwid) {
            this.userSwid = userSwid;
            return this;
        }

        @NotNull
        public final Builder setValidOnMultipleDayTemplateString(@Nullable String validOnMultipleDayTemplateString) {
            this.validOnMultipleDayTemplateString = validOnMultipleDayTemplateString;
            return this;
        }

        @NotNull
        public final Builder setValidOnSingleDayTemplateString(@Nullable String validOnSingleDayTemplateString) {
            this.validOnSingleDayTemplateString = validOnSingleDayTemplateString;
            return this;
        }

        @NotNull
        public final Builder setValidityEndDate(@Nullable Date validityEndDate) {
            if (validityEndDate != null) {
                Object objClone = validityEndDate.clone();
                Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Date");
                this.validityEndDate = (Date) objClone;
            }
            return this;
        }

        @NotNull
        public final Builder setValidityStartDate(@Nullable Date validityStartDate) {
            if (validityStartDate != null) {
                Object objClone = validityStartDate.clone();
                Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Date");
                this.validityStartDate = (Date) objClone;
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commercecheckout.ui.mvp.model.KPricingModalInfo$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<KPricingModalInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public KPricingModalInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new KPricingModalInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public KPricingModalInfo[] newArray(int size) {
            return new KPricingModalInfo[size];
        }
    }

    public KPricingModalInfo(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.priceModalType = PriceModalType.ANNUAL_PASS;
        this.screenTitle = builder.getScreenTitle();
        this.pricingModalDescription = builder.getPricingModalDescription();
        this.newPriceString = builder.getNewPriceString();
        this.oldPriceString = builder.getOldPriceString();
        this.secondaryDescriptionString = builder.getSecondaryDescriptionString();
        this.acceptPriceChangesString = builder.getAcceptPriceChangesString();
        this.declinePriceChangesString = builder.getDeclinePriceChangesString();
        this.validOnSingleDayTemplateString = builder.getValidOnSingleDayTemplateString();
        this.validOnMultipleDayTemplateString = builder.getValidOnMultipleDayTemplateString();
        this.newDownPayment = builder.getNewDownPayment();
        this.oldDownPayment = builder.getOldDownPayment();
        this.newMonthlyPayment = builder.getNewMonthlyPayment();
        this.oldMonthlyPayment = builder.getOldMonthlyPayment();
        this.productIcon = builder.getProductIcon();
        this.productName = builder.getProductName();
        this.numberOfDays = builder.getNumberOfDays();
        this.validityStartDate = builder.getValidityStartDate();
        this.validityEndDate = builder.getValidityEndDate();
        this.oldPricing = builder.getOldPricing();
        this.newPricing = builder.getNewPricing();
        this.partyMixList = builder.getPartyMixList();
        this.priceModalType = builder.getPriceModalType();
        this.preCheckoutFlow = builder.getPreCheckoutFlow();
        this.userAffiliations = builder.getUserAffiliations();
        this.userSwid = builder.getUserSwid();
        this.productString = builder.getProductString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getAcceptPriceChangesString() {
        return this.acceptPriceChangesString;
    }

    @Nullable
    public final String getDeclinePriceChangesString() {
        return this.declinePriceChangesString;
    }

    @Nullable
    /* JADX INFO: renamed from: getNewDownPaymentString, reason: from getter */
    public final String getNewDownPayment() {
        return this.newDownPayment;
    }

    @Nullable
    public final String getNewMonthlyPayment() {
        return this.newMonthlyPayment;
    }

    @Nullable
    public final String getNewPriceString() {
        return this.newPriceString;
    }

    @Nullable
    public final ProductPricing getNewPricing() {
        return this.newPricing;
    }

    @Nullable
    public final Integer getNumberOfDays() {
        return this.numberOfDays;
    }

    @Nullable
    /* JADX INFO: renamed from: getOldDownPaymentString, reason: from getter */
    public final String getOldDownPayment() {
        return this.oldDownPayment;
    }

    @Nullable
    public final String getOldMonthlyPayment() {
        return this.oldMonthlyPayment;
    }

    @Nullable
    public final String getOldPriceString() {
        return this.oldPriceString;
    }

    @Nullable
    public final ProductPricing getOldPricing() {
        return this.oldPricing;
    }

    @Nullable
    public final List<AgeGroupCount> getPartyMixList() {
        return this.partyMixList;
    }

    @Nullable
    public final PreCheckoutFlow getPreCheckoutFlow() {
        return this.preCheckoutFlow;
    }

    @Nullable
    public final PriceModalType getPriceModalType() {
        return this.priceModalType;
    }

    @Nullable
    public final String getPricingModalDescription() {
        return this.pricingModalDescription;
    }

    @Nullable
    public final String getProductIcon() {
        return this.productIcon;
    }

    @Nullable
    public final String getProductName() {
        return this.productName;
    }

    @Nullable
    public final String getProductString() {
        return this.productString;
    }

    @Nullable
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final String getSecondaryDescriptionString() {
        return this.secondaryDescriptionString;
    }

    @Nullable
    public final String getUserAffiliations() {
        return this.userAffiliations;
    }

    @Nullable
    public final String getUserSwid() {
        return this.userSwid;
    }

    @Nullable
    public final String getValidOnMultipleDayTemplateString() {
        return this.validOnMultipleDayTemplateString;
    }

    @Nullable
    public final String getValidOnSingleDayTemplateString() {
        return this.validOnSingleDayTemplateString;
    }

    @Nullable
    public final Date getValidityEndDate() {
        Date date = this.validityEndDate;
        Object objClone = date != null ? date.clone() : null;
        if (objClone instanceof Date) {
            return (Date) objClone;
        }
        return null;
    }

    @Nullable
    public final Date getValidityStartDate() {
        Date date = this.validityStartDate;
        Object objClone = date != null ? date.clone() : null;
        if (objClone instanceof Date) {
            return (Date) objClone;
        }
        return null;
    }

    public final void setProductString(@Nullable String str) {
        this.productString = str;
    }

    public final void setUserAffiliations(@Nullable String str) {
        this.userAffiliations = str;
    }

    public final void setUserSwid(@Nullable String str) {
        this.userSwid = str;
    }

    @NotNull
    public String toString() {
        return "KPricingModalInfo(screenTitle=" + this.screenTitle + ", pricingModalDescription=" + this.pricingModalDescription + ", newPriceString=" + this.newPriceString + ", oldPriceString=" + this.oldPriceString + ", secondaryDescriptionString=" + this.secondaryDescriptionString + ", acceptPriceChangesString=" + this.acceptPriceChangesString + ", declinePriceChangesString=" + this.declinePriceChangesString + ", validOnSingleDayTemplateString=" + this.validOnSingleDayTemplateString + ", validOnMultipleDayTemplateString=" + this.validOnMultipleDayTemplateString + ", productIcon=" + this.productIcon + ", productName=" + this.productName + ", numberOfDays=" + this.numberOfDays + ", validityStartDate=" + this.validityStartDate + ", validityEndDate=" + this.validityEndDate + ", oldPricing=" + this.oldPricing + ", newPricing=" + this.newPricing + ", partyMixList=" + this.partyMixList + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.screenTitle);
        parcel.writeString(this.pricingModalDescription);
        parcel.writeString(this.newPriceString);
        parcel.writeString(this.oldPriceString);
        parcel.writeString(this.secondaryDescriptionString);
        parcel.writeString(this.acceptPriceChangesString);
        parcel.writeString(this.declinePriceChangesString);
        parcel.writeString(this.validOnSingleDayTemplateString);
        parcel.writeString(this.validOnMultipleDayTemplateString);
        parcel.writeString(this.productIcon);
        parcel.writeString(this.productName);
        Integer num = this.numberOfDays;
        parcel.writeInt(num != null ? num.intValue() : 0);
        Date date = this.validityStartDate;
        parcel.writeLong(date != null ? date.getTime() : 0L);
        Date date2 = this.validityEndDate;
        parcel.writeLong(date2 != null ? date2.getTime() : 0L);
        parcel.writeParcelable(this.oldPricing, flags);
        parcel.writeParcelable(this.newPricing, flags);
        parcel.writeList(this.partyMixList);
        parcel.writeString(this.newDownPayment);
        parcel.writeString(this.oldDownPayment);
        parcel.writeString(this.newMonthlyPayment);
        parcel.writeString(this.oldMonthlyPayment);
        parcel.writeSerializable(this.priceModalType);
    }

    public KPricingModalInfo(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.priceModalType = PriceModalType.ANNUAL_PASS;
        this.screenTitle = parcel.readString();
        this.pricingModalDescription = parcel.readString();
        this.newPriceString = parcel.readString();
        this.oldPriceString = parcel.readString();
        this.secondaryDescriptionString = parcel.readString();
        this.acceptPriceChangesString = parcel.readString();
        this.declinePriceChangesString = parcel.readString();
        this.validOnSingleDayTemplateString = parcel.readString();
        this.validOnMultipleDayTemplateString = parcel.readString();
        this.productIcon = parcel.readString();
        this.productName = parcel.readString();
        this.numberOfDays = Integer.valueOf(parcel.readInt());
        this.validityStartDate = new Date(parcel.readLong());
        this.validityEndDate = new Date(parcel.readLong());
        this.newDownPayment = parcel.readString();
        this.oldDownPayment = parcel.readString();
        this.newMonthlyPayment = parcel.readString();
        this.oldMonthlyPayment = parcel.readString();
        this.priceModalType = PriceModalType.valueOf(String.valueOf(parcel.readString()));
        if (Build.VERSION.SDK_INT >= 33) {
            this.oldPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader(), ProductPricing.class);
            this.newPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader(), ProductPricing.class);
            List<? extends AgeGroupCount> list = this.partyMixList;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup?>");
            parcel.readList((ArrayList) list, PricePerCountItem.class.getClassLoader(), ModalAgeGroup.class);
            return;
        }
        this.oldPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        this.newPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        new ArrayList();
        List<? extends AgeGroupCount> list2 = this.partyMixList;
        Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup?>");
        parcel.readList((ArrayList) list2, PricePerCountItem.class.getClassLoader());
    }
}
