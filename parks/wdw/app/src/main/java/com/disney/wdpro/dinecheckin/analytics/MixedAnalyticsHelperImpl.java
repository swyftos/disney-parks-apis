package com.disney.wdpro.dinecheckin.analytics;

import com.disney.wdpro.commons.monitor.AnalyticsExtKt;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.Option;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.DropDownMenuSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.NestedSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.ParentSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.SingleStepperSection;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 m2\u00020\u0001:\u0001mB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010#\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$JG\u0010%\u001a\u00020\u0010*\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J7\u0010+\u001a\u00020*2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010,J?\u0010-\u001a\u00020\u0010*\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b-\u0010.J?\u00100\u001a\u00020\u0010*\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J?\u00103\u001a\u00020\u0010*\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J?\u00106\u001a\u00020\u0010*\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J?\u00109\u001a\u00020\u0010*\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J?\u0010<\u001a\u00020\u0010*\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J;\u0010A\u001a\u00020\u0010*\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a2\n\u0010@\u001a\u00060>j\u0002`?H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u0010E\u001a\u00020\u00102\u0006\u0010D\u001a\u00020C2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bG\u0010\u0012J!\u0010H\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bJ\u0010\u0012J\u0017\u0010K\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bK\u0010\u0012J!\u0010L\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bL\u0010IJ\u0017\u0010M\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bM\u0010\u0012J\u0017\u0010N\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bN\u0010\u0012J7\u0010W\u001a\u00020\u00102\b\u0010P\u001a\u0004\u0018\u00010O2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q2\u0006\u0010T\u001a\u00020\u00192\u0006\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bW\u0010XJ7\u0010\\\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u00192\u0006\u0010[\u001a\u00020*2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\\\u0010]J\u001f\u0010_\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020'H\u0016¢\u0006\u0004\b_\u0010`J+\u0010c\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010a\u001a\u0004\u0018\u00010\u00192\b\u0010b\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bc\u0010dJ'\u0010g\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020\u00192\u0006\u0010f\u001a\u00020\u0019H\u0016¢\u0006\u0004\bg\u0010dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010hR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010iR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010jR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010kR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010l¨\u0006n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelperImpl;", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "checkInAnalyticsHelper", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "walkUpAnalyticsHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;", "checkInEventHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "", "trackReviewState", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "addWalkUpResponse", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "buildCheckInWrapperWithOptionals", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;)Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getNextAdditionalKeys", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)Ljava/util/HashMap;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", CheckInServiceConstantsKt.PROPERTY_SECTION, "Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;", "action", "", "additionalKeys", "trackSectionAction", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;Ljava/util/Map;)V", "addPartyMixAddRemove", "(Ljava/util/HashMap;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;)V", "", "originalPartySize", "currentPartySize", "", "shouldFirePartyMixAddRemove", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;IILcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;)Z", "addS2List", "(Ljava/util/HashMap;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/MultipleSelectionSection;", "addMultiSelectionS2", "(Ljava/util/HashMap;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/MultipleSelectionSection;)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/MultipleSelectionWithFooterSection;", "addMultiSelectionWithFooterS2", "(Ljava/util/HashMap;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/MultipleSelectionWithFooterSection;)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/DropDownMenuSection;", "addDropDownS2", "(Ljava/util/HashMap;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/DropDownMenuSection;)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/ParentSingleStepperSection;", "addParentStepperS2", "(Ljava/util/HashMap;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/ParentSingleStepperSection;)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/SingleStepperSection;", "addSingleStepperS2", "(Ljava/util/HashMap;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/SingleStepperSection;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "putS2List", "(Ljava/util/HashMap;Ljava/lang/StringBuilder;)V", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpState;", "state", "trackQrCodeEntryPoint", "(Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpState;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "trackQuestionnaireConfirmAction", "trackStateConfirmation", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;)V", "trackBackAction", "trackCloseAction", "trackDoneAction", "trackLocationConfirm", "trackViewMenuAction", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "", "Lcom/disney/wdpro/facility/model/MealPeriod;", "mealPeriod", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", "walkUpReservationsResponse", "trackCancelAction", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;)V", "originId", "destinationId", "isEditCtaAction", "trackQuestionnaireNextOrEditAction", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;)V", "partySize", "trackQuestionnaireState", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;I)V", "title", "message", "trackStateNotSoFast", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Ljava/lang/String;Ljava/lang/String;)V", "errorTitle", "errorMessage", "trackUserAlert", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMixedAnalyticsHelperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixedAnalyticsHelperImpl.kt\ncom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelperImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,385:1\n1#2:386\n216#3,2:387\n216#3,2:389\n808#4,11:391\n774#4:402\n865#4,2:403\n1869#4:405\n774#4:406\n865#4,2:407\n1878#4,3:409\n1870#4:412\n774#4:413\n865#4,2:414\n1869#4,2:416\n*S KotlinDebug\n*F\n+ 1 MixedAnalyticsHelperImpl.kt\ncom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelperImpl\n*L\n225#1:387,2\n236#1:389,2\n254#1:391,11\n255#1:402\n255#1:403,2\n257#1:405\n259#1:406\n259#1:407,2\n264#1:409,3\n257#1:412\n284#1:413\n284#1:414,2\n285#1:416,2\n*E\n"})
public final class MixedAnalyticsHelperImpl implements MixedAnalyticsHelper {

