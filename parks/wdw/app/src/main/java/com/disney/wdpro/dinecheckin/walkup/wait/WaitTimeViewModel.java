package com.disney.wdpro.dinecheckin.walkup.wait;

import android.location.Location;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.monitor.FinderExtKt;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.commons.monitor.LiveDataExtKt;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.da.BoldTextViewBinder;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireBackgroundGradientType;
import com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.common.use_cases.model.WalkUpWaitTimeText;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LoaderViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA;
import com.disney.wdpro.dinecheckin.dine.adapter.model.LocationServicesRecyclerModel;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorder;
import com.disney.wdpro.dinecheckin.service.manager.DineWalkUpListDataStorageManager;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.services.checkin.ext.UrlBuilderExtensionKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineServerError;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import com.disney.wdpro.dinecheckin.services.walkup.model.LocationWaitTime;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import com.disney.wdpro.dinecheckin.walkup.WaiTimeHeaderNavigator;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator;
import com.disney.wdpro.dinecheckin.walkup.use_cases.AllowToJoinTheWalkUpListUseCase;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.ConflictWalkUpCardViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.DineLineDividerViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.EstimatedWaitTimeViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeContinueCtaViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeGenericErrorDA;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeHeaderViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimePartySizeViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WalkUpErrorViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.model.ConflictWalkUpModelWrapper;
import com.disney.wdpro.dinecheckin.walkup.wait.model.WaitTimeCtaState;
import com.disney.wdpro.dinecheckin.walkup.wait.model.WaitTimeFragmentModelWrapper;
import com.disney.wdpro.dinecheckin.walkup.wait.model.WaitTimeFragmentState;
import com.disney.wdpro.dinecheckin.walkup.wait.use_cases.WaitTimeUseCases;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Profile;
import gp.v;
import gp.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.w;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B«\u0001\b\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106J\u001a\u00108\u001a\u0002042\b\b\u0002\u00107\u001a\u000202H\u0082@¢\u0006\u0004\b8\u00109J\u0018\u0010<\u001a\u0002042\u0006\u0010;\u001a\u00020:H\u0082@¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u0002022\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010E\u001a\u0002042\u0006\u0010C\u001a\u00020B2\b\b\u0002\u0010D\u001a\u000202H\u0002¢\u0006\u0004\bE\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bG\u0010HJ\u0018\u0010J\u001a\u0002042\u0006\u0010I\u001a\u00020BH\u0082@¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u000204H\u0002¢\u0006\u0004\bL\u0010MJ\u0018\u0010O\u001a\u0002042\u0006\u0010N\u001a\u00020:H\u0082@¢\u0006\u0004\bO\u0010=J\u000f\u0010P\u001a\u000204H\u0002¢\u0006\u0004\bP\u0010MJ*\u0010U\u001a\u0002042\u0018\b\u0001\u0010T\u001a\u0012\u0012\u0004\u0012\u00020R0Qj\b\u0012\u0004\u0012\u00020R`SH\u0082@¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u000204H\u0082@¢\u0006\u0004\bW\u0010XJ(\u0010Z\u001a\u0002042\u0016\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020R0Qj\b\u0012\u0004\u0012\u00020R`SH\u0082@¢\u0006\u0004\bZ\u0010VJ\u0010\u0010[\u001a\u000204H\u0082@¢\u0006\u0004\b[\u0010XJ \u0010_\u001a\u0002042\u0006\u0010]\u001a\u00020\\2\u0006\u0010^\u001a\u00020\\H\u0082@¢\u0006\u0004\b_\u0010`J$\u0010c\u001a\u0002042\b\u0010a\u001a\u0004\u0018\u00010\\2\b\u0010b\u001a\u0004\u0018\u00010\\H\u0082@¢\u0006\u0004\bc\u0010`J\u0010\u0010d\u001a\u000204H\u0082@¢\u0006\u0004\bd\u0010XJ \u0010e\u001a\u0002042\u0006\u0010]\u001a\u00020\\2\u0006\u0010^\u001a\u00020\\H\u0082@¢\u0006\u0004\be\u0010`J\u0010\u0010f\u001a\u000204H\u0082@¢\u0006\u0004\bf\u0010XJ\u000f\u0010g\u001a\u000204H\u0002¢\u0006\u0004\bg\u0010MJ\u0019\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010h\u001a\u00020\\H\u0002¢\u0006\u0004\bj\u0010kJ\u0010\u0010l\u001a\u000204H\u0082@¢\u0006\u0004\bl\u0010XJ\u0018\u0010n\u001a\u0002042\u0006\u0010m\u001a\u00020iH\u0082@¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u0002042\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u0002042\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\br\u0010qJ\u000f\u0010s\u001a\u000204H\u0002¢\u0006\u0004\bs\u0010MJ\u000f\u0010t\u001a\u000204H\u0002¢\u0006\u0004\bt\u0010MJ\u0018\u0010u\u001a\u0002042\u0006\u0010m\u001a\u00020iH\u0082@¢\u0006\u0004\bu\u0010oJ\u000f\u0010v\u001a\u000202H\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010|\u001a\u00020{H\u0002¢\u0006\u0004\b|\u0010}J\u001b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0006\u0010\u007f\u001a\u00020~H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0014\u0010\u0083\u0001\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0011\u0010\u0085\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u0085\u0001\u0010MJ\u0011\u0010\u0086\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u0086\u0001\u0010MJ2\u0010\u008b\u0001\u001a\u0002042\b\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u000b\b\u0002\u0010\u0089\u0001\u001a\u0004\u0018\u00010\\2\u0007\u0010\u008a\u0001\u001a\u00020\\H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u008d\u0001\u0010MJ\u0011\u0010\u008e\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u008e\u0001\u0010MJ'\u0010\u008f\u0001\u001a\u0002042\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\\2\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0011\u0010\u0091\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u0091\u0001\u0010MJ\u0011\u0010\u0092\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u0092\u0001\u0010MJ\u0011\u0010\u0093\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u0093\u0001\u0010MJ\u001a\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0094\u0001H\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001a\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0094\u0001H\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u0097\u0001J6\u0010\u009e\u0001\u001a\u0002042\u0006\u0010h\u001a\u00020\\2\u0006\u0010C\u001a\u00020B2\u0007\u0010\u009c\u0001\u001a\u0002022\u000b\b\u0002\u0010\u009d\u0001\u001a\u0004\u0018\u00010\\¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001c\u0010¢\u0001\u001a\u0002042\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u000204H\u0016¢\u0006\u0005\b¤\u0001\u0010MJ\u0011\u0010¥\u0001\u001a\u000204H\u0016¢\u0006\u0005\b¥\u0001\u0010MJ\u001a\u0010§\u0001\u001a\u0002042\u0007\u0010¦\u0001\u001a\u00020BH\u0016¢\u0006\u0005\b§\u0001\u0010qJ\u001a\u0010¨\u0001\u001a\u0002042\u0007\u0010¦\u0001\u001a\u00020BH\u0016¢\u0006\u0005\b¨\u0001\u0010qJ\u0011\u0010©\u0001\u001a\u000204H\u0016¢\u0006\u0005\b©\u0001\u0010MJ\u0011\u0010ª\u0001\u001a\u000204H\u0016¢\u0006\u0005\bª\u0001\u0010MJ\u0011\u0010«\u0001\u001a\u000204H\u0016¢\u0006\u0005\b«\u0001\u0010MJ\u000f\u0010¬\u0001\u001a\u000204¢\u0006\u0005\b¬\u0001\u0010MJ\u000f\u0010\u00ad\u0001\u001a\u000204¢\u0006\u0005\b\u00ad\u0001\u0010MJ\u000f\u0010®\u0001\u001a\u000204¢\u0006\u0005\b®\u0001\u0010MJ\u000f\u0010¯\u0001\u001a\u000204¢\u0006\u0005\b¯\u0001\u0010MR\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010°\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010±\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010²\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010³\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010´\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010µ\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010¶\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010·\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010¸\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010¹\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010º\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010»\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010¼\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010½\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010¾\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010¿\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010À\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010Á\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010Â\u0001R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010Ã\u0001R'\u0010Å\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010Ä\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\b\u0096\u0001\u0010Ç\u0001R'\u0010È\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010Ä\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÈ\u0001\u0010Æ\u0001\u001a\u0006\bÉ\u0001\u0010Ç\u0001R\u0017\u0010h\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bh\u0010Ê\u0001R\u0019\u0010m\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bm\u0010Ë\u0001R\u001c\u0010Í\u0001\u001a\u0005\u0018\u00010Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001c\u0010Ð\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001b\u0010Ô\u0001\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Ë\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\"\u0010Ù\u0001\u001a\u000b\u0012\u0004\u0012\u00020\\\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u001c\u0010Ü\u0001\u001a\u0005\u0018\u00010Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001f\u0010à\u0001\u001a\n\u0012\u0005\u0012\u00030ß\u00010Þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0017\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010â\u0001R7\u0010å\u0001\u001a \u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020>0ã\u0001j\u000f\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020>`ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001b\u0010ç\u0001\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001b\u0010é\u0001\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010è\u0001R\u0019\u0010\u009c\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010ê\u0001R\u0019\u0010ë\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ê\u0001R\u001b\u0010\u009d\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010Ê\u0001R\u001c\u0010í\u0001\u001a\u0005\u0018\u00010ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001¨\u0006ï\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Actions;", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$Listener;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Actions;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Actions;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Actions;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA$ActionListener;", "Lcom/disney/wdpro/facilityui/manager/p;", "syncFacilityManager", "Lcom/disney/wdpro/dinecheckin/walkup/WaiTimeHeaderNavigator;", "navigator", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;", "walkUpListActivityNavigator", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "diningReservationWalkUpManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "walkUpAnalyticsHelper", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/commons/n;", "appConfiguration", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "walkUpListDataStorageManager", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "dispatcherProvider", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dineCheckInConfiguration", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder;", "dineCheckInWaitTimesEventRecorder", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "eventRecordercopyProvider", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "geolocationEventRecorder", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/walkup/wait/use_cases/WaitTimeUseCases;", "waitTimeUseCases", "<init>", "(Lcom/disney/wdpro/facilityui/manager/p;Lcom/disney/wdpro/dinecheckin/walkup/WaiTimeHeaderNavigator;Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder;Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/walkup/wait/use_cases/WaitTimeUseCases;)V", "", "locationPermissionGranted", "", "validateLocationPermission", "(Z)V", "partySizeChanged", "validateDynamicGeofenceAvailability", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "throwable", "handleLocationSettingsError", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "waitTime", "isValidWaitTime", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;)Z", "", "partySize", "isFirstTime", "filterWaitTime", "(IZ)V", "filterMinWaitTime", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "waitTimesIdleTimeInMinutes", "setIdleTimeLimit", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateLocationAcceptingWalkUps", "()V", ResortConfigurationModel.ERROR_KEY, "handleLocationAcceptingWalkUpError", "checkConflictingReservations", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "Lkotlin/collections/ArrayList;", CheckInServiceConstantsKt.PATH_RESERVATIONS, "storeReservations", "(Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "alreadyOnTheListErrorState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "walkUpReservations", "displayConflicts", "displayDefaultError", "", "title", "message", "displayTitleMessageError", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "errorTitle", "errorMessage", "displayRequiredAffiliationError", "displayDefaultErrorRetry", "displayTitleMessageErrorRetry", "displayCapacityError", "fetchProfileAndAffiliations", "facilityId", "Lgp/x;", "getFinderItem", "(Ljava/lang/String;)Lgp/x;", "onLocationServicesDisabled", "finderItem", "displayWaitTime", "(Lgp/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPartySizeChanged", "(I)V", "fetchWaitTime", "validateWaitTime", "setExceededWaitTimeState", "buildModelAndDisplay", "displayWaitTimesInformation", "()Z", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;", "buildLocationServicesModel", "()Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;", "Lcom/disney/wdpro/dinecheckin/common/use_cases/model/WalkUpWaitTimeText;", "getWaitTime", "()Lcom/disney/wdpro/dinecheckin/common/use_cases/model/WalkUpWaitTimeText;", "Lcom/disney/wdpro/commons/adapter/g;", "model", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayError;", "stateDisplayError", "(Lcom/disney/wdpro/commons/adapter/g;)Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayError;", "updateCheckInSession", "()Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "recordInitializationBegin", "recordInitializationSuccessful", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", CommonNewRelicUtils.TYPE_KEY, "errorDescription", ResortConfigurationModel.MB_DESC_KEY, "recordInitializationFailure", "(Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;)V", "recordContinueActionBegin", "recordContinueActionSuccessful", "recordContinueActionFailure", "(Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;)V", "recordChangePartySizeBegin", "recordChangePartySizeSuccessful", "recordChangePartySizeFailure", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "getStateLiveData$dinecheckin_release", "()Landroidx/lifecycle/m0;", "getStateLiveData", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeCtaState;", "getCtaStateLiveData$dinecheckin_release", "getCtaStateLiveData", "isLocationPermissionGranted", "completionDeepLink", "startFlow", "(Ljava/lang/String;IZLjava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "item", "onConflictReservationCardSelected", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;)V", "requestPermission", "onCloseButtonClicked", "currentValue", "onMinusButtonClicked", "onPlusButtonClicked", "onErrorTryAgainButtonClicked", "onGenericErrorCloseButtonClicked", "onGenericErrorMoreRestaurantsButtonClicked", "onContinueCtaClicked", "recordPermissionDisabledEvent", "recordPermissionEnabledEvent", "recordPermissionDeniedEvent", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/disney/wdpro/dinecheckin/walkup/WaiTimeHeaderNavigator;", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/dinecheckin/service/manager/DineWalkUpListDataStorageManager;", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/use_cases/WaitTimeUseCases;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "stateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "ctaLiveData", "getCtaLiveData$dinecheckin_release", "Ljava/lang/String;", "Lgp/x;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "locationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "waitTimesResponse", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "conflictingReservation", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "conflictingReservationFinderItem", "Lcom/disney/wdpro/service/model/Profile;", "profile", "Lcom/disney/wdpro/service/model/Profile;", "", WalkUpAnalyticsHelper.WALK_UP_AFFILIATIONS, "Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "Lkotlin/Lazy;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LoaderViewBinder$LoaderRecyclerModel;", "loaderModel", "Lkotlin/Lazy;", "I", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "waitTimesHashMap", "Ljava/util/HashMap;", "waitTimeFiltered", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "oldWaitTimeFiltered", "Z", "isPartySizeSelected", "", "distanceInMeters", "Ljava/lang/Float;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWaitTimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1041:1\n774#2:1042\n865#2,2:1043\n2423#2,14:1045\n*S KotlinDebug\n*F\n+ 1 WaitTimeViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel\n*L\n329#1:1042\n329#1:1043,2\n331#1:1045,14\n*E\n"})
public final class WaitTimeViewModel extends r1 implements WaitTimeHeaderViewBinder.Actions, WaitTimeStepperNumberPicker.Listener, ConflictWalkUpCardViewBinder.Actions, WalkUpErrorViewBinder.Actions, WaitTimeGenericErrorDA.Actions, LocationServicesDA.ActionListener {
    public static final int $stable = 8;

