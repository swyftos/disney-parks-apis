package com.disney.wdpro.ma.orion.ui.payments_modal.v2;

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
import com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0003\u000e\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity;", "<init>", "()V", "reviewPassThrough", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "injectActivity", "Lcom/disney/wdpro/ma/orion/payments/ui/di/OrionPaymentsActivityDependencyInjector;", "onSaveInstanceState", "outState", "ReviewSelectionPassThroughDataV2", "OrionUiPaymentSheetDataV2", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionV2UiPaymentsBottomSheetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionV2UiPaymentsBottomSheetActivity.kt\ncom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n*L\n1#1,81:1\n9#2,4:82\n9#3,4:86\n*S KotlinDebug\n*F\n+ 1 OrionV2UiPaymentsBottomSheetActivity.kt\ncom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity\n*L\n26#1:82,4\n27#1:86,4\n*E\n"})
public final class OrionV2UiPaymentsBottomSheetActivity extends OrionPaymentsSheetActivity {

    @NotNull
    private static final String REVIEW_PASS_THROUGH_ARG = "REVIEW_PASS_THROUGH_ARG";

    @Nullable
    private ReviewSelectionPassThroughDataV2 reviewPassThrough;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$Companion;", "", "<init>", "()V", OrionV2UiPaymentsBottomSheetActivity.REVIEW_PASS_THROUGH_ARG, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "paymentSheetData", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$OrionUiPaymentSheetDataV2;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionUiPaymentSheetDataV2 paymentSheetData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paymentSheetData, "paymentSheetData");
            Intent intent = new Intent(context, (Class<?>) OrionV2UiPaymentsBottomSheetActivity.class);
            intent.setFlags(536870912);
            intent.putExtra(OrionV2UiPaymentsBottomSheetActivity.REVIEW_PASS_THROUGH_ARG, paymentSheetData.getReviewPassThrough());
            intent.putExtra("PAYMENT_SHEET_CONFIGURATION_ARGS", (Parcelable) paymentSheetData.getPaymentSheetConfiguration());
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$OrionUiPaymentSheetDataV2;", "Landroid/os/Parcelable;", "reviewPassThrough", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "paymentSheetConfiguration", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;)V", "getReviewPassThrough", "()Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "getPaymentSheetConfiguration", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionUiPaymentSheetDataV2 implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionUiPaymentSheetDataV2> CREATOR = new Creator();

        @NotNull
        private final OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration;

