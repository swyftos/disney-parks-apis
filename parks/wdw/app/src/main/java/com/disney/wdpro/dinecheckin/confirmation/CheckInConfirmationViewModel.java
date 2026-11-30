package com.disney.wdpro.dinecheckin.confirmation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.checkin.SummaryBuildersKt;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.monitoring.confirmation.DineCheckInConfirmationEventRecorder;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.DropDownMenuSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.ParentSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.SingleStepperSection;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.LocationWaitTime;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020,¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020,¢\u0006\u0004\b1\u00100J\u0017\u00104\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010@R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020=0A8F¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "mixedAnalyticsHelper", "Lcom/disney/wdpro/dinecheckin/monitoring/confirmation/DineCheckInConfirmationEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "getWalkUpWaitTimeTextUseCase", "<init>", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;Lcom/disney/wdpro/dinecheckin/monitoring/confirmation/DineCheckInConfirmationEventRecorder;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "addWalkUpResponse", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationModelWrapper;", "buildModelWrapper", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;)Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationModelWrapper;", "Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationWaitTimeModel;", "buildWaitTimeModel", "()Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationWaitTimeModel;", "Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationTimeModelWrapper;", "buildTimeModel", "()Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationTimeModelWrapper;", "", "calculateChangeInWaitTime", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;)Ljava/lang/String;", "", "roundedWaitTime", "minRoundedWaitTime", "(Ljava/lang/Integer;)I", "", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "buildDynamicSummaries", "()Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", CheckInServiceConstantsKt.PROPERTY_SECTION, "buildDynamicSummary", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;)Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "getNotificationWarning", "()Ljava/lang/String;", "", "startFlow", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;)V", "onCancelWalkUpClicked", "()V", "recordCancelWalkUpSuccess", "", ResortConfigurationModel.ERROR_KEY, "recordCancelWalkUpFailure", "(Ljava/lang/Throwable;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/monitoring/confirmation/DineCheckInConfirmationEventRecorder;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationState;", "state", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "Landroidx/lifecycle/m0;", "getStateLiveData", "()Landroidx/lifecycle/m0;", "stateLiveData", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInConfirmationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInConfirmationViewModel.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n136#2,9:280\n216#2:289\n217#2:291\n145#2:292\n1#3:290\n*S KotlinDebug\n*F\n+ 1 CheckInConfirmationViewModel.kt\ncom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationViewModel\n*L\n199#1:280,9\n199#1:289\n199#1:291\n199#1:292\n199#1:290\n*E\n"})
public final class CheckInConfirmationViewModel extends r1 {

    @NotNull
    private static final String EMPTY_STRING = "";

    @Nullable
    private AddWalkUpResponse addWalkUpResponse;

    @NotNull
    private final CheckInSession checkInSession;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final DateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineCheckInConfirmationEventRecorder eventRecorder;

    @NotNull
    private final GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase;

    @NotNull
    private final MixedAnalyticsHelper mixedAnalyticsHelper;

    @NotNull
    private final SingleLiveEventMediator<CheckInConfirmationState> state;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationViewModel$Companion;", "", "<init>", "()V", "EMPTY_STRING", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public CheckInConfirmationViewModel(@NotNull CheckInSession checkInSession, @NotNull DateTimeResourceWrapper dateTimeResourceWrapper, @NotNull MixedAnalyticsHelper mixedAnalyticsHelper, @NotNull DineCheckInConfirmationEventRecorder dineCheckInConfirmationEventRecorder, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(dateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(mixedAnalyticsHelper, "mixedAnalyticsHelper");
        Intrinsics.checkNotNullParameter(dineCheckInConfirmationEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(getWalkUpWaitTimeTextUseCase, "getWalkUpWaitTimeTextUseCase");
        this.checkInSession = checkInSession;
        this.dateTimeResourceWrapper = dateTimeResourceWrapper;
        this.mixedAnalyticsHelper = mixedAnalyticsHelper;
        this.eventRecorder = dineCheckInConfirmationEventRecorder;
        this.copyProvider = dineCheckInCopyProvider;
        this.getWalkUpWaitTimeTextUseCase = getWalkUpWaitTimeTextUseCase;
        this.state = new SingleLiveEventMediator<>();
    }

