package com.disney.wdpro.ma.orion.ui.pam;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapPinModel;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001JB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0004J\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0004J#\u0010\u0018\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010&\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u00140=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020C0F8F¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel;", "Landroidx/lifecycle/r1;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "intent", "", "navigateTo", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "fragmentAttached", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "addMethodCallHandlers", "", OrionBaseFlutterFragmentActivity.ROUTE_KEY, "launchPamFlow", "(Ljava/lang/String;)V", MagicAccessFlutterConstants.METHOD_START_OVER, "", "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "sink", "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "Lio/flutter/plugin/common/MethodChannel;", "maChannel", "Lio/flutter/plugin/common/MethodChannel;", "getMaChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setMaChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "callbackChannel", "getCallbackChannel", "setCallbackChannel", "callbackTripChannel", "getCallbackTripChannel", "setCallbackTripChannel", "Lio/flutter/plugin/common/EventChannel;", "eventChannel", "Lio/flutter/plugin/common/EventChannel;", "getEventChannel", "()Lio/flutter/plugin/common/EventChannel;", "setEventChannel", "(Lio/flutter/plugin/common/EventChannel;)V", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "navigatorHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "getNavigatorHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "setNavigatorHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEventSink", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "Lkotlin/collections/ArrayDeque;", "pendingEvents", "Lkotlin/collections/ArrayDeque;", "getPendingEvents$orion_ui_release", "()Lkotlin/collections/ArrayDeque;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamViewModel extends r1 implements EventChannel.StreamHandler {
    public static final int $stable = 8;
    public MethodChannel callbackChannel;
    public MethodChannel callbackTripChannel;
    public EventChannel eventChannel;

    @Nullable
    private volatile EventChannel.EventSink eventSink;
    public MethodChannel maChannel;
    public ScreenNavigationHelper navigatorHelper;

    @NotNull
    private final ArrayDeque<Object> pendingEvents = new ArrayDeque<>();

    @NotNull
    private final r0<UiState> _state = new r0<>();

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "", "<init>", "()V", "FragmentAttached", "CallHandlersAdded", "PamFlowLaunched", "Error", "MethodDismiss", "MethodLaunchOneClick", "MethodLaunchViewMyMap", "PaymentSuccess", "PaymentFailed", "StartOver", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$CallHandlersAdded;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$FragmentAttached;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$MethodDismiss;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$MethodLaunchOneClick;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$MethodLaunchViewMyMap;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$PamFlowLaunched;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$PaymentFailed;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$PaymentSuccess;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$StartOver;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$CallHandlersAdded;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class CallHandlersAdded extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final CallHandlersAdded INSTANCE = new CallHandlersAdded();

            private CallHandlersAdded() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final Exception exception;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull Exception exc) {
                super(null);
                Intrinsics.checkNotNullParameter(exc, "exception");
                this.exception = exc;
            }

            public static /* synthetic */ Error copy$default(Error error, Exception exc, int i, Object obj) {
                if ((i & 1) != 0) {
                    exc = error.exception;
                }
                return error.copy(exc);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Exception getException() {
                return this.exception;
            }

            @NotNull
            public final Error copy(@NotNull Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                return new Error(exception);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.exception, ((Error) other).exception);
            }

            @NotNull
            public final Exception getException() {
                return this.exception;
            }

            public int hashCode() {
                return this.exception.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(exception=" + this.exception + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$FragmentAttached;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class FragmentAttached extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final FragmentAttached INSTANCE = new FragmentAttached();

            private FragmentAttached() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$MethodDismiss;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class MethodDismiss extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final MethodDismiss INSTANCE = new MethodDismiss();

            private MethodDismiss() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$PamFlowLaunched;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PamFlowLaunched extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final PamFlowLaunched INSTANCE = new PamFlowLaunched();

            private PamFlowLaunched() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$PaymentFailed;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PaymentFailed extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final PaymentFailed INSTANCE = new PaymentFailed();

            private PaymentFailed() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$PaymentSuccess;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PaymentSuccess extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final PaymentSuccess INSTANCE = new PaymentSuccess();

            private PaymentSuccess() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$StartOver;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class StartOver extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final StartOver INSTANCE = new StartOver();

            private StartOver() {
                super(null);
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003JT\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$MethodLaunchOneClick;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "offerRemainingSeconds", "", "flutterAnalyticsData", "", "flutterAnalyticsValues", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;)V", "getOrderId", "()Ljava/lang/String;", "getOfferRemainingSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFlutterAnalyticsData", "()Ljava/util/Map;", "getFlutterAnalyticsValues", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$MethodLaunchOneClick;", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MethodLaunchOneClick extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final Map<String, String> flutterAnalyticsData;

            @Nullable
            private final Map<String, Object> flutterAnalyticsValues;

            @Nullable
            private final Integer offerRemainingSeconds;

            @NotNull
            private final String orderId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MethodLaunchOneClick(@NotNull String str, @Nullable Integer num, @Nullable Map<String, String> map, @Nullable Map<String, ? extends Object> map2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ORDER_ID_KEY);
                this.orderId = str;
                this.offerRemainingSeconds = num;
                this.flutterAnalyticsData = map;
                this.flutterAnalyticsValues = map2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MethodLaunchOneClick copy$default(MethodLaunchOneClick methodLaunchOneClick, String str, Integer num, Map map, Map map2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = methodLaunchOneClick.orderId;
                }
                if ((i & 2) != 0) {
                    num = methodLaunchOneClick.offerRemainingSeconds;
                }
                if ((i & 4) != 0) {
                    map = methodLaunchOneClick.flutterAnalyticsData;
                }
                if ((i & 8) != 0) {
                    map2 = methodLaunchOneClick.flutterAnalyticsValues;
                }
                return methodLaunchOneClick.copy(str, num, map, map2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getOrderId() {
                return this.orderId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Integer getOfferRemainingSeconds() {
                return this.offerRemainingSeconds;
            }

            @Nullable
            public final Map<String, String> component3() {
                return this.flutterAnalyticsData;
            }

            @Nullable
            public final Map<String, Object> component4() {
                return this.flutterAnalyticsValues;
            }

            @NotNull
            public final MethodLaunchOneClick copy(@NotNull String orderId, @Nullable Integer offerRemainingSeconds, @Nullable Map<String, String> flutterAnalyticsData, @Nullable Map<String, ? extends Object> flutterAnalyticsValues) {
                Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
                return new MethodLaunchOneClick(orderId, offerRemainingSeconds, flutterAnalyticsData, flutterAnalyticsValues);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MethodLaunchOneClick)) {
                    return false;
                }
                MethodLaunchOneClick methodLaunchOneClick = (MethodLaunchOneClick) other;
                return Intrinsics.areEqual(this.orderId, methodLaunchOneClick.orderId) && Intrinsics.areEqual(this.offerRemainingSeconds, methodLaunchOneClick.offerRemainingSeconds) && Intrinsics.areEqual(this.flutterAnalyticsData, methodLaunchOneClick.flutterAnalyticsData) && Intrinsics.areEqual(this.flutterAnalyticsValues, methodLaunchOneClick.flutterAnalyticsValues);
            }

            @Nullable
            public final Map<String, String> getFlutterAnalyticsData() {
                return this.flutterAnalyticsData;
            }

            @Nullable
            public final Map<String, Object> getFlutterAnalyticsValues() {
                return this.flutterAnalyticsValues;
            }

            @Nullable
            public final Integer getOfferRemainingSeconds() {
                return this.offerRemainingSeconds;
            }

            @NotNull
            public final String getOrderId() {
                return this.orderId;
            }

            public int hashCode() {
                int iHashCode = this.orderId.hashCode() * 31;
                Integer num = this.offerRemainingSeconds;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Map<String, String> map = this.flutterAnalyticsData;
                int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
                Map<String, Object> map2 = this.flutterAnalyticsValues;
                return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MethodLaunchOneClick(orderId=" + this.orderId + ", offerRemainingSeconds=" + this.offerRemainingSeconds + ", flutterAnalyticsData=" + this.flutterAnalyticsData + ", flutterAnalyticsValues=" + this.flutterAnalyticsValues + ")";
            }

            public /* synthetic */ MethodLaunchOneClick(String str, Integer num, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, num, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : map2);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState$MethodLaunchViewMyMap;", "Lcom/disney/wdpro/ma/orion/ui/pam/PamViewModel$UiState;", "mapTitle", "", "mapSubtitle", "mapPinsList", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel;", "parkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getMapTitle", "()Ljava/lang/String;", "getMapSubtitle", "getMapPinsList", "()Ljava/util/List;", "getParkId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MethodLaunchViewMyMap extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<OrionMapPinModel> mapPinsList;

            @NotNull
            private final String mapSubtitle;

            @NotNull
            private final String mapTitle;

            @Nullable
            private final String parkId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MethodLaunchViewMyMap(@NotNull String str, @NotNull String str2, @NotNull List<OrionMapPinModel> list, @Nullable String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "mapTitle");
                Intrinsics.checkNotNullParameter(str2, "mapSubtitle");
                Intrinsics.checkNotNullParameter(list, "mapPinsList");
                this.mapTitle = str;
                this.mapSubtitle = str2;
                this.mapPinsList = list;
                this.parkId = str3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MethodLaunchViewMyMap copy$default(MethodLaunchViewMyMap methodLaunchViewMyMap, String str, String str2, List list, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = methodLaunchViewMyMap.mapTitle;
                }
                if ((i & 2) != 0) {
                    str2 = methodLaunchViewMyMap.mapSubtitle;
                }
                if ((i & 4) != 0) {
                    list = methodLaunchViewMyMap.mapPinsList;
                }
                if ((i & 8) != 0) {
                    str3 = methodLaunchViewMyMap.parkId;
                }
                return methodLaunchViewMyMap.copy(str, str2, list, str3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMapTitle() {
                return this.mapTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMapSubtitle() {
                return this.mapSubtitle;
            }

            @NotNull
            public final List<OrionMapPinModel> component3() {
                return this.mapPinsList;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            public final MethodLaunchViewMyMap copy(@NotNull String mapTitle, @NotNull String mapSubtitle, @NotNull List<OrionMapPinModel> mapPinsList, @Nullable String parkId) {
                Intrinsics.checkNotNullParameter(mapTitle, "mapTitle");
                Intrinsics.checkNotNullParameter(mapSubtitle, "mapSubtitle");
                Intrinsics.checkNotNullParameter(mapPinsList, "mapPinsList");
                return new MethodLaunchViewMyMap(mapTitle, mapSubtitle, mapPinsList, parkId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MethodLaunchViewMyMap)) {
                    return false;
                }
                MethodLaunchViewMyMap methodLaunchViewMyMap = (MethodLaunchViewMyMap) other;
                return Intrinsics.areEqual(this.mapTitle, methodLaunchViewMyMap.mapTitle) && Intrinsics.areEqual(this.mapSubtitle, methodLaunchViewMyMap.mapSubtitle) && Intrinsics.areEqual(this.mapPinsList, methodLaunchViewMyMap.mapPinsList) && Intrinsics.areEqual(this.parkId, methodLaunchViewMyMap.parkId);
            }

            @NotNull
            public final List<OrionMapPinModel> getMapPinsList() {
                return this.mapPinsList;
            }

            @NotNull
            public final String getMapSubtitle() {
                return this.mapSubtitle;
            }

            @NotNull
            public final String getMapTitle() {
                return this.mapTitle;
            }

            @Nullable
            public final String getParkId() {
                return this.parkId;
            }

            public int hashCode() {
                int iHashCode = ((((this.mapTitle.hashCode() * 31) + this.mapSubtitle.hashCode()) * 31) + this.mapPinsList.hashCode()) * 31;
                String str = this.parkId;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "MethodLaunchViewMyMap(mapTitle=" + this.mapTitle + ", mapSubtitle=" + this.mapSubtitle + ", mapPinsList=" + this.mapPinsList + ", parkId=" + this.parkId + ")";
            }

            public /* synthetic */ MethodLaunchViewMyMap(String str, String str2, List list, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, list, (i & 8) != 0 ? null : str3);
            }
        }
    }

    @Inject
    public PamViewModel() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addMethodCallHandlers$lambda$0(PamViewModel pamViewModel, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "<unused var>");
        String str = methodCall.method;
        String str2 = methodCall.method;
        if (Intrinsics.areEqual(str2, MagicAccessFlutterConstants.METHOD_DISMISS)) {
            pamViewModel._state.setValue(UiState.MethodDismiss.INSTANCE);
            return;
        }
        if (Intrinsics.areEqual(str2, MagicAccessFlutterConstants.METHOD_START_ONE_CLICK)) {
            Objects.toString(methodCall.arguments);
            String str3 = (String) methodCall.argument(OrionDeepLinkConstants.ORDER_ID_KEY);
            if (str3 == null) {
                str3 = "";
            }
            pamViewModel._state.setValue(new UiState.MethodLaunchOneClick(str3, (Integer) methodCall.argument("offerRemainingSeconds"), (Map) methodCall.argument("analyticsContextStrings"), (Map) methodCall.argument("analyticsValues")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addMethodCallHandlers$lambda$1(PamViewModel pamViewModel, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "<unused var>");
        String str = methodCall.method;
        String str2 = methodCall.method;
        if (Intrinsics.areEqual(str2, MagicAccessFlutterConstants.METHOD_DISMISS)) {
            Objects.toString(methodCall.arguments);
            pamViewModel._state.setValue(UiState.MethodDismiss.INSTANCE);
            return;
        }
        if (Intrinsics.areEqual(str2, MagicAccessFlutterConstants.METHOD_VIEW_MY_MAP)) {
            Objects.toString(methodCall.arguments);
            String str3 = (String) methodCall.argument("screenTitle");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = (String) methodCall.argument("planDate");
            String str5 = str4 != null ? str4 : "";
            ArrayList arrayList = new ArrayList();
            Map map = (Map) methodCall.arguments;
            Object obj = map != null ? map.get("mapPinItems") : null;
            List list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                try {
                    for (Object obj2 : list) {
                        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
                        if (map2 != null) {
                            arrayList.add(OrionMapPinModel.Companion.fromMap(map2));
                        }
                    }
                } catch (Exception e) {
                    e.toString();
                }
            }
            pamViewModel._state.setValue(new UiState.MethodLaunchViewMyMap(str3, str5, arrayList, (String) methodCall.argument("parkId")));
        }
    }

    public final void addMethodCallHandlers() {
        getCallbackChannel().setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.disney.wdpro.ma.orion.ui.pam.a
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                PamViewModel.addMethodCallHandlers$lambda$0(this.a, methodCall, result);
            }
        });
        getCallbackTripChannel().setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.disney.wdpro.ma.orion.ui.pam.b
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                PamViewModel.addMethodCallHandlers$lambda$1(this.a, methodCall, result);
            }
        });
        this._state.setValue(UiState.CallHandlersAdded.INSTANCE);
    }

    public final void fragmentAttached(@NotNull FlutterEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        setMaChannel(new MethodChannel(engine.getDartExecutor().getBinaryMessenger(), MagicAccessFlutterConstants.CHANNEL_MAGIC_ACCESS));
        setCallbackChannel(new MethodChannel(engine.getDartExecutor().getBinaryMessenger(), MagicAccessFlutterConstants.CHANNEL_PAM_CALLBACKS));
        setCallbackTripChannel(new MethodChannel(engine.getDartExecutor().getBinaryMessenger(), MagicAccessFlutterConstants.CHANNEL_TRIPS_CALLBACKS));
        setEventChannel(new EventChannel(engine.getDartExecutor().getBinaryMessenger(), MagicAccessFlutterConstants.CHANNEL_PAM_EVENTS));
        getEventChannel().setStreamHandler(this);
        this._state.setValue(UiState.FragmentAttached.INSTANCE);
    }

    @NotNull
    public final MethodChannel getCallbackChannel() {
        MethodChannel methodChannel = this.callbackChannel;
        if (methodChannel != null) {
            return methodChannel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callbackChannel");
        return null;
    }

    @NotNull
    public final MethodChannel getCallbackTripChannel() {
        MethodChannel methodChannel = this.callbackTripChannel;
        if (methodChannel != null) {
            return methodChannel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callbackTripChannel");
        return null;
    }

    @NotNull
    public final EventChannel getEventChannel() {
        EventChannel eventChannel = this.eventChannel;
        if (eventChannel != null) {
            return eventChannel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventChannel");
        return null;
    }

    @Nullable
    public final EventChannel.EventSink getEventSink() {
        return this.eventSink;
    }

    @NotNull
    public final MethodChannel getMaChannel() {
        MethodChannel methodChannel = this.maChannel;
        if (methodChannel != null) {
            return methodChannel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("maChannel");
        return null;
    }

    @NotNull
    public final ScreenNavigationHelper getNavigatorHelper() {
        ScreenNavigationHelper screenNavigationHelper = this.navigatorHelper;
        if (screenNavigationHelper != null) {
            return screenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigatorHelper");
        return null;
    }

    @NotNull
    public final ArrayDeque<Object> getPendingEvents$orion_ui_release() {
        return this.pendingEvents;
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void launchPamFlow(@NotNull String route) {
        Intrinsics.checkNotNullParameter(route, OrionBaseFlutterFragmentActivity.ROUTE_KEY);
        getMaChannel().invokeMethod(MagicAccessFlutterConstants.METHOD_PRE_ARRIVAL_MAGIC, route, new MethodChannel.Result() { // from class: com.disney.wdpro.ma.orion.ui.pam.PamViewModel.launchPamFlow.1
            public void error(String code, String message, Object details) {
                Intrinsics.checkNotNullParameter(code, "code");
                Objects.toString(details);
            }

            public void notImplemented() {
            }

            public void success(Object result) {
                Objects.toString(result);
                PamViewModel.this._state.setValue(UiState.PamFlowLaunched.INSTANCE);
            }
        });
    }

    public final void navigateTo(@Nullable NavigationEntry<?> intent) {
        c navigator;
        if (intent == null || this.navigatorHelper == null || (navigator = getNavigatorHelper().getNavigator()) == null) {
            return;
        }
        navigator.o(intent);
    }

    public void onCancel(@Nullable Object arguments) {
        this.eventSink = null;
    }

    public void onListen(@Nullable Object arguments, @Nullable EventChannel.EventSink sink) {
        this.eventSink = sink;
        if (this.eventSink != null) {
            Objects.toString(sink);
            while (!this.pendingEvents.isEmpty()) {
                Object objRemoveFirst = this.pendingEvents.removeFirst();
                Objects.toString(objRemoveFirst);
                EventChannel.EventSink eventSink = this.eventSink;
                if (eventSink != null) {
                    eventSink.success(objRemoveFirst);
                }
            }
        }
    }

    public final void setCallbackChannel(@NotNull MethodChannel methodChannel) {
        Intrinsics.checkNotNullParameter(methodChannel, "<set-?>");
        this.callbackChannel = methodChannel;
    }

    public final void setCallbackTripChannel(@NotNull MethodChannel methodChannel) {
        Intrinsics.checkNotNullParameter(methodChannel, "<set-?>");
        this.callbackTripChannel = methodChannel;
    }

    public final void setEventChannel(@NotNull EventChannel eventChannel) {
        Intrinsics.checkNotNullParameter(eventChannel, "<set-?>");
        this.eventChannel = eventChannel;
    }

    public final void setEventSink(@Nullable EventChannel.EventSink eventSink) {
        this.eventSink = eventSink;
    }

    public final void setMaChannel(@NotNull MethodChannel methodChannel) {
        Intrinsics.checkNotNullParameter(methodChannel, "<set-?>");
        this.maChannel = methodChannel;
    }

    public final void setNavigatorHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.navigatorHelper = screenNavigationHelper;
    }

    public final void startOver() {
        getCallbackChannel().invokeMethod(MagicAccessFlutterConstants.METHOD_START_OVER, (Object) null, new MethodChannel.Result() { // from class: com.disney.wdpro.ma.orion.ui.pam.PamViewModel.startOver.1
            public void error(String code, String message, Object details) {
                Intrinsics.checkNotNullParameter(code, "code");
                Objects.toString(details);
            }

            public void notImplemented() {
            }

            public void success(Object result) {
                Objects.toString(result);
            }
        });
    }
}