    @NotNull
    public static final String CHECK_IN_ADD_PARTY = "DineCheckIn,Add:Party";

    @NotNull
    public static final String CHECK_IN_CATEGORY = "DineCheckIn";

    @NotNull
    public static final String CHECK_IN_REMOVE_PARTY = "DineCheckIn,Remove:Party";

    @NotNull
    public static final String CHECK_IN_SEATING_KEY = "Seating:";

    @NotNull
    public static final String DETAIL_NAME = "page.detailname";

    @NotNull
    public static final String DINING = "Dining";

    @NotNull
    public static final String LINK_CATEGORY = "link.category";

    @NotNull
    public static final String MODULE_CONTEXT = "module.context";

    @NotNull
    public static final String ONESOURCE_ID = "onesourceid";

    @NotNull
    public static final String PARTY_ADD = "party.add";

    @NotNull
    public static final String PARTY_ADD_REMOVE_VALUE = "1";

    @NotNull
    public static final String PARTY_REMOVE = "party.remove";

    @NotNull
    public static final String PUSH_NOTIFICATION_RECEIVE = "PushNotification:Receive";

    @NotNull
    public static final String S_LIST_2 = "s.list2";

    @NotNull
    public static final String TEMPLATE_TYPE = "templateType";

    @NotNull
    public static final String TEXT_MESSAGE_RECEIVE = "TextMessage:Receive";

    @NotNull
    public static final String WALK_UP_CATEGORY = "DineWalkUp";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final CheckInAnalyticsHelper checkInAnalyticsHelper;

    @NotNull
    private final CheckInEventHelper checkInEventHelper;

