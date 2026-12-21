package com.cisa;

import android.app.Application;
import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.allegion.accesssdk.actions.MobileAccessSDKManagerFactory;
import com.allegion.accesssdk.actions.PlatinumDevice;
import com.allegion.accesssdk.delegates.AuthenticateDelegate;
import com.allegion.accesssdk.delegates.RetrieveAccessPayloadsDelegate;
import com.allegion.accesssdk.delegates.RetrieveRightsDelegate;
import com.allegion.accesssdk.enums.CacheBehavior;
import com.allegion.accesssdk.enums.PayloadState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.interfaces.AuthenticationManagement;
import com.allegion.accesssdk.interfaces.DeviceAccessibleDelegate;
import com.allegion.accesssdk.interfaces.DeviceSearchDelegate;
import com.allegion.accesssdk.interfaces.DeviceSearchManagement;
import com.allegion.accesssdk.interfaces.InitializationManagement;
import com.allegion.accesssdk.models.AccessPayload;
import com.allegion.accesssdk.models.BLERight;
import com.allegion.accesssdk.models.MobileAccessConfiguration;
import com.allegion.accesssdk.models.PayloadRequestMetadata;
import com.allegion.accesssdk.models.requests.DeviceSearchRequest;
import com.allegion.accesssdk.models.requests.ExtendedAuthenticateRequest;
import com.allegion.accesssdk.models.requests.RetrieveAccessPayloadRequest;
import com.allegion.accesssdk.models.requests.RetrieveRightsRequest;
import com.allegion.accesssdk.models.responses.AccessResponse;
import com.allegion.accesssdk.models.responses.RetrieveAccessPayloadsResponse;
import com.allegion.accesssdk.models.responses.RetrieveRightsResponse;
import com.allegion.accesssdk.models.state.AuthenticationState;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J(\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J'\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J'\u0010$\u001a\u0004\u0018\u00010\u00112\u0006\u0010%\u001a\u00020\u00112\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110'H\u0002¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020,H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/cisa/RNCisaModule;", "Lcom/cisa/NativeRNCisaSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "selectedBleRight", "Lcom/allegion/accesssdk/models/BLERight;", "accessPayload", "Lcom/allegion/accesssdk/models/AccessPayload;", "accessDevice", "Lcom/allegion/accesssdk/actions/PlatinumDevice;", "deviceSearchManager", "Lcom/allegion/accesssdk/interfaces/DeviceSearchManagement;", "initialize", "", "subscriptionKey", "", "promise", "Lcom/facebook/react/bridge/Promise;", "authenticate", "idToken", "accessToken", "integrationId", "fetchRights", "ignore", "", "fetchPayloads", "searchForDevices", "lockIds", "Lcom/facebook/react/bridge/ReadableArray;", "searchTimeout", "", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/Double;Lcom/facebook/react/bridge/Promise;)V", "cancelSearch", "sendPayload", "isLockIdsMatchDevice", "deviceName", "lockIdsArray", "", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "getApplicationOrThrow", "Landroid/app/Application;", "factory", "Lcom/allegion/accesssdk/actions/MobileAccessSDKManagerFactory;", "Companion", "dlp-mobile_react-native-cisa_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RNCisaModule extends NativeRNCisaSpec {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String E_ALLEGION_AUTHENTICATE = "E_ALLEGION_AUTHENTICATE";

    @NotNull
    private static final String E_ALLEGION_FETCH_PAYLOADS = "E_ALLEGION_FETCH_PAYLOADS";

    @NotNull
    private static final String E_ALLEGION_FETCH_RIGHTS = "E_ALLEGION_FETCH_RIGHTS";

    @NotNull
    private static final String E_ALLEGION_INIT = "E_ALLEGION_INIT";

    @NotNull
    private static final String E_ALLEGION_SEARCH_FOR_DEVICES = "E_ALLEGION_SEARCH_FOR_DEVICES";

    @NotNull
    private static final String E_ALLEGION_SEND_PAYLOAD = "E_ALLEGION_SEND_PAYLOAD";

    @NotNull
    private static final String E_ARGS_INVALID = "E_ARGS_INVALID";

    @NotNull
    private static final String E_ARG_EMPTY = "E_ARG_EMPTY";

    @NotNull
    public static final String NAME = "RNCisa";

    @NotNull
    private static final String PAYLOAD_TYPE_BLE_PLATINUM = "BLE_PLATINUM";

    @Nullable
    private PlatinumDevice accessDevice;

    @Nullable
    private AccessPayload accessPayload;

    @Nullable
    private DeviceSearchManagement deviceSearchManager;

    @Nullable
    private BLERight selectedBleRight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNCisaModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
    }

    @Override // com.cisa.NativeRNCisaSpec
    public void initialize(@NotNull String subscriptionKey, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(subscriptionKey, "subscriptionKey");
        Intrinsics.checkNotNullParameter(promise, "promise");
        Companion companion = INSTANCE;
        companion.log("initialize", "#1 Start initialize");
        try {
            if (subscriptionKey.length() == 0) {
                throw new IOException("subscriptionKey seems to be empty");
            }
            Application applicationOrThrow = getApplicationOrThrow();
            InitializationManagement initializationManager = factory().getInitializationManager();
            if (initializationManager.isSDKInitialized()) {
                companion.log("initialize", "SDK already initialized — skipping");
                promise.resolve(Boolean.TRUE);
            } else {
                UUID uuidFromString = UUID.fromString(subscriptionKey);
                Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
                initializationManager.initialize(new MobileAccessConfiguration(uuidFromString, new HashMap(), applicationOrThrow, true, "production"));
                promise.resolve(Boolean.TRUE);
            }
        } catch (MobileAccessException e) {
            INSTANCE.log("initialize", "MobileAccessException: " + e.getMessage());
            promise.reject(E_ALLEGION_INIT, e.getMessage(), e);
        } catch (Exception e2) {
            INSTANCE.log("initialize", "Error : " + e2.getMessage());
            promise.reject(E_ALLEGION_INIT, e2.getMessage(), e2);
        }
    }

    @Override // com.cisa.NativeRNCisaSpec
    public void authenticate(@NotNull String idToken, @NotNull String accessToken, @NotNull String integrationId, @NotNull final Promise promise) {
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(integrationId, "integrationId");
        Intrinsics.checkNotNullParameter(promise, "promise");
        INSTANCE.log("authenticate", "#2 Start authenticate");
        try {
            if (idToken.length() == 0) {
                throw new IOException("idToken seems to be empty");
            }
            if (accessToken.length() == 0) {
                throw new IOException("accessToken seems to be empty");
            }
            if (integrationId.length() == 0) {
                throw new IOException("integrationId seems to be empty");
            }
            UUID uuidFromString = UUID.fromString(integrationId);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
            ExtendedAuthenticateRequest extendedAuthenticateRequest = new ExtendedAuthenticateRequest(idToken, accessToken, uuidFromString);
            AuthenticationManagement authenticationManager = factory().getAuthenticationManager();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            authenticationManager.authenticate(extendedAuthenticateRequest, new AuthenticateDelegate() { // from class: com.cisa.RNCisaModule$authenticate$delegate$1
                @Override // com.allegion.accesssdk.delegates.AuthenticateDelegate
                public void authenticate(AuthenticationState stateUpdated) {
                    Intrinsics.checkNotNullParameter(stateUpdated, "stateUpdated");
                    RNCisaModule.INSTANCE.log("authenticate", "state: " + stateUpdated.name());
                    if (stateUpdated == AuthenticationState.COMPLETED && atomicBoolean.compareAndSet(false, true)) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        Intrinsics.checkNotNullExpressionValue(writableMapCreateMap, "createMap(...)");
                        writableMapCreateMap.putString("status", "completed");
                        promise.resolve(writableMapCreateMap);
                    }
                }

                @Override // com.allegion.accesssdk.delegates.AuthenticateDelegate
                public void authenticate(MobileAccessException failed) {
                    Intrinsics.checkNotNullParameter(failed, "failed");
                    RNCisaModule.INSTANCE.log("authenticate", "failed: " + failed.getMessage());
                    if (atomicBoolean.compareAndSet(false, true)) {
                        promise.reject("E_ALLEGION_AUTHENTICATE", failed.getMessage(), failed);
                    }
                }
            });
        } catch (MobileAccessException e) {
            INSTANCE.log("authenticate", "MobileAccessException: " + e.getMessage());
            promise.reject(E_ALLEGION_AUTHENTICATE, e.getMessage(), e);
        } catch (Exception e2) {
            INSTANCE.log("authenticate", "Error : " + e2.getMessage());
            promise.reject(E_ALLEGION_AUTHENTICATE, e2.getMessage(), e2);
        }
    }

    @Override // com.cisa.NativeRNCisaSpec
    public void fetchRights(boolean ignore, @NotNull final Promise promise) {
        CacheBehavior cacheBehavior;
        Intrinsics.checkNotNullParameter(promise, "promise");
        INSTANCE.log("fetchRights", "#3 Start fetching access rights");
        if (ignore) {
            cacheBehavior = CacheBehavior.RETRIEVE_FROM_NETWORK;
        } else {
            cacheBehavior = CacheBehavior.RETRIEVE_FROM_NETWORK_ON_EMPTY_CACHE;
        }
        try {
            factory().getRightsManager().retrieveRights(new RetrieveRightsRequest(cacheBehavior), new RetrieveRightsDelegate() { // from class: com.cisa.RNCisaModule$fetchRights$delegate$1
                @Override // com.allegion.accesssdk.delegates.RetrieveRightsDelegate
                public void retrieveRights(RetrieveRightsResponse succeeded) {
                    Intrinsics.checkNotNullParameter(succeeded, "succeeded");
                    BLERight[] bleRights = succeeded.getBleRights();
                    RNCisaModule.INSTANCE.log("fetchRights:onSuccess", "rights length : " + bleRights.length);
                    if (bleRights.length == 0) {
                        promise.reject("E_ALLEGION_FETCH_RIGHTS", "No rights for these tokens");
                        return;
                    }
                    this.selectedBleRight = bleRights[0];
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    Intrinsics.checkNotNullExpressionValue(writableMapCreateMap, "createMap(...)");
                    BLERight bLERight = this.selectedBleRight;
                    Intrinsics.checkNotNull(bLERight);
                    writableMapCreateMap.putString("accessRightId", bLERight.getId().toString());
                    promise.resolve(writableMapCreateMap);
                }

                @Override // com.allegion.accesssdk.delegates.RetrieveRightsDelegate
                public void retrieveRights(MobileAccessException failed) {
                    Intrinsics.checkNotNullParameter(failed, "failed");
                    RNCisaModule.INSTANCE.log("fetchRights:onError", "Error : " + failed.getMessage());
                    promise.reject("E_ALLEGION_FETCH_RIGHTS", failed);
                }
            });
        } catch (MobileAccessException e) {
            INSTANCE.log("fetchRights", "MobileAccessException: " + e.getMessage());
            promise.reject(E_ALLEGION_FETCH_RIGHTS, e.getMessage(), e);
        } catch (Exception e2) {
            INSTANCE.log("fetchRights", "Error : " + e2.getMessage());
            promise.reject(E_ALLEGION_FETCH_RIGHTS, e2.getMessage(), e2);
        }
    }

    @Override // com.cisa.NativeRNCisaSpec
    public void fetchPayloads(boolean ignore, @NotNull final Promise promise) {
        CacheBehavior cacheBehavior;
        Intrinsics.checkNotNullParameter(promise, "promise");
        INSTANCE.log("fetchPayloads", "#4 Start fetching access payloads");
        BLERight bLERight = this.selectedBleRight;
        if (bLERight == null) {
            promise.reject(E_ALLEGION_FETCH_PAYLOADS, "No BLE right — call fetchRights first");
            return;
        }
        if (ignore) {
            cacheBehavior = CacheBehavior.RETRIEVE_FROM_NETWORK;
        } else {
            cacheBehavior = CacheBehavior.RETRIEVE_FROM_NETWORK_ON_EMPTY_CACHE;
        }
        Map mapEmptyMap = Collections.emptyMap();
        Intrinsics.checkNotNullExpressionValue(mapEmptyMap, "emptyMap(...)");
        try {
            factory().getPayloadManager().retrievePayloads(new RetrieveAccessPayloadRequest(bLERight, new PayloadRequestMetadata[]{new PayloadRequestMetadata(PAYLOAD_TYPE_BLE_PLATINUM, "", mapEmptyMap)}, cacheBehavior), new RetrieveAccessPayloadsDelegate() { // from class: com.cisa.RNCisaModule$fetchPayloads$delegate$1
                @Override // com.allegion.accesssdk.delegates.RetrieveAccessPayloadsDelegate
                public void retrieveAccessPayloads(RetrieveAccessPayloadsResponse succeeded) {
                    Intrinsics.checkNotNullParameter(succeeded, "succeeded");
                    AccessPayload[] accessPayloads = succeeded.getAccessPayloads();
                    if (accessPayloads.length == 0) {
                        promise.reject("E_ALLEGION_FETCH_PAYLOADS", "No payloads returned");
                        return;
                    }
                    this.accessPayload = accessPayloads[0];
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    Intrinsics.checkNotNullExpressionValue(writableMapCreateMap, "createMap(...)");
                    AccessPayload accessPayload = this.accessPayload;
                    Intrinsics.checkNotNull(accessPayload);
                    String strEncodeToString = Base64.encodeToString(accessPayload.getContent(), 2);
                    RNCisaModule.INSTANCE.log("fetchPayloads:onSuccess", "accessPayload length: " + strEncodeToString.length());
                    writableMapCreateMap.putString("accessPayload", strEncodeToString);
                    promise.resolve(writableMapCreateMap);
                }

                @Override // com.allegion.accesssdk.delegates.RetrieveAccessPayloadsDelegate
                public void retrieveAccessPayloads(MobileAccessException failed) {
                    Intrinsics.checkNotNullParameter(failed, "failed");
                    RNCisaModule.INSTANCE.log("fetchPayloads:onError", "Error : " + failed.getMessage());
                    promise.reject("E_ALLEGION_FETCH_PAYLOADS", failed);
                }
            });
        } catch (MobileAccessException e) {
            INSTANCE.log("fetchPayloads", "MobileAccessException: " + e.getMessage());
            promise.reject(E_ALLEGION_FETCH_PAYLOADS, e.getMessage(), e);
        } catch (Exception e2) {
            INSTANCE.log("fetchPayloads", "Error : " + e2.getMessage());
            promise.reject(E_ALLEGION_FETCH_PAYLOADS, e2.getMessage(), e2);
        }
    }

    @Override // com.cisa.NativeRNCisaSpec
    public void searchForDevices(@NotNull ReadableArray lockIds, @Nullable Double searchTimeout, @NotNull final Promise promise) {
        Intrinsics.checkNotNullParameter(lockIds, "lockIds");
        Intrinsics.checkNotNullParameter(promise, "promise");
        Companion companion = INSTANCE;
        companion.log("searchForDevices", "#5 Start searching for devices");
        final String[] lockIdsArray = BridgeUtilities.INSTANCE.toLockIdsArray(lockIds);
        try {
            if (lockIdsArray.length == 0) {
                throw new IOException("Lock ids array is empty !");
            }
            if (searchTimeout == null || Intrinsics.areEqual(searchTimeout, 0.0d)) {
                throw new IOException("Search timeout is equal to 0 !");
            }
            companion.log("searchForDevices", "with devices list : " + CollectionsKt.joinToString$default(ArraysKt.filterNotNull(lockIdsArray), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            try {
                this.deviceSearchManager = factory().getDeviceSearchManager();
                this.accessDevice = null;
                DeviceSearchRequest deviceSearchRequest = new DeviceSearchRequest((int) searchTimeout.doubleValue());
                DeviceSearchDelegate deviceSearchDelegate = new DeviceSearchDelegate() { // from class: com.cisa.RNCisaModule$searchForDevices$delegate$1
                    @Override // com.allegion.accesssdk.interfaces.DeviceSearchDelegate
                    public void onAccessDeviceFound(PlatinumDevice device) {
                        Intrinsics.checkNotNullParameter(device, com.allegion.accesssdk.BuildConfig.DEVICE_KEY_REFERENCE);
                        String name = device.getName();
                        RNCisaModule.Companion companion2 = RNCisaModule.INSTANCE;
                        companion2.log("searchForDevices:onAccessDeviceFound", "Device Found : " + name);
                        String strIsLockIdsMatchDevice = this.this$0.isLockIdsMatchDevice(name, lockIdsArray);
                        if (strIsLockIdsMatchDevice != null) {
                            companion2.log("searchForDevices:onAccessDeviceFound", "Wanted Device " + strIsLockIdsMatchDevice + " found !!!");
                            this.this$0.accessDevice = device;
                            companion2.log("searchForDevices:onAccessDeviceFound", "Cancel Search with device found");
                            try {
                                try {
                                    DeviceSearchManagement deviceSearchManagement = this.this$0.deviceSearchManager;
                                    if (deviceSearchManagement != null) {
                                        deviceSearchManagement.cancelSearch();
                                    }
                                } catch (MobileAccessException e) {
                                    RNCisaModule.INSTANCE.log("searchForDevices:cancelSearch", "Warning: " + e.getMessage());
                                }
                            } finally {
                                this.this$0.deviceSearchManager = null;
                            }
                        }
                    }

                    @Override // com.allegion.accesssdk.interfaces.DeviceSearchDelegate
                    public void onScanStateChange(boolean isScanning) {
                        if (isScanning) {
                            RNCisaModule.INSTANCE.log("searchForDevices:onScanStateChange", "Scan Starts");
                            return;
                        }
                        RNCisaModule.Companion companion2 = RNCisaModule.INSTANCE;
                        companion2.log("searchForDevices:onScanStateChange", "Scan Finished");
                        try {
                            if (this.this$0.accessDevice != null) {
                                companion2.log("searchForDevices:onScanStateChange", "Search finished with device exists, resolve true");
                                promise.resolve(Boolean.TRUE);
                            } else {
                                companion2.log("searchForDevices:onScanStateChange", "Search finished without find any access device");
                                throw new IOException("Timeout finished without find any access device");
                            }
                        } catch (IOException e) {
                            promise.reject("E_ALLEGION_SEARCH_FOR_DEVICES", e);
                        }
                    }
                };
                try {
                    DeviceSearchManagement deviceSearchManagement = this.deviceSearchManager;
                    Intrinsics.checkNotNull(deviceSearchManagement);
                    deviceSearchManagement.searchForDevices(deviceSearchRequest, deviceSearchDelegate);
                } catch (MobileAccessException e) {
                    promise.reject(E_ALLEGION_SEARCH_FOR_DEVICES, e.getMessage(), e);
                }
            } catch (MobileAccessException e2) {
                promise.reject(E_ALLEGION_SEARCH_FOR_DEVICES, e2.getMessage(), e2);
            }
        } catch (IOException e3) {
            INSTANCE.log("searchForDevices", "Error : " + e3.getMessage());
            promise.reject(E_ARGS_INVALID, e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cisa.NativeRNCisaSpec
    public void cancelSearch(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        Companion companion = INSTANCE;
        companion.log("cancelSearch", "#5.1 Start cancel search");
        try {
            try {
                DeviceSearchManagement deviceSearchManagement = this.deviceSearchManager;
                if (deviceSearchManagement != null) {
                    Intrinsics.checkNotNull(deviceSearchManagement);
                    deviceSearchManagement.cancelSearch();
                    companion.log("cancelSearch", "Cancel search");
                } else {
                    companion.log("cancelSearch", "No search in progress — nothing to cancel");
                }
            } catch (Exception e) {
                INSTANCE.log("cancelSearch", "Warning : " + e.getMessage());
            }
        } finally {
            this.deviceSearchManager = null;
            this.accessDevice = null;
            promise.resolve(Boolean.TRUE);
        }
    }

    @Override // com.cisa.NativeRNCisaSpec
    public void sendPayload(@NotNull final Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        INSTANCE.log("sendPayload", "#6 Start sending payload");
        if (this.accessDevice == null) {
            promise.reject(E_ALLEGION_SEND_PAYLOAD, "Device not set — run searchForDevices first");
            return;
        }
        final AccessPayload accessPayload = this.accessPayload;
        if (accessPayload == null) {
            promise.reject(E_ALLEGION_SEND_PAYLOAD, "No payload — run fetchPayloads first");
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        DeviceAccessibleDelegate deviceAccessibleDelegate = new DeviceAccessibleDelegate() { // from class: com.cisa.RNCisaModule$sendPayload$listener$1
            @Override // com.allegion.accesssdk.interfaces.DeviceAccessibleDelegate
            public void onPayloadStateChanged(AccessResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                PayloadState state = response.getState();
                RNCisaModule.Companion companion = RNCisaModule.INSTANCE;
                companion.log("sendPayload:onPayloadStateChanged", "state: " + state.name());
                if (state == PayloadState.CONNECTED) {
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        try {
                            PlatinumDevice platinumDevice = this.accessDevice;
                            Intrinsics.checkNotNull(platinumDevice);
                            platinumDevice.sendPayload(accessPayload);
                            return;
                        } catch (MobileAccessException e) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                promise.reject("E_ALLEGION_SEND_PAYLOAD", e.getMessage(), e);
                            }
                            cleanup();
                            return;
                        }
                    }
                    return;
                }
                if (state == PayloadState.ACCESS_SUCCESS) {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        companion.log("sendPayload:onPayloadStateChanged", "ACCESS SUCCESS - Door opened !!!");
                        promise.resolve(Boolean.TRUE);
                        cleanup();
                        return;
                    }
                    return;
                }
                if (state == PayloadState.ACCESS_FAIL && atomicBoolean.compareAndSet(false, true)) {
                    promise.reject("E_ALLEGION_SEND_PAYLOAD", "Access fails");
                    cleanup();
                }
            }

            @Override // com.allegion.accesssdk.interfaces.DeviceAccessibleDelegate
            public void onPayloadError(MobileAccessException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                RNCisaModule.INSTANCE.log("sendPayload:onPayloadError", "Error : " + exception.getMessage());
                if (atomicBoolean.compareAndSet(false, true)) {
                    promise.reject("E_ALLEGION_SEND_PAYLOAD", exception.getMessage(), exception);
                    cleanup();
                }
            }

            private final void cleanup() {
                this.accessDevice = null;
                this.accessPayload = null;
                this.deviceSearchManager = null;
            }
        };
        PlatinumDevice platinumDevice = this.accessDevice;
        Intrinsics.checkNotNull(platinumDevice);
        platinumDevice.setDelegate(deviceAccessibleDelegate);
        try {
            PlatinumDevice platinumDevice2 = this.accessDevice;
            Intrinsics.checkNotNull(platinumDevice2);
            platinumDevice2.connect();
        } catch (MobileAccessException e) {
            INSTANCE.log("sendPayload:connect", "Error : " + e.getMessage());
            if (atomicBoolean.compareAndSet(false, true)) {
                promise.reject(E_ALLEGION_SEND_PAYLOAD, e.getMessage(), e);
            }
            this.accessDevice = null;
            this.accessPayload = null;
            this.deviceSearchManager = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String isLockIdsMatchDevice(String deviceName, String[] lockIdsArray) {
        for (String str : lockIdsArray) {
            if (Intrinsics.areEqual(deviceName, str)) {
                return str;
            }
        }
        return null;
    }

    private final Application getApplicationOrThrow() throws IOException {
        Context applicationContext = getReactApplicationContext().getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            throw new IOException("Application context is not available");
        }
        return (Application) applicationContext;
    }

    private final MobileAccessSDKManagerFactory factory() {
        MobileAccessSDKManagerFactory mobileAccessSDKManagerFactoryFactory = AllegionSdk.factory();
        Intrinsics.checkNotNullExpressionValue(mobileAccessSDKManagerFactoryFactory, "factory(...)");
        return mobileAccessSDKManagerFactoryFactory;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cisa/RNCisaModule$Companion;", "", "<init>", "()V", "NAME", "", RNCisaModule.E_ARG_EMPTY, RNCisaModule.E_ARGS_INVALID, RNCisaModule.E_ALLEGION_INIT, RNCisaModule.E_ALLEGION_AUTHENTICATE, RNCisaModule.E_ALLEGION_FETCH_RIGHTS, RNCisaModule.E_ALLEGION_FETCH_PAYLOADS, RNCisaModule.E_ALLEGION_SEARCH_FOR_DEVICES, RNCisaModule.E_ALLEGION_SEND_PAYLOAD, "PAYLOAD_TYPE_BLE_PLATINUM", "log", "", "category", "message", "dlp-mobile_react-native-cisa_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void log(@NotNull String category, @NotNull String message) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(message, "message");
            Log.d("[RNCisa] [" + category + "]", message);
        }
    }
}
