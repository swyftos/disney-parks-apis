package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.activities.DCSMapType;
import com.disney.wdpro.facilityui.activities.DetailMapType;
import com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManager;
import com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManagerImpl;
import com.disney.wdpro.facilityui.activities.dcs.response.DCSFacilityAccessResponse;
import com.disney.wdpro.facilityui.activities.dcs.response.DCSFacilityResponse;
import com.disney.wdpro.facilityui.activities.dcs.response.GroupInfo;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.DetailMapFragment;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailAnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.manager.AssembleUpsellManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.MyPlanManager;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.model.TodayPlan;
import com.disney.wdpro.facilityui.model.TodayPlanResponse;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.fastpassui.business.tranformer.TransformerConstants;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.CollectBean;
import com.disney.wdpro.support.acp.model.MyFavourite;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010b\u001a\u00020,H\u0014J\b\u0010c\u001a\u00020,H\u0007J\b\u0010d\u001a\u00020,H\u0007J\u000e\u0010e\u001a\u00020,2\u0006\u0010f\u001a\u00020MJ\u000e\u0010g\u001a\u00020,2\u0006\u0010h\u001a\u00020\u001fJ\u0018\u0010i\u001a\u00020,2\u0006\u0010j\u001a\u00020\u001f2\b\u0010k\u001a\u0004\u0018\u00010@J\u0006\u0010l\u001a\u00020,J\u0006\u0010m\u001a\u00020\u001fJ\u0006\u0010n\u001a\u00020,J\u0006\u0010o\u001a\u00020,J\u0012\u0010p\u001a\u00020,2\b\u0010q\u001a\u0004\u0018\u00010rH\u0007J\u0012\u0010s\u001a\u00020,2\b\u0010t\u001a\u0004\u0018\u00010uH\u0007J\u0012\u0010v\u001a\u00020,2\b\u0010t\u001a\u0004\u0018\u00010wH\u0007J\u0010\u0010x\u001a\u00020,2\u0006\u0010t\u001a\u00020yH\u0007J\u0010\u0010z\u001a\u00020,2\u0006\u0010t\u001a\u00020{H\u0007J\u0012\u0010|\u001a\u00020,2\b\u0010t\u001a\u0004\u0018\u00010}H\u0007J\b\u0010~\u001a\u00020,H\u0002J\u0012\u0010\u007f\u001a\u00020,2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002J\t\u0010\u0080\u0001\u001a\u00020,H\u0002J\u0016\u0010\u0081\u0001\u001a\u00020,2\u000b\b\u0002\u0010\u0082\u0001\u001a\u0004\u0018\u00010@H\u0002J\u0014\u0010\u0083\u0001\u001a\u00020,2\t\u0010\u0084\u0001\u001a\u0004\u0018\u000100H\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\t\u0010\u0085\u0001\u001a\u00020,H\u0002J\t\u0010\u0086\u0001\u001a\u00020,H\u0002J\t\u0010\u0087\u0001\u001a\u00020,H\u0002J\t\u0010\u0088\u0001\u001a\u00020,H\u0002J\u001a\u00105\u001a\u00020,2\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020\u001fH\u0002J&\u0010\u008b\u0001\u001a\u00020,2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010@2\u0010\u0010\u008d\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008e\u0001\u0018\u00010KH\u0002J&\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020@0K2\u0015\u0010\u0090\u0001\u001a\u0010\u0012\n\u0012\b0\u0091\u0001R\u00030\u0092\u0001\u0018\u00010KH\u0002J\u001a\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020@0K2\t\u0010\u0093\u0001\u001a\u0004\u0018\u000100H\u0002J\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010@2\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010KH\u0002J\t\u0010\u0095\u0001\u001a\u00020,H\u0002J\t\u0010\u0096\u0001\u001a\u00020,H\u0002J\t\u0010\u0097\u0001\u001a\u00020,H\u0002J'\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020@0K2\u000f\u0010\u0099\u0001\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010KH\u0082@¢\u0006\u0003\u0010\u009a\u0001J\u001d\u0010\u009b\u0001\u001a\u0004\u0018\u00010@2\t\u0010\u009c\u0001\u001a\u0004\u0018\u000100H\u0082@¢\u0006\u0003\u0010\u009d\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!¢\u0006\b\n\u0000\u001a\u0004\b \u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020$0!¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0!¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020,0!¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002000!¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0014\u00103\u001a\b\u0012\u0004\u0012\u0002040\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00105\u001a\b\u0012\u0004\u0012\u0002040!¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0014\u00107\u001a\b\u0012\u0004\u0012\u0002080\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00109\u001a\b\u0012\u0004\u0012\u0002080!¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020<0!¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\"R\u0016\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0!¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\"R\u000e\u0010B\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010J\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010QX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u000200X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u000200X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010W\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010Y\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010XR\u0014\u0010Z\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0014\u0010[\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010XR\u0014\u0010\\\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010XR\u0014\u0010]\u001a\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010`\u001a\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010_¨\u0006\u009e\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/FinderDetailMapViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "assembleUpsellManager", "Lcom/disney/wdpro/facilityui/manager/AssembleUpsellManager;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "dcsServiceManager", "Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManager;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "myPlanManager", "Lcom/disney/wdpro/facilityui/manager/MyPlanManager;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/facilityui/manager/AssembleUpsellManager;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/facilityui/manager/MyPlanManager;)V", "_isShowCollectView", "Landroidx/lifecycle/MutableLiveData;", "", "isShowCollectView", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "_showTimeAndStatusInfo", "Lcom/disney/wdpro/facilityui/viewmodels/ShowTimeAndStatusInfo;", "showTimeAndStatusInfo", "getShowTimeAndStatusInfo", "_detailMapFragment", "Lcom/disney/wdpro/facilityui/fragments/DetailMapFragment;", "detailMapFragment", "getDetailMapFragment", "_showGeneralServiceErrorBanner", "", "showGeneralServiceErrorBanner", "getShowGeneralServiceErrorBanner", "_setCollectTips", "", "setCollectTips", "getSetCollectTips", "_setCollectImageStatus", "Lcom/disney/wdpro/facilityui/viewmodels/CollectImageStatus;", "setCollectImageStatus", "getSetCollectImageStatus", "_showCollectStatusToastBanner", "Lcom/disney/wdpro/facilityui/viewmodels/CollectStatusToastBanner;", "showCollectStatusToastBanner", "getShowCollectStatusToastBanner", "_needDisplayFinderItemCardInfo", "Lcom/disney/wdpro/facilityui/viewmodels/CardInfoModel;", "needDisplayFinderItemCardInfo", "getNeedDisplayFinderItemCardInfo", "_isNeedDisplayTodayPlanTag", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "isNeedDisplayTodayPlanTag", "detailMapType", "Lcom/disney/wdpro/facilityui/activities/DetailMapType;", "dcsMapType", "Lcom/disney/wdpro/facilityui/activities/DCSMapType;", "finderDetailModel", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;", "currentSelectedFinderItem", "ancestorFinderItem", "facilityList", "", "detailMapViewModelParam", "Lcom/disney/wdpro/facilityui/viewmodels/DetailMapViewModelParam;", "myFavourite", "Lcom/disney/wdpro/support/acp/model/MyFavourite;", "finderDetailAnalyticsHelper", "Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper;", "isCollectAction", "isRestartCallCollectService", "isShowCardInfo", "DB_ID_STRING_FORMATTER", "DCS_DB_ID_STRING_FORMATTER", "isDefaultDetailMap", "()Z", "isDSPDetailMap", "isDPADetailMap", "isDCSDetailMap", "isPoiDetailMap", "facilityId", "getFacilityId", "()Ljava/lang/String;", "poiFacilityId", "getPoiFacilityId", "onCleared", "onCreate", "onResume", "setInitParam", "param", "setRestartCallCollectService", "isRestartCall", "initCurrentSelectedFinderItem", "isClick", "currentFinderItem", "executeCollectAction", "isMultiplePoi", "navigationClickTrackEvent", "navigateToMyFavouritePageTrackEvent", "onSchedulesEvent", "schedulesEvent", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "onFacilityCollectCallResponseEvent", "event", "Lcom/disney/wdpro/facilityui/manager/AssembleUpsellManager$FacilityCollectCallResponseEvent;", "onFacilityCollectStatusCallResponseEvent", "Lcom/disney/wdpro/facilityui/manager/AssembleUpsellManager$FacilityCollectStatusEvent;", "onDCSFacilityAccessEvent", "Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl$DCSFacilityAccessResponseEvent;", "onDCSFacilityInfoEvent", "Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl$DCSFacilityResponseEvent;", "onTodayPlanEvent", "Lcom/disney/wdpro/facilityui/manager/MyPlanManager$ToDayPlanEvent;", "initData", "fetchDCSAccessFacility", "handlePoiDetailMap", "initDataBindingView", "selectedFinderItem", "setDetailMapFragment", "selectedFacilityId", "refreshCollectApi", "refreshCollectServiceStatus", "handleCollectSuccess", "handleCollectError", "isCollect", "isPlayAnimation", "initShowTimeAndStatusInfo", "finderItem", "facetList", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "buildDcsFacilityList", "groupInfoList", "Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo$Facility;", "Lcom/disney/wdpro/facilityui/activities/dcs/response/GroupInfo;", "mapLink", "buildAncestorFinderItem", "initAnalyticsEvent", "refreshCollect", "onResumeTrackEvent", "fetchFinderItems", "facilityIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAncestorFinderItem", "ancestorFacilityId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderDetailMapViewModel extends ViewModel implements LifecycleObserver {
    private final String DB_ID_STRING_FORMATTER;
    private final String DCS_DB_ID_STRING_FORMATTER;
    private final MutableLiveData _detailMapFragment;
    private final MutableLiveData _isNeedDisplayTodayPlanTag;
    private final MutableLiveData _isShowCollectView;
    private final MutableLiveData _needDisplayFinderItemCardInfo;
    private final MutableLiveData _setCollectImageStatus;
    private final MutableLiveData _setCollectTips;
    private final MutableLiveData _showCollectStatusToastBanner;
    private final MutableLiveData _showGeneralServiceErrorBanner;
    private final MutableLiveData _showTimeAndStatusInfo;
    private final ACPUtils acpUtils;
    private final AnalyticsHelper analyticsHelper;
    private FinderItem ancestorFinderItem;
    private final AssembleUpsellManager assembleUpsellManager;
    private final AuthenticationManager authenticationManager;
    private final Context context;
    private FinderItem currentSelectedFinderItem;
    private DCSMapType dcsMapType;
    private final DCSServiceManager dcsServiceManager;
    private final LiveData detailMapFragment;
    private DetailMapType detailMapType;
    private DetailMapViewModelParam detailMapViewModelParam;
    private final StickyEventBus eventBus;
    private final FacilityDAO facilityDAO;
    private List<? extends FinderItem> facilityList;
    private final FacilityStatusRule facilityStatusRule;
    private final FacilityUIManager facilityUIManager;
    private FinderDetailAnalyticsHelper finderDetailAnalyticsHelper;
    private FinderDetailModel finderDetailModel;
    private boolean isCollectAction;
    private final LiveData isNeedDisplayTodayPlanTag;
    private boolean isRestartCallCollectService;
    private boolean isShowCardInfo;
    private final LiveData isShowCollectView;
    private MyFavourite myFavourite;
    private final MyPlanManager myPlanManager;
    private final LiveData needDisplayFinderItemCardInfo;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private final LiveData setCollectImageStatus;
    private final LiveData setCollectTips;
    private final LiveData showCollectStatusToastBanner;
    private final LiveData showGeneralServiceErrorBanner;
    private final LiveData showTimeAndStatusInfo;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DCSMapType.values().length];
            try {
                iArr[DCSMapType.MAPLINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DCSMapType.ACCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DCSMapType.BENEFITS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DetailMapType.values().length];
            try {
                iArr2[DetailMapType.DPA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DetailMapType.DSP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DetailMapType.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$fetchAncestorFinderItem$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$fetchAncestorFinderItem$2", f = "FinderDetailMapViewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $ancestorFacilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$ancestorFacilityId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderDetailMapViewModel.this.new AnonymousClass2(this.$ancestorFacilityId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return FinderDetailMapViewModel.this.facilityUIManager.getFinderItem(this.$ancestorFacilityId);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$fetchFinderItems$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel", f = "FinderDetailMapViewModel.kt", l = {657}, m = "fetchFinderItems")
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FinderDetailMapViewModel.this.fetchFinderItems(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$fetchFinderItems$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "kotlin.jvm.PlatformType", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$fetchFinderItems$2", f = "FinderDetailMapViewModel.kt", l = {}, m = "invokeSuspend")
    static final class C03592 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $facilityIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03592(List<String> list, Continuation continuation) {
            super(2, continuation);
            this.$facilityIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderDetailMapViewModel.this.new C03592(this.$facilityIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return FinderDetailMapViewModel.this.facilityUIManager.getFinderItemsByIds(this.$facilityIds);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$handlePoiDetailMap$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$handlePoiDetailMap$1", f = "FinderDetailMapViewModel.kt", l = {359, 365}, m = "invokeSuspend")
    static final class C03601 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        C03601(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderDetailMapViewModel.this.new C03601(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x009c  */
        /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:67:0x00bf A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:34:0x00a4->B:68:?, LOOP_END, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            FinderItem poiFinderItem;
            FinderDetailMapViewModel finderDetailMapViewModel;
            FinderDetailModel finderDetailModel;
            List list;
            FinderDetailMapViewModel finderDetailMapViewModel2;
            List list2;
            FinderDetailMapViewModel finderDetailMapViewModel3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Object obj2 = null;
            FinderItem finderItem = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FinderDetailMapViewModel finderDetailMapViewModel4 = FinderDetailMapViewModel.this;
                DetailMapViewModelParam detailMapViewModelParam = finderDetailMapViewModel4.detailMapViewModelParam;
                finderDetailMapViewModel4.finderDetailModel = detailMapViewModelParam != null ? detailMapViewModelParam.getFinderDetailModel() : null;
                FinderDetailMapViewModel finderDetailMapViewModel5 = FinderDetailMapViewModel.this;
                DetailMapViewModelParam detailMapViewModelParam2 = finderDetailMapViewModel5.detailMapViewModelParam;
                finderDetailMapViewModel5.facilityList = detailMapViewModelParam2 != null ? detailMapViewModelParam2.getFacilityList() : null;
                if (FinderDetailMapViewModel.this.getPoiFacilityId().length() <= 0 || FinderDetailMapViewModel.this.getFacilityId().length() <= 0 || (list = FinderDetailMapViewModel.this.facilityList) == null || list.isEmpty()) {
                    DetailMapViewModelParam detailMapViewModelParam3 = FinderDetailMapViewModel.this.detailMapViewModelParam;
                    if ((detailMapViewModelParam3 != null ? detailMapViewModelParam3.getFinderDetailModel() : null) != null) {
                        FinderDetailMapViewModel finderDetailMapViewModel6 = FinderDetailMapViewModel.this;
                        DetailMapViewModelParam detailMapViewModelParam4 = finderDetailMapViewModel6.detailMapViewModelParam;
                        finderDetailMapViewModel6.finderDetailModel = detailMapViewModelParam4 != null ? detailMapViewModelParam4.getFinderDetailModel() : null;
                        DetailMapViewModelParam detailMapViewModelParam5 = FinderDetailMapViewModel.this.detailMapViewModelParam;
                        poiFinderItem = (detailMapViewModelParam5 == null || (finderDetailModel = detailMapViewModelParam5.getFinderDetailModel()) == null) ? null : finderDetailModel.getPoiFinderItem();
                        FinderDetailMapViewModel finderDetailMapViewModel7 = FinderDetailMapViewModel.this;
                        String ancestorFacilityId = poiFinderItem != null ? poiFinderItem.getAncestorFacilityId() : null;
                        this.L$0 = poiFinderItem;
                        this.L$1 = finderDetailMapViewModel7;
                        this.label = 2;
                        Object objFetchAncestorFinderItem = finderDetailMapViewModel7.fetchAncestorFinderItem(ancestorFacilityId, this);
                        if (objFetchAncestorFinderItem != coroutine_suspended) {
                            finderDetailMapViewModel = finderDetailMapViewModel7;
                            obj = objFetchAncestorFinderItem;
                            finderDetailMapViewModel.ancestorFinderItem = (FinderItem) obj;
                            FinderDetailMapViewModel.this.initDataBindingView(poiFinderItem);
                        }
                    }
                } else {
                    FinderDetailMapViewModel finderDetailMapViewModel8 = FinderDetailMapViewModel.this;
                    String facilityId = finderDetailMapViewModel8.getFacilityId();
                    this.L$0 = finderDetailMapViewModel8;
                    this.label = 1;
                    Object objFetchAncestorFinderItem2 = finderDetailMapViewModel8.fetchAncestorFinderItem(facilityId, this);
                    if (objFetchAncestorFinderItem2 != coroutine_suspended) {
                        finderDetailMapViewModel2 = finderDetailMapViewModel8;
                        obj = objFetchAncestorFinderItem2;
                        finderDetailMapViewModel2.ancestorFinderItem = (FinderItem) obj;
                        list2 = FinderDetailMapViewModel.this.facilityList;
                        if (list2 != null) {
                            finderDetailMapViewModel3 = FinderDetailMapViewModel.this;
                            for (Object obj3 : list2) {
                                if (Intrinsics.areEqual(((FinderItem) obj3).getId(), finderDetailMapViewModel3.getPoiFacilityId())) {
                                    obj2 = obj3;
                                    break;
                                }
                            }
                            finderItem = (FinderItem) obj2;
                        }
                        FinderDetailMapViewModel.this.initDataBindingView(finderItem);
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                finderDetailMapViewModel2 = (FinderDetailMapViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                finderDetailMapViewModel2.ancestorFinderItem = (FinderItem) obj;
                list2 = FinderDetailMapViewModel.this.facilityList;
                if (list2 != null) {
                    finderDetailMapViewModel3 = FinderDetailMapViewModel.this;
                    while (r6.hasNext()) {
                        if (Intrinsics.areEqual(((FinderItem) obj3).getId(), finderDetailMapViewModel3.getPoiFacilityId())) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    finderItem = (FinderItem) obj2;
                }
                FinderDetailMapViewModel.this.initDataBindingView(finderItem);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                finderDetailMapViewModel = (FinderDetailMapViewModel) this.L$1;
                poiFinderItem = (FinderItem) this.L$0;
                ResultKt.throwOnFailure(obj);
                finderDetailMapViewModel.ancestorFinderItem = (FinderItem) obj;
                FinderDetailMapViewModel.this.initDataBindingView(poiFinderItem);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$initData$1", f = "FinderDetailMapViewModel.kt", l = {321}, m = "invokeSuspend")
    static final class C03611 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        C03611(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderDetailMapViewModel.this.new C03611(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            FinderDetailMapViewModel finderDetailMapViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FinderDetailMapViewModel finderDetailMapViewModel2 = FinderDetailMapViewModel.this;
                List listListOf = CollectionsKt.listOf(finderDetailMapViewModel2.getFacilityId());
                this.L$0 = finderDetailMapViewModel2;
                this.label = 1;
                Object objFetchFinderItems = finderDetailMapViewModel2.fetchFinderItems(listListOf, this);
                if (objFetchFinderItems == coroutine_suspended) {
                    return coroutine_suspended;
                }
                finderDetailMapViewModel = finderDetailMapViewModel2;
                obj = objFetchFinderItems;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                finderDetailMapViewModel = (FinderDetailMapViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            finderDetailMapViewModel.facilityList = (List) obj;
            FinderDetailMapViewModel finderDetailMapViewModel3 = FinderDetailMapViewModel.this;
            finderDetailMapViewModel3.ancestorFinderItem = finderDetailMapViewModel3.buildAncestorFinderItem(finderDetailMapViewModel3.facilityList);
            FinderDetailMapViewModel.initDataBindingView$default(FinderDetailMapViewModel.this, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel$initData$2", f = "FinderDetailMapViewModel.kt", l = {337}, m = "invokeSuspend")
    static final class C03622 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        C03622(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderDetailMapViewModel.this.new C03622(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0089  */
        /* JADX WARN: Code duplicated, block: B:38:0x0099 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x009a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            FinderItem finderItem;
            FinderDetailModel finderDetailModel;
            FinderItem finderItem2;
            FinderDetailMapViewModel finderDetailMapViewModel;
            Object objFetchAncestorFinderItem;
            FinderDetailMapViewModel finderDetailMapViewModel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FinderDetailMapViewModel finderDetailMapViewModel3 = FinderDetailMapViewModel.this;
                DetailMapViewModelParam detailMapViewModelParam = finderDetailMapViewModel3.detailMapViewModelParam;
                finderDetailMapViewModel3.finderDetailModel = detailMapViewModelParam != null ? detailMapViewModelParam.getFinderDetailModel() : null;
                FinderDetailModel finderDetailModel2 = FinderDetailMapViewModel.this.finderDetailModel;
                List<FinderItem> relatedFacilities = finderDetailModel2 != null ? finderDetailModel2.getRelatedFacilities() : null;
                if (relatedFacilities == null || relatedFacilities.isEmpty()) {
                    DetailMapViewModelParam detailMapViewModelParam2 = FinderDetailMapViewModel.this.detailMapViewModelParam;
                    if (detailMapViewModelParam2 == null || (finderDetailModel = detailMapViewModelParam2.getFinderDetailModel()) == null) {
                        finderItem = null;
                    } else {
                        finderItem2 = finderDetailModel.getFinderItem();
                    }
                    finderDetailMapViewModel = FinderDetailMapViewModel.this;
                    String ancestorFacilityId = finderItem != null ? finderItem.getAncestorFacilityId() : null;
                    this.L$0 = finderItem;
                    this.L$1 = finderDetailMapViewModel;
                    this.label = 1;
                    objFetchAncestorFinderItem = finderDetailMapViewModel.fetchAncestorFinderItem(ancestorFacilityId, this);
                    if (objFetchAncestorFinderItem == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    finderDetailMapViewModel2 = finderDetailMapViewModel;
                    obj = objFetchAncestorFinderItem;
                } else {
                    FinderItemUtils finderItemUtils = FinderItemUtils.INSTANCE;
                    Context context = FinderDetailMapViewModel.this.context;
                    FinderDetailModel finderDetailModel3 = FinderDetailMapViewModel.this.finderDetailModel;
                    finderItem2 = (FinderItem) CollectionsKt.first((List) finderItemUtils.relatedFacilitiesSort(context, finderDetailModel3 != null ? finderDetailModel3.getRelatedFacilities() : null));
                }
                finderItem = finderItem2;
                finderDetailMapViewModel = FinderDetailMapViewModel.this;
                if (finderItem != null) {
                }
                this.L$0 = finderItem;
                this.L$1 = finderDetailMapViewModel;
                this.label = 1;
                objFetchAncestorFinderItem = finderDetailMapViewModel.fetchAncestorFinderItem(ancestorFacilityId, this);
                if (objFetchAncestorFinderItem == coroutine_suspended) {
                    return coroutine_suspended;
                }
                finderDetailMapViewModel2 = finderDetailMapViewModel;
                obj = objFetchAncestorFinderItem;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                finderDetailMapViewModel2 = (FinderDetailMapViewModel) this.L$1;
                finderItem = (FinderItem) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            finderDetailMapViewModel2.ancestorFinderItem = (FinderItem) obj;
            FinderDetailMapViewModel.this.initDataBindingView(finderItem);
            return Unit.INSTANCE;
        }
    }

    @Inject
    public FinderDetailMapViewModel(Context context, StickyEventBus eventBus, FacilityDAO facilityDAO, FacilityStatusRule facilityStatusRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityUIManager facilityUIManager, AssembleUpsellManager assembleUpsellManager, ACPUtils acpUtils, AuthenticationManager authenticationManager, DCSServiceManager dcsServiceManager, AnalyticsHelper analyticsHelper, MyPlanManager myPlanManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(facilityDAO, "facilityDAO");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "schedulesAndWaitTimesWrapper");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(assembleUpsellManager, "assembleUpsellManager");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dcsServiceManager, "dcsServiceManager");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(myPlanManager, "myPlanManager");
        this.context = context;
        this.eventBus = eventBus;
        this.facilityDAO = facilityDAO;
        this.facilityStatusRule = facilityStatusRule;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityUIManager = facilityUIManager;
        this.assembleUpsellManager = assembleUpsellManager;
        this.acpUtils = acpUtils;
        this.authenticationManager = authenticationManager;
        this.dcsServiceManager = dcsServiceManager;
        this.analyticsHelper = analyticsHelper;
        this.myPlanManager = myPlanManager;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._isShowCollectView = mutableLiveData;
        this.isShowCollectView = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._showTimeAndStatusInfo = mutableLiveData2;
        this.showTimeAndStatusInfo = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._detailMapFragment = mutableLiveData3;
        this.detailMapFragment = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._showGeneralServiceErrorBanner = mutableLiveData4;
        this.showGeneralServiceErrorBanner = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this._setCollectTips = mutableLiveData5;
        this.setCollectTips = mutableLiveData5;
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        this._setCollectImageStatus = mutableLiveData6;
        this.setCollectImageStatus = mutableLiveData6;
        MutableLiveData mutableLiveData7 = new MutableLiveData();
        this._showCollectStatusToastBanner = mutableLiveData7;
        this.showCollectStatusToastBanner = mutableLiveData7;
        MutableLiveData mutableLiveData8 = new MutableLiveData();
        this._needDisplayFinderItemCardInfo = mutableLiveData8;
        this.needDisplayFinderItemCardInfo = mutableLiveData8;
        MutableLiveData mutableLiveData9 = new MutableLiveData();
        this._isNeedDisplayTodayPlanTag = mutableLiveData9;
        this.isNeedDisplayTodayPlanTag = mutableLiveData9;
        this.detailMapType = DetailMapType.DEFAULT;
        this.isCollectAction = true;
        this.DB_ID_STRING_FORMATTER = TransformerConstants.DB_ID_STRING_FORMATTER;
        this.DCS_DB_ID_STRING_FORMATTER = "%s;entityType=%s;destination=%s";
        eventBus.register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinderItem buildAncestorFinderItem(List<? extends FinderItem> facilityList) {
        FinderDetailModel finderDetailModel;
        if (CollectionsUtils.isNullOrEmpty(facilityList)) {
            if (!isMultiplePoi() || (finderDetailModel = this.finderDetailModel) == null) {
                return null;
            }
            return finderDetailModel.getFinderItem();
        }
        ImmutableMap<String, FinderItem> ancestorsOfPOIs = FinderAdapterUtils.getAncestorsOfPOIs(facilityList);
        if (ancestorsOfPOIs == null) {
            return null;
        }
        Intrinsics.checkNotNull(facilityList);
        return ancestorsOfPOIs.get(facilityList.get(0).getAncestorFacilityId());
    }

    private final List<FinderItem> buildDcsFacilityList(String mapLink) {
        Collection collectionEmptyList;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(mapLink)) {
            Uri uri = Uri.parse(mapLink);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.DB_ID_STRING_FORMATTER, Arrays.copyOf(new Object[]{uri.getQueryParameter("facilityId"), uri.getQueryParameter(MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE), uri.getQueryParameter("destination")}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            List<Facility> listFindWithIdList = this.facilityDAO.findWithIdList(CollectionsKt.listOf(str));
            if (listFindWithIdList != null) {
                collectionEmptyList = new ArrayList();
                for (Object obj : listFindWithIdList) {
                    if (((Facility) obj).getType() == Facility.FacilityDataType.findByType(uri.getQueryParameter("locationType"))) {
                        collectionEmptyList.add(obj);
                    }
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            FacilityType facilityType = this.facilityUIManager.getFacilityType(this.facilityDAO.findWithId(str));
            if (facilityType != null) {
                Iterator it = collectionEmptyList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new FacilityFinderItem((Facility) it.next(), facilityType));
                }
            }
        }
        return arrayList;
    }

    private final List<FinderItem> buildDcsFacilityList(List<GroupInfo.Facility> groupInfoList) {
        ArrayList arrayList = new ArrayList();
        List<GroupInfo.Facility> list = groupInfoList;
        if (list != null && !list.isEmpty()) {
            for (GroupInfo.Facility facility : groupInfoList) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = this.DCS_DB_ID_STRING_FORMATTER;
                String id = facility.getId();
                String type = facility.getType();
                String destinationId = facility.getDestinationId();
                if (destinationId == null) {
                    destinationId = SHDRStandByPassManager.parkId;
                }
                String str2 = String.format(str, Arrays.copyOf(new Object[]{id, type, destinationId}, 3));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                FinderItem finderItem = this.facilityUIManager.getFinderItem(str2);
                if (finderItem != null) {
                    arrayList.add(finderItem);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchAncestorFinderItem(String str, Continuation continuation) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    private final void fetchDCSAccessFacility(DetailMapViewModelParam detailMapViewModelParam) {
        if (detailMapViewModelParam == null) {
            return;
        }
        if (TextUtils.isEmpty(detailMapViewModelParam.getProductPackageId()) || TextUtils.isEmpty(detailMapViewModelParam.getMapLink())) {
            this.dcsServiceManager.fetchDCSAccessFacility(detailMapViewModelParam.getProductTypeId(), detailMapViewModelParam.getProductPackageId());
        } else {
            this.dcsServiceManager.fetchDCSAccessFacilityNew(detailMapViewModelParam.getProductPackageId(), detailMapViewModelParam.getMapLink());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchFinderItems(List<String> list, Continuation continuation) throws Throwable {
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03592 c03592 = new C03592(list, null);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03592, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFacilityId() {
        String facilityId;
        DetailMapViewModelParam detailMapViewModelParam = this.detailMapViewModelParam;
        return (detailMapViewModelParam == null || (facilityId = detailMapViewModelParam.getFacilityId()) == null) ? "" : facilityId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPoiFacilityId() {
        String poiFacilityId;
        DetailMapViewModelParam detailMapViewModelParam = this.detailMapViewModelParam;
        return (detailMapViewModelParam == null || (poiFacilityId = detailMapViewModelParam.getPoiFacilityId()) == null) ? "" : poiFacilityId;
    }

    private final void handleCollectError() {
        CollectBean unCollectFail;
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper;
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper2;
        if (this.isCollectAction) {
            MyFavourite myFavourite = this.myFavourite;
            if (myFavourite != null) {
                if ((myFavourite != null ? myFavourite.getCollectFail() : null) != null) {
                    MyFavourite myFavourite2 = this.myFavourite;
                    unCollectFail = myFavourite2 != null ? myFavourite2.getCollectFail() : null;
                    Intrinsics.checkNotNull(unCollectFail);
                    String title = unCollectFail.getTitle();
                    MutableLiveData mutableLiveData = this._showCollectStatusToastBanner;
                    Intrinsics.checkNotNull(title);
                    mutableLiveData.setValue(new CollectStatusToastBanner(title, "", MulanBanner.BannerType.ERROR));
                    FinderItem finderItem = this.currentSelectedFinderItem;
                    if (finderItem == null || (finderDetailAnalyticsHelper2 = this.finderDetailAnalyticsHelper) == null) {
                        return;
                    }
                    finderDetailAnalyticsHelper2.analyticsCollectAlertViewEvent(finderItem, FinderDetailAnalyticsHelper.CollectCallbackCode.ADD_COLLECT_FAILED);
                    return;
                }
                return;
            }
            return;
        }
        MyFavourite myFavourite3 = this.myFavourite;
        if (myFavourite3 != null) {
            if ((myFavourite3 != null ? myFavourite3.getUnCollectFail() : null) != null) {
                MyFavourite myFavourite4 = this.myFavourite;
                unCollectFail = myFavourite4 != null ? myFavourite4.getUnCollectFail() : null;
                Intrinsics.checkNotNull(unCollectFail);
                String title2 = unCollectFail.getTitle();
                MutableLiveData mutableLiveData2 = this._showCollectStatusToastBanner;
                Intrinsics.checkNotNull(title2);
                mutableLiveData2.setValue(new CollectStatusToastBanner(title2, "", MulanBanner.BannerType.ERROR));
                FinderItem finderItem2 = this.currentSelectedFinderItem;
                if (finderItem2 == null || (finderDetailAnalyticsHelper = this.finderDetailAnalyticsHelper) == null) {
                    return;
                }
                finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(finderItem2, FinderDetailAnalyticsHelper.CollectCallbackCode.CANCEL_COLLECT_FAILED);
            }
        }
    }

    private final void handleCollectSuccess() {
        String id;
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper;
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper2;
        if (!this.isCollectAction) {
            MyFavourite myFavourite = this.myFavourite;
            if (myFavourite != null) {
                if ((myFavourite != null ? myFavourite.getUnCollectSuccess() : null) != null) {
                    MyFavourite myFavourite2 = this.myFavourite;
                    CollectBean unCollectSuccess = myFavourite2 != null ? myFavourite2.getUnCollectSuccess() : null;
                    Intrinsics.checkNotNull(unCollectSuccess);
                    String title = unCollectSuccess.getTitle();
                    MutableLiveData mutableLiveData = this._showCollectStatusToastBanner;
                    Intrinsics.checkNotNull(title);
                    mutableLiveData.setValue(new CollectStatusToastBanner(title, "", MulanBanner.BannerType.SUCCESS));
                    setCollectImageStatus(false, false);
                    FinderUtils finderUtils = FinderUtils.INSTANCE;
                    FinderItem finderItem = this.currentSelectedFinderItem;
                    id = finderItem != null ? finderItem.getId() : null;
                    finderUtils.removeCollectFacilityId(id + this.authenticationManager.getUserSwid());
                    FinderItem finderItem2 = this.currentSelectedFinderItem;
                    if (finderItem2 == null || (finderDetailAnalyticsHelper = this.finderDetailAnalyticsHelper) == null) {
                        return;
                    }
                    finderDetailAnalyticsHelper.analyticsCollectAlertViewEvent(finderItem2, FinderDetailAnalyticsHelper.CollectCallbackCode.CANCEL_COLLECT_SUCCESS);
                    return;
                }
                return;
            }
            return;
        }
        MyFavourite myFavourite3 = this.myFavourite;
        if (myFavourite3 != null) {
            if ((myFavourite3 != null ? myFavourite3.getCollectSuccess() : null) != null) {
                MyFavourite myFavourite4 = this.myFavourite;
                CollectBean collectSuccess = myFavourite4 != null ? myFavourite4.getCollectSuccess() : null;
                Intrinsics.checkNotNull(collectSuccess);
                String title2 = collectSuccess.getTitle();
                MyFavourite myFavourite5 = this.myFavourite;
                CollectBean collectSuccess2 = myFavourite5 != null ? myFavourite5.getCollectSuccess() : null;
                Intrinsics.checkNotNull(collectSuccess2);
                this._showCollectStatusToastBanner.setValue(new CollectStatusToastBanner(title2, collectSuccess2.getSubTitle(), MulanBanner.BannerType.SUCCESS));
                setCollectImageStatus(true, true);
                FinderUtils finderUtils2 = FinderUtils.INSTANCE;
                FinderItem finderItem3 = this.currentSelectedFinderItem;
                id = finderItem3 != null ? finderItem3.getId() : null;
                finderUtils2.addCollectFacilityId(id + this.authenticationManager.getUserSwid());
                FinderItem finderItem4 = this.currentSelectedFinderItem;
                if (finderItem4 == null || (finderDetailAnalyticsHelper2 = this.finderDetailAnalyticsHelper) == null) {
                    return;
                }
                finderDetailAnalyticsHelper2.analyticsCollectAlertViewEvent(finderItem4, FinderDetailAnalyticsHelper.CollectCallbackCode.ADD_COLLECT_SUCCESS);
            }
        }
    }

    private final void handlePoiDetailMap() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C03601(null), 3, null);
    }

    private final void initAnalyticsEvent() {
        FinderItem finderItem;
        Facility.FacilityDataType type;
        FinderItem finderItem2;
        this.finderDetailAnalyticsHelper = new FinderDetailAnalyticsHelper(this.analyticsHelper, FinderDetailAnalyticsHelper.FinderPageCode.FINDER_DETAIL_MAP_PAGE, isDefaultDetailMap());
        int i = WhenMappings.$EnumSwitchMapping$1[this.detailMapType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                return;
            }
            this.analyticsHelper.trackEvent("map_view", Maps.immutableEntry("entry_point", FinderAnalyticsConstants.FINDER_MAP_ENTRY_DETAIL_BUTTON), Maps.immutableEntry("screen_type", "map"), Maps.immutableEntry("page_name", "content/map"));
            return;
        }
        FinderDetailModel finderDetailModel = this.finderDetailModel;
        String type2 = null;
        String id = (finderDetailModel == null || (finderItem2 = finderDetailModel.getFinderItem()) == null) ? null : finderItem2.getId();
        FinderDetailModel finderDetailModel2 = this.finderDetailModel;
        if (finderDetailModel2 != null && (finderItem = finderDetailModel2.getFinderItem()) != null && (type = finderItem.getType()) != null) {
            type2 = type.getType();
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", "find_on_map");
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        analyticsHelper.trackEvent("page_view", entryImmutableEntry, Maps.immutableEntry("page_name", finderAnalyticsConstants.buildDSPDetailMapPageName(type2, id)));
        this.analyticsHelper.trackEvent("map_view", Maps.immutableEntry("screen_type", "find_on_map"), Maps.immutableEntry("page_name", finderAnalyticsConstants.buildDSPDetailMapPageName(type2, id)), Maps.immutableEntry("entry_point", FinderAnalyticsConstants.DSP_MAP_VALUE_STANDBYPASS_DETAIL));
    }

    private final void initData() {
        if (isDPADetailMap()) {
            DetailMapViewModelParam detailMapViewModelParam = this.detailMapViewModelParam;
            List<FinderItem> facilityList = detailMapViewModelParam != null ? detailMapViewModelParam.getFacilityList() : null;
            this.facilityList = facilityList;
            this.ancestorFinderItem = buildAncestorFinderItem(facilityList);
            initDataBindingView$default(this, null, 1, null);
            return;
        }
        if (!isDCSDetailMap()) {
            if (isDefaultDetailMap() && getFacilityId().length() > 0) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C03611(null), 3, null);
                return;
            }
            if (isPoiDetailMap()) {
                handlePoiDetailMap();
                return;
            } else {
                if (isDefaultDetailMap() || isDSPDetailMap()) {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C03622(null), 3, null);
                    return;
                }
                return;
            }
        }
        DetailMapViewModelParam detailMapViewModelParam2 = this.detailMapViewModelParam;
        DCSMapType dcsMapType = detailMapViewModelParam2 != null ? detailMapViewModelParam2.getDcsMapType() : null;
        int i = dcsMapType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dcsMapType.ordinal()];
        if (i == 1) {
            DetailMapViewModelParam detailMapViewModelParam3 = this.detailMapViewModelParam;
            List<FinderItem> listBuildDcsFacilityList = buildDcsFacilityList(detailMapViewModelParam3 != null ? detailMapViewModelParam3.getMapLink() : null);
            this.facilityList = listBuildDcsFacilityList;
            this.ancestorFinderItem = buildAncestorFinderItem(listBuildDcsFacilityList);
            initDataBindingView$default(this, null, 1, null);
            return;
        }
        if (i == 2) {
            fetchDCSAccessFacility(this.detailMapViewModelParam);
            return;
        }
        if (i != 3) {
            return;
        }
        DCSServiceManager dCSServiceManager = this.dcsServiceManager;
        DetailMapViewModelParam detailMapViewModelParam4 = this.detailMapViewModelParam;
        String productTypeId = detailMapViewModelParam4 != null ? detailMapViewModelParam4.getProductTypeId() : null;
        DetailMapViewModelParam detailMapViewModelParam5 = this.detailMapViewModelParam;
        dCSServiceManager.fetchDCSFacilityInfo(productTypeId, detailMapViewModelParam5 != null ? detailMapViewModelParam5.getProductPackageId() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initDataBindingView(FinderItem selectedFinderItem) {
        initCurrentSelectedFinderItem(false, selectedFinderItem);
        setDetailMapFragment(selectedFinderItem != null ? selectedFinderItem.getId() : null);
        this._isShowCollectView.setValue(Boolean.valueOf(isShowCollectView()));
    }

    static /* synthetic */ void initDataBindingView$default(FinderDetailMapViewModel finderDetailMapViewModel, FinderItem finderItem, int i, Object obj) {
        if ((i & 1) != 0) {
            finderItem = null;
        }
        finderDetailMapViewModel.initDataBindingView(finderItem);
    }

    private final void initShowTimeAndStatusInfo(FinderItem finderItem, List<FacilityFacet> facetList) {
        List<FacilityFacet> list;
        if (finderItem == null || (list = facetList) == null || list.isEmpty() || this.schedulesAndWaitTimesWrapper.getWaitTimesEvent() == null || this.schedulesAndWaitTimesWrapper.getSchedulesEvent() == null) {
            return;
        }
        SchedulesEvent schedulesEvent = this.schedulesAndWaitTimesWrapper.getSchedulesEvent();
        CharSequence listStatus = this.facilityStatusRule.getListStatus(finderItem, facetList, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), schedulesEvent);
        Intrinsics.checkNotNullExpressionValue(listStatus, "getListStatus(...)");
        CharSequence showTimes = FinderAdapterUtils.getShowTimes(this.facilityUIManager, this.facilityStatusRule, finderItem, facetList, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), schedulesEvent, TextUtils.isEmpty(listStatus));
        Intrinsics.checkNotNullExpressionValue(showTimes, "getShowTimes(...)");
        MutableLiveData mutableLiveData = this._showTimeAndStatusInfo;
        FacilityStatusRule facilityStatusRule = this.facilityStatusRule;
        WaitTimesEvent waitTimesEvent = this.schedulesAndWaitTimesWrapper.getWaitTimesEvent();
        Intrinsics.checkNotNullExpressionValue(waitTimesEvent, "getWaitTimesEvent(...)");
        Intrinsics.checkNotNull(schedulesEvent);
        mutableLiveData.setValue(new ShowTimeAndStatusInfo(showTimes, listStatus, facilityStatusRule, finderItem, waitTimesEvent, schedulesEvent));
    }

    private final boolean isDCSDetailMap() {
        return DetailMapType.DCS == this.detailMapType;
    }

    private final boolean isDPADetailMap() {
        return DetailMapType.DPA == this.detailMapType;
    }

    private final boolean isDSPDetailMap() {
        return DetailMapType.DSP == this.detailMapType;
    }

    private final boolean isDefaultDetailMap() {
        return DetailMapType.DEFAULT == this.detailMapType;
    }

    private final boolean isPoiDetailMap() {
        return DetailMapType.POI == this.detailMapType;
    }

    private final boolean isShowCollectView() {
        FinderItem finderItem;
        if (isDSPDetailMap() || isPoiDetailMap() || (finderItem = this.currentSelectedFinderItem) == null) {
            return false;
        }
        FinderItemUtils finderItemUtils = FinderItemUtils.INSTANCE;
        Intrinsics.checkNotNull(finderItem);
        if (finderItemUtils.isPOIType(finderItem.getType())) {
            return false;
        }
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        if (finderUtils.buildDisplayInType(this.currentSelectedFinderItem) == FacilityDisplayInType.HOT_PAGE) {
            return false;
        }
        FinderItem finderItem2 = this.currentSelectedFinderItem;
        Intrinsics.checkNotNull(finderItem2);
        FacilityType facilityType = finderItem2.getFacilityType();
        Intrinsics.checkNotNullExpressionValue(facilityType, "getFacilityType(...)");
        return finderUtils.isCollectFacilityType(facilityType) && finderUtils.collectToggleOn(this.myFavourite);
    }

    private final void onResumeTrackEvent() {
        String id;
        Facility.FacilityDataType type;
        if (!isDefaultDetailMap() || this.currentSelectedFinderItem == null) {
            return;
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", "find_on_map");
        FinderItem finderItem = this.currentSelectedFinderItem;
        String strSplitFacilityId = null;
        String type2 = (finderItem == null || (type = finderItem.getType()) == null) ? null : type.getType();
        FinderItem finderItem2 = this.currentSelectedFinderItem;
        if (finderItem2 != null && (id = finderItem2.getId()) != null) {
            strSplitFacilityId = FacilityAnalyticsHelperUtilsKt.splitFacilityId(id);
        }
        analyticsHelper.trackEvent("page_view", entryImmutableEntry, Maps.immutableEntry("page_name", "content/findonmap/" + type2 + "/" + strSplitFacilityId));
    }

    private final void refreshCollect() {
        if (isShowCollectView()) {
            if (!this.isRestartCallCollectService || !this.authenticationManager.isUserAuthenticated()) {
                refreshCollectApi();
                return;
            }
            setRestartCallCollectService(false);
            this.isCollectAction = true;
            executeCollectAction();
        }
    }

    private final void refreshCollectApi() {
        if (Intrinsics.areEqual(this._isShowCollectView.getValue(), Boolean.FALSE)) {
            return;
        }
        if (this.authenticationManager.isUserAuthenticated()) {
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            if (!finderUtils.getCollectFacilityIds().isEmpty()) {
                ArrayList<String> collectFacilityIds = finderUtils.getCollectFacilityIds();
                FinderItem finderItem = this.currentSelectedFinderItem;
                if (collectFacilityIds.contains((finderItem != null ? finderItem.getId() : null) + this.authenticationManager.getUserSwid())) {
                    setCollectImageStatus(true, false);
                    return;
                }
            }
        }
        refreshCollectServiceStatus();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003b  */
    /* JADX WARN: Code duplicated, block: B:26:0x003f  */
    private final void refreshCollectServiceStatus() {
        FinderItem finderItem;
        FinderItem finderItem2;
        String id;
        String id2 = null;
        if (!this.authenticationManager.isUserAuthenticated() || !FinderUtils.INSTANCE.collectToggleOn(this.myFavourite)) {
            MutableLiveData mutableLiveData = this._setCollectTips;
            MyFavourite myFavourite = this.myFavourite;
            mutableLiveData.setValue(myFavourite != null ? myFavourite.getUnCollectContentonMap() : null);
            return;
        }
        FinderDetailModel finderDetailModel = this.finderDetailModel;
        if (finderDetailModel == null || (finderItem2 = finderDetailModel.getFinderItem()) == null) {
            finderItem = this.currentSelectedFinderItem;
            if (finderItem != null) {
                id2 = finderItem.getId();
            }
        } else {
            String id3 = finderItem2.getId();
            if (id3 == null || id3.length() == 0) {
                finderItem2 = null;
            }
            if (finderItem2 == null || (id = finderItem2.getId()) == null) {
                finderItem = this.currentSelectedFinderItem;
                if (finderItem != null) {
                    id2 = finderItem.getId();
                }
            } else {
                id2 = id;
            }
        }
        this.assembleUpsellManager.callCollectStatus(this.authenticationManager.getUserSwid(), id2);
    }

    private final void setCollectImageStatus(boolean isCollect, boolean isPlayAnimation) {
        this.isCollectAction = !isCollect;
        MutableLiveData mutableLiveData = this._setCollectImageStatus;
        MyFavourite myFavourite = this.myFavourite;
        String collectContentonMap = myFavourite != null ? myFavourite.getCollectContentonMap() : null;
        MyFavourite myFavourite2 = this.myFavourite;
        mutableLiveData.setValue(new CollectImageStatus(isCollect, isPlayAnimation, collectContentonMap, myFavourite2 != null ? myFavourite2.getUnCollectContentonMap() : null));
    }

    private final void setDetailMapFragment(String selectedFacilityId) {
        DetailMapFragment detailMapFragmentNewInstance;
        MutableLiveData mutableLiveData = this._detailMapFragment;
        if (CollectionsUtils.isNullOrEmpty(this.facilityList)) {
            FinderDetailModel finderDetailModel = this.finderDetailModel;
            detailMapFragmentNewInstance = finderDetailModel != null ? DetailMapFragment.newInstance(finderDetailModel, false) : null;
        } else {
            detailMapFragmentNewInstance = DetailMapFragment.newInstance(this.facilityList, selectedFacilityId, false, this.isShowCardInfo);
        }
        mutableLiveData.setValue(detailMapFragmentNewInstance);
    }

    public final void executeCollectAction() {
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper;
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper2;
        if (this.isCollectAction) {
            AssembleUpsellManager assembleUpsellManager = this.assembleUpsellManager;
            String userSwid = this.authenticationManager.getUserSwid();
            FinderItem finderItem = this.currentSelectedFinderItem;
            assembleUpsellManager.callAddCollect(userSwid, finderItem != null ? finderItem.getId() : null);
            FinderItem finderItem2 = this.currentSelectedFinderItem;
            if (finderItem2 == null || (finderDetailAnalyticsHelper2 = this.finderDetailAnalyticsHelper) == null) {
                return;
            }
            finderDetailAnalyticsHelper2.analyticsCollectEvent(finderItem2, true);
            return;
        }
        AssembleUpsellManager assembleUpsellManager2 = this.assembleUpsellManager;
        String userSwid2 = this.authenticationManager.getUserSwid();
        FinderItem finderItem3 = this.currentSelectedFinderItem;
        assembleUpsellManager2.callCancelCollect(userSwid2, finderItem3 != null ? finderItem3.getId() : null);
        FinderItem finderItem4 = this.currentSelectedFinderItem;
        if (finderItem4 == null || (finderDetailAnalyticsHelper = this.finderDetailAnalyticsHelper) == null) {
            return;
        }
        finderDetailAnalyticsHelper.analyticsCollectEvent(finderItem4, false);
    }

    public final LiveData getDetailMapFragment() {
        return this.detailMapFragment;
    }

    public final LiveData getNeedDisplayFinderItemCardInfo() {
        return this.needDisplayFinderItemCardInfo;
    }

    public final LiveData getSetCollectImageStatus() {
        return this.setCollectImageStatus;
    }

    public final LiveData getSetCollectTips() {
        return this.setCollectTips;
    }

    public final LiveData getShowCollectStatusToastBanner() {
        return this.showCollectStatusToastBanner;
    }

    public final LiveData getShowGeneralServiceErrorBanner() {
        return this.showGeneralServiceErrorBanner;
    }

    public final LiveData getShowTimeAndStatusInfo() {
        return this.showTimeAndStatusInfo;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    public final void initCurrentSelectedFinderItem(boolean isClick, FinderItem currentFinderItem) {
        CardViewState cardViewState;
        if (currentFinderItem == null) {
            if (CollectionsUtils.isNullOrEmpty(this.facilityList)) {
                FinderUtils finderUtils = FinderUtils.INSTANCE;
                currentFinderItem = finderUtils.findRecentFacility(this.context, finderUtils.buildFacilityPins(this.finderDetailModel));
            } else {
                FinderUtils finderUtils2 = FinderUtils.INSTANCE;
                Context context = this.context;
                List<? extends FinderItem> list = this.facilityList;
                Intrinsics.checkNotNull(list);
                currentFinderItem = finderUtils2.findRecentFacility(context, list);
            }
        }
        if (currentFinderItem != null) {
            if (isDSPDetailMap() && !isClick) {
                cardViewState = CardViewState.DSP_CARD_VIEW;
            } else if (isClick || !isDCSDetailMap() || DCSMapType.MAPLINK == this.dcsMapType || CollectionsUtils.isNullOrEmpty(this.facilityList)) {
                cardViewState = CardViewState.DEFAULT_CARD_VIEW;
            } else {
                List<? extends FinderItem> list2 = this.facilityList;
                Intrinsics.checkNotNull(list2);
                if (list2.size() > 1) {
                    cardViewState = CardViewState.HIND_CARD_VIEW;
                } else {
                    cardViewState = CardViewState.DEFAULT_CARD_VIEW;
                }
            }
            List<FacilityFacet> listFindFacetsByFacilityId = this.facilityUIManager.findFacetsByFacilityId(currentFinderItem.getId());
            this.currentSelectedFinderItem = currentFinderItem;
            this.isShowCardInfo = cardViewState != CardViewState.HIND_CARD_VIEW;
            MutableLiveData mutableLiveData = this._needDisplayFinderItemCardInfo;
            FinderItem finderItem = this.ancestorFinderItem;
            Intrinsics.checkNotNull(listFindFacetsByFacilityId);
            mutableLiveData.setValue(new CardInfoModel(currentFinderItem, finderItem, cardViewState, listFindFacetsByFacilityId));
        }
    }

    public final boolean isMultiplePoi() {
        FinderItem finderItem;
        List<? extends FinderItem> list = this.facilityList;
        if (list != null && !list.isEmpty()) {
            List<? extends FinderItem> list2 = this.facilityList;
            Intrinsics.checkNotNull(list2);
            if (list2.size() > 1) {
                return true;
            }
        }
        FinderDetailModel finderDetailModel = this.finderDetailModel;
        return finderDetailModel != null && (finderItem = finderDetailModel.getFinderItem()) != null && finderItem.hasMultilocation() && FinderUtils.INSTANCE.buildFacilityPins(this.finderDetailModel).size() > 1;
    }

    /* JADX INFO: renamed from: isNeedDisplayTodayPlanTag, reason: from getter */
    public final LiveData getIsNeedDisplayTodayPlanTag() {
        return this.isNeedDisplayTodayPlanTag;
    }

    /* JADX INFO: renamed from: isShowCollectView, reason: collision with other method in class and from getter */
    public final LiveData getIsShowCollectView() {
        return this.isShowCollectView;
    }

    public final void navigateToMyFavouritePageTrackEvent() {
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper;
        FinderItem finderItem = this.currentSelectedFinderItem;
        if (finderItem == null || (finderDetailAnalyticsHelper = this.finderDetailAnalyticsHelper) == null) {
            return;
        }
        finderDetailAnalyticsHelper.analyticsCollectAlertClickEvent(finderItem);
    }

    public final void navigationClickTrackEvent() {
        String id;
        Facility.FacilityDataType type;
        if (isDefaultDetailMap()) {
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            Map.Entry entryImmutableEntry = Maps.immutableEntry("page_name", "content/map");
            Map.Entry entryImmutableEntry2 = Maps.immutableEntry("screen_type", "find_on_map");
            FinderItem finderItem = this.currentSelectedFinderItem;
            String strSplitFacilityId = null;
            Map.Entry entryImmutableEntry3 = Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType((finderItem == null || (type = finderItem.getType()) == null) ? null : type.getType()));
            FinderItem finderItem2 = this.currentSelectedFinderItem;
            if (finderItem2 != null && (id = finderItem2.getId()) != null) {
                strSplitFacilityId = FacilityAnalyticsHelperUtilsKt.splitFacilityId(id);
            }
            analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_NAVI_EVENT_MAP_ROUTE_CLICK, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", strSplitFacilityId));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.eventBus.unregister(this);
        super.onCleared();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.myFavourite = this.acpUtils.getCollectAcpConfigure();
        this.facilityUIManager.lookupSchedules();
        if (this.authenticationManager.isUserAuthenticated()) {
            this.myPlanManager.cellTodayPlanService();
        }
        initData();
        initAnalyticsEvent();
    }

    @Subscribe
    public final void onDCSFacilityAccessEvent(DCSServiceManagerImpl.DCSFacilityAccessResponseEvent event) {
        List<GroupInfo.Facility> facilities;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPayload() == null) {
            return;
        }
        DCSFacilityAccessResponse payload = event.getPayload();
        Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.disney.wdpro.facilityui.activities.dcs.response.DCSFacilityAccessResponse");
        DCSFacilityAccessResponse dCSFacilityAccessResponse = payload;
        if (!event.isSuccess() || dCSFacilityAccessResponse.getFacilities() == null || (facilities = dCSFacilityAccessResponse.getFacilities()) == null || facilities.isEmpty()) {
            return;
        }
        List<FinderItem> listBuildDcsFacilityList = buildDcsFacilityList(dCSFacilityAccessResponse.getFacilities());
        this.facilityList = listBuildDcsFacilityList;
        this.ancestorFinderItem = buildAncestorFinderItem(listBuildDcsFacilityList);
        initDataBindingView$default(this, null, 1, null);
    }

    @Subscribe
    public final void onDCSFacilityInfoEvent(DCSServiceManagerImpl.DCSFacilityResponseEvent event) {
        List<GroupInfo> groupInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getPayload() == null) {
            return;
        }
        DCSFacilityResponse payload = event.getPayload();
        Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.disney.wdpro.facilityui.activities.dcs.response.DCSFacilityResponse");
        DCSFacilityResponse dCSFacilityResponse = payload;
        if (!event.isSuccess() || dCSFacilityResponse.getGroupInfo() == null || (groupInfo = dCSFacilityResponse.getGroupInfo()) == null || groupInfo.isEmpty()) {
            return;
        }
        List<FinderItem> listBuildDcsFacilityList = buildDcsFacilityList(dCSFacilityResponse.getGroupInfo().get(0).getFacilities());
        this.facilityList = listBuildDcsFacilityList;
        this.ancestorFinderItem = buildAncestorFinderItem(listBuildDcsFacilityList);
        initDataBindingView$default(this, null, 1, null);
    }

    @Subscribe
    public final void onFacilityCollectCallResponseEvent(AssembleUpsellManager.FacilityCollectCallResponseEvent event) {
        if (event == null || !event.isSuccess() || event.getPayload() == null || event.getPayload().getData() == null) {
            handleCollectError();
        } else {
            handleCollectSuccess();
        }
    }

    @Subscribe
    public final void onFacilityCollectStatusCallResponseEvent(AssembleUpsellManager.FacilityCollectStatusEvent event) {
        if (event == null || !event.isSuccess() || event.getPayload() == null || event.getPayload().getData() == null) {
            this._showGeneralServiceErrorBanner.setValue(Unit.INSTANCE);
            return;
        }
        Boolean data = event.getPayload().getData();
        Intrinsics.checkNotNull(data);
        setCollectImageStatus(data.booleanValue(), false);
        Boolean data2 = event.getPayload().getData();
        Intrinsics.checkNotNull(data2);
        if (data2.booleanValue()) {
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            FinderItem finderItem = this.currentSelectedFinderItem;
            String id = finderItem != null ? finderItem.getId() : null;
            finderUtils.addCollectFacilityId(id + this.authenticationManager.getUserSwid());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        refreshCollect();
        onResumeTrackEvent();
    }

    @Subscribe
    public final void onSchedulesEvent(SchedulesEvent schedulesEvent) {
        String id;
        if (schedulesEvent == null || this.currentSelectedFinderItem == null) {
            return;
        }
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        FinderItem finderItem = this.ancestorFinderItem;
        if (finderItem == null || (id = finderItem.getId()) == null) {
            FinderItem finderItem2 = this.currentSelectedFinderItem;
            Intrinsics.checkNotNull(finderItem2);
            id = finderItem2.getId();
        }
        List<FacilityFacet> listFindFacetsByFacilityId = facilityUIManager.findFacetsByFacilityId(id);
        FinderItem finderItem3 = this.ancestorFinderItem;
        if (finderItem3 == null) {
            finderItem3 = this.currentSelectedFinderItem;
        }
        initShowTimeAndStatusInfo(finderItem3, listFindFacetsByFacilityId);
    }

    @Subscribe
    public final void onTodayPlanEvent(MyPlanManager.ToDayPlanEvent event) {
        TodayPlanResponse payload;
        TodayPlan data;
        FinderUtils.INSTANCE.setToDayPlanFacilityIds((event == null || (payload = event.getPayload()) == null || (data = payload.getData()) == null) ? null : data.getFacilities());
        this._isNeedDisplayTodayPlanTag.setValue(this.currentSelectedFinderItem);
    }

    public final void setInitParam(DetailMapViewModelParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.detailMapViewModelParam = param;
        this.detailMapType = param.getMapType();
    }

    public final void setRestartCallCollectService(boolean isRestartCall) {
        this.isRestartCallCollectService = isRestartCall;
    }
}
