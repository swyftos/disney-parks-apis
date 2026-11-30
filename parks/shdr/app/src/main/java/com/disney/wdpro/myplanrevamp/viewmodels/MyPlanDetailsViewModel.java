package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.model.EntitlementType;
import com.disney.wdpro.myplanrevamp.model.Facilities;
import com.disney.wdpro.myplanrevamp.model.GeneralInfo;
import com.disney.wdpro.myplanrevamp.model.MyPlanDetailInfo;
import com.disney.wdpro.myplanrevamp.model.MyPlanDetailResponse;
import com.disney.wdpro.myplanrevamp.model.OrderInfo;
import com.disney.wdpro.myplanrevamp.model.RedeemInfo;
import com.disney.wdpro.myplanrevamp.model.UniDomain;
import com.disney.wdpro.myplanrevamp.model.UniQrcodeGeneratedItemBean;
import com.disney.wdpro.myplanrevamp.model.UniQrcodeListResponse;
import com.disney.wdpro.myplanrevamp.model.body.MyPlanDetailRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.UniQrcodeListRequest;
import com.disney.wdpro.myplanrevamp.page_param.MyPlanDetailsPageParam;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeMessageUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010M\u001a\u00020NH\u0014J\u0010\u0010O\u001a\u00020N2\b\u00107\u001a\u0004\u0018\u000108J\u0010\u0010P\u001a\u00020N2\b\b\u0002\u0010B\u001a\u00020\u001bJ\u0006\u0010Q\u001a\u00020NJ\b\u0010R\u001a\u00020NH\u0007J\b\u0010S\u001a\u00020NH\u0007J\b\u0010T\u001a\u00020NH\u0007J\u0010\u0010U\u001a\u00020N2\u0006\u0010V\u001a\u00020WH\u0007J\u0010\u0010X\u001a\u00020N2\u0006\u0010V\u001a\u00020YH\u0007J\"\u0010Z\u001a\u00020N2\b\u0010[\u001a\u0004\u0018\u00010:2\u000e\u0010\\\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001fH\u0002J\"\u0010]\u001a\u00020N2\b\u0010[\u001a\u0004\u0018\u00010:2\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001fH\u0002J\u0017\u0010_\u001a\u00020N2\b\u0010`\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0002\u0010aJ\b\u0010b\u001a\u00020NH\u0002J'\u0010c\u001a\u00020N2\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001f2\b\u0010e\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0002\u0010gJ\b\u0010h\u001a\u00020NH\u0002J\u001e\u0010i\u001a\u00020N2\u0006\u0010j\u001a\u00020\u001b2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020)0\u001fH\u0002J\u001e\u0010l\u001a\b\u0012\u0004\u0012\u00020)0\u001f2\u000e\u0010\\\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001fH\u0002J\u0014\u0010m\u001a\u0004\u0018\u00010n2\b\u00107\u001a\u0004\u0018\u000108H\u0002J&\u0010o\u001a\b\u0012\u0004\u0012\u00020)0\u001f2\u0006\u0010p\u001a\u00020q2\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001fH\u0002J\u001e\u00105\u001a\u00020N2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020)0\u001f2\u0006\u0010e\u001a\u00020fH\u0002J\"\u0010\u0016\u001a\u00020N2\u0006\u0010r\u001a\u00020H2\u0006\u0010s\u001a\u00020t2\b\b\u0002\u0010u\u001a\u00020\u001bH\u0002J\u0018\u0010v\u001a\u00020N2\u000e\u0010w\u001a\n\u0012\u0004\u0012\u00020x\u0018\u00010\u001fH\u0002J$\u0010y\u001a\b\u0012\u0004\u0012\u00020z0\u001f2\u000e\u0010{\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\u001fH\u0082@¢\u0006\u0002\u0010|J\u001f\u0010}\u001a\b\u0012\u0004\u0012\u00020~0\u001f2\b\u0010\u007f\u001a\u0004\u0018\u00010HH\u0082@¢\u0006\u0003\u0010\u0080\u0001J\t\u0010\u0081\u0001\u001a\u00020NH\u0002J.\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0006\u0010[\u001a\u00020:2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010H2\u000f\u0010\u0085\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0\u001fH\u0002J\u001a\u0010\u0086\u0001\u001a\u00020N2\u0007\u0010\u0087\u0001\u001a\u00020H2\b\u0010\u007f\u001a\u0004\u0018\u00010HJ\t\u0010\u0088\u0001\u001a\u00020NH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001f0\u0017¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R&\u0010'\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u001f0(0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010*\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u001f0(0\u0017¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u001a\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u001f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u001f0\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0019R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002010\u0017¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0019R\u001a\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u001f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u001f0\u0017¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0019R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020)0EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010G\u001a\u0004\u0018\u00010H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010J¨\u0006\u0089\u0001"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanDetailsViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "_showToast", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "showToast", "Landroidx/lifecycle/LiveData;", "getShowToast", "()Landroidx/lifecycle/LiveData;", "_showDialog", "", "showDialog", "getShowDialog", "_orderList", "", "Lcom/disney/wdpro/myplanrevamp/model/OrderInfo;", "orderList", "getOrderList", "_detailFacilityList", "Lcom/disney/wdpro/myplanrevamp/model/DetailListModel;", "detailFacilityList", "getDetailFacilityList", "_qRCodeInfoList", "Lkotlin/Pair;", "Lcom/disney/wdpro/myplanrevamp/model/RedeemInfo;", "qRCodeInfoList", "getQRCodeInfoList", "_generalInfoList", "Lcom/disney/wdpro/myplanrevamp/model/GeneralInfo;", "generalInfoList", "getGeneralInfoList", "_detailInfo", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDetailInfo;", "detailInfo", "getDetailInfo", "_updateDynamicQrCodeServiceTime", "updateDynamicQrCodeServiceTime", "getUpdateDynamicQrCodeServiceTime", "pageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanDetailsPageParam;", "currentEntitlementType", "Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "retryDynamicQrCodeJob", "Lkotlinx/coroutines/Job;", "dynamicQrCodeTimeRefreshJob", "refreshDynamicQrCodeTimeInterval", "", "isDynamicQrCodeRetryRefreshOpen", "isScrollFirstQrCodeItem", "isPullDownRefresh", "needTrackPageViewEvent", "currentQrCodeInfoList", "", "currentDetailInfo", "entryPointTrack", "", "getEntryPointTrack", "()Ljava/lang/String;", "trackPageName", "getTrackPageName", "onCleared", "", "initData", "callDetailService", "retryRefreshDynamicQrCode", "onCreate", "onResume", "onDestroy", "onMyPlanDetailEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanDetailEvent;", "onUniQrcodeListEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$UniQrcodeListEvent;", "handleQrCodeInfo", "entitlementType", "redeemInfos", "callDynamicQrCodeService", "allQrCodeInfoList", "startRetryRefreshDynamicQrCodeTimer", "refreshTimeInterval", "(Ljava/lang/Integer;)V", "stopRetryRefreshDynamicQrCodeTimer", "startDynamicQrCodeTimeRefreshTimer", "dynamicQrCodeInfoList", "serviceTime", "", "(Ljava/util/List;Ljava/lang/Long;)V", "stopDynamicQrCodeTimeRefreshTimer", "updateCurrentQrCodeInfoList", "isScrollFirstItem", "qrCodeInfoList", "fetchDynamicQrCodeInfoList", "buildDetailRequestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/MyPlanDetailRequestBody;", "buildQRCodeInfoList", "dynamicQrCodeListResponse", "Lcom/disney/wdpro/myplanrevamp/model/UniQrcodeListResponse;", "message", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "isShowCloseBtn", "updateFacilityList", "facilities", "Lcom/disney/wdpro/myplanrevamp/model/Facilities;", "fetchFinderItems", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "facilityIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchFacetsByFacilityId", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facilityId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showCannotBeforeCurrentDayDialog", "buildUniQrcodeRequestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/UniQrcodeListRequest;", "qRCodeIconCode", "businessIds", "trackingFacilityClickEvent", "ctaName", "trackingPageViewEvent", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailsViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _detailFacilityList;
    private final MutableLiveData _detailInfo;
    private final MutableLiveData _generalInfoList;
    private final MutableLiveData _orderList;
    private final MutableLiveData _qRCodeInfoList;
    private final MutableLiveData _showDialog;
    private final MutableLiveData _showToast;
    private final MutableLiveData _updateDynamicQrCodeServiceTime;
    private final Context context;
    private MyPlanDetailInfo currentDetailInfo;
    private EntitlementType currentEntitlementType;
    private List<RedeemInfo> currentQrCodeInfoList;
    private final LiveData detailFacilityList;
    private final LiveData detailInfo;
    private Job dynamicQrCodeTimeRefreshJob;
    private final StickyEventBus eventBus;
    private final FacilityDAO facilityDAO;
    private final FacilityUIManager facilityUIManager;
    private final LiveData generalInfoList;
    private boolean isDynamicQrCodeRetryRefreshOpen;
    private boolean isPullDownRefresh;
    private boolean isScrollFirstQrCodeItem;
    private final MyPlanTrackingHelper myPlanTrackingHelper;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private boolean needTrackPageViewEvent;
    private final LiveData orderList;
    private MyPlanDetailsPageParam pageParam;
    private final LiveData qRCodeInfoList;
    private int refreshDynamicQrCodeTimeInterval;
    private Job retryDynamicQrCodeJob;
    private final MyPlanSharedViewModel sharedViewModel;
    private final LiveData showDialog;
    private final LiveData showToast;
    private final LiveData updateDynamicQrCodeServiceTime;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementType.values().length];
            try {
                iArr[EntitlementType.ANNUAL_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementType.TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntitlementType.DPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntitlementType.AAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntitlementType.SMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntitlementType.DSP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EntitlementType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$fetchFacetsByFacilityId$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel", f = "MyPlanDetailsViewModel.kt", l = {346}, m = "fetchFacetsByFacilityId")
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
            return MyPlanDetailsViewModel.this.fetchFacetsByFacilityId(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$fetchFacetsByFacilityId$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "kotlin.jvm.PlatformType", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$fetchFacetsByFacilityId$2", f = "MyPlanDetailsViewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$facilityId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MyPlanDetailsViewModel.this.new AnonymousClass2(this.$facilityId, continuation);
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
            return MyPlanDetailsViewModel.this.facilityDAO.findFacetsByFacilityId(this.$facilityId);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$fetchFinderItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel", f = "MyPlanDetailsViewModel.kt", l = {341}, m = "fetchFinderItems")
    static final class C04131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04131(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPlanDetailsViewModel.this.fetchFinderItems(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$fetchFinderItems$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "kotlin.jvm.PlatformType", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$fetchFinderItems$2", f = "MyPlanDetailsViewModel.kt", l = {}, m = "invokeSuspend")
    static final class C04142 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $facilityIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04142(List<String> list, Continuation continuation) {
            super(2, continuation);
            this.$facilityIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MyPlanDetailsViewModel.this.new C04142(this.$facilityIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return MyPlanDetailsViewModel.this.facilityUIManager.getFinderItemsByIds(this.$facilityIds);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$startDynamicQrCodeTimeRefreshTimer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$startDynamicQrCodeTimeRefreshTimer$1", f = "MyPlanDetailsViewModel.kt", l = {237}, m = "invokeSuspend")
    static final class C04151 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<RedeemInfo> $dynamicQrCodeInfoList;
        final /* synthetic */ Long $serviceTime;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MyPlanDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04151(Long l, MyPlanDetailsViewModel myPlanDetailsViewModel, List<RedeemInfo> list, Continuation continuation) {
            super(2, continuation);
            this.$serviceTime = l;
            this.this$0 = myPlanDetailsViewModel;
            this.$dynamicQrCodeInfoList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C04151 c04151 = new C04151(this.$serviceTime, this.this$0, this.$dynamicQrCodeInfoList, continuation);
            c04151.L$0 = obj;
            return c04151;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0030  */
        /* JADX WARN: Code duplicated, block: B:13:0x003e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003c -> B:14:0x003f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L20
                if (r1 != r2) goto L17
                java.lang.Object r1 = r8.L$1
                java.lang.Long r1 = (java.lang.Long) r1
                java.lang.Object r3 = r8.L$0
                kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
                kotlin.ResultKt.throwOnFailure(r9)
                goto L3f
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L20:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
                java.lang.Long r1 = r8.$serviceTime
                r3 = r9
            L2a:
                boolean r9 = kotlinx.coroutines.CoroutineScopeKt.isActive(r3)
                if (r9 == 0) goto L57
                r8.L$0 = r3
                r8.L$1 = r1
                r8.label = r2
                r4 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r8)
                if (r9 != r0) goto L3f
                return r0
            L3f:
                long r4 = r1.longValue()
                r9 = 1000(0x3e8, float:1.401E-42)
                long r6 = (long) r9
                long r4 = r4 + r6
                java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
                com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel r9 = r8.this$0
                java.util.List<com.disney.wdpro.myplanrevamp.model.RedeemInfo> r4 = r8.$dynamicQrCodeInfoList
                long r5 = r1.longValue()
                com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel.access$updateDynamicQrCodeServiceTime(r9, r4, r5)
                goto L2a
            L57:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel.C04151.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$startRetryRefreshDynamicQrCodeTimer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$startRetryRefreshDynamicQrCodeTimer$1", f = "MyPlanDetailsViewModel.kt", l = {219}, m = "invokeSuspend")
    static final class C04161 extends SuspendLambda implements Function2 {
        final /* synthetic */ Integer $refreshTimeInterval;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MyPlanDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04161(Integer num, MyPlanDetailsViewModel myPlanDetailsViewModel, Continuation continuation) {
            super(2, continuation);
            this.$refreshTimeInterval = num;
            this.this$0 = myPlanDetailsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C04161 c04161 = new C04161(this.$refreshTimeInterval, this.this$0, continuation);
            c04161.L$0 = obj;
            return c04161;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002a  */
        /* JADX WARN: Code duplicated, block: B:13:0x003e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003c -> B:14:0x003f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L1c
                if (r1 != r2) goto L13
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3f
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                r1 = r8
            L24:
                boolean r8 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r8 == 0) goto L55
                java.lang.Integer r8 = r7.$refreshTimeInterval
                int r8 = r8.intValue()
                long r3 = (long) r8
                r5 = 1000(0x3e8, double:4.94E-321)
                long r3 = r3 * r5
                r7.L$0 = r1
                r7.label = r2
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r3, r7)
                if (r8 != r0) goto L3f
                return r0
            L3f:
                com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel r8 = r7.this$0
                r3 = 0
                com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel.access$setScrollFirstQrCodeItem$p(r8, r3)
                com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel r8 = r7.this$0
                com.disney.wdpro.myplanrevamp.model.EntitlementType r3 = com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel.access$getCurrentEntitlementType$p(r8)
                com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel r4 = r7.this$0
                java.util.List r4 = com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel.access$getCurrentQrCodeInfoList$p(r4)
                com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel.access$callDynamicQrCodeService(r8, r3, r4)
                goto L24
            L55:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel.C04161.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$updateFacilityList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel$updateFacilityList$1", f = "MyPlanDetailsViewModel.kt", l = {323, 325}, m = "invokeSuspend")
    static final class C04171 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Facilities> $facilities;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ MyPlanDetailsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04171(List<Facilities> list, MyPlanDetailsViewModel myPlanDetailsViewModel, Continuation continuation) {
            super(2, continuation);
            this.$facilities = list;
            this.this$0 = myPlanDetailsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04171(this.$facilities, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00af  */
        /* JADX WARN: Code duplicated, block: B:46:0x0107  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
        
            if (r13 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00cc, code lost:
        
            if (r13 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ce, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00cc -> B:33:0x00cf). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 275
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel.C04171.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Inject
    public MyPlanDetailsViewModel(Context context, StickyEventBus eventBus, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, MyPlanViewAssemble myPlanViewAssemble, MyPlanSharedViewModel sharedViewModel, MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(facilityDAO, "facilityDAO");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "myPlanTrackingHelper");
        this.context = context;
        this.eventBus = eventBus;
        this.facilityDAO = facilityDAO;
        this.facilityUIManager = facilityUIManager;
        this.myPlanViewAssemble = myPlanViewAssemble;
        this.sharedViewModel = sharedViewModel;
        this.myPlanTrackingHelper = myPlanTrackingHelper;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._showToast = mutableLiveData;
        this.showToast = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._showDialog = mutableLiveData2;
        this.showDialog = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._orderList = mutableLiveData3;
        this.orderList = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._detailFacilityList = mutableLiveData4;
        this.detailFacilityList = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this._qRCodeInfoList = mutableLiveData5;
        this.qRCodeInfoList = mutableLiveData5;
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        this._generalInfoList = mutableLiveData6;
        this.generalInfoList = mutableLiveData6;
        MutableLiveData mutableLiveData7 = new MutableLiveData();
        this._detailInfo = mutableLiveData7;
        this.detailInfo = mutableLiveData7;
        MutableLiveData mutableLiveData8 = new MutableLiveData();
        this._updateDynamicQrCodeServiceTime = mutableLiveData8;
        this.updateDynamicQrCodeServiceTime = mutableLiveData8;
        this.refreshDynamicQrCodeTimeInterval = -1;
        this.needTrackPageViewEvent = true;
        this.currentQrCodeInfoList = new ArrayList();
        eventBus.register(this);
        this.isDynamicQrCodeRetryRefreshOpen = false;
    }

    private final MyPlanDetailRequestBody buildDetailRequestBody(MyPlanDetailsPageParam pageParam) {
        if (pageParam == null) {
            return null;
        }
        return new MyPlanDetailRequestBody(pageParam.getPlanId(), pageParam.getPlanDate(), pageParam.getCardId(), pageParam.getEntitlementType().getValue(), pageParam.getFacilityId(), pageParam.getConfirmationNumber(), pageParam.getTicketVid(), pageParam.getVisualIds());
    }

    private final List<RedeemInfo> buildQRCodeInfoList(UniQrcodeListResponse dynamicQrCodeListResponse, List<RedeemInfo> dynamicQrCodeInfoList) {
        List<RedeemInfo> list = dynamicQrCodeInfoList;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        String iconContent = dynamicQrCodeListResponse.getIconContent();
        if (iconContent == null && (iconContent = dynamicQrCodeListResponse.getDefaultIconContent()) == null) {
            iconContent = "";
        }
        Long currentTime = dynamicQrCodeListResponse.getCurrentTime();
        List<UniQrcodeGeneratedItemBean> generatedItems = dynamicQrCodeListResponse.getGeneratedItems();
        if (generatedItems == null) {
            generatedItems = CollectionsKt.emptyList();
        }
        List<RedeemInfo> list2 = dynamicQrCodeInfoList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            RedeemInfo redeemInfoCopy$default = RedeemInfo.copy$default((RedeemInfo) it.next(), null, null, null, null, null, null, null, null, null, null, 1023, null);
            if (!generatedItems.isEmpty()) {
                for (UniQrcodeGeneratedItemBean uniQrcodeGeneratedItemBean : generatedItems) {
                    if (Intrinsics.areEqual(redeemInfoCopy$default.getQrCodeVid(), uniQrcodeGeneratedItemBean.getBusinessId())) {
                        redeemInfoCopy$default.setShowRefreshLayout(false);
                        redeemInfoCopy$default.setCurrentTime(currentTime);
                        redeemInfoCopy$default.setQrCodeTagIcon(iconContent);
                        redeemInfoCopy$default.setQrCode(uniQrcodeGeneratedItemBean.getQrCode());
                        redeemInfoCopy$default.setBusinessId(uniQrcodeGeneratedItemBean.getBusinessId());
                    }
                }
            } else if (Intrinsics.areEqual(redeemInfoCopy$default.getQRCodeIsDynamic(), Boolean.TRUE)) {
                redeemInfoCopy$default.setShowRefreshLayout(true);
            }
            arrayList.add(redeemInfoCopy$default);
        }
        return arrayList;
    }

    private final UniQrcodeListRequest buildUniQrcodeRequestBody(EntitlementType entitlementType, String qRCodeIconCode, List<String> businessIds) {
        Pair pair;
        int i = WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()];
        if (i == 3) {
            UniDomain uniDomain = UniDomain.DPA;
            pair = TuplesKt.to(uniDomain.getCode(), uniDomain.getBusiness());
        } else if (i == 4) {
            UniDomain uniDomain2 = UniDomain.AAP;
            pair = TuplesKt.to(uniDomain2.getCode(), uniDomain2.getBusiness());
        } else if (i == 5) {
            UniDomain uniDomain3 = UniDomain.SMED;
            pair = TuplesKt.to(uniDomain3.getCode(), uniDomain3.getBusiness());
        } else if (i != 6) {
            pair = TuplesKt.to("", "");
        } else {
            UniDomain uniDomain4 = UniDomain.DSP;
            pair = TuplesKt.to(uniDomain4.getCode(), uniDomain4.getBusiness());
        }
        return new UniQrcodeListRequest((String) pair.component1(), (String) pair.component2(), businessIds, qRCodeIconCode, null, 16, null);
    }

    public static /* synthetic */ void callDetailService$default(MyPlanDetailsViewModel myPlanDetailsViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        myPlanDetailsViewModel.callDetailService(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callDynamicQrCodeService(EntitlementType entitlementType, List<RedeemInfo> allQrCodeInfoList) {
        List<RedeemInfo> list;
        if (entitlementType == null || (list = allQrCodeInfoList) == null || list.isEmpty()) {
            return;
        }
        List<RedeemInfo> listFetchDynamicQrCodeInfoList = fetchDynamicQrCodeInfoList(allQrCodeInfoList);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listFetchDynamicQrCodeInfoList.iterator();
        while (it.hasNext()) {
            String qrCodeVid = ((RedeemInfo) it.next()).getQrCodeVid();
            if (qrCodeVid != null) {
                arrayList.add(qrCodeVid);
            }
        }
        this.myPlanViewAssemble.getUniQrcodeList(buildUniQrcodeRequestBody(entitlementType, ((RedeemInfo) CollectionsKt.first((List) allQrCodeInfoList)).getQRCodeIconCode(), arrayList), allQrCodeInfoList);
    }

    private final List<RedeemInfo> fetchDynamicQrCodeInfoList(List<RedeemInfo> redeemInfos) {
        List<RedeemInfo> list = redeemInfos;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : redeemInfos) {
            if (Intrinsics.areEqual(((RedeemInfo) obj).getQRCodeIsDynamic(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchFacetsByFacilityId(String str, Continuation continuation) throws Throwable {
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
            if (str == null || str.length() == 0) {
                return CollectionsKt.emptyList();
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, null);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(io2, anonymousClass2, anonymousClass1);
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
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchFinderItems(List<String> list, Continuation continuation) throws Throwable {
        C04131 c04131;
        if (continuation instanceof C04131) {
            c04131 = (C04131) continuation;
            int i = c04131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04131.label = i - Integer.MIN_VALUE;
            } else {
                c04131 = new C04131(continuation);
            }
        } else {
            c04131 = new C04131(continuation);
        }
        Object objWithContext = c04131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04131.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C04142 c04142 = new C04142(list, null);
            c04131.label = 1;
            objWithContext = BuildersKt.withContext(io2, c04142, c04131);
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

    private final String getEntryPointTrack() {
        MyPlanDetailsPageParam myPlanDetailsPageParam = this.pageParam;
        if (myPlanDetailsPageParam != null) {
            return myPlanDetailsPageParam.getEntryPointTrack();
        }
        return null;
    }

    private final String getTrackPageName() {
        MyPlanDetailInfo myPlanDetailInfo = this.currentDetailInfo;
        EntitlementType entitlementType = myPlanDetailInfo != null ? myPlanDetailInfo.getEntitlementType() : null;
        int i = entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()];
        return (i == 1 || i == 2) ? "park_admission" : MyPlanTrackingConstants.MYPLAN_DETAIL_PAGE_NAME;
    }

    private final void handleQrCodeInfo(EntitlementType entitlementType, List<RedeemInfo> redeemInfos) {
        List<RedeemInfo> list = redeemInfos;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.isScrollFirstQrCodeItem = true;
        if (fetchDynamicQrCodeInfoList(redeemInfos).isEmpty()) {
            updateCurrentQrCodeInfoList(this.isScrollFirstQrCodeItem, redeemInfos);
        } else {
            callDynamicQrCodeService(entitlementType, redeemInfos);
        }
    }

    private final void showCannotBeforeCurrentDayDialog() {
        this._showDialog.setValue(Boolean.TRUE);
    }

    private final void showToast(String message, MulanBanner.BannerType bannerType, boolean isShowCloseBtn) {
        this._showToast.setValue(new ToastCopyCase(message, bannerType, isShowCloseBtn, false, 8, null));
    }

    static /* synthetic */ void showToast$default(MyPlanDetailsViewModel myPlanDetailsViewModel, String str, MulanBanner.BannerType bannerType, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        myPlanDetailsViewModel.showToast(str, bannerType, z);
    }

    private final void startDynamicQrCodeTimeRefreshTimer(List<RedeemInfo> dynamicQrCodeInfoList, Long serviceTime) {
        List<RedeemInfo> list = dynamicQrCodeInfoList;
        if (list == null || list.isEmpty() || serviceTime == null || serviceTime.longValue() <= 0 || this.dynamicQrCodeTimeRefreshJob != null) {
            return;
        }
        this.dynamicQrCodeTimeRefreshJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04151(serviceTime, this, dynamicQrCodeInfoList, null), 3, null);
    }

    private final void startRetryRefreshDynamicQrCodeTimer(Integer refreshTimeInterval) {
        if (refreshTimeInterval == null || refreshTimeInterval.intValue() <= 0) {
            return;
        }
        if (this.refreshDynamicQrCodeTimeInterval == refreshTimeInterval.intValue() && this.isDynamicQrCodeRetryRefreshOpen) {
            return;
        }
        Job job = this.retryDynamicQrCodeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.isDynamicQrCodeRetryRefreshOpen = true;
        this.refreshDynamicQrCodeTimeInterval = refreshTimeInterval.intValue();
        this.retryDynamicQrCodeJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04161(refreshTimeInterval, this, null), 3, null);
    }

    private final void stopDynamicQrCodeTimeRefreshTimer() {
        Job job = this.dynamicQrCodeTimeRefreshJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.dynamicQrCodeTimeRefreshJob = null;
    }

    private final void stopRetryRefreshDynamicQrCodeTimer() {
        Job job = this.retryDynamicQrCodeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.retryDynamicQrCodeJob = null;
    }

    private final void trackingPageViewEvent() {
        MyPlanDetailInfo myPlanDetailInfo;
        EntitlementType entitlementType;
        ArrayList arrayList;
        List<Facilities> facilities;
        MyPlanDetailInfo myPlanDetailInfo2;
        EntitlementType entitlementType2;
        MyPlanDetailInfo myPlanDetailInfo3 = this.currentDetailInfo;
        if (myPlanDetailInfo3 == null) {
            return;
        }
        EntitlementType entitlementType3 = myPlanDetailInfo3 != null ? myPlanDetailInfo3.getEntitlementType() : null;
        int i = entitlementType3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType3.ordinal()];
        String value = (i == 1 || i == 2 || i == 7 || (myPlanDetailInfo2 = this.currentDetailInfo) == null || (entitlementType2 = myPlanDetailInfo2.getEntitlementType()) == null) ? null : entitlementType2.getValue();
        MyPlanDetailInfo myPlanDetailInfo4 = this.currentDetailInfo;
        EntitlementType entitlementType4 = myPlanDetailInfo4 != null ? myPlanDetailInfo4.getEntitlementType() : null;
        int i2 = entitlementType4 != null ? WhenMappings.$EnumSwitchMapping$0[entitlementType4.ordinal()] : -1;
        String value2 = ((i2 != 1 && i2 != 2) || (myPlanDetailInfo = this.currentDetailInfo) == null || (entitlementType = myPlanDetailInfo.getEntitlementType()) == null) ? null : entitlementType.getValue();
        if (this.needTrackPageViewEvent) {
            this.needTrackPageViewEvent = false;
            MyPlanDetailInfo myPlanDetailInfo5 = this.currentDetailInfo;
            if (myPlanDetailInfo5 == null || (facilities = myPlanDetailInfo5.getFacilities()) == null) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = facilities.iterator();
                while (it.hasNext()) {
                    String facilityId = ((Facilities) it.next()).getFacilityId();
                    if (facilityId != null) {
                        arrayList2.add(facilityId);
                    }
                }
                arrayList = arrayList2;
            }
            MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
            String trackPageName = getTrackPageName();
            String entryPointTrack = getEntryPointTrack();
            MyPlanDetailInfo myPlanDetailInfo6 = this.currentDetailInfo;
            String productType = myPlanDetailInfo6 != null ? myPlanDetailInfo6.getProductType() : null;
            MyPlanDetailInfo myPlanDetailInfo7 = this.currentDetailInfo;
            myPlanTrackingHelper.trackingMyPlanDetailPageViewEvent(trackPageName, entryPointTrack, value, productType, value2, myPlanDetailInfo7 != null ? myPlanDetailInfo7.getEntitlementType() : null, arrayList);
        }
    }

    private final void updateCurrentQrCodeInfoList(boolean isScrollFirstItem, List<RedeemInfo> qrCodeInfoList) {
        this.currentQrCodeInfoList.clear();
        this.currentQrCodeInfoList.addAll(qrCodeInfoList);
        this._qRCodeInfoList.setValue(new Pair(Boolean.valueOf(isScrollFirstItem), this.currentQrCodeInfoList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDynamicQrCodeServiceTime(List<RedeemInfo> dynamicQrCodeInfoList, long serviceTime) {
        for (RedeemInfo redeemInfo : this.currentQrCodeInfoList) {
            Iterator<T> it = dynamicQrCodeInfoList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((RedeemInfo) it.next()).getQrCodeVid(), redeemInfo.getQrCodeVid())) {
                    redeemInfo.setCurrentTime(Long.valueOf(serviceTime));
                }
            }
        }
        this._updateDynamicQrCodeServiceTime.setValue(this.currentQrCodeInfoList);
    }

    private final void updateFacilityList(List<Facilities> facilities) {
        List<Facilities> list = facilities;
        if (list == null || list.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04171(facilities, this, null), 3, null);
    }

    public final void callDetailService(boolean isPullDownRefresh) {
        this.isPullDownRefresh = isPullDownRefresh;
        if (ViewUtils.INSTANCE.isNotConnectNetwork(this.context)) {
            this.sharedViewModel.getShowLoadFailedView().setValue(Boolean.TRUE);
            return;
        }
        MyPlanDetailRequestBody myPlanDetailRequestBodyBuildDetailRequestBody = buildDetailRequestBody(this.pageParam);
        if (myPlanDetailRequestBodyBuildDetailRequestBody != null) {
            this.myPlanViewAssemble.callMyPlanDetailService(myPlanDetailRequestBodyBuildDetailRequestBody);
        }
    }

    public final LiveData getDetailFacilityList() {
        return this.detailFacilityList;
    }

    public final LiveData getDetailInfo() {
        return this.detailInfo;
    }

    public final LiveData getGeneralInfoList() {
        return this.generalInfoList;
    }

    public final LiveData getOrderList() {
        return this.orderList;
    }

    public final LiveData getQRCodeInfoList() {
        return this.qRCodeInfoList;
    }

    public final LiveData getShowDialog() {
        return this.showDialog;
    }

    public final LiveData getShowToast() {
        return this.showToast;
    }

    public final LiveData getUpdateDynamicQrCodeServiceTime() {
        return this.updateDynamicQrCodeServiceTime;
    }

    public final void initData(MyPlanDetailsPageParam pageParam) {
        this.currentEntitlementType = pageParam != null ? pageParam.getEntitlementType() : null;
        this.pageParam = pageParam;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        callDetailService$default(this, false, 1, null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        stopRetryRefreshDynamicQrCodeTimer();
        stopDynamicQrCodeTimeRefreshTimer();
    }

    @Subscribe
    public final void onMyPlanDetailEvent(MyPlanViewAssemble.MyPlanDetailEvent event) {
        EntitlementType entitlementType;
        List<OrderInfo> listEmptyList;
        List<GeneralInfo> listEmptyList2;
        Intrinsics.checkNotNullParameter(event, "event");
        this.currentDetailInfo = event.getPayload().getData();
        trackingPageViewEvent();
        if (event.isSuccess() && event.getPayload() != null) {
            MyPlanDetailResponse payload = event.getPayload();
            if ((payload != null ? payload.getData() : null) != null) {
                this.sharedViewModel.getShowLoadFailedView().setValue(Boolean.FALSE);
                MyPlanDetailInfo data = event.getPayload().getData();
                if (data == null || (entitlementType = data.getEntitlementType()) == null) {
                    MyPlanDetailsPageParam myPlanDetailsPageParam = this.pageParam;
                    entitlementType = myPlanDetailsPageParam != null ? myPlanDetailsPageParam.getEntitlementType() : null;
                }
                this.currentEntitlementType = entitlementType;
                this._detailInfo.setValue(data);
                handleQrCodeInfo(this.currentEntitlementType, data != null ? data.getRedeemInfos() : null);
                updateFacilityList(data != null ? data.getFacilities() : null);
                MutableLiveData mutableLiveData = this._orderList;
                if (data == null || (listEmptyList = data.getOrderInfo()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                mutableLiveData.setValue(listEmptyList);
                MutableLiveData mutableLiveData2 = this._generalInfoList;
                if (data == null || (listEmptyList2 = data.getGeneralInfos()) == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                mutableLiveData2.setValue(listEmptyList2);
                return;
            }
        }
        if (this.isPullDownRefresh) {
            MyPlanDetailResponse payload2 = event.getPayload();
            if (Intrinsics.areEqual(ErrorCodeMessageUtils.DELETE_PLAN_PLAN_NO_ACCESS_ALLOWED_CODE, payload2 != null ? payload2.getCode() : null)) {
                this.sharedViewModel.getShowLoadFailedView().setValue(Boolean.TRUE);
                return;
            }
            String string = this.context.getString(R.string.common_no_internet_connection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showToast(string, MulanBanner.BannerType.ERROR, false);
            return;
        }
        if (event.getPayload() != null) {
            ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
            String code = event.getPayload().getCode();
            if (code == null) {
                code = "";
            }
            if (errorCodeCallBackUtils.isErrorCodeForPlanDateHasBeforeCurrentDay(code)) {
                showCannotBeforeCurrentDayDialog();
                return;
            }
        }
        this.sharedViewModel.getShowLoadFailedView().setValue(Boolean.TRUE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.needTrackPageViewEvent = true;
    }

    @Subscribe
    public final void onUniQrcodeListEvent(MyPlanViewAssemble.UniQrcodeListEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || event.getPayload() == null) {
            updateCurrentQrCodeInfoList(this.isScrollFirstQrCodeItem, this.currentQrCodeInfoList);
            return;
        }
        UniQrcodeListResponse payload = event.getPayload();
        Integer refreshTTL = payload.getRefreshTTL();
        int iIntValue = refreshTTL != null ? refreshTTL.intValue() : 0;
        if (iIntValue <= 0) {
            iIntValue = this.refreshDynamicQrCodeTimeInterval;
        }
        this.refreshDynamicQrCodeTimeInterval = iIntValue;
        Intrinsics.checkNotNull(payload);
        updateCurrentQrCodeInfoList(this.isScrollFirstQrCodeItem, buildQRCodeInfoList(payload, event.getAllQRCodeInfoList()));
        startRetryRefreshDynamicQrCodeTimer(Integer.valueOf(this.refreshDynamicQrCodeTimeInterval));
        startDynamicQrCodeTimeRefreshTimer(this.currentQrCodeInfoList, payload.getCurrentTime());
    }

    public final void retryRefreshDynamicQrCode() {
        this.isScrollFirstQrCodeItem = false;
        callDynamicQrCodeService(this.currentEntitlementType, this.currentQrCodeInfoList);
    }

    public final void trackingFacilityClickEvent(String ctaName, String facilityId) {
        EntitlementType entitlementType;
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
        String trackPageName = getTrackPageName();
        String entryPointTrack = getEntryPointTrack();
        MyPlanDetailInfo myPlanDetailInfo = this.currentDetailInfo;
        String value = (myPlanDetailInfo == null || (entitlementType = myPlanDetailInfo.getEntitlementType()) == null) ? null : entitlementType.getValue();
        MyPlanDetailInfo myPlanDetailInfo2 = this.currentDetailInfo;
        String productType = myPlanDetailInfo2 != null ? myPlanDetailInfo2.getProductType() : null;
        MyPlanDetailInfo myPlanDetailInfo3 = this.currentDetailInfo;
        MyPlanTrackingHelper.trackingMyPlanDetailClickEvent$default(myPlanTrackingHelper, trackPageName, ctaName, entryPointTrack, value, facilityId, productType, null, myPlanDetailInfo3 != null ? myPlanDetailInfo3.getEntitlementType() : null, 64, null);
    }
}
