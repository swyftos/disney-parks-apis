package com.disney.wdpro.dinecheckin.walkup.wait.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextAccessibilityViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.da.BoldTextAccessibilityViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.da.BoldTextViewBinder;
import com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker;
import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.dine.adapter.da.EmptyViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LoaderViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorderImpl;
import com.disney.wdpro.dinecheckin.walkup.WaiTimeHeaderNavigator;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigatorImpl;
import com.disney.wdpro.dinecheckin.walkup.use_cases.AllowToJoinTheWalkUpListUseCase;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeFragment;
import com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.ConflictWalkUpCardViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.DineLineDividerViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.EstimatedWaitTimeViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeContinueCtaViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeFragmentAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeGenericErrorDA;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeHeaderAccessibilityViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeHeaderViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimePartySizeViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WalkUpErrorViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.use_cases.WaitTimeUseCases;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.recyclerview.a;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ2\u0010\u0010\u001a\u00020\u000f2!\b\u0001\u0010\u000e\u001a\u001b\u0012\u0004\u0012\u00020\f\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b¢\u0006\u0002\b\r0\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\nJ+\u0010\u001e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\nJ+\u0010!\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u0004H\u0007¢\u0006\u0004\b!\u0010\nJ3\u0010%\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u00042\u0006\u0010\u0015\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J3\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0\u00042\u0006\u0010\u0015\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+J+\u0010.\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u0004H\u0007¢\u0006\u0004\b.\u0010\nJ+\u00101\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000\u0004H\u0007¢\u0006\u0004\b1\u0010\nJ+\u00104\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0004H\u0007¢\u0006\u0004\b4\u0010\nJ+\u00107\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002060\u0004H\u0007¢\u0006\u0004\b7\u0010\nJ+\u0010:\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u0002090\u0004H\u0007¢\u0006\u0004\b:\u0010\nJ\u001f\u0010<\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020;H\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010A\u001a\u00020@2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020D2\u0006\u0010?\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FJ\u001f\u0010L\u001a\u00020K2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020IH\u0007¢\u0006\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/di/WaitTimeFragmentModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredDelegateAdapter;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/EmptyViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/EmptyViewBinder$Model;", "delegateAdapter", "Lcom/disney/wdpro/commons/adapter/c;", "provideEmptyAdapter", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter;", "provideAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeFragmentAdapter;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderAccessibilityViewBinder;", "accessibilityDelegateAdapter", "provideHeaderAdapter", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredDelegateAdapter;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/DineLineDividerViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/DineLineDividerViewBinder$Model;", "adapter", "provideLineDividerAdapter", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/EstimatedWaitTimeViewBinder$Model;", "provideWaitTimeAdapter", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeContinueCtaViewBinder$Model;", "provideWaitTimeCtaAdapter", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextAccessibilityViewBinder;", "provideCheckInTextDelegateAdapter", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredDelegateAdapter;Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextAccessibilityViewBinder;", "provideCheckInAccessibilityBoldTextViewBinder", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/WiredDelegateAdapter;Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimePartySizeViewBinder$Model;", "provideCheckInStepperDelegateAdapter", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LoaderViewBinder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LoaderViewBinder$LoaderRecyclerModel;", "provideLoaderDelegateAdapter", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "provideConflictCardViewBinder", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Model;", "provideErrorViewBinder", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Model;", "provideGenericErrorViewBinder", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA;", "provideLocationServicesDA", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigatorImpl;", "impl", "Lcom/disney/wdpro/dinecheckin/walkup/WaiTimeHeaderNavigator;", "provideHeaderListener", "(Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigatorImpl;)Lcom/disney/wdpro/dinecheckin/walkup/WaiTimeHeaderNavigator;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder;", "provideEventRecorder", "(Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorderImpl;)Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder;", "Lcom/disney/wdpro/dinecheckin/walkup/use_cases/AllowToJoinTheWalkUpListUseCase;", "allowToJoinTheWalkUpListUseCase", "Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "getWalkUpWaitTimeTextUseCase", "Lcom/disney/wdpro/dinecheckin/walkup/wait/use_cases/WaitTimeUseCases;", "provideWaitTimeUseCases", "(Lcom/disney/wdpro/dinecheckin/walkup/use_cases/AllowToJoinTheWalkUpListUseCase;Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;)Lcom/disney/wdpro/dinecheckin/walkup/wait/use_cases/WaitTimeUseCases;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimeFragmentModule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "WaitTimeFragmentModuleDelegateAdapterMap";

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/di/WaitTimeFragmentModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeViewModel;", "factory", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA$ActionListener;", "provideLocationServicesAction", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA$ActionListener;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Actions;", "provideGenericErrorActions", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeGenericErrorDA$Actions;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Actions;", "provideErrorActions", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WalkUpErrorViewBinder$Actions;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Actions;", "provideCardActions", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Actions;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Actions;", "provideCheckInPartySizeStepperListener", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/WaitTimeHeaderViewBinder$Actions;", "Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$Listener;", "provideCheckInHeaderListener", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/WaitTimeFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dinecheckin/checkin/view/WaitTimeStepperNumberPicker$Listener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWaitTimeFragmentModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimeFragmentModule.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/di/WaitTimeFragmentModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,226:1\n13#2,3:227\n16#2:231\n13#2,3:232\n16#2:236\n13#2,3:237\n16#2:241\n13#2,3:242\n16#2:246\n13#2,3:247\n16#2:251\n13#2,3:252\n16#2:256\n13#3:230\n13#3:235\n13#3:240\n13#3:245\n13#3:250\n13#3:255\n*S KotlinDebug\n*F\n+ 1 WaitTimeFragmentModule.kt\ncom/disney/wdpro/dinecheckin/walkup/wait/di/WaitTimeFragmentModule$Companion\n*L\n198#1:227,3\n198#1:231\n203#1:232,3\n203#1:236\n208#1:237,3\n208#1:241\n213#1:242,3\n213#1:246\n218#1:247,3\n218#1:251\n223#1:252,3\n223#1:256\n198#1:230\n203#1:235\n208#1:240\n213#1:245\n218#1:250\n223#1:255\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConflictWalkUpCardViewBinder.Actions provideCardActions(@NotNull WaitTimeFragment fragment, @NotNull k<WaitTimeViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WaitTimeViewModel.class);
        }

        @NotNull
        public final WaitTimeStepperNumberPicker.Listener provideCheckInHeaderListener(@NotNull WaitTimeFragment fragment, @NotNull k<WaitTimeViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WaitTimeViewModel.class);
        }

        @NotNull
        public final WaitTimeHeaderViewBinder.Actions provideCheckInPartySizeStepperListener(@NotNull WaitTimeFragment fragment, @NotNull k<WaitTimeViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WaitTimeViewModel.class);
        }

        @NotNull
        public final WalkUpErrorViewBinder.Actions provideErrorActions(@NotNull WaitTimeFragment fragment, @NotNull k<WaitTimeViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WaitTimeViewModel.class);
        }

        @NotNull
        public final WaitTimeGenericErrorDA.Actions provideGenericErrorActions(@NotNull WaitTimeFragment fragment, @NotNull k<WaitTimeViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WaitTimeViewModel.class);
        }

        @NotNull
        public final LocationServicesDA.ActionListener provideLocationServicesAction(@NotNull WaitTimeFragment fragment, @NotNull k<WaitTimeViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(WaitTimeViewModel.class);
        }

        private Companion() {
        }
    }

    @NotNull
    public final WaitTimeFragmentAdapter provideAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new WaitTimeFragmentAdapter(map);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCheckInAccessibilityBoldTextViewBinder(@NotNull WiredDelegateAdapter<BoldTextViewBinder, BoldTextViewBinder.Model> delegateAdapter, @NotNull BoldTextAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCheckInStepperDelegateAdapter(@NotNull WiredDelegateAdapter<WaitTimePartySizeViewBinder, WaitTimePartySizeViewBinder.Model> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCheckInTextDelegateAdapter(@NotNull WiredDelegateAdapter<CheckInTextViewBinder, CheckInTextViewBinder.Model> delegateAdapter, @NotNull CheckInTextAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideConflictCardViewBinder(@NotNull WiredDelegateAdapter<ConflictWalkUpCardViewBinder, ConflictWalkUpCardViewBinder.Model> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideEmptyAdapter(@NotNull WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideErrorViewBinder(@NotNull WiredDelegateAdapter<WalkUpErrorViewBinder, WalkUpErrorViewBinder.Model> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @NotNull
    public final DineCheckInWaitTimesEventRecorder provideEventRecorder(@NotNull DineCheckInWaitTimesEventRecorderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideGenericErrorViewBinder(@NotNull WiredDelegateAdapter<WaitTimeGenericErrorDA, WaitTimeGenericErrorDA.Model> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideHeaderAdapter(@NotNull WiredDelegateAdapter<WaitTimeHeaderViewBinder, WaitTimeHeaderViewBinder.Model> delegateAdapter, @NotNull WaitTimeHeaderAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @NotNull
    public final WaiTimeHeaderNavigator provideHeaderListener(@NotNull WalkUpListActivityNavigatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLineDividerAdapter(@NotNull WiredDelegateAdapter<DineLineDividerViewBinder, DineLineDividerViewBinder.Model> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLoaderDelegateAdapter(@NotNull WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLocationServicesDA(@NotNull LocationServicesDA delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideWaitTimeAdapter(@NotNull WiredDelegateAdapter<EstimatedWaitTimeViewBinder, EstimatedWaitTimeViewBinder.Model> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideWaitTimeCtaAdapter(@NotNull WiredDelegateAdapter<WaitTimeContinueCtaViewBinder, WaitTimeContinueCtaViewBinder.Model> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return adapter;
    }

    @NotNull
    public final WaitTimeUseCases provideWaitTimeUseCases(@NotNull AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase, @NotNull GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase) {
        Intrinsics.checkNotNullParameter(allowToJoinTheWalkUpListUseCase, "allowToJoinTheWalkUpListUseCase");
        Intrinsics.checkNotNullParameter(getWalkUpWaitTimeTextUseCase, "getWalkUpWaitTimeTextUseCase");
        return new WaitTimeUseCases(allowToJoinTheWalkUpListUseCase, getWalkUpWaitTimeTextUseCase);
    }
}
