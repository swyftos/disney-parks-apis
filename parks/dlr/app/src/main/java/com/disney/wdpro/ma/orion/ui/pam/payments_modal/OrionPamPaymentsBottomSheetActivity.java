package com.disney.wdpro.ma.orion.ui.pam.payments_modal;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.pam.payments.di.OrionPamDimensionsModule;
import com.disney.wdpro.ma.orion.pam.payments.di.OrionPamPaymentAssetViewModule;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.pam.payments.ui.di.OrionPamPaymentsActivityDependencyInjector;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.di.OrionPamPaymentsActivityModule;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.di.OrionPamPaymentsActivitySubComponent;
import com.disney.wdpro.profile_ui.ui.activities.base.SignInCancelListener;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0003\u0016\u0017\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0014J\u000e\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/SignInCancelListener;", "<init>", "()V", "reviewPassThrough", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "paymentSheetConfiguration", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "injectActivity", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/di/OrionPamPaymentsActivityDependencyInjector;", "onSaveInstanceState", "outState", "getCancelSignInNavigation", "Lcom/disney/wdpro/aligator/NavigationEntry;", "onNewIntent", "intent", "Landroid/content/Intent;", "PamReviewSelectionPassThroughData", "OrionUiPaymentSheetData", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentsBottomSheetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentsBottomSheetActivity.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n*L\n1#1,140:1\n9#2,4:141\n9#2,4:149\n9#2,4:157\n9#3,4:145\n9#3,4:153\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentsBottomSheetActivity.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity\n*L\n42#1:141,4\n44#1:149,4\n101#1:157,4\n43#1:145,4\n45#1:153,4\n*E\n"})
public final class OrionPamPaymentsBottomSheetActivity extends OrionPamPaymentsSheetActivity implements SignInCancelListener {

    @NotNull
    private static final String REVIEW_PASS_THROUGH_ARG = "REVIEW_PASS_THROUGH_ARG";

    @Nullable
    private OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration;

