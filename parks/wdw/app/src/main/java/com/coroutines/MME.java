package com.coroutines;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.r;
import com.looksery.sdk.touch.Gestures;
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
import kp.SuggestedSearchCellModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.h;
import rrdmyaixwdidvtq.k0;
import rrdmyaixwdidvtq.n0;
import rrdmyaixwdidvtq.s0;
import rrdmyaixwdidvtq.w0;
import rrdmyaixwdidvtq.ψψψψψψξ;
import s.f;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J{\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010$\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020#¢\u0006\u0004\b$\u0010%JG\u0010$\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020#¢\u0006\u0004\b$\u0010'J?\u0010(\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010)JI\u0010(\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010*J\u0015\u0010+\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b+\u0010\u0018J+\u0010+\u001a\u00020\u00142\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\r¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u0010\u0018J%\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00100J/\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00102JE\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00103Jc\u0010/\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00104Jo\u0010/\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00105J-\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u0010,JE\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u00107JQ\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u00108J%\u0010:\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b:\u00100J/\u0010:\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010;\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b:\u00102J/\u0010=\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u00102J\u0017\u0010?\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\u00142\b\u0010A\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020B¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\bE\u0010\u0018J\u001f\u0010E\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u0010HJ\u0015\u0010J\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ\u001d\u0010M\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u001d\u0010J\u001a\u00020\u00142\u0006\u0010O\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020I¢\u0006\u0004\bJ\u0010PJ\u0015\u0010R\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ9\u0010Y\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010U\u001a\u0004\u0018\u00010\u001b2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\bY\u0010ZJ9\u0010[\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010U\u001a\u0004\u0018\u00010\u001b2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b[\u0010ZJ/\u0010\\\u001a\u00020\u001b2\b\u0010T\u001a\u0004\u0018\u00010\u00072\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b\\\u0010]J/\u0010^\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b^\u0010_J-\u0010e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020`2\u0006\u0010c\u001a\u00020b2\u0006\u0010\u0013\u001a\u00020d¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\r¢\u0006\u0004\bg\u0010.J;\u0010+\u001a\u00020\u00142\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010h\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b+\u0010iJA\u0010o\u001a\u00020\u00142\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010l\u001a\u00020\u00072\b\u0010m\u001a\u0004\u0018\u00010\u00072\b\u0010n\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bo\u0010pJ\u001b\u0010q\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bq\u0010rJ#\u0010q\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bq\u0010\u001dJ%\u0010s\u001a\u00020\u00142\b\u0010h\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bs\u0010\u001dJ\u0017\u0010t\u001a\u00020\r2\b\u0010h\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bt\u0010uR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010vR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b~\u0010y\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/inmobile/MME;", "", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlinx/coroutines/p0;)V", "", "", "logSelectionList", "", "customLog", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "validateCustomLog", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "Lcom/inmobile/InMobileByteArrayCallback;", "callback", "", "doGenerateLogPayload", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;ZLcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "doUnRegister", "(Lcom/inmobile/InMobileByteArrayCallback;)V", "uID", "Lcom/inmobile/InMobileCallback;", "", "doGeneratePendingMessagesRequest", "(Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Landroid/app/Application;", "application", "accountGUID", "serverKeysMessage", "applicationID", "Lcom/inmobile/InMobileStringCallback;", "init", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileStringCallback;)V", "advertisingID", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringCallback;)V", "upgrade", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "generateRegistrationPayload", "(Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "isRegistered", "()Z", "generateLogPayload", "(Ljava/util/List;Lcom/inmobile/InMobileByteArrayCallback;)V", "transactionID", "(Ljava/util/List;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "generateCustomLogPayload", "(Ljava/util/Map;Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/Map;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "requestSelectionList", "generateListRequestPayload", "version", "toVersion", "generateDeltaRequestPayload", "listType", "getListVersion", "(Ljava/lang/String;)Ljava/lang/String;", "opaqueObject", "Lcom/inmobile/InMobileStringObjectMapCallback;", "handlePayload", "([BLcom/inmobile/InMobileStringObjectMapCallback;)V", "unRegister", "Landroid/content/Context;", "context", "(Landroid/content/Context;Lcom/inmobile/InMobileByteArrayCallback;)V", "Lcom/inmobile/InMobileRootLogCallback;", "getRootDetectionState", "(Lcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileLocalModelLogCallback;", "getLocalModelScoringState", "(Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileLocalModelLogCallback;)V", "detectHiddenBinaries", "(ZLcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileMalwareLogCallback;", "getMalwareDetectionState", "(Lcom/inmobile/InMobileMalwareLogCallback;)V", "name", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxUpdateItem", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)[B", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "authenticate", "(Landroid/app/Application;Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;)V", "isBiometricsEnrolled", "deviceToken", "(Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lcom/inmobile/InAuthenticateMessage;", "inAuthenticateMessage", "response", "eventId", "priority", "generateCustomerResponsePayload", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "generatePendingMessagesRequest", "(Lcom/inmobile/InMobileCallback;)V", "generateUpdateDeviceTokenPayload", "isDeviceTokenUpdated", "(Ljava/lang/String;)Z", "Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/core/api/ApiCore;", "api$delegate", "Lkotlin/Lazy;", "getApi", "()Lcom/inmobile/sse/core/api/ApiCore;", "api", "Lcom/inmobile/MMENetworking;", "networking$delegate", "getNetworking", "()Lcom/inmobile/MMENetworking;", "networking", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MME {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<MME> instance$delegate;

    /* JADX INFO: renamed from: т04420442т0442т0442, reason: contains not printable characters */
    public static int f830442044204420442 = 1;

    /* JADX INFO: renamed from: т0442тт0442т0442, reason: contains not printable characters */
    public static int f84044204420442 = 56;

    /* JADX INFO: renamed from: тт044204420442т0442, reason: contains not printable characters */
    public static int f850442044204420442 = 0;

    /* JADX INFO: renamed from: ттт04420442т0442, reason: contains not printable characters */
    public static int f86044204420442 = 2;

    /* JADX INFO: renamed from: api$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy api;

    /* JADX INFO: renamed from: networking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy networking;

    @NotNull
    private final p0 scope;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/inmobile/MME$Companion;", "", "()V", "instance", "Lcom/inmobile/MME;", "getInstance$annotations", "getInstance", "()Lcom/inmobile/MME;", "instance$delegate", "Lkotlin/Lazy;", "getInstanceSuspendable", "Lcom/inmobile/MMESuspendable;", "context", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: т04420442тт04420442, reason: contains not printable characters */
        public static int f870442044204420442 = 1;

        /* JADX INFO: renamed from: т0442ттт04420442, reason: contains not printable characters */
        public static int f88044204420442 = 46;

        /* JADX INFO: renamed from: тт0442тт04420442, reason: contains not printable characters */
        public static int f89044204420442 = 0;

        /* JADX INFO: renamed from: ттт0442т04420442, reason: contains not printable characters */
        public static int f90044204420442 = 2;

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        /* JADX INFO: renamed from: т044204420442т04420442, reason: contains not printable characters */
        public static int m49704420442044204420442() {
            return 2;
        }

        /* JADX INFO: renamed from: т0442т0442т04420442, reason: contains not printable characters */
        public static int m4980442044204420442() {
            return 75;
        }

        /* JADX INFO: renamed from: тт04420442т04420442, reason: contains not printable characters */
        public static int m4990442044204420442() {
            return 1;
        }

        @NotNull
        public final MME getInstance() {
            Lazy lazyAccess$getInstance$delegate$cp = MME.access$getInstance$delegate$cp();
            int i = f88044204420442;
            if ((i * (f870442044204420442 + i)) % f90044204420442 != 0) {
                f88044204420442 = m4980442044204420442();
                f89044204420442 = m4980442044204420442();
            }
            MME mme = (MME) lazyAccess$getInstance$delegate$cp.getValue();
            int i2 = f88044204420442;
            if (((f870442044204420442 + i2) * i2) % f90044204420442 != f89044204420442) {
                f88044204420442 = 8;
                f89044204420442 = 28;
            }
            return mme;
        }

        @NotNull
        public final MMESuspendable getInstanceSuspendable(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i = f88044204420442;
            int iM4990442044204420442 = i * (m4990442044204420442() + i);
            int i2 = f90044204420442;
            if (iM4990442044204420442 % i2 != 0) {
                f88044204420442 = 65;
                f89044204420442 = 59;
                if (((f870442044204420442 + 65) * 65) % i2 != 59) {
                    f88044204420442 = m4980442044204420442();
                    f89044204420442 = m4980442044204420442();
                }
            }
            return k0.a.a(context).r();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxCreateItem$1", f = "MME.kt", i = {}, l = {879}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0107 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б043104310431б04310431, reason: contains not printable characters */
        public final /* synthetic */ String f9104310431043104310431;

        /* JADX INFO: renamed from: б0431б0431б04310431, reason: contains not printable characters */
        public int f920431043104310431;

        /* JADX INFO: renamed from: б0431бб043104310431, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f930431043104310431;

        /* JADX INFO: renamed from: бббб043104310431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f95043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0107(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0107> continuation) {
            super(1, continuation);
            this.f9104310431043104310431 = str;
            this.f95043104310431 = bArr;
            this.f930431043104310431 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476047604760476Ѷ, reason: contains not printable characters */
        public static int m50504760476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ047604760476Ѷ, reason: contains not printable characters */
        public static int m5060476047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476047604760476Ѷ, reason: contains not printable characters */
        public static int m5070476047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ047604760476Ѷ, reason: contains not printable characters */
        public static int m508047604760476() {
            return 75;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            if (((m508047604760476() + m5070476047604760476()) * m508047604760476()) % m50504760476047604760476() != m5060476047604760476()) {
                int iM508047604760476 = ((m508047604760476() + m5070476047604760476()) * m508047604760476()) % m50504760476047604760476();
                m5060476047604760476();
            }
            return MME.this.new C0107(this.f9104310431043104310431, this.f95043104310431, this.f930431043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM508047604760476 = ((m508047604760476() + m5070476047604760476()) * m508047604760476()) % m50504760476047604760476();
            m5060476047604760476();
            return m509040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f920431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r7 = MME.access$getApi(MME.this);
            String str = this.f9104310431043104310431;
            byte[] bArr = this.f95043104310431;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f930431043104310431;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f920431043104310431 = 1;
            return r7.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀ0400Ѐ0400, reason: contains not printable characters */
        public final Object m509040004000400(@Nullable Continuation<? super String> continuation) {
            int iM508047604760476 = ((m508047604760476() + m5070476047604760476()) * m508047604760476()) % m50504760476047604760476();
            m5060476047604760476();
            C0107 c0107Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM508047604760477 = ((m508047604760476() + m5070476047604760476()) * m508047604760476()) % m50504760476047604760476();
            m5060476047604760476();
            return c0107Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateDeltaRequestPayload$1", f = "MME.kt", i = {}, l = {675}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0108 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040EЎ040E040E040E040E, reason: contains not printable characters */
        public int f96040E040E040E040E040E;

        /* JADX INFO: renamed from: б0431ббббб, reason: contains not printable characters */
        public final /* synthetic */ List<String> f980431;

        /* JADX INFO: renamed from: бб0431бббб, reason: contains not printable characters */
        public final /* synthetic */ String f990431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0108(List<String> list, String str, Continuation<? super C0108> continuation) {
            super(1, continuation);
            this.f980431 = list;
            this.f990431 = str;
        }

        /* JADX INFO: renamed from: е04350435е04350435е, reason: contains not printable characters */
        public static int m5100435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е043504350435е, reason: contains not printable characters */
        public static int m5110435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435е04350435е, reason: contains not printable characters */
        public static int m512043504350435() {
            return 64;
        }

        /* JADX INFO: renamed from: еее043504350435е, reason: contains not printable characters */
        public static int m513043504350435() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0108 c0108 = MME.this.new C0108(this.f980431, this.f990431, continuation);
            int iM512043504350435 = m512043504350435();
            if ((iM512043504350435 * (m5100435043504350435() + iM512043504350435)) % m513043504350435() != 0) {
                int iM512043504350436 = ((m512043504350435() + m5100435043504350435()) * m512043504350435()) % m513043504350435();
                m5110435043504350435();
            }
            return c0108;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM512043504350435 = m512043504350435();
            int iM5100435043504350435 = (iM512043504350435 * (m5100435043504350435() + iM512043504350435)) % m513043504350435();
            int iM512043504350436 = m512043504350435();
            int iM5100435043504350436 = (iM512043504350436 * (m5100435043504350435() + iM512043504350436)) % m513043504350435();
            return m514040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f96040E040E040E040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM512043504350435 = ((m512043504350435() + m5100435043504350435()) * m512043504350435()) % m513043504350435();
            m5110435043504350435();
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            int iM512043504350436 = m512043504350435();
            int iM5100435043504350435 = (iM512043504350436 * (m5100435043504350435() + iM512043504350436)) % m513043504350435();
            ψψψψψψξ r5 = MME.access$getApi(mme);
            List<String> list = this.f980431;
            String str = this.f990431;
            this.f96040E040E040E040E040E = 1;
            Object objQ = r5.q(list, str, this);
            return objQ == coroutine_suspended ? coroutine_suspended : objQ;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀ04000400Ѐ, reason: contains not printable characters */
        public final Object m514040004000400(@Nullable Continuation<? super byte[]> continuation) {
            int iM512043504350435 = ((m512043504350435() + m5100435043504350435()) * m512043504350435()) % m513043504350435();
            m5110435043504350435();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getRootDetectionState$1", f = "MME.kt", i = {}, l = {833}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0109 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: б04310431б04310431б, reason: contains not printable characters */
        public final /* synthetic */ boolean f1000431043104310431;

        /* JADX INFO: renamed from: б0431бб04310431б, reason: contains not printable characters */
        public int f101043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0109(boolean z, Continuation<? super C0109> continuation) {
            super(1, continuation);
            this.f1000431043104310431 = z;
        }

        /* JADX INFO: renamed from: е04350435е043504350435, reason: contains not printable characters */
        public static int m51504350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435043504350435, reason: contains not printable characters */
        public static int m51604350435043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435е043504350435, reason: contains not printable characters */
        public static int m5170435043504350435() {
            return 59;
        }

        /* JADX INFO: renamed from: еее0435043504350435, reason: contains not printable characters */
        public static int m5180435043504350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0109 c0109 = MME.this.new C0109(this.f1000431043104310431, continuation);
            int iM5170435043504350435 = ((m5170435043504350435() + m5180435043504350435()) * m5170435043504350435()) % m51604350435043504350435();
            m51504350435043504350435();
            return c0109;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super RootLog> continuation = (Continuation) obj;
            if (((m5170435043504350435() + m5180435043504350435()) * m5170435043504350435()) % m51604350435043504350435() != m51504350435043504350435()) {
                int iM5170435043504350435 = ((m5170435043504350435() + m5180435043504350435()) * m5170435043504350435()) % m51604350435043504350435();
                m51504350435043504350435();
            }
            return m51904000400(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f101043104310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r4 = MME.access$getApi(MME.this);
                boolean z = this.f1000431043104310431;
                this.f101043104310431 = 1;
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

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀЀЀ0400, reason: contains not printable characters */
        public final Object m51904000400(@Nullable Continuation<? super RootLog> continuation) {
            C0109 c0109Create = create(continuation);
            int iM5170435043504350435 = ((m5170435043504350435() + m5180435043504350435()) * m5170435043504350435()) % m51604350435043504350435();
            m51504350435043504350435();
            Unit unit = Unit.INSTANCE;
            int iM5170435043504350436 = ((m5170435043504350435() + m5180435043504350435()) * m5170435043504350435()) % m51604350435043504350435();
            m51504350435043504350435();
            return c0109Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθπθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateUpdateDeviceTokenPayload$1", f = "MME.kt", i = {}, l = {1124}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0110 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: бб043104310431бб, reason: contains not printable characters */
        public int f104043104310431;

        /* JADX INFO: renamed from: ббббб0431б, reason: contains not printable characters */
        public final /* synthetic */ String f1050431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0110(String str, Continuation<? super C0110> continuation) {
            super(1, continuation);
            this.f1050431 = str;
        }

        /* JADX INFO: renamed from: е04350435е0435е0435, reason: contains not printable characters */
        public static int m5200435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е04350435е0435, reason: contains not printable characters */
        public static int m5210435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435е0435е0435, reason: contains not printable characters */
        public static int m522043504350435() {
            return 57;
        }

        /* JADX INFO: renamed from: еее04350435е0435, reason: contains not printable characters */
        public static int m523043504350435() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0110 c0110 = MME.this.new C0110(this.f1050431, continuation);
            if (((m522043504350435() + m5200435043504350435()) * m522043504350435()) % m523043504350435() != m5210435043504350435()) {
                int iM522043504350435 = ((m522043504350435() + m5200435043504350435()) * m522043504350435()) % m523043504350435();
                m5210435043504350435();
            }
            return c0110;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM522043504350435 = m522043504350435();
            int iM5200435043504350435 = (iM522043504350435 * (m5200435043504350435() + iM522043504350435)) % m523043504350435();
            int iM522043504350436 = m522043504350435();
            int iM5200435043504350436 = (iM522043504350436 * (m5200435043504350435() + iM522043504350436)) % m523043504350435();
            return m5240400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f104043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            String str = this.f1050431;
            this.f104043104310431 = 1;
            Object objG = r4.g(str, this);
            int iM522043504350435 = ((m522043504350435() + m5200435043504350435()) * m522043504350435()) % m523043504350435();
            m5210435043504350435();
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ040004000400Ѐ, reason: contains not printable characters */
        public final Object m5240400040004000400(@Nullable Continuation<? super byte[]> continuation) {
            C0110 c0110Create = create(continuation);
            if (((m522043504350435() + m5200435043504350435()) * m522043504350435()) % m523043504350435() != m5210435043504350435()) {
                int iM522043504350435 = ((m522043504350435() + m5200435043504350435()) * m522043504350435()) % m523043504350435();
                m5210435043504350435();
            }
            return c0110Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doGeneratePendingMessagesRequest$1", f = "MME.kt", i = {}, l = {SuggestedSearchCellModel.VIEW_TYPE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0111 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ЎЎ040EЎЎ040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f107040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎЎ040E040E, reason: contains not printable characters */
        public int f108040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0111(String str, Continuation<? super C0111> continuation) {
            super(1, continuation);
            this.f107040E040E040E = str;
        }

        /* JADX INFO: renamed from: е04350435е0435ее, reason: contains not printable characters */
        public static int m525043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е04350435ее, reason: contains not printable characters */
        public static int m526043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435е0435ее, reason: contains not printable characters */
        public static int m52704350435() {
            return 66;
        }

        /* JADX INFO: renamed from: еее04350435ее, reason: contains not printable characters */
        public static int m52804350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0111 c0111 = MME.this.new C0111(this.f107040E040E040E, continuation);
            int iM52704350435 = m52704350435();
            if ((iM52704350435 * (m52804350435() + iM52704350435)) % m526043504350435() != 0) {
                int iM52704350436 = m52704350435();
                int iM52804350435 = (iM52704350436 * (m52804350435() + iM52704350436)) % m526043504350435();
            }
            return c0111;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m52704350435() + m52804350435()) * m52704350435()) % m526043504350435() != m525043504350435()) {
                int iM52704350435 = m52704350435();
                int iM52804350435 = (iM52704350435 * (m52804350435() + iM52704350435)) % m526043504350435();
            }
            return m529040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (((m52704350435() + m52804350435()) * m52704350435()) % m526043504350435() != m525043504350435()) {
                int iM52704350435 = ((m52704350435() + m52804350435()) * m52704350435()) % m526043504350435();
                m525043504350435();
            }
            int i = this.f108040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            String str = this.f107040E040E040E;
            this.f108040E040E = 1;
            Object objL = r4.l(str, this);
            return objL == coroutine_suspended ? coroutine_suspended : objL;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ0400Ѐ0400Ѐ, reason: contains not printable characters */
        public final Object m529040004000400(@Nullable Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            if (((m52704350435() + m52804350435()) * m52704350435()) % m526043504350435() != m525043504350435()) {
                int iM52704350435 = ((m52704350435() + m52804350435()) * m52704350435()) % m526043504350435();
                m525043504350435();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθπππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isDeviceTokenUpdated$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0112 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: бб0431б0431б0431, reason: contains not printable characters */
        public final /* synthetic */ String f110043104310431;

        /* JADX INFO: renamed from: бббб0431б0431, reason: contains not printable characters */
        public int f11104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0112(String str, Continuation<? super C0112> continuation) {
            super(1, continuation);
            this.f110043104310431 = str;
        }

        /* JADX INFO: renamed from: Ѷ0476047604760476ѶѶ, reason: contains not printable characters */
        public static int m5300476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ04760476ѶѶ, reason: contains not printable characters */
        public static int m531047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ047604760476ѶѶ, reason: contains not printable characters */
        public static int m532047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ04760476ѶѶ, reason: contains not printable characters */
        public static int m53304760476() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0112 c0112 = MME.this.new C0112(this.f110043104310431, continuation);
            int iM53304760476 = m53304760476();
            int iM532047604760476 = iM53304760476 * (m532047604760476() + iM53304760476);
            int iM53304760477 = m53304760476();
            int iM532047604760477 = (iM53304760477 * (m532047604760476() + iM53304760477)) % m5300476047604760476();
            int iM5300476047604760476 = iM532047604760476 % m5300476047604760476();
            return c0112;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM53304760476 = ((m53304760476() + m532047604760476()) * m53304760476()) % m5300476047604760476();
            m531047604760476();
            return m534040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM53304760476 = ((m53304760476() + m532047604760476()) * m53304760476()) % m5300476047604760476();
            m531047604760476();
            if (this.f11104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            String str = this.f110043104310431;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(Boxing.boxBoolean(MME.access$getApi(mme).m(str)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 == null) {
                int iM53304760477 = ((m53304760476() + m532047604760476()) * m53304760476()) % m5300476047604760476();
                m531047604760476();
                return obj2;
            }
            s0.a aVar = s0.a;
            aVar.h("An error occurred when attempting to determine whether the device token is updated. Precedent and documentation for the MME demand that we return `false` in this case, even if that is inaccurate.", new Object[0]);
            aVar.d(th2);
            return Boxing.boxBoolean(false);
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ0400ЀЀ0400, reason: contains not printable characters */
        public final Object m534040004000400(@Nullable Continuation<? super Boolean> continuation) {
            C0112 c0112Create = create(continuation);
            int iM53304760476 = m53304760476();
            if ((iM53304760476 * (m532047604760476() + iM53304760476)) % m5300476047604760476() != 0) {
                int iM53304760477 = m53304760476();
                int iM532047604760476 = (iM53304760477 * (m532047604760476() + iM53304760477)) % m5300476047604760476();
            }
            return c0112Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxReadItem$1", f = "MME.kt", i = {}, l = {926}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0113 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f11204270427;

        /* JADX INFO: renamed from: ЧЧ0427ЧЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ String f1140427;

        /* JADX INFO: renamed from: бб04310431043104310431, reason: contains not printable characters */
        public int f11504310431043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0113(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0113> continuation) {
            super(1, continuation);
            this.f1140427 = str;
            this.f11204270427 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ047604760476ѶѶ0476, reason: contains not printable characters */
        public static int m5350476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶ0476, reason: contains not printable characters */
        public static int m536047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476ѶѶ0476, reason: contains not printable characters */
        public static int m537047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476ѶѶ0476, reason: contains not printable characters */
        public static int m53804760476() {
            return 97;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0113 c0113 = MME.this.new C0113(this.f1140427, this.f11204270427, continuation);
            int iM53804760476 = m53804760476();
            int iM537047604760476 = (iM53804760476 * (m537047604760476() + iM53804760476)) % m5350476047604760476();
            int iM53804760477 = m53804760476();
            int iM537047604760477 = (iM53804760477 * (m537047604760476() + iM53804760477)) % m5350476047604760476();
            return c0113;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM5390400040004000400 = m5390400040004000400((Continuation) obj);
            int iM53804760476 = ((m53804760476() + m537047604760476()) * m53804760476()) % m5350476047604760476();
            m536047604760476();
            return objM5390400040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11504310431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MME.access$getApi(MME.this);
            String str = this.f1140427;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f11204270427;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f11504310431043104310431 = 1;
            Object objN = r6.N(str, whiteboxPolicyArr2, this);
            if (((m53804760476() + m537047604760476()) * m53804760476()) % m5350476047604760476() != m536047604760476()) {
                int iM53804760476 = m53804760476();
                int iM537047604760476 = (iM53804760476 * (m537047604760476() + iM53804760476)) % m5350476047604760476();
            }
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400Ѐ0400Ѐ0400, reason: contains not printable characters */
        public final Object m5390400040004000400(@Nullable Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM53804760476 = m53804760476();
            int iM537047604760476 = (iM53804760476 * (m537047604760476() + iM53804760476)) % m5350476047604760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateRegistrationPayload$1", f = "MME.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0114 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б043104310431ббб, reason: contains not printable characters */
        public int f116043104310431;

        /* JADX INFO: renamed from: б0431бб0431бб, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f11704310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0114(Map<String, String> map, Continuation<? super C0114> continuation) {
            super(1, continuation);
            this.f11704310431 = map;
        }

        /* JADX INFO: renamed from: е04350435еее0435, reason: contains not printable characters */
        public static int m540043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е0435ее0435, reason: contains not printable characters */
        public static int m541043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435еее0435, reason: contains not printable characters */
        public static int m54204350435() {
            return 32;
        }

        /* JADX INFO: renamed from: еее0435ее0435, reason: contains not printable characters */
        public static int m54304350435() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM54204350435 = m54204350435();
            int iM540043504350435 = (iM54204350435 * (m540043504350435() + iM54204350435)) % m54304350435();
            C0114 c0114 = MME.this.new C0114(this.f11704310431, continuation);
            int iM54204350436 = ((m54204350435() + m540043504350435()) * m54204350435()) % m54304350435();
            m541043504350435();
            return c0114;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM54204350435 = ((m54204350435() + m540043504350435()) * m54204350435()) % m54304350435();
            m541043504350435();
            int iM54204350436 = ((m54204350435() + m540043504350435()) * m54204350435()) % m54304350435();
            m541043504350435();
            return m5440400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f116043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r3 = MME.access$getApi(MME.this);
            Map<String, String> map = this.f11704310431;
            int iM54204350435 = ((m54204350435() + m540043504350435()) * m54204350435()) % m54304350435();
            m541043504350435();
            this.f116043104310431 = 1;
            Object objU = ψψψψψψξ.u(r3, map, (String) null, this, 2, (Object) null);
            int iM54204350436 = m54204350435();
            int iM540043504350435 = (iM54204350436 * (m540043504350435() + iM54204350436)) % m54304350435();
            return objU == coroutine_suspended ? coroutine_suspended : objU;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400Ѐ04000400Ѐ, reason: contains not printable characters */
        public final Object m5440400040004000400(@Nullable Continuation<? super byte[]> continuation) {
            int iM54204350435 = ((m54204350435() + m540043504350435()) * m54204350435()) % m54304350435();
            m541043504350435();
            C0114 c0114Create = create(continuation);
            int iM54204350436 = m54204350435();
            int iM540043504350435 = (iM54204350436 * (m540043504350435() + iM54204350436)) % m54304350435();
            return c0114Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$authenticate$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0115 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ f.a f119040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎЎЎ040E, reason: contains not printable characters */
        public int f120040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎ040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ r f121040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040E040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ f.d f122040E040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0115(r rVar, f.d dVar, f.a aVar, Continuation<? super C0115> continuation) {
            super(1, continuation);
            this.f121040E040E040E = rVar;
            this.f122040E040E040E = dVar;
            this.f119040E040E040E040E = aVar;
        }

        /* JADX INFO: renamed from: е04350435ееее, reason: contains not printable characters */
        public static int m54504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435еее, reason: contains not printable characters */
        public static int m54604350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435ееее, reason: contains not printable characters */
        public static int m5470435() {
            return 24;
        }

        /* JADX INFO: renamed from: еее0435еее, reason: contains not printable characters */
        public static int m5480435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MME.this.new C0115(this.f121040E040E040E, this.f122040E040E040E, this.f119040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m5470435() + m5480435()) * m5470435()) % m54604350435() != m54504350435()) {
                int iM5470435 = ((m5470435() + m5480435()) * m5470435()) % m54604350435();
                m54504350435();
            }
            return m549040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f120040E040E040E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            r rVar = this.f121040E040E040E;
            int iM5470435 = ((m5470435() + m5480435()) * m5470435()) % m54604350435();
            m54504350435();
            f.d dVar = this.f122040E040E040E;
            int iM5470436 = ((m5470435() + m5480435()) * m5470435()) % m54604350435();
            m54504350435();
            r5.s(rVar, dVar, this.f119040E040E040E040E);
            return Unit.INSTANCE;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400ЀЀ0400Ѐ, reason: contains not printable characters */
        public final Object m549040004000400(@Nullable Continuation<? super Unit> continuation) {
            if (((m5470435() + m5480435()) * m5470435()) % m54604350435() != m54504350435()) {
                int iM5470435 = ((m5470435() + m5480435()) * m5470435()) % m54604350435();
                m54504350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$init$1", f = "MME.kt", i = {}, l = {Gestures.TYPE_LONG_PRESS}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0116 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б04310431043104310431б, reason: contains not printable characters */
        public int f12404310431043104310431;

        /* JADX INFO: renamed from: б04310431ббб0431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f125043104310431;

        /* JADX INFO: renamed from: б0431б0431бб0431, reason: contains not printable characters */
        public final /* synthetic */ String f126043104310431;

        /* JADX INFO: renamed from: б0431бббб0431, reason: contains not printable characters */
        public final /* synthetic */ MME f12704310431;

        /* JADX INFO: renamed from: бб0431ббб0431, reason: contains not printable characters */
        public final /* synthetic */ String f12804310431;

        /* JADX INFO: renamed from: ббб0431бб0431, reason: contains not printable characters */
        public final /* synthetic */ String f12904310431;

        /* JADX INFO: renamed from: бббббб0431, reason: contains not printable characters */
        public final /* synthetic */ Application f1300431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0116(Application application, MME mme, String str, byte[] bArr, String str2, String str3, Continuation<? super C0116> continuation) {
            super(1, continuation);
            this.f1300431 = application;
            this.f12704310431 = mme;
            this.f12804310431 = str;
            this.f125043104310431 = bArr;
            this.f12904310431 = str2;
            this.f126043104310431 = str3;
        }

        /* JADX INFO: renamed from: Ѷ047604760476ѶѶѶ, reason: contains not printable characters */
        public static int m550047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶѶ, reason: contains not printable characters */
        public static int m55104760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476ѶѶѶ, reason: contains not printable characters */
        public static int m55204760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476ѶѶѶ, reason: contains not printable characters */
        public static int m5530476() {
            return 74;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0116 c0116 = new C0116(this.f1300431, this.f12704310431, this.f12804310431, this.f125043104310431, this.f12904310431, this.f126043104310431, continuation);
            int iM5530476 = ((m5530476() + m55204760476()) * m5530476()) % m550047604760476();
            m55104760476();
            int iM5530477 = m5530476();
            int iM55204760476 = (iM5530477 * (m55204760476() + iM5530477)) % m550047604760476();
            return c0116;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m5530476() + m55204760476()) * m5530476()) % m550047604760476() != m55104760476()) {
                int iM5530476 = ((m5530476() + m55204760476()) * m5530476()) % m550047604760476();
                m55104760476();
            }
            return m554040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f12404310431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.SUCCESS;
            }
            ResultKt.throwOnFailure(obj);
            int iM5530476 = m5530476();
            int iM55204760476 = (iM5530476 * (m55204760476() + iM5530476)) % m550047604760476();
            rrdmyaixwdidvtq.p0.h(this.f1300431);
            ψψψψψψξ r3 = MME.access$getApi(this.f12704310431);
            String str = this.f12804310431;
            int iM5530477 = ((m5530476() + m55204760476()) * m5530476()) % m550047604760476();
            m55104760476();
            byte[] bArr = this.f125043104310431;
            String str2 = this.f12904310431;
            String str3 = this.f126043104310431;
            this.f12404310431043104310431 = 1;
            return r3.c(str, bArr, str2, str3, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400ЀЀЀ0400, reason: contains not printable characters */
        public final Object m554040004000400(@Nullable Continuation<? super String> continuation) {
            int iM5530476 = ((m5530476() + m55204760476()) * m5530476()) % m550047604760476();
            m55104760476();
            C0116 c0116Create = create(continuation);
            int iM5530477 = m5530476();
            int iM55204760476 = (iM5530477 * (m55204760476() + iM5530477)) % m550047604760476();
            return c0116Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθππθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getLocalModelScoringState$1", f = "MME.kt", i = {}, l = {811}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0117 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: бб04310431б0431б, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f132043104310431;

        /* JADX INFO: renamed from: ббб0431б0431б, reason: contains not printable characters */
        public int f13304310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0117(MMEConstants.MLEventType mLEventType, Continuation<? super C0117> continuation) {
            super(1, continuation);
            this.f132043104310431 = mLEventType;
        }

        /* JADX INFO: renamed from: е04350435ее04350435, reason: contains not printable characters */
        public static int m5550435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435е04350435, reason: contains not printable characters */
        public static int m5560435043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435ее04350435, reason: contains not printable characters */
        public static int m557043504350435() {
            return 67;
        }

        /* JADX INFO: renamed from: еее0435е04350435, reason: contains not printable characters */
        public static int m558043504350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            if (((m557043504350435() + m558043504350435()) * m557043504350435()) % m5560435043504350435() != m5550435043504350435()) {
                int iM557043504350435 = ((m557043504350435() + m558043504350435()) * m557043504350435()) % m5560435043504350435();
                m5550435043504350435();
            }
            return MME.this.new C0117(this.f132043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM55904000400040004000400 = m55904000400040004000400((Continuation) obj);
            int iM557043504350435 = m557043504350435() + m558043504350435();
            int iM557043504350436 = ((m557043504350435() + m558043504350435()) * m557043504350435()) % m5560435043504350435();
            m5550435043504350435();
            int iM557043504350437 = (iM557043504350435 * m557043504350435()) % m5560435043504350435();
            m5550435043504350435();
            return objM55904000400040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f13304310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            MMEConstants.MLEventType mLEventType = this.f132043104310431;
            this.f13304310431 = 1;
            int iM557043504350435 = ((m557043504350435() + m558043504350435()) * m557043504350435()) % m5560435043504350435();
            m5550435043504350435();
            Object objT = r5.t(mLEventType, this);
            int iM557043504350436 = ((m557043504350435() + m558043504350435()) * m557043504350435()) % m5560435043504350435();
            m5550435043504350435();
            return objT == coroutine_suspended ? coroutine_suspended : objT;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400040004000400Ѐ, reason: contains not printable characters */
        public final Object m55904000400040004000400(@Nullable Continuation<? super MLScoringLog> continuation) {
            C0117 c0117Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM557043504350435 = m557043504350435();
            int iM558043504350435 = (iM557043504350435 * (m558043504350435() + iM557043504350435)) % m5560435043504350435();
            return c0117Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθππππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/MMENetworking;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0118 extends Lambda implements Function0<MMENetworking> {

        /* JADX INFO: renamed from: б0431б04310431б0431, reason: contains not printable characters */
        public static final C0118 f1340431043104310431;

        static {
            C0118 c0118 = new C0118();
            int iM56304760476 = ((m56304760476() + m562047604760476()) * m56304760476()) % m5600476047604760476();
            m561047604760476();
            f1340431043104310431 = c0118;
            int iM56304760477 = m56304760476();
            int iM562047604760476 = (iM56304760477 * (m562047604760476() + iM56304760477)) % m5600476047604760476();
        }

        public C0118() {
            super(0);
        }

        /* JADX INFO: renamed from: Ѷ047604760476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m5600476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m561047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m562047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m56304760476() {
            return 21;
        }

        @NotNull
        /* JADX INFO: renamed from: Ѐ040004000400ЀЀ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final MMENetworking invoke() {
            n0 n0VarA = n0.u.a();
            int iM56304760476 = (m56304760476() + m562047604760476()) * m56304760476();
            int iM56304760477 = ((m56304760476() + m562047604760476()) * m56304760476()) % m5600476047604760476();
            m561047604760476();
            int iM5600476047604760476 = iM56304760476 % m5600476047604760476();
            m561047604760476();
            return n0VarA.j();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxDestroyItem$1", f = "MME.kt", i = {}, l = {948}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0119 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б0431б0431043104310431, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f13604310431043104310431;

        /* JADX INFO: renamed from: бб0431б043104310431, reason: contains not printable characters */
        public int f1370431043104310431;

        /* JADX INFO: renamed from: ббб0431043104310431, reason: contains not printable characters */
        public final /* synthetic */ String f1380431043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0119(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0119> continuation) {
            super(1, continuation);
            this.f1380431043104310431 = str;
            this.f13604310431043104310431 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶѶ0476, reason: contains not printable characters */
        public static int m565047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶ0476, reason: contains not printable characters */
        public static int m56604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶѶ0476, reason: contains not printable characters */
        public static int m56704760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶѶѶ0476, reason: contains not printable characters */
        public static int m5680476() {
            return 8;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0119 c0119 = MME.this.new C0119(this.f1380431043104310431, this.f13604310431043104310431, continuation);
            int iM5680476 = m5680476();
            int iM56704760476 = (iM5680476 * (m56704760476() + iM5680476)) % m565047604760476();
            int iM5680477 = ((m5680476() + m56704760476()) * m5680476()) % m565047604760476();
            m56604760476();
            return c0119;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM5680476 = m5680476();
            int iM56704760476 = (iM5680476 * (m56704760476() + iM5680476)) % m565047604760476();
            Object objM569040004000400 = m569040004000400((Continuation) obj);
            int iM5680477 = ((m5680476() + m56704760476()) * m5680476()) % m565047604760476();
            m56604760476();
            return objM569040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1370431043104310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r6 = MME.access$getApi(MME.this);
                String str = this.f1380431043104310431;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f13604310431043104310431;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f1370431043104310431 = 1;
                return r6.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return MMEConstants.SUCCESS;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            if (((m5680476() + m56704760476()) * m5680476()) % m565047604760476() == m56604760476()) {
                throw illegalStateException;
            }
            int iM5680476 = ((m5680476() + m56704760476()) * m5680476()) % m565047604760476();
            m56604760476();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400Ѐ0400Ѐ0400, reason: contains not printable characters */
        public final Object m569040004000400(@Nullable Continuation<? super String> continuation) {
            int iM5680476 = m5680476();
            if ((iM5680476 * (m56704760476() + iM5680476)) % m565047604760476() != 0) {
                int iM5680477 = ((m5680476() + m56704760476()) * m5680476()) % m565047604760476();
                m56604760476();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateListRequestPayload$1", f = "MME.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0120 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б04310431бббб, reason: contains not printable characters */
        public int f13904310431;

        /* JADX INFO: renamed from: б0431б0431ббб, reason: contains not printable characters */
        public final /* synthetic */ List<String> f14004310431;

        /* JADX INFO: renamed from: бб04310431ббб, reason: contains not printable characters */
        public final /* synthetic */ String f14104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0120(List<String> list, String str, Continuation<? super C0120> continuation) {
            super(1, continuation);
            this.f14004310431 = list;
            this.f14104310431 = str;
        }

        /* JADX INFO: renamed from: е04350435043504350435е, reason: contains not printable characters */
        public static int m57004350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ееее0435, reason: contains not printable characters */
        public static int m57104350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435043504350435е, reason: contains not printable characters */
        public static int m5720435043504350435() {
            return 90;
        }

        /* JADX INFO: renamed from: ееееее0435, reason: contains not printable characters */
        public static int m5730435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0120 c0120 = MME.this.new C0120(this.f14004310431, this.f14104310431, continuation);
            int iM5720435043504350435 = ((m5720435043504350435() + m5730435()) * m5720435043504350435()) % m57104350435();
            m57004350435043504350435();
            return c0120;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM5720435043504350435 = m5720435043504350435();
            int iM5730435 = (iM5720435043504350435 * (m5730435() + iM5720435043504350435)) % m57104350435();
            int iM5720435043504350436 = m5720435043504350435();
            int iM5730436 = (iM5720435043504350436 * (m5730435() + iM5720435043504350436)) % m57104350435();
            return m574040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f13904310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r5 = MME.access$getApi(MME.this);
                List<String> list = this.f14004310431;
                String str = this.f14104310431;
                this.f13904310431 = 1;
                Object objY = r5.y(list, str, this);
                return objY == coroutine_suspended ? coroutine_suspended : objY;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM5720435043504350435 = m5720435043504350435();
                int iM5730435 = (iM5720435043504350435 * (m5730435() + iM5720435043504350435)) % m57104350435();
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM5720435043504350436 = ((m5720435043504350435() + m5730435()) * m5720435043504350435()) % m57104350435();
            m57004350435043504350435();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400Ѐ04000400Ѐ, reason: contains not printable characters */
        public final Object m574040004000400(@Nullable Continuation<? super byte[]> continuation) {
            C0120 c0120Create = create(continuation);
            int iM5720435043504350435 = m5720435043504350435() + m5730435();
            int iM5720435043504350436 = m5720435043504350435();
            int iM5720435043504350437 = ((m5720435043504350435() + m5730435()) * m5720435043504350435()) % m57104350435();
            m57004350435043504350435();
            int iM57104350435 = (iM5720435043504350435 * iM5720435043504350436) % m57104350435();
            m57004350435043504350435();
            return c0120Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/api/ApiCore;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0121 extends Lambda implements Function0<ψψψψψψξ> {

        /* JADX INFO: renamed from: ЎЎ040EЎЎЎ040E, reason: contains not printable characters */
        public static final C0121 f143040E040E;

        static {
            C0121 c0121 = new C0121();
            int iM5780442044204420442 = ((m5780442044204420442() + m57604420442044204420442()) * m5780442044204420442()) % m57704420442044204420442();
            m5750435();
            int iM5780442044204420443 = m5780442044204420442();
            int iM57604420442044204420442 = (iM5780442044204420443 * (m57604420442044204420442() + iM5780442044204420443)) % m57704420442044204420442();
            f143040E040E = c0121;
        }

        public C0121() {
            super(0);
        }

        /* JADX INFO: renamed from: е0435еееее, reason: contains not printable characters */
        public static int m5750435() {
            return 0;
        }

        /* JADX INFO: renamed from: т0442т0442044204420442, reason: contains not printable characters */
        public static int m57604420442044204420442() {
            return 1;
        }

        /* JADX INFO: renamed from: тт04420442044204420442, reason: contains not printable characters */
        public static int m57704420442044204420442() {
            return 2;
        }

        /* JADX INFO: renamed from: ттт0442044204420442, reason: contains not printable characters */
        public static int m5780442044204420442() {
            return 14;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            if (((m5780442044204420442() + m57604420442044204420442()) * m5780442044204420442()) % m57704420442044204420442() != m5750435()) {
                int iM5780442044204420442 = ((m5780442044204420442() + m57604420442044204420442()) * m5780442044204420442()) % m57704420442044204420442();
                m5750435();
            }
            return m57904000400();
        }

        @NotNull
        /* JADX INFO: renamed from: ЀЀ0400ЀЀ0400Ѐ, reason: contains not printable characters */
        public final ψψψψψψξ m57904000400() {
            n0 n0VarA = n0.u.a();
            int iM5780442044204420442 = ((m5780442044204420442() + m57604420442044204420442()) * m5780442044204420442()) % m57704420442044204420442();
            m5750435();
            ψψψψψψξ r2 = n0VarA.b();
            int iM5780442044204420443 = m5780442044204420442();
            int iM57604420442044204420442 = (iM5780442044204420443 * (m57604420442044204420442() + iM5780442044204420443)) % m57704420442044204420442();
            return r2;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$handlePayload$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0122 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: бб0431043104310431б, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1450431043104310431;

        /* JADX INFO: renamed from: ббб043104310431б, reason: contains not printable characters */
        public int f146043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0122(byte[] bArr, Continuation<? super C0122> continuation) {
            super(1, continuation);
            this.f1450431043104310431 = bArr;
        }

        /* JADX INFO: renamed from: ее04350435043504350435, reason: contains not printable characters */
        public static int m58004350435043504350435() {
            return 69;
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶѶѶ, reason: contains not printable characters */
        public static int m58104760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶѶ, reason: contains not printable characters */
        public static int m5820476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶѶѶ, reason: contains not printable characters */
        public static int m5830476() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0122 c0122 = MME.this.new C0122(this.f1450431043104310431, continuation);
            int iM58004350435043504350435 = m58004350435043504350435();
            if ((iM58004350435043504350435 * (m5820476() + iM58004350435043504350435)) % m5830476() != 0) {
                int iM58004350435043504350436 = m58004350435043504350435();
                int iM5820476 = (iM58004350435043504350436 * (m5820476() + iM58004350435043504350436)) % m5830476();
            }
            return c0122;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM58004350435043504350435 = ((m58004350435043504350435() + m5820476()) * m58004350435043504350435()) % m5830476();
            m58104760476();
            return m58404000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f146043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            int iM58004350435043504350435 = m58004350435043504350435();
            if ((iM58004350435043504350435 * (m5820476() + iM58004350435043504350435)) % m5830476() != 0) {
                int iM58004350435043504350436 = m58004350435043504350435();
                int iM5820476 = (iM58004350435043504350436 * (m5820476() + iM58004350435043504350436)) % m5830476();
            }
            return MME.access$getApi(mme).h(this.f1450431043104310431);
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400ЀЀЀ0400, reason: contains not printable characters */
        public final Object m58404000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            C0122 c0122Create = create(continuation);
            int iM58004350435043504350435 = m58004350435043504350435();
            int iM5820476 = (iM58004350435043504350435 * (m5820476() + iM58004350435043504350435)) % m5830476();
            Object objInvokeSuspend = c0122Create.invokeSuspend(Unit.INSTANCE);
            int iM58004350435043504350436 = ((m58004350435043504350435() + m5820476()) * m58004350435043504350435()) % m5830476();
            m58104760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθπθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getListVersion$1", f = "MME.kt", i = {}, l = {693}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0123 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б04310431бб0431б, reason: contains not printable characters */
        public final /* synthetic */ String f147043104310431;

        /* JADX INFO: renamed from: б0431ббб0431б, reason: contains not printable characters */
        public int f14804310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0123(String str, Continuation<? super C0123> continuation) {
            super(1, continuation);
            this.f147043104310431 = str;
        }

        /* JADX INFO: renamed from: е0435043504350435е0435, reason: contains not printable characters */
        public static int m58504350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435еее04350435, reason: contains not printable characters */
        public static int m586043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее043504350435е0435, reason: contains not printable characters */
        public static int m5870435043504350435() {
            return 77;
        }

        /* JADX INFO: renamed from: еееее04350435, reason: contains not printable characters */
        public static int m58804350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM5870435043504350435 = m5870435043504350435();
            int iM58804350435 = (iM5870435043504350435 * (m58804350435() + iM5870435043504350435)) % m586043504350435();
            return MME.this.new C0123(this.f147043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM5890400040004000400 = m5890400040004000400((Continuation) obj);
            int iM5870435043504350435 = ((m5870435043504350435() + m58804350435()) * m5870435043504350435()) % m586043504350435();
            int iM5870435043504350436 = m5870435043504350435();
            int iM58804350435 = (iM5870435043504350436 * (m58804350435() + iM5870435043504350436)) % m586043504350435();
            m58504350435043504350435();
            return objM5890400040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM5870435043504350435 = m5870435043504350435();
            int iM58804350435 = (iM5870435043504350435 * (m58804350435() + iM5870435043504350435)) % m586043504350435();
            int i = this.f14804310431;
            if (i == 0) {
                int iM5870435043504350436 = ((m5870435043504350435() + m58804350435()) * m5870435043504350435()) % m586043504350435();
                m58504350435043504350435();
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r5 = MME.access$getApi(MME.this);
                String str = this.f147043104310431;
                this.f14804310431 = 1;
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

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400040004000400Ѐ, reason: contains not printable characters */
        public final Object m5890400040004000400(@Nullable Continuation<? super String> continuation) {
            int iM5870435043504350435 = m5870435043504350435();
            int iM58804350435 = (iM5870435043504350435 * (m58804350435() + iM5870435043504350435)) % m586043504350435();
            C0123 c0123Create = create(continuation);
            int iM5870435043504350436 = m5870435043504350435();
            int iM58804350436 = (iM5870435043504350436 * (m58804350435() + iM5870435043504350436)) % m586043504350435();
            return c0123Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doUnRegister$1", f = "MME.kt", i = {1}, l = {773, 777}, m = "invokeSuspend", n = {"payload"}, s = {"L$0"})
    public static final class C0124 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040EЎЎ040E040E, reason: contains not printable characters */
        public Object f150040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040EЎ040E040E, reason: contains not printable characters */
        public int f152040E040E040E;

        /* JADX INFO: renamed from: com.inmobile.MME$θπθππθθ$θθπππθθ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C0125 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: ЎЎ040E040EЎ040E040E, reason: contains not printable characters */
            public static final C0125 f153040E040E040E040E;

            static {
                C0125 c0125 = new C0125();
                int iM59704350435 = m59704350435();
                int iM59804350435 = (iM59704350435 * (m59804350435() + iM59704350435)) % m596043504350435();
                f153040E040E040E040E = c0125;
            }

            public C0125() {
                super(0);
            }

            /* JADX INFO: renamed from: е04350435ее0435е, reason: contains not printable characters */
            public static int m595043504350435() {
                return 0;
            }

            /* JADX INFO: renamed from: е0435е0435е0435е, reason: contains not printable characters */
            public static int m596043504350435() {
                return 2;
            }

            /* JADX INFO: renamed from: ее0435ее0435е, reason: contains not printable characters */
            public static int m59704350435() {
                return 15;
            }

            /* JADX INFO: renamed from: еее0435е0435е, reason: contains not printable characters */
            public static int m59804350435() {
                return 1;
            }

            @NotNull
            /* JADX INFO: renamed from: ЀЀ04000400Ѐ0400Ѐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final String invoke() {
                int iM59704350435 = ((m59704350435() + m59804350435()) * m59704350435()) % m596043504350435();
                m595043504350435();
                int iM59704350436 = ((m59704350435() + m59804350435()) * m59704350435()) % m596043504350435();
                m595043504350435();
                return "Unregistration with the server failed. Cleanup will proceed anyway.";
            }
        }

        public C0124(Continuation<? super C0124> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: е0435043504350435ее, reason: contains not printable characters */
        public static int m5900435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435еее0435е, reason: contains not printable characters */
        public static int m59104350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее043504350435ее, reason: contains not printable characters */
        public static int m592043504350435() {
            return 10;
        }

        /* JADX INFO: renamed from: еееее0435е, reason: contains not printable characters */
        public static int m5930435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM592043504350435 = m592043504350435();
            int iM5930435 = (iM592043504350435 * (m5930435() + iM592043504350435)) % m59104350435();
            int iM592043504350436 = m592043504350435();
            int iM5930436 = (iM592043504350436 * (m5930435() + iM592043504350436)) % m59104350435();
            return MME.this.new C0124(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0099 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f152040E040E040E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MME mme = MME.this;
                    Result.Companion companion = Result.Companion;
                    ψψψψψψξ r6 = MME.access$getApi(mme);
                    this.f152040E040E040E = 1;
                    obj = r6.o(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    int iM592043504350435 = ((m592043504350435() + m5930435()) * m592043504350435()) % m59104350435();
                    m5900435043504350435();
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = this.f150040E040E040E040E;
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
                w0.f(s0.a, th2, C0125.f153040E040E040E040E);
            }
            ψψψψψψξ r1 = MME.access$getApi(MME.this);
            this.f150040E040E040E040E = obj2;
            this.f152040E040E040E = 2;
            Object objA = r1.a(this);
            int iM592043504350436 = ((m592043504350435() + m5930435()) * m592043504350435()) % m59104350435();
            m5900435043504350435();
            if (objA != coroutine_suspended) {
                obj3 = obj2;
                if (Result.isFailure-impl(obj3)) {
                    return null;
                }
                return obj3;
            }
            return coroutine_suspended;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ040004000400Ѐ0400Ѐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable Continuation<? super byte[]> continuation) {
            int iM592043504350435 = m592043504350435();
            if ((iM592043504350435 * (m5930435() + iM592043504350435)) % m59104350435() != 0) {
                int iM592043504350436 = m592043504350435();
                int iM5930435 = (iM592043504350436 * (m5930435() + iM592043504350436)) % m59104350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθπππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isRegistered$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0126 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: б04310431б0431б0431, reason: contains not printable characters */
        public int f1540431043104310431;

        public C0126(Continuation<? super C0126> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m600047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m60104760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m60204760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m6030476() {
            return 37;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM6030476 = m6030476();
            int iM60204760476 = (iM6030476 * (m60204760476() + iM6030476)) % m600047604760476();
            return MME.this.new C0126(continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m6030476() + m60204760476()) * m6030476()) % m600047604760476() != m60104760476()) {
                int iM6030476 = ((m6030476() + m60204760476()) * m6030476()) % m600047604760476();
                m60104760476();
            }
            return m604040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1540431043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            try {
                Result.Companion companion = Result.Companion;
                int iM6030476 = ((m6030476() + m60204760476()) * m6030476()) % m600047604760476();
                m60104760476();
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
            int iM6030477 = m6030476();
            int iM60204760476 = (iM6030477 * (m60204760476() + iM6030477)) % m600047604760476();
            aVar.h("An error occurred when attempting to determine whether registration occurred. Precedent and documentation for the MME demand that we return `false` in this case, even if that is inaccurate.", new Object[0]);
            aVar.d(th2);
            return Boxing.boxBoolean(false);
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ04000400ЀЀ0400, reason: contains not printable characters */
        public final Object m604040004000400(@Nullable Continuation<? super Boolean> continuation) {
            int iM6030476 = m6030476();
            int iM60204760476 = (iM6030476 * (m60204760476() + iM6030476)) % m600047604760476();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM6030477 = ((m6030476() + m60204760476()) * m6030476()) % m600047604760476();
            m60104760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxUpdateItem$1", f = "MME.kt", i = {}, l = {903}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0127 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ч042704270427ЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f156042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427ЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ String f15804270427;

        /* JADX INFO: renamed from: ЧЧЧ0427ЧЧЧ, reason: contains not printable characters */
        public int f1590427;

        /* JADX INFO: renamed from: ЧЧЧЧ0427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1600427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0127(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0127> continuation) {
            super(1, continuation);
            this.f15804270427 = str;
            this.f156042704270427 = bArr;
            this.f1600427 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ0476Ѷ0476, reason: contains not printable characters */
        public static int m6050476047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ0476Ѷ0476, reason: contains not printable characters */
        public static int m606047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ0476Ѷ0476, reason: contains not printable characters */
        public static int m607047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ0476Ѷ0476, reason: contains not printable characters */
        public static int m60804760476() {
            return 66;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM60804760476 = m60804760476();
            int iM606047604760476 = (iM60804760476 * (m606047604760476() + iM60804760476)) % m607047604760476();
            C0127 c0127 = MME.this.new C0127(this.f15804270427, this.f156042704270427, this.f1600427, continuation);
            int iM60804760477 = m60804760476();
            int iM606047604760477 = (iM60804760477 * (m606047604760476() + iM60804760477)) % m607047604760476();
            return c0127;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM60804760476 = ((m60804760476() + m606047604760476()) * m60804760476()) % m607047604760476();
            m6050476047604760476();
            return m609040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1590427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r7 = MME.access$getApi(MME.this);
            String str = this.f15804270427;
            byte[] bArr = this.f156042704270427;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f1600427;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f1590427 = 1;
            if (r7.O(str, bArr, whiteboxPolicyArr2, this) != coroutine_suspended) {
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            int iM60804760476 = m60804760476();
            if ((iM60804760476 * (m606047604760476() + iM60804760476)) % m607047604760476() != 0) {
                int iM60804760477 = m60804760476();
                int iM606047604760476 = (iM60804760477 * (m606047604760476() + iM60804760477)) % m607047604760476();
            }
            return coroutine_suspended;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ04000400Ѐ0400, reason: contains not printable characters */
        public final Object m609040004000400(@Nullable Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateRegistrationPayload$2", f = "MME.kt", i = {}, l = {1024}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0128 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б0431б04310431бб, reason: contains not printable characters */
        public final /* synthetic */ String f162043104310431;

        /* JADX INFO: renamed from: бб0431б0431бб, reason: contains not printable characters */
        public int f16304310431;

        /* JADX INFO: renamed from: ббб04310431бб, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f16404310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0128(Map<String, String> map, String str, Continuation<? super C0128> continuation) {
            super(1, continuation);
            this.f16404310431 = map;
            this.f162043104310431 = str;
        }

        /* JADX INFO: renamed from: е043504350435ее0435, reason: contains not printable characters */
        public static int m6100435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее0435е0435, reason: contains not printable characters */
        public static int m611043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435ее0435, reason: contains not printable characters */
        public static int m612043504350435() {
            return 76;
        }

        /* JADX INFO: renamed from: ееее0435е0435, reason: contains not printable characters */
        public static int m61304350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0128 c0128 = MME.this.new C0128(this.f16404310431, this.f162043104310431, continuation);
            int iM612043504350435 = ((m612043504350435() + m61304350435()) * m612043504350435()) % m611043504350435();
            m6100435043504350435();
            int iM612043504350436 = m612043504350435();
            int iM61304350435 = (iM612043504350436 * (m61304350435() + iM612043504350436)) % m611043504350435();
            return c0128;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM612043504350435 = m612043504350435();
            int iM61304350435 = (iM612043504350435 * (m61304350435() + iM612043504350435)) % m611043504350435();
            return m614040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM612043504350435 = ((m612043504350435() + m61304350435()) * m612043504350435()) % m611043504350435();
            m6100435043504350435();
            int i = this.f16304310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            Map<String, String> map = this.f16404310431;
            String str = this.f162043104310431;
            this.f16304310431 = 1;
            Object objD = r5.d(map, str, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ040004000400Ѐ, reason: contains not printable characters */
        public final Object m614040004000400(@Nullable Continuation<? super byte[]> continuation) {
            C0128 c0128Create = create(continuation);
            if (((m612043504350435() + m61304350435()) * m612043504350435()) % m611043504350435() != m6100435043504350435()) {
                int iM612043504350435 = m612043504350435();
                int iM61304350435 = (iM612043504350435 * (m61304350435() + iM612043504350435)) % m611043504350435();
            }
            return c0128Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doGenerateLogPayload$1", f = "MME.kt", i = {}, l = {580}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMME.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MME.kt\ncom/inmobile/MME$doGenerateLogPayload$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1155:1\n1603#2,9:1156\n1855#2:1165\n1856#2:1167\n1612#2:1168\n1#3:1166\n*S KotlinDebug\n*F\n+ 1 MME.kt\ncom/inmobile/MME$doGenerateLogPayload$1\n*L\n570#1:1156,9\n570#1:1165\n570#1:1167\n570#1:1168\n570#1:1166\n*E\n"})
    public static final class C0129 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f165040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ List<String> f166040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎ040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ String f167040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ boolean f168040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040E040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f169040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f170040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ MME f171040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎ040EЎ040E, reason: contains not printable characters */
        public int f172040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0129(boolean z, Map<String, String> map, List<String> list, MME mme, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0129> continuation) {
            super(1, continuation);
            this.f168040E040E040E = z;
            this.f170040E040E040E = map;
            this.f166040E040E040E040E = list;
            this.f171040E040E040E = mme;
            this.f167040E040E040E040E = str;
            this.f169040E040E040E040E = map2;
            this.f165040E040E040E040E040E = mLEventType;
        }

        /* JADX INFO: renamed from: е043504350435еее, reason: contains not printable characters */
        public static int m615043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее0435ее, reason: contains not printable characters */
        public static int m61604350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435еее, reason: contains not printable characters */
        public static int m61704350435() {
            return 3;
        }

        /* JADX INFO: renamed from: ееее0435ее, reason: contains not printable characters */
        public static int m6180435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new C0129(this.f168040E040E040E, this.f170040E040E040E, this.f166040E040E040E040E, this.f171040E040E040E, this.f167040E040E040E040E, this.f169040E040E040E040E, this.f165040E040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM61704350435 = m61704350435();
            int iM6180435 = (iM61704350435 * (m6180435() + iM61704350435)) % m61604350435();
            Object objM61904000400 = m61904000400((Continuation) obj);
            int iM61704350436 = ((m61704350435() + m6180435()) * m61704350435()) % m61604350435();
            m615043504350435();
            return objM61904000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            List listEmptyList;
            Map<String, String> map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f172040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            if (this.f168040E040E040E && ((map = this.f170040E040E040E) == null || map.isEmpty())) {
                int iM61704350435 = ((m61704350435() + m6180435()) * m61704350435()) % m61604350435();
                m615043504350435();
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_CUSTOMLOG, "CustomLog parameter is null or empty");
            }
            List<String> list = this.f166040E040E040E040E;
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
            List<String> listEmptyList2 = this.f166040E040E040E040E;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            boolean zContains = listEmptyList2.contains(MMEConstants.AMD_LOG);
            if (!zContains && list2.isEmpty()) {
                List<String> listEmptyList3 = this.f166040E040E040E040E;
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt.emptyList();
                }
                if (!listEmptyList3.isEmpty()) {
                    List<String> listEmptyList4 = this.f166040E040E040E040E;
                    if (listEmptyList4 == null) {
                        listEmptyList4 = CollectionsKt.emptyList();
                    }
                    throw new InvalidParameterException(MMEConstants.SELECTED_LOGS_NOT_IN_SERVER_LOG_CONFIGURATION, "Selected logs are not in the server log config: " + listEmptyList4);
                }
            }
            ψψψψψψξ r3 = MME.access$getApi(this.f171040E040E040E);
            Map<String, String> map2 = this.f170040E040E040E;
            String str = this.f167040E040E040E040E;
            Map<MMEConstants.DISCLOSURES, Boolean> map3 = this.f169040E040E040E040E;
            MMEConstants.MLEventType mLEventType = this.f165040E040E040E040E040E;
            int iM61704350436 = ((m61704350435() + m6180435()) * m61704350435()) % m61604350435();
            m615043504350435();
            this.f172040E040E = 1;
            Object objD = r3.D(list2, zContains, map2, str, map3, mLEventType, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ0400Ѐ0400Ѐ, reason: contains not printable characters */
        public final Object m61904000400(@Nullable Continuation<? super byte[]> continuation) {
            int iM61704350435 = ((m61704350435() + m6180435()) * m61704350435()) % m61604350435();
            m615043504350435();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isBiometricsEnrolled$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0130 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: бб04310431бб0431, reason: contains not printable characters */
        public int f174043104310431;

        public C0130(Continuation<? super C0130> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ0476ѶѶ, reason: contains not printable characters */
        public static int m620047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ0476ѶѶ, reason: contains not printable characters */
        public static int m62104760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ0476ѶѶ, reason: contains not printable characters */
        public static int m62204760476() {
            return 2;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ0476ѶѶ, reason: contains not printable characters */
        public static int m6230476() {
            return 99;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0130 c0130 = MME.this.new C0130(continuation);
            if (((m6230476() + m62104760476()) * m6230476()) % m62204760476() != m620047604760476()) {
                int iM6230476 = ((m6230476() + m62104760476()) * m6230476()) % m62204760476();
                m620047604760476();
            }
            return c0130;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM6230476 = m6230476();
            int iM62104760476 = (iM6230476 * (m62104760476() + iM6230476)) % m62204760476();
            return m62404000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM6230476 = m6230476();
            if ((iM6230476 * (m62104760476() + iM6230476)) % m62204760476() != 0) {
                int iM6230477 = ((m6230476() + m62104760476()) * m6230476()) % m62204760476();
                m620047604760476();
            }
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f174043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(MME.access$getApi(MME.this).E());
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ0400ЀЀ0400, reason: contains not printable characters */
        public final Object m62404000400(@Nullable Continuation<? super Boolean> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπππθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getMalwareDetectionState$1", f = "MME.kt", i = {}, l = {856}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0131 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: б043104310431б0431б, reason: contains not printable characters */
        public int f1750431043104310431;

        public C0131(Continuation<? super C0131> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: е043504350435е04350435, reason: contains not printable characters */
        public static int m62504350435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435ее043504350435, reason: contains not printable characters */
        public static int m6260435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее04350435е04350435, reason: contains not printable characters */
        public static int m6270435043504350435() {
            return 9;
        }

        /* JADX INFO: renamed from: ееее043504350435, reason: contains not printable characters */
        public static int m628043504350435() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0131 c0131 = MME.this.new C0131(continuation);
            int iM6270435043504350435 = m6270435043504350435();
            int iM62504350435043504350435 = (iM6270435043504350435 * (m62504350435043504350435() + iM6270435043504350435)) % m628043504350435();
            int iM6270435043504350436 = m6270435043504350435();
            int iM62504350435043504350436 = (iM6270435043504350436 * (m62504350435043504350435() + iM6270435043504350436)) % m628043504350435();
            return c0131;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super MalwareLog> continuation = (Continuation) obj;
            int iM6270435043504350435 = m6270435043504350435();
            if ((iM6270435043504350435 * (m62504350435043504350435() + iM6270435043504350435)) % m628043504350435() != 0) {
                int iM6270435043504350436 = m6270435043504350435();
                int iM62504350435043504350435 = (iM6270435043504350436 * (m62504350435043504350435() + iM6270435043504350436)) % m628043504350435();
            }
            return m6290400(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1750431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM6270435043504350435 = m6270435043504350435();
                int iM62504350435043504350435 = (iM6270435043504350435 * (m62504350435043504350435() + iM6270435043504350435)) % m628043504350435();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            int iM6270435043504350436 = m6270435043504350435();
            int iM62504350435043504350436 = (iM6270435043504350436 * (m62504350435043504350435() + iM6270435043504350436)) % m628043504350435();
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            this.f1750431043104310431 = 1;
            Object objB = r4.b(this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀЀЀЀ0400, reason: contains not printable characters */
        public final Object m6290400(@Nullable Continuation<? super MalwareLog> continuation) {
            if (((m6270435043504350435() + m62504350435043504350435()) * m6270435043504350435()) % m628043504350435() != m6260435043504350435()) {
                int iM6270435043504350435 = ((m6270435043504350435() + m62504350435043504350435()) * m6270435043504350435()) % m628043504350435();
                m6260435043504350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateCustomerResponsePayload$1", f = "MME.kt", i = {}, l = {1055}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0132 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040EЎ040E040E, reason: contains not printable characters */
        public int f177040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f178040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f179040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f180040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040E040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f181040E040E040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0132(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super C0132> continuation) {
            super(1, continuation);
            this.f179040E040E040E040E = inAuthenticateMessage;
            this.f180040E040E040E040E = str;
            this.f178040E040E040E040E040E = str2;
            this.f181040E040E040E040E = str3;
        }

        /* JADX INFO: renamed from: е043504350435е0435е, reason: contains not printable characters */
        public static int m6300435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее04350435е, reason: contains not printable characters */
        public static int m631043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435е0435е, reason: contains not printable characters */
        public static int m632043504350435() {
            return 41;
        }

        /* JADX INFO: renamed from: ееее04350435е, reason: contains not printable characters */
        public static int m63304350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MME.this.new C0132(this.f179040E040E040E040E, this.f180040E040E040E040E, this.f178040E040E040E040E040E, this.f181040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM632043504350435 = ((m632043504350435() + m63304350435()) * m632043504350435()) % m631043504350435();
            int iM632043504350436 = ((m632043504350435() + m63304350435()) * m632043504350435()) % m631043504350435();
            m6300435043504350435();
            m6300435043504350435();
            return m63404000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f177040E040E040E040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r3 = MME.access$getApi(MME.this);
            InAuthenticateMessage inAuthenticateMessage = this.f179040E040E040E040E;
            String str = this.f180040E040E040E040E;
            String str2 = this.f178040E040E040E040E040E;
            String str3 = this.f181040E040E040E040E;
            if (((m632043504350435() + m63304350435()) * m632043504350435()) % m631043504350435() != m6300435043504350435()) {
                int iM632043504350435 = ((m632043504350435() + m63304350435()) * m632043504350435()) % m631043504350435();
                m6300435043504350435();
            }
            this.f177040E040E040E040E040E = 1;
            Object objH = r3.H(inAuthenticateMessage, str, str2, str3, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀЀ04000400Ѐ, reason: contains not printable characters */
        public final Object m63404000400(@Nullable Continuation<? super byte[]> continuation) {
            C0132 c0132Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM632043504350435 = ((m632043504350435() + m63304350435()) * m632043504350435()) % m631043504350435();
            m6300435043504350435();
            int iM632043504350436 = m632043504350435();
            int iM63304350435 = (iM632043504350436 * (m63304350435() + iM632043504350436)) % m631043504350435();
            return c0132Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπππππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$upgrade$1", f = "MME.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0133 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б0431043104310431б0431, reason: contains not printable characters */
        public final /* synthetic */ Application f18304310431043104310431;

        /* JADX INFO: renamed from: б04310431бб04310431, reason: contains not printable characters */
        public final /* synthetic */ String f1840431043104310431;

        /* JADX INFO: renamed from: б0431ббб04310431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f185043104310431;

        /* JADX INFO: renamed from: бб043104310431б0431, reason: contains not printable characters */
        public int f1860431043104310431;

        /* JADX INFO: renamed from: бб0431бб04310431, reason: contains not printable characters */
        public final /* synthetic */ MME f187043104310431;

        /* JADX INFO: renamed from: ббб0431б04310431, reason: contains not printable characters */
        public final /* synthetic */ String f188043104310431;

        /* JADX INFO: renamed from: ббббб04310431, reason: contains not printable characters */
        public final /* synthetic */ String f18904310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0133(Application application, String str, byte[] bArr, MME mme, String str2, String str3, Continuation<? super C0133> continuation) {
            super(1, continuation);
            this.f18304310431043104310431 = application;
            this.f18904310431 = str;
            this.f185043104310431 = bArr;
            this.f187043104310431 = mme;
            this.f1840431043104310431 = str2;
            this.f188043104310431 = str3;
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ04760476Ѷ, reason: contains not printable characters */
        public static int m6350476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ04760476Ѷ, reason: contains not printable characters */
        public static int m636047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ04760476Ѷ, reason: contains not printable characters */
        public static int m637047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ04760476Ѷ, reason: contains not printable characters */
        public static int m63804760476() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM63804760476 = m63804760476();
            int iM637047604760476 = (iM63804760476 * (m637047604760476() + iM63804760476)) % m6350476047604760476();
            C0133 c0133 = new C0133(this.f18304310431043104310431, this.f18904310431, this.f185043104310431, this.f187043104310431, this.f1840431043104310431, this.f188043104310431, continuation);
            int iM63804760477 = ((m63804760476() + m637047604760476()) * m63804760476()) % m6350476047604760476();
            m636047604760476();
            return c0133;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1860431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM63804760476 = ((m63804760476() + m637047604760476()) * m63804760476()) % m6350476047604760476();
                m636047604760476();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            rrdmyaixwdidvtq.p0.h(this.f18304310431043104310431);
            String str = this.f18904310431;
            if (str == null || StringsKt.isBlank(str)) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_ACCOUNTGUID, "AccountGUID is null or empty during initialize");
            }
            byte[] bArr = this.f185043104310431;
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVERKEYSMESSAGE, "ServerKeysMessage is null or empty during initialize");
            }
            int iM63804760477 = ((m63804760476() + m637047604760476()) * m63804760476()) % m6350476047604760476();
            m636047604760476();
            ψψψψψψξ r3 = MME.access$getApi(this.f187043104310431);
            String str2 = this.f18904310431;
            byte[] bArr2 = this.f185043104310431;
            String str3 = this.f1840431043104310431;
            String str4 = this.f188043104310431;
            this.f1860431043104310431 = 1;
            Object objP = r3.P(str2, bArr2, str3, str4, (String) null, this);
            return objP == coroutine_suspended ? coroutine_suspended : objP;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀЀ0400Ѐ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable Continuation<? super byte[]> continuation) {
            C0133 c0133Create = create(continuation);
            if (((m63804760476() + m637047604760476()) * m63804760476()) % m6350476047604760476() != m636047604760476()) {
                int iM63804760476 = ((m63804760476() + m637047604760476()) * m63804760476()) % m6350476047604760476();
                m636047604760476();
            }
            return c0133Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Lazy<MME> lazy = LazyKt.lazy(new Function0<MME>() { // from class: com.inmobile.MME$Companion$instance$2
            static {
                int iM503044204420442 = m503044204420442();
                if ((iM503044204420442 * (m5010442044204420442() + iM503044204420442)) % m5020442044204420442() != 0) {
                    int iM503044204420443 = m503044204420442();
                    int iM5010442044204420442 = (iM503044204420443 * (m5010442044204420442() + iM503044204420443)) % m5020442044204420442();
                }
            }

            /* JADX INFO: renamed from: т04420442т044204420442, reason: contains not printable characters */
            public static int m50004420442044204420442() {
                return 0;
            }

            /* JADX INFO: renamed from: т0442тт044204420442, reason: contains not printable characters */
            public static int m5010442044204420442() {
                return 1;
            }

            /* JADX INFO: renamed from: тт0442т044204420442, reason: contains not printable characters */
            public static int m5020442044204420442() {
                return 2;
            }

            /* JADX INFO: renamed from: тттт044204420442, reason: contains not printable characters */
            public static int m503044204420442() {
                return 73;
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final MME m504invoke() {
                int iM503044204420442 = m503044204420442();
                int iM503044204420443 = ((m503044204420442() + m5010442044204420442()) * m503044204420442()) % m5020442044204420442();
                m50004420442044204420442();
                int iM5010442044204420442 = (iM503044204420442 * (m5010442044204420442() + iM503044204420442)) % m5020442044204420442();
                p0 p0Var = null;
                return new MME(p0Var, 1, p0Var);
            }
        });
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % m49604420442() != f850442044204420442) {
            f84044204420442 = 10;
            f850442044204420442 = 79;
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
        int iM4940442044204420442 = (m4940442044204420442() + f830442044204420442) * m4940442044204420442();
        int i = f86044204420442;
        if (iM4940442044204420442 % i != f850442044204420442) {
            f84044204420442 = 47;
            f850442044204420442 = 1;
            if ((47 * (f830442044204420442 + 47)) % i != 0) {
                f84044204420442 = 85;
                f850442044204420442 = 78;
            }
        }
        return api;
    }

    public static final /* synthetic */ Lazy access$getInstance$delegate$cp() {
        Lazy<MME> lazy = instance$delegate;
        if (((f84044204420442 + m49304420442044204420442()) * f84044204420442) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 78;
        }
        return lazy;
    }

    private final void doGenerateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionId, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, boolean validateCustomLog, MMEConstants.MLEventType eventType, InMobileByteArrayCallback callback) {
        int i = f84044204420442;
        if ((i * (f830442044204420442 + i)) % f86044204420442 != 0) {
            f84044204420442 = 91;
            f850442044204420442 = m4940442044204420442();
        }
        p0 p0Var = this.scope;
        C0129 c0129 = new C0129(validateCustomLog, customLog, logSelectionList, this, transactionId, disclosureMap, eventType, null);
        if (((f84044204420442 + m49304420442044204420442()) * f84044204420442) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 72;
            f850442044204420442 = 90;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6004", "MME:generateLogPayload:", callback, c0129);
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
        int i2 = f84044204420442;
        if (((f830442044204420442 + i2) * i2) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 65;
            int iM4940442044204420442 = m4940442044204420442();
            f850442044204420442 = iM4940442044204420442;
            int i3 = f84044204420442;
            if (((f830442044204420442 + i3) * i3) % f86044204420442 != iM4940442044204420442) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = 45;
            }
        }
        mme.doGenerateLogPayload(list, map, str, map2, z, mLEventType, inMobileByteArrayCallback);
    }

    private final void doGeneratePendingMessagesRequest(String uID, InMobileCallback<byte[]> callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        p0 p0Var = this.scope;
        C0111 c0111 = new C0111(uID, null);
        int i2 = f84044204420442;
        if (((f830442044204420442 + i2) * i2) % f86044204420442 != m495044204420442()) {
            f84044204420442 = 70;
            f850442044204420442 = 72;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4013", "MME:generatePendingMessagesRequest:", callback, c0111);
    }

    private final void doUnRegister(InMobileByteArrayCallback callback) {
        p0 p0Var = this.scope;
        int iM49304420442044204420442 = f84044204420442 + m49304420442044204420442();
        int i = f84044204420442;
        if ((iM49304420442044204420442 * i) % f86044204420442 != f850442044204420442) {
            if ((i * (f830442044204420442 + i)) % m49604420442() != 0) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = m4940442044204420442();
            }
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 45;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6010", "MME:unRegister:", callback, new C0124(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f84044204420442;
            if (((f830442044204420442 + i2) * i2) % f86044204420442 != f850442044204420442) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = m4940442044204420442();
                int i3 = f84044204420442;
                if ((i3 * (f830442044204420442 + i3)) % f86044204420442 != 0) {
                    f84044204420442 = 84;
                    f850442044204420442 = m4940442044204420442();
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
        int i3 = f84044204420442;
        if (((f830442044204420442 + i3) * i3) % f86044204420442 != m495044204420442()) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 37;
        }
        if (i2 != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        int i4 = f84044204420442;
        if (((f830442044204420442 + i4) * i4) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 7;
            f850442044204420442 = 60;
        }
        mme.generateLogPayload(list, map, str, map2, inMobileByteArrayCallback);
    }

    private final ψψψψψψξ getApi() {
        Lazy lazy = this.api;
        int i = f84044204420442;
        int i2 = ((f830442044204420442 + i) * i) % f86044204420442;
        int iM495044204420442 = m495044204420442();
        if (((f84044204420442 + m49304420442044204420442()) * f84044204420442) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 86;
            f850442044204420442 = 71;
        }
        if (i2 != iM495044204420442) {
            f84044204420442 = 8;
            f830442044204420442 = m4940442044204420442();
        }
        return (ψψψψψψξ) lazy.getValue();
    }

    @NotNull
    public static final MME getInstance() {
        Companion companion = INSTANCE;
        int i = f84044204420442;
        if ((i * (f830442044204420442 + i)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 8;
        }
        MME companion2 = companion.getInstance();
        int i2 = f84044204420442;
        if ((i2 * (f830442044204420442 + i2)) % f86044204420442 != 0) {
            f84044204420442 = 73;
            f850442044204420442 = m4940442044204420442();
        }
        return companion2;
    }

    /* JADX INFO: renamed from: т0442044204420442т0442, reason: contains not printable characters */
    public static int m49304420442044204420442() {
        return 1;
    }

    /* JADX INFO: renamed from: т0442т04420442т0442, reason: contains not printable characters */
    public static int m4940442044204420442() {
        return 29;
    }

    /* JADX INFO: renamed from: тт0442т0442т0442, reason: contains not printable characters */
    public static int m495044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: ттттт04420442, reason: contains not printable characters */
    public static int m49604420442() {
        return 2;
    }

    public final void authenticate(@NotNull Application application, @NotNull r activity, @NotNull f.d promptInfo, @NotNull f.a callback) throws InMobileException {
        Intrinsics.checkNotNullParameter(application, "application");
        int i = f84044204420442;
        int iM49304420442044204420442 = i * (m49304420442044204420442() + i);
        int i2 = f86044204420442;
        if (iM49304420442044204420442 % i2 != 0) {
            int i3 = f84044204420442;
            if (((f830442044204420442 + i3) * i3) % i2 != f850442044204420442) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = m4940442044204420442();
            }
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.g("6022", "MME:authenticate:", new C0115(activity, promptInfo, callback, null));
    }

    public final void generateCustomLogPayload(@Nullable Map<String, String> customLog, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m4940442044204420442() + m49304420442044204420442()) * m4940442044204420442()) % f86044204420442 != m495044204420442()) {
            int i = f84044204420442;
            if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = 19;
            }
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        doGenerateLogPayload$default(this, null, customLog, null, null, true, null, callback, 45, null);
    }

    public final void generateCustomerResponsePayload(@Nullable InAuthenticateMessage inAuthenticateMessage, @NotNull String response, @Nullable String eventId, @Nullable String priority, @NotNull InMobileCallback<byte[]> callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % m49604420442() != f850442044204420442) {
            f84044204420442 = 16;
            f850442044204420442 = 95;
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i2 = f84044204420442;
        if ((i2 * (m49304420442044204420442() + i2)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 45;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4006", "MME:generateCustomerResponsePayload:", callback, new C0132(inAuthenticateMessage, response, eventId, priority, null));
    }

    public final void generateDeltaRequestPayload(@Nullable List<String> requestSelectionList, @Nullable String toVersion, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f84044204420442;
        int i2 = f830442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 94;
        }
        if (i3 % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 53;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6007", "MME:generateDeltaRequestPayload:", callback, new C0108(requestSelectionList, toVersion, null));
    }

    public final void generateListRequestPayload(@Nullable List<String> requestSelectionList, @NotNull InMobileByteArrayCallback callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            int iM4940442044204420442 = m4940442044204420442();
            f84044204420442 = iM4940442044204420442;
            f850442044204420442 = 55;
            if (((iM4940442044204420442 + m49304420442044204420442()) * f84044204420442) % f86044204420442 != f850442044204420442) {
                f84044204420442 = 68;
                f850442044204420442 = m4940442044204420442();
            }
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        generateListRequestPayload(requestSelectionList, null, callback);
    }

    public final void generateLogPayload(@NotNull InMobileByteArrayCallback callback) {
        int i = f84044204420442;
        if ((i * (f830442044204420442 + i)) % f86044204420442 != 0) {
            f84044204420442 = 90;
            f850442044204420442 = 71;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f84044204420442;
        if ((i2 * (f830442044204420442 + i2)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        doGenerateLogPayload$default(this, null, null, null, null, false, null, callback, 63, null);
    }

    public final void generatePendingMessagesRequest(@NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % m49604420442() != f850442044204420442) {
            f84044204420442 = 84;
            f850442044204420442 = m4940442044204420442();
        }
        doGeneratePendingMessagesRequest(null, callback);
        int i2 = f84044204420442;
        if (((f830442044204420442 + i2) * i2) % m49604420442() != f850442044204420442) {
            f84044204420442 = 84;
            f850442044204420442 = m4940442044204420442();
        }
    }

    public final void generateRegistrationPayload(@NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
            if (((m4940442044204420442() + f830442044204420442) * m4940442044204420442()) % m49604420442() != f850442044204420442) {
                f84044204420442 = 39;
                f850442044204420442 = 93;
            }
        }
        generateRegistrationPayload(null, callback);
    }

    public final void generateUpdateDeviceTokenPayload(@Nullable String deviceToken, @NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        C0110 c0110 = new C0110(deviceToken, null);
        int i2 = f84044204420442;
        if ((i2 * (m49304420442044204420442() + i2)) % m49604420442() != 0) {
            f84044204420442 = 15;
            f850442044204420442 = 33;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4013", "MME:generateUpdateDeviceTokenPayload:", callback, c0110);
    }

    @NotNull
    public final String getListVersion(@Nullable String listType) throws InMobileException {
        return (String) rrdmyaixwdidvtq.p0.g("6008", "MME:getListVersion:", new C0123(listType, null));
    }

    public final void getLocalModelScoringState(@NotNull MMEConstants.MLEventType eventType, @NotNull InMobileLocalModelLogCallback callback) {
        int iM4940442044204420442 = m4940442044204420442();
        if ((iM4940442044204420442 * (m49304420442044204420442() + iM4940442044204420442)) % m49604420442() != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        C0117 c0117 = new C0117(eventType, null);
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 56;
            f850442044204420442 = m4940442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6027", "MME:getLocalModelState:", callback, c0117);
    }

    public final void getMalwareDetectionState(@NotNull InMobileMalwareLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "6014", "MME:getMalwareDetectionState:", callback, new C0131(null));
        int i = f84044204420442;
        int i2 = f830442044204420442;
        int i3 = f86044204420442;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f850442044204420442) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = m4940442044204420442();
            }
            f84044204420442 = 92;
            f850442044204420442 = m4940442044204420442();
        }
    }

    @NotNull
    public final MMENetworking getNetworking() {
        return (MMENetworking) this.networking.getValue();
    }

    public final void getRootDetectionState(@NotNull InMobileRootLogCallback callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 81;
            f850442044204420442 = m4940442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        getRootDetectionState(false, callback);
    }

    public final void handlePayload(@Nullable byte[] opaqueObject, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 90;
            f850442044204420442 = m4940442044204420442();
        }
        C0122 c0122 = new C0122(opaqueObject, null);
        if (((m4940442044204420442() + f830442044204420442) * m4940442044204420442()) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 55;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6009", "MME:handlePayload:", callback, c0122);
    }

    public final void init(@Nullable Application application, @Nullable String accountGUID, @Nullable byte[] serverKeysMessage, @Nullable String applicationID, @NotNull InMobileStringCallback callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % m49604420442() != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f84044204420442;
        if ((i2 * (f830442044204420442 + i2)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 22;
        }
        init(application, accountGUID, serverKeysMessage, applicationID, null, callback);
    }

    public final boolean isBiometricsEnrolled() throws InMobileException {
        boolean zBooleanValue = ((Boolean) rrdmyaixwdidvtq.p0.g("1024", "MME:isBiometricsEnrolled:", new C0130(null))).booleanValue();
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
            int i2 = f84044204420442;
            if ((i2 * (f830442044204420442 + i2)) % f86044204420442 != 0) {
                f84044204420442 = 25;
                f850442044204420442 = m4940442044204420442();
            }
        }
        return zBooleanValue;
    }

    public final boolean isDeviceTokenUpdated(@Nullable String deviceToken) {
        C0112 c0112 = new C0112(deviceToken, null);
        int i = f84044204420442;
        int i2 = f830442044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f86044204420442 != 0) {
            f84044204420442 = 6;
            f850442044204420442 = m4940442044204420442();
        }
        if ((i3 * i) % m49604420442() != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        return ((Boolean) rrdmyaixwdidvtq.p0.g("4014", "MME:isDeviceTokenUpdated:", c0112)).booleanValue();
    }

    public final boolean isRegistered() {
        C0126 c0126 = new C0126(null);
        if (((m4940442044204420442() + m49304420442044204420442()) * m4940442044204420442()) % f86044204420442 != f850442044204420442) {
            int i = f84044204420442;
            if ((i * (f830442044204420442 + i)) % m49604420442() != 0) {
                f84044204420442 = 95;
                f850442044204420442 = 41;
            }
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 77;
        }
        return ((Boolean) rrdmyaixwdidvtq.p0.g("1003", "MME:isRegistered:", c0126)).booleanValue();
    }

    public final void unRegister(@Nullable Context context, @NotNull InMobileByteArrayCallback callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 65;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.h(context);
        int i2 = f84044204420442;
        if ((i2 * (f830442044204420442 + i2)) % f86044204420442 != 0) {
            f84044204420442 = 37;
            f850442044204420442 = m4940442044204420442();
        }
        doUnRegister(callback);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates and will be removed")
    public final void upgrade(@Nullable Application application, @Nullable String accountGUID, @Nullable byte[] serverKeysMessage, @Nullable String applicationID, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f84044204420442;
        int i2 = f830442044204420442 + i;
        int iM4940442044204420442 = m4940442044204420442();
        if ((iM4940442044204420442 * (f830442044204420442 + iM4940442044204420442)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        if ((i2 * i) % m49604420442() != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 8;
        }
        upgrade(application, accountGUID, serverKeysMessage, applicationID, null, callback);
    }

    @NotNull
    public final String whiteBoxCreateItem(@Nullable String name, @Nullable byte[] data, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(policies, "policies");
        C0107 c0107 = new C0107(name, data, policies, null);
        if (((f84044204420442 + m49304420442044204420442()) * f84044204420442) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 22;
            f850442044204420442 = 38;
            int iM4940442044204420442 = m4940442044204420442();
            if ((iM4940442044204420442 * (f830442044204420442 + iM4940442044204420442)) % f86044204420442 != 0) {
                f84044204420442 = 53;
                f850442044204420442 = 65;
            }
        }
        return (String) rrdmyaixwdidvtq.p0.g("6015", "MME:whiteBoxCreateItem:", c0107);
    }

    @NotNull
    public final String whiteBoxDestroyItem(@Nullable String name, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(policies, "policies");
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 91;
            f850442044204420442 = 11;
        }
        C0119 c0119 = new C0119(name, policies, null);
        int i2 = f84044204420442;
        if ((i2 * (f830442044204420442 + i2)) % f86044204420442 != 0) {
            f84044204420442 = 67;
            f850442044204420442 = 60;
        }
        return (String) rrdmyaixwdidvtq.p0.g("6018", "MME:whiteBoxDestroyItem:", c0119);
    }

    @NotNull
    public final byte[] whiteBoxReadItem(@Nullable String name, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        int i = f84044204420442;
        int i2 = f830442044204420442;
        int i3 = f86044204420442;
        if (((i + i2) * i) % i3 != f850442044204420442) {
            if ((i * (i2 + i)) % i3 != 0) {
                f84044204420442 = 67;
                f850442044204420442 = m4940442044204420442();
            }
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 45;
        }
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (byte[]) rrdmyaixwdidvtq.p0.g("6017", "MEManager:whiteBoxReadItem:", new C0113(name, policies, null));
    }

    @NotNull
    public final String whiteBoxUpdateItem(@Nullable String name, @Nullable byte[] data, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        if (((m4940442044204420442() + f830442044204420442) * m4940442044204420442()) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 1;
            f850442044204420442 = m4940442044204420442();
            int iM4940442044204420442 = m4940442044204420442();
            if ((iM4940442044204420442 * (f830442044204420442 + iM4940442044204420442)) % m49604420442() != 0) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = m4940442044204420442();
            }
        }
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (String) rrdmyaixwdidvtq.p0.g("6016", "MME:whiteBoxUpdateItem:", new C0127(name, data, policies, null));
    }

    public MME(@NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.scope = p0Var;
        this.api = LazyKt.lazy(C0121.f143040E040E);
        this.networking = LazyKt.lazy(C0118.f1340431043104310431);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, Map map2, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            int i2 = f84044204420442;
            if (((f830442044204420442 + i2) * i2) % f86044204420442 != f850442044204420442) {
                f84044204420442 = 6;
                f850442044204420442 = m4940442044204420442();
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
        int i2 = f84044204420442;
        if (((f830442044204420442 + i2) * i2) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 54;
            f850442044204420442 = m4940442044204420442();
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

    public final void generateCustomLogPayload(@Nullable Map<String, String> customLog, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGenerateLogPayload$default(this, null, customLog, null, disclosureMap, true, null, callback, 37, null);
        int i = f84044204420442;
        int i2 = f830442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % m49604420442() != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 26;
        }
        if (i3 % f86044204420442 != f850442044204420442) {
            f84044204420442 = 70;
            f850442044204420442 = 90;
        }
    }

    public final void generateListRequestPayload(@Nullable List<String> requestSelectionList, @Nullable String version, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int iM49304420442044204420442 = f84044204420442 + m49304420442044204420442();
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        if ((iM49304420442044204420442 * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 6;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6006", "MME:generateListRequestPayload:", callback, new C0120(requestSelectionList, version, null));
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f84044204420442;
        int i2 = f830442044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 95;
        }
        if ((i * i3) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 1;
        }
        doGenerateLogPayload$default(this, logSelectionList, null, null, null, false, null, callback, 62, null);
    }

    public final void generatePendingMessagesRequest(@NotNull String uID, @NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(uID, "uID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f84044204420442;
        int i2 = (f830442044204420442 + i) * i;
        if (((i + m49304420442044204420442()) * f84044204420442) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        if (i2 % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        doGeneratePendingMessagesRequest(uID, callback);
    }

    public final void generateRegistrationPayload(@Nullable Map<String, String> customLog, @NotNull InMobileByteArrayCallback callback) {
        String str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        if (customLog == null) {
            int i = f84044204420442;
            int i2 = f830442044204420442;
            int i3 = (i + i2) * i;
            int i4 = f86044204420442;
            if (i3 % i4 != f850442044204420442) {
                f84044204420442 = 15;
                f850442044204420442 = 7;
            }
            int i5 = f84044204420442;
            if (((i2 + i5) * i5) % i4 != f850442044204420442) {
                f84044204420442 = 63;
                f850442044204420442 = m4940442044204420442();
            }
            str = "MME:Overloads:generateRegistrationPayload:";
        } else {
            str = "MME:generateRegistrationPayload:";
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6002", str, callback, new C0114(customLog, null));
    }

    public final void getRootDetectionState(boolean detectHiddenBinaries, @NotNull InMobileRootLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int iM4940442044204420442 = m4940442044204420442();
        if ((iM4940442044204420442 * (f830442044204420442 + iM4940442044204420442)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        C0109 c0109 = new C0109(detectHiddenBinaries, null);
        if (((f84044204420442 + m49304420442044204420442()) * f84044204420442) % m49604420442() != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6013", "MME:getRootDetectionState:", callback, c0109);
    }

    public final void init(@Nullable Application application, @Nullable String accountGUID, @Nullable byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @NotNull InMobileStringCallback callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "6000", advertisingID == null ? "MME:Overloads:init:" : "MME:init:", callback, new C0116(application, this, accountGUID, serverKeysMessage, applicationID, advertisingID, null));
    }

    @Deprecated(message = "Prefer the overload providing Context", replaceWith = @ReplaceWith(expression = "unRegister(context, callback)", imports = {}))
    public final void unRegister(@NotNull InMobileByteArrayCallback callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doUnRegister(callback);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates and will be removed")
    public final void upgrade(@Nullable Application application, @Nullable String accountGUID, @Nullable byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        String str = advertisingID == null ? "MME:Overloads:upgrade:" : "MME:upgrade:";
        int i = f84044204420442;
        int i2 = f830442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        if (i3 % f86044204420442 != f850442044204420442) {
            f84044204420442 = 13;
            f850442044204420442 = m4940442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6001", str, callback, new C0133(application, accountGUID, serverKeysMessage, this, applicationID, advertisingID, null));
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
            int i2 = f84044204420442;
            if (((f830442044204420442 + i2) * i2) % f86044204420442 != m495044204420442()) {
                f84044204420442 = 28;
                f850442044204420442 = 4;
            }
            map2 = null;
        }
        if ((i & 4) != 0) {
            mLEventType = null;
        }
        if (((m4940442044204420442() + f830442044204420442) * m4940442044204420442()) % f86044204420442 != f850442044204420442) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        mme.generateCustomLogPayload(map, map2, mLEventType, inMobileByteArrayCallback);
    }

    public final void generateCustomLogPayload(@Nullable Map<String, String> customLog, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @Nullable MMEConstants.MLEventType eventType, @NotNull InMobileByteArrayCallback callback) {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f86044204420442 != m495044204420442()) {
            f84044204420442 = 4;
            f850442044204420442 = m4940442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGenerateLogPayload$default(this, null, customLog, null, disclosureMap, true, eventType, callback, 5, null);
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @Nullable String transactionID, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m4940442044204420442() + f830442044204420442) * m4940442044204420442()) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 25;
            int iM4940442044204420442 = m4940442044204420442();
            f850442044204420442 = iM4940442044204420442;
            int i = f84044204420442;
            if (((f830442044204420442 + i) * i) % f86044204420442 != iM4940442044204420442) {
                f84044204420442 = 73;
                f850442044204420442 = m4940442044204420442();
            }
        }
        doGenerateLogPayload$default(this, logSelectionList, null, transactionID, null, false, null, callback, 58, null);
    }

    public final void generateRegistrationPayload(@Nullable Map<String, String> customLog, @Nullable String deviceToken, @NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        String str = (customLog == null || deviceToken == null) ? "MME:Overloads:generateRegistrationPayload:" : "MME:generateRegistrationPayload:";
        int i = f84044204420442;
        if ((i * (f830442044204420442 + i)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = 6;
        }
        C0128 c0128 = new C0128(customLog, deviceToken, null);
        int i2 = f84044204420442;
        if (((f830442044204420442 + i2) * i2) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 67;
            f850442044204420442 = m4940442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6002", str, callback, c0128);
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customLog, @Nullable String transactionID, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f84044204420442;
        if ((i * (f830442044204420442 + i)) % f86044204420442 != 0) {
            f84044204420442 = 33;
            f850442044204420442 = m4940442044204420442();
            int i2 = f84044204420442;
            if (((f830442044204420442 + i2) * i2) % f86044204420442 != m495044204420442()) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = 28;
            }
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, null, false, null, callback, 56, null);
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customLog, @Nullable String transactionID, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f84044204420442;
        if ((i * (f830442044204420442 + i)) % f86044204420442 != 0) {
            f84044204420442 = m4940442044204420442();
            f850442044204420442 = m4940442044204420442();
        }
        if (((m4940442044204420442() + f830442044204420442) * m4940442044204420442()) % f86044204420442 != f850442044204420442) {
            f84044204420442 = 54;
            f850442044204420442 = m4940442044204420442();
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, disclosureMap, false, null, callback, 48, null);
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customLog, @Nullable String transactionID, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @Nullable MMEConstants.MLEventType eventType, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((f84044204420442 + m49304420442044204420442()) * f84044204420442) % f86044204420442 != m495044204420442()) {
            int i = f84044204420442;
            if (((f830442044204420442 + i) * i) % f86044204420442 != m495044204420442()) {
                f84044204420442 = m4940442044204420442();
                f850442044204420442 = 3;
            }
            f84044204420442 = 29;
            f850442044204420442 = 46;
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, disclosureMap, false, eventType, callback, 16, null);
    }
}
