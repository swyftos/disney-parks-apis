package com.disney.wdpro.ma.orion.compose.ui.pam.jam;

import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.model.OrionPamJamPurchaseItem;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "", "<init>", "()V", "Initialized", "Loading", "JamOrderDetail", "Error", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$Error;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$Initialized;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$JamOrderDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$Loading;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class JamPurchaseUiState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$Error;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "errorBannerConfig", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;)V", "getErrorBannerConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error extends JamPurchaseUiState {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$Initialized;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends JamPurchaseUiState {
        public static final int $stable = 0;

        @NotNull
        public static final Initialized INSTANCE = new Initialized();

        private Initialized() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$JamOrderDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "scrollableItems", "", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/model/OrionPamJamPurchaseItem;", "<init>", "(Ljava/util/List;)V", "getScrollableItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamOrderDetail extends JamPurchaseUiState {
        public static final int $stable = 8;

        @NotNull
        private final List<OrionPamJamPurchaseItem> scrollableItems;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JamOrderDetail(@NotNull List<? extends OrionPamJamPurchaseItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "scrollableItems");
            this.scrollableItems = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ JamOrderDetail copy$default(JamOrderDetail jamOrderDetail, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = jamOrderDetail.scrollableItems;
            }
            return jamOrderDetail.copy(list);
        }

        @NotNull
        public final List<OrionPamJamPurchaseItem> component1() {
            return this.scrollableItems;
        }

        @NotNull
        public final JamOrderDetail copy(@NotNull List<? extends OrionPamJamPurchaseItem> scrollableItems) {
            Intrinsics.checkNotNullParameter(scrollableItems, "scrollableItems");
            return new JamOrderDetail(scrollableItems);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JamOrderDetail) && Intrinsics.areEqual(this.scrollableItems, ((JamOrderDetail) other).scrollableItems);
        }

        @NotNull
        public final List<OrionPamJamPurchaseItem> getScrollableItems() {
            return this.scrollableItems;
        }

        public int hashCode() {
            return this.scrollableItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "JamOrderDetail(scrollableItems=" + this.scrollableItems + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$Loading;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Loading extends JamPurchaseUiState {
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

    public /* synthetic */ JamPurchaseUiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private JamPurchaseUiState() {
    }
}
