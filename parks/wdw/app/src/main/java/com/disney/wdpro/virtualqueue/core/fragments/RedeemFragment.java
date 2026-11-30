package com.disney.wdpro.virtualqueue.core.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueDestinationProviderImpl;
import com.disney.wdpro.virtualqueue.core.VirtualQueueFoundationActivity;
import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;
import com.disney.wdpro.virtualqueue.core.interfaces.FragmentActions;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingAttribute;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingEventName;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.manager.event.GetPositionsEvent;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentRedeemBinding;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Position;
import com.disney.wdpro.virtualqueue.service.model.PositionsResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.themer.VQColorType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.redeem.BarcodeScrollListener;
import com.disney.wdpro.virtualqueue.ui.redeem.RedeemAdapter;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ^2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002_^B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001d\u0010F\u001a\u0004\u0018\u00010A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR.\u0010T\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020S0R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020Z8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006`"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lbn/a;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "", "loadTickets", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;", "event", "onGetPositions", "(Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;)V", "showTickets", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "onResume", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProviderImpl;", "virtualQueueDestinationProvider", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProviderImpl;", "getVirtualQueueDestinationProvider", "()Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProviderImpl;", "setVirtualQueueDestinationProvider", "(Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProviderImpl;)V", "Lcom/disney/wdpro/virtualqueue/ui/redeem/RedeemAdapter$Factory;", "redeemAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/redeem/RedeemAdapter$Factory;", "getRedeemAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/redeem/RedeemAdapter$Factory;", "setRedeemAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/redeem/RedeemAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentRedeemBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentRedeemBinding;", "binding", "Lcom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment$RedeemGuests;", "redeemGuests", "Lcom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment$RedeemGuests;", "", VirtualQueueConstants.POSITION_ID_HASH_PARAM, "Ljava/lang/String;", "ticketLoaded", "Z", "Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeScrollListener;", "barcodeScrollListener", "Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeScrollListener;", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "RedeemGuests", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1563#2:346\n1634#2,3:347\n774#2:351\n865#2,2:352\n1#3:350\n*S KotlinDebug\n*F\n+ 1 RedeemFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment\n*L\n192#1:346\n192#1:347,3\n204#1:351\n204#1:352,2\n*E\n"})
public final class RedeemFragment extends VirtualQueueBaseFragment implements bn.a, kotlinx.coroutines.p0 {

    @Nullable
    private BarcodeScrollListener barcodeScrollListener;

    @NotNull
    private Map<String, Object> eventAttributes;

    @Inject
    public PerformanceTracking performanceTracking;

    @NotNull
    private String positionIdHash;

    @Inject
    public RedeemAdapter.Factory redeemAdapterFactory;

    @NotNull
    private RedeemGuests redeemGuests;
    private boolean ticketLoaded;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueDestinationProviderImpl virtualQueueDestinationProvider;

    @Inject
    public VirtualQueueManager virtualQueueManager;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(RedeemFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentRedeemBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final /* synthetic */ kotlinx.coroutines.p0 $$delegate_0 = kotlinx.coroutines.q0.b();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, RedeemFragment$binding$2.INSTANCE);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment;", "data", "Landroid/os/Bundle;", "navigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "position", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "guests", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntentNavigationEntry navigationEntry(@NotNull Context context, @NotNull Position position, @NotNull List<LinkedGuest> guests, @NotNull Queue queue) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(guests, "guests");
            Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
            Intent intentCreateIntent = VirtualQueueStackActivity.INSTANCE.createIntent(context);
            intentCreateIntent.putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_REDEEM);
            intentCreateIntent.putExtra(VirtualQueueConstants.PARTY_GUESTS_PARAM, new RedeemGuests(guests, position, queue));
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intentCreateIntent).v(100).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        @NotNull
        public final RedeemFragment newInstance(@Nullable Bundle data) {
            RedeemFragment redeemFragment = new RedeemFragment();
            redeemFragment.setArguments(data);
            return redeemFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B'\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0013j\b\u0012\u0004\u0012\u00020\u0004`\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/RedeemFragment$RedeemGuests;", "Ljava/io/Serializable;", "guests", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "position", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Position;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "getPosition", "()Lcom/disney/wdpro/virtualqueue/service/model/Position;", "setPosition", "(Lcom/disney/wdpro/virtualqueue/service/model/Position;)V", "getQueue", "()Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "setQueue", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getGuests", "()Ljava/util/ArrayList;", "setGuests", "(Ljava/util/ArrayList;)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class RedeemGuests implements Serializable {

        @NotNull
        private ArrayList<LinkedGuest> guests;

        @NotNull
        private Position position;

        @NotNull
        private Queue queue;

        public RedeemGuests(@NotNull List<LinkedGuest> list, @NotNull Position position, @NotNull Queue queue) {
            Intrinsics.checkNotNullParameter(list, "guests");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
            this.position = position;
            this.queue = queue;
            ArrayList<LinkedGuest> arrayListJ = q1.j(com.google.common.collect.g0.q(list).x(LinkedGuestUtils.INSTANCE.getSortComparator()));
            Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
            this.guests = arrayListJ;
        }

        @NotNull
        public final ArrayList<LinkedGuest> getGuests() {
            return this.guests;
        }

        @NotNull
        public final Position getPosition() {
            return this.position;
        }

        @NotNull
        public final Queue getQueue() {
            return this.queue;
        }

        public final void setGuests(@NotNull ArrayList<LinkedGuest> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.guests = arrayList;
        }

        public final void setPosition(@NotNull Position position) {
            Intrinsics.checkNotNullParameter(position, "<set-?>");
            this.position = position;
        }

        public final void setQueue(@NotNull Queue queue) {
            Intrinsics.checkNotNullParameter(queue, "<set-?>");
            this.queue = queue;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.RedeemFragment$loadTickets$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.RedeemFragment$loadTickets$1", f = "RedeemFragment.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RedeemFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueManager virtualQueueManager = RedeemFragment.this.getVirtualQueueManager();
                this.label = 1;
                obj = virtualQueueManager.getPositions(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            RedeemFragment.this.onGetPositions((GetPositionsEvent) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RedeemFragment() {
        LinkedList linkedListM = q1.m();
        Intrinsics.checkNotNullExpressionValue(linkedListM, "newLinkedList(...)");
        this.redeemGuests = new RedeemGuests(linkedListM, new Position(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null), new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null));
        this.positionIdHash = "";
        this.eventAttributes = new LinkedHashMap();
    }

    private final VqFragmentRedeemBinding getBinding() {
        return (VqFragmentRedeemBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final void loadTickets() {
        VistaRadialLoader vistaRadialLoader;
        FrameLayout frameLayout;
        VqFragmentRedeemBinding binding = getBinding();
        if (binding != null && (frameLayout = binding.loaderOverlay) != null) {
            frameLayout.setVisibility(0);
        }
        VqFragmentRedeemBinding binding2 = getBinding();
        if (binding2 != null && (vistaRadialLoader = binding2.loader) != null) {
            vistaRadialLoader.u();
        }
        kotlinx.coroutines.i.d(this, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ResourceType"})
    public final void onGetPositions(GetPositionsEvent event) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Object next;
        Position position;
        Object next2;
        FrameLayout frameLayout;
        VistaRadialLoader vistaRadialLoader;
        if (this.ticketLoaded) {
            return;
        }
        VqFragmentRedeemBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.loader) != null) {
            vistaRadialLoader.stop();
        }
        VqFragmentRedeemBinding binding2 = getBinding();
        if (binding2 != null && (frameLayout = binding2.loaderOverlay) != null) {
            frameLayout.setVisibility(8);
        }
        GetPositionsResponse getPositionsResponse = (GetPositionsResponse) event.getPayload();
        if (event.isSuccess() && getPositionsResponse != null && getPositionsResponse.getResponseStatus() == PositionsResponseStatus.OK) {
            VirtualQueueThemer vqThemer = getVqThemer();
            List<Queue> queues = getPositionsResponse.getQueues();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(queues, 10));
            Iterator<T> it = queues.iterator();
            while (it.hasNext()) {
                arrayList.add(((Queue) it.next()).getContentId());
            }
            vqThemer.refreshDocuments(arrayList);
            if (StringsKt.isBlank(this.positionIdHash)) {
                Iterator<T> it2 = getPositionsResponse.getPositions().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!((Position) next).getIsSummoned());
                position = (Position) next;
            } else {
                Iterator<T> it3 = getPositionsResponse.getPositions().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    Position position2 = (Position) next2;
                    if (Intrinsics.areEqual(position2.getPositionIdHash(), this.positionIdHash) && position2.getIsSummoned()) {
                        break;
                    }
                }
                position = (Position) next2;
            }
            if (position != null) {
                List<LinkedGuest> guests = getPositionsResponse.getGuests();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : guests) {
                    if (position.getGuestIds().contains(((LinkedGuest) obj).getGuestId())) {
                        arrayList2.add(obj);
                    }
                }
                Queue queueById = getPositionsResponse.getQueueById(position.getQueueId());
                if (queueById == null) {
                    queueById = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
                }
                this.redeemGuests = new RedeemGuests(arrayList2, position, queueById);
                showTickets();
                return;
            }
        }
        int[] iArr = {Color.parseColor(getString(R.color.vq_onboarding_light_blue)), Color.parseColor(getString(R.color.vq_onboarding_dark_blue))};
        VqFragmentRedeemBinding binding3 = getBinding();
        if (binding3 != null && (linearLayout2 = binding3.errorContainer) != null) {
            CommonExtensionsKt.setGradientBackground(linearLayout2, iArr);
        }
        VqFragmentRedeemBinding binding4 = getBinding();
        if (binding4 != null && (linearLayout = binding4.errorContainer) != null) {
            linearLayout.setVisibility(0);
        }
        VqFragmentRedeemBinding binding5 = getBinding();
        if (binding5 != null && (textView4 = binding5.errorTitle) != null) {
            textView4.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.RedeemLoadingErrorTitle, null, false, 6, null));
        }
        VqFragmentRedeemBinding binding6 = getBinding();
        if (binding6 != null && (textView3 = binding6.errorTitle) != null) {
            textView3.setTextColor(VirtualQueueThemer.getColor$default(getVqThemer(), VQColorType.RedeemBgTextColor, null, 2, null));
        }
        VqFragmentRedeemBinding binding7 = getBinding();
        if (binding7 != null && (textView2 = binding7.errorDetail) != null) {
            textView2.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.RedeemLoadingErrorDetail, null, false, 6, null));
        }
        VqFragmentRedeemBinding binding8 = getBinding();
        if (binding8 == null || (textView = binding8.errorDetail) == null) {
            return;
        }
        textView.setTextColor(VirtualQueueThemer.getColor$default(getVqThemer(), VQColorType.RedeemBgTextColor, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(RedeemFragment redeemFragment, View view) {
        BarcodeScrollListener barcodeScrollListener = redeemFragment.barcodeScrollListener;
        redeemFragment.getVirtualQueueAnalytics().trackRedeemDone((barcodeScrollListener != null ? barcodeScrollListener.getLastPosition() : 0) + 1, redeemFragment.redeemGuests.getGuests().size(), redeemFragment.redeemGuests.getQueue());
        redeemFragment.onBackPressed();
    }

    private final void showTickets() {
        ScrollView scrollView;
        TextView textView;
        RecyclerView recyclerView;
        ConstraintLayout constraintLayout;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        ScrollView scrollView2;
        FrameLayout frameLayout;
        VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
        String simpleName = RedeemFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        virtualQueueAnalytics.trackRedeemLoad(simpleName, this.redeemGuests.getPosition(), this.redeemGuests.getQueue(), this.redeemGuests.getGuests());
        this.ticketLoaded = true;
        VqFragmentRedeemBinding binding = getBinding();
        if (binding != null && (frameLayout = binding.loaderOverlay) != null) {
            frameLayout.setVisibility(8);
        }
        VqFragmentRedeemBinding binding2 = getBinding();
        if (binding2 != null && (scrollView2 = binding2.scroller) != null) {
            scrollView2.setVisibility(0);
        }
        RedeemAdapter.Factory redeemAdapterFactory = getRedeemAdapterFactory();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        RedeemAdapter redeemAdapterCreate = redeemAdapterFactory.create(contextRequireContext, getVqThemer(), getVirtualQueueDestinationProvider());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        VqFragmentRedeemBinding binding3 = getBinding();
        if (binding3 != null && (recyclerView3 = binding3.ticketRecycler) != null) {
            recyclerView3.setLayoutManager(linearLayoutManager);
        }
        VqFragmentRedeemBinding binding4 = getBinding();
        if (binding4 != null && (recyclerView2 = binding4.ticketRecycler) != null) {
            recyclerView2.setAdapter(redeemAdapterCreate);
        }
        redeemAdapterCreate.setGuests(this.redeemGuests.getGuests(), this.redeemGuests.getPosition(), this.redeemGuests.getQueue());
        androidx.recyclerview.widget.v vVar = new androidx.recyclerview.widget.v();
        VqFragmentRedeemBinding binding5 = getBinding();
        BarcodeScrollListener barcodeScrollListener = null;
        vVar.attachToRecyclerView(binding5 != null ? binding5.ticketRecycler : null);
        VqFragmentRedeemBinding binding6 = getBinding();
        if (binding6 != null && (textView4 = binding6.ticketCountIndicator) != null) {
            textView4.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.RedeemTicketIndicator, MapsKt.mapOf(new Pair[]{TuplesKt.to("current", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE), TuplesKt.to("total", String.valueOf(this.redeemGuests.getGuests().size()))}), null, false, 12, null));
        }
        VqFragmentRedeemBinding binding7 = getBinding();
        if (binding7 != null && (textView3 = binding7.ticketCountIndicator) != null) {
            textView3.setVisibility(this.redeemGuests.getQueue().getGuestIdMode() == QueueGuestIdMode.IDENTIFIED ? 0 : 8);
        }
        VqFragmentRedeemBinding binding8 = getBinding();
        if (binding8 != null && (textView2 = binding8.ticketCountIndicator) != null) {
            textView2.setTextColor(getVqThemer().getColor(VQColorType.RedeemBgTextColor, this.redeemGuests.getQueue().getContentId()));
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getVqThemer().getColor(VQColorType.RedeemBgStartColor, this.redeemGuests.getQueue().getContentId()), getVqThemer().getColor(VQColorType.RedeemBgEndColor, this.redeemGuests.getQueue().getContentId())});
        gradientDrawable.setCornerRadius(BitmapDescriptorFactory.HUE_RED);
        VqFragmentRedeemBinding binding9 = getBinding();
        if (binding9 != null && (constraintLayout = binding9.redeemContainer) != null) {
            constraintLayout.setBackground(gradientDrawable);
        }
        VqFragmentRedeemBinding binding10 = getBinding();
        if (binding10 != null && (textView = binding10.ticketCountIndicator) != null) {
            BarcodeScrollListener barcodeScrollListener2 = new BarcodeScrollListener(getVirtualQueueAnalytics(), getVqThemer(), this.redeemGuests.getQueue(), this.redeemGuests.getPosition(), this.redeemGuests.getGuests(), vVar, textView, this.redeemGuests.getGuests().size());
            VqFragmentRedeemBinding binding11 = getBinding();
            if (binding11 != null && (recyclerView = binding11.ticketRecycler) != null) {
                recyclerView.addOnScrollListener(barcodeScrollListener2);
            }
            barcodeScrollListener = barcodeScrollListener2;
        }
        this.barcodeScrollListener = barcodeScrollListener;
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        VqFragmentRedeemBinding binding12 = getBinding();
        if (binding12 == null || (scrollView = binding12.scroller) == null) {
            return;
        }
        scrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.virtualqueue.core.fragments.a0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RedeemFragment.showTickets$lambda$1(intRef, intRef2, this, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showTickets$lambda$1(Ref.IntRef intRef, Ref.IntRef intRef2, RedeemFragment redeemFragment, View view, MotionEvent motionEvent) {
        RecyclerView recyclerView;
        RecyclerView.h adapter;
        RecyclerView recyclerView2;
        int action = motionEvent.getAction();
        if (action == 0) {
            intRef.element = (int) motionEvent.getX();
        } else if (action == 1) {
            if (intRef.element < motionEvent.getX()) {
                int i = intRef2.element;
                if (i - 1 >= 0) {
                    intRef2.element = i - 1;
                }
            } else {
                int i2 = intRef2.element + 1;
                VqFragmentRedeemBinding binding = redeemFragment.getBinding();
                if (i2 < ((binding == null || (recyclerView = binding.ticketRecycler) == null || (adapter = recyclerView.getAdapter()) == null) ? 0 : adapter.getItemCount())) {
                    intRef2.element++;
                }
            }
            VqFragmentRedeemBinding binding2 = redeemFragment.getBinding();
            if (binding2 != null && (recyclerView2 = binding2.ticketRecycler) != null) {
                recyclerView2.smoothScrollToPosition(intRef2.element);
            }
        }
        return true;
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @NotNull
    public final Map<String, Object> getEventAttributes() {
        return this.eventAttributes;
    }

    @NotNull
    public final PerformanceTracking getPerformanceTracking() {
        PerformanceTracking performanceTracking = this.performanceTracking;
        if (performanceTracking != null) {
            return performanceTracking;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTracking");
        return null;
    }

    @NotNull
    public final RedeemAdapter.Factory getRedeemAdapterFactory() {
        RedeemAdapter.Factory factory = this.redeemAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("redeemAdapterFactory");
        return null;
    }

    @NotNull
    public final VirtualQueueAnalytics getVirtualQueueAnalytics() {
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        if (virtualQueueAnalytics != null) {
            return virtualQueueAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueAnalytics");
        return null;
    }

    @NotNull
    public final VirtualQueueDestinationProviderImpl getVirtualQueueDestinationProvider() {
        VirtualQueueDestinationProviderImpl virtualQueueDestinationProviderImpl = this.virtualQueueDestinationProvider;
        if (virtualQueueDestinationProviderImpl != null) {
            return virtualQueueDestinationProviderImpl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueDestinationProvider");
        return null;
    }

    @NotNull
    public final VirtualQueueManager getVirtualQueueManager() {
        VirtualQueueManager virtualQueueManager = this.virtualQueueManager;
        if (virtualQueueManager != null) {
            return virtualQueueManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueManager");
        return null;
    }

    public boolean onBackPressed() {
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        VirtualQueueFoundationActivity.Companion companion = VirtualQueueFoundationActivity.INSTANCE;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        Intent intentCreateIntent = companion.createIntent(rVarRequireActivity);
        intentCreateIntent.putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_MY_QUEUES);
        intentCreateIntent.putExtra(VirtualQueueConstants.QUEUE_ID_PARAM, this.redeemGuests.getPosition().getQueueId());
        intentCreateIntent.putExtra(VirtualQueueConstants.GUEST_IDS_PARAM, q1.j(this.redeemGuests.getPosition().getGuestIds()));
        requireActivity().setResult(-1, intentCreateIntent);
        requireActivity().finish();
        return true;
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.vq_fragment_redeem, container, false);
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        kotlinx.coroutines.q0.f(this, (CancellationException) null, 1, (Object) null);
    }

    public void onResume() {
        super.onResume();
        PerformanceTracking performanceTracking = getPerformanceTracking();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.REDEEM_SCREEN;
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        FragmentActions.pageLoadTimeTracking$default(this, performanceTracking, performanceTrackingScreenName, viewRequireView, true, false, 16, null);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String string;
        Button button;
        Button button2;
        Serializable serializable;
        VistaRadialLoader vistaRadialLoader;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.RedeemLoading, null, false, 6, null);
        VqFragmentRedeemBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.loader) != null) {
            vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(string$default, string$default, (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("VqRedeemLoader", Reflection.getOrCreateKotlinClass(RedeemFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, (Map) null, 16, (DefaultConstructorMarker) null));
        }
        Object systemService = requireContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(RedeemFragment.class.getName());
            accessibilityEventObtain.setPackageName(requireContext().getPackageName());
            accessibilityEventObtain.getText().add(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.RedeemOverviewAccessibility, null, false, 6, null));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        Bundle arguments = getArguments();
        if (arguments != null && (serializable = arguments.getSerializable(VirtualQueueConstants.PARTY_GUESTS_PARAM)) != null) {
            this.redeemGuests = (RedeemGuests) serializable;
            showTickets();
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString(VirtualQueueConstants.POSITION_ID_HASH_PARAM)) == null) {
            string = "";
        }
        this.positionIdHash = string;
        SnowballHeader header = getActivityActions().getHeader();
        if (header != null) {
            header.hide();
        }
        if (!this.ticketLoaded) {
            loadTickets();
        }
        VqFragmentRedeemBinding binding2 = getBinding();
        if (binding2 != null && (button2 = binding2.doneButton) != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.core.fragments.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RedeemFragment.onViewCreated$lambda$1(this.a, view2);
                }
            });
        }
        VqFragmentRedeemBinding binding3 = getBinding();
        if (binding3 != null && (button = binding3.doneButton) != null) {
            button.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.RedeemMainCta, null, false, 6, null));
        }
        this.eventAttributes.put(PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName(), PerformanceTrackingScreenName.REDEEM_SCREEN.getScreenName());
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
    }

    public final void setEventAttributes(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventAttributes = map;
    }

    public final void setPerformanceTracking(@NotNull PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setRedeemAdapterFactory(@NotNull RedeemAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.redeemAdapterFactory = factory;
    }

    public final void setVirtualQueueAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public final void setVirtualQueueDestinationProvider(@NotNull VirtualQueueDestinationProviderImpl virtualQueueDestinationProviderImpl) {
        Intrinsics.checkNotNullParameter(virtualQueueDestinationProviderImpl, "<set-?>");
        this.virtualQueueDestinationProvider = virtualQueueDestinationProviderImpl;
    }

    public final void setVirtualQueueManager(@NotNull VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }
}
