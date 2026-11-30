package com.disney.wdpro.dinecheckin.partymix;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.analytics.QuestionnaireSectionAction;
import com.disney.wdpro.dinecheckin.checkin.SummaryBuildersKt;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireBackgroundGradientType;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireDependency;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorder;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import com.disney.wdpro.dinecheckin.partymix.sections.SectionUpdatesListener;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.DropDownMenuSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.NestedSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.ParentSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.SingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.StandaloneMessageSection;
import com.disney.wdpro.dinecheckin.services.walkup.model.LocationWaitTime;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 w2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001wBQ\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J'\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010)J5\u0010-\u001a\u001e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020+0*j\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020+`,2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b-\u0010.J9\u00105\u001a\u0002042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020'2\u0006\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020'H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020'*\u00020/H\u0002¢\u0006\u0004\b7\u00108J\u0011\u00109\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'2\u0006\u0010>\u001a\u00020'H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'H\u0002¢\u0006\u0004\bA\u0010=J\u0017\u0010B\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'H\u0002¢\u0006\u0004\bB\u0010=J\u000f\u0010C\u001a\u00020\u001bH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\bE\u0010\u001dJ\u0017\u0010F\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\bF\u0010\u001dJ\r\u0010G\u001a\u00020\u001b¢\u0006\u0004\bG\u0010DJ\u0015\u0010H\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\bH\u0010\u001dJ!\u0010L\u001a\u00020\u001b2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010'2\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ\u001d\u0010O\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'2\u0006\u0010N\u001a\u00020'¢\u0006\u0004\bO\u0010@J\u0017\u0010P\u001a\u0004\u0018\u0001042\u0006\u0010;\u001a\u00020'¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'H\u0016¢\u0006\u0004\bR\u0010=J\u001f\u0010S\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bS\u0010MJ\u0017\u0010T\u001a\u00020'2\u0006\u0010;\u001a\u00020'H\u0007¢\u0006\u0004\bT\u0010UJ\u001f\u0010V\u001a\u00020'2\u0006\u0010;\u001a\u00020'2\u0006\u0010N\u001a\u00020'H\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'H\u0016¢\u0006\u0004\bX\u0010=J\u0017\u0010Z\u001a\u00020\u001b2\u0006\u0010Y\u001a\u00020'H\u0016¢\u0006\u0004\bZ\u0010=J\u0017\u0010[\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'H\u0016¢\u0006\u0004\b[\u0010=J\u001f\u0010\\\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020'2\u0006\u0010>\u001a\u00020'H\u0016¢\u0006\u0004\b\\\u0010@R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010]R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010^R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010_R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010`R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010aR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010bR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010cR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010dR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010eR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020g0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR<\u0010k\u001a\u001e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020j0*j\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020j`,8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bk\u0010l\u0012\u0004\bo\u0010D\u001a\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0017\u0010v\u001a\b\u0012\u0004\u0012\u00020g0s8F¢\u0006\u0006\u001a\u0004\bt\u0010u¨\u0006x"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$Listener;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "mixedAnalyticsHelper", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "configuration", "Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "getWalkUpWaitTimeTextUseCase", "<init>", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;)V", "Landroid/os/Bundle;", "bundle", "", "initializeSectionStates", "(Landroid/os/Bundle;)V", "initializeModelWrapper", "", "waitTimesInformationEnabled", "()Z", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "questionnaireType", "", "originalPartySize", "maxPartySize", "", "getAdditionalGuestsText", "(Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;II)Ljava/lang/String;", "Ljava/util/LinkedHashMap;", "Lcom/disney/wdpro/dinecheckin/partymix/SectionModel;", "Lkotlin/collections/LinkedHashMap;", "buildDynamicSectionModels", "(Landroid/os/Bundle;)Ljava/util/LinkedHashMap;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", CheckInServiceConstantsKt.PROPERTY_SECTION, "sectionName", "activeIconUrl", "completeIconUrl", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "createDynamicSectionCollapsibleHeaderSummary", "(Landroid/os/Bundle;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "buildCollapsibleHeaderSummaryKey", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;)Ljava/lang/String;", "getSectionIdToUpdateSubtitleIfApplicable", "()Ljava/lang/String;", "sectionId", "sectionNeedsAttention", "(Ljava/lang/String;)V", "optionId", "updateStepperState", "(Ljava/lang/String;Ljava/lang/String;)V", "validateGratuityWarning", "updateSectionState", "recordShowQuestionnaire", "()V", "start", "trackQuestionnaireState", "postInitialTransition", "onSaveInstanceState", "targetId", "Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;", "action", "transitionActiveSection", "(Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;)V", "subtitle", "updateSubtitleFor", "getSummaryModelFor", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "onEditClicked", "onNextButtonClicked", "getSubtitleFor", "(Ljava/lang/String;)Ljava/lang/String;", "saveSubtitle", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "onMultiSelectionOptionClicked", "url", "onSectionFooterLinkClicked", "onDropDownOptionSelected", "onStepperQuantityChanged", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireState;", "state", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/partymix/SectionState;", "sectionsStates", "Ljava/util/LinkedHashMap;", "getSectionsStates", "()Ljava/util/LinkedHashMap;", "getSectionsStates$annotations", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireModelWrapper;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireModelWrapper;", "Landroidx/lifecycle/m0;", "getStateLiveData", "()Landroidx/lifecycle/m0;", "stateLiveData", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionnaireViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionnaireViewModel.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,567:1\n1878#2,3:568\n774#2:571\n865#2,2:572\n1869#2,2:574\n295#2,2:576\n1617#2,9:578\n1869#2:587\n295#2,2:588\n1870#2:591\n1626#2:592\n1056#2:593\n1563#2:594\n1634#2,3:595\n1869#2,2:602\n230#2,2:604\n230#2,2:606\n230#2,2:608\n230#2,2:610\n1761#2,3:612\n1869#2:615\n1870#2:619\n1#3:590\n1#3:618\n37#4,2:598\n37#4,2:616\n216#5,2:600\n*S KotlinDebug\n*F\n+ 1 QuestionnaireViewModel.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireViewModel\n*L\n99#1:568,3\n103#1:571\n103#1:572,2\n103#1:574,2\n134#1:576,2\n197#1:578,9\n197#1:587\n243#1:588,2\n197#1:591\n197#1:592\n251#1:593\n251#1:594\n251#1:595,3\n302#1:602,2\n317#1:604,2\n318#1:606,2\n329#1:608,2\n377#1:610,2\n414#1:612,3\n455#1:615\n455#1:619\n197#1:590\n251#1:598,2\n464#1:616,2\n290#1:600,2\n*E\n"})
public final class QuestionnaireViewModel extends r1 implements CheckInCollapsibleSectionHeader.Listener, SectionUpdatesListener, QuestionnaireStepperNumberPicker.Listener {

    @NotNull
    public static final String CONTACT_COLLAPSIBLE_HEADER_KEY = "CONTACT_COLLAPSIBLE_HEADER_KEY";

    @NotNull
    public static final String SECTION_STATE_KEYS_KEY = "SECTION_STATE_KEYS_KEY";

    @NotNull
    public static final String SECTION_STATE_VALUES_KEY = "SECTION_STATE_VALUES_KEY";

    @NotNull
    public static final String STANDALONE_SECTION_ID = "standAloneMessage";

    @NotNull
    private final CheckInSession checkInSession;

    @NotNull
    private final DineCheckInConfiguration configuration;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final DateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final DineCheckInQuestionnaireEventRecorder eventRecorder;

    @NotNull
    private final GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase;

    @NotNull
    private final MixedAnalyticsHelper mixedAnalyticsHelper;

    @Nullable
    private QuestionnaireModelWrapper modelWrapper;

    @NotNull
    private final LinkedHashMap<String, SectionState> sectionsStates;

    @NotNull
    private final SingleLiveEventMediator<QuestionnaireState> state;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuestionnaireType.values().length];
            try {
                iArr[QuestionnaireType.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionnaireType.WALK_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public QuestionnaireViewModel(@NotNull CheckInSession checkInSession, @NotNull DateTimeResourceWrapper dateTimeResourceWrapper, @NotNull MixedAnalyticsHelper mixedAnalyticsHelper, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull x xVar, @NotNull DestinationCode destinationCode, @NotNull DineCheckInQuestionnaireEventRecorder dineCheckInQuestionnaireEventRecorder, @NotNull DineCheckInConfiguration dineCheckInConfiguration, @NotNull GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(dateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(mixedAnalyticsHelper, "mixedAnalyticsHelper");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(dineCheckInQuestionnaireEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(getWalkUpWaitTimeTextUseCase, "getWalkUpWaitTimeTextUseCase");
        this.checkInSession = checkInSession;
        this.dateTimeResourceWrapper = dateTimeResourceWrapper;
        this.mixedAnalyticsHelper = mixedAnalyticsHelper;
        this.copyProvider = dineCheckInCopyProvider;
        this.time = xVar;
        this.destinationCode = destinationCode;
        this.eventRecorder = dineCheckInQuestionnaireEventRecorder;
        this.configuration = dineCheckInConfiguration;
        this.getWalkUpWaitTimeTextUseCase = getWalkUpWaitTimeTextUseCase;
        this.state = new SingleLiveEventMediator<>();
        this.sectionsStates = new LinkedHashMap<>();
    }

    private final String buildCollapsibleHeaderSummaryKey(Section section) {
        return section.getId() + "-collapsible-header-key";
    }

    private final LinkedHashMap<String, SectionModel> buildDynamicSectionModels(Bundle bundle) {
        QuestionnaireViewModel questionnaireViewModel;
        Bundle bundle2;
        CheckInCollapsibleSectionHeader.SummaryModel summaryModelCreateDynamicSectionCollapsibleHeaderSummary;
        Object next;
        Collection<Section> collectionValues = this.checkInSession.getDynamicSections().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Section section : collectionValues) {
            String next2 = this.copyProvider.getNext();
            SectionModel sectionModel = null;
            nestedSingleStepperSection = null;
            NestedSingleStepperSection nestedSingleStepperSection = null;
            if (section instanceof SingleStepperSection) {
                next2 = this.copyProvider.getSkip();
                Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.components.SingleStepperSection");
                SingleStepperSection singleStepperSection = (SingleStepperSection) section;
                questionnaireViewModel = this;
                bundle2 = bundle;
                summaryModelCreateDynamicSectionCollapsibleHeaderSummary = questionnaireViewModel.createDynamicSectionCollapsibleHeaderSummary(bundle2, singleStepperSection, singleStepperSection.getSectionName(), singleStepperSection.getActiveIconUrl(), singleStepperSection.getCompleteIconUrl());
            } else {
                questionnaireViewModel = this;
                bundle2 = bundle;
                if (section instanceof MultipleSelectionSection) {
                    next2 = questionnaireViewModel.copyProvider.getSkip();
                    Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection");
                    MultipleSelectionSection multipleSelectionSection = (MultipleSelectionSection) section;
                    summaryModelCreateDynamicSectionCollapsibleHeaderSummary = questionnaireViewModel.createDynamicSectionCollapsibleHeaderSummary(bundle2, multipleSelectionSection, multipleSelectionSection.getSectionName(), multipleSelectionSection.getActiveIconUrl(), multipleSelectionSection.getCompleteIconUrl());
                } else if (section instanceof MultipleSelectionWithFooterSection) {
                    next2 = questionnaireViewModel.copyProvider.getSkip();
                    Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection");
                    MultipleSelectionWithFooterSection multipleSelectionWithFooterSection = (MultipleSelectionWithFooterSection) section;
                    summaryModelCreateDynamicSectionCollapsibleHeaderSummary = questionnaireViewModel.createDynamicSectionCollapsibleHeaderSummary(bundle2, multipleSelectionWithFooterSection, multipleSelectionWithFooterSection.getSectionName(), multipleSelectionWithFooterSection.getActiveIconUrl(), multipleSelectionWithFooterSection.getCompleteIconUrl());
                } else if (section instanceof DropDownMenuSection) {
                    Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.components.DropDownMenuSection");
                    DropDownMenuSection dropDownMenuSection = (DropDownMenuSection) section;
                    summaryModelCreateDynamicSectionCollapsibleHeaderSummary = questionnaireViewModel.createDynamicSectionCollapsibleHeaderSummary(bundle2, dropDownMenuSection, dropDownMenuSection.getSectionName(), dropDownMenuSection.getActiveIconUrl(), dropDownMenuSection.getCompleteIconUrl());
                } else if (section instanceof ParentSingleStepperSection) {
                    Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.components.ParentSingleStepperSection");
                    ParentSingleStepperSection parentSingleStepperSection = (ParentSingleStepperSection) section;
                    summaryModelCreateDynamicSectionCollapsibleHeaderSummary = questionnaireViewModel.createDynamicSectionCollapsibleHeaderSummary(bundle2, parentSingleStepperSection, parentSingleStepperSection.getSectionName(), parentSingleStepperSection.getActiveIconUrl(), parentSingleStepperSection.getCompleteIconUrl());
                } else if (section instanceof StandaloneMessageSection) {
                    next2 = questionnaireViewModel.copyProvider.getContinueCta();
                    Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.components.StandaloneMessageSection");
                    StandaloneMessageSection standaloneMessageSection = (StandaloneMessageSection) section;
                    summaryModelCreateDynamicSectionCollapsibleHeaderSummary = questionnaireViewModel.createDynamicSectionCollapsibleHeaderSummary(bundle2, standaloneMessageSection, standaloneMessageSection.getSectionName(), standaloneMessageSection.getActiveIconUrl(), standaloneMessageSection.getCompleteIconUrl());
                } else {
                    summaryModelCreateDynamicSectionCollapsibleHeaderSummary = null;
                }
            }
            if (summaryModelCreateDynamicSectionCollapsibleHeaderSummary != null) {
                Intrinsics.checkNotNull(section);
                if (section instanceof ParentSingleStepperSection) {
                    Collection<Section> collectionValues2 = questionnaireViewModel.checkInSession.getDynamicSections().values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                    Iterator<T> it = collectionValues2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        Section section2 = (Section) next;
                        if ((section2 instanceof NestedSingleStepperSection) && Intrinsics.areEqual(((NestedSingleStepperSection) section2).getParentStepperSectionId(), section.getId())) {
                            break;
                        }
                    }
                    if (next instanceof NestedSingleStepperSection) {
                        nestedSingleStepperSection = (NestedSingleStepperSection) next;
                    }
                }
                sectionModel = new SectionModel(section, summaryModelCreateDynamicSectionCollapsibleHeaderSummary, nestedSingleStepperSection, next2);
            }
            if (sectionModel != null) {
                arrayList.add(sectionModel);
            }
            this = questionnaireViewModel;
            bundle = bundle2;
        }
        List<SectionModel> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.dinecheckin.partymix.QuestionnaireViewModel$buildDynamicSectionModels$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((SectionModel) t).getSection().getOrder()), Integer.valueOf(((SectionModel) t2).getSection().getOrder()));
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (SectionModel sectionModel2 : listSortedWith) {
            arrayList2.add(new Pair(sectionModel2.getSection().getId(), sectionModel2));
        }
        Pair[] pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
        return MapsKt.linkedMapOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    private final CheckInCollapsibleSectionHeader.SummaryModel createDynamicSectionCollapsibleHeaderSummary(Bundle bundle, Section section, String sectionName, String activeIconUrl, String completeIconUrl) {
        String str;
        Pair pair;
        CheckInCollapsibleSectionHeader.SummaryModel summaryModel;
        if (Intrinsics.areEqual(section.getId(), "standAloneMessage")) {
            str = sectionName;
            pair = new Pair(this.copyProvider.getView(), this.copyProvider.viewCtaAccessibility(str));
        } else {
            str = sectionName;
            pair = new Pair(this.copyProvider.getEdit(), this.copyProvider.getEditCtaAccessibility());
        }
        return (bundle == null || (summaryModel = (CheckInCollapsibleSectionHeader.SummaryModel) bundle.getParcelable(buildCollapsibleHeaderSummaryKey(section))) == null) ? new CheckInCollapsibleSectionHeader.SummaryModel(str, null, (String) pair.component1(), (String) pair.component2(), section.getId(), activeIconUrl, completeIconUrl, null, 130, null) : summaryModel;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getAdditionalGuestsText(QuestionnaireType questionnaireType, int originalPartySize, int maxPartySize) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[questionnaireType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.copyProvider.walkupPartyMixAddGuestsDisclaimer(maxPartySize);
            }
            throw new NoWhenBranchMatchedException();
        }
        int partySizeVariationQuestionnaireMax = this.checkInSession.getQuestionnaireSettings().getPartySizeVariationQuestionnaireMax();
        if (originalPartySize == 1 && partySizeVariationQuestionnaireMax == 1) {
            return this.copyProvider.getIncreasePartySizeSingularDisclaimerText();
        }
        if (originalPartySize == 1) {
            return this.copyProvider.increasePartySizeDisclaimerText(partySizeVariationQuestionnaireMax);
        }
        return partySizeVariationQuestionnaireMax == 1 ? this.copyProvider.increasePartySizeOneGuestDisclaimerText(originalPartySize) : this.copyProvider.increasePartySizeDefaultDisclaimerText(originalPartySize, partySizeVariationQuestionnaireMax);
    }

    private final String getSectionIdToUpdateSubtitleIfApplicable() {
        for (Pair pair : MapsKt.toList(this.sectionsStates)) {
            if (((SectionState) pair.getSecond()).getIsActive()) {
                String str = (String) pair.component1();
                if (((SectionState) pair.component2()) != SectionState.INCOMPLETE) {
                    return str;
                }
                return null;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static /* synthetic */ void getSectionsStates$annotations() {
    }

    private final void initializeModelWrapper(Bundle bundle) {
        String string;
        Object next;
        CheckInCollapsibleSectionHeader.SummaryModel summaryModel;
        Date dateW;
        String facilityName = this.checkInSession.getFacilityName();
        String facilityLocationName = this.checkInSession.getFacilityLocationName();
        QuestionnaireType questionnaireType = this.checkInSession.getQuestionnaireType();
        QuestionnaireType questionnaireType2 = this.checkInSession.getQuestionnaireType();
        QuestionnaireType questionnaireType3 = QuestionnaireType.CHECK_IN;
        if (questionnaireType2 == questionnaireType3) {
            DateTimeResourceWrapper dateTimeResourceWrapper = this.dateTimeResourceWrapper;
            DiningItem diningItem = this.checkInSession.getDiningItem();
            if (diningItem == null || (dateW = diningItem.getStartDateTime()) == null) {
                dateW = this.time.w();
            }
            Intrinsics.checkNotNull(dateW);
            string = dateTimeResourceWrapper.getFormattedTimeBasedOnSystemSettings(dateW);
        } else {
            GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase = this.getWalkUpWaitTimeTextUseCase;
            LocationWaitTime waitTime = this.checkInSession.getWaitTime();
            string = getWalkUpWaitTimeTextUseCase.fromSession(waitTime != null ? waitTime.getQuotedWaitTime() : 5).toString();
        }
        String str = string;
        String checkInTimeSubtitle = this.checkInSession.getQuestionnaireType() == questionnaireType3 ? this.copyProvider.getCheckInTimeSubtitle() : this.copyProvider.getWalkUpTimeSubtitle();
        QuestionnaireBackgroundGradientType questionnaireBackgroundGradientTypeFromFinderItem = QuestionnaireBackgroundGradientType.INSTANCE.fromFinderItem(this.destinationCode, this.checkInSession.getFinderItem());
        Iterator it = MapsKt.toList(this.sectionsStates).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((SectionState) ((Pair) next).getSecond()).getIsActive());
        Pair pair = (Pair) next;
        this.modelWrapper = new QuestionnaireModelWrapper(facilityName, facilityLocationName, questionnaireType, str, checkInTimeSubtitle, questionnaireBackgroundGradientTypeFromFinderItem, pair != null ? (String) pair.getFirst() : null, (bundle == null || (summaryModel = (CheckInCollapsibleSectionHeader.SummaryModel) bundle.getParcelable(CONTACT_COLLAPSIBLE_HEADER_KEY)) == null) ? new CheckInCollapsibleSectionHeader.SummaryModel(this.copyProvider.getContactTitle(), null, this.copyProvider.getEdit(), this.copyProvider.getEditCtaAccessibility(), CheckInSession.CONTACT_SECTION_ID, null, null, null, 226, null) : summaryModel, buildDynamicSectionModels(bundle), this.checkInSession.getStepperSelections(), this.checkInSession.getMultipleSelectionOptions(), this.checkInSession.getDropDownSelections(), getAdditionalGuestsText(this.checkInSession.getQuestionnaireType(), this.checkInSession.getOriginalPartySize(), CheckInSession.getPartySizeMax$default(this.checkInSession, 0, 1, null)), SummaryBuildersKt.getGratuityLimit(this.checkInSession, this.copyProvider), !this.checkInSession.gratuityLimitDependsOnPartySize(), waitTimesInformationEnabled());
    }

    private final void initializeSectionStates(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle != null ? bundle.getStringArrayList(SECTION_STATE_KEYS_KEY) : null;
        int[] intArray = bundle != null ? bundle.getIntArray(SECTION_STATE_VALUES_KEY) : null;
        if (stringArrayList != null && intArray != null) {
            int i = 0;
            for (Object obj : stringArrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                this.sectionsStates.put((String) obj, SectionState.INSTANCE.fromInt(intArray[i]));
                i = i2;
            }
            return;
        }
        Collection<Section> collectionValues = this.checkInSession.getDynamicSections().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (!(((Section) obj2) instanceof NestedSingleStepperSection)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.sectionsStates.put(((Section) it.next()).getId(), SectionState.INCOMPLETE);
        }
        if (this.checkInSession.getQuestionnaireType() != QuestionnaireType.CHECK_IN) {
            this.sectionsStates.put(CheckInSession.CONTACT_SECTION_ID, SectionState.INCOMPLETE);
        }
        this.sectionsStates.put(CheckInSession.NOTIFICATION_SECTION_ID, SectionState.INCOMPLETE);
    }

    private final void recordShowQuestionnaire() {
        this.eventRecorder.showQuestionnaire(new DineCheckInQuestionnaireEventRecorder.ShowQuestionnaire.Begin(null, null, this.checkInSession.getFacilityId(), Integer.valueOf(this.checkInSession.getCurrentPartySize()), this.checkInSession.getQuestionnaireType().name(), 3, null));
    }

    private final void sectionNeedsAttention(String sectionId) {
        this.sectionsStates.put(sectionId, SectionState.INCOMPLETE);
    }

    public static /* synthetic */ void transitionActiveSection$default(QuestionnaireViewModel questionnaireViewModel, String str, QuestionnaireSectionAction questionnaireSectionAction, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        questionnaireViewModel.transitionActiveSection(str, questionnaireSectionAction);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    private final void updateSectionState(String sectionId) {
        QuestionnaireButtonState enabled;
        StepperOptionWrapper stepperOptionWrapper;
        StepperOptionWrapper stepperOptionWrapper2;
        SingleLiveEventMediator<QuestionnaireState> singleLiveEventMediator = this.state;
        if (Intrinsics.areEqual(sectionId, "partyMix")) {
            StepperOptionsWrapper stepperOptionsWrapper = this.checkInSession.getStepperSelections().get("partyMix");
            LinkedHashMap<String, StepperOptionWrapper> options = stepperOptionsWrapper != null ? stepperOptionsWrapper.getOptions() : null;
            int quantity = 0;
            if (((options == null || (stepperOptionWrapper2 = options.get("Adults")) == null) ? 0 : stepperOptionWrapper2.getQuantity()) > 0) {
                enabled = new QuestionnaireButtonState.Enabled(this.copyProvider.getNext());
            } else {
                if (options != null && (stepperOptionWrapper = options.get(CheckInStepperKeysKt.GUESTS)) != null) {
                    quantity = stepperOptionWrapper.getQuantity();
                }
                if (quantity > 0) {
                    enabled = new QuestionnaireButtonState.Enabled(this.copyProvider.getNext());
                } else {
                    enabled = new QuestionnaireButtonState.Disabled(this.copyProvider.getNext());
                }
            }
        } else {
            enabled = new QuestionnaireButtonState.Enabled(this.checkInSession.getSingleStepperSectionQuantitySum(sectionId) > 0 ? this.copyProvider.getNext() : this.copyProvider.getSkip());
        }
        singleLiveEventMediator.setValue(new QuestionnaireState.UpdateSectionButton(sectionId, enabled));
    }

    private final void updateStepperState(String sectionId, String optionId) {
        List<QuestionnaireDependency> list = this.checkInSession.getSectionDependencies().get(sectionId);
        if (list != null) {
            for (QuestionnaireDependency questionnaireDependency : list) {
                CheckInSession checkInSession = this.checkInSession;
                List<String> optionIds = questionnaireDependency.getOptionIds();
                if (optionIds == null || optionIds.isEmpty()) {
                    if (checkInSession.updateDependentStepperMaxQuantitiesFor(questionnaireDependency.getSectionId(), checkInSession.getMaxSumFor(questionnaireDependency.getSectionId(), Intrinsics.areEqual(sectionId, "partyMix") ? optionId : null))) {
                        sectionNeedsAttention(questionnaireDependency.getSectionId());
                    }
                } else if (questionnaireDependency.getOptionIds().contains(optionId)) {
                    String[] strArr = (String[]) questionnaireDependency.getOptionIds().toArray(new String[0]);
                    Integer quantityForOptions = checkInSession.getQuantityForOptions(sectionId, (String[]) Arrays.copyOf(strArr, strArr.length));
                    if (quantityForOptions != null) {
                        checkInSession.updateDependentStepperMaxQuantitiesFor(questionnaireDependency.getSectionId(), quantityForOptions.intValue());
                    }
                }
                this.state.setValue(new QuestionnaireState.UpdateStepperValues(questionnaireDependency.getIsNested() ? sectionId : questionnaireDependency.getSectionId()));
            }
        }
    }

    private final void validateGratuityWarning(String sectionId) {
        if (Intrinsics.areEqual(sectionId, "partyMix")) {
            if (SummaryBuildersKt.showGratuityWarning(this.checkInSession)) {
                this.state.setValue(new QuestionnaireState.ShowParentSectionWarning("partyMix"));
            } else {
                this.state.setValue(new QuestionnaireState.HideParentSectionWarning("partyMix"));
            }
        }
    }

    private final boolean waitTimesInformationEnabled() {
        return this.checkInSession.getQuestionnaireType() == QuestionnaireType.CHECK_IN || !this.checkInSession.hideWaitTimesInformation();
    }

    @NotNull
    public final LinkedHashMap<String, SectionState> getSectionsStates() {
        return this.sectionsStates;
    }

    @NotNull
    public final m0<QuestionnaireState> getStateLiveData() {
        return this.state;
    }

    @NotNull
    public final String getSubtitleFor(@NotNull String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        if (Intrinsics.areEqual(sectionId, CheckInSession.CONTACT_SECTION_ID)) {
            return SummaryBuildersKt.buildContactSummarySubtitle(this.checkInSession);
        }
        Section section = this.checkInSession.getDynamicSections().get(sectionId);
        if ((section instanceof MultipleSelectionSection) || (section instanceof MultipleSelectionWithFooterSection)) {
            return saveSubtitle(sectionId, SummaryBuildersKt.buildMultiSelectSummary(this.checkInSession, sectionId, this.copyProvider.getNoPrefix()));
        }
        if (section instanceof DropDownMenuSection) {
            return saveSubtitle(sectionId, SummaryBuildersKt.buildDropDownSummary(this.checkInSession, sectionId));
        }
        if (section instanceof SingleStepperSection) {
            return saveSubtitle(sectionId, SummaryBuildersKt.buildSingleStepperSummary(this.checkInSession, sectionId));
        }
        if (section instanceof ParentSingleStepperSection) {
            return saveSubtitle(sectionId, SummaryBuildersKt.buildParentStepperSectionSummary(this.checkInSession, sectionId));
        }
        return section instanceof StandaloneMessageSection ? saveSubtitle(sectionId, this.copyProvider.getViewedStatus()) : "";
    }

    @Nullable
    public final CheckInCollapsibleSectionHeader.SummaryModel getSummaryModelFor(@NotNull String sectionId) {
        LinkedHashMap<String, SectionModel> dynamicSections;
        SectionModel sectionModel;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        if (Intrinsics.areEqual(sectionId, CheckInSession.CONTACT_SECTION_ID)) {
            QuestionnaireModelWrapper questionnaireModelWrapper = this.modelWrapper;
            if (questionnaireModelWrapper != null) {
                return questionnaireModelWrapper.getContactSummary();
            }
            return null;
        }
        QuestionnaireModelWrapper questionnaireModelWrapper2 = this.modelWrapper;
        if (questionnaireModelWrapper2 == null || (dynamicSections = questionnaireModelWrapper2.getDynamicSections()) == null || (sectionModel = dynamicSections.get(sectionId)) == null) {
            return null;
        }
        return sectionModel.getHeaderModel();
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionUpdatesListener
    public void onDropDownOptionSelected(@NotNull String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader.Listener
    public void onEditClicked(@NotNull String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        String sectionIdToUpdateSubtitleIfApplicable = getSectionIdToUpdateSubtitleIfApplicable();
        if (sectionIdToUpdateSubtitleIfApplicable != null) {
            this.state.setValue(new QuestionnaireState.UpdateSubtitle(sectionIdToUpdateSubtitleIfApplicable, getSubtitleFor(sectionIdToUpdateSubtitleIfApplicable)));
        }
        transitionActiveSection(sectionId, QuestionnaireSectionAction.Edit);
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionUpdatesListener
    public void onMultiSelectionOptionClicked(@NotNull String sectionId) {
        Collection<SelectableOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        HashMap<String, SelectableOptionWrapper> map = this.checkInSession.getMultipleSelectionOptions().get(sectionId);
        boolean z = false;
        if (map != null && (collectionValues = map.values()) != null) {
            Collection<SelectableOptionWrapper> collection = collectionValues;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    if (((SelectableOptionWrapper) it.next()).getIsSelected()) {
                        z = true;
                        break;
                    }
                }
            }
        }
        this.state.setValue(new QuestionnaireState.UpdateSectionButton(sectionId, new QuestionnaireButtonState.Enabled(z ? this.copyProvider.getNext() : this.copyProvider.getSkip())));
        this.state.setValue(z ? new QuestionnaireState.ShowMultiSelectionFooter(sectionId) : new QuestionnaireState.HideMultiSelectionFooter(sectionId));
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionUpdatesListener
    public void onNextButtonClicked(@NotNull String sectionId, @NotNull QuestionnaireSectionAction action) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(action, "action");
        transitionActiveSection$default(this, null, action, 1, null);
        this.state.setValue(new QuestionnaireState.UpdateSubtitle(sectionId, getSubtitleFor(sectionId)));
    }

    public final void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        ArrayList<String> arrayList = new ArrayList<>();
        int[] iArr = new int[this.sectionsStates.size()];
        int i = 0;
        for (Map.Entry<String, SectionState> entry : this.sectionsStates.entrySet()) {
            String key = entry.getKey();
            SectionState value = entry.getValue();
            arrayList.add(key);
            iArr[i] = QuestionnaireViewModelKt.toInt(value);
            i++;
        }
        bundle.putStringArrayList(SECTION_STATE_KEYS_KEY, arrayList);
        bundle.putIntArray(SECTION_STATE_VALUES_KEY, iArr);
        QuestionnaireModelWrapper questionnaireModelWrapper = this.modelWrapper;
        bundle.putParcelable(CONTACT_COLLAPSIBLE_HEADER_KEY, questionnaireModelWrapper != null ? questionnaireModelWrapper.getContactSummary() : null);
        QuestionnaireModelWrapper questionnaireModelWrapper2 = this.modelWrapper;
        if (questionnaireModelWrapper2 != null) {
            Collection<SectionModel> collectionValues = questionnaireModelWrapper2.getDynamicSections().values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (SectionModel sectionModel : collectionValues) {
                bundle.putParcelable(buildCollapsibleHeaderSummaryKey(sectionModel.getSection()), sectionModel.getHeaderModel());
            }
        }
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionUpdatesListener
    public void onSectionFooterLinkClicked(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.state.setValue(new QuestionnaireState.LaunchBrowser(url));
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker.Listener
    public void onStepperQuantityChanged(@NotNull String sectionId, @NotNull String optionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        CheckInSession checkInSession = this.checkInSession;
        checkInSession.updateMaxQuantitiesFor(sectionId, checkInSession.getMaxSumFor(sectionId, optionId), optionId);
        this.state.setValue(new QuestionnaireState.UpdateStepperValues(sectionId));
        updateStepperState(sectionId, optionId);
        validateGratuityWarning(sectionId);
        updateSectionState(sectionId);
    }

    public final void postInitialTransition() {
        Collection<Section> collectionValues = this.checkInSession.getDynamicSections().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Object objFirst = CollectionsKt.first(collectionValues);
        Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
        this.sectionsStates.put(((Section) objFirst).getId(), SectionState.INCOMPLETE_ACTIVE);
    }

    @NotNull
    public final String saveSubtitle(@NotNull String sectionId, @NotNull String subtitle) {
        SectionModel sectionModel;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        QuestionnaireModelWrapper questionnaireModelWrapper = this.modelWrapper;
        if (questionnaireModelWrapper != null && (sectionModel = questionnaireModelWrapper.getDynamicSections().get(sectionId)) != null) {
            sectionModel.getHeaderModel().setSummaryTitle(subtitle);
        }
        return subtitle;
    }

    public final void start(@Nullable Bundle bundle) {
        this.copyProvider.setLocationSettings(this.checkInSession.getLocationSettingsResponse());
        initializeSectionStates(bundle);
        initializeModelWrapper(bundle);
        recordShowQuestionnaire();
        if (this.checkInSession.getQuestionnaireType() == QuestionnaireType.CHECK_IN) {
            this.sectionsStates.remove(CheckInSession.CONTACT_SECTION_ID);
        }
        SingleLiveEventMediator<QuestionnaireState> singleLiveEventMediator = this.state;
        QuestionnaireModelWrapper questionnaireModelWrapper = this.modelWrapper;
        singleLiveEventMediator.setValue(questionnaireModelWrapper != null ? new QuestionnaireState.Initialized(questionnaireModelWrapper) : null);
    }

    public final void trackQuestionnaireState(@Nullable Bundle bundle) {
        if (bundle == null) {
            this.mixedAnalyticsHelper.trackQuestionnaireState(this.checkInSession, this.copyProvider.getDefaultPartySize());
        }
    }

    public final void transitionActiveSection(@Nullable String targetId, @NotNull QuestionnaireSectionAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (targetId != null) {
            for (Pair pair : MapsKt.toList(this.sectionsStates)) {
                if (((SectionState) pair.getSecond()).getIsActive()) {
                    String str = (String) pair.component1();
                    SectionState sectionState = (SectionState) pair.component2();
                    this.sectionsStates.put(targetId, SectionState.COMPLETE_ACTIVE);
                    if (sectionState == SectionState.INCOMPLETE_ACTIVE) {
                        this.sectionsStates.put(str, SectionState.INCOMPLETE);
                        this.state.setValue(new QuestionnaireState.Transition(str, targetId, true, true));
                    } else {
                        this.sectionsStates.put(str, SectionState.COMPLETE);
                        this.state.setValue(new QuestionnaireState.Transition(str, targetId, true, false, 8, null));
                    }
                    this.mixedAnalyticsHelper.trackQuestionnaireNextOrEditAction(str, targetId, true, this.checkInSession, action);
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        for (Pair pair2 : MapsKt.toList(this.sectionsStates)) {
            if (((SectionState) pair2.getSecond()).getIsActive()) {
                String str2 = (String) pair2.getFirst();
                for (Pair pair3 : MapsKt.toList(this.sectionsStates)) {
                    if (pair3.getSecond() == SectionState.INCOMPLETE) {
                        String str3 = (String) pair3.getFirst();
                        this.sectionsStates.put(str2, SectionState.COMPLETE);
                        this.sectionsStates.put(str3, SectionState.INCOMPLETE_ACTIVE);
                        this.state.setValue(new QuestionnaireState.Transition(str2, str3, false, false, 8, null));
                        this.mixedAnalyticsHelper.trackQuestionnaireNextOrEditAction(str2, str3, false, this.checkInSession, action);
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void updateSubtitleFor(@NotNull String sectionId, @NotNull String subtitle) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        CheckInCollapsibleSectionHeader.SummaryModel summaryModelFor = getSummaryModelFor(sectionId);
        if (summaryModelFor != null) {
            summaryModelFor.setSummarySubTitle(subtitle);
        }
        this.state.setValue(new QuestionnaireState.UpdateSubtitle(sectionId, subtitle));
    }
}
