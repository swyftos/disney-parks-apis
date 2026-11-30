package com.disney.wdpro.ma.orion.ui.common.config;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionOrderConfirmationScreenConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config.OrionFlexModsModifyExperienceScreenConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsScreenConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.config.OrionFlexModsSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.PlanningOrderConfirmationScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectTimeScreenConfig;
import com.disney.wdpro.ma.support.review_selection.config.MAReviewSelectionScreenConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010'\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010,\u001a\u00020+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00101\u001a\u0002008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00106\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010;\u001a\u00020:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/config/DefaultOrionFlowConfiguration;", "Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "jamScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "getJamScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "choosePartyConfig", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "getChoosePartyConfig", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;", "reviewSelectionScreenConfig", "Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;", "getReviewSelectionScreenConfig", "()Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "oneClickEnabledReviewScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "getOneClickEnabledReviewScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "selectTimeScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "getSelectTimeScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "selectionConfirmedScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "getSelectionConfirmedScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;", "orderConfirmedScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;", "getOrderConfirmedScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/PlanningOrderConfirmationScreenConfig;", "pamOrderConfirmedScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/PlanningOrderConfirmationScreenConfig;", "getPamOrderConfirmedScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/PlanningOrderConfirmationScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceScreenConfig;", "flexModsModifyExperienceScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceScreenConfig;", "getFlexModsModifyExperienceScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "flexModsReviewDetailsScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "getFlexModsReviewDetailsScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedScreenConfig;", "flexModsSelectionConfirmedScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedScreenConfig;", "getFlexModsSelectionConfirmedScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedScreenConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DefaultOrionFlowConfiguration implements OrionFlowConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartyScreenConfig choosePartyConfig;

    @NotNull
    private final OrionFlexModsModifyExperienceScreenConfig flexModsModifyExperienceScreenConfig;

    @NotNull
    private final OrionFlexModsReviewDetailsScreenConfig flexModsReviewDetailsScreenConfig;

    @NotNull
    private final OrionFlexModsSelectionConfirmedScreenConfig flexModsSelectionConfirmedScreenConfig;

    @NotNull
    private final OrionJamScreenConfig jamScreenConfig;

    @NotNull
    private final OrionPurchaseReviewScreenConfig oneClickEnabledReviewScreenConfig;

    @NotNull
    private final OrionOrderConfirmationScreenConfig orderConfirmedScreenConfig;

    @NotNull
    private final PlanningOrderConfirmationScreenConfig pamOrderConfirmedScreenConfig;

    @NotNull
    private final MAReviewSelectionScreenConfig reviewSelectionScreenConfig;

    @NotNull
    private final OrionSelectTimeScreenConfig selectTimeScreenConfig;

    @NotNull
    private final OrionSelectionConfirmedScreenConfig selectionConfirmedScreenConfig;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionDestination.values().length];
            try {
                iArr[OrionDestination.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionDestination.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionDestination.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Inject
    public DefaultOrionFlowConfiguration(@NotNull OrionDestination orionDestination, @NotNull o oVar) throws NoWhenBranchMatchedException {
        OrionJamScreenConfig orionJamScreenConfig;
        OrionPartyScreenConfig orionPartyScreenConfig;
        MAReviewSelectionScreenConfig mAReviewSelectionScreenConfig;
        OrionPurchaseReviewScreenConfig orionPurchaseReviewScreenConfig;
        OrionSelectTimeScreenConfig orionSelectTimeScreenConfig;
        OrionSelectionConfirmedScreenConfig orionSelectionConfirmedScreenConfig;
        OrionOrderConfirmationScreenConfig orionOrderConfirmationScreenConfig;
        PlanningOrderConfirmationScreenConfig planningOrderConfirmationScreenConfig;
        OrionFlexModsModifyExperienceScreenConfig orionFlexModsModifyExperienceScreenConfig;
        OrionFlexModsReviewDetailsScreenConfig orionFlexModsReviewDetailsScreenConfig;
        OrionFlexModsSelectionConfirmedScreenConfig orionFlexModsSelectionConfirmedScreenConfig;
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[orionDestination.ordinal()];
        if (i == 1) {
            orionJamScreenConfig = new OrionJamScreenConfig(false, true, true, null, 9, null);
        } else if (i == 2) {
            orionJamScreenConfig = new OrionJamScreenConfig(false, true, false, null, 9, null);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionJamScreenConfig = new OrionJamScreenConfig(false, true, false, null, 9, null);
        }
        this.jamScreenConfig = orionJamScreenConfig;
        int i2 = iArr[orionDestination.ordinal()];
        if (i2 == 1) {
            orionPartyScreenConfig = new OrionPartyScreenConfig(true, true, true, 1, "success");
        } else if (i2 == 2) {
            orionPartyScreenConfig = new OrionPartyScreenConfig(false, false, false, 0, null, 24, null);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionPartyScreenConfig = new OrionPartyScreenConfig(false, false, false, 0, null, 24, null);
        }
        this.choosePartyConfig = orionPartyScreenConfig;
        int i3 = iArr[orionDestination.ordinal()];
        if (i3 == 1) {
            mAReviewSelectionScreenConfig = new MAReviewSelectionScreenConfig(true);
        } else if (i3 == 2) {
            mAReviewSelectionScreenConfig = new MAReviewSelectionScreenConfig(false);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            mAReviewSelectionScreenConfig = new MAReviewSelectionScreenConfig(false);
        }
        this.reviewSelectionScreenConfig = mAReviewSelectionScreenConfig;
        int i4 = iArr[orionDestination.ordinal()];
        if (i4 == 1) {
            orionPurchaseReviewScreenConfig = new OrionPurchaseReviewScreenConfig(true, true);
        } else if (i4 == 2) {
            orionPurchaseReviewScreenConfig = new OrionPurchaseReviewScreenConfig(false, true);
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionPurchaseReviewScreenConfig = new OrionPurchaseReviewScreenConfig(false, true);
        }
        this.oneClickEnabledReviewScreenConfig = orionPurchaseReviewScreenConfig;
        int i5 = iArr[orionDestination.ordinal()];
        if (i5 == 1) {
            orionSelectTimeScreenConfig = new OrionSelectTimeScreenConfig(true);
        } else if (i5 == 2) {
            orionSelectTimeScreenConfig = new OrionSelectTimeScreenConfig(false);
        } else {
            if (i5 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionSelectTimeScreenConfig = new OrionSelectTimeScreenConfig(false);
        }
        this.selectTimeScreenConfig = orionSelectTimeScreenConfig;
        int i6 = iArr[orionDestination.ordinal()];
        if (i6 == 1) {
            orionSelectionConfirmedScreenConfig = new OrionSelectionConfirmedScreenConfig(true);
        } else if (i6 == 2) {
            orionSelectionConfirmedScreenConfig = new OrionSelectionConfirmedScreenConfig(false);
        } else {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionSelectionConfirmedScreenConfig = new OrionSelectionConfirmedScreenConfig(false);
        }
        this.selectionConfirmedScreenConfig = orionSelectionConfirmedScreenConfig;
        int i7 = iArr[orionDestination.ordinal()];
        if (i7 == 1 || i7 == 2) {
            orionOrderConfirmationScreenConfig = new OrionOrderConfirmationScreenConfig(false);
        } else {
            if (i7 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionOrderConfirmationScreenConfig = new OrionOrderConfirmationScreenConfig(false);
        }
        this.orderConfirmedScreenConfig = orionOrderConfirmationScreenConfig;
        int i8 = iArr[orionDestination.ordinal()];
        if (i8 == 1 || i8 == 2) {
            planningOrderConfirmationScreenConfig = new PlanningOrderConfirmationScreenConfig(false);
        } else {
            if (i8 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            planningOrderConfirmationScreenConfig = new PlanningOrderConfirmationScreenConfig(false);
        }
        this.pamOrderConfirmedScreenConfig = planningOrderConfirmationScreenConfig;
        int i9 = iArr[orionDestination.ordinal()];
        if (i9 == 1) {
            orionFlexModsModifyExperienceScreenConfig = new OrionFlexModsModifyExperienceScreenConfig(true);
        } else if (i9 == 2) {
            orionFlexModsModifyExperienceScreenConfig = new OrionFlexModsModifyExperienceScreenConfig(false);
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionFlexModsModifyExperienceScreenConfig = new OrionFlexModsModifyExperienceScreenConfig(false);
        }
        this.flexModsModifyExperienceScreenConfig = orionFlexModsModifyExperienceScreenConfig;
        int i11 = iArr[orionDestination.ordinal()];
        if (i11 == 1) {
            orionFlexModsReviewDetailsScreenConfig = new OrionFlexModsReviewDetailsScreenConfig(true);
        } else if (i11 == 2) {
            orionFlexModsReviewDetailsScreenConfig = new OrionFlexModsReviewDetailsScreenConfig(false);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionFlexModsReviewDetailsScreenConfig = new OrionFlexModsReviewDetailsScreenConfig(false);
        }
        this.flexModsReviewDetailsScreenConfig = orionFlexModsReviewDetailsScreenConfig;
        int i12 = iArr[orionDestination.ordinal()];
        if (i12 == 1) {
            orionFlexModsSelectionConfirmedScreenConfig = new OrionFlexModsSelectionConfirmedScreenConfig(true);
        } else if (i12 == 2) {
            orionFlexModsSelectionConfirmedScreenConfig = new OrionFlexModsSelectionConfirmedScreenConfig(false);
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            orionFlexModsSelectionConfirmedScreenConfig = new OrionFlexModsSelectionConfirmedScreenConfig(false);
        }
        this.flexModsSelectionConfirmedScreenConfig = orionFlexModsSelectionConfirmedScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionPartyScreenConfig getChoosePartyConfig() {
        return this.choosePartyConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionFlexModsModifyExperienceScreenConfig getFlexModsModifyExperienceScreenConfig() {
        return this.flexModsModifyExperienceScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionFlexModsReviewDetailsScreenConfig getFlexModsReviewDetailsScreenConfig() {
        return this.flexModsReviewDetailsScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionFlexModsSelectionConfirmedScreenConfig getFlexModsSelectionConfirmedScreenConfig() {
        return this.flexModsSelectionConfirmedScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionJamScreenConfig getJamScreenConfig() {
        return this.jamScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionPurchaseReviewScreenConfig getOneClickEnabledReviewScreenConfig() {
        return this.oneClickEnabledReviewScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionOrderConfirmationScreenConfig getOrderConfirmedScreenConfig() {
        return this.orderConfirmedScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public PlanningOrderConfirmationScreenConfig getPamOrderConfirmedScreenConfig() {
        return this.pamOrderConfirmedScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public MAReviewSelectionScreenConfig getReviewSelectionScreenConfig() {
        return this.reviewSelectionScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionSelectTimeScreenConfig getSelectTimeScreenConfig() {
        return this.selectTimeScreenConfig;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.config.OrionFlowConfiguration
    @NotNull
    public OrionSelectionConfirmedScreenConfig getSelectionConfirmedScreenConfig() {
        return this.selectionConfirmedScreenConfig;
    }
}
