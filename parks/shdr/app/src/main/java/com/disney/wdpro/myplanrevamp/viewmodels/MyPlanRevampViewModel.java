package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.ParkHoursManager;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.util.WaitTimesUpdateTask;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.constants.MyPlanListTopBannerType;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.model.CommonConfiguration;
import com.disney.wdpro.myplanrevamp.model.EarlyEntryItem;
import com.disney.wdpro.myplanrevamp.model.MyPlanCheckInResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanEditResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanReminderModel;
import com.disney.wdpro.myplanrevamp.model.MyPlanUpcomingResponse;
import com.disney.wdpro.myplanrevamp.model.Plan;
import com.disney.wdpro.myplanrevamp.model.PlanItem;
import com.disney.wdpro.myplanrevamp.model.PremierItem;
import com.disney.wdpro.myplanrevamp.model.UpcomingData;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanListUtil;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory;
import com.disney.wdpro.myplanrevamp.utlis.ParkHoursUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.ReminderSettingConfig;
import com.disney.wdpro.support.calendar.mulan_calender.util.DateUtil;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.SHDRTime;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import dagger.Lazy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 µ\u00012\u00020\u00012\u00020\u0002:\u0004´\u0001µ\u0001B_\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010p\u001a\u00020qH\u0007J\b\u0010r\u001a\u00020qH\u0007J\u0006\u0010s\u001a\u00020qJ\u000e\u0010Q\u001a\u00020q2\u0006\u0010t\u001a\u00020EJ\u000e\u0010u\u001a\u00020q2\u0006\u0010t\u001a\u00020EJ\b\u0010v\u001a\u00020qH\u0002J\u0016\u0010#\u001a\u00020q2\u0006\u0010t\u001a\u00020E2\u0006\u0010w\u001a\u00020EJ\u0014\u0010x\u001a\u00020q2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020E0zJ\u0006\u0010{\u001a\u00020qJ\u0006\u0010|\u001a\u00020qJ\u000e\u0010}\u001a\u00020q2\u0006\u0010~\u001a\u00020\u007fJ\u0010\u0010\u0080\u0001\u001a\u00020q2\u0007\u0010\u0081\u0001\u001a\u00020EJ\u0010\u0010\u0082\u0001\u001a\u00020q2\u0007\u0010\u0083\u0001\u001a\u00020KJ\u0019\u0010\u0084\u0001\u001a\u00020q2\u0007\u0010\u0083\u0001\u001a\u00020K2\u0007\u0010\u0085\u0001\u001a\u00020EJ\u0007\u0010\u0086\u0001\u001a\u00020qJ\u0010\u0010\u0087\u0001\u001a\u00020q2\u0007\u0010\u0088\u0001\u001a\u00020WJ\u0019\u0010\u0089\u0001\u001a\u00020q2\u0007\u0010\u008a\u0001\u001a\u00020W2\u0007\u0010\u008b\u0001\u001a\u00020WJ\u0007\u0010\u008c\u0001\u001a\u00020qJ\u0007\u0010\u008d\u0001\u001a\u00020qJ\u0007\u0010\u008e\u0001\u001a\u00020qJ\u0007\u0010\u008f\u0001\u001a\u00020qJ\u0007\u0010\u0090\u0001\u001a\u00020qJ\u0007\u0010\u0091\u0001\u001a\u00020WJ\u0007\u0010\u0092\u0001\u001a\u00020qJ\u0013\u0010\u0093\u0001\u001a\u00020q2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0007J\u0013\u0010\u0096\u0001\u001a\u00020q2\b\u0010\u0094\u0001\u001a\u00030\u0097\u0001H\u0007J\u0013\u0010\u0098\u0001\u001a\u00020q2\b\u0010\u0094\u0001\u001a\u00030\u0099\u0001H\u0007J\u0013\u0010\u009a\u0001\u001a\u00020q2\b\u0010\u0094\u0001\u001a\u00030\u009b\u0001H\u0007J\u0012\u0010\u009c\u0001\u001a\u00020q2\u0007\u0010\u0094\u0001\u001a\u00020-H\u0007J\u0012\u0010\u009d\u0001\u001a\u00020q2\u0007\u0010\u0094\u0001\u001a\u000201H\u0007J\u0012\u0010\u009e\u0001\u001a\u00020q2\u0007\u0010\u0094\u0001\u001a\u000205H\u0007J\u0014\u0010\u009f\u0001\u001a\u00020q2\t\u0010\u0094\u0001\u001a\u0004\u0018\u000109H\u0007J\u0012\u0010 \u0001\u001a\u00020q2\u0007\u0010\u0094\u0001\u001a\u00020=H\u0007J\u0012\u0010¡\u0001\u001a\u00020q2\u0007\u0010\u0094\u0001\u001a\u00020AH\u0007J\u0013\u0010¢\u0001\u001a\u00020q2\b\u0010\u0094\u0001\u001a\u00030£\u0001H\u0007J\t\u0010¤\u0001\u001a\u00020qH\u0014J7\u0010¥\u0001\u001a\u00020q2\t\u0010¦\u0001\u001a\u0004\u0018\u00010W2\n\u0010§\u0001\u001a\u0005\u0018\u00010¨\u00012\u000f\u0010©\u0001\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010zH\u0002¢\u0006\u0003\u0010ª\u0001J\u0014\u0010«\u0001\u001a\u00020q2\t\u0010¬\u0001\u001a\u0004\u0018\u00010KH\u0002J\u0007\u0010\u00ad\u0001\u001a\u00020qJ3\u0010T\u001a\u00020q2\u0007\u0010®\u0001\u001a\u00020E2\b\u0010¯\u0001\u001a\u00030°\u00012\n\b\u0002\u0010±\u0001\u001a\u00030²\u00012\n\b\u0002\u0010³\u0001\u001a\u00030²\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e8F¢\u0006\u0006\u001a\u0004\b#\u0010 R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001e8F¢\u0006\u0006\u001a\u0004\b'\u0010 R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001e8F¢\u0006\u0006\u001a\u0004\b+\u0010 R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u001e8F¢\u0006\u0006\u001a\u0004\b/\u0010 R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002010\u001e8F¢\u0006\u0006\u001a\u0004\b3\u0010 R\u0014\u00104\u001a\b\u0012\u0004\u0012\u0002050\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002050\u001e8F¢\u0006\u0006\u001a\u0004\b7\u0010 R\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002090\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u001e8F¢\u0006\u0006\u001a\u0004\b;\u0010 R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u001e8F¢\u0006\u0006\u001a\u0004\b?\u0010 R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u001e8F¢\u0006\u0006\u001a\u0004\bC\u0010 R\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u001e8F¢\u0006\u0006\u001a\u0004\bG\u0010 R \u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K0I0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020K0I0\u001e¢\u0006\b\n\u0000\u001a\u0004\bM\u0010 R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\u001e8F¢\u0006\u0006\u001a\u0004\bQ\u0010 R\u0016\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0\u001e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010 R\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020W0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u001e¢\u0006\b\n\u0000\u001a\u0004\bY\u0010 R\u0013\u0010Z\u001a\u0004\u0018\u00010K8F¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020_0^X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0^0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010b\u001a\b\u0012\u0004\u0012\u00020a0^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010c\u001a\b\u0012\u0004\u0012\u00020a0^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020a0^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010e\u001a\b\u0012\u0004\u0012\u00020a0^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010g\u001a\b\u0012\u0004\u0012\u00020a0^X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0^0\u001e8F¢\u0006\u0006\u001a\u0004\bi\u0010 R\u001a\u0010j\u001a\u00020kX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006¶\u0001"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "parkHoursManager", "Lcom/disney/wdpro/facilityui/manager/ParkHoursManager;", "waitTimesUpdateTaskLazy", "Ldagger/Lazy;", "Lcom/disney/wdpro/facilityui/util/WaitTimesUpdateTask;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "bus", "Lcom/squareup/otto/StickyEventBus;", "time", "Lcom/disney/wdpro/support/util/SHDRTime;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/facilityui/manager/ParkHoursManager;Ldagger/Lazy;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/support/util/SHDRTime;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "_upComingPlan", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanUpcomingResponse;", "upComingPlan", "Landroidx/lifecycle/LiveData;", "getUpComingPlan", "()Landroidx/lifecycle/LiveData;", "_queryPlan", "queryPlan", "getQueryPlan", "_editPlan", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanEditResponse;", "editPlan", "getEditPlan", "_checkInPlan", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanCheckInResponse;", "checkInPlan", "getCheckInPlan", "_waitTimes", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "waitTimes", "getWaitTimes", "_schedules", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "schedules", "getSchedules", "_groupTicket", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityTicketQueryEvent;", "groupTicket", "getGroupTicket", "_facilityFacets", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityFacetQueryEvent;", FinderInfoWindowDialogFragment.FACILITY_FACETS, "getFacilityFacets", "_facilityCoupon", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityCouponQueryEvent;", "facilityCoupon", "getFacilityCoupon", "_parkHours", "Lcom/disney/wdpro/facilityui/manager/ParkHoursManager$ParkHoursEvent;", "parkHours", "getParkHours", "_openParkTime", "", "openParkTime", "getOpenParkTime", "_topBannerTypeLiveData", "Lkotlin/Pair;", "Lcom/disney/wdpro/myplanrevamp/constants/MyPlanListTopBannerType;", "Lcom/disney/wdpro/myplanrevamp/model/Plan;", "topBannerTypeLiveData", "getTopBannerTypeLiveData", "_upsell", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanUpsellResponse;", MyPlanTrackingConstants.VALUE_UPSELL, "getUpsell", "_showToast", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "showToast", "getShowToast", "_itemNumber", "", "itemNumber", "getItemNumber", "getCurrentPlanData", "getGetCurrentPlanData", "()Lcom/disney/wdpro/myplanrevamp/model/Plan;", "finderItems", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "_items", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "planFacilityItems", "excludeEarlyFacilityItems", "planFacilityForRevertItems", "planFacilityForPurchasedItems", "currentUpcomingPlanData", "_deleteItems", FacilityTypeSelectorFragment.ITEMS_ARGS, "getItems", SessionDescription.ATTR_CONTROL, "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel$ItemControl;", "getControl", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel$ItemControl;", "setControl", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel$ItemControl;)V", "onResume", "", "onPause", "getUpcomingPlan", "planId", "closeUpsell", "fetchFacilityItemFromDB", "planDate", "getFinderListByIds", "ids", "", "clearUiItems", "resetItemNumber", "fetchParkHoursInformation", RtspHeaders.DATE, "Ljava/util/Date;", "fetchSHDRParkHours", ParkHoursFragment.KEY_SELECTED_DATE, "postEditPlan", "plan", "postPlanCheckIn", "cardId", "loadMoreItems", "deleteItem", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "moveItemDone", "fromPosition", "toPosition", "enterEditMode", "enterNormalMode", "clearExcludeEarlyFacilityList", "revertToNormalMode", "enterOnlyPurchasedItemMode", "getItemSize", "updatePlanListTopBanner", "onMyPlanUpcomingEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanUpcomingEvent;", "onMyPlanQueryEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanQueryEvent;", "onMyPlanEditEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanEditPlanEvent;", "onMyPlanCheckInEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCheckInEvent;", "onWaitTimesEvent", "onSchedulesUpdateEvent", "onGroupedFacilityTicket", "onGroupedFacilityFacet", "onGroupedFacilityCouponQueryEvent", "onParkHoursEvent", "onUpsellEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$UpsellEvent;", "onCleared", "trackingDSPBannerEvent", "planWindow", "commonConfiguration", "Lcom/disney/wdpro/myplanrevamp/model/CommonConfiguration;", "planItems", "(Ljava/lang/Integer;Lcom/disney/wdpro/myplanrevamp/model/CommonConfiguration;Ljava/util/List;)V", "refreshPlanListTopBanner", "planData", "transformFinderItem", "message", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "isShowCloseBtn", "", "isShowNotNetworkToast", "ItemControl", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanRevampViewModel extends ViewModel implements LifecycleObserver {
    private static final String SHDRThemeParkId = "desShanghaiDisneyland;entityType=theme-park;destination=shdr";
    private static final String TAG_24_HOUR_FORMAT_KEY = "HH:mm";
    private final MutableLiveData _checkInPlan;
    private List<PlanItem> _deleteItems;
    private final MutableLiveData _editPlan;
    private final MutableLiveData _facilityCoupon;
    private final MutableLiveData _facilityFacets;
    private final MutableLiveData _groupTicket;
    private final MutableLiveData _itemNumber;
    private final MutableLiveData _items;
    private final MutableLiveData _openParkTime;
    private final MutableLiveData _parkHours;
    private final MutableLiveData _queryPlan;
    private final MutableLiveData _schedules;
    private final MutableLiveData _showToast;
    private final MutableLiveData _topBannerTypeLiveData;
    private final MutableLiveData _upComingPlan;
    private final MutableLiveData _upsell;
    private final MutableLiveData _waitTimes;
    private final ACPUtils acpUtils;
    private final AuthenticationManager authenticationManager;
    private final StickyEventBus bus;
    private final Context context;
    private ItemControl control;
    private Plan currentUpcomingPlanData;
    private List<PlanItem> excludeEarlyFacilityItems;
    private final FacilityUIManager facilityUIManager;
    private List<FinderItem> finderItems;
    private final LiveData itemNumber;
    private final MyPlanTrackingHelper myPlanTrackingHelper;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private final ParkHoursManager parkHoursManager;
    private List<PlanItem> planFacilityForPurchasedItems;
    private List<PlanItem> planFacilityForRevertItems;
    private List<PlanItem> planFacilityItems;
    private final LiveData showToast;
    private final SHDRTime time;
    private final LiveData topBannerTypeLiveData;
    private final Lazy waitTimesUpdateTaskLazy;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel$ItemControl;", "", "<init>", "(Ljava/lang/String;I)V", "Add", "Edit", "Delete", "Move", "OnlyPurchased", "Undefined", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ItemControl {
        Add,
        Edit,
        Delete,
        Move,
        OnlyPurchased,
        Undefined;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanRevampViewModel$refreshPlanListTopBanner$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanRevampViewModel$refreshPlanListTopBanner$1", f = "MyPlanRevampViewModel.kt", l = {434}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Boolean $isOnDay;
        final /* synthetic */ Plan $planData;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Plan plan, Boolean bool, Continuation continuation) {
            super(2, continuation);
            this.$planData = plan;
            this.$isOnDay = bool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MyPlanRevampViewModel.this.new AnonymousClass1(this.$planData, this.$isOnDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            AnonymousClass1 anonymousClass1;
            int i;
            String needShowSettingNumber;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ReminderSettingConfig myPlanShowTimeReminderConfig = MyPlanRevampViewModel.this.acpUtils.getMyPlanShowTimeReminderConfig();
                int i3 = (myPlanShowTimeReminderConfig == null || (needShowSettingNumber = myPlanShowTimeReminderConfig.getNeedShowSettingNumber()) == null) ? 0 : Integer.parseInt(needShowSettingNumber);
                MyPlanReminderAdaptationFactory myPlanReminderAdaptationFactory = MyPlanReminderAdaptationFactory.INSTANCE;
                Context context = MyPlanRevampViewModel.this.context;
                SHDRTime sHDRTime = MyPlanRevampViewModel.this.time;
                FacilityUIManager facilityUIManager = MyPlanRevampViewModel.this.facilityUIManager;
                Plan plan = this.$planData;
                this.I$0 = i3;
                this.label = 1;
                anonymousClass1 = this;
                Object objBuildMyPlanReminderList = myPlanReminderAdaptationFactory.buildMyPlanReminderList(context, sHDRTime, facilityUIManager, plan, anonymousClass1);
                if (objBuildMyPlanReminderList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i3;
                obj = objBuildMyPlanReminderList;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass1 = this;
            }
            List<MyPlanReminderModel> list = (List) obj;
            if (list.isEmpty() || list.size() < i || !Intrinsics.areEqual(anonymousClass1.$isOnDay, Boxing.boxBoolean(true))) {
                MyPlanRevampViewModel.this._topBannerTypeLiveData.setValue(new Pair(Intrinsics.areEqual(anonymousClass1.$isOnDay, Boxing.boxBoolean(true)) ? MyPlanListTopBannerType.OnDay : MyPlanListTopBannerType.PreArrival, anonymousClass1.$planData));
            } else {
                anonymousClass1.$planData.setFacilityReminderList(list);
                MyPlanRevampViewModel.this._topBannerTypeLiveData.setValue(new Pair(MyPlanListTopBannerType.Reminder, anonymousClass1.$planData));
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public MyPlanRevampViewModel(Context context, MyPlanViewAssemble myPlanViewAssemble, FacilityUIManager facilityUIManager, ParkHoursManager parkHoursManager, Lazy waitTimesUpdateTaskLazy, AuthenticationManager authenticationManager, StickyEventBus bus, SHDRTime time, ACPUtils acpUtils, MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(parkHoursManager, "parkHoursManager");
        Intrinsics.checkNotNullParameter(waitTimesUpdateTaskLazy, "waitTimesUpdateTaskLazy");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "myPlanTrackingHelper");
        this.context = context;
        this.myPlanViewAssemble = myPlanViewAssemble;
        this.facilityUIManager = facilityUIManager;
        this.parkHoursManager = parkHoursManager;
        this.waitTimesUpdateTaskLazy = waitTimesUpdateTaskLazy;
        this.authenticationManager = authenticationManager;
        this.bus = bus;
        this.time = time;
        this.acpUtils = acpUtils;
        this.myPlanTrackingHelper = myPlanTrackingHelper;
        this._upComingPlan = new MutableLiveData();
        this._queryPlan = new MutableLiveData();
        this._editPlan = new MutableLiveData();
        this._checkInPlan = new MutableLiveData();
        this._waitTimes = new MutableLiveData();
        this._schedules = new MutableLiveData();
        this._groupTicket = new MutableLiveData();
        this._facilityFacets = new MutableLiveData();
        this._facilityCoupon = new MutableLiveData();
        this._parkHours = new MutableLiveData();
        this._openParkTime = new MutableLiveData();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._topBannerTypeLiveData = mutableLiveData;
        this.topBannerTypeLiveData = mutableLiveData;
        this._upsell = new MutableLiveData();
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._showToast = mutableLiveData2;
        this.showToast = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._itemNumber = mutableLiveData3;
        this.itemNumber = mutableLiveData3;
        this.finderItems = new ArrayList();
        this._items = new MutableLiveData();
        this.planFacilityItems = new ArrayList();
        this.excludeEarlyFacilityItems = new ArrayList();
        this.planFacilityForRevertItems = new ArrayList();
        this.planFacilityForPurchasedItems = new ArrayList();
        this._deleteItems = new ArrayList();
        this.control = ItemControl.Undefined;
        bus.register(this);
    }

    private final void fetchFacilityItemFromDB() {
        this.facilityUIManager.lookupSchedules();
        this.facilityUIManager.lookupGroupedTickets();
        this.facilityUIManager.lookupGroupedFacets();
        this.facilityUIManager.lookupGroupedCoupons();
    }

    private final void refreshPlanListTopBanner(Plan planData) {
        if (planData == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(planData, planData.getOnDay(), null), 3, null);
    }

    private final void showToast(String message, MulanBanner.BannerType bannerType, boolean isShowCloseBtn, boolean isShowNotNetworkToast) {
        this._showToast.setValue(new ToastCopyCase(message, bannerType, isShowCloseBtn, isShowNotNetworkToast));
    }

    static /* synthetic */ void showToast$default(MyPlanRevampViewModel myPlanRevampViewModel, String str, MulanBanner.BannerType bannerType, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        myPlanRevampViewModel.showToast(str, bannerType, z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    private final void trackingDSPBannerEvent(Integer planWindow, CommonConfiguration commonConfiguration, List<PlanItem> planItems) {
        Integer num;
        String id;
        String dSPTimeSlot;
        if (planItems != null) {
            Iterator<T> it = planItems.iterator();
            while (it.hasNext()) {
                FinderItem finderItem = ((PlanItem) it.next()).getFinderItem();
                if (finderItem == null || (id = finderItem.getId()) == null || (dSPTimeSlot = PropertyUtil.getDSPTimeSlot(id, this.context)) == null || dSPTimeSlot.length() == 0) {
                    num = planWindow;
                } else {
                    if (TextUtils.isEmpty(commonConfiguration != null ? commonConfiguration.getPromptMessageForDSP() : null)) {
                        num = planWindow;
                    } else {
                        if (TextUtils.isEmpty(commonConfiguration != null ? commonConfiguration.getIconPictureForDSP() : null)) {
                            num = planWindow;
                        } else {
                            if (TextUtils.isEmpty(commonConfiguration != null ? commonConfiguration.getLandingPageLinkForDSP() : null)) {
                                num = planWindow;
                            } else {
                                num = planWindow;
                                MyPlanTrackingHelper.trackingBannerViewEvent$default(this.myPlanTrackingHelper, MyPlanTrackingConstants.MYPLAN_DSP_RESERVATION_BANNER_NAME, Boolean.FALSE, num, id, null, 16, null);
                            }
                        }
                    }
                }
                planWindow = num;
            }
        }
    }

    public final void clearExcludeEarlyFacilityList() {
        this.excludeEarlyFacilityItems.clear();
    }

    public final void clearUiItems() {
        this.planFacilityItems.clear();
        this.finderItems.clear();
    }

    public final void closeUpsell(String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        this.myPlanViewAssemble.closeUpsell(planId);
    }

    public final void deleteItem(int position) {
        this.control = ItemControl.Delete;
        if (!this.excludeEarlyFacilityItems.isEmpty()) {
            this._deleteItems.add(this.excludeEarlyFacilityItems.remove(position));
            this._items.setValue(CollectionsKt.toMutableList((Collection) this.excludeEarlyFacilityItems));
        } else {
            if (this.planFacilityItems.isEmpty()) {
                return;
            }
            this._deleteItems.add(this.planFacilityItems.remove(position));
            this._items.setValue(CollectionsKt.toMutableList((Collection) this.planFacilityItems));
        }
    }

    public final void enterEditMode() {
        List<PlanItem> arrayList;
        this.control = ItemControl.Edit;
        this._deleteItems.clear();
        Iterator<PlanItem> it = this.planFacilityItems.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getIndex() == 1) {
                break;
            } else {
                i++;
            }
        }
        clearExcludeEarlyFacilityList();
        if (i > 0) {
            List<PlanItem> list = this.planFacilityItems;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((PlanItem) obj).getIndex() > 0) {
                    arrayList2.add(obj);
                }
            }
            this.excludeEarlyFacilityItems = CollectionsKt.toMutableList((Collection) arrayList2);
        }
        MutableLiveData mutableLiveData = this._items;
        if (i == -1) {
            arrayList = new ArrayList<>();
        } else {
            List<PlanItem> list2 = this.excludeEarlyFacilityItems;
            if (list2.isEmpty()) {
                list2 = this.planFacilityItems;
            }
            arrayList = list2;
        }
        mutableLiveData.setValue(arrayList);
        this.planFacilityForRevertItems.clear();
        this.planFacilityForRevertItems.addAll(this.planFacilityItems);
    }

    public final void enterNormalMode() {
        loadMoreItems();
    }

    public final void enterOnlyPurchasedItemMode() {
        this.control = ItemControl.OnlyPurchased;
        this.planFacilityForPurchasedItems.clear();
        List<PlanItem> list = this.planFacilityItems;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PlanItem) obj).isPurchaseItem()) {
                arrayList.add(obj);
            }
        }
        List<PlanItem> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        this.planFacilityForPurchasedItems = mutableList;
        this._items.setValue(mutableList);
    }

    public final void fetchParkHoursInformation(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.parkHoursManager.fetchParkHoursInformationForMyPlan(date);
    }

    public final void fetchSHDRParkHours(String selectedDate) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        List<Schedule> listFindByFacilityIdAndDate = this.facilityUIManager.findByFacilityIdAndDate(SHDRThemeParkId, selectedDate);
        if (listFindByFacilityIdAndDate.isEmpty()) {
            ParkHoursUtils.INSTANCE.clearParkHourTime(this.context);
            this._openParkTime.setValue(this.context.getString(R.string.default_park_hours_display));
            return;
        }
        Schedule schedule = listFindByFacilityIdAndDate.get(0);
        if (schedule != null) {
            SimpleDateFormat simpleDateFormatCreateFormatter = this.time.createFormatter("HH:mm");
            String str = simpleDateFormatCreateFormatter.format(new Date(schedule.getStartDate()));
            String str2 = simpleDateFormatCreateFormatter.format(new Date(schedule.getEndDate()));
            if (schedule.getType() != Schedule.ScheduleType.OPERATING) {
                return;
            }
            SharedPreferenceUtility.putString(this.context, ParkHoursUtils.MYPLAN_OPEN_PARK_TIME, str);
            SharedPreferenceUtility.putString(this.context, ParkHoursUtils.MYPLAN_CLOSE_PARK_TIME, str2);
            String openParkHourTime = ParkHoursUtils.INSTANCE.getOpenParkHourTime(this.context);
            if (TextUtils.isEmpty(openParkHourTime)) {
                this._openParkTime.setValue(this.context.getString(R.string.default_park_hours_display));
            } else {
                this._openParkTime.setValue(openParkHourTime);
            }
        }
    }

    public final LiveData getCheckInPlan() {
        return this._checkInPlan;
    }

    public final ItemControl getControl() {
        return this.control;
    }

    public final LiveData getEditPlan() {
        return this._editPlan;
    }

    public final LiveData getFacilityCoupon() {
        return this._facilityCoupon;
    }

    public final LiveData getFacilityFacets() {
        return this._facilityFacets;
    }

    public final void getFinderListByIds(List<String> ids) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(ids, "ids");
        try {
            List<FinderItem> finderItemsByIds = this.facilityUIManager.getFinderItemsByIds(ids);
            List<FinderItem> list = this.finderItems;
            Intrinsics.checkNotNull(finderItemsByIds);
            list.addAll(finderItemsByIds);
            if (ids.contains(MyPlanListUtil.VIRTUAL_MULTIPLE_AAP) && (iIndexOf = ids.indexOf(MyPlanListUtil.VIRTUAL_MULTIPLE_AAP)) >= 0) {
                this.finderItems.add(iIndexOf, MyPlanListUtil.INSTANCE.buildFacilityForVirtualAAPId(this.acpUtils));
            }
            transformFinderItem();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    /* JADX INFO: renamed from: getGetCurrentPlanData, reason: from getter */
    public final Plan getCurrentUpcomingPlanData() {
        return this.currentUpcomingPlanData;
    }

    public final LiveData getGroupTicket() {
        return this._groupTicket;
    }

    public final LiveData getItemNumber() {
        return this.itemNumber;
    }

    public final int getItemSize() {
        List list = (List) this._items.getValue();
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final LiveData getItems() {
        return this._items;
    }

    public final LiveData getOpenParkTime() {
        return this._openParkTime;
    }

    public final LiveData getParkHours() {
        return this._parkHours;
    }

    public final LiveData getQueryPlan() {
        return this._queryPlan;
    }

    public final void getQueryPlan(String planId, String planDate) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        if (this.authenticationManager.isUserAuthenticated()) {
            this.myPlanViewAssemble.getQueryPlan(planId, planDate);
            fetchFacilityItemFromDB();
        }
    }

    public final LiveData getSchedules() {
        return this._schedules;
    }

    public final LiveData getShowToast() {
        return this.showToast;
    }

    public final LiveData getTopBannerTypeLiveData() {
        return this.topBannerTypeLiveData;
    }

    public final LiveData getUpComingPlan() {
        return this._upComingPlan;
    }

    public final void getUpcomingPlan() {
        if (this.authenticationManager.isUserAuthenticated()) {
            this.myPlanViewAssemble.getUpcomingPlan();
            fetchFacilityItemFromDB();
        }
    }

    public final LiveData getUpsell() {
        return this._upsell;
    }

    public final void getUpsell(String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        this.myPlanViewAssemble.getMyPlanUpsell(planId);
    }

    public final LiveData getWaitTimes() {
        return this._waitTimes;
    }

    public final void loadMoreItems() {
        this.control = ItemControl.Add;
        this._items.setValue(CollectionsKt.toMutableList((Collection) this.planFacilityItems));
    }

    public final void moveItemDone(int fromPosition, int toPosition) {
        if (fromPosition < 0 || toPosition < 0) {
            return;
        }
        this.control = ItemControl.Move;
        List<PlanItem> list = this.excludeEarlyFacilityItems;
        if (list.isEmpty()) {
            list = this.planFacilityItems;
        }
        PlanItem planItemRemove = list.remove(fromPosition);
        List<PlanItem> list2 = this.excludeEarlyFacilityItems;
        if (list2.isEmpty()) {
            list2 = this.planFacilityItems;
        }
        list2.add(toPosition, planItemRemove);
        MutableLiveData mutableLiveData = this._items;
        List<PlanItem> list3 = this.excludeEarlyFacilityItems;
        if (list3.isEmpty()) {
            list3 = this.planFacilityItems;
        }
        mutableLiveData.setValue(CollectionsKt.toMutableList((Collection) list3));
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        try {
            this.bus.unregister(this);
        } catch (IllegalArgumentException e) {
            ExceptionHandler.illegalArgument(e).handleException();
        }
    }

    @Subscribe
    public final void onGroupedFacilityCouponQueryEvent(FacilityUIManager.GroupedFacilityCouponQueryEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._facilityCoupon.setValue(event);
        }
    }

    @Subscribe
    public final void onGroupedFacilityFacet(FacilityUIManager.GroupedFacilityFacetQueryEvent event) {
        if (event == null || !event.isSuccess()) {
            return;
        }
        this._facilityFacets.setValue(event);
    }

    @Subscribe
    public final void onGroupedFacilityTicket(FacilityUIManager.GroupedFacilityTicketQueryEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._groupTicket.setValue(event);
        }
    }

    @Subscribe
    public final void onMyPlanCheckInEvent(MyPlanViewAssemble.MyPlanCheckInEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._checkInPlan.setValue(event.getPayload());
        } else {
            this._checkInPlan.setValue(new MyPlanCheckInResponse(null));
        }
    }

    @Subscribe
    public final void onMyPlanEditEvent(MyPlanViewAssemble.MyPlanEditPlanEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._editPlan.setValue(event.getPayload());
            return;
        }
        this._editPlan.setValue(new MyPlanEditResponse(null));
        String string = this.context.getString(com.disney.wdpro.support.R.string.message_notification_change_failed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showToast$default(this, string, MulanBanner.BannerType.WARNING, false, false, 12, null);
    }

    @Subscribe
    public final void onMyPlanQueryEvent(MyPlanViewAssemble.MyPlanQueryEvent event) {
        UpcomingData data;
        Intrinsics.checkNotNullParameter(event, "event");
        Plan plan = null;
        if (!event.isSuccess()) {
            this._queryPlan.setValue(new MyPlanUpcomingResponse(null));
            String string = this.context.getString(com.disney.wdpro.commons.R.string.common_no_internet_connection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showToast(string, MulanBanner.BannerType.ERROR, false, true);
            return;
        }
        MyPlanUpcomingResponse payload = event.getPayload();
        if (payload != null && (data = payload.getData()) != null) {
            plan = data.getPlan();
        }
        this.currentUpcomingPlanData = plan;
        refreshPlanListTopBanner(plan);
        this._queryPlan.setValue(event.getPayload());
    }

    @Subscribe
    public final void onMyPlanUpcomingEvent(MyPlanViewAssemble.MyPlanUpcomingEvent event) {
        UpcomingData data;
        Intrinsics.checkNotNullParameter(event, "event");
        Plan plan = null;
        if (!event.isSuccess()) {
            this._upComingPlan.setValue(new MyPlanUpcomingResponse(null));
            return;
        }
        MyPlanUpcomingResponse payload = event.getPayload();
        if (payload != null && (data = payload.getData()) != null) {
            plan = data.getPlan();
        }
        this.currentUpcomingPlanData = plan;
        refreshPlanListTopBanner(plan);
        this._upComingPlan.setValue(event.getPayload());
    }

    @Subscribe
    public final void onParkHoursEvent(ParkHoursManager.ParkHoursEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._parkHours.setValue(event);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ((WaitTimesUpdateTask) this.waitTimesUpdateTaskLazy.get()).stopUpdates();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        ((WaitTimesUpdateTask) this.waitTimesUpdateTaskLazy.get()).startUpdates();
    }

    @Subscribe
    public final void onSchedulesUpdateEvent(SchedulesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this._schedules.setValue(event);
    }

    @Subscribe
    public final void onUpsellEvent(MyPlanViewAssemble.UpsellEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._upsell.setValue(event.getPayload());
        }
    }

    @Subscribe
    public final void onWaitTimesEvent(WaitTimesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isWaitTimesSuccess()) {
            this._waitTimes.setValue(event);
        }
    }

    public final void postEditPlan(Plan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        List<PlanItem> list = this.excludeEarlyFacilityItems;
        if (list.isEmpty()) {
            list = this.planFacilityItems;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String cardId = ((PlanItem) it.next()).getCardId();
            if (cardId != null) {
                arrayList.add(cardId);
            }
        }
        List<PlanItem> list2 = this._deleteItems;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            String cardId2 = ((PlanItem) it2.next()).getCardId();
            if (cardId2 != null) {
                arrayList2.add(cardId2);
            }
        }
        MyPlanViewAssemble myPlanViewAssemble = this.myPlanViewAssemble;
        String id = plan.getId();
        String str = id == null ? "" : id;
        String planVersion = plan.getPlanVersion();
        String str2 = planVersion == null ? "" : planVersion;
        String planDate = plan.getPlanDate();
        myPlanViewAssemble.postEditPlan(str, str2, planDate == null ? "" : planDate, arrayList, arrayList2);
    }

    public final void postPlanCheckIn(Plan plan, String cardId) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        MyPlanViewAssemble myPlanViewAssemble = this.myPlanViewAssemble;
        String id = plan.getId();
        if (id == null) {
            id = "";
        }
        String planVersion = plan.getPlanVersion();
        if (planVersion == null) {
            planVersion = "";
        }
        String planDate = plan.getPlanDate();
        myPlanViewAssemble.postPlanCheckIn(id, planVersion, planDate != null ? planDate : "", cardId);
    }

    public final void resetItemNumber() {
        this._itemNumber.setValue(0);
    }

    public final void revertToNormalMode() {
        this.control = ItemControl.Add;
        this._items.setValue(CollectionsKt.toMutableList((Collection) this.planFacilityForRevertItems));
        this.planFacilityItems.clear();
        this.planFacilityItems.addAll(this.planFacilityForRevertItems);
    }

    public final void setControl(ItemControl itemControl) {
        Intrinsics.checkNotNullParameter(itemControl, "<set-?>");
        this.control = itemControl;
    }

    public final void transformFinderItem() {
        List<PremierItem> list;
        List<EarlyEntryItem> list2;
        List listEmptyList;
        List listEmptyList2;
        ArrayList arrayList;
        ArrayList arrayList2;
        PlanItem planItem;
        PlanItem planItem2;
        PlanItem planItem3;
        this.planFacilityItems.clear();
        Plan plan = this.currentUpcomingPlanData;
        List<EarlyEntryItem> earlyEntryItems = plan != null ? plan.getEarlyEntryItems() : null;
        Plan plan2 = this.currentUpcomingPlanData;
        List<PremierItem> premierItems = plan2 != null ? plan2.getPremierItems() : null;
        Plan plan3 = this.currentUpcomingPlanData;
        List<PlanItem> planItems = plan3 != null ? plan3.getPlanItems() : null;
        if (this.finderItems.isEmpty()) {
            planItems = null;
        }
        List<PlanItem> list3 = planItems;
        if ((list3 == null || list3.isEmpty()) && (((list = premierItems) == null || list.isEmpty()) && ((list2 = earlyEntryItems) == null || list2.isEmpty()))) {
            this._itemNumber.setValue(0);
            return;
        }
        TreeMap treeMap = new TreeMap(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        for (FinderItem finderItem : this.finderItems) {
            treeMap.put(finderItem.getId(), finderItem);
        }
        if (earlyEntryItems != null) {
            ArrayList<EarlyEntryItem> arrayList3 = new ArrayList();
            for (Object obj : earlyEntryItems) {
                if (!TextUtils.isEmpty(((EarlyEntryItem) obj).getFacilityId())) {
                    arrayList3.add(obj);
                }
            }
            listEmptyList = new ArrayList();
            for (EarlyEntryItem earlyEntryItem : arrayList3) {
                FinderItem finderItem2 = (FinderItem) treeMap.get(earlyEntryItem.getFacilityId());
                if (finderItem2 != null) {
                    String cardId = earlyEntryItem.getCardId();
                    String facilityId = earlyEntryItem.getFacilityId();
                    if (facilityId == null) {
                        facilityId = "";
                    }
                    String itemType = earlyEntryItem.getItemType();
                    if (itemType == null) {
                        itemType = "";
                    }
                    planItem3 = new PlanItem(cardId, facilityId, itemType, earlyEntryItem.getItemOrder(), earlyEntryItem.getDeletable(), earlyEntryItem.getRightAreaVisible(), earlyEntryItem.getQRCodeIconVisible(), earlyEntryItem.getShowtime(), earlyEntryItem.getEntitlementType(), earlyEntryItem.getCheckIn(), earlyEntryItem.getCanCheckIn(), earlyEntryItem.getDisplayInfo(), earlyEntryItem.getVisualIds(), earlyEntryItem.getConfirmationNumber(), earlyEntryItem.getRedirectType(), earlyEntryItem.getHybridRedirectLink());
                    planItem3.setFinderItem(finderItem2);
                } else {
                    planItem3 = null;
                }
                if (planItem3 != null) {
                    listEmptyList.add(planItem3);
                }
            }
        } else {
            listEmptyList = null;
        }
        if (premierItems != null) {
            ArrayList<PremierItem> arrayList4 = new ArrayList();
            for (Object obj2 : premierItems) {
                if (!TextUtils.isEmpty(((PremierItem) obj2).getFacilityId())) {
                    arrayList4.add(obj2);
                }
            }
            listEmptyList2 = new ArrayList();
            for (PremierItem premierItem : arrayList4) {
                FinderItem finderItem3 = (FinderItem) treeMap.get(premierItem.getFacilityId());
                if (finderItem3 != null) {
                    String cardId2 = premierItem.getCardId();
                    String facilityId2 = premierItem.getFacilityId();
                    if (facilityId2 == null) {
                        facilityId2 = "";
                    }
                    String itemType2 = premierItem.getItemType();
                    if (itemType2 == null) {
                        itemType2 = "";
                    }
                    planItem2 = new PlanItem(cardId2, facilityId2, itemType2, 0, Boolean.FALSE, premierItem.getRightAreaVisible(), Boolean.TRUE, "", premierItem.getEntitlementType(), premierItem.getCheckIn(), premierItem.getCanCheckIn(), premierItem.getDisplayInfo(), null, premierItem.getConfirmationNumber(), premierItem.getRedirectType(), premierItem.getHybridRedirectLink());
                    planItem2.setFinderItem(finderItem3);
                } else {
                    planItem2 = null;
                }
                if (planItem2 != null) {
                    listEmptyList2.add(planItem2);
                }
            }
        } else {
            listEmptyList2 = null;
        }
        if (planItems != null) {
            arrayList = new ArrayList();
            for (PlanItem planItem4 : planItems) {
                FinderItem finderItem4 = (FinderItem) treeMap.get(planItem4.getFacilityId());
                if (finderItem4 != null) {
                    planItem = new PlanItem(planItem4.getCardId(), planItem4.getFacilityId(), planItem4.getItemType(), planItem4.getItemOrder(), planItem4.getDeletable(), planItem4.getRightAreaVisible(), planItem4.getQRCodeIconVisible(), planItem4.getShowtime(), planItem4.getEntitlementType(), planItem4.getCheckIn(), planItem4.getCanCheckIn(), planItem4.getDisplayInfo(), planItem4.getVisualIds(), planItem4.getConfirmationNumber(), planItem4.getRedirectType(), planItem4.getHybridRedirectLink());
                    planItem.setFinderItem(finderItem4);
                } else {
                    planItem = null;
                }
                if (planItem != null) {
                    arrayList.add(planItem);
                }
            }
        } else {
            arrayList = null;
        }
        List<PlanItem> list4 = this.planFacilityItems;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        list4.addAll(listEmptyList);
        List<PlanItem> list5 = this.planFacilityItems;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        list5.addAll(listEmptyList2);
        this.planFacilityItems.addAll(arrayList != null ? arrayList : CollectionsKt.emptyList());
        MutableLiveData mutableLiveData = this._itemNumber;
        List<PlanItem> list6 = this.planFacilityItems;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : list6) {
            if (!((PlanItem) obj3).getItemNoIndex()) {
                arrayList5.add(obj3);
            }
        }
        mutableLiveData.setValue(Integer.valueOf(arrayList5.size()));
        DateUtil dateUtil = DateUtil.INSTANCE;
        Plan plan4 = this.currentUpcomingPlanData;
        String serverTime = plan4 != null ? plan4.getServerTime() : null;
        if (serverTime == null) {
            serverTime = "";
        }
        Plan plan5 = this.currentUpcomingPlanData;
        String planDate = plan5 != null ? plan5.getPlanDate() : null;
        Integer numCalculateDateInterval = dateUtil.calculateDateInterval(serverTime, planDate != null ? planDate : "");
        if (arrayList != null) {
            arrayList2 = new ArrayList();
            for (Object obj4 : arrayList) {
                if (((PlanItem) obj4).isWishItem()) {
                    arrayList2.add(obj4);
                }
            }
        } else {
            arrayList2 = null;
        }
        Plan plan6 = this.currentUpcomingPlanData;
        trackingDSPBannerEvent(numCalculateDateInterval, plan6 != null ? plan6.getCommonConfiguration() : null, arrayList2);
    }

    public final void updatePlanListTopBanner() {
        refreshPlanListTopBanner(this.currentUpcomingPlanData);
    }
}
