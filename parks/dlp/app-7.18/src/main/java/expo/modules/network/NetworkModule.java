package expo.modules.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import androidx.tracing.Trace;
import com.urbanairship.android.layout.environment.ThomasState;
import expo.modules.kotlin.events.BasicEventListener;
import expo.modules.kotlin.events.EventListener;
import expo.modules.kotlin.events.EventName;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteOrder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0016\u0018\u00002\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lexpo/modules/network/NetworkModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "", "emitNetworkState", "Landroid/os/Bundle;", "fetchNetworkState", "()Landroid/os/Bundle;", "Landroid/net/NetworkCapabilities;", "netCapabilities", "Lexpo/modules/network/NetworkModule$NetworkStateType;", "getConnectionType", "(Landroid/net/NetworkCapabilities;)Lexpo/modules/network/NetworkModule$NetworkStateType;", "", "ipAddress", "", "rawIpToString", "(I)Ljava/lang/String;", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "definition", "()Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo/modules/network/NetworkModule$networkCallback$1", "networkCallback", "Lexpo/modules/network/NetworkModule$networkCallback$1;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Landroid/net/ConnectivityManager;", "getConnectivityManager", "()Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/wifi/WifiInfo;", "getWifiInfo", "()Landroid/net/wifi/WifiInfo;", "wifiInfo", "NetworkStateType", "expo-network_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkModule.kt\nexpo/modules/network/NetworkModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ModuleDefinitionBuilder.kt\nexpo/modules/kotlin/modules/InternalModuleDefinitionBuilder\n+ 6 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 7 UntypedAsyncFunctionComponent.kt\nexpo/modules/kotlin/functions/UntypedAsyncFunctionComponentKt\n+ 8 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n*L\n1#1,187:1\n61#2:188\n14#3:189\n25#3:190\n27#4,3:191\n31#4:261\n110#5,2:194\n124#5,2:196\n224#6:198\n225#6,2:201\n233#6:203\n234#6,2:230\n233#6:232\n234#6,2:259\n13#7,2:199\n13#7,6:204\n19#7,19:211\n13#7,6:233\n19#7,19:240\n11#8:210\n11#8:239\n*S KotlinDebug\n*F\n+ 1 NetworkModule.kt\nexpo/modules/network/NetworkModule\n*L\n42#1:188\n42#1:189\n42#1:190\n42#1:191,3\n42#1:261\n47#1:194,2\n55#1:196,2\n59#1:198\n59#1:201,2\n63#1:203\n63#1:230,2\n67#1:232\n67#1:259,2\n59#1:199,2\n63#1:204,6\n63#1:211,19\n67#1:233,6\n67#1:240,19\n63#1:210\n67#1:239\n*E\n"})
public final class NetworkModule extends Module {
    private final NetworkModule$networkCallback$1 networkCallback = new ConnectivityManager.NetworkCallback() { // from class: expo.modules.network.NetworkModule$networkCallback$1
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            this.this$0.emitNetworkState();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            this.this$0.emitNetworkState();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() throws Exceptions.ReactContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.ReactContextLost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConnectivityManager getConnectivityManager() {
        Object systemService = getContext().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager) systemService;
    }