    @NotNull
    private final WalkUpAnalyticsHelper walkUpAnalyticsHelper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = MixedAnalyticsHelperImpl.class.getSimpleName();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n \u0017*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelperImpl$Companion;", "", "<init>", "()V", "TEXT_MESSAGE_RECEIVE", "", "PUSH_NOTIFICATION_RECEIVE", "LINK_CATEGORY", "WALK_UP_CATEGORY", "CHECK_IN_CATEGORY", "S_LIST_2", "TEMPLATE_TYPE", "DETAIL_NAME", "ONESOURCE_ID", "DINING", "MODULE_CONTEXT", "PARTY_ADD", "PARTY_REMOVE", "PARTY_ADD_REMOVE_VALUE", "CHECK_IN_ADD_PARTY", "CHECK_IN_REMOVE_PARTY", "CHECK_IN_SEATING_KEY", "TAG", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return MixedAnalyticsHelperImpl.TAG;
        }

        private Companion() {
        }
    }

    @Inject
    public MixedAnalyticsHelperImpl(@NotNull CheckInAnalyticsHelper checkInAnalyticsHelper, @NotNull WalkUpAnalyticsHelper walkUpAnalyticsHelper, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull CheckInEventHelper checkInEventHelper, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(checkInAnalyticsHelper, "checkInAnalyticsHelper");
        Intrinsics.checkNotNullParameter(walkUpAnalyticsHelper, "walkUpAnalyticsHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(checkInEventHelper, "checkInEventHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.checkInAnalyticsHelper = checkInAnalyticsHelper;
        this.walkUpAnalyticsHelper = walkUpAnalyticsHelper;
        this.analyticsHelper = kVar;
        this.checkInEventHelper = checkInEventHelper;
        this.authenticationManager = authenticationManager;
    }

    private final void addDropDownS2(HashMap<String, String> map, CheckInSession checkInSession, DropDownMenuSection dropDownMenuSection) {
        Object next;
        SingleSelectionWrapper singleSelectionWrapper = checkInSession.getDropDownSelections().get(dropDownMenuSection.getId());
        if (singleSelectionWrapper != null) {
            Iterator<T> it = singleSelectionWrapper.getOptions().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Option) next).getValue(), singleSelectionWrapper.getSelectedId()));
            Option option = (Option) next;
            if (option != null) {
                map.put("s.list2", dropDownMenuSection.getId() + ":" + option.getText());
            }
        }
    }

    private final void addMultiSelectionS2(HashMap<String, String> map, CheckInSession checkInSession, MultipleSelectionSection multipleSelectionSection) {
        HashMap<String, SelectableOptionWrapper> map2 = checkInSession.getMultipleSelectionOptions().get(multipleSelectionSection.getId());
        if (map2 != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<Map.Entry<String, SelectableOptionWrapper>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                SelectableOptionWrapper value = it.next().getValue();
                if (value.getIsSelected()) {
                    StringExtKt.appendCommaSeparated$default(sb, multipleSelectionSection.getSectionName() + ":" + value.getOption().getText(), false, 2, null);
                }
            }
            putS2List(map, sb);
        }
    }

    private final void addMultiSelectionWithFooterS2(HashMap<String, String> map, CheckInSession checkInSession, MultipleSelectionWithFooterSection multipleSelectionWithFooterSection) {
        HashMap<String, SelectableOptionWrapper> map2 = checkInSession.getMultipleSelectionOptions().get(multipleSelectionWithFooterSection.getId());
        if (map2 != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<Map.Entry<String, SelectableOptionWrapper>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                SelectableOptionWrapper value = it.next().getValue();
                if (value.getIsSelected()) {
                    StringExtKt.appendCommaSeparated$default(sb, multipleSelectionWithFooterSection.getSectionName() + ":" + value.getOption().getText(), false, 2, null);
                }
            }
            putS2List(map, sb);
        }
    }

    private final void addParentStepperS2(HashMap<String, String> map, CheckInSession checkInSession, ParentSingleStepperSection parentSingleStepperSection) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        String text;
        StringBuilder sb = new StringBuilder();
        Collection<Section> collectionValues2 = checkInSession.getDynamicSections().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues2) {
            if (obj instanceof NestedSingleStepperSection) {
                arrayList.add(obj);
            }
        }
        ArrayList<NestedSingleStepperSection> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (Intrinsics.areEqual(((NestedSingleStepperSection) obj2).getParentStepperSectionId(), parentSingleStepperSection.getId())) {
                arrayList2.add(obj2);
            }
        }
        for (NestedSingleStepperSection nestedSingleStepperSection : arrayList2) {
            StepperOptionsWrapper stepperOptionsWrapper = checkInSession.getStepperSelections().get(nestedSingleStepperSection.getId());
            if (stepperOptionsWrapper != null && (options = stepperOptionsWrapper.getOptions()) != null && (collectionValues = options.values()) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : collectionValues) {
                    if (((StepperOptionWrapper) obj3).getQuantity() > 0) {
                        arrayList3.add(obj3);
                    }
                }
                if (!arrayList3.isEmpty() && Intrinsics.areEqual(nestedSingleStepperSection.getId(), CheckInSession.SEATING_OPTIONS_SECTION_ID)) {
                    sb.append(CHECK_IN_SEATING_KEY);
                }
                int i = 0;
                for (Object obj4 : arrayList3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    StepperOptionWrapper stepperOptionWrapper = (StepperOptionWrapper) obj4;
                    if (!Intrinsics.areEqual(nestedSingleStepperSection.getId(), CheckInSession.SEATING_OPTIONS_SECTION_ID) || (text = stepperOptionWrapper.getOption().getText()) == null || text.length() == 0) {
                        StringExtKt.appendCommaSeparated$default(sb, nestedSingleStepperSection.getId() + ":" + stepperOptionWrapper.getOption().getText(), false, 2, null);
                    } else {
                        sb.append(y.j(stepperOptionWrapper.getOption().getText()));
                        if (i != arrayList3.size() - 1) {
                            sb.append(EventConstantsKt.CHECK_IN_COMMA_SYMBOL);
                        }
                    }
                    i = i2;
                }
            }
        }
        putS2List(map, sb);
    }

    private final void addPartyMixAddRemove(HashMap<String, String> map, CheckInSession checkInSession, Section section, QuestionnaireSectionAction questionnaireSectionAction) {
        int originalPartySize = checkInSession.getOriginalPartySize();
        int currentPartySize = checkInSession.getCurrentPartySize();
        if (shouldFirePartyMixAddRemove(checkInSession, section, originalPartySize, currentPartySize, questionnaireSectionAction)) {
            map.put(currentPartySize > originalPartySize ? PARTY_ADD : PARTY_REMOVE, "1");
        }
    }

    private final void addS2List(HashMap<String, String> map, CheckInSession checkInSession, Section section) {
        if (section instanceof DropDownMenuSection) {
            addDropDownS2(map, checkInSession, (DropDownMenuSection) section);
            return;
        }
        if (section instanceof MultipleSelectionSection) {
            addMultiSelectionS2(map, checkInSession, (MultipleSelectionSection) section);
            return;
        }
        if (section instanceof MultipleSelectionWithFooterSection) {
            addMultiSelectionWithFooterS2(map, checkInSession, (MultipleSelectionWithFooterSection) section);
        } else if (section instanceof ParentSingleStepperSection) {
            addParentStepperS2(map, checkInSession, (ParentSingleStepperSection) section);
        } else if (section instanceof SingleStepperSection) {
            addSingleStepperS2(map, checkInSession, (SingleStepperSection) section);
        }
    }

    private final void addSingleStepperS2(HashMap<String, String> map, CheckInSession checkInSession, SingleStepperSection singleStepperSection) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        StringBuilder sb = new StringBuilder();
        StepperOptionsWrapper stepperOptionsWrapper = checkInSession.getStepperSelections().get(singleStepperSection.getId());
        if (stepperOptionsWrapper != null && (options = stepperOptionsWrapper.getOptions()) != null && (collectionValues = options.values()) != null) {
            ArrayList<StepperOptionWrapper> arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((StepperOptionWrapper) obj).getQuantity() > 0) {
                    arrayList.add(obj);
                }
            }
            for (StepperOptionWrapper stepperOptionWrapper : arrayList) {
                StringExtKt.appendCommaSeparated$default(sb, singleStepperSection.getSectionName() + ":" + stepperOptionWrapper.getOption().getText(), false, 2, null);
            }
        }
        putS2List(map, sb);
    }

    private final CheckInEventHelper.CheckInEventWrapper buildCheckInWrapperWithOptionals(CheckInSession checkInSession, AddWalkUpResponse addWalkUpResponse) {
        String confirmationNumber;
        String name = checkInSession.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        CheckInEventHelper.CheckInEventWrapper checkInEventWrapper = new CheckInEventHelper.CheckInEventWrapper(name, checkInSession.getConversationId(), y.e(checkInSession.getFinderItem().getId()), null, 8, null);
        if (addWalkUpResponse == null || (confirmationNumber = addWalkUpResponse.getConfirmationNumber()) == null) {
            DiningItem diningItem = checkInSession.getDiningItem();
            confirmationNumber = diningItem != null ? diningItem.getConfirmationNumber() : null;
            if (confirmationNumber == null) {
                confirmationNumber = "";
            }
        }
        checkInEventWrapper.setOptionals(new CheckInEventHelper.CheckInOptionals(null, null, null, null, null, null, null, null, null, null, null, null, confirmationNumber, this.authenticationManager.getUserSwid(), 4095, null));
        return checkInEventWrapper;
    }

    private final HashMap<String, String> getNextAdditionalKeys(CheckInSession checkInSession) {
        return MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventConstantsKt.CHECK_IN_MOD_START, "1"), TuplesKt.to("mod.type", checkInSession.getCurrentPartySize() > checkInSession.getOriginalPartySize() ? CHECK_IN_ADD_PARTY : CHECK_IN_REMOVE_PARTY)});
    }

    private final void putS2List(HashMap<String, String> map, StringBuilder sb) {
        String string = sb.toString();
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            map.put("s.list2", string);
        }
    }

    private final boolean shouldFirePartyMixAddRemove(CheckInSession checkInSession, Section section, int originalPartySize, int currentPartySize, QuestionnaireSectionAction action) {
        return checkInSession.getQuestionnaireType() == QuestionnaireType.CHECK_IN && Intrinsics.areEqual(section.getId(), "partyMix") && action != QuestionnaireSectionAction.Edit && originalPartySize != currentPartySize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackBackAction$lambda$0$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl) {
        mixedAnalyticsHelperImpl.checkInAnalyticsHelper.trackBackAction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackBackAction$lambda$0$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackCloseAction$lambda$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl) {
        mixedAnalyticsHelperImpl.checkInAnalyticsHelper.trackCloseAction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackCloseAction$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackCloseAction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackDoneAction$lambda$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl) {
        mixedAnalyticsHelperImpl.checkInAnalyticsHelper.trackDoneAction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackDoneAction$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackDoneAction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackLocationConfirm$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackLocationConfirm();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackQrCodeEntryPoint$lambda$0$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        CheckInAnalyticsHelper.trackCheckInState$default(mixedAnalyticsHelperImpl.checkInAnalyticsHelper, checkInSession, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackQrCodeEntryPoint$lambda$0$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackQrCodeEntryPoint(WalkUpAnalyticsHelper.WalkUpState.QrPartySize, checkInSession);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackQuestionnaireConfirmAction$lambda$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        mixedAnalyticsHelperImpl.checkInAnalyticsHelper.trackQuestionnaireConfirmAction(checkInSession);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackQuestionnaireConfirmAction$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackQuestionnaireSubmitActions(checkInSession);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackQuestionnaireState$lambda$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        CheckInAnalyticsHelper.trackQuestionnaireState$default(mixedAnalyticsHelperImpl.checkInAnalyticsHelper, checkInSession, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackQuestionnaireState$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession, int i) {
        WalkUpAnalyticsHelper.questionnairePartySizeSelect$default(mixedAnalyticsHelperImpl.walkUpAnalyticsHelper, checkInSession.getFacilityId(), checkInSession.getFinderItem(), i, null, 8, null);
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackQuestionnaireState(checkInSession);
        return Unit.INSTANCE;
    }

    private final void trackReviewState(final CheckInSession checkInSession) {
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.j
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackReviewState$lambda$0$0(this.a, checkInSession);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.k
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackReviewState$lambda$0$1(this.a, checkInSession);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackReviewState$lambda$0$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        mixedAnalyticsHelperImpl.checkInAnalyticsHelper.trackReviewAndConfirmState(checkInSession);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackReviewState$lambda$0$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackReviewAndConfirmState(checkInSession);
        return Unit.INSTANCE;
    }

    private final void trackSectionAction(CheckInSession checkInSession, Section section, QuestionnaireSectionAction action, Map<String, String> additionalKeys) {
        HashMap<String, String> map = new HashMap<>();
        map.put("link.category", checkInSession.getQuestionnaireType() == QuestionnaireType.WALK_UP ? "DineWalkUp" : "DineCheckIn");
        addS2List(map, checkInSession, section);
        map.put(TEMPLATE_TYPE, section.getType());
        map.put(MODULE_CONTEXT, section.getId());
        map.put("page.detailname", checkInSession.getFinderItem().getName());
        if (additionalKeys != null) {
            map.putAll(additionalKeys);
        }
        addPartyMixAddRemove(map, checkInSession, section, action);
        this.analyticsHelper.b(action.name(), map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void trackSectionAction$default(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession, Section section, QuestionnaireSectionAction questionnaireSectionAction, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            map = null;
        }
        mixedAnalyticsHelperImpl.trackSectionAction(checkInSession, section, questionnaireSectionAction, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackStateConfirmation$lambda$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        mixedAnalyticsHelperImpl.checkInAnalyticsHelper.trackStateConfirmation(checkInSession);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackStateConfirmation$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession, AddWalkUpResponse addWalkUpResponse) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackStateConfirmation(checkInSession, addWalkUpResponse);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackStateNotSoFast$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, String str, String str2, CheckInSession checkInSession) {
        WalkUpAnalyticsHelper.trackNotSoFastState$default(mixedAnalyticsHelperImpl.walkUpAnalyticsHelper, str, str2, checkInSession.getFinderItem(), 0, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackUserAlert$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, String str, String str2) {
        WalkUpAnalyticsHelper.trackUserAlert$default(mixedAnalyticsHelperImpl.walkUpAnalyticsHelper, str, str2, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackViewMenuAction$lambda$0(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        mixedAnalyticsHelperImpl.checkInAnalyticsHelper.trackViewMenuAction(checkInSession);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackViewMenuAction$lambda$1(MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl, CheckInSession checkInSession) {
        mixedAnalyticsHelperImpl.walkUpAnalyticsHelper.trackViewMenuAction(checkInSession);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackBackAction(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.o
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackBackAction$lambda$0$0(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.p
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackBackAction$lambda$0$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackCancelAction(@Nullable Facility facility, @NotNull List<MealPeriod> mealPeriod, @NotNull String confirmationNumber, @NotNull WalkUpReservationsResponse walkUpReservationsResponse) {
        Intrinsics.checkNotNullParameter(mealPeriod, "mealPeriod");
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        Intrinsics.checkNotNullParameter(walkUpReservationsResponse, "walkUpReservationsResponse");
        this.walkUpAnalyticsHelper.trackActionCancel(facility, mealPeriod, confirmationNumber, walkUpReservationsResponse);
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackCloseAction(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.s
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackCloseAction$lambda$0(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.t
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackCloseAction$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackDoneAction(@NotNull CheckInSession checkInSession, @Nullable AddWalkUpResponse addWalkUpResponse) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        this.checkInEventHelper.recordConfirmationDoneButtonAction(checkInSession.getQuestionnaireType(), buildCheckInWrapperWithOptionals(checkInSession, addWalkUpResponse));
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.m
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackDoneAction$lambda$0(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.n
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackDoneAction$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackLocationConfirm(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.d
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.e
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackLocationConfirm$lambda$1(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackQrCodeEntryPoint(@NotNull WalkUpAnalyticsHelper.WalkUpState state, @NotNull final CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.w
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackQrCodeEntryPoint$lambda$0$0(this.a, checkInSession);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.x
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackQrCodeEntryPoint$lambda$0$1(this.a, checkInSession);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackQuestionnaireConfirmAction(@NotNull final CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.b
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackQuestionnaireConfirmAction$lambda$0(this.a, checkInSession);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.c
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackQuestionnaireConfirmAction$lambda$1(this.a, checkInSession);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackQuestionnaireNextOrEditAction(@NotNull String originId, @NotNull String destinationId, boolean isEditCtaAction, @NotNull CheckInSession checkInSession, @NotNull QuestionnaireSectionAction action) {
        MixedAnalyticsHelperImpl mixedAnalyticsHelperImpl;
        CheckInSession checkInSession2;
        Section section;
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(destinationId, "destinationId");
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(destinationId, CheckInSession.NOTIFICATION_SECTION_ID)) {
            trackReviewState(checkInSession);
        }
        if (!isEditCtaAction || (section = checkInSession.getDynamicSections().get(destinationId)) == null) {
            mixedAnalyticsHelperImpl = this;
            checkInSession2 = checkInSession;
        } else {
            mixedAnalyticsHelperImpl = this;
            checkInSession2 = checkInSession;
            trackSectionAction$default(mixedAnalyticsHelperImpl, checkInSession2, section, QuestionnaireSectionAction.Edit, null, 8, null);
        }
        Section section2 = checkInSession2.getDynamicSections().get(originId);
        if (section2 != null) {
            HashMap<String, String> mapHashMapOf = (isEditCtaAction || Intrinsics.areEqual(destinationId, "partyMix")) ? null : MapsKt.hashMapOf(new Pair[]{TuplesKt.to("search.partysize", String.valueOf(checkInSession2.getCurrentPartySize())), TuplesKt.to("party.makeup", AnalyticsExtKt.createPartyMakeUpFormat(checkInSession2))});
            if (Intrinsics.areEqual(originId, "partyMix") && checkInSession2.getQuestionnaireType() == QuestionnaireType.CHECK_IN && checkInSession2.getCurrentPartySize() != checkInSession2.getOriginalPartySize()) {
                if (mapHashMapOf == null) {
                    mapHashMapOf = mixedAnalyticsHelperImpl.getNextAdditionalKeys(checkInSession2);
                } else {
                    mapHashMapOf.putAll(mixedAnalyticsHelperImpl.getNextAdditionalKeys(checkInSession2));
                }
            }
            mixedAnalyticsHelperImpl.trackSectionAction(checkInSession2, section2, action, mapHashMapOf);
        }
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackQuestionnaireState(@NotNull final CheckInSession checkInSession, final int partySize) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.h
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackQuestionnaireState$lambda$0(this.a, checkInSession);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.i
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackQuestionnaireState$lambda$1(this.a, checkInSession, partySize);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackStateConfirmation(@NotNull final CheckInSession checkInSession, @Nullable final AddWalkUpResponse addWalkUpResponse) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        this.checkInEventHelper.recordConfirmationState(checkInSession.getQuestionnaireType(), buildCheckInWrapperWithOptionals(checkInSession, addWalkUpResponse));
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.f
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackStateConfirmation$lambda$0(this.a, checkInSession);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.g
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackStateConfirmation$lambda$1(this.a, checkInSession, addWalkUpResponse);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackStateNotSoFast(@NotNull final CheckInSession checkInSession, @Nullable final String title, @Nullable final String message) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.q
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.r
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackStateNotSoFast$lambda$1(this.a, title, message, checkInSession);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackUserAlert(@NotNull CheckInSession checkInSession, @NotNull final String errorTitle, @NotNull final String errorMessage) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.u
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.v
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackUserAlert$lambda$1(this.a, errorTitle, errorMessage);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper
    public void trackViewMenuAction(@NotNull final CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        AnalyticsExtKt.invokeCorrectAnalytics(checkInSession, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.a
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackViewMenuAction$lambda$0(this.a, checkInSession);
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.analytics.l
            public final Object invoke() {
                return MixedAnalyticsHelperImpl.trackViewMenuAction$lambda$1(this.a, checkInSession);
            }
        });
    }
}
