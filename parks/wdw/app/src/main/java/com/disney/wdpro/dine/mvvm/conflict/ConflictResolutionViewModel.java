package com.disney.wdpro.dine.mvvm.conflict;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineReservationItemPresenter;
import com.disney.wdpro.dine.model.TimeIntervalDineTime;
import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceUtilKt;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderWithConflictState;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictItemModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictItemRecyclerModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictResolutionModelWrapper;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemRecyclerModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.DoubleConflictItemDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.DoubleConflictItemRecyclerModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.SingleConflictItemDA;
import com.disney.wdpro.dine.mvvm.conflict.adapter.SingleConflictItemRecyclerModel;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 y2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001yBQ\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020'0*2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010\u001bJ\u000f\u0010.\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010\u001eJ\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0002022\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u00192\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00192\u0006\u00106\u001a\u000205¢\u0006\u0004\b9\u00108J\u001d\u0010;\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001c¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0019¢\u0006\u0004\b=\u0010\u001bJ\u0017\u0010?\u001a\u00020\u00192\b\u0010>\u001a\u0004\u0018\u00010/¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00192\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00192\u0006\u0010B\u001a\u00020'H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0019H\u0016¢\u0006\u0004\bG\u0010\u001bJ\u0015\u0010I\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u001c¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0019¢\u0006\u0004\bK\u0010\u001bJ\r\u0010L\u001a\u00020\u001c¢\u0006\u0004\bL\u0010\u001eJ\r\u0010M\u001a\u00020\u0019¢\u0006\u0004\bM\u0010\u001bJ1\u0010S\u001a\u00020\u00192\b\u0010N\u001a\u0004\u0018\u0001022\u0006\u0010O\u001a\u0002022\b\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010R\u001a\u00020/¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020\u0019H\u0000¢\u0006\u0004\bU\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010WR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010XR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010YR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010ZR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010[R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\\R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010]R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010^R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010_R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u001f0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020d0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR \u0010i\u001a\b\u0012\u0004\u0012\u00020h0g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\"\u0010 \u001a\u00020\u001f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b \u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010:\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u0010r\u001a\u0004\bs\u0010\u001e\"\u0004\bt\u0010JR(\u0010u\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bu\u0010r\u0012\u0004\bx\u0010\u001b\u001a\u0004\bv\u0010\u001e\"\u0004\bw\u0010J¨\u0006z"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemDA$ActionsListener;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionNavigator;", "navigateActions", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "orderCreator", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionResourceWrapper;Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionNavigator;Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Landroid/content/Context;)V", "", "bindCreateOrderWithStateLiveData", "()V", "", "isDoubleConflict", "()Z", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemRecyclerModel;", "buildCurrentConflictRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemRecyclerModel;", "buildConflictItemRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "buildConflictItemModel", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "", "mapConflictReservationItemToRecyclerModel", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Ljava/util/List;", "performCreateOrder", "isCancelEligible", "", "getNumberOfLostAddOns", "()I", "", "getPhoneNumber", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Ljava/lang/String;", "Landroid/os/Bundle;", "bundle", "onSaveInstance", "(Landroid/os/Bundle;)V", "onRestore", "isFromSeatingArea", "initConflictFlow", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;Z)V", "onConflictFlowInitialized", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemRecyclerModel;", "item", "onSingleConflictItemClicked", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemRecyclerModel;)V", "onDoubleConflictItemSelected", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;)V", "onCurrentConflictSelected", "isModifyFlow", "trackConflictChooseReservation", "(Z)V", "onRetryCreateOrder", "isBackPressedHandled", "exitFlow", "alertTitle", "alertMessage", "Ljava/util/Calendar;", "selectedDateTime", "partySize", "trackActionUserAlertForError", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;I)V", "onPhoneClicked$dine_ui_release", "onPhoneClicked", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionResourceWrapper;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionNavigator;", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Landroid/content/Context;", "Landroidx/lifecycle/r0;", "createOrderRequestLiveData", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "createOrderLiveData", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/p0;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "conflictResolutionStateLiveData", "Landroidx/lifecycle/p0;", "getConflictResolutionStateLiveData$dine_ui_release", "()Landroidx/lifecycle/p0;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "getConflictResolutionModel$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "setConflictResolutionModel$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)V", "Z", "isFromSeatingArea$dine_ui_release", "setFromSeatingArea$dine_ui_release", "hasDoubleConflictWarning", "getHasDoubleConflictWarning", "setHasDoubleConflictWarning", "getHasDoubleConflictWarning$annotations", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictResolutionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictResolutionViewModel.kt\ncom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionViewModel\n+ 2 StringExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/StringExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,287:1\n39#2,12:288\n1586#3:300\n1661#3,3:301\n1915#3,2:305\n1#4:304\n*S KotlinDebug\n*F\n+ 1 ConflictResolutionViewModel.kt\ncom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionViewModel\n*L\n134#1:288,12\n176#1:300\n176#1:301,3\n271#1:305,2\n*E\n"})
public final class ConflictResolutionViewModel extends r1 implements SingleConflictItemDA.ActionsListener, DoubleConflictItemDA.ActionsListener, CurrentConflictItemDA.ActionsListener {