    private final List<CheckInConfirmationSummaryView.SummaryModel> buildDynamicSummaries() {
        LinkedHashMap<String, Section> dynamicSections = this.checkInSession.getDynamicSections();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, Section>> it = dynamicSections.entrySet().iterator();
        while (it.hasNext()) {
            CheckInConfirmationSummaryView.SummaryModel summaryModelBuildDynamicSummary = buildDynamicSummary(it.next().getValue());
            if (summaryModelBuildDynamicSummary != null) {
                arrayList.add(summaryModelBuildDynamicSummary);
            }
        }
        return arrayList;
    }

    private final CheckInConfirmationSummaryView.SummaryModel buildDynamicSummary(Section section) {
        if (section instanceof MultipleSelectionSection) {
            Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection");
            MultipleSelectionSection multipleSelectionSection = (MultipleSelectionSection) section;
            return new CheckInConfirmationSummaryView.SummaryModel(multipleSelectionSection.getSectionName(), SummaryBuildersKt.buildMultiSelectSummary(this.checkInSession, section.getId(), this.copyProvider.getNoPrefix()), null, false, multipleSelectionSection.getCompleteIconUrl(), 12, null);
        }
        if (section instanceof MultipleSelectionWithFooterSection) {
            Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection");
            MultipleSelectionWithFooterSection multipleSelectionWithFooterSection = (MultipleSelectionWithFooterSection) section;
            return new CheckInConfirmationSummaryView.SummaryModel(multipleSelectionWithFooterSection.getSectionName(), SummaryBuildersKt.buildMultiSelectSummary(this.checkInSession, section.getId(), this.copyProvider.getNoPrefix()), null, false, multipleSelectionWithFooterSection.getCompleteIconUrl(), 12, null);
        }
        if (section instanceof DropDownMenuSection) {
            DropDownMenuSection dropDownMenuSection = (DropDownMenuSection) section;
            return new CheckInConfirmationSummaryView.SummaryModel(dropDownMenuSection.getSectionName(), SummaryBuildersKt.buildDropDownSummary(this.checkInSession, section.getId()), null, false, dropDownMenuSection.getCompleteIconUrl(), 12, null);
        }
        if (section instanceof SingleStepperSection) {
            SingleStepperSection singleStepperSection = (SingleStepperSection) section;
            return new CheckInConfirmationSummaryView.SummaryModel(singleStepperSection.getSectionName(), SummaryBuildersKt.buildSingleStepperSummary(this.checkInSession, section.getId()), null, false, singleStepperSection.getCompleteIconUrl(), 12, null);
        }
        if (!(section instanceof ParentSingleStepperSection)) {
            return null;
        }
        ParentSingleStepperSection parentSingleStepperSection = (ParentSingleStepperSection) section;
        return new CheckInConfirmationSummaryView.SummaryModel(parentSingleStepperSection.getSectionName(), SummaryBuildersKt.buildParentStepperSectionSummary(this.checkInSession, section.getId()), Intrinsics.areEqual(section.getId(), "partyMix") ? SummaryBuildersKt.getGratuityLimit(this.checkInSession, this.copyProvider) : "", SummaryBuildersKt.showGratuityWarning(this.checkInSession), parentSingleStepperSection.getCompleteIconUrl());
    }

