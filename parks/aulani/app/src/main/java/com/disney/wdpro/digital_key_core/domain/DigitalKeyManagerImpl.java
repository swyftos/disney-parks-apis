package com.disney.wdpro.digital_key_core.domain;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.wdpr_digital_key_plugin.utils.MethodChannelConstants;
import com.disney.wdpro.digital_key_core.domain.models.DeviceActivationInfo;
import com.disney.wdpro.digital_key_core.domain.models.DeviceRegistrationInfo;
import com.disney.wdpro.digital_key_core.domain.models.DeviceStatusResponse;
import com.disney.wdpro.digital_key_core.domain.models.ResortReservation;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivatingState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivationHardStopState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivationStatusPendingState;
import com.disney.wdpro.digital_key_core.domain.states.activation.DeactivatedDeviceState;
import com.disney.wdpro.digital_key_core.domain.states.activation.NonDTRState;
import com.disney.wdpro.digital_key_core.domain.states.activation.OptInState;
import com.disney.wdpro.digital_key_core.domain.states.activation.RetryActivationState;
import com.disney.wdpro.digital_key_core.domain.states.common.BluetoothOffInactiveState;
import com.disney.wdpro.digital_key_core.domain.states.common.LoadingInactiveState;
import com.disney.wdpro.digital_key_core.domain.states.common.LocationPermissionNotGrantedState;
import com.disney.wdpro.digital_key_core.domain.states.registration.DeviceNotSupportedState;
import com.disney.wdpro.digital_key_core.domain.states.registration.InvalidReservationState;
import com.disney.wdpro.digital_key_core.domain.states.registration.InvitationCodePendingState;
import com.disney.wdpro.digital_key_core.domain.states.registration.PostRegistrationState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RegisteringState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RegistrationHardStopState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RetryRegistrationState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.AtWrongDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.DeadBoltDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopDeadBoltState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopUnlockState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopWrongDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.RetryUnlockState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.RoomReadyState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.UnlockSuccessState;
import com.disney.wdpro.digital_key_core.services.DigitalKeyService;
import com.disney.wdpro.digital_key_core.utils.ByteArrayHelper;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.disney.wdpro.digital_key_core.utils.DateTimeUtils;
import com.disney.wdpro.digital_key_core.utils.DeadboltDoorError;
import com.disney.wdpro.digital_key_core.utils.DeviceUtils;
import com.disney.wdpro.digital_key_core.utils.Error;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtilsKt;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.digital_key_core.utils.ServiceUtils;
import com.disney.wdpro.digital_key_core.utils.SilentPushUtils;
import com.disney.wdpro.digital_key_core.utils.WrongDoorError;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.sticky.StickyEventListener;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DigitalKeyManagerImpl.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\u0018\u0000 í\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004í\u0001î\u0001B\u007f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"¢\u0006\u0002\u0010#J\u0016\u0010P\u001a\u00020Q2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020T0SH\u0002J\b\u0010U\u001a\u00020QH\u0016J\u0006\u0010V\u001a\u00020QJ\u000e\u0010W\u001a\u00020Q2\u0006\u0010X\u001a\u00020YJ\u0006\u0010Z\u001a\u00020QJ\u0006\u0010[\u001a\u00020QJ\b\u0010\\\u001a\u00020QH\u0002J\u0006\u0010]\u001a\u00020QJ\u0006\u0010^\u001a\u00020QJ\u0006\u0010_\u001a\u00020QJ\u0006\u0010`\u001a\u00020QJ\u0006\u0010a\u001a\u00020QJ\u0006\u0010b\u001a\u00020QJ\u0012\u0010c\u001a\u00020Q2\b\u0010d\u001a\u0004\u0018\u00010JH\u0016J\b\u0010e\u001a\u00020QH\u0016J\u0016\u0010f\u001a\u00020Q2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020T0SH\u0002J\b\u0010g\u001a\u00020hH\u0002J\u0010\u0010i\u001a\u00020'2\u0006\u0010j\u001a\u00020kH\u0002J\u0010\u0010l\u001a\u00020'2\u0006\u0010j\u001a\u00020kH\u0002J\u0006\u0010m\u001a\u00020YJ\u0016\u0010n\u001a\u00020Y2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010o\u001a\u00020JJ\f\u0010p\u001a\b\u0012\u0004\u0012\u00020T0SJ\u0006\u0010q\u001a\u00020YJ\u000e\u0010r\u001a\b\u0012\u0004\u0012\u00020H0sH\u0016J\b\u0010t\u001a\u00020JH\u0016J\u0006\u0010u\u001a\u00020vJ\u0006\u0010w\u001a\u00020QJ\u0010\u0010x\u001a\u00020'2\u0006\u0010j\u001a\u00020kH\u0002J\u0006\u0010y\u001a\u00020'J\u0010\u0010z\u001a\u00020'2\u0006\u0010j\u001a\u00020kH\u0002J\u0006\u0010{\u001a\u00020'J\u0006\u0010|\u001a\u00020'J\u0006\u0010}\u001a\u00020'J\u0006\u0010~\u001a\u00020QJ\b\u0010\u007f\u001a\u00020QH\u0002J\u0012\u0010\u0080\u0001\u001a\u00020Q2\u0007\u0010\u0081\u0001\u001a\u00020JH\u0016J\u0007\u0010\u0082\u0001\u001a\u00020'J\u0007\u0010\u0083\u0001\u001a\u00020'J\t\u0010\u0084\u0001\u001a\u00020'H\u0016J\u0014\u0010\u0085\u0001\u001a\u00020'2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010JH\u0002J\u0007\u0010\u0087\u0001\u001a\u00020'J\u0007\u0010\u0088\u0001\u001a\u00020'J\u0007\u0010\u0089\u0001\u001a\u00020'J\t\u0010\u008a\u0001\u001a\u00020'H\u0002J\u0010\u0010\u008b\u0001\u001a\u00020'2\u0007\u0010\u008c\u0001\u001a\u00020)J\u0007\u0010\u008d\u0001\u001a\u00020'J\u0007\u0010\u008e\u0001\u001a\u00020'J\u0013\u0010\u008f\u0001\u001a\u00020'2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001J\u0007\u0010\u0092\u0001\u001a\u00020QJ\u0011\u0010\u0093\u0001\u001a\u00020Q2\b\u00100\u001a\u0004\u0018\u000101J\u0007\u0010\u0094\u0001\u001a\u00020QJ\u0013\u0010\u0095\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0007J\t\u0010\u0098\u0001\u001a\u00020QH\u0016J\t\u0010\u0099\u0001\u001a\u00020QH\u0016J\t\u0010\u009a\u0001\u001a\u00020QH\u0016J\u0013\u0010\u009b\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030\u009c\u0001H\u0007J\u0013\u0010\u009d\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030\u009e\u0001H\u0007J\t\u0010\u009f\u0001\u001a\u00020QH\u0016J\u0013\u0010 \u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030¡\u0001H\u0007J\u0013\u0010¢\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030£\u0001H\u0007J\u0011\u0010¤\u0001\u001a\u00020Q2\u0006\u00100\u001a\u000201H\u0016J\u0013\u0010¥\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030¦\u0001H\u0007J\u0013\u0010§\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030¨\u0001H\u0007J\u0013\u0010©\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030ª\u0001H\u0007J\u0011\u0010«\u0001\u001a\u00020Q2\u0006\u00100\u001a\u000201H\u0016J\t\u0010¬\u0001\u001a\u00020QH\u0016J\t\u0010\u00ad\u0001\u001a\u00020QH\u0016J\t\u0010®\u0001\u001a\u00020QH\u0016J\t\u0010¯\u0001\u001a\u00020QH\u0016J!\u0010°\u0001\u001a\u00020Q2\n\u0010±\u0001\u001a\u0005\u0018\u00010²\u00012\n\u0010³\u0001\u001a\u0005\u0018\u00010´\u0001H\u0016J-\u0010µ\u0001\u001a\u00020Q2\n\u0010±\u0001\u001a\u0005\u0018\u00010²\u00012\n\u0010¶\u0001\u001a\u0005\u0018\u00010·\u00012\n\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0016J!\u0010º\u0001\u001a\u00020Q2\n\u0010»\u0001\u001a\u0005\u0018\u00010²\u00012\n\u0010¼\u0001\u001a\u0005\u0018\u00010·\u0001H\u0016J\u0013\u0010½\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030¾\u0001H\u0007J\t\u0010¿\u0001\u001a\u00020QH\u0016J\u0013\u0010À\u0001\u001a\u00020Q2\b\u0010\u0096\u0001\u001a\u00030Á\u0001H\u0007J\t\u0010Â\u0001\u001a\u00020QH\u0016J\t\u0010Ã\u0001\u001a\u00020QH\u0016J!\u0010Ä\u0001\u001a\u00020Q2\n\u0010Å\u0001\u001a\u0005\u0018\u00010Æ\u00012\n\u0010Ç\u0001\u001a\u0005\u0018\u00010È\u0001H\u0016J\u0015\u0010É\u0001\u001a\u00020Q2\n\u0010Å\u0001\u001a\u0005\u0018\u00010Æ\u0001H\u0016J\t\u0010Ê\u0001\u001a\u00020QH\u0016J\u0011\u0010Ë\u0001\u001a\u00020Q2\b\u00100\u001a\u0004\u0018\u000101J\t\u0010Ì\u0001\u001a\u00020QH\u0016J\t\u0010Í\u0001\u001a\u00020QH\u0016J\t\u0010Î\u0001\u001a\u00020QH\u0016J\u0007\u0010Ï\u0001\u001a\u00020QJ\u0011\u0010Ð\u0001\u001a\u00020Q2\u0006\u0010j\u001a\u00020kH\u0016J\u0007\u0010Ñ\u0001\u001a\u00020QJ\u0007\u0010Ò\u0001\u001a\u00020QJ\u0007\u0010Ó\u0001\u001a\u00020QJ\t\u0010Ô\u0001\u001a\u00020QH\u0002J\u0007\u0010Õ\u0001\u001a\u00020QJ\t\u0010Ö\u0001\u001a\u00020QH\u0002J\t\u0010×\u0001\u001a\u00020QH\u0002J\u0011\u0010Ø\u0001\u001a\u00020Q2\b\u0010d\u001a\u0004\u0018\u00010JJ\t\u0010Ù\u0001\u001a\u00020QH\u0002J\u0007\u0010Ú\u0001\u001a\u00020QJ\u0007\u0010Û\u0001\u001a\u00020QJ\u0007\u0010Ü\u0001\u001a\u00020QJ\u001b\u0010Ý\u0001\u001a\u00020Q2\u0006\u0010N\u001a\u00020O2\n\b\u0002\u00100\u001a\u0004\u0018\u000101J\u0007\u0010Þ\u0001\u001a\u00020QJ\u0014\u0010ß\u0001\u001a\u00020Q2\t\u0010à\u0001\u001a\u0004\u0018\u00010)H\u0016J\u0014\u0010á\u0001\u001a\u00020Q2\t\u0010à\u0001\u001a\u0004\u0018\u00010)H\u0016J\u0007\u0010â\u0001\u001a\u00020QJ\u0007\u0010ã\u0001\u001a\u00020QJ\u0007\u0010ä\u0001\u001a\u00020QJ)\u0010å\u0001\u001a\u00020Q2\b\b\u0001\u00100\u001a\u00020J2\t\u0010æ\u0001\u001a\u0004\u0018\u00010J2\u000b\b\u0002\u0010ç\u0001\u001a\u0004\u0018\u00010JJ\t\u0010è\u0001\u001a\u00020QH\u0002J\u0007\u0010é\u0001\u001a\u00020QJ\u0013\u0010ê\u0001\u001a\u00020Q2\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001J\u0007\u0010ë\u0001\u001a\u00020QJ\u0007\u0010ì\u0001\u001a\u00020QR\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000R&\u00100\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010>\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b?\u00103\u001a\u0004\b>\u0010@\"\u0004\bA\u0010BR$\u0010C\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bD\u00103\u001a\u0004\bC\u0010@\"\u0004\bE\u0010BR\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020H0GX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006ï\u0001"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManagerImpl;", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManager;", "Landroid/content/ServiceConnection;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "Lcom/assaabloy/mobilekeys/api/ble/ReaderConnectionListener;", "deviceUtils", "Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;", "context", "Landroid/content/Context;", "preferencesUtils", "Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;", "serviceUtils", "Lcom/disney/wdpro/digital_key_core/utils/ServiceUtils;", "dateTimeUtils", "Lcom/disney/wdpro/digital_key_core/utils/DateTimeUtils;", "mobileKeys", "Lcom/assaabloy/mobilekeys/api/MobileKeys;", "bus", "Lcom/squareup/otto/StickyEventBus;", "errorCodeUtils", "Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;", "bluetoothController", "Lcom/disney/wdpro/digital_key_core/domain/BluetoothController;", "bluetoothStateChangeReceiver", "Lcom/disney/wdpro/digital_key_core/domain/BluetoothStateChangeReceiver;", "readerConnectionController", "Lcom/assaabloy/mobilekeys/api/ReaderConnectionController;", "bleController", "Lcom/disney/wdpro/digital_key_core/domain/BleController;", "readerConnectionCallback", "Lcom/assaabloy/mobilekeys/api/ble/ReaderConnectionCallback;", "silentPushUtils", "Lcom/disney/wdpro/digital_key_core/utils/SilentPushUtils;", "newRelicUtils", "Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;", "(Lcom/disney/wdpro/digital_key_core/utils/DeviceUtils;Landroid/content/Context;Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;Lcom/disney/wdpro/digital_key_core/utils/ServiceUtils;Lcom/disney/wdpro/digital_key_core/utils/DateTimeUtils;Lcom/assaabloy/mobilekeys/api/MobileKeys;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/digital_key_core/utils/ErrorCodeUtils;Lcom/disney/wdpro/digital_key_core/domain/BluetoothController;Lcom/disney/wdpro/digital_key_core/domain/BluetoothStateChangeReceiver;Lcom/assaabloy/mobilekeys/api/ReaderConnectionController;Lcom/disney/wdpro/digital_key_core/domain/BleController;Lcom/assaabloy/mobilekeys/api/ble/ReaderConnectionCallback;Lcom/disney/wdpro/digital_key_core/utils/SilentPushUtils;Lcom/disney/wdpro/digital_key_core/utils/NewRelicUtils;)V", "attemptCount", "", "bound", "", "currentReservation", "Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", "getCurrentReservation", "()Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", "setCurrentReservation", "(Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;)V", "digitalKeyService", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService;", "error", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "getError$annotations", "()V", "getError", "()Lcom/disney/wdpro/digital_key_core/utils/Error;", "setError", "(Lcom/disney/wdpro/digital_key_core/utils/Error;)V", "handler", "Landroid/os/Handler;", "intentFilter", "Landroid/content/IntentFilter;", "isComingFromBackground", "isFirstActivationCallAttempt", "isLocationPermissionGranted", "isLocationPermissionGranted$annotations", "()Z", "setLocationPermissionGranted", "(Z)V", "isStartingFromDigitalKeyScreen", "isStartingFromDigitalKeyScreen$annotations", "setStartingFromDigitalKeyScreen", "liveState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "newRelicToken", "", "noLocalKeysException", "Lcom/assaabloy/mobilekeys/api/MobileKeysException;", "registrationAttemptCount", "state", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManagerImpl$State;", "activateKeys", "", "mobileKeysList", "", "Lcom/assaabloy/mobilekeys/api/MobileKey;", "activateKeysBySilentPush", "bindService", "checkAndBindService", "intent", "Landroid/content/Intent;", "checkBluetoothStatusAndUnlock", "checkDeviceEligibility", "checkForRetriedActivationCall", "checkIfActivationNeeded", "checkOptInAndActivateDevice", "checkOptInAndStartUnlock", "checkPostRegistrationStatus", "checkRegistrationStatus", "checkReservationInfo", "continueDeviceRegistration", "invitationCode", "deactivateDevice", "deactivateKeys", "deviceActivationInfo", "Lcom/disney/wdpro/digital_key_core/domain/models/DeviceActivationInfo;", "deviceHasLatestKeys", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Lcom/disney/wdpro/digital_key_core/domain/models/DeviceStatusResponse;", "deviceStatusHasNullValues", "getActivationIntent", "getIntentForService", "action", "getMobileKeys", "getRegistrationIntent", "getState", "Landroidx/lifecycle/LiveData;", "getStickyListenerId", "getTimeForScanRetry", "", "handleActivationTime", "hasAvailableKeys", "hasKeysOnDevice", "hasPendingInvitation", "hasReachedMaxAttemptCount", "hasReachedMaxRegistrationAttemptCount", "hasUserOptedInInTheLastThirtyDays", "increaseAttemptCount", "increaseRegistrationAttemptCount", "initNewRelic", "apiToken", "isActivationNeeded", "isActivationTime", MethodChannelConstants.IS_DEVICE_ACTIVATED, "isDeviceActive", "deviceStatus", "isDeviceDeactivated", "isDeviceRegistered", "isDigitalKeyServiceBound", "isEndpointSetupError", "isFirstDayOfReservationAfterActivationTime", "reservation", "isScanningTooFrequently", "isServiceRunning", "isUnlockSuccessful", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "", "notifyPostRegistrationState", "notifyUnlockError", "notifyUnlockState", "onActivationError", "event", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$ActivationErrorEvent;", "onActivationRetried", "onBluetoothTurnOff", "onBluetoothTurnOn", "onBluetoothTurnedOff", "Lcom/disney/wdpro/digital_key_core/domain/BluetoothStateChangeReceiver$BluetoothTurnedOffEvent;", "onBluetoothTurnedOn", "Lcom/disney/wdpro/digital_key_core/domain/BluetoothStateChangeReceiver$BluetoothTurnedOnEvent;", MethodChannelConstants.ON_CLOSE_VIEW, "onDeviceActivated", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceActivatedEvent;", "onDeviceActivating", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceActivatingEvent;", "onDeviceActivationFailure", "onDeviceNotSupported", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceNotSupportedEvent;", "onDeviceRegistered", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceRegisteredEvent;", "onDeviceRegistering", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$DeviceRegisteringEvent;", "onDeviceRegistrationFailure", "onLocationPermissionGranted", "onOptInAccepted", "onOptInDenied", "onPaused", "onReaderConnectionClosed", "reader", "Lcom/assaabloy/mobilekeys/api/ble/Reader;", "openingResult", "Lcom/assaabloy/mobilekeys/api/ble/OpeningResult;", "onReaderConnectionFailed", "openingType", "Lcom/assaabloy/mobilekeys/api/ble/OpeningType;", "openingStatus", "Lcom/assaabloy/mobilekeys/api/ble/OpeningStatus;", "onReaderConnectionOpened", "p0", "p1", "onRegistrationError", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$RegistrationErrorEvent;", "onRegistrationRetried", "onRequestingInvitationCode", "Lcom/disney/wdpro/digital_key_core/services/DigitalKeyService$RequestingInvitationCodeEvent;", "onResumed", "onRetryUnlockWrongDoor", "onServiceConnected", "name", "Landroid/content/ComponentName;", "serviceBinder", "Landroid/os/IBinder;", "onServiceDisconnected", "onUnlockAnimationEnded", "onUnlockError", "onUnlockRetried", MethodChannelConstants.ON_USER_LOGGED_IN, MethodChannelConstants.ON_USER_LOGGED_OUT, "preventUserFromScanning", "processActivationStatus", "registerBluetoothReceiver", "registerReaderListener", "requestDeviceStatus", "resetActivationCallAttempt", "resetAttemptCount", "resetRegistrationAttemptCount", "resetStatus", "resumeRegistration", "retryActivationWithDelay", "saveOptInState", "sendNewRelicNoKeysError", "setActivationWasRetried", "setState", "startActivationService", MethodChannelConstants.START_BACKGROUND_DEVICE_REGISTRATION, "resortReservation", MethodChannelConstants.START_DEVICE_REGISTRATION, "startRegistrationService", "startScanning", "stopScanning", "trackError", "code", "doorId", "unRegister", "unbindService", "unlockDoor", "unregisterBluetoothReceiver", "unregisterReaderListener", "Companion", "State", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DigitalKeyManagerImpl implements DigitalKeyManager, ServiceConnection, StickyEventListener, ReaderConnectionListener {
    public static final long ACTIVATE_RETRY_WAIT_TIME_MS = 5000;
    public static final int ACTIVATION_HOUR = 3;
    public static final int MAX_ATTEMPTS = 3;
    public static final long MINIMUM_DAYS_OPT_IN = 30;
    public static final long OPT_IN_STATE_ZERO = 0;
    public static final long REGISTER_RETRY_WAIT_TIME_MS = 5000;
    private int attemptCount;
    private final BleController bleController;
    private final BluetoothController bluetoothController;
    private final BluetoothStateChangeReceiver bluetoothStateChangeReceiver;
    private boolean bound;
    private final StickyEventBus bus;
    private final Context context;
    private ResortReservation currentReservation;
    private final DateTimeUtils dateTimeUtils;
    private final DeviceUtils deviceUtils;
    private DigitalKeyService digitalKeyService;
    private Error error;
    private final ErrorCodeUtils errorCodeUtils;
    private final Handler handler;
    private final IntentFilter intentFilter;
    private boolean isComingFromBackground;
    private boolean isFirstActivationCallAttempt;
    private boolean isLocationPermissionGranted;
    private boolean isStartingFromDigitalKeyScreen;
    private final MutableLiveData<DigitalKeyState> liveState;
    private final MobileKeys mobileKeys;
    private String newRelicToken;
    private final NewRelicUtils newRelicUtils;
    private MobileKeysException noLocalKeysException;
    private final PreferencesUtils preferencesUtils;
    private final ReaderConnectionCallback readerConnectionCallback;
    private final ReaderConnectionController readerConnectionController;
    private int registrationAttemptCount;
    private final ServiceUtils serviceUtils;
    private final SilentPushUtils silentPushUtils;
    private State state;

    /* JADX INFO: compiled from: DigitalKeyManagerImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\"\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManagerImpl$State;", "", "(Ljava/lang/String;I)V", "STATE_NONE", "STATE_LOADING", "STATE_NOT_SUPPORTED", "STATE_REGISTERING", "STATE_REGISTERED", "STATE_ACTIVATING", "STATE_UNLOCK", "STATE_REGISTRATION_ERROR", "STATE_ACTIVATION_ERROR", "STATE_UNLOCK_ERROR", "STATE_UNLOCK_SUCCESSFULL", "STATE_POST_REGISTRATION", "STATE_OPT_IN", "STATE_DEACTIVATED", "STATE_REQUESTING_LOCATION_PERMISSION", "STATE_INVALID_RESERVATION_ERROR", "STATE_REQUESTING_INVITATION_CODE", "STATE_REQUESTING_ACTIVATION_STATUS", "STATE_ACTIVATED", "STATE_NON_DTR", "STATE_PRE_CHECKIN", "STATE_REGISTRATION_ERROR_RETRIABLE", "STATE_REGISTRATION_ERROR_HARD_STOP", "STATE_ACTIVATION_ERROR_RETRIABLE", "STATE_ACTIVATION_ERROR_HARD_STOP", "STATE_BLUETOOTH_NOT_ENABLED", "STATE_UNLOCK_RETRIABLE_ERROR", "STATE_UNLOCK_HARD_STOP", "STATE_WRONG_DOOR_RETRIABLE_ERROR", "STATE_WRONG_DOOR_HARD_STOP", "STATE_DEADBOLT_RETRIABLE_ERROR", "STATE_DEADBOLT_HARDSTOP", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public enum State {
        STATE_NONE,
        STATE_LOADING,
        STATE_NOT_SUPPORTED,
        STATE_REGISTERING,
        STATE_REGISTERED,
        STATE_ACTIVATING,
        STATE_UNLOCK,
        STATE_REGISTRATION_ERROR,
        STATE_ACTIVATION_ERROR,
        STATE_UNLOCK_ERROR,
        STATE_UNLOCK_SUCCESSFULL,
        STATE_POST_REGISTRATION,
        STATE_OPT_IN,
        STATE_DEACTIVATED,
        STATE_REQUESTING_LOCATION_PERMISSION,
        STATE_INVALID_RESERVATION_ERROR,
        STATE_REQUESTING_INVITATION_CODE,
        STATE_REQUESTING_ACTIVATION_STATUS,
        STATE_ACTIVATED,
        STATE_NON_DTR,
        STATE_PRE_CHECKIN,
        STATE_REGISTRATION_ERROR_RETRIABLE,
        STATE_REGISTRATION_ERROR_HARD_STOP,
        STATE_ACTIVATION_ERROR_RETRIABLE,
        STATE_ACTIVATION_ERROR_HARD_STOP,
        STATE_BLUETOOTH_NOT_ENABLED,
        STATE_UNLOCK_RETRIABLE_ERROR,
        STATE_UNLOCK_HARD_STOP,
        STATE_WRONG_DOOR_RETRIABLE_ERROR,
        STATE_WRONG_DOOR_HARD_STOP,
        STATE_DEADBOLT_RETRIABLE_ERROR,
        STATE_DEADBOLT_HARDSTOP
    }

    /* JADX INFO: compiled from: DigitalKeyManagerImpl.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.STATE_INVALID_RESERVATION_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.STATE_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.STATE_REQUESTING_INVITATION_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.STATE_POST_REGISTRATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[State.STATE_REGISTERING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[State.STATE_NOT_SUPPORTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[State.STATE_REQUESTING_ACTIVATION_STATUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[State.STATE_ACTIVATING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[State.STATE_ACTIVATED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[State.STATE_DEACTIVATED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[State.STATE_REQUESTING_LOCATION_PERMISSION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[State.STATE_REGISTRATION_ERROR_RETRIABLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[State.STATE_REGISTRATION_ERROR_HARD_STOP.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[State.STATE_ACTIVATION_ERROR_RETRIABLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[State.STATE_ACTIVATION_ERROR_HARD_STOP.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[State.STATE_UNLOCK.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[State.STATE_NON_DTR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[State.STATE_OPT_IN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[State.STATE_BLUETOOTH_NOT_ENABLED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[State.STATE_UNLOCK_SUCCESSFULL.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[State.STATE_UNLOCK_RETRIABLE_ERROR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[State.STATE_UNLOCK_HARD_STOP.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[State.STATE_WRONG_DOOR_RETRIABLE_ERROR.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[State.STATE_WRONG_DOOR_HARD_STOP.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[State.STATE_DEADBOLT_RETRIABLE_ERROR.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[State.STATE_DEADBOLT_HARDSTOP.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getError$annotations() {
    }

    public static /* synthetic */ void isLocationPermissionGranted$annotations() {
    }

    public static /* synthetic */ void isStartingFromDigitalKeyScreen$annotations() {
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onOptInDenied() {
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public void onReaderConnectionOpened(Reader p0, OpeningType p1) {
    }

    @Inject
    public DigitalKeyManagerImpl(DeviceUtils deviceUtils, Context context, PreferencesUtils preferencesUtils, ServiceUtils serviceUtils, DateTimeUtils dateTimeUtils, MobileKeys mobileKeys, StickyEventBus stickyEventBus, ErrorCodeUtils errorCodeUtils, BluetoothController bluetoothController, BluetoothStateChangeReceiver bluetoothStateChangeReceiver, ReaderConnectionController readerConnectionController, BleController bleController, ReaderConnectionCallback readerConnectionCallback, SilentPushUtils silentPushUtils, NewRelicUtils newRelicUtils) {
        Intrinsics.checkNotNullParameter(deviceUtils, "deviceUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(serviceUtils, "serviceUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(mobileKeys, "mobileKeys");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(errorCodeUtils, "errorCodeUtils");
        Intrinsics.checkNotNullParameter(bluetoothController, "bluetoothController");
        Intrinsics.checkNotNullParameter(bluetoothStateChangeReceiver, "bluetoothStateChangeReceiver");
        Intrinsics.checkNotNullParameter(readerConnectionController, "readerConnectionController");
        Intrinsics.checkNotNullParameter(bleController, "bleController");
        Intrinsics.checkNotNullParameter(readerConnectionCallback, "readerConnectionCallback");
        Intrinsics.checkNotNullParameter(silentPushUtils, "silentPushUtils");
        Intrinsics.checkNotNullParameter(newRelicUtils, "newRelicUtils");
        this.deviceUtils = deviceUtils;
        this.context = context;
        this.preferencesUtils = preferencesUtils;
        this.serviceUtils = serviceUtils;
        this.dateTimeUtils = dateTimeUtils;
        this.mobileKeys = mobileKeys;
        this.bus = stickyEventBus;
        this.errorCodeUtils = errorCodeUtils;
        this.bluetoothController = bluetoothController;
        this.bluetoothStateChangeReceiver = bluetoothStateChangeReceiver;
        this.readerConnectionController = readerConnectionController;
        this.bleController = bleController;
        this.readerConnectionCallback = readerConnectionCallback;
        this.silentPushUtils = silentPushUtils;
        this.newRelicUtils = newRelicUtils;
        this.liveState = new MutableLiveData<>();
        this.state = State.STATE_NONE;
        this.isFirstActivationCallAttempt = true;
        this.handler = new Handler();
        stickyEventBus.register(this);
        this.intentFilter = new IntentFilter(BluetoothController.BLUETOOTH_STATE_CHANGED);
    }

    public final ResortReservation getCurrentReservation() {
        return this.currentReservation;
    }

    public final void setCurrentReservation(ResortReservation resortReservation) {
        this.currentReservation = resortReservation;
    }

    /* JADX INFO: renamed from: isStartingFromDigitalKeyScreen, reason: from getter */
    public final boolean getIsStartingFromDigitalKeyScreen() {
        return this.isStartingFromDigitalKeyScreen;
    }

    public final void setStartingFromDigitalKeyScreen(boolean z) {
        this.isStartingFromDigitalKeyScreen = z;
    }

    public final Error getError() {
        return this.error;
    }

    public final void setError(Error error) {
        this.error = error;
    }

    /* JADX INFO: renamed from: isLocationPermissionGranted, reason: from getter */
    public final boolean getIsLocationPermissionGranted() {
        return this.isLocationPermissionGranted;
    }

    public final void setLocationPermissionGranted(boolean z) {
        this.isLocationPermissionGranted = z;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public LiveData<DigitalKeyState> getState() {
        return this.liveState;
    }

    @Override // com.disney.wdpro.sticky.StickyEventListener
    public String getStickyListenerId() {
        return DigitalKeyService.SERVICE_STICKY_EVENT;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void startDeviceRegistration(ResortReservation resortReservation) {
        setState$default(this, State.STATE_LOADING, null, 2, null);
        this.currentReservation = resortReservation;
        this.isComingFromBackground = false;
        this.isStartingFromDigitalKeyScreen = true;
        registerReaderListener();
        checkDeviceEligibility();
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void startBackgroundDeviceRegistration(ResortReservation resortReservation) {
        this.currentReservation = resortReservation;
        this.isComingFromBackground = true;
        this.context.startService(new Intent(this.context, (Class<?>) DigitalKeyService.class).setAction(ConstantsKt.ACTION_REGISTER).putExtra(ConstantsKt.EXTRA_RESORT_ITEM, resortReservation));
    }

    public final void checkDeviceEligibility() {
        if (!this.deviceUtils.isDeviceEligible()) {
            setState$default(this, State.STATE_NOT_SUPPORTED, null, 2, null);
        } else {
            Log.d("javaClass", "IS ELIGIBLE");
            checkReservationInfo();
        }
    }

    public final void checkReservationInfo() {
        if (this.currentReservation != null) {
            checkRegistrationStatus();
        } else {
            setState$default(this, State.STATE_INVALID_RESERVATION_ERROR, null, 2, null);
        }
    }

    public final void checkRegistrationStatus() {
        Log.d("javaClass", "IS DEVICE REGISTERED: " + isDeviceRegistered());
        if (isDeviceRegistered()) {
            this.state = State.STATE_REGISTERED;
            checkPostRegistrationStatus();
        } else {
            startRegistrationService();
        }
    }

    public final void checkPostRegistrationStatus() {
        if (this.state == State.STATE_REGISTERED || this.state == State.STATE_NONE) {
            checkIfActivationNeeded();
        }
    }

    public final void checkIfActivationNeeded() {
        if (isActivationTime()) {
            handleActivationTime();
        } else {
            notifyPostRegistrationState();
        }
    }

    public final boolean isActivationTime() {
        ResortReservation resortReservation = this.currentReservation;
        if (resortReservation == null || this.isComingFromBackground) {
            return false;
        }
        Intrinsics.checkNotNull(resortReservation);
        if (!isFirstDayOfReservationAfterActivationTime(resortReservation)) {
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            ResortReservation resortReservation2 = this.currentReservation;
            Intrinsics.checkNotNull(resortReservation2);
            if (dateTimeUtils.daysUntil(resortReservation2.getStartDateTime()) >= 0) {
                return false;
            }
        }
        ResortReservation resortReservation3 = this.currentReservation;
        Intrinsics.checkNotNull(resortReservation3);
        return resortReservation3.getIsEligibleForDK();
    }

    public final boolean isFirstDayOfReservationAfterActivationTime(ResortReservation reservation) {
        Intrinsics.checkNotNullParameter(reservation, "reservation");
        return this.dateTimeUtils.isFirstDayOfReservation(reservation) && this.dateTimeUtils.isCurrentTimeEqualOrLaterThan(3);
    }

    public final void handleActivationTime() {
        if (isDeviceDeactivated()) {
            setState(State.STATE_DEACTIVATED, this.errorCodeUtils.getDeviceDeactivatedError());
            return;
        }
        Log.d("javaClass", "HAS KEYS ON DEVICE: " + hasKeysOnDevice());
        if (!hasReachedMaxAttemptCount() && hasKeysOnDevice()) {
            checkOptInAndStartUnlock();
            return;
        }
        resetAttemptCount();
        setState$default(this, State.STATE_LOADING, null, 2, null);
        requestDeviceStatus();
    }

    public final void requestDeviceStatus() {
        setState$default(this, State.STATE_REQUESTING_ACTIVATION_STATUS, null, 2, null);
    }

    public final void checkOptInAndStartUnlock() {
        registerBluetoothReceiver();
        if (hasUserOptedInInTheLastThirtyDays()) {
            checkBluetoothStatusAndUnlock();
            return;
        }
        if (this.isLocationPermissionGranted) {
            if (this.bluetoothController.isBluetoothEnabled()) {
                setState$default(this, State.STATE_OPT_IN, null, 2, null);
                return;
            } else {
                setState$default(this, State.STATE_BLUETOOTH_NOT_ENABLED, null, 2, null);
                return;
            }
        }
        setState$default(this, State.STATE_REQUESTING_LOCATION_PERMISSION, null, 2, null);
    }

    public final void notifyPostRegistrationState() {
        setState$default(this, State.STATE_POST_REGISTRATION, null, 2, null);
    }

    public final boolean hasReachedMaxAttemptCount() {
        return this.attemptCount >= 3;
    }

    public final void resetAttemptCount() {
        this.attemptCount = 0;
    }

    public final void increaseAttemptCount() {
        this.attemptCount++;
    }

    public final boolean hasKeysOnDevice() {
        try {
            List<MobileKey> listListMobileKeys = this.mobileKeys.listMobileKeys();
            return !(listListMobileKeys == null || listListMobileKeys.isEmpty());
        } catch (MobileKeysException e) {
            this.noLocalKeysException = e;
            DLog.d("No keys found on device", new Object[0]);
            return false;
        }
    }

    public final void startRegistrationService() {
        if (this.serviceUtils.isDeviceRegistrationServiceRunning() && getBound()) {
            DigitalKeyService digitalKeyService = this.digitalKeyService;
            if (digitalKeyService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("digitalKeyService");
                digitalKeyService = null;
            }
            digitalKeyService.registerDevice();
            return;
        }
        checkAndBindService(getRegistrationIntent());
    }

    public final void startActivationService() {
        if (this.serviceUtils.isDeviceRegistrationServiceRunning() && getBound()) {
            DigitalKeyService digitalKeyService = this.digitalKeyService;
            if (digitalKeyService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("digitalKeyService");
                digitalKeyService = null;
            }
            digitalKeyService.activateDevice();
            return;
        }
        checkAndBindService(getActivationIntent());
    }

    public final void resumeRegistration(String invitationCode) {
        if (isServiceRunning() && getBound()) {
            DigitalKeyService digitalKeyService = this.digitalKeyService;
            if (digitalKeyService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("digitalKeyService");
                digitalKeyService = null;
            }
            digitalKeyService.onInvitationCodeRetrieved(invitationCode, this.currentReservation);
            return;
        }
        Intent intentPutExtra = new Intent(this.context, (Class<?>) DigitalKeyService.class).setAction(ConstantsKt.ACTION_INVITATION).putExtra(ConstantsKt.EXTRA_INVITATION_CODE, invitationCode).putExtra(ConstantsKt.EXTRA_RESORT_ITEM, this.currentReservation);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(context, DigitalK…ITEM, currentReservation)");
        checkAndBindService(intentPutExtra);
    }

    public final Intent getRegistrationIntent() {
        return getIntentForService(this.context, ConstantsKt.ACTION_REGISTER);
    }

    public final Intent getActivationIntent() {
        return getIntentForService(this.context, ConstantsKt.ACTION_ACTIVATE);
    }

    public final Intent getIntentForService(Context context, String action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intent intentPutExtra = new Intent(context, (Class<?>) DigitalKeyService.class).setAction(action).putExtra(ConstantsKt.EXTRA_RESORT_ITEM, this.currentReservation);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(context, DigitalK…ITEM, currentReservation)");
        return intentPutExtra;
    }

    public final void checkAndBindService(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!isServiceRunning()) {
            this.context.startService(intent);
        }
        bindService();
    }

    public final void bindService() {
        if (this.bound) {
            return;
        }
        this.context.bindService(new Intent(this.context, (Class<?>) DigitalKeyService.class), this, 1);
    }

    public final void unbindService() {
        if (this.bound) {
            this.bound = false;
            this.context.unbindService(this);
        }
    }

    public final boolean isServiceRunning() {
        return this.serviceUtils.isDeviceRegistrationServiceRunning();
    }

    public final void registerBluetoothReceiver() {
        this.context.registerReceiver(this.bluetoothStateChangeReceiver, this.intentFilter);
    }

    public final void unregisterBluetoothReceiver() {
        try {
            this.context.unregisterReceiver(this.bluetoothStateChangeReceiver);
        } catch (IllegalArgumentException unused) {
            DLog.d("BroadcastReceiver not registered", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: isDigitalKeyServiceBound, reason: from getter */
    public final boolean getBound() {
        return this.bound;
    }

    public final boolean isDeviceRegistered() {
        PreferencesUtils preferencesUtils = this.preferencesUtils;
        ResortReservation resortReservation = this.currentReservation;
        return preferencesUtils.isUserRegistered(resortReservation != null ? resortReservation.getUserEmail() : null);
    }

    public final boolean isDeviceDeactivated() {
        return this.preferencesUtils.isDeviceDeactivated();
    }

    public final boolean isActivationNeeded() {
        return this.preferencesUtils.isActivationNeeded();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder serviceBinder) {
        Intrinsics.checkNotNull(serviceBinder, "null cannot be cast to non-null type com.disney.wdpro.digital_key_core.services.DigitalKeyService.DigitalKeyBinder");
        this.digitalKeyService = ((DigitalKeyService.DigitalKeyBinder) serviceBinder).getThis$0();
        this.bound = true;
    }

    public final void checkBluetoothStatusAndUnlock() {
        if (!hasKeysOnDevice()) {
            sendNewRelicNoKeysError();
            this.noLocalKeysException = null;
            onDeviceActivationFailure(this.errorCodeUtils.getLocalKeysAbsenceError());
            return;
        }
        registerBluetoothReceiver();
        if (this.isLocationPermissionGranted && hasUserOptedInInTheLastThirtyDays()) {
            if (this.bluetoothController.isBluetoothEnabled()) {
                notifyUnlockState();
                return;
            } else {
                setState$default(this, State.STATE_BLUETOOTH_NOT_ENABLED, null, 2, null);
                return;
            }
        }
        setState$default(this, State.STATE_REQUESTING_LOCATION_PERMISSION, null, 2, null);
    }

    public final void sendNewRelicNoKeysError() {
        NewRelicUtils newRelicUtils = this.newRelicUtils;
        ResortReservation resortReservation = this.currentReservation;
        String userSwid = resortReservation != null ? resortReservation.getUserSwid() : null;
        ResortReservation resortReservation2 = this.currentReservation;
        String reservationNumber = resortReservation2 != null ? resortReservation2.getReservationNumber() : null;
        ResortReservation resortReservation3 = this.currentReservation;
        NewRelicUtils.trackError$default(newRelicUtils, userSwid, reservationNumber, resortReservation3 != null ? resortReservation3.getFacilityId() : null, NewRelicUtils.MISSING_KEYS, this.errorCodeUtils.getLocalKeysAbsenceError().getCode(), ErrorCodeUtilsKt.getNoLocalKeysErrorMessage(this.noLocalKeysException, this.context), null, this.deviceUtils.getDeviceId(), 64, null);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        this.bound = false;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void continueDeviceRegistration(String invitationCode) {
        if (invitationCode != null) {
            resumeRegistration(invitationCode);
        } else {
            this.error = this.errorCodeUtils.getInvalidInvitationCodeError();
            setState(State.STATE_REGISTRATION_ERROR_RETRIABLE, this.error);
        }
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onDeviceRegistrationFailure(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        trackError$default(this, NewRelicUtils.REGISTRATION, error.getCode(), null, 4, null);
        if (error.getIsRetriable()) {
            increaseAttemptCount();
            if (hasReachedMaxAttemptCount()) {
                setState(State.STATE_REGISTRATION_ERROR_HARD_STOP, error);
                return;
            } else {
                setState(State.STATE_REGISTRATION_ERROR_RETRIABLE, error);
                return;
            }
        }
        setState(State.STATE_REGISTRATION_ERROR_HARD_STOP, error);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onDeviceActivationFailure(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        trackError$default(this, NewRelicUtils.ACTIVATION, error.getCode(), null, 4, null);
        if (error.getIsRetriable()) {
            increaseAttemptCount();
            if (hasReachedMaxAttemptCount()) {
                setState(State.STATE_ACTIVATION_ERROR_HARD_STOP, error);
                return;
            } else {
                setState(State.STATE_ACTIVATION_ERROR_RETRIABLE, error);
                return;
            }
        }
        setState(State.STATE_ACTIVATION_ERROR_HARD_STOP, error);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onRegistrationRetried() {
        startRegistrationService();
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onActivationRetried() {
        setState$default(this, State.STATE_LOADING, null, 2, null);
        if (isEndpointSetupError()) {
            startRegistrationService();
        } else {
            requestDeviceStatus();
        }
    }

    private final boolean isEndpointSetupError() {
        String endpointSetupErrorCode = this.errorCodeUtils.getEndpointSetupErrorCode();
        Error error = this.error;
        return Intrinsics.areEqual(endpointSetupErrorCode, error != null ? error.getCode() : null);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onUnlockRetried() {
        checkBluetoothStatusAndUnlock();
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void processActivationStatus(DeviceStatusResponse status) {
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        Log.d("javaClass", "IS DEVICE STATUS: " + deviceStatusHasNullValues(status));
        if (deviceStatusHasNullValues(status)) {
            Log.d("javaClass", status.toString());
            onDeviceActivationFailure(this.errorCodeUtils.getUnavailableError());
            return;
        }
        if (!isDeviceActive(status.getDeviceStatus())) {
            resetRegistrationAttemptCount();
            setState(State.STATE_DEACTIVATED, this.errorCodeUtils.getDeviceDeactivatedError());
            return;
        }
        if (hasAvailableKeys(status)) {
            resetRegistrationAttemptCount();
            checkOptInAndActivateDevice();
            return;
        }
        if (deviceHasLatestKeys(status)) {
            resetRegistrationAttemptCount();
            checkOptInAndStartUnlock();
            return;
        }
        if (hasPendingInvitation(status) && !hasReachedMaxRegistrationAttemptCount()) {
            increaseRegistrationAttemptCount();
            requestDeviceStatus();
            return;
        }
        if (Intrinsics.areEqual(status.getActivationStatus(), ConstantsKt.DEVICE_STATUS_EMPTY)) {
            ResortReservation resortReservation = this.currentReservation;
            Intrinsics.checkNotNull(resortReservation);
            if (resortReservation.getIsEligibleForDK()) {
                resetRegistrationAttemptCount();
                checkForRetriedActivationCall();
                return;
            }
        }
        resetRegistrationAttemptCount();
        notifyPostRegistrationState();
    }

    private final void checkForRetriedActivationCall() {
        if (this.isFirstActivationCallAttempt) {
            retryActivationWithDelay();
        } else {
            resetActivationCallAttempt();
            setState$default(this, State.STATE_NON_DTR, null, 2, null);
        }
    }

    private final void retryActivationWithDelay() {
        setState$default(this, State.STATE_LOADING, null, 2, null);
        setActivationWasRetried();
        this.handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.digital_key_core.domain.DigitalKeyManagerImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DigitalKeyManagerImpl.retryActivationWithDelay$lambda$0(this.f$0);
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryActivationWithDelay$lambda$0(DigitalKeyManagerImpl digitalKeyManagerImpl) {
        Intrinsics.checkNotNullParameter(digitalKeyManagerImpl, "this$0");
        digitalKeyManagerImpl.requestDeviceStatus();
    }

    private final void resetActivationCallAttempt() {
        this.isFirstActivationCallAttempt = true;
    }

    public final void setActivationWasRetried() {
        this.isFirstActivationCallAttempt = false;
    }

    private final boolean hasAvailableKeys(DeviceStatusResponse status) {
        return StringsKt.equals(ConstantsKt.ACTIVATION_STATUS_ISSUING, status.getActivationStatus(), true);
    }

    private final boolean hasPendingInvitation(DeviceStatusResponse status) {
        return StringsKt.equals(ConstantsKt.INVITATION_PENDING, status.getDeviceRegistrationStatus(), true);
    }

    private final boolean deviceHasLatestKeys(DeviceStatusResponse status) {
        return StringsKt.equals(ConstantsKt.ACTIVATION_STATUS_ISSUED, status.getActivationStatus(), true);
    }

    private final boolean isDeviceActive(String deviceStatus) {
        return StringsKt.equals(ConstantsKt.DEVICE_STATUS_ACTIVE, deviceStatus, true);
    }

    private final boolean deviceStatusHasNullValues(DeviceStatusResponse status) {
        String deviceRegistrationStatus;
        String deviceStatus;
        String activationStatus = status.getActivationStatus();
        return activationStatus == null || activationStatus.length() == 0 || (deviceRegistrationStatus = status.getDeviceRegistrationStatus()) == null || deviceRegistrationStatus.length() == 0 || (deviceStatus = status.getDeviceStatus()) == null || deviceStatus.length() == 0;
    }

    private final void increaseRegistrationAttemptCount() {
        this.registrationAttemptCount++;
    }

    private final void resetRegistrationAttemptCount() {
        this.registrationAttemptCount = 0;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void activateKeysBySilentPush() {
        this.silentPushUtils.respondToSilentActivationNotification(this.context, this.currentReservation);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void deactivateDevice() {
        this.silentPushUtils.respondToSilentDeactivationNotification(this.context, this.currentReservation);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onOptInAccepted() {
        saveOptInState();
        if (hasKeysOnDevice()) {
            checkBluetoothStatusAndUnlock();
        } else {
            checkOptInAndActivateDevice();
        }
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onLocationPermissionGranted() {
        this.isLocationPermissionGranted = true;
        if (hasKeysOnDevice() && hasUserOptedInInTheLastThirtyDays()) {
            checkBluetoothStatusAndUnlock();
        } else {
            checkOptInAndActivateDevice();
        }
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onBluetoothTurnOn() {
        if (this.state == State.STATE_UNLOCK && hasUserOptedInInTheLastThirtyDays()) {
            notifyUnlockState();
        } else {
            checkOptInAndActivateDevice();
        }
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onBluetoothTurnOff() {
        setState$default(this, State.STATE_BLUETOOTH_NOT_ENABLED, null, 2, null);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onUserLoggedIn() {
        if (isDeviceRegistered()) {
            List<MobileKey> mobileKeys = getMobileKeys();
            if (mobileKeys.isEmpty()) {
                return;
            }
            activateKeys(mobileKeys);
        }
    }

    private final void activateKeys(List<? extends MobileKey> mobileKeysList) {
        try {
            Iterator<? extends MobileKey> it = mobileKeysList.iterator();
            while (it.hasNext()) {
                this.mobileKeys.activateKey(it.next());
            }
        } catch (MobileKeysException unused) {
            DLog.d("There was a problem activating the key", new Object[0]);
        }
    }

    public final List<MobileKey> getMobileKeys() {
        try {
            List<MobileKey> listListMobileKeys = this.mobileKeys.listMobileKeys();
            Intrinsics.checkNotNullExpressionValue(listListMobileKeys, "{\n            mobileKeys…istMobileKeys()\n        }");
            return listListMobileKeys;
        } catch (MobileKeysException unused) {
            DLog.d("No keys found on device", new Object[0]);
            return CollectionsKt.emptyList();
        }
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onUserLoggedOut() {
        this.currentReservation = null;
        resetAttemptCount();
        setState$default(this, State.STATE_LOADING, null, 2, null);
        List<MobileKey> mobileKeys = getMobileKeys();
        if (mobileKeys.isEmpty()) {
            return;
        }
        deactivateKeys(mobileKeys);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onResumed() {
        if (this.isStartingFromDigitalKeyScreen) {
            registerReaderListener();
            if (isServiceRunning()) {
                bindService();
            } else {
                checkDeviceEligibility();
            }
        }
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onPaused() {
        if (this.isStartingFromDigitalKeyScreen) {
            stopScanning();
            unRegister();
            resetStatus();
        }
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onCloseView() {
        this.isStartingFromDigitalKeyScreen = false;
        stopScanning();
        unRegister();
        resetStatus();
    }

    private final void unRegister() {
        unbindService();
        unregisterReaderListener();
        unregisterBluetoothReceiver();
    }

    private final void resetStatus() {
        resetAttemptCount();
        resetActivationCallAttempt();
        resetRegistrationAttemptCount();
        this.isFirstActivationCallAttempt = true;
        setState$default(this, State.STATE_LOADING, null, 2, null);
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onRetryUnlockWrongDoor() {
        setState$default(this, State.STATE_LOADING, null, 2, null);
        requestDeviceStatus();
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void initNewRelic(String apiToken) {
        Intrinsics.checkNotNullParameter(apiToken, "apiToken");
        this.newRelicUtils.initNewRelic(apiToken);
    }

    private final void deactivateKeys(List<? extends MobileKey> mobileKeysList) {
        try {
            Iterator<? extends MobileKey> it = mobileKeysList.iterator();
            while (it.hasNext()) {
                this.mobileKeys.deactivateKey(it.next());
            }
        } catch (MobileKeysException unused) {
            DLog.d("There was a problem deactivating the key", new Object[0]);
        }
    }

    public final void saveOptInState() {
        this.preferencesUtils.saveOptInState(this.dateTimeUtils.getCurrentTimeInTimestampFormat());
    }

    public final boolean hasUserOptedInInTheLastThirtyDays() {
        return this.preferencesUtils.getOptIntState() != 0 && this.dateTimeUtils.getDifferenceInDaysFromToday(this.preferencesUtils.getOptIntState()) <= 30;
    }

    public final void checkOptInAndActivateDevice() {
        registerBluetoothReceiver();
        if (this.isLocationPermissionGranted) {
            if (this.bluetoothController.isBluetoothEnabled()) {
                if (hasUserOptedInInTheLastThirtyDays()) {
                    if (hasKeysOnDevice()) {
                        notifyUnlockState();
                        return;
                    } else {
                        startActivationService();
                        return;
                    }
                }
                setState$default(this, State.STATE_OPT_IN, null, 2, null);
                return;
            }
            setState$default(this, State.STATE_BLUETOOTH_NOT_ENABLED, null, 2, null);
            return;
        }
        setState$default(this, State.STATE_REQUESTING_LOCATION_PERMISSION, null, 2, null);
    }

    public final boolean hasReachedMaxRegistrationAttemptCount() {
        return this.registrationAttemptCount >= 3;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public void onReaderConnectionClosed(Reader reader, OpeningResult openingResult) {
        String code;
        this.bleController.recordScan();
        byte[] statusPayload = openingResult != null ? openingResult.getStatusPayload() : null;
        if ((openingResult != null ? openingResult.getOpeningStatus() : null) == OpeningStatus.SUCCESS) {
            if (isUnlockSuccessful(statusPayload)) {
                unlockDoor(statusPayload);
                return;
            }
            Error unlockErrorCode = this.errorCodeUtils.getUnlockErrorCode(statusPayload);
            trackError(NewRelicUtils.UNLOCK, unlockErrorCode.getCode(), ByteArrayHelper.doorId(statusPayload));
            onUnlockError(unlockErrorCode);
            return;
        }
        Error unlockError = this.errorCodeUtils.getUnlockError(openingResult != null ? openingResult.getOpeningStatus() : null);
        if (unlockError != null && (code = unlockError.getCode()) != null) {
            trackError(NewRelicUtils.UNLOCK, code, ByteArrayHelper.doorId(statusPayload));
        }
        onUnlockError(unlockError);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public void onReaderConnectionFailed(Reader reader, OpeningType openingType, OpeningStatus openingStatus) {
        DigitalKeyManagerImpl digitalKeyManagerImpl;
        Error error;
        String code;
        this.bleController.recordScan();
        if (openingStatus == null || (error = ErrorCodeUtilsKt.getError(openingStatus)) == null || (code = error.getCode()) == null) {
            digitalKeyManagerImpl = this;
        } else {
            digitalKeyManagerImpl = this;
            trackError$default(digitalKeyManagerImpl, NewRelicUtils.UNLOCK, code, null, 4, null);
        }
        digitalKeyManagerImpl.onUnlockError(digitalKeyManagerImpl.errorCodeUtils.getUnlockError(openingStatus));
    }

    public final void onUnlockError(Error error) {
        this.error = error;
        setState$default(this, State.STATE_UNLOCK_ERROR, null, 2, null);
        unregisterBluetoothReceiver();
        stopScanning();
        notifyUnlockError(error);
    }

    public final void notifyUnlockError(Error error) {
        if (error != null) {
            if (error.getIsRetriable()) {
                increaseAttemptCount();
                if (hasReachedMaxAttemptCount()) {
                    if (error instanceof WrongDoorError) {
                        setState(State.STATE_WRONG_DOOR_HARD_STOP, error);
                        return;
                    } else if (error instanceof DeadboltDoorError) {
                        setState(State.STATE_DEADBOLT_HARDSTOP, error);
                        return;
                    } else {
                        setState(State.STATE_UNLOCK_HARD_STOP, error);
                        return;
                    }
                }
                if (error instanceof WrongDoorError) {
                    setState(State.STATE_WRONG_DOOR_RETRIABLE_ERROR, error);
                    return;
                } else if (error instanceof DeadboltDoorError) {
                    setState(State.STATE_DEADBOLT_RETRIABLE_ERROR, error);
                    return;
                } else {
                    setState(State.STATE_UNLOCK_RETRIABLE_ERROR, error);
                    return;
                }
            }
            if (error instanceof WrongDoorError) {
                setState(State.STATE_WRONG_DOOR_HARD_STOP, error);
            } else if (error instanceof DeadboltDoorError) {
                setState(State.STATE_DEADBOLT_HARDSTOP, error);
            } else {
                setState(State.STATE_UNLOCK_HARD_STOP, error);
            }
        }
    }

    public static /* synthetic */ void trackError$default(DigitalKeyManagerImpl digitalKeyManagerImpl, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        digitalKeyManagerImpl.trackError(str, str2, str3);
    }

    public final void trackError(String error, String code, String doorId) {
        Intrinsics.checkNotNullParameter(error, "error");
        NewRelicUtils newRelicUtils = this.newRelicUtils;
        ResortReservation resortReservation = this.currentReservation;
        String userSwid = resortReservation != null ? resortReservation.getUserSwid() : null;
        ResortReservation resortReservation2 = this.currentReservation;
        String reservationNumber = resortReservation2 != null ? resortReservation2.getReservationNumber() : null;
        ResortReservation resortReservation3 = this.currentReservation;
        NewRelicUtils.trackError$default(newRelicUtils, userSwid, reservationNumber, resortReservation3 != null ? resortReservation3.getFacilityId() : null, error, code, null, doorId, this.deviceUtils.getDeviceId(), 32, null);
    }

    public final void unlockDoor(byte[] payload) {
        NewRelicUtils newRelicUtils = this.newRelicUtils;
        ResortReservation resortReservation = this.currentReservation;
        newRelicUtils.logDoorUnlockSuccessful(resortReservation != null ? resortReservation.getUserSwid() : null, this.currentReservation, ByteArrayHelper.doorId(payload), this.deviceUtils.getDeviceId());
        unregisterBluetoothReceiver();
        stopScanning();
        resetAttemptCount();
        setState$default(this, State.STATE_UNLOCK_SUCCESSFULL, null, 2, null);
    }

    public final boolean isUnlockSuccessful(byte[] payload) {
        return this.errorCodeUtils.isUnlockSuccessfull(payload);
    }

    public final void stopScanning() {
        this.readerConnectionController.stopScanning();
    }

    public final void startScanning() {
        this.readerConnectionController.startScanning();
        this.bleController.recordScan();
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public void onUnlockAnimationEnded() {
        if (isScanningTooFrequently()) {
            preventUserFromScanning();
        } else {
            setState$default(this, State.STATE_UNLOCK, null, 2, null);
            startScanning();
        }
    }

    @Override // com.disney.wdpro.digital_key_core.domain.DigitalKeyManager
    public boolean isDeviceActivated() {
        return hasKeysOnDevice();
    }

    public final void preventUserFromScanning() {
        setState$default(this, State.STATE_LOADING, null, 2, null);
        this.handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.digital_key_core.domain.DigitalKeyManagerImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DigitalKeyManagerImpl.preventUserFromScanning$lambda$8(this.f$0);
            }
        }, getTimeForScanRetry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void preventUserFromScanning$lambda$8(DigitalKeyManagerImpl digitalKeyManagerImpl) {
        Intrinsics.checkNotNullParameter(digitalKeyManagerImpl, "this$0");
        digitalKeyManagerImpl.notifyUnlockState();
    }

    public final long getTimeForScanRetry() {
        return this.bleController.getTimeForScanRetry();
    }

    public final void notifyUnlockState() {
        if (isScanningTooFrequently()) {
            preventUserFromScanning();
            return;
        }
        setState$default(this, State.STATE_UNLOCK, null, 2, null);
        unbindService();
        startScanning();
    }

    public final boolean isScanningTooFrequently() {
        return this.bleController.isScanningTooFrequently();
    }

    public final void registerReaderListener() {
        this.readerConnectionCallback.registerReceiver(this);
    }

    public final void unregisterReaderListener() {
        this.readerConnectionCallback.unregisterReceiver();
    }

    @Subscribe
    public final void onRequestingInvitationCode(DigitalKeyService.RequestingInvitationCodeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState$default(this, State.STATE_REQUESTING_INVITATION_CODE, null, 2, null);
    }

    @Subscribe
    public final void onDeviceNotSupported(DigitalKeyService.DeviceNotSupportedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState$default(this, State.STATE_NOT_SUPPORTED, null, 2, null);
    }

    @Subscribe
    public final void onDeviceRegistering(DigitalKeyService.DeviceRegisteringEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState$default(this, State.STATE_REGISTERING, null, 2, null);
    }

    @Subscribe
    public final void onDeviceRegistered(DigitalKeyService.DeviceRegisteredEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        resetAttemptCount();
        setState$default(this, State.STATE_REGISTERED, null, 2, null);
        checkPostRegistrationStatus();
    }

    @Subscribe
    public final void onRegistrationError(DigitalKeyService.RegistrationErrorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onDeviceRegistrationFailure(event.getError());
    }

    @Subscribe
    public final void onDeviceActivating(DigitalKeyService.DeviceActivatingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState$default(this, State.STATE_ACTIVATING, null, 2, null);
    }

    @Subscribe
    public final void onDeviceActivated(DigitalKeyService.DeviceActivatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState$default(this, State.STATE_ACTIVATED, null, 2, null);
        this.preferencesUtils.setActivationNeeded(false);
        resetActivationCallAttempt();
        resetAttemptCount();
        checkBluetoothStatusAndUnlock();
    }

    @Subscribe
    public final void onActivationError(DigitalKeyService.ActivationErrorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onDeviceActivationFailure(event.getError());
    }

    @Subscribe
    public final void onBluetoothTurnedOn(BluetoothStateChangeReceiver.BluetoothTurnedOnEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onBluetoothTurnOn();
    }

    @Subscribe
    public final void onBluetoothTurnedOff(BluetoothStateChangeReceiver.BluetoothTurnedOffEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isLocationPermissionGranted) {
            setState$default(this, State.STATE_BLUETOOTH_NOT_ENABLED, null, 2, null);
        } else {
            setState$default(this, State.STATE_REQUESTING_LOCATION_PERMISSION, null, 2, null);
        }
    }

    public static /* synthetic */ void setState$default(DigitalKeyManagerImpl digitalKeyManagerImpl, State state, Error error, int i, Object obj) {
        if ((i & 2) != 0) {
            error = null;
        }
        digitalKeyManagerImpl.setState(state, error);
    }

    public final void setState(State state, Error error) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
                this.liveState.setValue(new InvalidReservationState(this.context));
                break;
            case 2:
                this.liveState.setValue(new LoadingInactiveState(this.context));
                break;
            case 3:
                String systemVersion = this.deviceUtils.getSystemVersion();
                String deviceModel = this.deviceUtils.getDeviceModel();
                String deviceId = this.deviceUtils.getDeviceId();
                ResortReservation resortReservation = this.currentReservation;
                String userSwid = resortReservation != null ? resortReservation.getUserSwid() : null;
                Intrinsics.checkNotNull(userSwid);
                ResortReservation resortReservation2 = this.currentReservation;
                String userEmail = resortReservation2 != null ? resortReservation2.getUserEmail() : null;
                Intrinsics.checkNotNull(userEmail);
                this.liveState.setValue(new InvitationCodePendingState(this.context, new DeviceRegistrationInfo("dk-plugin", systemVersion, deviceModel, deviceId, userSwid, userEmail).serializeDeviceModel()));
                break;
            case 4:
                this.liveState.setValue(new PostRegistrationState(this.context));
                break;
            case 5:
                this.liveState.setValue(new RegisteringState(this.context));
                break;
            case 6:
                if (!this.isComingFromBackground) {
                    this.liveState.setValue(new DeviceNotSupportedState(this.context));
                }
                break;
            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                this.liveState.setValue(new ActivationStatusPendingState(deviceActivationInfo().serializeDeviceModel()));
                break;
            case 8:
                this.liveState.setValue(new ActivatingState(this.context));
                break;
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                this.liveState.setValue(new RoomReadyState(this.context));
                break;
            case 10:
                MutableLiveData<DigitalKeyState> mutableLiveData = this.liveState;
                Context context = this.context;
                Intrinsics.checkNotNull(error);
                mutableLiveData.setValue(new DeactivatedDeviceState(context, error));
                break;
            case 11:
                this.liveState.setValue(new LocationPermissionNotGrantedState(this.context));
                break;
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                this.liveState.setValue(new RetryRegistrationState(this.context, error));
                unbindService();
                break;
            case 13:
                MutableLiveData<DigitalKeyState> mutableLiveData2 = this.liveState;
                Context context2 = this.context;
                Intrinsics.checkNotNull(error);
                mutableLiveData2.setValue(new RegistrationHardStopState(context2, error));
                unbindService();
                break;
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                this.liveState.setValue(new RetryActivationState(this.context, error));
                unbindService();
                break;
            case 15:
                MutableLiveData<DigitalKeyState> mutableLiveData3 = this.liveState;
                Context context3 = this.context;
                Intrinsics.checkNotNull(error);
                mutableLiveData3.setValue(new ActivationHardStopState(context3, error));
                unbindService();
                break;
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY /* 16 */:
                this.liveState.setValue(new RoomReadyState(this.context));
                break;
            case OTResponseCode.FETCH_API_FAILED /* 17 */:
                this.liveState.setValue(new NonDTRState(this.context));
                break;
            case OTResponseCode.UCP_NETWORK_CALL_FAILURE /* 18 */:
                this.liveState.setValue(new OptInState(this.context));
                break;
            case GattErrors.GATT_CONN_TERMINATE_PEER_USER /* 19 */:
                this.liveState.setValue(new BluetoothOffInactiveState(this.context));
                break;
            case WebToNativeBridgeBase.CLOSE_WAIT_ATTEMPTS /* 20 */:
                this.liveState.setValue(new UnlockSuccessState(this.context));
                break;
            case 21:
                MutableLiveData<DigitalKeyState> mutableLiveData4 = this.liveState;
                Context context4 = this.context;
                Intrinsics.checkNotNull(error);
                mutableLiveData4.setValue(new RetryUnlockState(context4, error));
                break;
            case 22:
                MutableLiveData<DigitalKeyState> mutableLiveData5 = this.liveState;
                Context context5 = this.context;
                Intrinsics.checkNotNull(error);
                mutableLiveData5.setValue(new HardStopUnlockState(context5, error));
                break;
            case 23:
                this.liveState.setValue(new AtWrongDoorState(this.context, error));
                break;
            case 24:
                MutableLiveData<DigitalKeyState> mutableLiveData6 = this.liveState;
                Context context6 = this.context;
                Intrinsics.checkNotNull(error);
                mutableLiveData6.setValue(new HardStopWrongDoorState(context6, error));
                break;
            case 25:
                this.liveState.setValue(new DeadBoltDoorState(this.context, error));
                break;
            case 26:
                MutableLiveData<DigitalKeyState> mutableLiveData7 = this.liveState;
                Context context7 = this.context;
                Intrinsics.checkNotNull(error);
                mutableLiveData7.setValue(new HardStopDeadBoltState(context7, error));
                break;
        }
    }

    private final DeviceActivationInfo deviceActivationInfo() {
        String systemVersion = this.deviceUtils.getSystemVersion();
        String deviceModel = this.deviceUtils.getDeviceModel();
        String deviceId = this.deviceUtils.getDeviceId();
        ResortReservation resortReservation = this.currentReservation;
        String userSwid = resortReservation != null ? resortReservation.getUserSwid() : null;
        Intrinsics.checkNotNull(userSwid);
        ResortReservation resortReservation2 = this.currentReservation;
        String userEmail = resortReservation2 != null ? resortReservation2.getUserEmail() : null;
        Intrinsics.checkNotNull(userEmail);
        return new DeviceActivationInfo("dk-plugin", systemVersion, deviceModel, deviceId, userSwid, userEmail);
    }
}
