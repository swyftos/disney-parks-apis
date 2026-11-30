package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.w0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingAttribute;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingEventName;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentReviewDetailsBinding;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsRequestType;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetTripLinkedGuestsResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.TripGuest;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.SingleLiveEvent;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyListAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;
import r80.VistaRadialLoaderTextModel;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u009c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 å\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002å\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u001d\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J-\u0010!\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0011H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u0019\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010\u0005J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u0010\rJ\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020,H\u0002¢\u0006\u0004\b:\u0010;J-\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010=\u001a\u00020<2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bC\u0010DJ!\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020B2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\u0005J\u000f\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0005J\u000f\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010t\u001a\u00020s8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR#\u0010{\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R*\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R#\u0010©\u0001\u001a\u0005\u0018\u00010¤\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R\u001a\u0010«\u0001\u001a\u00030ª\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010®\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010±\u0001\u001a\u00030°\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0019\u0010³\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010µ\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0019\u0010·\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¶\u0001R\u0019\u0010¸\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010´\u0001R\u0019\u0010¹\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010¶\u0001R\u0019\u0010º\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¶\u0001R\u0019\u0010»\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010´\u0001R\u0019\u0010¼\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010´\u0001R\u0019\u0010½\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010´\u0001R\u0019\u0010¾\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010´\u0001R\u0019\u0010¿\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010´\u0001R\u0019\u0010À\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010´\u0001R\u0019\u0010Á\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010´\u0001R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010Â\u0001R\u001f\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Â\u0001R\u001f\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Â\u0001R\u001f\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Â\u0001R\u001f\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Â\u0001R\u001f\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010Â\u0001R\u0017\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b%\u0010È\u0001R\u0019\u0010É\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010´\u0001R\u0019\u0010Ê\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010´\u0001R\u0019\u0010Ë\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010¶\u0001R\u0019\u0010Ì\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010Î\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010¶\u0001R\u0019\u0010Ï\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010¶\u0001R\u0019\u0010Ð\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010´\u0001R\u0019\u0010Ñ\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Í\u0001R\u0019\u0010Ò\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Í\u0001R!\u0010Ø\u0001\u001a\u00030Ó\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001R7\u0010Û\u0001\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0005\u0012\u00030Ú\u00010Ù\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R\u0018\u0010ä\u0001\u001a\u00030á\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\bâ\u0001\u0010ã\u0001¨\u0006æ\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/ReviewDetailsFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lvo/a;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "", "loadLinkedTickets", "observeViewModel", "adjustPtrState", "", "isEnabled", "updateIsPtrEnabled", "(Z)V", "handleQueueOpen", "startSoftRefresh", "finishSoftRefresh", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "selectedGuests", "joinQueue", "(Ljava/util/List;)V", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "response", "onJoinQueueSuccess", "(Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;)V", "Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;", "errorResponse", "onJoinQueueError", "(Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;)V", "showConfirmation", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "initialConflicts", "showConflictScreen", "(Ljava/util/List;Ljava/util/List;)V", "setupUI", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "setupQueueSubpark", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "setRefreshMessage", "setupQueueState", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "", "setupHeightRestrictions", "(Lcom/disney/wdpro/facility/model/Facility;)Ljava/lang/String;", "showQueueClosedErrorMessage", "showSoftRefreshError", "showGenericErrorMessage", "showTryAgainErrorMessage", "", "maxParty", "showMaxPartySizeExceededErrorMessage", "(I)V", "clearHistory", "showCreateParty", "textToAnnounce", "sendAnnouncementEvent", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "onBackPressed", "()Z", "setupQueuePark", "(Lcom/disney/wdpro/facility/model/Facility;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "getFacilityUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "setFacilityUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "queueStateManagement", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "getQueueStateManagement", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "setQueueStateManagement", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;)V", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter$Factory;", "partyListAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter$Factory;", "getPartyListAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter$Factory;", "setPartyListAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "createPartyMainAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "getCreatePartyMainAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "setCreatePartyMainAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "createPartyRouter", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "getCreatePartyRouter", "()Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "setCreatePartyRouter", "(Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;)V", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "tripsFeatureFlag", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "getTripsFeatureFlag", "()Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "setTripsFeatureFlag", "(Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentReviewDetailsBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentReviewDetailsBinding;", "binding", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter;", "partyAdapter", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyListAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter;", "ineligibleAdapter", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "headerView", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "fromHubLanding", "Z", VirtualQueueConstants.QUEUE_ID_PARAM, "Ljava/lang/String;", "completionDeepLink", "isDeepLinkedFlow", "heightRes", "queueOpenTime", "isDifferentJoinWindow", "maxPartyChanged", "suppressClose", "isInitialLoad", "shouldRefreshUI", "maxPartySizeReached", VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, "Ljava/util/List;", "ineligiblePartyGuests", "conflictedGuests", "unselectedGuests", "allGuests", "conflicts", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "isOnboarded", "noLinkedGuests", "currentJoinWindowIdHash", "currentMaxParty", "I", "nextStepsMessage", "correlationId", "isTripsFlow", "tripPartyCount", "familyFriendsCount", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel$delegate", "Lkotlin/Lazy;", "getPartyViewModel", "()Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewDetailsFragment extends VirtualQueueBaseFragment implements vo.a, kotlinx.coroutines.p0 {
    private static final long FINISH_PTR_DELAY = 2000;

    @Inject
    public CreatePartyMainAdapter.Factory createPartyMainAdapterFactory;

    @Inject
    public CreatePartyFragmentRouter createPartyRouter;
    private int currentMaxParty;

    @Inject
    public FacilityUtils facilityUtils;
    private int familyFriendsCount;
    private boolean fromHubLanding;
    private PtrMyQueuesHeader headerView;
    private CreatePartyMainAdapter ineligibleAdapter;
    private boolean isDeepLinkedFlow;
    private boolean isDifferentJoinWindow;
    private boolean isOnboarded;
    private boolean isTripsFlow;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;
    private boolean maxPartyChanged;
    private boolean maxPartySizeReached;
    private boolean noLinkedGuests;
    private boolean originatedFromDeeplink;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;
    private PartyListAdapter partyAdapter;

    @Inject
    public PartyListAdapter.Factory partyListAdapterFactory;

    @Inject
    public PerformanceTracking performanceTracking;

    @Inject
    public QueueStateManagement queueStateManagement;
    private boolean shouldRefreshUI;
    private boolean suppressClose;
    private int tripPartyCount;

    @Inject
    public VQTripsFeatureFlag tripsFeatureFlag;

    @Inject
    public u1.c viewModelFactory;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ReviewDetailsFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentReviewDetailsBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final /* synthetic */ kotlinx.coroutines.p0 $$delegate_0 = kotlinx.coroutines.q0.b();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, ReviewDetailsFragment$binding$2.INSTANCE);
    private String queueId = "";
    private String completionDeepLink = "";
    private String heightRes = "";
    private String queueOpenTime = "";
    private boolean isInitialLoad = true;
    private List<LinkedGuest> selectedGuests = CollectionsKt.emptyList();
    private List<LinkedGuest> ineligiblePartyGuests = CollectionsKt.emptyList();
    private List<LinkedGuest> conflictedGuests = CollectionsKt.emptyList();
    private List<LinkedGuest> unselectedGuests = CollectionsKt.emptyList();
    private List<LinkedGuest> allGuests = CollectionsKt.emptyList();
    private List<Conflict> conflicts = CollectionsKt.emptyList();
    private Queue queue = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
    private String currentJoinWindowIdHash = "";
    private String nextStepsMessage = "";
    private String correlationId = "";

    /* JADX INFO: renamed from: partyViewModel$delegate, reason: from kotlin metadata */
    private final Lazy partyViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.g0
        public final Object invoke() {
            return ReviewDetailsFragment.partyViewModel_delegate$lambda$0(this.a);
        }
    });
    private Map<String, Object> eventAttributes = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/ReviewDetailsFragment$Companion;", "", "<init>", "()V", "FINISH_PTR_DELAY", "", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/ReviewDetailsFragment;", "data", "Landroid/os/Bundle;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReviewDetailsFragment newInstance(Bundle data) {
            ReviewDetailsFragment reviewDetailsFragment = new ReviewDetailsFragment();
            reviewDetailsFragment.setArguments(data);
            return reviewDetailsFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JoinQueueErrorResponseStatus.values().length];
            try {
                iArr[JoinQueueErrorResponseStatus.INVALID_GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JoinQueueErrorResponseStatus.PAUSED_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JoinQueueErrorResponseStatus.CLOSED_QUEUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JoinQueueErrorResponseStatus.MAX_PARTY_SIZE_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment$finishSoftRefresh$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment$finishSoftRefresh$1", f = "ReviewDetailsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ReviewDetailsFragment reviewDetailsFragment) {
            RecyclerView recyclerView;
            View childAt;
            Button button;
            Button button2;
            Button button3;
            ConstraintLayout constraintLayout;
            TextView textView;
            Button button4;
            Button button5;
            Button button6;
            ConstraintLayout constraintLayout2;
            RecyclerView recyclerView2;
            View childAt2;
            Button button7;
            Button button8;
            ConstraintLayout constraintLayout3;
            Button button9;
            VqFragmentReviewDetailsBinding binding;
            TextView textView2;
            if (CommonExtensionsKt.isSafe(reviewDetailsFragment)) {
                if (reviewDetailsFragment.maxPartySizeReached && (binding = reviewDetailsFragment.getBinding()) != null && (textView2 = binding.yourPartyAlertText) != null) {
                    textView2.setText(VirtualQueueThemer.getString$default(reviewDetailsFragment.getVqThemer(), VQStringType.ReviewDetailsMaxPartySizeExceeded, MapsKt.mapOf(TuplesKt.to("maxPartySize", Integer.valueOf(reviewDetailsFragment.queue.getMaxPartySize()))), null, false, 12, null));
                }
                if (reviewDetailsFragment.queue.getIsAcceptingJoins()) {
                    VqFragmentReviewDetailsBinding binding2 = reviewDetailsFragment.getBinding();
                    if (binding2 != null && (button9 = binding2.continueButton) != null) {
                        button9.setEnabled(!reviewDetailsFragment.selectedGuests.isEmpty());
                    }
                    VqFragmentReviewDetailsBinding binding3 = reviewDetailsFragment.getBinding();
                    if (binding3 != null && (constraintLayout3 = binding3.updateScreenContainer) != null) {
                        constraintLayout3.setVisibility(8);
                    }
                    VqFragmentReviewDetailsBinding binding4 = reviewDetailsFragment.getBinding();
                    if (binding4 != null && (button8 = binding4.continueButton) != null) {
                        button8.setVisibility(0);
                    }
                    VqFragmentReviewDetailsBinding binding5 = reviewDetailsFragment.getBinding();
                    if (binding5 != null && (button7 = binding5.continueButton) != null) {
                        button7.sendAccessibilityEvent(8);
                    }
                    VqFragmentReviewDetailsBinding binding6 = reviewDetailsFragment.getBinding();
                    if (binding6 == null || (recyclerView2 = binding6.groupList) == null || (childAt2 = recyclerView2.getChildAt(0)) == null) {
                        return;
                    }
                    childAt2.setImportantForAccessibility(1);
                    return;
                }
                if (reviewDetailsFragment.noLinkedGuests) {
                    VqFragmentReviewDetailsBinding binding7 = reviewDetailsFragment.getBinding();
                    if (binding7 != null && (constraintLayout2 = binding7.updateScreenContainer) != null) {
                        constraintLayout2.setVisibility(8);
                    }
                    VqFragmentReviewDetailsBinding binding8 = reviewDetailsFragment.getBinding();
                    if (binding8 != null && (button6 = binding8.refreshButton) != null) {
                        button6.setEnabled(false);
                    }
                    VqFragmentReviewDetailsBinding binding9 = reviewDetailsFragment.getBinding();
                    if (binding9 != null && (button5 = binding9.refreshButton) != null) {
                        button5.setVisibility(0);
                    }
                    VqFragmentReviewDetailsBinding binding10 = reviewDetailsFragment.getBinding();
                    if (binding10 == null || (button4 = binding10.refreshButton) == null) {
                        return;
                    }
                    button4.sendAccessibilityEvent(8);
                    return;
                }
                VqFragmentReviewDetailsBinding binding11 = reviewDetailsFragment.getBinding();
                if (binding11 != null && (textView = binding11.updateScreenWarningText) != null) {
                    textView.setText(reviewDetailsFragment.nextStepsMessage);
                }
                VqFragmentReviewDetailsBinding binding12 = reviewDetailsFragment.getBinding();
                if (binding12 != null && (constraintLayout = binding12.updateScreenContainer) != null) {
                    constraintLayout.setVisibility(0);
                }
                VqFragmentReviewDetailsBinding binding13 = reviewDetailsFragment.getBinding();
                if (binding13 != null && (button3 = binding13.refreshButton) != null) {
                    button3.setEnabled(true);
                }
                VqFragmentReviewDetailsBinding binding14 = reviewDetailsFragment.getBinding();
                if (binding14 != null && (button2 = binding14.refreshButton) != null) {
                    button2.setVisibility(0);
                }
                VqFragmentReviewDetailsBinding binding15 = reviewDetailsFragment.getBinding();
                if (binding15 != null && (button = binding15.refreshButton) != null) {
                    button.sendAccessibilityEvent(8);
                }
                VqFragmentReviewDetailsBinding binding16 = reviewDetailsFragment.getBinding();
                if (binding16 == null || (recyclerView = binding16.groupList) == null || (childAt = recyclerView.getChildAt(0)) == null) {
                    return;
                }
                childAt.setImportantForAccessibility(1);
            }
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReviewDetailsFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Button button;
            Button button2;
            Button button3;
            ConstraintLayout root;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VqFragmentReviewDetailsBinding binding = ReviewDetailsFragment.this.getBinding();
            if (binding != null && (root = binding.getRoot()) != null) {
                final ReviewDetailsFragment reviewDetailsFragment = ReviewDetailsFragment.this;
                Boxing.boxBoolean(root.postDelayed(new Runnable() { // from class: com.disney.wdpro.virtualqueue.core.fragments.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReviewDetailsFragment.AnonymousClass1.invokeSuspend$lambda$0(reviewDetailsFragment);
                    }
                }, ReviewDetailsFragment.FINISH_PTR_DELAY));
            }
            VqFragmentReviewDetailsBinding binding2 = ReviewDetailsFragment.this.getBinding();
            if (binding2 != null && (button3 = binding2.partyHeaderCTAButton) != null) {
                button3.setEnabled(true);
            }
            VqFragmentReviewDetailsBinding binding3 = ReviewDetailsFragment.this.getBinding();
            if (binding3 != null && (button2 = binding3.ineligibleHeaderCTAButton) != null) {
                button2.setEnabled(true);
            }
            VqFragmentReviewDetailsBinding binding4 = ReviewDetailsFragment.this.getBinding();
            if (binding4 != null && (button = binding4.partyHeaderCTAButton) != null) {
                button.setImportantForAccessibility(1);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment$observeViewModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment$observeViewModel$1", f = "ReviewDetailsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nReviewDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewDetailsFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/ReviewDetailsFragment$observeViewModel$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1120:1\n1563#2:1121\n1634#2,3:1122\n774#2:1125\n865#2,2:1126\n1563#2:1128\n1634#2,3:1129\n*S KotlinDebug\n*F\n+ 1 ReviewDetailsFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/ReviewDetailsFragment$observeViewModel$1\n*L\n409#1:1121\n409#1:1122,3\n411#1:1125\n411#1:1126,2\n411#1:1128\n411#1:1129,3\n*E\n"})
    static final class C01181 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C01181(Continuation<? super C01181> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit invokeSuspend$lambda$0(ReviewDetailsFragment reviewDetailsFragment, PartyViewModel.UiState uiState) throws NoWhenBranchMatchedException {
            PtrDisneyContainer ptrDisneyContainer;
            PtrDisneyContainer ptrDisneyContainer2;
            PtrDisneyContainer ptrDisneyContainer3;
            if (uiState instanceof PartyViewModel.UiState.Error) {
                VqFragmentReviewDetailsBinding binding = reviewDetailsFragment.getBinding();
                if (binding != null && (ptrDisneyContainer3 = binding.pullToRefreshContainer) != null) {
                    ptrDisneyContainer3.E();
                }
                reviewDetailsFragment.showGenericErrorMessage();
            } else if (uiState instanceof PartyViewModel.UiState.QueueOpen) {
                PartyViewModel.UiState.QueueOpen queueOpen = (PartyViewModel.UiState.QueueOpen) uiState;
                reviewDetailsFragment.noLinkedGuests = queueOpen.getAllGuests().isEmpty();
                reviewDetailsFragment.selectedGuests = queueOpen.getSelectedGuests();
                reviewDetailsFragment.ineligiblePartyGuests = queueOpen.getIneligiblePartyGuests();
                reviewDetailsFragment.conflictedGuests = queueOpen.getConflictedGuests();
                reviewDetailsFragment.unselectedGuests = queueOpen.getUnselectedGuests();
                reviewDetailsFragment.allGuests = queueOpen.getAllGuests();
                reviewDetailsFragment.queue = queueOpen.getQueue();
                reviewDetailsFragment.isOnboarded = queueOpen.isOnboardedParty();
                reviewDetailsFragment.maxPartySizeReached = reviewDetailsFragment.selectedGuests.size() >= reviewDetailsFragment.queue.getMaxPartySize();
                reviewDetailsFragment.correlationId = queueOpen.getCorrelationId();
                reviewDetailsFragment.conflicts = queueOpen.getConflicts();
                reviewDetailsFragment.handleQueueOpen();
                if (!reviewDetailsFragment.isInitialLoad) {
                    reviewDetailsFragment.setupUI();
                }
                VqFragmentReviewDetailsBinding binding2 = reviewDetailsFragment.getBinding();
                if (binding2 != null && (ptrDisneyContainer2 = binding2.pullToRefreshContainer) != null) {
                    ptrDisneyContainer2.E();
                }
                reviewDetailsFragment.adjustPtrState();
            } else if (uiState instanceof PartyViewModel.UiState.TripQueueOpen) {
                PartyViewModel.UiState.TripQueueOpen tripQueueOpen = (PartyViewModel.UiState.TripQueueOpen) uiState;
                GetTripLinkedGuestsResponse tripResponse = tripQueueOpen.getTripResponse();
                reviewDetailsFragment.queue = tripQueueOpen.getQueue();
                reviewDetailsFragment.correlationId = tripQueueOpen.getCorrelationId();
                reviewDetailsFragment.tripPartyCount = tripResponse.getTripGuests().getGuests().size();
                reviewDetailsFragment.familyFriendsCount = tripResponse.getOtherGuests().getGuests().size();
                List listPlus = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(tripResponse.getTripGuests().getGuests(), tripResponse.getTripGuests().getIneligibleGuests()), tripResponse.getOtherGuests().getGuests()), tripResponse.getOtherGuests().getIneligibleGuests());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
                Iterator it = listPlus.iterator();
                while (it.hasNext()) {
                    arrayList.add(CommonExtensionsKt.toLinkedGuest((TripGuest) it.next()));
                }
                reviewDetailsFragment.allGuests = arrayList;
                List listPlus2 = CollectionsKt.plus(tripResponse.getTripGuests().getGuests(), tripResponse.getOtherGuests().getGuests());
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listPlus2) {
                    if (((TripGuest) obj).getIsSelected()) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(CommonExtensionsKt.toLinkedGuest((TripGuest) it2.next()));
                }
                reviewDetailsFragment.selectedGuests = arrayList3;
                reviewDetailsFragment.noLinkedGuests = reviewDetailsFragment.allGuests.isEmpty();
                reviewDetailsFragment.maxPartySizeReached = reviewDetailsFragment.selectedGuests.size() >= reviewDetailsFragment.queue.getMaxPartySize();
                reviewDetailsFragment.handleQueueOpen();
                if (!reviewDetailsFragment.isInitialLoad) {
                    reviewDetailsFragment.setupUI();
                }
                VqFragmentReviewDetailsBinding binding3 = reviewDetailsFragment.getBinding();
                if (binding3 != null && (ptrDisneyContainer = binding3.pullToRefreshContainer) != null) {
                    ptrDisneyContainer.E();
                }
                reviewDetailsFragment.adjustPtrState();
            } else if (uiState instanceof PartyViewModel.UiState.JoinQueue) {
                reviewDetailsFragment.onJoinQueueSuccess(((PartyViewModel.UiState.JoinQueue) uiState).getResponse());
            } else if (uiState instanceof PartyViewModel.UiState.JoinError) {
                reviewDetailsFragment.onJoinQueueError(((PartyViewModel.UiState.JoinError) uiState).getErrorResponse());
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReviewDetailsFragment.this.new C01181(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SingleLiveEvent<PartyViewModel.UiState> state = ReviewDetailsFragment.this.getPartyViewModel().getState();
            androidx.lifecycle.e0 viewLifecycleOwner = ReviewDetailsFragment.this.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            final ReviewDetailsFragment reviewDetailsFragment = ReviewDetailsFragment.this;
            state.observe(viewLifecycleOwner, new ReviewDetailsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.i0
                public final Object invoke(Object obj2) {
                    return ReviewDetailsFragment.C01181.invokeSuspend$lambda$0(reviewDetailsFragment, (PartyViewModel.UiState) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustPtrState() {
        if (this.noLinkedGuests) {
            updateIsPtrEnabled(false);
            return;
        }
        if (!this.queue.getIsAcceptingJoins() && this.queue.getIsAcceptingPartyCreation()) {
            updateIsPtrEnabled(true);
            return;
        }
        if (this.queue.getIsAcceptingJoins() && this.queue.getIsAcceptingPartyCreation()) {
            updateIsPtrEnabled(false);
        } else {
            if (this.queue.getIsAcceptingJoins() || this.queue.getIsAcceptingPartyCreation()) {
                return;
            }
            updateIsPtrEnabled(false);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void finishSoftRefresh() throws NoWhenBranchMatchedException {
        LinearLayout linearLayout;
        VistaRadialLoader vistaRadialLoader;
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.launchingLoader) != null) {
            vistaRadialLoader.stop();
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 != null && (linearLayout = binding2.launchingContainer) != null) {
            linearLayout.setVisibility(8);
        }
        if (this.isDifferentJoinWindow || this.maxPartyChanged || this.shouldRefreshUI) {
            setupUI();
        }
        sendAnnouncementEvent(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdated, null, false, 6, null));
        kotlinx.coroutines.i.d(this, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
        setRefreshMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VqFragmentReviewDetailsBinding getBinding() {
        return (VqFragmentReviewDetailsBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PartyViewModel getPartyViewModel() {
        return (PartyViewModel) this.partyViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleQueueOpen() throws NoWhenBranchMatchedException {
        TextView textView;
        ConstraintLayout constraintLayout;
        if (this.isInitialLoad) {
            this.currentJoinWindowIdHash = this.queue.getJoinWindowIdHash();
            this.currentMaxParty = this.queue.getMaxPartySize();
        } else {
            if (!Intrinsics.areEqual(this.currentJoinWindowIdHash, this.queue.getJoinWindowIdHash())) {
                this.isDifferentJoinWindow = true;
            }
            if (this.currentMaxParty != this.queue.getMaxPartySize()) {
                this.maxPartyChanged = true;
            }
        }
        String nextScheduledOpenTime = this.queue.getNextScheduledOpenTime();
        this.queueOpenTime = getFacilityUtils().formatDisplayableTime(nextScheduledOpenTime);
        this.nextStepsMessage = (nextScheduledOpenTime == null || nextScheduledOpenTime.length() == 0) ? VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdateScreenWarningMessageDefault, null, false, 6, null) : VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdateScreenWarningMessage, MapsKt.mapOf(TuplesKt.to("time", this.queueOpenTime)), null, false, 12, null);
        if (!this.isInitialLoad) {
            if (this.queue.getIsAcceptingPartyCreation()) {
                if (CommonExtensionsKt.isSafe(this)) {
                    finishSoftRefresh();
                    return;
                }
                return;
            } else {
                VqFragmentReviewDetailsBinding binding = getBinding();
                if (binding != null && (textView = binding.updateScreenWarningText) != null) {
                    textView.setText(this.nextStepsMessage);
                }
                showQueueClosedErrorMessage();
                return;
            }
        }
        setupUI();
        String string$default = !this.unselectedGuests.isEmpty() ? VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsIneligibleGuestsWarningText, null, false, 6, null) : "";
        if (this.isTripsFlow) {
            VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
            int i = this.familyFriendsCount;
            int i2 = this.tripPartyCount;
            Queue queue = this.queue;
            String simpleName = ReviewDetailsFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            virtualQueueAnalytics.trackTripsReviewDetailsLoad(i, i2, queue, simpleName);
        } else {
            VirtualQueueAnalytics virtualQueueAnalytics2 = getVirtualQueueAnalytics();
            List<LinkedGuest> list = this.allGuests;
            int size = this.selectedGuests.size();
            Queue queue2 = this.queue;
            String simpleName2 = ReviewDetailsFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            virtualQueueAnalytics2.trackReviewDetailsLoad(list, size, queue2, string$default, simpleName2);
        }
        this.eventAttributes.put(PerformanceTrackingAttribute.LINKED_GUESTS.getAttrName(), Integer.valueOf(this.allGuests.size()));
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_START.getAttrName(), Integer.valueOf(this.selectedGuests.size()));
        this.eventAttributes.put(PerformanceTrackingAttribute.UNSELECTED_GUESTS_START.getAttrName(), Integer.valueOf(this.unselectedGuests.size()));
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 != null && (constraintLayout = binding2.reviewContainer) != null) {
            PerformanceTracking.logLoadTime$default(getPerformanceTracking(), PerformanceTrackingScreenName.REVIEW_DETAILS_SCREEN, constraintLayout, this.correlationId, false, false, 16, null);
        }
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void joinQueue(List<LinkedGuest> selectedGuests) throws NoWhenBranchMatchedException {
        LinearLayout linearLayout;
        VistaRadialLoader vistaRadialLoader;
        FrameLayout frameLayout;
        VistaRadialLoader vistaRadialLoader2;
        VistaRadialLoader vistaRadialLoader3;
        Button button;
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setEnabled(false);
        }
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyJoinLoading, null, false, 6, null);
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 != null && (vistaRadialLoader3 = binding2.loader) != null) {
            vistaRadialLoader3.stop();
        }
        VqFragmentReviewDetailsBinding binding3 = getBinding();
        if (binding3 != null && (vistaRadialLoader2 = binding3.loader) != null) {
            vistaRadialLoader2.q(new VistaRadialLoaderModel(null, new VistaRadialLoaderTextModel(string$default, string$default, null, 4, null), r80.h.MEDIUM, r80.f.STACKED, r80.d.LOTTIE, null, null, 97, null), new LoaderReportModel("VqReviewDetailsLoader", Reflection.getOrCreateKotlinClass(ReviewDetailsFragment.class).getSimpleName(), qm.r.c.MA, qm.r.b.FULL, null, 16, null));
        }
        VqFragmentReviewDetailsBinding binding4 = getBinding();
        if (binding4 != null && (frameLayout = binding4.loaderOverlay) != null) {
            frameLayout.setVisibility(0);
        }
        VqFragmentReviewDetailsBinding binding5 = getBinding();
        if (binding5 != null && (vistaRadialLoader = binding5.loader) != null) {
            vistaRadialLoader.B();
        }
        VqFragmentReviewDetailsBinding binding6 = getBinding();
        if (binding6 != null && (linearLayout = binding6.reviewDetailsScrollContainer) != null) {
            linearLayout.setVisibility(8);
        }
        ArrayList arrayListH = com.google.common.collect.u0.h();
        Iterator<LinkedGuest> it = selectedGuests.iterator();
        while (it.hasNext()) {
            arrayListH.add(it.next().getGuestId());
        }
        if (this.isTripsFlow) {
            getVirtualQueueAnalytics().trackTripsReviewDetailsContinue(selectedGuests.size(), this.familyFriendsCount, this.tripPartyCount, this.queue);
        } else {
            getVirtualQueueAnalytics().trackGetInLine(this.allGuests, this.queue, selectedGuests.size());
        }
        PartyViewModel partyViewModel = getPartyViewModel();
        String str = this.queueId;
        Intrinsics.checkNotNull(arrayListH);
        partyViewModel.onJoinQueue(str, arrayListH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void loadLinkedTickets() throws NoWhenBranchMatchedException {
        LinearLayout linearLayout;
        VistaRadialLoader vistaRadialLoader;
        FrameLayout frameLayout;
        Button button;
        Button button2;
        Button button3;
        Button button4;
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (button4 = binding.continueButton) != null) {
            button4.setEnabled(false);
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 != null && (button3 = binding2.refreshButton) != null) {
            button3.setEnabled(false);
        }
        VqFragmentReviewDetailsBinding binding3 = getBinding();
        if (binding3 != null && (button2 = binding3.continueButton) != null) {
            button2.setVisibility(8);
        }
        VqFragmentReviewDetailsBinding binding4 = getBinding();
        if (binding4 != null && (button = binding4.refreshButton) != null) {
            button.setVisibility(8);
        }
        VqFragmentReviewDetailsBinding binding5 = getBinding();
        if (binding5 != null && (frameLayout = binding5.loaderOverlay) != null) {
            frameLayout.setVisibility(0);
        }
        VqFragmentReviewDetailsBinding binding6 = getBinding();
        if (binding6 != null && (vistaRadialLoader = binding6.loader) != null) {
            vistaRadialLoader.B();
        }
        VqFragmentReviewDetailsBinding binding7 = getBinding();
        if (binding7 != null && (linearLayout = binding7.reviewDetailsScrollContainer) != null) {
            linearLayout.setVisibility(8);
        }
        PartyViewModel.getLinkedGuests$default(getPartyViewModel(), this.queueId, this.isDeepLinkedFlow, null, this.isTripsFlow, 4, null);
    }

    private final void observeViewModel() {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01181(null), 3, (Object) null);
        getPartyViewModel().getParkNameLiveData().observe(getViewLifecycleOwner(), new ReviewDetailsFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.f0
            public final Object invoke(Object obj) {
                return ReviewDetailsFragment.observeViewModel$lambda$0(this.a, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$0(ReviewDetailsFragment reviewDetailsFragment, String str) {
        VqFragmentReviewDetailsBinding binding = reviewDetailsFragment.getBinding();
        TextView textView = binding != null ? binding.queueParkTextView : null;
        if (str != null) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(str);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onJoinQueueError(JoinQueueErrorResponse errorResponse) throws NoWhenBranchMatchedException {
        FrameLayout frameLayout;
        VistaRadialLoader vistaRadialLoader;
        CommonExtensionsKt.refreshTipBoard(this);
        int i = WhenMappings.$EnumSwitchMapping$0[errorResponse.getResponseStatus().ordinal()];
        if (i == 1) {
            showConflictScreen(this.selectedGuests, errorResponse.getConflicts());
        } else if (i == 2 || i == 3) {
            showQueueClosedErrorMessage();
        } else if (i == 4) {
            showMaxPartySizeExceededErrorMessage(errorResponse.getErrorData().getOrDefault("maxPartySize", Integer.valueOf(this.queue.getMaxPartySize())).intValue());
        } else if (errorResponse.getHttpStatus() == 429) {
            showTryAgainErrorMessage();
        } else {
            showGenericErrorMessage();
        }
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_FAILURE.getAttrName());
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.selectedGuests.size()));
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.JOIN_FLOW_TIME, this.eventAttributes);
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.loader) != null) {
            vistaRadialLoader.stop();
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 == null || (frameLayout = binding2.loaderOverlay) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onJoinQueueSuccess(GetPositionsResponse response) throws NoWhenBranchMatchedException {
        FrameLayout frameLayout;
        VistaRadialLoader vistaRadialLoader;
        getVirtualQueueAnalytics().trackLocation(getLocationMonitor());
        showConfirmation(response);
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_SUCCESS.getAttrName());
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.selectedGuests.size()));
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.JOIN_FLOW_TIME, this.eventAttributes);
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.loader) != null) {
            vistaRadialLoader.stop();
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 == null || (frameLayout = binding2.loaderOverlay) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$0(ReviewDetailsFragment reviewDetailsFragment) throws NoWhenBranchMatchedException {
        reviewDetailsFragment.joinQueue(reviewDetailsFragment.selectedGuests);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$1(ReviewDetailsFragment reviewDetailsFragment) throws NoWhenBranchMatchedException {
        reviewDetailsFragment.getVirtualQueueAnalytics().trackReviewDetailsRefresh(reviewDetailsFragment.queue, true);
        reviewDetailsFragment.startSoftRefresh();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(ReviewDetailsFragment reviewDetailsFragment) {
        reviewDetailsFragment.showCreateParty(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(ReviewDetailsFragment reviewDetailsFragment) {
        reviewDetailsFragment.showCreateParty(!reviewDetailsFragment.queue.getIsPlanningPartyPreselectionEnabled());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyViewModel partyViewModel_delegate$lambda$0(ReviewDetailsFragment reviewDetailsFragment) {
        return (PartyViewModel) v1.d(reviewDetailsFragment.requireActivity(), reviewDetailsFragment.getViewModelFactory()).a(PartyViewModel.class);
    }

    private final void sendAnnouncementEvent(String textToAnnounce) {
        Object systemService = requireContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(ReviewDetailsFragment.class.getName());
            accessibilityEventObtain.setPackageName(requireContext().getPackageName());
            accessibilityEventObtain.getText().add(textToAnnounce);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    private final void setRefreshMessage() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        if (!this.isInitialLoad) {
            String str = new SimpleDateFormat(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesLastUpdatedDateFormat, null, false, 6, null), Locale.US).format(new Date());
            VqFragmentReviewDetailsBinding binding = getBinding();
            if (binding != null && (textView2 = binding.refreshMessage) != null) {
                textView2.setVisibility(0);
            }
            VqFragmentReviewDetailsBinding binding2 = getBinding();
            if (binding2 != null && (textView = binding2.refreshMessage) != null) {
                textView.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesLoadingLastUpdated, MapsKt.mapOf(TuplesKt.to(APIConstants.UrlParams.DATE, str)), null, false, 12, null));
            }
            sendAnnouncementEvent(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdated, null, false, 6, null));
            return;
        }
        if (StringsKt.isBlank(this.queueOpenTime)) {
            VqFragmentReviewDetailsBinding binding3 = getBinding();
            if (binding3 == null || (textView3 = binding3.refreshMessage) == null) {
                return;
            }
            textView3.setVisibility(8);
            return;
        }
        VqFragmentReviewDetailsBinding binding4 = getBinding();
        if (binding4 != null && (textView5 = binding4.refreshMessage) != null) {
            textView5.setVisibility(0);
        }
        VqFragmentReviewDetailsBinding binding5 = getBinding();
        if (binding5 == null || (textView4 = binding5.refreshMessage) == null) {
            return;
        }
        textView4.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsRefreshMessage, MapsKt.mapOf(TuplesKt.to("time", this.queueOpenTime)), null, false, 12, null));
    }

    private final String setupHeightRestrictions(Facility facility) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        List<FacilityFacet> facets;
        if (facility != null && (facets = facility.getFacets()) != null) {
            for (FacilityFacet facilityFacet : facets) {
                if (Intrinsics.areEqual(facilityFacet.getCategory(), "height")) {
                    String value = facilityFacet.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    this.heightRes = value;
                }
            }
        }
        if (this.heightRes.length() == 0) {
            this.heightRes = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.SelectQueueHeightRestrictions, this.queue.getContentId(), false, 4, null);
        }
        if (this.heightRes.length() > 0) {
            VqFragmentReviewDetailsBinding binding = getBinding();
            if (binding != null && (textView3 = binding.heightRestrictions) != null) {
                textView3.setVisibility(0);
            }
            VqFragmentReviewDetailsBinding binding2 = getBinding();
            if (binding2 != null && (textView2 = binding2.heightRestrictions) != null) {
                textView2.setText(this.heightRes);
            }
        } else {
            VqFragmentReviewDetailsBinding binding3 = getBinding();
            if (binding3 != null && (textView = binding3.heightRestrictions) != null) {
                textView.setVisibility(8);
            }
        }
        return StringsKt.replace$default(this.heightRes, VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.SelectQueueInchesToReplaceAccessibility, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.SelectQueueInchesAccessibility, this.queue.getContentId(), false, 4, null), false, 4, (Object) null);
    }

    private final void setupQueueState() {
        Button button;
        Button button2;
        Button button3;
        TextView textView;
        ConstraintLayout constraintLayout;
        Button button4;
        Button button5;
        Button button6;
        TextView textView2;
        ConstraintLayout constraintLayout2;
        Button button7;
        Button button8;
        Button button9;
        TextView textView3;
        ConstraintLayout constraintLayout3;
        Button button10;
        TextView textView4;
        Button button11;
        ConstraintLayout constraintLayout4;
        if (this.queue.getIsAcceptingJoins()) {
            VqFragmentReviewDetailsBinding binding = getBinding();
            if (binding != null && (constraintLayout4 = binding.updateScreenContainer) != null) {
                constraintLayout4.setVisibility(8);
            }
            VqFragmentReviewDetailsBinding binding2 = getBinding();
            if (binding2 != null && (button11 = binding2.continueButton) != null) {
                button11.setVisibility(0);
            }
            VqFragmentReviewDetailsBinding binding3 = getBinding();
            if (binding3 != null && (textView4 = binding3.refreshMessage) != null) {
                textView4.setVisibility(8);
            }
            VqFragmentReviewDetailsBinding binding4 = getBinding();
            if (binding4 == null || (button10 = binding4.refreshButton) == null) {
                return;
            }
            button10.setVisibility(8);
            return;
        }
        if (this.noLinkedGuests) {
            VqFragmentReviewDetailsBinding binding5 = getBinding();
            if (binding5 != null && (constraintLayout3 = binding5.updateScreenContainer) != null) {
                constraintLayout3.setVisibility(8);
            }
            VqFragmentReviewDetailsBinding binding6 = getBinding();
            if (binding6 != null && (textView3 = binding6.refreshMessage) != null) {
                textView3.setVisibility(8);
            }
            VqFragmentReviewDetailsBinding binding7 = getBinding();
            if (binding7 != null && (button9 = binding7.continueButton) != null) {
                button9.setVisibility(8);
            }
            VqFragmentReviewDetailsBinding binding8 = getBinding();
            if (binding8 != null && (button8 = binding8.refreshButton) != null) {
                button8.setVisibility(0);
            }
            VqFragmentReviewDetailsBinding binding9 = getBinding();
            if (binding9 == null || (button7 = binding9.refreshButton) == null) {
                return;
            }
            button7.setEnabled(false);
            return;
        }
        if (getQueueStateManagement().isQueueInEarlyPartyCreationMode(this.queue)) {
            VqFragmentReviewDetailsBinding binding10 = getBinding();
            if (binding10 != null && (constraintLayout2 = binding10.updateScreenContainer) != null) {
                constraintLayout2.setVisibility(0);
            }
            VqFragmentReviewDetailsBinding binding11 = getBinding();
            if (binding11 != null && (textView2 = binding11.refreshMessage) != null) {
                textView2.setVisibility(0);
            }
            VqFragmentReviewDetailsBinding binding12 = getBinding();
            if (binding12 != null && (button6 = binding12.continueButton) != null) {
                button6.setVisibility(8);
            }
            VqFragmentReviewDetailsBinding binding13 = getBinding();
            if (binding13 != null && (button5 = binding13.refreshButton) != null) {
                button5.setVisibility(0);
            }
            VqFragmentReviewDetailsBinding binding14 = getBinding();
            if (binding14 == null || (button4 = binding14.refreshButton) == null) {
                return;
            }
            button4.setEnabled(true);
            return;
        }
        VqFragmentReviewDetailsBinding binding15 = getBinding();
        if (binding15 != null && (constraintLayout = binding15.updateScreenContainer) != null) {
            constraintLayout.setVisibility(8);
        }
        VqFragmentReviewDetailsBinding binding16 = getBinding();
        if (binding16 != null && (textView = binding16.refreshMessage) != null) {
            textView.setVisibility(8);
        }
        VqFragmentReviewDetailsBinding binding17 = getBinding();
        if (binding17 != null && (button3 = binding17.continueButton) != null) {
            button3.setVisibility(0);
        }
        VqFragmentReviewDetailsBinding binding18 = getBinding();
        if (binding18 != null && (button2 = binding18.refreshButton) != null) {
            button2.setVisibility(8);
        }
        VqFragmentReviewDetailsBinding binding19 = getBinding();
        if (binding19 == null || (button = binding19.refreshButton) == null) {
            return;
        }
        button.setEnabled(false);
    }

    private final void setupQueueSubpark(Queue queue) {
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NonAttractionLocatedAt, queue.getContentId(), false, 4, null);
        String string$default2 = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NonAttractionSubpark, queue.getContentId(), false, 4, null);
        if (StringsKt.isBlank(string$default2)) {
            VqFragmentReviewDetailsBinding binding = getBinding();
            if (binding == null || (linearLayout2 = binding.subParkContainer) == null) {
                return;
            }
            linearLayout2.setVisibility(8);
            return;
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 != null && (linearLayout = binding2.subParkContainer) != null) {
            linearLayout.setVisibility(0);
        }
        VqFragmentReviewDetailsBinding binding3 = getBinding();
        if (binding3 != null && (textView2 = binding3.locatedAtTextView) != null) {
            textView2.setText(string$default);
        }
        VqFragmentReviewDetailsBinding binding4 = getBinding();
        if (binding4 == null || (textView = binding4.queueSubParkTextView) == null) {
            return;
        }
        textView.setText(string$default2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setupUI() throws NoWhenBranchMatchedException {
        String ancestorThemePark;
        TextView textView;
        TextView textView2;
        TextView textView3;
        LinearLayout linearLayout;
        Button button;
        View view;
        LinearLayout linearLayout2;
        Button button2;
        FrameLayout frameLayout;
        Button button3;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        FrameLayout frameLayout2;
        Button button4;
        ConstraintLayout constraintLayout3;
        ConstraintLayout constraintLayout4;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        FrameLayout frameLayout3;
        ConstraintLayout constraintLayout5;
        ConstraintLayout constraintLayout6;
        TextView textView10;
        TextView textView11;
        ConstraintLayout constraintLayout7;
        ConstraintLayout constraintLayout8;
        TextView textView12;
        TextView textView13;
        View view2;
        FrameLayout frameLayout4;
        TextView textView14;
        Button button5;
        VqFragmentReviewDetailsBinding binding;
        LinearLayout linearLayout3;
        FrameLayout frameLayout5;
        VistaRadialLoader vistaRadialLoader;
        Button button6;
        Button button7;
        ConstraintLayout constraintLayout9;
        TextView textView15;
        TextView textView16;
        TextView textView17;
        TextView textView18;
        TextView textView19;
        FrameLayout frameLayout6;
        TextView textView20;
        ConstraintLayout constraintLayout10;
        ConstraintLayout constraintLayout11;
        TextView textView21;
        TextView textView22;
        Button button8;
        Button button9;
        TextView textView23;
        TextView textView24;
        LinearLayout linearLayout4;
        Button button10;
        TextView textView25;
        TextView textView26;
        Button button11;
        ConstraintLayout constraintLayout12;
        FrameLayout frameLayout7;
        LinearLayout linearLayout5;
        TextView textView27;
        TextView textView28;
        TextView textView29;
        TextView textView30;
        TextView textView31;
        Resources resources;
        TextView textView32;
        TextView textView33;
        TextView textView34;
        PartyListAdapter partyListAdapter = this.partyAdapter;
        if (partyListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partyAdapter");
            partyListAdapter = null;
        }
        partyListAdapter.setParty(this.selectedGuests);
        CreatePartyMainAdapter createPartyMainAdapter = this.ineligibleAdapter;
        if (createPartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ineligibleAdapter");
            createPartyMainAdapter = null;
        }
        List<LinkedGuest> list = this.ineligiblePartyGuests;
        List<Conflict> list2 = this.conflicts;
        Queue queue = this.queue;
        Facility facility = getFacilityUtils().getFacility(this.queue.getExternalDefinitionId());
        if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        createPartyMainAdapter.displayIneligibleGuestsItemOnly(list, list2, queue, ancestorThemePark);
        getActivityActions().setTitle(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsHeader, null, false, 6, null), getQueueStateManagement().isQueueInEarlyPartyCreationMode(this.queue));
        Facility facility2 = getFacilityUtils().getFacility(this.queue.getExternalDefinitionId());
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 != null && (textView34 = binding2.virtualQueueTitle) != null) {
            textView34.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsVQHeaderTitle, null, false, 6, null));
            Unit unit = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding3 = getBinding();
        if (binding3 != null && (textView33 = binding3.queueTitle) != null) {
            textView33.setText(this.queue.getName());
            Unit unit2 = Unit.INSTANCE;
        }
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NonAttractionHeight, this.queue.getContentId(), false, 4, null);
        if (Intrinsics.areEqual(string$default, VirtualQueueConstants.NO_HEIGHT)) {
            VqFragmentReviewDetailsBinding binding4 = getBinding();
            if (binding4 != null && (textView32 = binding4.heightRestrictions) != null) {
                textView32.setVisibility(8);
                Unit unit3 = Unit.INSTANCE;
            }
        } else if (string$default.length() > 0) {
            VqFragmentReviewDetailsBinding binding5 = getBinding();
            if (binding5 != null && (textView3 = binding5.heightRestrictions) != null) {
                textView3.setText(string$default);
                Unit unit4 = Unit.INSTANCE;
            }
        } else {
            String str = setupHeightRestrictions(facility2);
            VqFragmentReviewDetailsBinding binding6 = getBinding();
            if (binding6 != null && (textView2 = binding6.heightRestrictions) != null) {
                textView2.setText(this.heightRes);
                Unit unit5 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding7 = getBinding();
            if (binding7 != null && (textView = binding7.heightRestrictions) != null) {
                textView.setContentDescription(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyGuestMustBeAccessibility, MapsKt.mapOf(TuplesKt.to("heightRestriction", str)), null, false, 12, null));
                Unit unit6 = Unit.INSTANCE;
            }
        }
        setupQueuePark(facility2);
        setupQueueSubpark(this.queue);
        Date time = Calendar.getInstance(getFacilityUtils().getTimezone()).getTime();
        Context context = getContext();
        String str2 = new SimpleDateFormat((context == null || (resources = context.getResources()) == null) ? null : resources.getString(R.string.format_date)).format(time);
        VqFragmentReviewDetailsBinding binding8 = getBinding();
        if (binding8 != null && (textView31 = binding8.validOnText) != null) {
            textView31.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsValidOn, MapsKt.mapOf(TuplesKt.to(APIConstants.UrlParams.DATE, str2)), null, false, 12, null));
            Unit unit7 = Unit.INSTANCE;
        }
        if (this.queue.getHowToEnterMessage().length() > 0) {
            VqFragmentReviewDetailsBinding binding9 = getBinding();
            if (binding9 != null && (textView30 = binding9.howToEnterTitle) != null) {
                textView30.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsHowToEnterTitle, null, false, 6, null));
                Unit unit8 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding10 = getBinding();
            if (binding10 != null && (textView29 = binding10.howToEnterDetail) != null) {
                textView29.setText(this.queue.getHowToEnterMessage());
                Unit unit9 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding11 = getBinding();
            if (binding11 != null && (linearLayout5 = binding11.howToEnter) != null) {
                VqFragmentReviewDetailsBinding binding12 = getBinding();
                CharSequence text = (binding12 == null || (textView28 = binding12.howToEnterTitle) == null) ? null : textView28.getText();
                VqFragmentReviewDetailsBinding binding13 = getBinding();
                CharSequence text2 = (binding13 == null || (textView27 = binding13.howToEnterDetail) == null) ? null : textView27.getText();
                StringBuilder sb = new StringBuilder();
                sb.append((Object) text);
                sb.append((Object) text2);
                linearLayout5.setContentDescription(sb.toString());
                Unit unit10 = Unit.INSTANCE;
            }
        } else {
            VqFragmentReviewDetailsBinding binding14 = getBinding();
            if (binding14 != null && (linearLayout = binding14.howToEnter) != null) {
                linearLayout.setVisibility(8);
                Unit unit11 = Unit.INSTANCE;
            }
        }
        VqFragmentReviewDetailsBinding binding15 = getBinding();
        if (binding15 != null && (frameLayout7 = binding15.groupParent) != null) {
            frameLayout7.setVisibility(8);
            Unit unit12 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding16 = getBinding();
        if (binding16 != null && (constraintLayout12 = binding16.yourPartyWarningContainer) != null) {
            constraintLayout12.setVisibility(8);
            Unit unit13 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding17 = getBinding();
        if (binding17 != null && (button11 = binding17.continueButton) != null) {
            button11.setEnabled(false);
            Unit unit14 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding18 = getBinding();
        if (binding18 != null && (textView26 = binding18.yourPartyHeaderText) != null) {
            textView26.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsYourPartyHeader, null, false, 6, null));
            Unit unit15 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding19 = getBinding();
        if (binding19 != null && (textView25 = binding19.yourPartyCountText) != null) {
            textView25.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsYourPartySizeHeader, MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, Integer.valueOf(this.selectedGuests.size()))), null, false, 12, null));
            Unit unit16 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding20 = getBinding();
        if (binding20 != null && (button10 = binding20.partyHeaderCTAButton) != null) {
            button10.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsChangePartyCta, null, false, 6, null));
            Unit unit17 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding21 = getBinding();
        if (binding21 != null && (linearLayout4 = binding21.partyGroup) != null) {
            linearLayout4.setContentDescription(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyYourPartyHeaderAccessibility, MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, Integer.valueOf(this.selectedGuests.size()))), null, false, 12, null));
            Unit unit18 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding22 = getBinding();
        if (binding22 != null && (textView24 = binding22.yourPartyAlertIcon) != null) {
            textView24.setText(VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.ReviewDetailsSelectGuestsIcon, null, 2, null));
            Unit unit19 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding23 = getBinding();
        if (binding23 != null && (textView23 = binding23.ineligibleHeaderText) != null) {
            textView23.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsIneligibleGuestsHeader, null, false, 6, null));
            Unit unit20 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding24 = getBinding();
        if (binding24 != null && (button9 = binding24.ineligibleHeaderCTAButton) != null) {
            button9.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsChangePartyCta, null, false, 6, null));
            Unit unit21 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding25 = getBinding();
        if (binding25 != null && (button8 = binding25.ineligibleHeaderCTAButton) != null) {
            button8.setVisibility(8);
            Unit unit22 = Unit.INSTANCE;
        }
        if (this.noLinkedGuests) {
            VqFragmentReviewDetailsBinding binding26 = getBinding();
            if (binding26 != null && (textView22 = binding26.yourPartyAlertText) != null) {
                textView22.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsNoLinkedTickets, null, false, 6, null));
                Unit unit23 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding27 = getBinding();
            if (binding27 != null && (constraintLayout11 = binding27.yourPartyWarningContainer) != null) {
                VirtualQueueThemer vqThemer = getVqThemer();
                VQStringType vQStringType = VQStringType.ReviewDetailsImportantAccessibility;
                VqFragmentReviewDetailsBinding binding28 = getBinding();
                constraintLayout11.setContentDescription(VirtualQueueThemer.getString$default(vqThemer, vQStringType, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, String.valueOf((binding28 == null || (textView21 = binding28.yourPartyAlertText) == null) ? null : textView21.getText()))), null, false, 12, null));
                Unit unit24 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding29 = getBinding();
            if (binding29 != null && (constraintLayout10 = binding29.yourPartyWarningContainer) != null) {
                constraintLayout10.setVisibility(0);
                Unit unit25 = Unit.INSTANCE;
            }
        } else if (this.selectedGuests.isEmpty() && this.isOnboarded) {
            VqFragmentReviewDetailsBinding binding30 = getBinding();
            if (binding30 != null && (textView13 = binding30.yourPartyAlertText) != null) {
                textView13.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsSelectGuestsWarningText, null, false, 6, null));
                Unit unit26 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding31 = getBinding();
            if (binding31 != null && (constraintLayout8 = binding31.yourPartyWarningContainer) != null) {
                VirtualQueueThemer vqThemer2 = getVqThemer();
                VQStringType vQStringType2 = VQStringType.ReviewDetailsImportantAccessibility;
                VqFragmentReviewDetailsBinding binding32 = getBinding();
                constraintLayout8.setContentDescription(VirtualQueueThemer.getString$default(vqThemer2, vQStringType2, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, String.valueOf((binding32 == null || (textView12 = binding32.yourPartyAlertText) == null) ? null : textView12.getText()))), null, false, 12, null));
                Unit unit27 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding33 = getBinding();
            if (binding33 != null && (constraintLayout7 = binding33.yourPartyWarningContainer) != null) {
                constraintLayout7.setVisibility(0);
                Unit unit28 = Unit.INSTANCE;
            }
        } else if (this.selectedGuests.isEmpty() && !this.isOnboarded) {
            VqFragmentReviewDetailsBinding binding34 = getBinding();
            if (binding34 != null && (textView11 = binding34.yourPartyAlertText) != null) {
                textView11.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsNoEligibleGuestsWarning, null, false, 6, null));
                Unit unit29 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding35 = getBinding();
            if (binding35 != null && (constraintLayout6 = binding35.yourPartyWarningContainer) != null) {
                VirtualQueueThemer vqThemer3 = getVqThemer();
                VQStringType vQStringType3 = VQStringType.ReviewDetailsImportantAccessibility;
                VqFragmentReviewDetailsBinding binding36 = getBinding();
                constraintLayout6.setContentDescription(VirtualQueueThemer.getString$default(vqThemer3, vQStringType3, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, String.valueOf((binding36 == null || (textView10 = binding36.yourPartyAlertText) == null) ? null : textView10.getText()))), null, false, 12, null));
                Unit unit30 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding37 = getBinding();
            if (binding37 != null && (constraintLayout5 = binding37.yourPartyWarningContainer) != null) {
                constraintLayout5.setVisibility(0);
                Unit unit31 = Unit.INSTANCE;
            }
        } else if (!this.selectedGuests.isEmpty() && this.maxPartySizeReached) {
            VqFragmentReviewDetailsBinding binding38 = getBinding();
            if (binding38 != null && (frameLayout3 = binding38.groupParent) != null) {
                frameLayout3.setVisibility(0);
                Unit unit32 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding39 = getBinding();
            if (binding39 != null && (textView9 = binding39.yourPartyAlertIcon) != null) {
                textView9.setText(VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.ReviewDetailsIneligibleGuestsIcon, null, 2, null));
                Unit unit33 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding40 = getBinding();
            if (binding40 != null && (textView8 = binding40.yourPartyAlertText) != null) {
                textView8.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsMaxPartySizeExceeded, MapsKt.mapOf(TuplesKt.to("maxPartySize", Integer.valueOf(this.queue.getMaxPartySize()))), null, false, 12, null));
                Unit unit34 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding41 = getBinding();
            if (binding41 != null && (constraintLayout4 = binding41.yourPartyWarningContainer) != null) {
                VirtualQueueThemer vqThemer4 = getVqThemer();
                VQStringType vQStringType4 = VQStringType.ReviewDetailsImportantAccessibility;
                VqFragmentReviewDetailsBinding binding42 = getBinding();
                constraintLayout4.setContentDescription(VirtualQueueThemer.getString$default(vqThemer4, vQStringType4, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, String.valueOf((binding42 == null || (textView7 = binding42.yourPartyAlertText) == null) ? null : textView7.getText()))), null, false, 12, null));
                Unit unit35 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding43 = getBinding();
            if (binding43 != null && (constraintLayout3 = binding43.yourPartyWarningContainer) != null) {
                constraintLayout3.setVisibility(0);
                Unit unit36 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding44 = getBinding();
            if (binding44 != null && (button4 = binding44.continueButton) != null) {
                button4.setEnabled(true);
                Unit unit37 = Unit.INSTANCE;
            }
        } else if (!this.conflictedGuests.isEmpty() && !this.isOnboarded) {
            VqFragmentReviewDetailsBinding binding45 = getBinding();
            if (binding45 != null && (frameLayout2 = binding45.groupParent) != null) {
                frameLayout2.setVisibility(0);
                Unit unit38 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding46 = getBinding();
            if (binding46 != null && (textView6 = binding46.yourPartyAlertIcon) != null) {
                textView6.setText(VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.ReviewDetailsIneligibleGuestsIcon, null, 2, null));
                Unit unit39 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding47 = getBinding();
            if (binding47 != null && (textView5 = binding47.yourPartyAlertText) != null) {
                textView5.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsIneligibleGuestsWarningText, null, false, 6, null));
                Unit unit40 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding48 = getBinding();
            if (binding48 != null && (constraintLayout2 = binding48.yourPartyWarningContainer) != null) {
                VirtualQueueThemer vqThemer5 = getVqThemer();
                VQStringType vQStringType5 = VQStringType.ReviewDetailsImportantAccessibility;
                VqFragmentReviewDetailsBinding binding49 = getBinding();
                constraintLayout2.setContentDescription(VirtualQueueThemer.getString$default(vqThemer5, vQStringType5, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, String.valueOf((binding49 == null || (textView4 = binding49.yourPartyAlertText) == null) ? null : textView4.getText()))), null, false, 12, null));
                Unit unit41 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding50 = getBinding();
            if (binding50 != null && (constraintLayout = binding50.yourPartyWarningContainer) != null) {
                constraintLayout.setVisibility(0);
                Unit unit42 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding51 = getBinding();
            if (binding51 != null && (button3 = binding51.continueButton) != null) {
                button3.setEnabled(true);
                Unit unit43 = Unit.INSTANCE;
            }
        } else if (this.selectedGuests.isEmpty() || this.maxPartySizeReached) {
            VqFragmentReviewDetailsBinding binding52 = getBinding();
            if (binding52 != null && (linearLayout2 = binding52.partyGroup) != null) {
                linearLayout2.setVisibility(8);
                Unit unit44 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding53 = getBinding();
            if (binding53 != null && (view = binding53.underYourPartyLine) != null) {
                view.setVisibility(8);
                Unit unit45 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding54 = getBinding();
            if (binding54 != null && (button = binding54.ineligibleHeaderCTAButton) != null) {
                button.setVisibility(0);
                Unit unit46 = Unit.INSTANCE;
            }
        } else {
            VqFragmentReviewDetailsBinding binding55 = getBinding();
            if (binding55 != null && (frameLayout = binding55.groupParent) != null) {
                frameLayout.setVisibility(0);
                Unit unit47 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding56 = getBinding();
            if (binding56 != null && (button2 = binding56.continueButton) != null) {
                button2.setEnabled(true);
                Unit unit48 = Unit.INSTANCE;
            }
        }
        if (!this.isOnboarded || this.ineligiblePartyGuests.isEmpty()) {
            VqFragmentReviewDetailsBinding binding57 = getBinding();
            if (binding57 != null && (textView14 = binding57.ineligibleHeaderText) != null) {
                textView14.setVisibility(8);
                Unit unit49 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding58 = getBinding();
            if (binding58 != null && (frameLayout4 = binding58.ineligibleGroupParent) != null) {
                frameLayout4.setVisibility(8);
                Unit unit50 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding59 = getBinding();
            if (binding59 != null && (view2 = binding59.underYourPartyLine) != null) {
                view2.setVisibility(8);
                Unit unit51 = Unit.INSTANCE;
            }
        } else {
            VqFragmentReviewDetailsBinding binding60 = getBinding();
            if (binding60 != null && (textView20 = binding60.ineligibleHeaderText) != null) {
                textView20.setVisibility(0);
                Unit unit52 = Unit.INSTANCE;
            }
            VqFragmentReviewDetailsBinding binding61 = getBinding();
            if (binding61 != null && (frameLayout6 = binding61.ineligibleGroupParent) != null) {
                frameLayout6.setVisibility(0);
                Unit unit53 = Unit.INSTANCE;
            }
        }
        VqFragmentReviewDetailsBinding binding62 = getBinding();
        if (binding62 != null && (textView19 = binding62.updateScreenWarningIcon) != null) {
            textView19.setText(VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.ReviewDetailsIneligibleGuestsIcon, null, 2, null));
            Unit unit54 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding63 = getBinding();
        if (binding63 != null && (textView18 = binding63.updateScreenWarningTitle) != null) {
            textView18.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdateScreenWarningTitle, null, false, 6, null));
            Unit unit55 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding64 = getBinding();
        if (binding64 != null && (textView17 = binding64.updateScreenWarningText) != null) {
            textView17.setText(this.nextStepsMessage);
            Unit unit56 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding65 = getBinding();
        CharSequence text3 = (binding65 == null || (textView16 = binding65.updateScreenWarningTitle) == null) ? null : textView16.getText();
        VqFragmentReviewDetailsBinding binding66 = getBinding();
        CharSequence text4 = (binding66 == null || (textView15 = binding66.updateScreenWarningText) == null) ? null : textView15.getText();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) text3);
        sb2.append((Object) text4);
        String string = sb2.toString();
        VqFragmentReviewDetailsBinding binding67 = getBinding();
        if (binding67 != null && (constraintLayout9 = binding67.updateScreenContainer) != null) {
            constraintLayout9.setContentDescription(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, string)), null, false, 12, null));
            Unit unit57 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding68 = getBinding();
        if (binding68 != null && (button7 = binding68.continueButton) != null) {
            button7.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsMainCta, this.queue.getContentId(), false, 4, null));
            Unit unit58 = Unit.INSTANCE;
        }
        Spanned peptasiaIcon$default = VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.CommonRefreshIcon, null, 2, null);
        String string$default2 = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsAlternateCta, null, false, 6, null);
        try {
            Typeface typefaceH = h4.h.h(requireContext(), R.font.peptasia);
            Typeface typefaceH2 = h4.h.h(requireContext(), R.font.twdc_font_heavy);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(((Object) peptasiaIcon$default) + " " + string$default2);
            spannableStringBuilder.setSpan(new g80.b(typefaceH), 0, 1, 34);
            spannableStringBuilder.setSpan(new g80.b(typefaceH2), 1, spannableStringBuilder.length(), 34);
            VqFragmentReviewDetailsBinding binding69 = getBinding();
            if (binding69 != null && (button6 = binding69.refreshButton) != null) {
                button6.setText(spannableStringBuilder);
                Unit unit59 = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            VqFragmentReviewDetailsBinding binding70 = getBinding();
            if (binding70 != null && (button5 = binding70.refreshButton) != null) {
                button5.setText(string$default2);
                Unit unit60 = Unit.INSTANCE;
            }
        }
        setupQueueState();
        setRefreshMessage();
        VqFragmentReviewDetailsBinding binding71 = getBinding();
        if (binding71 != null && (vistaRadialLoader = binding71.loader) != null) {
            vistaRadialLoader.stop();
            Unit unit61 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding72 = getBinding();
        if (binding72 != null && (frameLayout5 = binding72.loaderOverlay) != null) {
            frameLayout5.setVisibility(8);
            Unit unit62 = Unit.INSTANCE;
        }
        VqFragmentReviewDetailsBinding binding73 = getBinding();
        if (binding73 != null && (linearLayout3 = binding73.reviewDetailsScrollContainer) != null) {
            linearLayout3.setVisibility(0);
            Unit unit63 = Unit.INSTANCE;
        }
        if (this.queue.getIsAcceptingJoins() || this.queue.getIsAcceptingPartyCreation() || (binding = getBinding()) == null) {
            return;
        }
        binding.yourPartyWarningContainer.setVisibility(0);
        binding.yourPartyAlertIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.ReviewDetailsIneligibleGuestsIcon, null, 2, null));
        binding.yourPartyAlertText.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsQueueUnAvailableMessage, this.queueId, false, 4, null));
        binding.continueButton.setEnabled(false);
        binding.partyHeaderCTAButton.setEnabled(false);
    }

    private final void showConfirmation(GetPositionsResponse response) {
        ActivityActions.navigateTo$default(getActivityActions(), VirtualQueueConfirmationFragment.INSTANCE.newInstance(response, this.completionDeepLink, this.suppressClose, this.queue.getContentId()), new p70.e(), true, false, false, 24, null);
    }

    private final void showConflictScreen(List<LinkedGuest> selectedGuests, List<Conflict> initialConflicts) {
        ConflictFragment conflictFragmentNewInstance = ConflictFragment.INSTANCE.newInstance(selectedGuests, this.queue, initialConflicts, this.completionDeepLink, this.suppressClose);
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_NSF.getAttrName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        ActivityActions.navigateTo$default(getActivityActions(), conflictFragmentNewInstance, new p70.e(), false, false, false, 28, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showConflictScreen$default(ReviewDetailsFragment reviewDetailsFragment, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        reviewDetailsFragment.showConflictScreen(list, list2);
    }

    private final void showCreateParty(boolean clearHistory) {
        getVirtualQueueAnalytics().trackReviewDetailsChangeParty(this.selectedGuests.size(), this.queue.getName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        ActivityActions.navigateTo$default(getActivityActions(), CreatePartyFragmentRouter.getCreatePartyFragment$default(getCreatePartyRouter(), getArguments(), false, false, false, 14, null), new p70.e(), false, clearHistory, false, 20, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showGenericErrorMessage() {
        CommonExtensionsKt.refreshTipBoard(this);
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment.showGenericErrorMessage.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) {
                FragmentManager supportFragmentManager;
                if (ReviewDetailsFragment.this.fromHubLanding) {
                    androidx.fragment.app.r activity = ReviewDetailsFragment.this.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                        return;
                    }
                    return;
                }
                if (ReviewDetailsFragment.this.originatedFromDeeplink) {
                    androidx.fragment.app.r activity2 = ReviewDetailsFragment.this.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                        return;
                    }
                    return;
                }
                androidx.fragment.app.r activity3 = ReviewDetailsFragment.this.getActivity();
                if (activity3 == null || (supportFragmentManager = activity3.getSupportFragmentManager()) == null) {
                    return;
                }
                supportFragmentManager.k1((String) null, 1);
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) {
            }
        }, false, true);
    }

    private final void showMaxPartySizeExceededErrorMessage(int maxParty) {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersMaxPartyExceededMessage, MapsKt.mapOf(TuplesKt.to("maxPartySize", Integer.valueOf(maxParty))), this.queue.getContentId(), false, 8, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersMaxPartyExceededTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment.showMaxPartySizeExceededErrorMessage.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) throws NoWhenBranchMatchedException {
                ReviewDetailsFragment.this.loadLinkedTickets();
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) {
            }
        }, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showQueueClosedErrorMessage() throws NoWhenBranchMatchedException {
        setupUI();
        CommonExtensionsKt.refreshTipBoard(this);
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersLandClosedMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersLandClosedTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment.showQueueClosedErrorMessage.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) {
                FragmentManager supportFragmentManager;
                if (ReviewDetailsFragment.this.fromHubLanding) {
                    androidx.fragment.app.r activity = ReviewDetailsFragment.this.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                        return;
                    }
                    return;
                }
                if (ReviewDetailsFragment.this.originatedFromDeeplink) {
                    androidx.fragment.app.r activity2 = ReviewDetailsFragment.this.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                        return;
                    }
                    return;
                }
                androidx.fragment.app.r activity3 = ReviewDetailsFragment.this.getActivity();
                if (activity3 == null || (supportFragmentManager = activity3.getSupportFragmentManager()) == null) {
                    return;
                }
                supportFragmentManager.k1((String) null, 1);
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) {
            }
        }, false, false);
    }

    private final void showSoftRefreshError() {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment.showSoftRefreshError.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) throws NoWhenBranchMatchedException {
                ReviewDetailsFragment.this.startSoftRefresh();
            }
        }, true, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showTryAgainErrorMessage() throws NoWhenBranchMatchedException {
        setupUI();
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersRetryErrorMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersRetryErrorTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment.showTryAgainErrorMessage.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) throws NoWhenBranchMatchedException {
                ReviewDetailsFragment reviewDetailsFragment = ReviewDetailsFragment.this;
                reviewDetailsFragment.joinQueue(reviewDetailsFragment.selectedGuests);
            }
        }, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void startSoftRefresh() throws NoWhenBranchMatchedException {
        VistaRadialLoader vistaRadialLoader;
        LinearLayout linearLayout;
        TextView textView;
        Button button;
        Button button2;
        Button button3;
        Button button4;
        TextView textView2;
        Button button5;
        Button button6;
        Button button7;
        RecyclerView recyclerView;
        Sequence sequenceA;
        View view;
        this.isInitialLoad = false;
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (recyclerView = binding.groupList) != null && (sequenceA = w0.a(recyclerView)) != null && (view = (View) SequencesKt.firstOrNull(sequenceA)) != null) {
            view.setImportantForAccessibility(2);
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 != null && (button7 = binding2.partyHeaderCTAButton) != null) {
            button7.setImportantForAccessibility(2);
        }
        VqFragmentReviewDetailsBinding binding3 = getBinding();
        if (binding3 != null && (button6 = binding3.refreshButton) != null) {
            button6.setEnabled(false);
        }
        VqFragmentReviewDetailsBinding binding4 = getBinding();
        if (binding4 != null && (button5 = binding4.refreshButton) != null) {
            button5.setVisibility(8);
        }
        VqFragmentReviewDetailsBinding binding5 = getBinding();
        if (binding5 != null && (textView2 = binding5.refreshMessage) != null) {
            textView2.setVisibility(8);
        }
        VqFragmentReviewDetailsBinding binding6 = getBinding();
        if (binding6 != null && (button4 = binding6.continueButton) != null) {
            button4.setEnabled(false);
        }
        VqFragmentReviewDetailsBinding binding7 = getBinding();
        if (binding7 != null && (button3 = binding7.continueButton) != null) {
            button3.setVisibility(8);
        }
        VqFragmentReviewDetailsBinding binding8 = getBinding();
        if (binding8 != null && (button2 = binding8.partyHeaderCTAButton) != null) {
            button2.setEnabled(false);
        }
        VqFragmentReviewDetailsBinding binding9 = getBinding();
        if (binding9 != null && (button = binding9.ineligibleHeaderCTAButton) != null) {
            button.setEnabled(false);
        }
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsLaunching, null, false, 6, null);
        VqFragmentReviewDetailsBinding binding10 = getBinding();
        if (binding10 != null && (textView = binding10.launchingMessage) != null) {
            textView.setText(string$default);
        }
        VqFragmentReviewDetailsBinding binding11 = getBinding();
        if (binding11 != null && (linearLayout = binding11.launchingContainer) != null) {
            linearLayout.setVisibility(0);
        }
        VqFragmentReviewDetailsBinding binding12 = getBinding();
        if (binding12 != null && (vistaRadialLoader = binding12.launchingLoader) != null) {
            vistaRadialLoader.B();
        }
        sendAnnouncementEvent(string$default);
        GetLinkedGuestsRequestType getLinkedGuestsRequestType = this.isDifferentJoinWindow ? GetLinkedGuestsRequestType.REVIEW : GetLinkedGuestsRequestType.REVIEW_REFRESH;
        String activeNetworkConnection = getVqThemer().getActiveNetworkConnection();
        if (activeNetworkConnection != null && activeNetworkConnection.length() != 0) {
            getPartyViewModel().getLinkedGuests(this.queueId, this.isDeepLinkedFlow, getLinkedGuestsRequestType, this.isTripsFlow);
            return;
        }
        showNoNetworkMessage();
        VqFragmentReviewDetailsBinding binding13 = getBinding();
        if (binding13 != null) {
            binding13.pullToRefreshContainer.E();
            binding13.refreshButton.setEnabled(true);
            binding13.refreshButton.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateIsPtrEnabled(boolean isEnabled) {
        PtrDisneyContainer ptrDisneyContainer;
        PtrDisneyContainer ptrDisneyContainer2;
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (ptrDisneyContainer2 = binding.pullToRefreshContainer) != null) {
            ptrDisneyContainer2.setEnablePtr(isEnabled);
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 == null || (ptrDisneyContainer = binding2.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.setEnabled(isEnabled);
    }

    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public final CreatePartyMainAdapter.Factory getCreatePartyMainAdapterFactory() {
        CreatePartyMainAdapter.Factory factory = this.createPartyMainAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyMainAdapterFactory");
        return null;
    }

    public final CreatePartyFragmentRouter getCreatePartyRouter() {
        CreatePartyFragmentRouter createPartyFragmentRouter = this.createPartyRouter;
        if (createPartyFragmentRouter != null) {
            return createPartyFragmentRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyRouter");
        return null;
    }

    public final Map<String, Object> getEventAttributes() {
        return this.eventAttributes;
    }

    public final FacilityUtils getFacilityUtils() {
        FacilityUtils facilityUtils = this.facilityUtils;
        if (facilityUtils != null) {
            return facilityUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUtils");
        return null;
    }

    public final com.disney.wdpro.commons.monitor.l getLocationMonitor() {
        com.disney.wdpro.commons.monitor.l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    public final com.disney.wdpro.commons.n getParkAppConfiguration() {
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    public final PartyListAdapter.Factory getPartyListAdapterFactory() {
        PartyListAdapter.Factory factory = this.partyListAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("partyListAdapterFactory");
        return null;
    }

    public final PerformanceTracking getPerformanceTracking() {
        PerformanceTracking performanceTracking = this.performanceTracking;
        if (performanceTracking != null) {
            return performanceTracking;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTracking");
        return null;
    }

    public final QueueStateManagement getQueueStateManagement() {
        QueueStateManagement queueStateManagement = this.queueStateManagement;
        if (queueStateManagement != null) {
            return queueStateManagement;
        }
        Intrinsics.throwUninitializedPropertyAccessException("queueStateManagement");
        return null;
    }

    public final VQTripsFeatureFlag getTripsFeatureFlag() {
        VQTripsFeatureFlag vQTripsFeatureFlag = this.tripsFeatureFlag;
        if (vQTripsFeatureFlag != null) {
            return vQTripsFeatureFlag;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tripsFeatureFlag");
        return null;
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final VirtualQueueAnalytics getVirtualQueueAnalytics() {
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        if (virtualQueueAnalytics != null) {
            return virtualQueueAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueAnalytics");
        return null;
    }

    public final VirtualQueueManager getVirtualQueueManager() {
        VirtualQueueManager virtualQueueManager = this.virtualQueueManager;
        if (virtualQueueManager != null) {
            return virtualQueueManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueManager");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onActivityCreated(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        LinearLayout linearLayout;
        VistaRadialLoader vistaRadialLoader;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.launchingLoader) != null) {
            vistaRadialLoader.stop();
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        if (binding2 != null && (linearLayout = binding2.launchingContainer) != null) {
            linearLayout.setVisibility(8);
        }
        sendAnnouncementEvent(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsLoading, null, false, 6, null));
        if (this.isInitialLoad || getPartyViewModel().getConflictOccurred()) {
            loadLinkedTickets();
        }
    }

    public boolean onBackPressed() {
        getVirtualQueueAnalytics().trackBackPress();
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.selectedGuests.size()));
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_BACK_PRESSED.getAttrName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.JOIN_FLOW_TIME, this.eventAttributes);
        return false;
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.vq_fragment_review_details, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(VirtualQueueConstants.QUEUE_ID_PARAM, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.queueId = string;
            this.fromHubLanding = arguments.getBoolean(VirtualQueueConstants.HUB_LANDING, false);
            String string2 = arguments.getString("completionDeepLink", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.completionDeepLink = string2;
            this.isDeepLinkedFlow = !StringsKt.isBlank(string2);
            this.originatedFromDeeplink = arguments.getBoolean(VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, false);
            this.suppressClose = Intrinsics.areEqual(arguments.getString(VirtualQueueConstants.SUPPRESS_OVERVIEW_PARAM), "yes");
        }
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        kotlinx.coroutines.q0.f(this, (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onResume() throws NoWhenBranchMatchedException {
        super.onResume();
        SnowballHeader header = getActivityActions().getHeader();
        if (header != null) {
            header.setVisibility(0);
        }
        VirtualQueueStackActivity activity = getActivity();
        if ((activity instanceof VirtualQueueStackActivity) && this.suppressClose) {
            activity.hideDismissNavigation();
        }
        if (!this.isInitialLoad) {
            startSoftRefresh();
        }
        PerformanceTracking performanceTracking = getPerformanceTracking();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.REVIEW_DETAILS_SCREEN;
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        PerformanceTracking.logLoadTime$default(performanceTracking, performanceTrackingScreenName, viewRequireView, "", this.isInitialLoad, false, 16, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        PtrDisneyContainer ptrDisneyContainer;
        PtrDisneyContainer ptrDisneyContainer2;
        PtrDisneyContainer ptrDisneyContainer3;
        PtrDisneyContainer ptrDisneyContainer4;
        VistaRadialLoader vistaRadialLoader;
        VistaRadialLoader vistaRadialLoader2;
        Button button;
        Button button2;
        Button button3;
        Button button4;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.isTripsFlow = getTripsFeatureFlag().isTripsCreatePartyEnabled();
        this.eventAttributes.put(PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName(), PerformanceTrackingScreenName.REVIEW_DETAILS_SCREEN.getScreenName());
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.JOIN_FLOW_TIME, this.eventAttributes);
        observeViewModel();
        PartyListAdapter.Factory partyListAdapterFactory = getPartyListAdapterFactory();
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        this.partyAdapter = partyListAdapterFactory.create(rVarRequireActivity, getVqThemer(), VQPageType.REVIEWDETAILS);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        VqFragmentReviewDetailsBinding binding = getBinding();
        if (binding != null && (recyclerView4 = binding.groupList) != null) {
            recyclerView4.setLayoutManager(linearLayoutManager);
        }
        VqFragmentReviewDetailsBinding binding2 = getBinding();
        PtrMyQueuesHeader ptrMyQueuesHeader = null;
        if (binding2 != null && (recyclerView3 = binding2.groupList) != null) {
            PartyListAdapter partyListAdapter = this.partyAdapter;
            if (partyListAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("partyAdapter");
                partyListAdapter = null;
            }
            recyclerView3.setAdapter(partyListAdapter);
        }
        CreatePartyMainAdapter.Factory createPartyMainAdapterFactory = getCreatePartyMainAdapterFactory();
        androidx.fragment.app.r rVarRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
        this.ineligibleAdapter = createPartyMainAdapterFactory.create(rVarRequireActivity2, null, getVqThemer(), true);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getActivity());
        linearLayoutManager2.setOrientation(1);
        VqFragmentReviewDetailsBinding binding3 = getBinding();
        if (binding3 != null && (recyclerView2 = binding3.ineligibleGroupList) != null) {
            recyclerView2.setLayoutManager(linearLayoutManager2);
        }
        VqFragmentReviewDetailsBinding binding4 = getBinding();
        if (binding4 != null && (recyclerView = binding4.ineligibleGroupList) != null) {
            CreatePartyMainAdapter createPartyMainAdapter = this.ineligibleAdapter;
            if (createPartyMainAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ineligibleAdapter");
                createPartyMainAdapter = null;
            }
            recyclerView.setAdapter(createPartyMainAdapter);
        }
        VqFragmentReviewDetailsBinding binding5 = getBinding();
        if (binding5 != null && (button4 = binding5.continueButton) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(button4, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.b0
                public final Object invoke() {
                    return ReviewDetailsFragment.onViewCreated$lambda$0(this.a);
                }
            }, 1, null);
        }
        VqFragmentReviewDetailsBinding binding6 = getBinding();
        if (binding6 != null && (button3 = binding6.refreshButton) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(button3, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.c0
                public final Object invoke() {
                    return ReviewDetailsFragment.onViewCreated$lambda$1(this.a);
                }
            }, 1, null);
        }
        VqFragmentReviewDetailsBinding binding7 = getBinding();
        if (binding7 != null && (button2 = binding7.partyHeaderCTAButton) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(button2, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.d0
                public final Object invoke() {
                    return ReviewDetailsFragment.onViewCreated$lambda$2(this.a);
                }
            }, 1, null);
        }
        VqFragmentReviewDetailsBinding binding8 = getBinding();
        if (binding8 != null && (button = binding8.ineligibleHeaderCTAButton) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(button, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.e0
                public final Object invoke() {
                    return ReviewDetailsFragment.onViewCreated$lambda$3(this.a);
                }
            }, 1, null);
        }
        if (getLocationMonitor().b(true) == null) {
            getLocationMonitor().a(true);
        }
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsLoading, null, false, 6, null);
        VqFragmentReviewDetailsBinding binding9 = getBinding();
        if (binding9 != null && (vistaRadialLoader2 = binding9.loader) != null) {
            vistaRadialLoader2.q(new VistaRadialLoaderModel(null, new VistaRadialLoaderTextModel(string$default, string$default, null, 4, null), r80.h.MEDIUM, r80.f.STACKED, r80.d.LOTTIE, null, null, 97, null), new LoaderReportModel("VqReviewDetailsLoader", Reflection.getOrCreateKotlinClass(ReviewDetailsFragment.class).getSimpleName(), qm.r.c.MA, qm.r.b.FULL, null, 16, null));
        }
        VqFragmentReviewDetailsBinding binding10 = getBinding();
        if (binding10 != null && (vistaRadialLoader = binding10.launchingLoader) != null) {
            vistaRadialLoader.q(new VistaRadialLoaderModel(null, null, r80.h.SMALL, r80.f.STACKED, r80.d.LOTTIE, null, null, 99, null), new LoaderReportModel("VqReviewDetailsLaunchingLoader", Reflection.getOrCreateKotlinClass(ReviewDetailsFragment.class).getSimpleName(), qm.r.c.MA, qm.r.b.PARTIAL, null, 16, null));
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PtrMyQueuesHeader ptrMyQueuesHeader2 = new PtrMyQueuesHeader(contextRequireContext);
        this.headerView = ptrMyQueuesHeader2;
        ptrMyQueuesHeader2.setVqThemer(getVqThemer());
        PtrMyQueuesHeader ptrMyQueuesHeader3 = this.headerView;
        if (ptrMyQueuesHeader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            ptrMyQueuesHeader3 = null;
        }
        ptrMyQueuesHeader3.configureLoader("VqReviewDetailsPtrLoader", Reflection.getOrCreateKotlinClass(ReviewDetailsFragment.class).getSimpleName());
        VqFragmentReviewDetailsBinding binding11 = getBinding();
        if (binding11 != null && (ptrDisneyContainer4 = binding11.pullToRefreshContainer) != null) {
            PtrMyQueuesHeader ptrMyQueuesHeader4 = this.headerView;
            if (ptrMyQueuesHeader4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                ptrMyQueuesHeader4 = null;
            }
            ptrDisneyContainer4.f(ptrMyQueuesHeader4);
        }
        VqFragmentReviewDetailsBinding binding12 = getBinding();
        if (binding12 != null && (ptrDisneyContainer3 = binding12.pullToRefreshContainer) != null) {
            PtrMyQueuesHeader ptrMyQueuesHeader5 = this.headerView;
            if (ptrMyQueuesHeader5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                ptrMyQueuesHeader5 = null;
            }
            ptrDisneyContainer3.setHeaderView(ptrMyQueuesHeader5);
        }
        PtrMyQueuesHeader ptrMyQueuesHeader6 = this.headerView;
        if (ptrMyQueuesHeader6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        } else {
            ptrMyQueuesHeader = ptrMyQueuesHeader6;
        }
        ptrMyQueuesHeader.setVisibility(8);
        VqFragmentReviewDetailsBinding binding13 = getBinding();
        if (binding13 != null && (ptrDisneyContainer2 = binding13.pullToRefreshContainer) != null) {
            ptrDisneyContainer2.setEnablePtr(true);
        }
        VqFragmentReviewDetailsBinding binding14 = getBinding();
        if (binding14 == null || (ptrDisneyContainer = binding14.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.setPtrHandler(new a90.b() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment.onViewCreated.5
            @Override // a90.b
            public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view2, View view3) {
                return super.checkCanDoRefresh(ptrBaseContainer, view2, view3);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // a90.b
            public void onRefreshBegin(PtrBaseContainer frame) throws NoWhenBranchMatchedException {
                PtrDisneyContainer ptrDisneyContainer5;
                PtrDisneyContainer ptrDisneyContainer6;
                Intrinsics.checkNotNullParameter(frame, "frame");
                if (!ReviewDetailsFragment.this.getQueueStateManagement().isQueueInEarlyPartyCreationMode(ReviewDetailsFragment.this.queue)) {
                    VqFragmentReviewDetailsBinding binding15 = ReviewDetailsFragment.this.getBinding();
                    if (binding15 == null || (ptrDisneyContainer5 = binding15.pullToRefreshContainer) == null) {
                        return;
                    }
                    ptrDisneyContainer5.E();
                    return;
                }
                if (!ReviewDetailsFragment.this.isInitialLoad) {
                    ReviewDetailsFragment.this.getVirtualQueueAnalytics().trackReviewDetailsRefresh(ReviewDetailsFragment.this.queue, false);
                }
                VqFragmentReviewDetailsBinding binding16 = ReviewDetailsFragment.this.getBinding();
                if (binding16 != null && (ptrDisneyContainer6 = binding16.pullToRefreshContainer) != null) {
                    ptrDisneyContainer6.setEnabled(false);
                }
                ReviewDetailsFragment.this.startSoftRefresh();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // a90.b
            public void onRefreshFinish() throws NoWhenBranchMatchedException {
                LinearLayout linearLayout;
                VistaRadialLoader vistaRadialLoader3;
                if (ReviewDetailsFragment.this.getQueueStateManagement().isQueueInEarlyPartyCreationMode(ReviewDetailsFragment.this.queue) && CommonExtensionsKt.isSafe(ReviewDetailsFragment.this)) {
                    VqFragmentReviewDetailsBinding binding15 = ReviewDetailsFragment.this.getBinding();
                    if (binding15 != null && (vistaRadialLoader3 = binding15.launchingLoader) != null) {
                        vistaRadialLoader3.stop();
                    }
                    VqFragmentReviewDetailsBinding binding16 = ReviewDetailsFragment.this.getBinding();
                    if (binding16 != null && (linearLayout = binding16.launchingContainer) != null) {
                        linearLayout.setVisibility(8);
                    }
                    ReviewDetailsFragment.this.updateIsPtrEnabled(true);
                    ReviewDetailsFragment.this.isInitialLoad = false;
                }
            }
        });
    }

    public final void setCreatePartyMainAdapterFactory(CreatePartyMainAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.createPartyMainAdapterFactory = factory;
    }

    public final void setCreatePartyRouter(CreatePartyFragmentRouter createPartyFragmentRouter) {
        Intrinsics.checkNotNullParameter(createPartyFragmentRouter, "<set-?>");
        this.createPartyRouter = createPartyFragmentRouter;
    }

    public final void setEventAttributes(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventAttributes = map;
    }

    public final void setFacilityUtils(FacilityUtils facilityUtils) {
        Intrinsics.checkNotNullParameter(facilityUtils, "<set-?>");
        this.facilityUtils = facilityUtils;
    }

    public final void setLocationMonitor(com.disney.wdpro.commons.monitor.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.locationMonitor = lVar;
    }

    public final void setParkAppConfiguration(com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public final void setPartyListAdapterFactory(PartyListAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.partyListAdapterFactory = factory;
    }

    public final void setPerformanceTracking(PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setQueueStateManagement(QueueStateManagement queueStateManagement) {
        Intrinsics.checkNotNullParameter(queueStateManagement, "<set-?>");
        this.queueStateManagement = queueStateManagement;
    }

    public final void setTripsFeatureFlag(VQTripsFeatureFlag vQTripsFeatureFlag) {
        Intrinsics.checkNotNullParameter(vQTripsFeatureFlag, "<set-?>");
        this.tripsFeatureFlag = vQTripsFeatureFlag;
    }

    public final void setViewModelFactory(u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setVirtualQueueAnalytics(VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public final void setVirtualQueueManager(VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }

    public final void setupQueuePark(Facility facility) {
        getPartyViewModel().setupQueueParkName(facility);
    }
}
