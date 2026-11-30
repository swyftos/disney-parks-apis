package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.Context;
import android.content.Intent;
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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions;
import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingAttribute;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingEventName;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentCreatePartyBinding;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsRequestType;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueDayPhase;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.SingleLiveEvent;
import com.disney.wdpro.virtualqueue.ui.common.SnowballAnimationUtils;
import com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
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
import kotlin.text.StringsKt;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 í\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002í\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0006J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0006J-\u0010/\u001a\u00020\u00072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020-0*H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u00020$H\u0002¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u00072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00072\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0007H\u0002¢\u0006\u0004\b>\u0010\u0006J\u0019\u0010A\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ-\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010D\u001a\u00020C2\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bH\u0010IJ!\u0010K\u001a\u00020\u00072\u0006\u0010J\u001a\u00020G2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bM\u0010BJ\u000f\u0010N\u001a\u00020\u0007H\u0016¢\u0006\u0004\bN\u0010\u0006J\u000f\u0010O\u001a\u00020\u0007H\u0016¢\u0006\u0004\bO\u0010\u0006J)\u0010T\u001a\u00020\u00072\u0006\u0010P\u001a\u00020$2\u0006\u0010Q\u001a\u00020$2\b\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0016¢\u0006\u0004\bV\u0010\u0006J\u0017\u0010W\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bW\u00109J\u0017\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020$H\u0016¢\u0006\u0004\bY\u00103J\u0017\u0010[\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\"H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\"H\u0016¢\u0006\u0004\b]\u0010\\J\u0017\u0010^\u001a\u00020\u00072\u0006\u00101\u001a\u00020$H\u0016¢\u0006\u0004\b^\u00103J'\u0010d\u001a\u00020\u00072\u0006\u0010`\u001a\u00020_2\u0006\u0010a\u001a\u00020_2\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\"H\u0016¢\u0006\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R#\u0010³\u0001\u001a\u0005\u0018\u00010®\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R\u001a\u0010µ\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001a\u0010¸\u0001\u001a\u00030·\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010º\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0019\u0010¼\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001f\u0010¾\u0001\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010À\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0019\u0010Â\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010»\u0001R\u0019\u0010Ã\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010½\u0001R\u0019\u0010Ä\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010½\u0001R\u0019\u0010Å\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010½\u0001R\u0019\u0010Æ\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010»\u0001R\u0019\u0010Ç\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010»\u0001R\u0019\u0010È\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010»\u0001R\u0019\u0010É\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010»\u0001R\u0019\u0010Ê\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010»\u0001R\u0019\u0010Ë\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010»\u0001R\u0019\u0010Ì\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010»\u0001R\u0019\u0010Í\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010½\u0001R\u0019\u0010Î\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010½\u0001R\u0019\u0010Ï\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010½\u0001R7\u0010Ò\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0005\u0012\u00030Ñ\u00010Ð\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R\u0019\u0010Ø\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Á\u0001R\u0017\u0010Y\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bY\u0010Á\u0001R\u0019\u0010Ù\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Á\u0001R!\u0010ß\u0001\u001a\u00030Ú\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010¿\u0001R\u001f\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010¿\u0001R\u001f\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010¿\u0001R\u001f\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010¿\u0001R\u001f\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010¿\u0001R\u0017\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010ä\u0001R\u0019\u0010å\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010»\u0001R\u0019\u0010æ\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010»\u0001R\u0019\u0010ç\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010½\u0001R\u001f\u0010è\u0001\u001a\b\u0012\u0004\u0012\u00020-0*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010¿\u0001R\u0018\u0010ì\u0001\u001a\u00030é\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\bê\u0001\u0010ë\u0001¨\u0006î\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/CreatePartyFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "Lvo/a;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "", "startSoftRefresh", "updateRefreshCTABox", "setRefreshMessage", "", "textToAnnounce", "sendAnnouncementEvent", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;", "requestType", "loadLinkedTickets", "(Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;)V", "observeViewModel", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "setupUI", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "showEarlyPartyBanner", "handleQueueOpen", "showNextStepMessage", "()Ljava/lang/String;", "showAnonymousQueueClosedErrorMessage", "showIdentifiedQueueClosedErrorMessage", "showQueueClosedErrorMessage", "showGenericErrorMessage", "showTryAgainErrorMessage", "resetUI", "", "refreshOnDismiss", "", "maxParty", "showMaxPartySizeExceededErrorMessage", "(ZI)V", "handleContinue", "showReviewDetailsInEarlyCreation", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "selectedGuests", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "initialConflicts", "showConflictScreen", "(Ljava/util/List;Ljava/util/List;)V", AnonymousPartySizeAdapter.PARTY_SIZE, "joinAnonymousQueue", "(I)V", "joinQueue", "(Ljava/util/List;)V", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "response", "onJoinQueueSuccess", "(Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;)V", "Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;", "errorResponse", "onJoinQueueError", "(Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;)V", "queueClosedNavigation", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onDestroy", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "showLinkTicket", "showConfirmation", "size", "updatedPartySize", "selected", "toggledSelectAll", "(Z)V", "toggledGuestSelection", "updateAnonymousPartySize", "Landroid/widget/TextView;", "minus", "plus", "Landroid/widget/LinearLayout;", "warningLayout", "closedQuMessage", "(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/LinearLayout;)V", "onBackPressed", "()Z", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "navigationEntriesProvider", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "getFacilityUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "setFacilityUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "queueStateManagement", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "getQueueStateManagement", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "setQueueStateManagement", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;)V", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "createPartyMainAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "getCreatePartyMainAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "setCreatePartyMainAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentCreatePartyBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentCreatePartyBinding;", "binding", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter;", "adapter", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "headerView", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "fromHubLanding", "Z", VirtualQueueConstants.QUEUE_ID_PARAM, "Ljava/lang/String;", "loggedInGuestOnly", "Ljava/util/List;", "anonymousPartySize", "I", "needsRefreshForLinkedTickets", "queueOpenTime", "completionDeepLink", "currentJoinWindowIdHash", "isDeepLinkedFlow", "isAnonymous", VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, "isInitialLoad", "isDifferentJoinWindow", VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, "headerText", "parkName", "nextStepsMessage", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "changesMade", "currentMaxParty", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel$delegate", "Lkotlin/Lazy;", "getPartyViewModel", "()Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel", "ineligiblePartyGuests", "conflictedGuests", "unselectedGuests", "allGuests", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "isOnboarded", "noLinkedGuests", "correlationId", "conflicts", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreatePartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreatePartyFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/CreatePartyFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,954:1\n1563#2:955\n1634#2,3:956\n1563#2:959\n1634#2,3:960\n*S KotlinDebug\n*F\n+ 1 CreatePartyFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/CreatePartyFragment\n*L\n711#1:955\n711#1:956,3\n815#1:959\n815#1:960,3\n*E\n"})
public final class CreatePartyFragment extends VirtualQueueBaseFragment implements CreatePartyActions, vo.a, kotlinx.coroutines.p0 {
    private CreatePartyMainAdapter adapter;
    private int anonymousPartySize;
    private int changesMade;

