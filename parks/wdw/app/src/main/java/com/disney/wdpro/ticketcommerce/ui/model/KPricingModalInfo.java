package com.disney.wdpro.ticketcommerce.ui.model;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u000234B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010!\u001a\u0004\u0018\u00010\nJ\r\u0010\"\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\u000fJ\u0006\u0010%\u001a\u00020\u000fJ\b\u0010&\u001a\u0004\u0018\u00010\u0012J\b\u0010'\u001a\u0004\u0018\u00010\u0012J\u0010\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0015J\b\u0010)\u001a\u0004\u0018\u00010\nJ\b\u0010*\u001a\u0004\u0018\u00010\u0019J\b\u0010+\u001a\u0004\u0018\u00010\u0019J\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cJ\b\u0010-\u001a\u0004\u0018\u00010\nJ\b\u0010.\u001a\u0004\u0018\u00010 J\u0018\u0010/\u001a\u0002002\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00101\u001a\u00020\fH\u0016J\b\u00102\u001a\u00020\fH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;", "Landroid/os/Parcelable;", "builder", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo$Builder;", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo$Builder;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "productName", "", "numberOfDays", "", "Ljava/lang/Integer;", "validityStartDate", "Ljava/util/Date;", "validityEndDate", "oldPricing", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;", "newPricing", "partyMixList", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroupCount;", "nagivationLaunchedFrom", "originalProduct", "Lcom/disney/wdpro/ticketcommerce/mvp/models/EligibleProduct;", "updatedProduct", "affiliationMap", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Affiliation;", "userSwid", "pricingModalOrigin", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricingModalOrigin;", "getProductName", "getNumberOfDays", "()Ljava/lang/Integer;", "getValidityStartDate", "getValidityEndDate", "getOldPricing", "getNewPricing", "getPartyMixList", "getNagivationLaunchedFrom", "getOriginalProduct", "getUpdatedProduct", "getAffiliationMap", "getUserSwid", "getPricingModalOrigin", "writeToParcel", "", "flags", "describeContents", "Builder", "CREATOR", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricingModalInfo implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private Map<String, ? extends Affiliation> affiliationMap;

    @Nullable
    private String nagivationLaunchedFrom;

    @Nullable
    private ProductPricing newPricing;

    @Nullable
    private Integer numberOfDays;

    @Nullable
    private ProductPricing oldPricing;

    @Nullable
    private EligibleProduct originalProduct;

    @Nullable
    private List<? extends AgeGroupCount> partyMixList;

    @Nullable
    private PricingModalOrigin pricingModalOrigin;

    @Nullable
    private String productName;

    @Nullable
    private EligibleProduct updatedProduct;

    @Nullable
    private String userSwid;

    @Nullable
    private Date validityEndDate;

    @Nullable
    private Date validityStartDate;

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\r\u0010\u001d\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u0004\u0018\u00010\nJ\b\u0010 \u001a\u0004\u0018\u00010\nJ\b\u0010!\u001a\u0004\u0018\u00010\rJ\b\u0010\"\u001a\u0004\u0018\u00010\rJ\u0010\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010J\b\u0010$\u001a\u0004\u0018\u00010\u0005J\b\u0010%\u001a\u0004\u0018\u00010\u0014J\b\u0010&\u001a\u0004\u0018\u00010\u0014J\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017J\b\u0010(\u001a\u0004\u0018\u00010\u0005J\b\u0010)\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010*\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0015\u0010+\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0010\u0010.\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u0010\u0010/\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u00100\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0014\u00101\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u0010\u00102\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u0005J\u0010\u00104\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u00105\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u001c\u00106\u001a\u00020\u00002\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017J\u0010\u00107\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u000e\u00108\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u00109\u001a\u00020:R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo$Builder;", "", "<init>", "()V", "productName", "", "numberOfDays", "", "Ljava/lang/Integer;", "validityStartDate", "Ljava/util/Date;", "validityEndDate", "oldPricing", "Lcom/disney/wdpro/ticketcommerce/mvp/models/ProductPricing;", "newPricing", "partyMixList", "", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroupCount;", "nagivationLaunchedFrom", "originalProduct", "Lcom/disney/wdpro/ticketcommerce/mvp/models/EligibleProduct;", "updatedProduct", "affiliationMap", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Affiliation;", "userSwid", "pricingModalOrigin", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricingModalOrigin;", "getProductName", "getNumberOfDays", "()Ljava/lang/Integer;", "getValidityStartDate", "getValidityEndDate", "getOldPricing", "getNewPricing", "getPartyMixList", "getNagivationLaunchedFrom", "getOriginalProduct", "getUpdatedProduct", "getAffiliationMap", "getUserSwid", "getPricingModalOrigin", "setProductName", "setNumberOfDays", "(Ljava/lang/Integer;)Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo$Builder;", "setValidityStartDate", "setValidityEndDate", "setOldPricing", "setNewPricing", "setPartyMixList", "setNagivationLaunchedFrom", "nagivationTarget", "setOriginalProduct", "setUpdatedProduct", "setAffiliationMap", "setUserSwid", "setPricingModalOrigin", "build", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private Map<String, ? extends Affiliation> affiliationMap;

        @Nullable
        private String nagivationLaunchedFrom;

        @Nullable
        private ProductPricing newPricing;

        @Nullable
        private Integer numberOfDays;

        @Nullable
        private ProductPricing oldPricing;

        @Nullable
        private EligibleProduct originalProduct;

        @Nullable
        private List<? extends AgeGroupCount> partyMixList;

        @Nullable
        private PricingModalOrigin pricingModalOrigin;

        @Nullable
        private String productName;

        @Nullable
        private EligibleProduct updatedProduct;

        @Nullable
        private String userSwid;

        @Nullable
        private Date validityEndDate;

        @Nullable
        private Date validityStartDate;

        @NotNull
        public final KPricingModalInfo build() {
            return new KPricingModalInfo(this);
        }

        @Nullable
        public final Map<String, Affiliation> getAffiliationMap() {
            return this.affiliationMap;
        }

        @Nullable
        public final String getNagivationLaunchedFrom() {
            return this.nagivationLaunchedFrom;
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
        public final ProductPricing getOldPricing() {
            return this.oldPricing;
        }

        @Nullable
        public final EligibleProduct getOriginalProduct() {
            return this.originalProduct;
        }

        @Nullable
        public final List<AgeGroupCount> getPartyMixList() {
            return this.partyMixList;
        }

        @Nullable
        public final PricingModalOrigin getPricingModalOrigin() {
            return this.pricingModalOrigin;
        }

        @Nullable
        public final String getProductName() {
            return this.productName;
        }

        @Nullable
        public final EligibleProduct getUpdatedProduct() {
            return this.updatedProduct;
        }

        @Nullable
        public final String getUserSwid() {
            return this.userSwid;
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
        public final Builder setAffiliationMap(@Nullable Map<String, ? extends Affiliation> affiliationMap) {
            this.affiliationMap = affiliationMap;
            return this;
        }

        @NotNull
        public final Builder setNagivationLaunchedFrom(@Nullable String nagivationTarget) {
            this.nagivationLaunchedFrom = nagivationTarget;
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
        public final Builder setOldPricing(@Nullable ProductPricing oldPricing) {
            this.oldPricing = oldPricing;
            return this;
        }

        @NotNull
        public final Builder setOriginalProduct(@Nullable EligibleProduct originalProduct) {
            this.originalProduct = originalProduct;
            return this;
        }

        @NotNull
        public final Builder setPartyMixList(@NotNull List<? extends AgeGroupCount> partyMixList) {
            Intrinsics.checkNotNullParameter(partyMixList, "partyMixList");
            this.partyMixList = partyMixList;
            return this;
        }

        @NotNull
        public final Builder setPricingModalOrigin(@NotNull PricingModalOrigin pricingModalOrigin) {
            Intrinsics.checkNotNullParameter(pricingModalOrigin, "pricingModalOrigin");
            this.pricingModalOrigin = pricingModalOrigin;
            return this;
        }

        @NotNull
        public final Builder setProductName(@Nullable String productName) {
            this.productName = productName;
            return this;
        }

        @NotNull
        public final Builder setUpdatedProduct(@Nullable EligibleProduct updatedProduct) {
            this.updatedProduct = updatedProduct;
            return this;
        }

        @NotNull
        public final Builder setUserSwid(@Nullable String userSwid) {
            this.userSwid = userSwid;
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

    /* JADX INFO: renamed from: com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        this.productName = builder.getProductName();
        this.numberOfDays = builder.getNumberOfDays();
        this.validityStartDate = builder.getValidityStartDate();
        this.validityEndDate = builder.getValidityEndDate();
        this.oldPricing = builder.getOldPricing();
        this.newPricing = builder.getNewPricing();
        this.partyMixList = builder.getPartyMixList();
        this.nagivationLaunchedFrom = builder.getNagivationLaunchedFrom();
        this.originalProduct = builder.getOriginalProduct();
        this.updatedProduct = builder.getUpdatedProduct();
        this.affiliationMap = builder.getAffiliationMap();
        this.userSwid = builder.getUserSwid();
        this.pricingModalOrigin = builder.getPricingModalOrigin();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Map<String, Affiliation> getAffiliationMap() {
        return this.affiliationMap;
    }

    @Nullable
    public final String getNagivationLaunchedFrom() {
        return this.nagivationLaunchedFrom;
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
    public final ProductPricing getOldPricing() {
        return this.oldPricing;
    }

    @Nullable
    public final EligibleProduct getOriginalProduct() {
        return this.originalProduct;
    }

    @Nullable
    public final List<AgeGroupCount> getPartyMixList() {
        return this.partyMixList;
    }

    @Nullable
    public final PricingModalOrigin getPricingModalOrigin() {
        return this.pricingModalOrigin;
    }

    @Nullable
    public final String getProductName() {
        return this.productName;
    }

    @Nullable
    public final EligibleProduct getUpdatedProduct() {
        return this.updatedProduct;
    }

    @Nullable
    public final String getUserSwid() {
        return this.userSwid;
    }

    @NotNull
    public final Date getValidityEndDate() {
        Date date = this.validityEndDate;
        Object objClone = date != null ? date.clone() : null;
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Date");
        return (Date) objClone;
    }

    @NotNull
    public final Date getValidityStartDate() {
        Date date = this.validityStartDate;
        Object objClone = date != null ? date.clone() : null;
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Date");
        return (Date) objClone;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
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
        parcel.writeString(this.nagivationLaunchedFrom);
    }

    public KPricingModalInfo(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.productName = parcel.readString();
        this.numberOfDays = Integer.valueOf(parcel.readInt());
        this.validityStartDate = new Date(parcel.readLong());
        this.validityEndDate = new Date(parcel.readLong());
        this.nagivationLaunchedFrom = parcel.readString();
        if (Build.VERSION.SDK_INT >= 33) {
            this.oldPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader(), ProductPricing.class);
            this.newPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader(), ProductPricing.class);
            List<? extends AgeGroupCount> list = this.partyMixList;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount?>");
            parcel.readList((ArrayList) list, PricePerCountItem.class.getClassLoader(), AgeGroupCount.class);
            return;
        }
        this.oldPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        this.newPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        new ArrayList();
        List<? extends AgeGroupCount> list2 = this.partyMixList;
        Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount?>");
        parcel.readList((ArrayList) list2, PricePerCountItem.class.getClassLoader());
    }
}
