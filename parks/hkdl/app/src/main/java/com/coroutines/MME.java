package com.coroutines;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import rrdmyaixwdidvtq.h;
import rrdmyaixwdidvtq.k0;
import rrdmyaixwdidvtq.n0;
import rrdmyaixwdidvtq.s0;
import rrdmyaixwdidvtq.w0;
import rrdmyaixwdidvtq.ψψψψψψξ;
import s.f;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J{\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010$\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020#¢\u0006\u0004\b$\u0010%JG\u0010$\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020#¢\u0006\u0004\b$\u0010'J?\u0010(\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010)JI\u0010(\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010*J\u0015\u0010+\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b+\u0010\u0018J+\u0010+\u001a\u00020\u00142\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\r¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u0010\u0018J%\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00100J/\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00102JE\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00103Jc\u0010/\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00104Jo\u0010/\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00105J-\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u0010,JE\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u00107JQ\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u00108J%\u0010:\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b:\u00100J/\u0010:\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010;\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b:\u00102J/\u0010=\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u00102J\u0017\u0010?\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\u00142\b\u0010A\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020B¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\bE\u0010\u0018J\u001f\u0010E\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u0010HJ\u0015\u0010J\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ\u001d\u0010M\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u001d\u0010J\u001a\u00020\u00142\u0006\u0010O\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020I¢\u0006\u0004\bJ\u0010PJ\u0015\u0010R\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ9\u0010Y\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010U\u001a\u0004\u0018\u00010\u001b2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\bY\u0010ZJ9\u0010[\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010U\u001a\u0004\u0018\u00010\u001b2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b[\u0010ZJ/\u0010\\\u001a\u00020\u001b2\b\u0010T\u001a\u0004\u0018\u00010\u00072\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b\\\u0010]J/\u0010^\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b^\u0010_J-\u0010e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020`2\u0006\u0010c\u001a\u00020b2\u0006\u0010\u0013\u001a\u00020d¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\r¢\u0006\u0004\bg\u0010.J;\u0010+\u001a\u00020\u00142\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010h\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b+\u0010iJA\u0010o\u001a\u00020\u00142\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010l\u001a\u00020\u00072\b\u0010m\u001a\u0004\u0018\u00010\u00072\b\u0010n\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bo\u0010pJ\u001b\u0010q\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bq\u0010rJ#\u0010q\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bq\u0010\u001dJ%\u0010s\u001a\u00020\u00142\b\u0010h\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bs\u0010\u001dJ\u0017\u0010t\u001a\u00020\r2\b\u0010h\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bt\u0010uR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010vR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b~\u0010y\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/inmobile/MME;", MMEConstants.EMPTY, "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlinx/coroutines/p0;)V", MMEConstants.EMPTY, MMEConstants.EMPTY, "logSelectionList", MMEConstants.EMPTY, "customLog", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", MMEConstants.EMPTY, "disclosureMap", "validateCustomLog", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "Lcom/inmobile/InMobileByteArrayCallback;", "callback", MMEConstants.EMPTY, "doGenerateLogPayload", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;ZLcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "doUnRegister", "(Lcom/inmobile/InMobileByteArrayCallback;)V", "uID", "Lcom/inmobile/InMobileCallback;", MMEConstants.EMPTY, "doGeneratePendingMessagesRequest", "(Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Landroid/app/Application;", "application", "accountGUID", "serverKeysMessage", "applicationID", "Lcom/inmobile/InMobileStringCallback;", "init", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileStringCallback;)V", "advertisingID", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringCallback;)V", "upgrade", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "generateRegistrationPayload", "(Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "isRegistered", "()Z", "generateLogPayload", "(Ljava/util/List;Lcom/inmobile/InMobileByteArrayCallback;)V", "transactionID", "(Ljava/util/List;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "generateCustomLogPayload", "(Ljava/util/Map;Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/Map;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "requestSelectionList", "generateListRequestPayload", "version", "toVersion", "generateDeltaRequestPayload", "listType", "getListVersion", "(Ljava/lang/String;)Ljava/lang/String;", "opaqueObject", "Lcom/inmobile/InMobileStringObjectMapCallback;", "handlePayload", "([BLcom/inmobile/InMobileStringObjectMapCallback;)V", "unRegister", "Landroid/content/Context;", "context", "(Landroid/content/Context;Lcom/inmobile/InMobileByteArrayCallback;)V", "Lcom/inmobile/InMobileRootLogCallback;", "getRootDetectionState", "(Lcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileLocalModelLogCallback;", "getLocalModelScoringState", "(Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileLocalModelLogCallback;)V", "detectHiddenBinaries", "(ZLcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileMalwareLogCallback;", "getMalwareDetectionState", "(Lcom/inmobile/InMobileMalwareLogCallback;)V", "name", "data", MMEConstants.EMPTY, "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxUpdateItem", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)[B", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "authenticate", "(Landroid/app/Application;Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;)V", "isBiometricsEnrolled", "deviceToken", "(Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lcom/inmobile/InAuthenticateMessage;", "inAuthenticateMessage", "response", "eventId", "priority", "generateCustomerResponsePayload", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "generatePendingMessagesRequest", "(Lcom/inmobile/InMobileCallback;)V", "generateUpdateDeviceTokenPayload", "isDeviceTokenUpdated", "(Ljava/lang/String;)Z", "Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/core/api/ApiCore;", "api$delegate", "Lkotlin/Lazy;", "getApi", "()Lcom/inmobile/sse/core/api/ApiCore;", "api", "Lcom/inmobile/MMENetworking;", "networking$delegate", "getNetworking", "()Lcom/inmobile/MMENetworking;", "networking", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MME {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MME> instance$delegate;

    /* JADX INFO: renamed from: т04420442т0442т0442, reason: contains not printable characters */
    public static int f420442044204420442 = 1;

    /* JADX INFO: renamed from: т0442тт0442т0442, reason: contains not printable characters */
    public static int f43044204420442 = 56;

    /* JADX INFO: renamed from: тт044204420442т0442, reason: contains not printable characters */
    public static int f440442044204420442 = 0;

    /* JADX INFO: renamed from: ттт04420442т0442, reason: contains not printable characters */
    public static int f45044204420442 = 2;

    /* JADX INFO: renamed from: api$delegate, reason: from kotlin metadata */
    private final Lazy api;

    /* JADX INFO: renamed from: networking$delegate, reason: from kotlin metadata */
    private final Lazy networking;
    private final p0 scope;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/inmobile/MME$Companion;", MMEConstants.EMPTY, "()V", "instance", "Lcom/inmobile/MME;", "getInstance$annotations", "getInstance", "()Lcom/inmobile/MME;", "instance$delegate", "Lkotlin/Lazy;", "getInstanceSuspendable", "Lcom/inmobile/MMESuspendable;", "context", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: т04420442тт04420442, reason: contains not printable characters */
        public static int f460442044204420442 = 1;

        /* JADX INFO: renamed from: т0442ттт04420442, reason: contains not printable characters */
        public static int f47044204420442 = 46;

        /* JADX INFO: renamed from: тт0442тт04420442, reason: contains not printable characters */
        public static int f48044204420442 = 0;

        /* JADX INFO: renamed from: ттт0442т04420442, reason: contains not printable characters */
        public static int f49044204420442 = 2;

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        /* JADX INFO: renamed from: т044204420442т04420442, reason: contains not printable characters */
        public static int m5904420442044204420442() {
            return 2;
        }

        /* JADX INFO: renamed from: т0442т0442т04420442, reason: contains not printable characters */
        public static int m600442044204420442() {
            return 75;
        }

        /* JADX INFO: renamed from: тт04420442т04420442, reason: contains not printable characters */
        public static int m610442044204420442() {
            return 1;
        }

        public final MME getInstance() {
            Lazy lazyAccess$getInstance$delegate$cp = MME.access$getInstance$delegate$cp();
            int i = f47044204420442;
            if ((i * (f460442044204420442 + i)) % f49044204420442 != 0) {
                f47044204420442 = m600442044204420442();
                f48044204420442 = m600442044204420442();
            }
            MME mme = (MME) lazyAccess$getInstance$delegate$cp.getValue();
            int i2 = f47044204420442;
            if (((f460442044204420442 + i2) * i2) % f49044204420442 != f48044204420442) {
                f47044204420442 = 8;
                f48044204420442 = 28;
            }
            return mme;
        }

        public final MMESuspendable getInstanceSuspendable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i = f47044204420442;
            int iM610442044204420442 = i * (m610442044204420442() + i);
            int i2 = f49044204420442;
            if (iM610442044204420442 % i2 != 0) {
                f47044204420442 = 65;
                f48044204420442 = 59;
                if (((f460442044204420442 + 65) * 65) % i2 != 59) {
                    f47044204420442 = m600442044204420442();
                    f48044204420442 = m600442044204420442();
                }
            }
            return k0.a.a(context).r();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxCreateItem$1", f = "MME.kt", i = {}, l = {879}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0001 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б043104310431б04310431, reason: contains not printable characters */
        public final /* synthetic */ String f5004310431043104310431;

        /* JADX INFO: renamed from: б0431б0431б04310431, reason: contains not printable characters */
        public int f510431043104310431;

        /* JADX INFO: renamed from: б0431бб043104310431, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f520431043104310431;

        /* JADX INFO: renamed from: бббб043104310431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f54043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0001(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0001> continuation) {
            super(1, continuation);
            this.f5004310431043104310431 = str;
            this.f54043104310431 = bArr;
            this.f520431043104310431 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476047604760476Ѷ, reason: contains not printable characters */
        public static int m6704760476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ047604760476Ѷ, reason: contains not printable characters */
        public static int m680476047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476047604760476Ѷ, reason: contains not printable characters */
        public static int m690476047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ047604760476Ѷ, reason: contains not printable characters */
        public static int m70047604760476() {
            return 75;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m70047604760476() + m690476047604760476()) * m70047604760476()) % m6704760476047604760476() != m680476047604760476()) {
                int iM70047604760476 = ((m70047604760476() + m690476047604760476()) * m70047604760476()) % m6704760476047604760476();
                m680476047604760476();
            }
            return MME.this.new C0001(this.f5004310431043104310431, this.f54043104310431, this.f520431043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM70047604760476 = ((m70047604760476() + m690476047604760476()) * m70047604760476()) % m6704760476047604760476();
            m680476047604760476();
            return m71040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f510431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r7 = MME.access$getApi(MME.this);
            String str = this.f5004310431043104310431;
            byte[] bArr = this.f54043104310431;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f520431043104310431;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f510431043104310431 = 1;
            return r7.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ0400Ѐ0400, reason: contains not printable characters */
        public final Object m71040004000400(Continuation<? super String> continuation) {
            int iM70047604760476 = ((m70047604760476() + m690476047604760476()) * m70047604760476()) % m6704760476047604760476();
            m680476047604760476();
            C0001 c0001Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM70047604760477 = ((m70047604760476() + m690476047604760476()) * m70047604760476()) % m6704760476047604760476();
            m680476047604760476();
            return c0001Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateDeltaRequestPayload$1", f = "MME.kt", i = {}, l = {675}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0002 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040EЎ040E040E040E040E, reason: contains not printable characters */
        public int f55040E040E040E040E040E;

        /* JADX INFO: renamed from: б0431ббббб, reason: contains not printable characters */
        public final /* synthetic */ List<String> f570431;

        /* JADX INFO: renamed from: бб0431бббб, reason: contains not printable characters */
        public final /* synthetic */ String f580431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0002(List<String> list, String str, Continuation<? super C0002> continuation) {
            super(1, continuation);
            this.f570431 = list;
            this.f580431 = str;
        }

        /* JADX INFO: renamed from: е04350435е04350435е, reason: contains not printable characters */
        public static int m720435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е043504350435е, reason: contains not printable characters */
        public static int m730435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435е04350435е, reason: contains not printable characters */
        public static int m74043504350435() {
            return 64;
        }

        /* JADX INFO: renamed from: еее043504350435е, reason: contains not printable characters */
        public static int m75043504350435() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0002 c0002 = MME.this.new C0002(this.f570431, this.f580431, continuation);
            int iM74043504350435 = m74043504350435();
            if ((iM74043504350435 * (m720435043504350435() + iM74043504350435)) % m75043504350435() != 0) {
                int iM74043504350436 = ((m74043504350435() + m720435043504350435()) * m74043504350435()) % m75043504350435();
                m730435043504350435();
            }
            return c0002;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM74043504350435 = m74043504350435();
            int iM720435043504350435 = (iM74043504350435 * (m720435043504350435() + iM74043504350435)) % m75043504350435();
            int iM74043504350436 = m74043504350435();
            int iM720435043504350436 = (iM74043504350436 * (m720435043504350435() + iM74043504350436)) % m75043504350435();
            return m76040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f55040E040E040E040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM74043504350435 = ((m74043504350435() + m720435043504350435()) * m74043504350435()) % m75043504350435();
            m730435043504350435();
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            int iM74043504350436 = m74043504350435();
            int iM720435043504350435 = (iM74043504350436 * (m720435043504350435() + iM74043504350436)) % m75043504350435();
            ψψψψψψξ r5 = MME.access$getApi(mme);
            List<String> list = this.f570431;
            String str = this.f580431;
            this.f55040E040E040E040E040E = 1;
            Object objQ = r5.q(list, str, this);
            return objQ == coroutine_suspended ? coroutine_suspended : objQ;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ04000400Ѐ, reason: contains not printable characters */
        public final Object m76040004000400(Continuation<? super byte[]> continuation) {
            int iM74043504350435 = ((m74043504350435() + m720435043504350435()) * m74043504350435()) % m75043504350435();
            m730435043504350435();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getRootDetectionState$1", f = "MME.kt", i = {}, l = {833}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0003 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: б04310431б04310431б, reason: contains not printable characters */
        public final /* synthetic */ boolean f590431043104310431;

        /* JADX INFO: renamed from: б0431бб04310431б, reason: contains not printable characters */
        public int f60043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0003(boolean z, Continuation<? super C0003> continuation) {
            super(1, continuation);
            this.f590431043104310431 = z;
        }

        /* JADX INFO: renamed from: е04350435е043504350435, reason: contains not printable characters */
        public static int m7704350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435043504350435, reason: contains not printable characters */
        public static int m7804350435043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435е043504350435, reason: contains not printable characters */
        public static int m790435043504350435() {
            return 59;
        }

        /* JADX INFO: renamed from: еее0435043504350435, reason: contains not printable characters */
        public static int m800435043504350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0003 c0003 = MME.this.new C0003(this.f590431043104310431, continuation);
            int iM790435043504350435 = ((m790435043504350435() + m800435043504350435()) * m790435043504350435()) % m7804350435043504350435();
            m7704350435043504350435();
            return c0003;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super RootLog> continuation = (Continuation) obj;
            if (((m790435043504350435() + m800435043504350435()) * m790435043504350435()) % m7804350435043504350435() != m7704350435043504350435()) {
                int iM790435043504350435 = ((m790435043504350435() + m800435043504350435()) * m790435043504350435()) % m7804350435043504350435();
                m7704350435043504350435();
            }
            return m8104000400(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f60043104310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r4 = MME.access$getApi(MME.this);
                boolean z = this.f590431043104310431;
                this.f60043104310431 = 1;
                obj = r4.G(z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀЀЀ0400, reason: contains not printable characters */
        public final Object m8104000400(Continuation<? super RootLog> continuation) {
            C0003 c0003Create = create(continuation);
            int iM790435043504350435 = ((m790435043504350435() + m800435043504350435()) * m790435043504350435()) % m7804350435043504350435();
            m7704350435043504350435();
            Unit unit = Unit.INSTANCE;
            int iM790435043504350436 = ((m790435043504350435() + m800435043504350435()) * m790435043504350435()) % m7804350435043504350435();
            m7704350435043504350435();
            return c0003Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθπθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateUpdateDeviceTokenPayload$1", f = "MME.kt", i = {}, l = {1124}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0004 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: бб043104310431бб, reason: contains not printable characters */
        public int f63043104310431;

        /* JADX INFO: renamed from: ббббб0431б, reason: contains not printable characters */
        public final /* synthetic */ String f640431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0004(String str, Continuation<? super C0004> continuation) {
            super(1, continuation);
            this.f640431 = str;
        }

        /* JADX INFO: renamed from: е04350435е0435е0435, reason: contains not printable characters */
        public static int m820435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е04350435е0435, reason: contains not printable characters */
        public static int m830435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435е0435е0435, reason: contains not printable characters */
        public static int m84043504350435() {
            return 57;
        }

        /* JADX INFO: renamed from: еее04350435е0435, reason: contains not printable characters */
        public static int m85043504350435() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0004 c0004 = MME.this.new C0004(this.f640431, continuation);
            if (((m84043504350435() + m820435043504350435()) * m84043504350435()) % m85043504350435() != m830435043504350435()) {
                int iM84043504350435 = ((m84043504350435() + m820435043504350435()) * m84043504350435()) % m85043504350435();
                m830435043504350435();
            }
            return c0004;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM84043504350435 = m84043504350435();
            int iM820435043504350435 = (iM84043504350435 * (m820435043504350435() + iM84043504350435)) % m85043504350435();
            int iM84043504350436 = m84043504350435();
            int iM820435043504350436 = (iM84043504350436 * (m820435043504350435() + iM84043504350436)) % m85043504350435();
            return m860400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f63043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            String str = this.f640431;
            this.f63043104310431 = 1;
            Object objG = r4.g(str, this);
            int iM84043504350435 = ((m84043504350435() + m820435043504350435()) * m84043504350435()) % m85043504350435();
            m830435043504350435();
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ040004000400Ѐ, reason: contains not printable characters */
        public final Object m860400040004000400(Continuation<? super byte[]> continuation) {
            C0004 c0004Create = create(continuation);
            if (((m84043504350435() + m820435043504350435()) * m84043504350435()) % m85043504350435() != m830435043504350435()) {
                int iM84043504350435 = ((m84043504350435() + m820435043504350435()) * m84043504350435()) % m85043504350435();
                m830435043504350435();
            }
            return c0004Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doGeneratePendingMessagesRequest$1", f = "MME.kt", i = {}, l = {1101}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0005 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ЎЎ040EЎЎ040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f66040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎЎ040E040E, reason: contains not printable characters */
        public int f67040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0005(String str, Continuation<? super C0005> continuation) {
            super(1, continuation);
            this.f66040E040E040E = str;
        }

        /* JADX INFO: renamed from: е04350435е0435ее, reason: contains not printable characters */
        public static int m87043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е04350435ее, reason: contains not printable characters */
        public static int m88043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435е0435ее, reason: contains not printable characters */
        public static int m8904350435() {
            return 66;
        }

        /* JADX INFO: renamed from: еее04350435ее, reason: contains not printable characters */
        public static int m9004350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0005 c0005 = MME.this.new C0005(this.f66040E040E040E, continuation);
            int iM8904350435 = m8904350435();
            if ((iM8904350435 * (m9004350435() + iM8904350435)) % m88043504350435() != 0) {
                int iM8904350436 = m8904350435();
                int iM9004350435 = (iM8904350436 * (m9004350435() + iM8904350436)) % m88043504350435();
            }
            return c0005;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m8904350435() + m9004350435()) * m8904350435()) % m88043504350435() != m87043504350435()) {
                int iM8904350435 = m8904350435();
                int iM9004350435 = (iM8904350435 * (m9004350435() + iM8904350435)) % m88043504350435();
            }
            return m91040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (((m8904350435() + m9004350435()) * m8904350435()) % m88043504350435() != m87043504350435()) {
                int iM8904350435 = ((m8904350435() + m9004350435()) * m8904350435()) % m88043504350435();
                m87043504350435();
            }
            int i = this.f67040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            String str = this.f66040E040E040E;
            this.f67040E040E = 1;
            Object objL = r4.l(str, this);
            return objL == coroutine_suspended ? coroutine_suspended : objL;
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ0400Ѐ0400Ѐ, reason: contains not printable characters */
        public final Object m91040004000400(Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            if (((m8904350435() + m9004350435()) * m8904350435()) % m88043504350435() != m87043504350435()) {
                int iM8904350435 = ((m8904350435() + m9004350435()) * m8904350435()) % m88043504350435();
                m87043504350435();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθπππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isDeviceTokenUpdated$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0006 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: бб0431б0431б0431, reason: contains not printable characters */
        public final /* synthetic */ String f69043104310431;

        /* JADX INFO: renamed from: бббб0431б0431, reason: contains not printable characters */
        public int f7004310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0006(String str, Continuation<? super C0006> continuation) {
            super(1, continuation);
            this.f69043104310431 = str;
        }

        /* JADX INFO: renamed from: Ѷ0476047604760476ѶѶ, reason: contains not printable characters */
        public static int m920476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ04760476ѶѶ, reason: contains not printable characters */
        public static int m93047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ047604760476ѶѶ, reason: contains not printable characters */
        public static int m94047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ04760476ѶѶ, reason: contains not printable characters */
        public static int m9504760476() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0006 c0006 = MME.this.new C0006(this.f69043104310431, continuation);
            int iM9504760476 = m9504760476();
            int iM94047604760476 = iM9504760476 * (m94047604760476() + iM9504760476);
            int iM9504760477 = m9504760476();
            int iM94047604760477 = (iM9504760477 * (m94047604760476() + iM9504760477)) % m920476047604760476();
            int iM920476047604760476 = iM94047604760476 % m920476047604760476();
            return c0006;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM9504760476 = ((m9504760476() + m94047604760476()) * m9504760476()) % m920476047604760476();
            m93047604760476();
            return m96040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM9504760476 = ((m9504760476() + m94047604760476()) * m9504760476()) % m920476047604760476();
            m93047604760476();
            if (this.f7004310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            String str = this.f69043104310431;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(Boxing.boxBoolean(MME.access$getApi(mme).m(str)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 == null) {
                int iM9504760477 = ((m9504760476() + m94047604760476()) * m9504760476()) % m920476047604760476();
                m93047604760476();
                return obj2;
            }
            s0.a aVar = s0.a;
            aVar.h("An error occurred when attempting to determine whether the device token is updated. Precedent and documentation for the MME demand that we return `false` in this case, even if that is inaccurate.", new Object[0]);
            aVar.d(th2);
            return Boxing.boxBoolean(false);
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ0400ЀЀ0400, reason: contains not printable characters */
        public final Object m96040004000400(Continuation<? super Boolean> continuation) {
            C0006 c0006Create = create(continuation);
            int iM9504760476 = m9504760476();
            if ((iM9504760476 * (m94047604760476() + iM9504760476)) % m920476047604760476() != 0) {
                int iM9504760477 = m9504760476();
                int iM94047604760476 = (iM9504760477 * (m94047604760476() + iM9504760477)) % m920476047604760476();
            }
            return c0006Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxReadItem$1", f = "MME.kt", i = {}, l = {926}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0007 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f7104270427;

        /* JADX INFO: renamed from: ЧЧ0427ЧЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ String f730427;

        /* JADX INFO: renamed from: бб04310431043104310431, reason: contains not printable characters */
        public int f7404310431043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0007(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0007> continuation) {
            super(1, continuation);
            this.f730427 = str;
            this.f7104270427 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ047604760476ѶѶ0476, reason: contains not printable characters */
        public static int m970476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶ0476, reason: contains not printable characters */
        public static int m98047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476ѶѶ0476, reason: contains not printable characters */
        public static int m99047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476ѶѶ0476, reason: contains not printable characters */
        public static int m10004760476() {
            return 97;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0007 c0007 = MME.this.new C0007(this.f730427, this.f7104270427, continuation);
            int iM10004760476 = m10004760476();
            int iM99047604760476 = (iM10004760476 * (m99047604760476() + iM10004760476)) % m970476047604760476();
            int iM10004760477 = m10004760476();
            int iM99047604760477 = (iM10004760477 * (m99047604760476() + iM10004760477)) % m970476047604760476();
            return c0007;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM1010400040004000400 = m1010400040004000400((Continuation) obj);
            int iM10004760476 = ((m10004760476() + m99047604760476()) * m10004760476()) % m970476047604760476();
            m98047604760476();
            return objM1010400040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f7404310431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MME.access$getApi(MME.this);
            String str = this.f730427;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f7104270427;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f7404310431043104310431 = 1;
            Object objN = r6.N(str, whiteboxPolicyArr2, this);
            if (((m10004760476() + m99047604760476()) * m10004760476()) % m970476047604760476() != m98047604760476()) {
                int iM10004760476 = m10004760476();
                int iM99047604760476 = (iM10004760476 * (m99047604760476() + iM10004760476)) % m970476047604760476();
            }
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        /* JADX INFO: renamed from: Ѐ04000400Ѐ0400Ѐ0400, reason: contains not printable characters */
        public final Object m1010400040004000400(Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM10004760476 = m10004760476();
            int iM99047604760476 = (iM10004760476 * (m99047604760476() + iM10004760476)) % m970476047604760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateRegistrationPayload$1", f = "MME.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0008 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б043104310431ббб, reason: contains not printable characters */
        public int f75043104310431;

        /* JADX INFO: renamed from: б0431бб0431бб, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f7604310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0008(Map<String, String> map, Continuation<? super C0008> continuation) {
            super(1, continuation);
            this.f7604310431 = map;
        }

        /* JADX INFO: renamed from: е04350435еее0435, reason: contains not printable characters */
        public static int m102043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е0435ее0435, reason: contains not printable characters */
        public static int m103043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435еее0435, reason: contains not printable characters */
        public static int m10404350435() {
            return 32;
        }

        /* JADX INFO: renamed from: еее0435ее0435, reason: contains not printable characters */
        public static int m10504350435() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM10404350435 = m10404350435();
            int iM102043504350435 = (iM10404350435 * (m102043504350435() + iM10404350435)) % m10504350435();
            C0008 c0008 = MME.this.new C0008(this.f7604310431, continuation);
            int iM10404350436 = ((m10404350435() + m102043504350435()) * m10404350435()) % m10504350435();
            m103043504350435();
            return c0008;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM10404350435 = ((m10404350435() + m102043504350435()) * m10404350435()) % m10504350435();
            m103043504350435();
            int iM10404350436 = ((m10404350435() + m102043504350435()) * m10404350435()) % m10504350435();
            m103043504350435();
            return m1060400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f75043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r3 = MME.access$getApi(MME.this);
            Map<String, String> map = this.f7604310431;
            int iM10404350435 = ((m10404350435() + m102043504350435()) * m10404350435()) % m10504350435();
            m103043504350435();
            this.f75043104310431 = 1;
            Object objU = ψψψψψψξ.u(r3, map, (String) null, this, 2, (Object) null);
            int iM10404350436 = m10404350435();
            int iM102043504350435 = (iM10404350436 * (m102043504350435() + iM10404350436)) % m10504350435();
            return objU == coroutine_suspended ? coroutine_suspended : objU;
        }

        /* JADX INFO: renamed from: Ѐ04000400Ѐ04000400Ѐ, reason: contains not printable characters */
        public final Object m1060400040004000400(Continuation<? super byte[]> continuation) {
            int iM10404350435 = ((m10404350435() + m102043504350435()) * m10404350435()) % m10504350435();
            m103043504350435();
            C0008 c0008Create = create(continuation);
            int iM10404350436 = m10404350435();
            int iM102043504350435 = (iM10404350436 * (m102043504350435() + iM10404350436)) % m10504350435();
            return c0008Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$authenticate$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0009 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ f.a f78040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎЎЎ040E, reason: contains not printable characters */
        public int f79040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎ040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ r f80040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040E040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ f.d f81040E040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0009(r rVar, f.d dVar, f.a aVar, Continuation<? super C0009> continuation) {
            super(1, continuation);
            this.f80040E040E040E = rVar;
            this.f81040E040E040E = dVar;
            this.f78040E040E040E040E = aVar;
        }

        /* JADX INFO: renamed from: е04350435ееее, reason: contains not printable characters */
        public static int m10704350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435еее, reason: contains not printable characters */
        public static int m10804350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435ееее, reason: contains not printable characters */
        public static int m1090435() {
            return 24;
        }

        /* JADX INFO: renamed from: еее0435еее, reason: contains not printable characters */
        public static int m1100435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MME.this.new C0009(this.f80040E040E040E, this.f81040E040E040E, this.f78040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m1090435() + m1100435()) * m1090435()) % m10804350435() != m10704350435()) {
                int iM1090435 = ((m1090435() + m1100435()) * m1090435()) % m10804350435();
                m10704350435();
            }
            return m111040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f79040E040E040E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            r rVar = this.f80040E040E040E;
            int iM1090435 = ((m1090435() + m1100435()) * m1090435()) % m10804350435();
            m10704350435();
            f.d dVar = this.f81040E040E040E;
            int iM1090436 = ((m1090435() + m1100435()) * m1090435()) % m10804350435();
            m10704350435();
            r5.s(rVar, dVar, this.f78040E040E040E040E);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ѐ04000400ЀЀ0400Ѐ, reason: contains not printable characters */
        public final Object m111040004000400(Continuation<? super Unit> continuation) {
            if (((m1090435() + m1100435()) * m1090435()) % m10804350435() != m10704350435()) {
                int iM1090435 = ((m1090435() + m1100435()) * m1090435()) % m10804350435();
                m10704350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$init$1", f = "MME.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0010 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б04310431043104310431б, reason: contains not printable characters */
        public int f8304310431043104310431;

        /* JADX INFO: renamed from: б04310431ббб0431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f84043104310431;

        /* JADX INFO: renamed from: б0431б0431бб0431, reason: contains not printable characters */
        public final /* synthetic */ String f85043104310431;

        /* JADX INFO: renamed from: б0431бббб0431, reason: contains not printable characters */
        public final /* synthetic */ MME f8604310431;

        /* JADX INFO: renamed from: бб0431ббб0431, reason: contains not printable characters */
        public final /* synthetic */ String f8704310431;

        /* JADX INFO: renamed from: ббб0431бб0431, reason: contains not printable characters */
        public final /* synthetic */ String f8804310431;

        /* JADX INFO: renamed from: бббббб0431, reason: contains not printable characters */
        public final /* synthetic */ Application f890431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0010(Application application, MME mme, String str, byte[] bArr, String str2, String str3, Continuation<? super C0010> continuation) {
            super(1, continuation);
            this.f890431 = application;
            this.f8604310431 = mme;
            this.f8704310431 = str;
            this.f84043104310431 = bArr;
            this.f8804310431 = str2;
            this.f85043104310431 = str3;
        }

        /* JADX INFO: renamed from: Ѷ047604760476ѶѶѶ, reason: contains not printable characters */
        public static int m112047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶѶ, reason: contains not printable characters */
        public static int m11304760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476ѶѶѶ, reason: contains not printable characters */
        public static int m11404760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476ѶѶѶ, reason: contains not printable characters */
        public static int m1150476() {
            return 74;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0010 c0010 = new C0010(this.f890431, this.f8604310431, this.f8704310431, this.f84043104310431, this.f8804310431, this.f85043104310431, continuation);
            int iM1150476 = ((m1150476() + m11404760476()) * m1150476()) % m112047604760476();
            m11304760476();
            int iM1150477 = m1150476();
            int iM11404760476 = (iM1150477 * (m11404760476() + iM1150477)) % m112047604760476();
            return c0010;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m1150476() + m11404760476()) * m1150476()) % m112047604760476() != m11304760476()) {
                int iM1150476 = ((m1150476() + m11404760476()) * m1150476()) % m112047604760476();
                m11304760476();
            }
            return m116040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8304310431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.SUCCESS;
            }
            ResultKt.throwOnFailure(obj);
            int iM1150476 = m1150476();
            int iM11404760476 = (iM1150476 * (m11404760476() + iM1150476)) % m112047604760476();
            rrdmyaixwdidvtq.p0.h(this.f890431);
            ψψψψψψξ r3 = MME.access$getApi(this.f8604310431);
            String str = this.f8704310431;
            int iM1150477 = ((m1150476() + m11404760476()) * m1150476()) % m112047604760476();
            m11304760476();
            byte[] bArr = this.f84043104310431;
            String str2 = this.f8804310431;
            String str3 = this.f85043104310431;
            this.f8304310431043104310431 = 1;
            return r3.c(str, bArr, str2, str3, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
        }

        /* JADX INFO: renamed from: Ѐ04000400ЀЀЀ0400, reason: contains not printable characters */
        public final Object m116040004000400(Continuation<? super String> continuation) {
            int iM1150476 = ((m1150476() + m11404760476()) * m1150476()) % m112047604760476();
            m11304760476();
            C0010 c0010Create = create(continuation);
            int iM1150477 = m1150476();
            int iM11404760476 = (iM1150477 * (m11404760476() + iM1150477)) % m112047604760476();
            return c0010Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθππθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getLocalModelScoringState$1", f = "MME.kt", i = {}, l = {811}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0011 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: бб04310431б0431б, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f91043104310431;

        /* JADX INFO: renamed from: ббб0431б0431б, reason: contains not printable characters */
        public int f9204310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0011(MMEConstants.MLEventType mLEventType, Continuation<? super C0011> continuation) {
            super(1, continuation);
            this.f91043104310431 = mLEventType;
        }

        /* JADX INFO: renamed from: е04350435ее04350435, reason: contains not printable characters */
        public static int m1170435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435е04350435, reason: contains not printable characters */
        public static int m1180435043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435ее04350435, reason: contains not printable characters */
        public static int m119043504350435() {
            return 67;
        }

        /* JADX INFO: renamed from: еее0435е04350435, reason: contains not printable characters */
        public static int m120043504350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m119043504350435() + m120043504350435()) * m119043504350435()) % m1180435043504350435() != m1170435043504350435()) {
                int iM119043504350435 = ((m119043504350435() + m120043504350435()) * m119043504350435()) % m1180435043504350435();
                m1170435043504350435();
            }
            return MME.this.new C0011(this.f91043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM12104000400040004000400 = m12104000400040004000400((Continuation) obj);
            int iM119043504350435 = m119043504350435() + m120043504350435();
            int iM119043504350436 = ((m119043504350435() + m120043504350435()) * m119043504350435()) % m1180435043504350435();
            m1170435043504350435();
            int iM119043504350437 = (iM119043504350435 * m119043504350435()) % m1180435043504350435();
            m1170435043504350435();
            return objM12104000400040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9204310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            MMEConstants.MLEventType mLEventType = this.f91043104310431;
            this.f9204310431 = 1;
            int iM119043504350435 = ((m119043504350435() + m120043504350435()) * m119043504350435()) % m1180435043504350435();
            m1170435043504350435();
            Object objT = r5.t(mLEventType, this);
            int iM119043504350436 = ((m119043504350435() + m120043504350435()) * m119043504350435()) % m1180435043504350435();
            m1170435043504350435();
            return objT == coroutine_suspended ? coroutine_suspended : objT;
        }

        /* JADX INFO: renamed from: Ѐ04000400040004000400Ѐ, reason: contains not printable characters */
        public final Object m12104000400040004000400(Continuation<? super MLScoringLog> continuation) {
            C0011 c0011Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM119043504350435 = m119043504350435();
            int iM120043504350435 = (iM119043504350435 * (m120043504350435() + iM119043504350435)) % m1180435043504350435();
            return c0011Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθππππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/MMENetworking;", "invoke"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class C0012 extends Lambda implements Function0<MMENetworking> {

        /* JADX INFO: renamed from: б0431б04310431б0431, reason: contains not printable characters */
        public static final C0012 f930431043104310431;

        static {
            C0012 c0012 = new C0012();
            int iM12504760476 = ((m12504760476() + m124047604760476()) * m12504760476()) % m1220476047604760476();
            m123047604760476();
            f930431043104310431 = c0012;
            int iM12504760477 = m12504760476();
            int iM124047604760476 = (iM12504760477 * (m124047604760476() + iM12504760477)) % m1220476047604760476();
        }

        public C0012() {
            super(0);
        }

        /* JADX INFO: renamed from: Ѷ047604760476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m1220476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m123047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m124047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m12504760476() {
            return 21;
        }

        /* JADX INFO: renamed from: Ѐ040004000400ЀЀ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final MMENetworking invoke() {
            n0 n0VarA = n0.u.a();
            int iM12504760476 = (m12504760476() + m124047604760476()) * m12504760476();
            int iM12504760477 = ((m12504760476() + m124047604760476()) * m12504760476()) % m1220476047604760476();
            m123047604760476();
            int iM1220476047604760476 = iM12504760476 % m1220476047604760476();
            m123047604760476();
            return n0VarA.j();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxDestroyItem$1", f = "MME.kt", i = {}, l = {948}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0013 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б0431б0431043104310431, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f9504310431043104310431;

        /* JADX INFO: renamed from: бб0431б043104310431, reason: contains not printable characters */
        public int f960431043104310431;

        /* JADX INFO: renamed from: ббб0431043104310431, reason: contains not printable characters */
        public final /* synthetic */ String f970431043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0013(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0013> continuation) {
            super(1, continuation);
            this.f970431043104310431 = str;
            this.f9504310431043104310431 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶѶ0476, reason: contains not printable characters */
        public static int m127047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶ0476, reason: contains not printable characters */
        public static int m12804760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶѶ0476, reason: contains not printable characters */
        public static int m12904760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶѶѶ0476, reason: contains not printable characters */
        public static int m1300476() {
            return 8;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0013 c0013 = MME.this.new C0013(this.f970431043104310431, this.f9504310431043104310431, continuation);
            int iM1300476 = m1300476();
            int iM12904760476 = (iM1300476 * (m12904760476() + iM1300476)) % m127047604760476();
            int iM1300477 = ((m1300476() + m12904760476()) * m1300476()) % m127047604760476();
            m12804760476();
            return c0013;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM1300476 = m1300476();
            int iM12904760476 = (iM1300476 * (m12904760476() + iM1300476)) % m127047604760476();
            Object objM131040004000400 = m131040004000400((Continuation) obj);
            int iM1300477 = ((m1300476() + m12904760476()) * m1300476()) % m127047604760476();
            m12804760476();
            return objM131040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f960431043104310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r6 = MME.access$getApi(MME.this);
                String str = this.f970431043104310431;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f9504310431043104310431;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f960431043104310431 = 1;
                return r6.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return MMEConstants.SUCCESS;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            if (((m1300476() + m12904760476()) * m1300476()) % m127047604760476() == m12804760476()) {
                throw illegalStateException;
            }
            int iM1300476 = ((m1300476() + m12904760476()) * m1300476()) % m127047604760476();
            m12804760476();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ0400Ѐ0400, reason: contains not printable characters */
        public final Object m131040004000400(Continuation<? super String> continuation) {
            int iM1300476 = m1300476();
            if ((iM1300476 * (m12904760476() + iM1300476)) % m127047604760476() != 0) {
                int iM1300477 = ((m1300476() + m12904760476()) * m1300476()) % m127047604760476();
                m12804760476();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateListRequestPayload$1", f = "MME.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0014 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б04310431бббб, reason: contains not printable characters */
        public int f9804310431;

        /* JADX INFO: renamed from: б0431б0431ббб, reason: contains not printable characters */
        public final /* synthetic */ List<String> f9904310431;

        /* JADX INFO: renamed from: бб04310431ббб, reason: contains not printable characters */
        public final /* synthetic */ String f10004310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0014(List<String> list, String str, Continuation<? super C0014> continuation) {
            super(1, continuation);
            this.f9904310431 = list;
            this.f10004310431 = str;
        }

        /* JADX INFO: renamed from: е04350435043504350435е, reason: contains not printable characters */
        public static int m13204350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ееее0435, reason: contains not printable characters */
        public static int m13304350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435043504350435е, reason: contains not printable characters */
        public static int m1340435043504350435() {
            return 90;
        }

        /* JADX INFO: renamed from: ееееее0435, reason: contains not printable characters */
        public static int m1350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0014 c0014 = MME.this.new C0014(this.f9904310431, this.f10004310431, continuation);
            int iM1340435043504350435 = ((m1340435043504350435() + m1350435()) * m1340435043504350435()) % m13304350435();
            m13204350435043504350435();
            return c0014;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM1340435043504350435 = m1340435043504350435();
            int iM1350435 = (iM1340435043504350435 * (m1350435() + iM1340435043504350435)) % m13304350435();
            int iM1340435043504350436 = m1340435043504350435();
            int iM1350436 = (iM1340435043504350436 * (m1350435() + iM1340435043504350436)) % m13304350435();
            return m136040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9804310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r5 = MME.access$getApi(MME.this);
                List<String> list = this.f9904310431;
                String str = this.f10004310431;
                this.f9804310431 = 1;
                Object objY = r5.y(list, str, this);
                return objY == coroutine_suspended ? coroutine_suspended : objY;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM1340435043504350435 = m1340435043504350435();
                int iM1350435 = (iM1340435043504350435 * (m1350435() + iM1340435043504350435)) % m13304350435();
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM1340435043504350436 = ((m1340435043504350435() + m1350435()) * m1340435043504350435()) % m13304350435();
            m13204350435043504350435();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ04000400Ѐ, reason: contains not printable characters */
        public final Object m136040004000400(Continuation<? super byte[]> continuation) {
            C0014 c0014Create = create(continuation);
            int iM1340435043504350435 = m1340435043504350435() + m1350435();
            int iM1340435043504350436 = m1340435043504350435();
            int iM1340435043504350437 = ((m1340435043504350435() + m1350435()) * m1340435043504350435()) % m13304350435();
            m13204350435043504350435();
            int iM13304350435 = (iM1340435043504350435 * iM1340435043504350436) % m13304350435();
            m13204350435043504350435();
            return c0014Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/api/ApiCore;", "invoke"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class C0015 extends Lambda implements Function0<ψψψψψψξ> {

        /* JADX INFO: renamed from: ЎЎ040EЎЎЎ040E, reason: contains not printable characters */
        public static final C0015 f102040E040E;

        static {
            C0015 c0015 = new C0015();
            int iM1400442044204420442 = ((m1400442044204420442() + m13804420442044204420442()) * m1400442044204420442()) % m13904420442044204420442();
            m1370435();
            int iM1400442044204420443 = m1400442044204420442();
            int iM13804420442044204420442 = (iM1400442044204420443 * (m13804420442044204420442() + iM1400442044204420443)) % m13904420442044204420442();
            f102040E040E = c0015;
        }

        public C0015() {
            super(0);
        }

        /* JADX INFO: renamed from: е0435еееее, reason: contains not printable characters */
        public static int m1370435() {
            return 0;
        }

        /* JADX INFO: renamed from: т0442т0442044204420442, reason: contains not printable characters */
        public static int m13804420442044204420442() {
            return 1;
        }

        /* JADX INFO: renamed from: тт04420442044204420442, reason: contains not printable characters */
        public static int m13904420442044204420442() {
            return 2;
        }

        /* JADX INFO: renamed from: ттт0442044204420442, reason: contains not printable characters */
        public static int m1400442044204420442() {
            return 14;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            if (((m1400442044204420442() + m13804420442044204420442()) * m1400442044204420442()) % m13904420442044204420442() != m1370435()) {
                int iM1400442044204420442 = ((m1400442044204420442() + m13804420442044204420442()) * m1400442044204420442()) % m13904420442044204420442();
                m1370435();
            }
            return m14104000400();
        }

        /* JADX INFO: renamed from: ЀЀ0400ЀЀ0400Ѐ, reason: contains not printable characters */
        public final ψψψψψψξ m14104000400() {
            n0 n0VarA = n0.u.a();
            int iM1400442044204420442 = ((m1400442044204420442() + m13804420442044204420442()) * m1400442044204420442()) % m13904420442044204420442();
            m1370435();
            ψψψψψψξ r2 = n0VarA.b();
            int iM1400442044204420443 = m1400442044204420442();
            int iM13804420442044204420442 = (iM1400442044204420443 * (m13804420442044204420442() + iM1400442044204420443)) % m13904420442044204420442();
            return r2;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY, MMEConstants.EMPTY, "kotlin.jvm.PlatformType", MMEConstants.EMPTY, MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$handlePayload$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0016 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: бб0431043104310431б, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1040431043104310431;

        /* JADX INFO: renamed from: ббб043104310431б, reason: contains not printable characters */
        public int f105043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0016(byte[] bArr, Continuation<? super C0016> continuation) {
            super(1, continuation);
            this.f1040431043104310431 = bArr;
        }

        /* JADX INFO: renamed from: ее04350435043504350435, reason: contains not printable characters */
        public static int m14204350435043504350435() {
            return 69;
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶѶѶ, reason: contains not printable characters */
        public static int m14304760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶѶ, reason: contains not printable characters */
        public static int m1440476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶѶѶ, reason: contains not printable characters */
        public static int m1450476() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0016 c0016 = MME.this.new C0016(this.f1040431043104310431, continuation);
            int iM14204350435043504350435 = m14204350435043504350435();
            if ((iM14204350435043504350435 * (m1440476() + iM14204350435043504350435)) % m1450476() != 0) {
                int iM14204350435043504350436 = m14204350435043504350435();
                int iM1440476 = (iM14204350435043504350436 * (m1440476() + iM14204350435043504350436)) % m1450476();
            }
            return c0016;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM14204350435043504350435 = ((m14204350435043504350435() + m1440476()) * m14204350435043504350435()) % m1450476();
            m14304760476();
            return m14604000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f105043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            int iM14204350435043504350435 = m14204350435043504350435();
            if ((iM14204350435043504350435 * (m1440476() + iM14204350435043504350435)) % m1450476() != 0) {
                int iM14204350435043504350436 = m14204350435043504350435();
                int iM1440476 = (iM14204350435043504350436 * (m1440476() + iM14204350435043504350436)) % m1450476();
            }
            return MME.access$getApi(mme).h(this.f1040431043104310431);
        }

        /* JADX INFO: renamed from: ЀЀ0400ЀЀЀ0400, reason: contains not printable characters */
        public final Object m14604000400(Continuation<? super Map<String, Object>> continuation) {
            C0016 c0016Create = create(continuation);
            int iM14204350435043504350435 = m14204350435043504350435();
            int iM1440476 = (iM14204350435043504350435 * (m1440476() + iM14204350435043504350435)) % m1450476();
            Object objInvokeSuspend = c0016Create.invokeSuspend(Unit.INSTANCE);
            int iM14204350435043504350436 = ((m14204350435043504350435() + m1440476()) * m14204350435043504350435()) % m1450476();
            m14304760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθπθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getListVersion$1", f = "MME.kt", i = {}, l = {693}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0017 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б04310431бб0431б, reason: contains not printable characters */
        public final /* synthetic */ String f106043104310431;

        /* JADX INFO: renamed from: б0431ббб0431б, reason: contains not printable characters */
        public int f10704310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0017(String str, Continuation<? super C0017> continuation) {
            super(1, continuation);
            this.f106043104310431 = str;
        }

        /* JADX INFO: renamed from: е0435043504350435е0435, reason: contains not printable characters */
        public static int m14704350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435еее04350435, reason: contains not printable characters */
        public static int m148043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее043504350435е0435, reason: contains not printable characters */
        public static int m1490435043504350435() {
            return 77;
        }

        /* JADX INFO: renamed from: еееее04350435, reason: contains not printable characters */
        public static int m15004350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM1490435043504350435 = m1490435043504350435();
            int iM15004350435 = (iM1490435043504350435 * (m15004350435() + iM1490435043504350435)) % m148043504350435();
            return MME.this.new C0017(this.f106043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM1510400040004000400 = m1510400040004000400((Continuation) obj);
            int iM1490435043504350435 = ((m1490435043504350435() + m15004350435()) * m1490435043504350435()) % m148043504350435();
            int iM1490435043504350436 = m1490435043504350435();
            int iM15004350435 = (iM1490435043504350436 * (m15004350435() + iM1490435043504350436)) % m148043504350435();
            m14704350435043504350435();
            return objM1510400040004000400;
        }

        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM1490435043504350435 = m1490435043504350435();
            int iM15004350435 = (iM1490435043504350435 * (m15004350435() + iM1490435043504350435)) % m148043504350435();
            int i = this.f10704310431;
            if (i == 0) {
                int iM1490435043504350436 = ((m1490435043504350435() + m15004350435()) * m1490435043504350435()) % m148043504350435();
                m14704350435043504350435();
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r5 = MME.access$getApi(MME.this);
                String str = this.f106043104310431;
                this.f10704310431 = 1;
                obj = r5.j(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            if (str2 != null) {
                return str2;
            }
            throw new InMobileFailedException(MMEConstants.MISSING_SIGFILE, "Could not find a valid sigfile");
        }

        /* JADX INFO: renamed from: ЀЀ0400040004000400Ѐ, reason: contains not printable characters */
        public final Object m1510400040004000400(Continuation<? super String> continuation) {
            int iM1490435043504350435 = m1490435043504350435();
            int iM15004350435 = (iM1490435043504350435 * (m15004350435() + iM1490435043504350435)) % m148043504350435();
            C0017 c0017Create = create(continuation);
            int iM1490435043504350436 = m1490435043504350435();
            int iM15004350436 = (iM1490435043504350436 * (m15004350435() + iM1490435043504350436)) % m148043504350435();
            return c0017Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doUnRegister$1", f = "MME.kt", i = {1}, l = {773, 777}, m = "invokeSuspend", n = {"payload"}, s = {"L$0"})
    public static final class C0018 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040EЎЎ040E040E, reason: contains not printable characters */
        public Object f109040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040EЎ040E040E, reason: contains not printable characters */
        public int f111040E040E040E;

        /* JADX INFO: renamed from: com.inmobile.MME$θπθππθθ$θθπππθθ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", MMEConstants.EMPTY, "invoke"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class C0019 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: ЎЎ040E040EЎ040E040E, reason: contains not printable characters */
            public static final C0019 f112040E040E040E040E;

            static {
                C0019 c0019 = new C0019();
                int iM15904350435 = m15904350435();
                int iM16004350435 = (iM15904350435 * (m16004350435() + iM15904350435)) % m158043504350435();
                f112040E040E040E040E = c0019;
            }

            public C0019() {
                super(0);
            }

            /* JADX INFO: renamed from: е04350435ее0435е, reason: contains not printable characters */
            public static int m157043504350435() {
                return 0;
            }

            /* JADX INFO: renamed from: е0435е0435е0435е, reason: contains not printable characters */
            public static int m158043504350435() {
                return 2;
            }

            /* JADX INFO: renamed from: ее0435ее0435е, reason: contains not printable characters */
            public static int m15904350435() {
                return 15;
            }

            /* JADX INFO: renamed from: еее0435е0435е, reason: contains not printable characters */
            public static int m16004350435() {
                return 1;
            }

            /* JADX INFO: renamed from: ЀЀ04000400Ѐ0400Ѐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final String invoke() {
                int iM15904350435 = ((m15904350435() + m16004350435()) * m15904350435()) % m158043504350435();
                m157043504350435();
                int iM15904350436 = ((m15904350435() + m16004350435()) * m15904350435()) % m158043504350435();
                m157043504350435();
                return "Unregistration with the server failed. Cleanup will proceed anyway.";
            }
        }

        public C0018(Continuation<? super C0018> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: е0435043504350435ее, reason: contains not printable characters */
        public static int m1520435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435еее0435е, reason: contains not printable characters */
        public static int m15304350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее043504350435ее, reason: contains not printable characters */
        public static int m154043504350435() {
            return 10;
        }

        /* JADX INFO: renamed from: еееее0435е, reason: contains not printable characters */
        public static int m1550435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM154043504350435 = m154043504350435();
            int iM1550435 = (iM154043504350435 * (m1550435() + iM154043504350435)) % m15304350435();
            int iM154043504350436 = m154043504350435();
            int iM1550436 = (iM154043504350436 * (m1550435() + iM154043504350436)) % m15304350435();
            return MME.this.new C0018(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0099 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f111040E040E040E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MME mme = MME.this;
                    Result.Companion companion = Result.Companion;
                    ψψψψψψξ r6 = MME.access$getApi(mme);
                    this.f111040E040E040E = 1;
                    obj = r6.o(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    int iM154043504350435 = ((m154043504350435() + m1550435()) * m154043504350435()) % m15304350435();
                    m1520435043504350435();
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = this.f109040E040E040E040E;
                    ResultKt.throwOnFailure(obj);
                }
                if (Result.isFailure-impl(obj3)) {
                    return null;
                }
                return obj3;
                obj2 = Result.constructor-impl((byte[]) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                w0.f(s0.a, th2, C0019.f112040E040E040E040E);
            }
            ψψψψψψξ r1 = MME.access$getApi(MME.this);
            this.f109040E040E040E040E = obj2;
            this.f111040E040E040E = 2;
            Object objA = r1.a(this);
            int iM154043504350436 = ((m154043504350435() + m1550435()) * m154043504350435()) % m15304350435();
            m1520435043504350435();
            if (objA != coroutine_suspended) {
                obj3 = obj2;
                if (Result.isFailure-impl(obj3)) {
                    return null;
                }
                return obj3;
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: Ѐ040004000400Ѐ0400Ѐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super byte[]> continuation) {
            int iM154043504350435 = m154043504350435();
            if ((iM154043504350435 * (m1550435() + iM154043504350435)) % m15304350435() != 0) {
                int iM154043504350436 = m154043504350435();
                int iM1550435 = (iM154043504350436 * (m1550435() + iM154043504350436)) % m15304350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθπππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isRegistered$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0020 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: б04310431б0431б0431, reason: contains not printable characters */
        public int f1130431043104310431;

        public C0020(Continuation<? super C0020> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m162047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m16304760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m16404760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m1650476() {
            return 37;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM1650476 = m1650476();
            int iM16404760476 = (iM1650476 * (m16404760476() + iM1650476)) % m162047604760476();
            return MME.this.new C0020(continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m1650476() + m16404760476()) * m1650476()) % m162047604760476() != m16304760476()) {
                int iM1650476 = ((m1650476() + m16404760476()) * m1650476()) % m162047604760476();
                m16304760476();
            }
            return m166040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1130431043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            try {
                Result.Companion companion = Result.Companion;
                int iM1650476 = ((m1650476() + m16404760476()) * m1650476()) % m162047604760476();
                m16304760476();
                obj2 = Result.constructor-impl(Boxing.boxBoolean(MME.access$getApi(mme).v()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 == null) {
                return obj2;
            }
            s0.a aVar = s0.a;
            int iM1650477 = m1650476();
            int iM16404760476 = (iM1650477 * (m16404760476() + iM1650477)) % m162047604760476();
            aVar.h("An error occurred when attempting to determine whether registration occurred. Precedent and documentation for the MME demand that we return `false` in this case, even if that is inaccurate.", new Object[0]);
            aVar.d(th2);
            return Boxing.boxBoolean(false);
        }

        /* JADX INFO: renamed from: ЀЀ04000400ЀЀ0400, reason: contains not printable characters */
        public final Object m166040004000400(Continuation<? super Boolean> continuation) {
            int iM1650476 = m1650476();
            int iM16404760476 = (iM1650476 * (m16404760476() + iM1650476)) % m162047604760476();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM1650477 = ((m1650476() + m16404760476()) * m1650476()) % m162047604760476();
            m16304760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxUpdateItem$1", f = "MME.kt", i = {}, l = {903}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0021 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ч042704270427ЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f115042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427ЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ String f11704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427ЧЧЧ, reason: contains not printable characters */
        public int f1180427;

        /* JADX INFO: renamed from: ЧЧЧЧ0427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1190427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0021(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0021> continuation) {
            super(1, continuation);
            this.f11704270427 = str;
            this.f115042704270427 = bArr;
            this.f1190427 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ0476Ѷ0476, reason: contains not printable characters */
        public static int m1670476047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ0476Ѷ0476, reason: contains not printable characters */
        public static int m168047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ0476Ѷ0476, reason: contains not printable characters */
        public static int m169047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ0476Ѷ0476, reason: contains not printable characters */
        public static int m17004760476() {
            return 66;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM17004760476 = m17004760476();
            int iM168047604760476 = (iM17004760476 * (m168047604760476() + iM17004760476)) % m169047604760476();
            C0021 c0021 = MME.this.new C0021(this.f11704270427, this.f115042704270427, this.f1190427, continuation);
            int iM17004760477 = m17004760476();
            int iM168047604760477 = (iM17004760477 * (m168047604760476() + iM17004760477)) % m169047604760476();
            return c0021;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM17004760476 = ((m17004760476() + m168047604760476()) * m17004760476()) % m169047604760476();
            m1670476047604760476();
            return m171040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1180427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r7 = MME.access$getApi(MME.this);
            String str = this.f11704270427;
            byte[] bArr = this.f115042704270427;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f1190427;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f1180427 = 1;
            if (r7.O(str, bArr, whiteboxPolicyArr2, this) != coroutine_suspended) {
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            int iM17004760476 = m17004760476();
            if ((iM17004760476 * (m168047604760476() + iM17004760476)) % m169047604760476() != 0) {
                int iM17004760477 = m17004760476();
                int iM168047604760476 = (iM17004760477 * (m168047604760476() + iM17004760477)) % m169047604760476();
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: ЀЀЀ04000400Ѐ0400, reason: contains not printable characters */
        public final Object m171040004000400(Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateRegistrationPayload$2", f = "MME.kt", i = {}, l = {1024}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0022 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б0431б04310431бб, reason: contains not printable characters */
        public final /* synthetic */ String f121043104310431;

        /* JADX INFO: renamed from: бб0431б0431бб, reason: contains not printable characters */
        public int f12204310431;

        /* JADX INFO: renamed from: ббб04310431бб, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f12304310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0022(Map<String, String> map, String str, Continuation<? super C0022> continuation) {
            super(1, continuation);
            this.f12304310431 = map;
            this.f121043104310431 = str;
        }

        /* JADX INFO: renamed from: е043504350435ее0435, reason: contains not printable characters */
        public static int m1720435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее0435е0435, reason: contains not printable characters */
        public static int m173043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435ее0435, reason: contains not printable characters */
        public static int m174043504350435() {
            return 76;
        }

        /* JADX INFO: renamed from: ееее0435е0435, reason: contains not printable characters */
        public static int m17504350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0022 c0022 = MME.this.new C0022(this.f12304310431, this.f121043104310431, continuation);
            int iM174043504350435 = ((m174043504350435() + m17504350435()) * m174043504350435()) % m173043504350435();
            m1720435043504350435();
            int iM174043504350436 = m174043504350435();
            int iM17504350435 = (iM174043504350436 * (m17504350435() + iM174043504350436)) % m173043504350435();
            return c0022;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM174043504350435 = m174043504350435();
            int iM17504350435 = (iM174043504350435 * (m17504350435() + iM174043504350435)) % m173043504350435();
            return m176040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM174043504350435 = ((m174043504350435() + m17504350435()) * m174043504350435()) % m173043504350435();
            m1720435043504350435();
            int i = this.f12204310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            Map<String, String> map = this.f12304310431;
            String str = this.f121043104310431;
            this.f12204310431 = 1;
            Object objD = r5.d(map, str, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        /* JADX INFO: renamed from: ЀЀЀ040004000400Ѐ, reason: contains not printable characters */
        public final Object m176040004000400(Continuation<? super byte[]> continuation) {
            C0022 c0022Create = create(continuation);
            if (((m174043504350435() + m17504350435()) * m174043504350435()) % m173043504350435() != m1720435043504350435()) {
                int iM174043504350435 = m174043504350435();
                int iM17504350435 = (iM174043504350435 * (m17504350435() + iM174043504350435)) % m173043504350435();
            }
            return c0022Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doGenerateLogPayload$1", f = "MME.kt", i = {}, l = {580}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMME.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MME.kt\ncom/inmobile/MME$doGenerateLogPayload$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1155:1\n1603#2,9:1156\n1855#2:1165\n1856#2:1167\n1612#2:1168\n1#3:1166\n*S KotlinDebug\n*F\n+ 1 MME.kt\ncom/inmobile/MME$doGenerateLogPayload$1\n*L\n570#1:1156,9\n570#1:1165\n570#1:1167\n570#1:1168\n570#1:1166\n*E\n"})
    public static final class C0023 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f124040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ List<String> f125040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎ040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ String f126040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ boolean f127040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040E040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f128040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f129040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ MME f130040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎ040EЎ040E, reason: contains not printable characters */
        public int f131040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0023(boolean z, Map<String, String> map, List<String> list, MME mme, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0023> continuation) {
            super(1, continuation);
            this.f127040E040E040E = z;
            this.f129040E040E040E = map;
            this.f125040E040E040E040E = list;
            this.f130040E040E040E = mme;
            this.f126040E040E040E040E = str;
            this.f128040E040E040E040E = map2;
            this.f124040E040E040E040E040E = mLEventType;
        }

        /* JADX INFO: renamed from: е043504350435еее, reason: contains not printable characters */
        public static int m177043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее0435ее, reason: contains not printable characters */
        public static int m17804350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435еее, reason: contains not printable characters */
        public static int m17904350435() {
            return 3;
        }

        /* JADX INFO: renamed from: ееее0435ее, reason: contains not printable characters */
        public static int m1800435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0023(this.f127040E040E040E, this.f129040E040E040E, this.f125040E040E040E040E, this.f130040E040E040E, this.f126040E040E040E040E, this.f128040E040E040E040E, this.f124040E040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM17904350435 = m17904350435();
            int iM1800435 = (iM17904350435 * (m1800435() + iM17904350435)) % m17804350435();
            Object objM18104000400 = m18104000400((Continuation) obj);
            int iM17904350436 = ((m17904350435() + m1800435()) * m17904350435()) % m17804350435();
            m177043504350435();
            return objM18104000400;
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            List listEmptyList;
            Map<String, String> map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f131040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            if (this.f127040E040E040E && ((map = this.f129040E040E040E) == null || map.isEmpty())) {
                int iM17904350435 = ((m17904350435() + m1800435()) * m17904350435()) % m17804350435();
                m177043504350435();
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_CUSTOMLOG, "CustomLog parameter is null or empty");
            }
            List<String> list = this.f125040E040E040E040E;
            if (list != null) {
                listEmptyList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    h hVarA = h.о043E043Eоооо.a((String) it.next());
                    if (hVarA != null) {
                        listEmptyList.add(hVarA);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list2 = listEmptyList;
            List<String> listEmptyList2 = this.f125040E040E040E040E;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            boolean zContains = listEmptyList2.contains(MMEConstants.AMD_LOG);
            if (!zContains && list2.isEmpty()) {
                List<String> listEmptyList3 = this.f125040E040E040E040E;
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt.emptyList();
                }
                if (!listEmptyList3.isEmpty()) {
                    List<String> listEmptyList4 = this.f125040E040E040E040E;
                    if (listEmptyList4 == null) {
                        listEmptyList4 = CollectionsKt.emptyList();
                    }
                    throw new InvalidParameterException(MMEConstants.SELECTED_LOGS_NOT_IN_SERVER_LOG_CONFIGURATION, "Selected logs are not in the server log config: " + listEmptyList4);
                }
            }
            ψψψψψψξ r3 = MME.access$getApi(this.f130040E040E040E);
            Map<String, String> map2 = this.f129040E040E040E;
            String str = this.f126040E040E040E040E;
            Map<MMEConstants.DISCLOSURES, Boolean> map3 = this.f128040E040E040E040E;
            MMEConstants.MLEventType mLEventType = this.f124040E040E040E040E040E;
            int iM17904350436 = ((m17904350435() + m1800435()) * m17904350435()) % m17804350435();
            m177043504350435();
            this.f131040E040E = 1;
            Object objD = r3.D(list2, zContains, map2, str, map3, mLEventType, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        /* JADX INFO: renamed from: ЀЀЀ0400Ѐ0400Ѐ, reason: contains not printable characters */
        public final Object m18104000400(Continuation<? super byte[]> continuation) {
            int iM17904350435 = ((m17904350435() + m1800435()) * m17904350435()) % m17804350435();
            m177043504350435();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isBiometricsEnrolled$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0024 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: бб04310431бб0431, reason: contains not printable characters */
        public int f133043104310431;

        public C0024(Continuation<? super C0024> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ0476ѶѶ, reason: contains not printable characters */
        public static int m182047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ0476ѶѶ, reason: contains not printable characters */
        public static int m18304760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ0476ѶѶ, reason: contains not printable characters */
        public static int m18404760476() {
            return 2;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ0476ѶѶ, reason: contains not printable characters */
        public static int m1850476() {
            return 99;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0024 c0024 = MME.this.new C0024(continuation);
            if (((m1850476() + m18304760476()) * m1850476()) % m18404760476() != m182047604760476()) {
                int iM1850476 = ((m1850476() + m18304760476()) * m1850476()) % m18404760476();
                m182047604760476();
            }
            return c0024;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM1850476 = m1850476();
            int iM18304760476 = (iM1850476 * (m18304760476() + iM1850476)) % m18404760476();
            return m18604000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            int iM1850476 = m1850476();
            if ((iM1850476 * (m18304760476() + iM1850476)) % m18404760476() != 0) {
                int iM1850477 = ((m1850476() + m18304760476()) * m1850476()) % m18404760476();
                m182047604760476();
            }
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f133043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(MME.access$getApi(MME.this).E());
        }

        /* JADX INFO: renamed from: ЀЀЀ0400ЀЀ0400, reason: contains not printable characters */
        public final Object m18604000400(Continuation<? super Boolean> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπππθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getMalwareDetectionState$1", f = "MME.kt", i = {}, l = {856}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0025 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: б043104310431б0431б, reason: contains not printable characters */
        public int f1340431043104310431;

        public C0025(Continuation<? super C0025> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: е043504350435е04350435, reason: contains not printable characters */
        public static int m18704350435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435ее043504350435, reason: contains not printable characters */
        public static int m1880435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее04350435е04350435, reason: contains not printable characters */
        public static int m1890435043504350435() {
            return 9;
        }

        /* JADX INFO: renamed from: ееее043504350435, reason: contains not printable characters */
        public static int m190043504350435() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0025 c0025 = MME.this.new C0025(continuation);
            int iM1890435043504350435 = m1890435043504350435();
            int iM18704350435043504350435 = (iM1890435043504350435 * (m18704350435043504350435() + iM1890435043504350435)) % m190043504350435();
            int iM1890435043504350436 = m1890435043504350435();
            int iM18704350435043504350436 = (iM1890435043504350436 * (m18704350435043504350435() + iM1890435043504350436)) % m190043504350435();
            return c0025;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super MalwareLog> continuation = (Continuation) obj;
            int iM1890435043504350435 = m1890435043504350435();
            if ((iM1890435043504350435 * (m18704350435043504350435() + iM1890435043504350435)) % m190043504350435() != 0) {
                int iM1890435043504350436 = m1890435043504350435();
                int iM18704350435043504350435 = (iM1890435043504350436 * (m18704350435043504350435() + iM1890435043504350436)) % m190043504350435();
            }
            return m1910400(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1340431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM1890435043504350435 = m1890435043504350435();
                int iM18704350435043504350435 = (iM1890435043504350435 * (m18704350435043504350435() + iM1890435043504350435)) % m190043504350435();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            int iM1890435043504350436 = m1890435043504350435();
            int iM18704350435043504350436 = (iM1890435043504350436 * (m18704350435043504350435() + iM1890435043504350436)) % m190043504350435();
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            this.f1340431043104310431 = 1;
            Object objB = r4.b(this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        /* JADX INFO: renamed from: ЀЀЀЀЀЀ0400, reason: contains not printable characters */
        public final Object m1910400(Continuation<? super MalwareLog> continuation) {
            if (((m1890435043504350435() + m18704350435043504350435()) * m1890435043504350435()) % m190043504350435() != m1880435043504350435()) {
                int iM1890435043504350435 = ((m1890435043504350435() + m18704350435043504350435()) * m1890435043504350435()) % m190043504350435();
                m1880435043504350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateCustomerResponsePayload$1", f = "MME.kt", i = {}, l = {1055}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0026 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040EЎ040E040E, reason: contains not printable characters */
        public int f136040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f137040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f138040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f139040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040E040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f140040E040E040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0026(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super C0026> continuation) {
            super(1, continuation);
            this.f138040E040E040E040E = inAuthenticateMessage;
            this.f139040E040E040E040E = str;
            this.f137040E040E040E040E040E = str2;
            this.f140040E040E040E040E = str3;
        }

        /* JADX INFO: renamed from: е043504350435е0435е, reason: contains not printable characters */
        public static int m1920435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее04350435е, reason: contains not printable characters */
        public static int m193043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435е0435е, reason: contains not printable characters */
        public static int m194043504350435() {
            return 41;
        }

        /* JADX INFO: renamed from: ееее04350435е, reason: contains not printable characters */
        public static int m19504350435() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MME.this.new C0026(this.f138040E040E040E040E, this.f139040E040E040E040E, this.f137040E040E040E040E040E, this.f140040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM194043504350435 = ((m194043504350435() + m19504350435()) * m194043504350435()) % m193043504350435();
            int iM194043504350436 = ((m194043504350435() + m19504350435()) * m194043504350435()) % m193043504350435();
            m1920435043504350435();
            m1920435043504350435();
            return m19604000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f136040E040E040E040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r3 = MME.access$getApi(MME.this);
            InAuthenticateMessage inAuthenticateMessage = this.f138040E040E040E040E;
            String str = this.f139040E040E040E040E;
            String str2 = this.f137040E040E040E040E040E;
            String str3 = this.f140040E040E040E040E;
            if (((m194043504350435() + m19504350435()) * m194043504350435()) % m193043504350435() != m1920435043504350435()) {
                int iM194043504350435 = ((m194043504350435() + m19504350435()) * m194043504350435()) % m193043504350435();
                m1920435043504350435();
            }
            this.f136040E040E040E040E040E = 1;
            Object objH = r3.H(inAuthenticateMessage, str, str2, str3, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        /* JADX INFO: renamed from: ЀЀЀЀ04000400Ѐ, reason: contains not printable characters */
        public final Object m19604000400(Continuation<? super byte[]> continuation) {
            C0026 c0026Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM194043504350435 = ((m194043504350435() + m19504350435()) * m194043504350435()) % m193043504350435();
            m1920435043504350435();
            int iM194043504350436 = m194043504350435();
            int iM19504350435 = (iM194043504350436 * (m19504350435() + iM194043504350436)) % m193043504350435();
            return c0026Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπππππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", MMEConstants.EMPTY}, k = 3, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$upgrade$1", f = "MME.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0027 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б0431043104310431б0431, reason: contains not printable characters */
        public final /* synthetic */ Application f14204310431043104310431;

        /* JADX INFO: renamed from: б04310431бб04310431, reason: contains not printable characters */
        public final /* synthetic */ String f1430431043104310431;

        /* JADX INFO: renamed from: б0431ббб04310431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f144043104310431;

        /* JADX INFO: renamed from: бб043104310431б0431, reason: contains not printable characters */
        public int f1450431043104310431;

        /* JADX INFO: renamed from: бб0431бб04310431, reason: contains not printable characters */
        public final /* synthetic */ MME f146043104310431;

        /* JADX INFO: renamed from: ббб0431б04310431, reason: contains not printable characters */
        public final /* synthetic */ String f147043104310431;

        /* JADX INFO: renamed from: ббббб04310431, reason: contains not printable characters */
        public final /* synthetic */ String f14804310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0027(Application application, String str, byte[] bArr, MME mme, String str2, String str3, Continuation<? super C0027> continuation) {
            super(1, continuation);
            this.f14204310431043104310431 = application;
            this.f14804310431 = str;
            this.f144043104310431 = bArr;
            this.f146043104310431 = mme;
            this.f1430431043104310431 = str2;
            this.f147043104310431 = str3;
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ04760476Ѷ, reason: contains not printable characters */
        public static int m1970476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ04760476Ѷ, reason: contains not printable characters */
        public static int m198047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ04760476Ѷ, reason: contains not printable characters */
        public static int m199047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ04760476Ѷ, reason: contains not printable characters */
        public static int m20004760476() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM20004760476 = m20004760476();
            int iM199047604760476 = (iM20004760476 * (m199047604760476() + iM20004760476)) % m1970476047604760476();
            C0027 c0027 = new C0027(this.f14204310431043104310431, this.f14804310431, this.f144043104310431, this.f146043104310431, this.f1430431043104310431, this.f147043104310431, continuation);
            int iM20004760477 = ((m20004760476() + m199047604760476()) * m20004760476()) % m1970476047604760476();
            m198047604760476();
            return c0027;
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1450431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM20004760476 = ((m20004760476() + m199047604760476()) * m20004760476()) % m1970476047604760476();
                m198047604760476();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            rrdmyaixwdidvtq.p0.h(this.f14204310431043104310431);
            String str = this.f14804310431;
            if (str == null || StringsKt.isBlank(str)) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_ACCOUNTGUID, "AccountGUID is null or empty during initialize");
            }
            byte[] bArr = this.f144043104310431;
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVERKEYSMESSAGE, "ServerKeysMessage is null or empty during initialize");
            }
            int iM20004760477 = ((m20004760476() + m199047604760476()) * m20004760476()) % m1970476047604760476();
            m198047604760476();
            ψψψψψψξ r3 = MME.access$getApi(this.f146043104310431);
            String str2 = this.f14804310431;
            byte[] bArr2 = this.f144043104310431;
            String str3 = this.f1430431043104310431;
            String str4 = this.f147043104310431;
            this.f1450431043104310431 = 1;
            Object objP = r3.P(str2, bArr2, str3, str4, (String) null, this);
            return objP == coroutine_suspended ? coroutine_suspended : objP;
        }

        /* JADX INFO: renamed from: ЀЀЀЀ0400Ѐ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super byte[]> continuation) {
            C0027 c0027Create = create(continuation);
            if (((m20004760476() + m199047604760476()) * m20004760476()) % m1970476047604760476() != m198047604760476()) {
                int iM20004760476 = ((m20004760476() + m199047604760476()) * m20004760476()) % m1970476047604760476();
                m198047604760476();
            }
            return c0027Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Lazy<MME> lazy = LazyKt.lazy(new Function0<MME>() { // from class: com.inmobile.MME$Companion$instance$2
            static {
                int iM65044204420442 = m65044204420442();
                if ((iM65044204420442 * (m630442044204420442() + iM65044204420442)) % m640442044204420442() != 0) {
                    int iM65044204420443 = m65044204420442();
                    int iM630442044204420442 = (iM65044204420443 * (m630442044204420442() + iM65044204420443)) % m640442044204420442();
                }
            }

            /* JADX INFO: renamed from: т04420442т044204420442, reason: contains not printable characters */
            public static int m6204420442044204420442() {
                return 0;
            }

            /* JADX INFO: renamed from: т0442тт044204420442, reason: contains not printable characters */
            public static int m630442044204420442() {
                return 1;
            }

            /* JADX INFO: renamed from: тт0442т044204420442, reason: contains not printable characters */
            public static int m640442044204420442() {
                return 2;
            }

            /* JADX INFO: renamed from: тттт044204420442, reason: contains not printable characters */
            public static int m65044204420442() {
                return 73;
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final MME m66invoke() {
                int iM65044204420442 = m65044204420442();
                int iM65044204420443 = ((m65044204420442() + m630442044204420442()) * m65044204420442()) % m640442044204420442();
                m6204420442044204420442();
                int iM630442044204420442 = (iM65044204420442 * (m630442044204420442() + iM65044204420442)) % m640442044204420442();
                p0 p0Var = null;
                return new MME(p0Var, 1, p0Var);
            }
        });
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % m5804420442() != f440442044204420442) {
            f43044204420442 = 10;
            f440442044204420442 = 79;
        }
        instance$delegate = lazy;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MME() {
        p0 p0Var = null;
        this(p0Var, 1, p0Var);
    }

    public static final /* synthetic */ ψψψψψψξ access$getApi(MME mme) {
        ψψψψψψξ api = mme.getApi();
        int iM560442044204420442 = (m560442044204420442() + f420442044204420442) * m560442044204420442();
        int i = f45044204420442;
        if (iM560442044204420442 % i != f440442044204420442) {
            f43044204420442 = 47;
            f440442044204420442 = 1;
            if ((47 * (f420442044204420442 + 47)) % i != 0) {
                f43044204420442 = 85;
                f440442044204420442 = 78;
            }
        }
        return api;
    }

    public static final /* synthetic */ Lazy access$getInstance$delegate$cp() {
        Lazy<MME> lazy = instance$delegate;
        if (((f43044204420442 + m5504420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 78;
        }
        return lazy;
    }

    private final void doGenerateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionId, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, boolean validateCustomLog, MMEConstants.MLEventType eventType, InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = 91;
            f440442044204420442 = m560442044204420442();
        }
        p0 p0Var = this.scope;
        C0023 c0023 = new C0023(validateCustomLog, customLog, logSelectionList, this, transactionId, disclosureMap, eventType, null);
        if (((f43044204420442 + m5504420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 72;
            f440442044204420442 = 90;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6004", "MME:generateLogPayload:", callback, c0023);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doGenerateLogPayload$default(MME mme, List list, Map map, String str, Map map2, boolean z, MMEConstants.MLEventType mLEventType, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            mLEventType = null;
        }
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 65;
            int iM560442044204420442 = m560442044204420442();
            f440442044204420442 = iM560442044204420442;
            int i3 = f43044204420442;
            if (((f420442044204420442 + i3) * i3) % f45044204420442 != iM560442044204420442) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = 45;
            }
        }
        mme.doGenerateLogPayload(list, map, str, map2, z, mLEventType, inMobileByteArrayCallback);
    }

    private final void doGeneratePendingMessagesRequest(String uID, InMobileCallback<byte[]> callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        p0 p0Var = this.scope;
        C0005 c0005 = new C0005(uID, null);
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % f45044204420442 != m57044204420442()) {
            f43044204420442 = 70;
            f440442044204420442 = 72;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4013", "MME:generatePendingMessagesRequest:", callback, c0005);
    }

    private final void doUnRegister(InMobileByteArrayCallback callback) {
        p0 p0Var = this.scope;
        int iM5504420442044204420442 = f43044204420442 + m5504420442044204420442();
        int i = f43044204420442;
        if ((iM5504420442044204420442 * i) % f45044204420442 != f440442044204420442) {
            if ((i * (f420442044204420442 + i)) % m5804420442() != 0) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = m560442044204420442();
            }
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 45;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6010", "MME:unRegister:", callback, new C0018(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f43044204420442;
            if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = m560442044204420442();
                int i3 = f43044204420442;
                if ((i3 * (f420442044204420442 + i3)) % f45044204420442 != 0) {
                    f43044204420442 = 84;
                    f440442044204420442 = m560442044204420442();
                }
            }
            map = null;
        }
        mme.generateCustomLogPayload(map, inMobileByteArrayCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateLogPayload$default(MME mme, List list, Map map, String str, Map map2, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        int i2 = i & 4;
        int i3 = f43044204420442;
        if (((f420442044204420442 + i3) * i3) % f45044204420442 != m57044204420442()) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 37;
        }
        if (i2 != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        int i4 = f43044204420442;
        if (((f420442044204420442 + i4) * i4) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 7;
            f440442044204420442 = 60;
        }
        mme.generateLogPayload(list, map, str, map2, inMobileByteArrayCallback);
    }

    private final ψψψψψψξ getApi() {
        Lazy lazy = this.api;
        int i = f43044204420442;
        int i2 = ((f420442044204420442 + i) * i) % f45044204420442;
        int iM57044204420442 = m57044204420442();
        if (((f43044204420442 + m5504420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 86;
            f440442044204420442 = 71;
        }
        if (i2 != iM57044204420442) {
            f43044204420442 = 8;
            f420442044204420442 = m560442044204420442();
        }
        return (ψψψψψψξ) lazy.getValue();
    }

    public static final MME getInstance() {
        Companion companion = INSTANCE;
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 8;
        }
        MME companion2 = companion.getInstance();
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = 73;
            f440442044204420442 = m560442044204420442();
        }
        return companion2;
    }

    /* JADX INFO: renamed from: т0442044204420442т0442, reason: contains not printable characters */
    public static int m5504420442044204420442() {
        return 1;
    }

    /* JADX INFO: renamed from: т0442т04420442т0442, reason: contains not printable characters */
    public static int m560442044204420442() {
        return 29;
    }

    /* JADX INFO: renamed from: тт0442т0442т0442, reason: contains not printable characters */
    public static int m57044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: ттттт04420442, reason: contains not printable characters */
    public static int m5804420442() {
        return 2;
    }

    public final void authenticate(Application application, r activity, f.d promptInfo, f.a callback) throws InMobileException {
        Intrinsics.checkNotNullParameter(application, "application");
        int i = f43044204420442;
        int iM5504420442044204420442 = i * (m5504420442044204420442() + i);
        int i2 = f45044204420442;
        if (iM5504420442044204420442 % i2 != 0) {
            int i3 = f43044204420442;
            if (((f420442044204420442 + i3) * i3) % i2 != f440442044204420442) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = m560442044204420442();
            }
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.g("6022", "MME:authenticate:", new C0009(activity, promptInfo, callback, null));
    }

    public final void generateCustomLogPayload(Map<String, String> customLog, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m560442044204420442() + m5504420442044204420442()) * m560442044204420442()) % f45044204420442 != m57044204420442()) {
            int i = f43044204420442;
            if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = 19;
            }
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        doGenerateLogPayload$default(this, null, customLog, null, null, true, null, callback, 45, null);
    }

    public final void generateCustomerResponsePayload(InAuthenticateMessage inAuthenticateMessage, String response, String eventId, String priority, InMobileCallback<byte[]> callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % m5804420442() != f440442044204420442) {
            f43044204420442 = 16;
            f440442044204420442 = 95;
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i2 = f43044204420442;
        if ((i2 * (m5504420442044204420442() + i2)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 45;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4006", "MME:generateCustomerResponsePayload:", callback, new C0026(inAuthenticateMessage, response, eventId, priority, null));
    }

    public final void generateDeltaRequestPayload(List<String> requestSelectionList, String toVersion, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 94;
        }
        if (i3 % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 53;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6007", "MME:generateDeltaRequestPayload:", callback, new C0002(requestSelectionList, toVersion, null));
    }

    public final void generateListRequestPayload(List<String> requestSelectionList, InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            int iM560442044204420442 = m560442044204420442();
            f43044204420442 = iM560442044204420442;
            f440442044204420442 = 55;
            if (((iM560442044204420442 + m5504420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
                f43044204420442 = 68;
                f440442044204420442 = m560442044204420442();
            }
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        generateListRequestPayload(requestSelectionList, null, callback);
    }

    public final void generateLogPayload(InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = 90;
            f440442044204420442 = 71;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        doGenerateLogPayload$default(this, null, null, null, null, false, null, callback, 63, null);
    }

    public final void generatePendingMessagesRequest(InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % m5804420442() != f440442044204420442) {
            f43044204420442 = 84;
            f440442044204420442 = m560442044204420442();
        }
        doGeneratePendingMessagesRequest(null, callback);
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % m5804420442() != f440442044204420442) {
            f43044204420442 = 84;
            f440442044204420442 = m560442044204420442();
        }
    }

    public final void generateRegistrationPayload(InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
            if (((m560442044204420442() + f420442044204420442) * m560442044204420442()) % m5804420442() != f440442044204420442) {
                f43044204420442 = 39;
                f440442044204420442 = 93;
            }
        }
        generateRegistrationPayload(null, callback);
    }

    public final void generateUpdateDeviceTokenPayload(String deviceToken, InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        C0004 c0004 = new C0004(deviceToken, null);
        int i2 = f43044204420442;
        if ((i2 * (m5504420442044204420442() + i2)) % m5804420442() != 0) {
            f43044204420442 = 15;
            f440442044204420442 = 33;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4013", "MME:generateUpdateDeviceTokenPayload:", callback, c0004);
    }

    public final String getListVersion(String listType) throws InMobileException {
        return (String) rrdmyaixwdidvtq.p0.g("6008", "MME:getListVersion:", new C0017(listType, null));
    }

    public final void getLocalModelScoringState(MMEConstants.MLEventType eventType, InMobileLocalModelLogCallback callback) {
        int iM560442044204420442 = m560442044204420442();
        if ((iM560442044204420442 * (m5504420442044204420442() + iM560442044204420442)) % m5804420442() != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        C0011 c0011 = new C0011(eventType, null);
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 56;
            f440442044204420442 = m560442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6027", "MME:getLocalModelState:", callback, c0011);
    }

    public final void getMalwareDetectionState(InMobileMalwareLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "6014", "MME:getMalwareDetectionState:", callback, new C0025(null));
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = f45044204420442;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f440442044204420442) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = m560442044204420442();
            }
            f43044204420442 = 92;
            f440442044204420442 = m560442044204420442();
        }
    }

    public final MMENetworking getNetworking() {
        return (MMENetworking) this.networking.getValue();
    }

    public final void getRootDetectionState(InMobileRootLogCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 81;
            f440442044204420442 = m560442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        getRootDetectionState(false, callback);
    }

    public final void handlePayload(byte[] opaqueObject, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 90;
            f440442044204420442 = m560442044204420442();
        }
        C0016 c0016 = new C0016(opaqueObject, null);
        if (((m560442044204420442() + f420442044204420442) * m560442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 55;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6009", "MME:handlePayload:", callback, c0016);
    }

    public final void init(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, InMobileStringCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % m5804420442() != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 22;
        }
        init(application, accountGUID, serverKeysMessage, applicationID, null, callback);
    }

    public final boolean isBiometricsEnrolled() throws InMobileException {
        boolean zBooleanValue = ((Boolean) rrdmyaixwdidvtq.p0.g("1024", "MME:isBiometricsEnrolled:", new C0024(null))).booleanValue();
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
            int i2 = f43044204420442;
            if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
                f43044204420442 = 25;
                f440442044204420442 = m560442044204420442();
            }
        }
        return zBooleanValue;
    }

    public final boolean isDeviceTokenUpdated(String deviceToken) {
        C0006 c0006 = new C0006(deviceToken, null);
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f45044204420442 != 0) {
            f43044204420442 = 6;
            f440442044204420442 = m560442044204420442();
        }
        if ((i3 * i) % m5804420442() != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        return ((Boolean) rrdmyaixwdidvtq.p0.g("4014", "MME:isDeviceTokenUpdated:", c0006)).booleanValue();
    }

    public final boolean isRegistered() {
        C0020 c0020 = new C0020(null);
        if (((m560442044204420442() + m5504420442044204420442()) * m560442044204420442()) % f45044204420442 != f440442044204420442) {
            int i = f43044204420442;
            if ((i * (f420442044204420442 + i)) % m5804420442() != 0) {
                f43044204420442 = 95;
                f440442044204420442 = 41;
            }
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 77;
        }
        return ((Boolean) rrdmyaixwdidvtq.p0.g("1003", "MME:isRegistered:", c0020)).booleanValue();
    }

    public final void unRegister(Context context, InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 65;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.h(context);
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = 37;
            f440442044204420442 = m560442044204420442();
        }
        doUnRegister(callback);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates and will be removed")
    public final void upgrade(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        int i2 = f420442044204420442 + i;
        int iM560442044204420442 = m560442044204420442();
        if ((iM560442044204420442 * (f420442044204420442 + iM560442044204420442)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        if ((i2 * i) % m5804420442() != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 8;
        }
        upgrade(application, accountGUID, serverKeysMessage, applicationID, null, callback);
    }

    public final String whiteBoxCreateItem(String name, byte[] data, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(policies, "policies");
        C0001 c0001 = new C0001(name, data, policies, null);
        if (((f43044204420442 + m5504420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 22;
            f440442044204420442 = 38;
            int iM560442044204420442 = m560442044204420442();
            if ((iM560442044204420442 * (f420442044204420442 + iM560442044204420442)) % f45044204420442 != 0) {
                f43044204420442 = 53;
                f440442044204420442 = 65;
            }
        }
        return (String) rrdmyaixwdidvtq.p0.g("6015", "MME:whiteBoxCreateItem:", c0001);
    }

    public final String whiteBoxDestroyItem(String name, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(policies, "policies");
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 91;
            f440442044204420442 = 11;
        }
        C0013 c0013 = new C0013(name, policies, null);
        int i2 = f43044204420442;
        if ((i2 * (f420442044204420442 + i2)) % f45044204420442 != 0) {
            f43044204420442 = 67;
            f440442044204420442 = 60;
        }
        return (String) rrdmyaixwdidvtq.p0.g("6018", "MME:whiteBoxDestroyItem:", c0013);
    }

    public final byte[] whiteBoxReadItem(String name, WhiteboxPolicy... policies) throws InMobileException {
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = f45044204420442;
        if (((i + i2) * i) % i3 != f440442044204420442) {
            if ((i * (i2 + i)) % i3 != 0) {
                f43044204420442 = 67;
                f440442044204420442 = m560442044204420442();
            }
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 45;
        }
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (byte[]) rrdmyaixwdidvtq.p0.g("6017", "MEManager:whiteBoxReadItem:", new C0007(name, policies, null));
    }

    public final String whiteBoxUpdateItem(String name, byte[] data, WhiteboxPolicy... policies) throws InMobileException {
        if (((m560442044204420442() + f420442044204420442) * m560442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 1;
            f440442044204420442 = m560442044204420442();
            int iM560442044204420442 = m560442044204420442();
            if ((iM560442044204420442 * (f420442044204420442 + iM560442044204420442)) % m5804420442() != 0) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = m560442044204420442();
            }
        }
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (String) rrdmyaixwdidvtq.p0.g("6016", "MME:whiteBoxUpdateItem:", new C0021(name, data, policies, null));
    }

    public MME(p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.scope = p0Var;
        this.api = LazyKt.lazy(C0015.f102040E040E);
        this.networking = LazyKt.lazy(C0012.f930431043104310431);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, Map map2, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            int i2 = f43044204420442;
            if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
                f43044204420442 = 6;
                f440442044204420442 = m560442044204420442();
            }
            map2 = null;
        }
        mme.generateCustomLogPayload(map, map2, inMobileByteArrayCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateLogPayload$default(MME mme, List list, Map map, String str, Map map2, MMEConstants.MLEventType mLEventType, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 54;
            f440442044204420442 = m560442044204420442();
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            mLEventType = null;
        }
        mme.generateLogPayload(list, map, str, map2, mLEventType, inMobileByteArrayCallback);
    }

    public final void generateCustomLogPayload(Map<String, String> customLog, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGenerateLogPayload$default(this, null, customLog, null, disclosureMap, true, null, callback, 37, null);
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % m5804420442() != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 26;
        }
        if (i3 % f45044204420442 != f440442044204420442) {
            f43044204420442 = 70;
            f440442044204420442 = 90;
        }
    }

    public final void generateListRequestPayload(List<String> requestSelectionList, String version, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int iM5504420442044204420442 = f43044204420442 + m5504420442044204420442();
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        if ((iM5504420442044204420442 * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 6;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6006", "MME:generateListRequestPayload:", callback, new C0014(requestSelectionList, version, null));
    }

    public final void generateLogPayload(List<String> logSelectionList, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 95;
        }
        if ((i * i3) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 1;
        }
        doGenerateLogPayload$default(this, logSelectionList, null, null, null, false, null, callback, 62, null);
    }

    public final void generatePendingMessagesRequest(String uID, InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(uID, "uID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        int i2 = (f420442044204420442 + i) * i;
        if (((i + m5504420442044204420442()) * f43044204420442) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        if (i2 % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        doGeneratePendingMessagesRequest(uID, callback);
    }

    public final void generateRegistrationPayload(Map<String, String> customLog, InMobileByteArrayCallback callback) {
        String str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        if (customLog == null) {
            int i = f43044204420442;
            int i2 = f420442044204420442;
            int i3 = (i + i2) * i;
            int i4 = f45044204420442;
            if (i3 % i4 != f440442044204420442) {
                f43044204420442 = 15;
                f440442044204420442 = 7;
            }
            int i5 = f43044204420442;
            if (((i2 + i5) * i5) % i4 != f440442044204420442) {
                f43044204420442 = 63;
                f440442044204420442 = m560442044204420442();
            }
            str = "MME:Overloads:generateRegistrationPayload:";
        } else {
            str = "MME:generateRegistrationPayload:";
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6002", str, callback, new C0008(customLog, null));
    }

    public final void getRootDetectionState(boolean detectHiddenBinaries, InMobileRootLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int iM560442044204420442 = m560442044204420442();
        if ((iM560442044204420442 * (f420442044204420442 + iM560442044204420442)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        C0003 c0003 = new C0003(detectHiddenBinaries, null);
        if (((f43044204420442 + m5504420442044204420442()) * f43044204420442) % m5804420442() != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6013", "MME:getRootDetectionState:", callback, c0003);
    }

    public final void init(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, InMobileStringCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "6000", advertisingID == null ? "MME:Overloads:init:" : "MME:init:", callback, new C0010(application, this, accountGUID, serverKeysMessage, applicationID, advertisingID, null));
    }

    @Deprecated(message = "Prefer the overload providing Context", replaceWith = @ReplaceWith(expression = "unRegister(context, callback)", imports = {}))
    public final void unRegister(InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doUnRegister(callback);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates and will be removed")
    public final void upgrade(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        String str = advertisingID == null ? "MME:Overloads:upgrade:" : "MME:upgrade:";
        int i = f43044204420442;
        int i2 = f420442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        if (i3 % f45044204420442 != f440442044204420442) {
            f43044204420442 = 13;
            f440442044204420442 = m560442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6001", str, callback, new C0027(application, accountGUID, serverKeysMessage, this, applicationID, advertisingID, null));
    }

    public /* synthetic */ MME(p0 p0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? q0.a(g1.b().plus(b3.b((f2) null, 1, (Object) null))) : p0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, Map map2, MMEConstants.MLEventType mLEventType, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            int i2 = f43044204420442;
            if (((f420442044204420442 + i2) * i2) % f45044204420442 != m57044204420442()) {
                f43044204420442 = 28;
                f440442044204420442 = 4;
            }
            map2 = null;
        }
        if ((i & 4) != 0) {
            mLEventType = null;
        }
        if (((m560442044204420442() + f420442044204420442) * m560442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        mme.generateCustomLogPayload(map, map2, mLEventType, inMobileByteArrayCallback);
    }

    public final void generateCustomLogPayload(Map<String, String> customLog, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileByteArrayCallback callback) {
        int i = f43044204420442;
        if (((f420442044204420442 + i) * i) % f45044204420442 != m57044204420442()) {
            f43044204420442 = 4;
            f440442044204420442 = m560442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGenerateLogPayload$default(this, null, customLog, null, disclosureMap, true, eventType, callback, 5, null);
    }

    public final void generateLogPayload(List<String> logSelectionList, String transactionID, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m560442044204420442() + f420442044204420442) * m560442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 25;
            int iM560442044204420442 = m560442044204420442();
            f440442044204420442 = iM560442044204420442;
            int i = f43044204420442;
            if (((f420442044204420442 + i) * i) % f45044204420442 != iM560442044204420442) {
                f43044204420442 = 73;
                f440442044204420442 = m560442044204420442();
            }
        }
        doGenerateLogPayload$default(this, logSelectionList, null, transactionID, null, false, null, callback, 58, null);
    }

    public final void generateRegistrationPayload(Map<String, String> customLog, String deviceToken, InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        String str = (customLog == null || deviceToken == null) ? "MME:Overloads:generateRegistrationPayload:" : "MME:generateRegistrationPayload:";
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = 6;
        }
        C0022 c0022 = new C0022(customLog, deviceToken, null);
        int i2 = f43044204420442;
        if (((f420442044204420442 + i2) * i2) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 67;
            f440442044204420442 = m560442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6002", str, callback, c0022);
    }

    public final void generateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionID, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = 33;
            f440442044204420442 = m560442044204420442();
            int i2 = f43044204420442;
            if (((f420442044204420442 + i2) * i2) % f45044204420442 != m57044204420442()) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = 28;
            }
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, null, false, null, callback, 56, null);
    }

    public final void generateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionID, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f43044204420442;
        if ((i * (f420442044204420442 + i)) % f45044204420442 != 0) {
            f43044204420442 = m560442044204420442();
            f440442044204420442 = m560442044204420442();
        }
        if (((m560442044204420442() + f420442044204420442) * m560442044204420442()) % f45044204420442 != f440442044204420442) {
            f43044204420442 = 54;
            f440442044204420442 = m560442044204420442();
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, disclosureMap, false, null, callback, 48, null);
    }

    public final void generateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionID, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((f43044204420442 + m5504420442044204420442()) * f43044204420442) % f45044204420442 != m57044204420442()) {
            int i = f43044204420442;
            if (((f420442044204420442 + i) * i) % f45044204420442 != m57044204420442()) {
                f43044204420442 = m560442044204420442();
                f440442044204420442 = 3;
            }
            f43044204420442 = 29;
            f440442044204420442 = 46;
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, disclosureMap, false, eventType, callback, 16, null);
    }
}
