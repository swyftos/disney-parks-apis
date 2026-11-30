package com.disney.wdpro.ma.orion.ui.payments_modal;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.payments.di.OrionPaymentAssetViewModule;
import com.disney.wdpro.ma.orion.payments.di.OrionPaymentsDimensionsModule;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.payments.ui.di.OrionPaymentsActivityDependencyInjector;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.payments_modal.di.OrionPaymentsActivityModule;
import com.disney.wdpro.ma.orion.ui.payments_modal.di.OrionPaymentsActivitySubComponent;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0003\u000e\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity;", "<init>", "()V", "reviewPassThrough", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "injectActivity", "Lcom/disney/wdpro/ma/orion/payments/ui/di/OrionPaymentsActivityDependencyInjector;", "onSaveInstanceState", "outState", "OrionUiPaymentSheetData", "ReviewSelectionPassThroughData", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionUiPaymentsBottomSheetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionUiPaymentsBottomSheetActivity.kt\ncom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n*L\n1#1,77:1\n9#2,4:78\n9#3,4:82\n*S KotlinDebug\n*F\n+ 1 OrionUiPaymentsBottomSheetActivity.kt\ncom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity\n*L\n27#1:78,4\n27#1:82,4\n*E\n"})
public final class OrionUiPaymentsBottomSheetActivity extends OrionPaymentsSheetActivity {

    @NotNull
    private static final String REVIEW_PASS_THROUGH_ARG = "REVIEW_PASS_THROUGH_ARG";

    @Nullable
    private ReviewSelectionPassThroughData reviewPassThrough;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$Companion;", "", "<init>", "()V", OrionUiPaymentsBottomSheetActivity.REVIEW_PASS_THROUGH_ARG, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "paymentSheetData", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$OrionUiPaymentSheetData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionUiPaymentSheetData paymentSheetData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paymentSheetData, "paymentSheetData");
            Intent intent = new Intent(context, (Class<?>) OrionUiPaymentsBottomSheetActivity.class);
            intent.setFlags(536870912);
            intent.putExtra(OrionUiPaymentsBottomSheetActivity.REVIEW_PASS_THROUGH_ARG, paymentSheetData.getReviewPassThrough());
            intent.putExtra("PAYMENT_SHEET_CONFIGURATION_ARGS", (Parcelable) paymentSheetData.getPaymentSheetConfiguration());
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$OrionUiPaymentSheetData;", "Landroid/os/Parcelable;", "reviewPassThrough", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "paymentSheetConfiguration", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;)V", "getReviewPassThrough", "()Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "getPaymentSheetConfiguration", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionUiPaymentSheetData implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionUiPaymentSheetData> CREATOR = new Creator();

        @NotNull
        private final OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration;

