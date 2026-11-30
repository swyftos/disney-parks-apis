package com.disney.wdpro.digital_key_core.services;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.mobilekeys.api.EndpointSetupConfiguration;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.disney.wdpro.digital_key_core.di.DigitalKeyDaggerWrapper;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyManagerImpl;
import com.disney.wdpro.digital_key_core.domain.models.ResortReservation;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils;
import com.disney.wdpro.digital_key_core.utils.Error;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtilsKt;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.dlog.DLog;
import com.squareup.otto.StickyEventBus;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DigitalKeyService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0010\b\u0016\u0018\u0000 R2\u00020\u0001:\u000bPQRSTUVWXYZB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u0002002\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u00020.J\u0006\u00105\u001a\u000206J\u0006\u00107\u001a\u000206J\u0014\u00108\u001a\u0004\u0018\u00010\f2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\b\u0010;\u001a\u000200H\u0016J\b\u0010<\u001a\u000200H\u0016J\u0006\u0010=\u001a\u000200J\u0006\u0010>\u001a\u000200J\u000e\u0010?\u001a\u0002002\u0006\u0010@\u001a\u00020AJ\u0006\u0010B\u001a\u000200J\u0006\u0010C\u001a\u000200J\u0006\u0010D\u001a\u000200J\u001c\u0010E\u001a\u0002002\b\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u0010F\u001a\u0004\u0018\u00010,J\u0016\u0010G\u001a\u0002002\u0006\u0010@\u001a\u00020A2\u0006\u0010H\u001a\u000203J\u0006\u0010I\u001a\u000200J\"\u0010J\u001a\u00020K2\b\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020KH\u0016J\u0006\u0010N\u001a\u000200J\u000e\u0010O\u001a\u0002002\u0006\u00102\u001a\u000203R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService;", "Landroid/app/Service;", "()V", "bus", "Lcom/squareup/otto/StickyEventBus;", "deviceUtils", "Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;", "getDeviceUtils", "()Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;", "setDeviceUtils", "(Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;)V", "digitalKeyBinder", "Landroid/os/IBinder;", "errorCodeUtils", "Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;", "getErrorCodeUtils", "()Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;", "setErrorCodeUtils", "(Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;)V", "mobileKeys", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "getMobileKeys", "()Lcom/assaabloy/mobilekeys/api/MobileKeys;", "setMobileKeys", "(Lcom/assaabloy/mobilekeys/api/MobileKeys;)V", "newRelicUtils", "Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;", "getNewRelicUtils", "()Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;", "setNewRelicUtils", "(Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;)V", "noLocalKeysException", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "getNoLocalKeysException", "()Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "setNoLocalKeysException", "(Lcom/assaabloy/mobilekeys/api/MobileKeysException;)V", "preferencesUtils", "Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;", "getPreferencesUtils", "()Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;", "setPreferencesUtils", "(Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;)V", "resortReservation", "Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", "state", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManagerImpl$State;", "activateDevice", "", "deleteEndpointAndSetupNewOne", "invitationCode", "", "getState", "hasKeyOnDevice", "", "isEndpointSetupComplete", "onBind", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onDeviceActivated", "onDeviceActivating", "onDeviceActivationError", "error", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "onDeviceNotSupported", "onDeviceRegistered", "onDeviceRegistering", "onInvitationCodeRetrieved", "currentReservation", "onRegistrationError", "errorMessage", "onRequestingInvitationCode", "onStartCommand", "", "flags", "startId", "registerDevice", "setupEndpoint", "ActivationErrorEvent", "BaseEvent", "Companion", "DeviceActivatedEvent", "DeviceActivatingEvent", "DeviceNotSupportedEvent", "DeviceRegisteredEvent", "DeviceRegisteringEvent", "DigitalKeyBinder", "RegistrationErrorEvent", "RequestingInvitationCodeEvent", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class DigitalKeyService extends Service {
    public static final String SERVICE_STICKY_EVENT = "com.disney.wdpro.digital_key_core.services.STICKY_ID";
    private StickyEventBus bus;

    @Inject
    public DeviceUtils deviceUtils;
    private IBinder digitalKeyBinder;

    @Inject
    public ErrorCodeUtils errorCodeUtils;

    @Inject
    public MobileKeys mobileKeys;

    @Inject
    public NewRelicUtils newRelicUtils;
    private MobileKeysException noLocalKeysException;

    @Inject
    public PreferencesUtils preferencesUtils;
    private ResortReservation resortReservation;
    private DigitalKeyManagerImpl.State state = DigitalKeyManagerImpl.State.STATE_NONE;

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceActivatedEvent;", "", "()V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DeviceActivatedEvent {
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceActivatingEvent;", "", "()V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DeviceActivatingEvent {
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceNotSupportedEvent;", "", "()V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DeviceNotSupportedEvent {
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceRegisteredEvent;", "", "()V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DeviceRegisteredEvent {
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceRegisteringEvent;", "", "()V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DeviceRegisteringEvent {
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$RequestingInvitationCodeEvent;", "", "()V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class RequestingInvitationCodeEvent {
    }

    public final DeviceUtils getDeviceUtils() {
        DeviceUtils deviceUtils = this.deviceUtils;
        if (deviceUtils != null) {
            return deviceUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceUtils");
        return null;
    }

    public final void setDeviceUtils(DeviceUtils deviceUtils) {
        Intrinsics.checkNotNullParameter(deviceUtils, "<set-?>");
        this.deviceUtils = deviceUtils;
    }

    public final MobileKeys getMobileKeys() {
        MobileKeys mobileKeys = this.mobileKeys;
        if (mobileKeys != null) {
            return mobileKeys;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobileKeys");
        return null;
    }

    public final void setMobileKeys(MobileKeys mobileKeys) {
        Intrinsics.checkNotNullParameter(mobileKeys, "<set-?>");
        this.mobileKeys = mobileKeys;
    }

    public final PreferencesUtils getPreferencesUtils() {
        PreferencesUtils preferencesUtils = this.preferencesUtils;
        if (preferencesUtils != null) {
            return preferencesUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferencesUtils");
        return null;
    }

    public final void setPreferencesUtils(PreferencesUtils preferencesUtils) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "<set-?>");
        this.preferencesUtils = preferencesUtils;
    }

    public final ErrorCodeUtils getErrorCodeUtils() {
        ErrorCodeUtils errorCodeUtils = this.errorCodeUtils;
        if (errorCodeUtils != null) {
            return errorCodeUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorCodeUtils");
        return null;
    }

    public final void setErrorCodeUtils(ErrorCodeUtils errorCodeUtils) {
        Intrinsics.checkNotNullParameter(errorCodeUtils, "<set-?>");
        this.errorCodeUtils = errorCodeUtils;
    }

    public final NewRelicUtils getNewRelicUtils() {
        NewRelicUtils newRelicUtils = this.newRelicUtils;
        if (newRelicUtils != null) {
            return newRelicUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("newRelicUtils");
        return null;
    }

    public final void setNewRelicUtils(NewRelicUtils newRelicUtils) {
        Intrinsics.checkNotNullParameter(newRelicUtils, "<set-?>");
        this.newRelicUtils = newRelicUtils;
    }

    public final MobileKeysException getNoLocalKeysException() {
        return this.noLocalKeysException;
    }

    public final void setNoLocalKeysException(MobileKeysException mobileKeysException) {
        this.noLocalKeysException = mobileKeysException;
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DigitalKeyBinder;", "Landroid/os/Binder;", "(Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService;)V", "service", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService;", "getService", "()Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public final class DigitalKeyBinder extends Binder {
        public DigitalKeyBinder() {
        }

        /* JADX INFO: renamed from: getService, reason: from getter */
        public final DigitalKeyService getThis$0() {
            return DigitalKeyService.this;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.digitalKeyBinder;
    }

    public final DigitalKeyManagerImpl.State getState() {
        return this.state;
    }

    @Override // android.app.Service
    public void onCreate() {
        DigitalKeyDaggerWrapper.getDigitalKeyComponent().inject(this);
        StickyEventBus stickyEventBus = DigitalKeyDaggerWrapper.getKeyCommonsComponent().getStickyEventBus();
        this.bus = stickyEventBus;
        if (stickyEventBus != null) {
            stickyEventBus.register(this);
        }
        this.digitalKeyBinder = new DigitalKeyBinder();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action;
        if (intent != null && intent.hasExtra(ConstantsKt.EXTRA_RESORT_ITEM)) {
            Serializable serializableExtra = intent.getSerializableExtra(ConstantsKt.EXTRA_RESORT_ITEM);
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.digital_key_core.domain.models.ResortReservation");
            this.resortReservation = (ResortReservation) serializableExtra;
        }
        if (intent == null || (action = intent.getAction()) == null) {
            return 2;
        }
        int iHashCode = action.hashCode();
        if (iHashCode == -747134436) {
            if (!action.equals(ConstantsKt.ACTION_INVITATION)) {
                return 2;
            }
            onInvitationCodeRetrieved(intent.getStringExtra(ConstantsKt.EXTRA_INVITATION_CODE), this.resortReservation);
            return 2;
        }
        if (iHashCode == 598984758) {
            if (!action.equals(ConstantsKt.ACTION_ACTIVATE)) {
                return 2;
            }
            activateDevice();
            return 2;
        }
        if (iHashCode != 1564746214 || !action.equals(ConstantsKt.ACTION_REGISTER)) {
            return 2;
        }
        PreferencesUtils preferencesUtils = getPreferencesUtils();
        ResortReservation resortReservation = this.resortReservation;
        if (preferencesUtils.isUserRegistered(resortReservation != null ? resortReservation.getUserEmail() : null) && isEndpointSetupComplete()) {
            onDeviceRegistered();
            return 2;
        }
        if (getDeviceUtils().isDeviceEligible() && this.state != DigitalKeyManagerImpl.State.STATE_REQUESTING_INVITATION_CODE && this.state != DigitalKeyManagerImpl.State.STATE_REGISTERING) {
            registerDevice();
            return 2;
        }
        onDeviceNotSupported();
        NewRelicUtils newRelicUtils = getNewRelicUtils();
        ResortReservation resortReservation2 = this.resortReservation;
        String userSwid = resortReservation2 != null ? resortReservation2.getUserSwid() : null;
        ResortReservation resortReservation3 = this.resortReservation;
        String reservationNumber = resortReservation3 != null ? resortReservation3.getReservationNumber() : null;
        ResortReservation resortReservation4 = this.resortReservation;
        NewRelicUtils.trackError$default(newRelicUtils, userSwid, reservationNumber, resortReservation4 != null ? resortReservation4.getFacilityId() : null, NewRelicUtils.DEVICE_NOT_SUPPORTED, getErrorCodeUtils().getUnavailableCode(), NewRelicUtils.DEVICE_NOT_SUPPORTED_ERROR, null, getDeviceUtils().getDeviceId(), 64, null);
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.unregister(this);
        }
    }

    public final boolean isEndpointSetupComplete() {
        try {
            return getMobileKeys().isEndpointSetupComplete();
        } catch (MobileKeysException e) {
            DLog.d(e.getErrorCode() + ": " + e.getCauseMessage(), new Object[0]);
            Error error = ErrorCodeUtilsKt.getError(e);
            String causeMessage = e.getCauseMessage();
            if (causeMessage == null) {
                causeMessage = ErrorCodeUtils.UNKNOWN_ERROR;
            }
            onRegistrationError(error, causeMessage);
            return false;
        }
    }

    public final void registerDevice() {
        if (this.state == DigitalKeyManagerImpl.State.STATE_REQUESTING_INVITATION_CODE || this.state == DigitalKeyManagerImpl.State.STATE_REGISTERING) {
            return;
        }
        onRequestingInvitationCode();
    }

    public final void activateDevice() {
        onDeviceActivating();
        getMobileKeys().endpointUpdate(new MobileKeysCallback() { // from class: com.disney.wdpro.digital_key_core.services.DigitalKeyService.activateDevice.1
            @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
            public void handleMobileKeysTransactionCompleted() {
                if (!DigitalKeyService.this.isEndpointSetupComplete()) {
                    DigitalKeyService.this.getPreferencesUtils().removeUserPreferences();
                    DigitalKeyService digitalKeyService = DigitalKeyService.this;
                    digitalKeyService.onDeviceActivationError(digitalKeyService.getErrorCodeUtils().getEndpointSetupError());
                    return;
                }
                if (DigitalKeyService.this.hasKeyOnDevice()) {
                    DigitalKeyService.this.onDeviceActivated();
                    NewRelicUtils newRelicUtils = DigitalKeyService.this.getNewRelicUtils();
                    ResortReservation resortReservation = DigitalKeyService.this.resortReservation;
                    String userSwid = resortReservation != null ? resortReservation.getUserSwid() : null;
                    ResortReservation resortReservation2 = DigitalKeyService.this.resortReservation;
                    String reservationNumber = resortReservation2 != null ? resortReservation2.getReservationNumber() : null;
                    ResortReservation resortReservation3 = DigitalKeyService.this.resortReservation;
                    newRelicUtils.trackDigitalKeyDownloadSuccessEvent(userSwid, reservationNumber, resortReservation3 != null ? resortReservation3.getFacilityId() : null, DigitalKeyService.this.getDeviceUtils().getDeviceId());
                    return;
                }
                NewRelicUtils newRelicUtils2 = DigitalKeyService.this.getNewRelicUtils();
                ResortReservation resortReservation4 = DigitalKeyService.this.resortReservation;
                String userSwid2 = resortReservation4 != null ? resortReservation4.getUserSwid() : null;
                ResortReservation resortReservation5 = DigitalKeyService.this.resortReservation;
                String reservationNumber2 = resortReservation5 != null ? resortReservation5.getReservationNumber() : null;
                ResortReservation resortReservation6 = DigitalKeyService.this.resortReservation;
                String facilityId = resortReservation6 != null ? resortReservation6.getFacilityId() : null;
                String code = DigitalKeyService.this.getErrorCodeUtils().getLocalKeysAbsenceError().getCode();
                MobileKeysException noLocalKeysException = DigitalKeyService.this.getNoLocalKeysException();
                Context applicationContext = DigitalKeyService.this.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                NewRelicUtils.trackError$default(newRelicUtils2, userSwid2, reservationNumber2, facilityId, NewRelicUtils.MISSING_KEYS, code, ErrorCodeUtilsKt.getNoLocalKeysErrorMessage(noLocalKeysException, applicationContext), null, DigitalKeyService.this.getDeviceUtils().getDeviceId(), 64, null);
                DigitalKeyService.this.setNoLocalKeysException(null);
                DigitalKeyService digitalKeyService2 = DigitalKeyService.this;
                digitalKeyService2.onDeviceActivationError(digitalKeyService2.getErrorCodeUtils().getLocalKeysAbsenceError());
            }

            @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
            public void handleMobileKeysTransactionFailed(MobileKeysException p0) {
                NewRelicUtils newRelicUtils = DigitalKeyService.this.getNewRelicUtils();
                ResortReservation resortReservation = DigitalKeyService.this.resortReservation;
                String userSwid = resortReservation != null ? resortReservation.getUserSwid() : null;
                ResortReservation resortReservation2 = DigitalKeyService.this.resortReservation;
                String reservationNumber = resortReservation2 != null ? resortReservation2.getReservationNumber() : null;
                ResortReservation resortReservation3 = DigitalKeyService.this.resortReservation;
                NewRelicUtils.trackError$default(newRelicUtils, userSwid, reservationNumber, resortReservation3 != null ? resortReservation3.getFacilityId() : null, NewRelicUtils.ACTIVATION, ErrorCodeUtilsKt.getError(p0).getCode(), null, null, DigitalKeyService.this.getDeviceUtils().getDeviceId(), 96, null);
                DigitalKeyService.this.onDeviceActivationError(ErrorCodeUtilsKt.getError(p0));
            }
        });
    }

    public final boolean hasKeyOnDevice() {
        try {
            List<MobileKey> listListMobileKeys = getMobileKeys().listMobileKeys();
            return !(listListMobileKeys == null || listListMobileKeys.isEmpty());
        } catch (MobileKeysException e) {
            this.noLocalKeysException = e;
            DLog.d("No keys found on device", new Object[0]);
            return false;
        }
    }

    public final void setupEndpoint(String invitationCode) {
        Intrinsics.checkNotNullParameter(invitationCode, "invitationCode");
        ResortReservation resortReservation = this.resortReservation;
        String userEmail = resortReservation != null ? resortReservation.getUserEmail() : null;
        if (userEmail != null && userEmail.length() != 0) {
            onDeviceRegistering();
            getMobileKeys().endpointSetup(new MobileKeysCallback() { // from class: com.disney.wdpro.digital_key_core.services.DigitalKeyService.setupEndpoint.1
                @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
                public void handleMobileKeysTransactionCompleted() {
                    if (DigitalKeyService.this.isEndpointSetupComplete()) {
                        PreferencesUtils preferencesUtils = DigitalKeyService.this.getPreferencesUtils();
                        ResortReservation resortReservation2 = DigitalKeyService.this.resortReservation;
                        preferencesUtils.saveRegisteredUserEmail(resortReservation2 != null ? resortReservation2.getUserEmail() : null);
                        DigitalKeyService.this.onDeviceRegistered();
                        return;
                    }
                    DigitalKeyService digitalKeyService = DigitalKeyService.this;
                    digitalKeyService.onRegistrationError(digitalKeyService.getErrorCodeUtils().getUnavailableError(), StringsKt.replace$default(ErrorCodeUtils.ERROR_MESSAGE_SETUP_ENDPOINT, ErrorCodeUtils.ENDPOINT, "", false, 4, (Object) null));
                }

                @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
                public void handleMobileKeysTransactionFailed(MobileKeysException p0) {
                    DigitalKeyService digitalKeyService = DigitalKeyService.this;
                    Error error = ErrorCodeUtilsKt.getError(p0);
                    String causeMessage = p0 != null ? p0.getCauseMessage() : null;
                    if (causeMessage == null) {
                        causeMessage = ErrorCodeUtils.MOBILE_KEYS_TRANSACTION_FAIL;
                    }
                    digitalKeyService.onRegistrationError(error, causeMessage);
                }
            }, invitationCode, new EndpointSetupConfiguration.Builder().build());
        } else {
            onRegistrationError(getErrorCodeUtils().getUnavailableError(), StringsKt.replace$default(ErrorCodeUtils.ERROR_MESSAGE_SETUP_ENDPOINT, ErrorCodeUtils.ENDPOINT, "", false, 4, (Object) null));
        }
    }

    public static /* synthetic */ void onInvitationCodeRetrieved$default(DigitalKeyService digitalKeyService, String str, ResortReservation resortReservation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onInvitationCodeRetrieved");
        }
        if ((i & 2) != 0) {
            resortReservation = null;
        }
        digitalKeyService.onInvitationCodeRetrieved(str, resortReservation);
    }

    public final void onInvitationCodeRetrieved(String invitationCode, ResortReservation currentReservation) {
        this.resortReservation = currentReservation;
        if (invitationCode != null) {
            if (isEndpointSetupComplete()) {
                deleteEndpointAndSetupNewOne(invitationCode);
                return;
            } else {
                setupEndpoint(invitationCode);
                return;
            }
        }
        onRegistrationError(getErrorCodeUtils().getUnavailableError(), ErrorCodeUtils.INVITATION_CODE_NOT_RETRIEVED);
    }

    public final void deleteEndpointAndSetupNewOne(final String invitationCode) {
        Intrinsics.checkNotNullParameter(invitationCode, "invitationCode");
        onDeviceRegistering();
        getMobileKeys().unregisterEndpoint(new MobileKeysCallback() { // from class: com.disney.wdpro.digital_key_core.services.DigitalKeyService.deleteEndpointAndSetupNewOne.1
            @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
            public void handleMobileKeysTransactionCompleted() {
                if (DigitalKeyService.this.isEndpointSetupComplete()) {
                    DigitalKeyService digitalKeyService = DigitalKeyService.this;
                    digitalKeyService.onRegistrationError(digitalKeyService.getErrorCodeUtils().getUnavailableError(), ErrorCodeUtils.MOBILE_KEYS_TRANSACTION_UNCOMPLETED);
                } else {
                    DigitalKeyService.this.getPreferencesUtils().removeUserPreferences();
                    DigitalKeyService.this.setupEndpoint(invitationCode);
                }
            }

            @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
            public void handleMobileKeysTransactionFailed(MobileKeysException p0) {
                DigitalKeyService digitalKeyService = DigitalKeyService.this;
                Error error = ErrorCodeUtilsKt.getError(p0);
                String causeMessage = p0 != null ? p0.getCauseMessage() : null;
                if (causeMessage == null) {
                    causeMessage = StringsKt.replace$default(ErrorCodeUtils.ERROR_MESSAGE_SETUP_ENDPOINT, ErrorCodeUtils.ENDPOINT, "NEW ENDPOINT ", false, 4, (Object) null);
                }
                digitalKeyService.onRegistrationError(error, causeMessage);
            }
        });
    }

    public final void onDeviceNotSupported() {
        this.state = DigitalKeyManagerImpl.State.STATE_NOT_SUPPORTED;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceNotSupportedEvent());
        }
        stopSelf();
    }

    public final void onRequestingInvitationCode() {
        this.state = DigitalKeyManagerImpl.State.STATE_REQUESTING_INVITATION_CODE;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new RequestingInvitationCodeEvent());
        }
        stopSelf();
    }

    public final void onDeviceRegistering() {
        this.state = DigitalKeyManagerImpl.State.STATE_REGISTERING;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceRegisteringEvent());
        }
    }

    public final void onDeviceRegistered() {
        this.state = DigitalKeyManagerImpl.State.STATE_REGISTERED;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceRegisteredEvent());
        }
        stopSelf();
    }

    public final void onRegistrationError(Error error, String errorMessage) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.state = DigitalKeyManagerImpl.State.STATE_REGISTRATION_ERROR;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new RegistrationErrorEvent(error));
        }
        NewRelicUtils newRelicUtils = getNewRelicUtils();
        ResortReservation resortReservation = this.resortReservation;
        String userSwid = resortReservation != null ? resortReservation.getUserSwid() : null;
        ResortReservation resortReservation2 = this.resortReservation;
        String reservationNumber = resortReservation2 != null ? resortReservation2.getReservationNumber() : null;
        ResortReservation resortReservation3 = this.resortReservation;
        NewRelicUtils.trackError$default(newRelicUtils, userSwid, reservationNumber, resortReservation3 != null ? resortReservation3.getFacilityId() : null, NewRelicUtils.REGISTRATION, error.getCode(), errorMessage, null, getDeviceUtils().getDeviceId(), 64, null);
        stopSelf();
    }

    public final void onDeviceActivationError(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.state = DigitalKeyManagerImpl.State.STATE_ACTIVATION_ERROR;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new ActivationErrorEvent(error));
        }
        stopSelf();
    }

    public final void onDeviceActivated() {
        getPreferencesUtils().removeActivationNeeded();
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceActivatedEvent());
        }
        stopSelf();
    }

    public final void onDeviceActivating() {
        this.state = DigitalKeyManagerImpl.State.STATE_ACTIVATING;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceActivatingEvent());
        }
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$BaseEvent;", "", "error", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "(Lcom/disney/wdpro/digital_key_core/utils/Error;)V", "getError", "()Lcom/disney/wdpro/digital_key_core/utils/Error;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static class BaseEvent {
        private final Error error;

        public BaseEvent(Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final Error getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$RegistrationErrorEvent;", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$BaseEvent;", "error", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "(Lcom/disney/wdpro/digital_key_core/utils/Error;)V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class RegistrationErrorEvent extends BaseEvent {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegistrationErrorEvent(Error error) {
            super(error);
            Intrinsics.checkNotNullParameter(error, "error");
        }
    }

    /* JADX INFO: compiled from: DigitalKeyService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$ActivationErrorEvent;", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$BaseEvent;", "error", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "(Lcom/disney/wdpro/digital_key_core/utils/Error;)V", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class ActivationErrorEvent extends BaseEvent {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActivationErrorEvent(Error error) {
            super(error);
            Intrinsics.checkNotNullParameter(error, "error");
        }
    }
}