    @Nullable
    private List<String> affiliations;

    @NotNull
    private final n appConfiguration;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final CheckInSession checkInSession;

    @Nullable
    private String completionDeepLink;

    @Nullable
    private Reservation conflictingReservation;

    @Nullable
    private x conflictingReservationFinderItem;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final SingleLiveEventMediator<WaitTimeCtaState> ctaLiveData;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final DineCheckInConfiguration dineCheckInConfiguration;

    @NotNull
    private final DineCheckInWaitTimesEventRecorder dineCheckInWaitTimesEventRecorder;

    @NotNull
    private final DiningReservationWalkUpManager diningReservationWalkUpManager;

    @NotNull
    private final DispatcherProvider dispatcherProvider;

    @Nullable
    private Float distanceInMeters;

    @NotNull
    private final DineCheckInEventRecorderResourceWrapper eventRecordercopyProvider;

    @NotNull
    private String facilityId;

    @Nullable
    private x finderItem;

    @NotNull
    private final DineCheckInGeolocationEventRecorder geolocationEventRecorder;
    private boolean isLocationPermissionGranted;
    private boolean isPartySizeSelected;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final Lazy<LoaderViewBinder.LoaderRecyclerModel> loaderModel;

    @NotNull
    private final l locationMonitor;

    @Nullable
    private LocationSettingsResponse locationSettings;

    @Nullable
    private WaitTimeFragmentModelWrapper modelWrapper;

    @NotNull
    private final WaiTimeHeaderNavigator navigator;

    @Nullable
    private LocationWaitTime oldWaitTimeFiltered;
    private int partySize;

    @Nullable
    private Profile profile;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final SingleLiveEventMediator<WaitTimeFragmentState> stateLiveData;

    @NotNull
    private final p syncFacilityManager;

    @Nullable
    private LocationWaitTime waitTimeFiltered;

    @NotNull
    private final WaitTimeUseCases waitTimeUseCases;

    @NotNull
    private HashMap<Integer, LocationWaitTime> waitTimesHashMap;

    @Nullable
    private WaitTimesResponse waitTimesResponse;

    @NotNull
    private final WalkUpAnalyticsHelper walkUpAnalyticsHelper;

    @NotNull
    private final WalkUpListActivityNavigator walkUpListActivityNavigator;

