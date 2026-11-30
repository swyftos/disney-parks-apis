package com.disney.wdpro.ma.orion.ui.legal;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalPolicyContent;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.OrionParkForTipBoard;
import com.disney.wdpro.ma.orion.ui.legal.analytics.OrionLegalDetailsAnalyticsHelper;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001$B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewItemsFactory;", "viewItemsFactory", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewItemsFactory;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "", OrionDeepLinkConstants.POLICY_TYPE_KEY, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", ServicesConstants.PRODUCT_TYPE, "parkId", "", "initialize", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewItemsFactory;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState;", "_screenState", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getScreenState", "()Landroidx/lifecycle/m0;", "screenState", "LegalDetailsState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLegalDetailsViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<LegalDetailsState> _screenState;

    @NotNull
    private final OrionLegalDetailsAnalyticsHelper analyticsHelper;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @NotNull
    private final OrionScreenContentRepository<OrionLegalDetailsScreenContent> screenContentRepository;

    @NotNull
    private final x time;

    @NotNull
    private final OrionLegalDetailsViewItemsFactory viewItemsFactory;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState;", "", "<init>", "()V", "ContentRetrieved", "LegalError", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState$ContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState$LegalError;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LegalDetailsState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState$ContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState;", "modelsList", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getModelsList", "()Ljava/util/List;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ContentRetrieved extends LegalDetailsState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> modelsList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "modelsList");
                this.modelsList = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getModelsList() {
                return this.modelsList;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState$LegalError;", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState;", "error", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "throwable", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/Throwable;)V", "getError", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getThrowable", "()Ljava/lang/Throwable;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LegalError extends LegalDetailsState {
            public static final int $stable = 8;

            @NotNull
            private final OrionErrors error;

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LegalError(@NotNull OrionErrors orionErrors, @NotNull Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(orionErrors, "error");
                Intrinsics.checkNotNullParameter(th, "throwable");
                this.error = orionErrors;
                this.throwable = th;
            }

            @NotNull
            public final OrionErrors getError() {
                return this.error;
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }
        }

        public /* synthetic */ LegalDetailsState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private LegalDetailsState() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionParkForTipBoard.values().length];
            try {
                iArr[OrionParkForTipBoard.MAGIC_KINGDOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionParkForTipBoard.EPCOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionParkForTipBoard.DISNEY_HOLLYWOOD_STUDIOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrionParkForTipBoard.ANIMAL_KINGDOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionLegalDetailsViewModel(@NotNull OrionLegalDetailsViewItemsFactory orionLegalDetailsViewItemsFactory, @NotNull OrionScreenContentRepository<OrionLegalDetailsScreenContent> orionScreenContentRepository, @NotNull OrionLegalDetailsAnalyticsHelper orionLegalDetailsAnalyticsHelper, @NotNull x xVar, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(orionLegalDetailsViewItemsFactory, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(orionLegalDetailsAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        this.viewItemsFactory = orionLegalDetailsViewItemsFactory;
        this.screenContentRepository = orionScreenContentRepository;
        this.analyticsHelper = orionLegalDetailsAnalyticsHelper;
        this.time = xVar;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this._screenState = new r0<>();
    }

    @NotNull
    public final m0<LegalDetailsState> getScreenState() {
        return this._screenState;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    public final void initialize(@Nullable String policyType, @NotNull OrionAnalyticsProductType productType, @Nullable String parkId) throws NoWhenBranchMatchedException {
        Object legalError;
        OrionLegalPolicyContent orionLegalPolicyContent;
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        if (policyType == null || policyType.length() == 0) {
            this._screenState.setValue(new LegalDetailsState.LegalError(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable()));
            return;
        }
        Result.Success screenContent = this.screenContentRepository.getScreenContent();
        if (screenContent instanceof Result.Success) {
            if (this.maParkAppConfiguration.isDLR()) {
                orionLegalPolicyContent = (OrionLegalPolicyContent) ((OrionLegalDetailsScreenContent) screenContent.getData()).getLegalPolicies().get(policyType);
            } else if (Intrinsics.areEqual(policyType, "INDIVIDUAL")) {
                orionLegalPolicyContent = (OrionLegalPolicyContent) ((OrionLegalDetailsScreenContent) screenContent.getData()).getLegalPolicies().get("SINGLE_PASS");
            } else if (parkId == null) {
                orionLegalPolicyContent = null;
            } else {
                OrionParkForTipBoard parkById = OrionParkForTipBoard.INSTANCE.getParkById(parkId);
                int i = parkById == null ? -1 : WhenMappings.$EnumSwitchMapping$0[parkById.ordinal()];
                if (i == 1) {
                    orionLegalPolicyContent = (OrionLegalPolicyContent) ((OrionLegalDetailsScreenContent) screenContent.getData()).getLegalPolicies().get("MAGIC_KINGDOM");
                } else if (i == 2) {
                    orionLegalPolicyContent = (OrionLegalPolicyContent) ((OrionLegalDetailsScreenContent) screenContent.getData()).getLegalPolicies().get("EPCOT");
                } else if (i == 3) {
                    orionLegalPolicyContent = (OrionLegalPolicyContent) ((OrionLegalDetailsScreenContent) screenContent.getData()).getLegalPolicies().get("HOLLYWOOD_STUDIOS");
                } else if (i != 4) {
                    orionLegalPolicyContent = null;
                } else {
                    orionLegalPolicyContent = (OrionLegalPolicyContent) ((OrionLegalDetailsScreenContent) screenContent.getData()).getLegalPolicies().get("ANIMAL_KINGDOM");
                }
            }
            if (orionLegalPolicyContent != null) {
                this.analyticsHelper.trackStateScreenLoad(TimeExtensionsKt.toLocalDate(this.time), policyType, productType);
                legalError = new LegalDetailsState.ContentRetrieved(this.viewItemsFactory.createViewState(orionLegalPolicyContent.getScreenTitle(), orionLegalPolicyContent.getCopy()));
            } else {
                legalError = new LegalDetailsState.LegalError(new OrionErrors.General(false), MAStackTraceAtCurrentLocation.Companion.getThrowable());
            }
        } else {
            if (!(screenContent instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            legalError = new LegalDetailsState.LegalError(new OrionErrors.General(false), ((Result.Failure) screenContent).getException());
        }
        this._screenState.setValue(legalError);
    }
}
