package com.disney.wdpro.eservices_ui.key.services;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.assaabloy.mobilekeys.api.EndpointSetupConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.disney.wdpro.commons.di.b;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ListUtils;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations;
import com.disney.wdpro.eservices_ui.key.component.ResortKeyComponentProvider;
import com.disney.wdpro.eservices_ui.key.dto.register.DeviceRegistrationResponse;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.ui.activities.BaseUnlockActivity;
import com.disney.wdpro.eservices_ui.key.utils.DeviceUtils;
import com.disney.wdpro.eservices_ui.key.utils.Error;
import com.disney.wdpro.eservices_ui.key.utils.ErrorCodesUtils;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtils;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000 x2\u00020\u0001:\fmnopqrstuvwxB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010M\u001a\u0004\u0018\u0001052\u0006\u0010N\u001a\u00020OH\u0016J\b\u0010P\u001a\u00020QH\u0016J \u0010R\u001a\u00020C2\u0006\u0010N\u001a\u00020O2\u0006\u0010S\u001a\u00020C2\u0006\u0010T\u001a\u00020CH\u0016J\b\u0010U\u001a\u00020QH\u0016J\u0006\u0010V\u001a\u00020QJ\u0006\u0010W\u001a\u00020QJ\u0006\u0010X\u001a\u00020QJ\u0012\u0010Y\u001a\u00020Q2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\u0010\u0010\\\u001a\u00020Q2\b\u0010]\u001a\u0004\u0018\u00010^J\u0010\u0010_\u001a\u00020Q2\b\u0010]\u001a\u0004\u0018\u00010^J\u001e\u0010`\u001a\u001a\u0012\u0004\u0012\u00020K\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020^0a0aJ\u0006\u0010b\u001a\u00020QJ\b\u0010c\u001a\u00020QH\u0002J\u0006\u0010d\u001a\u00020QJ\u0006\u0010e\u001a\u00020QJ\u0006\u0010f\u001a\u00020QJ\u001c\u0010g\u001a\u00020Q2\b\u0010h\u001a\u0004\u0018\u00010i2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010^J\u0010\u0010j\u001a\u00020Q2\b\u0010h\u001a\u0004\u0018\u00010iJ\b\u0010k\u001a\u00020QH\u0002J\b\u0010l\u001a\u00020QH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020C@BX\u0086\u000e¢\u0006\u000e\n\u0000\u0012\u0004\bE\u0010\u0003\u001a\u0004\bF\u0010GR\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010J\u001a\u00020K8F¢\u0006\u0006\u001a\u0004\bJ\u0010L¨\u0006y"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService;", "Landroid/app/Service;", "<init>", "()V", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "getPreferencesUtils", "()Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "setPreferencesUtils", "(Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;)V", "deviceUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/DeviceUtils;", "mobileKeys", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "resortKeyValidations", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyValidations;", "getResortKeyValidations", "()Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyValidations;", "setResortKeyValidations", "(Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyValidations;)V", "errorCodesUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/ErrorCodesUtils;", "getErrorCodesUtils", "()Lcom/disney/wdpro/eservices_ui/key/utils/ErrorCodesUtils;", "setErrorCodesUtils", "(Lcom/disney/wdpro/eservices_ui/key/utils/ErrorCodesUtils;)V", "commonAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;", "getCommonAnalyticsUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;", "setCommonAnalyticsUtils", "(Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;)V", "commonNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "getCommonNewRelicUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "setCommonNewRelicUtils", "(Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;)V", "keyAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "getKeyAnalyticsUtils", "()Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "setKeyAnalyticsUtils", "(Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;)V", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "digitalKeyBinder", "Landroid/os/IBinder;", "bus", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "setBus", "(Lcom/squareup/otto/StickyEventBus;)V", "resortItem", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "getResortItem", "()Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "setResortItem", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;)V", "value", "", "state", "getState$annotations", "getState", "()I", "noLocalKeysException", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "isEndpointSetupComplete", "", "()Z", "onBind", "intent", "Landroid/content/Intent;", "onCreate", "", "onStartCommand", "flags", "startId", "onDestroy", "activateDevice", "registerDevice", "removeKeys", "onInvitationCodeRetrieved", "event", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$InvitationCodeRetrievedEvent;", "deleteEndpointAndSetupNewOne", "invitationCode", "", "setupEndpoint", "hasKeyOnDevice", "Lkotlin/Pair;", "onCheckRegistrationStatus", "onDeviceNotSupported", "onRequestingInvitationCode", "onDeviceRegistering", "onDeviceRegistered", "onRegistrationError", "error", "Lcom/disney/wdpro/eservices_ui/key/utils/Error;", "onDeviceActivationError", "onDeviceActivated", "onDeviceActivating", "DigitalKeyBinder", "BaseEvent", "DeviceNotSupportedEvent", "DeviceRegisteringEvent", "DeviceRegisteredEvent", "RegistrationErrorEvent", "ActivationErrorEvent", "DeviceActivatingEvent", "DeviceActivatedEvent", "RequestingInvitationCodeEvent", "CheckRegistrationStatusEvent", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DigitalKeyService extends Service {

    @NotNull
    public static final String ACTION_ACTIVATE = "com.disney.wdpro.eservices_ui.key.action.ACTIVATE";

    @NotNull
    public static final String ACTION_REGISTER = "com.disney.wdpro.eservices_ui.key.action.REGISTER";

    @NotNull
    public static final String ACTION_REMOVE_KEYS = "com.disney.wdpro.eservices_ui.key.action.REMOVE_KEYS";

    @NotNull
    public static final String SERVICE_STICKY_EVENT = "com.disney.wdpro.eservices.key.service.STICKY_ID";

    @Nullable
    private StickyEventBus bus;

    @Inject
    public CommonAnalyticsUtils commonAnalyticsUtils;

    @Inject
    public CommonNewRelicUtils commonNewRelicUtils;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    @JvmField
    @Nullable
    public DeviceUtils deviceUtils;

    @Nullable
    private IBinder digitalKeyBinder;

    @Inject
    public ErrorCodesUtils errorCodesUtils;

    @Inject
    public KeyAnalyticsUtils keyAnalyticsUtils;

    @Inject
    @JvmField
    @Nullable
    public MobileKeys mobileKeys;

    @Nullable
    private MobileKeysException noLocalKeysException;

    @Inject
    public PreferencesUtils preferencesUtils;

    @Inject
    @JvmField
    @Nullable
    public ProfileUserInfoManager profileUserInfoManager;

    @Nullable
    private DisneyResortItem resortItem;

    @Inject
    public ResortKeyValidations resortKeyValidations;
    private int state;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$ActivationErrorEvent;", "Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$BaseEvent;", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ActivationErrorEvent extends BaseEvent {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$BaseEvent;", "", "<init>", "()V", "error", "Lcom/disney/wdpro/eservices_ui/key/utils/Error;", "getError", "()Lcom/disney/wdpro/eservices_ui/key/utils/Error;", "setError", "(Lcom/disney/wdpro/eservices_ui/key/utils/Error;)V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class BaseEvent {

        @Nullable
        private Error error;

        @Nullable
        public final Error getError() {
            return this.error;
        }

        public final void setError(@Nullable Error error) {
            this.error = error;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$CheckRegistrationStatusEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckRegistrationStatusEvent {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$DeviceActivatedEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceActivatedEvent {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$DeviceActivatingEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceActivatingEvent {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$DeviceNotSupportedEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceNotSupportedEvent {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$DeviceRegisteredEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceRegisteredEvent {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$DeviceRegisteringEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceRegisteringEvent {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$DigitalKeyBinder;", "Landroid/os/Binder;", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService;)V", "service", "Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService;", "getService", "()Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DigitalKeyBinder extends Binder {
        public DigitalKeyBinder() {
        }

        @NotNull
        /* JADX INFO: renamed from: getService, reason: from getter */
        public final DigitalKeyService getThis$0() {
            return DigitalKeyService.this;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$RegistrationErrorEvent;", "Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$BaseEvent;", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RegistrationErrorEvent extends BaseEvent {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/services/DigitalKeyService$RequestingInvitationCodeEvent;", "", "<init>", "()V", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RequestingInvitationCodeEvent {
    }

    public static /* synthetic */ void getState$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String hasKeyOnDevice$lambda$0(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        MatchGroup matchGroup = matchResult.getGroups().get(1);
        if (matchGroup != null) {
            return matchGroup.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDeviceActivated() {
        getPreferencesUtils().removeActivationNeeded();
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceActivatedEvent());
        }
        stopSelf();
    }

    private final void onDeviceActivating() {
        this.state = 5;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceActivatingEvent());
        }
    }

    private final void onDeviceNotSupported() {
        this.state = 2;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceNotSupportedEvent());
        }
        stopSelf();
    }

    public static /* synthetic */ void onRegistrationError$default(DigitalKeyService digitalKeyService, Error error, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRegistrationError");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        digitalKeyService.onRegistrationError(error, str);
    }

    public final void activateDevice() {
        onDeviceActivating();
        MobileKeys mobileKeys = this.mobileKeys;
        if (mobileKeys != null) {
            mobileKeys.endpointUpdate(new MobileKeysCallback() { // from class: com.disney.wdpro.eservices_ui.key.services.DigitalKeyService.activateDevice.1
                public void handleMobileKeysTransactionCompleted() {
                    if (!DigitalKeyService.this.isEndpointSetupComplete()) {
                        DigitalKeyService.this.getPreferencesUtils().removeUserPreferences();
                        DigitalKeyService digitalKeyService = DigitalKeyService.this;
                        digitalKeyService.onDeviceActivationError(digitalKeyService.getErrorCodesUtils().getEndpointSetupError());
                        return;
                    }
                    Pair<Boolean, Pair<String, String>> pairHasKeyOnDevice = DigitalKeyService.this.hasKeyOnDevice();
                    if (((Boolean) pairHasKeyOnDevice.getFirst()).booleanValue()) {
                        DigitalKeyService.this.onDeviceActivated();
                        CommonNewRelicUtils commonNewRelicUtils = DigitalKeyService.this.getCommonNewRelicUtils();
                        DisneyResortItem resortItem = DigitalKeyService.this.getResortItem();
                        DeviceUtils deviceUtils = DigitalKeyService.this.deviceUtils;
                        commonNewRelicUtils.trackDigitalKeyDownloadSuccessEvent(resortItem, deviceUtils != null ? deviceUtils.getDeviceId() : null, (Pair) pairHasKeyOnDevice.getSecond());
                        return;
                    }
                    String string = DigitalKeyService.this.getApplicationContext().getString(R.string.dk_error_message);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (DigitalKeyService.this.noLocalKeysException != null) {
                        DigitalKeyService digitalKeyService2 = DigitalKeyService.this;
                        Context applicationContext = digitalKeyService2.getApplicationContext();
                        int i = R.string.dk_error_message_additional_info;
                        MobileKeysException mobileKeysException = digitalKeyService2.noLocalKeysException;
                        Intrinsics.checkNotNull(mobileKeysException);
                        String strName = mobileKeysException.getErrorCode().name();
                        MobileKeysException mobileKeysException2 = digitalKeyService2.noLocalKeysException;
                        Intrinsics.checkNotNull(mobileKeysException2);
                        string = applicationContext.getString(i, strName, mobileKeysException2.getCauseMessage());
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    String str = string;
                    Error localKeysAbsenceError = DigitalKeyService.this.getErrorCodesUtils().getLocalKeysAbsenceError();
                    CommonNewRelicUtils commonNewRelicUtils2 = DigitalKeyService.this.getCommonNewRelicUtils();
                    DisneyResortItem resortItem2 = DigitalKeyService.this.getResortItem();
                    String code = localKeysAbsenceError.getCode();
                    DeviceUtils deviceUtils2 = DigitalKeyService.this.deviceUtils;
                    CommonNewRelicUtils.trackError$default(commonNewRelicUtils2, resortItem2, "MISSING_KEYS", code, str, (String) null, deviceUtils2 != null ? deviceUtils2.getDeviceId() : null, false, (String) null, (Throwable) null, (String) null, (String) null, 1792, (Object) null);
                    DigitalKeyService.this.noLocalKeysException = null;
                    DigitalKeyService.this.onDeviceActivationError(localKeysAbsenceError);
                }

                public void handleMobileKeysTransactionFailed(MobileKeysException exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    Error assaAbloyError = DigitalKeyService.this.getErrorCodesUtils().getAssaAbloyError(exception.getErrorCode());
                    DigitalKeyService digitalKeyService = DigitalKeyService.this;
                    CommonNewRelicUtils commonNewRelicUtils = digitalKeyService.getCommonNewRelicUtils();
                    DisneyResortItem resortItem = digitalKeyService.getResortItem();
                    String code = assaAbloyError.getCode();
                    DeviceUtils deviceUtils = digitalKeyService.deviceUtils;
                    CommonNewRelicUtils.trackError$default(commonNewRelicUtils, resortItem, "ACTIVATION", code, (String) null, (String) null, deviceUtils != null ? deviceUtils.getDeviceId() : null, false, (String) null, exception, (String) null, (String) null, 1536, (Object) null);
                    digitalKeyService.onDeviceActivationError(assaAbloyError);
                }
            });
        }
    }

    public final void deleteEndpointAndSetupNewOne(@Nullable final String invitationCode) {
        onDeviceRegistering();
        MobileKeys mobileKeys = this.mobileKeys;
        if (mobileKeys != null) {
            mobileKeys.unregisterEndpoint(new MobileKeysCallback() { // from class: com.disney.wdpro.eservices_ui.key.services.DigitalKeyService.deleteEndpointAndSetupNewOne.1
                public void handleMobileKeysTransactionCompleted() {
                    if (DigitalKeyService.this.isEndpointSetupComplete()) {
                        DigitalKeyService digitalKeyService = DigitalKeyService.this;
                        digitalKeyService.onRegistrationError(new Error(digitalKeyService.getErrorCodesUtils().getUnavailableCode().getCode(), true, ErrorCodesUtils.ERROR_LOG_C_0_ENDPOINT_SETUP, (Throwable) null, 8, (DefaultConstructorMarker) null), invitationCode);
                    } else {
                        DigitalKeyService.this.getPreferencesUtils().removeUserPreferences();
                        DigitalKeyService.this.setupEndpoint(invitationCode);
                    }
                }

                public void handleMobileKeysTransactionFailed(MobileKeysException exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    DigitalKeyService digitalKeyService = DigitalKeyService.this;
                    digitalKeyService.onRegistrationError(digitalKeyService.getErrorCodesUtils().getAssaAbloyError(exception.getErrorCode()), invitationCode);
                }
            });
        }
    }

    @Nullable
    public final StickyEventBus getBus() {
        return this.bus;
    }

    @NotNull
    public final CommonAnalyticsUtils getCommonAnalyticsUtils() {
        CommonAnalyticsUtils commonAnalyticsUtils = this.commonAnalyticsUtils;
        if (commonAnalyticsUtils != null) {
            return commonAnalyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonAnalyticsUtils");
        return null;
    }

    @NotNull
    public final CommonNewRelicUtils getCommonNewRelicUtils() {
        CommonNewRelicUtils commonNewRelicUtils = this.commonNewRelicUtils;
        if (commonNewRelicUtils != null) {
            return commonNewRelicUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonNewRelicUtils");
        return null;
    }

    @NotNull
    public final DateTimeUtils getDateTimeUtils() {
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        if (dateTimeUtils != null) {
            return dateTimeUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    @NotNull
    public final ErrorCodesUtils getErrorCodesUtils() {
        ErrorCodesUtils errorCodesUtils = this.errorCodesUtils;
        if (errorCodesUtils != null) {
            return errorCodesUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorCodesUtils");
        return null;
    }

    @NotNull
    public final KeyAnalyticsUtils getKeyAnalyticsUtils() {
        KeyAnalyticsUtils keyAnalyticsUtils = this.keyAnalyticsUtils;
        if (keyAnalyticsUtils != null) {
            return keyAnalyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyAnalyticsUtils");
        return null;
    }

    @NotNull
    public final PreferencesUtils getPreferencesUtils() {
        PreferencesUtils preferencesUtils = this.preferencesUtils;
        if (preferencesUtils != null) {
            return preferencesUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferencesUtils");
        return null;
    }

    @Nullable
    public final DisneyResortItem getResortItem() {
        return this.resortItem;
    }

    @NotNull
    public final ResortKeyValidations getResortKeyValidations() {
        ResortKeyValidations resortKeyValidations = this.resortKeyValidations;
        if (resortKeyValidations != null) {
            return resortKeyValidations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resortKeyValidations");
        return null;
    }

    public final int getState() {
        return this.state;
    }

    @NotNull
    public final Pair<Boolean, Pair<String, String>> hasKeyOnDevice() {
        try {
            MobileKeys mobileKeys = this.mobileKeys;
            List listListMobileKeys = mobileKeys != null ? mobileKeys.listMobileKeys() : null;
            Regex regex = new Regex("\\[(?:externalId|label)=([^]]+)\\]");
            String string = listListMobileKeys != null ? listListMobileKeys.toString() : null;
            Intrinsics.checkNotNull(string);
            List list = SequencesKt.toList(SequencesKt.filterNotNull(SequencesKt.map(Regex.findAll$default(regex, string, 0, 2, (Object) null), new Function1() { // from class: com.disney.wdpro.eservices_ui.key.services.a
                public final Object invoke(Object obj) {
                    return DigitalKeyService.hasKeyOnDevice$lambda$0((MatchResult) obj);
                }
            })));
            return (list.isEmpty() || list.size() != 2) ? new Pair<>(Boolean.valueOf(!ListUtils.isEmpty(listListMobileKeys)), new Pair("-", "-")) : new Pair<>(Boolean.valueOf(!ListUtils.isEmpty(listListMobileKeys)), new Pair(list.get(0), list.get(1)));
        } catch (MobileKeysException e) {
            this.noLocalKeysException = e;
            return new Pair<>(Boolean.FALSE, new Pair("-", "-"));
        }
    }

    public final boolean isEndpointSetupComplete() {
        try {
            MobileKeys mobileKeys = this.mobileKeys;
            Intrinsics.checkNotNull(mobileKeys);
            return mobileKeys.isEndpointSetupComplete();
        } catch (MobileKeysException e) {
            MobileKeysApiErrorCode errorCode = e.getErrorCode();
            e.getCauseMessage();
            Objects.toString(errorCode);
            onRegistrationError$default(this, getErrorCodesUtils().getAssaAbloyError(e.getErrorCode()), null, 2, null);
            return false;
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.digitalKeyBinder;
    }

    public final void onCheckRegistrationStatus() {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new CheckRegistrationStatusEvent());
        }
        stopSelf();
    }

    @Override // android.app.Service
    public void onCreate() {
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.key.component.ResortKeyComponentProvider");
        ((ResortKeyComponentProvider) applicationContext).getResortKeyComponent().inject(this);
        b applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        StickyEventBus stickyEventBus = applicationContext2.A().getStickyEventBus();
        this.bus = stickyEventBus;
        if (stickyEventBus != null) {
            stickyEventBus.register(this);
        }
        this.digitalKeyBinder = new DigitalKeyBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.unregister(this);
        }
    }

    public final void onDeviceActivationError(@Nullable Error error) {
        this.state = 8;
        ActivationErrorEvent activationErrorEvent = new ActivationErrorEvent();
        activationErrorEvent.setError(error);
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(activationErrorEvent);
        }
        stopSelf();
    }

    public final void onDeviceRegistered() {
        this.state = 4;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceRegisteredEvent());
        }
        stopSelf();
    }

    public final void onDeviceRegistering() {
        this.state = 3;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new DeviceRegisteringEvent());
        }
    }

    @Subscribe
    public final void onInvitationCodeRetrieved(@Nullable ResortKeyManager.InvitationCodeRetrievedEvent event) {
        String invitationCode;
        DeviceRegistrationResponse deviceRegistrationResponse = event != null ? (DeviceRegistrationResponse) event.getPayload() : null;
        if (deviceRegistrationResponse == null || (invitationCode = deviceRegistrationResponse.getInvitationCode()) == null || invitationCode.length() == 0) {
            onRegistrationError(getErrorCodesUtils().getErrorCode(event != null ? event.getThrowable() : null, ErrorCodesUtils.ERROR_LOG_C_0_NO_DATA), null);
        } else if (isEndpointSetupComplete()) {
            deleteEndpointAndSetupNewOne(deviceRegistrationResponse.getInvitationCode());
        } else {
            setupEndpoint(deviceRegistrationResponse.getInvitationCode());
        }
    }

    public final void onRegistrationError(@Nullable Error error, @Nullable String invitationCode) {
        this.state = 7;
        RegistrationErrorEvent registrationErrorEvent = new RegistrationErrorEvent();
        registrationErrorEvent.setError(error);
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(registrationErrorEvent);
        }
        CommonNewRelicUtils commonNewRelicUtils = getCommonNewRelicUtils();
        DisneyResortItem disneyResortItem = this.resortItem;
        String code = error != null ? error.getCode() : null;
        String logMessageText = error != null ? error.getLogMessageText() : null;
        DeviceUtils deviceUtils = this.deviceUtils;
        CommonNewRelicUtils.trackError$default(commonNewRelicUtils, disneyResortItem, "REGISTRATION", code, logMessageText, (String) null, deviceUtils != null ? deviceUtils.getDeviceId() : null, false, invitationCode, error != null ? error.getException() : null, (String) null, (String) null, 1536, (Object) null);
        stopSelf();
    }

    public final void onRequestingInvitationCode() {
        this.state = 14;
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            stickyEventBus.post(new RequestingInvitationCodeEvent());
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@NotNull Intent intent, int flags, int startId) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.hasExtra(BaseUnlockActivity.EXTRA_RESORT_ITEM)) {
            DisneyResortItem serializableExtra = intent.getSerializableExtra(BaseUnlockActivity.EXTRA_RESORT_ITEM);
            this.resortItem = serializableExtra instanceof DisneyResortItem ? serializableExtra : null;
        }
        String action = intent.getAction();
        if (action == null) {
            return 2;
        }
        int iHashCode = action.hashCode();
        if (iHashCode == 600930393) {
            if (!action.equals(ACTION_ACTIVATE)) {
                return 2;
            }
            activateDevice();
            return 2;
        }
        if (iHashCode != 1566691849) {
            if (iHashCode != 1776349097 || !action.equals(ACTION_REMOVE_KEYS)) {
                return 2;
            }
            removeKeys();
            return 2;
        }
        if (!action.equals(ACTION_REGISTER)) {
            return 2;
        }
        PreferencesUtils preferencesUtils = getPreferencesUtils();
        ProfileUserInfoManager profileUserInfoManager = this.profileUserInfoManager;
        if (preferencesUtils.isUserRegistered(profileUserInfoManager != null ? profileUserInfoManager.getEmail() : null) && isEndpointSetupComplete()) {
            onDeviceRegistered();
            return 2;
        }
        DeviceUtils deviceUtils = this.deviceUtils;
        Boolean boolValueOf = deviceUtils != null ? Boolean.valueOf(deviceUtils.isDeviceEligible()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            registerDevice();
            return 2;
        }
        onDeviceNotSupported();
        return 2;
    }

    public final void registerDevice() {
        DisneyResortItem disneyResortItem = this.resortItem;
        if (disneyResortItem != null) {
            getKeyAnalyticsUtils().trackStateRegisteringDeviceOnBackground(disneyResortItem.getName(), getDateTimeUtils().calculateBookingWindow(disneyResortItem.getStartDateTime()));
        }
        onRequestingInvitationCode();
        getResortKeyValidations().retrieveInvitationCode();
    }

    public final void removeKeys() {
        MobileKeys mobileKeys = this.mobileKeys;
        if (mobileKeys != null) {
            mobileKeys.endpointUpdate(new MobileKeysCallback() { // from class: com.disney.wdpro.eservices_ui.key.services.DigitalKeyService.removeKeys.1
                public void handleMobileKeysTransactionCompleted() {
                    DigitalKeyService.this.onCheckRegistrationStatus();
                }

                public void handleMobileKeysTransactionFailed(MobileKeysException exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    Error assaAbloyError = DigitalKeyService.this.getErrorCodesUtils().getAssaAbloyError(exception.getErrorCode());
                    DigitalKeyService digitalKeyService = DigitalKeyService.this;
                    CommonNewRelicUtils commonNewRelicUtils = digitalKeyService.getCommonNewRelicUtils();
                    DisneyResortItem resortItem = digitalKeyService.getResortItem();
                    String code = assaAbloyError.getCode();
                    DeviceUtils deviceUtils = digitalKeyService.deviceUtils;
                    CommonNewRelicUtils.trackError$default(commonNewRelicUtils, resortItem, "ACTIVATION", code, (String) null, (String) null, deviceUtils != null ? deviceUtils.getDeviceId() : null, false, (String) null, exception, (String) null, (String) null, 1536, (Object) null);
                    digitalKeyService.onCheckRegistrationStatus();
                }
            });
        }
    }

    public final void setBus(@Nullable StickyEventBus stickyEventBus) {
        this.bus = stickyEventBus;
    }

    public final void setCommonAnalyticsUtils(@NotNull CommonAnalyticsUtils commonAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(commonAnalyticsUtils, "<set-?>");
        this.commonAnalyticsUtils = commonAnalyticsUtils;
    }

    public final void setCommonNewRelicUtils(@NotNull CommonNewRelicUtils commonNewRelicUtils) {
        Intrinsics.checkNotNullParameter(commonNewRelicUtils, "<set-?>");
        this.commonNewRelicUtils = commonNewRelicUtils;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setErrorCodesUtils(@NotNull ErrorCodesUtils errorCodesUtils) {
        Intrinsics.checkNotNullParameter(errorCodesUtils, "<set-?>");
        this.errorCodesUtils = errorCodesUtils;
    }

    public final void setKeyAnalyticsUtils(@NotNull KeyAnalyticsUtils keyAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(keyAnalyticsUtils, "<set-?>");
        this.keyAnalyticsUtils = keyAnalyticsUtils;
    }

    public final void setPreferencesUtils(@NotNull PreferencesUtils preferencesUtils) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "<set-?>");
        this.preferencesUtils = preferencesUtils;
    }

    public final void setResortItem(@Nullable DisneyResortItem disneyResortItem) {
        this.resortItem = disneyResortItem;
    }

    public final void setResortKeyValidations(@NotNull ResortKeyValidations resortKeyValidations) {
        Intrinsics.checkNotNullParameter(resortKeyValidations, "<set-?>");
        this.resortKeyValidations = resortKeyValidations;
    }

    public final void setupEndpoint(@Nullable final String invitationCode) {
        String str;
        ProfileUserInfoManager profileUserInfoManager = this.profileUserInfoManager;
        String email = profileUserInfoManager != null ? profileUserInfoManager.getEmail() : null;
        if (email != null && email.length() != 0) {
            onDeviceRegistering();
            MobileKeys mobileKeys = this.mobileKeys;
            if (mobileKeys != null) {
                mobileKeys.endpointSetup(new MobileKeysCallback() { // from class: com.disney.wdpro.eservices_ui.key.services.DigitalKeyService.setupEndpoint.1
                    public void handleMobileKeysTransactionCompleted() {
                        if (!DigitalKeyService.this.isEndpointSetupComplete()) {
                            DigitalKeyService digitalKeyService = DigitalKeyService.this;
                            digitalKeyService.onRegistrationError(new Error(digitalKeyService.getErrorCodesUtils().getUnavailableCode().getCode(), true, ErrorCodesUtils.ERROR_LOG_C_0_ENDPOINT_SETUP, (Throwable) null, 8, (DefaultConstructorMarker) null), invitationCode);
                        } else {
                            PreferencesUtils preferencesUtils = DigitalKeyService.this.getPreferencesUtils();
                            ProfileUserInfoManager profileUserInfoManager2 = DigitalKeyService.this.profileUserInfoManager;
                            preferencesUtils.saveRegisteredUserEmail(profileUserInfoManager2 != null ? profileUserInfoManager2.getEmail() : null);
                            DigitalKeyService.this.onDeviceRegistered();
                        }
                    }

                    public void handleMobileKeysTransactionFailed(MobileKeysException e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        DigitalKeyService digitalKeyService = DigitalKeyService.this;
                        digitalKeyService.onRegistrationError(digitalKeyService.getErrorCodesUtils().getAssaAbloyError(e.getErrorCode()), invitationCode);
                    }
                }, invitationCode, new EndpointSetupConfiguration.Builder().build());
                return;
            }
            return;
        }
        String code = getErrorCodesUtils().getUnavailableCode().getCode();
        ProfileUserInfoManager profileUserInfoManager2 = this.profileUserInfoManager;
        String email2 = profileUserInfoManager2 != null ? profileUserInfoManager2.getEmail() : null;
        if (email2 == null || email2.length() == 0) {
            str = ErrorCodesUtils.ERROR_LOG_C_0_NO_DATA;
        } else {
            ProfileUserInfoManager profileUserInfoManager3 = this.profileUserInfoManager;
            String xid = profileUserInfoManager3 != null ? profileUserInfoManager3.getXid() : null;
            if (xid == null || xid.length() == 0) {
                str = ErrorCodesUtils.ERROR_LOG_C_0_CANT_LOAD_USER;
            } else {
                ProfileUserInfoManager profileUserInfoManager4 = this.profileUserInfoManager;
                str = profileUserInfoManager4 != null ? Intrinsics.areEqual(profileUserInfoManager4.isGuestPartOfParty(this.resortItem), Boolean.FALSE) : false ? ErrorCodesUtils.ERROR_LOG_C_0_NOT_IN_TRAVEL_PARTY : "";
            }
        }
        onRegistrationError(new Error(code, false, str, (Throwable) null, 8, (DefaultConstructorMarker) null), invitationCode);
    }
}
