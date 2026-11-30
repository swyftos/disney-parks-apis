package com.disney.wdpro.myplanrevamp.viewmodels;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.FavoriteManager;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.model.FavoriteList;
import com.disney.wdpro.facilityui.model.FavoriteResult;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.activities.AddedSuccessOrFail;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.model.AddInterestedFinderItemModel;
import com.disney.wdpro.myplanrevamp.model.AddingMyPlanResponse;
import com.disney.wdpro.myplanrevamp.model.CreateMyPlanResponse;
import com.disney.wdpro.myplanrevamp.model.GroupBean;
import com.disney.wdpro.myplanrevamp.model.InterestedFacilityGroup;
import com.disney.wdpro.myplanrevamp.model.body.AddingMyPlanRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.CreateMyPlanRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.MyPlanCreateFacilityId;
import com.disney.wdpro.myplanrevamp.page_param.AddMyPlanListParam;
import com.disney.wdpro.myplanrevamp.page_param.EntryAddMyPlanListType;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.CloseCopyUtils;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.AddListPageConfig;
import com.disney.wdpro.support.acp.model.FinderCategoryConfig;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010k\u001a\u00020<H\u0014J\b\u0010l\u001a\u00020<H\u0007J\b\u0010m\u001a\u00020<H\u0007J\u000e\u0010n\u001a\u00020<2\u0006\u0010M\u001a\u00020NJ\u0006\u0010o\u001a\u00020<J\u000e\u0010p\u001a\u00020<2\u0006\u0010q\u001a\u00020(J\u0010\u0010r\u001a\u00020<2\b\u0010s\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010t\u001a\u00020<2\u0006\u0010s\u001a\u00020\u001cJ\u000e\u0010u\u001a\u00020<2\u0006\u0010s\u001a\u00020\u001cJ\u000e\u0010v\u001a\u00020<2\u0006\u0010w\u001a\u00020xJ\u000e\u0010y\u001a\u00020<2\u0006\u0010z\u001a\u00020\"J\u0006\u0010{\u001a\u00020<J\u0018\u0010|\u001a\u00020<2\u000e\u0010}\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u001bH\u0002J\u0018\u0010~\u001a\u00020<2\u000e\u0010}\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u001bH\u0002J\u000e\u0010\u007f\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u001bJ\u0018\u0010\u0080\u0001\u001a\u00020<2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u0002050\u001bH\u0002J\u0013\u0010\u0082\u0001\u001a\u00020<2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0007J\u0015\u0010\u0085\u0001\u001a\u00020<2\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0007J\u0015\u0010\u0087\u0001\u001a\u00020<2\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0007J\u0013\u0010\u0089\u0001\u001a\u00020<2\b\u0010\u0083\u0001\u001a\u00030\u008a\u0001H\u0007J\u0013\u0010\u008b\u0001\u001a\u00020<2\b\u0010\u0083\u0001\u001a\u00030\u008c\u0001H\u0007J\t\u0010\u008d\u0001\u001a\u00020<H\u0002J\t\u0010\u008e\u0001\u001a\u00020<H\u0002J)\u0010\u008f\u0001\u001a\u00020<2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002050T2\u0010\u0010\u0090\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\u001bH\u0002J>\u0010\u0092\u0001\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001b0&2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\r\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u001bH\u0002J3\u0010\u0094\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001b\u0018\u00010&2\r\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020x0\u001bH\u0082@¢\u0006\u0003\u0010\u0096\u0001J&\u0010\u0097\u0001\u001a\u00020<2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\r\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u001bH\u0002J<\u0010\u0098\u0001\u001a\u00020<2\u0007\u0010\u0099\u0001\u001a\u00020\"2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u000f\u0010\u0093\u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001b2\u0007\u0010\u009a\u0001\u001a\u00020'H\u0002J&\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020x0\u001b2\u000e\u0010}\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u001bH\u0082@¢\u0006\u0003\u0010\u0096\u0001J\u0011\u0010\u009c\u0001\u001a\u00020<2\u0006\u0010s\u001a\u00020\u001cH\u0002J\u001a\u0010\u009d\u0001\u001a\u00020<2\u000f\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001bH\u0002J\u001a\u0010\u009f\u0001\u001a\u00020<2\u000f\u0010 \u0001\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002J\u001a\u0010¡\u0001\u001a\u00020<2\u000f\u0010 \u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001bH\u0002J\u0019\u0010¢\u0001\u001a\u00020<2\u000e\u0010}\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u001bH\u0002J\t\u0010£\u0001\u001a\u00020<H\u0002J$\u0010¤\u0001\u001a\u00020<2\u0019\u0010¥\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001b0&H\u0002J!\u0010\u007f\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u001b2\u000f\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001bH\u0002J!\u0010¦\u0001\u001a\u00030§\u00012\f\u0010}\u001a\b\u0012\u0004\u0012\u0002050\u001b2\u0007\u0010¨\u0001\u001a\u000205H\u0002J\u0012\u0010©\u0001\u001a\u00020'2\u0007\u0010ª\u0001\u001a\u000205H\u0002J\u0012\u0010«\u0001\u001a\u00020'2\u0007\u0010ª\u0001\u001a\u000205H\u0002J\t\u0010¬\u0001\u001a\u00020<H\u0002J\u001b\u0010K\u001a\u00020<2\u0007\u0010\u00ad\u0001\u001a\u0002052\b\u0010®\u0001\u001a\u00030¯\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001b0\u001e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R \u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0\u001e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020(0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020(0\u001a¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020(0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020(0\u001a¢\u0006\b\n\u0000\u001a\u0004\b1\u0010.R \u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002060403X\u0082\u0004¢\u0006\u0002\n\u0000R,\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206040\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010 \"\u0004\b9\u0010:R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u001e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010 R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u001e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010 R\u0014\u0010C\u001a\b\u0012\u0004\u0012\u0002050\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u0002050\u001e¢\u0006\b\n\u0000\u001a\u0004\bE\u0010 R\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020'0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020'0\u001e¢\u0006\b\n\u0000\u001a\u0004\bH\u0010 R\u0016\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0\u001e¢\u0006\b\n\u0000\u001a\u0004\bL\u0010 R\u000e\u0010M\u001a\u00020NX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010S\u001a\b\u0012\u0004\u0012\u0002050TX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010U\u001a\b\u0012\u0004\u0012\u0002050TX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010V\u001a*\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002050X0Wj\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002050X`YX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u000205X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u000205X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020(X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020(X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020(X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010_\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0014\u0010b\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010e\u001a\u00020f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010a¨\u0006°\u0001"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/AddMyPlanListViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "favoriteManager", "Lcom/disney/wdpro/facilityui/manager/FavoriteManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "scheduleDAO", "Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/facilityui/manager/FavoriteManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/facility/dao/ScheduleDAO;Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "_categoryList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/myplanrevamp/model/GroupBean;", "categoryList", "Landroidx/lifecycle/LiveData;", "getCategoryList", "()Landroidx/lifecycle/LiveData;", "_interestedFacilityList", "Lcom/disney/wdpro/myplanrevamp/model/AddInterestedFinderItemModel;", "interestedFacilityList", "getInterestedFacilityList", "_updateAddBtnStatus", "Lkotlin/Pair;", "", "", "updateAddBtnStatus", "getUpdateAddBtnStatus", "_facilityListScrollPosition", "facilityListScrollPosition", "getFacilityListScrollPosition", "()Landroidx/lifecycle/MutableLiveData;", "_groupListScrollPosition", "groupListScrollPosition", "getGroupListScrollPosition", "_facilityFacets", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/google/common/collect/ArrayListMultimap;", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", FinderInfoWindowDialogFragment.FACILITY_FACETS, "getFacilityFacets", "setFacilityFacets", "(Landroidx/lifecycle/LiveData;)V", "_maximumAddLimitToast", "", "maximumAddLimitToast", "getMaximumAddLimitToast", "_addedMyPlanCallback", "Lcom/disney/wdpro/myplanrevamp/activities/AddedSuccessOrFail;", "addedMyPlanCallback", "getAddedMyPlanCallback", "_createMyPlanCallback", "createMyPlanCallback", "getCreateMyPlanCallback", "_showDialog", "showDialog", "getShowDialog", "_showToast", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "showToast", "getShowToast", "addMyPlanListParam", "Lcom/disney/wdpro/myplanrevamp/page_param/AddMyPlanListParam;", "currentSelectedGroup", "isFirstCallFavoriteService", "appContext", "Landroid/app/Application;", "myFavoriteFacilityIds", "", "currentSelectedFacilityIds", "checkInterestedMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "recommendationGroupId", "myFavoriteGroupId", "recommendationSortWeight", "myFavoriteSortWeight", "defaultSortWeight", "maximumAddLimit", "getMaximumAddLimit", "()I", ParkHoursFragment.KEY_SELECTED_DATE, "getSelectedDate", "()Ljava/lang/String;", "entryAddMyPlanListType", "Lcom/disney/wdpro/myplanrevamp/page_param/EntryAddMyPlanListType;", "getEntryAddMyPlanListType", "()Lcom/disney/wdpro/myplanrevamp/page_param/EntryAddMyPlanListType;", "addedTotal", "getAddedTotal", "onCleared", "onCreate", "onResume", "initAddMyPlanListParam", "refreshData", "updateFacilityListFirstVisibleItemPosition", "firstFacilityVisibleItemPosition", "setSelectedCategoryStatus", "selectedCategory", "setFacilityListScrollPosition", "setGroupListScrollPosition", "updateAddListSelectedStatus", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "setSelectedInterestedFacility", "selectedFinderItem", "addButtonClickEvent", "createMyPlanCall", "facilityIds", "addingMyPlanCall", "fetchCheckedFacilityIds", "updateMyFavoriteGroupAndList", "favoriteIds", "onMyPlanInterestedFacilityEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanInterestedFacilityEvent;", "onFavoriteListQuery", "Lcom/disney/wdpro/facilityui/manager/FavoriteManager$FavoriteInfoEvent;", "onGroupedFacilityFacet", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityFacetQueryEvent;", "onMyPlanCreateEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCreateEvent;", "onAddingMyPlanEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$AddingMyPlanEvent;", "callMyFavoriteService", "callInterestedFacilityService", "handelGroupsData", "groupList", "Lcom/disney/wdpro/myplanrevamp/model/InterestedFacilityGroup;", "groupListAndFacilityListSort", "facilityList", "buildMyFavoriteGroupPair", "favoriteItems", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRefreshData", "updateGroupSelectedCount", "selectedInterestedItem", "isClearCheckInterestedMap", "fetchFinderItems", "updateSelectedCategoryStatus", "updateAddBtnTotal", "myPlanFinderList", "updateCategoryList", "newList", "updateInterestedFacilityList", "setCurrentSelectedFacilityIds", "updateForEmptyFavorites", "updateForNonEmptyFavorites", "myFavoriteGroupPair", "buildCreateMyPlanRequestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/CreateMyPlanRequestBody;", "createDate", "isSelected", "facilityId", "isAddedPlan", "showCannotBeforeCurrentDayDialog", "message", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AddMyPlanListViewModel extends AndroidViewModel implements LifecycleObserver {
    private final MutableLiveData _addedMyPlanCallback;
    private final MutableLiveData _categoryList;
    private final MutableLiveData _createMyPlanCallback;
    private final MediatorLiveData _facilityFacets;
    private final MutableLiveData _facilityListScrollPosition;
    private final MutableLiveData _groupListScrollPosition;
    private final MutableLiveData _interestedFacilityList;
    private final MutableLiveData _maximumAddLimitToast;
    private final MutableLiveData _showDialog;
    private final MutableLiveData _showToast;
    private final MutableLiveData _updateAddBtnStatus;
    private final ACPUtils acpUtils;
    private AddMyPlanListParam addMyPlanListParam;
    private final LiveData addedMyPlanCallback;
    private final Application appContext;
    private final AuthenticationManager authenticationManager;
    private final LiveData categoryList;
    private final HashMap<GroupBean, Set<String>> checkInterestedMap;
    private final Context context;
    private final LiveData createMyPlanCallback;
    private final List<String> currentSelectedFacilityIds;
    private GroupBean currentSelectedGroup;
    private final int defaultSortWeight;
    private final StickyEventBus eventBus;
    private LiveData facilityFacets;
    private final MutableLiveData facilityListScrollPosition;
    private final FacilityUIManager facilityUIManager;
    private final FavoriteManager favoriteManager;
    private final MutableLiveData groupListScrollPosition;
    private final LiveData interestedFacilityList;
    private boolean isFirstCallFavoriteService;
    private final LiveData maximumAddLimitToast;
    private final List<String> myFavoriteFacilityIds;
    private final String myFavoriteGroupId;
    private final int myFavoriteSortWeight;
    private final MyPlanTrackingHelper myPlanTrackingHelper;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private final String recommendationGroupId;
    private final int recommendationSortWeight;
    private final ScheduleDAO scheduleDAO;
    private final MyPlanSharedViewModel sharedViewModel;
    private final LiveData showDialog;
    private final LiveData showToast;
    private final LiveData updateAddBtnStatus;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntryAddMyPlanListType.values().length];
            try {
                iArr[EntryAddMyPlanListType.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntryAddMyPlanListType.ADDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$buildMyFavoriteGroupPair$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel", f = "AddMyPlanListViewModel.kt", l = {436}, m = "buildMyFavoriteGroupPair")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AddMyPlanListViewModel.this.buildMyFavoriteGroupPair(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$fetchFinderItems$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$fetchFinderItems$2", f = "AddMyPlanListViewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $facilityIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, Continuation continuation) {
            super(2, continuation);
            this.$facilityIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AddMyPlanListViewModel.this.new AnonymousClass2(this.$facilityIds, continuation);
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
            return FinderUtils.INSTANCE.filterFacilitiesWithRemoteConfig(AddMyPlanListViewModel.this.appContext, AddMyPlanListViewModel.this.facilityUIManager.getFinderItemsByIds(this.$facilityIds));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$handelGroupsData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$handelGroupsData$1", f = "AddMyPlanListViewModel.kt", l = {325, 326, 345, 370}, m = "invokeSuspend")
    static final class C04111 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<InterestedFacilityGroup> $groupList;
        final /* synthetic */ List<String> $myFavoriteFacilityIds;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04111(List<String> list, List<InterestedFacilityGroup> list2, Continuation continuation) {
            super(2, continuation);
            this.$myFavoriteFacilityIds = list;
            this.$groupList = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AddMyPlanListViewModel.this.new C04111(this.$myFavoriteFacilityIds, this.$groupList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:112:0x0269 A[Catch: all -> 0x0199, Exception -> 0x019c, TryCatch #1 {Exception -> 0x019c, blocks: (B:141:0x032a, B:64:0x017c, B:66:0x018a, B:68:0x0192, B:74:0x019f, B:75:0x01aa, B:77:0x01b0, B:79:0x01bc, B:81:0x01c3, B:83:0x01c9, B:87:0x01ee, B:89:0x01f9, B:91:0x01fe, B:94:0x0206, B:95:0x0211, B:97:0x0217, B:98:0x0224, B:100:0x022a, B:105:0x0245, B:107:0x024b, B:110:0x025c, B:113:0x026e, B:115:0x0276, B:117:0x0284, B:119:0x0291, B:123:0x029d, B:128:0x02b3, B:130:0x02c4, B:132:0x02cb, B:112:0x0269, B:135:0x02e7, B:137:0x02ef, B:147:0x0350, B:148:0x0360, B:150:0x0389), top: B:158:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:119:0x0291 A[Catch: all -> 0x0199, Exception -> 0x019c, TryCatch #1 {Exception -> 0x019c, blocks: (B:141:0x032a, B:64:0x017c, B:66:0x018a, B:68:0x0192, B:74:0x019f, B:75:0x01aa, B:77:0x01b0, B:79:0x01bc, B:81:0x01c3, B:83:0x01c9, B:87:0x01ee, B:89:0x01f9, B:91:0x01fe, B:94:0x0206, B:95:0x0211, B:97:0x0217, B:98:0x0224, B:100:0x022a, B:105:0x0245, B:107:0x024b, B:110:0x025c, B:113:0x026e, B:115:0x0276, B:117:0x0284, B:119:0x0291, B:123:0x029d, B:128:0x02b3, B:130:0x02c4, B:132:0x02cb, B:112:0x0269, B:135:0x02e7, B:137:0x02ef, B:147:0x0350, B:148:0x0360, B:150:0x0389), top: B:158:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:121:0x0299  */
        /* JADX WARN: Code duplicated, block: B:122:0x029b  */
        /* JADX WARN: Code duplicated, block: B:144:0x0347 A[LOOP:0: B:56:0x0156->B:144:0x0347, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:147:0x0350 A[Catch: all -> 0x0199, Exception -> 0x019c, TryCatch #1 {Exception -> 0x019c, blocks: (B:141:0x032a, B:64:0x017c, B:66:0x018a, B:68:0x0192, B:74:0x019f, B:75:0x01aa, B:77:0x01b0, B:79:0x01bc, B:81:0x01c3, B:83:0x01c9, B:87:0x01ee, B:89:0x01f9, B:91:0x01fe, B:94:0x0206, B:95:0x0211, B:97:0x0217, B:98:0x0224, B:100:0x022a, B:105:0x0245, B:107:0x024b, B:110:0x025c, B:113:0x026e, B:115:0x0276, B:117:0x0284, B:119:0x0291, B:123:0x029d, B:128:0x02b3, B:130:0x02c4, B:132:0x02cb, B:112:0x0269, B:135:0x02e7, B:137:0x02ef, B:147:0x0350, B:148:0x0360, B:150:0x0389), top: B:158:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:159:0x01c9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:160:0x034c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:164:0x0195 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:167:0x01bc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:169:0x01aa A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x015c A[Catch: all -> 0x003a, Exception -> 0x003f, TryCatch #4 {Exception -> 0x003f, all -> 0x003a, blocks: (B:9:0x002f, B:56:0x0156, B:58:0x015c, B:60:0x0168, B:61:0x0174, B:18:0x006d, B:21:0x0085, B:34:0x00d0, B:36:0x00d8, B:43:0x011a, B:45:0x012a, B:50:0x0134, B:52:0x0141, B:55:0x014b, B:39:0x00e0, B:24:0x0094, B:31:0x00be, B:27:0x009d), top: B:158:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0168 A[Catch: all -> 0x003a, Exception -> 0x003f, TryCatch #4 {Exception -> 0x003f, all -> 0x003a, blocks: (B:9:0x002f, B:56:0x0156, B:58:0x015c, B:60:0x0168, B:61:0x0174, B:18:0x006d, B:21:0x0085, B:34:0x00d0, B:36:0x00d8, B:43:0x011a, B:45:0x012a, B:50:0x0134, B:52:0x0141, B:55:0x014b, B:39:0x00e0, B:24:0x0094, B:31:0x00be, B:27:0x009d), top: B:158:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:63:0x017a  */
        /* JADX WARN: Code duplicated, block: B:66:0x018a A[Catch: all -> 0x0199, Exception -> 0x019c, TryCatch #1 {Exception -> 0x019c, blocks: (B:141:0x032a, B:64:0x017c, B:66:0x018a, B:68:0x0192, B:74:0x019f, B:75:0x01aa, B:77:0x01b0, B:79:0x01bc, B:81:0x01c3, B:83:0x01c9, B:87:0x01ee, B:89:0x01f9, B:91:0x01fe, B:94:0x0206, B:95:0x0211, B:97:0x0217, B:98:0x0224, B:100:0x022a, B:105:0x0245, B:107:0x024b, B:110:0x025c, B:113:0x026e, B:115:0x0276, B:117:0x0284, B:119:0x0291, B:123:0x029d, B:128:0x02b3, B:130:0x02c4, B:132:0x02cb, B:112:0x0269, B:135:0x02e7, B:137:0x02ef, B:147:0x0350, B:148:0x0360, B:150:0x0389), top: B:158:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:77:0x01b0 A[Catch: all -> 0x0199, Exception -> 0x019c, TryCatch #1 {Exception -> 0x019c, blocks: (B:141:0x032a, B:64:0x017c, B:66:0x018a, B:68:0x0192, B:74:0x019f, B:75:0x01aa, B:77:0x01b0, B:79:0x01bc, B:81:0x01c3, B:83:0x01c9, B:87:0x01ee, B:89:0x01f9, B:91:0x01fe, B:94:0x0206, B:95:0x0211, B:97:0x0217, B:98:0x0224, B:100:0x022a, B:105:0x0245, B:107:0x024b, B:110:0x025c, B:113:0x026e, B:115:0x0276, B:117:0x0284, B:119:0x0291, B:123:0x029d, B:128:0x02b3, B:130:0x02c4, B:132:0x02cb, B:112:0x0269, B:135:0x02e7, B:137:0x02ef, B:147:0x0350, B:148:0x0360, B:150:0x0389), top: B:158:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:86:0x01e5 A[EDGE_INSN: B:86:0x01e5->B:87:0x01ee BREAK  A[LOOP:0: B:56:0x0156->B:144:0x0347]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x0325 -> B:141:0x032a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x033a -> B:143:0x0341). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instruction units count: 969
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.C04111.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$updateMyFavoriteGroupAndList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$updateMyFavoriteGroupAndList$1", f = "AddMyPlanListViewModel.kt", l = {ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 251}, m = "invokeSuspend")
    static final class C04121 extends SuspendLambda implements Function2 {
        int label;

        C04121(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AddMyPlanListViewModel.this.new C04121(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
        
            if (r5 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3e
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L31
            L1f:
                kotlin.ResultKt.throwOnFailure(r5)
                com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel r5 = com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.this
                java.util.List r1 = com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.access$getMyFavoriteFacilityIds$p(r5)
                r4.label = r3
                java.lang.Object r5 = com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.access$fetchFinderItems(r5, r1, r4)
                if (r5 != r0) goto L31
                goto L3d
            L31:
                java.util.List r5 = (java.util.List) r5
                com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel r1 = com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.this
                r4.label = r2
                java.lang.Object r5 = com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.access$buildMyFavoriteGroupPair(r1, r5, r4)
                if (r5 != r0) goto L3e
            L3d:
                return r0
            L3e:
                kotlin.Pair r5 = (kotlin.Pair) r5
                if (r5 == 0) goto L47
                com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel r4 = com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.this
                com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.access$updateForNonEmptyFavorites(r4, r5)
            L47:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel.C04121.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public AddMyPlanListViewModel(Context context, MyPlanViewAssemble myPlanViewAssemble, StickyEventBus eventBus, FacilityUIManager facilityUIManager, FavoriteManager favoriteManager, AuthenticationManager authenticationManager, ACPUtils acpUtils, ScheduleDAO scheduleDAO, MyPlanSharedViewModel sharedViewModel, MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(favoriteManager, "favoriteManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(scheduleDAO, "scheduleDAO");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "myPlanTrackingHelper");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        super((Application) applicationContext);
        this.context = context;
        this.myPlanViewAssemble = myPlanViewAssemble;
        this.eventBus = eventBus;
        this.facilityUIManager = facilityUIManager;
        this.favoriteManager = favoriteManager;
        this.authenticationManager = authenticationManager;
        this.acpUtils = acpUtils;
        this.scheduleDAO = scheduleDAO;
        this.sharedViewModel = sharedViewModel;
        this.myPlanTrackingHelper = myPlanTrackingHelper;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._categoryList = mutableLiveData;
        this.categoryList = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._interestedFacilityList = mutableLiveData2;
        this.interestedFacilityList = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._updateAddBtnStatus = mutableLiveData3;
        this.updateAddBtnStatus = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._facilityListScrollPosition = mutableLiveData4;
        this.facilityListScrollPosition = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this._groupListScrollPosition = mutableLiveData5;
        this.groupListScrollPosition = mutableLiveData5;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this._facilityFacets = mediatorLiveData;
        this.facilityFacets = mediatorLiveData;
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        this._maximumAddLimitToast = mutableLiveData6;
        this.maximumAddLimitToast = mutableLiveData6;
        MutableLiveData mutableLiveData7 = new MutableLiveData();
        this._addedMyPlanCallback = mutableLiveData7;
        this.addedMyPlanCallback = mutableLiveData7;
        MutableLiveData mutableLiveData8 = new MutableLiveData();
        this._createMyPlanCallback = mutableLiveData8;
        this.createMyPlanCallback = mutableLiveData8;
        MutableLiveData mutableLiveData9 = new MutableLiveData();
        this._showDialog = mutableLiveData9;
        this.showDialog = mutableLiveData9;
        MutableLiveData mutableLiveData10 = new MutableLiveData();
        this._showToast = mutableLiveData10;
        this.showToast = mutableLiveData10;
        this.isFirstCallFavoriteService = true;
        this.appContext = getApplication();
        this.myFavoriteFacilityIds = new ArrayList();
        this.currentSelectedFacilityIds = new ArrayList();
        this.checkInterestedMap = new HashMap<>();
        this.recommendationGroupId = NotificationCompat.CATEGORY_RECOMMENDATION;
        this.myFavoriteGroupId = "my-favorite";
        this.myFavoriteSortWeight = 1;
        this.defaultSortWeight = 2;
        eventBus.register(this);
    }

    private final void addingMyPlanCall(List<String> facilityIds) {
        List<String> list;
        AddMyPlanListParam addMyPlanListParam = this.addMyPlanListParam;
        if (addMyPlanListParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListParam");
            addMyPlanListParam = null;
        }
        String planDate = addMyPlanListParam.getPlanDate();
        String planId = addMyPlanListParam.getPlanId();
        String planVersion = addMyPlanListParam.getPlanVersion();
        if (planDate.length() == 0 || planId == null || planId.length() == 0 || planVersion == null || planVersion.length() == 0 || (list = facilityIds) == null || list.isEmpty()) {
            return;
        }
        this.myPlanViewAssemble.callAddingMyPlanService(new AddingMyPlanRequestBody(planId, planVersion, planDate, facilityIds));
    }

    private final CreateMyPlanRequestBody buildCreateMyPlanRequestBody(List<String> facilityIds, String createDate) {
        List<String> list = facilityIds;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new MyPlanCreateFacilityId((String) obj, String.valueOf(i2)));
            i = i2;
        }
        return new CreateMyPlanRequestBody(createDate, CollectionsKt.toList(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object buildMyFavoriteGroupPair(List<? extends FinderItem> list, Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        FinderCategoryConfig finderCategoryConfig;
        GroupBean groupBean;
        boolean zIsSelected;
        Object next;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objSortEntitiesByClosedFacilityBottom = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSortEntitiesByClosedFacilityBottom);
            List<FinderCategoryConfig> finderCategoryConfig2 = this.acpUtils.getFinderCategoryConfig();
            if (finderCategoryConfig2 != null) {
                Iterator<T> it = finderCategoryConfig2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.equals(((FinderCategoryConfig) next).getKey(), FacilityConstantsKt.FAVOURITE, true));
                finderCategoryConfig = (FinderCategoryConfig) next;
            } else {
                finderCategoryConfig = null;
            }
            if (list.isEmpty() || finderCategoryConfig == null) {
                return null;
            }
            GroupBean groupBean2 = new GroupBean(this.myFavoriteGroupId, finderCategoryConfig.getName());
            ArrayList arrayList = new ArrayList();
            for (FinderItem finderItem : list) {
                if (getEntryAddMyPlanListType() == EntryAddMyPlanListType.CREATE) {
                    String id = finderItem.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    zIsSelected = isSelected(id);
                } else {
                    zIsSelected = false;
                }
                boolean z = zIsSelected;
                String id2 = finderItem.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                arrayList.add(new AddInterestedFinderItemModel(z, isAddedPlan(id2), null, null, groupBean2, finderItem, 12, null));
            }
            CloseCopyUtils closeCopyUtils = CloseCopyUtils.INSTANCE;
            Application application = this.appContext;
            String selectedDate = getSelectedDate();
            ScheduleDAO scheduleDAO = this.scheduleDAO;
            ACPUtils aCPUtils = this.acpUtils;
            anonymousClass2.L$0 = groupBean2;
            anonymousClass2.label = 1;
            objSortEntitiesByClosedFacilityBottom = closeCopyUtils.sortEntitiesByClosedFacilityBottom(application, selectedDate, scheduleDAO, aCPUtils, arrayList, anonymousClass2);
            if (objSortEntitiesByClosedFacilityBottom == coroutine_suspended) {
                return coroutine_suspended;
            }
            groupBean = groupBean2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            groupBean = (GroupBean) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objSortEntitiesByClosedFacilityBottom);
        }
        return new Pair(groupBean, (List) objSortEntitiesByClosedFacilityBottom);
    }

    private final void callInterestedFacilityService() {
        if (TextUtils.isEmpty(getSelectedDate())) {
            return;
        }
        this.myPlanViewAssemble.callInterestedFacilityService(getSelectedDate());
    }

    private final void callMyFavoriteService() {
        if (ViewUtils.INSTANCE.isNotConnectNetwork(this.context)) {
            this.sharedViewModel.getShowLoadFailedView().setValue(Boolean.TRUE);
        } else if (this.authenticationManager.isUserAuthenticated()) {
            this.sharedViewModel.getShowLoadingDialog().setValue(Boolean.TRUE);
            this.favoriteManager.getFavoriteIds(true);
        }
    }

    private final void createMyPlanCall(List<String> facilityIds) {
        List<String> list = facilityIds;
        if (list == null || list.isEmpty() || TextUtils.isEmpty(getSelectedDate())) {
            return;
        }
        this.myPlanViewAssemble.callCreateMyPlanService(buildCreateMyPlanRequestBody(facilityIds, getSelectedDate()));
    }

    private final List<String> fetchCheckedFacilityIds(List<AddInterestedFinderItemModel> myPlanFinderList) {
        if (myPlanFinderList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : myPlanFinderList) {
            AddInterestedFinderItemModel addInterestedFinderItemModel = (AddInterestedFinderItemModel) obj;
            if (addInterestedFinderItemModel.isSelected() && !addInterestedFinderItemModel.isAdded()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AddInterestedFinderItemModel) it.next()).getFinderItem().getId());
        }
        return CollectionsKt.distinct(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchFinderItems(List<String> list, Continuation continuation) {
        List<String> list2 = list;
        return (list2 == null || list2.isEmpty()) ? CollectionsKt.emptyList() : BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, null), continuation);
    }

    private final int getAddedTotal() {
        AddMyPlanListParam addMyPlanListParam = this.addMyPlanListParam;
        if (addMyPlanListParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListParam");
            addMyPlanListParam = null;
        }
        return addMyPlanListParam.getAddedFacilityIds().size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EntryAddMyPlanListType getEntryAddMyPlanListType() {
        AddMyPlanListParam addMyPlanListParam = this.addMyPlanListParam;
        if (addMyPlanListParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListParam");
            addMyPlanListParam = null;
        }
        return addMyPlanListParam.getType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMaximumAddLimit() {
        Integer itemCountLimit;
        AddListPageConfig addListPageConfig = this.acpUtils.getAddListPageConfig();
        if (addListPageConfig == null || (itemCountLimit = addListPageConfig.getItemCountLimit()) == null) {
            return 30;
        }
        return itemCountLimit.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSelectedDate() {
        AddMyPlanListParam addMyPlanListParam = this.addMyPlanListParam;
        if (addMyPlanListParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListParam");
            addMyPlanListParam = null;
        }
        return addMyPlanListParam.getPlanDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair groupListAndFacilityListSort(List<GroupBean> categoryList, List<AddInterestedFinderItemModel> facilityList) {
        return TuplesKt.to(CollectionsKt.sortedWith(categoryList, new Comparator() { // from class: com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$groupListAndFacilityListSort$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int i;
                int i2;
                String id = ((GroupBean) t).getId();
                if (Intrinsics.areEqual(id, this.this$0.recommendationGroupId)) {
                    i = this.this$0.recommendationSortWeight;
                } else {
                    i = Intrinsics.areEqual(id, this.this$0.myFavoriteGroupId) ? this.this$0.myFavoriteSortWeight : this.this$0.defaultSortWeight;
                }
                Integer numValueOf = Integer.valueOf(i);
                String id2 = ((GroupBean) t2).getId();
                if (Intrinsics.areEqual(id2, this.this$0.recommendationGroupId)) {
                    i2 = this.this$0.recommendationSortWeight;
                } else {
                    i2 = Intrinsics.areEqual(id2, this.this$0.myFavoriteGroupId) ? this.this$0.myFavoriteSortWeight : this.this$0.defaultSortWeight;
                }
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
            }
        }), CollectionsKt.sortedWith(facilityList, new Comparator() { // from class: com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel$groupListAndFacilityListSort$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int i;
                int i2;
                String id = ((AddInterestedFinderItemModel) t).getGroup().getId();
                if (Intrinsics.areEqual(id, this.this$0.recommendationGroupId)) {
                    i = this.this$0.recommendationSortWeight;
                } else {
                    i = Intrinsics.areEqual(id, this.this$0.myFavoriteGroupId) ? this.this$0.myFavoriteSortWeight : this.this$0.defaultSortWeight;
                }
                Integer numValueOf = Integer.valueOf(i);
                String id2 = ((AddInterestedFinderItemModel) t2).getGroup().getId();
                if (Intrinsics.areEqual(id2, this.this$0.recommendationGroupId)) {
                    i2 = this.this$0.recommendationSortWeight;
                } else {
                    i2 = Intrinsics.areEqual(id2, this.this$0.myFavoriteGroupId) ? this.this$0.myFavoriteSortWeight : this.this$0.defaultSortWeight;
                }
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
            }
        }));
    }

    private final void handelGroupsData(List<String> myFavoriteFacilityIds, List<InterestedFacilityGroup> groupList) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new C04111(myFavoriteFacilityIds, groupList, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAddedPlan(String facilityId) {
        AddMyPlanListParam addMyPlanListParam = this.addMyPlanListParam;
        if (addMyPlanListParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListParam");
            addMyPlanListParam = null;
        }
        List<String> addedFacilityIds = addMyPlanListParam.getAddedFacilityIds();
        if ((addedFacilityIds instanceof Collection) && addedFacilityIds.isEmpty()) {
            return false;
        }
        Iterator<T> it = addedFacilityIds.iterator();
        while (it.hasNext()) {
            if (StringsKt.equals((String) it.next(), facilityId, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSelected(String facilityId) {
        List<String> list = this.currentSelectedFacilityIds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.equals((String) it.next(), facilityId, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRefreshData(List<GroupBean> categoryList, List<AddInterestedFinderItemModel> facilityList) {
        Object next;
        String id;
        GroupBean groupBean;
        boolean z;
        List<AddInterestedFinderItemModel> list = facilityList;
        List<String> listFetchCheckedFacilityIds = fetchCheckedFacilityIds(list);
        List<String> list2 = listFetchCheckedFacilityIds;
        if (list2 != null && !list2.isEmpty()) {
            List<AddInterestedFinderItemModel> list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (AddInterestedFinderItemModel addInterestedFinderItemModel : list3) {
                List<String> list4 = listFetchCheckedFacilityIds;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    Iterator<T> it = list4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (StringsKt.equals((String) it.next(), addInterestedFinderItemModel.getFinderItem().getId(), true)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                    break;
                }
                arrayList.add(AddInterestedFinderItemModel.copy$default(addInterestedFinderItemModel, z, false, null, null, null, null, 62, null));
            }
            list = arrayList;
        }
        updateInterestedFacilityList(list);
        updateCategoryList(categoryList);
        GroupBean groupBean2 = categoryList.get(0);
        Object obj = null;
        if (this.currentSelectedGroup == null) {
            setSelectedCategoryStatus(groupBean2);
            setFacilityListScrollPosition(groupBean2);
        } else {
            Iterator<T> it2 = categoryList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                id = ((GroupBean) next).getId();
                groupBean = this.currentSelectedGroup;
                Intrinsics.checkNotNull(groupBean);
            } while (!StringsKt.equals$default(id, groupBean.getId(), false, 2, null));
            GroupBean groupBean3 = (GroupBean) next;
            if (groupBean3 != null) {
                setSelectedCategoryStatus(groupBean3);
            } else {
                setSelectedCategoryStatus(groupBean2);
                setFacilityListScrollPosition(groupBean2);
            }
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((AddInterestedFinderItemModel) obj2).getGroup(), groupBean2)) {
                obj = obj2;
                break;
            }
        }
        AddInterestedFinderItemModel addInterestedFinderItemModel2 = (AddInterestedFinderItemModel) obj;
        if (addInterestedFinderItemModel2 != null) {
            updateGroupSelectedCount(addInterestedFinderItemModel2, categoryList, list, true);
        }
    }

    private final void setCurrentSelectedFacilityIds(List<String> facilityIds) {
        List<String> list = facilityIds;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.currentSelectedFacilityIds.clear();
        this.currentSelectedFacilityIds.addAll(list);
    }

    private final void showCannotBeforeCurrentDayDialog() {
        this._showDialog.setValue(Boolean.TRUE);
    }

    private final void showToast(String message, MulanBanner.BannerType bannerType) {
        this._showToast.setValue(new ToastCopyCase(message, bannerType, false, false, 12, null));
    }

    private final void updateAddBtnTotal(List<AddInterestedFinderItemModel> myPlanFinderList) {
        List<AddInterestedFinderItemModel> list = myPlanFinderList;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<String> listFetchCheckedFacilityIds = fetchCheckedFacilityIds(myPlanFinderList);
        int size = listFetchCheckedFacilityIds != null ? listFetchCheckedFacilityIds.size() : 0;
        this._updateAddBtnStatus.setValue(new Pair(Boolean.valueOf(size > 0), Integer.valueOf(size)));
    }

    private final void updateCategoryList(List<GroupBean> newList) {
        this._categoryList.setValue(newList);
    }

    private final void updateForEmptyFavorites() {
        ArrayList arrayList;
        List<AddInterestedFinderItemModel> list;
        List list2 = (List) this._categoryList.getValue();
        List<AddInterestedFinderItemModel> mutableList = null;
        if (list2 != null) {
            arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!Intrinsics.areEqual(((GroupBean) obj).getId(), this.myFavoriteGroupId)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        List list3 = (List) this._interestedFacilityList.getValue();
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!Intrinsics.areEqual(((AddInterestedFinderItemModel) obj2).getGroup().getId(), this.myFavoriteGroupId)) {
                    arrayList2.add(obj2);
                }
            }
            mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        }
        if (arrayList == null || arrayList.isEmpty() || (list = mutableList) == null || list.isEmpty()) {
            return;
        }
        Pair pairGroupListAndFacilityListSort = groupListAndFacilityListSort(arrayList, mutableList);
        onRefreshData((List) pairGroupListAndFacilityListSort.getFirst(), (List) pairGroupListAndFacilityListSort.getSecond());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateForNonEmptyFavorites(Pair myFavoriteGroupPair) {
        List mutableList;
        List list;
        List list2 = (List) this._categoryList.getValue();
        List mutableList2 = null;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!Intrinsics.areEqual(((GroupBean) obj).getId(), this.myFavoriteGroupId)) {
                    arrayList.add(obj);
                }
            }
            mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        if (mutableList != null) {
            mutableList.add(myFavoriteGroupPair.getFirst());
        }
        List list3 = (List) this._interestedFacilityList.getValue();
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!Intrinsics.areEqual(((AddInterestedFinderItemModel) obj2).getGroup().getId(), this.myFavoriteGroupId)) {
                    arrayList2.add(obj2);
                }
            }
            mutableList2 = CollectionsKt.toMutableList((Collection) arrayList2);
        }
        if (mutableList2 != null) {
            mutableList2.addAll((Collection) myFavoriteGroupPair.getSecond());
        }
        List list4 = mutableList;
        if (list4 == null || list4.isEmpty() || (list = mutableList2) == null || list.isEmpty()) {
            return;
        }
        Pair pairGroupListAndFacilityListSort = groupListAndFacilityListSort(mutableList, mutableList2);
        onRefreshData((List) pairGroupListAndFacilityListSort.getFirst(), (List) pairGroupListAndFacilityListSort.getSecond());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:67:0x0153  */
    private final void updateGroupSelectedCount(AddInterestedFinderItemModel selectedInterestedItem, List<GroupBean> categoryList, List<AddInterestedFinderItemModel> facilityList, boolean isClearCheckInterestedMap) {
        Set<String> linkedHashSet;
        Iterable<String> linkedHashSet2;
        GroupBean group;
        Object next;
        if (isClearCheckInterestedMap) {
            this.checkInterestedMap.clear();
        }
        Pair pair = null;
        if (this.checkInterestedMap.isEmpty()) {
            if (facilityList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : facilityList) {
                    AddInterestedFinderItemModel addInterestedFinderItemModel = (AddInterestedFinderItemModel) obj;
                    if (Intrinsics.areEqual(addInterestedFinderItemModel.getGroup(), selectedInterestedItem.getGroup()) && addInterestedFinderItemModel.isSelected()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((AddInterestedFinderItemModel) it.next()).getFinderItem().getId());
                }
                linkedHashSet = CollectionsKt.toMutableSet(arrayList2);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet<>();
                }
            } else {
                linkedHashSet = new LinkedHashSet<>();
            }
            this.checkInterestedMap.put(selectedInterestedItem.getGroup(), linkedHashSet);
            if (facilityList != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : facilityList) {
                    AddInterestedFinderItemModel addInterestedFinderItemModel2 = (AddInterestedFinderItemModel) obj2;
                    if (!Intrinsics.areEqual(addInterestedFinderItemModel2.getGroup(), selectedInterestedItem.getGroup()) && addInterestedFinderItemModel2.isSelected()) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((AddInterestedFinderItemModel) it2.next()).getFinderItem().getId());
                }
                linkedHashSet2 = CollectionsKt.toMutableSet(arrayList4);
                if (linkedHashSet2 == null) {
                    linkedHashSet2 = new LinkedHashSet();
                }
            } else {
                linkedHashSet2 = new LinkedHashSet();
            }
            for (String str : linkedHashSet2) {
                HashMap<GroupBean, Set<String>> map = this.checkInterestedMap;
                if (!map.isEmpty()) {
                    Iterator<Map.Entry<GroupBean, Set<String>>> it3 = map.entrySet().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (it3.next().getValue().contains(str)) {
                            }
                        }
                    }
                }
                if (facilityList != null) {
                    Iterator<T> it4 = facilityList.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                        AddInterestedFinderItemModel addInterestedFinderItemModel3 = (AddInterestedFinderItemModel) next;
                        if (addInterestedFinderItemModel3.isSelected() && StringsKt.equals(addInterestedFinderItemModel3.getFinderItem().getId(), str, true)) {
                            break;
                        }
                    }
                    AddInterestedFinderItemModel addInterestedFinderItemModel4 = (AddInterestedFinderItemModel) next;
                    if (addInterestedFinderItemModel4 != null) {
                        group = addInterestedFinderItemModel4.getGroup();
                    } else {
                        group = null;
                    }
                } else {
                    group = null;
                }
                if (group != null) {
                    HashMap<GroupBean, Set<String>> map2 = this.checkInterestedMap;
                    Set<String> linkedHashSet3 = map2.get(group);
                    if (linkedHashSet3 == null) {
                        linkedHashSet3 = new LinkedHashSet<>();
                        map2.put(group, linkedHashSet3);
                    }
                    Intrinsics.checkNotNull(str);
                    linkedHashSet3.add(str);
                }
            }
        } else if (selectedInterestedItem.isSelected()) {
            for (Map.Entry<GroupBean, Set<String>> entry : this.checkInterestedMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), selectedInterestedItem.getGroup())) {
                    if (!entry.getValue().contains(selectedInterestedItem.getFinderItem().getId())) {
                        Set<String> value = entry.getValue();
                        String id = selectedInterestedItem.getFinderItem().getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        value.add(id);
                    }
                } else if (entry.getValue().contains(selectedInterestedItem.getFinderItem().getId())) {
                    entry.getValue().remove(selectedInterestedItem.getFinderItem().getId());
                } else {
                    pair = new Pair(selectedInterestedItem.getGroup(), selectedInterestedItem.getFinderItem().getId());
                }
            }
        } else {
            for (Map.Entry<GroupBean, Set<String>> entry2 : this.checkInterestedMap.entrySet()) {
                if (entry2.getValue().contains(selectedInterestedItem.getFinderItem().getId())) {
                    entry2.getValue().remove(selectedInterestedItem.getFinderItem().getId());
                }
            }
        }
        if (pair != null) {
            GroupBean groupBean = (GroupBean) pair.component1();
            String str2 = (String) pair.component2();
            Set<String> set = this.checkInterestedMap.get(groupBean);
            if (set != null) {
                set.add(str2);
            } else {
                this.checkInterestedMap.put(groupBean, SetsKt.mutableSetOf(str2));
            }
        }
        if (categoryList != null) {
            for (GroupBean groupBean2 : categoryList) {
                for (Map.Entry<GroupBean, Set<String>> entry3 : this.checkInterestedMap.entrySet()) {
                    if (Intrinsics.areEqual(groupBean2, entry3.getKey())) {
                        groupBean2.setNumber(entry3.getValue().size());
                    }
                }
            }
        }
        updateCategoryList(categoryList);
    }

    private final void updateInterestedFacilityList(List<AddInterestedFinderItemModel> newList) {
        setCurrentSelectedFacilityIds(fetchCheckedFacilityIds(newList));
        this._interestedFacilityList.setValue(newList);
        updateAddBtnTotal((List) this._interestedFacilityList.getValue());
    }

    private final void updateMyFavoriteGroupAndList(List<String> favoriteIds) {
        if (Intrinsics.areEqual(this.myFavoriteFacilityIds, favoriteIds)) {
            return;
        }
        this.myFavoriteFacilityIds.clear();
        this.myFavoriteFacilityIds.addAll(favoriteIds);
        if (this.myFavoriteFacilityIds.isEmpty()) {
            updateForEmptyFavorites();
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new C04121(null), 2, null);
        }
    }

    private final void updateSelectedCategoryStatus(GroupBean selectedCategory) {
        List<GroupBean> list = (List) this._categoryList.getValue();
        List<GroupBean> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (GroupBean groupBean : list) {
            groupBean.setSelected(Intrinsics.areEqual(groupBean, selectedCategory));
        }
        Iterator<GroupBean> it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getIsSelected()) {
                break;
            } else {
                i++;
            }
        }
        GroupBean groupBean2 = i > 0 ? (GroupBean) CollectionsKt.getOrNull(list, i - 1) : null;
        GroupBean groupBean3 = i != -1 ? (GroupBean) CollectionsKt.getOrNull(list, i + 1) : null;
        for (GroupBean groupBean4 : list) {
            groupBean4.setPreviousSelectedItem(Intrinsics.areEqual(groupBean4, groupBean2));
            groupBean4.setNextSelectedItem(Intrinsics.areEqual(groupBean4, groupBean3));
        }
        updateCategoryList(list);
    }

    public final void addButtonClickEvent() {
        String strJoinToString$default;
        if (ViewUtils.INSTANCE.isNotConnectNetwork(this.context)) {
            String string = this.context.getString(R.string.message_notification_change_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showToast(string, MulanBanner.BannerType.ERROR);
            return;
        }
        List<String> listFetchCheckedFacilityIds = fetchCheckedFacilityIds();
        List list = (List) this._categoryList.getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((GroupBean) obj).getNumber() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String id = ((GroupBean) it.next()).getId();
                if (id != null) {
                    arrayList2.add(id);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, ", ", null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        this.myPlanTrackingHelper.trackingAddWishItemClickEvent(MyPlanTrackingConstants.WISH_ITEM_PAGE_NAME, MyPlanTrackingConstants.ADD_CAT_NAME, strJoinToString$default, listFetchCheckedFacilityIds);
        int i = WhenMappings.$EnumSwitchMapping$0[getEntryAddMyPlanListType().ordinal()];
        if (i == 1) {
            createMyPlanCall(listFetchCheckedFacilityIds);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            addingMyPlanCall(listFetchCheckedFacilityIds);
        }
    }

    public final List<String> fetchCheckedFacilityIds() {
        return fetchCheckedFacilityIds((List) this._interestedFacilityList.getValue());
    }

    public final LiveData getAddedMyPlanCallback() {
        return this.addedMyPlanCallback;
    }

    public final LiveData getCategoryList() {
        return this.categoryList;
    }

    public final LiveData getCreateMyPlanCallback() {
        return this.createMyPlanCallback;
    }

    public final LiveData getFacilityFacets() {
        return this.facilityFacets;
    }

    public final MutableLiveData getFacilityListScrollPosition() {
        return this.facilityListScrollPosition;
    }

    public final MutableLiveData getGroupListScrollPosition() {
        return this.groupListScrollPosition;
    }

    public final LiveData getInterestedFacilityList() {
        return this.interestedFacilityList;
    }

    public final LiveData getMaximumAddLimitToast() {
        return this.maximumAddLimitToast;
    }

    public final LiveData getShowDialog() {
        return this.showDialog;
    }

    public final LiveData getShowToast() {
        return this.showToast;
    }

    public final LiveData getUpdateAddBtnStatus() {
        return this.updateAddBtnStatus;
    }

    public final void initAddMyPlanListParam(AddMyPlanListParam addMyPlanListParam) {
        Intrinsics.checkNotNullParameter(addMyPlanListParam, "addMyPlanListParam");
        this.addMyPlanListParam = addMyPlanListParam;
    }

    @Subscribe
    public final void onAddingMyPlanEvent(MyPlanViewAssemble.AddingMyPlanEvent event) {
        String code;
        Intrinsics.checkNotNullParameter(event, "event");
        ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
        AddingMyPlanResponse payload = event.getPayload();
        if (payload == null || (code = payload.getCode()) == null) {
            code = "";
        }
        if (errorCodeCallBackUtils.isErrorCodeForPlanDateHasBeforeCurrentDay(code)) {
            showCannotBeforeCurrentDayDialog();
        } else {
            this._addedMyPlanCallback.setValue((event.getPayload() == null || event.getPayload().getData() == null) ? AddedSuccessOrFail.Fail : AddedSuccessOrFail.Success);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        refreshData();
    }

    @Subscribe
    public final void onFavoriteListQuery(FavoriteManager.FavoriteInfoEvent event) {
        List<String> listEmptyList;
        FavoriteResult payload;
        FavoriteList data;
        if (event == null || (payload = event.getPayload()) == null || (data = payload.getData()) == null || (listEmptyList = data.getFacilityIds()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (this.isFirstCallFavoriteService) {
            this.myFavoriteFacilityIds.clear();
            this.myFavoriteFacilityIds.addAll(listEmptyList);
            callInterestedFacilityService();
        } else {
            if (!Intrinsics.areEqual(this.myFavoriteFacilityIds, listEmptyList)) {
                updateMyFavoriteGroupAndList(listEmptyList);
            }
            this.sharedViewModel.getShowLoadingDialog().setValue(Boolean.FALSE);
        }
        this.isFirstCallFavoriteService = false;
    }

    @Subscribe
    public final void onGroupedFacilityFacet(FacilityUIManager.GroupedFacilityFacetQueryEvent event) {
        if (event == null || !event.isSuccess()) {
            return;
        }
        this._facilityFacets.setValue(event.getPayload());
    }

    @Subscribe
    public final void onMyPlanCreateEvent(MyPlanViewAssemble.MyPlanCreateEvent event) {
        String code;
        Intrinsics.checkNotNullParameter(event, "event");
        ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
        CreateMyPlanResponse payload = event.getPayload();
        if (payload == null || (code = payload.getCode()) == null) {
            code = "";
        }
        if (errorCodeCallBackUtils.isErrorCodeForPlanDateHasBeforeCurrentDay(code)) {
            showCannotBeforeCurrentDayDialog();
        } else {
            this._createMyPlanCallback.setValue(event.getPayload().getData());
        }
    }

    @Subscribe
    public final void onMyPlanInterestedFacilityEvent(MyPlanViewAssemble.MyPlanInterestedFacilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        handelGroupsData(this.myFavoriteFacilityIds, event.getGroups());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.isFirstCallFavoriteService) {
            return;
        }
        callMyFavoriteService();
    }

    public final void refreshData() {
        this.isFirstCallFavoriteService = true;
        callMyFavoriteService();
        this.facilityUIManager.lookupGroupedFacets();
    }

    public final void setFacilityFacets(LiveData liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.facilityFacets = liveData;
    }

    public final void setFacilityListScrollPosition(GroupBean selectedCategory) {
        int i;
        Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
        List list = (List) this._interestedFacilityList.getValue();
        if (list == null) {
            i = -1;
            break;
        }
        Iterator it = list.iterator();
        i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(((AddInterestedFinderItemModel) it.next()).getGroup(), selectedCategory)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this._facilityListScrollPosition.setValue(Integer.valueOf(i));
        }
    }

    public final void setGroupListScrollPosition(GroupBean selectedCategory) {
        int i;
        Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
        List list = (List) this._categoryList.getValue();
        if (list == null) {
            i = -1;
            break;
        }
        Iterator it = list.iterator();
        i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual((GroupBean) it.next(), selectedCategory)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this._groupListScrollPosition.setValue(Integer.valueOf(i));
        }
    }

    public final void setSelectedCategoryStatus(GroupBean selectedCategory) {
        if (selectedCategory == null) {
            return;
        }
        this.currentSelectedGroup = selectedCategory;
        updateSelectedCategoryStatus(selectedCategory);
    }

    public final void setSelectedInterestedFacility(AddInterestedFinderItemModel selectedFinderItem) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(selectedFinderItem, "selectedFinderItem");
        List<String> listFetchCheckedFacilityIds = fetchCheckedFacilityIds((List) this._interestedFacilityList.getValue());
        int addedTotal = getAddedTotal() + (listFetchCheckedFacilityIds != null ? listFetchCheckedFacilityIds.size() : 0);
        if (selectedFinderItem.isSelected() && addedTotal > getMaximumAddLimit()) {
            selectedFinderItem.setSelected(false);
            this._maximumAddLimitToast.setValue(Unit.INSTANCE);
            return;
        }
        List list = (List) this.interestedFacilityList.getValue();
        if (list != null) {
            List<AddInterestedFinderItemModel> list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (AddInterestedFinderItemModel addInterestedFinderItemModelCopy$default : list2) {
                if (StringsKt.equals(addInterestedFinderItemModelCopy$default.getFinderItem().getId(), selectedFinderItem.getFinderItem().getId(), true)) {
                    addInterestedFinderItemModelCopy$default = AddInterestedFinderItemModel.copy$default(addInterestedFinderItemModelCopy$default, selectedFinderItem.isSelected(), false, null, null, null, null, 62, null);
                }
                arrayList.add(addInterestedFinderItemModelCopy$default);
            }
        } else {
            arrayList = null;
        }
        updateInterestedFacilityList(arrayList);
        updateGroupSelectedCount(selectedFinderItem, (List) this._categoryList.getValue(), arrayList, false);
    }

    public final void updateAddListSelectedStatus(FinderItem finderItem) {
        ArrayList<AddInterestedFinderItemModel> arrayList;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        List list = (List) this.interestedFacilityList.getValue();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((AddInterestedFinderItemModel) obj).getFinderItem().getId().equals(finderItem.getId())) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            for (AddInterestedFinderItemModel addInterestedFinderItemModel : arrayList) {
                addInterestedFinderItemModel.setSelected(!addInterestedFinderItemModel.isSelected());
                setSelectedInterestedFacility(addInterestedFinderItemModel);
            }
        }
    }

    public final void updateFacilityListFirstVisibleItemPosition(int firstFacilityVisibleItemPosition) {
        AddInterestedFinderItemModel addInterestedFinderItemModel;
        List list = (List) this._interestedFacilityList.getValue();
        GroupBean group = (list == null || (addInterestedFinderItemModel = (AddInterestedFinderItemModel) list.get(firstFacilityVisibleItemPosition)) == null) ? null : addInterestedFinderItemModel.getGroup();
        if (group == null || Intrinsics.areEqual(group, this.currentSelectedGroup)) {
            return;
        }
        setSelectedCategoryStatus(group);
        setGroupListScrollPosition(group);
    }
}
