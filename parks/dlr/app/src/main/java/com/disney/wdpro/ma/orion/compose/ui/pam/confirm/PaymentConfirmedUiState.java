package com.disney.wdpro.ma.orion.compose.ui.pam.confirm;

import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAOrderConfirmedCTAModel;
import com.disney.wdpro.ma.orion.compose.ui.pam.confirm.model.OrionPamConfirmedItem;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", "", "<init>", "()V", "Initialized", "Loading", "Confirmed", "Error", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Confirmed;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Error;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Initialized;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Loading;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PaymentConfirmedUiState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Confirmed;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", "scrollableItems", "", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "dockedCtaModel", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAOrderConfirmedCTAModel;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAOrderConfirmedCTAModel;)V", "getScrollableItems", "()Ljava/util/List;", "getDockedCtaModel", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAOrderConfirmedCTAModel;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Confirmed extends PaymentConfirmedUiState {
        public static final int $stable = 8;

        @NotNull
        private final MAOrderConfirmedCTAModel dockedCtaModel;

        @NotNull
        private final List<OrionPamConfirmedItem> scrollableItems;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Confirmed(@NotNull List<? extends OrionPamConfirmedItem> list, @NotNull MAOrderConfirmedCTAModel mAOrderConfirmedCTAModel) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "scrollableItems");
            Intrinsics.checkNotNullParameter(mAOrderConfirmedCTAModel, "dockedCtaModel");
            this.scrollableItems = list;
            this.dockedCtaModel = mAOrderConfirmedCTAModel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Confirmed copy$default(Confirmed confirmed, List list, MAOrderConfirmedCTAModel mAOrderConfirmedCTAModel, int i, Object obj) {
            if ((i & 1) != 0) {
                list = confirmed.scrollableItems;
            }
            if ((i & 2) != 0) {
                mAOrderConfirmedCTAModel = confirmed.dockedCtaModel;
            }
            return confirmed.copy(list, mAOrderConfirmedCTAModel);
        }

        @NotNull
        public final List<OrionPamConfirmedItem> component1() {
            return this.scrollableItems;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAOrderConfirmedCTAModel getDockedCtaModel() {
            return this.dockedCtaModel;
        }

        @NotNull
        public final Confirmed copy(@NotNull List<? extends OrionPamConfirmedItem> scrollableItems, @NotNull MAOrderConfirmedCTAModel dockedCtaModel) {
            Intrinsics.checkNotNullParameter(scrollableItems, "scrollableItems");
            Intrinsics.checkNotNullParameter(dockedCtaModel, "dockedCtaModel");
            return new Confirmed(scrollableItems, dockedCtaModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Confirmed)) {
                return false;
            }
            Confirmed confirmed = (Confirmed) other;
            return Intrinsics.areEqual(this.scrollableItems, confirmed.scrollableItems) && Intrinsics.areEqual(this.dockedCtaModel, confirmed.dockedCtaModel);
        }

        @NotNull
        public final MAOrderConfirmedCTAModel getDockedCtaModel() {
            return this.dockedCtaModel;
        }

        @NotNull
        public final List<OrionPamConfirmedItem> getScrollableItems() {
            return this.scrollableItems;
        }

        public int hashCode() {
            return (this.scrollableItems.hashCode() * 31) + this.dockedCtaModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Confirmed(scrollableItems=" + this.scrollableItems + ", dockedCtaModel=" + this.dockedCtaModel + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Error;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", "errorBannerConfig", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;)V", "getErrorBannerConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error extends PaymentConfirmedUiState {
        public static final int $stable = MABannerConfig.$stable;

        @NotNull
        private final MABannerConfig errorBannerConfig;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull MABannerConfig mABannerConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(mABannerConfig, "errorBannerConfig");
            this.errorBannerConfig = mABannerConfig;
        }

        public static /* synthetic */ Error copy$default(Error error, MABannerConfig mABannerConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mABannerConfig = error.errorBannerConfig;
            }
            return error.copy(mABannerConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MABannerConfig getErrorBannerConfig() {
            return this.errorBannerConfig;
        }

        @NotNull
        public final Error copy(@NotNull MABannerConfig errorBannerConfig) {
            Intrinsics.checkNotNullParameter(errorBannerConfig, "errorBannerConfig");
            return new Error(errorBannerConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.errorBannerConfig, ((Error) other).errorBannerConfig);
        }

        @NotNull
        public final MABannerConfig getErrorBannerConfig() {
            return this.errorBannerConfig;
        }

        public int hashCode() {
            return this.errorBannerConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(errorBannerConfig=" + this.errorBannerConfig + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Initialized;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends PaymentConfirmedUiState {
        public static final int $stable = 0;

        @NotNull
        public static final Initialized INSTANCE = new Initialized();

        private Initialized() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState$Loading;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/PaymentConfirmedUiState;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Loading extends PaymentConfirmedUiState {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = loading.text;
            }
            return loading.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final Loading copy(@NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new Loading(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.areEqual(this.text, ((Loading) other).text);
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(text=" + this.text + ")";
        }
    }

    public /* synthetic */ PaymentConfirmedUiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PaymentConfirmedUiState() {
    }
}
