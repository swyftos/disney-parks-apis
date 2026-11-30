package com.disney.wdpro.facilityui.viewmodels;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.commons.livedata.LiveDataFuture;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.commons.livedata.TransformationsKt;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.manager.FacilitySearchManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.FavoriteManager;
import com.disney.wdpro.facilityui.manager.MyPlanManager;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.facilityui.model.FacilitySearchBean;
import com.disney.wdpro.facilityui.model.FacilitySearchHotWordResponse;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FavoriteList;
import com.disney.wdpro.facilityui.model.FavoriteResult;
import com.disney.wdpro.facilityui.model.FilterState;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.FinderMapType;
import com.disney.wdpro.facilityui.model.MapState;
import com.disney.wdpro.facilityui.model.PinStackDialogData;
import com.disney.wdpro.facilityui.model.Property;
import com.disney.wdpro.facilityui.model.SearchFacilityInfo;
import com.disney.wdpro.facilityui.model.SearchFinderItem;
import com.disney.wdpro.facilityui.model.SearchState;
import com.disney.wdpro.facilityui.model.TodayPlan;
import com.disney.wdpro.facilityui.model.TodayPlanResponse;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.WaitTimesUpdateTask;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FinderCategoryConfig;
import com.google.common.base.Function;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimaps;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¦\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u0001B}\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\u0096\u0001\u001a\u00020b2\u0007\u0010\u0097\u0001\u001a\u00020>2\u0007\u0010\u0098\u0001\u001a\u00020<2\u0007\u0010\u0099\u0001\u001a\u00020`2\u0007\u0010\u009a\u0001\u001a\u00020@H\u0016J\u0017\u0010\u009b\u0001\u001a\u00020b2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020`0_H\u0002J\t\u0010\u009c\u0001\u001a\u00020@H\u0002J\u0007\u0010\u009e\u0001\u001a\u00020bJ\u0007\u0010\u009f\u0001\u001a\u00020bJ&\u0010 \u0001\u001a\u00020b2\u000b\b\u0002\u0010¡\u0001\u001a\u0004\u0018\u00010(2\u0007\u0010¢\u0001\u001a\u0002092\u0007\u0010\u0099\u0001\u001a\u00020(J\u0013\u0010£\u0001\u001a\u00020b2\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0007J\u0013\u0010¦\u0001\u001a\u00020b2\b\u0010¤\u0001\u001a\u00030§\u0001H\u0007J\u0013\u0010¨\u0001\u001a\u00020b2\b\u0010¤\u0001\u001a\u00030\u0086\u0001H\u0007J\u0013\u0010©\u0001\u001a\u00020b2\b\u0010¤\u0001\u001a\u00030\u0088\u0001H\u0017J\u0015\u0010ª\u0001\u001a\u00020b2\n\u0010¤\u0001\u001a\u0005\u0018\u00010«\u0001H\u0007J\u0015\u0010¬\u0001\u001a\u00020b2\n\u0010¤\u0001\u001a\u0005\u0018\u00010\u00ad\u0001H\u0007J\u0015\u0010®\u0001\u001a\u00020b2\n\u0010¤\u0001\u001a\u0005\u0018\u00010¯\u0001H\u0007J\u0015\u0010°\u0001\u001a\u00020b2\n\u0010¤\u0001\u001a\u0005\u0018\u00010±\u0001H\u0007J\u0015\u0010²\u0001\u001a\u00020b2\n\u0010¤\u0001\u001a\u0005\u0018\u00010³\u0001H\u0007J\u0015\u0010´\u0001\u001a\u00020b2\n\u0010¤\u0001\u001a\u0005\u0018\u00010µ\u0001H\u0007J\u0013\u0010¶\u0001\u001a\u00020b2\b\u0010¤\u0001\u001a\u00030·\u0001H\u0007J\u0015\u0010¸\u0001\u001a\u00020b2\n\u0010¤\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0007J\u0013\u0010º\u0001\u001a\u00020b2\b\u0010¤\u0001\u001a\u00030»\u0001H\u0007J\u0015\u0010¼\u0001\u001a\u00020b2\n\u0010½\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0007J\u0015\u0010¿\u0001\u001a\u00020b2\n\u0010À\u0001\u001a\u0005\u0018\u00010Á\u0001H\u0007J\u0013\u0010Â\u0001\u001a\u00020b2\b\u0010Ã\u0001\u001a\u00030Ä\u0001H\u0007J\u0013\u0010Å\u0001\u001a\u00020b2\b\u0010Æ\u0001\u001a\u00030Ç\u0001H\u0007J\t\u0010È\u0001\u001a\u00020bH\u0002J\r\u0010f\u001a\t\u0012\u0004\u0012\u00020U0\u0093\u0001J\r\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020@0^J\r\u0010d\u001a\t\u0012\u0004\u0012\u00020@0\u0093\u0001J\r\u0010e\u001a\t\u0012\u0004\u0012\u00020U0\u0093\u0001J\u001c\u0010\u0080\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u00020)0\u0081\u00010\u0093\u0001J \u0010\u0083\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0_\u0012\u0004\u0012\u00020@0o0\u0093\u0001J0\u0010\u0084\u0001\u001a+\u0012&\u0012$\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010'0o0\u0093\u0001J\u000f\u0010\u0085\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0093\u0001J\u000f\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0093\u0001J\u001a\u0010\u0089\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020,0+0\u0093\u0001J\u000f\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u0093\u0001J\u000e\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u00020@0\u0093\u0001J\r\u0010z\u001a\t\u0012\u0004\u0012\u00020b0\u0093\u0001J\r\u0010{\u001a\t\u0012\u0004\u0012\u00020b0\u0093\u0001J\r\u0010|\u001a\t\u0012\u0004\u0012\u00020b0\u0093\u0001J\r\u0010}\u001a\t\u0012\u0004\u0012\u00020b0\u0093\u0001J\r\u0010~\u001a\t\u0012\u0004\u0012\u00020b0\u0093\u0001J\u001b\u0010p\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020U0o0\u0093\u0001H\u0016J\u000f\u0010q\u001a\t\u0012\u0004\u0012\u00020`0\u0093\u0001H\u0016J\u000f\u0010v\u001a\t\u0012\u0004\u0012\u00020b0\u0093\u0001H\u0016J\u0015\u0010]\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0_0\u0093\u0001H\u0016J\u0010\u0010Ë\u0001\u001a\u00020b2\u0007\u0010Ì\u0001\u001a\u00020@J\u0007\u0010Í\u0001\u001a\u00020bJ\u0010\u0010Ð\u0001\u001a\u00020b2\u0007\u0010Ñ\u0001\u001a\u00020UJ\u0010\u0010Ò\u0001\u001a\u00020b2\u0007\u0010Ñ\u0001\u001a\u00020UJ\u0007\u0010Ó\u0001\u001a\u00020bJ\u0016\u0010Ô\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0_0\u0093\u0001H\u0016J\u0011\u0010Õ\u0001\u001a\u00020b2\b\u0010 \u001a\u0004\u0018\u00010!J\u0007\u0010Ö\u0001\u001a\u00020bJ \u0010×\u0001\u001a\u00020b2\u0006\u0010D\u001a\u00020@2\r\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020)0_H\u0002J\u0018\u0010Ù\u0001\u001a\u00020b2\r\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020)0_H\u0002J\u0018\u0010Ú\u0001\u001a\u00020b2\r\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020)0_H\u0002J-\u0010Û\u0001\u001a\u00020b2\r\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020)0_2\u0013\u0010Ý\u0001\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0+H\u0002J\u0010\u0010Þ\u0001\u001a\u00020b2\u0007\u0010ß\u0001\u001a\u00020UJ \u0010à\u0001\u001a\u00020b2\u0015\u0010á\u0001\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020,\u0018\u00010+H\u0016J\u000f\u0010\u007f\u001a\t\u0012\u0004\u0012\u00020@0\u0093\u0001H\u0016J\u0012\u0010â\u0001\u001a\u00020b2\u0007\u0010\u0099\u0001\u001a\u00020`H\u0002J\u001d\u0010ã\u0001\u001a\u00020b2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010>2\u0007\u0010\u0099\u0001\u001a\u00020`H\u0002J\t\u0010ä\u0001\u001a\u00020bH\u0016J\t\u0010å\u0001\u001a\u00020bH\u0016J\t\u0010æ\u0001\u001a\u00020@H\u0016J\t\u0010ç\u0001\u001a\u00020@H\u0016J\t\u0010è\u0001\u001a\u00020@H\u0016J\u001b\u0010é\u0001\u001a\u00020b2\u0007\u0010ê\u0001\u001a\u00020)2\u0007\u0010ë\u0001\u001a\u00020UH\u0016J\u001d\u0010ì\u0001\u001a\u00020b2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010>2\u0007\u0010\u0099\u0001\u001a\u00020`H\u0016J\u0007\u0010í\u0001\u001a\u00020bJ\u0007\u0010î\u0001\u001a\u00020bJ\u0007\u0010ï\u0001\u001a\u00020bJ\u0007\u0010ð\u0001\u001a\u00020bJ\u0007\u0010ñ\u0001\u001a\u00020bJ\u0007\u0010ò\u0001\u001a\u00020@J\t\u0010ó\u0001\u001a\u00020bH\u0002J\t\u0010ô\u0001\u001a\u00020bH\u0014J\u0011\u0010õ\u0001\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0003\u0010ö\u0001J\u0011\u0010÷\u0001\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0003\u0010ö\u0001J\n\u0010ø\u0001\u001a\u00030ù\u0001H\u0016J\t\u0010ú\u0001\u001a\u00020(H\u0016J\u0012\u0010û\u0001\u001a\u00020b2\u0007\u0010ü\u0001\u001a\u00020UH\u0016J\t\u0010ý\u0001\u001a\u00020UH\u0016J\u0007\u0010þ\u0001\u001a\u00020bJ\u0007\u0010ÿ\u0001\u001a\u00020bJ\u0010\u0010\u0080\u0002\u001a\u00020b2\u0007\u0010\u0081\u0002\u001a\u00020(J\u0007\u0010\u0082\u0002\u001a\u00020bJ\u0018\u0010\u0083\u0002\u001a\u00020)2\r\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020)0_H\u0002J\u001a\u0010\u0084\u0002\u001a\u00020b2\u000f\u0010\u0085\u0002\u001a\n\u0012\u0004\u0012\u00020`\u0018\u00010_H\u0002J\u001f\u0010\u0086\u0002\u001a\b\u0012\u0004\u0012\u00020`0_2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020`\u0018\u00010_H\u0002J\u001e\u0010\u0087\u0002\u001a\b\u0012\u0004\u0012\u00020`0_2\r\u0010\u0088\u0002\u001a\b\u0012\u0004\u0012\u00020`0_H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010*\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020,\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010-\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020,\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010.\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020,\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010/\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u000200\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00101\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00102\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010?\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010AR\u0014\u0010B\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010AR\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010AR\u000e\u0010D\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010E\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010A\"\u0004\bF\u0010GR\u001a\u0010H\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010A\"\u0004\bI\u0010GR\u001a\u0010J\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010A\"\u0004\bK\u0010GR\u001a\u0010L\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010A\"\u0004\bM\u0010GR\u001a\u0010N\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010A\"\u0004\bO\u0010GR\u001a\u0010P\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010A\"\u0004\bQ\u0010GR\u000e\u0010R\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020XX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0_0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020b0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010c\u001a\b\u0012\u0004\u0012\u00020b0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020@0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010e\u001a\b\u0012\u0004\u0012\u00020U0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010f\u001a\b\u0012\u0004\u0012\u00020U0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010g\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0_0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0_0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020@0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010k\u001a\b\u0012\u0004\u0012\u00020`0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010l\u001a\b\u0012\u0004\u0012\u00020@0^X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010m\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020>0o0nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010p\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020U0o0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020`0n¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR2\u0010t\u001a&\u0012\"\u0012 \u0012\n\u0012\b\u0012\u0004\u0012\u00020)0_\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0+0o0nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010u\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020,0+0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010v\u001a\b\u0012\u0004\u0012\u00020b0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010w\u001a\b\u0012\u0004\u0012\u00020x0nX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010y\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010'0o0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010z\u001a\b\u0012\u0004\u0012\u00020b0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010{\u001a\b\u0012\u0004\u0012\u00020b0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010|\u001a\b\u0012\u0004\u0012\u00020b0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010}\u001a\b\u0012\u0004\u0012\u00020b0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010~\u001a\b\u0012\u0004\u0012\u00020b0nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020@0^X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0080\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u00020)0\u0081\u00010hX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0083\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0_\u0012\u0004\u0012\u00020@0o0hX\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010\u0084\u0001\u001a*\u0012&\u0012$\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010'0o0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010^X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0089\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020,0+0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020>0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010^X\u0082\u0004¢\u0006\u0002\n\u0000R8\u0010\u008d\u0001\u001a+\u0012'\u0012%\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000f\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010\u008e\u00010o0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020@0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0090\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0091\u00010_0^X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0092\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0091\u00010_0\u0093\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u000f\u0010\u009d\u0001\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0001\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0001\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0089\u0002"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/FinderViewModel;", "Lcom/disney/wdpro/facilityui/viewmodels/FinderListViewModel;", "context", "Landroid/content/Context;", "bus", "Lcom/squareup/otto/StickyEventBus;", "facilityManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "favoriteManager", "Lcom/disney/wdpro/facilityui/manager/FavoriteManager;", "myPlanManager", "Lcom/disney/wdpro/facilityui/manager/MyPlanManager;", "properties", "", "Lcom/disney/wdpro/facilityui/model/Property;", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "waitTimesUpdateTaskLazy", "Ldagger/Lazy;", "Lcom/disney/wdpro/facilityui/util/WaitTimesUpdateTask;", "facilitySearchManager", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/facilityui/manager/FavoriteManager;Lcom/disney/wdpro/facilityui/manager/MyPlanManager;Ljava/util/List;Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;Ldagger/Lazy;Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;)V", "selectedItem", "Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "getSelectedItem", "()Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "setSelectedItem", "(Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;)V", FinderInfoWindowDialogFragment.ANCESTORS, "Lcom/google/common/collect/ImmutableMap;", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "facilityFacetsMap", "Lcom/google/common/collect/ArrayListMultimap;", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "listFacetsMap", "detailFacetsMap", "facilityTicketsMap", "Lcom/disney/wdpro/facility/model/RelatedTickets;", "facilityCouponsMap", "selectedFacilities", "currentSearchState", "Lcom/disney/wdpro/facilityui/model/SearchState;", "currentMapState", "Lcom/disney/wdpro/facilityui/model/MapState;", "deepLinkLocation", "deepLinkMapType", "Lcom/disney/wdpro/facilityui/model/FinderMapType;", "deepLinkCategory", "selectedFacilityType", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "currentFilter", "Lcom/disney/wdpro/facilityui/model/FacilityFilter;", "isSelectMyFavouriteCategory", "", "()Z", "isSelectTodayPlanTab", "isSelectNearbyTab", "isShowSearchBackFillList", "isList", "setList", "(Z)V", "isFilter", "setFilter", "isFinderList", "setFinderList", "isSearchMode", "setSearchMode", "isCountNum", "setCountNum", "isFromDCSMap", "setFromDCSMap", "hasFavoriteCategory", "hasTodayPlanCategory", "requestListSize", "", "searchContent", "beforeRequestSearchTime", "", "handler", "Landroid/os/Handler;", "displayListLoaderRunnable", "Ljava/lang/Runnable;", "categories", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "triggerOnCreate", "", "triggerOnResume", "locateMeClicked", "mapBottomCardHeight", "bottomFilterSheetState", "facilityList", "Landroidx/lifecycle/MediatorLiveData;", "facilityListForList", "showCategorySelector", "currentCategory", "guestOnProperty", "infoWindowSelected", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "Lkotlin/Pair;", "facilitySelected", "categorySelected", "getCategorySelected", "()Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "guestServices", "facets", "scrollToTopForList", "showFilterState", "Lcom/disney/wdpro/facilityui/model/FilterState;", "timeTravelNeeded", "mapStatusChanged", "mapOnClickEvent", "trackPageViewEvent", "distanceRefreshEvent", "mapPhysicalBackClickEvent", "showListLoader", "groupedFacilities", "Lcom/google/common/collect/ImmutableListMultimap;", "Lcom/disney/wdpro/commons/utils/LatitudeLongitude;", "boundsData", "clusterData", "waitTimeData", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "scheduleData", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "facetsData", "facilityFilter", "pinStackDialogData", "Lcom/disney/wdpro/facilityui/model/PinStackDialogData;", "guestServiceData", "", "locateMeShowStatus", "_searchHotWordBean", "Lcom/disney/wdpro/facilityui/model/SearchHotWordBean;", "searchHotWordBean", "Landroidx/lifecycle/LiveData;", "getSearchHotWordBean", "()Landroidx/lifecycle/LiveData;", "getFilterData", MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME, "facilityType", "category", "isCountingNum", "setDefaultCategory", "shouldCenterPins", "isRegistered", "resume", "pause", "showFinderCategoryFromDeepLink", "locationId", "mapType", "onFacilityQuery", "event", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$FacilityQueryEvent;", "onGuestServicePOIsExceptFacilityQuery", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GuestServicePOIQueryEvent;", "onWaitTimesEvent", "onSchedulesUpdate", "onGroupedFacilityFacet", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityFacetQueryEvent;", "onGroupedListFacet", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedListFacetQueryEvent;", "onGroupedDetailFacet", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedDetailFacetQueryEvent;", "onGroupedFacilityTicket", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityTicketQueryEvent;", "onGroupedFacilityCoupon", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityCouponQueryEvent;", "onTodayPlanEvent", "Lcom/disney/wdpro/facilityui/manager/MyPlanManager$ToDayPlanEvent;", "onTodayPlanFacilityQueryEvent", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$TodayPlanFacilityQueryEvent;", "onFavoriteListQuery", "Lcom/disney/wdpro/facilityui/manager/FavoriteManager$FavoriteInfoEvent;", "onFavoriteFacilityQueryEvent", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$FavoriteFacilityQueryEvent;", "onFavoriteListRefreshEvent", "favoriteRefreshEvent", "Lcom/disney/wdpro/facilityui/manager/FavoriteManager$FinderListFavoriteRefreshEvent;", "onFacilitySearchHotWordResponseEvent", "searchHotWordResponseEvent", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchHotWordResponseEvent;", "onFacilitySearchListResponseEvent", "searchListResponseEvent", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchListResponseEvent;", "onSearchFacilityQueryEvent", "searchFacilityQueryEvent", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$SearchFacilityQueryEvent;", "clearFacilityListAndMap", "getLocateMeShowStatus", "isGuestOnProperty", "setGuestOnProperty", "isOnProperty", "onLocateMeClicked", "previousListExpandedState", "previousFilterExpandedState", "onBottomListSheetStateChanged", "state", "onBottomFilterSheetStateChanged", "onOutsideOfCollapseListClicked", "getFacilitiesForList", "onFinderClusterItemSelected", "onInfoWindowSelected", "reloadFacilityList", "facilities", "initFacilityListForMapView", "initFacilityListForList", "reloadGuestServicePOIsExceptFacilityList", "guestServiceList", "pointsOfInterestMap", "onMapBottomCardHeight", "cardHeight", "setFacilityFacets", FinderInfoWindowDialogFragment.FACILITY_FACETS, "setCurrentSelectCategory", "selectCategory", "selectFilter", "changeListState", "isFinderSearchMode", "isFinderSearchBackFillMode", "isFinderListMode", "onFacilitySelected", "finderItem", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onCategorySelected", "changedMapStatus", "mapOnClickListener", "distanceRefreshListener", "mapPhysicalBackClickListener", "selectList", "shouldShowPinStackDialog", "clearListeners", "onCleared", "isListFullExpanded", "()Ljava/lang/Boolean;", "isFilterFullExpanded", "getSearchRequestTime", "", "getSearchContent", "setRequestListSize", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "getRequestListSize", "showPinStackDialog", "recoverPinStackDialog", "searchData", "query", "quireSearchHotWord", "findNearestFacility", "initCategories", "facilityCategoryList", "buildAllCategory", "getVisibleCategories", "allCategories", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class FinderViewModel extends FinderListViewModel {
    private final MutableLiveData _searchHotWordBean;
    private final ACPUtils acpUtils;
    private final AnalyticsHelper analyticsHelper;
    private ImmutableMap<String, FinderItem> ancestors;
    private final AuthenticationManager authenticationManager;
    private long beforeRequestSearchTime;
    private final MutableLiveData bottomFilterSheetState;
    private final MediatorLiveData boundsData;
    private final StickyEventBus bus;
    private final MutableLiveData categories;
    private final SingleLiveEvent<FacilityCategoryDTO> categorySelected;
    private final MutableLiveData clusterData;
    private final Context context;
    private final MutableLiveData currentCategory;
    private FacilityFilter currentFilter;
    private MapState currentMapState;
    private SearchState currentSearchState;
    private String deepLinkCategory;
    private String deepLinkLocation;
    private FinderMapType deepLinkMapType;
    private ArrayListMultimap<String, FacilityFacet> detailFacetsMap;
    private final Runnable displayListLoaderRunnable;
    private final SingleLiveEvent<Unit> distanceRefreshEvent;
    private final SingleLiveEvent<ArrayListMultimap<String, FacilityFacet>> facets;
    private final MutableLiveData facetsData;
    private final FacilityConfig facilityConfig;
    private ArrayListMultimap<String, String> facilityCouponsMap;
    private ArrayListMultimap<String, FacilityFacet> facilityFacetsMap;
    private final MutableLiveData facilityFilter;
    private final MediatorLiveData facilityList;
    private final MediatorLiveData facilityListForList;
    private final FacilityUIManager facilityManager;
    private final FacilitySearchManager facilitySearchManager;
    private final SingleLiveEvent<Pair> facilitySelected;
    private ArrayListMultimap<String, RelatedTickets> facilityTicketsMap;
    private final FavoriteManager favoriteManager;
    private final MediatorLiveData groupedFacilities;
    private final MutableLiveData guestOnProperty;
    private final MutableLiveData guestServiceData;
    private final SingleLiveEvent<Pair> guestServices;
    private final Handler handler;
    private boolean hasFavoriteCategory;
    private boolean hasTodayPlanCategory;
    private final SingleLiveEvent<Pair> infoWindowSelected;
    private boolean isCountNum;
    private boolean isFilter;
    private boolean isFinderList;
    private boolean isFromDCSMap;
    private boolean isList;
    private boolean isRegistered;
    private boolean isSearchMode;
    private boolean isShowSearchBackFillList;
    private ArrayListMultimap<String, FacilityFacet> listFacetsMap;
    private final MutableLiveData locateMeClicked;
    private final MutableLiveData locateMeShowStatus;
    private final MutableLiveData mapBottomCardHeight;
    private final SingleLiveEvent<Unit> mapOnClickEvent;
    private final SingleLiveEvent<Unit> mapPhysicalBackClickEvent;
    private final SingleLiveEvent<Unit> mapStatusChanged;
    private final MyPlanManager myPlanManager;
    private final MutableLiveData pinStackDialogData;
    private int previousFilterExpandedState;
    private int previousListExpandedState;
    private final List<Property> properties;
    private final ReachabilityMonitor reachabilityMonitor;
    private int requestListSize;
    private final MutableLiveData scheduleData;
    private final SingleLiveEvent<Unit> scrollToTopForList;
    private String searchContent;
    private final LiveData searchHotWordBean;
    private List<FinderItem> selectedFacilities;
    private FacilityType selectedFacilityType;
    private FinderClusterItem selectedItem;
    private final MutableLiveData showCategorySelector;
    private final SingleLiveEvent<FilterState> showFilterState;
    private final MutableLiveData showListLoader;
    private final SingleLiveEvent<Pair> timeTravelNeeded;
    private final SingleLiveEvent<Unit> trackPageViewEvent;
    private final MutableLiveData triggerOnCreate;
    private final MutableLiveData triggerOnResume;
    private final MutableLiveData waitTimeData;
    private final Lazy waitTimesUpdateTaskLazy;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$initCategories$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.FinderViewModel$initCategories$1", f = "FinderViewModel.kt", l = {844}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<FacilityCategoryDTO> $allCategories;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends FacilityCategoryDTO> list, Continuation continuation) {
            super(2, continuation);
            this.$allCategories = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderViewModel.this.new AnonymousClass1(this.$allCategories, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FinderViewModel.this.setDefaultCategory(this.$allCategories);
            FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) FinderViewModel.this.currentCategory.getValue();
            if (facilityCategoryDTO != null) {
                FinderViewModel.this.onCategorySelected(null, facilityCategoryDTO);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$resume$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.FinderViewModel$resume$1", f = "FinderViewModel.kt", l = {312}, m = "invokeSuspend")
    static final class C03631 extends SuspendLambda implements Function2 {
        int label;

        C03631(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FinderViewModel.this.new C03631(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FinderViewModel.this.favoriteManager.getFavoriteIds(true);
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
            FinderViewModel.this.myPlanManager.cellTodayPlanService();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-Z4MB_fpJeOvWdCOoEzT_eV7v2k, reason: not valid java name */
    public static LatitudeLongitude m2186$r8$lambda$Z4MB_fpJeOvWdCOoEzT_eV7v2k(FinderItem finderItem) {
        if (finderItem != null) {
            return new LatitudeLongitude(finderItem.getLatitude(), finderItem.getLongitude());
        }
        return null;
    }

    public static LatitudeLongitude $r8$lambda$6z7go2hiUFwFEDkjhq6tqu86CbE(Function1 function1, Object obj) {
        return (LatitudeLongitude) function1.invoke(obj);
    }

    @Inject
    public FinderViewModel(Context context, StickyEventBus bus, FacilityUIManager facilityManager, AuthenticationManager authenticationManager, FavoriteManager favoriteManager, MyPlanManager myPlanManager, List<Property> properties, FacilityConfig facilityConfig, ACPUtils acpUtils, AnalyticsHelper analyticsHelper, ReachabilityMonitor reachabilityMonitor, Lazy waitTimesUpdateTaskLazy, FacilitySearchManager facilitySearchManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(favoriteManager, "favoriteManager");
        Intrinsics.checkNotNullParameter(myPlanManager, "myPlanManager");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(facilityConfig, "facilityConfig");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(waitTimesUpdateTaskLazy, "waitTimesUpdateTaskLazy");
        Intrinsics.checkNotNullParameter(facilitySearchManager, "facilitySearchManager");
        this.context = context;
        this.bus = bus;
        this.facilityManager = facilityManager;
        this.authenticationManager = authenticationManager;
        this.favoriteManager = favoriteManager;
        this.myPlanManager = myPlanManager;
        this.properties = properties;
        this.facilityConfig = facilityConfig;
        this.acpUtils = acpUtils;
        this.analyticsHelper = analyticsHelper;
        this.reachabilityMonitor = reachabilityMonitor;
        this.waitTimesUpdateTaskLazy = waitTimesUpdateTaskLazy;
        this.facilitySearchManager = facilitySearchManager;
        this.isFinderList = true;
        this.searchContent = "";
        this.handler = new Handler();
        this.displayListLoaderRunnable = new Runnable() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FinderViewModel.displayListLoaderRunnable$lambda$0(this.f$0);
            }
        };
        this.categories = new MutableLiveData();
        this.triggerOnCreate = new MutableLiveData();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.triggerOnResume = mutableLiveData;
        this.locateMeClicked = new MutableLiveData();
        this.mapBottomCardHeight = new MutableLiveData();
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.bottomFilterSheetState = mutableLiveData2;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.facilityList = mediatorLiveData;
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        this.facilityListForList = mediatorLiveData2;
        this.showCategorySelector = new MutableLiveData();
        this.currentCategory = new MutableLiveData();
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.guestOnProperty = mutableLiveData3;
        this.infoWindowSelected = new SingleLiveEvent<>();
        this.facilitySelected = new SingleLiveEvent<>();
        this.categorySelected = new SingleLiveEvent<>();
        this.guestServices = new SingleLiveEvent<>();
        this.facets = new SingleLiveEvent<>();
        this.scrollToTopForList = new SingleLiveEvent<>();
        this.showFilterState = new SingleLiveEvent<>();
        this.timeTravelNeeded = new SingleLiveEvent<>();
        this.mapStatusChanged = new SingleLiveEvent<>();
        this.mapOnClickEvent = new SingleLiveEvent<>();
        this.trackPageViewEvent = new SingleLiveEvent<>();
        this.distanceRefreshEvent = new SingleLiveEvent<>();
        this.mapPhysicalBackClickEvent = new SingleLiveEvent<>();
        LiveData map = TransformationsKt.map(mediatorLiveData2, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FinderViewModel.showListLoader$lambda$1(this.f$0, (List) obj));
            }
        });
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        this.showListLoader = (MutableLiveData) map;
        MediatorLiveData mediatorLiveData3 = new MediatorLiveData();
        this.groupedFacilities = mediatorLiveData3;
        MediatorLiveData mediatorLiveData4 = new MediatorLiveData();
        this.boundsData = mediatorLiveData4;
        this.clusterData = new MutableLiveData();
        this.waitTimeData = new MutableLiveData();
        this.scheduleData = new MutableLiveData();
        this.facetsData = new MutableLiveData();
        this.facilityFilter = new MutableLiveData();
        this.pinStackDialogData = new MutableLiveData();
        this.guestServiceData = new MutableLiveData();
        this.locateMeShowStatus = new MutableLiveData();
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._searchHotWordBean = mutableLiveData4;
        this.searchHotWordBean = mutableLiveData4;
        getBottomListSheetState().setValue(5);
        mutableLiveData2.setValue(5);
        mutableLiveData3.setValue(Boolean.FALSE);
        mediatorLiveData.addSource(TransformationsKt.switchMap(mutableLiveData, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$2(this.f$0, (Unit) obj);
            }
        }), new FinderViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$3(this.f$0, (ResponseEvent) obj);
            }
        }));
        mediatorLiveData4.addSource(mediatorLiveData, new FinderViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$4(this.f$0, (List) obj);
            }
        }));
        mediatorLiveData3.addSource(mediatorLiveData4, new FinderViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel._init_$lambda$8(this.f$0, (Pair) obj);
            }
        }));
        this.previousListExpandedState = 4;
        this.previousFilterExpandedState = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData _init_$lambda$2(FinderViewModel finderViewModel, Unit unit) {
        return new LiveDataFuture(finderViewModel.facilityManager.getCategories());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(FinderViewModel finderViewModel, ResponseEvent responseEvent) {
        if (finderViewModel.isSearchMode) {
            return Unit.INSTANCE;
        }
        if (responseEvent == null || !responseEvent.isSuccess()) {
            finderViewModel.facilityList.setValue(CollectionsKt.emptyList());
            finderViewModel.facilityListForList.setValue(CollectionsKt.emptyList());
        } else {
            finderViewModel.initCategories((List) responseEvent.getPayload());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(FinderViewModel finderViewModel, List list) {
        List<FinderItem> listFilterOutPOIsParents = FinderAdapterUtils.filterOutPOIsParents(list);
        if (listFilterOutPOIsParents != null) {
            Pair pair = (Pair) finderViewModel.boundsData.getValue();
            if (Intrinsics.areEqual(listFilterOutPOIsParents, pair != null ? (List) pair.getFirst() : null)) {
                return Unit.INSTANCE;
            }
        }
        if (!finderViewModel.isFromDCSMap) {
            finderViewModel.ancestors = FinderAdapterUtils.getAncestorsOfPOIs(list);
        }
        finderViewModel.boundsData.setValue(new Pair(listFilterOutPOIsParents, Boolean.valueOf(finderViewModel.shouldCenterPins())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$8(FinderViewModel finderViewModel, Pair pair) {
        MediatorLiveData mediatorLiveData = finderViewModel.groupedFacilities;
        Intrinsics.checkNotNull(pair);
        Iterable iterable = (Iterable) pair.getFirst();
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderViewModel.m2186$r8$lambda$Z4MB_fpJeOvWdCOoEzT_eV7v2k((FinderItem) obj);
            }
        };
        mediatorLiveData.setValue(Multimaps.index(iterable, new Function() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$$ExternalSyntheticLambda1
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return FinderViewModel.$r8$lambda$6z7go2hiUFwFEDkjhq6tqu86CbE(function1, obj);
            }
        }));
        return Unit.INSTANCE;
    }

    private final List<FacilityCategoryDTO> buildAllCategory(List<? extends FacilityCategoryDTO> categories) {
        ArrayList arrayList = new ArrayList();
        List<FinderCategoryConfig> finderCategoryConfig = this.acpUtils.getFinderCategoryConfig();
        if (finderCategoryConfig != null) {
            for (FinderCategoryConfig finderCategoryConfig2 : finderCategoryConfig) {
                if (finderCategoryConfig2.getEnable() && finderCategoryConfig2.getDisplayIn().contains("MAP_LIST_PAGE")) {
                    FacilityCategoryDTO facilityCategoryDTO = new FacilityCategoryDTO();
                    facilityCategoryDTO.setKey(finderCategoryConfig2.getKey());
                    facilityCategoryDTO.setName(finderCategoryConfig2.getName());
                    facilityCategoryDTO.setIcon(finderCategoryConfig2.getImage());
                    facilityCategoryDTO.setImage(finderCategoryConfig2.getImage());
                    facilityCategoryDTO.setDisabledImage(finderCategoryConfig2.getDisabledImage());
                    facilityCategoryDTO.setEnable(true);
                    facilityCategoryDTO.setOrder(finderCategoryConfig2.getOrder());
                    arrayList.add(facilityCategoryDTO);
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.disney.wdpro.facilityui.viewmodels.FinderViewModel$buildAllCategory$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((FacilityCategoryDTO) t).getOrder()), Integer.valueOf(((FacilityCategoryDTO) t2).getOrder()));
                }
            });
        }
        List<? extends FacilityCategoryDTO> list = categories;
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        return getVisibleCategories(arrayList);
    }

    private final void clearFacilityListAndMap() {
        this.facilityList.setValue(CollectionsKt.emptyList());
        this.facilityListForList.setValue(CollectionsKt.emptyList());
    }

    private final void clearListeners() {
        getWaitTimes().setValue(null);
        this.handler.removeCallbacks(this.displayListLoaderRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayListLoaderRunnable$lambda$0(FinderViewModel finderViewModel) {
        finderViewModel.showListLoader.setValue(Boolean.TRUE);
    }

    private final FinderItem findNearestFacility(List<? extends FinderItem> facilities) {
        FinderItem finderItem = facilities.get(0);
        int size = facilities.size();
        double d = 10000.0d;
        for (int i = 0; i < size; i++) {
            DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
            double dDistanceOfTwoPoints = distancesUtils.DistanceOfTwoPoints(distancesUtils.getUSER_LAT(), distancesUtils.getUSER_LNG(), facilities.get(i).getLatitude(), facilities.get(i).getLongitude());
            if (dDistanceOfTwoPoints < d) {
                finderItem = facilities.get(i);
                d = dDistanceOfTwoPoints;
            }
        }
        return finderItem;
    }

    private final List<FacilityCategoryDTO> getVisibleCategories(List<? extends FacilityCategoryDTO> allCategories) {
        if (!this.authenticationManager.isUserAuthenticated()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : allCategories) {
                FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) obj;
                if (!StringsKt.equals(facilityCategoryDTO.getKey(), FacilityConstantsKt.FAVOURITE, true) && !StringsKt.equals(facilityCategoryDTO.getKey(), FacilityConstantsKt.TODAY_PLAN, true)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : allCategories) {
            FacilityCategoryDTO facilityCategoryDTO2 = (FacilityCategoryDTO) obj2;
            if (!StringsKt.equals(facilityCategoryDTO2.getKey(), FacilityConstantsKt.FAVOURITE, true) || this.hasFavoriteCategory) {
                if (!StringsKt.equals(facilityCategoryDTO2.getKey(), FacilityConstantsKt.TODAY_PLAN, true) || this.hasTodayPlanCategory) {
                    arrayList2.add(obj2);
                }
            }
        }
        return arrayList2;
    }

    private final void initCategories(List<? extends FacilityCategoryDTO> facilityCategoryList) {
        Object next;
        String key;
        FacilityCategoryDTO facilityCategoryDTO;
        List<FacilityCategoryDTO> listBuildAllCategory = buildAllCategory(facilityCategoryList);
        this.categories.setValue(listBuildAllCategory);
        Iterator<T> it = listBuildAllCategory.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                key = ((FacilityCategoryDTO) next).getKey();
                facilityCategoryDTO = (FacilityCategoryDTO) this.currentCategory.getValue();
            }
        } while (!StringsKt.equals(key, facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null, true));
        if (((FacilityCategoryDTO) next) == null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(listBuildAllCategory, null), 3, null);
        }
    }

    private final void initFacilityListForList(List<? extends FinderItem> facilities) {
        MediatorLiveData mediatorLiveData = this.facilityListForList;
        if (!isSelectTodayPlanTab() && !isSelectNearbyTab()) {
            facilities = FinderUtils.INSTANCE.filterFacilitiesWithRemoteConfig(this.context, facilities);
        }
        mediatorLiveData.setValue(facilities);
    }

    private final void initFacilityListForMapView(List<? extends FinderItem> facilities) {
        List<FinderItem> listNewArrayList = Lists.newArrayList();
        Intrinsics.checkNotNullExpressionValue(listNewArrayList, "newArrayList(...)");
        int size = facilities.size();
        for (int i = 0; i < size; i++) {
            FinderItem finderItem = facilities.get(i);
            if (FinderUtils.INSTANCE.isFacilityCategory(finderItem)) {
                List<FinderItem> listLookupRelatedFinderItem = this.facilityManager.lookupRelatedFinderItem(finderItem.getId());
                if (isSelectNearbyTab()) {
                    Intrinsics.checkNotNull(listLookupRelatedFinderItem);
                    if (listLookupRelatedFinderItem.isEmpty()) {
                        listNewArrayList.add(finderItem);
                    } else {
                        listNewArrayList.add(findNearestFacility(listLookupRelatedFinderItem));
                    }
                } else {
                    Intrinsics.checkNotNull(listLookupRelatedFinderItem);
                    List<FinderItem> list = listLookupRelatedFinderItem;
                    if (!list.isEmpty()) {
                        listNewArrayList.addAll(list);
                    }
                    listNewArrayList.add(finderItem);
                }
            }
        }
        MediatorLiveData mediatorLiveData = this.facilityList;
        if (!isSelectTodayPlanTab() && !isSelectNearbyTab()) {
            listNewArrayList = this.isSearchMode ? FinderUtils.INSTANCE.filterFacilitiesWithRemoteConfig(this.context, listNewArrayList) : FinderUtils.INSTANCE.filterOutAllHiddenFacility(this.context, listNewArrayList, (SchedulesEvent) getSchedules().getValue());
        }
        mediatorLiveData.setValue(listNewArrayList);
    }

    private final boolean isSelectMyFavouriteCategory() {
        FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) this.currentCategory.getValue();
        return StringsKt.equals(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null, FacilityConstantsKt.FAVOURITE, true);
    }

    private final boolean isSelectNearbyTab() {
        FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) this.currentCategory.getValue();
        return StringsKt.equals(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null, FacilityConstantsKt.NEARBY, true);
    }

    private final boolean isSelectTodayPlanTab() {
        FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) this.currentCategory.getValue();
        return StringsKt.equals(facilityCategoryDTO != null ? facilityCategoryDTO.getKey() : null, FacilityConstantsKt.TODAY_PLAN, true);
    }

    private final void reloadFacilityList(boolean isShowSearchBackFillList, List<? extends FinderItem> facilities) {
        this.isShowSearchBackFillList = isShowSearchBackFillList;
        this.selectedFacilities = ImmutableList.copyOf((Collection) CollectionsKt.toMutableList((Collection) facilities));
        if (!this.isCountNum) {
            initFacilityListForMapView(facilities);
        }
        initFacilityListForList(facilities);
    }

    private final void reloadGuestServicePOIsExceptFacilityList(List<? extends FinderItem> guestServiceList, ArrayListMultimap<String, FinderItem> pointsOfInterestMap) {
        this.selectedFacilities = ImmutableList.copyOf((Collection) CollectionsKt.toMutableList((Collection) guestServiceList));
        if (!this.isCountNum) {
            this.facilityList.setValue(ImmutableList.copyOf(pointsOfInterestMap.values()));
        }
        this.facilityListForList.setValue(FinderUtils.INSTANCE.filterFacilitiesWithRemoteConfig(this.context, guestServiceList));
    }

    private final void selectCategory(FacilityFilter filter, FacilityCategoryDTO category) {
        Object next;
        this.isSearchMode = false;
        setCurrentSelectCategory(category);
        List<FacilityType> allFacilityTypes = this.facilityConfig.getAllFacilityTypes();
        Intrinsics.checkNotNullExpressionValue(allFacilityTypes, "getAllFacilityTypes(...)");
        Iterator<T> it = allFacilityTypes.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((FacilityType) next).getType(category.getKey()) == null);
        this.selectedFacilityType = (FacilityType) next;
        this.currentFilter = filter;
        FinderUtils.INSTANCE.setShowTodayPlanList(isSelectTodayPlanTab());
        if (StringsKt.equals(category.getKey(), FacilityConstantsKt.NEARBY, true)) {
            this.facilityManager.lookupNearBy();
            return;
        }
        if (StringsKt.equals(category.getKey(), FacilityConstantsKt.FAVOURITE, true)) {
            this.favoriteManager.getFavoriteIds(true);
            return;
        }
        if (StringsKt.equals(category.getKey(), FacilityConstantsKt.TODAY_PLAN, true)) {
            this.myPlanManager.cellTodayPlanService();
            return;
        }
        if (StringsKt.equals(category.getKey(), FacilityConstantsKt.PHOTO_PASS, true)) {
            this.facilityManager.lookupPhotoPasses(filter);
        } else if (StringsKt.equals(category.getKey(), FacilityConstantsKt.REST_ROOM, true)) {
            this.facilityManager.lookupRestrooms(filter);
        } else {
            this.facilityManager.getFinderItemsByFacilityIdsWithFilter(category.getKey(), filter);
        }
    }

    private final void setCurrentSelectCategory(FacilityCategoryDTO category) {
        this.currentCategory.setValue(category);
        this.categorySelected.setValue(category);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDefaultCategory(List<? extends FacilityCategoryDTO> categories) {
        FacilityCategoryDTO facilityCategoryDTO;
        Object next;
        String key;
        FacilityCategoryDTO facilityCategoryDTO2;
        if (categories.isEmpty()) {
            return;
        }
        Object obj = null;
        if (!TextUtils.isEmpty(this.deepLinkCategory)) {
            for (Object obj2 : categories) {
                if (StringsKt.equals(((FacilityCategoryDTO) obj2).getKey(), this.deepLinkCategory, true)) {
                    obj = obj2;
                    break;
                }
            }
            facilityCategoryDTO = (FacilityCategoryDTO) obj;
        } else if (this.currentCategory.getValue() != null) {
            List<? extends FacilityCategoryDTO> list = categories;
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    key = ((FacilityCategoryDTO) next).getKey();
                    facilityCategoryDTO2 = (FacilityCategoryDTO) this.currentCategory.getValue();
                }
            } while (!StringsKt.equals(key, facilityCategoryDTO2 != null ? facilityCategoryDTO2.getKey() : null, true));
            FacilityCategoryDTO facilityCategoryDTO3 = (FacilityCategoryDTO) next;
            if (facilityCategoryDTO3 == null) {
                for (Object obj3 : list) {
                    FacilityCategoryDTO facilityCategoryDTO4 = (FacilityCategoryDTO) obj3;
                    if (!StringsKt.equals(facilityCategoryDTO4.getKey(), FacilityConstantsKt.NEARBY, true) && !StringsKt.equals(facilityCategoryDTO4.getKey(), FacilityConstantsKt.FAVOURITE, true) && !StringsKt.equals(facilityCategoryDTO4.getKey(), FacilityConstantsKt.TODAY_PLAN, true)) {
                        obj = obj3;
                        break;
                    }
                }
                facilityCategoryDTO = (FacilityCategoryDTO) obj;
            } else {
                facilityCategoryDTO = facilityCategoryDTO3;
            }
        } else {
            for (Object obj4 : categories) {
                FacilityCategoryDTO facilityCategoryDTO5 = (FacilityCategoryDTO) obj4;
                if (!StringsKt.equals(facilityCategoryDTO5.getKey(), FacilityConstantsKt.NEARBY, true) && !StringsKt.equals(facilityCategoryDTO5.getKey(), FacilityConstantsKt.FAVOURITE, true) && !StringsKt.equals(facilityCategoryDTO5.getKey(), FacilityConstantsKt.TODAY_PLAN, true)) {
                    obj = obj4;
                    break;
                }
            }
            facilityCategoryDTO = (FacilityCategoryDTO) obj;
        }
        if (facilityCategoryDTO != null) {
            setCurrentSelectCategory(facilityCategoryDTO);
        }
    }

    private final boolean shouldCenterPins() {
        return false;
    }

    public static /* synthetic */ void showFinderCategoryFromDeepLink$default(FinderViewModel finderViewModel, String str, FinderMapType finderMapType, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showFinderCategoryFromDeepLink");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        finderViewModel.showFinderCategoryFromDeepLink(str, finderMapType, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showListLoader$lambda$1(FinderViewModel finderViewModel, List list) {
        finderViewModel.handler.removeCallbacks(finderViewModel.displayListLoaderRunnable);
        return false;
    }

    public final LiveData bottomFilterSheetState() {
        return this.bottomFilterSheetState;
    }

    public final LiveData boundsData() {
        return this.boundsData;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public LiveData categories() {
        return this.categories;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public LiveData categorySelected() {
        return this.categorySelected;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public void changeListState() {
        Integer num = (Integer) getBottomListSheetState().getValue();
        if (num != null && num.intValue() == 4) {
            onBottomListSheetStateChanged(3);
        } else if (num != null && num.intValue() == 3) {
            onBottomListSheetStateChanged(4);
        }
    }

    public final void changedMapStatus() {
        this.mapStatusChanged.setValue(Unit.INSTANCE);
    }

    public final LiveData clusterData() {
        return this.clusterData;
    }

    public final LiveData distanceRefreshEvent() {
        return this.distanceRefreshEvent;
    }

    public final void distanceRefreshListener() {
        this.distanceRefreshEvent.setValue(Unit.INSTANCE);
    }

    public final LiveData facetsData() {
        return this.facetsData;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public LiveData facilitySelected() {
        return this.facilitySelected;
    }

    public final SingleLiveEvent<FacilityCategoryDTO> getCategorySelected() {
        return this.categorySelected;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public LiveData getFacilitiesForList() {
        return this.facilityListForList;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public void getFilterData(FacilityFilter filter, FacilityType facilityType, FacilityCategoryDTO category, boolean isCountingNum) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(category, "category");
        this.currentFilter = filter;
        if (StringsKt.equals(category.getKey(), FacilityConstantsKt.PHOTO_PASS, true)) {
            this.facilityManager.lookupPhotoPasses(filter);
        } else if (StringsKt.equals(category.getKey(), FacilityConstantsKt.REST_ROOM, true)) {
            this.facilityManager.lookupRestrooms(filter);
        } else if (StringsKt.equals(category.getKey(), FacilityConstantsKt.FAVOURITE, true)) {
            this.favoriteManager.getFavoriteIds(true);
        } else if (StringsKt.equals(category.getKey(), FacilityConstantsKt.TODAY_PLAN, true)) {
            this.myPlanManager.cellTodayPlanService();
        } else {
            this.facilityManager.getFinderItemsByFacilityIdsWithFilter(category.getKey(), filter);
        }
        this.isCountNum = isCountingNum;
    }

    public final MutableLiveData getLocateMeShowStatus() {
        return this.locateMeShowStatus;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public int getRequestListSize() {
        return this.requestListSize;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public String getSearchContent() {
        return this.searchContent;
    }

    public final LiveData getSearchHotWordBean() {
        return this.searchHotWordBean;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public float getSearchRequestTime() {
        return (float) ((System.currentTimeMillis() - this.beforeRequestSearchTime) / 1000.0d);
    }

    public final FinderClusterItem getSelectedItem() {
        return this.selectedItem;
    }

    public final LiveData groupedFacilities() {
        return this.groupedFacilities;
    }

    /* JADX INFO: renamed from: isCountNum, reason: from getter */
    public final boolean getIsCountNum() {
        return this.isCountNum;
    }

    /* JADX INFO: renamed from: isFilter, reason: from getter */
    public final boolean getIsFilter() {
        return this.isFilter;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public Boolean isFilterFullExpanded() {
        Integer num = (Integer) this.bottomFilterSheetState.getValue();
        return Boolean.valueOf(num != null && num.intValue() == 3);
    }

    /* JADX INFO: renamed from: isFinderList, reason: from getter */
    public final boolean getIsFinderList() {
        return this.isFinderList;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public boolean isFinderListMode() {
        return this.isFinderList;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    /* JADX INFO: renamed from: isFinderSearchBackFillMode, reason: from getter */
    public boolean getIsShowSearchBackFillList() {
        return this.isShowSearchBackFillList;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    /* JADX INFO: renamed from: isFinderSearchMode, reason: from getter */
    public boolean getIsSearchMode() {
        return this.isSearchMode;
    }

    /* JADX INFO: renamed from: isFromDCSMap, reason: from getter */
    public final boolean getIsFromDCSMap() {
        return this.isFromDCSMap;
    }

    public final LiveData isGuestOnProperty() {
        return this.guestOnProperty;
    }

    /* JADX INFO: renamed from: isList, reason: from getter */
    public final boolean getIsList() {
        return this.isList;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public Boolean isListFullExpanded() {
        Integer num = (Integer) getBottomListSheetState().getValue();
        return Boolean.valueOf(num != null && num.intValue() == 3);
    }

    public final boolean isSearchMode() {
        return this.isSearchMode;
    }

    public final LiveData locateMeClicked() {
        return this.locateMeClicked;
    }

    public final LiveData mapBottomCardHeight() {
        return this.mapBottomCardHeight;
    }

    public final LiveData mapOnClickEvent() {
        return this.mapOnClickEvent;
    }

    public final void mapOnClickListener() {
        this.mapOnClickEvent.setValue(Unit.INSTANCE);
    }

    public final LiveData mapPhysicalBackClickEvent() {
        return this.mapPhysicalBackClickEvent;
    }

    public final void mapPhysicalBackClickListener() {
        this.mapPhysicalBackClickEvent.setValue(Unit.INSTANCE);
    }

    public final LiveData mapStatusChanged() {
        return this.mapStatusChanged;
    }

    public final void onBottomFilterSheetStateChanged(int state) {
        if (state == 3 || state == 4 || state == 5) {
            this.bottomFilterSheetState.setValue(Integer.valueOf(state));
        }
    }

    public final void onBottomListSheetStateChanged(int state) {
        if (state == 3 || state == 4 || state == 5) {
            getBottomListSheetState().setValue(Integer.valueOf(state));
            this.locateMeShowStatus.setValue(Boolean.valueOf(state != 3));
        }
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public void onCategorySelected(FacilityFilter filter, FacilityCategoryDTO category) {
        Intrinsics.checkNotNullParameter(category, "category");
        selectCategory(filter, category);
        this.isCountNum = false;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        clearListeners();
        super.onCleared();
    }

    @Subscribe
    public final void onFacilityQuery(FacilityUIManager.FacilityQueryEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.isSearchMode = false;
        if (!event.isSuccess()) {
            this.facilityListForList.setValue(CollectionsKt.emptyList());
            return;
        }
        List<FinderItem> payload = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        reloadFacilityList(false, payload);
    }

    @Subscribe
    public final void onFacilitySearchHotWordResponseEvent(FacilitySearchManager.FacilitySearchHotWordResponseEvent searchHotWordResponseEvent) {
        FacilitySearchHotWordResponse payload;
        this._searchHotWordBean.setValue((searchHotWordResponseEvent == null || (payload = searchHotWordResponseEvent.getPayload()) == null) ? null : payload.getData());
    }

    @Subscribe
    public final void onFacilitySearchListResponseEvent(FacilitySearchManager.FacilitySearchListResponseEvent searchListResponseEvent) {
        List<SearchFacilityInfo> list;
        Intrinsics.checkNotNullParameter(searchListResponseEvent, "searchListResponseEvent");
        this.isSearchMode = true;
        if (!searchListResponseEvent.isSuccess() || searchListResponseEvent.getPayload() == null) {
            clearFacilityListAndMap();
            return;
        }
        FacilitySearchBean data = searchListResponseEvent.getPayload().getData();
        List<SearchFacilityInfo> result = data != null ? data.getResult() : null;
        FacilitySearchBean data2 = searchListResponseEvent.getPayload().getData();
        List<SearchFacilityInfo> backFill = data2 != null ? data2.getBackFill() : null;
        List<SearchFacilityInfo> list2 = result;
        boolean zIsNullOrEmpty = CollectionsUtils.isNullOrEmpty(list2);
        if ((list2 == null || list2.isEmpty()) && ((list = backFill) == null || list.isEmpty())) {
            clearFacilityListAndMap();
            return;
        }
        FacilityUIManager facilityUIManager = this.facilityManager;
        if (zIsNullOrEmpty) {
            result = backFill;
        }
        facilityUIManager.getSearchFacilityIdsWithFilter(zIsNullOrEmpty, result);
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public void onFacilitySelected(FinderItem finderItem, int position) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.facilitySelected.setValue(new Pair(finderItem, Integer.valueOf(position)));
    }

    @Subscribe
    public final void onFavoriteFacilityQueryEvent(FacilityUIManager.FavoriteFacilityQueryEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isSelectMyFavouriteCategory()) {
            List<FinderItem> payload = event.getPayload();
            if (payload == null || payload.isEmpty()) {
                clearFacilityListAndMap();
                return;
            }
            List<FinderItem> payload2 = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload2, "getPayload(...)");
            reloadFacilityList(false, payload2);
        }
    }

    @Subscribe
    public final void onFavoriteListQuery(FavoriteManager.FavoriteInfoEvent event) {
        FavoriteResult payload;
        FavoriteList data;
        List<String> facilityIds = (event == null || (payload = event.getPayload()) == null || (data = payload.getData()) == null) ? null : data.getFacilityIds();
        this.hasFavoriteCategory = facilityIds != null ? !facilityIds.isEmpty() : false;
        this.triggerOnResume.setValue(Unit.INSTANCE);
        if (isSelectMyFavouriteCategory()) {
            List<String> list = facilityIds;
            if (list == null || list.isEmpty()) {
                clearFacilityListAndMap();
            } else {
                this.facilityManager.getFavoriteFacilityIdsWithFilter(facilityIds, isSelectMyFavouriteCategory() ? this.currentFilter : null);
            }
        }
    }

    @Subscribe
    public final void onFavoriteListRefreshEvent(FavoriteManager.FinderListFavoriteRefreshEvent favoriteRefreshEvent) {
        if (favoriteRefreshEvent == null) {
            return;
        }
        this.favoriteManager.getFavoriteIds(true);
    }

    public final void onFinderClusterItemSelected(FinderClusterItem selectedItem) {
        this.selectedItem = selectedItem;
    }

    @Subscribe
    public final void onGroupedDetailFacet(FacilityUIManager.GroupedDetailFacetQueryEvent event) {
        if (event == null || !event.isSuccess()) {
            return;
        }
        getDetailFacets().setValue(event);
        this.detailFacetsMap = event.getPayload();
    }

    @Subscribe
    public final void onGroupedFacilityCoupon(FacilityUIManager.GroupedFacilityCouponQueryEvent event) {
        if (event == null || !event.isSuccess()) {
            return;
        }
        getFacilityCoupons().setValue(event);
        this.facilityCouponsMap = event.getPayload();
    }

    @Subscribe
    public final void onGroupedFacilityFacet(FacilityUIManager.GroupedFacilityFacetQueryEvent event) {
        if (event == null || !event.isSuccess()) {
            return;
        }
        getFacilityFacets().setValue(event);
        this.facilityFacetsMap = event.getPayload();
    }

    @Subscribe
    public final void onGroupedFacilityTicket(FacilityUIManager.GroupedFacilityTicketQueryEvent event) {
        if (event == null || !event.isSuccess()) {
            return;
        }
        getFacilityTickets().setValue(event);
        this.facilityTicketsMap = event.getPayload();
    }

    @Subscribe
    public final void onGroupedListFacet(FacilityUIManager.GroupedListFacetQueryEvent event) {
        if (event == null || !event.isSuccess()) {
            return;
        }
        getListFacets().setValue(event);
        this.listFacetsMap = event.getPayload();
    }

    @Subscribe
    public final void onGuestServicePOIsExceptFacilityQuery(FacilityUIManager.GuestServicePOIQueryEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            this.facilityListForList.setValue(CollectionsKt.emptyList());
            return;
        }
        List<FinderItem> ancestorFacilities = event.ancestorFacilities;
        Intrinsics.checkNotNullExpressionValue(ancestorFacilities, "ancestorFacilities");
        ArrayListMultimap<String, FinderItem> payload = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        reloadGuestServicePOIsExceptFacilityList(ancestorFacilities, payload);
    }

    public final void onInfoWindowSelected() {
        FinderClusterItem finderClusterItem = this.selectedItem;
        if (finderClusterItem != null) {
            SingleLiveEvent<Pair> singleLiveEvent = this.infoWindowSelected;
            FinderItem facility = finderClusterItem.getFacility();
            Object value = this.facilityFilter.getValue();
            Intrinsics.checkNotNull(value);
            singleLiveEvent.setValue(new Pair(facility, value));
        }
    }

    public final void onLocateMeClicked() {
        this.locateMeClicked.setValue(Boolean.TRUE);
    }

    public final void onMapBottomCardHeight(int cardHeight) {
        this.mapBottomCardHeight.setValue(Integer.valueOf(cardHeight));
    }

    public final void onOutsideOfCollapseListClicked() {
        Object value = getBottomListSheetState().getValue();
        Intrinsics.checkNotNull(value);
        this.previousListExpandedState = ((Number) value).intValue();
        getBottomListSheetState().setValue(4);
    }

    @Subscribe
    public void onSchedulesUpdate(SchedulesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getSchedules().setValue(event);
    }

    @Subscribe
    public final void onSearchFacilityQueryEvent(FacilityUIManager.SearchFacilityQueryEvent searchFacilityQueryEvent) {
        Intrinsics.checkNotNullParameter(searchFacilityQueryEvent, "searchFacilityQueryEvent");
        List<SearchFinderItem> list = searchFacilityQueryEvent.searchFacilityList;
        if (list == null || list.isEmpty()) {
            clearFacilityListAndMap();
            return;
        }
        boolean z = searchFacilityQueryEvent.isSearchBackFillList;
        List<SearchFinderItem> searchFacilityList = searchFacilityQueryEvent.searchFacilityList;
        Intrinsics.checkNotNullExpressionValue(searchFacilityList, "searchFacilityList");
        reloadFacilityList(z, searchFacilityList);
    }

    @Subscribe
    public final void onTodayPlanEvent(MyPlanManager.ToDayPlanEvent event) {
        TodayPlanResponse payload;
        TodayPlan data;
        List<String> facilities = (event == null || (payload = event.getPayload()) == null || (data = payload.getData()) == null) ? null : data.getFacilities();
        FinderUtils.INSTANCE.setToDayPlanFacilityIds(facilities);
        this.hasTodayPlanCategory = facilities != null ? !facilities.isEmpty() : false;
        this.triggerOnResume.setValue(Unit.INSTANCE);
        if (isSelectTodayPlanTab()) {
            if (facilities != null) {
                this.facilityManager.getTodayPlanFacilityIdsWithFilter(facilities, isSelectTodayPlanTab() ? this.currentFilter : null);
            } else {
                clearFacilityListAndMap();
            }
        }
    }

    @Subscribe
    public final void onTodayPlanFacilityQueryEvent(FacilityUIManager.TodayPlanFacilityQueryEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isSelectTodayPlanTab()) {
            if (event.getPayload().isEmpty()) {
                clearFacilityListAndMap();
                return;
            }
            List<FinderItem> payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            reloadFacilityList(false, payload);
        }
    }

    @Subscribe
    public final void onWaitTimesEvent(WaitTimesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getWaitTimes().setValue(event);
        this.waitTimeData.setValue(event);
    }

    public final void pause() {
        if (this.isRegistered) {
            this.bus.unregister(this);
            this.isRegistered = false;
        }
        ((WaitTimesUpdateTask) this.waitTimesUpdateTaskLazy.get()).stopUpdates();
    }

    public final LiveData pinStackDialogData() {
        return this.pinStackDialogData;
    }

    public final void quireSearchHotWord() {
        this.facilitySearchManager.getSearchHotWord();
    }

    public final void recoverPinStackDialog() {
        MutableLiveData mutableLiveData = this.pinStackDialogData;
        FinderClusterItem finderClusterItem = this.selectedItem;
        mutableLiveData.setValue(new PinStackDialogData(finderClusterItem != null ? finderClusterItem.getFacilities() : null, (WaitTimesEvent) getWaitTimes().getValue(), (SchedulesEvent) getSchedules().getValue(), this.ancestors, this.facilityFacetsMap, this.listFacetsMap, this.detailFacetsMap, this.facilityTicketsMap, this.facilityCouponsMap));
    }

    public final void resume() {
        MutableLiveData mutableLiveData = this.triggerOnResume;
        Unit unit = Unit.INSTANCE;
        mutableLiveData.setValue(unit);
        if (!this.isRegistered) {
            this.bus.register(this);
            this.isRegistered = true;
        }
        if (!this.isSearchMode) {
            if (this.authenticationManager.isUserAuthenticated()) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C03631(null), 3, null);
            }
            this.facilityManager.lookupSchedules();
            this.facilityManager.lookupGroupedFacets();
            this.facilityManager.lookupListGroupedFacets();
            this.facilityManager.lookupDetailGroupedFacets();
            this.facilityManager.lookupGroupedTickets();
            this.facilityManager.lookupGroupedCoupons();
            ((WaitTimesUpdateTask) this.waitTimesUpdateTaskLazy.get()).startUpdates();
        }
        this.trackPageViewEvent.setValue(unit);
    }

    public final LiveData scheduleData() {
        return this.scheduleData;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public LiveData scrollToTopForList() {
        return this.scrollToTopForList;
    }

    public final void searchData(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.searchContent = query;
        this.beforeRequestSearchTime = System.currentTimeMillis();
        this.facilitySearchManager.getSearchList(query);
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public void selectFilter() {
        Integer num = (Integer) this.bottomFilterSheetState.getValue();
        if (num != null && num.intValue() == 5) {
            this.bottomFilterSheetState.setValue(4);
            return;
        }
        Object value = this.bottomFilterSheetState.getValue();
        Intrinsics.checkNotNull(value);
        this.previousFilterExpandedState = ((Number) value).intValue();
        this.bottomFilterSheetState.setValue(5);
    }

    public final void selectList() {
        this.scrollToTopForList.setValue(Unit.INSTANCE);
        getBottomListSheetState().setValue(4);
    }

    public final void setCountNum(boolean z) {
        this.isCountNum = z;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public void setFacilityFacets(ArrayListMultimap<String, FacilityFacet> facilityFacets) {
        this.facets.setValue(facilityFacets);
    }

    public final void setFilter(boolean z) {
        this.isFilter = z;
    }

    public final void setFinderList(boolean z) {
        this.isFinderList = z;
    }

    public final void setFromDCSMap(boolean z) {
        this.isFromDCSMap = z;
    }

    public final void setGuestOnProperty(boolean isOnProperty) {
        this.guestOnProperty.setValue(Boolean.valueOf(isOnProperty));
    }

    public final void setList(boolean z) {
        this.isList = z;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public void setRequestListSize(int size) {
        this.requestListSize = size;
    }

    public final void setSearchMode(boolean z) {
        this.isSearchMode = z;
    }

    public final void setSelectedItem(FinderClusterItem finderClusterItem) {
        this.selectedItem = finderClusterItem;
    }

    public final boolean shouldShowPinStackDialog() {
        FinderClusterItem finderClusterItem;
        List<FinderItem> list = this.selectedFacilities;
        return list != null && (((finderClusterItem = this.selectedItem) != null && finderClusterItem.isPinStack()) || list.size() > 0);
    }

    public final void showFinderCategoryFromDeepLink(String locationId, FinderMapType mapType, String category) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        Intrinsics.checkNotNullParameter(category, "category");
        this.deepLinkCategory = category;
        this.deepLinkLocation = locationId;
        this.deepLinkMapType = mapType;
        Collection collection = (Collection) this.categories.getValue();
        if (collection == null || collection.isEmpty()) {
            return;
        }
        Object value = this.categories.getValue();
        Intrinsics.checkNotNull(value);
        setDefaultCategory((List) value);
        FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) this.currentCategory.getValue();
        if (facilityCategoryDTO != null) {
            onCategorySelected(null, facilityCategoryDTO);
        }
        this.deepLinkCategory = null;
        this.deepLinkLocation = null;
        this.deepLinkMapType = null;
    }

    @Override // com.disney.wdpro.facilityui.viewmodels.FinderListViewModel
    public LiveData showListLoader() {
        return this.showListLoader;
    }

    public final void showPinStackDialog() {
        MutableLiveData mutableLiveData = this.pinStackDialogData;
        FinderClusterItem finderClusterItem = this.selectedItem;
        mutableLiveData.setValue(new PinStackDialogData(finderClusterItem != null ? finderClusterItem.getFacilities() : null, (WaitTimesEvent) getWaitTimes().getValue(), (SchedulesEvent) getSchedules().getValue(), this.ancestors, this.facilityFacetsMap, this.listFacetsMap, this.detailFacetsMap, this.facilityTicketsMap, this.facilityCouponsMap));
    }

    public final LiveData trackPageViewEvent() {
        return this.trackPageViewEvent;
    }

    public final LiveData waitTimeData() {
        return this.waitTimeData;
    }
}
