package com.disney.wdpro.mblecore.services;

import android.app.Service;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.IBinder;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.di.MbleCoreComponentProvider;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MbleAdvertiserService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\u00020\u0001:\u0002;<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J)\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService;", "Landroid/app/Service;", "<init>", "()V", "", "advertiseAction", "requestCode", "", "validateActionService", "(II)V", "Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "serviceState", "setServiceStateValue", "(IILcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;)V", "startAdvertising", "(I)V", "stopAdvertising", "onCreate", "Landroid/content/Intent;", "intent", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Landroid/content/SharedPreferences;", "sharedPref", "Landroid/content/SharedPreferences;", "getSharedPref", "()Landroid/content/SharedPreferences;", "setSharedPref", "(Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "mbleAdvertisingManager", "Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "getMbleAdvertisingManager", "()Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;", "setMbleAdvertisingManager", "(Lcom/disney/wdpro/mblecore/manager/MbleAdvertisingManager;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "setMbleCoreLogger", "(Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreToggles", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "setMbleCoreToggles", "(Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;)V", "Lcom/disney/wdpro/mblecore/services/AppLifecycleObserver;", "appLifecycleObserver", "Lcom/disney/wdpro/mblecore/services/AppLifecycleObserver;", "Companion", "AdvertisingServiceState", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMbleAdvertiserService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleAdvertiserService.kt\ncom/disney/wdpro/mblecore/services/MbleAdvertiserService\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,200:1\n43#2,8:201\n*S KotlinDebug\n*F\n+ 1 MbleAdvertiserService.kt\ncom/disney/wdpro/mblecore/services/MbleAdvertiserService\n*L\n91#1:201,8\n*E\n"})
public final class MbleAdvertiserService extends Service {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static AdvertisingServiceState serviceState = AdvertisingServiceState.STOPPED;
    private AppLifecycleObserver appLifecycleObserver;

    @Inject
    public MbleAdvertisingManager mbleAdvertisingManager;

    @Inject
    public MbleCoreLogger mbleCoreLogger;

    @Inject
    public MbleCoreToggles mbleCoreToggles;
    public SharedPreferences sharedPref;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final SharedPreferences getSharedPref() throws UninitializedPropertyAccessException {
        SharedPreferences sharedPreferences = this.sharedPref;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }

    public final void setSharedPref(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPref = sharedPreferences;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final MbleAdvertisingManager getMbleAdvertisingManager() throws UninitializedPropertyAccessException {
        MbleAdvertisingManager mbleAdvertisingManager = this.mbleAdvertisingManager;
        if (mbleAdvertisingManager != null) {
            return mbleAdvertisingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mbleAdvertisingManager");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // android.app.Service
    public void onCreate() throws UninitializedPropertyAccessException {
        super.onCreate();
        SharedPreferences sharedPreferences = getSharedPreferences("SERVICE_SHARED_PREFERENCES", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        setSharedPref(sharedPreferences);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mblecore.di.MbleCoreComponentProvider");
        ((MbleCoreComponentProvider) application).getMbleCoreComponent().inject(this);
        AppLifecycleObserver appLifecycleObserver = new AppLifecycleObserver(getSharedPref());
        this.appLifecycleObserver = appLifecycleObserver;
        appLifecycleObserver.setActionService(new Function2() { // from class: com.disney.wdpro.mblecore.services.MbleAdvertiserService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MbleAdvertiserService.onCreate$lambda$0(this.f$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        Lifecycle lifecycle = ProcessLifecycleOwner.Companion.get().getLifecycle();
        LifecycleObserver lifecycleObserver = this.appLifecycleObserver;
        if (lifecycleObserver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appLifecycleObserver");
            lifecycleObserver = null;
        }
        lifecycle.addObserver(lifecycleObserver);
        LogInstrumentation.d("MbleAdvertiserService", "---------Creating MBLE Advert Service------------");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(MbleAdvertiserService mbleAdvertiserService, int i, int i2) {
        mbleAdvertiserService.validateActionService(i, i2);
        return Unit.INSTANCE;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        LogInstrumentation.d("MbleAdvertiserService", "onStartCommand intent: " + intent);
        if (intent != null) {
            int intExtra = intent.getIntExtra("EXTRA_ADVERTISE_ACTION", -1);
            int intExtra2 = intent.getIntExtra("EXTRA_REQUEST_CODE", -1);
            validateActionService(intExtra, intExtra2);
            LogInstrumentation.d("MbleAdvertiserService", "onStartCommand advertiseAction: " + intExtra + ", requestCode: " + intExtra2);
        }
        return super.onStartCommand(intent, flags, startId);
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
        if (advertiseAction == 1) {
            if (serviceState != AdvertisingServiceState.STOPPED) {
                LogInstrumentation.d("MbleAdvertiserService", "ACTION_START failed, serviceState is not STOPPED");
                return;
            }
            startAdvertising(requestCode);
            AdvertisingServiceState advertisingServiceState2 = AdvertisingServiceState.STARTED;
            serviceState = advertisingServiceState2;
            setServiceStateValue(1, requestCode, advertisingServiceState2);
            return;
        }
        LogInstrumentation.d("MbleAdvertiserService", "Unknown command: " + advertiseAction);
    }

    private final void setServiceStateValue(int advertiseAction, int requestCode, AdvertisingServiceState serviceState2) {
        SharedPreferences.Editor editorEdit = getSharedPref().edit();
        editorEdit.putInt("SERVICE_ACTION_VALUE", advertiseAction);
        editorEdit.putInt("SERVICE_ACTION_REQUEST_CODE", requestCode);
        editorEdit.putString("SERVICE_STATE", serviceState2.name());
        editorEdit.commit();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        LogInstrumentation.d("MbleAdvertiserService", "---------SERVICE DESTROY------------");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LogInstrumentation.d("MbleAdvertiserService", "onBind - this service doesn't provide binding.");
        return null;
    }

    private final void startAdvertising(int requestCode) {
        LogInstrumentation.d("MbleAdvertiserService", "Start Advertising, requestCode: " + requestCode);
        getMbleAdvertisingManager().startAdvertising(requestCode);
    }

    private final void stopAdvertising(int requestCode) {
        LogInstrumentation.d("MbleAdvertiserService", "Stop Advertising, requestCode: " + requestCode);
        getMbleAdvertisingManager().stopAdvertising(requestCode);
    }

    /* JADX INFO: compiled from: MbleAdvertiserService.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\fJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\fR\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "advertiseAction", "requestCode", "", "startService", "(Landroid/content/Context;ILjava/lang/Integer;)V", "(Landroid/content/Context;Ljava/lang/Integer;)V", "stopService", "Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "serviceState", "Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "getServiceState$magic_ble_core_lib_release", "()Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "setServiceState$magic_ble_core_lib_release", "(Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;)V", "", "SERVICE_SHARED_PREFERENCES", "Ljava/lang/String;", "SERVICE_ACTION_VALUE", "SERVICE_ACTION_REQUEST_CODE", "SERVICE_STATE", "TAG", "EXTRA_REQUEST_CODE", "EXTRA_ADVERTISE_ACTION", "ADVERTISE_ACTION_START", "I", "ADVERTISE_ACTION_STOP", "ADVERTISE_SERVICE_TAG", "UNDEFINED", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AdvertisingServiceState getServiceState$magic_ble_core_lib_release() {
            return MbleAdvertiserService.serviceState;
        }

        private final void startService(Context context, int advertiseAction, Integer requestCode) {
            try {
                Intent intent = new Intent(context, (Class<?>) MbleAdvertiserService.class);
                intent.putExtra("EXTRA_ADVERTISE_ACTION", advertiseAction);
                if (requestCode != null) {
                    intent.putExtra("EXTRA_REQUEST_CODE", requestCode.intValue());
                }
                context.startService(intent);
            } catch (Exception e) {
                LogInstrumentation.d("MbleAdvertiserService", "Could not start service due to exception: " + e);
            }
        }

        public final void startService(Context context, Integer requestCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (getServiceState$magic_ble_core_lib_release() == AdvertisingServiceState.STOPPED) {
                startService(context, 1, requestCode);
            }
        }

        public final void stopService(Context context, Integer requestCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            startService(context, 0, requestCode);
        }
    }

    /* JADX INFO: compiled from: MbleAdvertiserService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "STOPPED", "STARTED", "FAST_PING", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AdvertisingServiceState {
        NONE,
        STOPPED,
        STARTED,
        FAST_PING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MbleAdvertiserService.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState$Companion;", "", "<init>", "()V", "getName", "Lcom/disney/wdpro/mblecore/services/MbleAdvertiserService$AdvertisingServiceState;", "value", "", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final AdvertisingServiceState getName(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return AdvertisingServiceState.valueOf(value);
            }
        }
    }
}
