package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.adapters.FinderListAdapter;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FragmentBaymaxFinderListBinding;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.finders.FilterFacets;
import com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment;
import com.disney.wdpro.facilityui.fragments.finders.FinderListFragment;
import com.disney.wdpro.facilityui.fragments.finders.adapters.FacilityCategoryAdapter;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.ChildFinderListContents;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SearchFacilityInfo;
import com.disney.wdpro.facilityui.model.SearchFinderItem;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.disney.wdpro.facilityui.util.CenterLayoutManager;
import com.disney.wdpro.facilityui.util.DistanceSort;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.WaitTimeReversalSort;
import com.disney.wdpro.facilityui.util.WaitTimeSort;
import com.disney.wdpro.facilityui.viewmodels.FinderListViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FinderConfiguration;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBottomDialog;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.LocationManager;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Â\u00012\u00020\u00012\u00020\u0002:\u0004Á\u0001Â\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010t\u001a\u00020u2\b\u0010v\u001a\u0004\u0018\u00010wH\u0016J&\u0010x\u001a\u0004\u0018\u00010y2\u0006\u0010z\u001a\u00020{2\b\u0010|\u001a\u0004\u0018\u00010}2\b\u0010v\u001a\u0004\u0018\u00010wH\u0016J\u001a\u0010~\u001a\u00020u2\u0006\u0010\u007f\u001a\u00020y2\b\u0010v\u001a\u0004\u0018\u00010wH\u0016J\t\u0010\u0080\u0001\u001a\u00020GH\u0016J\t\u0010\u0081\u0001\u001a\u00020uH\u0002J\t\u0010\u0082\u0001\u001a\u00020uH\u0002J\u0018\u0010\u0083\u0001\u001a\u00020u2\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020?04H\u0002J\t\u0010\u0085\u0001\u001a\u00020uH\u0002J\u0013\u0010\u0086\u0001\u001a\u00020u2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\t\u0010\u0089\u0001\u001a\u00020uH\u0002J\u0012\u0010\u008a\u0001\u001a\u00020u2\u0007\u0010\u008b\u0001\u001a\u00020?H\u0002J\t\u0010\u008c\u0001\u001a\u00020uH\u0002J\u001a\u0010\u008d\u0001\u001a\u00020u2\u000f\u0010\u008e\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010nH\u0002J\u0018\u0010\u0090\u0001\u001a\u00020u2\r\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u0002050nH\u0002J\u0018\u0010\u0091\u0001\u001a\u00020u2\r\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u0002050nH\u0002J\u001e\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u0002050n2\r\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u0002050nH\u0002J\t\u0010\u0093\u0001\u001a\u00020AH\u0002J$\u0010\u0094\u0001\u001a\u00020u2\u0007\u0010\u0095\u0001\u001a\u00020A2\u0007\u0010\u0096\u0001\u001a\u00020A2\u0007\u0010\u0097\u0001\u001a\u00020AH\u0002Ja\u0010\u0098\u0001\u001a\u00020u2\u0007\u0010\u0099\u0001\u001a\u00020c2\r\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020S0n2>\u0010Y\u001a:\u0012\u0004\u0012\u00020G\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020S0[\u0018\u00010Zj\u001c\u0012\u0004\u0012\u00020G\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020S0[\u0018\u0001`]H\u0016J\\\u0010\u009b\u0001\u001a\u00020u2\u0007\u0010\u0099\u0001\u001a\u00020c2?\u0010\u009c\u0001\u001a:\u0012\u0004\u0012\u00020G\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020S0[\u0018\u00010Zj\u001c\u0012\u0004\u0012\u00020G\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020S0[\u0018\u0001`]2\u0007\u0010\u009d\u0001\u001a\u00020AH\u0016J\t\u0010\u009e\u0001\u001a\u00020uH\u0016J\t\u0010\u009f\u0001\u001a\u00020uH\u0016J\u0012\u0010 \u0001\u001a\u00020u2\u0007\u0010¡\u0001\u001a\u00020AH\u0002J\u0007\u0010¢\u0001\u001a\u00020uJ\u0010\u0010£\u0001\u001a\u00020u2\u0007\u0010¤\u0001\u001a\u00020AJ\u0010\u0010¥\u0001\u001a\u00020u2\u0007\u0010¦\u0001\u001a\u00020AJ\u0007\u0010§\u0001\u001a\u00020uJ\u0007\u0010¨\u0001\u001a\u00020cJ\t\u0010©\u0001\u001a\u00020uH\u0002J\u0012\u0010ª\u0001\u001a\u00020u2\u0007\u0010«\u0001\u001a\u00020OH\u0002J\u0012\u0010¬\u0001\u001a\u00020u2\u0007\u0010«\u0001\u001a\u00020OH\u0002J\t\u0010\u00ad\u0001\u001a\u00020uH\u0002J\t\u0010®\u0001\u001a\u00020uH\u0002J\t\u0010¯\u0001\u001a\u00020uH\u0002J\t\u0010°\u0001\u001a\u00020uH\u0002J\u0012\u0010±\u0001\u001a\u00020u2\u0007\u0010²\u0001\u001a\u00020GH\u0002J\t\u0010³\u0001\u001a\u00020uH\u0002J\t\u0010´\u0001\u001a\u00020uH\u0002J\t\u0010µ\u0001\u001a\u00020uH\u0002J\u0014\u0010¶\u0001\u001a\u00020u2\t\u0010·\u0001\u001a\u0004\u0018\u00010GH\u0002J\u001b\u0010¸\u0001\u001a\u00020u2\u0007\u0010¹\u0001\u001a\u00020G2\u0007\u0010º\u0001\u001a\u00020OH\u0002J0\u0010»\u0001\u001a\u00020u2\u0007\u0010\u0099\u0001\u001a\u00020c2\b\u0010¼\u0001\u001a\u00030½\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010?2\u0007\u0010¾\u0001\u001a\u00020AH\u0002J\u001a\u0010¿\u0001\u001a\u00020u2\u000f\u0010À\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010nH\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020504X\u0082.¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020504X\u0082.¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020504X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?04X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010H\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u000e\u0010M\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020504X\u0082.¢\u0006\u0002\n\u0000R.\u0010Q\u001a\u0016\u0012\u0004\u0012\u00020S\u0018\u00010Rj\n\u0012\u0004\u0012\u00020S\u0018\u0001`TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XRR\u0010Y\u001a:\u0012\u0004\u0012\u00020G\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020S0[\u0018\u00010Zj\u001c\u0012\u0004\u0012\u00020G\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020S0[\u0018\u0001`]X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001c\u0010b\u001a\u0004\u0018\u00010cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u000e\u0010h\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010j\u001a\u001e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020c0Zj\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020c`]X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010_\"\u0004\bl\u0010aR\u0014\u0010m\u001a\b\u0012\u0004\u0012\u0002050nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010o\u001a\u0004\u0018\u00010pX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010q\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020sX\u0082.¢\u0006\u0002\n\u0000R\u0015\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020504X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Ã\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/BaymaxFinderListFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/facilityui/fragments/finders/FinderFilterFragment$FilterActionsListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "facilityManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getFacilityManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "setFacilityManager", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "finderListAdapter", "Lcom/disney/wdpro/facilityui/adapters/FinderListAdapter;", "getFinderListAdapter", "()Lcom/disney/wdpro/facilityui/adapters/FinderListAdapter;", "setFinderListAdapter", "(Lcom/disney/wdpro/facilityui/adapters/FinderListAdapter;)V", "facilityTypeContainer", "Lcom/disney/wdpro/facilityui/manager/FacilityTypeContainer;", "getFacilityTypeContainer", "()Lcom/disney/wdpro/facilityui/manager/FacilityTypeContainer;", "setFacilityTypeContainer", "(Lcom/disney/wdpro/facilityui/manager/FacilityTypeContainer;)V", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "getFacilityConfig", "()Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "setFacilityConfig", "(Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;)V", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "filterFragment", "Lcom/disney/wdpro/facilityui/fragments/BaymaxFilterFragment;", "finderViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderListViewModel;", "distanceSortFacilities", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "waitTimeSortFacilities", "waitTimeReversalSortFacilities", "listFragment", "Lcom/disney/wdpro/facilityui/fragments/finders/FinderListFragment;", "adapter", "Lcom/disney/wdpro/facilityui/fragments/finders/adapters/FacilityCategoryAdapter;", "childContentType", "Lcom/disney/wdpro/facilityui/model/ChildFinderListContents;", "categoryList", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "normalSort", "", "completeFilter", "distanceSortOpen", "waitTimeNormalSortOpen", "waitTimeReversalSortOpen", "categoryState", "", "selectedDummyType", "getSelectedDummyType", "()Ljava/lang/String;", "setSelectedDummyType", "(Ljava/lang/String;)V", "countNum", "categorySelectPosition", "", "sortFacilities", "filterSelectedLocations", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/facilityui/model/finderfilter/FinderFacetItem;", "Lkotlin/collections/ArrayList;", "getFilterSelectedLocations", "()Ljava/util/ArrayList;", "setFilterSelectedLocations", "(Ljava/util/ArrayList;)V", "selectedFacilityFacets", "Ljava/util/HashMap;", "Lcom/google/common/collect/Multimap;", "Lcom/disney/wdpro/facilityui/model/FacetCategory$FacetCategoryTypes;", "Lkotlin/collections/HashMap;", "getSelectedFacilityFacets", "()Ljava/util/HashMap;", "setSelectedFacilityFacets", "(Ljava/util/HashMap;)V", "selectedFilter", "Lcom/disney/wdpro/facilityui/model/FacilityFilter;", "getSelectedFilter", "()Lcom/disney/wdpro/facilityui/model/FacilityFilter;", "setSelectedFilter", "(Lcom/disney/wdpro/facilityui/model/FacilityFilter;)V", "isCategorySortShow", "isClearFilter", "selectedFilterMap", "getSelectedFilterMap", "setSelectedFilterMap", "analyticsFacilities", "", "schedulesEvent", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "currentCategory", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FragmentBaymaxFinderListBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "viewCreated", "getAnalyticsPageName", "initViewAccessibility", "initializeUIComponents", "addCategoryView", "categories", "configureUIListeners", "setWaitTimeFilterAccessibility", "selectStatus", "Lcom/disney/wdpro/facilityui/fragments/BaymaxFinderListFragment$WaitTimeFilterStatus;", "observeLiveData", "onFacilityCategorySelected", "category", "showWaitTimeSort", "setFacilities", "facilities", "oldFacilities", "listOrderRefresh", "listOrderForSortOpenRefresh", "formatFacilityList", "isLocationPermissionGranted", "sortBarEnableUIChange", "defaultSelected", "distanceSelected", "waitTimeSelected", "onApplyFilter", MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME, "selectedLocations", "onApplyLiveFilter", "liveSelectFacilityFacets", "isFirstTimeCount", "onClearFilter", "onShouldDismissFilter", "setFilterSelectStatus", "isSelect", "reloadListAndPin", "changeCategoryAndSortStatus", "show", "changeViewMask", "collapsed", "refreshDistanceInfo", "getCurrentFilter", "checkNearByCategoryShow", "normalItemClick", "it", "nearByItemClick", "trackFilterResult", "showLocationPermissionDialog", "categoryItemClickTrack", "popUpViewTrack", "popUpClickTrack", "ctaValue", "inParkAlertTrack", "initCategoryTabAdapter", "refreshCategoryStatus", "setSelectedCategoryTab", "selectedCategoryKey", "showSearchTitleTipsView", "searchContent", "visibility", "handelFilterData", "facilityType", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "isCountNum", "trackSearchResult", "filterOutPOIs", "WaitTimeFilterStatus", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaymaxFinderListFragment extends BaseFragment implements FinderFilterFragment.FilterActionsListener {
    public static final String CATEGORY_SELECTOR_FRAGMENT_TAG = "CATEGORY_SELECTOR_FRAGMENT_TAG";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FILTER_LOCATION = "filter_location";
    public static final String FILTER_TRACK = "filter_";
    private static final int FOCUS_DELAY = 300;
    private static final int MARGIN_LINE_DIVIDER = 16;
    private static final int ON_EXPAND_FOCUS_DELAY = 600;
    private static final int RESULT_DETAIL_PAGE = 1;
    public static final String VIEWMODEL = "viewModelKey";

    @Inject
    public ACPUtils acpUtils;
    private FacilityCategoryAdapter adapter;
    private List<? extends FinderItem> analyticsFacilities;

    @Inject
    public AuthenticationManager authenticationManager;
    private boolean completeFilter;
    private boolean countNum;
    private FacilityCategoryDTO currentCategory;
    private List<FinderItem> distanceSortFacilities;
    private boolean distanceSortOpen;

    @Inject
    public FacilityConfig facilityConfig;

    @Inject
    public FacilityUIManager facilityManager;

    @Inject
    public FacilityTypeContainer facilityTypeContainer;
    private BaymaxFilterFragment filterFragment;
    private ArrayList<FinderFacetItem> filterSelectedLocations;

    @Inject
    public FinderListAdapter finderListAdapter;
    private FinderListViewModel finderViewModel;
    private boolean isClearFilter;
    private FinderListFragment listFragment;
    private SchedulesEvent schedulesEvent;
    private String selectedDummyType;
    private HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> selectedFacilityFacets;
    private FacilityFilter selectedFilter;
    private List<FinderItem> sortFacilities;
    private FragmentBaymaxFinderListBinding viewBinding;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private boolean waitTimeNormalSortOpen;
    private List<FinderItem> waitTimeReversalSortFacilities;
    private boolean waitTimeReversalSortOpen;
    private List<FinderItem> waitTimeSortFacilities;
    private ChildFinderListContents childContentType = ChildFinderListContents.OTHERS;
    private List<FacilityCategoryDTO> categoryList = new ArrayList();
    private boolean normalSort = true;
    private String categoryState = "";
    private int categorySelectPosition = 1;
    private boolean isCategorySortShow = true;
    private HashMap<String, FacilityFilter> selectedFilterMap = new HashMap<>();
    private final List<FinderItem> oldFacilities = new ArrayList();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f\"\b\b\u0000\u0010\u0010*\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/BaymaxFinderListFragment$Companion;", "", "<init>", "()V", BaymaxFinderListFragment.CATEGORY_SELECTOR_FRAGMENT_TAG, "", "VIEWMODEL", "FILTER_TRACK", "FILTER_LOCATION", "MARGIN_LINE_DIVIDER", "", "FOCUS_DELAY", "ON_EXPAND_FOCUS_DELAY", "RESULT_DETAIL_PAGE", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/BaymaxFinderListFragment;", "T", "Lcom/disney/wdpro/facilityui/viewmodels/FinderListViewModel;", "clazz", "Ljava/lang/Class;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T extends FinderListViewModel> BaymaxFinderListFragment newInstance(Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            BaymaxFinderListFragment baymaxFinderListFragment = new BaymaxFinderListFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaymaxFinderListFragment.VIEWMODEL, clazz);
            baymaxFinderListFragment.setArguments(bundle);
            return baymaxFinderListFragment;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/BaymaxFinderListFragment$WaitTimeFilterStatus;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "SELECTED", "UNSELECT", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum WaitTimeFilterStatus {
        DEFAULT,
        SELECTED,
        UNSELECT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WaitTimeFilterStatus.values().length];
            try {
                iArr[WaitTimeFilterStatus.SELECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WaitTimeFilterStatus.UNSELECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WaitTimeFilterStatus.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$onApplyFilter$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$onApplyFilter$2", f = "BaymaxFinderListFragment.kt", l = {709}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BaymaxFinderListFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaymaxFinderListFragment.this.trackFilterResult();
            return Unit.INSTANCE;
        }
    }

    private final void addCategoryView(List<FacilityCategoryDTO> categories) {
        if (categories.isEmpty()) {
            return;
        }
        this.categoryList.clear();
        this.categoryList.addAll(categories);
        refreshCategoryStatus();
        showWaitTimeSort();
    }

    private final void categoryItemClickTrack() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            Map.Entry entryImmutableEntry = Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(this.selectedDummyType));
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
            analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_ENTITY_TRACK_ACTION, entryImmutableEntry, Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderCategory(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null)), Maps.immutableEntry("page_name", "content/map"), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_CATEGORY_CLICK_STATE, this.categoryState));
        }
    }

    private final void checkNearByCategoryShow() {
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = null;
        if (StringsKt.equals(this.selectedDummyType, FacilityConstantsKt.NEARBY, true)) {
            FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding2 = this.viewBinding;
            if (fragmentBaymaxFinderListBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentBaymaxFinderListBinding = fragmentBaymaxFinderListBinding2;
            }
            fragmentBaymaxFinderListBinding.filterOptionsContainer.setVisibility(8);
            return;
        }
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding3 = this.viewBinding;
        if (fragmentBaymaxFinderListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentBaymaxFinderListBinding = fragmentBaymaxFinderListBinding3;
        }
        fragmentBaymaxFinderListBinding.filterOptionsContainer.setVisibility(0);
    }

    private final void configureUIListeners() {
        sortBarEnableUIChange(true, false, false);
        final FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = this.viewBinding;
        if (fragmentBaymaxFinderListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding = null;
        }
        fragmentBaymaxFinderListBinding.filterLayout.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$configureUIListeners$1$1
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                BaymaxFilterFragment baymaxFilterFragmentNewInstance;
                Intrinsics.checkNotNullParameter(view, "view");
                BaymaxFinderListFragment baymaxFinderListFragment = this.this$0;
                if (baymaxFinderListFragment.getFilterSelectedLocations() != null && this.this$0.getSelectedFacilityFacets() != null) {
                    baymaxFilterFragmentNewInstance = BaymaxFilterFragment.INSTANCE.newInstance(this.this$0.getSelectedDummyType(), CollectionsKt.emptyList(), false, this.this$0.getFilterSelectedLocations(), this.this$0.getSelectedFacilityFacets());
                    Intrinsics.checkNotNull(baymaxFilterFragmentNewInstance);
                } else if (this.this$0.getFilterSelectedLocations() != null) {
                    baymaxFilterFragmentNewInstance = BaymaxFilterFragment.INSTANCE.newInstance(this.this$0.getSelectedDummyType(), CollectionsKt.emptyList(), false, this.this$0.getFilterSelectedLocations());
                    Intrinsics.checkNotNull(baymaxFilterFragmentNewInstance);
                } else if (this.this$0.getSelectedFacilityFacets() != null) {
                    baymaxFilterFragmentNewInstance = BaymaxFilterFragment.INSTANCE.newInstance(this.this$0.getSelectedDummyType(), CollectionsKt.emptyList(), false, this.this$0.getSelectedFacilityFacets());
                    Intrinsics.checkNotNull(baymaxFilterFragmentNewInstance);
                } else {
                    baymaxFilterFragmentNewInstance = BaymaxFilterFragment.INSTANCE.newInstance(this.this$0.getSelectedDummyType(), CollectionsKt.emptyList(), false);
                    Intrinsics.checkNotNull(baymaxFilterFragmentNewInstance);
                }
                baymaxFinderListFragment.filterFragment = baymaxFilterFragmentNewInstance;
                BaymaxFilterFragment baymaxFilterFragment = this.this$0.filterFragment;
                if (baymaxFilterFragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                    baymaxFilterFragment = null;
                }
                baymaxFilterFragment.show(this.this$0.getChildFragmentManager(), MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME);
                BaymaxFilterFragment baymaxFilterFragment2 = this.this$0.filterFragment;
                if (baymaxFilterFragment2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                    baymaxFilterFragment2 = null;
                }
                baymaxFilterFragment2.setFilterActionsListener((Fragment) this.this$0);
                AnalyticsHelper analyticsHelper = ((BaseFragment) this.this$0).analyticsHelper;
                if (analyticsHelper != null) {
                    FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
                    FacilityCategoryDTO facilityCategoryDTO = this.this$0.currentCategory;
                    Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderCategory(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null));
                    FacilityCategoryDTO facilityCategoryDTO2 = this.this$0.currentCategory;
                    analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_FILTER_CLICK_TRACK_ACTION, entryImmutableEntry, Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(facilityCategoryDTO2 != null ? facilityCategoryDTO2.getKey() : null)), Maps.immutableEntry("page_name", "content/map"));
                }
            }
        });
        fragmentBaymaxFinderListBinding.defaultSortText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaymaxFinderListFragment.configureUIListeners$lambda$9$lambda$2(this.f$0, view);
            }
        });
        fragmentBaymaxFinderListBinding.distanceSortText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaymaxFinderListFragment.configureUIListeners$lambda$9$lambda$4(this.f$0, fragmentBaymaxFinderListBinding, view);
            }
        });
        fragmentBaymaxFinderListBinding.waitTimeSortText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaymaxFinderListFragment.configureUIListeners$lambda$9$lambda$6(this.f$0, fragmentBaymaxFinderListBinding, view);
            }
        });
        fragmentBaymaxFinderListBinding.finderListDragLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaymaxFinderListFragment.configureUIListeners$lambda$9$lambda$7(this.f$0, view);
            }
        });
        TextPaint paint = fragmentBaymaxFinderListBinding.titleTips.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        paint.setStrokeWidth(0.8f);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        fragmentBaymaxFinderListBinding.titleTips.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaymaxFinderListFragment.configureUIListeners$lambda$9$lambda$8(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$9$lambda$2(BaymaxFinderListFragment baymaxFinderListFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FacilityCategoryDTO facilityCategoryDTO = baymaxFinderListFragment.currentCategory;
        if (facilityCategoryDTO != null) {
            FinderListViewModel finderListViewModel = baymaxFinderListFragment.finderViewModel;
            if (finderListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderListViewModel = null;
            }
            finderListViewModel.onCategorySelected(baymaxFinderListFragment.selectedFilter, facilityCategoryDTO);
        }
        baymaxFinderListFragment.sortBarEnableUIChange(true, false, false);
        baymaxFinderListFragment.showWaitTimeSort();
        baymaxFinderListFragment.distanceSortOpen = false;
        baymaxFinderListFragment.waitTimeNormalSortOpen = false;
        baymaxFinderListFragment.waitTimeReversalSortOpen = false;
        FacilityCategoryDTO facilityCategoryDTO2 = baymaxFinderListFragment.currentCategory;
        String str = StringsKt.equals(facilityCategoryDTO2 != null ? facilityCategoryDTO2.getKey() : null, FacilityConstantsKt.ATTRACTION, true) ? "3" : "2";
        AnalyticsHelper analyticsHelper = baymaxFinderListFragment.analyticsHelper;
        if (analyticsHelper != null) {
            Map.Entry entryImmutableEntry = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_SORT_BAR_NAME_TRACK_ACTION, FinderAnalyticsConstants.FINDER_RECOMMENDATION_SORT);
            Map.Entry entryImmutableEntry2 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_SORT_BAR_ORDER_TRACK_ACTION, "1/" + str);
            Map.Entry entryImmutableEntry3 = Maps.immutableEntry("page_name", "content/map");
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            FacilityCategoryDTO facilityCategoryDTO3 = baymaxFinderListFragment.currentCategory;
            analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_SORT_BAR_TRACK_ACTION, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderCategory(facilityCategoryDTO3 != null ? facilityCategoryDTO3.getKey() : null)));
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$9$lambda$4(BaymaxFinderListFragment baymaxFinderListFragment, FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!baymaxFinderListFragment.isLocationPermissionGranted()) {
            baymaxFinderListFragment.showLocationPermissionDialog();
        } else if (LocationManager.INSTANCE.getInstance().getInPark()) {
            FacilityCategoryDTO facilityCategoryDTO = baymaxFinderListFragment.currentCategory;
            if (facilityCategoryDTO != null) {
                FinderListViewModel finderListViewModel = baymaxFinderListFragment.finderViewModel;
                if (finderListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                    finderListViewModel = null;
                }
                finderListViewModel.onCategorySelected(baymaxFinderListFragment.selectedFilter, facilityCategoryDTO);
            }
            baymaxFinderListFragment.distanceSortOpen = true;
            baymaxFinderListFragment.waitTimeNormalSortOpen = false;
            baymaxFinderListFragment.waitTimeReversalSortOpen = false;
            baymaxFinderListFragment.sortBarEnableUIChange(false, true, false);
            if (fragmentBaymaxFinderListBinding.waitTimeLayout.getVisibility() == 0) {
                baymaxFinderListFragment.showWaitTimeSort();
            }
            FacilityCategoryDTO facilityCategoryDTO2 = baymaxFinderListFragment.currentCategory;
            String str = StringsKt.equals(facilityCategoryDTO2 != null ? facilityCategoryDTO2.getKey() : null, FacilityConstantsKt.ATTRACTION, true) ? "3" : "2";
            String str2 = str;
            AnalyticsHelper analyticsHelper = baymaxFinderListFragment.analyticsHelper;
            if (analyticsHelper != null) {
                Map.Entry entryImmutableEntry = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_SORT_BAR_NAME_TRACK_ACTION, FinderAnalyticsConstants.FINDER_DISTANCE_SORT);
                Map.Entry entryImmutableEntry2 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_SORT_BAR_ORDER_TRACK_ACTION, str + "/" + str2);
                Map.Entry entryImmutableEntry3 = Maps.immutableEntry("page_name", "content/map");
                FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
                FacilityCategoryDTO facilityCategoryDTO3 = baymaxFinderListFragment.currentCategory;
                analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_SORT_BAR_TRACK_ACTION, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderCategory(facilityCategoryDTO3 != null ? facilityCategoryDTO3.getKey() : null)));
            }
        } else {
            MulanBanner.from(baymaxFinderListFragment.requireContext().getString(R.string.finder_location_notice), FacilityConstantsKt.FACILITY_LOCATION_NOTICE, baymaxFinderListFragment.getActivity()).setBannerType(MulanBanner.BannerType.WARNING).setAutoCancelTime(2000).show();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$9$lambda$6(BaymaxFinderListFragment baymaxFinderListFragment, FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (baymaxFinderListFragment.normalSort) {
            baymaxFinderListFragment.waitTimeNormalSortOpen = true;
            baymaxFinderListFragment.waitTimeReversalSortOpen = false;
            baymaxFinderListFragment.setWaitTimeFilterAccessibility(WaitTimeFilterStatus.SELECTED);
            fragmentBaymaxFinderListBinding.waitTimeNormalSort.setImageDrawable(baymaxFinderListFragment.requireContext().getDrawable(R.drawable.waittime_select));
            ImageView imageView = fragmentBaymaxFinderListBinding.waitTimeReversalSort;
            imageView.setPivotX(imageView.getWidth() / 2.0f);
            ImageView imageView2 = fragmentBaymaxFinderListBinding.waitTimeReversalSort;
            imageView2.setPivotY(imageView2.getHeight() / 2.0f);
            fragmentBaymaxFinderListBinding.waitTimeReversalSort.setRotation(180.0f);
            fragmentBaymaxFinderListBinding.waitTimeReversalSort.setImageDrawable(baymaxFinderListFragment.requireContext().getDrawable(R.drawable.waittime_default));
        } else if (baymaxFinderListFragment.waitTimeNormalSortOpen) {
            baymaxFinderListFragment.waitTimeNormalSortOpen = false;
            baymaxFinderListFragment.waitTimeReversalSortOpen = true;
            baymaxFinderListFragment.setWaitTimeFilterAccessibility(WaitTimeFilterStatus.UNSELECT);
            fragmentBaymaxFinderListBinding.waitTimeNormalSort.setImageDrawable(baymaxFinderListFragment.requireContext().getDrawable(R.drawable.waittime_default));
            ImageView imageView3 = fragmentBaymaxFinderListBinding.waitTimeReversalSort;
            imageView3.setPivotX(imageView3.getWidth() / 2.0f);
            ImageView imageView4 = fragmentBaymaxFinderListBinding.waitTimeReversalSort;
            imageView4.setPivotY(imageView4.getHeight() / 2.0f);
            fragmentBaymaxFinderListBinding.waitTimeReversalSort.setRotation(180.0f);
            fragmentBaymaxFinderListBinding.waitTimeReversalSort.setImageDrawable(baymaxFinderListFragment.requireContext().getDrawable(R.drawable.waittime_select));
        } else {
            baymaxFinderListFragment.waitTimeNormalSortOpen = false;
            baymaxFinderListFragment.waitTimeReversalSortOpen = true;
            baymaxFinderListFragment.setWaitTimeFilterAccessibility(WaitTimeFilterStatus.UNSELECT);
            fragmentBaymaxFinderListBinding.waitTimeNormalSort.setImageDrawable(baymaxFinderListFragment.requireContext().getDrawable(R.drawable.waittime_default));
            ImageView imageView5 = fragmentBaymaxFinderListBinding.waitTimeReversalSort;
            imageView5.setPivotX(imageView5.getWidth() / 2.0f);
            ImageView imageView6 = fragmentBaymaxFinderListBinding.waitTimeReversalSort;
            imageView6.setPivotY(imageView6.getHeight() / 2.0f);
            fragmentBaymaxFinderListBinding.waitTimeReversalSort.setRotation(180.0f);
            fragmentBaymaxFinderListBinding.waitTimeReversalSort.setImageDrawable(baymaxFinderListFragment.requireContext().getDrawable(R.drawable.waittime_select));
        }
        FacilityCategoryDTO facilityCategoryDTO = baymaxFinderListFragment.currentCategory;
        if (facilityCategoryDTO != null) {
            FinderListViewModel finderListViewModel = baymaxFinderListFragment.finderViewModel;
            if (finderListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderListViewModel = null;
            }
            finderListViewModel.onCategorySelected(baymaxFinderListFragment.selectedFilter, facilityCategoryDTO);
        }
        baymaxFinderListFragment.normalSort = !baymaxFinderListFragment.normalSort;
        baymaxFinderListFragment.distanceSortOpen = false;
        baymaxFinderListFragment.sortBarEnableUIChange(false, false, true);
        if (baymaxFinderListFragment.normalSort) {
            AnalyticsHelper analyticsHelper = baymaxFinderListFragment.analyticsHelper;
            if (analyticsHelper != null) {
                Map.Entry entryImmutableEntry = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_SORT_BAR_NAME_TRACK_ACTION, FinderAnalyticsConstants.FINDER_WAIT_TIME_SORT);
                Map.Entry entryImmutableEntry2 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_SORT_BAR_ORDER_TRACK_ACTION, "2/3");
                Map.Entry entryImmutableEntry3 = Maps.immutableEntry("page_name", "content/map");
                FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
                FacilityCategoryDTO facilityCategoryDTO2 = baymaxFinderListFragment.currentCategory;
                analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_SORT_BAR_TRACK_ACTION, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderCategory(facilityCategoryDTO2 != null ? facilityCategoryDTO2.getKey() : null)));
            }
        } else {
            AnalyticsHelper analyticsHelper2 = baymaxFinderListFragment.analyticsHelper;
            if (analyticsHelper2 != null) {
                Map.Entry entryImmutableEntry4 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_SORT_BAR_NAME_TRACK_ACTION, FinderAnalyticsConstants.FINDER_WAIT_TIME_REVERSAL_SORT);
                Map.Entry entryImmutableEntry5 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_SORT_BAR_ORDER_TRACK_ACTION, "2/3");
                Map.Entry entryImmutableEntry6 = Maps.immutableEntry("page_name", "content/map");
                FinderAnalyticsConstants finderAnalyticsConstants2 = FinderAnalyticsConstants.INSTANCE;
                FacilityCategoryDTO facilityCategoryDTO3 = baymaxFinderListFragment.currentCategory;
                analyticsHelper2.trackEvent(FinderAnalyticsConstants.FINDER_SORT_BAR_TRACK_ACTION, entryImmutableEntry4, entryImmutableEntry5, entryImmutableEntry6, Maps.immutableEntry("screen_type", finderAnalyticsConstants2.buildFinderCategory(facilityCategoryDTO3 != null ? facilityCategoryDTO3.getKey() : null)));
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$9$lambda$7(BaymaxFinderListFragment baymaxFinderListFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (AccessibilityUtil.getInstance(baymaxFinderListFragment.requireContext()).isAccessibilityService()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        FinderListViewModel finderListViewModel = baymaxFinderListFragment.finderViewModel;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        finderListViewModel.changeListState();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void configureUIListeners$lambda$9$lambda$8(BaymaxFinderListFragment baymaxFinderListFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FinderListViewModel finderListViewModel = baymaxFinderListFragment.finderViewModel;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        finderListViewModel.changeListState();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<FinderItem> formatFacilityList(List<? extends FinderItem> facilities) {
        FinderListViewModel finderListViewModel = this.finderViewModel;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        if (finderListViewModel.getIsSearchMode()) {
            return facilities;
        }
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        return finderUtils.sortFacilitiesByStoppedStatus(finderUtils.hideFacilityByFacilityRuleType(facilities, this.schedulesEvent), this.schedulesEvent);
    }

    private final void handelFilterData(FacilityFilter filter, FacilityType facilityType, FacilityCategoryDTO category, boolean isCountNum) {
        if (category == null) {
            return;
        }
        FinderListViewModel finderListViewModel = this.finderViewModel;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        finderListViewModel.getFilterData(filter, facilityType, category, isCountNum);
    }

    private final void inParkAlertTrack() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
            analyticsHelper.trackEvent("user_alert_view", Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderCategory(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null)), Maps.immutableEntry("page_name", "content/map"), Maps.immutableEntry("alert_text", FinderAnalyticsConstants.FINDER_ALERT_TEXT), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_CATEGORY_CLICK_STATE, this.categoryState));
        }
    }

    private final void initCategoryTabAdapter() {
        ComponentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        this.adapter = new FacilityCategoryAdapter(activity, R.layout.facility_type_layout, new ArrayList());
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = this.viewBinding;
        FacilityCategoryAdapter facilityCategoryAdapter = null;
        if (fragmentBaymaxFinderListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding = null;
        }
        RecyclerView recyclerView = fragmentBaymaxFinderListBinding.recyclerViewTypeSelect;
        FacilityCategoryAdapter facilityCategoryAdapter2 = this.adapter;
        if (facilityCategoryAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            facilityCategoryAdapter2 = null;
        }
        recyclerView.setAdapter(facilityCategoryAdapter2);
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding2 = this.viewBinding;
        if (fragmentBaymaxFinderListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding2 = null;
        }
        fragmentBaymaxFinderListBinding2.recyclerViewTypeSelect.setHasFixedSize(true);
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding3 = this.viewBinding;
        if (fragmentBaymaxFinderListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding3 = null;
        }
        fragmentBaymaxFinderListBinding3.recyclerViewTypeSelect.setLayoutManager(new CenterLayoutManager(getActivity(), 0, false));
        FacilityCategoryAdapter facilityCategoryAdapter3 = this.adapter;
        if (facilityCategoryAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            facilityCategoryAdapter3 = null;
        }
        facilityCategoryAdapter3.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaymaxFinderListFragment.initCategoryTabAdapter$lambda$29(this.f$0, ((Integer) obj).intValue());
            }
        });
        FacilityCategoryAdapter facilityCategoryAdapter4 = this.adapter;
        if (facilityCategoryAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            facilityCategoryAdapter = facilityCategoryAdapter4;
        }
        facilityCategoryAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BaymaxFinderListFragment.initCategoryTabAdapter$lambda$30(((Integer) obj).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initCategoryTabAdapter$lambda$29(BaymaxFinderListFragment baymaxFinderListFragment, int i) {
        FacilityCategoryAdapter facilityCategoryAdapter = baymaxFinderListFragment.adapter;
        if (facilityCategoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            facilityCategoryAdapter = null;
        }
        if (StringsKt.equals(facilityCategoryAdapter.getData().get(i).getKey(), FacilityConstantsKt.NEARBY, true)) {
            baymaxFinderListFragment.nearByItemClick(i);
        } else {
            baymaxFinderListFragment.normalItemClick(i);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initCategoryTabAdapter$lambda$30(int i) {
        return true;
    }

    private final void initViewAccessibility() {
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = this.viewBinding;
        if (fragmentBaymaxFinderListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding = null;
        }
        TextView textView = fragmentBaymaxFinderListBinding.defaultSortText;
        Context context = getContext();
        AccessibilityUtil.setAccessibilityDelegate(textView, context != null ? context.getString(R.string.finder_default_sort) : null, Button.class.getName());
        TextView textView2 = fragmentBaymaxFinderListBinding.distanceSortText;
        Context context2 = getContext();
        AccessibilityUtil.setAccessibilityDelegate(textView2, context2 != null ? context2.getString(R.string.finder_distance_sort) : null, Button.class.getName());
        LinearLayout linearLayout = fragmentBaymaxFinderListBinding.filterLayout;
        Context context3 = getContext();
        AccessibilityUtil.setAccessibilityDelegate(linearLayout, context3 != null ? context3.getString(R.string.accessibility_finder_list_filter_content_description) : null, Button.class.getName());
        setWaitTimeFilterAccessibility(WaitTimeFilterStatus.DEFAULT);
    }

    private final void initializeUIComponents() {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.listContainer);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (fragmentFindFragmentById == null) {
            FinderListFragment finderListFragment = FinderListFragment.getInstance(FinderViewModel.class);
            this.listFragment = finderListFragment;
            int i = R.id.listContainer;
            if (finderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                finderListFragment = null;
            }
            Intrinsics.checkNotNull(fragmentTransactionBeginTransaction.add(i, finderListFragment));
        } else {
            this.listFragment = (FinderListFragment) fragmentFindFragmentById;
        }
        fragmentTransactionBeginTransaction.commit();
        configureUIListeners();
    }

    private final boolean isLocationPermissionGranted() {
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return finderUtils.hasPermission(contextRequireContext, "android.permission.ACCESS_FINE_LOCATION");
    }

    private final void listOrderForSortOpenRefresh(List<? extends FinderItem> facilities) {
        List<? extends FinderItem> list = null;
        BaymaxFilterFragment baymaxFilterFragment = null;
        List<? extends FinderItem> list2 = null;
        List<? extends FinderItem> list3 = null;
        if (this.countNum) {
            if (this.filterFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
            }
            BaymaxFilterFragment baymaxFilterFragment2 = this.filterFragment;
            if (baymaxFilterFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                baymaxFilterFragment2 = null;
            }
            if (baymaxFilterFragment2.isAdded()) {
                BaymaxFilterFragment baymaxFilterFragment3 = this.filterFragment;
                if (baymaxFilterFragment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                } else {
                    baymaxFilterFragment = baymaxFilterFragment3;
                }
                baymaxFilterFragment.setFilterResultCount(facilities.size());
                return;
            }
        }
        if (this.distanceSortOpen) {
            Intrinsics.checkNotNull(facilities, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facilityui.model.FinderItem>");
            List<FinderItem> listSort = new DistanceSort().sort(TypeIntrinsics.asMutableList(facilities));
            this.distanceSortFacilities = listSort;
            if (listSort == null) {
                Intrinsics.throwUninitializedPropertyAccessException("distanceSortFacilities");
            } else {
                list2 = listSort;
            }
            listOrderRefresh(list2);
            return;
        }
        if (this.waitTimeNormalSortOpen && this.currentCategory != null) {
            Intrinsics.checkNotNull(facilities, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facilityui.model.FinderItem>");
            List<FinderItem> listAsMutableList = TypeIntrinsics.asMutableList(facilities);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
            Intrinsics.checkNotNull(facilityCategoryDTO);
            List<FinderItem> listSort2 = new WaitTimeSort(contextRequireContext, facilityCategoryDTO).sort(listAsMutableList);
            this.waitTimeSortFacilities = listSort2;
            if (listSort2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("waitTimeSortFacilities");
            } else {
                list3 = listSort2;
            }
            listOrderRefresh(list3);
            return;
        }
        if (!this.waitTimeReversalSortOpen || this.currentCategory == null) {
            listOrderRefresh(facilities);
            return;
        }
        Intrinsics.checkNotNull(facilities, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facilityui.model.FinderItem>");
        List<FinderItem> listAsMutableList2 = TypeIntrinsics.asMutableList(facilities);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        FacilityCategoryDTO facilityCategoryDTO2 = this.currentCategory;
        Intrinsics.checkNotNull(facilityCategoryDTO2);
        List<FinderItem> listSort3 = new WaitTimeSort(contextRequireContext2, facilityCategoryDTO2).sort(listAsMutableList2);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        FacilityCategoryDTO facilityCategoryDTO3 = this.currentCategory;
        Intrinsics.checkNotNull(facilityCategoryDTO3);
        List<FinderItem> listSort4 = new WaitTimeReversalSort(contextRequireContext3, facilityCategoryDTO3).sort(listSort3);
        this.waitTimeReversalSortFacilities = listSort4;
        if (listSort4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waitTimeReversalSortFacilities");
        } else {
            list = listSort4;
        }
        listOrderRefresh(list);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00af  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    private final void listOrderRefresh(List<? extends FinderItem> facilities) {
        FinderListFragment finderListFragment;
        FinderListFragment finderListFragment2;
        FinderListFragment finderListFragment3;
        FinderListFragment finderListFragment4;
        FinderListFragment finderListFragment5;
        List<FinderItem> list;
        FinderListFragment finderListFragment6;
        List<FinderItem> facilityList = formatFacilityList(facilities);
        FinderListViewModel finderListViewModel = this.finderViewModel;
        FinderListFragment finderListFragment7 = null;
        BaymaxFilterFragment baymaxFilterFragment = null;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        MutableLiveData showSearchTitleTipsText = finderListViewModel.getShowSearchTitleTipsText();
        FinderListViewModel finderListViewModel2 = this.finderViewModel;
        if (finderListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel2 = null;
        }
        String searchContent = finderListViewModel2.getSearchContent();
        FinderListViewModel finderListViewModel3 = this.finderViewModel;
        if (finderListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel3 = null;
        }
        showSearchTitleTipsText.setValue(new Pair(searchContent, Boolean.valueOf(finderListViewModel3.getIsSearchMode())));
        if (this.countNum) {
            if (this.filterFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
            }
            BaymaxFilterFragment baymaxFilterFragment2 = this.filterFragment;
            if (baymaxFilterFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                baymaxFilterFragment2 = null;
            }
            if (baymaxFilterFragment2.isAdded()) {
                BaymaxFilterFragment baymaxFilterFragment3 = this.filterFragment;
                if (baymaxFilterFragment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                } else {
                    baymaxFilterFragment = baymaxFilterFragment3;
                }
                baymaxFilterFragment.setFilterResultCount(facilityList.size());
            } else {
                finderListFragment = this.listFragment;
                if (finderListFragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                    finderListFragment = null;
                }
                if (finderListFragment.isAdded()) {
                    finderListFragment2 = this.listFragment;
                    if (finderListFragment2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                        finderListFragment2 = null;
                    }
                    finderListFragment2.setFacilities(facilityList);
                    finderListFragment3 = this.listFragment;
                    if (finderListFragment3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                        finderListFragment3 = null;
                    }
                    FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
                    Intrinsics.checkNotNull(facilityCategoryDTO);
                    finderListFragment3.setDummyType(facilityCategoryDTO.getKey());
                    finderListFragment4 = this.listFragment;
                    if (finderListFragment4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                        finderListFragment4 = null;
                    }
                    finderListFragment4.setIsNormalList(this.isCategorySortShow);
                    finderListFragment5 = this.listFragment;
                    if (finderListFragment5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                        finderListFragment5 = null;
                    }
                    finderListFragment5.reload(this.childContentType);
                    list = facilityList;
                    if (!list.isEmpty()) {
                        this.oldFacilities.clear();
                        this.oldFacilities.addAll(list);
                        finderListFragment6 = this.listFragment;
                        if (finderListFragment6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                        } else {
                            finderListFragment7 = finderListFragment6;
                        }
                        finderListFragment7.scrollToFirstItem();
                    }
                }
            }
        } else {
            finderListFragment = this.listFragment;
            if (finderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                finderListFragment = null;
            }
            if (finderListFragment.isAdded() && !this.countNum && this.currentCategory != null) {
                finderListFragment2 = this.listFragment;
                if (finderListFragment2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                    finderListFragment2 = null;
                }
                finderListFragment2.setFacilities(facilityList);
                finderListFragment3 = this.listFragment;
                if (finderListFragment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                    finderListFragment3 = null;
                }
                FacilityCategoryDTO facilityCategoryDTO2 = this.currentCategory;
                Intrinsics.checkNotNull(facilityCategoryDTO2);
                finderListFragment3.setDummyType(facilityCategoryDTO2.getKey());
                finderListFragment4 = this.listFragment;
                if (finderListFragment4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                    finderListFragment4 = null;
                }
                finderListFragment4.setIsNormalList(this.isCategorySortShow);
                finderListFragment5 = this.listFragment;
                if (finderListFragment5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                    finderListFragment5 = null;
                }
                finderListFragment5.reload(this.childContentType);
                list = facilityList;
                if (!list.isEmpty() && !Intrinsics.areEqual(this.oldFacilities, facilityList)) {
                    this.oldFacilities.clear();
                    this.oldFacilities.addAll(list);
                    finderListFragment6 = this.listFragment;
                    if (finderListFragment6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                    } else {
                        finderListFragment7 = finderListFragment6;
                    }
                    finderListFragment7.scrollToFirstItem();
                }
            }
        }
        this.sortFacilities = CollectionsKt.toMutableList((Collection) facilityList);
    }

    private final void nearByItemClick(int it) {
        if (!isLocationPermissionGranted()) {
            showLocationPermissionDialog();
        } else if (LocationManager.INSTANCE.getInstance().getInPark()) {
            normalItemClick(it);
        } else {
            MulanBanner.from(requireContext().getString(R.string.finder_location_notice), FacilityConstantsKt.FACILITY_LOCATION_NOTICE, getActivity()).setBannerType(MulanBanner.BannerType.WARNING).setAutoCancelTime(2000).show();
            inParkAlertTrack();
        }
    }

    private final void normalItemClick(int it) {
        FacilityCategoryAdapter facilityCategoryAdapter = null;
        if (this.selectedDummyType != null) {
            FacilityCategoryAdapter facilityCategoryAdapter2 = this.adapter;
            if (facilityCategoryAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                facilityCategoryAdapter2 = null;
            }
            if (Intrinsics.areEqual(facilityCategoryAdapter2.getData().get(it).getKey(), this.selectedDummyType)) {
                return;
            }
        }
        this.countNum = false;
        this.normalSort = true;
        this.distanceSortOpen = false;
        this.waitTimeNormalSortOpen = false;
        this.waitTimeReversalSortOpen = false;
        categoryItemClickTrack();
        FacilityCategoryAdapter facilityCategoryAdapter3 = this.adapter;
        if (facilityCategoryAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            facilityCategoryAdapter = facilityCategoryAdapter3;
        }
        onFacilityCategorySelected(facilityCategoryAdapter.getData().get(it));
    }

    private final void observeLiveData() {
        FinderListViewModel finderListViewModel = this.finderViewModel;
        FinderListViewModel finderListViewModel2 = null;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        manage(finderListViewModel.scrollToTopForList()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$10(this.f$0, (Unit) obj);
            }
        });
        FinderListViewModel finderListViewModel3 = this.finderViewModel;
        if (finderListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel3 = null;
        }
        manage(finderListViewModel3.getFacilitiesForList()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$11(this.f$0, (List) obj);
            }
        });
        FinderListViewModel finderListViewModel4 = this.finderViewModel;
        if (finderListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel4 = null;
        }
        manage(finderListViewModel4.waitTimesEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$12(this.f$0, (WaitTimesEvent) obj);
            }
        });
        FinderListViewModel finderListViewModel5 = this.finderViewModel;
        if (finderListViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel5 = null;
        }
        manage(finderListViewModel5.categories()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$13(this.f$0, (List) obj);
            }
        });
        FinderListViewModel finderListViewModel6 = this.finderViewModel;
        if (finderListViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel6 = null;
        }
        manage(finderListViewModel6.categorySelected()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$14(this.f$0, (FacilityCategoryDTO) obj);
            }
        });
        FinderListViewModel finderListViewModel7 = this.finderViewModel;
        if (finderListViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel7 = null;
        }
        manage(finderListViewModel7.schedulesEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$15(this.f$0, (SchedulesEvent) obj);
            }
        });
        FinderListViewModel finderListViewModel8 = this.finderViewModel;
        if (finderListViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel8 = null;
        }
        manage(finderListViewModel8.facilityFacetsEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$16(this.f$0, (FacilityUIManager.GroupedFacilityFacetQueryEvent) obj);
            }
        });
        FinderListViewModel finderListViewModel9 = this.finderViewModel;
        if (finderListViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel9 = null;
        }
        manage(finderListViewModel9.listFacetsEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$17(this.f$0, (FacilityUIManager.GroupedListFacetQueryEvent) obj);
            }
        });
        FinderListViewModel finderListViewModel10 = this.finderViewModel;
        if (finderListViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel10 = null;
        }
        manage(finderListViewModel10.detailFacetsEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda13
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$18(this.f$0, (FacilityUIManager.GroupedDetailFacetQueryEvent) obj);
            }
        });
        FinderListViewModel finderListViewModel11 = this.finderViewModel;
        if (finderListViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel11 = null;
        }
        manage(finderListViewModel11.facilityTicketsEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda14
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$19(this.f$0, (FacilityUIManager.GroupedFacilityTicketQueryEvent) obj);
            }
        });
        FinderListViewModel finderListViewModel12 = this.finderViewModel;
        if (finderListViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel12 = null;
        }
        manage(finderListViewModel12.facilityCouponsEvent()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BaymaxFinderListFragment.observeLiveData$lambda$20(this.f$0, (FacilityUIManager.GroupedFacilityCouponQueryEvent) obj);
            }
        });
        FinderListViewModel finderListViewModel13 = this.finderViewModel;
        if (finderListViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel13 = null;
        }
        manage(finderListViewModel13.bottomListSheetState()).observe(getViewLifecycleOwner(), new BaymaxFinderListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaymaxFinderListFragment.observeLiveData$lambda$21(this.f$0, (Integer) obj);
            }
        }));
        FinderListViewModel finderListViewModel14 = this.finderViewModel;
        if (finderListViewModel14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderListViewModel2 = finderListViewModel14;
        }
        manage(finderListViewModel2.getShowSearchTitleTipsText()).observe(getViewLifecycleOwner(), new BaymaxFinderListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaymaxFinderListFragment.observeLiveData$lambda$22(this.f$0, (Pair) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$10(BaymaxFinderListFragment baymaxFinderListFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FinderListFragment finderListFragment = baymaxFinderListFragment.listFragment;
        FinderListFragment finderListFragment2 = null;
        if (finderListFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            finderListFragment = null;
        }
        if (finderListFragment.isAdded()) {
            FinderListFragment finderListFragment3 = baymaxFinderListFragment.listFragment;
            if (finderListFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            } else {
                finderListFragment2 = finderListFragment3;
            }
            finderListFragment2.scrollToFirstItem();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$11(BaymaxFinderListFragment baymaxFinderListFragment, List list) {
        FinderListViewModel finderListViewModel = baymaxFinderListFragment.finderViewModel;
        FinderListViewModel finderListViewModel2 = null;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        if (!finderListViewModel.getIsSearchMode()) {
            baymaxFinderListFragment.setFacilities(list);
            return;
        }
        List<FinderItem> listFilterOutPOIs = FinderAdapterUtils.filterOutPOIs(list);
        FinderListViewModel finderListViewModel3 = baymaxFinderListFragment.finderViewModel;
        if (finderListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderListViewModel2 = finderListViewModel3;
        }
        finderListViewModel2.setRequestListSize(listFilterOutPOIs.size());
        baymaxFinderListFragment.setFacilities(listFilterOutPOIs);
        baymaxFinderListFragment.trackSearchResult(listFilterOutPOIs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$12(BaymaxFinderListFragment baymaxFinderListFragment, WaitTimesEvent waitTimesEvent) {
        if (baymaxFinderListFragment.listFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
        }
        FinderListFragment finderListFragment = baymaxFinderListFragment.listFragment;
        if (finderListFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            finderListFragment = null;
        }
        finderListFragment.setWaitTimes(waitTimesEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$13(BaymaxFinderListFragment baymaxFinderListFragment, List list) {
        Intrinsics.checkNotNull(list);
        baymaxFinderListFragment.addCategoryView(CollectionsKt.toMutableList((Collection) list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$14(BaymaxFinderListFragment baymaxFinderListFragment, FacilityCategoryDTO facilityCategoryDTO) {
        baymaxFinderListFragment.setSelectedCategoryTab(facilityCategoryDTO.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$15(BaymaxFinderListFragment baymaxFinderListFragment, SchedulesEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baymaxFinderListFragment.schedulesEvent = it;
        FinderListFragment finderListFragment = baymaxFinderListFragment.listFragment;
        if (finderListFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            finderListFragment = null;
        }
        finderListFragment.setSchedules(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$16(BaymaxFinderListFragment baymaxFinderListFragment, FacilityUIManager.GroupedFacilityFacetQueryEvent groupedFacilityFacetQueryEvent) {
        if (baymaxFinderListFragment.listFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
        }
        if (groupedFacilityFacetQueryEvent.getPayload() != null) {
            FinderListFragment finderListFragment = baymaxFinderListFragment.listFragment;
            if (finderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                finderListFragment = null;
            }
            finderListFragment.setFacilityFacets(groupedFacilityFacetQueryEvent.getPayload());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$17(BaymaxFinderListFragment baymaxFinderListFragment, FacilityUIManager.GroupedListFacetQueryEvent groupedListFacetQueryEvent) {
        if (baymaxFinderListFragment.listFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
        }
        if (groupedListFacetQueryEvent.getPayload() != null) {
            FinderListFragment finderListFragment = baymaxFinderListFragment.listFragment;
            if (finderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                finderListFragment = null;
            }
            finderListFragment.setListFacets(groupedListFacetQueryEvent.getPayload());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$18(BaymaxFinderListFragment baymaxFinderListFragment, FacilityUIManager.GroupedDetailFacetQueryEvent groupedDetailFacetQueryEvent) {
        if (baymaxFinderListFragment.listFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
        }
        if (groupedDetailFacetQueryEvent.getPayload() != null) {
            FinderListFragment finderListFragment = baymaxFinderListFragment.listFragment;
            if (finderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                finderListFragment = null;
            }
            finderListFragment.setDetailFacets(groupedDetailFacetQueryEvent.getPayload());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$19(BaymaxFinderListFragment baymaxFinderListFragment, FacilityUIManager.GroupedFacilityTicketQueryEvent groupedFacilityTicketQueryEvent) {
        if (baymaxFinderListFragment.listFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
        }
        if (groupedFacilityTicketQueryEvent.getPayload() != null) {
            FinderListFragment finderListFragment = baymaxFinderListFragment.listFragment;
            if (finderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                finderListFragment = null;
            }
            finderListFragment.setFacilityTickets(groupedFacilityTicketQueryEvent.getPayload());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$20(BaymaxFinderListFragment baymaxFinderListFragment, FacilityUIManager.GroupedFacilityCouponQueryEvent groupedFacilityCouponQueryEvent) {
        if (baymaxFinderListFragment.listFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
        }
        if (groupedFacilityCouponQueryEvent.getPayload() != null) {
            FinderListFragment finderListFragment = baymaxFinderListFragment.listFragment;
            if (finderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                finderListFragment = null;
            }
            finderListFragment.setFacilityCoupons(groupedFacilityCouponQueryEvent.getPayload());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public static final Unit observeLiveData$lambda$21(BaymaxFinderListFragment baymaxFinderListFragment, Integer num) {
        String string;
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = null;
        if (num != null && num.intValue() == 3) {
            Context context = baymaxFinderListFragment.getContext();
            if (context != null) {
                string = context.getString(R.string.accessibility_finder_list_half_screen_content_description);
            } else {
                string = null;
            }
        } else if (num != null && num.intValue() == 4) {
            Context context2 = baymaxFinderListFragment.getContext();
            if (context2 != null) {
                string = context2.getString(R.string.accessibility_finder_list_full_screen_content_description);
            } else {
                string = null;
            }
        } else {
            string = "";
        }
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding2 = baymaxFinderListFragment.viewBinding;
        if (fragmentBaymaxFinderListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentBaymaxFinderListBinding = fragmentBaymaxFinderListBinding2;
        }
        AccessibilityUtil.setAccessibilityDelegate(fragmentBaymaxFinderListBinding.finderListDragLayout, string, Button.class.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$22(BaymaxFinderListFragment baymaxFinderListFragment, Pair pair) {
        baymaxFinderListFragment.showSearchTitleTipsView((String) pair.getFirst(), ((Boolean) pair.getSecond()).booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    private final void onFacilityCategorySelected(FacilityCategoryDTO category) {
        if (this.selectedFilterMap.get(this.selectedDummyType) != null) {
            this.selectedFilter = this.selectedFilterMap.get(this.selectedDummyType);
        } else if (this.selectedFilter != null) {
            this.selectedFilter = getCurrentFilter();
        }
        FinderListViewModel finderListViewModel = this.finderViewModel;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        finderListViewModel.onCategorySelected(this.selectedFilter, category);
        FacilityFilter facilityFilter = this.selectedFilter;
        setFilterSelectStatus(!(facilityFilter == null || (facilityFilter != null && facilityFilter.isEmpty())));
        sortBarEnableUIChange(true, false, false);
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_LIST_LOAD_TRACK, Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(category.getKey())), Maps.immutableEntry("screen_type", FinderAnalyticsConstants.INSTANCE.buildFinderCategory(category.getKey())), Maps.immutableEntry("page_name", "content/map"));
        }
        this.currentCategory = category;
        showWaitTimeSort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void popUpClickTrack(String ctaValue) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
            analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderCategory(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null)), Maps.immutableEntry("page_name", "content/map"), Maps.immutableEntry("popup_name", FinderAnalyticsConstants.FINDER_POP_NAME_TEXT), Maps.immutableEntry("popup_text", FinderAnalyticsConstants.FINDER_POP_TEXT), Maps.immutableEntry("cta_name", ctaValue), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_CATEGORY_CLICK_STATE, this.categoryState));
        }
    }

    private final void popUpViewTrack() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
            analyticsHelper.trackEvent("popup_view", Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderCategory(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null)), Maps.immutableEntry("page_name", "content/map"), Maps.immutableEntry("popup_name", FinderAnalyticsConstants.FINDER_POP_NAME_TEXT), Maps.immutableEntry("popup_text", FinderAnalyticsConstants.FINDER_POP_TEXT), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_CATEGORY_CLICK_STATE, this.categoryState));
        }
    }

    private final void refreshCategoryStatus() {
        FacilityCategoryAdapter facilityCategoryAdapter = this.adapter;
        if (facilityCategoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            facilityCategoryAdapter = null;
        }
        facilityCategoryAdapter.setModels(this.categoryList);
        setSelectedCategoryTab(this.selectedDummyType);
    }

    private final void setFacilities(List<? extends FinderItem> facilities) {
        if (facilities != null) {
            this.analyticsFacilities = facilities;
        }
        List<? extends FinderItem> list = facilities;
        if (list != null && !list.isEmpty()) {
            if (this.completeFilter || this.distanceSortOpen || this.waitTimeNormalSortOpen || this.waitTimeReversalSortOpen) {
                listOrderForSortOpenRefresh(facilities);
                return;
            } else {
                listOrderRefresh(facilities);
                return;
            }
        }
        FinderListViewModel finderListViewModel = this.finderViewModel;
        FinderListViewModel finderListViewModel2 = null;
        BaymaxFilterFragment baymaxFilterFragment = null;
        if (finderListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel = null;
        }
        finderListViewModel.getShowSearchTitleTipsText().setValue(new Pair("", Boolean.FALSE));
        FinderListViewModel finderListViewModel3 = this.finderViewModel;
        if (finderListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            finderListViewModel3 = null;
        }
        if (finderListViewModel3.getIsSearchMode()) {
            FinderListFragment finderListFragment = this.listFragment;
            if (finderListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                finderListFragment = null;
            }
            finderListFragment.setFacilities(CollectionsKt.emptyList());
        }
        if (this.countNum) {
            if (this.filterFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
            }
            BaymaxFilterFragment baymaxFilterFragment2 = this.filterFragment;
            if (baymaxFilterFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                baymaxFilterFragment2 = null;
            }
            if (baymaxFilterFragment2.isAdded()) {
                BaymaxFilterFragment baymaxFilterFragment3 = this.filterFragment;
                if (baymaxFilterFragment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                } else {
                    baymaxFilterFragment = baymaxFilterFragment3;
                }
                baymaxFilterFragment.setFilterResultCount(0);
                return;
            }
        }
        this.sortFacilities = new ArrayList();
        FinderListFragment finderListFragment2 = this.listFragment;
        if (finderListFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            finderListFragment2 = null;
        }
        FinderListViewModel finderListViewModel4 = this.finderViewModel;
        if (finderListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            finderListViewModel2 = finderListViewModel4;
        }
        finderListFragment2.clearFacilitiesWithNoPrompt(!finderListViewModel2.isFinderListMode());
        this.childContentType = ChildFinderListContents.OTHERS;
    }

    private final void setFilterSelectStatus(boolean isSelect) {
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = this.viewBinding;
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding2 = null;
        if (fragmentBaymaxFinderListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding = null;
        }
        fragmentBaymaxFinderListBinding.filterText.setTextColor(requireContext().getColor(isSelect ? com.disney.wdpro.support.R.color.shdr_mulan_gray : com.disney.wdpro.support.R.color.shdr_mulan_gray_sixty));
        TextView textView = fragmentBaymaxFinderListBinding.filterText;
        Context context = getContext();
        textView.setTypeface(isSelect ? DisneyFonts.getAvenirHeavyTypeface(context) : DisneyFonts.getAvenirRomanTypeface(context), isSelect ? 1 : 0);
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding3 = this.viewBinding;
        if (fragmentBaymaxFinderListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentBaymaxFinderListBinding2 = fragmentBaymaxFinderListBinding3;
        }
        fragmentBaymaxFinderListBinding2.filterIcon.setImageResource(isSelect ? R.drawable.filter_select : R.drawable.filter_default);
    }

    private final void setSelectedCategoryTab(String selectedCategoryKey) {
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding;
        Object next;
        if (this.categoryList.isEmpty() || selectedCategoryKey == null || selectedCategoryKey.length() == 0) {
            return;
        }
        Iterator<T> it = this.categoryList.iterator();
        do {
            fragmentBaymaxFinderListBinding = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals(((FacilityCategoryDTO) next).getKey(), selectedCategoryKey, true));
        FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) next;
        if (facilityCategoryDTO != null) {
            this.selectedDummyType = facilityCategoryDTO.getKey();
            this.currentCategory = facilityCategoryDTO;
            FacilityCategoryAdapter facilityCategoryAdapter = this.adapter;
            if (facilityCategoryAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                facilityCategoryAdapter = null;
            }
            this.categorySelectPosition = facilityCategoryAdapter.getData().indexOf(facilityCategoryDTO);
            FacilityCategoryAdapter facilityCategoryAdapter2 = this.adapter;
            if (facilityCategoryAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                facilityCategoryAdapter2 = null;
            }
            facilityCategoryAdapter2.setSelection(this.categorySelectPosition);
            FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding2 = this.viewBinding;
            if (fragmentBaymaxFinderListBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentBaymaxFinderListBinding = fragmentBaymaxFinderListBinding2;
            }
            fragmentBaymaxFinderListBinding.recyclerViewTypeSelect.smoothScrollToPosition(this.categorySelectPosition);
            checkNearByCategoryShow();
        }
    }

    private final void setWaitTimeFilterAccessibility(WaitTimeFilterStatus selectStatus) {
        String string;
        int i = WhenMappings.$EnumSwitchMapping$0[selectStatus.ordinal()];
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = null;
        if (i == 1) {
            Context context = getContext();
            String string2 = context != null ? context.getString(R.string.finder_wait_time_sort) : null;
            Context context2 = getContext();
            string = string2 + (context2 != null ? context2.getString(R.string.accessibility_finder_list_wait_time_filLter_positive_sequence) : null);
        } else if (i == 2) {
            Context context3 = getContext();
            String string3 = context3 != null ? context3.getString(R.string.finder_wait_time_sort) : null;
            Context context4 = getContext();
            string = string3 + (context4 != null ? context4.getString(R.string.accessibility_finder_list_wait_time_fillter_reverse_order) : null);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Context context5 = getContext();
            string = context5 != null ? context5.getString(R.string.finder_wait_time_sort) : null;
        }
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding2 = this.viewBinding;
        if (fragmentBaymaxFinderListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentBaymaxFinderListBinding = fragmentBaymaxFinderListBinding2;
        }
        AccessibilityUtil.setAccessibilityDelegate(fragmentBaymaxFinderListBinding.waitTimeSortText, string, Button.class.getName());
    }

    private final void showLocationPermissionDialog() {
        SpannableString spannableString = new SpannableString(Html.fromHtml(requireContext().getString(R.string.location_permission_des), 0));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new MulanBottomDialog.Builder(contextRequireContext).setMulanTitle(requireContext().getString(R.string.location_permission_title)).setMulanSpanMessage(spannableString).setCloseButtonVisibility(0).setMulanDynamicHeight(true).setMulanDialogDimAmount(0.6f).setPositiveButton(requireContext().getString(R.string.location_permission_positive)).setMulanButtonClickListener(new MulanBottomDialog.ClickButtonListener() { // from class: com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment.showLocationPermissionDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onCloseButtonClick() {
                BaymaxFinderListFragment.this.popUpClickTrack("later");
            }

            @Override // com.disney.wdpro.support.dialog.MulanBottomDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                Utils.goToSettingPage(BaymaxFinderListFragment.this.requireActivity());
                BaymaxFinderListFragment.this.popUpClickTrack("go_to_setting");
            }
        }).show();
        popUpViewTrack();
    }

    private final void showSearchTitleTipsView(String searchContent, int visibility) {
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = null;
        if (visibility == 0 && !TextUtils.isEmpty(searchContent)) {
            FinderListViewModel finderListViewModel = this.finderViewModel;
            if (finderListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderListViewModel = null;
            }
            if (!finderListViewModel.getIsShowSearchBackFillList()) {
                String string = getString(R.string.finder_list_search_content, searchContent);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, searchContent, 0, false, 6, (Object) null);
                spannableStringBuilder.setSpan(foregroundColorSpan, iIndexOf$default, searchContent.length() + iIndexOf$default, 18);
                FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding2 = this.viewBinding;
                if (fragmentBaymaxFinderListBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    fragmentBaymaxFinderListBinding2 = null;
                }
                fragmentBaymaxFinderListBinding2.titleTips.setText(spannableStringBuilder);
                FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding3 = this.viewBinding;
                if (fragmentBaymaxFinderListBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    fragmentBaymaxFinderListBinding = fragmentBaymaxFinderListBinding3;
                }
                fragmentBaymaxFinderListBinding.titleTips.setVisibility(0);
                return;
            }
        }
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding4 = this.viewBinding;
        if (fragmentBaymaxFinderListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentBaymaxFinderListBinding = fragmentBaymaxFinderListBinding4;
        }
        fragmentBaymaxFinderListBinding.titleTips.setVisibility(8);
    }

    private final void showWaitTimeSort() {
        CharSequence text;
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = this.viewBinding;
        if (fragmentBaymaxFinderListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding = null;
        }
        if (StringsKt.equals(this.selectedDummyType, FacilityConstantsKt.ATTRACTION, true)) {
            fragmentBaymaxFinderListBinding.waitTimeLayout.setVisibility(0);
            fragmentBaymaxFinderListBinding.waitTimeNormalSort.setImageDrawable(requireContext().getDrawable(R.drawable.waittime_default));
            ImageView imageView = fragmentBaymaxFinderListBinding.waitTimeReversalSort;
            imageView.setPivotX(imageView.getWidth() / 2.0f);
            ImageView imageView2 = fragmentBaymaxFinderListBinding.waitTimeReversalSort;
            imageView2.setPivotY(imageView2.getHeight() / 2.0f);
            fragmentBaymaxFinderListBinding.waitTimeReversalSort.setRotation(180.0f);
            fragmentBaymaxFinderListBinding.waitTimeReversalSort.setImageDrawable(requireContext().getDrawable(R.drawable.waittime_default));
        } else {
            fragmentBaymaxFinderListBinding.waitTimeLayout.setVisibility(8);
        }
        TextView textView = fragmentBaymaxFinderListBinding.defaultSortText;
        if (StringsKt.equals(this.selectedDummyType, FacilityConstantsKt.FAVOURITE, true)) {
            text = requireContext().getText(R.string.finder_favorite_sort);
        } else if (StringsKt.equals(this.selectedDummyType, FacilityConstantsKt.TODAY_PLAN, true)) {
            FinderConfiguration finderConfiguration = getAcpUtils().getFinderConfiguration();
            if (finderConfiguration == null || (text = finderConfiguration.getMapListRecommendFilterText()) == null) {
                text = "";
            }
        } else {
            text = requireContext().getText(R.string.finder_default_sort);
        }
        textView.setText(text);
        fragmentBaymaxFinderListBinding.filterLayout.setVisibility(StringsKt.equals(this.selectedDummyType, FacilityConstantsKt.TODAY_PLAN, true) ? 8 : 0);
    }

    private final void sortBarEnableUIChange(boolean defaultSelected, boolean distanceSelected, boolean waitTimeSelected) {
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = this.viewBinding;
        if (fragmentBaymaxFinderListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding = null;
        }
        if (defaultSelected) {
            fragmentBaymaxFinderListBinding.defaultSortText.setTextColor(requireContext().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray));
            fragmentBaymaxFinderListBinding.defaultSortText.setTypeface(DisneyFonts.getAvenirHeavyTypeface(getContext()), 1);
            fragmentBaymaxFinderListBinding.defaultSortText.setSelected(true);
        } else {
            fragmentBaymaxFinderListBinding.defaultSortText.setTextColor(requireContext().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_sixty));
            fragmentBaymaxFinderListBinding.defaultSortText.setTypeface(DisneyFonts.getAvenirRomanTypeface(getContext()), 0);
            fragmentBaymaxFinderListBinding.defaultSortText.setSelected(false);
        }
        if (distanceSelected) {
            fragmentBaymaxFinderListBinding.distanceSortText.setTextColor(requireContext().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray));
            fragmentBaymaxFinderListBinding.distanceSortText.setTypeface(DisneyFonts.getAvenirHeavyTypeface(getContext()), 1);
            fragmentBaymaxFinderListBinding.distanceSortText.setSelected(true);
        } else {
            fragmentBaymaxFinderListBinding.distanceSortText.setTextColor(requireContext().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_sixty));
            fragmentBaymaxFinderListBinding.distanceSortText.setTypeface(DisneyFonts.getAvenirRomanTypeface(getContext()), 0);
            fragmentBaymaxFinderListBinding.distanceSortText.setSelected(false);
        }
        if (waitTimeSelected) {
            fragmentBaymaxFinderListBinding.waitTimeSortText.setTextColor(requireContext().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray));
            fragmentBaymaxFinderListBinding.waitTimeSortText.setTypeface(DisneyFonts.getAvenirHeavyTypeface(getContext()), 1);
            fragmentBaymaxFinderListBinding.waitTimeSortText.setSelected(true);
        } else {
            fragmentBaymaxFinderListBinding.waitTimeSortText.setTextColor(requireContext().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_sixty));
            fragmentBaymaxFinderListBinding.waitTimeSortText.setTypeface(DisneyFonts.getAvenirRomanTypeface(getContext()), 0);
            fragmentBaymaxFinderListBinding.waitTimeSortText.setSelected(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackFilterResult() {
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> facets;
        FinderFacetItem finderFacetItem;
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        Map<FacetCategory.FacetCategoryTypes, Collection<FinderFacetItem>> mapAsMap = null;
        if (defaultContext != null) {
            List<? extends FinderItem> list = this.analyticsFacilities;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsFacilities");
                list = null;
            }
        }
        if (defaultContext != null) {
        }
        if (defaultContext != null) {
        }
        if (defaultContext != null) {
            FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
            FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
        }
        ArrayList<FinderFacetItem> arrayList = this.filterSelectedLocations;
        if (arrayList != null && !arrayList.isEmpty() && defaultContext != null) {
            ArrayList<FinderFacetItem> arrayList2 = this.filterSelectedLocations;
            String value = (arrayList2 == null || (finderFacetItem = arrayList2.get(0)) == null) ? null : finderFacetItem.getValue();
            Intrinsics.checkNotNull(value);
        }
        FacilityFilter facilityFilter = this.selectedFilter;
        if (facilityFilter != null) {
            if (facilityFilter != null && (facets = facilityFilter.getFacets()) != null) {
                mapAsMap = facets.asMap();
            }
            Intrinsics.checkNotNull(mapAsMap);
            for (Map.Entry<FacetCategory.FacetCategoryTypes, Collection<FinderFacetItem>> entry : mapAsMap.entrySet()) {
                FacetCategory.FacetCategoryTypes key = entry.getKey();
                Collection<FinderFacetItem> value2 = entry.getValue();
                ArrayList arrayList3 = new ArrayList();
                Iterator<FinderFacetItem> it = value2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().getValue());
                }
                if (key.equals(FacetCategory.FacetCategoryTypes.HEIGHT)) {
                    if (defaultContext != null) {
                        String lowerCase = key.toString().toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String str = FILTER_TRACK + lowerCase;
                        Object obj = arrayList3.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    }
                } else if (defaultContext != null) {
                    String lowerCase2 = key.toString().toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    String str2 = FILTER_TRACK + lowerCase2;
                    String strStrip = StringUtils.strip(arrayList3.toString(), "[]");
                    Intrinsics.checkNotNullExpressionValue(strStrip, "strip(...)");
                }
            }
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_FILTER_RESULT_TRACK_ACTION, defaultContext);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    private final void trackSearchResult(List<? extends FinderItem> filterOutPOIs) {
        String title;
        String strValueOf;
        SearchFacilityInfo searchInfo;
        List<? extends FinderItem> list = filterOutPOIs;
        FinderListViewModel finderListViewModel = null;
        if (list == null || list.isEmpty()) {
            title = "";
        } else {
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            SearchFinderItem searchFinderItem = finderUtils.getSearchFinderItem(filterOutPOIs.get(0));
            if (finderUtils.isAdHockFacilityCategory(searchFinderItem != null ? searchFinderItem.getSearchInfo() : null)) {
                title = (searchFinderItem == null || (searchInfo = searchFinderItem.getSearchInfo()) == null) ? null : searchInfo.getTitle();
            } else {
                title = "";
            }
        }
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", FinderAnalyticsConstants.FINDER_PROPERTY_VALUE_SEARCH_RESULT_LIST);
            FinderListViewModel finderListViewModel2 = this.finderViewModel;
            if (finderListViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderListViewModel2 = null;
            }
            if (finderListViewModel2.getIsShowSearchBackFillList()) {
                strValueOf = "0";
            } else {
                FinderListViewModel finderListViewModel3 = this.finderViewModel;
                if (finderListViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                    finderListViewModel3 = null;
                }
                strValueOf = String.valueOf(finderListViewModel3.getRequestListSize());
            }
            Map.Entry entryImmutableEntry2 = Maps.immutableEntry("search_results_number", strValueOf);
            FinderListViewModel finderListViewModel4 = this.finderViewModel;
            if (finderListViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                finderListViewModel4 = null;
            }
            Map.Entry entryImmutableEntry3 = Maps.immutableEntry("search_results_time", String.valueOf(finderListViewModel4.getSearchRequestTime()));
            FinderListViewModel finderListViewModel5 = this.finderViewModel;
            if (finderListViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            } else {
                finderListViewModel = finderListViewModel5;
            }
            analyticsHelper.trackEvent("search_result", entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("search_keyword", finderListViewModel.getSearchContent()), Maps.immutableEntry("insertion_name", title), Maps.immutableEntry("page_name", FinderAnalyticsConstants.FINDER_NAVI_CONTENT_FINDER_SEARCH_RESULT));
        }
    }

    public final void changeCategoryAndSortStatus(boolean show) {
        this.isCategorySortShow = show;
        FinderListFragment finderListFragment = this.listFragment;
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = null;
        if (finderListFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            finderListFragment = null;
        }
        finderListFragment.setIsNormalList(this.isCategorySortShow);
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding2 = this.viewBinding;
        if (fragmentBaymaxFinderListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentBaymaxFinderListBinding = fragmentBaymaxFinderListBinding2;
        }
        if (!show) {
            fragmentBaymaxFinderListBinding.recyclerViewTypeSelect.setVisibility(8);
            fragmentBaymaxFinderListBinding.filterOptionsContainer.setVisibility(8);
            fragmentBaymaxFinderListBinding.verticalDivider.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = fragmentBaymaxFinderListBinding.listContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).addRule(3, fragmentBaymaxFinderListBinding.titleTips.getId());
            return;
        }
        fragmentBaymaxFinderListBinding.recyclerViewTypeSelect.setVisibility(0);
        fragmentBaymaxFinderListBinding.filterOptionsContainer.setVisibility(0);
        fragmentBaymaxFinderListBinding.verticalDivider.setVisibility(0);
        ViewGroup.LayoutParams layoutParams2 = fragmentBaymaxFinderListBinding.listContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams2).addRule(3, fragmentBaymaxFinderListBinding.filterOptionsContainer.getId());
        refreshCategoryStatus();
    }

    public final void changeViewMask(boolean collapsed) {
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBinding = this.viewBinding;
        if (fragmentBaymaxFinderListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBinding = null;
        }
        if (!collapsed) {
            this.categoryState = FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE;
            fragmentBaymaxFinderListBinding.viewPlaceHolder.setVisibility(8);
            fragmentBaymaxFinderListBinding.titleTips.setPadding(0, 0, 0, 0);
            if (this.isCategorySortShow) {
                ViewGroup.LayoutParams layoutParams = fragmentBaymaxFinderListBinding.listContainer.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ((RelativeLayout.LayoutParams) layoutParams).addRule(3, fragmentBaymaxFinderListBinding.filterOptionsContainer.getId());
                return;
            } else {
                ViewGroup.LayoutParams layoutParams2 = fragmentBaymaxFinderListBinding.listContainer.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ((RelativeLayout.LayoutParams) layoutParams2).addRule(3, fragmentBaymaxFinderListBinding.titleTips.getId());
                return;
            }
        }
        this.categoryState = "map";
        if (this.isCategorySortShow) {
            fragmentBaymaxFinderListBinding.viewPlaceHolder.setVisibility(8);
            fragmentBaymaxFinderListBinding.titleTips.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams3 = fragmentBaymaxFinderListBinding.listContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams3).addRule(3, fragmentBaymaxFinderListBinding.filterOptionsContainer.getId());
            return;
        }
        fragmentBaymaxFinderListBinding.viewPlaceHolder.setVisibility(0);
        TextView textView = fragmentBaymaxFinderListBinding.titleTips;
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setPadding(0, densityUtils.dipToPx(contextRequireContext, 20.0f), 0, 0);
        ViewGroup.LayoutParams layoutParams4 = fragmentBaymaxFinderListBinding.listContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams4).addRule(3, fragmentBaymaxFinderListBinding.viewPlaceHolder.getId());
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    public final FacilityFilter getCurrentFilter() {
        ImmutableMultimap immutableMultimapCopyOf;
        HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map = this.selectedFacilityFacets;
        Intrinsics.checkNotNull(map);
        if (map.get(this.selectedDummyType) == null) {
            ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
            Intrinsics.checkNotNullExpressionValue(arrayListMultimapCreate, "create(...)");
            HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map2 = this.selectedFacilityFacets;
            Intrinsics.checkNotNull(map2);
            String str = this.selectedDummyType;
            Intrinsics.checkNotNull(str);
            map2.put(str, arrayListMultimapCreate);
        }
        HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map3 = this.selectedFacilityFacets;
        Intrinsics.checkNotNull(map3);
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> multimap = map3.get(this.selectedDummyType);
        Intrinsics.checkNotNull(multimap);
        FacetCategory.FacetCategoryTypes facetCategoryTypes = FacetCategory.FacetCategoryTypes.LOCATION;
        multimap.removeAll(facetCategoryTypes);
        HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map4 = this.selectedFacilityFacets;
        Intrinsics.checkNotNull(map4);
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> multimap2 = map4.get(this.selectedDummyType);
        Intrinsics.checkNotNull(multimap2);
        multimap2.putAll(facetCategoryTypes, this.filterSelectedLocations);
        HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map5 = this.selectedFacilityFacets;
        Intrinsics.checkNotNull(map5);
        if (map5.get(this.selectedDummyType) == null) {
            immutableMultimapCopyOf = ImmutableMultimap.of();
            Intrinsics.checkNotNull(immutableMultimapCopyOf);
        } else {
            HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map6 = this.selectedFacilityFacets;
            Intrinsics.checkNotNull(map6);
            immutableMultimapCopyOf = ImmutableMultimap.copyOf(map6.get(this.selectedDummyType));
            Intrinsics.checkNotNullExpressionValue(immutableMultimapCopyOf, "copyOf(...)");
        }
        FilterFacets filterFacets = new FilterFacets(immutableMultimapCopyOf, CollectionsKt.emptyList());
        FacilityFilter facilityFilterBuild = new FacilityFilter.Builder(requireContext()).inLocations(filterFacets.getLocationIds()).withFacets(filterFacets.getFilterFacets()).withLocationNames(filterFacets.getLocationNames()).build();
        Intrinsics.checkNotNullExpressionValue(facilityFilterBuild, "build(...)");
        return facilityFilterBuild;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityConfig getFacilityConfig() {
        FacilityConfig facilityConfig = this.facilityConfig;
        if (facilityConfig != null) {
            return facilityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConfig");
        return null;
    }

    public final FacilityUIManager getFacilityManager() {
        FacilityUIManager facilityUIManager = this.facilityManager;
        if (facilityUIManager != null) {
            return facilityUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public final FacilityTypeContainer getFacilityTypeContainer() {
        FacilityTypeContainer facilityTypeContainer = this.facilityTypeContainer;
        if (facilityTypeContainer != null) {
            return facilityTypeContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityTypeContainer");
        return null;
    }

    public final ArrayList<FinderFacetItem> getFilterSelectedLocations() {
        return this.filterSelectedLocations;
    }

    public final FinderListAdapter getFinderListAdapter() {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            return finderListAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderListAdapter");
        return null;
    }

    public final String getSelectedDummyType() {
        return this.selectedDummyType;
    }

    public final HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> getSelectedFacilityFacets() {
        return this.selectedFacilityFacets;
    }

    public final FacilityFilter getSelectedFilter() {
        return this.selectedFilter;
    }

    public final HashMap<String, FacilityFilter> getSelectedFilterMap() {
        return this.selectedFilterMap;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment.FilterActionsListener
    public void onApplyFilter(FacilityFilter filter, List<? extends FinderFacetItem> selectedLocations, HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> selectedFacilityFacets) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(selectedLocations, "selectedLocations");
        this.countNum = false;
        this.completeFilter = true;
        if (this.filterFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
        }
        BaymaxFilterFragment baymaxFilterFragment = this.filterFragment;
        if (baymaxFilterFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
            baymaxFilterFragment = null;
        }
        baymaxFilterFragment.dismiss();
        if (filter.isEmpty()) {
            setFilterSelectStatus(false);
            FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
            if (facilityCategoryDTO != null) {
                FinderListViewModel finderListViewModel = this.finderViewModel;
                if (finderListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                    finderListViewModel = null;
                }
                finderListViewModel.onCategorySelected(null, facilityCategoryDTO);
            }
            this.selectedFilter = null;
        } else {
            setFilterSelectStatus(true);
            FacilityType facilityType = getFacilityConfig().getAllFacilityTypes().get(0);
            Intrinsics.checkNotNullExpressionValue(facilityType, "get(...)");
            handelFilterData(filter, facilityType, this.currentCategory, false);
        }
        if (this.isClearFilter) {
            this.completeFilter = false;
            this.selectedFilter = null;
            ArrayList<FinderFacetItem> arrayList = this.filterSelectedLocations;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.filterSelectedLocations = null;
            this.selectedFilterMap.clear();
        } else {
            this.selectedFilter = filter;
            HashMap<String, FacilityFilter> map = this.selectedFilterMap;
            String str = this.selectedDummyType;
            Intrinsics.checkNotNull(str);
            map.put(str, filter);
        }
        this.filterSelectedLocations = (ArrayList) selectedLocations;
        this.selectedFacilityFacets = selectedFacilityFacets;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass2(null), 3, null);
    }

    @Override // com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment.FilterActionsListener
    public void onApplyLiveFilter(FacilityFilter filter, HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> liveSelectFacilityFacets, boolean isFirstTimeCount) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.countNum = true;
        if (!isFirstTimeCount || this.selectedFilterMap.get(this.selectedDummyType) == null) {
            FacilityType facilityType = getFacilityConfig().getAllFacilityTypes().get(0);
            Intrinsics.checkNotNullExpressionValue(facilityType, "get(...)");
            handelFilterData(filter, facilityType, this.currentCategory, true);
        } else {
            FacilityFilter facilityFilter = this.selectedFilterMap.get(this.selectedDummyType);
            Intrinsics.checkNotNull(facilityFilter);
            FacilityType facilityType2 = getFacilityConfig().getAllFacilityTypes().get(0);
            Intrinsics.checkNotNullExpressionValue(facilityType2, "get(...)");
            handelFilterData(facilityFilter, facilityType2, this.currentCategory, true);
        }
        this.selectedFacilityFacets = liveSelectFacilityFacets;
        this.isClearFilter = false;
    }

    @Override // com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment.FilterActionsListener
    public void onClearFilter() {
        this.countNum = false;
        if (this.filterFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
        }
        BaymaxFilterFragment baymaxFilterFragment = this.filterFragment;
        if (baymaxFilterFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
            baymaxFilterFragment = null;
        }
        baymaxFilterFragment.setFilterResultCount(0);
        this.isClearFilter = true;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) application).getFacilityUiComponent().inject(this);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(VIEWMODEL) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.facilityui.viewmodels.FinderListViewModel>");
        this.finderViewModel = (FinderListViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get((Class) serializable);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentBaymaxFinderListBinding fragmentBaymaxFinderListBindingInflate = FragmentBaymaxFinderListBinding.inflate(inflater);
        this.viewBinding = fragmentBaymaxFinderListBindingInflate;
        if (fragmentBaymaxFinderListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBaymaxFinderListBindingInflate = null;
        }
        FrameLayout root = fragmentBaymaxFinderListBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment.FilterActionsListener
    public void onShouldDismissFilter() {
        this.countNum = false;
        if (this.filterFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
        }
        BaymaxFilterFragment baymaxFilterFragment = this.filterFragment;
        if (baymaxFilterFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
            baymaxFilterFragment = null;
        }
        baymaxFilterFragment.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View viewCreated, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(viewCreated, "viewCreated");
        super.onViewCreated(viewCreated, savedInstanceState);
        initializeUIComponents();
        initCategoryTabAdapter();
        observeLiveData();
        initViewAccessibility();
    }

    public final void refreshDistanceInfo() {
        if (this.currentCategory == null) {
            return;
        }
        FinderListFragment finderListFragment = this.listFragment;
        if (finderListFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            finderListFragment = null;
        }
        finderListFragment.finderListNotify();
    }

    public final void reloadListAndPin() {
        FacilityCategoryDTO facilityCategoryDTO = this.currentCategory;
        if (facilityCategoryDTO == null) {
            return;
        }
        Intrinsics.checkNotNull(facilityCategoryDTO);
        onFacilityCategorySelected(facilityCategoryDTO);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setFacilityConfig(FacilityConfig facilityConfig) {
        Intrinsics.checkNotNullParameter(facilityConfig, "<set-?>");
        this.facilityConfig = facilityConfig;
    }

    public final void setFacilityManager(FacilityUIManager facilityUIManager) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "<set-?>");
        this.facilityManager = facilityUIManager;
    }

    public final void setFacilityTypeContainer(FacilityTypeContainer facilityTypeContainer) {
        Intrinsics.checkNotNullParameter(facilityTypeContainer, "<set-?>");
        this.facilityTypeContainer = facilityTypeContainer;
    }

    public final void setFilterSelectedLocations(ArrayList<FinderFacetItem> arrayList) {
        this.filterSelectedLocations = arrayList;
    }

    public final void setFinderListAdapter(FinderListAdapter finderListAdapter) {
        Intrinsics.checkNotNullParameter(finderListAdapter, "<set-?>");
        this.finderListAdapter = finderListAdapter;
    }

    public final void setSelectedDummyType(String str) {
        this.selectedDummyType = str;
    }

    public final void setSelectedFacilityFacets(HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map) {
        this.selectedFacilityFacets = map;
    }

    public final void setSelectedFilter(FacilityFilter facilityFilter) {
        this.selectedFilter = facilityFilter;
    }

    public final void setSelectedFilterMap(HashMap<String, FacilityFilter> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.selectedFilterMap = map;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