        @NotNull
        private final ReviewSelectionPassThroughData reviewPassThrough;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionUiPaymentSheetData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionUiPaymentSheetData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionUiPaymentSheetData(ReviewSelectionPassThroughData.CREATOR.createFromParcel(parcel), parcel.readParcelable(OrionUiPaymentSheetData.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionUiPaymentSheetData[] newArray(int i) {
                return new OrionUiPaymentSheetData[i];
            }
        }

        public OrionUiPaymentSheetData(@NotNull ReviewSelectionPassThroughData reviewSelectionPassThroughData, @NotNull OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration) {
            Intrinsics.checkNotNullParameter(reviewSelectionPassThroughData, "reviewPassThrough");
            Intrinsics.checkNotNullParameter(paymentSheetConfiguration, "paymentSheetConfiguration");
            this.reviewPassThrough = reviewSelectionPassThroughData;
            this.paymentSheetConfiguration = paymentSheetConfiguration;
        }

        public static /* synthetic */ OrionUiPaymentSheetData copy$default(OrionUiPaymentSheetData orionUiPaymentSheetData, ReviewSelectionPassThroughData reviewSelectionPassThroughData, OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, int i, Object obj) {
            if ((i & 1) != 0) {
                reviewSelectionPassThroughData = orionUiPaymentSheetData.reviewPassThrough;
            }
            if ((i & 2) != 0) {
                paymentSheetConfiguration = orionUiPaymentSheetData.paymentSheetConfiguration;
            }
            return orionUiPaymentSheetData.copy(reviewSelectionPassThroughData, paymentSheetConfiguration);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReviewSelectionPassThroughData getReviewPassThrough() {
            return this.reviewPassThrough;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionPaymentsSheetActivity.PaymentSheetConfiguration getPaymentSheetConfiguration() {
            return this.paymentSheetConfiguration;
        }

        @NotNull
        public final OrionUiPaymentSheetData copy(@NotNull ReviewSelectionPassThroughData reviewPassThrough, @NotNull OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration) {
            Intrinsics.checkNotNullParameter(reviewPassThrough, "reviewPassThrough");
            Intrinsics.checkNotNullParameter(paymentSheetConfiguration, "paymentSheetConfiguration");
            return new OrionUiPaymentSheetData(reviewPassThrough, paymentSheetConfiguration);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionUiPaymentSheetData)) {
                return false;
            }
            OrionUiPaymentSheetData orionUiPaymentSheetData = (OrionUiPaymentSheetData) other;
            return Intrinsics.areEqual(this.reviewPassThrough, orionUiPaymentSheetData.reviewPassThrough) && Intrinsics.areEqual(this.paymentSheetConfiguration, orionUiPaymentSheetData.paymentSheetConfiguration);
        }

        @NotNull
        public final OrionPaymentsSheetActivity.PaymentSheetConfiguration getPaymentSheetConfiguration() {
            return this.paymentSheetConfiguration;
        }

        @NotNull
        public final ReviewSelectionPassThroughData getReviewPassThrough() {
            return this.reviewPassThrough;
        }

        public int hashCode() {
            return (this.reviewPassThrough.hashCode() * 31) + this.paymentSheetConfiguration.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionUiPaymentSheetData(reviewPassThrough=" + this.reviewPassThrough + ", paymentSheetConfiguration=" + this.paymentSheetConfiguration + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.reviewPassThrough.writeToParcel(dest, flags);
            dest.writeParcelable(this.paymentSheetConfiguration, flags);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\bHÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$ReviewSelectionPassThroughData;", "Landroid/os/Parcelable;", "productDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "party", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "completionDeeplink", "", "analyticsData", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;)V", "getProductDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "getParty", "()Ljava/util/Set;", "getCompletionDeeplink", "()Ljava/lang/String;", "getAnalyticsData", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReviewSelectionPassThroughData implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<ReviewSelectionPassThroughData> CREATOR = new Creator();

        @Nullable
        private final OrionOneClickAnalyticsPassThrough analyticsData;

        @Nullable
        private final String completionDeeplink;

        @NotNull
        private final Set<OrionGuestModel> party;

        @NotNull
        private final OrionPaymentConfirmedNavData.PurchasedProductDetails productDetails;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ReviewSelectionPassThroughData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReviewSelectionPassThroughData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails = (OrionPaymentConfirmedNavData.PurchasedProductDetails) parcel.readParcelable(ReviewSelectionPassThroughData.class.getClassLoader());
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
                }
                return new ReviewSelectionPassThroughData(purchasedProductDetails, linkedHashSet, parcel.readString(), parcel.readParcelable(ReviewSelectionPassThroughData.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReviewSelectionPassThroughData[] newArray(int i) {
                return new ReviewSelectionPassThroughData[i];
            }
        }

        public ReviewSelectionPassThroughData(@NotNull OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails, @NotNull Set<OrionGuestModel> set, @Nullable String str, @Nullable OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough) {
            Intrinsics.checkNotNullParameter(purchasedProductDetails, "productDetails");
            Intrinsics.checkNotNullParameter(set, "party");
            this.productDetails = purchasedProductDetails;
            this.party = set;
            this.completionDeeplink = str;
            this.analyticsData = orionOneClickAnalyticsPassThrough;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReviewSelectionPassThroughData copy$default(ReviewSelectionPassThroughData reviewSelectionPassThroughData, OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails, Set set, String str, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, int i, Object obj) {
            if ((i & 1) != 0) {
                purchasedProductDetails = reviewSelectionPassThroughData.productDetails;
            }
            if ((i & 2) != 0) {
                set = reviewSelectionPassThroughData.party;
            }
            if ((i & 4) != 0) {
                str = reviewSelectionPassThroughData.completionDeeplink;
            }
            if ((i & 8) != 0) {
                orionOneClickAnalyticsPassThrough = reviewSelectionPassThroughData.analyticsData;
            }
            return reviewSelectionPassThroughData.copy(purchasedProductDetails, set, str, orionOneClickAnalyticsPassThrough);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionPaymentConfirmedNavData.PurchasedProductDetails getProductDetails() {
            return this.productDetails;
        }

        @NotNull
        public final Set<OrionGuestModel> component2() {
            return this.party;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionOneClickAnalyticsPassThrough getAnalyticsData() {
            return this.analyticsData;
        }

        @NotNull
        public final ReviewSelectionPassThroughData copy(@NotNull OrionPaymentConfirmedNavData.PurchasedProductDetails productDetails, @NotNull Set<OrionGuestModel> party, @Nullable String completionDeeplink, @Nullable OrionOneClickAnalyticsPassThrough analyticsData) {
            Intrinsics.checkNotNullParameter(productDetails, "productDetails");
            Intrinsics.checkNotNullParameter(party, "party");
            return new ReviewSelectionPassThroughData(productDetails, party, completionDeeplink, analyticsData);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewSelectionPassThroughData)) {
                return false;
            }
            ReviewSelectionPassThroughData reviewSelectionPassThroughData = (ReviewSelectionPassThroughData) other;
            return Intrinsics.areEqual(this.productDetails, reviewSelectionPassThroughData.productDetails) && Intrinsics.areEqual(this.party, reviewSelectionPassThroughData.party) && Intrinsics.areEqual(this.completionDeeplink, reviewSelectionPassThroughData.completionDeeplink) && Intrinsics.areEqual(this.analyticsData, reviewSelectionPassThroughData.analyticsData);
        }

        @Nullable
        public final OrionOneClickAnalyticsPassThrough getAnalyticsData() {
            return this.analyticsData;
        }

        @Nullable
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @NotNull
        public final Set<OrionGuestModel> getParty() {
            return this.party;
        }

        @NotNull
        public final OrionPaymentConfirmedNavData.PurchasedProductDetails getProductDetails() {
            return this.productDetails;
        }

        public int hashCode() {
            int iHashCode = ((this.productDetails.hashCode() * 31) + this.party.hashCode()) * 31;
            String str = this.completionDeeplink;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = this.analyticsData;
            return iHashCode2 + (orionOneClickAnalyticsPassThrough != null ? orionOneClickAnalyticsPassThrough.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ReviewSelectionPassThroughData(productDetails=" + this.productDetails + ", party=" + this.party + ", completionDeeplink=" + this.completionDeeplink + ", analyticsData=" + this.analyticsData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.productDetails, flags);
            Set<OrionGuestModel> set = this.party;
            dest.writeInt(set.size());
            Iterator<OrionGuestModel> it = set.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.completionDeeplink);
            dest.writeParcelable(this.analyticsData, flags);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public OrionPaymentsActivityDependencyInjector injectActivity() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionPaymentsActivitySubComponent.Builder builderOrionPaymentsDimensionsModule = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().getOrionPaymentsActivitySubComponentBuilder().assetViewModule(new OrionPaymentAssetViewModule()).orionPaymentsDimensionsModule(new OrionPaymentsDimensionsModule());
        c navigator = getNavigator();
        ReviewSelectionPassThroughData reviewSelectionPassThroughData = this.reviewPassThrough;
        if (reviewSelectionPassThroughData != null) {
            return builderOrionPaymentsDimensionsModule.activityModule(new OrionPaymentsActivityModule(navigator, reviewSelectionPassThroughData)).build();
        }
        throw new IllegalStateException("Review passthrough cannot be null");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        Parcelable parcelable2;
        Intent intent = getIntent();
        ReviewSelectionPassThroughData reviewSelectionPassThroughData = null;
        if (intent != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable2 = (Parcelable) intent.getParcelableExtra(REVIEW_PASS_THROUGH_ARG, ReviewSelectionPassThroughData.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra(REVIEW_PASS_THROUGH_ARG);
                if (!(parcelableExtra instanceof ReviewSelectionPassThroughData)) {
                    parcelableExtra = null;
                }
                parcelable2 = (ReviewSelectionPassThroughData) parcelableExtra;
            }
            ReviewSelectionPassThroughData reviewSelectionPassThroughData2 = (ReviewSelectionPassThroughData) parcelable2;
            if (reviewSelectionPassThroughData2 != null) {
                reviewSelectionPassThroughData = reviewSelectionPassThroughData2;
            } else if (savedInstanceState != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable = (Parcelable) savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG, ReviewSelectionPassThroughData.class);
                } else {
                    Parcelable parcelable3 = savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG);
                    parcelable = (ReviewSelectionPassThroughData) (parcelable3 instanceof ReviewSelectionPassThroughData ? parcelable3 : null);
                }
                reviewSelectionPassThroughData = (ReviewSelectionPassThroughData) parcelable;
            }
        } else if (savedInstanceState != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG, ReviewSelectionPassThroughData.class);
            } else {
                Parcelable parcelable4 = savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG);
                parcelable = (ReviewSelectionPassThroughData) (parcelable4 instanceof ReviewSelectionPassThroughData ? parcelable4 : null);
            }
            reviewSelectionPassThroughData = (ReviewSelectionPassThroughData) parcelable;
        }
        this.reviewPassThrough = reviewSelectionPassThroughData;
        super.onCreate(savedInstanceState);
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(outState);
        outState.putParcelable(REVIEW_PASS_THROUGH_ARG, this.reviewPassThrough);
    }
}
