package com.disney.wdpro.self_encode_core.encode;

import android.app.Activity;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import b80.ErrorModel;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.Arrays;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 o2\u00020\u0001:\u0001pB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJM\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJE\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 JU\u0010#\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b#\u0010$Ja\u0010(\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\f\u0012\n\u0018\u00010&j\u0004\u0018\u0001`'0%2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b(\u0010)JU\u0010+\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b0\u00101JS\u00103\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b3\u00104Ja\u00106\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\f\u0012\n\u0018\u00010&j\u0004\u0018\u0001`'0%2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b6\u0010)JU\u00108\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0002¢\u0006\u0004\b8\u0010,J\u0017\u00109\u001a\u00020/2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001bH\u0002¢\u0006\u0004\b<\u0010=J\u0015\u0010@\u001a\u00020\u00192\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ9\u0010D\u001a\u00020\u00192\u0006\u0010C\u001a\u00020B2\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016¢\u0006\u0004\bD\u0010EJE\u0010F\u001a\u00020\u00192\u0006\u0010C\u001a\u00020B2\b\u0010\r\u001a\u0004\u0018\u00010\f2\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0007¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\bH\u0010IJ]\u0010L\u001a\u00020\u00192\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00162\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010/2\u0010\b\u0002\u0010K\u001a\n\u0018\u00010&j\u0004\u0018\u0001`'H\u0007¢\u0006\u0004\bL\u0010MJ;\u0010N\u001a\u00020\u00192\u0006\u0010C\u001a\u00020B2\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0007¢\u0006\u0004\bN\u0010EJ\u0015\u0010O\u001a\u00020\u00192\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bO\u0010PJC\u0010R\u001a\u00020Q2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0007¢\u0006\u0004\bR\u0010SJK\u0010T\u001a\u00020Q2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0007¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020Q2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\bV\u0010WJ\u001f\u0010Y\u001a\u00020\u001b2\u0006\u0010X\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010[R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\\R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010]R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR*\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010d\u0012\u0004\bi\u0010j\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010n¨\u0006q"}, d2 = {"Lcom/disney/wdpro/self_encode_core/encode/e;", "", "La80/c;", "nfcReaderModeDelegate", "Lc80/a;", "aesEncryptionAndDecryption", "Lx70/a;", "desfireEV1AdapterImpl", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(La80/c;Lc80/a;Lx70/a;Lkotlinx/coroutines/l0;)V", "Landroid/nfc/Tag;", "tag", "", "r", "(Landroid/nfc/Tag;)Ljava/lang/String;", "muId", "Landroid/nfc/tech/IsoDep;", "isoDep", "Lcom/disney/wdpro/self_encode_core/encode/l;", "trackInfo", "Lkotlin/Function2;", "Lcom/disney/wdpro/self_encode_core/encode/f;", "Lkotlin/coroutines/Continuation;", "", "onSendEncodingState", "", "f", "(Ljava/lang/String;Landroid/nfc/tech/IsoDep;Lcom/disney/wdpro/self_encode_core/encode/l;Lkotlin/jvm/functions/Function2;)[B", "v", "u", "(Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/l;Lkotlin/jvm/functions/Function2;)[B", "firstAuthResponse", "divKey", "t", "(Ljava/lang/String;[B[BLcom/disney/wdpro/self_encode_core/encode/l;Lkotlin/jvm/functions/Function2;)[B", "Lkotlin/Pair;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "o", "(Ljava/lang/String;[BLcom/disney/wdpro/self_encode_core/encode/l;Lkotlin/jvm/functions/Function2;)Lkotlin/Pair;", "finalBytes", "p", "(Ljava/lang/String;[BLandroid/nfc/tech/IsoDep;Lcom/disney/wdpro/self_encode_core/encode/l;Lkotlin/jvm/functions/Function2;)[B", "Lcom/disney/wdpro/self_encode_core/encode/h;", "errorCode", "Lcom/disney/wdpro/self_encode_core/encode/i;", "j", "(Lcom/disney/wdpro/self_encode_core/encode/h;Lcom/disney/wdpro/self_encode_core/encode/l;)Lcom/disney/wdpro/self_encode_core/encode/i;", "roundBone", "G", "(Ljava/lang/String;Landroid/nfc/tech/IsoDep;[BLcom/disney/wdpro/self_encode_core/encode/l;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "sessionKey", "s", "firstWriteCmd", "H", "k", "(Lcom/disney/wdpro/self_encode_core/encode/l;)Lcom/disney/wdpro/self_encode_core/encode/i;", "data", "q", "([B)[B", "La80/a;", "encodeRemote", "w", "(La80/a;)V", "Landroid/app/Activity;", "activity", "y", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;)V", "x", "(Landroid/app/Activity;Landroid/nfc/Tag;Lkotlin/jvm/functions/Function2;)V", "h", "(Landroid/nfc/Tag;)V", "logData", "exception", "E", "(Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/i;Ljava/lang/Exception;)V", "B", "l", "(Landroid/app/Activity;)V", "", "n", "(Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/l;Lkotlin/jvm/functions/Function2;)Z", "m", "(Ljava/lang/String;Landroid/nfc/tech/IsoDep;Lcom/disney/wdpro/self_encode_core/encode/l;Lkotlin/jvm/functions/Function2;)Z", "i", "(Landroid/nfc/tech/IsoDep;)Z", "bytes", "g", "([BLandroid/nfc/tech/IsoDep;)[B", "La80/c;", "Lc80/a;", "Lx70/a;", "Lkotlinx/coroutines/l0;", "getIoDispatcher", "()Lkotlinx/coroutines/l0;", "Lkotlinx/coroutines/p0;", "encoderScope", "Lkotlinx/coroutines/p0;", "Landroid/nfc/tech/IsoDep;", "getIsoDep", "()Landroid/nfc/tech/IsoDep;", "setIsoDep", "(Landroid/nfc/tech/IsoDep;)V", "getIsoDep$annotations", "()V", "", "nfcFlags", "I", "La80/a;", "Companion", "a", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Encoder.kt\ncom/disney/wdpro/self_encode_core/encode/Encoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,635:1\n1#2:636\n*E\n"})
public final class e {
    private static final int ISO_DEP_CONNECT_TIME_OUT = 15000;
    private static final int ISO_DEP_TIME_OUT = 5000;

