package com.coroutines;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.r;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.h;
import rrdmyaixwdidvtq.k0;
import rrdmyaixwdidvtq.n0;
import rrdmyaixwdidvtq.s0;
import rrdmyaixwdidvtq.w0;
import rrdmyaixwdidvtq.ψψψψψψξ;
import s.f;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J{\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010$\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020#¢\u0006\u0004\b$\u0010%JG\u0010$\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020#¢\u0006\u0004\b$\u0010'J?\u0010(\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010)JI\u0010(\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b(\u0010*J\u0015\u0010+\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b+\u0010\u0018J+\u0010+\u001a\u00020\u00142\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\r¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u0010\u0018J%\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00100J/\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00102JE\u0010/\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u00101\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00103Jc\u0010/\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00104Jo\u0010/\u001a\u00020\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b/\u00105J-\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u0010,JE\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u00107JQ\u00106\u001a\u00020\u00142\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u00108J%\u0010:\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b:\u00100J/\u0010:\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010;\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b:\u00102J/\u0010=\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010<\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b=\u00102J\u0017\u0010?\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\u00142\b\u0010A\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020B¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\bE\u0010\u0018J\u001f\u0010E\u001a\u00020\u00142\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bE\u0010HJ\u0015\u0010J\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ\u001d\u0010M\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u001d\u0010J\u001a\u00020\u00142\u0006\u0010O\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020I¢\u0006\u0004\bJ\u0010PJ\u0015\u0010R\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ9\u0010Y\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010U\u001a\u0004\u0018\u00010\u001b2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\bY\u0010ZJ9\u0010[\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\b\u0010U\u001a\u0004\u0018\u00010\u001b2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b[\u0010ZJ/\u0010\\\u001a\u00020\u001b2\b\u0010T\u001a\u0004\u0018\u00010\u00072\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b\\\u0010]J/\u0010^\u001a\u00020\u00072\b\u0010T\u001a\u0004\u0018\u00010\u00072\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010W0V\"\u0004\u0018\u00010W¢\u0006\u0004\b^\u0010_J-\u0010e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020`2\u0006\u0010c\u001a\u00020b2\u0006\u0010\u0013\u001a\u00020d¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\r¢\u0006\u0004\bg\u0010.J;\u0010+\u001a\u00020\u00142\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010h\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b+\u0010iJA\u0010o\u001a\u00020\u00142\b\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010l\u001a\u00020\u00072\b\u0010m\u001a\u0004\u0018\u00010\u00072\b\u0010n\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bo\u0010pJ\u001b\u0010q\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bq\u0010rJ#\u0010q\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bq\u0010\u001dJ%\u0010s\u001a\u00020\u00142\b\u0010h\u001a\u0004\u0018\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\bs\u0010\u001dJ\u0017\u0010t\u001a\u00020\r2\b\u0010h\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bt\u0010uR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010vR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b~\u0010y\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/inmobile/MME;", "", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lkotlinx/coroutines/p0;)V", "", "", "logSelectionList", "", "customLog", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "validateCustomLog", "Lcom/inmobile/MMEConstants$MLEventType;", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Lcom/inmobile/InMobileByteArrayCallback;", "callback", "", "doGenerateLogPayload", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;ZLcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "doUnRegister", "(Lcom/inmobile/InMobileByteArrayCallback;)V", "uID", "Lcom/inmobile/InMobileCallback;", "", "doGeneratePendingMessagesRequest", "(Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Landroid/app/Application;", "application", "accountGUID", "serverKeysMessage", "applicationID", "Lcom/inmobile/InMobileStringCallback;", "init", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileStringCallback;)V", "advertisingID", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileStringCallback;)V", "upgrade", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Landroid/app/Application;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "generateRegistrationPayload", "(Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "isRegistered", "()Z", "generateLogPayload", "(Ljava/util/List;Lcom/inmobile/InMobileByteArrayCallback;)V", "transactionID", "(Ljava/util/List;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "generateCustomLogPayload", "(Ljava/util/Map;Ljava/util/Map;Lcom/inmobile/InMobileByteArrayCallback;)V", "(Ljava/util/Map;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileByteArrayCallback;)V", "requestSelectionList", "generateListRequestPayload", "version", "toVersion", "generateDeltaRequestPayload", "listType", "getListVersion", "(Ljava/lang/String;)Ljava/lang/String;", "opaqueObject", "Lcom/inmobile/InMobileStringObjectMapCallback;", "handlePayload", "([BLcom/inmobile/InMobileStringObjectMapCallback;)V", "unRegister", "Landroid/content/Context;", "context", "(Landroid/content/Context;Lcom/inmobile/InMobileByteArrayCallback;)V", "Lcom/inmobile/InMobileRootLogCallback;", "getRootDetectionState", "(Lcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileLocalModelLogCallback;", "getLocalModelScoringState", "(Lcom/inmobile/MMEConstants$MLEventType;Lcom/inmobile/InMobileLocalModelLogCallback;)V", "detectHiddenBinaries", "(ZLcom/inmobile/InMobileRootLogCallback;)V", "Lcom/inmobile/InMobileMalwareLogCallback;", "getMalwareDetectionState", "(Lcom/inmobile/InMobileMalwareLogCallback;)V", "name", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxUpdateItem", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)[B", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "authenticate", "(Landroid/app/Application;Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;)V", "isBiometricsEnrolled", "deviceToken", "(Ljava/util/Map;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "Lcom/inmobile/InAuthenticateMessage;", "inAuthenticateMessage", "response", "eventId", "priority", "generateCustomerResponsePayload", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileCallback;)V", "generatePendingMessagesRequest", "(Lcom/inmobile/InMobileCallback;)V", "generateUpdateDeviceTokenPayload", "isDeviceTokenUpdated", "(Ljava/lang/String;)Z", "Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/core/api/ApiCore;", "api$delegate", "Lkotlin/Lazy;", "getApi", "()Lcom/inmobile/sse/core/api/ApiCore;", "api", "Lcom/inmobile/MMENetworking;", "networking$delegate", "getNetworking", "()Lcom/inmobile/MMENetworking;", "networking", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MME {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<MME> instance$delegate;

    /* JADX INFO: renamed from: т04420442т0442т0442, reason: contains not printable characters */
    public static int f520442044204420442 = 1;

    /* JADX INFO: renamed from: т0442тт0442т0442, reason: contains not printable characters */
    public static int f53044204420442 = 56;

    /* JADX INFO: renamed from: тт044204420442т0442, reason: contains not printable characters */
    public static int f540442044204420442 = 0;

    /* JADX INFO: renamed from: ттт04420442т0442, reason: contains not printable characters */
    public static int f55044204420442 = 2;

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
        public static int f560442044204420442 = 1;

        /* JADX INFO: renamed from: т0442ттт04420442, reason: contains not printable characters */
        public static int f57044204420442 = 46;

        /* JADX INFO: renamed from: тт0442тт04420442, reason: contains not printable characters */
        public static int f58044204420442 = 0;

        /* JADX INFO: renamed from: ттт0442т04420442, reason: contains not printable characters */
        public static int f59044204420442 = 2;

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        /* JADX INFO: renamed from: т044204420442т04420442, reason: contains not printable characters */
        public static int m39504420442044204420442() {
            return 2;
        }

        /* JADX INFO: renamed from: т0442т0442т04420442, reason: contains not printable characters */
        public static int m3960442044204420442() {
            return 75;
        }

        /* JADX INFO: renamed from: тт04420442т04420442, reason: contains not printable characters */
        public static int m3970442044204420442() {
            return 1;
        }

        @NotNull
        public final MME getInstance() {
            Lazy lazyAccess$getInstance$delegate$cp = MME.access$getInstance$delegate$cp();
            int i = f57044204420442;
            if ((i * (f560442044204420442 + i)) % f59044204420442 != 0) {
                f57044204420442 = m3960442044204420442();
                f58044204420442 = m3960442044204420442();
            }
            MME mme = (MME) lazyAccess$getInstance$delegate$cp.getValue();
            int i2 = f57044204420442;
            if (((f560442044204420442 + i2) * i2) % f59044204420442 != f58044204420442) {
                f57044204420442 = 8;
                f58044204420442 = 28;
            }
            return mme;
        }

        @NotNull
        public final MMESuspendable getInstanceSuspendable(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i = f57044204420442;
            int iM3970442044204420442 = i * (m3970442044204420442() + i);
            int i2 = f59044204420442;
            if (iM3970442044204420442 % i2 != 0) {
                f57044204420442 = 65;
                f58044204420442 = 59;
                if (((f560442044204420442 + 65) * 65) % i2 != 59) {
                    f57044204420442 = m3960442044204420442();
                    f58044204420442 = m3960442044204420442();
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
    public static final class C0018 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б043104310431б04310431, reason: contains not printable characters */
        public final /* synthetic */ String f6004310431043104310431;

        /* JADX INFO: renamed from: б0431б0431б04310431, reason: contains not printable characters */
        public int f610431043104310431;

        /* JADX INFO: renamed from: б0431бб043104310431, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f620431043104310431;

        /* JADX INFO: renamed from: бббб043104310431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f64043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0018(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0018> continuation) {
            super(1, continuation);
            this.f6004310431043104310431 = str;
            this.f64043104310431 = bArr;
            this.f620431043104310431 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476047604760476Ѷ, reason: contains not printable characters */
        public static int m40304760476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ047604760476Ѷ, reason: contains not printable characters */
        public static int m4040476047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476047604760476Ѷ, reason: contains not printable characters */
        public static int m4050476047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ047604760476Ѷ, reason: contains not printable characters */
        public static int m406047604760476() {
            return 75;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            if (((m406047604760476() + m4050476047604760476()) * m406047604760476()) % m40304760476047604760476() != m4040476047604760476()) {
                int iM406047604760476 = ((m406047604760476() + m4050476047604760476()) * m406047604760476()) % m40304760476047604760476();
                m4040476047604760476();
            }
            return MME.this.new C0018(this.f6004310431043104310431, this.f64043104310431, this.f620431043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM406047604760476 = ((m406047604760476() + m4050476047604760476()) * m406047604760476()) % m40304760476047604760476();
            m4040476047604760476();
            return m407040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f610431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r7 = MME.access$getApi(MME.this);
            String str = this.f6004310431043104310431;
            byte[] bArr = this.f64043104310431;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f620431043104310431;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f610431043104310431 = 1;
            return r7.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀ0400Ѐ0400, reason: contains not printable characters */
        public final Object m407040004000400(@Nullable Continuation<? super String> continuation) {
            int iM406047604760476 = ((m406047604760476() + m4050476047604760476()) * m406047604760476()) % m40304760476047604760476();
            m4040476047604760476();
            C0018 c0018Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM406047604760477 = ((m406047604760476() + m4050476047604760476()) * m406047604760476()) % m40304760476047604760476();
            m4040476047604760476();
            return c0018Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateDeltaRequestPayload$1", f = "MME.kt", i = {}, l = {675}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0019 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040EЎ040E040E040E040E, reason: contains not printable characters */
        public int f65040E040E040E040E040E;

        /* JADX INFO: renamed from: б0431ббббб, reason: contains not printable characters */
        public final /* synthetic */ List<String> f670431;

        /* JADX INFO: renamed from: бб0431бббб, reason: contains not printable characters */
        public final /* synthetic */ String f680431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0019(List<String> list, String str, Continuation<? super C0019> continuation) {
            super(1, continuation);
            this.f670431 = list;
            this.f680431 = str;
        }

        /* JADX INFO: renamed from: е04350435е04350435е, reason: contains not printable characters */
        public static int m4080435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е043504350435е, reason: contains not printable characters */
        public static int m4090435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435е04350435е, reason: contains not printable characters */
        public static int m410043504350435() {
            return 64;
        }

        /* JADX INFO: renamed from: еее043504350435е, reason: contains not printable characters */
        public static int m411043504350435() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0019 c0019 = MME.this.new C0019(this.f670431, this.f680431, continuation);
            int iM410043504350435 = m410043504350435();
            if ((iM410043504350435 * (m4080435043504350435() + iM410043504350435)) % m411043504350435() != 0) {
                int iM410043504350436 = ((m410043504350435() + m4080435043504350435()) * m410043504350435()) % m411043504350435();
                m4090435043504350435();
            }
            return c0019;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM410043504350435 = m410043504350435();
            int iM4080435043504350435 = (iM410043504350435 * (m4080435043504350435() + iM410043504350435)) % m411043504350435();
            int iM410043504350436 = m410043504350435();
            int iM4080435043504350436 = (iM410043504350436 * (m4080435043504350435() + iM410043504350436)) % m411043504350435();
            return m412040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f65040E040E040E040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM410043504350435 = ((m410043504350435() + m4080435043504350435()) * m410043504350435()) % m411043504350435();
            m4090435043504350435();
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            int iM410043504350436 = m410043504350435();
            int iM4080435043504350435 = (iM410043504350436 * (m4080435043504350435() + iM410043504350436)) % m411043504350435();
            ψψψψψψξ r5 = MME.access$getApi(mme);
            List<String> list = this.f670431;
            String str = this.f680431;
            this.f65040E040E040E040E040E = 1;
            Object objQ = r5.q(list, str, this);
            return objQ == coroutine_suspended ? coroutine_suspended : objQ;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400ЀЀ04000400Ѐ, reason: contains not printable characters */
        public final Object m412040004000400(@Nullable Continuation<? super byte[]> continuation) {
            int iM410043504350435 = ((m410043504350435() + m4080435043504350435()) * m410043504350435()) % m411043504350435();
            m4090435043504350435();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getRootDetectionState$1", f = "MME.kt", i = {}, l = {833}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0020 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: б04310431б04310431б, reason: contains not printable characters */
        public final /* synthetic */ boolean f690431043104310431;

        /* JADX INFO: renamed from: б0431бб04310431б, reason: contains not printable characters */
        public int f70043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0020(boolean z, Continuation<? super C0020> continuation) {
            super(1, continuation);
            this.f690431043104310431 = z;
        }

        /* JADX INFO: renamed from: е04350435е043504350435, reason: contains not printable characters */
        public static int m41304350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435043504350435, reason: contains not printable characters */
        public static int m41404350435043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435е043504350435, reason: contains not printable characters */
        public static int m4150435043504350435() {
            return 59;
        }

        /* JADX INFO: renamed from: еее0435043504350435, reason: contains not printable characters */
        public static int m4160435043504350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0020 c0020 = MME.this.new C0020(this.f690431043104310431, continuation);
            int iM4150435043504350435 = ((m4150435043504350435() + m4160435043504350435()) * m4150435043504350435()) % m41404350435043504350435();
            m41304350435043504350435();
            return c0020;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super RootLog> continuation = (Continuation) obj;
            if (((m4150435043504350435() + m4160435043504350435()) * m4150435043504350435()) % m41404350435043504350435() != m41304350435043504350435()) {
                int iM4150435043504350435 = ((m4150435043504350435() + m4160435043504350435()) * m4150435043504350435()) % m41404350435043504350435();
                m41304350435043504350435();
            }
            return m41704000400(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f70043104310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r4 = MME.access$getApi(MME.this);
                boolean z = this.f690431043104310431;
                this.f70043104310431 = 1;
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
        public final Object m41704000400(@Nullable Continuation<? super RootLog> continuation) {
            C0020 c0020Create = create(continuation);
            int iM4150435043504350435 = ((m4150435043504350435() + m4160435043504350435()) * m4150435043504350435()) % m41404350435043504350435();
            m41304350435043504350435();
            Unit unit = Unit.INSTANCE;
            int iM4150435043504350436 = ((m4150435043504350435() + m4160435043504350435()) * m4150435043504350435()) % m41404350435043504350435();
            m41304350435043504350435();
            return c0020Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθπθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateUpdateDeviceTokenPayload$1", f = "MME.kt", i = {}, l = {1124}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0021 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: бб043104310431бб, reason: contains not printable characters */
        public int f73043104310431;

        /* JADX INFO: renamed from: ббббб0431б, reason: contains not printable characters */
        public final /* synthetic */ String f740431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0021(String str, Continuation<? super C0021> continuation) {
            super(1, continuation);
            this.f740431 = str;
        }

        /* JADX INFO: renamed from: е04350435е0435е0435, reason: contains not printable characters */
        public static int m4180435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е04350435е0435, reason: contains not printable characters */
        public static int m4190435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435е0435е0435, reason: contains not printable characters */
        public static int m420043504350435() {
            return 57;
        }

        /* JADX INFO: renamed from: еее04350435е0435, reason: contains not printable characters */
        public static int m421043504350435() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0021 c0021 = MME.this.new C0021(this.f740431, continuation);
            if (((m420043504350435() + m4180435043504350435()) * m420043504350435()) % m421043504350435() != m4190435043504350435()) {
                int iM420043504350435 = ((m420043504350435() + m4180435043504350435()) * m420043504350435()) % m421043504350435();
                m4190435043504350435();
            }
            return c0021;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM420043504350435 = m420043504350435();
            int iM4180435043504350435 = (iM420043504350435 * (m4180435043504350435() + iM420043504350435)) % m421043504350435();
            int iM420043504350436 = m420043504350435();
            int iM4180435043504350436 = (iM420043504350436 * (m4180435043504350435() + iM420043504350436)) % m421043504350435();
            return m4220400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f73043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            String str = this.f740431;
            this.f73043104310431 = 1;
            Object objG = r4.g(str, this);
            int iM420043504350435 = ((m420043504350435() + m4180435043504350435()) * m420043504350435()) % m421043504350435();
            m4190435043504350435();
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ040004000400Ѐ, reason: contains not printable characters */
        public final Object m4220400040004000400(@Nullable Continuation<? super byte[]> continuation) {
            C0021 c0021Create = create(continuation);
            if (((m420043504350435() + m4180435043504350435()) * m420043504350435()) % m421043504350435() != m4190435043504350435()) {
                int iM420043504350435 = ((m420043504350435() + m4180435043504350435()) * m420043504350435()) % m421043504350435();
                m4190435043504350435();
            }
            return c0021Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doGeneratePendingMessagesRequest$1", f = "MME.kt", i = {}, l = {1101}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0022 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ЎЎ040EЎЎ040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f76040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎЎ040E040E, reason: contains not printable characters */
        public int f77040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0022(String str, Continuation<? super C0022> continuation) {
            super(1, continuation);
            this.f76040E040E040E = str;
        }

        /* JADX INFO: renamed from: е04350435е0435ее, reason: contains not printable characters */
        public static int m423043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е04350435ее, reason: contains not printable characters */
        public static int m424043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435е0435ее, reason: contains not printable characters */
        public static int m42504350435() {
            return 66;
        }

        /* JADX INFO: renamed from: еее04350435ее, reason: contains not printable characters */
        public static int m42604350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0022 c0022 = MME.this.new C0022(this.f76040E040E040E, continuation);
            int iM42504350435 = m42504350435();
            if ((iM42504350435 * (m42604350435() + iM42504350435)) % m424043504350435() != 0) {
                int iM42504350436 = m42504350435();
                int iM42604350435 = (iM42504350436 * (m42604350435() + iM42504350436)) % m424043504350435();
            }
            return c0022;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m42504350435() + m42604350435()) * m42504350435()) % m424043504350435() != m423043504350435()) {
                int iM42504350435 = m42504350435();
                int iM42604350435 = (iM42504350435 * (m42604350435() + iM42504350435)) % m424043504350435();
            }
            return m427040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (((m42504350435() + m42604350435()) * m42504350435()) % m424043504350435() != m423043504350435()) {
                int iM42504350435 = ((m42504350435() + m42604350435()) * m42504350435()) % m424043504350435();
                m423043504350435();
            }
            int i = this.f77040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            String str = this.f76040E040E040E;
            this.f77040E040E = 1;
            Object objL = r4.l(str, this);
            return objL == coroutine_suspended ? coroutine_suspended : objL;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ0400Ѐ0400Ѐ, reason: contains not printable characters */
        public final Object m427040004000400(@Nullable Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            if (((m42504350435() + m42604350435()) * m42504350435()) % m424043504350435() != m423043504350435()) {
                int iM42504350435 = ((m42504350435() + m42604350435()) * m42504350435()) % m424043504350435();
                m423043504350435();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθθπππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isDeviceTokenUpdated$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0023 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: бб0431б0431б0431, reason: contains not printable characters */
        public final /* synthetic */ String f79043104310431;

        /* JADX INFO: renamed from: бббб0431б0431, reason: contains not printable characters */
        public int f8004310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0023(String str, Continuation<? super C0023> continuation) {
            super(1, continuation);
            this.f79043104310431 = str;
        }

        /* JADX INFO: renamed from: Ѷ0476047604760476ѶѶ, reason: contains not printable characters */
        public static int m4280476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ04760476ѶѶ, reason: contains not printable characters */
        public static int m429047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ047604760476ѶѶ, reason: contains not printable characters */
        public static int m430047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ04760476ѶѶ, reason: contains not printable characters */
        public static int m43104760476() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0023 c0023 = MME.this.new C0023(this.f79043104310431, continuation);
            int iM43104760476 = m43104760476();
            int iM430047604760476 = iM43104760476 * (m430047604760476() + iM43104760476);
            int iM43104760477 = m43104760476();
            int iM430047604760477 = (iM43104760477 * (m430047604760476() + iM43104760477)) % m4280476047604760476();
            int iM4280476047604760476 = iM430047604760476 % m4280476047604760476();
            return c0023;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM43104760476 = ((m43104760476() + m430047604760476()) * m43104760476()) % m4280476047604760476();
            m429047604760476();
            return m432040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM43104760476 = ((m43104760476() + m430047604760476()) * m43104760476()) % m4280476047604760476();
            m429047604760476();
            if (this.f8004310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            String str = this.f79043104310431;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(Boxing.boxBoolean(MME.access$getApi(mme).m(str)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 == null) {
                int iM43104760477 = ((m43104760476() + m430047604760476()) * m43104760476()) % m4280476047604760476();
                m429047604760476();
                return obj2;
            }
            s0.a aVar = s0.a;
            aVar.h("An error occurred when attempting to determine whether the device token is updated. Precedent and documentation for the MME demand that we return `false` in this case, even if that is inaccurate.", new Object[0]);
            aVar.d(th2);
            return Boxing.boxBoolean(false);
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ0400Ѐ0400ЀЀ0400, reason: contains not printable characters */
        public final Object m432040004000400(@Nullable Continuation<? super Boolean> continuation) {
            C0023 c0023Create = create(continuation);
            int iM43104760476 = m43104760476();
            if ((iM43104760476 * (m430047604760476() + iM43104760476)) % m4280476047604760476() != 0) {
                int iM43104760477 = m43104760476();
                int iM430047604760476 = (iM43104760477 * (m430047604760476() + iM43104760477)) % m4280476047604760476();
            }
            return c0023Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxReadItem$1", f = "MME.kt", i = {}, l = {926}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0024 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f8104270427;

        /* JADX INFO: renamed from: ЧЧ0427ЧЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ String f830427;

        /* JADX INFO: renamed from: бб04310431043104310431, reason: contains not printable characters */
        public int f8404310431043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0024(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0024> continuation) {
            super(1, continuation);
            this.f830427 = str;
            this.f8104270427 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ047604760476ѶѶ0476, reason: contains not printable characters */
        public static int m4330476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶ0476, reason: contains not printable characters */
        public static int m434047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476ѶѶ0476, reason: contains not printable characters */
        public static int m435047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476ѶѶ0476, reason: contains not printable characters */
        public static int m43604760476() {
            return 97;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0024 c0024 = MME.this.new C0024(this.f830427, this.f8104270427, continuation);
            int iM43604760476 = m43604760476();
            int iM435047604760476 = (iM43604760476 * (m435047604760476() + iM43604760476)) % m4330476047604760476();
            int iM43604760477 = m43604760476();
            int iM435047604760477 = (iM43604760477 * (m435047604760476() + iM43604760477)) % m4330476047604760476();
            return c0024;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM4370400040004000400 = m4370400040004000400((Continuation) obj);
            int iM43604760476 = ((m43604760476() + m435047604760476()) * m43604760476()) % m4330476047604760476();
            m434047604760476();
            return objM4370400040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f8404310431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MME.access$getApi(MME.this);
            String str = this.f830427;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f8104270427;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f8404310431043104310431 = 1;
            Object objN = r6.N(str, whiteboxPolicyArr2, this);
            if (((m43604760476() + m435047604760476()) * m43604760476()) % m4330476047604760476() != m434047604760476()) {
                int iM43604760476 = m43604760476();
                int iM435047604760476 = (iM43604760476 * (m435047604760476() + iM43604760476)) % m4330476047604760476();
            }
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400Ѐ0400Ѐ0400, reason: contains not printable characters */
        public final Object m4370400040004000400(@Nullable Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM43604760476 = m43604760476();
            int iM435047604760476 = (iM43604760476 * (m435047604760476() + iM43604760476)) % m4330476047604760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateRegistrationPayload$1", f = "MME.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0025 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б043104310431ббб, reason: contains not printable characters */
        public int f85043104310431;

        /* JADX INFO: renamed from: б0431бб0431бб, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f8604310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0025(Map<String, String> map, Continuation<? super C0025> continuation) {
            super(1, continuation);
            this.f8604310431 = map;
        }

        /* JADX INFO: renamed from: е04350435еее0435, reason: contains not printable characters */
        public static int m438043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435е0435ее0435, reason: contains not printable characters */
        public static int m439043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее0435еее0435, reason: contains not printable characters */
        public static int m44004350435() {
            return 32;
        }

        /* JADX INFO: renamed from: еее0435ее0435, reason: contains not printable characters */
        public static int m44104350435() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM44004350435 = m44004350435();
            int iM438043504350435 = (iM44004350435 * (m438043504350435() + iM44004350435)) % m44104350435();
            C0025 c0025 = MME.this.new C0025(this.f8604310431, continuation);
            int iM44004350436 = ((m44004350435() + m438043504350435()) * m44004350435()) % m44104350435();
            m439043504350435();
            return c0025;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM44004350435 = ((m44004350435() + m438043504350435()) * m44004350435()) % m44104350435();
            m439043504350435();
            int iM44004350436 = ((m44004350435() + m438043504350435()) * m44004350435()) % m44104350435();
            m439043504350435();
            return m4420400040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f85043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r3 = MME.access$getApi(MME.this);
            Map<String, String> map = this.f8604310431;
            int iM44004350435 = ((m44004350435() + m438043504350435()) * m44004350435()) % m44104350435();
            m439043504350435();
            this.f85043104310431 = 1;
            Object objU = ψψψψψψξ.u(r3, map, (String) null, this, 2, (Object) null);
            int iM44004350436 = m44004350435();
            int iM438043504350435 = (iM44004350436 * (m438043504350435() + iM44004350436)) % m44104350435();
            return objU == coroutine_suspended ? coroutine_suspended : objU;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400Ѐ04000400Ѐ, reason: contains not printable characters */
        public final Object m4420400040004000400(@Nullable Continuation<? super byte[]> continuation) {
            int iM44004350435 = ((m44004350435() + m438043504350435()) * m44004350435()) % m44104350435();
            m439043504350435();
            C0025 c0025Create = create(continuation);
            int iM44004350436 = m44004350435();
            int iM438043504350435 = (iM44004350436 * (m438043504350435() + iM44004350436)) % m44104350435();
            return c0025Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$authenticate$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0026 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ f.a f88040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎЎЎ040E, reason: contains not printable characters */
        public int f89040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎ040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ r f90040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040E040EЎЎ040E, reason: contains not printable characters */
        public final /* synthetic */ f.d f91040E040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0026(r rVar, f.d dVar, f.a aVar, Continuation<? super C0026> continuation) {
            super(1, continuation);
            this.f90040E040E040E = rVar;
            this.f91040E040E040E = dVar;
            this.f88040E040E040E040E = aVar;
        }

        /* JADX INFO: renamed from: е04350435ееее, reason: contains not printable characters */
        public static int m44304350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435еее, reason: contains not printable characters */
        public static int m44404350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435ееее, reason: contains not printable characters */
        public static int m4450435() {
            return 24;
        }

        /* JADX INFO: renamed from: еее0435еее, reason: contains not printable characters */
        public static int m4460435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MME.this.new C0026(this.f90040E040E040E, this.f91040E040E040E, this.f88040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m4450435() + m4460435()) * m4450435()) % m44404350435() != m44304350435()) {
                int iM4450435 = ((m4450435() + m4460435()) * m4450435()) % m44404350435();
                m44304350435();
            }
            return m447040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f89040E040E040E != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            r rVar = this.f90040E040E040E;
            int iM4450435 = ((m4450435() + m4460435()) * m4450435()) % m44404350435();
            m44304350435();
            f.d dVar = this.f91040E040E040E;
            int iM4450436 = ((m4450435() + m4460435()) * m4450435()) % m44404350435();
            m44304350435();
            r5.s(rVar, dVar, this.f88040E040E040E040E);
            return Unit.INSTANCE;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400ЀЀ0400Ѐ, reason: contains not printable characters */
        public final Object m447040004000400(@Nullable Continuation<? super Unit> continuation) {
            if (((m4450435() + m4460435()) * m4450435()) % m44404350435() != m44304350435()) {
                int iM4450435 = ((m4450435() + m4460435()) * m4450435()) % m44404350435();
                m44304350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθπθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$init$1", f = "MME.kt", i = {}, l = {Gestures.TYPE_LONG_PRESS}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0027 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б04310431043104310431б, reason: contains not printable characters */
        public int f9304310431043104310431;

        /* JADX INFO: renamed from: б04310431ббб0431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f94043104310431;

        /* JADX INFO: renamed from: б0431б0431бб0431, reason: contains not printable characters */
        public final /* synthetic */ String f95043104310431;

        /* JADX INFO: renamed from: б0431бббб0431, reason: contains not printable characters */
        public final /* synthetic */ MME f9604310431;

        /* JADX INFO: renamed from: бб0431ббб0431, reason: contains not printable characters */
        public final /* synthetic */ String f9704310431;

        /* JADX INFO: renamed from: ббб0431бб0431, reason: contains not printable characters */
        public final /* synthetic */ String f9804310431;

        /* JADX INFO: renamed from: бббббб0431, reason: contains not printable characters */
        public final /* synthetic */ Application f990431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0027(Application application, MME mme, String str, byte[] bArr, String str2, String str3, Continuation<? super C0027> continuation) {
            super(1, continuation);
            this.f990431 = application;
            this.f9604310431 = mme;
            this.f9704310431 = str;
            this.f94043104310431 = bArr;
            this.f9804310431 = str2;
            this.f95043104310431 = str3;
        }

        /* JADX INFO: renamed from: Ѷ047604760476ѶѶѶ, reason: contains not printable characters */
        public static int m448047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶѶ, reason: contains not printable characters */
        public static int m44904760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476ѶѶѶ, reason: contains not printable characters */
        public static int m45004760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476ѶѶѶ, reason: contains not printable characters */
        public static int m4510476() {
            return 74;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0027 c0027 = new C0027(this.f990431, this.f9604310431, this.f9704310431, this.f94043104310431, this.f9804310431, this.f95043104310431, continuation);
            int iM4510476 = ((m4510476() + m45004760476()) * m4510476()) % m448047604760476();
            m44904760476();
            int iM4510477 = m4510476();
            int iM45004760476 = (iM4510477 * (m45004760476() + iM4510477)) % m448047604760476();
            return c0027;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m4510476() + m45004760476()) * m4510476()) % m448047604760476() != m44904760476()) {
                int iM4510476 = ((m4510476() + m45004760476()) * m4510476()) % m448047604760476();
                m44904760476();
            }
            return m452040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9304310431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.SUCCESS;
            }
            ResultKt.throwOnFailure(obj);
            int iM4510476 = m4510476();
            int iM45004760476 = (iM4510476 * (m45004760476() + iM4510476)) % m448047604760476();
            rrdmyaixwdidvtq.p0.h(this.f990431);
            ψψψψψψξ r3 = MME.access$getApi(this.f9604310431);
            String str = this.f9704310431;
            int iM4510477 = ((m4510476() + m45004760476()) * m4510476()) % m448047604760476();
            m44904760476();
            byte[] bArr = this.f94043104310431;
            String str2 = this.f9804310431;
            String str3 = this.f95043104310431;
            this.f9304310431043104310431 = 1;
            return r3.c(str, bArr, str2, str3, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400ЀЀЀ0400, reason: contains not printable characters */
        public final Object m452040004000400(@Nullable Continuation<? super String> continuation) {
            int iM4510476 = ((m4510476() + m45004760476()) * m4510476()) % m448047604760476();
            m44904760476();
            C0027 c0027Create = create(continuation);
            int iM4510477 = m4510476();
            int iM45004760476 = (iM4510477 * (m45004760476() + iM4510477)) % m448047604760476();
            return c0027Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθππθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getLocalModelScoringState$1", f = "MME.kt", i = {}, l = {811}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0028 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: бб04310431б0431б, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f101043104310431;

        /* JADX INFO: renamed from: ббб0431б0431б, reason: contains not printable characters */
        public int f10204310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0028(MMEConstants.MLEventType mLEventType, Continuation<? super C0028> continuation) {
            super(1, continuation);
            this.f101043104310431 = mLEventType;
        }

        /* JADX INFO: renamed from: е04350435ее04350435, reason: contains not printable characters */
        public static int m4530435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435е0435е04350435, reason: contains not printable characters */
        public static int m4540435043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435ее04350435, reason: contains not printable characters */
        public static int m455043504350435() {
            return 67;
        }

        /* JADX INFO: renamed from: еее0435е04350435, reason: contains not printable characters */
        public static int m456043504350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            if (((m455043504350435() + m456043504350435()) * m455043504350435()) % m4540435043504350435() != m4530435043504350435()) {
                int iM455043504350435 = ((m455043504350435() + m456043504350435()) * m455043504350435()) % m4540435043504350435();
                m4530435043504350435();
            }
            return MME.this.new C0028(this.f101043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM45704000400040004000400 = m45704000400040004000400((Continuation) obj);
            int iM455043504350435 = m455043504350435() + m456043504350435();
            int iM455043504350436 = ((m455043504350435() + m456043504350435()) * m455043504350435()) % m4540435043504350435();
            m4530435043504350435();
            int iM455043504350437 = (iM455043504350435 * m455043504350435()) % m4540435043504350435();
            m4530435043504350435();
            return objM45704000400040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10204310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            MMEConstants.MLEventType mLEventType = this.f101043104310431;
            this.f10204310431 = 1;
            int iM455043504350435 = ((m455043504350435() + m456043504350435()) * m455043504350435()) % m4540435043504350435();
            m4530435043504350435();
            Object objT = r5.t(mLEventType, this);
            int iM455043504350436 = ((m455043504350435() + m456043504350435()) * m455043504350435()) % m4540435043504350435();
            m4530435043504350435();
            return objT == coroutine_suspended ? coroutine_suspended : objT;
        }

        @Nullable
        /* JADX INFO: renamed from: Ѐ04000400040004000400Ѐ, reason: contains not printable characters */
        public final Object m45704000400040004000400(@Nullable Continuation<? super MLScoringLog> continuation) {
            C0028 c0028Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM455043504350435 = m455043504350435();
            int iM456043504350435 = (iM455043504350435 * (m456043504350435() + iM455043504350435)) % m4540435043504350435();
            return c0028Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θθππππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/MMENetworking;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0029 extends Lambda implements Function0<MMENetworking> {

        /* JADX INFO: renamed from: б0431б04310431б0431, reason: contains not printable characters */
        public static final C0029 f1030431043104310431;

        static {
            C0029 c0029 = new C0029();
            int iM46104760476 = ((m46104760476() + m460047604760476()) * m46104760476()) % m4580476047604760476();
            m459047604760476();
            f1030431043104310431 = c0029;
            int iM46104760477 = m46104760476();
            int iM460047604760476 = (iM46104760477 * (m460047604760476() + iM46104760477)) % m4580476047604760476();
        }

        public C0029() {
            super(0);
        }

        /* JADX INFO: renamed from: Ѷ047604760476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m4580476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476Ѷ0476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m459047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ04760476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m460047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶ0476Ѷ0476Ѷ, reason: contains not printable characters */
        public static int m46104760476() {
            return 21;
        }

        @NotNull
        /* JADX INFO: renamed from: Ѐ040004000400ЀЀ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final MMENetworking invoke() {
            n0 n0VarA = n0.u.a();
            int iM46104760476 = (m46104760476() + m460047604760476()) * m46104760476();
            int iM46104760477 = ((m46104760476() + m460047604760476()) * m46104760476()) % m4580476047604760476();
            m459047604760476();
            int iM4580476047604760476 = iM46104760476 % m4580476047604760476();
            m459047604760476();
            return n0VarA.j();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxDestroyItem$1", f = "MME.kt", i = {}, l = {948}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0030 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б0431б0431043104310431, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f10504310431043104310431;

        /* JADX INFO: renamed from: бб0431б043104310431, reason: contains not printable characters */
        public int f1060431043104310431;

        /* JADX INFO: renamed from: ббб0431043104310431, reason: contains not printable characters */
        public final /* synthetic */ String f1070431043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0030(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0030> continuation) {
            super(1, continuation);
            this.f1070431043104310431 = str;
            this.f10504310431043104310431 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶѶ0476, reason: contains not printable characters */
        public static int m463047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶ0476, reason: contains not printable characters */
        public static int m46404760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶѶ0476, reason: contains not printable characters */
        public static int m46504760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶѶѶ0476, reason: contains not printable characters */
        public static int m4660476() {
            return 8;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0030 c0030 = MME.this.new C0030(this.f1070431043104310431, this.f10504310431043104310431, continuation);
            int iM4660476 = m4660476();
            int iM46504760476 = (iM4660476 * (m46504760476() + iM4660476)) % m463047604760476();
            int iM4660477 = ((m4660476() + m46504760476()) * m4660476()) % m463047604760476();
            m46404760476();
            return c0030;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM4660476 = m4660476();
            int iM46504760476 = (iM4660476 * (m46504760476() + iM4660476)) % m463047604760476();
            Object objM467040004000400 = m467040004000400((Continuation) obj);
            int iM4660477 = ((m4660476() + m46504760476()) * m4660476()) % m463047604760476();
            m46404760476();
            return objM467040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1060431043104310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r6 = MME.access$getApi(MME.this);
                String str = this.f1070431043104310431;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f10504310431043104310431;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f1060431043104310431 = 1;
                return r6.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return MMEConstants.SUCCESS;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            if (((m4660476() + m46504760476()) * m4660476()) % m463047604760476() == m46404760476()) {
                throw illegalStateException;
            }
            int iM4660476 = ((m4660476() + m46504760476()) * m4660476()) % m463047604760476();
            m46404760476();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400Ѐ0400Ѐ0400, reason: contains not printable characters */
        public final Object m467040004000400(@Nullable Continuation<? super String> continuation) {
            int iM4660476 = m4660476();
            if ((iM4660476 * (m46504760476() + iM4660476)) % m463047604760476() != 0) {
                int iM4660477 = ((m4660476() + m46504760476()) * m4660476()) % m463047604760476();
                m46404760476();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateListRequestPayload$1", f = "MME.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0031 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б04310431бббб, reason: contains not printable characters */
        public int f10804310431;

        /* JADX INFO: renamed from: б0431б0431ббб, reason: contains not printable characters */
        public final /* synthetic */ List<String> f10904310431;

        /* JADX INFO: renamed from: бб04310431ббб, reason: contains not printable characters */
        public final /* synthetic */ String f11004310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0031(List<String> list, String str, Continuation<? super C0031> continuation) {
            super(1, continuation);
            this.f10904310431 = list;
            this.f11004310431 = str;
        }

        /* JADX INFO: renamed from: е04350435043504350435е, reason: contains not printable characters */
        public static int m46804350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ееее0435, reason: contains not printable characters */
        public static int m46904350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее0435043504350435е, reason: contains not printable characters */
        public static int m4700435043504350435() {
            return 90;
        }

        /* JADX INFO: renamed from: ееееее0435, reason: contains not printable characters */
        public static int m4710435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0031 c0031 = MME.this.new C0031(this.f10904310431, this.f11004310431, continuation);
            int iM4700435043504350435 = ((m4700435043504350435() + m4710435()) * m4700435043504350435()) % m46904350435();
            m46804350435043504350435();
            return c0031;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM4700435043504350435 = m4700435043504350435();
            int iM4710435 = (iM4700435043504350435 * (m4710435() + iM4700435043504350435)) % m46904350435();
            int iM4700435043504350436 = m4700435043504350435();
            int iM4710436 = (iM4700435043504350436 * (m4710435() + iM4700435043504350436)) % m46904350435();
            return m472040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f10804310431;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r5 = MME.access$getApi(MME.this);
                List<String> list = this.f10904310431;
                String str = this.f11004310431;
                this.f10804310431 = 1;
                Object objY = r5.y(list, str, this);
                return objY == coroutine_suspended ? coroutine_suspended : objY;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM4700435043504350435 = m4700435043504350435();
                int iM4710435 = (iM4700435043504350435 * (m4710435() + iM4700435043504350435)) % m46904350435();
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM4700435043504350436 = ((m4700435043504350435() + m4710435()) * m4700435043504350435()) % m46904350435();
            m46804350435043504350435();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400Ѐ04000400Ѐ, reason: contains not printable characters */
        public final Object m472040004000400(@Nullable Continuation<? super byte[]> continuation) {
            C0031 c0031Create = create(continuation);
            int iM4700435043504350435 = m4700435043504350435() + m4710435();
            int iM4700435043504350436 = m4700435043504350435();
            int iM4700435043504350437 = ((m4700435043504350435() + m4710435()) * m4700435043504350435()) % m46904350435();
            m46804350435043504350435();
            int iM46904350435 = (iM4700435043504350435 * iM4700435043504350436) % m46904350435();
            m46804350435043504350435();
            return c0031Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/api/ApiCore;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0032 extends Lambda implements Function0<ψψψψψψξ> {

        /* JADX INFO: renamed from: ЎЎ040EЎЎЎ040E, reason: contains not printable characters */
        public static final C0032 f112040E040E;

        static {
            C0032 c0032 = new C0032();
            int iM4760442044204420442 = ((m4760442044204420442() + m47404420442044204420442()) * m4760442044204420442()) % m47504420442044204420442();
            m4730435();
            int iM4760442044204420443 = m4760442044204420442();
            int iM47404420442044204420442 = (iM4760442044204420443 * (m47404420442044204420442() + iM4760442044204420443)) % m47504420442044204420442();
            f112040E040E = c0032;
        }

        public C0032() {
            super(0);
        }

        /* JADX INFO: renamed from: е0435еееее, reason: contains not printable characters */
        public static int m4730435() {
            return 0;
        }

        /* JADX INFO: renamed from: т0442т0442044204420442, reason: contains not printable characters */
        public static int m47404420442044204420442() {
            return 1;
        }

        /* JADX INFO: renamed from: тт04420442044204420442, reason: contains not printable characters */
        public static int m47504420442044204420442() {
            return 2;
        }

        /* JADX INFO: renamed from: ттт0442044204420442, reason: contains not printable characters */
        public static int m4760442044204420442() {
            return 14;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            if (((m4760442044204420442() + m47404420442044204420442()) * m4760442044204420442()) % m47504420442044204420442() != m4730435()) {
                int iM4760442044204420442 = ((m4760442044204420442() + m47404420442044204420442()) * m4760442044204420442()) % m47504420442044204420442();
                m4730435();
            }
            return m47704000400();
        }

        @NotNull
        /* JADX INFO: renamed from: ЀЀ0400ЀЀ0400Ѐ, reason: contains not printable characters */
        public final ψψψψψψξ m47704000400() {
            n0 n0VarA = n0.u.a();
            int iM4760442044204420442 = ((m4760442044204420442() + m47404420442044204420442()) * m4760442044204420442()) % m47504420442044204420442();
            m4730435();
            ψψψψψψξ r2 = n0VarA.b();
            int iM4760442044204420443 = m4760442044204420442();
            int iM47404420442044204420442 = (iM4760442044204420443 * (m47404420442044204420442() + iM4760442044204420443)) % m47504420442044204420442();
            return r2;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$handlePayload$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0033 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: бб0431043104310431б, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1140431043104310431;

        /* JADX INFO: renamed from: ббб043104310431б, reason: contains not printable characters */
        public int f115043104310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0033(byte[] bArr, Continuation<? super C0033> continuation) {
            super(1, continuation);
            this.f1140431043104310431 = bArr;
        }

        /* JADX INFO: renamed from: ее04350435043504350435, reason: contains not printable characters */
        public static int m47804350435043504350435() {
            return 69;
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶѶѶ, reason: contains not printable characters */
        public static int m47904760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶѶ, reason: contains not printable characters */
        public static int m4800476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶѶѶ, reason: contains not printable characters */
        public static int m4810476() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0033 c0033 = MME.this.new C0033(this.f1140431043104310431, continuation);
            int iM47804350435043504350435 = m47804350435043504350435();
            if ((iM47804350435043504350435 * (m4800476() + iM47804350435043504350435)) % m4810476() != 0) {
                int iM47804350435043504350436 = m47804350435043504350435();
                int iM4800476 = (iM47804350435043504350436 * (m4800476() + iM47804350435043504350436)) % m4810476();
            }
            return c0033;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM47804350435043504350435 = ((m47804350435043504350435() + m4800476()) * m47804350435043504350435()) % m4810476();
            m47904760476();
            return m48204000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f115043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            int iM47804350435043504350435 = m47804350435043504350435();
            if ((iM47804350435043504350435 * (m4800476() + iM47804350435043504350435)) % m4810476() != 0) {
                int iM47804350435043504350436 = m47804350435043504350435();
                int iM4800476 = (iM47804350435043504350436 * (m4800476() + iM47804350435043504350436)) % m4810476();
            }
            return MME.access$getApi(mme).h(this.f1140431043104310431);
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ0400ЀЀЀ0400, reason: contains not printable characters */
        public final Object m48204000400(@Nullable Continuation<? super Map<String, Object>> continuation) {
            C0033 c0033Create = create(continuation);
            int iM47804350435043504350435 = m47804350435043504350435();
            int iM4800476 = (iM47804350435043504350435 * (m4800476() + iM47804350435043504350435)) % m4810476();
            Object objInvokeSuspend = c0033Create.invokeSuspend(Unit.INSTANCE);
            int iM47804350435043504350436 = ((m47804350435043504350435() + m4800476()) * m47804350435043504350435()) % m4810476();
            m47904760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθπθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getListVersion$1", f = "MME.kt", i = {}, l = {693}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0034 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: б04310431бб0431б, reason: contains not printable characters */
        public final /* synthetic */ String f116043104310431;

        /* JADX INFO: renamed from: б0431ббб0431б, reason: contains not printable characters */
        public int f11704310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0034(String str, Continuation<? super C0034> continuation) {
            super(1, continuation);
            this.f116043104310431 = str;
        }

        /* JADX INFO: renamed from: е0435043504350435е0435, reason: contains not printable characters */
        public static int m48304350435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435еее04350435, reason: contains not printable characters */
        public static int m484043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее043504350435е0435, reason: contains not printable characters */
        public static int m4850435043504350435() {
            return 77;
        }

        /* JADX INFO: renamed from: еееее04350435, reason: contains not printable characters */
        public static int m48604350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM4850435043504350435 = m4850435043504350435();
            int iM48604350435 = (iM4850435043504350435 * (m48604350435() + iM4850435043504350435)) % m484043504350435();
            return MME.this.new C0034(this.f116043104310431, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM4870400040004000400 = m4870400040004000400((Continuation) obj);
            int iM4850435043504350435 = ((m4850435043504350435() + m48604350435()) * m4850435043504350435()) % m484043504350435();
            int iM4850435043504350436 = m4850435043504350435();
            int iM48604350435 = (iM4850435043504350436 * (m48604350435() + iM4850435043504350436)) % m484043504350435();
            m48304350435043504350435();
            return objM4870400040004000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM4850435043504350435 = m4850435043504350435();
            int iM48604350435 = (iM4850435043504350435 * (m48604350435() + iM4850435043504350435)) % m484043504350435();
            int i = this.f11704310431;
            if (i == 0) {
                int iM4850435043504350436 = ((m4850435043504350435() + m48604350435()) * m4850435043504350435()) % m484043504350435();
                m48304350435043504350435();
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r5 = MME.access$getApi(MME.this);
                String str = this.f116043104310431;
                this.f11704310431 = 1;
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
        public final Object m4870400040004000400(@Nullable Continuation<? super String> continuation) {
            int iM4850435043504350435 = m4850435043504350435();
            int iM48604350435 = (iM4850435043504350435 * (m48604350435() + iM4850435043504350435)) % m484043504350435();
            C0034 c0034Create = create(continuation);
            int iM4850435043504350436 = m4850435043504350435();
            int iM48604350436 = (iM4850435043504350436 * (m48604350435() + iM4850435043504350436)) % m484043504350435();
            return c0034Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doUnRegister$1", f = "MME.kt", i = {1}, l = {773, 777}, m = "invokeSuspend", n = {"payload"}, s = {"L$0"})
    public static final class C0035 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040EЎЎ040E040E, reason: contains not printable characters */
        public Object f119040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040EЎ040E040E, reason: contains not printable characters */
        public int f121040E040E040E;

        /* JADX INFO: renamed from: com.inmobile.MME$θπθππθθ$θθπππθθ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C0036 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: ЎЎ040E040EЎ040E040E, reason: contains not printable characters */
            public static final C0036 f122040E040E040E040E;

            static {
                C0036 c0036 = new C0036();
                int iM49504350435 = m49504350435();
                int iM49604350435 = (iM49504350435 * (m49604350435() + iM49504350435)) % m494043504350435();
                f122040E040E040E040E = c0036;
            }

            public C0036() {
                super(0);
            }

            /* JADX INFO: renamed from: е04350435ее0435е, reason: contains not printable characters */
            public static int m493043504350435() {
                return 0;
            }

            /* JADX INFO: renamed from: е0435е0435е0435е, reason: contains not printable characters */
            public static int m494043504350435() {
                return 2;
            }

            /* JADX INFO: renamed from: ее0435ее0435е, reason: contains not printable characters */
            public static int m49504350435() {
                return 15;
            }

            /* JADX INFO: renamed from: еее0435е0435е, reason: contains not printable characters */
            public static int m49604350435() {
                return 1;
            }

            @NotNull
            /* JADX INFO: renamed from: ЀЀ04000400Ѐ0400Ѐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final String invoke() {
                int iM49504350435 = ((m49504350435() + m49604350435()) * m49504350435()) % m494043504350435();
                m493043504350435();
                int iM49504350436 = ((m49504350435() + m49604350435()) * m49504350435()) % m494043504350435();
                m493043504350435();
                return "Unregistration with the server failed. Cleanup will proceed anyway.";
            }
        }

        public C0035(Continuation<? super C0035> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: е0435043504350435ее, reason: contains not printable characters */
        public static int m4880435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435еее0435е, reason: contains not printable characters */
        public static int m48904350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее043504350435ее, reason: contains not printable characters */
        public static int m490043504350435() {
            return 10;
        }

        /* JADX INFO: renamed from: еееее0435е, reason: contains not printable characters */
        public static int m4910435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM490043504350435 = m490043504350435();
            int iM4910435 = (iM490043504350435 * (m4910435() + iM490043504350435)) % m48904350435();
            int iM490043504350436 = m490043504350435();
            int iM4910436 = (iM490043504350436 * (m4910435() + iM490043504350436)) % m48904350435();
            return MME.this.new C0035(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0099 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f121040E040E040E;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MME mme = MME.this;
                    Result.Companion companion = Result.Companion;
                    ψψψψψψξ r6 = MME.access$getApi(mme);
                    this.f121040E040E040E = 1;
                    obj = r6.o(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    int iM490043504350435 = ((m490043504350435() + m4910435()) * m490043504350435()) % m48904350435();
                    m4880435043504350435();
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = this.f119040E040E040E040E;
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
                w0.f(s0.a, th2, C0036.f122040E040E040E040E);
            }
            ψψψψψψξ r1 = MME.access$getApi(MME.this);
            this.f119040E040E040E040E = obj2;
            this.f121040E040E040E = 2;
            Object objA = r1.a(this);
            int iM490043504350436 = ((m490043504350435() + m4910435()) * m490043504350435()) % m48904350435();
            m4880435043504350435();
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
            int iM490043504350435 = m490043504350435();
            if ((iM490043504350435 * (m4910435() + iM490043504350435)) % m48904350435() != 0) {
                int iM490043504350436 = m490043504350435();
                int iM4910435 = (iM490043504350436 * (m4910435() + iM490043504350436)) % m48904350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπθπππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isRegistered$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0037 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: б04310431б0431б0431, reason: contains not printable characters */
        public int f1230431043104310431;

        public C0037(Continuation<? super C0037> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ѷ04760476ѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m498047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m49904760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476ѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m50004760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶѶ0476Ѷ, reason: contains not printable characters */
        public static int m5010476() {
            return 37;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM5010476 = m5010476();
            int iM50004760476 = (iM5010476 * (m50004760476() + iM5010476)) % m498047604760476();
            return MME.this.new C0037(continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m5010476() + m50004760476()) * m5010476()) % m498047604760476() != m49904760476()) {
                int iM5010476 = ((m5010476() + m50004760476()) * m5010476()) % m498047604760476();
                m49904760476();
            }
            return m502040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1230431043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MME mme = MME.this;
            try {
                Result.Companion companion = Result.Companion;
                int iM5010476 = ((m5010476() + m50004760476()) * m5010476()) % m498047604760476();
                m49904760476();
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
            int iM5010477 = m5010476();
            int iM50004760476 = (iM5010477 * (m50004760476() + iM5010477)) % m498047604760476();
            aVar.h("An error occurred when attempting to determine whether registration occurred. Precedent and documentation for the MME demand that we return `false` in this case, even if that is inaccurate.", new Object[0]);
            aVar.d(th2);
            return Boxing.boxBoolean(false);
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀ04000400ЀЀ0400, reason: contains not printable characters */
        public final Object m502040004000400(@Nullable Continuation<? super Boolean> continuation) {
            int iM5010476 = m5010476();
            int iM50004760476 = (iM5010476 * (m50004760476() + iM5010476)) % m498047604760476();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM5010477 = ((m5010476() + m50004760476()) * m5010476()) % m498047604760476();
            m49904760476();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$whiteBoxUpdateItem$1", f = "MME.kt", i = {}, l = {903}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0038 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ч042704270427ЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f125042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427ЧЧЧ, reason: contains not printable characters */
        public final /* synthetic */ String f12704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427ЧЧЧ, reason: contains not printable characters */
        public int f1280427;

        /* JADX INFO: renamed from: ЧЧЧЧ0427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1290427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0038(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0038> continuation) {
            super(1, continuation);
            this.f12704270427 = str;
            this.f125042704270427 = bArr;
            this.f1290427 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ0476Ѷ0476, reason: contains not printable characters */
        public static int m5030476047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ0476Ѷ0476, reason: contains not printable characters */
        public static int m504047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ0476Ѷ0476, reason: contains not printable characters */
        public static int m505047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ0476Ѷ0476, reason: contains not printable characters */
        public static int m50604760476() {
            return 66;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM50604760476 = m50604760476();
            int iM504047604760476 = (iM50604760476 * (m504047604760476() + iM50604760476)) % m505047604760476();
            C0038 c0038 = MME.this.new C0038(this.f12704270427, this.f125042704270427, this.f1290427, continuation);
            int iM50604760477 = m50604760476();
            int iM504047604760477 = (iM50604760477 * (m504047604760476() + iM50604760477)) % m505047604760476();
            return c0038;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM50604760476 = ((m50604760476() + m504047604760476()) * m50604760476()) % m505047604760476();
            m5030476047604760476();
            return m507040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1280427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r7 = MME.access$getApi(MME.this);
            String str = this.f12704270427;
            byte[] bArr = this.f125042704270427;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f1290427;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f1280427 = 1;
            if (r7.O(str, bArr, whiteboxPolicyArr2, this) != coroutine_suspended) {
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            int iM50604760476 = m50604760476();
            if ((iM50604760476 * (m504047604760476() + iM50604760476)) % m505047604760476() != 0) {
                int iM50604760477 = m50604760476();
                int iM504047604760476 = (iM50604760477 * (m504047604760476() + iM50604760477)) % m505047604760476();
            }
            return coroutine_suspended;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ04000400Ѐ0400, reason: contains not printable characters */
        public final Object m507040004000400(@Nullable Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateRegistrationPayload$2", f = "MME.kt", i = {}, l = {Defaults.RESPONSE_BODY_LIMIT}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0039 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б0431б04310431бб, reason: contains not printable characters */
        public final /* synthetic */ String f131043104310431;

        /* JADX INFO: renamed from: бб0431б0431бб, reason: contains not printable characters */
        public int f13204310431;

        /* JADX INFO: renamed from: ббб04310431бб, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f13304310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0039(Map<String, String> map, String str, Continuation<? super C0039> continuation) {
            super(1, continuation);
            this.f13304310431 = map;
            this.f131043104310431 = str;
        }

        /* JADX INFO: renamed from: е043504350435ее0435, reason: contains not printable characters */
        public static int m5080435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее0435е0435, reason: contains not printable characters */
        public static int m509043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435ее0435, reason: contains not printable characters */
        public static int m510043504350435() {
            return 76;
        }

        /* JADX INFO: renamed from: ееее0435е0435, reason: contains not printable characters */
        public static int m51104350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0039 c0039 = MME.this.new C0039(this.f13304310431, this.f131043104310431, continuation);
            int iM510043504350435 = ((m510043504350435() + m51104350435()) * m510043504350435()) % m509043504350435();
            m5080435043504350435();
            int iM510043504350436 = m510043504350435();
            int iM51104350435 = (iM510043504350436 * (m51104350435() + iM510043504350436)) % m509043504350435();
            return c0039;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM510043504350435 = m510043504350435();
            int iM51104350435 = (iM510043504350435 * (m51104350435() + iM510043504350435)) % m509043504350435();
            return m512040004000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM510043504350435 = ((m510043504350435() + m51104350435()) * m510043504350435()) % m509043504350435();
            m5080435043504350435();
            int i = this.f13204310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MME.access$getApi(MME.this);
            Map<String, String> map = this.f13304310431;
            String str = this.f131043104310431;
            this.f13204310431 = 1;
            Object objD = r5.d(map, str, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ040004000400Ѐ, reason: contains not printable characters */
        public final Object m512040004000400(@Nullable Continuation<? super byte[]> continuation) {
            C0039 c0039Create = create(continuation);
            if (((m510043504350435() + m51104350435()) * m510043504350435()) % m509043504350435() != m5080435043504350435()) {
                int iM510043504350435 = m510043504350435();
                int iM51104350435 = (iM510043504350435 * (m51104350435() + iM510043504350435)) % m509043504350435();
            }
            return c0039Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθπθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$doGenerateLogPayload$1", f = "MME.kt", i = {}, l = {580}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMME.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MME.kt\ncom/inmobile/MME$doGenerateLogPayload$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1155:1\n1603#2,9:1156\n1855#2:1165\n1856#2:1167\n1612#2:1168\n1#3:1166\n*S KotlinDebug\n*F\n+ 1 MME.kt\ncom/inmobile/MME$doGenerateLogPayload$1\n*L\n570#1:1156,9\n570#1:1165\n570#1:1167\n570#1:1168\n570#1:1166\n*E\n"})
    public static final class C0040 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f134040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ List<String> f135040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎ040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ String f136040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ boolean f137040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040E040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f138040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎ040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f139040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040E040EЎ040E, reason: contains not printable characters */
        public final /* synthetic */ MME f140040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎ040EЎ040E, reason: contains not printable characters */
        public int f141040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0040(boolean z, Map<String, String> map, List<String> list, MME mme, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0040> continuation) {
            super(1, continuation);
            this.f137040E040E040E = z;
            this.f139040E040E040E = map;
            this.f135040E040E040E040E = list;
            this.f140040E040E040E = mme;
            this.f136040E040E040E040E = str;
            this.f138040E040E040E040E = map2;
            this.f134040E040E040E040E040E = mLEventType;
        }

        /* JADX INFO: renamed from: е043504350435еее, reason: contains not printable characters */
        public static int m513043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее0435ее, reason: contains not printable characters */
        public static int m51404350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435еее, reason: contains not printable characters */
        public static int m51504350435() {
            return 3;
        }

        /* JADX INFO: renamed from: ееее0435ее, reason: contains not printable characters */
        public static int m5160435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new C0040(this.f137040E040E040E, this.f139040E040E040E, this.f135040E040E040E040E, this.f140040E040E040E, this.f136040E040E040E040E, this.f138040E040E040E040E, this.f134040E040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM51504350435 = m51504350435();
            int iM5160435 = (iM51504350435 * (m5160435() + iM51504350435)) % m51404350435();
            Object objM51704000400 = m51704000400((Continuation) obj);
            int iM51504350436 = ((m51504350435() + m5160435()) * m51504350435()) % m51404350435();
            m513043504350435();
            return objM51704000400;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            List listEmptyList;
            Map<String, String> map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f141040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            if (this.f137040E040E040E && ((map = this.f139040E040E040E) == null || map.isEmpty())) {
                int iM51504350435 = ((m51504350435() + m5160435()) * m51504350435()) % m51404350435();
                m513043504350435();
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_CUSTOMLOG, "CustomLog parameter is null or empty");
            }
            List<String> list = this.f135040E040E040E040E;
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
            List<String> listEmptyList2 = this.f135040E040E040E040E;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            boolean zContains = listEmptyList2.contains(MMEConstants.AMD_LOG);
            if (!zContains && list2.isEmpty()) {
                List<String> listEmptyList3 = this.f135040E040E040E040E;
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt.emptyList();
                }
                if (!listEmptyList3.isEmpty()) {
                    List<String> listEmptyList4 = this.f135040E040E040E040E;
                    if (listEmptyList4 == null) {
                        listEmptyList4 = CollectionsKt.emptyList();
                    }
                    throw new InvalidParameterException(MMEConstants.SELECTED_LOGS_NOT_IN_SERVER_LOG_CONFIGURATION, "Selected logs are not in the server log config: " + listEmptyList4);
                }
            }
            ψψψψψψξ r3 = MME.access$getApi(this.f140040E040E040E);
            Map<String, String> map2 = this.f139040E040E040E;
            String str = this.f136040E040E040E040E;
            Map<MMEConstants.DISCLOSURES, Boolean> map3 = this.f138040E040E040E040E;
            MMEConstants.MLEventType mLEventType = this.f134040E040E040E040E040E;
            int iM51504350436 = ((m51504350435() + m5160435()) * m51504350435()) % m51404350435();
            m513043504350435();
            this.f141040E040E = 1;
            Object objD = r3.D(list2, zContains, map2, str, map3, mLEventType, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ0400Ѐ0400Ѐ, reason: contains not printable characters */
        public final Object m51704000400(@Nullable Continuation<? super byte[]> continuation) {
            int iM51504350435 = ((m51504350435() + m5160435()) * m51504350435()) % m51404350435();
            m513043504350435();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππθππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$isBiometricsEnrolled$1", f = "MME.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0041 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: бб04310431бб0431, reason: contains not printable characters */
        public int f143043104310431;

        public C0041(Continuation<? super C0041> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ0476ѶѶ, reason: contains not printable characters */
        public static int m518047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ0476ѶѶ, reason: contains not printable characters */
        public static int m51904760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ0476ѶѶ, reason: contains not printable characters */
        public static int m52004760476() {
            return 2;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ0476ѶѶ, reason: contains not printable characters */
        public static int m5210476() {
            return 99;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0041 c0041 = MME.this.new C0041(continuation);
            if (((m5210476() + m51904760476()) * m5210476()) % m52004760476() != m518047604760476()) {
                int iM5210476 = ((m5210476() + m51904760476()) * m5210476()) % m52004760476();
                m518047604760476();
            }
            return c0041;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM5210476 = m5210476();
            int iM51904760476 = (iM5210476 * (m51904760476() + iM5210476)) % m52004760476();
            return m52204000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM5210476 = m5210476();
            if ((iM5210476 * (m51904760476() + iM5210476)) % m52004760476() != 0) {
                int iM5210477 = ((m5210476() + m51904760476()) * m5210476()) % m52004760476();
                m518047604760476();
            }
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f143043104310431 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(MME.access$getApi(MME.this).E());
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀ0400ЀЀ0400, reason: contains not printable characters */
        public final Object m52204000400(@Nullable Continuation<? super Boolean> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπππθπθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$getMalwareDetectionState$1", f = "MME.kt", i = {}, l = {856}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0042 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: б043104310431б0431б, reason: contains not printable characters */
        public int f1440431043104310431;

        public C0042(Continuation<? super C0042> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: е043504350435е04350435, reason: contains not printable characters */
        public static int m52304350435043504350435() {
            return 1;
        }

        /* JADX INFO: renamed from: е0435ее043504350435, reason: contains not printable characters */
        public static int m5240435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: ее04350435е04350435, reason: contains not printable characters */
        public static int m5250435043504350435() {
            return 9;
        }

        /* JADX INFO: renamed from: ееее043504350435, reason: contains not printable characters */
        public static int m526043504350435() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            C0042 c0042 = MME.this.new C0042(continuation);
            int iM5250435043504350435 = m5250435043504350435();
            int iM52304350435043504350435 = (iM5250435043504350435 * (m52304350435043504350435() + iM5250435043504350435)) % m526043504350435();
            int iM5250435043504350436 = m5250435043504350435();
            int iM52304350435043504350436 = (iM5250435043504350436 * (m52304350435043504350435() + iM5250435043504350436)) % m526043504350435();
            return c0042;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super MalwareLog> continuation = (Continuation) obj;
            int iM5250435043504350435 = m5250435043504350435();
            if ((iM5250435043504350435 * (m52304350435043504350435() + iM5250435043504350435)) % m526043504350435() != 0) {
                int iM5250435043504350436 = m5250435043504350435();
                int iM52304350435043504350435 = (iM5250435043504350436 * (m52304350435043504350435() + iM5250435043504350436)) % m526043504350435();
            }
            return m5270400(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1440431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM5250435043504350435 = m5250435043504350435();
                int iM52304350435043504350435 = (iM5250435043504350435 * (m52304350435043504350435() + iM5250435043504350435)) % m526043504350435();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            int iM5250435043504350436 = m5250435043504350435();
            int iM52304350435043504350436 = (iM5250435043504350436 * (m52304350435043504350435() + iM5250435043504350436)) % m526043504350435();
            ψψψψψψξ r4 = MME.access$getApi(MME.this);
            this.f1440431043104310431 = 1;
            Object objB = r4.b(this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀЀЀЀ0400, reason: contains not printable characters */
        public final Object m5270400(@Nullable Continuation<? super MalwareLog> continuation) {
            if (((m5250435043504350435() + m52304350435043504350435()) * m5250435043504350435()) % m526043504350435() != m5240435043504350435()) {
                int iM5250435043504350435 = ((m5250435043504350435() + m52304350435043504350435()) * m5250435043504350435()) % m526043504350435();
                m5240435043504350435();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θππππθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$generateCustomerResponsePayload$1", f = "MME.kt", i = {}, l = {1055}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0043 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ў040E040E040EЎ040E040E, reason: contains not printable characters */
        public int f146040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f147040E040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f148040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎ040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f149040E040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎ040E040E040E040E, reason: contains not printable characters */
        public final /* synthetic */ String f150040E040E040E040E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0043(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super C0043> continuation) {
            super(1, continuation);
            this.f148040E040E040E040E = inAuthenticateMessage;
            this.f149040E040E040E040E = str;
            this.f147040E040E040E040E040E = str2;
            this.f150040E040E040E040E = str3;
        }

        /* JADX INFO: renamed from: е043504350435е0435е, reason: contains not printable characters */
        public static int m5280435043504350435() {
            return 0;
        }

        /* JADX INFO: renamed from: е0435ее04350435е, reason: contains not printable characters */
        public static int m529043504350435() {
            return 2;
        }

        /* JADX INFO: renamed from: ее04350435е0435е, reason: contains not printable characters */
        public static int m530043504350435() {
            return 41;
        }

        /* JADX INFO: renamed from: ееее04350435е, reason: contains not printable characters */
        public static int m53104350435() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MME.this.new C0043(this.f148040E040E040E040E, this.f149040E040E040E040E, this.f147040E040E040E040E040E, this.f150040E040E040E040E, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM530043504350435 = ((m530043504350435() + m53104350435()) * m530043504350435()) % m529043504350435();
            int iM530043504350436 = ((m530043504350435() + m53104350435()) * m530043504350435()) % m529043504350435();
            m5280435043504350435();
            m5280435043504350435();
            return m53204000400((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f146040E040E040E040E040E;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r3 = MME.access$getApi(MME.this);
            InAuthenticateMessage inAuthenticateMessage = this.f148040E040E040E040E;
            String str = this.f149040E040E040E040E;
            String str2 = this.f147040E040E040E040E040E;
            String str3 = this.f150040E040E040E040E;
            if (((m530043504350435() + m53104350435()) * m530043504350435()) % m529043504350435() != m5280435043504350435()) {
                int iM530043504350435 = ((m530043504350435() + m53104350435()) * m530043504350435()) % m529043504350435();
                m5280435043504350435();
            }
            this.f146040E040E040E040E040E = 1;
            Object objH = r3.H(inAuthenticateMessage, str, str2, str3, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀЀ04000400Ѐ, reason: contains not printable characters */
        public final Object m53204000400(@Nullable Continuation<? super byte[]> continuation) {
            C0043 c0043Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM530043504350435 = ((m530043504350435() + m53104350435()) * m530043504350435()) % m529043504350435();
            m5280435043504350435();
            int iM530043504350436 = m530043504350435();
            int iM53104350435 = (iM530043504350436 * (m53104350435() + iM530043504350436)) % m529043504350435();
            return c0043Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MME$θπππππθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MME$upgrade$1", f = "MME.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0044 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: б0431043104310431б0431, reason: contains not printable characters */
        public final /* synthetic */ Application f15204310431043104310431;

        /* JADX INFO: renamed from: б04310431бб04310431, reason: contains not printable characters */
        public final /* synthetic */ String f1530431043104310431;

        /* JADX INFO: renamed from: б0431ббб04310431, reason: contains not printable characters */
        public final /* synthetic */ byte[] f154043104310431;

        /* JADX INFO: renamed from: бб043104310431б0431, reason: contains not printable characters */
        public int f1550431043104310431;

        /* JADX INFO: renamed from: бб0431бб04310431, reason: contains not printable characters */
        public final /* synthetic */ MME f156043104310431;

        /* JADX INFO: renamed from: ббб0431б04310431, reason: contains not printable characters */
        public final /* synthetic */ String f157043104310431;

        /* JADX INFO: renamed from: ббббб04310431, reason: contains not printable characters */
        public final /* synthetic */ String f15804310431;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0044(Application application, String str, byte[] bArr, MME mme, String str2, String str3, Continuation<? super C0044> continuation) {
            super(1, continuation);
            this.f15204310431043104310431 = application;
            this.f15804310431 = str;
            this.f154043104310431 = bArr;
            this.f156043104310431 = mme;
            this.f1530431043104310431 = str2;
            this.f157043104310431 = str3;
        }

        /* JADX INFO: renamed from: Ѷ04760476Ѷ04760476Ѷ, reason: contains not printable characters */
        public static int m5330476047604760476() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѷ0476ѶѶ04760476Ѷ, reason: contains not printable characters */
        public static int m534047604760476() {
            return 0;
        }

        /* JADX INFO: renamed from: ѶѶ0476Ѷ04760476Ѷ, reason: contains not printable characters */
        public static int m535047604760476() {
            return 1;
        }

        /* JADX INFO: renamed from: ѶѶѶѶ04760476Ѷ, reason: contains not printable characters */
        public static int m53604760476() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM53604760476 = m53604760476();
            int iM535047604760476 = (iM53604760476 * (m535047604760476() + iM53604760476)) % m5330476047604760476();
            C0044 c0044 = new C0044(this.f15204310431043104310431, this.f15804310431, this.f154043104310431, this.f156043104310431, this.f1530431043104310431, this.f157043104310431, continuation);
            int iM53604760477 = ((m53604760476() + m535047604760476()) * m53604760476()) % m5330476047604760476();
            m534047604760476();
            return c0044;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1550431043104310431;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM53604760476 = ((m53604760476() + m535047604760476()) * m53604760476()) % m5330476047604760476();
                m534047604760476();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            rrdmyaixwdidvtq.p0.h(this.f15204310431043104310431);
            String str = this.f15804310431;
            if (str == null || StringsKt.isBlank(str)) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_ACCOUNTGUID, "AccountGUID is null or empty during initialize");
            }
            byte[] bArr = this.f154043104310431;
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVERKEYSMESSAGE, "ServerKeysMessage is null or empty during initialize");
            }
            int iM53604760477 = ((m53604760476() + m535047604760476()) * m53604760476()) % m5330476047604760476();
            m534047604760476();
            ψψψψψψξ r3 = MME.access$getApi(this.f156043104310431);
            String str2 = this.f15804310431;
            byte[] bArr2 = this.f154043104310431;
            String str3 = this.f1530431043104310431;
            String str4 = this.f157043104310431;
            this.f1550431043104310431 = 1;
            Object objP = r3.P(str2, bArr2, str3, str4, (String) null, this);
            return objP == coroutine_suspended ? coroutine_suspended : objP;
        }

        @Nullable
        /* JADX INFO: renamed from: ЀЀЀЀ0400Ѐ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable Continuation<? super byte[]> continuation) {
            C0044 c0044Create = create(continuation);
            if (((m53604760476() + m535047604760476()) * m53604760476()) % m5330476047604760476() != m534047604760476()) {
                int iM53604760476 = ((m53604760476() + m535047604760476()) * m53604760476()) % m5330476047604760476();
                m534047604760476();
            }
            return c0044Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Lazy<MME> lazy = LazyKt.lazy(new Function0<MME>() { // from class: com.inmobile.MME$Companion$instance$2
            static {
                int iM401044204420442 = m401044204420442();
                if ((iM401044204420442 * (m3990442044204420442() + iM401044204420442)) % m4000442044204420442() != 0) {
                    int iM401044204420443 = m401044204420442();
                    int iM3990442044204420442 = (iM401044204420443 * (m3990442044204420442() + iM401044204420443)) % m4000442044204420442();
                }
            }

            /* JADX INFO: renamed from: т04420442т044204420442, reason: contains not printable characters */
            public static int m39804420442044204420442() {
                return 0;
            }

            /* JADX INFO: renamed from: т0442тт044204420442, reason: contains not printable characters */
            public static int m3990442044204420442() {
                return 1;
            }

            /* JADX INFO: renamed from: тт0442т044204420442, reason: contains not printable characters */
            public static int m4000442044204420442() {
                return 2;
            }

            /* JADX INFO: renamed from: тттт044204420442, reason: contains not printable characters */
            public static int m401044204420442() {
                return 73;
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final MME m402invoke() {
                int iM401044204420442 = m401044204420442();
                int iM401044204420443 = ((m401044204420442() + m3990442044204420442()) * m401044204420442()) % m4000442044204420442();
                m39804420442044204420442();
                int iM3990442044204420442 = (iM401044204420442 * (m3990442044204420442() + iM401044204420442)) % m4000442044204420442();
                p0 p0Var = null;
                return new MME(p0Var, 1, p0Var);
            }
        });
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % m39404420442() != f540442044204420442) {
            f53044204420442 = 10;
            f540442044204420442 = 79;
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
        int iM3920442044204420442 = (m3920442044204420442() + f520442044204420442) * m3920442044204420442();
        int i = f55044204420442;
        if (iM3920442044204420442 % i != f540442044204420442) {
            f53044204420442 = 47;
            f540442044204420442 = 1;
            if ((47 * (f520442044204420442 + 47)) % i != 0) {
                f53044204420442 = 85;
                f540442044204420442 = 78;
            }
        }
        return api;
    }

    public static final /* synthetic */ Lazy access$getInstance$delegate$cp() {
        Lazy<MME> lazy = instance$delegate;
        if (((f53044204420442 + m39104420442044204420442()) * f53044204420442) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 78;
        }
        return lazy;
    }

    private final void doGenerateLogPayload(List<String> logSelectionList, Map<String, String> customLog, String transactionId, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, boolean validateCustomLog, MMEConstants.MLEventType eventType, InMobileByteArrayCallback callback) {
        int i = f53044204420442;
        if ((i * (f520442044204420442 + i)) % f55044204420442 != 0) {
            f53044204420442 = 91;
            f540442044204420442 = m3920442044204420442();
        }
        p0 p0Var = this.scope;
        C0040 c0040 = new C0040(validateCustomLog, customLog, logSelectionList, this, transactionId, disclosureMap, eventType, null);
        if (((f53044204420442 + m39104420442044204420442()) * f53044204420442) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 72;
            f540442044204420442 = 90;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6004", "MME:generateLogPayload:", callback, c0040);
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
        int i2 = f53044204420442;
        if (((f520442044204420442 + i2) * i2) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 65;
            int iM3920442044204420442 = m3920442044204420442();
            f540442044204420442 = iM3920442044204420442;
            int i3 = f53044204420442;
            if (((f520442044204420442 + i3) * i3) % f55044204420442 != iM3920442044204420442) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = 45;
            }
        }
        mme.doGenerateLogPayload(list, map, str, map2, z, mLEventType, inMobileByteArrayCallback);
    }

    private final void doGeneratePendingMessagesRequest(String uID, InMobileCallback<byte[]> callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        p0 p0Var = this.scope;
        C0022 c0022 = new C0022(uID, null);
        int i2 = f53044204420442;
        if (((f520442044204420442 + i2) * i2) % f55044204420442 != m393044204420442()) {
            f53044204420442 = 70;
            f540442044204420442 = 72;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4013", "MME:generatePendingMessagesRequest:", callback, c0022);
    }

    private final void doUnRegister(InMobileByteArrayCallback callback) {
        p0 p0Var = this.scope;
        int iM39104420442044204420442 = f53044204420442 + m39104420442044204420442();
        int i = f53044204420442;
        if ((iM39104420442044204420442 * i) % f55044204420442 != f540442044204420442) {
            if ((i * (f520442044204420442 + i)) % m39404420442() != 0) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = m3920442044204420442();
            }
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 45;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6010", "MME:unRegister:", callback, new C0035(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f53044204420442;
            if (((f520442044204420442 + i2) * i2) % f55044204420442 != f540442044204420442) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = m3920442044204420442();
                int i3 = f53044204420442;
                if ((i3 * (f520442044204420442 + i3)) % f55044204420442 != 0) {
                    f53044204420442 = 84;
                    f540442044204420442 = m3920442044204420442();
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
        int i3 = f53044204420442;
        if (((f520442044204420442 + i3) * i3) % f55044204420442 != m393044204420442()) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 37;
        }
        if (i2 != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        int i4 = f53044204420442;
        if (((f520442044204420442 + i4) * i4) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 7;
            f540442044204420442 = 60;
        }
        mme.generateLogPayload(list, map, str, map2, inMobileByteArrayCallback);
    }

    private final ψψψψψψξ getApi() {
        Lazy lazy = this.api;
        int i = f53044204420442;
        int i2 = ((f520442044204420442 + i) * i) % f55044204420442;
        int iM393044204420442 = m393044204420442();
        if (((f53044204420442 + m39104420442044204420442()) * f53044204420442) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 86;
            f540442044204420442 = 71;
        }
        if (i2 != iM393044204420442) {
            f53044204420442 = 8;
            f520442044204420442 = m3920442044204420442();
        }
        return (ψψψψψψξ) lazy.getValue();
    }

    @NotNull
    public static final MME getInstance() {
        Companion companion = INSTANCE;
        int i = f53044204420442;
        if ((i * (f520442044204420442 + i)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 8;
        }
        MME companion2 = companion.getInstance();
        int i2 = f53044204420442;
        if ((i2 * (f520442044204420442 + i2)) % f55044204420442 != 0) {
            f53044204420442 = 73;
            f540442044204420442 = m3920442044204420442();
        }
        return companion2;
    }

    /* JADX INFO: renamed from: т0442044204420442т0442, reason: contains not printable characters */
    public static int m39104420442044204420442() {
        return 1;
    }

    /* JADX INFO: renamed from: т0442т04420442т0442, reason: contains not printable characters */
    public static int m3920442044204420442() {
        return 29;
    }

    /* JADX INFO: renamed from: тт0442т0442т0442, reason: contains not printable characters */
    public static int m393044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: ттттт04420442, reason: contains not printable characters */
    public static int m39404420442() {
        return 2;
    }

    public final void authenticate(@NotNull Application application, @NotNull r activity, @NotNull f.d promptInfo, @NotNull f.a callback) throws InMobileException {
        Intrinsics.checkNotNullParameter(application, "application");
        int i = f53044204420442;
        int iM39104420442044204420442 = i * (m39104420442044204420442() + i);
        int i2 = f55044204420442;
        if (iM39104420442044204420442 % i2 != 0) {
            int i3 = f53044204420442;
            if (((f520442044204420442 + i3) * i3) % i2 != f540442044204420442) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = m3920442044204420442();
            }
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.g("6022", "MME:authenticate:", new C0026(activity, promptInfo, callback, null));
    }

    public final void generateCustomLogPayload(@Nullable Map<String, String> customLog, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m3920442044204420442() + m39104420442044204420442()) * m3920442044204420442()) % f55044204420442 != m393044204420442()) {
            int i = f53044204420442;
            if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = 19;
            }
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        doGenerateLogPayload$default(this, null, customLog, null, null, true, null, callback, 45, null);
    }

    public final void generateCustomerResponsePayload(@Nullable InAuthenticateMessage inAuthenticateMessage, @NotNull String response, @Nullable String eventId, @Nullable String priority, @NotNull InMobileCallback<byte[]> callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % m39404420442() != f540442044204420442) {
            f53044204420442 = 16;
            f540442044204420442 = 95;
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i2 = f53044204420442;
        if ((i2 * (m39104420442044204420442() + i2)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 45;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4006", "MME:generateCustomerResponsePayload:", callback, new C0043(inAuthenticateMessage, response, eventId, priority, null));
    }

    public final void generateDeltaRequestPayload(@Nullable List<String> requestSelectionList, @Nullable String toVersion, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f53044204420442;
        int i2 = f520442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 94;
        }
        if (i3 % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 53;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6007", "MME:generateDeltaRequestPayload:", callback, new C0019(requestSelectionList, toVersion, null));
    }

    public final void generateListRequestPayload(@Nullable List<String> requestSelectionList, @NotNull InMobileByteArrayCallback callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            int iM3920442044204420442 = m3920442044204420442();
            f53044204420442 = iM3920442044204420442;
            f540442044204420442 = 55;
            if (((iM3920442044204420442 + m39104420442044204420442()) * f53044204420442) % f55044204420442 != f540442044204420442) {
                f53044204420442 = 68;
                f540442044204420442 = m3920442044204420442();
            }
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        generateListRequestPayload(requestSelectionList, null, callback);
    }

    public final void generateLogPayload(@NotNull InMobileByteArrayCallback callback) {
        int i = f53044204420442;
        if ((i * (f520442044204420442 + i)) % f55044204420442 != 0) {
            f53044204420442 = 90;
            f540442044204420442 = 71;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f53044204420442;
        if ((i2 * (f520442044204420442 + i2)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        doGenerateLogPayload$default(this, null, null, null, null, false, null, callback, 63, null);
    }

    public final void generatePendingMessagesRequest(@NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % m39404420442() != f540442044204420442) {
            f53044204420442 = 84;
            f540442044204420442 = m3920442044204420442();
        }
        doGeneratePendingMessagesRequest(null, callback);
        int i2 = f53044204420442;
        if (((f520442044204420442 + i2) * i2) % m39404420442() != f540442044204420442) {
            f53044204420442 = 84;
            f540442044204420442 = m3920442044204420442();
        }
    }

    public final void generateRegistrationPayload(@NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
            if (((m3920442044204420442() + f520442044204420442) * m3920442044204420442()) % m39404420442() != f540442044204420442) {
                f53044204420442 = 39;
                f540442044204420442 = 93;
            }
        }
        generateRegistrationPayload(null, callback);
    }

    public final void generateUpdateDeviceTokenPayload(@Nullable String deviceToken, @NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        C0021 c0021 = new C0021(deviceToken, null);
        int i2 = f53044204420442;
        if ((i2 * (m39104420442044204420442() + i2)) % m39404420442() != 0) {
            f53044204420442 = 15;
            f540442044204420442 = 33;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "4013", "MME:generateUpdateDeviceTokenPayload:", callback, c0021);
    }

    @NotNull
    public final String getListVersion(@Nullable String listType) throws InMobileException {
        return (String) rrdmyaixwdidvtq.p0.g("6008", "MME:getListVersion:", new C0034(listType, null));
    }

    public final void getLocalModelScoringState(@NotNull MMEConstants.MLEventType eventType, @NotNull InMobileLocalModelLogCallback callback) {
        int iM3920442044204420442 = m3920442044204420442();
        if ((iM3920442044204420442 * (m39104420442044204420442() + iM3920442044204420442)) % m39404420442() != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        Intrinsics.checkNotNullParameter(eventType, AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        C0028 c0028 = new C0028(eventType, null);
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 56;
            f540442044204420442 = m3920442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6027", "MME:getLocalModelState:", callback, c0028);
    }

    public final void getMalwareDetectionState(@NotNull InMobileMalwareLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "6014", "MME:getMalwareDetectionState:", callback, new C0042(null));
        int i = f53044204420442;
        int i2 = f520442044204420442;
        int i3 = f55044204420442;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f540442044204420442) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = m3920442044204420442();
            }
            f53044204420442 = 92;
            f540442044204420442 = m3920442044204420442();
        }
    }

    @NotNull
    public final MMENetworking getNetworking() {
        return (MMENetworking) this.networking.getValue();
    }

    public final void getRootDetectionState(@NotNull InMobileRootLogCallback callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 81;
            f540442044204420442 = m3920442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        getRootDetectionState(false, callback);
    }

    public final void handlePayload(@Nullable byte[] opaqueObject, @NotNull InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 90;
            f540442044204420442 = m3920442044204420442();
        }
        C0033 c0033 = new C0033(opaqueObject, null);
        if (((m3920442044204420442() + f520442044204420442) * m3920442044204420442()) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 55;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6009", "MME:handlePayload:", callback, c0033);
    }

    public final void init(@Nullable Application application, @Nullable String accountGUID, @Nullable byte[] serverKeysMessage, @Nullable String applicationID, @NotNull InMobileStringCallback callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % m39404420442() != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f53044204420442;
        if ((i2 * (f520442044204420442 + i2)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 22;
        }
        init(application, accountGUID, serverKeysMessage, applicationID, null, callback);
    }

    public final boolean isBiometricsEnrolled() throws InMobileException {
        boolean zBooleanValue = ((Boolean) rrdmyaixwdidvtq.p0.g("1024", "MME:isBiometricsEnrolled:", new C0041(null))).booleanValue();
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
            int i2 = f53044204420442;
            if ((i2 * (f520442044204420442 + i2)) % f55044204420442 != 0) {
                f53044204420442 = 25;
                f540442044204420442 = m3920442044204420442();
            }
        }
        return zBooleanValue;
    }

    public final boolean isDeviceTokenUpdated(@Nullable String deviceToken) {
        C0023 c0023 = new C0023(deviceToken, null);
        int i = f53044204420442;
        int i2 = f520442044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f55044204420442 != 0) {
            f53044204420442 = 6;
            f540442044204420442 = m3920442044204420442();
        }
        if ((i3 * i) % m39404420442() != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        return ((Boolean) rrdmyaixwdidvtq.p0.g("4014", "MME:isDeviceTokenUpdated:", c0023)).booleanValue();
    }

    public final boolean isRegistered() {
        C0037 c0037 = new C0037(null);
        if (((m3920442044204420442() + m39104420442044204420442()) * m3920442044204420442()) % f55044204420442 != f540442044204420442) {
            int i = f53044204420442;
            if ((i * (f520442044204420442 + i)) % m39404420442() != 0) {
                f53044204420442 = 95;
                f540442044204420442 = 41;
            }
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 77;
        }
        return ((Boolean) rrdmyaixwdidvtq.p0.g("1003", "MME:isRegistered:", c0037)).booleanValue();
    }

    public final void unRegister(@Nullable Context context, @NotNull InMobileByteArrayCallback callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 65;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.h(context);
        int i2 = f53044204420442;
        if ((i2 * (f520442044204420442 + i2)) % f55044204420442 != 0) {
            f53044204420442 = 37;
            f540442044204420442 = m3920442044204420442();
        }
        doUnRegister(callback);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates and will be removed")
    public final void upgrade(@Nullable Application application, @Nullable String accountGUID, @Nullable byte[] serverKeysMessage, @Nullable String applicationID, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f53044204420442;
        int i2 = f520442044204420442 + i;
        int iM3920442044204420442 = m3920442044204420442();
        if ((iM3920442044204420442 * (f520442044204420442 + iM3920442044204420442)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        if ((i2 * i) % m39404420442() != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 8;
        }
        upgrade(application, accountGUID, serverKeysMessage, applicationID, null, callback);
    }

    @NotNull
    public final String whiteBoxCreateItem(@Nullable String name, @Nullable byte[] data, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(policies, "policies");
        C0018 c0018 = new C0018(name, data, policies, null);
        if (((f53044204420442 + m39104420442044204420442()) * f53044204420442) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 22;
            f540442044204420442 = 38;
            int iM3920442044204420442 = m3920442044204420442();
            if ((iM3920442044204420442 * (f520442044204420442 + iM3920442044204420442)) % f55044204420442 != 0) {
                f53044204420442 = 53;
                f540442044204420442 = 65;
            }
        }
        return (String) rrdmyaixwdidvtq.p0.g("6015", "MME:whiteBoxCreateItem:", c0018);
    }

    @NotNull
    public final String whiteBoxDestroyItem(@Nullable String name, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(policies, "policies");
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 91;
            f540442044204420442 = 11;
        }
        C0030 c0030 = new C0030(name, policies, null);
        int i2 = f53044204420442;
        if ((i2 * (f520442044204420442 + i2)) % f55044204420442 != 0) {
            f53044204420442 = 67;
            f540442044204420442 = 60;
        }
        return (String) rrdmyaixwdidvtq.p0.g("6018", "MME:whiteBoxDestroyItem:", c0030);
    }

    @NotNull
    public final byte[] whiteBoxReadItem(@Nullable String name, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        int i = f53044204420442;
        int i2 = f520442044204420442;
        int i3 = f55044204420442;
        if (((i + i2) * i) % i3 != f540442044204420442) {
            if ((i * (i2 + i)) % i3 != 0) {
                f53044204420442 = 67;
                f540442044204420442 = m3920442044204420442();
            }
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 45;
        }
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (byte[]) rrdmyaixwdidvtq.p0.g("6017", "MEManager:whiteBoxReadItem:", new C0024(name, policies, null));
    }

    @NotNull
    public final String whiteBoxUpdateItem(@Nullable String name, @Nullable byte[] data, @NotNull WhiteboxPolicy... policies) throws InMobileException {
        if (((m3920442044204420442() + f520442044204420442) * m3920442044204420442()) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 1;
            f540442044204420442 = m3920442044204420442();
            int iM3920442044204420442 = m3920442044204420442();
            if ((iM3920442044204420442 * (f520442044204420442 + iM3920442044204420442)) % m39404420442() != 0) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = m3920442044204420442();
            }
        }
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (String) rrdmyaixwdidvtq.p0.g("6016", "MME:whiteBoxUpdateItem:", new C0038(name, data, policies, null));
    }

    public MME(@NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.scope = p0Var;
        this.api = LazyKt.lazy(C0032.f112040E040E);
        this.networking = LazyKt.lazy(C0029.f1030431043104310431);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateCustomLogPayload$default(MME mme, Map map, Map map2, InMobileByteArrayCallback inMobileByteArrayCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            int i2 = f53044204420442;
            if (((f520442044204420442 + i2) * i2) % f55044204420442 != f540442044204420442) {
                f53044204420442 = 6;
                f540442044204420442 = m3920442044204420442();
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
        int i2 = f53044204420442;
        if (((f520442044204420442 + i2) * i2) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 54;
            f540442044204420442 = m3920442044204420442();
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
        int i = f53044204420442;
        int i2 = f520442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % m39404420442() != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 26;
        }
        if (i3 % f55044204420442 != f540442044204420442) {
            f53044204420442 = 70;
            f540442044204420442 = 90;
        }
    }

    public final void generateListRequestPayload(@Nullable List<String> requestSelectionList, @Nullable String version, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int iM39104420442044204420442 = f53044204420442 + m39104420442044204420442();
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        if ((iM39104420442044204420442 * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 6;
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6006", "MME:generateListRequestPayload:", callback, new C0031(requestSelectionList, version, null));
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f53044204420442;
        int i2 = f520442044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 95;
        }
        if ((i * i3) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 1;
        }
        doGenerateLogPayload$default(this, logSelectionList, null, null, null, false, null, callback, 62, null);
    }

    public final void generatePendingMessagesRequest(@NotNull String uID, @NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(uID, "uID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f53044204420442;
        int i2 = (f520442044204420442 + i) * i;
        if (((i + m39104420442044204420442()) * f53044204420442) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        if (i2 % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        doGeneratePendingMessagesRequest(uID, callback);
    }

    public final void generateRegistrationPayload(@Nullable Map<String, String> customLog, @NotNull InMobileByteArrayCallback callback) {
        String str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        if (customLog == null) {
            int i = f53044204420442;
            int i2 = f520442044204420442;
            int i3 = (i + i2) * i;
            int i4 = f55044204420442;
            if (i3 % i4 != f540442044204420442) {
                f53044204420442 = 15;
                f540442044204420442 = 7;
            }
            int i5 = f53044204420442;
            if (((i2 + i5) * i5) % i4 != f540442044204420442) {
                f53044204420442 = 63;
                f540442044204420442 = m3920442044204420442();
            }
            str = "MME:Overloads:generateRegistrationPayload:";
        } else {
            str = "MME:generateRegistrationPayload:";
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6002", str, callback, new C0025(customLog, null));
    }

    public final void getRootDetectionState(boolean detectHiddenBinaries, @NotNull InMobileRootLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        int iM3920442044204420442 = m3920442044204420442();
        if ((iM3920442044204420442 * (f520442044204420442 + iM3920442044204420442)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        C0020 c0020 = new C0020(detectHiddenBinaries, null);
        if (((f53044204420442 + m39104420442044204420442()) * f53044204420442) % m39404420442() != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6013", "MME:getRootDetectionState:", callback, c0020);
    }

    public final void init(@Nullable Application application, @Nullable String accountGUID, @Nullable byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @NotNull InMobileStringCallback callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrdmyaixwdidvtq.p0.i(this.scope, "6000", advertisingID == null ? "MME:Overloads:init:" : "MME:init:", callback, new C0027(application, this, accountGUID, serverKeysMessage, applicationID, advertisingID, null));
    }

    @Deprecated(message = "Prefer the overload providing Context", replaceWith = @ReplaceWith(expression = "unRegister(context, callback)", imports = {}))
    public final void unRegister(@NotNull InMobileByteArrayCallback callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doUnRegister(callback);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates and will be removed")
    public final void upgrade(@Nullable Application application, @Nullable String accountGUID, @Nullable byte[] serverKeysMessage, @Nullable String applicationID, @Nullable String advertisingID, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        String str = advertisingID == null ? "MME:Overloads:upgrade:" : "MME:upgrade:";
        int i = f53044204420442;
        int i2 = f520442044204420442;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        if (i3 % f55044204420442 != f540442044204420442) {
            f53044204420442 = 13;
            f540442044204420442 = m3920442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6001", str, callback, new C0044(application, accountGUID, serverKeysMessage, this, applicationID, advertisingID, null));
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
            int i2 = f53044204420442;
            if (((f520442044204420442 + i2) * i2) % f55044204420442 != m393044204420442()) {
                f53044204420442 = 28;
                f540442044204420442 = 4;
            }
            map2 = null;
        }
        if ((i & 4) != 0) {
            mLEventType = null;
        }
        if (((m3920442044204420442() + f520442044204420442) * m3920442044204420442()) % f55044204420442 != f540442044204420442) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        mme.generateCustomLogPayload(map, map2, mLEventType, inMobileByteArrayCallback);
    }

    public final void generateCustomLogPayload(@Nullable Map<String, String> customLog, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @Nullable MMEConstants.MLEventType eventType, @NotNull InMobileByteArrayCallback callback) {
        int i = f53044204420442;
        if (((f520442044204420442 + i) * i) % f55044204420442 != m393044204420442()) {
            f53044204420442 = 4;
            f540442044204420442 = m3920442044204420442();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGenerateLogPayload$default(this, null, customLog, null, disclosureMap, true, eventType, callback, 5, null);
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @Nullable String transactionID, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m3920442044204420442() + f520442044204420442) * m3920442044204420442()) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 25;
            int iM3920442044204420442 = m3920442044204420442();
            f540442044204420442 = iM3920442044204420442;
            int i = f53044204420442;
            if (((f520442044204420442 + i) * i) % f55044204420442 != iM3920442044204420442) {
                f53044204420442 = 73;
                f540442044204420442 = m3920442044204420442();
            }
        }
        doGenerateLogPayload$default(this, logSelectionList, null, transactionID, null, false, null, callback, 58, null);
    }

    public final void generateRegistrationPayload(@Nullable Map<String, String> customLog, @Nullable String deviceToken, @NotNull InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        p0 p0Var = this.scope;
        String str = (customLog == null || deviceToken == null) ? "MME:Overloads:generateRegistrationPayload:" : "MME:generateRegistrationPayload:";
        int i = f53044204420442;
        if ((i * (f520442044204420442 + i)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = 6;
        }
        C0039 c0039 = new C0039(customLog, deviceToken, null);
        int i2 = f53044204420442;
        if (((f520442044204420442 + i2) * i2) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 67;
            f540442044204420442 = m3920442044204420442();
        }
        rrdmyaixwdidvtq.p0.i(p0Var, "6002", str, callback, c0039);
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customLog, @Nullable String transactionID, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f53044204420442;
        if ((i * (f520442044204420442 + i)) % f55044204420442 != 0) {
            f53044204420442 = 33;
            f540442044204420442 = m3920442044204420442();
            int i2 = f53044204420442;
            if (((f520442044204420442 + i2) * i2) % f55044204420442 != m393044204420442()) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = 28;
            }
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, null, false, null, callback, 56, null);
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customLog, @Nullable String transactionID, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f53044204420442;
        if ((i * (f520442044204420442 + i)) % f55044204420442 != 0) {
            f53044204420442 = m3920442044204420442();
            f540442044204420442 = m3920442044204420442();
        }
        if (((m3920442044204420442() + f520442044204420442) * m3920442044204420442()) % f55044204420442 != f540442044204420442) {
            f53044204420442 = 54;
            f540442044204420442 = m3920442044204420442();
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, disclosureMap, false, null, callback, 48, null);
    }

    public final void generateLogPayload(@Nullable List<String> logSelectionList, @Nullable Map<String, String> customLog, @Nullable String transactionID, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, @Nullable MMEConstants.MLEventType eventType, @NotNull InMobileByteArrayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((f53044204420442 + m39104420442044204420442()) * f53044204420442) % f55044204420442 != m393044204420442()) {
            int i = f53044204420442;
            if (((f520442044204420442 + i) * i) % f55044204420442 != m393044204420442()) {
                f53044204420442 = m3920442044204420442();
                f540442044204420442 = 3;
            }
            f53044204420442 = 29;
            f540442044204420442 = 46;
        }
        doGenerateLogPayload$default(this, logSelectionList, customLog, transactionID, disclosureMap, false, eventType, callback, 16, null);
    }
}