    @NotNull
    public static final String KEY_CONFLICT_RESOLUTION_MODEL = "KEY_CONFLICT_RESOLUTION_MODEL";

    @NotNull
    public static final String KEY_HAS_DOUBLE_CONFLICT_WARNING = "KEY_HAS_DOUBLE_CONFLICT_WARNING";

    @NotNull
    public static final String KEY_IS_FROM_SEATING_AREA = "KEY_IS_FROM_SEATING_AREA";
    private static final int SINGLE_CONFLICT = 1;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    public ConflictResolutionModel conflictResolutionModel;

    @NotNull
    private final p0<ConflictResolutionState> conflictResolutionStateLiveData;

    @NotNull
    private final Context context;

    @NotNull
    private final m0<CreateOrderWithConflictState> createOrderLiveData;

    @NotNull
    private final r0<ConflictResolutionModel> createOrderRequestLiveData;

    @NotNull
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;
    private boolean hasDoubleConflictWarning;
    private boolean isFromSeatingArea;

    @NotNull
    private final ConflictResolutionNavigator navigateActions;

    @NotNull
    private final OrderCreatorOrchestrator orderCreator;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final ConflictResolutionResourceWrapper resourceWrapper;

    @NotNull
    private final x time;

    @Inject
    public ConflictResolutionViewModel(@NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull ConflictResolutionResourceWrapper conflictResolutionResourceWrapper, @NotNull ConflictResolutionNavigator conflictResolutionNavigator, @NotNull OrderCreatorOrchestrator orderCreatorOrchestrator, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull x xVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(conflictResolutionResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(conflictResolutionNavigator, "navigateActions");
        Intrinsics.checkNotNullParameter(orderCreatorOrchestrator, "orderCreator");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.resourceWrapper = conflictResolutionResourceWrapper;
        this.navigateActions = conflictResolutionNavigator;
        this.orderCreator = orderCreatorOrchestrator;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
        this.time = xVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.context = context;
        r0<ConflictResolutionModel> r0Var = new r0<>();
        this.createOrderRequestLiveData = r0Var;
        this.createOrderLiveData = q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.conflict.c
            public final Object invoke(Object obj) {
                return ConflictResolutionViewModel.createOrderLiveData$lambda$0(this.a, (ConflictResolutionModel) obj);
            }
        });
        this.conflictResolutionStateLiveData = new p0<>();
        bindCreateOrderWithStateLiveData();
    }

    private final void bindCreateOrderWithStateLiveData() {
        this.conflictResolutionStateLiveData.addSource(this.createOrderLiveData, new ConflictResolutionViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.conflict.d
            public final Object invoke(Object obj) {
                return ConflictResolutionViewModel.bindCreateOrderWithStateLiveData$lambda$0(this.a, (CreateOrderWithConflictState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindCreateOrderWithStateLiveData$lambda$0(ConflictResolutionViewModel conflictResolutionViewModel, CreateOrderWithConflictState createOrderWithConflictState) {
        DiningOrderItem item;
        conflictResolutionViewModel.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.Loading(false));
        if (createOrderWithConflictState instanceof CreateOrderWithConflictState.Success) {
            if (conflictResolutionViewModel.isFromSeatingArea) {
                CreateOrderWithConflictState.Success success = (CreateOrderWithConflictState.Success) createOrderWithConflictState;
                if (Intrinsics.areEqual(success.getModel().getIsPrepaymentRequired(), Boolean.TRUE)) {
                    conflictResolutionViewModel.navigateActions.toPartyMix(success.getModel());
                } else {
                    DiningOrder diningOrder = success.getModel().getDiningOrder();
                    if (diningOrder == null || (item = diningOrder.getItem()) == null || !item.getHasDiningAddOnProducts() || !conflictResolutionViewModel.appVersionUtils.b(RemoteConfigurationKt.getAsString(conflictResolutionViewModel.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
                        conflictResolutionViewModel.navigateActions.toConfirm(success.getModel());
                    } else {
                        conflictResolutionViewModel.navigateActions.toAddOns(success.getModel());
                    }
                }
                conflictResolutionViewModel.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.CreateDineOrderSuccess(true));
            } else {
                conflictResolutionViewModel.navigateActions.toConfirm(((CreateOrderWithConflictState.Success) createOrderWithConflictState).getModel(), conflictResolutionViewModel.isFromSeatingArea);
                conflictResolutionViewModel.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.CreateDineOrderSuccess(false));
            }
        } else if (createOrderWithConflictState instanceof CreateOrderWithConflictState.CreateOrderFail) {
            conflictResolutionViewModel.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.CreateDineOrderError(((CreateOrderWithConflictState.CreateOrderFail) createOrderWithConflictState).getThrowable()));
        } else if (!(createOrderWithConflictState instanceof CreateOrderWithConflictState.FetchProfileFail)) {
            conflictResolutionViewModel.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.CreateDineOrderError(new Throwable("There was an unknown error creating the order.")));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    private final ConflictItemModel buildConflictItemModel(ConflictResolutionModel conflictResolutionModel) {
        String name;
        String str;
        String name2;
        String smallImageUrl;
        String finderIcon;
        if (conflictResolutionModel.getChildFinderItem() != null) {
            name = conflictResolutionModel.getFinderItem().getName();
            if (name == null) {
                str = "";
            }
            String str2 = (conflictResolutionModel.getChildFinderItem() == null ? (name2 = conflictResolutionModel.getChildFinderItem().getName()) != null : (name2 = conflictResolutionModel.getFinderItem().getName()) != null) ? name2 : "";
            if (conflictResolutionModel.getChildFinderItem() == null) {
                smallImageUrl = conflictResolutionModel.getFinderItem().getSmallImageUrl();
            } else {
                smallImageUrl = conflictResolutionModel.getChildFinderItem().getSmallImageUrl();
            }
            String str3 = smallImageUrl;
            if (conflictResolutionModel.getChildFinderItem() == null) {
                finderIcon = conflictResolutionModel.getFinderItem().getFinderIcon(this.context);
            } else {
                finderIcon = conflictResolutionModel.getChildFinderItem().getFinderIcon(this.context);
            }
            return new ConflictItemModel(str, str2, str3, finderIcon, conflictResolutionModel.getResultTimeModel().getFormattedTime(), conflictResolutionModel.getMealType(), conflictResolutionModel.getPartySize(), 0);
        }
        name = null;
        str = name;
        if (conflictResolutionModel.getChildFinderItem() == null) {
        }
        if (conflictResolutionModel.getChildFinderItem() == null) {
            smallImageUrl = conflictResolutionModel.getFinderItem().getSmallImageUrl();
        } else {
            smallImageUrl = conflictResolutionModel.getChildFinderItem().getSmallImageUrl();
        }
        String str4 = smallImageUrl;
        if (conflictResolutionModel.getChildFinderItem() == null) {
            finderIcon = conflictResolutionModel.getFinderItem().getFinderIcon(this.context);
        } else {
            finderIcon = conflictResolutionModel.getChildFinderItem().getFinderIcon(this.context);
        }
        return new ConflictItemModel(str, str2, str4, finderIcon, conflictResolutionModel.getResultTimeModel().getFormattedTime(), conflictResolutionModel.getMealType(), conflictResolutionModel.getPartySize(), 0);
    }

    private final ConflictItemRecyclerModel buildConflictItemRecyclerModel(ConflictResolutionModel conflictResolutionModel) {
        List<ConflictItemModel> listMapConflictReservationItemToRecyclerModel = mapConflictReservationItemToRecyclerModel(conflictResolutionModel);
        return listMapConflictReservationItemToRecyclerModel.size() > 1 ? new DoubleConflictItemRecyclerModel(listMapConflictReservationItemToRecyclerModel.get(0), listMapConflictReservationItemToRecyclerModel.get(1), false, 4, null) : new SingleConflictItemRecyclerModel(listMapConflictReservationItemToRecyclerModel.get(0));
    }

    private final CurrentConflictItemRecyclerModel buildCurrentConflictRecyclerModel(ConflictResolutionModel conflictResolutionModel) {
        SpannableString spannableString;
        String phoneNumber = getPhoneNumber(conflictResolutionModel);
        ConflictItemModel conflictItemModelBuildConflictItemModel = buildConflictItemModel(conflictResolutionModel);
        String doubleConflictMessage = this.resourceWrapper.getDoubleConflictMessage(phoneNumber);
        int iIndexOf$default = StringsKt.indexOf$default(doubleConflictMessage, phoneNumber, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            spannableString = new SpannableString(doubleConflictMessage);
        } else {
            SpannableString spannableString2 = new SpannableString(doubleConflictMessage);
            spannableString2.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionViewModel$buildCurrentConflictRecyclerModel$$inlined$makeSubstringClickable$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.$receiver$inlined.onPhoneClicked$dine_ui_release();
                }
            }, iIndexOf$default, phoneNumber.length() + iIndexOf$default, 33);
            spannableString = spannableString2;
        }
        return new CurrentConflictItemRecyclerModel(conflictItemModelBuildConflictItemModel, spannableString, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 createOrderLiveData$lambda$0(ConflictResolutionViewModel conflictResolutionViewModel, ConflictResolutionModel conflictResolutionModel) {
        OrderCreatorOrchestrator orderCreatorOrchestrator = conflictResolutionViewModel.orderCreator;
        Intrinsics.checkNotNull(conflictResolutionModel);
        return orderCreatorOrchestrator.createOrderWithConflicts(conflictResolutionModel);
    }

    public static /* synthetic */ void getHasDoubleConflictWarning$annotations() {
    }

    private final int getNumberOfLostAddOns() {
        List<DineReservationItemPresenter> diningReservationsWithFacilities = getConflictResolutionModel$dine_ui_release().getDineConflictReservationItem().getDiningReservationsWithFacilities();
        Intrinsics.checkNotNullExpressionValue(diningReservationsWithFacilities, "getDiningReservationsWithFacilities(...)");
        Iterator<T> it = diningReservationsWithFacilities.iterator();
        int conflictingAddOnsQuantity = 0;
        while (it.hasNext()) {
            conflictingAddOnsQuantity += ((DineReservationItemPresenter) it.next()).getDiningItem().getConflictingAddOnsQuantity();
        }
        return conflictingAddOnsQuantity;
    }

    private final String getPhoneNumber(ConflictResolutionModel conflictResolutionModel) {
        String id = conflictResolutionModel.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return CallForAssistanceUtilKt.getPhoneNumber(id, conflictResolutionModel.getAssistancePhoneNumber(), this.resourceWrapper);
    }

    private final boolean isCancelEligible() {
        return getConflictResolutionModel$dine_ui_release().getDineConflictReservationItem().getDiningReservationsWithFacilities().get(0).isCancelEligible();
    }

    private final boolean isDoubleConflict() {
        return getConflictResolutionModel$dine_ui_release().getDineConflictReservationItem().getDiningReservationsWithFacilities().size() > 1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[PHI: r5
  0x005e: PHI (r5v11 java.lang.String) = (r5v3 java.lang.String), (r5v13 java.lang.String) binds: [B:23:0x0069, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    private final List<ConflictItemModel> mapConflictReservationItemToRecyclerModel(ConflictResolutionModel conflictResolutionModel) {
        String str;
        String name;
        String str2;
        String str3;
        String smallImageUrl;
        String finderIcon;
        String name2;
        List<DineReservationItemPresenter> diningReservationsWithFacilities = conflictResolutionModel.getDineConflictReservationItem().getDiningReservationsWithFacilities();
        Intrinsics.checkNotNullExpressionValue(diningReservationsWithFacilities, "getDiningReservationsWithFacilities(...)");
        List<DineReservationItemPresenter> list = diningReservationsWithFacilities;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DineReservationItemPresenter dineReservationItemPresenter : list) {
            gp.x finderItem = dineReservationItemPresenter.getFinderItem();
            if (dineReservationItemPresenter.getDiningItem() != null) {
                str = null;
            } else {
                if (conflictResolutionModel.getChildFinderItem() != null) {
                    name2 = conflictResolutionModel.getChildFinderItem().getName();
                } else if (finderItem != null) {
                    name2 = finderItem.getName();
                } else {
                    str = null;
                }
                str = name2;
            }
            DiningItem diningItem = dineReservationItemPresenter.getDiningItem();
            if (diningItem == null || (name = diningItem.getFacilityName()) == null) {
                name = finderItem != null ? finderItem.getName() : null;
                if (name == null) {
                    str2 = "";
                    str3 = str2;
                } else {
                    str3 = name;
                    str2 = "";
                }
            } else {
                str3 = name;
                str2 = "";
            }
            if (finderItem == null || (smallImageUrl = finderItem.getSmallImageUrl()) == null) {
                DiningItem diningItem2 = dineReservationItemPresenter.getDiningItem();
                String facilityAvatarUrl = diningItem2 != null ? diningItem2.getFacilityAvatarUrl() : null;
                smallImageUrl = facilityAvatarUrl == null ? str2 : facilityAvatarUrl;
            }
            String str4 = (finderItem == null || (finderIcon = finderItem.getFinderIcon(this.context)) == null) ? str2 : finderIcon;
            DineDateTimeResourceWrapper dineDateTimeResourceWrapper = this.dateTimeResourceWrapper;
            Date startDateTime = dineReservationItemPresenter.getDiningItem().getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
            String formattedTimeBasedOnSystemSettings = dineDateTimeResourceWrapper.getFormattedTimeBasedOnSystemSettings(startDateTime);
            String mealPeriod = dineReservationItemPresenter.getDiningItem().getMealPeriod();
            Intrinsics.checkNotNullExpressionValue(mealPeriod, "getMealPeriod(...)");
            int numberOfGuests = dineReservationItemPresenter.getDiningItem().getPartyMix().getNumberOfGuests();
            int conflictingAddOnsQuantity = 0;
            if (this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
                conflictingAddOnsQuantity = dineReservationItemPresenter.getDiningItem().getConflictingAddOnsQuantity();
            }
            arrayList.add(new ConflictItemModel(str, str3, smallImageUrl, str4, formattedTimeBasedOnSystemSettings, mealPeriod, numberOfGuests, conflictingAddOnsQuantity));
        }
        return arrayList;
    }

    private final void performCreateOrder() {
        this.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.Loading(true));
        this.createOrderRequestLiveData.setValue(getConflictResolutionModel$dine_ui_release());
    }

    public final void exitFlow() {
        this.navigateActions.exitFlow();
    }

    @NotNull
    public final ConflictResolutionModel getConflictResolutionModel$dine_ui_release() {
        ConflictResolutionModel conflictResolutionModel = this.conflictResolutionModel;
        if (conflictResolutionModel != null) {
            return conflictResolutionModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conflictResolutionModel");
        return null;
    }

    @NotNull
    public final p0<ConflictResolutionState> getConflictResolutionStateLiveData$dine_ui_release() {
        return this.conflictResolutionStateLiveData;
    }

    public final boolean getHasDoubleConflictWarning() {
        return this.hasDoubleConflictWarning;
    }

    public final void initConflictFlow(@NotNull ConflictResolutionModel conflictResolutionModel, boolean isFromSeatingArea) {
        Intrinsics.checkNotNullParameter(conflictResolutionModel, "conflictResolutionModel");
        setConflictResolutionModel$dine_ui_release(conflictResolutionModel);
        this.isFromSeatingArea = isFromSeatingArea;
        this.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.StartConflictFlow(new ConflictResolutionModelWrapper(buildCurrentConflictRecyclerModel(conflictResolutionModel), buildConflictItemRecyclerModel(conflictResolutionModel))));
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String conflictResolutionTitle = this.resourceWrapper.getConflictResolutionTitle();
        String id = conflictResolutionModel.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = conflictResolutionModel.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dineAnalyticsHelper.trackConflictsState(conflictResolutionTitle, id, name, getNumberOfLostAddOns() != 0);
    }

    public final boolean isBackPressedHandled() {
        return this.navigateActions.enableDoubleConfirm(true);
    }

    /* JADX INFO: renamed from: isFromSeatingArea$dine_ui_release, reason: from getter */
    public final boolean getIsFromSeatingArea() {
        return this.isFromSeatingArea;
    }

    public final void onConflictFlowInitialized() {
        if (this.hasDoubleConflictWarning) {
            onCurrentConflictSelected();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.adapter.CurrentConflictItemDA.ActionsListener
    public void onCurrentConflictSelected() {
        trackConflictChooseReservation(true);
        if (isDoubleConflict() || !isCancelEligible()) {
            this.hasDoubleConflictWarning = true;
            this.conflictResolutionStateLiveData.setValue(ConflictResolutionState.DoubleConflictWarning.INSTANCE);
        } else {
            performCreateOrder();
            this.conflictResolutionStateLiveData.setValue(ConflictResolutionState.TrackConflictChooseReservation.INSTANCE);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.adapter.DoubleConflictItemDA.ActionsListener
    public void onDoubleConflictItemSelected(@NotNull ConflictItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.conflictResolutionStateLiveData.getValue() instanceof ConflictResolutionState.DoubleConflictWarning) {
            return;
        }
        this.navigateActions.enableDoubleConfirm(false);
    }

    public final void onLoginResult(@Nullable Integer resultCode) {
        if (resultCode != null && resultCode.intValue() == -1) {
            performCreateOrder();
        } else {
            this.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.CreateDineOrderError(null));
        }
    }

    public final void onPhoneClicked$dine_ui_release() {
        this.conflictResolutionStateLiveData.setValue(new ConflictResolutionState.DoubleConflictPhoneClicked(getPhoneNumber(getConflictResolutionModel$dine_ui_release())));
    }

    public final void onRestore(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.hasDoubleConflictWarning = bundle.getBoolean(KEY_HAS_DOUBLE_CONFLICT_WARNING);
        this.isFromSeatingArea = bundle.getBoolean(KEY_IS_FROM_SEATING_AREA);
        ConflictResolutionModel conflictResolutionModel = (ConflictResolutionModel) bundle.getParcelable(KEY_CONFLICT_RESOLUTION_MODEL);
        if (conflictResolutionModel != null) {
            initConflictFlow(conflictResolutionModel, this.isFromSeatingArea);
        }
    }

    public final void onRetryCreateOrder() {
        performCreateOrder();
    }

    public final void onSaveInstance(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean(KEY_HAS_DOUBLE_CONFLICT_WARNING, this.hasDoubleConflictWarning);
        bundle.putBoolean(KEY_IS_FROM_SEATING_AREA, this.isFromSeatingArea);
        bundle.putParcelable(KEY_CONFLICT_RESOLUTION_MODEL, getConflictResolutionModel$dine_ui_release());
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.adapter.SingleConflictItemDA.ActionsListener
    public void onSingleConflictItemClicked(@NotNull SingleConflictItemRecyclerModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.navigateActions.enableDoubleConfirm(false);
    }

    public final void setConflictResolutionModel$dine_ui_release(@NotNull ConflictResolutionModel conflictResolutionModel) {
        Intrinsics.checkNotNullParameter(conflictResolutionModel, "<set-?>");
        this.conflictResolutionModel = conflictResolutionModel;
    }

    public final void setFromSeatingArea$dine_ui_release(boolean z) {
        this.isFromSeatingArea = z;
    }

    public final void setHasDoubleConflictWarning(boolean z) {
        this.hasDoubleConflictWarning = z;
    }

    public final void trackActionUserAlertForError(@Nullable String alertTitle, @NotNull String alertMessage, @Nullable Calendar selectedDateTime, int partySize) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        if (selectedDateTime != null) {
            this.dineAnalyticsHelper.trackActionUserAlertForError(alertTitle, alertMessage, selectedDateTime, new TimeIntervalDineTime(selectedDateTime), partySize);
        }
    }

    public final void trackConflictChooseReservation(boolean isModifyFlow) {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String id = getConflictResolutionModel$dine_ui_release().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = getConflictResolutionModel$dine_ui_release().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dineAnalyticsHelper.trackActionConflictChooseReservation(id, name, getNumberOfLostAddOns(), isModifyFlow);
    }
}