    @Inject
    public CreatePartyMainAdapter.Factory createPartyMainAdapterFactory;
    private int currentMaxParty;

    @Inject
    public FacilityUtils facilityUtils;
    private boolean fromHubLanding;
    private PtrMyQueuesHeader headerView;
    private boolean isAnonymous;
    private boolean isDeepLinkedFlow;
    private boolean isDifferentJoinWindow;
    private boolean isOnboarded;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;

    @Inject
    public VirtualQueueNavigationEntriesProvider navigationEntriesProvider;
    private boolean needsRefreshForLinkedTickets;
    private boolean noLinkedGuests;
    private boolean originatedFromDeeplink;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public PerformanceTracking performanceTracking;

    @Inject
    public QueueStateManagement queueStateManagement;
    private boolean suppressCloseOnConfirmation;
    private boolean suppressHowToEnter;
    private int updatedPartySize;

    @Inject
    public u1.c viewModelFactory;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(CreatePartyFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentCreatePartyBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final /* synthetic */ kotlinx.coroutines.p0 $$delegate_0 = kotlinx.coroutines.q0.b();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, CreatePartyFragment$binding$2.INSTANCE);
    private String queueId = "";
    private List<LinkedGuest> loggedInGuestOnly = CollectionsKt.emptyList();
    private String queueOpenTime = "";
    private String completionDeepLink = "";
    private String currentJoinWindowIdHash = "";
    private boolean isInitialLoad = true;
    private String headerText = "";
    private String parkName = "";
    private String nextStepsMessage = "";
    private Map<String, Object> eventAttributes = new LinkedHashMap();