        @NotNull
        private final ReviewSelectionPassThroughDataV2 reviewPassThrough;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionUiPaymentSheetDataV2> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionUiPaymentSheetDataV2 createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionUiPaymentSheetDataV2(ReviewSelectionPassThroughDataV2.CREATOR.createFromParcel(parcel), parcel.readParcelable(OrionUiPaymentSheetDataV2.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionUiPaymentSheetDataV2[] newArray(int i) {
                return new OrionUiPaymentSheetDataV2[i];
            }
        }

        public OrionUiPaymentSheetDataV2(@NotNull ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2, @NotNull OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration) {
            Intrinsics.checkNotNullParameter(reviewSelectionPassThroughDataV2, "reviewPassThrough");
            Intrinsics.checkNotNullParameter(paymentSheetConfiguration, "paymentSheetConfiguration");
            this.reviewPassThrough = reviewSelectionPassThroughDataV2;
            this.paymentSheetConfiguration = paymentSheetConfiguration;
        }

        public static /* synthetic */ OrionUiPaymentSheetDataV2 copy$default(OrionUiPaymentSheetDataV2 orionUiPaymentSheetDataV2, ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2, OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, int i, Object obj) {
            if ((i & 1) != 0) {
                reviewSelectionPassThroughDataV2 = orionUiPaymentSheetDataV2.reviewPassThrough;
            }
            if ((i & 2) != 0) {
                paymentSheetConfiguration = orionUiPaymentSheetDataV2.paymentSheetConfiguration;
            }
            return orionUiPaymentSheetDataV2.copy(reviewSelectionPassThroughDataV2, paymentSheetConfiguration);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReviewSelectionPassThroughDataV2 getReviewPassThrough() {
            return this.reviewPassThrough;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionPaymentsSheetActivity.PaymentSheetConfiguration getPaymentSheetConfiguration() {
            return this.paymentSheetConfiguration;
        }

        @NotNull
        public final OrionUiPaymentSheetDataV2 copy(@NotNull ReviewSelectionPassThroughDataV2 reviewPassThrough, @NotNull OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration) {
            Intrinsics.checkNotNullParameter(reviewPassThrough, "reviewPassThrough");
            Intrinsics.checkNotNullParameter(paymentSheetConfiguration, "paymentSheetConfiguration");
            return new OrionUiPaymentSheetDataV2(reviewPassThrough, paymentSheetConfiguration);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionUiPaymentSheetDataV2)) {
                return false;
            }
            OrionUiPaymentSheetDataV2 orionUiPaymentSheetDataV2 = (OrionUiPaymentSheetDataV2) other;
            return Intrinsics.areEqual(this.reviewPassThrough, orionUiPaymentSheetDataV2.reviewPassThrough) && Intrinsics.areEqual(this.paymentSheetConfiguration, orionUiPaymentSheetDataV2.paymentSheetConfiguration);
        }

        @NotNull
        public final OrionPaymentsSheetActivity.PaymentSheetConfiguration getPaymentSheetConfiguration() {
            return this.paymentSheetConfiguration;
        }

        @NotNull
        public final ReviewSelectionPassThroughDataV2 getReviewPassThrough() {
            return this.reviewPassThrough;
        }

        public int hashCode() {
            return (this.reviewPassThrough.hashCode() * 31) + this.paymentSheetConfiguration.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionUiPaymentSheetDataV2(reviewPassThrough=" + this.reviewPassThrough + ", paymentSheetConfiguration=" + this.paymentSheetConfiguration + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.reviewPassThrough.writeToParcel(dest, flags);
            dest.writeParcelable(this.paymentSheetConfiguration, flags);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003HÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003HÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$ReviewSelectionPassThroughDataV2;", "Landroid/os/Parcelable;", "productDetails", "", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails;", "geniePlusOrderDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "completionDeeplink", "", "analyticsData", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;Ljava/lang/String;Ljava/util/List;)V", "getProductDetails", "()Ljava/util/List;", "getGeniePlusOrderDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "getCompletionDeeplink", "()Ljava/lang/String;", "getAnalyticsData", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReviewSelectionPassThroughDataV2 implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<ReviewSelectionPassThroughDataV2> CREATOR = new Creator();

        @NotNull
        private final List<OrionOneClickAnalyticsPassThrough> analyticsData;

        @Nullable
        private final String completionDeeplink;

        @NotNull
        private final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails geniePlusOrderDetails;

        @NotNull
        private final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> productDetails;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ReviewSelectionPassThroughDataV2> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReviewSelectionPassThroughDataV2 createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(ReviewSelectionPassThroughDataV2.class.getClassLoader()));
                }
                OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails orionGeniePlusOrderDetailsCreateFromParcel = OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails.CREATOR.createFromParcel(parcel);
                String string = parcel.readString();
                int i3 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(parcel.readParcelable(ReviewSelectionPassThroughDataV2.class.getClassLoader()));
                }
                return new ReviewSelectionPassThroughDataV2(arrayList, orionGeniePlusOrderDetailsCreateFromParcel, string, arrayList2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReviewSelectionPassThroughDataV2[] newArray(int i) {
                return new ReviewSelectionPassThroughDataV2[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ReviewSelectionPassThroughDataV2(@NotNull List<? extends OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> list, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, @Nullable String str, @NotNull List<OrionOneClickAnalyticsPassThrough> list2) {
            Intrinsics.checkNotNullParameter(list, "productDetails");
            Intrinsics.checkNotNullParameter(orionGeniePlusOrderDetails, "geniePlusOrderDetails");
            Intrinsics.checkNotNullParameter(list2, "analyticsData");
            this.productDetails = list;
            this.geniePlusOrderDetails = orionGeniePlusOrderDetails;
            this.completionDeeplink = str;
            this.analyticsData = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReviewSelectionPassThroughDataV2 copy$default(ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2, List list, OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, String str, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = reviewSelectionPassThroughDataV2.productDetails;
            }
            if ((i & 2) != 0) {
                orionGeniePlusOrderDetails = reviewSelectionPassThroughDataV2.geniePlusOrderDetails;
            }
            if ((i & 4) != 0) {
                str = reviewSelectionPassThroughDataV2.completionDeeplink;
            }
            if ((i & 8) != 0) {
                list2 = reviewSelectionPassThroughDataV2.analyticsData;
            }
            return reviewSelectionPassThroughDataV2.copy(list, orionGeniePlusOrderDetails, str, list2);
        }

        @NotNull
        public final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> component1() {
            return this.productDetails;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails getGeniePlusOrderDetails() {
            return this.geniePlusOrderDetails;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @NotNull
        public final List<OrionOneClickAnalyticsPassThrough> component4() {
            return this.analyticsData;
        }

        @NotNull
        public final ReviewSelectionPassThroughDataV2 copy(@NotNull List<? extends OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> productDetails, @NotNull OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails geniePlusOrderDetails, @Nullable String completionDeeplink, @NotNull List<OrionOneClickAnalyticsPassThrough> analyticsData) {
            Intrinsics.checkNotNullParameter(productDetails, "productDetails");
            Intrinsics.checkNotNullParameter(geniePlusOrderDetails, "geniePlusOrderDetails");
            Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
            return new ReviewSelectionPassThroughDataV2(productDetails, geniePlusOrderDetails, completionDeeplink, analyticsData);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewSelectionPassThroughDataV2)) {
                return false;
            }
            ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2 = (ReviewSelectionPassThroughDataV2) other;
            return Intrinsics.areEqual(this.productDetails, reviewSelectionPassThroughDataV2.productDetails) && Intrinsics.areEqual(this.geniePlusOrderDetails, reviewSelectionPassThroughDataV2.geniePlusOrderDetails) && Intrinsics.areEqual(this.completionDeeplink, reviewSelectionPassThroughDataV2.completionDeeplink) && Intrinsics.areEqual(this.analyticsData, reviewSelectionPassThroughDataV2.analyticsData);
        }

        @NotNull
        public final List<OrionOneClickAnalyticsPassThrough> getAnalyticsData() {
            return this.analyticsData;
        }

        @Nullable
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @NotNull
        public final OrionGeniePlusPaymentConfirmedV2NavData.OrionGeniePlusOrderDetails getGeniePlusOrderDetails() {
            return this.geniePlusOrderDetails;
        }

        @NotNull
        public final List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> getProductDetails() {
            return this.productDetails;
        }

        public int hashCode() {
            int iHashCode = ((this.productDetails.hashCode() * 31) + this.geniePlusOrderDetails.hashCode()) * 31;
            String str = this.completionDeeplink;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewSelectionPassThroughDataV2(productDetails=" + this.productDetails + ", geniePlusOrderDetails=" + this.geniePlusOrderDetails + ", completionDeeplink=" + this.completionDeeplink + ", analyticsData=" + this.analyticsData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> list = this.productDetails;
            dest.writeInt(list.size());
            Iterator<OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
            this.geniePlusOrderDetails.writeToParcel(dest, flags);
            dest.writeString(this.completionDeeplink);
            List<OrionOneClickAnalyticsPassThrough> list2 = this.analyticsData;
            dest.writeInt(list2.size());
            Iterator<OrionOneClickAnalyticsPassThrough> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable((Parcelable) it2.next(), flags);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public OrionPaymentsActivityDependencyInjector injectActivity() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionV2PaymentsActivitySubComponent.Builder builderOrionPaymentsDimensionsModule = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().getOrionV2PaymentsActivitySubComponentBuilder().assetViewModule(new OrionPaymentAssetViewModule()).orionPaymentsDimensionsModule(new OrionPaymentsDimensionsModule());
        c navigator = getNavigator();
        ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2 = this.reviewPassThrough;
        if (reviewSelectionPassThroughDataV2 != null) {
            return builderOrionPaymentsDimensionsModule.activityModule(new OrionV2PaymentsActivityModule(navigator, reviewSelectionPassThroughDataV2)).build();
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
        ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV2 = null;
        if (intent != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable2 = (Parcelable) intent.getParcelableExtra(REVIEW_PASS_THROUGH_ARG, ReviewSelectionPassThroughDataV2.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra(REVIEW_PASS_THROUGH_ARG);
                if (!(parcelableExtra instanceof ReviewSelectionPassThroughDataV2)) {
                    parcelableExtra = null;
                }
                parcelable2 = (ReviewSelectionPassThroughDataV2) parcelableExtra;
            }
            ReviewSelectionPassThroughDataV2 reviewSelectionPassThroughDataV3 = (ReviewSelectionPassThroughDataV2) parcelable2;
            if (reviewSelectionPassThroughDataV3 != null) {
                reviewSelectionPassThroughDataV2 = reviewSelectionPassThroughDataV3;
            } else if (savedInstanceState != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable = (Parcelable) savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG, ReviewSelectionPassThroughDataV2.class);
                } else {
                    Parcelable parcelable3 = savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG);
                    parcelable = (ReviewSelectionPassThroughDataV2) (parcelable3 instanceof ReviewSelectionPassThroughDataV2 ? parcelable3 : null);
                }
                reviewSelectionPassThroughDataV2 = (ReviewSelectionPassThroughDataV2) parcelable;
            }
        } else if (savedInstanceState != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG, ReviewSelectionPassThroughDataV2.class);
            } else {
                Parcelable parcelable4 = savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG);
                parcelable = (ReviewSelectionPassThroughDataV2) (parcelable4 instanceof ReviewSelectionPassThroughDataV2 ? parcelable4 : null);
            }
            reviewSelectionPassThroughDataV2 = (ReviewSelectionPassThroughDataV2) parcelable;
        }
        this.reviewPassThrough = reviewSelectionPassThroughDataV2;
        super.onCreate(savedInstanceState);
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(outState);
        outState.putParcelable(REVIEW_PASS_THROUGH_ARG, this.reviewPassThrough);
    }
}