    @NotNull
    private static final String SUCCESS_AUTHENTICATION_CODE = "9100";

    @NotNull
    private static final String SUCCESS_ENCODE_CODE = "00";

    @NotNull
    private static final String SUCCESS_ENCODE_MESSAGE = "Media encoded successfully";

    @NotNull
    private static final String TAG = "Encoder";

    @NotNull
    private final c80.a aesEncryptionAndDecryption;

    @NotNull
    private final x70.a desfireEV1AdapterImpl;

    @Nullable
    private a80.a encodeRemote;

    @NotNull
    private final p0 encoderScope;

    @NotNull
    private final l0 ioDispatcher;

    @Nullable
    private IsoDep isoDep;
    private final int nfcFlags;

    @NotNull
    private final a80.c nfcReaderModeDelegate;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$startEncoderScan$1", f = "Encoder.kt", i = {1}, l = {95, 102}, m = "invokeSuspend", n = {"trackInfo"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $muId;
        final /* synthetic */ Function2<f, Continuation<? super Unit>, Object> $onSendEncodingState;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(String str, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> function2, Activity activity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$muId = str;
            this.$onSendEncodingState = function2;
            this.$activity = activity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(this.$muId, this.$onSendEncodingState, this.$activity, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
        
            if (r11 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
        
            if (r1.invoke(r3, r10) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            TrackInfo trackInfo;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                e.this.B(this.$activity, this.$onSendEncodingState);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            a80.a aVar = e.this.encodeRemote;
            if (aVar == null) {
                trackInfo = null;
                if (trackInfo != null && e.this.n(this.$muId, trackInfo, this.$onSendEncodingState)) {
                    e.F(e.this, this.$onSendEncodingState, this.$muId, null, null, 12, null);
                    Function2<f, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                    f.c cVar = f.c.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(trackInfo);
                    this.label = 2;
                }
                e.this.B(this.$activity, this.$onSendEncodingState);
                return Unit.INSTANCE;
            }
            String str = this.$muId;
            this.label = 1;
            obj = aVar.retrieveTrackInfo(str, this);
            return coroutine_suspended;
            trackInfo = (TrackInfo) obj;
            if (trackInfo != null) {
                e.F(e.this, this.$onSendEncodingState, this.$muId, null, null, 12, null);
                Function2<f, Continuation<? super Unit>, Object> function3 = this.$onSendEncodingState;
                f.c cVar2 = f.c.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(trackInfo);
                this.label = 2;
            }
            e.this.B(this.$activity, this.$onSendEncodingState);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$startScan$1$1", f = "Encoder.kt", i = {0}, l = {68}, m = "invokeSuspend", n = {"logData"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<f, Continuation<? super Unit>, Object> $onSendEncodingState;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$onSendEncodingState = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$onSendEncodingState, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LogData logDataB = LogData.INSTANCE.b();
                Function2<f, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
                f.Error error = new f.Error(new ErrorModel(logDataB.getEvent().name(), null, null, LogData.d(logDataB, null, 1, null), 6, null));
                this.L$0 = SpillingKt.nullOutSpilledVariable(logDataB);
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.self_encode_core.encode.Encoder$updateEncodingStatus$1", f = "Encoder.kt", i = {0, 0, 0, 1, 1}, l = {159, 162}, m = "invokeSuspend", n = {"encodingStatus", CBSpecialEventsConstants.MESSAGE, "error", "encodingStatus", CBSpecialEventsConstants.MESSAGE}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $exception;
        final /* synthetic */ LogData $logData;
        final /* synthetic */ String $muId;
        final /* synthetic */ Function2<f, Continuation<? super Unit>, Object> $onSendEncodingState;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(LogData logData, Exception exc, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> function2, String str, e eVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$logData = logData;
            this.$exception = exc;
            this.$onSendEncodingState = function2;
            this.$muId = str;
            this.this$0 = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$logData, this.$exception, this.$onSendEncodingState, this.$muId, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
        
            if (r4.updateEncodingStatus(r5, r1, r14, r13) == r0) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a80.b bVar;
            String exceptionType;
            a80.b bVar2;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    str = (String) this.L$1;
                    bVar2 = (a80.b) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            LogData logData = this.$logData;
            bVar = logData != null ? a80.b.FailedToEncode : a80.b.Encoded;
            if (logData != null) {
                exceptionType = logData.getExceptionType();
                if (exceptionType == null) {
                    exceptionType = "Failed to encode media: " + this.$exception;
                }
            } else {
                exceptionType = e.SUCCESS_ENCODE_MESSAGE;
            }
            LogData logData2 = this.$logData;
            if (logData2 == null) {
                if (this.$muId != null && (r4 = this.this$0.encodeRemote) != null) {
                    String str2 = this.$muId;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(bVar);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(exceptionType);
                    this.L$2 = null;
                    this.label = 2;
                }
                return Unit.INSTANCE;
            }
            ErrorModel errorModel = new ErrorModel(logData2.getEvent().name(), null, null, LogData.d(this.$logData, null, 1, null), 6, null);
            Function2<f, Continuation<? super Unit>, Object> function2 = this.$onSendEncodingState;
            f.Error error = new f.Error(errorModel);
            this.L$0 = bVar;
            this.L$1 = exceptionType;
            this.L$2 = SpillingKt.nullOutSpilledVariable(errorModel);
            this.label = 1;
            if (function2.invoke(error, this) != coroutine_suspended) {
                bVar2 = bVar;
                str = exceptionType;
            }
            return coroutine_suspended;
            exceptionType = str;
            bVar = bVar2;
            if (this.$muId != null) {
                String str3 = this.$muId;
                this.L$0 = SpillingKt.nullOutSpilledVariable(bVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(exceptionType);
                this.L$2 = null;
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public e(@NotNull a80.c cVar, @NotNull c80.a aVar, @NotNull x70.a aVar2, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(cVar, "nfcReaderModeDelegate");
        Intrinsics.checkNotNullParameter(aVar, "aesEncryptionAndDecryption");
        Intrinsics.checkNotNullParameter(aVar2, "desfireEV1AdapterImpl");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.nfcReaderModeDelegate = cVar;
        this.aesEncryptionAndDecryption = aVar;
        this.desfireEV1AdapterImpl = aVar2;
        this.ioDispatcher = l0Var;
        this.encoderScope = q0.a(l0Var.plus(b3.b((f2) null, 1, (Object) null)));
        this.nfcFlags = 15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(e eVar, Activity activity, Function2 function2, Tag tag) {
        eVar.x(activity, tag, function2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(Tag tag) {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void F(e eVar, Function2 function2, String str, LogData logData, Exception exc, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            logData = null;
        }
        if ((i & 8) != 0) {
            exc = null;
        }
        eVar.E(function2, str, logData, exc);
    }

    private final String G(String muId, IsoDep isoDep, byte[] roundBone, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        LogInstrumentation.d(TAG, "------------------ write ------------------");
        c80.d dVar = c80.d.INSTANCE;
        LogInstrumentation.d(TAG, "roundBone: " + dVar.a(roundBone));
        byte[] bArrD = this.desfireEV1AdapterImpl.d(c80.f.RAND_A_BYTES_DEFAULT, roundBone);
        LogInstrumentation.d(TAG, "SessionKey: " + dVar.a(bArrD));
        byte[] bArrL = dVar.l(trackInfo.getRfidData());
        LogInstrumentation.d(TAG, "trackData: " + dVar.a(bArrL));
        byte[] bArrQ = q(bArrL);
        LogInstrumentation.d(TAG, "size: " + dVar.a(bArrQ));
        LogInstrumentation.d(TAG, "cmdSize: " + dVar.a(dVar.c(dVar.j(), bArrQ)));
        Intrinsics.checkNotNull(bArrD);
        Pair<byte[], Exception> pairS = s(muId, bArrD, trackInfo, onSendEncodingState);
        byte[] bArr = (byte[]) pairS.component1();
        if (((Exception) pairS.component2()) != null) {
            return "";
        }
        LogInstrumentation.d(TAG, "writeData: " + dVar.a(bArr));
        LogInstrumentation.d(TAG, "firstChunkOfData: " + dVar.a(bArr));
        byte[] bArrC = dVar.c(bArrQ, bArr);
        LogInstrumentation.d(TAG, "trackDataAndOffset: " + dVar.a(bArrC));
        byte[] bArrC2 = dVar.c(dVar.k(), bArrC);
        LogInstrumentation.d(TAG, "writeCmdWithData: " + dVar.a(bArrC2));
        byte[] bArrC3 = dVar.c(bArrC2, dVar.g());
        LogInstrumentation.d(TAG, "First write command: " + dVar.a(bArrC3));
        byte[] bArrH = H(muId, bArrC3, isoDep, trackInfo, onSendEncodingState);
        if (bArrH == null) {
            return "";
        }
        LogInstrumentation.d(TAG, "First Write Response String: " + dVar.a(bArrH));
        LogInstrumentation.d(TAG, "Data String: " + dVar.a(bArrH));
        return StringsKt.takeLast(dVar.a(bArrH), 2);
    }

    private final byte[] H(String muId, byte[] firstWriteCmd, IsoDep isoDep, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return g(firstWriteCmd, isoDep);
        } catch (Exception e) {
            E(onSendEncodingState, muId, k(trackInfo), e);
            return null;
        }
    }

    private final byte[] f(String muId, IsoDep isoDep, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        byte[] bArrT;
        byte[] bArrV = v(muId, isoDep, trackInfo, onSendEncodingState);
        if (bArrV == null) {
            return null;
        }
        c80.d dVar = c80.d.INSTANCE;
        LogInstrumentation.d(TAG, "AUTH ONE RESPONSE: " + dVar.a(bArrV));
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArrV, 0, bArrV.length + (-2));
        LogInstrumentation.d(TAG, "AUTH ONE WITHOUT 2 LAST BYTES: " + dVar.a(bArrCopyOfRange));
        byte[] bArrU = u(muId, trackInfo, onSendEncodingState);
        LogInstrumentation.d(TAG, "DIVKEY: " + dVar.a(bArrU));
        if (bArrU == null || (bArrT = t(muId, bArrCopyOfRange, bArrU, trackInfo, onSendEncodingState)) == null) {
            return null;
        }
        LogInstrumentation.d(TAG, "ROUNDB ONE DECRYPTED: " + dVar.a(bArrT));
        LogInstrumentation.d(TAG, "ROUNDB ONE ROTATED: " + dVar.a(dVar.n(bArrT)));
        LogInstrumentation.d(TAG, "RANDA DEFAULT: " + dVar.a(dVar.h()));
        LogInstrumentation.d(TAG, "RANDA AND RANDB CONCAT: ");
        Pair<byte[], Exception> pairO = o(muId, bArrCopyOfRange, trackInfo, onSendEncodingState);
        byte[] bArr = (byte[]) pairO.component1();
        if (((Exception) pairO.component2()) != null) {
            return null;
        }
        LogInstrumentation.d(TAG, "ENCRYPTED RANDA AND RANDB: " + dVar.a(bArr));
        byte[] bArrC = dVar.c(dVar.e(), bArr);
        LogInstrumentation.d(TAG, "AUTH TWO COMMAND WITH DATA: " + dVar.a(bArrC));
        byte[] bArrC2 = dVar.c(bArrC, dVar.g());
        LogInstrumentation.d(TAG, "AUTH TWO COMMAND WITH DATA: " + dVar.a(bArrC2));
        byte[] bArrP = p(muId, bArrC2, isoDep, trackInfo, onSendEncodingState);
        if (bArrP == null) {
            return null;
        }
        LogInstrumentation.d(TAG, "RandA Shifted Encrypted: " + dVar.a(bArrP));
        byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(bArrP, bArrP.length + (-2), bArrP.length);
        LogInstrumentation.d(TAG, "RandA Encrypted Shifted Response Code: " + bArrCopyOfRange2);
        if (Intrinsics.areEqual(dVar.a(bArrCopyOfRange2), SUCCESS_AUTHENTICATION_CODE)) {
            return bArrT;
        }
        F(this, onSendEncodingState, muId, new LogData(j.AUTHENTICATE, h.CouldNotAuthenticate, null, null, null, null, null, null, null, 508, null), null, 8, null);
        return null;
    }

    private final LogData j(h errorCode, TrackInfo trackInfo) {
        return new LogData(j.AUTHENTICATE, errorCode, null, trackInfo, null, null, null, null, null, 500, null);
    }

    private final LogData k(TrackInfo trackInfo) {
        return new LogData(j.WRITE, h.EncodeFailed, null, trackInfo, null, null, null, null, null, 500, null);
    }

    private final Pair<byte[], Exception> o(String muId, byte[] firstAuthResponse, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            c80.d dVar = c80.d.INSTANCE;
            return new Pair<>(dVar.l((String) this.desfireEV1AdapterImpl.a(trackInfo.getDiversifiedKey(), dVar.a(firstAuthResponse))), (Object) null);
        } catch (Exception e) {
            E(onSendEncodingState, muId, j(h.CouldNotComputeAuthEncryption, trackInfo), e);
            return new Pair<>((Object) null, e);
        }
    }

    private final byte[] p(String muId, byte[] finalBytes, IsoDep isoDep, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return g(finalBytes, isoDep);
        } catch (Exception e) {
            E(onSendEncodingState, muId, j(h.SecondAuthCommandFailed, trackInfo), e);
            return null;
        }
    }

    private final byte[] q(byte[] data) {
        String hexString = Integer.toHexString(data.length);
        c80.d dVar = c80.d.INSTANCE;
        return dVar.c(dVar.f(), dVar.c(dVar.l(hexString), new byte[]{0, 0}));
    }

    private final String r(Tag tag) {
        c80.d dVar = c80.d.INSTANCE;
        byte[] id = tag.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String strO = dVar.o(dVar.b(id));
        LogInstrumentation.d(TAG, "MUID Decimal Value: " + strO);
        LogInstrumentation.d(TAG, "MUID Hex Value: " + dVar.a(tag.getId()));
        return strO;
    }

    private final Pair<byte[], Exception> s(String muId, byte[] sessionKey, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return new Pair<>(this.desfireEV1AdapterImpl.e(c80.d.INSTANCE.l(trackInfo.getRfidData()), sessionKey), (Object) null);
        } catch (Exception e) {
            E(onSendEncodingState, muId, k(trackInfo), e);
            return new Pair<>((Object) null, e);
        }
    }

    private final byte[] t(String muId, byte[] firstAuthResponse, byte[] divKey, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return this.aesEncryptionAndDecryption.d(firstAuthResponse, null, divKey);
        } catch (Exception e) {
            E(onSendEncodingState, muId, j(h.AuthSymmetricDecryptionFailed, trackInfo), e);
            return null;
        }
    }

    private final byte[] u(String muId, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return c80.d.INSTANCE.l(trackInfo.getDiversifiedKey());
        } catch (Exception e) {
            E(onSendEncodingState, muId, j(h.FirstAuthCommandFailed, trackInfo), e);
            return null;
        }
    }

    private final byte[] v(String muId, IsoDep isoDep, TrackInfo trackInfo, Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        try {
            return g(c80.d.INSTANCE.d(), isoDep);
        } catch (Exception e) {
            E(onSendEncodingState, muId, j(h.FirstAuthCommandFailed, trackInfo), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(e eVar, Function2 function2) {
        kotlinx.coroutines.i.d(eVar.encoderScope, (CoroutineContext) null, (r0) null, new c(function2, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final void B(@NotNull Activity activity, @NotNull Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        try {
            this.nfcReaderModeDelegate.b(activity, this.nfcFlags, new Function0() { // from class: com.disney.wdpro.self_encode_core.encode.c
                public final Object invoke() {
                    return e.C();
                }
            }, new Function1() { // from class: com.disney.wdpro.self_encode_core.encode.d
                public final Object invoke(Object obj) {
                    return e.D((Tag) obj);
                }
            });
        } catch (k e) {
            F(this, onSendEncodingState, null, e.getLogData(), e, 2, null);
        }
    }

    public final void E(@NotNull Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState, @Nullable String muId, @Nullable LogData logData, @Nullable Exception exception) {
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        kotlinx.coroutines.i.d(this.encoderScope, (CoroutineContext) null, (r0) null, new d(logData, exception, onSendEncodingState, muId, this, null), 3, (Object) null);
    }

    @NotNull
    public final byte[] g(@NotNull byte[] bytes, @NotNull IsoDep isoDep) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(isoDep, "isoDep");
        byte[] bArrTransceive = isoDep.transceive(bytes);
        Intrinsics.checkNotNull(bArrTransceive);
        return bArrTransceive;
    }

    public final void h(@NotNull Tag tag) throws k {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IsoDep isoDepA = z70.a.a(IsoDep.get(tag));
        isoDepA.setTimeout(ISO_DEP_TIME_OUT);
        this.isoDep = isoDepA;
    }

    public final boolean i(@NotNull IsoDep isoDep) {
        Intrinsics.checkNotNullParameter(isoDep, "isoDep");
        try {
            isoDep.connect();
            isoDep.setTimeout(ISO_DEP_CONNECT_TIME_OUT);
            return isoDep.isConnected();
        } catch (Exception unused) {
            return false;
        }
    }

    public final void l(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.nfcReaderModeDelegate.a(activity, this.nfcFlags);
    }

    public final boolean m(@NotNull String muId, @NotNull IsoDep isoDep, @NotNull TrackInfo trackInfo, @NotNull Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(muId, "muId");
        Intrinsics.checkNotNullParameter(isoDep, "isoDep");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        if (!i(isoDep)) {
            F(this, onSendEncodingState, muId, new LogData(j.SELECT, h.NoNfcTagConnection, null, trackInfo, null, null, null, null, null, 500, null), null, 8, null);
            return false;
        }
        try {
            byte[] bArrG = g(c80.d.INSTANCE.i(), isoDep);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(bArrG[0])}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            LogInstrumentation.d(TAG, str);
            byte[] bArrF = f(muId, isoDep, trackInfo, onSendEncodingState);
            if (bArrF == null) {
                return false;
            }
            String strG = G(muId, isoDep, bArrF, trackInfo, onSendEncodingState);
            LogInstrumentation.d(TAG, "WriteStatus: " + strG);
            if (Intrinsics.areEqual(strG, SUCCESS_ENCODE_CODE)) {
                return true;
            }
            LogData logData = new LogData(j.WRITE, h.EncodeWriteFailed, null, trackInfo, strG, null, null, null, null, 484, null);
            E(onSendEncodingState, muId, logData, new k(logData));
            return false;
        } catch (Exception e) {
            E(onSendEncodingState, muId, j(h.FirstAuthCommandFailed, trackInfo), e);
            return false;
        }
    }

    public final boolean n(@NotNull String muId, @NotNull TrackInfo trackInfo, @NotNull Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) throws k {
        Intrinsics.checkNotNullParameter(muId, "muId");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        IsoDep isoDepA = z70.a.a(this.isoDep);
        boolean zM = m(muId, isoDepA, trackInfo, onSendEncodingState);
        try {
            Result.Companion companion = Result.Companion;
            isoDepA.close();
            Result.constructor-impl(Unit.INSTANCE);
            return zM;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
            return zM;
        }
    }

    public final void w(@NotNull a80.a encodeRemote) {
        Intrinsics.checkNotNullParameter(encodeRemote, "encodeRemote");
        this.encodeRemote = encodeRemote;
    }

    public final void x(@NotNull Activity activity, @Nullable Tag tag, @NotNull Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        try {
            if (tag == null) {
                throw new k(LogData.INSTANCE.c());
            }
            h(tag);
            kotlinx.coroutines.i.d(this.encoderScope, (CoroutineContext) null, (r0) null, new b(r(tag), onSendEncodingState, activity, null), 3, (Object) null);
        } catch (k e) {
            F(this, onSendEncodingState, null, e.getLogData(), e, 2, null);
            B(activity, onSendEncodingState);
        }
    }

    public final void y(@NotNull final Activity activity, @NotNull final Function2<? super f, ? super Continuation<? super Unit>, ? extends Object> onSendEncodingState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSendEncodingState, "onSendEncodingState");
        this.nfcReaderModeDelegate.b(activity, this.nfcFlags, new Function0() { // from class: com.disney.wdpro.self_encode_core.encode.a
            public final Object invoke() {
                return e.z(this.a, onSendEncodingState);
            }
        }, new Function1() { // from class: com.disney.wdpro.self_encode_core.encode.b
            public final Object invoke(Object obj) {
                return e.A(this.a, activity, onSendEncodingState, (Tag) obj);
            }
        });
    }
}
