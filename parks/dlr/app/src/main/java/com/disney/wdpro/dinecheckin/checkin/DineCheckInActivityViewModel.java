package com.disney.wdpro.dinecheckin.checkin;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.g;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.CheckInEventHelper;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.MixedAnalyticsHelper;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInActivityState;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInFlowState;
import com.disney.wdpro.dinecheckin.checkin.model.ShowErrorBannerModelWrapper;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.monitoring.partymix.DineCheckInQuestionnaireEventRecorder;
import com.disney.wdpro.dinecheckin.resources.DateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineTimeStatus;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0002\u0092\u0001\b\u0007\u0018\u0000 \u0095\u00012\u00020\u0001:\u0002\u0095\u0001B\u0083\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020#2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020#H\u0002¢\u0006\u0004\b.\u0010(J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020#H\u0002¢\u0006\u0004\b2\u0010(J\u001f\u00106\u001a\u0002052\u0006\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020)H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020#2\u0006\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020)H\u0002¢\u0006\u0004\b8\u0010-J\u000f\u00109\u001a\u00020#H\u0002¢\u0006\u0004\b9\u0010(J)\u0010<\u001a\u00020#2\u0006\u00104\u001a\u00020)2\u0006\u0010:\u001a\u00020)2\b\u0010;\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b<\u0010=J/\u0010B\u001a\u00020#2\u0006\u0010?\u001a\u00020>2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\bB\u0010CJ\u0015\u0010H\u001a\b\u0012\u0004\u0012\u00020E0DH\u0000¢\u0006\u0004\bF\u0010GJ\u0015\u0010K\u001a\u00020#2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\u00020#2\u0006\u0010M\u001a\u00020I¢\u0006\u0004\bN\u0010LJ\u0015\u0010P\u001a\u00020#2\u0006\u0010O\u001a\u00020\u0006¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020#2\u0006\u0010R\u001a\u00020E¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020)¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020#¢\u0006\u0004\bW\u0010(J\r\u0010X\u001a\u00020#¢\u0006\u0004\bX\u0010(J\r\u0010Y\u001a\u00020#¢\u0006\u0004\bY\u0010(J\r\u0010Z\u001a\u00020#¢\u0006\u0004\bZ\u0010(J\r\u0010[\u001a\u00020#¢\u0006\u0004\b[\u0010(J\r\u0010\\\u001a\u00020#¢\u0006\u0004\b\\\u0010(J\u001d\u0010]\u001a\u00020#2\u0006\u00103\u001a\u00020)2\u0006\u00104\u001a\u00020)¢\u0006\u0004\b]\u0010-J\u0015\u0010^\u001a\u00020#2\u0006\u00103\u001a\u00020)¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020#¢\u0006\u0004\b`\u0010(J\r\u0010a\u001a\u00020#¢\u0006\u0004\ba\u0010(J\r\u0010b\u001a\u00020#¢\u0006\u0004\bb\u0010(J\r\u0010c\u001a\u00020#¢\u0006\u0004\bc\u0010(J\r\u0010e\u001a\u00020d¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020)¢\u0006\u0004\bg\u0010VR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010hR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010iR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010jR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010kR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010lR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010mR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010nR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010oR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010pR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010qR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010rR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010sR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010tR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010uR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010vR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020E0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR#\u0010{\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0083\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u0096\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityNavigator;", "navigator", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;", "eventHelper", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "checkInApiManager", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "walkUpManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/facilityui/manager/n;", "syncFacilityManager", "Lyn/z;", "mealPeriodRepository", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "mixedAnalyticsHelper", "Lcom/disney/wdpro/commons/n;", "appConfiguration", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "dineWalkUpListDataStorageManager", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;", "questionnaireEventRecorder", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityNavigator;Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/facilityui/manager/n;Lyn/z;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;)V", "Lkotlin/Function0;", "", "block", "onUserIdleMaxReached", "(Lkotlin/jvm/functions/Function0;)V", "onSubmitCheckInError", "()V", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "message", "displaySubmitErrorMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "updateWalkUpReservationCache", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "buildCheckInWrapper", "()Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "navigateToCompletionDeepLink", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getCancelWalkUpErrorBannerListener", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "trackAnalyticsActionCancel", "recordSubmitBegin", EventConstantsKt.CHECK_IN_STATUS, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "recordSubmitSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ErrorType;", "errorType", "errorTypeId", "errorDescription", "recordSubmitFailure", "(Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "getActivityStateLiveData$dinecheckin_release", "()Landroidx/lifecycle/m0;", "getActivityStateLiveData", "Landroid/os/Bundle;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "savedInstanceState", "onRestoreInstanceState", "source", "restoreSession", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "state", "updateActivityState", "(Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;)V", "submitLoadingDescription", "()Ljava/lang/String;", "trackBackAction", "trackCloseAction", "onUserInteraction", "submitCheckIn", "fetchMealPeriod", "submitWalkUp", "cancelWalkUp", "viewMenu", "(Ljava/lang/String;)V", "dismissFlowFromConfirmation", "dismissFlowAndNavigateToCompletionDeepLink", "dismissFlow", "navigateToErrorFromConfirmation", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "getQuestionnaireType", "()Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "getFacilityName", "Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityNavigator;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "Lcom/disney/wdpro/dinecheckin/resources/DateTimeResourceWrapper;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lyn/z;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dinecheckin/analytics/MixedAnalyticsHelper;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "activityStateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "checkInStep", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "getCheckInStep", "()Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "setCheckInStep", "(Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;)V", "", "isFirstCallToSubmitService", "Z", "isFirstCallToCancelWalkUpService", "", "lastUserInteractionMillis", "J", "getLastUserInteractionMillis$dinecheckin_release", "()J", "setLastUserInteractionMillis$dinecheckin_release", "(J)V", "Lkotlin/Lazy;", "waitTimesIdleTimeInMinutes", "Lkotlin/Lazy;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "walkUpResponse", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "com/disney/wdpro/dinecheckin/checkin/DineCheckInActivityViewModel$onSubmitCheckInOrWalkupErrorBannerListener$1", "onSubmitCheckInOrWalkupErrorBannerListener", "Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityViewModel$onSubmitCheckInOrWalkupErrorBannerListener$1;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInActivityViewModel extends r1 {

    @NotNull
    private static final String LAST_INTERACTION_TIME_KEY = "LAST_INTERACTION_TIME_KEY";

    @NotNull
    private final SingleLiveEventMediator<CheckInActivityState> activityStateLiveData;

    @NotNull
    private final n appConfiguration;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final CheckInApiManager checkInApiManager;

    @NotNull
    private final CheckInSession checkInSession;

    @NotNull
    private CheckInFlowState checkInStep;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final DateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager;

    @NotNull
    private final CheckInEventHelper eventHelper;
    private boolean isFirstCallToCancelWalkUpService;
    private boolean isFirstCallToSubmitService;
    private long lastUserInteractionMillis;

    @NotNull
    private final z mealPeriodRepository;

    @NotNull
    private final MixedAnalyticsHelper mixedAnalyticsHelper;

    @NotNull
    private final DineCheckInActivityNavigator navigator;

    @NotNull
    private final DineCheckInActivityViewModel$onSubmitCheckInOrWalkupErrorBannerListener$1 onSubmitCheckInOrWalkupErrorBannerListener;

    @NotNull
    private final DineCheckInQuestionnaireEventRecorder questionnaireEventRecorder;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n syncFacilityManager;

    @NotNull
    private final x time;

    @NotNull
    private Lazy<Long> waitTimesIdleTimeInMinutes;

    @NotNull
    private final DiningReservationWalkUpManager walkUpManager;

    @Nullable
    private AddWalkUpResponse walkUpResponse;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$cancelWalkUp$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$cancelWalkUp$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$confirmationNumber = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineCheckInActivityViewModel.this.new AnonymousClass1(this.$facilityId, this.$confirmationNumber, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0060 A[Catch: all -> 0x0093, TryCatch #2 {all -> 0x0093, blocks: (B:24:0x0058, B:26:0x0060, B:29:0x0096), top: B:39:0x0058 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0096 A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #2 {all -> 0x0093, blocks: (B:24:0x0058, B:26:0x0060, B:29:0x0096), top: B:39:0x0058 }] */
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            Throwable th;
            DineCheckInActivityViewModel dineCheckInActivityViewModel;
            CheckInActivityState.ShowLoader showLoader;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    DiningReservationWalkUpManager diningReservationWalkUpManager = DineCheckInActivityViewModel.this.walkUpManager;
                    String str = this.$facilityId;
                    String str2 = this.$confirmationNumber;
                    String strBuildRequesterId = GeneralExtKt.buildRequesterId(DineCheckInActivityViewModel.this.appConfiguration);
                    CheckInFlowEntryPoint checkInFlowEntryPoint = CheckInFlowEntryPoint.MOBILE_APP;
                    this.label = 1;
                    anonymousClass1 = this;
                    try {
                        if (diningReservationWalkUpManager.cancelWalkUpReservation(str, str2, strBuildRequesterId, checkInFlowEntryPoint, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        if (DineCheckInActivityViewModel.this.isFirstCallToCancelWalkUpService) {
                            DineCheckInActivityViewModel.this.isFirstCallToCancelWalkUpService = false;
                            DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.ShowCancelWalkUpErrorBanner(new ShowErrorBannerModelWrapper(DineCheckInActivityViewModel.this.copyProvider.getGetGenericSubmitErrorTitle(), DineCheckInActivityViewModel.this.copyProvider.getGetGenericSubmitErrorMessage(), true, DineCheckInActivityViewModel.this.getCancelWalkUpErrorBannerListener(anonymousClass1.$facilityId, anonymousClass1.$confirmationNumber)), th));
                        } else {
                            DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.NavigateToCancelWalkUpError(th));
                        }
                        dineCheckInActivityViewModel = DineCheckInActivityViewModel.this;
                        showLoader = new CheckInActivityState.ShowLoader(false);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    anonymousClass1 = this;
                    th = th;
                    if (DineCheckInActivityViewModel.this.isFirstCallToCancelWalkUpService) {
                        DineCheckInActivityViewModel.this.isFirstCallToCancelWalkUpService = false;
                        DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.ShowCancelWalkUpErrorBanner(new ShowErrorBannerModelWrapper(DineCheckInActivityViewModel.this.copyProvider.getGetGenericSubmitErrorTitle(), DineCheckInActivityViewModel.this.copyProvider.getGetGenericSubmitErrorMessage(), true, DineCheckInActivityViewModel.this.getCancelWalkUpErrorBannerListener(anonymousClass1.$facilityId, anonymousClass1.$confirmationNumber)), th));
                    } else {
                        DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.NavigateToCancelWalkUpError(th));
                    }
                    dineCheckInActivityViewModel = DineCheckInActivityViewModel.this;
                    showLoader = new CheckInActivityState.ShowLoader(false);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                    anonymousClass1 = this;
                } catch (Throwable th4) {
                    th = th4;
                    anonymousClass1 = this;
                    try {
                        if (DineCheckInActivityViewModel.this.isFirstCallToCancelWalkUpService) {
                            DineCheckInActivityViewModel.this.isFirstCallToCancelWalkUpService = false;
                            DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.ShowCancelWalkUpErrorBanner(new ShowErrorBannerModelWrapper(DineCheckInActivityViewModel.this.copyProvider.getGetGenericSubmitErrorTitle(), DineCheckInActivityViewModel.this.copyProvider.getGetGenericSubmitErrorMessage(), true, DineCheckInActivityViewModel.this.getCancelWalkUpErrorBannerListener(anonymousClass1.$facilityId, anonymousClass1.$confirmationNumber)), th));
                        } else {
                            DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.NavigateToCancelWalkUpError(th));
                        }
                        dineCheckInActivityViewModel = DineCheckInActivityViewModel.this;
                        showLoader = new CheckInActivityState.ShowLoader(false);
                    } catch (Throwable th5) {
                        DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.ShowLoader(false));
                        throw th5;
                    }
                }
            }
            DineCheckInActivityViewModel.this.updateActivityState(CheckInActivityState.CancelWalkUpSuccess.INSTANCE);
            dineCheckInActivityViewModel = DineCheckInActivityViewModel.this;
            showLoader = new CheckInActivityState.ShowLoader(false);
            dineCheckInActivityViewModel.updateActivityState(showLoader);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$fetchMealPeriod$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$fetchMealPeriod$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00111 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00111(Continuation<? super C00111> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineCheckInActivityViewModel.this.new C00111(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Collection collection;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            g gVarB = DineCheckInActivityViewModel.this.mealPeriodRepository.b(DineCheckInActivityViewModel.this.checkInSession.getFinderItem().getId(), DineCheckInActivityViewModel.this.time.i());
            g gVar = gVarB instanceof g ? gVarB : null;
            if (gVar != null && gVar.z0() && (collection = (Collection) gVarB) != null && !collection.isEmpty()) {
                CheckInSession checkInSession = DineCheckInActivityViewModel.this.checkInSession;
                String mealType = ((MealPeriod) gVarB.get(0)).getMealType();
                Intrinsics.checkNotNullExpressionValue(mealType, "getMealType(...)");
                checkInSession.setMealPeriod(mealType);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$submitCheckIn$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$submitCheckIn$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00131 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00131(Continuation<? super C00131> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineCheckInActivityViewModel.this.new C00131(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            DineCheckInActivityViewModel dineCheckInActivityViewModel;
            CheckInActivityState.ShowLoader showLoader;
            i0 i0Var;
            List errors;
            i0.a aVar;
            Object objSubmitCheckIn;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String typeId = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CheckInApiManager checkInApiManager = DineCheckInActivityViewModel.this.checkInApiManager;
                    SubmitCheckInRequest submitCheckInRequestBuildSubmitCheckInRequest = DineCheckInActivityViewModel.this.checkInSession.buildSubmitCheckInRequest(com.disney.wdpro.fnb.commons.util.a.a(DineCheckInActivityViewModel.this.authenticationManager));
                    this.label = 1;
                    objSubmitCheckIn = checkInApiManager.submitCheckIn(submitCheckInRequestBuildSubmitCheckInRequest, this);
                    if (objSubmitCheckIn == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objSubmitCheckIn = obj;
                }
                SubmitCheckInResponse submitCheckInResponse = (SubmitCheckInResponse) objSubmitCheckIn;
                DineCheckInActivityViewModel dineCheckInActivityViewModel2 = DineCheckInActivityViewModel.this;
                dineCheckInActivityViewModel2.recordSubmitSuccess(dineCheckInActivityViewModel2.checkInSession.getConfirmationId(), submitCheckInResponse.getCheckinReservationStatus(), submitCheckInResponse.getCheckinReservationNumber());
                CheckInEventHelper.CheckInEventWrapper checkInEventWrapperBuildCheckInWrapper = DineCheckInActivityViewModel.this.buildCheckInWrapper();
                checkInEventWrapperBuildCheckInWrapper.setOptionals(new CheckInEventHelper.CheckInOptionals(null, null, null, null, null, null, null, null, null, Boxing.boxDouble((System.currentTimeMillis() - DineCheckInActivityViewModel.this.checkInSession.getStartTimeForCheckInFlow()) / 1000.0d), Boxing.boxBoolean(DineCheckInActivityViewModel.this.checkInSession.isPhoneIncluded()), null, null, null, 14847, null));
                CheckInEventHelper.recordSummarySubmitAction$default(DineCheckInActivityViewModel.this.eventHelper, checkInEventWrapperBuildCheckInWrapper, false, 2, null);
                DineCheckInActivityViewModel.this.eventHelper.recordTimeToCheckInAction(checkInEventWrapperBuildCheckInWrapper);
                DineCheckInActivityNavigator.navigateToConfirmation$default(DineCheckInActivityViewModel.this.navigator, null, 1, null);
                dineCheckInActivityViewModel = DineCheckInActivityViewModel.this;
                showLoader = new CheckInActivityState.ShowLoader(false);
            } catch (Throwable th) {
                try {
                    j0 j0Var = th instanceof j0 ? th : null;
                    if (j0Var != null && (i0Var = (i0) j0Var.getServiceError()) != null && (errors = i0Var.getErrors()) != null && (aVar = (i0.a) CollectionsKt.first(errors)) != null) {
                        typeId = aVar.getTypeId();
                    }
                    DineCheckInActivityViewModel.this.recordSubmitFailure(DineCheckInQuestionnaireEventRecorder.ErrorType.SubmitCheckIn, typeId, com.disney.wdpro.fnb.commons.util.z.a(th));
                    DineCheckInActivityViewModel.this.onSubmitCheckInError();
                    dineCheckInActivityViewModel = DineCheckInActivityViewModel.this;
                    showLoader = new CheckInActivityState.ShowLoader(false);
                } catch (Throwable th2) {
                    DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.ShowLoader(false));
                    throw th2;
                }
            }
            dineCheckInActivityViewModel.updateActivityState(showLoader);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$submitWalkUp$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$submitWalkUp$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00141 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C00141(Continuation<? super C00141> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineCheckInActivityViewModel.this.new C00141(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            DineCheckInActivityViewModel dineCheckInActivityViewModel;
            CheckInActivityState.ShowLoader showLoader;
            i0 i0Var;
            List errors;
            i0.a aVar;
            DineCheckInActivityViewModel dineCheckInActivityViewModel2;
            DineTimeStatus reservationStatus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String typeId = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DineCheckInActivityViewModel dineCheckInActivityViewModel3 = DineCheckInActivityViewModel.this;
                    DiningReservationWalkUpManager diningReservationWalkUpManager = dineCheckInActivityViewModel3.walkUpManager;
                    SubmitCheckInRequest submitCheckInRequestBuildSubmitCheckInRequest = DineCheckInActivityViewModel.this.checkInSession.buildSubmitCheckInRequest(com.disney.wdpro.fnb.commons.util.a.a(DineCheckInActivityViewModel.this.authenticationManager));
                    this.L$0 = dineCheckInActivityViewModel3;
                    this.label = 1;
                    Object objAddWalkUp = diningReservationWalkUpManager.addWalkUp(submitCheckInRequestBuildSubmitCheckInRequest, this);
                    if (objAddWalkUp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dineCheckInActivityViewModel2 = dineCheckInActivityViewModel3;
                    obj = objAddWalkUp;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dineCheckInActivityViewModel2 = (DineCheckInActivityViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                dineCheckInActivityViewModel2.walkUpResponse = (AddWalkUpResponse) obj;
                if (DineCheckInActivityViewModel.this.walkUpResponse != null) {
                    DineCheckInActivityViewModel.this.navigator.navigateToConfirmation(DineCheckInActivityViewModel.this.walkUpResponse);
                    DineCheckInActivityViewModel.this.updateWalkUpReservationCache();
                    DineCheckInActivityViewModel dineCheckInActivityViewModel4 = DineCheckInActivityViewModel.this;
                    AddWalkUpResponse addWalkUpResponse = dineCheckInActivityViewModel4.walkUpResponse;
                    String confirmationNumber = addWalkUpResponse != null ? addWalkUpResponse.getConfirmationNumber() : null;
                    String str = "";
                    if (confirmationNumber == null) {
                        confirmationNumber = "";
                    }
                    AddWalkUpResponse addWalkUpResponse2 = DineCheckInActivityViewModel.this.walkUpResponse;
                    String strName = (addWalkUpResponse2 == null || (reservationStatus = addWalkUpResponse2.getReservationStatus()) == null) ? null : reservationStatus.name();
                    if (strName != null) {
                        str = strName;
                    }
                    AddWalkUpResponse addWalkUpResponse3 = DineCheckInActivityViewModel.this.walkUpResponse;
                    dineCheckInActivityViewModel4.recordSubmitSuccess(confirmationNumber, str, addWalkUpResponse3 != null ? addWalkUpResponse3.getReservationId() : null);
                } else {
                    DineCheckInActivityNavigator.navigateToErrorFromQuestionnaire$default(DineCheckInActivityViewModel.this.navigator, null, null, 3, null);
                    DineCheckInActivityViewModel.recordSubmitFailure$default(DineCheckInActivityViewModel.this, DineCheckInQuestionnaireEventRecorder.ErrorType.Unknown, null, null, 6, null);
                }
                dineCheckInActivityViewModel = DineCheckInActivityViewModel.this;
                showLoader = new CheckInActivityState.ShowLoader(false);
            } catch (Throwable th) {
                try {
                    j0 j0Var = th instanceof j0 ? th : null;
                    if (j0Var != null && (i0Var = (i0) j0Var.getServiceError()) != null && (errors = i0Var.getErrors()) != null && (aVar = (i0.a) CollectionsKt.first(errors)) != null) {
                        typeId = aVar.getTypeId();
                    }
                    DineCheckInActivityViewModel.this.recordSubmitFailure(DineCheckInQuestionnaireEventRecorder.ErrorType.SubmitWalkUp, typeId, com.disney.wdpro.fnb.commons.util.z.a(th));
                    if (!DineCheckInActivityViewModel.this.isFirstCallToSubmitService) {
                        String getGenericSubmitErrorTitle = DineCheckInActivityViewModel.this.copyProvider.getGetGenericSubmitErrorTitle();
                        String getGenericSubmitErrorMessage = DineCheckInActivityViewModel.this.copyProvider.getGetGenericSubmitErrorMessage();
                        DineCheckInActivityViewModel.this.mixedAnalyticsHelper.trackStateNotSoFast(DineCheckInActivityViewModel.this.checkInSession, getGenericSubmitErrorTitle, getGenericSubmitErrorMessage);
                        DineCheckInActivityViewModel.this.navigator.navigateToErrorFromQuestionnaire(getGenericSubmitErrorTitle, getGenericSubmitErrorMessage);
                    } else if (Intrinsics.areEqual(typeId, "WAIT_TIMES_CAPACITY_ERROR")) {
                        DineCheckInActivityViewModel dineCheckInActivityViewModel5 = DineCheckInActivityViewModel.this;
                        dineCheckInActivityViewModel5.displaySubmitErrorMessage(dineCheckInActivityViewModel5.copyProvider.getWalkUpErrorCapacityErrorTitle(), DineCheckInActivityViewModel.this.copyProvider.getWalkUpErrorCapacityErrorMessage());
                    } else if (Intrinsics.areEqual(typeId, "WAIT_TIMES_LOCATION_CLOSED")) {
                        DineCheckInActivityViewModel dineCheckInActivityViewModel6 = DineCheckInActivityViewModel.this;
                        dineCheckInActivityViewModel6.displaySubmitErrorMessage(dineCheckInActivityViewModel6.copyProvider.getGetLocationClosedSubmitErrorTitle(), DineCheckInActivityViewModel.this.copyProvider.getGetLocationClosedSubmitErrorMessage());
                    } else {
                        DineCheckInActivityViewModel.this.isFirstCallToSubmitService = false;
                        String checkInErrorTitle = DineCheckInActivityViewModel.this.copyProvider.getCheckInErrorTitle();
                        String checkInErrorMessage = DineCheckInActivityViewModel.this.copyProvider.getCheckInErrorMessage();
                        DineCheckInActivityViewModel.this.mixedAnalyticsHelper.trackUserAlert(DineCheckInActivityViewModel.this.checkInSession, checkInErrorTitle, checkInErrorMessage);
                        DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.ShowErrorBanner(new ShowErrorBannerModelWrapper(checkInErrorTitle, checkInErrorMessage, true, DineCheckInActivityViewModel.this.onSubmitCheckInOrWalkupErrorBannerListener)));
                    }
                    dineCheckInActivityViewModel = DineCheckInActivityViewModel.this;
                    showLoader = new CheckInActivityState.ShowLoader(false);
                } catch (Throwable th2) {
                    DineCheckInActivityViewModel.this.updateActivityState(new CheckInActivityState.ShowLoader(false));
                    throw th2;
                }
            }
            dineCheckInActivityViewModel.updateActivityState(showLoader);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$trackAnalyticsActionCancel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$trackAnalyticsActionCancel$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {396}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00151 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00151(String str, String str2, Continuation<? super C00151> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$confirmationNumber = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineCheckInActivityViewModel.this.new C00151(this.$facilityId, this.$confirmationNumber, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Facility facility;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DiningReservationWalkUpManager diningReservationWalkUpManager = DineCheckInActivityViewModel.this.walkUpManager;
                    String strA = com.disney.wdpro.fnb.commons.util.a.a(DineCheckInActivityViewModel.this.authenticationManager);
                    Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                    this.label = 1;
                    obj = diningReservationWalkUpManager.getWalkUpReservations(strA, boolBoxBoolean, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WalkUpReservationsResponse walkUpReservationsResponse = (WalkUpReservationsResponse) obj;
                com.disney.wdpro.facilityui.manager.n.e eVarJ = DineCheckInActivityViewModel.this.syncFacilityManager.j(this.$facilityId);
                List<MealPeriod> listEmptyList = CollectionsKt.emptyList();
                if (eVarJ.isSuccess()) {
                    facility = (Facility) eVarJ.getPayload();
                    listEmptyList = DineCheckInActivityViewModel.this.mealPeriodRepository.b(this.$facilityId, DineCheckInActivityViewModel.this.time.i());
                    Intrinsics.checkNotNullExpressionValue(listEmptyList, "findByFacilityIdAndDateTime(...)");
                } else {
                    facility = null;
                }
                DineCheckInActivityViewModel.this.mixedAnalyticsHelper.trackCancelAction(facility, listEmptyList, this.$confirmationNumber, walkUpReservationsResponse);
            } catch (Throwable unused) {
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$updateWalkUpReservationCache$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$updateWalkUpReservationCache$1", f = "DineCheckInActivityViewModel.kt", i = {0, 1, 2, 2}, l = {279, 280, 281}, m = "invokeSuspend", n = {CheckInServiceConstantsKt.PROPERTY_SWID, CheckInServiceConstantsKt.PROPERTY_SWID, CheckInServiceConstantsKt.PROPERTY_SWID, "walkUpReservations"}, s = {"L$0", "L$0", "L$0", "L$1"}, v = 1)
    static final class C00161 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C00161(Continuation<? super C00161> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineCheckInActivityViewModel.this.new C00161(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
        
            if (r3.writeList(r4, r1, r6) == r0) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String strA = com.disney.wdpro.fnb.commons.util.a.a(DineCheckInActivityViewModel.this.authenticationManager);
                    DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager = DineCheckInActivityViewModel.this.dineWalkUpListDataStorageManager;
                    this.L$0 = strA;
                    this.label = 1;
                    if (dineWalkUpListDataStorageManager.deleteData(strA, this) != coroutine_suspended) {
                        str = strA;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    WalkUpReservationsResponse walkUpReservationsResponse = (WalkUpReservationsResponse) obj;
                    DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager2 = DineCheckInActivityViewModel.this.dineWalkUpListDataStorageManager;
                    ArrayList<Reservation> reservations = walkUpReservationsResponse.getReservations();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                    this.label = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                DiningReservationWalkUpManager diningReservationWalkUpManager = DineCheckInActivityViewModel.this.walkUpManager;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.L$0 = str;
                this.label = 2;
                obj = diningReservationWalkUpManager.getWalkUpReservations(str, boolBoxBoolean, this);
                if (obj != coroutine_suspended) {
                    WalkUpReservationsResponse walkUpReservationsResponse2 = (WalkUpReservationsResponse) obj;
                    DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager3 = DineCheckInActivityViewModel.this.dineWalkUpListDataStorageManager;
                    ArrayList<Reservation> reservations2 = walkUpReservationsResponse2.getReservations();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse2);
                    this.label = 3;
                }
                return coroutine_suspended;
            } catch (Throwable unused) {
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$onSubmitCheckInOrWalkupErrorBannerListener$1] */
    @Inject
    public DineCheckInActivityViewModel(@NotNull DineCheckInActivityNavigator dineCheckInActivityNavigator, @NotNull CheckInEventHelper checkInEventHelper, @NotNull CheckInSession checkInSession, @NotNull CheckInApiManager checkInApiManager, @NotNull DateTimeResourceWrapper dateTimeResourceWrapper, @NotNull DiningReservationWalkUpManager diningReservationWalkUpManager, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @Named(CheckInConstantsKt.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull z zVar, @NotNull x xVar, @NotNull MixedAnalyticsHelper mixedAnalyticsHelper, @NotNull n nVar2, @NotNull DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, @NotNull DineCheckInQuestionnaireEventRecorder dineCheckInQuestionnaireEventRecorder, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider) {
        Intrinsics.checkNotNullParameter(dineCheckInActivityNavigator, "navigator");
        Intrinsics.checkNotNullParameter(checkInEventHelper, "eventHelper");
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(checkInApiManager, "checkInApiManager");
        Intrinsics.checkNotNullParameter(dateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(diningReservationWalkUpManager, "walkUpManager");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(nVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(zVar, "mealPeriodRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mixedAnalyticsHelper, "mixedAnalyticsHelper");
        Intrinsics.checkNotNullParameter(nVar2, "appConfiguration");
        Intrinsics.checkNotNullParameter(dineWalkUpListDataStorageManager, "dineWalkUpListDataStorageManager");
        Intrinsics.checkNotNullParameter(dineCheckInQuestionnaireEventRecorder, "questionnaireEventRecorder");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        this.navigator = dineCheckInActivityNavigator;
        this.eventHelper = checkInEventHelper;
        this.checkInSession = checkInSession;
        this.checkInApiManager = checkInApiManager;
        this.dateTimeResourceWrapper = dateTimeResourceWrapper;
        this.walkUpManager = diningReservationWalkUpManager;
        this.authenticationManager = fVar;
        this.syncFacilityManager = nVar;
        this.mealPeriodRepository = zVar;
        this.time = xVar;
        this.mixedAnalyticsHelper = mixedAnalyticsHelper;
        this.appConfiguration = nVar2;
        this.dineWalkUpListDataStorageManager = dineWalkUpListDataStorageManager;
        this.questionnaireEventRecorder = dineCheckInQuestionnaireEventRecorder;
        this.copyProvider = dineCheckInCopyProvider;
        this.activityStateLiveData = new SingleLiveEventMediator<>();
        this.checkInStep = CheckInFlowState.Questionnaire.INSTANCE;
        this.isFirstCallToSubmitService = true;
        this.isFirstCallToCancelWalkUpService = true;
        this.lastUserInteractionMillis = dateTimeResourceWrapper.getSystemCurrentTimeMillis();
        this.waitTimesIdleTimeInMinutes = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.checkin.f
            public final Object invoke() {
                return Long.valueOf(DineCheckInActivityViewModel.waitTimesIdleTimeInMinutes$lambda$0(this.a));
            }
        });
        this.onSubmitCheckInOrWalkupErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$onSubmitCheckInOrWalkupErrorBannerListener$1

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

            public void onErrorBannerDismiss(String tag) {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public void onErrorBannerRetry(String tag) throws NoWhenBranchMatchedException {
                this.this$0.eventHelper.recordBannerRefreshAction(this.this$0.buildCheckInWrapper());
                int i = WhenMappings.$EnumSwitchMapping$0[this.this$0.checkInSession.getQuestionnaireType().ordinal()];
                if (i == 1) {
                    this.this$0.submitCheckIn();
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.this$0.submitWalkUp();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckInEventHelper.CheckInEventWrapper buildCheckInWrapper() {
        String name = this.checkInSession.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new CheckInEventHelper.CheckInEventWrapper(name, this.checkInSession.getConversationId(), y.e(this.checkInSession.getFinderItem().getId()), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displaySubmitErrorMessage(String title, String message) {
        this.mixedAnalyticsHelper.trackStateNotSoFast(this.checkInSession, title, message);
        this.navigator.navigateToErrorFromQuestionnaire(title, message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ErrorBannerFragment.d getCancelWalkUpErrorBannerListener(final String facilityId, final String confirmationNumber) {
        return new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel.getCancelWalkUpErrorBannerListener.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                DineCheckInActivityViewModel.this.cancelWalkUp(facilityId, confirmationNumber);
            }
        };
    }

    private final void navigateToCompletionDeepLink() {
        String completionDeepLink = this.checkInSession.getCompletionDeepLink();
        if (completionDeepLink == null || completionDeepLink.length() == 0) {
            return;
        }
        this.navigator.navigateToCompletionDeepLink(completionDeepLink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSubmitCheckInError() {
        if (!this.isFirstCallToSubmitService) {
            this.eventHelper.recordSomethingWrongState(buildCheckInWrapper());
            this.navigator.navigateToErrorFromQuestionnaire(this.copyProvider.getCheckInErrorTitle(), this.copyProvider.getCheckInErrorMessage());
        } else {
            this.isFirstCallToSubmitService = false;
            this.eventHelper.recordSomethingWrongBannerState(buildCheckInWrapper());
            updateActivityState(new CheckInActivityState.ShowErrorBanner(new ShowErrorBannerModelWrapper(this.copyProvider.getCheckInErrorTitle(), this.copyProvider.getCheckInErrorMessage(), true, this.onSubmitCheckInOrWalkupErrorBannerListener)));
        }
    }

    private final void onUserIdleMaxReached(Function0<Unit> block) {
        long j = this.lastUserInteractionMillis;
        long systemCurrentTimeMillis = this.dateTimeResourceWrapper.getSystemCurrentTimeMillis();
        if (systemCurrentTimeMillis - j >= ((Number) this.waitTimesIdleTimeInMinutes.getValue()).longValue()) {
            block.invoke();
        } else {
            this.lastUserInteractionMillis = systemCurrentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUserInteraction$lambda$0(DineCheckInActivityViewModel dineCheckInActivityViewModel) {
        dineCheckInActivityViewModel.activityStateLiveData.setValue(CheckInActivityState.UserIdleTimeout.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void recordSubmitBegin() {
        this.questionnaireEventRecorder.submitForm(new DineCheckInQuestionnaireEventRecorder.SubmitForm.Begin(null, null, this.checkInSession.getFacilityId(), Integer.valueOf(this.checkInSession.getCurrentPartySize()), this.checkInSession.getQuestionnaireType().name(), Boolean.valueOf(this.checkInSession.isPhoneIncluded()), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordSubmitFailure(DineCheckInQuestionnaireEventRecorder.ErrorType errorType, String errorTypeId, String errorDescription) {
        DineCheckInQuestionnaireEventRecorder dineCheckInQuestionnaireEventRecorder = this.questionnaireEventRecorder;
        String facilityId = this.checkInSession.getFacilityId();
        int currentPartySize = this.checkInSession.getCurrentPartySize();
        dineCheckInQuestionnaireEventRecorder.submitForm(new DineCheckInQuestionnaireEventRecorder.SubmitForm.Failure(null, null, errorType, errorDescription, facilityId, Integer.valueOf(currentPartySize), this.checkInSession.getQuestionnaireType().name(), this.checkInSession.isPhoneIncluded(), errorTypeId, 3, null));
    }

    static /* synthetic */ void recordSubmitFailure$default(DineCheckInActivityViewModel dineCheckInActivityViewModel, DineCheckInQuestionnaireEventRecorder.ErrorType errorType, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        dineCheckInActivityViewModel.recordSubmitFailure(errorType, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordSubmitSuccess(String confirmationNumber, String status, String reservationId) {
        DineCheckInQuestionnaireEventRecorder dineCheckInQuestionnaireEventRecorder = this.questionnaireEventRecorder;
        String facilityId = this.checkInSession.getFacilityId();
        int currentPartySize = this.checkInSession.getCurrentPartySize();
        dineCheckInQuestionnaireEventRecorder.submitForm(new DineCheckInQuestionnaireEventRecorder.SubmitForm.Success(null, null, facilityId, Integer.valueOf(currentPartySize), this.checkInSession.getQuestionnaireType().name(), this.checkInSession.isPhoneIncluded(), status, confirmationNumber, reservationId, 3, null));
    }

    private final void trackAnalyticsActionCancel(String facilityId, String confirmationNumber) {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00151(facilityId, confirmationNumber, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateWalkUpReservationCache() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00161(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long waitTimesIdleTimeInMinutes$lambda$0(DineCheckInActivityViewModel dineCheckInActivityViewModel) {
        return x.N(dineCheckInActivityViewModel.checkInSession.getLocationSettingsResponse().getWaitTimesIdleTimeInMinutes());
    }

    public final void cancelWalkUp(@NotNull String facilityId, @NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        updateActivityState(new CheckInActivityState.ShowLoader(true));
        trackAnalyticsActionCancel(StringExtKt.addEntityType(facilityId, Facility.FacilityDataType.DINING), confirmationNumber);
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(facilityId, confirmationNumber, null), 3, (Object) null);
    }

    public final void dismissFlow() {
        this.checkInSession.clear();
        this.navigator.dismissFlow(getQuestionnaireType());
    }

    public final void dismissFlowAndNavigateToCompletionDeepLink() {
        dismissFlow();
        navigateToCompletionDeepLink();
    }

    public final void dismissFlowFromConfirmation() {
        this.checkInSession.clear();
        this.mixedAnalyticsHelper.trackDoneAction(this.checkInSession, this.walkUpResponse);
        dismissFlowAndNavigateToCompletionDeepLink();
    }

    public final void fetchMealPeriod() {
        i.d(s1.a(this), g1.b(), (r0) null, new C00111(null), 2, (Object) null);
    }

    @NotNull
    public final m0<CheckInActivityState> getActivityStateLiveData$dinecheckin_release() {
        return this.activityStateLiveData;
    }

    @NotNull
    public final CheckInFlowState getCheckInStep() {
        return this.checkInStep;
    }

    @NotNull
    public final String getFacilityName() {
        return this.checkInSession.getFacilityName();
    }

    /* JADX INFO: renamed from: getLastUserInteractionMillis$dinecheckin_release, reason: from getter */
    public final long getLastUserInteractionMillis() {
        return this.lastUserInteractionMillis;
    }

    @NotNull
    public final QuestionnaireType getQuestionnaireType() {
        return this.checkInSession.getQuestionnaireType();
    }

    public final void navigateToErrorFromConfirmation() {
        this.navigator.navigateToErrorFromConfirmation();
    }

    public final void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        this.lastUserInteractionMillis = savedInstanceState.getLong(LAST_INTERACTION_TIME_KEY);
    }

    public final void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putLong(LAST_INTERACTION_TIME_KEY, this.lastUserInteractionMillis);
    }

    public final void onUserInteraction() {
        onUserIdleMaxReached(new Function0() { // from class: com.disney.wdpro.dinecheckin.checkin.e
            public final Object invoke() {
                return DineCheckInActivityViewModel.onUserInteraction$lambda$0(this.a);
            }
        });
    }

    public final void restoreSession(@NotNull CheckInSession source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.checkInSession.copySession(source);
    }

    public final void setCheckInStep(@NotNull CheckInFlowState checkInFlowState) {
        Intrinsics.checkNotNullParameter(checkInFlowState, "<set-?>");
        this.checkInStep = checkInFlowState;
    }

    public final void setLastUserInteractionMillis$dinecheckin_release(long j) {
        this.lastUserInteractionMillis = j;
    }

    public final void submitCheckIn() {
        this.copyProvider.setLocationSettings(this.checkInSession.getLocationSettingsResponse());
        updateActivityState(new CheckInActivityState.ShowLoader(true));
        recordSubmitBegin();
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00131(null), 3, (Object) null);
    }

    @NotNull
    public final String submitLoadingDescription() {
        return this.copyProvider.getCheckInLoadingText();
    }

    public final void submitWalkUp() {
        updateActivityState(new CheckInActivityState.ShowLoader(true));
        recordSubmitBegin();
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00141(null), 3, (Object) null);
    }

    public final void trackBackAction() {
        this.mixedAnalyticsHelper.trackBackAction(this.checkInSession);
    }

    public final void trackCloseAction() {
        this.mixedAnalyticsHelper.trackCloseAction(this.checkInSession);
    }

    public final void updateActivityState(@NotNull CheckInActivityState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.activityStateLiveData.setValue(state);
    }

    public final void viewMenu(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        this.mixedAnalyticsHelper.trackViewMenuAction(this.checkInSession);
        dismissFlow();
        this.navigator.navigateToMenu(facilityId);
    }
}
