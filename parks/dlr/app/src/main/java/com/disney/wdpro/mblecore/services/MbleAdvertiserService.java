package com.disney.wdpro.mblecore.services;

import android.app.Service;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.IBinder;
import androidx.lifecycle.d0;
import androidx.lifecycle.u;
import androidx.lifecycle.x0;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.di.MbleCoreComponentProvider;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import com.disney.wdpro.mblecore.utils.AdvertisementUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 B2\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J)\u0010\u001a\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService;", "Landroid/app/Service;", "<init>", "()V", "", "advertiseAction", "requestCode", "", "validateActionService", "(II)V", "Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "serviceState", "setServiceStateValue", "(IILcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;)V", "startAdvertising", "(I)V", "stopAdvertising", "", "message", "showLog", "(Ljava/lang/String;)V", "onCreate", "Landroid/content/Intent;", "intent", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Landroid/content/SharedPreferences;", "sharedPref", "Landroid/content/SharedPreferences;", "getSharedPref", "()Landroid/content/SharedPreferences;", "setSharedPref", "(Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "mbleAdvertisingManager", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "getMbleAdvertisingManager", "()Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "setMbleAdvertisingManager", "(Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "setMbleCoreLogger", "(Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreToggles", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "setMbleCoreToggles", "(Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;)V", "Lcom/disney/wdpro/mblecore/services/AppLifecycleObserver;", "appLifecycleObserver", "Lcom/disney/wdpro/mblecore/services/AppLifecycleObserver;", "Lkotlinx/coroutines/p0;", "serviceScope", "Lkotlinx/coroutines/p0;", "Companion", "AdvertisingServiceState", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMbleAdvertiserService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleAdvertiserService.kt\ncom/disney/wdpro/mblecore/services/MbleAdvertiserService\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,212:1\n45#2,8:213\n*S KotlinDebug\n*F\n+ 1 MbleAdvertiserService.kt\ncom/disney/wdpro/mblecore/services/MbleAdvertiserService\n*L\n98#1:213,8\n*E\n"})
public final class MbleAdvertiserService extends Service {
    public static final int ADVERTISE_ACTION_START = 1;
    public static final int ADVERTISE_ACTION_STOP = 0;

    @NotNull
    public static final String ADVERTISE_SERVICE_TAG = "MbleAdvertiserService";

    @NotNull
    private static final String EXTRA_ADVERTISE_ACTION = "EXTRA_ADVERTISE_ACTION";

    @NotNull
    private static final String EXTRA_REQUEST_CODE = "EXTRA_REQUEST_CODE";

    @NotNull
    public static final String SERVICE_ACTION_REQUEST_CODE = "SERVICE_ACTION_REQUEST_CODE";

    @NotNull
    public static final String SERVICE_ACTION_VALUE = "SERVICE_ACTION_VALUE";

    @NotNull
    public static final String SERVICE_SHARED_PREFERENCES = "SERVICE_SHARED_PREFERENCES";

    @NotNull
    public static final String SERVICE_STATE = "SERVICE_STATE";

    @NotNull
    private static final String TAG = "MbleAdvertiserService";
    public static final int UNDEFINED = -1;
    private AppLifecycleObserver appLifecycleObserver;

    @Inject
    public MbleAdvertisingManager mbleAdvertisingManager;

    @Inject
    public MbleCoreLogger mbleCoreLogger;

    @Inject
    public MbleCoreToggles mbleCoreToggles;

    @NotNull
    private final p0 serviceScope = q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.b()));
    public SharedPreferences sharedPref;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static AdvertisingServiceState serviceState = AdvertisingServiceState.STOPPED;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "STOPPED", "STARTED", "FAST_PING", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AdvertisingServiceState {
        NONE,
        STOPPED,
        STARTED,
        FAST_PING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState$Companion;", "", "<init>", "()V", "getName", "Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "value", "", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final AdvertisingServiceState getName(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return AdvertisingServiceState.valueOf(value);
            }

            private Companion() {
            }
        }

        @NotNull
        public static EnumEntries<AdvertisingServiceState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010\u001dJ\u001d\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$Companion;", "", "<init>", "()V", MbleAdvertiserService.SERVICE_SHARED_PREFERENCES, "", MbleAdvertiserService.SERVICE_ACTION_VALUE, MbleAdvertiserService.SERVICE_ACTION_REQUEST_CODE, MbleAdvertiserService.SERVICE_STATE, "TAG", MbleAdvertiserService.EXTRA_REQUEST_CODE, MbleAdvertiserService.EXTRA_ADVERTISE_ACTION, "ADVERTISE_ACTION_START", "", "ADVERTISE_ACTION_STOP", "ADVERTISE_SERVICE_TAG", "UNDEFINED", "serviceState", "Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "getServiceState$magic_ble_core_lib_release", "()Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "setServiceState$magic_ble_core_lib_release", "(Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;)V", "startService", "", "context", "Landroid/content/Context;", "advertiseAction", "requestCode", "(Landroid/content/Context;ILjava/lang/Integer;)V", "(Landroid/content/Context;Ljava/lang/Integer;)V", "stopService", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void startService(Context context, int advertiseAction, Integer requestCode) {
            try {
                Intent intent = new Intent(context, (Class<?>) MbleAdvertiserService.class);
                intent.putExtra(MbleAdvertiserService.EXTRA_ADVERTISE_ACTION, advertiseAction);
                if (requestCode != null) {
                    intent.putExtra(MbleAdvertiserService.EXTRA_REQUEST_CODE, requestCode.intValue());
                }
                context.startService(intent);
            } catch (Exception e) {
                LogInstrumentation.d("MbleAdvertiserService", "Could not start service due to exception: " + e);
            }
        }

        @NotNull
        public final AdvertisingServiceState getServiceState$magic_ble_core_lib_release() {
            return MbleAdvertiserService.serviceState;
        }

        public final void setServiceState$magic_ble_core_lib_release(@NotNull AdvertisingServiceState advertisingServiceState) {
            Intrinsics.checkNotNullParameter(advertisingServiceState, "<set-?>");
            MbleAdvertiserService.serviceState = advertisingServiceState;
        }

        public final void stopService(@NotNull Context context, @Nullable Integer requestCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            startService(context, 0, requestCode);
        }

        private Companion() {
        }

        public final void startService(@NotNull Context context, @Nullable Integer requestCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (getServiceState$magic_ble_core_lib_release() == AdvertisingServiceState.STOPPED) {
                startService(context, 1, requestCode);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mblecore.services.MbleAdvertiserService$startAdvertising$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mblecore.services.MbleAdvertiserService$startAdvertising$1", f = "MbleAdvertiserService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $requestCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestCode = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MbleAdvertiserService.this.new AnonymousClass1(this.$requestCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MbleAdvertiserService.this.getMbleAdvertisingManager().startAdvertising(this.$requestCode);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mblecore.services.MbleAdvertiserService$stopAdvertising$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mblecore.services.MbleAdvertiserService$stopAdvertising$1", f = "MbleAdvertiserService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00031 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $requestCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00031(int i, Continuation<? super C00031> continuation) {
            super(2, continuation);
            this.$requestCode = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MbleAdvertiserService.this.new C00031(this.$requestCode, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MbleAdvertiserService.this.getMbleAdvertisingManager().stopAdvertising(this.$requestCode);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(MbleAdvertiserService mbleAdvertiserService, int i, int i2) {
        mbleAdvertiserService.validateActionService(i, i2);
        return Unit.INSTANCE;
    }

    private final void setServiceStateValue(int advertiseAction, int requestCode, AdvertisingServiceState serviceState2) {
        SharedPreferences.Editor editorEdit = getSharedPref().edit();
        editorEdit.putInt(SERVICE_ACTION_VALUE, advertiseAction);
        editorEdit.putInt(SERVICE_ACTION_REQUEST_CODE, requestCode);
        editorEdit.putString(SERVICE_STATE, serviceState2.name());
        editorEdit.commit();
    }

    private final void showLog(String message) {
        AdvertisementUtils.INSTANCE.showLog("MbleAdvertiserService : " + message, getMbleCoreLogger());
    }

    private final void startAdvertising(int requestCode) {
        LogInstrumentation.d("MbleAdvertiserService", "Start Advertising, requestCode: " + requestCode);
        i.d(this.serviceScope, (CoroutineContext) null, (r0) null, new AnonymousClass1(requestCode, null), 3, (Object) null);
    }

    private final void stopAdvertising(int requestCode) {
        LogInstrumentation.d("MbleAdvertiserService", "Stop Advertising, requestCode: " + requestCode);
        i.d(this.serviceScope, (CoroutineContext) null, (r0) null, new C00031(requestCode, null), 3, (Object) null);
    }

    private final void validateActionService(int advertiseAction, int requestCode) {
        if (advertiseAction == 0) {
            if (serviceState == AdvertisingServiceState.FAST_PING) {
                stopForeground(1);
                stopSelf();
            }
            stopAdvertising(requestCode);
            AdvertisingServiceState advertisingServiceState = AdvertisingServiceState.STOPPED;
            serviceState = advertisingServiceState;
            setServiceStateValue(0, requestCode, advertisingServiceState);
            return;
        }
        if (advertiseAction != 1) {
            LogInstrumentation.d("MbleAdvertiserService", "Unknown command: " + advertiseAction);
            return;
        }
        if (serviceState != AdvertisingServiceState.STOPPED) {
            LogInstrumentation.d("MbleAdvertiserService", "ACTION_START failed, serviceState is not STOPPED");
            return;
        }
        startAdvertising(requestCode);
        AdvertisingServiceState advertisingServiceState2 = AdvertisingServiceState.STARTED;
        serviceState = advertisingServiceState2;
        setServiceStateValue(1, requestCode, advertisingServiceState2);
    }

    @NotNull
    public final MbleAdvertisingManager getMbleAdvertisingManager() {
        MbleAdvertisingManager mbleAdvertisingManager = this.mbleAdvertisingManager;
        if (mbleAdvertisingManager != null) {
            return mbleAdvertisingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleAdvertisingManager");
        return null;
    }

    @NotNull
    public final MbleCoreLogger getMbleCoreLogger() {
        MbleCoreLogger mbleCoreLogger = this.mbleCoreLogger;
        if (mbleCoreLogger != null) {
            return mbleCoreLogger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleCoreLogger");
        return null;
    }

    @NotNull
    public final MbleCoreToggles getMbleCoreToggles() {
        MbleCoreToggles mbleCoreToggles = this.mbleCoreToggles;
        if (mbleCoreToggles != null) {
            return mbleCoreToggles;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleCoreToggles");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPref() {
        SharedPreferences sharedPreferences = this.sharedPref;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        LogInstrumentation.d("MbleAdvertiserService", "onBind - this service doesn't provide binding.");
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        SharedPreferences sharedPreferences = getSharedPreferences(SERVICE_SHARED_PREFERENCES, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        setSharedPref(sharedPreferences);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mblecore.di.MbleCoreComponentProvider");
        ((MbleCoreComponentProvider) application).getMbleCoreComponent().inject(this);
        AppLifecycleObserver appLifecycleObserver = new AppLifecycleObserver(getSharedPref());
        this.appLifecycleObserver = appLifecycleObserver;
        appLifecycleObserver.setActionService(new Function2() { // from class: com.disney.wdpro.mblecore.services.b
            public final Object invoke(Object obj, Object obj2) {
                return MbleAdvertiserService.onCreate$lambda$0(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        u lifecycle = x0.i.a().getLifecycle();
        d0 d0Var = this.appLifecycleObserver;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appLifecycleObserver");
            d0Var = null;
        }
        lifecycle.a(d0Var);
        LogInstrumentation.d("MbleAdvertiserService", "---------Creating MBLE Advert Service------------");
    }

    @Override // android.app.Service
    public void onDestroy() {
        q0.f(this.serviceScope, (CancellationException) null, 1, (Object) null);
        super.onDestroy();
        LogInstrumentation.d("MbleAdvertiserService", "---------SERVICE DESTROY------------");
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        LogInstrumentation.d("MbleAdvertiserService", "onStartCommand intent: " + intent);
        if (intent != null) {
            int intExtra = intent.getIntExtra(EXTRA_ADVERTISE_ACTION, -1);
            int intExtra2 = intent.getIntExtra(EXTRA_REQUEST_CODE, -1);
            validateActionService(intExtra, intExtra2);
            LogInstrumentation.d("MbleAdvertiserService", "onStartCommand advertiseAction: " + intExtra + ", requestCode: " + intExtra2);
        }
        return super.onStartCommand(intent, flags, startId);
    }

    public final void setMbleAdvertisingManager(@NotNull MbleAdvertisingManager mbleAdvertisingManager) {
        Intrinsics.checkNotNullParameter(mbleAdvertisingManager, "<set-?>");
        this.mbleAdvertisingManager = mbleAdvertisingManager;
    }

    public final void setMbleCoreLogger(@NotNull MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "<set-?>");
        this.mbleCoreLogger = mbleCoreLogger;
    }

    public final void setMbleCoreToggles(@NotNull MbleCoreToggles mbleCoreToggles) {
        Intrinsics.checkNotNullParameter(mbleCoreToggles, "<set-?>");
        this.mbleCoreToggles = mbleCoreToggles;
    }

    public final void setSharedPref(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPref = sharedPreferences;
    }
}
