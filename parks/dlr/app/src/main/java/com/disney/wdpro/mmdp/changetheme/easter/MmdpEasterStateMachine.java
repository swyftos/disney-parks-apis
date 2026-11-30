package com.disney.wdpro.mmdp.changetheme.easter;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassThemeCategory;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0017J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001aJ\r\u0010\u001b\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u001cJ\r\u0010\u001d\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine;", "", "themesCache", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "screenVariationMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$ScreenVariation;", "partySelectionContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;)V", "firstDefaultThemeId", "", "easterState", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates;", "isEasterEggEnabled", "", "easterEggHasPlayed", "init", "", "initialThemeId", "flowType", "init$mmdp_lib_release", "onNewThemeSelected", "themeId", "onNewThemeSelected$mmdp_lib_release", "shouldPlay", "shouldPlay$mmdp_lib_release", "getEasterState", "getEasterState$mmdp_lib_release", "SequenceStates", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpEasterStateMachine {
    private boolean easterEggHasPlayed;

    @NotNull
    private SequenceStates easterState;

    @Nullable
    private String firstDefaultThemeId;
    private boolean isEasterEggEnabled;

    @NotNull
    private final MmdpPartySelectionContentRepository partySelectionContentRepository;

    @NotNull
    private final ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> screenVariationMapper;

    @NotNull
    private final MmdpThemesCache themesCache;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates;", "", "<init>", "()V", "NotValid", "InitialDefaultSelected", "NewThemeSelected", "InitialThemeReselected", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates$InitialDefaultSelected;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates$InitialThemeReselected;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates$NewThemeSelected;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates$NotValid;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class SequenceStates {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates$InitialDefaultSelected;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class InitialDefaultSelected extends SequenceStates {

            @NotNull
            public static final InitialDefaultSelected INSTANCE = new InitialDefaultSelected();

            private InitialDefaultSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates$InitialThemeReselected;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class InitialThemeReselected extends SequenceStates {

            @NotNull
            public static final InitialThemeReselected INSTANCE = new InitialThemeReselected();

            private InitialThemeReselected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates$NewThemeSelected;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class NewThemeSelected extends SequenceStates {

            @NotNull
            public static final NewThemeSelected INSTANCE = new NewThemeSelected();

            private NewThemeSelected() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates$NotValid;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine$SequenceStates;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class NotValid extends SequenceStates {

            @NotNull
            public static final NotValid INSTANCE = new NotValid();

            private NotValid() {
                super(null);
            }
        }

        public /* synthetic */ SequenceStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SequenceStates() {
        }
    }

    @Inject
    public MmdpEasterStateMachine(@NotNull MmdpThemesCache mmdpThemesCache, @NotNull ModelMapper<FlowType, MmdpPartySelectionContentRepository.ScreenVariation> modelMapper, @NotNull MmdpPartySelectionContentRepository mmdpPartySelectionContentRepository) {
        Intrinsics.checkNotNullParameter(mmdpThemesCache, "themesCache");
        Intrinsics.checkNotNullParameter(modelMapper, "screenVariationMapper");
        Intrinsics.checkNotNullParameter(mmdpPartySelectionContentRepository, "partySelectionContentRepository");
        this.themesCache = mmdpThemesCache;
        this.screenVariationMapper = modelMapper;
        this.partySelectionContentRepository = mmdpPartySelectionContentRepository;
        this.easterState = SequenceStates.NotValid.INSTANCE;
        this.isEasterEggEnabled = true;
    }

    @NotNull
    /* JADX INFO: renamed from: getEasterState$mmdp_lib_release, reason: from getter */
    public final SequenceStates getEasterState() {
        return this.easterState;
    }

    public final void init$mmdp_lib_release(@NotNull String initialThemeId, @NotNull FlowType flowType) {
        List<MmdpPassTheme> themes;
        MmdpPassTheme mmdpPassTheme;
        Intrinsics.checkNotNullParameter(initialThemeId, "initialThemeId");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        if (this.easterEggHasPlayed) {
            return;
        }
        Result.Success partySelectionContent = this.partySelectionContentRepository.getPartySelectionContent((MmdpPartySelectionContentRepository.ScreenVariation) this.screenVariationMapper.map(flowType));
        boolean z = (partySelectionContent instanceof Result.Success) && (partySelectionContent.getData() instanceof MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent.MmdpEnrollmentWithEasterEgg);
        this.isEasterEggEnabled = z;
        if (z) {
            MmdpPassThemeCategory mmdpPassThemeCategory = (MmdpPassThemeCategory) CollectionsKt.firstOrNull(this.themesCache.getCategoriesByAffiliations(SetsKt.setOf("default")));
            String themeId = (mmdpPassThemeCategory == null || (themes = mmdpPassThemeCategory.getThemes()) == null || (mmdpPassTheme = (MmdpPassTheme) CollectionsKt.firstOrNull(themes)) == null) ? null : mmdpPassTheme.getThemeId();
            this.firstDefaultThemeId = themeId;
            this.easterState = (themeId != null && Intrinsics.areEqual(themeId, initialThemeId) && this.isEasterEggEnabled) ? SequenceStates.InitialDefaultSelected.INSTANCE : SequenceStates.NotValid.INSTANCE;
        }
    }

    public final void onNewThemeSelected$mmdp_lib_release(@NotNull String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        SequenceStates sequenceStates = this.easterState;
        SequenceStates sequenceStates2 = SequenceStates.NotValid.INSTANCE;
        if (Intrinsics.areEqual(sequenceStates, sequenceStates2)) {
            return;
        }
        if (Intrinsics.areEqual(sequenceStates, SequenceStates.InitialDefaultSelected.INSTANCE)) {
            if (Intrinsics.areEqual(themeId, this.firstDefaultThemeId)) {
                return;
            }
            this.easterState = SequenceStates.NewThemeSelected.INSTANCE;
        } else if (!Intrinsics.areEqual(sequenceStates, SequenceStates.NewThemeSelected.INSTANCE)) {
            if (!Intrinsics.areEqual(sequenceStates, SequenceStates.InitialThemeReselected.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (Intrinsics.areEqual(themeId, this.firstDefaultThemeId)) {
                sequenceStates2 = SequenceStates.InitialThemeReselected.INSTANCE;
            }
            this.easterState = sequenceStates2;
        }
    }

    public final boolean shouldPlay$mmdp_lib_release() {
        boolean z = (this.easterState instanceof SequenceStates.InitialThemeReselected) && !this.easterEggHasPlayed;
        if (z) {
            this.easterEggHasPlayed = true;
        }
        return z;
    }
}
