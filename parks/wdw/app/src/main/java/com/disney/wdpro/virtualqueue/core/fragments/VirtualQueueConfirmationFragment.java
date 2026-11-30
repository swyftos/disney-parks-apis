package com.disney.wdpro.virtualqueue.core.fragments;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.ConfirmationActions;
import com.disney.wdpro.virtualqueue.core.interfaces.PositionActions;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingAttribute;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingEventName;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentConfirmationBinding;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Position;
import com.disney.wdpro.virtualqueue.service.model.PositionsResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u0000 v2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001vB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!J%\u0010%\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010\u0010J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J-\u00104\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000#2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000eH\u0016¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u000eH\u0016¢\u0006\u0004\b7\u0010\u0006J\u000f\u00108\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u0010\u0006R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010U\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010B\u001a\u0004\bV\u0010D\"\u0004\bW\u0010FR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001d\u0010d\u001a\u0004\u0018\u00010_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010kR\u0016\u0010m\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010iR.\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020o0n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006w"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/VirtualQueueConfirmationFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/ConfirmationActions;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PositionActions;", "Lbn/a;", "<init>", "()V", "", "returnWindowMinutes", "", "getReturnTime", "(I)Ljava/lang/String;", "", "isFromCloseButton", "", "handleScreenClose", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onBackPressed", "()Z", VirtualQueueConstants.QUEUE_ID_PARAM, "", "guestIds", "showMyQueues", "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "position", "showLeaveQueue", "(Lcom/disney/wdpro/virtualqueue/service/model/Position;)V", "fromMainButton", "startJoinFlow", "facilityId", "showDirections", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guests", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "showRedeem", "(Lcom/disney/wdpro/virtualqueue/service/model/Position;Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "requestEnableBluetooth", "requestEnableLocation", "requestEnablePushNotifications", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "vqAnalytics", "getVqAnalytics", "setVqAnalytics", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "queuesPositionsAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "getQueuesPositionsAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "setQueuesPositionsAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentConfirmationBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentConfirmationBinding;", "binding", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "positionsResponse", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "completionDeepLink", "Ljava/lang/String;", "isDeepLinkedFlow", "Z", "suppressClose", VirtualQueueConstants.CONTENT_ID, "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVirtualQueueConfirmationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueConfirmationFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/VirtualQueueConfirmationFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
public final class VirtualQueueConfirmationFragment extends VirtualQueueBaseFragment implements ConfirmationActions, PositionActions, bn.a {
    private boolean isDeepLinkedFlow;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public PerformanceTracking performanceTracking;

    @Inject
    public QueuesPositionsAdapter.Factory queuesPositionsAdapterFactory;
    private boolean suppressClose;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;

    @Inject
    public VirtualQueueAnalytics vqAnalytics;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(VirtualQueueConfirmationFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentConfirmationBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, VirtualQueueConfirmationFragment$binding$2.INSTANCE);

    @NotNull
    private GetPositionsResponse positionsResponse = new GetPositionsResponse(null, null, null, null, false, 31, null);

    @NotNull
    private String completionDeepLink = "";

    @NotNull
    private String contentId = "";

    @NotNull
    private Map<String, Object> eventAttributes = new LinkedHashMap();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/VirtualQueueConfirmationFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/VirtualQueueConfirmationFragment;", "data", "Landroid/os/Bundle;", "response", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "completionDeepLink", "", VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, "", VirtualQueueConstants.CONTENT_ID, "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VirtualQueueConfirmationFragment newInstance(@Nullable Bundle data) {
            VirtualQueueConfirmationFragment virtualQueueConfirmationFragment = new VirtualQueueConfirmationFragment();
            virtualQueueConfirmationFragment.setArguments(data);
            return virtualQueueConfirmationFragment;
        }

        private Companion() {
        }

