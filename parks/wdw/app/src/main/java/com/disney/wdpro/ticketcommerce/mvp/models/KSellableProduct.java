package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 H2\u00020\u0001:\u0002GHB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0014\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010@\u001a\u0004\u0018\u00010\nJ\u0018\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020EH\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\fR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u001b\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\fR\u0013\u0010\"\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\fR\u0010\u0010$\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010%\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\fR\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0019\u0010+\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0019\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\"\u00101\u001a\u0004\u0018\u0001002\b\u0010/\u001a\u0004\u0018\u000100@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\"\u00104\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\fR\"\u00106\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\fR\"\u00108\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\fR\"\u0010:\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\fR\"\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\fR\"\u0010>\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u00010\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\f¨\u0006I"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KSellableProduct;", "Landroid/os/Parcelable;", "builder", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KSellableProduct$Builder;", "<init>", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/KSellableProduct$Builder;)V", "in", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "productTypeId", "", "getProductTypeId", "()Ljava/lang/String;", "productTicketDaysText", "getProductTicketDaysText", "productIsVariablePricing", "", "getProductIsVariablePricing", "()Z", "productIsSpecialOffer", "getProductIsSpecialOffer", "productTypeName", "getProductTypeName", "productListDescription", "getProductListDescription", "productBackDescription", "getProductBackDescription", "productInformationList", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;", "getProductInformationList", "()Ljava/util/List;", "affiliationName", "getAffiliationName", "affiliationSubtitle", "getAffiliationSubtitle", "productListBenefits", "affiliationKey", "getAffiliationKey", "productKey", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductKey;", "getProductKey", "()Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductKey;", "productTypeFeatureIds", "getProductTypeFeatureIds", "productInstanceFeatureIds", "getProductInstanceFeatureIds", "value", "Lcom/disney/wdpro/ticketcommerce/mvp/models/BlockoutDate;", "blockoutDate", "getBlockoutDate", "()Lcom/disney/wdpro/ticketcommerce/mvp/models/BlockoutDate;", "calendarTitleSingleDay", "getCalendarTitleSingleDay", "calendarTitleMultiDay", "getCalendarTitleMultiDay", "calendarDescriptionSingleDay", "getCalendarDescriptionSingleDay", "calendarDescriptionMultiDay", "getCalendarDescriptionMultiDay", "calendarLinkText", "getCalendarLinkText", "calendarLink", "getCalendarLink", "getproductListBenefits", "writeToParcel", "", "parcel", "i", "", "describeContents", "Builder", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KSellableProduct implements Parcelable {

    @Nullable
    private final String affiliationKey;

    @Nullable
    private final String affiliationName;

    @Nullable
    private final String affiliationSubtitle;

    @Nullable
    private BlockoutDate blockoutDate;

    @Nullable
    private String calendarDescriptionMultiDay;

    @Nullable
    private String calendarDescriptionSingleDay;

    @Nullable
    private String calendarLink;

    @Nullable
    private String calendarLinkText;

    @Nullable
    private String calendarTitleMultiDay;

    @Nullable
    private String calendarTitleSingleDay;

    @Nullable
    private final String productBackDescription;

    @Nullable
    private final List<ProductInformation> productInformationList;

    @Nullable
    private final List<String> productInstanceFeatureIds;
    private final boolean productIsSpecialOffer;
    private final boolean productIsVariablePricing;

    @Nullable
    private final ProductKey productKey;

    @Nullable
    private final String productListBenefits;

    @Nullable
    private final String productListDescription;

    @Nullable
    private final String productTicketDaysText;

    @Nullable
    private final List<String> productTypeFeatureIds;

    @Nullable
    private final String productTypeId;

    @Nullable
    private final String productTypeName;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<KSellableProduct> CREATOR = new Parcelable.Creator<KSellableProduct>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.KSellableProduct$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KSellableProduct createFromParcel(Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new KSellableProduct(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KSellableProduct[] newArray(int size) {
            return new KSellableProduct[size];
        }
    };

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010!\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u000e\u0010V\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010W\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eJ\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0018\u0010'\u001a\u00020\u00002\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#J\u0010\u0010+\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0010\u0010.\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u0010\u00101\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00106\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u000103J\u0016\u0010:\u001a\u00020\u00002\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010#J\u0016\u0010=\u001a\u00020\u00002\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010#J\u0010\u0010B\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010?J\u0010\u0010F\u001a\u00020\u00002\b\u0010D\u001a\u0004\u0018\u00010\u0005J\u0010\u0010I\u001a\u00020\u00002\b\u0010G\u001a\u0004\u0018\u00010\u0005J\u0010\u0010L\u001a\u00020\u00002\b\u0010J\u001a\u0004\u0018\u00010\u0005J\u0010\u0010O\u001a\u00020\u00002\b\u0010M\u001a\u0004\u0018\u00010\u0005J\u0010\u0010R\u001a\u00020\u00002\b\u0010P\u001a\u0004\u0018\u00010\u0005J\u0010\u0010U\u001a\u00020\u00002\b\u0010S\u001a\u0004\u0018\u00010\u0005J\u0006\u0010Y\u001a\u00020ZR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR$\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\tR\u001c\u0010,\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0007\"\u0004\b.\u0010\tR\u001c\u0010/\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0007\"\u0004\b1\u0010\tR\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010&\"\u0004\b:\u0010(R\"\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010&\"\u0004\b=\u0010(R\u001c\u0010>\u001a\u0004\u0018\u00010?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010D\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0007\"\u0004\bF\u0010\tR\u001c\u0010G\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0007\"\u0004\bI\u0010\tR\u001c\u0010J\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0007\"\u0004\bL\u0010\tR\u001c\u0010M\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0007\"\u0004\bO\u0010\tR\u001c\u0010P\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0007\"\u0004\bR\u0010\tR\u001c\u0010S\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0007\"\u0004\bU\u0010\t¨\u0006["}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/models/KSellableProduct$Builder;", "", "<init>", "()V", "productTypeId", "", "getProductTypeId", "()Ljava/lang/String;", "setProductTypeId", "(Ljava/lang/String;)V", "productTicketDaysText", "getProductTicketDaysText", "setProductTicketDaysText", "productIsVariablePricing", "", "getProductIsVariablePricing", "()Z", "setProductIsVariablePricing", "(Z)V", "productIsSpecialOffer", "getProductIsSpecialOffer", "setProductIsSpecialOffer", "productTypeName", "getProductTypeName", "setProductTypeName", "productListBenefits", "getProductListBenefits", "setProductListBenefits", "productBackDescription", "getProductBackDescription", "setProductBackDescription", "productListDescription", "getProductListDescription", "setProductListDescription", "productInformationList", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductInformation;", "getProductInformationList", "()Ljava/util/List;", "setProductInformationList", "(Ljava/util/List;)V", "affiliationName", "getAffiliationName", "setAffiliationName", "affiliationSubtitle", "getAffiliationSubtitle", "setAffiliationSubtitle", "affiliationKey", "getAffiliationKey", "setAffiliationKey", "productKey", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductKey;", "getProductKey", "()Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductKey;", "setProductKey", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductKey;)V", "productTypeFeatureIds", "getProductTypeFeatureIds", "setProductTypeFeatureIds", "productInstanceFeatureIds", "getProductInstanceFeatureIds", "setProductInstanceFeatureIds", "blockoutDate", "Lcom/disney/wdpro/ticketcommerce/mvp/models/BlockoutDate;", "getBlockoutDate", "()Lcom/disney/wdpro/ticketcommerce/mvp/models/BlockoutDate;", "setBlockoutDate", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/BlockoutDate;)V", "calendarTitleSingleDay", "getCalendarTitleSingleDay", "setCalendarTitleSingleDay", "calendarTitleMultiDay", "getCalendarTitleMultiDay", "setCalendarTitleMultiDay", "calendarDescriptionSingleDay", "getCalendarDescriptionSingleDay", "setCalendarDescriptionSingleDay", "calendarDescriptionMultiDay", "getCalendarDescriptionMultiDay", "setCalendarDescriptionMultiDay", "calendarLinkText", "getCalendarLinkText", "setCalendarLinkText", "calendarLink", "getCalendarLink", "setCalendarLink", "setIsVariablePricing", "setIsSpecialOffer", "featureIds", "build", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KSellableProduct;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private String affiliationKey;

        @Nullable
        private String affiliationName;

        @Nullable
        private String affiliationSubtitle;

        @Nullable
        private BlockoutDate blockoutDate;

        @Nullable
        private String calendarDescriptionMultiDay;

        @Nullable
        private String calendarDescriptionSingleDay;

        @Nullable
        private String calendarLink;

        @Nullable
        private String calendarLinkText;

        @Nullable
        private String calendarTitleMultiDay;

        @Nullable
        private String calendarTitleSingleDay;

        @Nullable
        private String productBackDescription;

        @Nullable
        private List<? extends ProductInformation> productInformationList;

        @Nullable
        private List<String> productInstanceFeatureIds;
        private boolean productIsSpecialOffer;
        private boolean productIsVariablePricing;

        @Nullable
        private ProductKey productKey;

        @Nullable
        private String productListBenefits;

        @Nullable
        private String productListDescription;

        @Nullable
        private String productTicketDaysText;

        @Nullable
        private List<String> productTypeFeatureIds;

        @Nullable
        private String productTypeId;

        @Nullable
        private String productTypeName;

        @NotNull
        public final KSellableProduct build() {
            return new KSellableProduct(this);
        }

        @Nullable
        public final String getAffiliationKey() {
            return this.affiliationKey;
        }

        @Nullable
        public final String getAffiliationName() {
            return this.affiliationName;
        }

        @Nullable
        public final String getAffiliationSubtitle() {
            return this.affiliationSubtitle;
        }

        @Nullable
        public final BlockoutDate getBlockoutDate() {
            return this.blockoutDate;
        }

        @Nullable
        public final String getCalendarDescriptionMultiDay() {
            return this.calendarDescriptionMultiDay;
        }

        @Nullable
        public final String getCalendarDescriptionSingleDay() {
            return this.calendarDescriptionSingleDay;
        }

        @Nullable
        public final String getCalendarLink() {
            return this.calendarLink;
        }

        @Nullable
        public final String getCalendarLinkText() {
            return this.calendarLinkText;
        }

        @Nullable
        public final String getCalendarTitleMultiDay() {
            return this.calendarTitleMultiDay;
        }

        @Nullable
        public final String getCalendarTitleSingleDay() {
            return this.calendarTitleSingleDay;
        }

        @Nullable
        public final String getProductBackDescription() {
            return this.productBackDescription;
        }

        @Nullable
        public final List<ProductInformation> getProductInformationList() {
            return this.productInformationList;
        }

        @Nullable
        public final List<String> getProductInstanceFeatureIds() {
            return this.productInstanceFeatureIds;
        }

        public final boolean getProductIsSpecialOffer() {
            return this.productIsSpecialOffer;
        }

        public final boolean getProductIsVariablePricing() {
            return this.productIsVariablePricing;
        }

        @Nullable
        public final ProductKey getProductKey() {
            return this.productKey;
        }

        @Nullable
        public final String getProductListBenefits() {
            return this.productListBenefits;
        }

        @Nullable
        public final String getProductListDescription() {
            return this.productListDescription;
        }

        @Nullable
        public final String getProductTicketDaysText() {
            return this.productTicketDaysText;
        }

        @Nullable
        public final List<String> getProductTypeFeatureIds() {
            return this.productTypeFeatureIds;
        }

        @Nullable
        public final String getProductTypeId() {
            return this.productTypeId;
        }

        @Nullable
        public final String getProductTypeName() {
            return this.productTypeName;
        }

        /* JADX INFO: renamed from: setAffiliationKey, reason: collision with other method in class */
        public final void m43setAffiliationKey(@Nullable String str) {
            this.affiliationKey = str;
        }

        /* JADX INFO: renamed from: setAffiliationName, reason: collision with other method in class */
        public final void m44setAffiliationName(@Nullable String str) {
            this.affiliationName = str;
        }

        /* JADX INFO: renamed from: setAffiliationSubtitle, reason: collision with other method in class */
        public final void m45setAffiliationSubtitle(@Nullable String str) {
            this.affiliationSubtitle = str;
        }

        /* JADX INFO: renamed from: setBlockoutDate, reason: collision with other method in class */
        public final void m46setBlockoutDate(@Nullable BlockoutDate blockoutDate) {
            this.blockoutDate = blockoutDate;
        }

        /* JADX INFO: renamed from: setCalendarDescriptionMultiDay, reason: collision with other method in class */
        public final void m47setCalendarDescriptionMultiDay(@Nullable String str) {
            this.calendarDescriptionMultiDay = str;
        }

        /* JADX INFO: renamed from: setCalendarDescriptionSingleDay, reason: collision with other method in class */
        public final void m48setCalendarDescriptionSingleDay(@Nullable String str) {
            this.calendarDescriptionSingleDay = str;
        }

        /* JADX INFO: renamed from: setCalendarLink, reason: collision with other method in class */
        public final void m49setCalendarLink(@Nullable String str) {
            this.calendarLink = str;
        }

        /* JADX INFO: renamed from: setCalendarLinkText, reason: collision with other method in class */
        public final void m50setCalendarLinkText(@Nullable String str) {
            this.calendarLinkText = str;
        }

        /* JADX INFO: renamed from: setCalendarTitleMultiDay, reason: collision with other method in class */
        public final void m51setCalendarTitleMultiDay(@Nullable String str) {
            this.calendarTitleMultiDay = str;
        }

        /* JADX INFO: renamed from: setCalendarTitleSingleDay, reason: collision with other method in class */
        public final void m52setCalendarTitleSingleDay(@Nullable String str) {
            this.calendarTitleSingleDay = str;
        }

        @NotNull
        public final Builder setIsSpecialOffer(boolean productIsSpecialOffer) {
            this.productIsSpecialOffer = productIsSpecialOffer;
            return this;
        }

        @NotNull
        public final Builder setIsVariablePricing(boolean productIsVariablePricing) {
            this.productIsVariablePricing = productIsVariablePricing;
            return this;
        }

        /* JADX INFO: renamed from: setProductBackDescription, reason: collision with other method in class */
        public final void m53setProductBackDescription(@Nullable String str) {
            this.productBackDescription = str;
        }

        /* JADX INFO: renamed from: setProductInformationList, reason: collision with other method in class */
        public final void m54setProductInformationList(@Nullable List<? extends ProductInformation> list) {
            this.productInformationList = list;
        }

        /* JADX INFO: renamed from: setProductInstanceFeatureIds, reason: collision with other method in class */
        public final void m55setProductInstanceFeatureIds(@Nullable List<String> list) {
            this.productInstanceFeatureIds = list;
        }

        public final void setProductIsSpecialOffer(boolean z) {
            this.productIsSpecialOffer = z;
        }

        public final void setProductIsVariablePricing(boolean z) {
            this.productIsVariablePricing = z;
        }

        /* JADX INFO: renamed from: setProductKey, reason: collision with other method in class */
        public final void m56setProductKey(@Nullable ProductKey productKey) {
            this.productKey = productKey;
        }

        /* JADX INFO: renamed from: setProductListBenefits, reason: collision with other method in class */
        public final void m57setProductListBenefits(@Nullable String str) {
            this.productListBenefits = str;
        }

        /* JADX INFO: renamed from: setProductListDescription, reason: collision with other method in class */
        public final void m58setProductListDescription(@Nullable String str) {
            this.productListDescription = str;
        }

        /* JADX INFO: renamed from: setProductTicketDaysText, reason: collision with other method in class */
        public final void m59setProductTicketDaysText(@Nullable String str) {
            this.productTicketDaysText = str;
        }

        /* JADX INFO: renamed from: setProductTypeFeatureIds, reason: collision with other method in class */
        public final void m60setProductTypeFeatureIds(@Nullable List<String> list) {
            this.productTypeFeatureIds = list;
        }

        /* JADX INFO: renamed from: setProductTypeId, reason: collision with other method in class */
        public final void m61setProductTypeId(@Nullable String str) {
            this.productTypeId = str;
        }

        /* JADX INFO: renamed from: setProductTypeName, reason: collision with other method in class */
        public final void m62setProductTypeName(@Nullable String str) {
            this.productTypeName = str;
        }

        @NotNull
        public final Builder setAffiliationKey(@Nullable String affiliationKey) {
            this.affiliationKey = affiliationKey;
            return this;
        }

        @NotNull
        public final Builder setAffiliationName(@Nullable String affiliationName) {
            this.affiliationName = affiliationName;
            return this;
        }

        @NotNull
        public final Builder setAffiliationSubtitle(@Nullable String affiliationSubtitle) {
            this.affiliationSubtitle = affiliationSubtitle;
            return this;
        }

        @NotNull
        public final Builder setBlockoutDate(@Nullable BlockoutDate blockoutDate) {
            this.blockoutDate = blockoutDate;
            return this;
        }

        @NotNull
        public final Builder setCalendarDescriptionMultiDay(@Nullable String calendarDescriptionMultiDay) {
            this.calendarDescriptionMultiDay = calendarDescriptionMultiDay;
            return this;
        }

        @NotNull
        public final Builder setCalendarDescriptionSingleDay(@Nullable String calendarDescriptionSingleDay) {
            this.calendarDescriptionSingleDay = calendarDescriptionSingleDay;
            return this;
        }

        @NotNull
        public final Builder setCalendarLink(@Nullable String calendarLink) {
            this.calendarLink = calendarLink;
            return this;
        }

        @NotNull
        public final Builder setCalendarLinkText(@Nullable String calendarLinkText) {
            this.calendarLinkText = calendarLinkText;
            return this;
        }

        @NotNull
        public final Builder setCalendarTitleMultiDay(@Nullable String calendarTitleMultiDay) {
            this.calendarTitleMultiDay = calendarTitleMultiDay;
            return this;
        }

        @NotNull
        public final Builder setCalendarTitleSingleDay(@Nullable String calendarTitleSingleDay) {
            this.calendarTitleSingleDay = calendarTitleSingleDay;
            return this;
        }

        @NotNull
        public final Builder setProductBackDescription(@Nullable String productBackDescription) {
            this.productBackDescription = productBackDescription;
            return this;
        }

        @NotNull
        public final Builder setProductInformationList(@Nullable List<? extends ProductInformation> productInformationList) {
            this.productInformationList = productInformationList;
            return this;
        }

        @NotNull
        public final Builder setProductInstanceFeatureIds(@Nullable List<String> featureIds) {
            this.productInstanceFeatureIds = featureIds;
            return this;
        }

        @NotNull
        public final Builder setProductKey(@Nullable ProductKey productKey) {
            this.productKey = productKey;
            return this;
        }

        @NotNull
        public final Builder setProductListBenefits(@Nullable String productListBenefits) {
            this.productListBenefits = productListBenefits;
            return this;
        }

        @NotNull
        public final Builder setProductListDescription(@Nullable String productListDescription) {
            this.productListDescription = productListDescription;
            return this;
        }

        @NotNull
        public final Builder setProductTicketDaysText(@Nullable String productTicketDaysText) {
            this.productTicketDaysText = productTicketDaysText;
            return this;
        }

        @NotNull
        public final Builder setProductTypeFeatureIds(@Nullable List<String> featureIds) {
            this.productTypeFeatureIds = featureIds;
            return this;
        }

        @NotNull
        public final Builder setProductTypeId(@Nullable String productTypeId) {
            this.productTypeId = productTypeId;
            return this;
        }

        @NotNull
        public final Builder setProductTypeName(@Nullable String productTypeName) {
            this.productTypeName = productTypeName;
            return this;
        }
    }

    public KSellableProduct(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.productTypeId = builder.getProductTypeId();
        this.productTicketDaysText = builder.getProductTicketDaysText();
        this.productIsVariablePricing = builder.getProductIsVariablePricing();
        this.productIsSpecialOffer = builder.getProductIsSpecialOffer();
        this.productTypeName = builder.getProductTypeName();
        this.productInformationList = builder.getProductInformationList();
        this.affiliationName = builder.getAffiliationName();
        this.affiliationSubtitle = builder.getAffiliationSubtitle();
        this.productListDescription = builder.getProductListDescription();
        this.productBackDescription = builder.getProductBackDescription();
        this.productListBenefits = builder.getProductListBenefits();
        this.affiliationKey = builder.getAffiliationKey();
        this.productKey = builder.getProductKey();
        this.productTypeFeatureIds = builder.getProductTypeFeatureIds();
        this.productInstanceFeatureIds = builder.getProductInstanceFeatureIds();
        this.blockoutDate = builder.getBlockoutDate();
        this.calendarTitleSingleDay = builder.getCalendarTitleSingleDay();
        this.calendarTitleMultiDay = builder.getCalendarTitleMultiDay();
        this.calendarDescriptionSingleDay = builder.getCalendarDescriptionSingleDay();
        this.calendarDescriptionMultiDay = builder.getCalendarDescriptionMultiDay();
        this.calendarLinkText = builder.getCalendarLinkText();
        this.calendarLink = builder.getCalendarLink();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getAffiliationKey() {
        return this.affiliationKey;
    }

    @Nullable
    public final String getAffiliationName() {
        return this.affiliationName;
    }

    @Nullable
    public final String getAffiliationSubtitle() {
        return this.affiliationSubtitle;
    }

    @Nullable
    public final BlockoutDate getBlockoutDate() {
        return this.blockoutDate;
    }

    @Nullable
    public final String getCalendarDescriptionMultiDay() {
        return this.calendarDescriptionMultiDay;
    }

    @Nullable
    public final String getCalendarDescriptionSingleDay() {
        return this.calendarDescriptionSingleDay;
    }

    @Nullable
    public final String getCalendarLink() {
        return this.calendarLink;
    }

    @Nullable
    public final String getCalendarLinkText() {
        return this.calendarLinkText;
    }

    @Nullable
    public final String getCalendarTitleMultiDay() {
        return this.calendarTitleMultiDay;
    }

    @Nullable
    public final String getCalendarTitleSingleDay() {
        return this.calendarTitleSingleDay;
    }

    @Nullable
    public final String getProductBackDescription() {
        return this.productBackDescription;
    }

    @Nullable
    public final List<ProductInformation> getProductInformationList() {
        return this.productInformationList;
    }

    @Nullable
    public final List<String> getProductInstanceFeatureIds() {
        return this.productInstanceFeatureIds;
    }

    public final boolean getProductIsSpecialOffer() {
        return this.productIsSpecialOffer;
    }

    public final boolean getProductIsVariablePricing() {
        return this.productIsVariablePricing;
    }

    @Nullable
    public final ProductKey getProductKey() {
        return this.productKey;
    }

    @Nullable
    public final String getProductListDescription() {
        return this.productListDescription;
    }

    @Nullable
    public final String getProductTicketDaysText() {
        return this.productTicketDaysText;
    }

    @Nullable
    public final List<String> getProductTypeFeatureIds() {
        return this.productTypeFeatureIds;
    }

    @Nullable
    public final String getProductTypeId() {
        return this.productTypeId;
    }

    @Nullable
    public final String getProductTypeName() {
        return this.productTypeName;
    }

    @Nullable
    /* JADX INFO: renamed from: getproductListBenefits, reason: from getter */
    public final String getProductListBenefits() {
        return this.productListBenefits;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.productTypeId);
        parcel.writeString(this.productTicketDaysText);
        parcel.writeByte(this.productIsVariablePricing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.productIsSpecialOffer ? (byte) 1 : (byte) 0);
        parcel.writeString(this.productTypeName);
        parcel.writeString(this.productListDescription);
        parcel.writeString(this.productBackDescription);
        parcel.writeString(this.productListBenefits);
        parcel.writeList(this.productInformationList);
        parcel.writeString(this.affiliationName);
        parcel.writeString(this.affiliationSubtitle);
        parcel.writeString(this.affiliationKey);
        parcel.writeParcelable(this.productKey, i);
        parcel.writeStringList(this.productTypeFeatureIds);
        parcel.writeStringList(this.productInstanceFeatureIds);
        parcel.writeParcelable(this.blockoutDate, i);
    }

    protected KSellableProduct(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "in");
        this.productTypeId = parcel.readString();
        this.productTicketDaysText = parcel.readString();
        this.productIsVariablePricing = parcel.readByte() != 0;
        this.productIsSpecialOffer = parcel.readByte() != 0;
        this.productTypeName = parcel.readString();
        this.productListDescription = parcel.readString();
        this.productBackDescription = parcel.readString();
        this.productListBenefits = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.productInformationList = arrayList;
        parcel.readList(arrayList, ProductInformation.class.getClassLoader());
        this.affiliationName = parcel.readString();
        this.affiliationSubtitle = parcel.readString();
        this.affiliationKey = parcel.readString();
        this.productKey = (ProductKey) parcel.readParcelable(ProductKey.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.productTypeFeatureIds = arrayList2;
        parcel.readStringList(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        this.productInstanceFeatureIds = arrayList3;
        parcel.readStringList(arrayList3);
        this.blockoutDate = (BlockoutDate) parcel.readParcelable(BlockoutDate.class.getClassLoader());
    }
}