    @Nullable
    private PamReviewSelectionPassThroughData reviewPassThrough;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$Companion;", "", "<init>", "()V", OrionPamPaymentsBottomSheetActivity.REVIEW_PASS_THROUGH_ARG, "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "paymentSheetData", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$OrionUiPaymentSheetData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull OrionUiPaymentSheetData paymentSheetData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paymentSheetData, "paymentSheetData");
            Objects.toString(paymentSheetData);
            Intent intent = new Intent(context, (Class<?>) OrionPamPaymentsBottomSheetActivity.class);
            intent.setFlags(536870912);
            intent.putExtra(OrionPamPaymentsBottomSheetActivity.REVIEW_PASS_THROUGH_ARG, paymentSheetData.getReviewPassThrough());
            intent.putExtra("PAYMENT_SHEET_CONFIGURATION_ARGS", (Parcelable) paymentSheetData.getPaymentSheetConfiguration());
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$OrionUiPaymentSheetData;", "Landroid/os/Parcelable;", "reviewPassThrough", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "paymentSheetConfiguration", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;)V", "getReviewPassThrough", "()Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "getPaymentSheetConfiguration", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionUiPaymentSheetData implements Parcelable {
        public static final int $stable = OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.$stable;

        @NotNull
        public static final Parcelable.Creator<OrionUiPaymentSheetData> CREATOR = new Creator();

        @NotNull
        private final OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration;

        @NotNull
        private final PamReviewSelectionPassThroughData reviewPassThrough;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionUiPaymentSheetData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionUiPaymentSheetData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionUiPaymentSheetData(PamReviewSelectionPassThroughData.CREATOR.createFromParcel(parcel), parcel.readParcelable(OrionUiPaymentSheetData.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionUiPaymentSheetData[] newArray(int i) {
                return new OrionUiPaymentSheetData[i];
            }
        }

        public OrionUiPaymentSheetData(@NotNull PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData, @NotNull OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration) {
            Intrinsics.checkNotNullParameter(pamReviewSelectionPassThroughData, "reviewPassThrough");
            Intrinsics.checkNotNullParameter(paymentSheetConfiguration, "paymentSheetConfiguration");
            this.reviewPassThrough = pamReviewSelectionPassThroughData;
            this.paymentSheetConfiguration = paymentSheetConfiguration;
        }

        public static /* synthetic */ OrionUiPaymentSheetData copy$default(OrionUiPaymentSheetData orionUiPaymentSheetData, PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData, OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, int i, Object obj) {
            if ((i & 1) != 0) {
                pamReviewSelectionPassThroughData = orionUiPaymentSheetData.reviewPassThrough;
            }
            if ((i & 2) != 0) {
                paymentSheetConfiguration = orionUiPaymentSheetData.paymentSheetConfiguration;
            }
            return orionUiPaymentSheetData.copy(pamReviewSelectionPassThroughData, paymentSheetConfiguration);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PamReviewSelectionPassThroughData getReviewPassThrough() {
            return this.reviewPassThrough;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionPamPaymentsSheetActivity.PaymentSheetConfiguration getPaymentSheetConfiguration() {
            return this.paymentSheetConfiguration;
        }

        @NotNull
        public final OrionUiPaymentSheetData copy(@NotNull PamReviewSelectionPassThroughData reviewPassThrough, @NotNull OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration) {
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
        public final OrionPamPaymentsSheetActivity.PaymentSheetConfiguration getPaymentSheetConfiguration() {
            return this.paymentSheetConfiguration;
        }

        @NotNull
        public final PamReviewSelectionPassThroughData getReviewPassThrough() {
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

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/OrionPamPaymentsBottomSheetActivity$PamReviewSelectionPassThroughData;", "Landroid/os/Parcelable;", "completionDeeplink", "", "<init>", "(Ljava/lang/String;)V", "getCompletionDeeplink", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamReviewSelectionPassThroughData implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        public static final Parcelable.Creator<PamReviewSelectionPassThroughData> CREATOR = new Creator();

        @Nullable
        private final String completionDeeplink;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PamReviewSelectionPassThroughData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PamReviewSelectionPassThroughData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PamReviewSelectionPassThroughData(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PamReviewSelectionPassThroughData[] newArray(int i) {
                return new PamReviewSelectionPassThroughData[i];
            }
        }

        public PamReviewSelectionPassThroughData(@Nullable String str) {
            this.completionDeeplink = str;
        }

        public static /* synthetic */ PamReviewSelectionPassThroughData copy$default(PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pamReviewSelectionPassThroughData.completionDeeplink;
            }
            return pamReviewSelectionPassThroughData.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        @NotNull
        public final PamReviewSelectionPassThroughData copy(@Nullable String completionDeeplink) {
            return new PamReviewSelectionPassThroughData(completionDeeplink);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PamReviewSelectionPassThroughData) && Intrinsics.areEqual(this.completionDeeplink, ((PamReviewSelectionPassThroughData) other).completionDeeplink);
        }

        @Nullable
        public final String getCompletionDeeplink() {
            return this.completionDeeplink;
        }

        public int hashCode() {
            String str = this.completionDeeplink;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "PamReviewSelectionPassThroughData(completionDeeplink=" + this.completionDeeplink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.completionDeeplink);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public NavigationEntry<?> getCancelSignInNavigation() {
        Intent intent = new Intent((Context) this, (Class<?>) OrionPamPaymentsBottomSheetActivity.class);
        intent.setFlags(536870912);
        intent.putExtra("sign_in_cancelled", true);
        OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentSheetConfiguration;
        if (paymentSheetConfiguration != null) {
            intent.putExtra("PAYMENT_SHEET_CONFIGURATION_ARGS", (Parcelable) OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.copy$default(paymentSheetConfiguration, (String) null, (Integer) null, (Map) null, (Map) null, Boolean.TRUE, 15, (Object) null));
        }
        PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData = this.reviewPassThrough;
        if (pamReviewSelectionPassThroughData != null) {
            intent.putExtra(REVIEW_PASS_THROUGH_ARG, pamReviewSelectionPassThroughData);
        }
        return new IntentNavigationEntry.b(intent).q().m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public OrionPamPaymentsActivityDependencyInjector injectActivity() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        OrionPamPaymentsActivitySubComponent.Builder builderOrionPamPaymentsDimensionsModule = ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().getOrionPamPaymentsActivitySubComponentBuilder().assetViewModule(new OrionPamPaymentAssetViewModule()).orionPamPaymentsDimensionsModule(new OrionPamDimensionsModule());
        c navigator = getNavigator();
        PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData = this.reviewPassThrough;
        if (pamReviewSelectionPassThroughData == null) {
            throw new IllegalStateException("Review passthrough cannot be null");
        }
        OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.paymentSheetConfiguration;
        return builderOrionPamPaymentsDimensionsModule.activityModule(new OrionPamPaymentsActivityModule(navigator, pamReviewSelectionPassThroughData, paymentSheetConfiguration != null ? paymentSheetConfiguration.getFlutterAnalyticsData() : null)).build();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        PamReviewSelectionPassThroughData pamReviewSelectionPassThroughData;
        Parcelable parcelable;
        Parcelable parcelable2;
        OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration;
        Parcelable parcelable3;
        Parcelable parcelable4;
        Intent intent;
        Bundle extras;
        if (savedInstanceState != null && ((intent = getIntent()) == null || (extras = intent.getExtras()) == null || extras.isEmpty())) {
            finish();
            return;
        }
        Intent intent2 = getIntent();
        OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = null;
        if (intent2 != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable4 = (Parcelable) intent2.getParcelableExtra(REVIEW_PASS_THROUGH_ARG, PamReviewSelectionPassThroughData.class);
            } else {
                Parcelable parcelableExtra = intent2.getParcelableExtra(REVIEW_PASS_THROUGH_ARG);
                if (!(parcelableExtra instanceof PamReviewSelectionPassThroughData)) {
                    parcelableExtra = null;
                }
                parcelable4 = (PamReviewSelectionPassThroughData) parcelableExtra;
            }
            pamReviewSelectionPassThroughData = (PamReviewSelectionPassThroughData) parcelable4;
            if (pamReviewSelectionPassThroughData == null) {
                if (savedInstanceState != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        parcelable2 = (Parcelable) savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG, PamReviewSelectionPassThroughData.class);
                    } else {
                        parcelable = savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG);
                        if (!(parcelable instanceof PamReviewSelectionPassThroughData)) {
                            parcelable = null;
                        }
                        parcelable2 = (PamReviewSelectionPassThroughData) parcelable;
                    }
                    pamReviewSelectionPassThroughData = (PamReviewSelectionPassThroughData) parcelable2;
                } else {
                    pamReviewSelectionPassThroughData = null;
                }
            }
        } else if (savedInstanceState != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable2 = (Parcelable) savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG, PamReviewSelectionPassThroughData.class);
            } else {
                parcelable = savedInstanceState.getParcelable(REVIEW_PASS_THROUGH_ARG);
                if (!(parcelable instanceof PamReviewSelectionPassThroughData)) {
                    parcelable = null;
                }
                parcelable2 = (PamReviewSelectionPassThroughData) parcelable;
            }
            pamReviewSelectionPassThroughData = (PamReviewSelectionPassThroughData) parcelable2;
        } else {
            pamReviewSelectionPassThroughData = null;
        }
        this.reviewPassThrough = pamReviewSelectionPassThroughData;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable3 = (Parcelable) intent3.getParcelableExtra("PAYMENT_SHEET_CONFIGURATION_ARGS", OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.class);
            } else {
                Parcelable parcelableExtra2 = intent3.getParcelableExtra("PAYMENT_SHEET_CONFIGURATION_ARGS");
                if (!(parcelableExtra2 instanceof OrionPamPaymentsSheetActivity.PaymentSheetConfiguration)) {
                    parcelableExtra2 = null;
                }
                parcelable3 = (OrionPamPaymentsSheetActivity.PaymentSheetConfiguration) parcelableExtra2;
            }
            OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration3 = (OrionPamPaymentsSheetActivity.PaymentSheetConfiguration) parcelable3;
            if (paymentSheetConfiguration3 != null) {
                paymentSheetConfiguration2 = paymentSheetConfiguration3;
            } else if (savedInstanceState != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    paymentSheetConfiguration = (Parcelable) savedInstanceState.getParcelable("PAYMENT_SHEET_CONFIGURATION_ARGS", OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.class);
                } else {
                    OrionPamPaymentsSheetActivity.PaymentSheetConfiguration parcelable5 = savedInstanceState.getParcelable("PAYMENT_SHEET_CONFIGURATION_ARGS");
                    paymentSheetConfiguration = parcelable5 instanceof OrionPamPaymentsSheetActivity.PaymentSheetConfiguration ? parcelable5 : null;
                }
                paymentSheetConfiguration2 = paymentSheetConfiguration;
            }
        } else if (savedInstanceState != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                paymentSheetConfiguration = (Parcelable) savedInstanceState.getParcelable("PAYMENT_SHEET_CONFIGURATION_ARGS", OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.class);
            } else {
                OrionPamPaymentsSheetActivity.PaymentSheetConfiguration parcelable6 = savedInstanceState.getParcelable("PAYMENT_SHEET_CONFIGURATION_ARGS");
                paymentSheetConfiguration = parcelable6 instanceof OrionPamPaymentsSheetActivity.PaymentSheetConfiguration ? parcelable6 : null;
            }
            paymentSheetConfiguration2 = paymentSheetConfiguration;
        }
        this.paymentSheetConfiguration = paymentSheetConfiguration2;
        super.onCreate(savedInstanceState);
        Objects.toString(this.reviewPassThrough);
    }

    protected void onNewIntent(@NotNull Intent intent) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        if (intent.getBooleanExtra("sign_in_cancelled", false)) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) intent.getParcelableExtra("PAYMENT_SHEET_CONFIGURATION_ARGS", OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra("PAYMENT_SHEET_CONFIGURATION_ARGS");
                if (!(parcelableExtra instanceof OrionPamPaymentsSheetActivity.PaymentSheetConfiguration)) {
                    parcelableExtra = null;
                }
                parcelable = (OrionPamPaymentsSheetActivity.PaymentSheetConfiguration) parcelableExtra;
            }
            OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = (OrionPamPaymentsSheetActivity.PaymentSheetConfiguration) parcelable;
            if (paymentSheetConfiguration != null) {
                getSupportFragmentManager().r().w(getFragmentContainerId(), OrionPamOneClickPaymentFragment.Companion.createInstance(paymentSheetConfiguration), "ONCE_CLICK_PAYMENT").k();
            }
        }
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(outState);
        outState.putParcelable(REVIEW_PASS_THROUGH_ARG, this.reviewPassThrough);
        outState.putParcelable("PAYMENT_SHEET_CONFIGURATION_ARGS", this.paymentSheetConfiguration);
    }
}