        @NotNull
        public final VirtualQueueConfirmationFragment newInstance(@NotNull GetPositionsResponse response, @NotNull String completionDeepLink, boolean suppressCloseOnConfirmation, @NotNull String contentId) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(completionDeepLink, "completionDeepLink");
            Intrinsics.checkNotNullParameter(contentId, VirtualQueueConstants.CONTENT_ID);
            Bundle bundle = new Bundle();
            bundle.putSerializable(VirtualQueueConstants.QUEUE_POSITION_PARAM, response);
            bundle.putSerializable("completionDeepLink", completionDeepLink);
            bundle.putBoolean(VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, suppressCloseOnConfirmation);
            bundle.putString(VirtualQueueConstants.CONTENT_ID, contentId);
            return newInstance(bundle);
        }
    }

    private final VqFragmentConfirmationBinding getBinding() {
        return (VqFragmentConfirmationBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final String getReturnTime(int returnWindowMinutes) {
        if (returnWindowMinutes <= 0) {
            return VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationReturnTimeAllDay, this.contentId, false, 4, null);
        }
        if (returnWindowMinutes % 60 != 0) {
            return VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationReturnTimeWithinMinutes, MapsKt.mapOf(TuplesKt.to("minutes", String.valueOf(returnWindowMinutes))), this.contentId, false, 8, null);
        }
        int i = (int) (returnWindowMinutes / 60.0f);
        return i == 1 ? VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationReturnTimeWithinNextHour, this.contentId, false, 4, null) : VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationReturnTimeWithinHours, MapsKt.mapOf(TuplesKt.to("hours", String.valueOf(i))), this.contentId, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenClose(boolean isFromCloseButton) {
        getVirtualQueueAnalytics().trackConfirmationContinue(this.positionsResponse, isFromCloseButton);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        Position position = (Position) CollectionsKt.getOrNull(this.positionsResponse.getPositions(), 0);
        if (position == null) {
            position = new Position(null, null, 0, 0, 0L, false, null, null, false, false, null, 0, 0, null, 0, null, null, null, false, 524287, null);
        }
        showMyQueues(position.getQueueId(), position.getGuestIds());
    }

    @NotNull
    public final Map<String, Object> getEventAttributes() {
        return this.eventAttributes;
    }

    @NotNull
    public final com.disney.wdpro.commons.n getParkAppConfiguration() {
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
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
    public final QueuesPositionsAdapter.Factory getQueuesPositionsAdapterFactory() {
        QueuesPositionsAdapter.Factory factory = this.queuesPositionsAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("queuesPositionsAdapterFactory");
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
    public final VirtualQueueManager getVirtualQueueManager() {
        VirtualQueueManager virtualQueueManager = this.virtualQueueManager;
        if (virtualQueueManager != null) {
            return virtualQueueManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueManager");
        return null;
    }

    @NotNull
    public final VirtualQueueAnalytics getVqAnalytics() {
        VirtualQueueAnalytics virtualQueueAnalytics = this.vqAnalytics;
        if (virtualQueueAnalytics != null) {
            return virtualQueueAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqAnalytics");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        SnowballHeader header;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        ActivityActions.setTitle$default(getActivityActions(), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationHeader, this.contentId, false, 4, null), false, 2, null);
        if (!this.isDeepLinkedFlow || (header = getActivityActions().getHeader()) == null) {
            return;
        }
        header.setNavigationIcon((Drawable) null);
    }

    public boolean onBackPressed() {
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        handleScreenClose(true);
        return true;
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.vq_fragment_confirmation, container, false);
    }

    public void onResume() {
        super.onResume();
        Map<String, Object> map = this.eventAttributes;
        String attrName = PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.CONFIRMATION_SCREEN;
        map.put(attrName, performanceTrackingScreenName.getScreenName());
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        VirtualQueueStackActivity activity = getActivity();
        if ((activity instanceof VirtualQueueStackActivity) && !this.suppressClose) {
            activity.showDismissNavigation();
        }
        PerformanceTracking performanceTracking = getPerformanceTracking();
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        PerformanceTracking.logLoadTime$default(performanceTracking, performanceTrackingScreenName, viewRequireView, "", true, false, 16, null);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView;
        LinearLayout linearLayout;
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        FrameLayout frameLayout;
        VistaRadialLoader vistaRadialLoader;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Button button;
        Button button2;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        int postedSummonReturnWindowMinutes = 0;
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(VirtualQueueConstants.QUEUE_POSITION_PARAM);
            if (serializable != null) {
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse");
                this.positionsResponse = (GetPositionsResponse) serializable;
                VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
                String simpleName = VirtualQueueConfirmationFragment.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                virtualQueueAnalytics.trackConfirmationLoad(simpleName, this.positionsResponse);
            }
            String string = arguments.getString("completionDeepLink", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.completionDeepLink = string;
            this.isDeepLinkedFlow = !StringsKt.isBlank(string);
            this.suppressClose = arguments.getBoolean(VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, false);
            String string2 = arguments.getString(VirtualQueueConstants.CONTENT_ID, "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.contentId = string2;
        }
        if (this.positionsResponse.getResponseStatus() != PositionsResponseStatus.OK || this.positionsResponse.getPositions().isEmpty()) {
            ArrayList arrayListI = q1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            showMyQueues("", arrayListI);
            return;
        }
        VqFragmentConfirmationBinding binding = getBinding();
        if (binding != null && (button2 = binding.viewLines) != null) {
            button2.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationMainCta, this.contentId, false, 4, null));
        }
        VqFragmentConfirmationBinding binding2 = getBinding();
        if (binding2 != null && (button = binding2.viewLines) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.core.fragments.v0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.handleScreenClose(false);
                }
            });
        }
        QueuesPositionsAdapter queuesPositionsAdapterCreate = getQueuesPositionsAdapterFactory().create(this, this, this, getVqThemer(), VQPageType.CONFIRMATION);
        queuesPositionsAdapterCreate.addDelegates();
        queuesPositionsAdapterCreate.showLoading();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        VqFragmentConfirmationBinding binding3 = getBinding();
        if (binding3 != null && (recyclerView3 = binding3.queueList) != null) {
            recyclerView3.setLayoutManager(linearLayoutManager);
        }
        VqFragmentConfirmationBinding binding4 = getBinding();
        if (binding4 != null && (recyclerView2 = binding4.queueList) != null) {
            recyclerView2.setAdapter(queuesPositionsAdapterCreate);
        }
        queuesPositionsAdapterCreate.setPositions(this.positionsResponse);
        VqFragmentConfirmationBinding binding5 = getBinding();
        if (binding5 != null && (vistaRadialLoader = binding5.loader) != null) {
            vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, com.disney.wdpro.support.radial_spinner.h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 99, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("VqConfirmationLoader", Reflection.getOrCreateKotlinClass(VirtualQueueConfirmationFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, (Map) null, 16, (DefaultConstructorMarker) null));
        }
        VqFragmentConfirmationBinding binding6 = getBinding();
        if (binding6 != null && (frameLayout = binding6.loaderOverlay) != null) {
            frameLayout.setVisibility(8);
        }
        VqFragmentConfirmationBinding binding7 = getBinding();
        if (binding7 != null && (textView7 = binding7.whatsNext) != null) {
            textView7.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationFooterTitle, this.contentId, false, 4, null));
        }
        VqFragmentConfirmationBinding binding8 = getBinding();
        if (binding8 != null && (textView6 = binding8.bullet1Icon) != null) {
            textView6.setText(getVqThemer().getPeptasiaIcon(VQIconType.ConfirmationFooterBullet1Icon, this.contentId));
        }
        VqFragmentConfirmationBinding binding9 = getBinding();
        if (binding9 != null && (textView5 = binding9.bullet2Icon) != null) {
            textView5.setText(getVqThemer().getPeptasiaIcon(VQIconType.ConfirmationFooterBullet2Icon, this.contentId));
        }
        VqFragmentConfirmationBinding binding10 = getBinding();
        if (binding10 != null && (textView4 = binding10.bullet1) != null) {
            textView4.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationFooterBullet1, this.contentId, false, 4, null));
        }
        VqFragmentConfirmationBinding binding11 = getBinding();
        CharSequence text = null;
        if (binding11 != null && (linearLayout2 = binding11.bullet1Container) != null) {
            VqFragmentConfirmationBinding binding12 = getBinding();
            linearLayout2.setContentDescription((binding12 == null || (textView3 = binding12.bullet1) == null) ? null : textView3.getText());
        }
        if (!this.positionsResponse.getPositions().isEmpty()) {
            GetPositionsResponse getPositionsResponse = this.positionsResponse;
            Queue queueById = getPositionsResponse.getQueueById(getPositionsResponse.getPositions().get(0).getQueueId());
            if (queueById != null) {
                postedSummonReturnWindowMinutes = queueById.getPostedSummonReturnWindowMinutes();
            }
        }
        String returnTime = getReturnTime(postedSummonReturnWindowMinutes);
        VqFragmentConfirmationBinding binding13 = getBinding();
        if (binding13 != null && (textView2 = binding13.bullet2) != null) {
            textView2.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationFooterBullet2, MapsKt.mapOf(TuplesKt.to("returnTime", returnTime)), this.contentId, false, 8, null));
        }
        VqFragmentConfirmationBinding binding14 = getBinding();
        if (binding14 != null && (linearLayout = binding14.bullet2Container) != null) {
            VqFragmentConfirmationBinding binding15 = getBinding();
            if (binding15 != null && (textView = binding15.bullet2) != null) {
                text = textView.getText();
            }
            linearLayout.setContentDescription(text);
        }
        VqFragmentConfirmationBinding binding16 = getBinding();
        if (binding16 == null || (recyclerView = binding16.queueList) == null) {
            return;
        }
        PerformanceTracking.logLoadTime$default(getPerformanceTracking(), PerformanceTrackingScreenName.CONFIRMATION_SCREEN, recyclerView, "", false, false, 16, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnableBluetooth() {
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnableLocation() {
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnablePushNotifications() {
    }

    public final void setEventAttributes(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventAttributes = map;
    }

    public final void setParkAppConfiguration(@NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public final void setPerformanceTracking(@NotNull PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setQueuesPositionsAdapterFactory(@NotNull QueuesPositionsAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.queuesPositionsAdapterFactory = factory;
    }

    public final void setVirtualQueueAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public final void setVirtualQueueManager(@NotNull VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }

    public final void setVqAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.vqAnalytics = virtualQueueAnalytics;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void showDirections(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void showLeaveQueue(@NotNull Position position) {
        Intrinsics.checkNotNullParameter(position, "position");
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        LeaveQueueFragment.Companion companion = LeaveQueueFragment.INSTANCE;
        ActivityActions.navigateTo$default(getActivityActions(), companion.newInstance(LeaveQueueFragment.Companion.createDataBundle$default(companion, position, null, 2, null)), new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
        VirtualQueueStackActivity activity = getActivity();
        if (activity instanceof VirtualQueueStackActivity) {
            activity.hideDismissNavigation();
        }
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ConfirmationActions
    public void showMyQueues(@NotNull String queueId, @NotNull List<String> guestIds) {
        VistaRadialLoader vistaRadialLoader;
        FrameLayout frameLayout;
        VistaRadialLoader vistaRadialLoader2;
        VistaRadialLoader vistaRadialLoader3;
        ScrollView scrollView;
        Intrinsics.checkNotNullParameter(queueId, VirtualQueueConstants.QUEUE_ID_PARAM);
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        if (StringsKt.isBlank(this.completionDeepLink)) {
            requireActivity().finish();
            return;
        }
        VqFragmentConfirmationBinding binding = getBinding();
        if (binding != null && (scrollView = binding.confirmationScrollview) != null) {
            scrollView.setVisibility(8);
        }
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ConfirmationLoading, this.contentId, false, 4, null);
        VqFragmentConfirmationBinding binding2 = getBinding();
        if (binding2 != null && (vistaRadialLoader3 = binding2.loader) != null) {
            vistaRadialLoader3.stop();
        }
        VqFragmentConfirmationBinding binding3 = getBinding();
        if (binding3 != null && (vistaRadialLoader2 = binding3.loader) != null) {
            vistaRadialLoader2.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(string$default, string$default, (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("VqConfirmationLoader", Reflection.getOrCreateKotlinClass(VirtualQueueConfirmationFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, (Map) null, 16, (DefaultConstructorMarker) null));
        }
        VqFragmentConfirmationBinding binding4 = getBinding();
        if (binding4 != null && (frameLayout = binding4.loaderOverlay) != null) {
            frameLayout.setVisibility(0);
        }
        VqFragmentConfirmationBinding binding5 = getBinding();
        if (binding5 != null && (vistaRadialLoader = binding5.loader) != null) {
            vistaRadialLoader.u();
        }
        getActivityActions().navigateTo(new DeepLinkNavigationEntry.b(this.completionDeepLink).l().k());
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void showRedeem(@NotNull Position position, @NotNull List<LinkedGuest> guests, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void startJoinFlow(boolean fromMainButton) {
    }
}
