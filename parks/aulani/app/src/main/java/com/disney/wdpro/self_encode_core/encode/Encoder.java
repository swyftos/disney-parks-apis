package com.disney.wdpro.self_encode_core.encode;

import android.app.Activity;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.Guest;
import com.disney.ore_self_encode_plugin.domain.SelfEncodeEventsKt;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.disney.wdpro.self_encode_core.adapters.DesfireEV1AdapterImpl;
import com.disney.wdpro.self_encode_core.extensions.IsoDepKt;
import com.disney.wdpro.self_encode_core.interfaces.EncodeRemote;
import com.disney.wdpro.self_encode_core.interfaces.EncodingStatus;
import com.disney.wdpro.self_encode_core.interfaces.NfcReaderModeDelegate;
import com.disney.wdpro.self_encode_core.services.dto.self_encode.ErrorCodes;
import com.disney.wdpro.self_encode_core.services.dto.self_encode.ErrorModel;
import com.disney.wdpro.self_encode_core.utils.AESEncryptionAndDecryption;
import com.disney.wdpro.self_encode_core.utils.EncodingUtils;
import com.disney.wdpro.self_encode_core.utils.PICCOperationsUtil;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: Encoder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 q2\u00020\u0001:\u0001qB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJN\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u00102\u001a\u00020/2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u00103\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u000105JL\u00106\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u00107JD\u00108\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u00109Jb\u0010:\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\f\u0012\n\u0018\u00010<j\u0004\u0018\u0001`=0;2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010?JV\u0010@\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010BJ\u0017\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0002\u0010FJ\u0017\u0010G\u001a\u00020\u001a2\b\u0010E\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0002\u0010HJ\u0010\u0010I\u001a\u00020\u001e2\u0006\u0010J\u001a\u00020\u001eH\u0002J\u0010\u0010K\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0002JN\u0010L\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010M\u001a\u00020N2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010OJL\u0010P\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010M\u001a\u00020N2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010QJL\u0010R\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010M\u001a\u00020N2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010QJ\u0006\u0010S\u001a\u00020%JD\u0010T\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u0010U\u001a\u00020V2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"ø\u0001\u0000¢\u0006\u0002\u0010WJF\u0010X\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u0001052\b\u0010M\u001a\u0004\u0018\u00010N2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"ø\u0001\u0000¢\u0006\u0002\u0010YJb\u0010Z\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\f\u0012\n\u0018\u00010<j\u0004\u0018\u0001`=0;2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010[\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010?JV\u0010\\\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001e2\u0006\u0010]\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010^JF\u0010_\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010`JN\u0010a\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010&J\u000e\u0010b\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\fJH\u0010c\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u0001052\b\u0010*\u001a\u0004\u0018\u00010+2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0007ø\u0001\u0000¢\u0006\u0002\u0010dJ<\u0010e\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u0001052\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"ø\u0001\u0000¢\u0006\u0002\u0010fJ>\u0010g\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u0001052\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0007ø\u0001\u0000¢\u0006\u0002\u0010fJ^\u0010h\u001a\u00020%2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010/2\u0010\b\u0002\u0010j\u001a\n\u0018\u00010<j\u0004\u0018\u0001`=H\u0007ø\u0001\u0000¢\u0006\u0002\u0010kJT\u0010l\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010m\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010nJV\u0010o\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002ø\u0001\u0000¢\u0006\u0002\u0010BR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006r"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/Encoder;", "", "nfcReaderModeDelegate", "Lcom/disney/wdpro/self_encode_core/interfaces/NfcReaderModeDelegate;", "aesEncryptionAndDecryption", "Lcom/disney/wdpro/self_encode_core/utils/AESEncryptionAndDecryption;", "desfireEV1AdapterImpl", "Lcom/disney/wdpro/self_encode_core/adapters/DesfireEV1AdapterImpl;", CommonsModule.IO_DISPATCHER, "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lcom/disney/wdpro/self_encode_core/interfaces/NfcReaderModeDelegate;Lcom/disney/wdpro/self_encode_core/utils/AESEncryptionAndDecryption;Lcom/disney/wdpro/self_encode_core/adapters/DesfireEV1AdapterImpl;Lkotlinx/coroutines/CoroutineDispatcher;)V", "encodeRemote", "Lcom/disney/wdpro/self_encode_core/interfaces/EncodeRemote;", "encoderScope", "Lkotlinx/coroutines/CoroutineScope;", "getIoDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "isoDep", "Landroid/nfc/tech/IsoDep;", "getIsoDep$annotations", "()V", "getIsoDep", "()Landroid/nfc/tech/IsoDep;", "setIsoDep", "(Landroid/nfc/tech/IsoDep;)V", SelfEncodeEventsKt.MANUFACTURER_ID_ATTRIBUTE, "", "nfcFlags", "", "authenticate", "", "trackInfo", "Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;", "onSendEncodingState", "Lkotlin/Function2;", "Lcom/disney/wdpro/self_encode_core/encode/EncoderState;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Landroid/nfc/tech/IsoDep;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lkotlin/jvm/functions/Function2;)[B", "communicate", "bytes", "configureIsoDep", "tag", "Landroid/nfc/Tag;", "connect", "", "createAuthenticateLogData", "Lcom/disney/wdpro/self_encode_core/encode/LogData;", NewRelicUtils.CODE_KEY, "Lcom/disney/wdpro/self_encode_core/encode/ErrorCode;", "createWriteLogData", "enableScanWithOutListener", "activity", "Landroid/app/Activity;", "encode", "(Ljava/lang/String;Landroid/nfc/tech/IsoDep;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lkotlin/jvm/functions/Function2;)Z", "encodePayload", "(Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lkotlin/jvm/functions/Function2;)Z", "encryptDataRandAB", "Lkotlin/Pair;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "firstAuthResponse", "(Ljava/lang/String;[BLcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lkotlin/jvm/functions/Function2;)Lkotlin/Pair;", "encryptRoundAShifted", "finalBytes", "(Ljava/lang/String;[BLandroid/nfc/tech/IsoDep;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lkotlin/jvm/functions/Function2;)[B", "getErrorCodeStatusCode", "Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorCodes;", "statusCode", "(Ljava/lang/Integer;)Lcom/disney/wdpro/self_encode_core/services/dto/self_encode/ErrorCodes;", "getErrorMessageFromStatusCode", "(Ljava/lang/Integer;)Ljava/lang/String;", "getFileOffsetSize", Guest.DATA, "getManufactureIdFromTag", "manageRetrieveTrackInfoSuccess", "trackResponse", "Lcom/disney/wdpro/self_encode_core/encode/TrackResponse;", "(Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lcom/disney/wdpro/self_encode_core/encode/TrackResponse;Lkotlin/jvm/functions/Function2;)Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;", "manageTrackResponseStatusEncoded", "(Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lcom/disney/wdpro/self_encode_core/encode/TrackResponse;Lkotlin/jvm/functions/Function2;)V", "manageTrackResponseStatusNotEncoded", "onCleared", "onTrackError", "error", "Lcom/disney/wdpro/self_encode_core/encode/TrackError;", "(Landroid/app/Activity;Lcom/disney/wdpro/self_encode_core/encode/TrackError;Lkotlin/jvm/functions/Function2;)V", "onTrackInfo", "(Landroid/app/Activity;Lcom/disney/wdpro/self_encode_core/encode/TrackResponse;Lkotlin/jvm/functions/Function2;)V", "prepareWritableData", "sessionKey", "retrieveDecryptedRoundB", "divKey", "(Ljava/lang/String;[B[BLcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lkotlin/jvm/functions/Function2;)[B", "retrieveDivKey", "(Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lkotlin/jvm/functions/Function2;)[B", "retrieveFirstAuthResponse", "setEncodeRemote", "startEncoderScan", "(Landroid/app/Activity;Landroid/nfc/Tag;Lkotlin/jvm/functions/Function2;)V", "startScan", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;)V", "stopScan", "updateEncodingStatus", "logData", "exception", "(Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/LogData;Ljava/lang/Exception;)V", "write", "roundBone", "(Ljava/lang/String;Landroid/nfc/tech/IsoDep;[BLcom/disney/wdpro/self_encode_core/encode/TrackInfo;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "writeBytes", "firstWriteCmd", "Companion", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class Encoder {
    private static final int BAD_REQUEST_STATUS_CODE = 400;
    private static final String ENCODE_PROCESS_FAILURE = "Unable to complete MB encode process";
    private static final int ISO_DEP_CONNECT_TIME_OUT = 15000;
    private static final int ISO_DEP_TIME_OUT = 5000;
    private static final String STATUS_ENCODED = "ENCODED";
    private static final String SUCCESS_AUTHENTICATION_CODE = "9100";
    private static final String SUCCESS_ENCODE_CODE = "00";
    private static final String SUCCESS_ENCODE_MESSAGE = "Media encoded successfully";
    private static final String TAG = "Encoder";
    private static final String TO_MANY_REQUEST_MESSAGE = "This MagicBand is having trouble connecting";
    private static final int TO_MAY_REQUEST_STATUS_CODE = 429;
    private static final String VISUAL_ID = "VISUAL_ID";
    private final AESEncryptionAndDecryption aesEncryptionAndDecryption;
    private final DesfireEV1AdapterImpl desfireEV1AdapterImpl;
    private EncodeRemote encodeRemote;
    private final CoroutineScope encoderScope;
    private final CoroutineDispatcher ioDispatcher;
    private IsoDep isoDep;
    private String muId;
    private final int nfcFlags;
    private final NfcReaderModeDelegate nfcReaderModeDelegate;

    public static /* synthetic */ void getIsoDep$annotations() {
    }

    @Inject
    public Encoder(NfcReaderModeDelegate nfcReaderModeDelegate, AESEncryptionAndDecryption aESEncryptionAndDecryption, DesfireEV1AdapterImpl desfireEV1AdapterImpl, @Named(CommonsModule.IO_DISPATCHER) CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(nfcReaderModeDelegate, "nfcReaderModeDelegate");
        Intrinsics.checkNotNullParameter(aESEncryptionAndDecryption, "aesEncryptionAndDecryption");
        Intrinsics.checkNotNullParameter(desfireEV1AdapterImpl, "desfireEV1AdapterImpl");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, CommonsModule.IO_DISPATCHER);
        this.nfcReaderModeDelegate = nfcReaderModeDelegate;
        this.aesEncryptionAndDecryption = aESEncryptionAndDecryption;
        this.desfireEV1AdapterImpl = desfireEV1AdapterImpl;
        this.ioDispatcher = coroutineDispatcher;
        this.encoderScope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.nfcFlags = 15;
    }

    public /* synthetic */ Encoder(NfcReaderModeDelegate nfcReaderModeDelegate, AESEncryptionAndDecryption aESEncryptionAndDecryption, DesfireEV1AdapterImpl desfireEV1AdapterImpl, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(nfcReaderModeDelegate, aESEncryptionAndDecryption, desfireEV1AdapterImpl, (i & 8) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    public final CoroutineDispatcher getIoDispatcher() {
        return this.ioDispatcher;
    }

    public final IsoDep getIsoDep() {
        return this.isoDep;
    }

    public final void setIsoDep(IsoDep isoDep) {
        this.isoDep = isoDep;
    }

    public final void setEncodeRemote(EncodeRemote encodeRemote) {
        Intrinsics.checkNotNullParameter(encodeRemote, "encodeRemote");
        this.encodeRemote = encodeRemote;
    }

    public final void startScan(final Activity activity, final Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        this.nfcReaderModeDelegate.enableReaderMode(activity, this.nfcFlags, new Function0<Unit>() { // from class: com.disney.wdpro.self_encode_core.encode.Encoder.startScan.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m509invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.Encoder$startScan$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: Encoder.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
            @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$startScan$1$1", f = "Encoder.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
            static final class C00191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Function2<EncoderState, Continuation<? super Unit>, Object> $onSendEncodingState;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C00191(Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C00191> continuation) {
                    super(2, continuation);
                    this.$onSendEncodingState = function2;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00191(this.$onSendEncodingState, continuation);
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        LogData logDataNfcDisable = LogData.INSTANCE.nfcDisable();
                        Function2<EncoderState, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                        EncoderState.NfcDisabled nfcDisabled = new EncoderState.NfcDisabled(new ErrorModel(logDataNfcDisable.getEvent().name(), null, null, LogData.toMap$default(logDataNfcDisable, null, 1, null), 6, null));
                        this.label = 1;
                        if (function2.invoke(nfcDisabled, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m509invoke() {
                BuildersKt.launch$default(Encoder.this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C00191(onSendEncodingState, null), 3, (Object) null);
            }
        }, new Function1<Tag, Unit>() { // from class: com.disney.wdpro.self_encode_core.encode.Encoder.startScan.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Tag) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Tag tag) {
                Encoder.this.startEncoderScan(activity, tag, onSendEncodingState);
            }
        });
    }

    public final void startEncoderScan(Activity activity, Tag tag, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        try {
            if (tag == null) {
                throw new SelfEncodeException(LogData.INSTANCE.noNfcTag());
            }
            configureIsoDep(tag);
            String manufactureIdFromTag = getManufactureIdFromTag(tag);
            this.muId = manufactureIdFromTag;
            BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01451(manufactureIdFromTag, null), 3, (Object) null);
        } catch (SelfEncodeException e) {
            updateEncodingStatus$default(this, onSendEncodingState, null, e.getLogData(), e, 2, null);
            stopScan(activity, onSendEncodingState);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.Encoder$startEncoderScan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Encoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$startEncoderScan$1", f = "Encoder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $muId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01451(String str, Continuation<? super C01451> continuation) {
            super(2, continuation);
            this.$muId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Encoder.this.new C01451(this.$muId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EncodeRemote encodeRemote = Encoder.this.encodeRemote;
                if (encodeRemote != null) {
                    encodeRemote.retrieveTrackInfo(this.$muId);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void onTrackInfo(Activity activity, TrackResponse trackResponse, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        if (trackResponse != null) {
            try {
                TrackInfo trackInfo = new TrackInfo(trackResponse.getDiversifiedKey(), trackResponse.getRfidData());
                String str = this.muId;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                TrackInfo trackInfoManageRetrieveTrackInfoSuccess = manageRetrieveTrackInfoSuccess(str, trackInfo, trackResponse, onSendEncodingState);
                if (trackInfoManageRetrieveTrackInfoSuccess != null) {
                    String str3 = this.muId;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    if (encodePayload(str2, trackInfoManageRetrieveTrackInfoSuccess, onSendEncodingState)) {
                        updateEncodingStatus$default(this, onSendEncodingState, this.muId, null, null, 12, null);
                        BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01441(onSendEncodingState, this, null), 3, (Object) null);
                    }
                }
            } catch (SelfEncodeException e) {
                updateEncodingStatus$default(this, onSendEncodingState, null, e.getLogData(), e, 2, null);
                stopScan(activity, onSendEncodingState);
                return;
            }
        }
        stopScan(activity, onSendEncodingState);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.Encoder$onTrackInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Encoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$onTrackInfo$1", f = "Encoder.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    static final class C01441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<EncoderState, Continuation<? super Unit>, Object> $onSendEncodingState;
        int label;
        final /* synthetic */ Encoder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01441(Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> function2, Encoder encoder, Continuation<? super C01441> continuation) {
            super(2, continuation);
            this.$onSendEncodingState = function2;
            this.this$0 = encoder;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01441(this.$onSendEncodingState, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<EncoderState, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                EncoderState.Success success = new EncoderState.Success(this.this$0.muId);
                this.label = 1;
                if (function2.invoke(success, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void onTrackError(Activity activity, TrackError error, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        try {
            int errorCode = error.getErrorCode();
            LogData logData = new LogData(LogEvents.INFO, ErrorCode.RX, Integer.valueOf(errorCode), null, null, this.muId, null, getErrorMessageFromStatusCode(Integer.valueOf(errorCode)), null, null, ErrorType.TRACK, 856, null);
            BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01431(onSendEncodingState, new ErrorModel(logData.getEvent().name(), null, getErrorCodeStatusCode(Integer.valueOf(errorCode)), LogData.toMap$default(logData, null, 1, null), 2, null), null), 3, (Object) null);
            stopScan(activity, onSendEncodingState);
        } catch (SelfEncodeException e) {
            updateEncodingStatus$default(this, onSendEncodingState, null, e.getLogData(), e, 2, null);
            stopScan(activity, onSendEncodingState);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.Encoder$onTrackError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Encoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$onTrackError$1", f = "Encoder.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    static final class C01431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ErrorModel $errorModel;
        final /* synthetic */ Function2<EncoderState, Continuation<? super Unit>, Object> $onSendEncodingState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01431(Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> function2, ErrorModel errorModel, Continuation<? super C01431> continuation) {
            super(2, continuation);
            this.$onSendEncodingState = function2;
            this.$errorModel = errorModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01431(this.$onSendEncodingState, this.$errorModel, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<EncoderState, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                EncoderState.ServerError serverError = new EncoderState.ServerError(this.$errorModel);
                this.label = 1;
                if (function2.invoke(serverError, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final TrackInfo manageRetrieveTrackInfoSuccess(String muId, TrackInfo trackInfo, TrackResponse trackResponse, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        if (trackResponse.isAssociated()) {
            if (trackResponse.isValidResponse()) {
                return trackInfo;
            }
            EncodingDetails encodingDetails = trackResponse.getEncodingDetails();
            if (!Intrinsics.areEqual(encodingDetails != null ? encodingDetails.getEncodingStatus() : null, STATUS_ENCODED)) {
                manageTrackResponseStatusNotEncoded(muId, trackInfo, trackResponse, onSendEncodingState);
            } else {
                manageTrackResponseStatusEncoded(muId, trackInfo, trackResponse, onSendEncodingState);
            }
            return null;
        }
        BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01401(onSendEncodingState, muId, trackResponse, null), 3, (Object) null);
        return null;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.Encoder$manageRetrieveTrackInfoSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Encoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$manageRetrieveTrackInfoSuccess$1", f = "Encoder.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
    static final class C01401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $muId;
        final /* synthetic */ Function2<EncoderState, Continuation<? super Unit>, Object> $onSendEncodingState;
        final /* synthetic */ TrackResponse $trackResponse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01401(Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> function2, String str, TrackResponse trackResponse, Continuation<? super C01401> continuation) {
            super(2, continuation);
            this.$onSendEncodingState = function2;
            this.$muId = str;
            this.$trackResponse = trackResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01401(this.$onSendEncodingState, this.$muId, this.$trackResponse, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005a  */
        public final Object invokeSuspend(Object obj) {
            String value;
            List<MediaIdentifier> mediaIdentifiers;
            MediaIdentifier mediaIdentifier;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<EncoderState, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                String str = this.$muId;
                MediaDetails mediaDetails = this.$trackResponse.getMediaDetails();
                if (mediaDetails == null || (mediaIdentifiers = mediaDetails.getMediaIdentifiers()) == null) {
                    value = null;
                } else {
                    Iterator<T> it = mediaIdentifiers.iterator();
                    do {
                        if (!it.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        mediaIdentifier = (MediaIdentifier) it.next();
                    } while (!Intrinsics.areEqual(mediaIdentifier.getType(), Encoder.VISUAL_ID));
                    if (mediaIdentifier != null) {
                        value = mediaIdentifier.getValue();
                    } else {
                        value = null;
                    }
                }
                MediaDetails mediaDetails2 = this.$trackResponse.getMediaDetails();
                EncoderState.NoBandAssociated noBandAssociated = new EncoderState.NoBandAssociated(str, value, mediaDetails2 != null ? mediaDetails2.getMediaProductId() : null);
                this.label = 1;
                if (function2.invoke(noBandAssociated, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void manageTrackResponseStatusNotEncoded(String muId, TrackInfo trackInfo, TrackResponse trackResponse, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        String encodingMessage;
        String encodingMessage2;
        LogEvents logEvents = LogEvents.ENCODE_STATUS;
        ErrorCode errorCode = ErrorCode.RX;
        EncodingDetails encodingDetails = trackResponse.getEncodingDetails();
        String str = ENCODE_PROCESS_FAILURE;
        LogData logData = new LogData(logEvents, errorCode, null, trackInfo, null, muId, null, (encodingDetails == null || (encodingMessage2 = encodingDetails.getEncodingMessage()) == null) ? ENCODE_PROCESS_FAILURE : encodingMessage2, null, EncodeStatus.NOT_ASSOCIATED, null, 1364, null);
        String strName = logData.getEvent().name();
        EncodingDetails encodingDetails2 = trackResponse.getEncodingDetails();
        if (encodingDetails2 != null && (encodingMessage = encodingDetails2.getEncodingMessage()) != null) {
            str = encodingMessage;
        }
        BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01421(onSendEncodingState, new ErrorModel(strName, str, trackResponse.isAssociated() ? ErrorCodes.SERVER_ERROR : ErrorCodes.MEDIA_CONNECTION, LogData.toMap$default(logData, null, 1, null)), null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.Encoder$manageTrackResponseStatusNotEncoded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Encoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$manageTrackResponseStatusNotEncoded$1", f = "Encoder.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
    static final class C01421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ErrorModel $errorModel;
        final /* synthetic */ Function2<EncoderState, Continuation<? super Unit>, Object> $onSendEncodingState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01421(Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> function2, ErrorModel errorModel, Continuation<? super C01421> continuation) {
            super(2, continuation);
            this.$onSendEncodingState = function2;
            this.$errorModel = errorModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01421(this.$onSendEncodingState, this.$errorModel, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<EncoderState, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                EncoderState.Error error = new EncoderState.Error(this.$errorModel);
                this.label = 1;
                if (function2.invoke(error, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void manageTrackResponseStatusEncoded(String muId, TrackInfo trackInfo, TrackResponse trackResponse, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        String encodingMessage;
        LogEvents logEvents = LogEvents.ENCODE_STATUS;
        ErrorCode errorCode = ErrorCode.RX;
        EncodingDetails encodingDetails = trackResponse.getEncodingDetails();
        if (encodingDetails == null || (encodingMessage = encodingDetails.getEncodingMessage()) == null) {
            encodingMessage = ENCODE_PROCESS_FAILURE;
        }
        new LogData(logEvents, errorCode, null, trackInfo, null, muId, null, encodingMessage, null, EncodeStatus.ALREADY_ENCODED, null, 1364, null);
        BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01411(onSendEncodingState, muId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.Encoder$manageTrackResponseStatusEncoded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Encoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$manageTrackResponseStatusEncoded$1", f = "Encoder.kt", i = {}, l = {287}, m = "invokeSuspend", n = {}, s = {})
    static final class C01411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $muId;
        final /* synthetic */ Function2<EncoderState, Continuation<? super Unit>, Object> $onSendEncodingState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01411(Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> function2, String str, Continuation<? super C01411> continuation) {
            super(2, continuation);
            this.$onSendEncodingState = function2;
            this.$muId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01411(this.$onSendEncodingState, this.$muId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<EncoderState, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                EncoderState.Success success = new EncoderState.Success(this.$muId);
                this.label = 1;
                if (function2.invoke(success, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final String getErrorMessageFromStatusCode(Integer statusCode) {
        if (statusCode != null && statusCode.intValue() == TO_MAY_REQUEST_STATUS_CODE) {
            return TO_MANY_REQUEST_MESSAGE;
        }
        return (statusCode != null && statusCode.intValue() == 400) ? TO_MANY_REQUEST_MESSAGE : ENCODE_PROCESS_FAILURE;
    }

    private final ErrorCodes getErrorCodeStatusCode(Integer statusCode) {
        return ((statusCode != null && statusCode.intValue() == TO_MAY_REQUEST_STATUS_CODE) || (statusCode != null && statusCode.intValue() == 400)) ? ErrorCodes.MEDIA_CONNECTION : ErrorCodes.SERVER_ERROR;
    }

    public final void configureIsoDep(Tag tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IsoDep isoDep = IsoDep.get(tag);
        isoDep.setTimeout(5000);
        this.isoDep = isoDep;
    }

    private final String getManufactureIdFromTag(Tag tag) {
        EncodingUtils encodingUtils = EncodingUtils.INSTANCE;
        byte[] id = tag.getId();
        Intrinsics.checkNotNullExpressionValue(id, "tag.id");
        String decimalString = EncodingUtils.INSTANCE.toDecimalString(encodingUtils.bytesReverse(id));
        Log.d(TAG, "MUID Decimal Value: " + decimalString);
        Log.d(TAG, "MUID Hex Value: " + EncodingUtils.INSTANCE.byteArrayToHexString(tag.getId()));
        return decimalString;
    }

    public static /* synthetic */ void updateEncodingStatus$default(Encoder encoder, Function2 function2, String str, LogData logData, Exception exc, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            logData = null;
        }
        if ((i & 8) != 0) {
            exc = null;
        }
        encoder.updateEncodingStatus(function2, str, logData, exc);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.self_encode_core.encode.Encoder$updateEncodingStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Encoder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$updateEncodingStatus$1", f = "Encoder.kt", i = {0, 0}, l = {349}, m = "invokeSuspend", n = {"encodingStatus", MessagingConstants.Inbox.UIKeys.MESSAGE}, s = {"L$0", "L$1"})
    static final class C01501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $exception;
        final /* synthetic */ LogData $logData;
        final /* synthetic */ String $muId;
        final /* synthetic */ Function2<EncoderState, Continuation<? super Unit>, Object> $onSendEncodingState;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ Encoder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01501(LogData logData, Exception exc, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> function2, String str, Encoder encoder, Continuation<? super C01501> continuation) {
            super(2, continuation);
            this.$logData = logData;
            this.$exception = exc;
            this.$onSendEncodingState = function2;
            this.$muId = str;
            this.this$0 = encoder;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01501(this.$logData, this.$exception, this.$onSendEncodingState, this.$muId, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            EncodingStatus encodingStatus;
            String exceptionType;
            String str;
            EncodeRemote encodeRemote;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                encodingStatus = this.$logData != null ? EncodingStatus.FailedToEncode : EncodingStatus.Encoded;
                LogData logData = this.$logData;
                if (logData != null) {
                    exceptionType = logData.getExceptionType();
                    if (exceptionType == null) {
                        exceptionType = "Failed to encode media: " + this.$exception;
                    }
                } else {
                    exceptionType = Encoder.SUCCESS_ENCODE_MESSAGE;
                }
                if (this.$logData != null) {
                    ErrorModel errorModel = new ErrorModel(this.$logData.getEvent().name(), null, null, LogData.toMap$default(this.$logData, null, 1, null), 6, null);
                    Function2<EncoderState, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                    EncoderState.Error error = new EncoderState.Error(errorModel);
                    this.L$0 = encodingStatus;
                    this.L$1 = exceptionType;
                    this.label = 1;
                    if (function2.invoke(error, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = exceptionType;
                }
                if (this.$muId != null && (encodeRemote = this.this$0.encodeRemote) != null) {
                    encodeRemote.updateEncodingStatus(this.$muId, encodingStatus, exceptionType);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$1;
            encodingStatus = (EncodingStatus) this.L$0;
            ResultKt.throwOnFailure(obj);
            exceptionType = str;
            if (this.$muId != null) {
                encodeRemote.updateEncodingStatus(this.$muId, encodingStatus, exceptionType);
            }
            return Unit.INSTANCE;
        }
    }

    public final void updateEncodingStatus(Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState, String muId, LogData logData, Exception exception) {
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        BuildersKt.launch$default(this.encoderScope, (CoroutineContext) null, (CoroutineStart) null, new C01501(logData, exception, onSendEncodingState, muId, this, null), 3, (Object) null);
    }

    public final void stopScan(Activity activity, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        try {
            this.nfcReaderModeDelegate.enableReaderMode(activity, this.nfcFlags, new Function0<Unit>() { // from class: com.disney.wdpro.self_encode_core.encode.Encoder.stopScan.1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m510invoke() {
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m510invoke();
                    return Unit.INSTANCE;
                }
            }, new Function1<Tag, Unit>() { // from class: com.disney.wdpro.self_encode_core.encode.Encoder.stopScan.2
                public final void invoke(Tag tag) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Tag) obj);
                    return Unit.INSTANCE;
                }
            });
        } catch (SelfEncodeException e) {
            updateEncodingStatus$default(this, onSendEncodingState, null, e.getLogData(), e, 2, null);
        }
    }

    public final void onCleared() {
        this.nfcReaderModeDelegate.onCleared();
        CoroutineScopeKt.cancel$default(this.encoderScope, (CancellationException) null, 1, (Object) null);
        this.encodeRemote = null;
        this.isoDep = null;
    }

    public final void enableScanWithOutListener(Activity activity) {
        this.nfcReaderModeDelegate.enableReaderMode(activity, this.nfcFlags, new Function0<Unit>() { // from class: com.disney.wdpro.self_encode_core.encode.Encoder.enableScanWithOutListener.1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m508invoke() {
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m508invoke();
                return Unit.INSTANCE;
            }
        }, new Function1<Tag, Unit>() { // from class: com.disney.wdpro.self_encode_core.encode.Encoder.enableScanWithOutListener.2
            public final void invoke(Tag tag) {
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Tag) obj);
                return Unit.INSTANCE;
            }
        });
    }

    private final boolean encodePayload(String muId, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) throws SelfEncodeException {
        IsoDep isoDepNotNull = IsoDepKt.notNull(this.isoDep);
        boolean zEncode = encode(muId, isoDepNotNull, trackInfo, onSendEncodingState);
        try {
            Result.Companion companion = Result.Companion;
            Encoder encoder = this;
            isoDepNotNull.close();
            Result.constructor-impl(Unit.INSTANCE);
            return zEncode;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
            return zEncode;
        }
    }

    private final boolean encode(String muId, IsoDep isoDep, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        if (!connect(isoDep)) {
            updateEncodingStatus$default(this, onSendEncodingState, muId, new LogData(LogEvents.SELECT, ErrorCode.NoNfcTagConnection, null, trackInfo, null, null, null, null, null, null, null, 2036, null), null, 8, null);
            return false;
        }
        try {
            byte[] bArrCommunicate = communicate(EncodingUtils.INSTANCE.getSELECT_APP_CMD_APDU(), isoDep);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(bArrCommunicate[0])}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            Log.d(TAG, str);
            byte[] bArrAuthenticate = authenticate(muId, isoDep, trackInfo, onSendEncodingState);
            if (bArrAuthenticate == null) {
                return false;
            }
            String strWrite = write(muId, isoDep, bArrAuthenticate, trackInfo, onSendEncodingState);
            Log.d(TAG, "WriteStatus: " + strWrite);
            if (Intrinsics.areEqual(strWrite, SUCCESS_ENCODE_CODE)) {
                return true;
            }
            LogData logData = new LogData(LogEvents.WRITE, ErrorCode.EncodeWriteFailed, null, trackInfo, strWrite, null, null, null, null, null, null, 2020, null);
            updateEncodingStatus(onSendEncodingState, muId, logData, new SelfEncodeException(logData));
            return false;
        } catch (Exception e) {
            updateEncodingStatus(onSendEncodingState, muId, createAuthenticateLogData(ErrorCode.FirstAuthCommandFailed, trackInfo), e);
            return false;
        }
    }

    public final boolean connect(IsoDep isoDep) {
        Intrinsics.checkNotNullParameter(isoDep, "isoDep");
        try {
            isoDep.connect();
            isoDep.setTimeout(15000);
            return isoDep.isConnected();
        } catch (Exception unused) {
            return false;
        }
    }

    private final byte[] authenticate(String muId, IsoDep isoDep, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        byte[] bArrRetrieveDecryptedRoundB;
        byte[] bArrRetrieveFirstAuthResponse = retrieveFirstAuthResponse(muId, isoDep, trackInfo, onSendEncodingState);
        if (bArrRetrieveFirstAuthResponse == null) {
            return null;
        }
        Log.d(TAG, "AUTH ONE RESPONSE: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrRetrieveFirstAuthResponse));
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArrRetrieveFirstAuthResponse, 0, bArrRetrieveFirstAuthResponse.length - 2);
        Log.d(TAG, "AUTH ONE WITHOUT 2 LAST BYTES: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrCopyOfRange));
        byte[] bArrRetrieveDivKey = retrieveDivKey(muId, trackInfo, onSendEncodingState);
        Log.d(TAG, "DIVKEY: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrRetrieveDivKey));
        if (bArrRetrieveDivKey == null || (bArrRetrieveDecryptedRoundB = retrieveDecryptedRoundB(muId, bArrCopyOfRange, bArrRetrieveDivKey, trackInfo, onSendEncodingState)) == null) {
            return null;
        }
        Log.d(TAG, "ROUNDB ONE DECRYPTED: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrRetrieveDecryptedRoundB));
        Log.d(TAG, "ROUNDB ONE ROTATED: " + EncodingUtils.INSTANCE.byteArrayToHexString(EncodingUtils.INSTANCE.rotateFirstByteToEnd(bArrRetrieveDecryptedRoundB)));
        Log.d(TAG, "RANDA DEFAULT: " + EncodingUtils.INSTANCE.byteArrayToHexString(EncodingUtils.INSTANCE.getRAND_A_BYTES_DEFAULT()));
        Log.d(TAG, "RANDA AND RANDB CONCAT: ");
        Pair<byte[], Exception> pairEncryptDataRandAB = encryptDataRandAB(muId, bArrCopyOfRange, trackInfo, onSendEncodingState);
        byte[] bArr = (byte[]) pairEncryptDataRandAB.component1();
        if (((Exception) pairEncryptDataRandAB.component2()) != null) {
            return null;
        }
        Log.d(TAG, "ENCRYPTED RANDA AND RANDB: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArr));
        byte[] bArrConcatBytes = EncodingUtils.INSTANCE.concatBytes(EncodingUtils.INSTANCE.getAUTH_TWO_CMD_APDU(), bArr);
        Log.d(TAG, "AUTH TWO COMMAND WITH DATA: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrConcatBytes));
        byte[] bArrConcatBytes2 = EncodingUtils.INSTANCE.concatBytes(bArrConcatBytes, EncodingUtils.INSTANCE.getLE_BYTES());
        Log.d(TAG, "AUTH TWO COMMAND WITH DATA: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrConcatBytes2));
        byte[] bArrEncryptRoundAShifted = encryptRoundAShifted(muId, bArrConcatBytes2, isoDep, trackInfo, onSendEncodingState);
        if (bArrEncryptRoundAShifted == null) {
            return null;
        }
        Log.d(TAG, "RandA Shifted Encrypted: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrEncryptRoundAShifted));
        byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(bArrEncryptRoundAShifted, bArrEncryptRoundAShifted.length - 2, bArrEncryptRoundAShifted.length);
        Log.d(TAG, "RandA Encrypted Shifted Response Code: " + bArrCopyOfRange2);
        if (Intrinsics.areEqual(EncodingUtils.INSTANCE.byteArrayToHexString(bArrCopyOfRange2), SUCCESS_AUTHENTICATION_CODE)) {
            return bArrRetrieveDecryptedRoundB;
        }
        updateEncodingStatus$default(this, onSendEncodingState, muId, new LogData(LogEvents.AUTHENTICATE, ErrorCode.CouldNotAuthenticate, null, null, null, null, null, null, null, null, null, 2044, null), null, 8, null);
        return null;
    }

    private final byte[] retrieveFirstAuthResponse(String muId, IsoDep isoDep, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return communicate(EncodingUtils.INSTANCE.getAUTH_ONE_CMD_APDU(), isoDep);
        } catch (Exception e) {
            updateEncodingStatus(onSendEncodingState, muId, createAuthenticateLogData(ErrorCode.FirstAuthCommandFailed, trackInfo), e);
            return null;
        }
    }

    private final byte[] retrieveDivKey(String muId, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return EncodingUtils.INSTANCE.hexStringToByteArray(trackInfo.getDiversifiedKey());
        } catch (Exception e) {
            updateEncodingStatus(onSendEncodingState, muId, createAuthenticateLogData(ErrorCode.FirstAuthCommandFailed, trackInfo), e);
            return null;
        }
    }

    private final byte[] retrieveDecryptedRoundB(String muId, byte[] firstAuthResponse, byte[] divKey, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return this.aesEncryptionAndDecryption.symmetricDecryptForAuthenticateAES(firstAuthResponse, null, divKey);
        } catch (Exception e) {
            updateEncodingStatus(onSendEncodingState, muId, createAuthenticateLogData(ErrorCode.AuthSymmetricDecryptionFailed, trackInfo), e);
            return null;
        }
    }

    private final Pair<byte[], Exception> encryptDataRandAB(String muId, byte[] firstAuthResponse, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return new Pair<>(EncodingUtils.INSTANCE.hexStringToByteArray((String) this.desfireEV1AdapterImpl.computedRndAndB(trackInfo.getDiversifiedKey(), EncodingUtils.INSTANCE.byteArrayToHexString(firstAuthResponse))), (Object) null);
        } catch (Exception e) {
            updateEncodingStatus(onSendEncodingState, muId, createAuthenticateLogData(ErrorCode.CouldNotComputeAuthEncryption, trackInfo), e);
            return new Pair<>((Object) null, e);
        }
    }

    private final byte[] encryptRoundAShifted(String muId, byte[] finalBytes, IsoDep isoDep, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return communicate(finalBytes, isoDep);
        } catch (Exception e) {
            updateEncodingStatus(onSendEncodingState, muId, createAuthenticateLogData(ErrorCode.SecondAuthCommandFailed, trackInfo), e);
            return null;
        }
    }

    private final LogData createAuthenticateLogData(ErrorCode errorCode, TrackInfo trackInfo) {
        return new LogData(LogEvents.AUTHENTICATE, errorCode, null, trackInfo, null, null, null, null, null, null, null, 2036, null);
    }

    private final String write(String muId, IsoDep isoDep, byte[] roundBone, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Log.d(TAG, "------------------ write ------------------");
        Log.d(TAG, "roundBone: " + EncodingUtils.INSTANCE.byteArrayToHexString(roundBone));
        byte[] sessionKey = this.desfireEV1AdapterImpl.getSessionKey(PICCOperationsUtil.RAND_A_BYTES_DEFAULT, roundBone);
        Log.d(TAG, "SessionKey: " + EncodingUtils.INSTANCE.byteArrayToHexString(sessionKey));
        byte[] bArrHexStringToByteArray = EncodingUtils.INSTANCE.hexStringToByteArray(trackInfo.getRfidData());
        Log.d(TAG, "trackData: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrHexStringToByteArray));
        byte[] fileOffsetSize = getFileOffsetSize(bArrHexStringToByteArray);
        Log.d(TAG, "size: " + EncodingUtils.INSTANCE.byteArrayToHexString(fileOffsetSize));
        Log.d(TAG, "cmdSize: " + EncodingUtils.INSTANCE.byteArrayToHexString(EncodingUtils.INSTANCE.concatBytes(EncodingUtils.INSTANCE.getWRITE(), fileOffsetSize)));
        Intrinsics.checkNotNullExpressionValue(sessionKey, "sessionKey");
        Pair<byte[], Exception> pairPrepareWritableData = prepareWritableData(muId, sessionKey, trackInfo, onSendEncodingState);
        byte[] bArr = (byte[]) pairPrepareWritableData.component1();
        if (((Exception) pairPrepareWritableData.component2()) != null) {
            return "";
        }
        Log.d(TAG, "writeData: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArr));
        Log.d(TAG, "firstChunkOfData: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArr));
        byte[] bArrConcatBytes = EncodingUtils.INSTANCE.concatBytes(fileOffsetSize, bArr);
        Log.d(TAG, "trackDataAndOffset: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrConcatBytes));
        byte[] bArrConcatBytes2 = EncodingUtils.INSTANCE.concatBytes(EncodingUtils.INSTANCE.getWRITE_CMD(), bArrConcatBytes);
        Log.d(TAG, "writeCmdWithData: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrConcatBytes2));
        byte[] bArrConcatBytes3 = EncodingUtils.INSTANCE.concatBytes(bArrConcatBytes2, EncodingUtils.INSTANCE.getLE_BYTES());
        Log.d(TAG, "First write command: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrConcatBytes3));
        byte[] bArrWriteBytes = writeBytes(muId, bArrConcatBytes3, isoDep, trackInfo, onSendEncodingState);
        if (bArrWriteBytes == null) {
            return "";
        }
        Log.d(TAG, "First Write Response String: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrWriteBytes));
        Log.d(TAG, "Data String: " + EncodingUtils.INSTANCE.byteArrayToHexString(bArrWriteBytes));
        return StringsKt.takeLast(EncodingUtils.INSTANCE.byteArrayToHexString(bArrWriteBytes), 2);
    }

    private final Pair<byte[], Exception> prepareWritableData(String muId, byte[] sessionKey, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return new Pair<>(this.desfireEV1AdapterImpl.prepareWritableData(EncodingUtils.INSTANCE.hexStringToByteArray(trackInfo.getRfidData()), sessionKey), (Object) null);
        } catch (Exception e) {
            updateEncodingStatus(onSendEncodingState, muId, createWriteLogData(trackInfo), e);
            return new Pair<>((Object) null, e);
        }
    }

    private final byte[] writeBytes(String muId, byte[] firstWriteCmd, IsoDep isoDep, TrackInfo trackInfo, Function2<? super EncoderState, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return communicate(firstWriteCmd, isoDep);
        } catch (Exception e) {
            updateEncodingStatus(onSendEncodingState, muId, createWriteLogData(trackInfo), e);
            return null;
        }
    }

    private final LogData createWriteLogData(TrackInfo trackInfo) {
        return new LogData(LogEvents.WRITE, ErrorCode.EncodeFailed, null, trackInfo, null, null, null, null, null, null, null, 2036, null);
    }

    private final byte[] getFileOffsetSize(byte[] data) {
        return EncodingUtils.INSTANCE.concatBytes(EncodingUtils.INSTANCE.getFILE_OFFSET(), EncodingUtils.INSTANCE.concatBytes(EncodingUtils.INSTANCE.hexStringToByteArray(Integer.toHexString(data.length)), new byte[]{0, 0}));
    }

    public final byte[] communicate(byte[] bytes, IsoDep isoDep) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(isoDep, "isoDep");
        byte[] bArrTransceive = isoDep.transceive(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrTransceive, "response");
        return bArrTransceive;
    }
}