    /* JADX INFO: renamed from: partyViewModel$delegate, reason: from kotlin metadata */
    private final Lazy partyViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.b
        public final Object invoke() {
            return CreatePartyFragment.partyViewModel_delegate$lambda$0(this.a);
        }
    });
    private List<LinkedGuest> selectedGuests = CollectionsKt.emptyList();
    private List<LinkedGuest> ineligiblePartyGuests = CollectionsKt.emptyList();
    private List<LinkedGuest> conflictedGuests = CollectionsKt.emptyList();
    private List<LinkedGuest> unselectedGuests = CollectionsKt.emptyList();
    private List<LinkedGuest> allGuests = CollectionsKt.emptyList();
    private Queue queue = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
    private String correlationId = "";
    private List<Conflict> conflicts = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/CreatePartyFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/CreatePartyFragment;", "data", "Landroid/os/Bundle;", "isAnonymous", "", VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, VirtualQueueConstants.SELECT_GUEST_IN_PARTY, "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CreatePartyFragment newInstance$default(Companion companion, Bundle bundle, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = true;
            }
            if ((i & 8) != 0) {
                z3 = true;
            }
            return companion.newInstance(bundle, z, z2, z3);
        }

        public final CreatePartyFragment newInstance(Bundle data, boolean isAnonymous, boolean suppressHowToEnter, boolean selectGuestInParty) {
            CreatePartyFragment createPartyFragment = new CreatePartyFragment();
            if (data != null) {
                data.putBoolean("isAnonymous", isAnonymous);
            }
            if (data != null) {
                data.putBoolean(VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, suppressHowToEnter);
            }
            if (data != null) {
                data.putBoolean(VirtualQueueConstants.SELECT_GUEST_IN_PARTY, selectGuestInParty);
            }
            createPartyFragment.setArguments(data);
            return createPartyFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QueueGuestIdMode.values().length];
            try {
                iArr[QueueGuestIdMode.IDENTIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueueGuestIdMode.ANONYMOUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[JoinQueueErrorResponseStatus.values().length];
            try {
                iArr2[JoinQueueErrorResponseStatus.INVALID_GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[JoinQueueErrorResponseStatus.PAUSED_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[JoinQueueErrorResponseStatus.CLOSED_QUEUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[JoinQueueErrorResponseStatus.MAX_PARTY_SIZE_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment$observeViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment$observeViewModel$1", f = "CreatePartyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment$observeViewModel$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[QueueGuestIdMode.values().length];
                try {
                    iArr[QueueGuestIdMode.IDENTIFIED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[QueueGuestIdMode.ANONYMOUS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit invokeSuspend$lambda$0(final CreatePartyFragment createPartyFragment, PartyViewModel.UiState uiState) throws NoWhenBranchMatchedException {
            PtrDisneyContainer ptrDisneyContainer;
            if (uiState instanceof PartyViewModel.UiState.Error) {
                createPartyFragment.showGenericErrorMessage();
            } else if (uiState instanceof PartyViewModel.UiState.QueueOpen) {
                PartyViewModel.UiState.QueueOpen queueOpen = (PartyViewModel.UiState.QueueOpen) uiState;
                createPartyFragment.noLinkedGuests = queueOpen.getAllGuests().isEmpty();
                createPartyFragment.selectedGuests = queueOpen.getSelectedGuests();
                createPartyFragment.ineligiblePartyGuests = queueOpen.getIneligiblePartyGuests();
                createPartyFragment.conflictedGuests = queueOpen.getConflictedGuests();
                createPartyFragment.unselectedGuests = queueOpen.getUnselectedGuests();
                createPartyFragment.allGuests = queueOpen.getAllGuests();
                createPartyFragment.queue = queueOpen.getQueue();
                createPartyFragment.isOnboarded = queueOpen.isOnboardedParty();
                createPartyFragment.correlationId = queueOpen.getCorrelationId();
                createPartyFragment.conflicts = queueOpen.getConflicts();
                createPartyFragment.nextStepsMessage = createPartyFragment.showNextStepMessage();
                createPartyFragment.handleQueueOpen();
                createPartyFragment.getActivityActions().setTitle(createPartyFragment.headerText, createPartyFragment.getQueueStateManagement().isQueueInEarlyPartyCreationMode(createPartyFragment.queue));
                if (!createPartyFragment.isInitialLoad) {
                    createPartyFragment.setupUI(createPartyFragment.queue);
                }
                VqFragmentCreatePartyBinding binding = createPartyFragment.getBinding();
                if (binding != null && (ptrDisneyContainer = binding.pullToRefreshContainer) != null) {
                    ptrDisneyContainer.E();
                }
            } else if (uiState instanceof PartyViewModel.UiState.JoinQueue) {
                createPartyFragment.onJoinQueueSuccess(((PartyViewModel.UiState.JoinQueue) uiState).getResponse());
            } else if (uiState instanceof PartyViewModel.UiState.JoinError) {
                createPartyFragment.onJoinQueueError(((PartyViewModel.UiState.JoinError) uiState).getErrorResponse());
            }
            createPartyFragment.getPartyViewModel().getQueueType().observe(createPartyFragment.getViewLifecycleOwner(), new CreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.f
                public final Object invoke(Object obj) {
                    return CreatePartyFragment.AnonymousClass1.invokeSuspend$lambda$0$0(createPartyFragment, (QueueGuestIdMode) obj);
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(CreatePartyFragment createPartyFragment, QueueGuestIdMode queueGuestIdMode) {
            int i = queueGuestIdMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[queueGuestIdMode.ordinal()];
            if (i == 1) {
                createPartyFragment.showIdentifiedQueueClosedErrorMessage();
            } else if (i == 2) {
                createPartyFragment.showAnonymousQueueClosedErrorMessage();
            }
            if (createPartyFragment.queue.getIsAcceptingPartyCreation() && createPartyFragment.queue.getIsAcceptingJoins()) {
                createPartyFragment.showQueueClosedErrorMessage();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreatePartyFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SingleLiveEvent<PartyViewModel.UiState> state = CreatePartyFragment.this.getPartyViewModel().getState();
            final CreatePartyFragment createPartyFragment = CreatePartyFragment.this;
            state.observe(createPartyFragment, new CreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.e
                public final Object invoke(Object obj2) {
                    return CreatePartyFragment.AnonymousClass1.invokeSuspend$lambda$0(createPartyFragment, (PartyViewModel.UiState) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VqFragmentCreatePartyBinding getBinding() {
        return (VqFragmentCreatePartyBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PartyViewModel getPartyViewModel() {
        return (PartyViewModel) this.partyViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleContinue() {
        Button button;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setEnabled(false);
        }
        if (this.queue.getGuestIdMode() == QueueGuestIdMode.IDENTIFIED) {
            PartyViewModel partyViewModel = getPartyViewModel();
            CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
            if (createPartyMainAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                createPartyMainAdapter = null;
            }
            List<LinkedGuest> selectedGuests = createPartyMainAdapter.getSelectedGuests();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedGuests, 10));
            Iterator<T> it = selectedGuests.iterator();
            while (it.hasNext()) {
                arrayList.add(((LinkedGuest) it.next()).getGuestId());
            }
            partyViewModel.modifyParty(arrayList);
        }
        QueueGuestIdMode guestIdMode = this.queue.getGuestIdMode();
        QueueGuestIdMode queueGuestIdMode = QueueGuestIdMode.IDENTIFIED;
        if (guestIdMode == queueGuestIdMode) {
            getVirtualQueueAnalytics().trackConfirmParty(this.allGuests, this.queue);
        } else {
            VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
            List<LinkedGuest> list = this.selectedGuests;
            Queue queue = this.queue;
            virtualQueueAnalytics.trackAnonymousGetInLine(list, queue, this.anonymousPartySize, queue.getHowToEnterMessage());
        }
        if (this.queue.getIsAcceptingJoins()) {
            if (this.queue.getGuestIdMode() == QueueGuestIdMode.ANONYMOUS) {
                joinAnonymousQueue(this.anonymousPartySize);
                return;
            } else {
                joinQueue(this.selectedGuests);
                return;
            }
        }
        if (!this.queue.getIsAcceptingPartyCreation() || this.queue.getGuestIdMode() != queueGuestIdMode) {
            showQueueClosedErrorMessage();
        } else if (this.queue.getIsPlanningPartyPreselectionEnabled()) {
            getActivityActions().navigateBack();
        } else {
            showReviewDetailsInEarlyCreation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleQueueOpen() throws NoWhenBranchMatchedException {
        String ancestorThemePark;
        Button button;
        RecyclerView recyclerView;
        Button button2;
        Button button3;
        String string$default;
        Resources resources;
        TextView textView;
        if (this.isInitialLoad) {
            this.currentJoinWindowIdHash = this.queue.getJoinWindowIdHash();
        } else if (!Intrinsics.areEqual(this.currentJoinWindowIdHash, this.queue.getJoinWindowIdHash())) {
            this.isDifferentJoinWindow = true;
        }
        boolean z = false;
        if (getQueueStateManagement().isQueueInEarlyPartyCreationMode(this.queue) && this.isAnonymous) {
            showEarlyPartyBanner();
            updateRefreshCTABox();
        } else {
            VqFragmentCreatePartyBinding binding = getBinding();
            if (binding != null) {
                binding.updateScreenContainer.setVisibility(8);
                binding.continueButton.setEnabled(!this.selectedGuests.isEmpty());
                binding.continueButton.setVisibility(0);
                binding.continueButton.sendAccessibilityEvent(8);
                binding.refreshMessage.setVisibility(8);
                binding.refreshButton.setVisibility(8);
            }
        }
        if (!this.queue.getIsAcceptingPartyCreation()) {
            VqFragmentCreatePartyBinding binding2 = getBinding();
            if (binding2 != null && (textView = binding2.updateScreenWarningText) != null) {
                textView.setText(this.nextStepsMessage);
            }
            CommonExtensionsKt.refreshTipBoard(this);
            getPartyViewModel().showClosedQueueMessage();
        }
        this.currentMaxParty = this.queue.getMaxPartySize();
        Facility facility = getFacilityUtils().getFacility(this.queue.getExternalDefinitionId());
        if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        this.parkName = ancestorThemePark;
        String string$default2 = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NonAttractionHeight, this.queue.getContentId(), false, 4, null);
        Date time = Calendar.getInstance(getFacilityUtils().getTimezone()).getTime();
        Context context = getContext();
        CreatePartyMainAdapter createPartyMainAdapter = null;
        String str = new SimpleDateFormat((context == null || (resources = context.getResources()) == null) ? null : resources.getString(R.string.format_date)).format(time);
        CreatePartyMainAdapter createPartyMainAdapter2 = this.adapter;
        if (createPartyMainAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            createPartyMainAdapter2 = null;
        }
        Queue queue = this.queue;
        boolean z2 = this.suppressHowToEnter;
        Intrinsics.checkNotNull(str);
        createPartyMainAdapter2.setQueueNameHeader(queue, string$default2, z2, str);
        if (this.queue.getIsAcceptingPartyCreation() && !this.queue.getIsAcceptingJoins()) {
            z = true;
        }
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 != null && (button3 = binding3.continueButton) != null) {
            if (z) {
                string$default = (this.queue.getDayPhase() == QueueDayPhase.PRE_OPEN || this.queue.getIsAcceptingPartyCreation()) ? VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyAlternateCta, this.queue.getContentId(), false, 4, null) : VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyMainCta, this.queue.getContentId(), false, 4, null);
            } else {
                string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyMainCta, this.queue.getContentId(), false, 4, null);
            }
            button3.setText(string$default);
        }
        if (this.queue.getGuestIdMode() == QueueGuestIdMode.ANONYMOUS) {
            CreatePartyMainAdapter createPartyMainAdapter3 = this.adapter;
            if (createPartyMainAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                createPartyMainAdapter = createPartyMainAdapter3;
            }
            createPartyMainAdapter.setTotalGuests(this.queue.getMaxPartySize());
            VqFragmentCreatePartyBinding binding4 = getBinding();
            if (binding4 != null && (button2 = binding4.continueButton) != null) {
                button2.setEnabled(true);
            }
            this.loggedInGuestOnly = this.allGuests;
            VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
            List<LinkedGuest> list = this.allGuests;
            Queue queue2 = this.queue;
            String howToEnterMessage = queue2.getHowToEnterMessage();
            String simpleName = CreatePartyFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            virtualQueueAnalytics.trackAnonymousCreatePartyLoad(list, queue2, howToEnterMessage, simpleName);
            this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_START.getAttrName(), Integer.valueOf(this.loggedInGuestOnly.size()));
            this.eventAttributes.put(PerformanceTrackingAttribute.ANONYMOUS_GUEST.getAttrName(), Boolean.TRUE);
        } else {
            if (Intrinsics.areEqual(getParkAppConfiguration().h(), "WDW") && this.allGuests.isEmpty()) {
                showGenericErrorMessage();
            } else {
                CreatePartyMainAdapter createPartyMainAdapter4 = this.adapter;
                if (createPartyMainAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    createPartyMainAdapter4 = null;
                }
                createPartyMainAdapter4.setGuests(this.selectedGuests, this.unselectedGuests, this.conflictedGuests);
                CreatePartyMainAdapter createPartyMainAdapter5 = this.adapter;
                if (createPartyMainAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    createPartyMainAdapter = createPartyMainAdapter5;
                }
                createPartyMainAdapter.updateGuestConflicts(this.conflicts, this.queue, this.parkName);
                VqFragmentCreatePartyBinding binding5 = getBinding();
                if (binding5 != null && (button = binding5.continueButton) != null) {
                    button.setEnabled(true ^ this.selectedGuests.isEmpty());
                }
            }
            VirtualQueueAnalytics virtualQueueAnalytics2 = getVirtualQueueAnalytics();
            List<LinkedGuest> list2 = this.allGuests;
            Queue queue3 = this.queue;
            int size = this.selectedGuests.size();
            String simpleName2 = CreatePartyFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            virtualQueueAnalytics2.trackCreatePartyLoad(list2, queue3, size, simpleName2);
            this.eventAttributes.put(PerformanceTrackingAttribute.LINKED_GUESTS.getAttrName(), Integer.valueOf(this.allGuests.size()));
            this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_START.getAttrName(), Integer.valueOf(this.selectedGuests.size()));
            this.eventAttributes.put(PerformanceTrackingAttribute.UNSELECTED_GUESTS_START.getAttrName(), Integer.valueOf(this.unselectedGuests.size()));
            this.eventAttributes.put(PerformanceTrackingAttribute.ANONYMOUS_GUEST.getAttrName(), Boolean.FALSE);
        }
        VqFragmentCreatePartyBinding binding6 = getBinding();
        if (binding6 != null && (recyclerView = binding6.itemList) != null) {
            PerformanceTracking.logLoadTime$default(getPerformanceTracking(), PerformanceTrackingScreenName.CREATE_PARTY_SCREEN, recyclerView, this.correlationId, false, false, 16, null);
        }
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
    }

    private final void joinAnonymousQueue(int partySize) {
        Button button;
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        CreatePartyMainAdapter createPartyMainAdapter2 = null;
        if (createPartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            createPartyMainAdapter = null;
        }
        boolean zHasGuestConflict = createPartyMainAdapter.hasGuestConflict(this.selectedGuests, this.conflicts);
        if (partySize > 0 && zHasGuestConflict) {
            showConflictScreen(this.selectedGuests, this.conflicts);
            return;
        }
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setEnabled(false);
        }
        CreatePartyMainAdapter createPartyMainAdapter3 = this.adapter;
        if (createPartyMainAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            createPartyMainAdapter2 = createPartyMainAdapter3;
        }
        createPartyMainAdapter2.showLoading(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyJoinLoading, this.queue.getContentId(), false, 4, null));
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(partySize));
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_SUCCESS.getAttrName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.JOIN_FLOW_TIME, this.eventAttributes);
        getPartyViewModel().onJoinAnonymousQueue(this.queue.getQueueId(), partySize);
    }

    private final void joinQueue(List<LinkedGuest> selectedGuests) {
        Button button;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setEnabled(false);
        }
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        if (createPartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            createPartyMainAdapter = null;
        }
        createPartyMainAdapter.showLoading(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyJoinLoading, this.queue.getContentId(), false, 4, null));
        PartyViewModel partyViewModel = getPartyViewModel();
        String queueId = this.queue.getQueueId();
        List<LinkedGuest> list = selectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((LinkedGuest) it.next()).getGuestId());
        }
        partyViewModel.onJoinQueue(queueId, arrayList);
    }

    private final void loadLinkedTickets(GetLinkedGuestsRequestType requestType) {
        Button button;
        this.needsRefreshForLinkedTickets = false;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setEnabled(false);
        }
        PartyViewModel.getLinkedGuests$default(getPartyViewModel(), this.queueId, this.isDeepLinkedFlow, requestType, false, 8, null);
    }

    static /* synthetic */ void loadLinkedTickets$default(CreatePartyFragment createPartyFragment, GetLinkedGuestsRequestType getLinkedGuestsRequestType, int i, Object obj) {
        if ((i & 1) != 0) {
            getLinkedGuestsRequestType = GetLinkedGuestsRequestType.DEFAULT;
        }
        createPartyFragment.loadLinkedTickets(getLinkedGuestsRequestType);
    }

    private final void observeViewModel() {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onJoinQueueError(JoinQueueErrorResponse errorResponse) throws NoWhenBranchMatchedException {
        CommonExtensionsKt.refreshTipBoard(this);
        int i = WhenMappings.$EnumSwitchMapping$1[errorResponse.getResponseStatus().ordinal()];
        if (i == 1) {
            showConflictScreen(this.selectedGuests, errorResponse.getConflicts());
            return;
        }
        if (i == 2 || i == 3) {
            showQueueClosedErrorMessage();
            return;
        }
        if (i == 4) {
            int iIntValue = errorResponse.getErrorData().getOrDefault("maxPartySize", Integer.valueOf(this.queue.getMaxPartySize())).intValue();
            this.currentMaxParty = iIntValue;
            showMaxPartySizeExceededErrorMessage(true, iIntValue);
        } else if (errorResponse.getHttpStatus() == 429) {
            showTryAgainErrorMessage();
        } else {
            showGenericErrorMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onJoinQueueSuccess(GetPositionsResponse response) {
        getVirtualQueueAnalytics().trackLocation(getLocationMonitor());
        showConfirmation(response);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(CreatePartyFragment createPartyFragment) {
        createPartyFragment.handleContinue();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$1$0(CreatePartyFragment createPartyFragment) throws NoWhenBranchMatchedException {
        createPartyFragment.getVirtualQueueAnalytics().trackCreatePartyRefresh(createPartyFragment.queue, true);
        createPartyFragment.startSoftRefresh();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyViewModel partyViewModel_delegate$lambda$0(CreatePartyFragment createPartyFragment) {
        return (PartyViewModel) v1.d(createPartyFragment.requireActivity(), createPartyFragment.getViewModelFactory()).a(PartyViewModel.class);
    }

    private final void queueClosedNavigation() {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        getVirtualQueueAnalytics().trackBackPress();
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.updatedPartySize));
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_BACK_PRESSED.getAttrName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.JOIN_FLOW_TIME, this.eventAttributes);
        androidx.fragment.app.r activity = getActivity();
        if (((activity == null || (supportFragmentManager2 = activity.getSupportFragmentManager()) == null) ? 0 : supportFragmentManager2.x0()) <= 0) {
            androidx.fragment.app.r activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        androidx.fragment.app.r activity3 = getActivity();
        if (activity3 == null || (supportFragmentManager = activity3.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.l1();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void resetUI() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.queue.getGuestIdMode().ordinal()];
        if (i == 1) {
            showIdentifiedQueueClosedErrorMessage();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            showAnonymousQueueClosedErrorMessage();
        }
    }

    private final void sendAnnouncementEvent(String textToAnnounce) {
        Object systemService = requireContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(accessibilityEventObtain.getClass().getName());
            accessibilityEventObtain.setPackageName(requireContext().getPackageName());
            accessibilityEventObtain.getText().add(textToAnnounce);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    private final void setRefreshMessage() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        if (!this.isInitialLoad) {
            String str = new SimpleDateFormat(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesLastUpdatedDateFormat, null, false, 6, null), Locale.US).format(new Date());
            VqFragmentCreatePartyBinding binding = getBinding();
            if (binding != null && (textView = binding.refreshMessage) != null) {
                textView.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesLoadingLastUpdated, MapsKt.mapOf(TuplesKt.to(APIConstants.UrlParams.DATE, str)), null, false, 12, null));
            }
            sendAnnouncementEvent(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdated, null, false, 6, null));
            return;
        }
        if (StringsKt.isBlank(this.queueOpenTime)) {
            VqFragmentCreatePartyBinding binding2 = getBinding();
            if (binding2 == null || (textView2 = binding2.refreshMessage) == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 == null || (textView3 = binding3.refreshMessage) == null) {
            return;
        }
        textView3.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsRefreshMessage, MapsKt.mapOf(TuplesKt.to("time", this.queueOpenTime)), null, false, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setupUI(Queue queue) throws NoWhenBranchMatchedException {
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        if (createPartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            createPartyMainAdapter = null;
        }
        createPartyMainAdapter.updateMaxPartySize(queue.getMaxPartySize());
        if (getQueueStateManagement().isQueueInEarlyPartyCreationMode(queue) && this.isAnonymous) {
            showEarlyPartyBanner();
            updateRefreshCTABox();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAnonymousQueueClosedErrorMessage() {
        CommonExtensionsKt.refreshTipBoard(this);
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        if (createPartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            createPartyMainAdapter = null;
        }
        createPartyMainAdapter.setTotalGuests(this.queue.getMaxPartySize());
    }

    private final void showConflictScreen(List<LinkedGuest> selectedGuests, List<Conflict> initialConflicts) {
        ConflictFragment conflictFragmentNewInstance = ConflictFragment.INSTANCE.newInstance(selectedGuests, this.queue, initialConflicts, this.completionDeepLink, this.suppressCloseOnConfirmation);
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), selectedGuests);
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_NSF.getAttrName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        ActivityActions.navigateTo$default(getActivityActions(), conflictFragmentNewInstance, new p70.e(), false, false, false, 28, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showConflictScreen$default(CreatePartyFragment createPartyFragment, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        createPartyFragment.showConflictScreen(list, list2);
    }

    private final void showEarlyPartyBanner() {
        String nextScheduledOpenTime = this.queue.getNextScheduledOpenTime();
        this.queueOpenTime = getFacilityUtils().formatDisplayableTime(nextScheduledOpenTime);
        String string$default = (nextScheduledOpenTime == null || nextScheduledOpenTime.length() == 0) ? VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdateScreenWarningMessageDefault, null, false, 6, null) : VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdateScreenWarningMessage, MapsKt.mapOf(TuplesKt.to("time", this.queueOpenTime)), null, false, 12, null);
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null) {
            binding.updateScreenContainer.setVisibility(0);
            binding.updateScreenWarningIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.ReviewDetailsIneligibleGuestsIcon, null, 2, null));
            binding.updateScreenWarningTitle.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdateScreenWarningTitle, null, false, 6, null));
            binding.updateScreenWarningText.setText(string$default);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showGenericErrorMessage() {
        CommonExtensionsKt.refreshTipBoard(this);
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment.showGenericErrorMessage.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) {
                androidx.fragment.app.r activity = CreatePartyFragment.this.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) {
            }
        }, false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showIdentifiedQueueClosedErrorMessage() {
        Button button;
        CommonExtensionsKt.refreshTipBoard(this);
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        CreatePartyMainAdapter createPartyMainAdapter2 = null;
        if (createPartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            createPartyMainAdapter = null;
        }
        createPartyMainAdapter.setGuests(this.selectedGuests, this.unselectedGuests, this.conflictedGuests);
        CreatePartyMainAdapter createPartyMainAdapter3 = this.adapter;
        if (createPartyMainAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            createPartyMainAdapter2 = createPartyMainAdapter3;
        }
        createPartyMainAdapter2.updateGuestConflicts(this.conflicts, this.queue, this.parkName);
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding == null || (button = binding.continueButton) == null) {
            return;
        }
        button.setEnabled(!this.selectedGuests.isEmpty());
    }

    private final void showMaxPartySizeExceededErrorMessage(final boolean refreshOnDismiss, int maxParty) {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersMaxPartyExceededMessage, MapsKt.mapOf(TuplesKt.to("maxPartySize", Integer.valueOf(maxParty))), this.queue.getContentId(), false, 8, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersMaxPartyExceededTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment.showMaxPartySizeExceededErrorMessage.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) {
                if (refreshOnDismiss) {
                    CreatePartyFragment.loadLinkedTickets$default(this, null, 1, null);
                }
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) {
            }
        }, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String showNextStepMessage() {
        String nextScheduledOpenTime = this.queue.getNextScheduledOpenTime();
        return (nextScheduledOpenTime == null || nextScheduledOpenTime.length() == 0) ? VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdateScreenWarningMessageDefault, null, false, 6, null) : VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsUpdateScreenWarningMessage, MapsKt.mapOf(TuplesKt.to("time", getFacilityUtils().formatDisplayableTime(nextScheduledOpenTime))), null, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showQueueClosedErrorMessage() {
        CommonExtensionsKt.refreshTipBoard(this);
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersLandClosedMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersLandClosedTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment.showQueueClosedErrorMessage.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) {
                FragmentManager supportFragmentManager;
                if (CreatePartyFragment.this.fromHubLanding) {
                    androidx.fragment.app.r activity = CreatePartyFragment.this.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                        return;
                    }
                    return;
                }
                C01091 c01091 = CreatePartyFragment.this.originatedFromDeeplink ? this : null;
                androidx.fragment.app.r activity2 = CreatePartyFragment.this.getActivity();
                if (c01091 != null) {
                    if (activity2 != null) {
                        activity2.finish();
                    }
                } else {
                    if (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null) {
                        return;
                    }
                    supportFragmentManager.k1((String) null, 1);
                }
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) {
            }
        }, false, false);
    }

    private final void showReviewDetailsInEarlyCreation() {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        androidx.fragment.app.r activity = getActivity();
        if (((activity == null || (supportFragmentManager2 = activity.getSupportFragmentManager()) == null) ? 0 : supportFragmentManager2.x0()) > 1) {
            androidx.fragment.app.r activity2 = getActivity();
            if (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null) {
                return;
            }
            supportFragmentManager.l1();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(VirtualQueueConstants.QUEUE_ID_PARAM, this.queue.getQueueId());
        bundle.putBoolean(VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, this.originatedFromDeeplink);
        bundle.putBoolean(VirtualQueueConstants.HUB_LANDING, this.fromHubLanding);
        ActivityActions.navigateTo$default(getActivityActions(), ReviewDetailsFragment.INSTANCE.newInstance(bundle), new p70.e(), false, false, false, 28, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showTryAgainErrorMessage() throws NoWhenBranchMatchedException {
        resetUI();
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersRetryErrorMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersRetryErrorTitle, this.queue.getContentId(), false, 4, null), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment.showTryAgainErrorMessage.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String tag) {
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String tag) {
                CreatePartyFragment.this.handleContinue();
            }
        }, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void startSoftRefresh() throws NoWhenBranchMatchedException {
        VistaRadialLoader vistaRadialLoader;
        LinearLayout linearLayout;
        this.isInitialLoad = false;
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsLaunching, null, false, 6, null);
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null) {
            binding.refreshButton.setEnabled(false);
            binding.launchingMessage.setText(string$default);
            binding.refreshButton.setVisibility(8);
            binding.refreshMessage.setVisibility(8);
            binding.continueButton.setVisibility(8);
        }
        sendAnnouncementEvent(string$default);
        VqFragmentCreatePartyBinding binding2 = getBinding();
        if (binding2 != null && (linearLayout = binding2.launchingContainer) != null) {
            linearLayout.setVisibility(0);
        }
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 != null && (vistaRadialLoader = binding3.launchingLoader) != null) {
            vistaRadialLoader.B();
        }
        loadLinkedTickets(this.isDifferentJoinWindow ? GetLinkedGuestsRequestType.REVIEW : GetLinkedGuestsRequestType.REVIEW_REFRESH);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateRefreshCTABox() throws NoWhenBranchMatchedException {
        LinearLayout linearLayout;
        VistaRadialLoader vistaRadialLoader;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.launchingLoader) != null) {
            vistaRadialLoader.stop();
        }
        VqFragmentCreatePartyBinding binding2 = getBinding();
        if (binding2 != null && (linearLayout = binding2.launchingContainer) != null) {
            linearLayout.setVisibility(8);
        }
        if (CommonExtensionsKt.isSafe(this)) {
            setRefreshMessage();
            VqFragmentCreatePartyBinding binding3 = getBinding();
            if (binding3 != null) {
                binding3.refreshButton.setEnabled(true);
                binding3.refreshButton.setVisibility(0);
                TextView textView = binding3.refreshMessage;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                binding3.refreshButton.sendAccessibilityEvent(8);
                Spanned peptasiaIcon$default = VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.CommonRefreshIcon, null, 2, null);
                String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsAlternateCta, null, false, 6, null);
                try {
                    Typeface typefaceH = h4.h.h(requireContext(), R.font.peptasia);
                    Typeface typefaceH2 = h4.h.h(requireContext(), R.font.twdc_font_heavy);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(((Object) peptasiaIcon$default) + " " + string$default);
                    spannableStringBuilder.setSpan(new g80.b(typefaceH), 0, 1, 34);
                    spannableStringBuilder.setSpan(new g80.b(typefaceH2), 1, spannableStringBuilder.length(), 34);
                    binding3.refreshButton.setText(spannableStringBuilder);
                } catch (Exception unused) {
                    binding3.refreshButton.setText(string$default);
                }
            }
        }
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void closedQuMessage(TextView minus, TextView plus, LinearLayout warningLayout) {
        Button button;
        LinearLayout linearLayout;
        Button button2;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout2;
        Intrinsics.checkNotNullParameter(minus, "minus");
        Intrinsics.checkNotNullParameter(plus, "plus");
        Intrinsics.checkNotNullParameter(warningLayout, "warningLayout");
        if (this.queue.getIsAcceptingPartyCreation() || this.queue.getIsAcceptingJoins()) {
            VqFragmentCreatePartyBinding binding = getBinding();
            if (binding != null && (linearLayout = binding.totalGuestsWarningContainer) != null) {
                linearLayout.setVisibility(8);
            }
            VqFragmentCreatePartyBinding binding2 = getBinding();
            if (binding2 == null || (button = binding2.continueButton) == null) {
                return;
            }
            button.setEnabled(true);
            return;
        }
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 != null && (linearLayout2 = binding3.totalGuestsWarningContainer) != null) {
            linearLayout2.setVisibility(0);
        }
        VqFragmentCreatePartyBinding binding4 = getBinding();
        if (binding4 != null && (textView2 = binding4.totalGuestsWarningIcon) != null) {
            textView2.setText(VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.ReviewDetailsIneligibleGuestsIcon, null, 2, null));
        }
        VqFragmentCreatePartyBinding binding5 = getBinding();
        if (binding5 != null && (textView = binding5.totalGuestsWarningText) != null) {
            textView.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ReviewDetailsQueueUnAvailableMessage, null, false, 6, null));
        }
        VqFragmentCreatePartyBinding binding6 = getBinding();
        if (binding6 != null && (button2 = binding6.continueButton) != null) {
            button2.setEnabled(false);
        }
        minus.setEnabled(false);
        plus.setEnabled(false);
        warningLayout.setVisibility(8);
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

    public final VirtualQueueNavigationEntriesProvider getNavigationEntriesProvider() {
        VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider = this.navigationEntriesProvider;
        if (virtualQueueNavigationEntriesProvider != null) {
            return virtualQueueNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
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
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        LinearLayout linearLayout;
        VistaRadialLoader vistaRadialLoader;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.launchingLoader) != null) {
            vistaRadialLoader.stop();
        }
        VqFragmentCreatePartyBinding binding2 = getBinding();
        if (binding2 != null && (linearLayout = binding2.launchingContainer) != null) {
            linearLayout.setVisibility(8);
        }
        ActivityActions.setTitle$default(getActivityActions(), this.headerText, false, 2, null);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        CreatePartyMainAdapter.Factory createPartyMainAdapterFactory = getCreatePartyMainAdapterFactory();
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        VirtualQueueThemer vqThemer = getVqThemer();
        Bundle arguments = getArguments();
        CreatePartyMainAdapter createPartyMainAdapterCreate = createPartyMainAdapterFactory.create(rVarRequireActivity, this, vqThemer, arguments != null ? arguments.getBoolean(VirtualQueueConstants.SELECT_GUEST_IN_PARTY) : true);
        this.adapter = createPartyMainAdapterCreate;
        if (createPartyMainAdapterCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            createPartyMainAdapterCreate = null;
        }
        u80.h hVar = new u80.h(createPartyMainAdapterCreate);
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 != null && (recyclerView4 = binding3.itemList) != null) {
            recyclerView4.setItemAnimator(defaultItemAnimator);
        }
        VqFragmentCreatePartyBinding binding4 = getBinding();
        if (binding4 != null && (recyclerView3 = binding4.itemList) != null) {
            recyclerView3.setLayoutManager(linearLayoutManager);
        }
        VqFragmentCreatePartyBinding binding5 = getBinding();
        if (binding5 != null && (recyclerView2 = binding5.itemList) != null) {
            CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
            if (createPartyMainAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                createPartyMainAdapter = null;
            }
            recyclerView2.setAdapter(createPartyMainAdapter);
        }
        VqFragmentCreatePartyBinding binding6 = getBinding();
        if (binding6 != null && (recyclerView = binding6.itemList) != null) {
            recyclerView.s(hVar);
        }
        loadLinkedTickets$default(this, null, 1, null);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == getNavigationEntriesProvider().getLinkingRequestCode()) {
            if (resultCode == -1) {
                loadLinkedTickets$default(this, null, 1, null);
                return;
            }
            VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
            List<LinkedGuest> list = this.allGuests;
            Queue queue = this.queue;
            int size = this.selectedGuests.size();
            String simpleName = CreatePartyFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            virtualQueueAnalytics.trackCreatePartyLoad(list, queue, size, simpleName);
        }
    }

    public boolean onBackPressed() {
        getVirtualQueueAnalytics().trackBackPress();
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.updatedPartySize));
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_BACK_PRESSED.getAttrName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        return false;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        observeViewModel();
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.vq_fragment_create_party, container, false);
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
            this.isAnonymous = arguments.getBoolean("isAnonymous", false);
            this.suppressHowToEnter = arguments.getBoolean(VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, false);
            this.originatedFromDeeplink = arguments.getBoolean(VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, false);
            this.suppressCloseOnConfirmation = Intrinsics.areEqual(arguments.getString(VirtualQueueConstants.SUPPRESS_OVERVIEW_PARAM), "yes");
        }
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        kotlinx.coroutines.q0.f(this, (CancellationException) null, 1, (Object) null);
    }

    public void onResume() {
        super.onResume();
        SnowballHeader header = getActivityActions().getHeader();
        if (header != null) {
            header.setVisibility(0);
        }
        if (this.needsRefreshForLinkedTickets) {
            loadLinkedTickets$default(this, null, 1, null);
        }
        PerformanceTracking performanceTracking = getPerformanceTracking();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.CREATE_PARTY_SCREEN;
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        PerformanceTracking.logLoadTime$default(performanceTracking, performanceTrackingScreenName, viewRequireView, "", true, false, 16, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public /* bridge */ void onTripsFnfDrawerToggled(boolean z) {
        super.onTripsFnfDrawerToggled(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        PtrDisneyContainer ptrDisneyContainer;
        VistaRadialLoader vistaRadialLoader;
        Button button;
        Button button2;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.eventAttributes.put(PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName(), PerformanceTrackingScreenName.CREATE_PARTY_SCREEN.getScreenName());
        this.headerText = VirtualQueueThemer.getString$default(getVqThemer(), !this.isAnonymous ? VQStringType.CreatePartyHeaderWithDeepLink : VQStringType.CreatePartyHeader, null, false, 6, null);
        VqFragmentCreatePartyBinding binding = getBinding();
        PtrMyQueuesHeader ptrMyQueuesHeader = null;
        if (binding != null && (button2 = binding.continueButton) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(button2, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.c
                public final Object invoke() {
                    return CreatePartyFragment.onViewCreated$lambda$0(this.a);
                }
            }, 1, null);
        }
        VqFragmentCreatePartyBinding binding2 = getBinding();
        if (binding2 != null && (button = binding2.refreshButton) != null) {
            button.setVisibility(0);
            CommonExtensionsKt.setOnDebouncedClickListener$default(button, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.d
                public final Object invoke() {
                    return CreatePartyFragment.onViewCreated$lambda$1$0(this.a);
                }
            }, 1, null);
        }
        if (getLocationMonitor().b(true) == null) {
            getLocationMonitor().a(true);
        }
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 != null && (vistaRadialLoader = binding3.launchingLoader) != null) {
            vistaRadialLoader.q(new VistaRadialLoaderModel(null, null, r80.h.SMALL, r80.f.STACKED, r80.d.LOTTIE, null, null, 99, null), new LoaderReportModel("VqCreatePartyLaunchingLoader", Reflection.getOrCreateKotlinClass(CreatePartyFragment.class).getSimpleName(), qm.r.c.MA, qm.r.b.PARTIAL, null, 16, null));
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
        ptrMyQueuesHeader3.configureLoader("VqCreatePartyPtrLoader", Reflection.getOrCreateKotlinClass(CreatePartyFragment.class).getSimpleName());
        PtrMyQueuesHeader ptrMyQueuesHeader4 = this.headerView;
        if (ptrMyQueuesHeader4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            ptrMyQueuesHeader4 = null;
        }
        ptrMyQueuesHeader4.setVisibility(8);
        VqFragmentCreatePartyBinding binding4 = getBinding();
        if (binding4 != null) {
            PtrDisneyContainer ptrDisneyContainer2 = binding4.pullToRefreshContainer;
            PtrMyQueuesHeader ptrMyQueuesHeader5 = this.headerView;
            if (ptrMyQueuesHeader5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                ptrMyQueuesHeader5 = null;
            }
            ptrDisneyContainer2.f(ptrMyQueuesHeader5);
            PtrDisneyContainer ptrDisneyContainer3 = binding4.pullToRefreshContainer;
            PtrMyQueuesHeader ptrMyQueuesHeader6 = this.headerView;
            if (ptrMyQueuesHeader6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
            } else {
                ptrMyQueuesHeader = ptrMyQueuesHeader6;
            }
            ptrDisneyContainer3.setHeaderView(ptrMyQueuesHeader);
            binding4.pullToRefreshContainer.setEnablePtr(true);
        }
        VqFragmentCreatePartyBinding binding5 = getBinding();
        if (binding5 == null || (ptrDisneyContainer = binding5.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.setPtrHandler(new a90.b() { // from class: com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment.onViewCreated.5
            @Override // a90.b
            public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view2, View view3) {
                return super.checkCanDoRefresh(ptrBaseContainer, view2, view3);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // a90.b
            public void onRefreshBegin(PtrBaseContainer frame) throws NoWhenBranchMatchedException {
                PtrDisneyContainer ptrDisneyContainer4;
                PtrDisneyContainer ptrDisneyContainer5;
                Intrinsics.checkNotNullParameter(frame, "frame");
                if (!CreatePartyFragment.this.getQueueStateManagement().isQueueInEarlyPartyCreationMode(CreatePartyFragment.this.queue) || !CreatePartyFragment.this.isAnonymous) {
                    VqFragmentCreatePartyBinding binding6 = CreatePartyFragment.this.getBinding();
                    if (binding6 == null || (ptrDisneyContainer4 = binding6.pullToRefreshContainer) == null) {
                        return;
                    }
                    ptrDisneyContainer4.E();
                    return;
                }
                if (!CreatePartyFragment.this.isInitialLoad) {
                    CreatePartyFragment.this.getVirtualQueueAnalytics().trackCreatePartyRefresh(CreatePartyFragment.this.queue, false);
                }
                VqFragmentCreatePartyBinding binding7 = CreatePartyFragment.this.getBinding();
                if (binding7 != null && (ptrDisneyContainer5 = binding7.pullToRefreshContainer) != null) {
                    ptrDisneyContainer5.setEnabled(false);
                }
                CreatePartyFragment.this.startSoftRefresh();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // a90.b
            public void onRefreshFinish() throws NoWhenBranchMatchedException {
                PtrDisneyContainer ptrDisneyContainer4;
                if (CreatePartyFragment.this.getQueueStateManagement().isQueueInEarlyPartyCreationMode(CreatePartyFragment.this.queue) && CreatePartyFragment.this.isAnonymous) {
                    if (CommonExtensionsKt.isSafe(CreatePartyFragment.this)) {
                        VqFragmentCreatePartyBinding binding6 = CreatePartyFragment.this.getBinding();
                        if (binding6 != null && (ptrDisneyContainer4 = binding6.pullToRefreshContainer) != null) {
                            ptrDisneyContainer4.setEnabled(true);
                        }
                        CreatePartyFragment.this.isInitialLoad = false;
                    }
                    VqFragmentCreatePartyBinding binding7 = CreatePartyFragment.this.getBinding();
                    if (binding7 != null) {
                        binding7.launchingLoader.stop();
                        binding7.launchingContainer.setVisibility(8);
                        binding7.continueButtonWrapper.setVisibility(0);
                    }
                }
            }
        });
    }

    public final void setCreatePartyMainAdapterFactory(CreatePartyMainAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.createPartyMainAdapterFactory = factory;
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

    public final void setNavigationEntriesProvider(VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(virtualQueueNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public final void setParkAppConfiguration(com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public final void setPerformanceTracking(PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setQueueStateManagement(QueueStateManagement queueStateManagement) {
        Intrinsics.checkNotNullParameter(queueStateManagement, "<set-?>");
        this.queueStateManagement = queueStateManagement;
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

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void showConfirmation(GetPositionsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ActivityActions.navigateTo$default(getActivityActions(), VirtualQueueConfirmationFragment.INSTANCE.newInstance(response, this.completionDeepLink, this.suppressCloseOnConfirmation, this.queue.getContentId()), new p70.e(), true, false, false, 24, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void showLinkTicket() {
        getVirtualQueueAnalytics().trackLinkTicketOrPass();
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.updatedPartySize));
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getActivityActions().navigateTo(getNavigationEntriesProvider().getLinkTicketsAndPassesNavigationEntry());
        this.needsRefreshForLinkedTickets = true;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void toggledGuestSelection(boolean selected) {
        VirtualQueueAnalytics.trackGuestSelectionToggled$default(getVirtualQueueAnalytics(), selected, null, 2, null);
        this.changesMade++;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void toggledSelectAll(boolean selected) {
        if (selected) {
            int i = this.updatedPartySize;
            int i2 = this.currentMaxParty;
            if (i > i2) {
                showMaxPartySizeExceededErrorMessage(false, i2);
            }
        }
        getVirtualQueueAnalytics().trackSelectAllToggled(selected, this.allGuests, this.queue);
        this.changesMade++;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void updateAnonymousPartySize(int partySize) {
        Button button;
        this.anonymousPartySize = partySize;
        this.changesMade++;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding == null || (button = binding.continueButton) == null) {
            return;
        }
        button.setEnabled(partySize > 0 && partySize <= this.currentMaxParty);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void updatedPartySize(int size) {
        Button button;
        this.updatedPartySize = size;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding == null || (button = binding.continueButton) == null) {
            return;
        }
        boolean z = false;
        if (1 <= size && size <= this.currentMaxParty) {
            z = true;
        }
        button.setEnabled(z);
    }
}