    @NotNull
    private final DineWalkUpListDataStorageManager walkUpListDataStorageManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocationWaitTime.Status.values().length];
            try {
                iArr[LocationWaitTime.Status.Capacity.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationWaitTime.Status.Operating.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$alreadyOnTheListErrorState$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel", f = "WaitTimeViewModel.kt", i = {0, 0}, l = {452}, m = "alreadyOnTheListErrorState", n = {"title", "message"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitTimeViewModel.this.alreadyOnTheListErrorState(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$checkConflictingReservations$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$checkConflictingReservations$1", f = "WaitTimeViewModel.kt", i = {1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6}, l = {399, 404, 412, 415, 418, 421, 431}, m = "invokeSuspend", n = {"walkUpReservations", CheckInServiceConstantsKt.PATH_RESERVATIONS, "walkUpReservations", CheckInServiceConstantsKt.PATH_RESERVATIONS, "walkUpReservations", CheckInServiceConstantsKt.PATH_RESERVATIONS, "walkUpReservations", CheckInServiceConstantsKt.PATH_RESERVATIONS, "walkUpReservations", CheckInServiceConstantsKt.PATH_RESERVATIONS, ResortConfigurationModel.ERROR_KEY}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0"}, v = 1)
    static final class C00561 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C00561(Continuation<? super C00561> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WaitTimeViewModel.this.new C00561(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0085  */
        /* JADX WARN: Code duplicated, block: B:26:0x0087 A[Catch: all -> 0x0029, PHI: r0 r4
  0x0087: PHI (r0v9 java.util.ArrayList<com.disney.wdpro.dinecheckin.services.walkup.model.Reservation>) = 
  (r0v8 java.util.ArrayList<com.disney.wdpro.dinecheckin.services.walkup.model.Reservation>)
  (r0v18 java.util.ArrayList<com.disney.wdpro.dinecheckin.services.walkup.model.Reservation>)
 binds: [B:24:0x0083, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x0087: PHI (r4v5 com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse) = 
  (r4v4 com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse)
  (r4v9 com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse)
 binds: [B:24:0x0083, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x0122, B:13:0x0035, B:16:0x0042, B:26:0x0087, B:28:0x008f, B:32:0x00d0, B:35:0x00d7, B:37:0x00f1, B:40:0x010a, B:44:0x0132, B:17:0x0046, B:23:0x006b, B:20:0x004d), top: B:52:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x008f A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x0122, B:13:0x0035, B:16:0x0042, B:26:0x0087, B:28:0x008f, B:32:0x00d0, B:35:0x00d7, B:37:0x00f1, B:40:0x010a, B:44:0x0132, B:17:0x0046, B:23:0x006b, B:20:0x004d), top: B:52:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:32:0x00d0 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x0122, B:13:0x0035, B:16:0x0042, B:26:0x0087, B:28:0x008f, B:32:0x00d0, B:35:0x00d7, B:37:0x00f1, B:40:0x010a, B:44:0x0132, B:17:0x0046, B:23:0x006b, B:20:0x004d), top: B:52:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00f1 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x0122, B:13:0x0035, B:16:0x0042, B:26:0x0087, B:28:0x008f, B:32:0x00d0, B:35:0x00d7, B:37:0x00f1, B:40:0x010a, B:44:0x0132, B:17:0x0046, B:23:0x006b, B:20:0x004d), top: B:52:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0108  */
        /* JADX WARN: Code duplicated, block: B:40:0x010a A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0024, B:43:0x0122, B:13:0x0035, B:16:0x0042, B:26:0x0087, B:28:0x008f, B:32:0x00d0, B:35:0x00d7, B:37:0x00f1, B:40:0x010a, B:44:0x0132, B:17:0x0046, B:23:0x006b, B:20:0x004d), top: B:52:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0121  */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0148, code lost:
        
            if (com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel.validateDynamicGeofenceAvailability$default(r12, false, r11, 1, null) == r1) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0185, code lost:
        
            if (com.disney.wdpro.commons.monitor.LiveDataExtKt.sendValue(r0, r3, r11) == r1) goto L49;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            WalkUpReservationsResponse walkUpReservationsResponse;
            ArrayList<Reservation> reservations;
            WaitTimeViewModel waitTimeViewModel;
            WaitTimeViewModel waitTimeViewModel2;
            WaitTimeViewModel waitTimeViewModel3;
            SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediatorM221getStateLiveData$dinecheckin_release;
            WaitTimeFragmentState.DisplayError displayErrorStateDisplayError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        DiningReservationWalkUpManager diningReservationWalkUpManager = WaitTimeViewModel.this.diningReservationWalkUpManager;
                        String strA = com.disney.wdpro.fnb.commons.util.a.a(WaitTimeViewModel.this.authenticationManager);
                        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                        this.label = 1;
                        obj = diningReservationWalkUpManager.getWalkUpReservations(strA, boolBoxBoolean, this);
                        if (obj != coroutine_suspended) {
                            walkUpReservationsResponse = (WalkUpReservationsResponse) obj;
                            reservations = walkUpReservationsResponse.getReservations();
                            waitTimeViewModel = WaitTimeViewModel.this;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                            this.L$1 = reservations;
                            this.label = 2;
                            if (waitTimeViewModel.storeReservations(reservations, this) == coroutine_suspended) {
                                if (WaitTimeViewModel.this.finderItem == null) {
                                    WaitTimeViewModel waitTimeViewModel4 = WaitTimeViewModel.this;
                                    WaitTimeViewModel.recordInitializationFailure$default(waitTimeViewModel4, DineCheckInWaitTimesEventRecorder.ErrorType.FacilityNotFound, null, waitTimeViewModel4.eventRecordercopyProvider.getWaitTimesInitializationFacilityNotFoundFailure(), 2, null);
                                    singleLiveEventMediatorM221getStateLiveData$dinecheckin_release = WaitTimeViewModel.this.m221getStateLiveData$dinecheckin_release();
                                    displayErrorStateDisplayError = WaitTimeViewModel.this.stateDisplayError(new WalkUpErrorViewBinder.Model(null, null, null, 7, null));
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                                    this.label = 3;
                                    if (LiveDataExtKt.sendValue(singleLiveEventMediatorM221getStateLiveData$dinecheckin_release, displayErrorStateDisplayError, this) == coroutine_suspended) {
                                    }
                                    return Unit.INSTANCE;
                                }
                                if (reservations != null && !reservations.isEmpty()) {
                                    if (Intrinsics.areEqual(UrlBuilderExtensionKt.getFacilityNumber(WaitTimeViewModel.this.facilityId), ((Reservation) CollectionsKt.first(reservations)).getRestaurantId())) {
                                        waitTimeViewModel3 = WaitTimeViewModel.this;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                                        this.label = 5;
                                        if (waitTimeViewModel3.alreadyOnTheListErrorState(this) == coroutine_suspended) {
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    waitTimeViewModel2 = WaitTimeViewModel.this;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                                    this.label = 6;
                                    if (waitTimeViewModel2.displayConflicts(reservations, this) == coroutine_suspended) {
                                    }
                                    WaitTimeViewModel.this.walkUpAnalyticsHelper.trackStateConflict(WaitTimeViewModel.this.finderItem);
                                    return Unit.INSTANCE;
                                }
                                WaitTimeViewModel waitTimeViewModel5 = WaitTimeViewModel.this;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                                this.label = 4;
                                break;
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        walkUpReservationsResponse = (WalkUpReservationsResponse) obj;
                        reservations = walkUpReservationsResponse.getReservations();
                        waitTimeViewModel = WaitTimeViewModel.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                        this.L$1 = reservations;
                        this.label = 2;
                        if (waitTimeViewModel.storeReservations(reservations, this) == coroutine_suspended) {
                            if (WaitTimeViewModel.this.finderItem == null) {
                                WaitTimeViewModel waitTimeViewModel6 = WaitTimeViewModel.this;
                                WaitTimeViewModel.recordInitializationFailure$default(waitTimeViewModel6, DineCheckInWaitTimesEventRecorder.ErrorType.FacilityNotFound, null, waitTimeViewModel6.eventRecordercopyProvider.getWaitTimesInitializationFacilityNotFoundFailure(), 2, null);
                                singleLiveEventMediatorM221getStateLiveData$dinecheckin_release = WaitTimeViewModel.this.m221getStateLiveData$dinecheckin_release();
                                displayErrorStateDisplayError = WaitTimeViewModel.this.stateDisplayError(new WalkUpErrorViewBinder.Model(null, null, null, 7, null));
                                this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                                this.label = 3;
                                if (LiveDataExtKt.sendValue(singleLiveEventMediatorM221getStateLiveData$dinecheckin_release, displayErrorStateDisplayError, this) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                            }
                            if (reservations != null) {
                                if (Intrinsics.areEqual(UrlBuilderExtensionKt.getFacilityNumber(WaitTimeViewModel.this.facilityId), ((Reservation) CollectionsKt.first(reservations)).getRestaurantId())) {
                                    waitTimeViewModel3 = WaitTimeViewModel.this;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                                    this.label = 5;
                                    if (waitTimeViewModel3.alreadyOnTheListErrorState(this) == coroutine_suspended) {
                                    }
                                    return Unit.INSTANCE;
                                }
                                waitTimeViewModel2 = WaitTimeViewModel.this;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                                this.label = 6;
                                if (waitTimeViewModel2.displayConflicts(reservations, this) == coroutine_suspended) {
                                }
                                WaitTimeViewModel.this.walkUpAnalyticsHelper.trackStateConflict(WaitTimeViewModel.this.finderItem);
                                return Unit.INSTANCE;
                            }
                            WaitTimeViewModel waitTimeViewModel7 = WaitTimeViewModel.this;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                            this.label = 4;
                            break;
                        }
                        return coroutine_suspended;
                    case 2:
                        reservations = (ArrayList) this.L$1;
                        walkUpReservationsResponse = (WalkUpReservationsResponse) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (WaitTimeViewModel.this.finderItem == null) {
                            WaitTimeViewModel waitTimeViewModel8 = WaitTimeViewModel.this;
                            WaitTimeViewModel.recordInitializationFailure$default(waitTimeViewModel8, DineCheckInWaitTimesEventRecorder.ErrorType.FacilityNotFound, null, waitTimeViewModel8.eventRecordercopyProvider.getWaitTimesInitializationFacilityNotFoundFailure(), 2, null);
                            singleLiveEventMediatorM221getStateLiveData$dinecheckin_release = WaitTimeViewModel.this.m221getStateLiveData$dinecheckin_release();
                            displayErrorStateDisplayError = WaitTimeViewModel.this.stateDisplayError(new WalkUpErrorViewBinder.Model(null, null, null, 7, null));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                            this.label = 3;
                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM221getStateLiveData$dinecheckin_release, displayErrorStateDisplayError, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        if (reservations != null) {
                            if (Intrinsics.areEqual(UrlBuilderExtensionKt.getFacilityNumber(WaitTimeViewModel.this.facilityId), ((Reservation) CollectionsKt.first(reservations)).getRestaurantId())) {
                                waitTimeViewModel3 = WaitTimeViewModel.this;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                                this.label = 5;
                                if (waitTimeViewModel3.alreadyOnTheListErrorState(this) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                            }
                            waitTimeViewModel2 = WaitTimeViewModel.this;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                            this.label = 6;
                            if (waitTimeViewModel2.displayConflicts(reservations, this) == coroutine_suspended) {
                            }
                            WaitTimeViewModel.this.walkUpAnalyticsHelper.trackStateConflict(WaitTimeViewModel.this.finderItem);
                            return Unit.INSTANCE;
                            return coroutine_suspended;
                        }
                        WaitTimeViewModel waitTimeViewModel9 = WaitTimeViewModel.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(walkUpReservationsResponse);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(reservations);
                        this.label = 4;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        WaitTimeViewModel.this.walkUpAnalyticsHelper.trackStateConflict(WaitTimeViewModel.this.finderItem);
                        return Unit.INSTANCE;
                    case 7:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                WaitTimeViewModel.this.recordInitializationFailure(DineCheckInWaitTimesEventRecorder.ErrorType.FetchWalkUpReservations, z.a(th), WaitTimeViewModel.this.eventRecordercopyProvider.getWaitTimesInitializationFetchWalkUpReservationsFailure());
                SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediatorM221getStateLiveData$dinecheckin_release2 = WaitTimeViewModel.this.m221getStateLiveData$dinecheckin_release();
                WaitTimeFragmentState.DisplayError displayErrorStateDisplayError2 = WaitTimeViewModel.this.stateDisplayError(new WalkUpErrorViewBinder.Model(null, null, null, 7, null));
                this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                this.L$1 = null;
                this.label = 7;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$displayConflicts$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel", f = "WaitTimeViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1}, l = {472, 522}, m = "displayConflicts", n = {"walkUpReservations", "conflictingReservation", "walkUpReservations", "conflictingReservation", "detailBaseParty", "waitTimeDescription", "model"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class C00571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00571(Continuation<? super C00571> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitTimeViewModel.this.displayConflicts(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$fetchProfileAndAffiliations$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$fetchProfileAndAffiliations$1", f = "WaitTimeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nWaitTimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel$fetchProfileAndAffiliations$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1041:1\n1563#2:1042\n1634#2,3:1043\n*S KotlinDebug\n*F\n+ 1 WaitTimeViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel$fetchProfileAndAffiliations$1\n*L\n637#1:1042\n637#1:1043,3\n*E\n"})
    static final class C00581 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00581(Continuation<? super C00581> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WaitTimeViewModel.this.new C00581(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Profile profile = WaitTimeViewModel.this.profileManager.getProfile();
                EnumSet enumSet = (EnumSet) WaitTimeViewModel.this.profileManager.getAffiliationsAsync(com.disney.wdpro.fnb.commons.util.a.a(WaitTimeViewModel.this.authenticationManager)).b();
                if (profile != null) {
                    WaitTimeViewModel.this.profile = profile;
                }
                if (enumSet != null) {
                    WaitTimeViewModel waitTimeViewModel = WaitTimeViewModel.this;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(enumSet, 10));
                    Iterator it = enumSet.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Affiliations.Affiliation.AffiliationType) it.next()).name());
                    }
                    waitTimeViewModel.affiliations = arrayList;
                }
            } catch (IOException e) {
                WaitTimeViewModel.this.recordInitializationFailure(DineCheckInWaitTimesEventRecorder.ErrorType.FetchProfileOrAffiliations, z.a(e), WaitTimeViewModel.this.eventRecordercopyProvider.getWaitTimesInitializationFetchProfileAffiliationsFailure());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$handleLocationAcceptingWalkUpError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel", f = "WaitTimeViewModel.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, l = {372, 373, 377, 381, 385}, m = "handleLocationAcceptingWalkUpError", n = {ResortConfigurationModel.ERROR_KEY, "typeId", ResortConfigurationModel.ERROR_KEY, "typeId", ResortConfigurationModel.ERROR_KEY, "typeId", ResortConfigurationModel.ERROR_KEY, "typeId", ResortConfigurationModel.ERROR_KEY, "typeId"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C00591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00591(Continuation<? super C00591> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitTimeViewModel.this.handleLocationAcceptingWalkUpError(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$handleLocationSettingsError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel", f = "WaitTimeViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {283, 288}, m = "handleLocationSettingsError", n = {"throwable", ResortConfigurationModel.ERROR_KEY, "typeId", "throwable", ResortConfigurationModel.ERROR_KEY, "typeId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class C00601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00601(Continuation<? super C00601> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitTimeViewModel.this.handleLocationSettingsError(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$onPartySizeChanged$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$onPartySizeChanged$1", f = "WaitTimeViewModel.kt", i = {}, l = {733}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00611 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00611(Continuation<? super C00611> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WaitTimeViewModel.this.new C00611(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WaitTimeViewModel.this.recordChangePartySizeBegin();
                WaitTimeViewModel waitTimeViewModel = WaitTimeViewModel.this;
                this.label = 1;
                if (waitTimeViewModel.validateDynamicGeofenceAvailability(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$validateDynamicGeofenceAvailability$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel", f = "WaitTimeViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {208, 230, 248}, m = "validateDynamicGeofenceAvailability", n = {"currentLocation", "locationCoordinates", "partySizeChanged", "locationWithinAllowedDistance", "currentLocation", "locationCoordinates", "it", "partySizeChanged", "locationWithinAllowedDistance", "$i$a$-let-WaitTimeViewModel$validateDynamicGeofenceAvailability$2", "currentLocation", "locationCoordinates", "partySizeChanged", "locationWithinAllowedDistance"}, s = {"L$0", "L$1", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1", "I$0", "L$0", "L$1", "Z$0", "Z$1"}, v = 1)
    static final class C00621 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C00621(Continuation<? super C00621> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitTimeViewModel.this.validateDynamicGeofenceAvailability(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$validateLocationAcceptingWalkUps$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$validateLocationAcceptingWalkUps$1", f = "WaitTimeViewModel.kt", i = {0, 1, 2, 3, 3}, l = {345, 358, 360, 364}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "$this$launch", ResortConfigurationModel.ERROR_KEY}, s = {"L$0", "L$0", "L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nWaitTimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel$validateLocationAcceptingWalkUps$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1041:1\n1208#2,2:1042\n1236#2,4:1044\n*S KotlinDebug\n*F\n+ 1 WaitTimeViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel$validateLocationAcceptingWalkUps$1\n*L\n347#1:1042,2\n347#1:1044,4\n*E\n"})
    static final class C00631 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C00631(Continuation<? super C00631> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00631 c00631 = WaitTimeViewModel.this.new C00631(continuation);
            c00631.L$0 = obj;
            return c00631;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: all -> 0x00a1, TryCatch #1 {all -> 0x00a1, blocks: (B:24:0x005e, B:26:0x006b, B:27:0x0088, B:29:0x008e, B:33:0x00aa, B:35:0x00d1, B:36:0x00d7, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:45:0x010d, B:32:0x00a5, B:21:0x0056), top: B:57:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x008e A[Catch: all -> 0x00a1, LOOP:0: B:27:0x0088->B:29:0x008e, LOOP_END, TryCatch #1 {all -> 0x00a1, blocks: (B:24:0x005e, B:26:0x006b, B:27:0x0088, B:29:0x008e, B:33:0x00aa, B:35:0x00d1, B:36:0x00d7, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:45:0x010d, B:32:0x00a5, B:21:0x0056), top: B:57:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00a5 A[Catch: all -> 0x00a1, TryCatch #1 {all -> 0x00a1, blocks: (B:24:0x005e, B:26:0x006b, B:27:0x0088, B:29:0x008e, B:33:0x00aa, B:35:0x00d1, B:36:0x00d7, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:45:0x010d, B:32:0x00a5, B:21:0x0056), top: B:57:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00d1 A[Catch: all -> 0x00a1, TryCatch #1 {all -> 0x00a1, blocks: (B:24:0x005e, B:26:0x006b, B:27:0x0088, B:29:0x008e, B:33:0x00aa, B:35:0x00d1, B:36:0x00d7, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:45:0x010d, B:32:0x00a5, B:21:0x0056), top: B:57:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00d7 A[Catch: all -> 0x00a1, TryCatch #1 {all -> 0x00a1, blocks: (B:24:0x005e, B:26:0x006b, B:27:0x0088, B:29:0x008e, B:33:0x00aa, B:35:0x00d1, B:36:0x00d7, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:45:0x010d, B:32:0x00a5, B:21:0x0056), top: B:57:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00f0 A[Catch: all -> 0x00a1, TryCatch #1 {all -> 0x00a1, blocks: (B:24:0x005e, B:26:0x006b, B:27:0x0088, B:29:0x008e, B:33:0x00aa, B:35:0x00d1, B:36:0x00d7, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:45:0x010d, B:32:0x00a5, B:21:0x0056), top: B:57:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00fa A[Catch: all -> 0x00a1, TryCatch #1 {all -> 0x00a1, blocks: (B:24:0x005e, B:26:0x006b, B:27:0x0088, B:29:0x008e, B:33:0x00aa, B:35:0x00d1, B:36:0x00d7, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:45:0x010d, B:32:0x00a5, B:21:0x0056), top: B:57:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x010c  */
        /* JADX WARN: Code duplicated, block: B:45:0x010d A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #1 {all -> 0x00a1, blocks: (B:24:0x005e, B:26:0x006b, B:27:0x0088, B:29:0x008e, B:33:0x00aa, B:35:0x00d1, B:36:0x00d7, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:45:0x010d, B:32:0x00a5, B:21:0x0056), top: B:57:0x0056 }] */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x011d, code lost:
        
            if (r13.displayDefaultErrorRetry(r10) == r2) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0138, code lost:
        
            if (r13.handleLocationAcceptingWalkUpError(r14, r10) == r2) goto L52;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            C00631 c00631;
            WaitTimeViewModel waitTimeViewModel;
            WaitTimesResponse waitTimesResponse;
            HashMap map;
            WaitTimeViewModel waitTimeViewModel2;
            LocationWaitTime locationWaitTime;
            LocationWaitTime.Status status;
            WaitTimeViewModel waitTimeViewModel3;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                try {
                    if (i == 1) {
                        waitTimeViewModel = (WaitTimeViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        c00631 = this;
                        waitTimeViewModel.waitTimesResponse = (WaitTimesResponse) obj;
                        WaitTimeViewModel waitTimeViewModel4 = WaitTimeViewModel.this;
                        waitTimesResponse = waitTimeViewModel4.waitTimesResponse;
                        if (waitTimesResponse != null) {
                            ArrayList<LocationWaitTime> waitTimes = waitTimesResponse.getWaitTimes();
                            map = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(waitTimes, 10)), 16));
                            for (Object obj2 : waitTimes) {
                                map.put(Boxing.boxInt(((LocationWaitTime) obj2).getPartySize()), obj2);
                            }
                        } else {
                            map = new HashMap();
                        }
                        waitTimeViewModel4.waitTimesHashMap = map;
                        WaitTimeViewModel.this.copyProvider.setWaitTimesResponse(WaitTimeViewModel.this.waitTimesResponse);
                        WaitTimeViewModel waitTimeViewModel5 = WaitTimeViewModel.this;
                        waitTimeViewModel5.filterWaitTime(waitTimeViewModel5.partySize, true);
                        waitTimeViewModel2 = WaitTimeViewModel.this;
                        if (waitTimeViewModel2.isValidWaitTime(waitTimeViewModel2.waitTimeFiltered)) {
                            WaitTimeViewModel.this.checkConflictingReservations();
                        } else {
                            locationWaitTime = (LocationWaitTime) WaitTimeViewModel.this.waitTimesHashMap.get(Boxing.boxInt(WaitTimeViewModel.this.partySize));
                            if (locationWaitTime != null) {
                                status = locationWaitTime.getStatus();
                            } else {
                                status = null;
                            }
                            if (status == LocationWaitTime.Status.Capacity) {
                                waitTimeViewModel3 = WaitTimeViewModel.this;
                                c00631.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                c00631.L$1 = null;
                                c00631.label = 2;
                                if (waitTimeViewModel3.displayCapacityError(c00631) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                WaitTimeViewModel waitTimeViewModel6 = WaitTimeViewModel.this;
                                c00631.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                c00631.L$1 = null;
                                c00631.label = 3;
                            }
                        }
                    } else if (i == 2 || i == 3) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c00631 = this;
                    WaitTimeViewModel waitTimeViewModel7 = WaitTimeViewModel.this;
                    c00631.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    c00631.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    c00631.label = 4;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            try {
                waitTimeViewModel = WaitTimeViewModel.this;
                DiningReservationWalkUpManager diningReservationWalkUpManager = waitTimeViewModel.diningReservationWalkUpManager;
                String str = WaitTimeViewModel.this.facilityId;
                this.L$0 = p0Var;
                this.L$1 = waitTimeViewModel;
                this.label = 1;
                c00631 = this;
                try {
                    obj = DiningReservationWalkUpManager.getWaitTimeForLocation$default(diningReservationWalkUpManager, str, null, c00631, 2, null);
                    if (obj != coroutine_suspended) {
                        waitTimeViewModel.waitTimesResponse = (WaitTimesResponse) obj;
                        WaitTimeViewModel waitTimeViewModel8 = WaitTimeViewModel.this;
                        waitTimesResponse = waitTimeViewModel8.waitTimesResponse;
                        if (waitTimesResponse != null) {
                            ArrayList<LocationWaitTime> waitTimes2 = waitTimesResponse.getWaitTimes();
                            map = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(waitTimes2, 10)), 16));
                            while (r14.hasNext()) {
                                map.put(Boxing.boxInt(((LocationWaitTime) obj2).getPartySize()), obj2);
                            }
                        } else {
                            map = new HashMap();
                        }
                        waitTimeViewModel8.waitTimesHashMap = map;
                        WaitTimeViewModel.this.copyProvider.setWaitTimesResponse(WaitTimeViewModel.this.waitTimesResponse);
                        WaitTimeViewModel waitTimeViewModel9 = WaitTimeViewModel.this;
                        waitTimeViewModel9.filterWaitTime(waitTimeViewModel9.partySize, true);
                        waitTimeViewModel2 = WaitTimeViewModel.this;
                        if (waitTimeViewModel2.isValidWaitTime(waitTimeViewModel2.waitTimeFiltered)) {
                            WaitTimeViewModel.this.checkConflictingReservations();
                        } else {
                            locationWaitTime = (LocationWaitTime) WaitTimeViewModel.this.waitTimesHashMap.get(Boxing.boxInt(WaitTimeViewModel.this.partySize));
                            if (locationWaitTime != null) {
                                status = locationWaitTime.getStatus();
                            } else {
                                status = null;
                            }
                            if (status == LocationWaitTime.Status.Capacity) {
                                waitTimeViewModel3 = WaitTimeViewModel.this;
                                c00631.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                c00631.L$1 = null;
                                c00631.label = 2;
                                if (waitTimeViewModel3.displayCapacityError(c00631) == coroutine_suspended) {
                                }
                            } else {
                                WaitTimeViewModel waitTimeViewModel10 = WaitTimeViewModel.this;
                                c00631.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                c00631.L$1 = null;
                                c00631.label = 3;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    WaitTimeViewModel waitTimeViewModel11 = WaitTimeViewModel.this;
                    c00631.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    c00631.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    c00631.label = 4;
                }
            } catch (Throwable th4) {
                th = th4;
                c00631 = this;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$validateLocationPermission$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$validateLocationPermission$1", f = "WaitTimeViewModel.kt", i = {3}, l = {171, 176, 181, 184}, m = "invokeSuspend", n = {ResortConfigurationModel.ERROR_KEY}, s = {"L$0"}, v = 1)
    static final class C00641 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $locationPermissionGranted;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00641(boolean z, Continuation<? super C00641> continuation) {
            super(2, continuation);
            this.$locationPermissionGranted = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WaitTimeViewModel.this.new C00641(this.$locationPermissionGranted, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x008e A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:11:0x0025, B:14:0x002d, B:26:0x008a, B:28:0x008e, B:29:0x0094, B:17:0x0035, B:23:0x0060, B:20:0x0049), top: B:37:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0094 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:11:0x0025, B:14:0x002d, B:26:0x008a, B:28:0x008e, B:29:0x0094, B:17:0x0035, B:23:0x0060, B:20:0x0049), top: B:37:0x000a }] */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
        
            if (r8.onLocationServicesDisabled(r7) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ad, code lost:
        
            if (r1.handleLocationSettingsError(r8, r7) == r0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            WaitTimeViewModel waitTimeViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WaitTimeViewModel waitTimeViewModel2 = WaitTimeViewModel.this;
                    waitTimeViewModel2.finderItem = waitTimeViewModel2.getFinderItem(waitTimeViewModel2.facilityId);
                    waitTimeViewModel = WaitTimeViewModel.this;
                    DiningReservationWalkUpManager diningReservationWalkUpManager = waitTimeViewModel.diningReservationWalkUpManager;
                    String str = WaitTimeViewModel.this.facilityId;
                    this.L$0 = waitTimeViewModel;
                    this.label = 1;
                    obj = diningReservationWalkUpManager.getLocationSettings(str, true, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    waitTimeViewModel = (WaitTimeViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$locationPermissionGranted) {
                        WaitTimeViewModel.this.validateLocationAcceptingWalkUps();
                    } else {
                        WaitTimeViewModel waitTimeViewModel3 = WaitTimeViewModel.this;
                        this.label = 3;
                    }
                } else if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                waitTimeViewModel.locationSettings = (LocationSettingsResponse) obj;
                WaitTimeViewModel.this.copyProvider.setLocationSettings(WaitTimeViewModel.this.locationSettings);
                WaitTimeViewModel waitTimeViewModel4 = WaitTimeViewModel.this;
                int waitTimeIdleTimeInMinutes = waitTimeViewModel4.copyProvider.getWaitTimeIdleTimeInMinutes();
                this.L$0 = null;
                this.label = 2;
                if (waitTimeViewModel4.setIdleTimeLimit(waitTimeIdleTimeInMinutes, this) != coroutine_suspended) {
                    if (this.$locationPermissionGranted) {
                        WaitTimeViewModel.this.validateLocationAcceptingWalkUps();
                    } else {
                        WaitTimeViewModel waitTimeViewModel5 = WaitTimeViewModel.this;
                        this.label = 3;
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th) {
                WaitTimeViewModel waitTimeViewModel6 = WaitTimeViewModel.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                this.label = 4;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public WaitTimeViewModel(@Named(CheckInConstantsKt.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull p pVar, @NotNull WaiTimeHeaderNavigator waiTimeHeaderNavigator, @NotNull WalkUpListActivityNavigator walkUpListActivityNavigator, @NotNull DiningReservationWalkUpManager diningReservationWalkUpManager, @NotNull AuthenticationManager authenticationManager, @NotNull WalkUpAnalyticsHelper walkUpAnalyticsHelper, @NotNull l lVar, @NotNull ProfileManager profileManager, @NotNull n nVar, @NotNull LiveConfigurations liveConfigurations, @NotNull DineWalkUpListDataStorageManager dineWalkUpListDataStorageManager, @NotNull DispatcherProvider dispatcherProvider, @NotNull DestinationCode destinationCode, @NotNull DineCheckInConfiguration dineCheckInConfiguration, @NotNull DineCheckInWaitTimesEventRecorder dineCheckInWaitTimesEventRecorder, @NotNull DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper, @NotNull DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull CheckInSession checkInSession, @NotNull WaitTimeUseCases waitTimeUseCases) {
        Intrinsics.checkNotNullParameter(pVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(waiTimeHeaderNavigator, "navigator");
        Intrinsics.checkNotNullParameter(walkUpListActivityNavigator, "walkUpListActivityNavigator");
        Intrinsics.checkNotNullParameter(diningReservationWalkUpManager, "diningReservationWalkUpManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(walkUpAnalyticsHelper, "walkUpAnalyticsHelper");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(nVar, "appConfiguration");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(dineWalkUpListDataStorageManager, "walkUpListDataStorageManager");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "dineCheckInConfiguration");
        Intrinsics.checkNotNullParameter(dineCheckInWaitTimesEventRecorder, "dineCheckInWaitTimesEventRecorder");
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorderResourceWrapper, "eventRecordercopyProvider");
        Intrinsics.checkNotNullParameter(dineCheckInGeolocationEventRecorder, "geolocationEventRecorder");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(waitTimeUseCases, "waitTimeUseCases");
        this.syncFacilityManager = pVar;
        this.navigator = waiTimeHeaderNavigator;
        this.walkUpListActivityNavigator = walkUpListActivityNavigator;
        this.diningReservationWalkUpManager = diningReservationWalkUpManager;
        this.authenticationManager = authenticationManager;
        this.walkUpAnalyticsHelper = walkUpAnalyticsHelper;
        this.locationMonitor = lVar;
        this.profileManager = profileManager;
        this.appConfiguration = nVar;
        this.liveConfigurations = liveConfigurations;
        this.walkUpListDataStorageManager = dineWalkUpListDataStorageManager;
        this.dispatcherProvider = dispatcherProvider;
        this.destinationCode = destinationCode;
        this.dineCheckInConfiguration = dineCheckInConfiguration;
        this.dineCheckInWaitTimesEventRecorder = dineCheckInWaitTimesEventRecorder;
        this.eventRecordercopyProvider = dineCheckInEventRecorderResourceWrapper;
        this.geolocationEventRecorder = dineCheckInGeolocationEventRecorder;
        this.copyProvider = dineCheckInCopyProvider;
        this.checkInSession = checkInSession;
        this.waitTimeUseCases = waitTimeUseCases;
        this.stateLiveData = new SingleLiveEventMediator<>();
        this.ctaLiveData = new SingleLiveEventMediator<>();
        this.facilityId = "";
        this.loaderModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.h
            public final Object invoke() {
                return WaitTimeViewModel.loaderModel$lambda$0();
            }
        });
        this.partySize = dineCheckInCopyProvider.getDefaultPartySize();
        this.waitTimesHashMap = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object alreadyOnTheListErrorState(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String alreadyOnTheListTitle = this.copyProvider.getAlreadyOnTheListTitle();
            String alreadyOnTheListMessage = this.copyProvider.getAlreadyOnTheListMessage();
            this.walkUpAnalyticsHelper.trackNotSoFastState(alreadyOnTheListTitle, alreadyOnTheListMessage, this.finderItem, this.partySize);
            SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediator = this.stateLiveData;
            WaitTimeFragmentState.DisplayError displayErrorStateDisplayError = stateDisplayError(new WaitTimeGenericErrorDA.Model(alreadyOnTheListTitle, alreadyOnTheListMessage, this.copyProvider.getClose(), null, null, null, 0L, null, 248, null));
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(alreadyOnTheListTitle);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(alreadyOnTheListMessage);
            anonymousClass1.label = 1;
            if (LiveDataExtKt.sendValue(singleLiveEventMediator, displayErrorStateDisplayError, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        recordInitializationFailure$default(this, DineCheckInWaitTimesEventRecorder.ErrorType.AlreadyOnTheList, null, this.eventRecordercopyProvider.getWaitTimesInitializationAlreadyOnTheListFailure(), 2, null);
        return Unit.INSTANCE;
    }

    private final LocationServicesRecyclerModel buildLocationServicesModel() {
        return new LocationServicesRecyclerModel(this.copyProvider.getLocationServicesDisabledTitle(), this.copyProvider.getLocationServicesDisabledSubtitle(), true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object buildModelAndDisplay(x xVar, Continuation<? super Unit> continuation) {
        EstimatedWaitTimeViewBinder.Model model;
        String name = xVar.getName();
        if (name == null) {
            name = "";
        }
        WaitTimeHeaderViewBinder.Model model2 = new WaitTimeHeaderViewBinder.Model(name, FinderExtKt.getAncestorLandAndPark(xVar), QuestionnaireBackgroundGradientType.INSTANCE.fromFinderItem(this.destinationCode, xVar));
        BoldTextViewBinder.Model model3 = new BoldTextViewBinder.Model(this.copyProvider.getWaitTimeJoinTheWalkUpListTitle(), Boxing.boxFloat(20.0f), null, 4, null);
        CheckInTextViewBinder.Model model4 = new CheckInTextViewBinder.Model(this.copyProvider.getWaitTimeJoinTheWalkUpListSubTitle(), Boxing.boxInt(R.color.dine_check_in_dark_blue), Boxing.boxFloat(16.0f), false, null, 24, null);
        String waitTimeStepperTitle = this.copyProvider.getWaitTimeStepperTitle();
        String waitTimeStepperSubTitle = this.copyProvider.getWaitTimeStepperSubTitle();
        String waitTimeStepperPartySizeMaxWarning = this.copyProvider.getWaitTimeStepperPartySizeMaxWarning();
        DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
        WaitTimePartySizeViewBinder.Model model5 = new WaitTimePartySizeViewBinder.Model(waitTimeStepperTitle, waitTimeStepperSubTitle, waitTimeStepperPartySizeMaxWarning, dineCheckInCopyProvider.getPartyMaxErrorTextAccessibility(dineCheckInCopyProvider.getWaitTimeStepperPartySizeMaxWarning()), this.copyProvider.getMaxPartySize(this.waitTimesResponse), this.partySize);
        if (displayWaitTimesInformation()) {
            WalkUpWaitTimeText waitTime = getWaitTime();
            EstimatedWaitTimeViewBinder.Model.State state = EstimatedWaitTimeViewBinder.Model.State.Display;
            String valueText = waitTime.getValueText();
            String waitTimeEstimatedText = this.copyProvider.getWaitTimeEstimatedText();
            String unitText = waitTime.getUnitText();
            model = new EstimatedWaitTimeViewBinder.Model(state, null, valueText, null, waitTimeEstimatedText, unitText == null ? "" : unitText, 10, null);
        } else {
            model = null;
        }
        WaitTimeFragmentModelWrapper waitTimeFragmentModelWrapper = new WaitTimeFragmentModelWrapper(model2, model3, model4, model5, new DineLineDividerViewBinder.Model(), model, new WaitTimeContinueCtaViewBinder.Model(this.copyProvider.getWaitTimeNoteLabel(), this.copyProvider.getWaitTimeNoteText(), this.copyProvider.getWaitTimeContinueCTA()));
        this.modelWrapper = waitTimeFragmentModelWrapper;
        Object objSendValue = LiveDataExtKt.sendValue(this.stateLiveData, new WaitTimeFragmentState.DisplayWaitTime(waitTimeFragmentModelWrapper), continuation);
        return objSendValue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendValue : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkConflictingReservations() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00561(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object displayCapacityError(Continuation<? super Unit> continuation) {
        recordInitializationFailure$default(this, DineCheckInWaitTimesEventRecorder.ErrorType.CapacityError, null, this.eventRecordercopyProvider.getWaitTimesInitializationCapacityErrorFailure(), 2, null);
        Object objDisplayTitleMessageError = displayTitleMessageError(this.copyProvider.getWalkUpErrorCapacityErrorTitle(), this.copyProvider.getWalkUpErrorCapacityErrorMessage(), continuation);
        return objDisplayTitleMessageError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDisplayTitleMessageError : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009e, code lost:
    
        if (com.disney.wdpro.commons.monitor.LiveDataExtKt.sendValue(r5, r0, r2) == r3) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01ff, code lost:
    
        if (com.disney.wdpro.commons.monitor.LiveDataExtKt.sendValue(r6, r8, r2) == r3) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object displayConflicts(ArrayList<Reservation> arrayList, Continuation<? super Unit> continuation) {
        C00571 c00571;
        String finderStringByKey;
        String strValueOf;
        if (continuation instanceof C00571) {
            c00571 = (C00571) continuation;
            int i = c00571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00571.label = i - Integer.MIN_VALUE;
            } else {
                c00571 = new C00571(continuation);
            }
        } else {
            c00571 = new C00571(continuation);
        }
        Object obj = c00571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00571.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            recordInitializationFailure$default(this, DineCheckInWaitTimesEventRecorder.ErrorType.ConflictReservations, null, this.eventRecordercopyProvider.getWaitTimesInitializationConflictReservationsFailure(), 2, null);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Reservation reservation = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(reservation, "get(...)");
        Reservation reservation2 = reservation;
        x finderItem = getFinderItem(StringExtKt.addEntityType(reservation2.getRestaurantId(), Facility.FacilityDataType.DINING));
        this.conflictingReservationFinderItem = finderItem;
        if (finderItem == null) {
            SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediator = this.stateLiveData;
            WaitTimeFragmentState.DisplayError displayErrorStateDisplayError = stateDisplayError(new WalkUpErrorViewBinder.Model(null, null, null, 7, null));
            c00571.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
            c00571.L$1 = SpillingKt.nullOutSpilledVariable(reservation2);
            c00571.label = 1;
        } else {
            if (this.isPartySizeSelected) {
                finderStringByKey = this.copyProvider.formatBasedOnPartySize(this.partySize);
            } else {
                LiveConfigurations liveConfigurations = this.liveConfigurations;
                ExperienceInfo.Strings.KeyBuilder finderDetailBaseParty = new ExperienceInfo.Strings.KeyBuilder().getFinderDetailBaseParty();
                Intrinsics.checkNotNullExpressionValue(finderDetailBaseParty, "getFinderDetailBaseParty(...)");
                finderStringByKey = liveConfigurations.getFinderStringByKey(finderDetailBaseParty);
            }
            String str = finderStringByKey;
            DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
            if (this.isPartySizeSelected) {
                LocationWaitTime locationWaitTime = this.waitTimeFiltered;
                if (locationWaitTime != null) {
                    strValueOf = String.valueOf(locationWaitTime.getQuotedWaitTime());
                } else {
                    strValueOf = null;
                }
            } else {
                LocationWaitTime locationWaitTimeFilterMinWaitTime = filterMinWaitTime();
                if (locationWaitTimeFilterMinWaitTime != null) {
                    strValueOf = String.valueOf(locationWaitTimeFilterMinWaitTime.getQuotedWaitTime());
                } else {
                    strValueOf = null;
                }
            }
            if (strValueOf == null) {
                strValueOf = "";
            }
            String min = dineCheckInCopyProvider.formatMin(strValueOf);
            BoldTextViewBinder.Model model = new BoldTextViewBinder.Model(this.copyProvider.getConflictScreenTitle(), Boxing.boxFloat(20.0f), Boxing.boxInt(1));
            CheckInTextViewBinder.Model model2 = new CheckInTextViewBinder.Model(this.copyProvider.getConflictScreenSubtitle(), null, Boxing.boxFloat(20.0f), false, Boxing.boxInt(1), 10, null);
            String str2 = this.facilityId;
            x xVar = this.finderItem;
            String name = xVar != null ? xVar.getName() : null;
            if (name == null) {
                name = "";
            }
            x xVar2 = this.finderItem;
            ConflictWalkUpCardViewBinder.Model model3 = new ConflictWalkUpCardViewBinder.Model(str2, name, xVar2 != null ? xVar2.getSmallImageUrl() : null, Boxing.boxInt(this.copyProvider.getDefaultPartySize()), str, min, false);
            BoldTextViewBinder.Model model4 = new BoldTextViewBinder.Model(this.copyProvider.getConflictScreenSeparator(), null, Boxing.boxInt(1), 2, null);
            x xVar3 = this.conflictingReservationFinderItem;
            String id = xVar3 != null ? xVar3.getId() : null;
            String str3 = id == null ? "" : id;
            x xVar4 = this.conflictingReservationFinderItem;
            String name2 = xVar4 != null ? xVar4.getName() : null;
            String str4 = name2 == null ? "" : name2;
            x xVar5 = this.conflictingReservationFinderItem;
            String smallImageUrl = xVar5 != null ? xVar5.getSmallImageUrl() : null;
            ConflictWalkUpModelWrapper conflictWalkUpModelWrapper = new ConflictWalkUpModelWrapper(model, model2, model3, model4, new ConflictWalkUpCardViewBinder.Model(str3, str4, smallImageUrl == null ? "" : smallImageUrl, Boxing.boxInt(reservation2.getPartySize()), str, this.copyProvider.formatMin(String.valueOf(reservation2.getWaitTime().getRoundedWaitTime())), true));
            this.conflictingReservation = reservation2;
            SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediator2 = this.stateLiveData;
            WaitTimeFragmentState.DisplayConflicts displayConflicts = new WaitTimeFragmentState.DisplayConflicts(conflictWalkUpModelWrapper);
            c00571.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
            c00571.L$1 = SpillingKt.nullOutSpilledVariable(reservation2);
            c00571.L$2 = SpillingKt.nullOutSpilledVariable(str);
            c00571.L$3 = SpillingKt.nullOutSpilledVariable(min);
            c00571.L$4 = SpillingKt.nullOutSpilledVariable(conflictWalkUpModelWrapper);
            c00571.label = 2;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object displayDefaultError(Continuation<? super Unit> continuation) {
        String restaurantNotOperatingText = this.copyProvider.getRestaurantNotOperatingText();
        this.walkUpAnalyticsHelper.trackNotSoFastState("", restaurantNotOperatingText, this.finderItem, this.partySize);
        Object objSendValue = LiveDataExtKt.sendValue(this.stateLiveData, stateDisplayError(new WaitTimeGenericErrorDA.Model(null, restaurantNotOperatingText, this.copyProvider.getClose(), null, null, null, 0L, null, 249, null)), continuation);
        return objSendValue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendValue : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object displayDefaultErrorRetry(Continuation<? super Unit> continuation) {
        recordInitializationFailure$default(this, DineCheckInWaitTimesEventRecorder.ErrorType.WalkUpDisabledError, null, this.eventRecordercopyProvider.getWaitTimesInitializationCapacityErrorFailure(), 2, null);
        Object objSendValue = LiveDataExtKt.sendValue(this.stateLiveData, stateDisplayError(new WalkUpErrorViewBinder.Model(this.copyProvider.getWalkUpErrorDisabledTitle(), this.copyProvider.getWalkUpErrorDisabledMessage(), null, 4, null)), continuation);
        return objSendValue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendValue : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object displayRequiredAffiliationError(String str, String str2, Continuation<? super Unit> continuation) {
        SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediator = this.stateLiveData;
        String walkUpReservationRequiredAffiliationTitle = str == null ? this.copyProvider.getWalkUpReservationRequiredAffiliationTitle() : str;
        String walkUpReservationRequiredAffiliationMessage = str2 == null ? this.copyProvider.getWalkUpReservationRequiredAffiliationMessage() : str2;
        Object objSendValue = LiveDataExtKt.sendValue(singleLiveEventMediator, stateDisplayError(new WaitTimeGenericErrorDA.Model(walkUpReservationRequiredAffiliationTitle, walkUpReservationRequiredAffiliationMessage, this.copyProvider.getWalkUpReservationRequiredAffiliationButton(), null, null, Boxing.boxInt(R.drawable.dine_check_in_empty_search), w.i(19), new HeaderActions.HeaderNavigationAction(R.drawable.ic_close, new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.wait.g
            public final Object invoke() {
                return WaitTimeViewModel.displayRequiredAffiliationError$lambda$0(this.a);
            }
        }), 24, null)), continuation);
        return objSendValue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendValue : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayRequiredAffiliationError$lambda$0(WaitTimeViewModel waitTimeViewModel) {
        waitTimeViewModel.onCloseButtonClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object displayTitleMessageError(String str, String str2, Continuation<? super Unit> continuation) {
        this.walkUpAnalyticsHelper.trackNotSoFastState(str, str2, this.finderItem, this.partySize);
        Object objSendValue = LiveDataExtKt.sendValue(this.stateLiveData, stateDisplayError(new WaitTimeGenericErrorDA.Model(str, str2, this.copyProvider.getClose(), this.copyProvider.getViewMoreRestaurants(), this.navigator.waitTimeEntryPoint(), null, 0L, null, 224, null)), continuation);
        return objSendValue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendValue : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object displayTitleMessageErrorRetry(String str, String str2, Continuation<? super Unit> continuation) {
        this.walkUpAnalyticsHelper.trackUnableToSearchForAvailabilityUserAlert(str, str2, this.partySize);
        Object objSendValue = LiveDataExtKt.sendValue(this.stateLiveData, stateDisplayError(new WalkUpErrorViewBinder.Model(str, str2, null, 4, null)), continuation);
        return objSendValue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendValue : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object displayWaitTime(x xVar, Continuation<? super Unit> continuation) {
        Object objBuildModelAndDisplay = buildModelAndDisplay(xVar, continuation);
        return objBuildModelAndDisplay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBuildModelAndDisplay : Unit.INSTANCE;
    }

    private final boolean displayWaitTimesInformation() {
        WalkUpSettings walkupSettings;
        LocationSettingsResponse locationSettingsResponse = this.locationSettings;
        return (locationSettingsResponse == null || (walkupSettings = locationSettingsResponse.getWalkupSettings()) == null || walkupSettings.getSuppressWaitTimes()) ? false : true;
    }

    private final void fetchProfileAndAffiliations() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00581(null), 2, (Object) null);
    }

    private final void fetchWaitTime(int partySize) {
        filterWaitTime$default(this, partySize, false, 2, null);
        validateWaitTime();
    }

    private final LocationWaitTime filterMinWaitTime() {
        WaitTimesResponse waitTimesResponse = this.waitTimesResponse;
        Object next = null;
        if (waitTimesResponse == null) {
            return null;
        }
        ArrayList<LocationWaitTime> waitTimes = waitTimesResponse.getWaitTimes();
        ArrayList arrayList = new ArrayList();
        for (Object obj : waitTimes) {
            if (isValidWaitTime((LocationWaitTime) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int quotedWaitTime = ((LocationWaitTime) next).getQuotedWaitTime();
                do {
                    Object next2 = it.next();
                    int quotedWaitTime2 = ((LocationWaitTime) next2).getQuotedWaitTime();
                    if (quotedWaitTime > quotedWaitTime2) {
                        next = next2;
                        quotedWaitTime = quotedWaitTime2;
                    }
                } while (it.hasNext());
            }
        }
        return (LocationWaitTime) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void filterWaitTime(int partySize, boolean isFirstTime) {
        LocationWaitTime locationWaitTime = this.waitTimeFiltered;
        LocationWaitTime locationWaitTime2 = null;
        this.oldWaitTimeFiltered = (locationWaitTime != null ? locationWaitTime.getStatus() : null) != LocationWaitTime.Status.Operating ? null : this.waitTimeFiltered;
        if (isFirstTime) {
            if (this.waitTimesHashMap.containsKey(Integer.valueOf(partySize)) && isValidWaitTime(this.waitTimesHashMap.get(Integer.valueOf(partySize)))) {
                locationWaitTime2 = this.waitTimesHashMap.get(Integer.valueOf(partySize));
            } else {
                LocationWaitTime locationWaitTimeFilterMinWaitTime = filterMinWaitTime();
                if (locationWaitTimeFilterMinWaitTime != null) {
                    int partySize2 = locationWaitTimeFilterMinWaitTime.getPartySize();
                    this.partySize = partySize2;
                    locationWaitTime2 = this.waitTimesHashMap.get(Integer.valueOf(partySize2));
                }
            }
        } else if (this.waitTimesHashMap.containsKey(Integer.valueOf(partySize))) {
            locationWaitTime2 = this.waitTimesHashMap.get(Integer.valueOf(partySize));
        }
        this.waitTimeFiltered = locationWaitTime2;
    }

    static /* synthetic */ void filterWaitTime$default(WaitTimeViewModel waitTimeViewModel, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        waitTimeViewModel.filterWaitTime(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x getFinderItem(String facilityId) {
        try {
            v vVar = (v) this.syncFacilityManager.j(facilityId).get();
            if (vVar != null) {
                return vVar;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final WalkUpWaitTimeText getWaitTime() {
        GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase = this.waitTimeUseCases.getGetWalkUpWaitTimeTextUseCase();
        LocationSettingsResponse locationSettingsResponse = this.locationSettings;
        WalkUpSettings walkupSettings = locationSettingsResponse != null ? locationSettingsResponse.getWalkupSettings() : null;
        LocationWaitTime locationWaitTime = this.waitTimeFiltered;
        return getWalkUpWaitTimeTextUseCase.invoke(walkupSettings, locationWaitTime != null ? Integer.valueOf(locationWaitTime.getQuotedWaitTime()) : null, this.distanceInMeters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
    
        if (displayCapacityError(r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b6, code lost:
    
        if (displayTitleMessageError(r2, r3, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d8, code lost:
    
        if (displayTitleMessageError(r2, r3, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fa, code lost:
    
        if (displayTitleMessageErrorRetry(r2, r3, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0107, code lost:
    
        if (displayDefaultErrorRetry(r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0109, code lost:
    
        return r1;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleLocationAcceptingWalkUpError(Throwable th, Continuation<? super Unit> continuation) {
        C00591 c00591;
        String typeId;
        h0 h0Var;
        List errors;
        h0.a aVar;
        if (continuation instanceof C00591) {
            c00591 = (C00591) continuation;
            int i = c00591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00591.label = i - Integer.MIN_VALUE;
            } else {
                c00591 = new C00591(continuation);
            }
        } else {
            c00591 = new C00591(continuation);
        }
        Object obj = c00591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00591.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            i0 i0Var = th instanceof i0 ? (i0) th : null;
            typeId = (i0Var == null || (h0Var = (h0) i0Var.getServiceError()) == null || (errors = h0Var.getErrors()) == null || (aVar = (h0.a) CollectionsKt.firstOrNull(errors)) == null) ? null : aVar.getTypeId();
            if (typeId != null) {
                switch (typeId.hashCode()) {
                    case -1190725289:
                        if (typeId.equals("WAIT_TIMES_DINE_TIME_DISABLED_ERROR")) {
                            String walkUpErrorDisabledTitle = this.copyProvider.getWalkUpErrorDisabledTitle();
                            String walkUpErrorDisabledMessage = this.copyProvider.getWalkUpErrorDisabledMessage();
                            c00591.L$0 = th;
                            c00591.L$1 = typeId;
                            c00591.label = 3;
                        }
                        break;
                    case -512928734:
                        if (typeId.equals("CONFIGURATION_NOT_YET_SUPPORTED")) {
                            String walkUpErrorGenericTitle = this.copyProvider.getWalkUpErrorGenericTitle();
                            String walkUpErrorGenericMessage = this.copyProvider.getWalkUpErrorGenericMessage();
                            c00591.L$0 = th;
                            c00591.L$1 = typeId;
                            c00591.label = 4;
                        }
                        break;
                    case -111375661:
                        if (typeId.equals("WAIT_TIMES_LOCATION_CLOSED")) {
                            String walkUpErrorLocationClosedTitle = this.copyProvider.getWalkUpErrorLocationClosedTitle();
                            String walkUpErrorLocationClosedMessage = this.copyProvider.getWalkUpErrorLocationClosedMessage();
                            c00591.L$0 = th;
                            c00591.L$1 = typeId;
                            c00591.label = 2;
                        }
                        break;
                    case 424163558:
                        if (typeId.equals("WAIT_TIMES_CAPACITY_ERROR")) {
                            c00591.L$0 = th;
                            c00591.L$1 = typeId;
                            c00591.label = 1;
                        }
                        break;
                }
            }
            c00591.L$0 = th;
            c00591.L$1 = typeId;
            c00591.label = 5;
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = (String) c00591.L$1;
            Throwable th2 = (Throwable) c00591.L$0;
            ResultKt.throwOnFailure(obj);
            typeId = str;
            th = th2;
        }
        recordInitializationFailure(DineCheckInWaitTimesEventRecorder.ErrorType.FetchWaitTimesConfiguration, z.a(th), this.eventRecordercopyProvider.waitTimesInitializationFetchWaitTimesConfigurationFailure(typeId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a0, code lost:
    
        if (displayRequiredAffiliationError(r3, r5, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c3, code lost:
    
        if (com.disney.wdpro.commons.monitor.LiveDataExtKt.sendValue(r4, r5, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c5, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleLocationSettingsError(Throwable th, Continuation<? super Unit> continuation) {
        C00601 c00601;
        String typeId;
        DineServerError dineServerError;
        List<DineServerError.Error> errors;
        if (continuation instanceof C00601) {
            c00601 = (C00601) continuation;
            int i = c00601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00601.label = i - Integer.MIN_VALUE;
            } else {
                c00601 = new C00601(continuation);
            }
        } else {
            c00601 = new C00601(continuation);
        }
        Object obj = c00601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00601.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            i0 i0Var = th instanceof i0 ? (i0) th : null;
            DineServerError.Error error = (i0Var == null || (dineServerError = (DineServerError) i0Var.getServiceError()) == null || (errors = dineServerError.getErrors()) == null) ? null : (DineServerError.Error) CollectionsKt.firstOrNull(errors);
            typeId = error != null ? error.getTypeId() : null;
            if (Intrinsics.areEqual(typeId, "REQUIRED_AFFILIATION_MISSING_ERROR")) {
                this.walkUpAnalyticsHelper.trackRequiredMissingAffiliations(error.getMissingAffiliationTitle(), error.getMissingAffiliationBody(), this.partySize, this.affiliations);
                String missingAffiliationTitle = error.getMissingAffiliationTitle();
                String missingAffiliationBody = error.getMissingAffiliationBody();
                c00601.L$0 = th;
                c00601.L$1 = SpillingKt.nullOutSpilledVariable(error);
                c00601.L$2 = typeId;
                c00601.label = 1;
            } else {
                SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediator = this.stateLiveData;
                WaitTimeFragmentState.DisplayError displayErrorStateDisplayError = stateDisplayError(new WalkUpErrorViewBinder.Model(null, null, null, 7, null));
                c00601.L$0 = th;
                c00601.L$1 = SpillingKt.nullOutSpilledVariable(error);
                c00601.L$2 = typeId;
                c00601.label = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = (String) c00601.L$2;
            Throwable th2 = (Throwable) c00601.L$0;
            ResultKt.throwOnFailure(obj);
            typeId = str;
            th = th2;
        }
        recordInitializationFailure(DineCheckInWaitTimesEventRecorder.ErrorType.FetchLocationSettings, z.a(th), this.eventRecordercopyProvider.waitTimesInitializationFetchLocationSettingsFailure(typeId));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidWaitTime(LocationWaitTime waitTime) {
        return waitTime != null && waitTime.getStatus() == LocationWaitTime.Status.Operating && waitTime.getQuotedWaitTime() >= 5 && waitTime.getQuotedWaitTime() <= this.copyProvider.getMaxWaitTimeInMinutes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoaderViewBinder.LoaderRecyclerModel loaderModel$lambda$0() {
        return new LoaderViewBinder.LoaderRecyclerModel(0, 0, -1, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onLocationServicesDisabled(Continuation<? super Unit> continuation) {
        recordInitializationFailure$default(this, DineCheckInWaitTimesEventRecorder.ErrorType.LocationServicesDisabled, null, this.eventRecordercopyProvider.getWaitTimesInitializationLocationServicesDisabledFailure(), 2, null);
        Object objSendValue = LiveDataExtKt.sendValue(this.stateLiveData, new WaitTimeFragmentState.DisplayLocationPermission(buildLocationServicesModel()), continuation);
        return objSendValue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendValue : Unit.INSTANCE;
    }

    private final void onPartySizeChanged(int partySize) {
        fetchWaitTime(partySize);
        this.partySize = partySize;
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00611(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordChangePartySizeBegin() {
        this.dineCheckInWaitTimesEventRecorder.changePartySize(new DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Begin(null, null, this.facilityId, this.partySize, this.eventRecordercopyProvider.getWaitTimesChangePartySizeBeginDescription(), 3, null));
    }

    private final void recordChangePartySizeFailure() {
        this.dineCheckInWaitTimesEventRecorder.changePartySize(new DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Failure(null, null, DineCheckInWaitTimesEventRecorder.ErrorType.WaitTimeModifiedByPartySize, null, this.facilityId, this.partySize, this.eventRecordercopyProvider.getWaitTimesChangeByPartySizeFailureDescription(), 3, null));
    }

    private final void recordChangePartySizeSuccessful() {
        this.dineCheckInWaitTimesEventRecorder.changePartySize(new DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Success(null, null, this.facilityId, this.partySize, this.eventRecordercopyProvider.getWaitTimesChangeByPartySizeSuccessfulDescription(), 3, null));
    }

    private final void recordContinueActionBegin() {
        this.dineCheckInWaitTimesEventRecorder.continueAction(new DineCheckInWaitTimesEventRecorder.ContinueActionParams.Begin(null, null, this.facilityId, this.partySize, this.eventRecordercopyProvider.getWaitTimesContinueActionBegin(), 3, null));
    }

    private final void recordContinueActionFailure(String errorDescription, DineCheckInWaitTimesEventRecorder.ErrorType errorType) {
        this.dineCheckInWaitTimesEventRecorder.continueAction(new DineCheckInWaitTimesEventRecorder.ContinueActionParams.Failure(null, null, errorType, errorDescription, this.facilityId, this.partySize, this.eventRecordercopyProvider.getWaitTimesContinueActionFailure(), 3, null));
    }

    private final void recordContinueActionSuccessful() {
        this.dineCheckInWaitTimesEventRecorder.continueAction(new DineCheckInWaitTimesEventRecorder.ContinueActionParams.Success(null, null, this.facilityId, this.partySize, this.eventRecordercopyProvider.getWaitTimesContinueActionSuccessful(), 3, null));
    }

    private final void recordInitializationBegin() {
        this.dineCheckInWaitTimesEventRecorder.initialization(new DineCheckInWaitTimesEventRecorder.InitializationParams.Begin(null, null, this.facilityId, this.partySize, this.eventRecordercopyProvider.getWaitTimesInitializationBeginDescription(), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordInitializationFailure(DineCheckInWaitTimesEventRecorder.ErrorType errorType, String errorDescription, String description) {
        this.dineCheckInWaitTimesEventRecorder.initialization(new DineCheckInWaitTimesEventRecorder.InitializationParams.Failure(null, null, errorType, errorDescription, this.facilityId, this.partySize, description, 3, null));
    }

    static /* synthetic */ void recordInitializationFailure$default(WaitTimeViewModel waitTimeViewModel, DineCheckInWaitTimesEventRecorder.ErrorType errorType, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        waitTimeViewModel.recordInitializationFailure(errorType, str, str2);
    }

    private final void recordInitializationSuccessful() {
        WalkUpSettings walkupSettings;
        WalkUpSettings walkupSettings2;
        DineCheckInWaitTimesEventRecorder dineCheckInWaitTimesEventRecorder = this.dineCheckInWaitTimesEventRecorder;
        String str = this.facilityId;
        int i = this.partySize;
        String waitTimesInitializationSuccessfulDescription = this.eventRecordercopyProvider.getWaitTimesInitializationSuccessfulDescription();
        LocationSettingsResponse locationSettingsResponse = this.locationSettings;
        Boolean boolValueOf = null;
        Boolean boolValueOf2 = (locationSettingsResponse == null || (walkupSettings2 = locationSettingsResponse.getWalkupSettings()) == null) ? null : Boolean.valueOf(walkupSettings2.getSuppressWaitTimes());
        LocationSettingsResponse locationSettingsResponse2 = this.locationSettings;
        if (locationSettingsResponse2 != null && (walkupSettings = locationSettingsResponse2.getWalkupSettings()) != null) {
            boolValueOf = Boolean.valueOf(walkupSettings.getEnablePartyNotification());
        }
        dineCheckInWaitTimesEventRecorder.initialization(new DineCheckInWaitTimesEventRecorder.InitializationParams.Success(null, null, str, i, waitTimesInitializationSuccessfulDescription, boolValueOf2, boolValueOf, 3, null));
    }

    private final void setExceededWaitTimeState() {
        EstimatedWaitTimeViewBinder.Model estimatedWaiTime;
        WaitTimeFragmentModelWrapper waitTimeFragmentModelWrapper = this.modelWrapper;
        if (waitTimeFragmentModelWrapper != null && (estimatedWaiTime = waitTimeFragmentModelWrapper.getEstimatedWaiTime()) != null) {
            estimatedWaiTime.setState(EstimatedWaitTimeViewBinder.Model.State.ExceededWaitTime);
            estimatedWaiTime.setMaxWaitTimeText(this.copyProvider.getMaxWaitTimeErrorText());
        }
        this.ctaLiveData.setValue(WaitTimeCtaState.DisableButton.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setIdleTimeLimit(int i, Continuation<? super Unit> continuation) {
        Object objSendValue = LiveDataExtKt.sendValue(this.stateLiveData, new WaitTimeFragmentState.SetIdleTimeLimit(i), continuation);
        return objSendValue == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendValue : Unit.INSTANCE;
    }

    public static /* synthetic */ void startFlow$default(WaitTimeViewModel waitTimeViewModel, String str, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        waitTimeViewModel.startFlow(str, i, z, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WaitTimeFragmentState.DisplayError stateDisplayError(com.disney.wdpro.commons.adapter.g model) {
        String errorTitle;
        x xVar = this.finderItem;
        if (xVar == null || (errorTitle = xVar.getName()) == null) {
            errorTitle = this.copyProvider.getErrorTitle();
        }
        return new WaitTimeFragmentState.DisplayError(model, errorTitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object storeReservations(ArrayList<Reservation> arrayList, Continuation<? super Unit> continuation) {
        Object objWriteList = this.walkUpListDataStorageManager.writeList(arrayList, com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager), continuation);
        return objWriteList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWriteList : Unit.INSTANCE;
    }

    private final CheckInSession updateCheckInSession() {
        x xVar;
        try {
            LocationSettingsResponse locationSettingsResponse = this.locationSettings;
            if (locationSettingsResponse == null || this.waitTimesResponse == null || (xVar = this.finderItem) == null) {
                recordContinueActionFailure(null, DineCheckInWaitTimesEventRecorder.ErrorType.CreateSessionError);
                return null;
            }
            if (locationSettingsResponse == null || xVar == null) {
                return null;
            }
            CheckInSession checkInSession = this.checkInSession;
            checkInSession.setDiningItem(null);
            checkInSession.setWaitTimesResponse(this.waitTimesResponse);
            checkInSession.setWaitTime(this.waitTimeFiltered);
            checkInSession.setProfile(this.profile);
            checkInSession.setRequestId(GeneralExtKt.buildRequesterId(this.appConfiguration));
            checkInSession.setConflictingReservation(this.conflictingReservation);
            checkInSession.setCompletionDeepLink(this.completionDeepLink);
            checkInSession.setWalkUpDistanceInMeters(this.distanceInMeters);
            checkInSession.init(xVar, locationSettingsResponse, null, QuestionnaireType.WALK_UP);
            return checkInSession;
        } catch (IllegalStateException e) {
            recordContinueActionFailure(z.a(e), DineCheckInWaitTimesEventRecorder.ErrorType.CreateSessionError);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:70:0x0195  */
    /* JADX WARN: Code duplicated, block: B:72:0x0199  */
    /* JADX WARN: Code duplicated, block: B:73:0x019e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0105, code lost:
    
        if (displayTitleMessageError(r1, r2, r7) == r8) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01fd, code lost:
    
        if (displayWaitTime(r1, r7) == r8) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object validateDynamicGeofenceAvailability(boolean z, Continuation<? super Unit> continuation) {
        C00621 c00621;
        Coordinates coordinates;
        Location location;
        WalkUpSettings walkupSettings;
        WalkUpSettings walkupSettings2;
        LocationSettingsResponse locationSettingsResponse;
        x xVar;
        Coordinates locationCoordinates;
        WalkUpSettings walkupSettings3;
        if (continuation instanceof C00621) {
            c00621 = (C00621) continuation;
            int i = c00621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00621.label = i - Integer.MIN_VALUE;
            } else {
                c00621 = new C00621(continuation);
            }
        } else {
            c00621 = new C00621(continuation);
        }
        C00621 c00622 = c00621;
        Object obj = c00622.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00622.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Location lastLocation = com.disney.wdpro.commons.monitor.l.getLastLocation(this.locationMonitor, this.dineCheckInConfiguration, true);
            LocationSettingsResponse locationSettingsResponse2 = this.locationSettings;
            if (locationSettingsResponse2 == null || (walkupSettings2 = locationSettingsResponse2.getWalkupSettings()) == null || (locationCoordinates = walkupSettings2.getLocationCoordinates()) == null) {
                x xVar2 = this.finderItem;
                if (xVar2 != null) {
                    Coordinates locationCoordinates2 = FinderExtKt.getLocationCoordinates(xVar2);
                    coordinates = locationCoordinates2;
                } else {
                    coordinates = null;
                }
            } else {
                coordinates = locationCoordinates2;
            }
            this.distanceInMeters = Boxing.boxFloat(tq.a.b(coordinates, lastLocation != null ? tq.a.f(lastLocation) : null));
            AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase = this.waitTimeUseCases.getAllowToJoinTheWalkUpListUseCase();
            LocationSettingsResponse locationSettingsResponse3 = this.locationSettings;
            WalkUpSettings walkupSettings4 = locationSettingsResponse3 != null ? locationSettingsResponse3.getWalkupSettings() : null;
            Float f = this.distanceInMeters;
            LocationWaitTime locationWaitTime = this.waitTimeFiltered;
            boolean zInvoke = allowToJoinTheWalkUpListUseCase.invoke(walkupSettings4, f, locationWaitTime != null ? Boxing.boxInt(locationWaitTime.getQuotedWaitTime()) : null);
            LocationSettingsResponse locationSettingsResponse4 = this.locationSettings;
            if (locationSettingsResponse4 != null && (walkupSettings = locationSettingsResponse4.getWalkupSettings()) != null && walkupSettings.getAreQuestionnaireComponentsEmpty()) {
                recordInitializationFailure$default(this, DineCheckInWaitTimesEventRecorder.ErrorType.QuestionnaireModulesEmpty, null, this.copyProvider.getWalkUpErrorJoinCapacityErrorMessage(), 2, null);
                String walkUpErrorJoinCapacityErrorTitle = this.copyProvider.getWalkUpErrorJoinCapacityErrorTitle();
                String walkUpErrorJoinCapacityErrorMessage = this.copyProvider.getWalkUpErrorJoinCapacityErrorMessage();
                c00622.L$0 = SpillingKt.nullOutSpilledVariable(lastLocation);
                c00622.L$1 = SpillingKt.nullOutSpilledVariable(coordinates);
                c00622.Z$0 = z;
                c00622.Z$1 = zInvoke;
                c00622.label = 1;
            } else if (this.dineCheckInConfiguration.getByPassGeolocation() || zInvoke) {
                this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.InRange(null, null, this.facilityId, 3, null));
                if (z) {
                    recordChangePartySizeSuccessful();
                } else {
                    x xVar3 = this.finderItem;
                    if (xVar3 != null) {
                        this.walkUpAnalyticsHelper.trackWaitTimeState(this.facilityId, xVar3, this.partySize, this.affiliations);
                        c00622.L$0 = SpillingKt.nullOutSpilledVariable(lastLocation);
                        c00622.L$1 = SpillingKt.nullOutSpilledVariable(coordinates);
                        c00622.L$2 = SpillingKt.nullOutSpilledVariable(xVar3);
                        c00622.Z$0 = z;
                        c00622.Z$1 = zInvoke;
                        c00622.I$0 = 0;
                        c00622.label = 2;
                    }
                }
            } else {
                this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.TooFar(null, null, this.facilityId, 3, null));
                recordInitializationFailure$default(this, DineCheckInWaitTimesEventRecorder.ErrorType.LocationNotInRange, null, this.eventRecordercopyProvider.getWaitTimesInitializationLocationNotInRangeFailure(), 2, null);
                if (z) {
                    recordChangePartySizeFailure();
                } else {
                    SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediator = this.stateLiveData;
                    WaitTimeFragmentState.DisplayError displayErrorStateDisplayError = stateDisplayError(new WaitTimeGenericErrorDA.Model(this.copyProvider.getWalkUpReservationTooFarAlertTitle(), this.copyProvider.getWalkUpReservationTooFarAlertMessage(), this.copyProvider.getClose(), null, null, null, 0L, null, 248, null));
                    c00622.L$0 = lastLocation;
                    c00622.L$1 = SpillingKt.nullOutSpilledVariable(coordinates);
                    c00622.Z$0 = z;
                    c00622.Z$1 = zInvoke;
                    c00622.label = 3;
                    if (LiveDataExtKt.sendValue(singleLiveEventMediator, displayErrorStateDisplayError, c00622) != coroutine_suspended) {
                        location = lastLocation;
                        locationSettingsResponse = this.locationSettings;
                        if (locationSettingsResponse != null) {
                            xVar = this.finderItem;
                            if (xVar != null) {
                                locationCoordinates = FinderExtKt.getLocationCoordinates(xVar);
                            } else {
                                locationCoordinates = null;
                            }
                        } else {
                            xVar = this.finderItem;
                            if (xVar != null) {
                                locationCoordinates = FinderExtKt.getLocationCoordinates(xVar);
                            } else {
                                locationCoordinates = null;
                            }
                        }
                        this.walkUpAnalyticsHelper.trackUserAlertYouAreTooFar(this.copyProvider, tq.a.b(locationCoordinates, location != null ? tq.a.f(location) : null), this.partySize);
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i2 == 2) {
            ResultKt.throwOnFailure(obj);
            recordInitializationSuccessful();
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            location = (Location) c00622.L$0;
            ResultKt.throwOnFailure(obj);
            locationSettingsResponse = this.locationSettings;
            if (locationSettingsResponse != null || (walkupSettings3 = locationSettingsResponse.getWalkupSettings()) == null || (locationCoordinates = walkupSettings3.getLocationCoordinates()) == null) {
                xVar = this.finderItem;
                if (xVar != null) {
                    locationCoordinates = FinderExtKt.getLocationCoordinates(xVar);
                } else {
                    locationCoordinates = null;
                }
            }
            this.walkUpAnalyticsHelper.trackUserAlertYouAreTooFar(this.copyProvider, tq.a.b(locationCoordinates, location != null ? tq.a.f(location) : null), this.partySize);
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object validateDynamicGeofenceAvailability$default(WaitTimeViewModel waitTimeViewModel, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return waitTimeViewModel.validateDynamicGeofenceAvailability(z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateLocationAcceptingWalkUps() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00631(null), 2, (Object) null);
    }

    private final void validateLocationPermission(boolean locationPermissionGranted) {
        this.stateLiveData.setValue(new WaitTimeFragmentState.DisplayLoader((com.disney.wdpro.commons.adapter.g) this.loaderModel.getValue()));
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00641(locationPermissionGranted, null), 2, (Object) null);
    }

    private final void validateWaitTime() {
        EstimatedWaitTimeViewBinder.Model estimatedWaiTime;
        String strValueOf;
        LocationWaitTime locationWaitTime = this.waitTimeFiltered;
        if (locationWaitTime != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[locationWaitTime.getStatus().ordinal()];
            if (i == 1) {
                setExceededWaitTimeState();
            } else if (i != 2) {
                this.ctaLiveData.setValue(WaitTimeCtaState.DisableButton.INSTANCE);
            } else if (locationWaitTime.getQuotedWaitTime() <= this.copyProvider.getMaxWaitTimeInMinutes()) {
                WalkUpWaitTimeText waitTime = getWaitTime();
                WaitTimeFragmentModelWrapper waitTimeFragmentModelWrapper = this.modelWrapper;
                if (waitTimeFragmentModelWrapper != null && (estimatedWaiTime = waitTimeFragmentModelWrapper.getEstimatedWaiTime()) != null) {
                    estimatedWaiTime.setState(EstimatedWaitTimeViewBinder.Model.State.Display);
                    LocationWaitTime locationWaitTime2 = this.oldWaitTimeFiltered;
                    if (locationWaitTime2 != null) {
                        strValueOf = String.valueOf(locationWaitTime2 != null ? Integer.valueOf(locationWaitTime2.getQuotedWaitTime()) : null);
                    } else {
                        strValueOf = null;
                    }
                    estimatedWaiTime.setOldWaitTime(strValueOf);
                    estimatedWaiTime.setNewWaitTime(waitTime.getValueText());
                    String unitText = waitTime.getUnitText();
                    if (unitText == null) {
                        unitText = "";
                    }
                    estimatedWaiTime.setEstimatedWaitTimeUnit(unitText);
                }
                this.ctaLiveData.setValue(WaitTimeCtaState.EnableButton.INSTANCE);
            } else {
                setExceededWaitTimeState();
            }
        } else {
            setExceededWaitTimeState();
        }
        SingleLiveEventMediator<WaitTimeFragmentState> singleLiveEventMediator = this.stateLiveData;
        WaitTimeFragmentModelWrapper waitTimeFragmentModelWrapper2 = this.modelWrapper;
        singleLiveEventMediator.setValue(waitTimeFragmentModelWrapper2 != null ? new WaitTimeFragmentState.UpdateWaitTime(waitTimeFragmentModelWrapper2) : null);
    }

    @NotNull
    public final SingleLiveEventMediator<WaitTimeCtaState> getCtaLiveData$dinecheckin_release() {
        return this.ctaLiveData;
    }

    @NotNull
    public final m0<WaitTimeCtaState> getCtaStateLiveData$dinecheckin_release() {
        return this.ctaLiveData;
    }

    @NotNull
    /* JADX INFO: renamed from: getStateLiveData$dinecheckin_release, reason: collision with other method in class */
    public final SingleLiveEventMediator<WaitTimeFragmentState> m221getStateLiveData$dinecheckin_release() {
        return this.stateLiveData;
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeHeaderViewBinder.Actions
    public void onCloseButtonClicked() {
        this.navigator.finishWaitTimeScreen();
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.wait.adapter.ConflictWalkUpCardViewBinder.Actions
    public void onConflictReservationCardSelected(@NotNull ConflictWalkUpCardViewBinder.Model item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isConflictingReservation()) {
            this.navigator.finishWaitTimeScreen();
        } else {
            x xVar = this.finderItem;
            if (xVar != null) {
                i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new WaitTimeViewModel$onConflictReservationCardSelected$1$1(this, xVar, null), 2, (Object) null);
            }
        }
        this.walkUpAnalyticsHelper.trackChooseReservation(this.finderItem, item, this.conflictingReservationFinderItem);
    }

    public final void onContinueCtaClicked() {
        recordContinueActionBegin();
        CheckInSession checkInSessionUpdateCheckInSession = updateCheckInSession();
        if (checkInSessionUpdateCheckInSession == null) {
            i.d(s1.a(this), this.dispatcherProvider.main(), (r0) null, new WaitTimeViewModel$onContinueCtaClicked$2$1(this, null), 2, (Object) null);
            return;
        }
        this.walkUpListActivityNavigator.navigateToQuestionnaireScreen(checkInSessionUpdateCheckInSession);
        this.walkUpAnalyticsHelper.trackWaitTimeContinueAction(this.finderItem, this.waitTimeFiltered, this.partySize);
        recordContinueActionSuccessful();
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.wait.adapter.WalkUpErrorViewBinder.Actions
    public void onErrorTryAgainButtonClicked() {
        startFlow(this.facilityId, this.partySize, this.isLocationPermissionGranted, this.completionDeepLink);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeGenericErrorDA.Actions
    public void onGenericErrorCloseButtonClicked() {
        this.walkUpAnalyticsHelper.trackErrorCloseAction(this.finderItem);
        this.navigator.finishWaitTimeScreen();
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeGenericErrorDA.Actions
    public void onGenericErrorMoreRestaurantsButtonClicked() {
        this.walkUpAnalyticsHelper.trackErrorViewMoreAction(this.finderItem);
        this.navigator.navigateToWalkUpListScreen();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker.Listener
    public void onMinusButtonClicked(int currentValue) {
        onPartySizeChanged(currentValue);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker.Listener
    public void onPlusButtonClicked(int currentValue) {
        onPartySizeChanged(currentValue);
    }

    public final void recordPermissionDeniedEvent() {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.PermissionDenied(null, null, this.facilityId, 3, null));
    }

    public final void recordPermissionDisabledEvent() {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.LocationDisabled(null, null, this.facilityId, 3, null));
    }

    public final void recordPermissionEnabledEvent() {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.LocationEnabled(null, null, this.facilityId, 3, null));
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA.ActionListener
    public void requestPermission() {
        this.stateLiveData.setValue(WaitTimeFragmentState.RequestLocationPermission.INSTANCE);
        this.walkUpAnalyticsHelper.trackEnableLocationServices();
    }

    public final void startFlow(@NotNull String facilityId, int partySize, boolean isLocationPermissionGranted, @Nullable String completionDeepLink) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.facilityId = facilityId;
        if (partySize != 0) {
            this.isPartySizeSelected = true;
        } else {
            this.isPartySizeSelected = false;
            partySize = this.copyProvider.getDefaultPartySize();
        }
        this.partySize = partySize;
        recordInitializationBegin();
        this.completionDeepLink = completionDeepLink;
        this.isLocationPermissionGranted = isLocationPermissionGranted;
        fetchProfileAndAffiliations();
        validateLocationPermission(isLocationPermissionGranted);
    }

    @NotNull
    public final m0<WaitTimeFragmentState> getStateLiveData$dinecheckin_release() {
        return this.stateLiveData;
    }
}
