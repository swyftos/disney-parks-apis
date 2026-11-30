package com.disney.wdpro.ma.orion.compose.ui.terms_and_conditions;

import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalPolicyUiModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "", "<init>", "()V", "Initialized", "ContentRetrieved", "Error", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState$ContentRetrieved;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState$Error;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState$Initialized;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionTermsAndConditionsUiState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState$Error;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "errorBannerConfig", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;)V", "getErrorBannerConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error extends OrionTermsAndConditionsUiState {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState$Initialized;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends OrionTermsAndConditionsUiState {
        public static final int $stable = 0;

        @NotNull
        public static final Initialized INSTANCE = new Initialized();

        private Initialized() {
            super(null);
        }
    }

    public /* synthetic */ OrionTermsAndConditionsUiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OrionTermsAndConditionsUiState() {
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState$ContentRetrieved;", "Lcom/disney/wdpro/ma/orion/compose/ui/terms_and_conditions/OrionTermsAndConditionsUiState;", "screenContent", "Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;", "onModalDismissed", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;", "getOnModalDismissed", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContentRetrieved extends OrionTermsAndConditionsUiState {
        public static final int $stable = 8;

        @Nullable
        private final Function0<Unit> onModalDismissed;

        @NotNull
        private final OrionLegalPolicyUiModel screenContent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentRetrieved(@NotNull OrionLegalPolicyUiModel orionLegalPolicyUiModel, @Nullable Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(orionLegalPolicyUiModel, "screenContent");
            this.screenContent = orionLegalPolicyUiModel;
            this.onModalDismissed = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ContentRetrieved copy$default(ContentRetrieved contentRetrieved, OrionLegalPolicyUiModel orionLegalPolicyUiModel, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                orionLegalPolicyUiModel = contentRetrieved.screenContent;
            }
            if ((i & 2) != 0) {
                function0 = contentRetrieved.onModalDismissed;
            }
            return contentRetrieved.copy(orionLegalPolicyUiModel, function0);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionLegalPolicyUiModel getScreenContent() {
            return this.screenContent;
        }

        @Nullable
        public final Function0<Unit> component2() {
            return this.onModalDismissed;
        }

        @NotNull
        public final ContentRetrieved copy(@NotNull OrionLegalPolicyUiModel screenContent, @Nullable Function0<Unit> onModalDismissed) {
            Intrinsics.checkNotNullParameter(screenContent, "screenContent");
            return new ContentRetrieved(screenContent, onModalDismissed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContentRetrieved)) {
                return false;
            }
            ContentRetrieved contentRetrieved = (ContentRetrieved) other;
            return Intrinsics.areEqual(this.screenContent, contentRetrieved.screenContent) && Intrinsics.areEqual(this.onModalDismissed, contentRetrieved.onModalDismissed);
        }

        @Nullable
        public final Function0<Unit> getOnModalDismissed() {
            return this.onModalDismissed;
        }

        @NotNull
        public final OrionLegalPolicyUiModel getScreenContent() {
            return this.screenContent;
        }

        public int hashCode() {
            int iHashCode = this.screenContent.hashCode() * 31;
            Function0<Unit> function0 = this.onModalDismissed;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        @NotNull
        public String toString() {
            return "ContentRetrieved(screenContent=" + this.screenContent + ", onModalDismissed=" + this.onModalDismissed + ")";
        }

        public /* synthetic */ ContentRetrieved(OrionLegalPolicyUiModel orionLegalPolicyUiModel, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionLegalPolicyUiModel, (i & 2) != 0 ? null : function0);
        }
    }
}