    private final CheckInConfirmationModelWrapper buildModelWrapper(AddWalkUpResponse addWalkUpResponse) {
        QuestionnaireType questionnaireType = this.checkInSession.getQuestionnaireType();
        QuestionnaireType questionnaireType2 = QuestionnaireType.CHECK_IN;
        return new CheckInConfirmationModelWrapper(questionnaireType == questionnaireType2 ? this.copyProvider.getCheckInConfirmationMessage() : this.copyProvider.getWalkUpConfirmationMessage(), this.copyProvider.getConfirmationSubHeader(), this.checkInSession.getFacilityId(), calculateChangeInWaitTime(addWalkUpResponse), buildDynamicSummaries(), this.checkInSession.getQuestionnaireType() == questionnaireType2 ? null : new CheckInConfirmationSummaryView.SummaryModel(this.copyProvider.getContactTitle(), SummaryBuildersKt.buildContactSummarySubtitle(this.checkInSession), null, false, null, 28, null), getNotificationWarning(), this.copyProvider.getDoneButtonText(), this.checkInSession.getQuestionnaireType() != questionnaireType2 ? this.copyProvider.getRemoveFromListButtonText() : null, this.copyProvider.getViewMenuCtaAccessibility(), buildWaitTimeModel());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final ConfirmationTimeModelWrapper buildTimeModel() {
        String string;
        LocationWaitTime waitTime;
        QuestionnaireType questionnaireType = this.checkInSession.getQuestionnaireType();
        QuestionnaireType questionnaireType2 = QuestionnaireType.CHECK_IN;
        boolean z = questionnaireType == questionnaireType2 || !this.checkInSession.hideWaitTimesInformation();
        Integer numValueOf = null;
        numValueOf = null;
        String walkUpTimeSubtitle = "";
        if (this.checkInSession.getQuestionnaireType() == questionnaireType2) {
            DiningItem diningItem = this.checkInSession.getDiningItem();
            Date startDateTime = diningItem != null ? diningItem.getStartDateTime() : null;
            if (startDateTime != null) {
                string = this.dateTimeResourceWrapper.getFormattedTimeBasedOnSystemSettings(startDateTime);
            } else {
                string = "";
            }
        } else if (z) {
            GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase = this.getWalkUpWaitTimeTextUseCase;
            AddWalkUpResponse addWalkUpResponse = this.addWalkUpResponse;
            if (addWalkUpResponse != null && (waitTime = addWalkUpResponse.getWaitTime()) != null) {
                numValueOf = Integer.valueOf(waitTime.getRoundedWaitTime());
            }
            string = getWalkUpWaitTimeTextUseCase.fromSession(minRoundedWaitTime(numValueOf)).toString();
        } else {
            string = "";
        }
        if (this.checkInSession.getQuestionnaireType() == questionnaireType2) {
            walkUpTimeSubtitle = this.copyProvider.getCheckInReservationTimeSubtitle();
        } else if (z) {
            walkUpTimeSubtitle = this.copyProvider.getWalkUpTimeSubtitle();
        }
        return new ConfirmationTimeModelWrapper(z, string, walkUpTimeSubtitle);
    }

    private final ConfirmationWaitTimeModel buildWaitTimeModel() {
        return new ConfirmationWaitTimeModel((this.checkInSession.getQuestionnaireType() == QuestionnaireType.CHECK_IN || !this.checkInSession.hideWaitTimesInformation()) ? this.copyProvider.getWaitTimesIconClock() : this.copyProvider.getWaitTimesIconDining(), this.checkInSession.getFacilityName(), this.checkInSession.getFacilityLocationName(), buildTimeModel(), this.copyProvider.getViewMenuCta(), this.checkInSession.getQuestionnaireType() == QuestionnaireType.WALK_UP ? this.copyProvider.getWalkUpMealPeriodWarning() : null);
    }

    private final String calculateChangeInWaitTime(AddWalkUpResponse addWalkUpResponse) {
        LocationWaitTime waitTime;
        int quotedWaitTime;
        int iMinRoundedWaitTime;
        if (addWalkUpResponse == null || this.checkInSession.hideWaitTimesInformation() || (waitTime = this.checkInSession.getWaitTime()) == null || (quotedWaitTime = waitTime.getQuotedWaitTime()) == (iMinRoundedWaitTime = minRoundedWaitTime(Integer.valueOf(addWalkUpResponse.getWaitTime().getRoundedWaitTime())))) {
            return null;
        }
        return quotedWaitTime < iMinRoundedWaitTime ? this.copyProvider.getWaitTimeIncrease(iMinRoundedWaitTime - quotedWaitTime) : this.copyProvider.getWaitTimeDecrease(quotedWaitTime - iMinRoundedWaitTime);
    }

    private final String getNotificationWarning() {
        boolean isTextMessageSelected = this.checkInSession.getIsTextMessageSelected();
        boolean isNotificationEnabledFlow = this.checkInSession.getIsNotificationEnabledFlow();
        if (isTextMessageSelected && isNotificationEnabledFlow) {
            return this.copyProvider.getTextAndNotificationWarning();
        }
        if (!isTextMessageSelected || isNotificationEnabledFlow) {
            return (isTextMessageSelected || !isNotificationEnabledFlow) ? this.copyProvider.getNoTextOrNotificationWarning() : this.copyProvider.getNotificationWarning();
        }
        return this.copyProvider.getTextMessageWarning();
    }

    private final int minRoundedWaitTime(Integer roundedWaitTime) {
        int iIntValue;
        if (roundedWaitTime == null || (iIntValue = roundedWaitTime.intValue()) <= 5) {
            return 5;
        }
        return iIntValue;
    }

    @NotNull
    public final m0<CheckInConfirmationState> getStateLiveData() {
        return this.state;
    }

    public final void onCancelWalkUpClicked() {
        String restaurantId;
        String confirmationNumber;
        DineCheckInConfirmationEventRecorder dineCheckInConfirmationEventRecorder = this.eventRecorder;
        String facilityId = this.checkInSession.getFacilityId();
        AddWalkUpResponse addWalkUpResponse = this.addWalkUpResponse;
        dineCheckInConfirmationEventRecorder.cancelWalkUp(new DineCheckInConfirmationEventRecorder.CancelWalkUpParams.Begin(null, null, facilityId, addWalkUpResponse != null ? addWalkUpResponse.getConfirmationNumber() : null, 3, null));
        SingleLiveEventMediator<CheckInConfirmationState> singleLiveEventMediator = this.state;
        AddWalkUpResponse addWalkUpResponse2 = this.addWalkUpResponse;
        String str = "";
        if (addWalkUpResponse2 == null || (restaurantId = addWalkUpResponse2.getRestaurantId()) == null) {
            restaurantId = "";
        }
        AddWalkUpResponse addWalkUpResponse3 = this.addWalkUpResponse;
        if (addWalkUpResponse3 != null && (confirmationNumber = addWalkUpResponse3.getConfirmationNumber()) != null) {
            str = confirmationNumber;
        }
        singleLiveEventMediator.setValue(new CheckInConfirmationState.CancelWalkUp(restaurantId, str));
    }

    public final void recordCancelWalkUpFailure(@Nullable Throwable error) {
        DineCheckInConfirmationEventRecorder dineCheckInConfirmationEventRecorder = this.eventRecorder;
        String facilityId = this.checkInSession.getFacilityId();
        AddWalkUpResponse addWalkUpResponse = this.addWalkUpResponse;
        dineCheckInConfirmationEventRecorder.cancelWalkUp(new DineCheckInConfirmationEventRecorder.CancelWalkUpParams.Failure(null, null, facilityId, addWalkUpResponse != null ? addWalkUpResponse.getConfirmationNumber() : null, error, 3, null));
    }

    public final void recordCancelWalkUpSuccess() {
        DineCheckInConfirmationEventRecorder dineCheckInConfirmationEventRecorder = this.eventRecorder;
        String facilityId = this.checkInSession.getFacilityId();
        AddWalkUpResponse addWalkUpResponse = this.addWalkUpResponse;
        dineCheckInConfirmationEventRecorder.cancelWalkUp(new DineCheckInConfirmationEventRecorder.CancelWalkUpParams.Success(null, null, facilityId, addWalkUpResponse != null ? addWalkUpResponse.getConfirmationNumber() : null, 3, null));
    }

    public final void startFlow(@Nullable AddWalkUpResponse addWalkUpResponse) {
        this.eventRecorder.initialization(new DineCheckInConfirmationEventRecorder.InitializationParams.Begin(null, null, this.checkInSession.getFacilityId(), this.checkInSession.getConfirmationId(), this.checkInSession.getQuestionnaireType().name(), 3, null));
        this.mixedAnalyticsHelper.trackStateConfirmation(this.checkInSession, addWalkUpResponse);
        this.addWalkUpResponse = addWalkUpResponse;
        CheckInConfirmationModelWrapper checkInConfirmationModelWrapperBuildModelWrapper = buildModelWrapper(addWalkUpResponse);
        this.eventRecorder.initialization(new DineCheckInConfirmationEventRecorder.InitializationParams.Success(null, null, this.checkInSession.getFacilityId(), this.checkInSession.getConfirmationId(), this.checkInSession.getQuestionnaireType().name(), 3, null));
        this.state.setValue(new CheckInConfirmationState.Initialized(checkInConfirmationModelWrapperBuildModelWrapper));
    }
}