    @Override // expo.modules.kotlin.modules.Module
    @NotNull
    public ModuleDefinitionData definition() {
        AsyncFunctionComponent untypedAsyncFunctionComponent;
        AsyncFunctionComponent untypedAsyncFunctionComponent2;
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExpoNetwork");
            moduleDefinitionBuilder.Events(NetworkModuleKt.NETWORK_STATE_EVENT_NAME);
            Map<EventName, EventListener> eventListeners = moduleDefinitionBuilder.getEventListeners();
            EventName eventName = EventName.MODULE_CREATE;
            eventListeners.put(eventName, new BasicEventListener(eventName, new Function0<Unit>() { // from class: expo.modules.network.NetworkModule$definition$lambda$5$$inlined$OnCreate$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.getConnectivityManager().registerNetworkCallback(new NetworkRequest.Builder().build(), this.this$0.networkCallback);
                }
            }));
            Map<EventName, EventListener> eventListeners2 = moduleDefinitionBuilder.getEventListeners();
            EventName eventName2 = EventName.MODULE_DESTROY;
            eventListeners2.put(eventName2, new BasicEventListener(eventName2, new Function0<Unit>() { // from class: expo.modules.network.NetworkModule$definition$lambda$5$$inlined$OnDestroy$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.getConnectivityManager().unregisterNetworkCallback(this.this$0.networkCallback);
                }
            }));
            moduleDefinitionBuilder.getAsyncFunctions().put("getNetworkStateAsync", new UntypedAsyncFunctionComponent("getNetworkStateAsync", new AnyType[0], new Function1<Object[], Object>() { // from class: expo.modules.network.NetworkModule$definition$lambda$5$$inlined$AsyncFunctionWithoutArgs$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return this.this$0.fetchNetworkState();
                }
            }));
            AnyType[] anyTypeArr = new AnyType[0];
            Function1<Object[], String> function1 = new Function1<Object[], String>() { // from class: expo.modules.network.NetworkModule$definition$lambda$5$$inlined$AsyncFunction$1
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    NetworkModule networkModule = this.this$0;
                    return networkModule.rawIpToString(networkModule.getWifiInfo().getIpAddress());
                }
            };
            Class cls = Integer.TYPE;
            if (Intrinsics.areEqual(String.class, cls)) {
                untypedAsyncFunctionComponent = new IntAsyncFunctionComponent("getIpAddressAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(String.class, Boolean.TYPE)) {
                untypedAsyncFunctionComponent = new BoolAsyncFunctionComponent("getIpAddressAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(String.class, Double.TYPE)) {
                untypedAsyncFunctionComponent = new DoubleAsyncFunctionComponent("getIpAddressAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(String.class, Float.TYPE)) {
                untypedAsyncFunctionComponent = new FloatAsyncFunctionComponent("getIpAddressAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(String.class, String.class)) {
                untypedAsyncFunctionComponent = new StringAsyncFunctionComponent("getIpAddressAsync", anyTypeArr, function1);
            } else {
                untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("getIpAddressAsync", anyTypeArr, function1);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getIpAddressAsync", untypedAsyncFunctionComponent);
            AnyType[] anyTypeArr2 = new AnyType[0];
            Function1<Object[], Boolean> function2 = new Function1<Object[], Boolean>() { // from class: expo.modules.network.NetworkModule$definition$lambda$5$$inlined$AsyncFunction$2
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(Settings.Global.getInt(this.this$0.getContext().getContentResolver(), "airplane_mode_on", 0) != 0);
                }
            };
            if (!Intrinsics.areEqual(Boolean.class, cls)) {
                if (!Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                        if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                            untypedAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("isAirplaneModeEnabledAsync", anyTypeArr2, function2);
                        } else if (Intrinsics.areEqual(Boolean.class, String.class)) {
                            untypedAsyncFunctionComponent2 = new StringAsyncFunctionComponent("isAirplaneModeEnabledAsync", anyTypeArr2, function2);
                        } else {
                            untypedAsyncFunctionComponent2 = new UntypedAsyncFunctionComponent("isAirplaneModeEnabledAsync", anyTypeArr2, function2);
                        }
                    } else {
                        untypedAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("isAirplaneModeEnabledAsync", anyTypeArr2, function2);
                    }
                } else {
                    untypedAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("isAirplaneModeEnabledAsync", anyTypeArr2, function2);
                }
            } else {
                untypedAsyncFunctionComponent2 = new IntAsyncFunctionComponent("isAirplaneModeEnabledAsync", anyTypeArr2, function2);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("isAirplaneModeEnabledAsync", untypedAsyncFunctionComponent2);
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0014"}, d2 = {"Lexpo/modules/network/NetworkModule$NetworkStateType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NONE", "UNKNOWN", "CELLULAR", "WIFI", "BLUETOOTH", "ETHERNET", "WIMAX", "VPN", "OTHER", "isDefined", "", "()Z", "expo-network_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum NetworkStateType {
        NONE("NONE"),
        UNKNOWN("UNKNOWN"),
        CELLULAR("CELLULAR"),
        WIFI("WIFI"),
        BLUETOOTH("BLUETOOTH"),
        ETHERNET("ETHERNET"),
        WIMAX("WIMAX"),
        VPN("VPN"),
        OTHER("OTHER");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        @NotNull
        public static EnumEntries<NetworkStateType> getEntries() {
            return $ENTRIES;
        }

        NetworkStateType(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public final boolean isDefined() {
            return (Intrinsics.areEqual(this.value, "NONE") || Intrinsics.areEqual(this.value, "UNKNOWN")) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitNetworkState() {
        sendEvent(NetworkModuleKt.NETWORK_STATE_EVENT_NAME, fetchNetworkState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle fetchNetworkState() {
        String value;
        Bundle bundle = new Bundle();
        try {
            Network activeNetwork = getConnectivityManager().getActiveNetwork();
            boolean z = true;
            boolean z2 = activeNetwork != null;
            NetworkStateType connectionType = z2 ? getConnectionType(getConnectivityManager().getNetworkCapabilities(activeNetwork)) : null;
            if (connectionType == null || (value = connectionType.getValue()) == null) {
                value = NetworkStateType.NONE.getValue();
            }
            bundle.putString(ThomasState.TYPE, value);
            bundle.putBoolean("isInternetReachable", z2);
            if (connectionType == null || !connectionType.isDefined()) {
                z = false;
            }
            bundle.putBoolean("isConnected", z);
            return bundle;
        } catch (Exception unused) {
            bundle.putString(ThomasState.TYPE, NetworkStateType.UNKNOWN.getValue());
            bundle.putBoolean("isInternetReachable", false);
            bundle.putBoolean("isConnected", false);
            return bundle;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WifiInfo getWifiInfo() throws NetworkWifiException {
        try {
            Object systemService = getContext().getSystemService("wifi");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            return ((WifiManager) systemService).getConnectionInfo();
        } catch (Exception e) {
            String str = NetworkModuleKt.TAG;
            String message = e.getMessage();
            if (message == null) {
                message = "Wi-Fi information could not be acquired";
            }
            Log.e(str, message);
            throw new NetworkWifiException(e);
        }
    }

    private final NetworkStateType getConnectionType(NetworkCapabilities netCapabilities) {
        if (netCapabilities == null) {
            return NetworkStateType.UNKNOWN;
        }
        if (netCapabilities.hasTransport(0)) {
            return NetworkStateType.CELLULAR;
        }
        if (netCapabilities.hasTransport(1) || netCapabilities.hasTransport(5)) {
            return NetworkStateType.WIFI;
        }
        if (netCapabilities.hasTransport(2)) {
            return NetworkStateType.BLUETOOTH;
        }
        if (netCapabilities.hasTransport(3)) {
            return NetworkStateType.ETHERNET;
        }
        return netCapabilities.hasTransport(4) ? NetworkStateType.VPN : NetworkStateType.UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String rawIpToString(int ipAddress) {
        if (Intrinsics.areEqual(ByteOrder.nativeOrder(), ByteOrder.LITTLE_ENDIAN)) {
            ipAddress = Integer.reverseBytes(ipAddress);
        }
        byte[] byteArray = BigInteger.valueOf(ipAddress).toByteArray();
        if (byteArray.length < 4) {
            Intrinsics.checkNotNull(byteArray);
            byteArray = NetworkUtilsKt.frontPadWithZeros(byteArray);
        }
        try {
            String hostAddress = InetAddress.getByAddress(byteArray).getHostAddress();
            Intrinsics.checkNotNull(hostAddress, "null cannot be cast to non-null type kotlin.String");
            return hostAddress;
        } catch (UnknownHostException unused) {
            return "0.0.0.0";
        }
    }
}
