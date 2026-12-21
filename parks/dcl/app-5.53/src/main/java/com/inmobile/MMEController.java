package com.inmobile;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.inmobile.uba.Uba;
import com.inmobile.uba.UbaUrlNotSetException;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.EventKeys;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import rrdmyaixwdidvtq.αίαίίίί;
import rrdmyaixwdidvtq.ππππππζ;
import rrdmyaixwdidvtq.ψξψξξψψ;
import rrdmyaixwdidvtq.ψψψψξξψ;
import rrdmyaixwdidvtq.ψψψψψψξ;
import rrdmyaixwdidvtq.ϕΰΰΰϕϕΰ;
import rrdmyaixwdidvtq.ϕΰϕΰΰϕΰ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 a2\u00020\u0001:\u0001aB\u0011\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ2\u0010\u001f\u001a\u00020\u00162\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#H\u0002Jx\u0010&\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010'\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010!2\b\u0010)\u001a\u0004\u0018\u00010!2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010!2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020!2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010+0#H\u0002J`\u00100\u001a\u00020\u00162\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\n\b\u0002\u00102\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010+2\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u001d\u001a\u000208H\u0002Jv\u00109\u001a\u00020\u00162\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010$2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\n\b\u0002\u00102\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010+2\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u001d\u001a\u000208H\u0002J\u000e\u0010;\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020<J\u0016\u0010;\u001a\u00020\u00162\u0006\u00106\u001a\u0002072\u0006\u0010\u001d\u001a\u00020<J\u000e\u0010=\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020>J\"\u0010?\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#J*\u0010?\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#J\u000e\u0010@\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020AJ\u0016\u0010@\u001a\u00020\u00162\u0006\u0010B\u001a\u0002052\u0006\u0010\u001d\u001a\u00020AJ\u000f\u0010C\u001a\u0004\u0018\u00010DH\u0000¢\u0006\u0002\bEJ8\u0010F\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020!2\u0006\u0010-\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u000208J^\u0010F\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020!2\u0006\u0010-\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!2\b\u0010,\u001a\u0004\u0018\u00010!2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010+0#JX\u0010F\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020!2\u0006\u0010-\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010!2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u000208Jt\u0010F\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020!2\u0006\u0010-\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010!2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\u0006\u0010\"\u001a\u00020!2\b\u0010,\u001a\u0004\u0018\u00010!2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010+0#JN\u0010F\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020!2\u0006\u0010-\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010!2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u000208J$\u0010G\u001a\u00020\u00162\f\u0010H\u001a\b\u0012\u0004\u0012\u00020!0$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u000208J.\u0010G\u001a\u00020\u00162\f\u0010H\u001a\b\u0012\u0004\u0012\u00020!0$2\b\u0010I\u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u000208J\u000e\u0010J\u001a\u00020!2\u0006\u0010K\u001a\u00020!J.\u0010L\u001a\u00020\u00162\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u000208J8\u0010L\u001a\u00020\u00162\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\b\u00102\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u000208JV\u0010L\u001a\u00020\u00162\u0016\b\u0002\u00101\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\n\b\u0002\u00102\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010+2\u0006\u0010\u001d\u001a\u000208Jb\u0010L\u001a\u00020\u00162\u0016\b\u0002\u00101\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\n\b\u0002\u00102\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010+2\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u001d\u001a\u000208J8\u0010M\u001a\u00020\u00162\u0006\u0010N\u001a\u00020!2\u0006\u0010O\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010+0#JL\u0010M\u001a\u00020\u00162\u0006\u0010N\u001a\u00020!2\u0006\u0010O\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\b\u0010P\u001a\u0004\u0018\u00010!2\b\u0010Q\u001a\u0004\u0018\u00010!2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010+0#Jb\u0010M\u001a\u00020\u00162\u0006\u0010N\u001a\u00020!2\u0006\u0010O\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\b\u0010P\u001a\u0004\u0018\u00010!2\b\u0010Q\u001a\u0004\u0018\u00010!2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010+0#J\u0018\u0010R\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u000208J\"\u0010R\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u000208J(\u0010R\u001a\u00020\u00162\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010$2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u000208J2\u0010R\u001a\u00020\u00162\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010$2\b\u00102\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u000208JH\u0010R\u001a\u00020\u00162\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010$2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\b\u00102\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u000208J^\u0010R\u001a\u00020\u00162\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010$2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\b\u00102\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010+2\u0006\u0010\u001d\u001a\u000208Jr\u0010R\u001a\u00020\u00162\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010$2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010+2\n\b\u0002\u00102\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010+2\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u001d\u001a\u000208J \u0010S\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u000208J\u0018\u0010S\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u000208H\u0007J4\u0010T\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010+0#J3\u0010U\u001a\u00020!2\u0006\u0010V\u001a\u00020!2\u0006\u0010W\u001a\u00020.2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010Z0Y\"\u0004\u0018\u00010Z¢\u0006\u0002\u0010[J+\u0010\\\u001a\u00020!2\u0006\u0010V\u001a\u00020!2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010Z0Y\"\u0004\u0018\u00010Z¢\u0006\u0002\u0010]J+\u0010^\u001a\u00020.2\u0006\u0010V\u001a\u00020!2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010Z0Y\"\u0004\u0018\u00010Z¢\u0006\u0002\u0010_J3\u0010`\u001a\u00020!2\u0006\u0010V\u001a\u00020!2\u0006\u0010W\u001a\u00020.2\u0016\u0010X\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010Z0Y\"\u0004\u0018\u00010Z¢\u0006\u0002\u0010[R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/inmobile/MMEController;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "apiCore", "Lcom/inmobile/sse/core/api/ApiCore;", "getApiCore", "()Lcom/inmobile/sse/core/api/ApiCore;", "apiCore$delegate", "Lkotlin/Lazy;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context$delegate", "delegate", "Lcom/inmobile/sse/MMECommon;", "getDelegate", "()Lcom/inmobile/sse/MMECommon;", "delegate$delegate", "authenticate", "", "application", "Landroid/app/Application;", "activity", "Landroidx/fragment/app/FragmentActivity;", "promptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "callback", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "doGetPendingMessagesFromServer", "uID", "", "serverURL", "Lcom/inmobile/InMobileCallback;", "", "Lcom/inmobile/InAuthenticateMessage;", "doInitiate", "accountGUID", "advertisingID", "applicationID", "customMap", "", "deviceToken", "serverKeysMessage", "", "serverUrl", "doSendCustomLog", "customLogMap", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Lcom/inmobile/MMEConstants$MLEventType;", "Lcom/inmobile/InMobileStringObjectMapCallback;", "doSendLogs", "logSelectionList", "getLocalModelState", "Lcom/inmobile/InMobileLocalModelLogCallback;", "getMalwareDetectionState", "Lcom/inmobile/InMobileMalwareLogCallback;", "getPendingMessagesFromServer", "getRootDetectionState", "Lcom/inmobile/InMobileRootLogCallback;", "findHiddenBinaries", "getUbaInstanceInternal", "Lcom/inmobile/uba/Uba;", "getUbaInstanceInternal$sse_stNormalRelease", "initiate", "requestListUpdate", "requestSelectionList", "deltaVersion", "requestListVersion", "signatureFile", "sendCustomLog", "sendCustomerResponse", "response", "inAuthenticateMessage", "eventId", "priority", "sendLogs", "unregister", "updateDeviceToken", "whiteBoxCreateItem", "filename", EventKeys.DATA, "policies", "", "Lcom/inmobile/WhiteboxPolicy;", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)Ljava/lang/String;", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;)[B", "whiteBoxUpdateItem", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MMEController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MMEController> instance$delegate = LazyKt.lazy(new Function0<MMEController>() { // from class: com.inmobile.MMEController$Companion$instance$2
        static {
            int iM251041A041A041A = m251041A041A041A();
            int iM252041A = (iM251041A041A041A * (m252041A() + iM251041A041A041A)) % m250041A041A();
        }

        /* JADX INFO: renamed from: К041A041A041A041AКК, reason: contains not printable characters */
        public static int m249041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AККК041AК, reason: contains not printable characters */
        public static int m250041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041A041AКК, reason: contains not printable characters */
        public static int m251041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: ККККК041AК, reason: contains not printable characters */
        public static int m252041A() {
            return 1;
        }

        public final MMEController invoke() {
            CoroutineScope coroutineScope = null;
            MMEController mMEController = new MMEController(coroutineScope, 1, coroutineScope);
            if (((m251041A041A041A() + m252041A()) * m251041A041A041A()) % m250041A041A() != m249041A041A041A041A()) {
                int iM251041A041A041A = m251041A041A041A();
                int iM252041A = (iM251041A041A041A * (m252041A() + iM251041A041A041A)) % m250041A041A();
            }
            return mMEController;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object m253invoke() {
            MMEController mMEControllerInvoke = invoke();
            int iM251041A041A041A = (m251041A041A041A() + m252041A()) * m251041A041A041A();
            int iM251041A041A041A2 = m251041A041A041A();
            int iM252041A = (iM251041A041A041A2 * (m252041A() + iM251041A041A041A2)) % m250041A041A();
            int iM250041A041A = iM251041A041A041A % m250041A041A();
            m249041A041A041A041A();
            return mMEControllerInvoke;
        }
    });
    private static final Object lockUba;

    /* JADX INFO: renamed from: К041A041AКККК, reason: contains not printable characters */
    public static int f153041A041A = 0;

    /* JADX INFO: renamed from: К041AККККК, reason: contains not printable characters */
    public static int f154041A = 2;

    /* JADX INFO: renamed from: ѶѶ04760476047604760476, reason: contains not printable characters */
    public static int f15504760476047604760476 = 1;

    /* JADX INFO: renamed from: ѶѶѶ0476047604760476, reason: contains not printable characters */
    public static int f1560476047604760476 = 1;

    /* JADX INFO: renamed from: apiCore$delegate, reason: from kotlin metadata */
    private final Lazy apiCore;

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    private final Lazy context;

    /* JADX INFO: renamed from: delegate$delegate, reason: from kotlin metadata */
    private final Lazy delegate;
    private final CoroutineScope scope;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/inmobile/MMEController$Companion;", "", "()V", "instance", "Lcom/inmobile/MMEController;", "getInstance$annotations", "getInstance", "()Lcom/inmobile/MMEController;", "instance$delegate", "Lkotlin/Lazy;", "lockUba", "getLockUba$sse_stNormalRelease", "()Ljava/lang/Object;", "getInstanceSuspendable", "Lcom/inmobile/MMEControllerSuspendable;", "context", "Landroid/content/Context;", "getUbaInstance", "Lcom/inmobile/uba/Uba;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: К041AК041A041AКК, reason: contains not printable characters */
        public static int f157041A041A041A = 0;

        /* JADX INFO: renamed from: КК041A041AККК, reason: contains not printable characters */
        public static int f158041A041A = 34;

        /* JADX INFO: renamed from: КК041AК041AКК, reason: contains not printable characters */
        public static int f159041A041A = 1;

        /* JADX INFO: renamed from: КККК041AКК, reason: contains not printable characters */
        public static int f160041A = 2;

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        /* JADX INFO: renamed from: К041A041A041AККК, reason: contains not printable characters */
        public static int m245041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041A041AК041AКК, reason: contains not printable characters */
        public static int m246041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: К041AКК041AКК, reason: contains not printable characters */
        public static int m247041A041A() {
            return 53;
        }

        /* JADX INFO: renamed from: ККК041A041AКК, reason: contains not printable characters */
        public static int m248041A041A() {
            return 0;
        }

        public final MMEController getInstance() {
            int i = f158041A041A;
            if ((i * (m245041A041A041A() + i)) % f160041A != 0) {
                f158041A041A = m247041A041A();
                f160041A = 17;
            }
            Lazy lazy = MMEController.instance$delegate;
            int i2 = f158041A041A;
            if ((i2 * (f159041A041A + i2)) % m246041A041A041A() != 0) {
                f158041A041A = 44;
                f159041A041A = 5;
            }
            return (MMEController) lazy.getValue();
        }

        public final MMEControllerSuspendable getInstanceSuspendable(Context context) {
            int i = f158041A041A;
            if ((i * (f159041A041A + i)) % f160041A != 0) {
                f158041A041A = m247041A041A();
                f159041A041A = m247041A041A();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            MMEControllerSuspendable mMEControllerSuspendable = ψξψξξψψ.ъъъ044Aъ044Aъ.ЇЇ0407ЇЇ0407Ї(context).ЩЩ0429ЩЩЩЩ();
            if (((f158041A041A + m245041A041A041A()) * f158041A041A) % f160041A != m248041A041A()) {
                f158041A041A = 32;
                f159041A041A = m247041A041A();
            }
            return mMEControllerSuspendable;
        }

        public final Object getLockUba$sse_stNormalRelease() {
            Object objAccess$getLockUba$cp = MMEController.access$getLockUba$cp();
            int i = f158041A041A;
            int i2 = f159041A041A;
            int i3 = f160041A;
            if (((i + i2) * i) % i3 != 0) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f158041A041A = 61;
                    f159041A041A = m247041A041A();
                }
                f158041A041A = m247041A041A();
                f159041A041A = 32;
            }
            return objAccess$getLockUba$cp;
        }

        @JvmStatic
        public final Uba getUbaInstance() throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
            int i = f158041A041A;
            if (((f159041A041A + i) * i) % f160041A != f157041A041A041A) {
                f158041A041A = 66;
                f157041A041A041A = m247041A041A();
            }
            Uba ubaInstanceInternal$sse_stNormalRelease = getInstance().getUbaInstanceInternal$sse_stNormalRelease();
            int i2 = f158041A041A;
            if (((f159041A041A + i2) * i2) % f160041A != m248041A041A()) {
                f158041A041A = 4;
                f157041A041A041A = 68;
            }
            return ubaInstanceInternal$sse_stNormalRelease;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$requestListUpdate$1", f = "MMEController.kt", i = {}, l = {759}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0030 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427Ч04270427, reason: contains not printable characters */
        public int f16104270427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f16204270427042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ042704270427, reason: contains not printable characters */
        public final /* synthetic */ List<String> f1630427042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f1640427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0030(List<String> list, String str, String str2, Continuation<? super C0030> continuation) {
            super(1, continuation);
            this.f1630427042704270427 = list;
            this.f1640427042704270427 = str;
            this.f16204270427042704270427 = str2;
        }

        /* JADX INFO: renamed from: Н041D041D041DННН, reason: contains not printable characters */
        public static int m254041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041DННН, reason: contains not printable characters */
        public static int m255041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041DННН, reason: contains not printable characters */
        public static int m256041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041DННН, reason: contains not printable characters */
        public static int m257041D() {
            return 40;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM257041D = m257041D();
            if ((iM257041D * (m256041D041D() + iM257041D)) % m254041D041D041D() != 0) {
                int iM257041D2 = ((m257041D() + m256041D041D()) * m257041D()) % m254041D041D041D();
                m255041D041D();
            }
            return MMEController.this.new C0030(this.f1630427042704270427, this.f1640427042704270427, this.f16204270427042704270427, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM257041D = m257041D();
            int iM256041D041D = (iM257041D * (m256041D041D() + iM257041D)) % m254041D041D041D();
            Object objM2580400040004000400 = m2580400040004000400((Continuation) obj);
            int iM257041D2 = ((m257041D() + m256041D041D()) * m257041D()) % m254041D041D041D();
            m255041D041D();
            return objM2580400040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f16104270427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            αίαίίίί r7 = MMEController.access$getDelegate(MMEController.this);
            List<String> list = this.f1630427042704270427;
            int iM257041D = m257041D();
            int iM256041D041D = (iM257041D * (m256041D041D() + iM257041D)) % m254041D041D041D();
            String str = this.f1640427042704270427;
            String str2 = this.f16204270427042704270427;
            this.f16104270427042704270427 = 1;
            int iM257041D2 = ((m257041D() + m256041D041D()) * m257041D()) % m254041D041D041D();
            m255041D041D();
            Object obj2 = r7.ќ045C045Cќќќќ(list, str, str2, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ040004000400, reason: contains not printable characters */
        public final Object m2580400040004000400(Continuation<? super Map<String, Object>> continuation) {
            C0030 c0030Create = create(continuation);
            int iM257041D = ((m257041D() + m256041D041D()) * m257041D()) % m254041D041D041D();
            m255041D041D();
            int iM257041D2 = m257041D();
            int iM256041D041D = (iM257041D2 * (m256041D041D() + iM257041D2)) % m254041D041D041D();
            return c0030Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/InAuthenticateMessage;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doGetPendingMessagesFromServer$1", f = "MMEController.kt", i = {}, l = {1135}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0031 extends SuspendLambda implements Function1<Continuation<? super List<? extends InAuthenticateMessage>>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧ0427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f166042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧЧ0427Ч, reason: contains not printable characters */
        public int f16704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f16904270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0031(String str, String str2, Continuation<? super C0031> continuation) {
            super(1, continuation);
            this.f166042704270427 = str;
            this.f16904270427 = str2;
        }

        /* JADX INFO: renamed from: К041A041AККК041A, reason: contains not printable characters */
        public static int m259041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041AКК041A, reason: contains not printable characters */
        public static int m260041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AККК041A, reason: contains not printable characters */
        public static int m261041A041A() {
            return 47;
        }

        /* JADX INFO: renamed from: ККК041AКК041A, reason: contains not printable characters */
        public static int m262041A041A() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0031 c0031 = MMEController.this.new C0031(this.f166042704270427, this.f16904270427, continuation);
            if (((m261041A041A() + m259041A041A041A()) * m261041A041A()) % m262041A041A() != m260041A041A041A()) {
                int iM261041A041A = ((m261041A041A() + m259041A041A041A()) * m261041A041A()) % m262041A041A();
                m260041A041A041A();
            }
            return c0031;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM261041A041A = m261041A041A();
            int iM259041A041A041A = (iM261041A041A * (m259041A041A041A() + iM261041A041A)) % m262041A041A();
            int iM261041A041A2 = m261041A041A();
            int iM259041A041A041A2 = (iM261041A041A2 * (m259041A041A041A() + iM261041A041A2)) % m262041A041A();
            return m263040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f16704270427;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM261041A041A = ((m261041A041A() + m259041A041A041A()) * m261041A041A()) % m262041A041A();
                m260041A041A041A();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            int iM261041A041A2 = m261041A041A();
            int iM259041A041A041A = (iM261041A041A2 * (m259041A041A041A() + iM261041A041A2)) % m262041A041A();
            αίαίίίί r5 = MMEController.access$getDelegate(MMEController.this);
            String str = this.f166042704270427;
            String str2 = this.f16904270427;
            this.f16704270427 = 1;
            Object obj2 = r5.ќ045Cќќќќќ(str, str2, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀЀ04000400, reason: contains not printable characters */
        public final Object m263040004000400(Continuation<? super List<InAuthenticateMessage>> continuation) {
            int iM261041A041A = ((m261041A041A() + m259041A041A041A()) * m261041A041A()) % m262041A041A();
            m260041A041A041A();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθθπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxUpdateItem$1", f = "MMEController.kt", i = {}, l = {910}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0032 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474047404740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f17004740474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474047404740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f1720474047404740474;

        /* JADX INFO: renamed from: ѴѴѴ047404740474Ѵ, reason: contains not printable characters */
        public int f173047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴѴѴ0474, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0032(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0032> continuation) {
            super(1, continuation);
            this.f1720474047404740474 = str;
            this.f17004740474047404740474 = bArr;
            this.f1740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041D041DНН041D, reason: contains not printable characters */
        public static int m264041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041DНН041D, reason: contains not printable characters */
        public static int m265041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041DНН041D, reason: contains not printable characters */
        public static int m266041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041DНН041D, reason: contains not printable characters */
        public static int m267041D041D() {
            return 43;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0032 c0032 = MMEController.this.new C0032(this.f1720474047404740474, this.f17004740474047404740474, this.f1740474, continuation);
            if (((m267041D041D() + m265041D041D041D()) * m267041D041D()) % m266041D041D041D() != m264041D041D041D041D()) {
                int iM267041D041D = ((m267041D041D() + m265041D041D041D()) * m267041D041D()) % m266041D041D041D();
                m264041D041D041D041D();
            }
            return c0032;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m267041D041D() + m265041D041D041D()) * m267041D041D()) % m266041D041D041D() != m264041D041D041D041D()) {
                int iM267041D041D = m267041D041D();
                int iM265041D041D041D = (iM267041D041D * (m265041D041D041D() + iM267041D041D)) % m266041D041D041D();
            }
            return m26804080408((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM267041D041D = m267041D041D();
            int iM265041D041D041D = (iM267041D041D * (m265041D041D041D() + iM267041D041D)) % m266041D041D041D();
            int i = this.f173047404740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r8 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f1720474047404740474;
            byte[] bArr = this.f17004740474047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f1740474;
            int iM267041D041D2 = m267041D041D();
            int iM265041D041D041D2 = (iM267041D041D2 * (m265041D041D041D() + iM267041D041D2)) % m266041D041D041D();
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, this.f1740474.length);
            this.f173047404740474 = 1;
            return r8.ѫѫ046B046Bѫѫѫ(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        /* JADX INFO: renamed from: Ј04080408ЈЈЈЈ, reason: contains not printable characters */
        public final Object m26804080408(Continuation<? super String> continuation) {
            C0032 c0032Create = create(continuation);
            if (((m267041D041D() + m265041D041D041D()) * m267041D041D()) % m266041D041D041D() != m264041D041D041D041D()) {
                int iM267041D041D = ((m267041D041D() + m265041D041D041D()) * m267041D041D()) % m266041D041D041D();
                m264041D041D041D041D();
            }
            return c0032Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθπθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/core/api/ApiCore;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0033 extends Lambda implements Function0<ψψψψψψξ> {

        /* JADX INFO: renamed from: Ч0427ЧЧ0427ЧЧ, reason: contains not printable characters */
        public static final C0033 f17504270427 = new C0033();

        static {
            int iM271041A041A = ((m271041A041A() + m269041A041A041A()) * m271041A041A()) % m272041A041A();
            m270041A041A041A();
        }

        public C0033() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041AКК041AК, reason: contains not printable characters */
        public static int m269041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041AК041AК, reason: contains not printable characters */
        public static int m270041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AКК041AК, reason: contains not printable characters */
        public static int m271041A041A() {
            return 83;
        }

        /* JADX INFO: renamed from: ККК041AК041AК, reason: contains not printable characters */
        public static int m272041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ04000400Ѐ0400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final ψψψψψψξ invoke() {
            ψψψψξξψ r2 = ψψψψξξψ.ъъ044Aъ044A044A044A.Ї0407ЇЇЇ04070407();
            int iM271041A041A = m271041A041A();
            int iM269041A041A041A = (iM271041A041A * (m269041A041A041A() + iM271041A041A)) % m272041A041A();
            int iM271041A041A2 = m271041A041A();
            int iM269041A041A041A2 = (iM271041A041A2 * (m269041A041A041A() + iM271041A041A2)) % m272041A041A();
            return r2.Ї04070407Ї040704070407();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθπθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$updateDeviceToken$1", f = "MMEController.kt", i = {}, l = {1076}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0034 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ0474ѴѴ, reason: contains not printable characters */
        public int f176047404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ04740474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f177047404740474;

        /* JADX INFO: renamed from: ѴѴ047404740474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f178047404740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0034(String str, String str2, Continuation<? super C0034> continuation) {
            super(1, continuation);
            this.f177047404740474 = str;
            this.f178047404740474 = str2;
        }

        /* JADX INFO: renamed from: Н041D041D041DН041DН, reason: contains not printable characters */
        public static int m274041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041DН041DН, reason: contains not printable characters */
        public static int m275041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041DН041DН, reason: contains not printable characters */
        public static int m276041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041DН041DН, reason: contains not printable characters */
        public static int m277041D041D() {
            return 48;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0034 c0034 = MMEController.this.new C0034(this.f177047404740474, this.f178047404740474, continuation);
            int iM277041D041D = m277041D041D();
            if ((iM277041D041D * (m275041D041D041D() + iM277041D041D)) % m276041D041D041D() != 0) {
                int iM277041D041D2 = ((m277041D041D() + m275041D041D041D()) * m277041D041D()) % m276041D041D041D();
                m274041D041D041D041D();
            }
            return c0034;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM277041D041D = m277041D041D();
            int iM275041D041D041D = m275041D041D041D() + iM277041D041D;
            int iM277041D041D2 = ((m277041D041D() + m275041D041D041D()) * m277041D041D()) % m276041D041D041D();
            m274041D041D041D041D();
            int iM276041D041D041D = (iM277041D041D * iM275041D041D041D) % m276041D041D041D();
            return m27804000400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            int iM277041D041D = m277041D041D();
            int iM275041D041D041D = (iM277041D041D * (m275041D041D041D() + iM277041D041D)) % m276041D041D041D();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f176047404740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                αίαίίίί r5 = MMEController.access$getDelegate(MMEController.this);
                String str = this.f177047404740474;
                String str2 = this.f178047404740474;
                this.f176047404740474 = 1;
                if (r5.ќќ045Cќ045Cќќ(str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return MapsKt.emptyMap();
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ0400040004000400, reason: contains not printable characters */
        public final Object m27804000400040004000400(Continuation<? super Map<String, ?>> continuation) {
            C0034 c0034Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM277041D041D = ((m277041D041D() + m275041D041D041D()) * m277041D041D()) % m276041D041D041D();
            m274041D041D041D041D();
            return c0034Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθθππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getLocalModelState$1", f = "MMEController.kt", i = {}, l = {816}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0035 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: ЧЧ042704270427Ч0427, reason: contains not printable characters */
        public int f1810427042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧЧ04270427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f18204270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0035(MMEConstants.MLEventType mLEventType, Continuation<? super C0035> continuation) {
            super(1, continuation);
            this.f18204270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041AКК041A041A, reason: contains not printable characters */
        public static int m279041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041AК041A041A, reason: contains not printable characters */
        public static int m280041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AКК041A041A, reason: contains not printable characters */
        public static int m281041A041A041A() {
            return 25;
        }

        /* JADX INFO: renamed from: ККК041AК041A041A, reason: contains not printable characters */
        public static int m282041A041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM281041A041A041A = m281041A041A041A();
            int iM282041A041A041A = (iM281041A041A041A * (m282041A041A041A() + iM281041A041A041A)) % m280041A041A041A041A();
            C0035 c0035 = MMEController.this.new C0035(this.f18204270427, continuation);
            int iM281041A041A041A2 = ((m281041A041A041A() + m282041A041A041A()) * m281041A041A041A()) % m280041A041A041A041A();
            m279041A041A041A041A();
            return c0035;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super MLScoringLog> continuation = (Continuation) obj;
            if (((m281041A041A041A() + m282041A041A041A()) * m281041A041A041A()) % m280041A041A041A041A() != m279041A041A041A041A()) {
                int iM281041A041A041A = m281041A041A041A();
                int iM282041A041A041A = (iM281041A041A041A * (m282041A041A041A() + iM281041A041A041A)) % m280041A041A041A041A();
            }
            return m2830400040004000400(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1810427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM281041A041A041A = ((m281041A041A041A() + m282041A041A041A()) * m281041A041A041A()) % m280041A041A041A041A();
            m279041A041A041A041A();
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r5 = MMEController.access$getApiCore(MMEController.this);
            int iM281041A041A041A2 = ((m281041A041A041A() + m282041A041A041A()) * m281041A041A041A()) % m280041A041A041A041A();
            m279041A041A041A041A();
            MMEConstants.MLEventType mLEventType = this.f18204270427;
            this.f1810427042704270427 = 1;
            Object obj2 = r5.ЩЩ042904290429Щ0429(mLEventType, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ0400Ѐ0400Ѐ04000400, reason: contains not printable characters */
        public final Object m2830400040004000400(Continuation<? super MLScoringLog> continuation) {
            C0035 c0035Create = create(continuation);
            int iM281041A041A041A = m281041A041A041A();
            int iM282041A041A041A = (iM281041A041A041A * (m282041A041A041A() + iM281041A041A041A)) % m280041A041A041A041A();
            int iM281041A041A041A2 = m281041A041A041A();
            int iM282041A041A041A2 = (iM281041A041A041A2 * (m282041A041A041A() + iM281041A041A041A2)) % m280041A041A041A041A();
            return c0035Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$sendCustomerResponse$1", f = "MMEController.kt", i = {}, l = {1204}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0036 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f183047404740474;

        /* JADX INFO: renamed from: Ѵ04740474ѴѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f18404740474;

        /* JADX INFO: renamed from: Ѵ0474Ѵ0474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f18504740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴѴѴ, reason: contains not printable characters */
        public int f1860474;

        /* JADX INFO: renamed from: ѴѴ04740474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f18704740474;

        /* JADX INFO: renamed from: ѴѴѴ0474ѴѴѴ, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f1890474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0036(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super C0036> continuation) {
            super(1, continuation);
            this.f18404740474 = str;
            this.f1890474 = inAuthenticateMessage;
            this.f18504740474 = str2;
            this.f18704740474 = str3;
            this.f183047404740474 = str4;
        }

        /* JADX INFO: renamed from: Н041D041D041D041DНН, reason: contains not printable characters */
        public static int m284041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DН041D041DНН, reason: contains not printable characters */
        public static int m285041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041D041D041DНН, reason: contains not printable characters */
        public static int m286041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННН041D041DНН, reason: contains not printable characters */
        public static int m287041D041D() {
            return 64;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0036 c0036 = MMEController.this.new C0036(this.f18404740474, this.f1890474, this.f18504740474, this.f18704740474, this.f183047404740474, continuation);
            int iM287041D041D = m287041D041D();
            int iM285041D041D041D = (iM287041D041D * (m285041D041D041D() + iM287041D041D)) % m286041D041D041D();
            int iM287041D041D2 = ((m287041D041D() + m285041D041D041D()) * m287041D041D()) % m286041D041D041D();
            m284041D041D041D041D();
            return c0036;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM287041D041D = ((m287041D041D() + m285041D041D041D()) * m287041D041D()) % m286041D041D041D();
            m284041D041D041D041D();
            int iM287041D041D2 = ((m287041D041D() + m285041D041D041D()) * m287041D041D()) % m286041D041D041D();
            m284041D041D041D041D();
            return m28804000400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1860474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            αίαίίίί r3 = MMEController.access$getDelegate(MMEController.this);
            String str = this.f18404740474;
            InAuthenticateMessage inAuthenticateMessage = this.f1890474;
            String str2 = this.f18504740474;
            String str3 = this.f18704740474;
            String priority = this.f183047404740474;
            if (priority == null) {
                priority = inAuthenticateMessage.getPriority();
            }
            this.f1860474 = 1;
            Object obj2 = r3.ќќ045C045Cќќќ(str, inAuthenticateMessage, str2, str3, priority, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ04000400Ѐ040004000400, reason: contains not printable characters */
        public final Object m28804000400040004000400(Continuation<? super Map<String, ?>> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM287041D041D = (m287041D041D() + m285041D041D041D()) * m287041D041D();
            int iM286041D041D041D = m286041D041D041D();
            int iM287041D041D2 = m287041D041D();
            int iM285041D041D041D = (iM287041D041D2 * (m285041D041D041D() + iM287041D041D2)) % m286041D041D041D();
            int i = iM287041D041D % iM286041D041D041D;
            m284041D041D041D041D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doSendCustomLog$1", f = "MMEController.kt", i = {}, l = {670}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0037 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч04270427042704270427Ч, reason: contains not printable characters */
        public int f19004270427042704270427;

        /* JADX INFO: renamed from: Ч04270427ЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f191042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f192042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f19304270427;

        /* JADX INFO: renamed from: ЧЧ0427ЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ MMEController f19404270427;

        /* JADX INFO: renamed from: ЧЧЧ0427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f19504270427;

        /* JADX INFO: renamed from: ЧЧЧЧЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f1960427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0037(String str, Map<String, String> map, MMEController mMEController, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0037> continuation) {
            super(1, continuation);
            this.f1960427 = str;
            this.f19304270427 = map;
            this.f19404270427 = mMEController;
            this.f191042704270427 = str2;
            this.f19504270427 = map2;
            this.f192042704270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041AК041AК041A, reason: contains not printable characters */
        public static int m289041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041A041AК041A, reason: contains not printable characters */
        public static int m290041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AК041AК041A, reason: contains not printable characters */
        public static int m291041A041A041A() {
            return 60;
        }

        /* JADX INFO: renamed from: ККК041A041AК041A, reason: contains not printable characters */
        public static int m292041A041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0037 c0037 = new C0037(this.f1960427, this.f19304270427, this.f19404270427, this.f191042704270427, this.f19504270427, this.f192042704270427, continuation);
            int iM291041A041A041A = m291041A041A041A() + m292041A041A041A();
            int iM291041A041A041A2 = m291041A041A041A();
            int iM291041A041A041A3 = ((m291041A041A041A() + m292041A041A041A()) * m291041A041A041A()) % m290041A041A041A041A();
            m289041A041A041A041A();
            int iM290041A041A041A041A = (iM291041A041A041A * iM291041A041A041A2) % m290041A041A041A041A();
            m289041A041A041A041A();
            return c0037;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM291041A041A041A = m291041A041A041A();
            if ((iM291041A041A041A * (m292041A041A041A() + iM291041A041A041A)) % m290041A041A041A041A() != 0) {
                int iM291041A041A041A2 = ((m291041A041A041A() + m292041A041A041A()) * m291041A041A041A()) % m290041A041A041A041A();
                m289041A041A041A041A();
            }
            return m2930400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f19004270427042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f1960427;
            if (str == null || str.length() == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVER_URL, "ServerURL parameter is null or empty");
            }
            Map<String, String> map = this.f19304270427;
            if (map == null || map.isEmpty()) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_CUSTOMLOG, "CustomLog parameter is null or empty");
            }
            αίαίίίί r3 = MMEController.access$getDelegate(this.f19404270427);
            List listEmptyList = CollectionsKt.emptyList();
            Map<String, String> map2 = this.f19304270427;
            String str2 = this.f191042704270427;
            String str3 = this.f1960427;
            Map<MMEConstants.DISCLOSURES, Boolean> map3 = this.f19504270427;
            MMEConstants.MLEventType mLEventType = this.f192042704270427;
            this.f19004270427042704270427 = 1;
            Object obj2 = r3.ќќќќ045Cќќ(listEmptyList, map2, str2, str3, map3, mLEventType, this);
            int iM291041A041A041A = m291041A041A041A();
            int iM292041A041A041A = (iM291041A041A041A * (m292041A041A041A() + iM291041A041A041A)) % m290041A041A041A041A();
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: Ѐ04000400ЀЀ04000400, reason: contains not printable characters */
        public final Object m2930400040004000400(Continuation<? super Map<String, Object>> continuation) {
            C0037 c0037Create = create(continuation);
            int iM291041A041A041A = m291041A041A041A();
            if ((iM291041A041A041A * (m292041A041A041A() + iM291041A041A041A)) % m290041A041A041A041A() != 0) {
                int iM291041A041A041A2 = ((m291041A041A041A() + m292041A041A041A()) * m291041A041A041A()) % m290041A041A041A041A();
                m289041A041A041A041A();
            }
            return c0037Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθππθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0038 extends Lambda implements Function0<Context> {

        /* JADX INFO: renamed from: Ч0427042704270427ЧЧ, reason: contains not printable characters */
        public static final C0038 f1970427042704270427 = new C0038();

        public C0038() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041AК041A041AК, reason: contains not printable characters */
        public static int m294041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AК041A041A041AК, reason: contains not printable characters */
        public static int m295041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041AК041A041AК, reason: contains not printable characters */
        public static int m296041A041A041A() {
            return 82;
        }

        /* JADX INFO: renamed from: ККК041A041A041AК, reason: contains not printable characters */
        public static int m297041A041A041A() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            Context contextM29804000400040004000400 = m29804000400040004000400();
            int iM296041A041A041A = m296041A041A041A();
            if ((iM296041A041A041A * (m297041A041A041A() + iM296041A041A041A)) % m295041A041A041A041A() != 0) {
                int iM296041A041A041A2 = m296041A041A041A();
                int iM297041A041A041A = (iM296041A041A041A2 * (m297041A041A041A() + iM296041A041A041A2)) % m295041A041A041A041A();
            }
            return contextM29804000400040004000400;
        }

        /* JADX INFO: renamed from: Ѐ0400040004000400Ѐ0400, reason: contains not printable characters */
        public final Context m29804000400040004000400() {
            Context context = ψψψψξξψ.ъъ044Aъ044A044A044A.Ї0407ЇЇЇ04070407().ЇЇЇ0407040704070407();
            int iM296041A041A041A = ((m296041A041A041A() + m297041A041A041A()) * m296041A041A041A()) % m295041A041A041A041A();
            int iM296041A041A041A2 = ((m296041A041A041A() + m297041A041A041A()) * m296041A041A041A()) % m295041A041A041A041A();
            m294041A041A041A041A();
            m294041A041A041A041A();
            return context;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθππθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxDestroyItem$1", f = "MMEController.kt", i = {}, l = {934}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0039 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ047404740474Ѵ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1980474047404740474;

        /* JADX INFO: renamed from: ѴѴ04740474Ѵ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f200047404740474;

        /* JADX INFO: renamed from: ѴѴѴ0474Ѵ0474Ѵ, reason: contains not printable characters */
        public int f20104740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0039(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0039> continuation) {
            super(1, continuation);
            this.f200047404740474 = str;
            this.f1980474047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041D041D041D041DН, reason: contains not printable characters */
        public static int m299041D041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DН041D041D041DН, reason: contains not printable characters */
        public static int m300041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041D041D041D041DН, reason: contains not printable characters */
        public static int m301041D041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: ННН041D041D041DН, reason: contains not printable characters */
        public static int m302041D041D041D() {
            return 87;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0039 c0039 = MMEController.this.new C0039(this.f200047404740474, this.f1980474047404740474, continuation);
            int iM302041D041D041D = ((m302041D041D041D() + m301041D041D041D041D()) * m302041D041D041D()) % m299041D041D041D041D041D();
            m300041D041D041D041D();
            return c0039;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM302041D041D041D = m302041D041D041D();
            int iM301041D041D041D041D = (iM302041D041D041D * (m301041D041D041D041D() + iM302041D041D041D)) % m299041D041D041D041D041D();
            int iM302041D041D041D2 = m302041D041D041D();
            int iM301041D041D041D041D2 = (iM302041D041D041D2 * (m301041D041D041D041D() + iM302041D041D041D2)) % m299041D041D041D041D041D();
            return m3030408((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f20104740474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
                String str = this.f200047404740474;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f1980474047404740474;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f20104740474 = 1;
                return r6.ѫѫѫ046Bѫѫѫ(str, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.SUCCESS;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iM302041D041D041D = ((m302041D041D041D() + m301041D041D041D041D()) * m302041D041D041D()) % m299041D041D041D041D041D();
                m300041D041D041D041D();
                return MMEConstants.SUCCESS;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM302041D041D041D2 = ((m302041D041D041D() + m301041D041D041D041D()) * m302041D041D041D()) % m299041D041D041D041D041D();
            m300041D041D041D041D();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: Ј0408ЈЈЈЈЈ, reason: contains not printable characters */
        public final Object m3030408(Continuation<? super String> continuation) {
            int iM302041D041D041D = m302041D041D041D();
            int iM301041D041D041D041D = (iM302041D041D041D * (m301041D041D041D041D() + iM302041D041D041D)) % m299041D041D041D041D041D();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM302041D041D041D2 = ((m302041D041D041D() + m301041D041D041D041D()) * m302041D041D041D()) % m299041D041D041D041D041D();
            m300041D041D041D041D();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θθπππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getRootDetectionState$1", f = "MMEController.kt", i = {}, l = {802}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0040 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: Ч04270427ЧЧ04270427, reason: contains not printable characters */
        public int f2020427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427Ч04270427, reason: contains not printable characters */
        public final /* synthetic */ boolean f2030427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0040(boolean z, Continuation<? super C0040> continuation) {
            super(1, continuation);
            this.f2030427042704270427 = z;
        }

        /* JADX INFO: renamed from: К041A041AК041A041A041A, reason: contains not printable characters */
        public static int m304041A041A041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AК041A041A041A041A, reason: contains not printable characters */
        public static int m305041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041AК041A041A041A, reason: contains not printable characters */
        public static int m306041A041A041A041A() {
            return 61;
        }

        /* JADX INFO: renamed from: ККК041A041A041A041A, reason: contains not printable characters */
        public static int m307041A041A041A041A() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0040 c0040 = MMEController.this.new C0040(this.f2030427042704270427, continuation);
            if (((m306041A041A041A041A() + m304041A041A041A041A041A()) * m306041A041A041A041A()) % m307041A041A041A041A() != m305041A041A041A041A041A()) {
                int iM306041A041A041A041A = m306041A041A041A041A();
                int iM304041A041A041A041A041A = (iM306041A041A041A041A * (m304041A041A041A041A041A() + iM306041A041A041A041A)) % m307041A041A041A041A();
            }
            return c0040;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM306041A041A041A041A = m306041A041A041A041A();
            int iM304041A041A041A041A041A = m304041A041A041A041A041A();
            int iM306041A041A041A041A2 = ((m306041A041A041A041A() + m304041A041A041A041A041A()) * m306041A041A041A041A()) % m307041A041A041A041A();
            m305041A041A041A041A041A();
            int iM306041A041A041A041A3 = ((iM306041A041A041A041A + iM304041A041A041A041A041A) * m306041A041A041A041A()) % m307041A041A041A041A();
            m305041A041A041A041A041A();
            return m30804000400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2020427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ψψψψψψξ r4 = MMEController.access$getApiCore(MMEController.this);
                boolean z = this.f2030427042704270427;
                this.f2020427042704270427 = 1;
                Object obj2 = r4.ЩЩЩЩЩ04290429(z, this);
                return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM306041A041A041A041A = m306041A041A041A041A();
            int iM304041A041A041A041A041A = (iM306041A041A041A041A * (m304041A041A041A041A041A() + iM306041A041A041A041A)) % m307041A041A041A041A();
            int iM306041A041A041A041A2 = m306041A041A041A041A();
            int iM304041A041A041A041A041A2 = (iM306041A041A041A041A2 * (m304041A041A041A041A041A() + iM306041A041A041A041A2)) % m307041A041A041A041A();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: Ѐ040004000400Ѐ04000400, reason: contains not printable characters */
        public final Object m30804000400040004000400(Continuation<? super RootLog> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM306041A041A041A041A = ((m306041A041A041A041A() + m304041A041A041A041A041A()) * m306041A041A041A041A()) % m307041A041A041A041A();
            m305041A041A041A041A041A();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$requestListVersion$1", f = "MMEController.kt", i = {}, l = {697}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0041 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: ЧЧ04270427042704270427, reason: contains not printable characters */
        public final /* synthetic */ String f20604270427042704270427;

        /* JADX INFO: renamed from: ЧЧЧ0427042704270427, reason: contains not printable characters */
        public int f2070427042704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0041(String str, Continuation<? super C0041> continuation) {
            super(1, continuation);
            this.f20604270427042704270427 = str;
        }

        /* JADX INFO: renamed from: Н041D041DН041DНН, reason: contains not printable characters */
        public static int m309041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DНН041DНН, reason: contains not printable characters */
        public static int m310041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DН041DНН, reason: contains not printable characters */
        public static int m311041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НННН041DНН, reason: contains not printable characters */
        public static int m312041D() {
            return 65;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0041 c0041 = MMEController.this.new C0041(this.f20604270427042704270427, continuation);
            int iM312041D = m312041D();
            int iM311041D041D = (iM312041D * (m311041D041D() + iM312041D)) % m309041D041D041D();
            return c0041;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM312041D = ((m312041D() + m311041D041D()) * m312041D()) % m309041D041D041D();
            m310041D041D();
            int iM312041D2 = ((m312041D() + m311041D041D()) * m312041D()) % m309041D041D041D();
            m310041D041D();
            return m3130400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2070427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iM312041D = ((m312041D() + m311041D041D()) * m312041D()) % m309041D041D041D();
                m310041D041D();
                ψψψψψψξ r4 = MMEController.access$getApiCore(MMEController.this);
                String str = this.f20604270427042704270427;
                this.f2070427042704270427 = 1;
                obj = r4.Щ0429Щ04290429Щ0429(str, this);
                int iM312041D2 = ((m312041D() + m311041D041D()) * m312041D()) % m309041D041D041D();
                m310041D041D();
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

        /* JADX INFO: renamed from: ЀЀ0400Ѐ040004000400, reason: contains not printable characters */
        public final Object m3130400040004000400(Continuation<? super String> continuation) {
            C0041 c0041Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM312041D = m312041D();
            int iM312041D2 = m312041D();
            int iM311041D041D = (iM312041D2 * (m311041D041D() + iM312041D2)) % m309041D041D041D();
            int iM311041D041D2 = ((iM312041D + m311041D041D()) * m312041D()) % m309041D041D041D();
            m310041D041D();
            return c0041Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doInitiate$1", f = "MMEController.kt", i = {}, l = {1275}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0042 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ MMEController f2080427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2090427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2100427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч0427Ч0427Ч, reason: contains not printable characters */
        public int f211042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ byte[] f212042704270427;

        /* JADX INFO: renamed from: ЧЧ0427042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f2130427042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427Ч0427Ч, reason: contains not printable characters */
        public final /* synthetic */ Application f214042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f215042704270427;

        /* JADX INFO: renamed from: ЧЧЧ042704270427Ч, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f216042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧ04270427Ч, reason: contains not printable characters */
        public final /* synthetic */ String f21704270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0042(Application application, MMEController mMEController, String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super C0042> continuation) {
            super(1, continuation);
            this.f214042704270427 = application;
            this.f2080427042704270427 = mMEController;
            this.f21704270427 = str;
            this.f212042704270427 = bArr;
            this.f215042704270427 = str2;
            this.f2090427042704270427 = str3;
            this.f216042704270427 = map;
            this.f2100427042704270427 = str4;
            this.f2130427042704270427 = str5;
        }

        /* JADX INFO: renamed from: К041A041A041AКК041A, reason: contains not printable characters */
        public static int m314041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041AК041A, reason: contains not printable characters */
        public static int m315041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AКК041A, reason: contains not printable characters */
        public static int m316041A041A041A() {
            return 19;
        }

        /* JADX INFO: renamed from: КККК041AК041A, reason: contains not printable characters */
        public static int m317041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0042 c0042 = new C0042(this.f214042704270427, this.f2080427042704270427, this.f21704270427, this.f212042704270427, this.f215042704270427, this.f2090427042704270427, this.f216042704270427, this.f2100427042704270427, this.f2130427042704270427, continuation);
            int iM316041A041A041A = ((m316041A041A041A() + m317041A041A()) * m316041A041A041A()) % m315041A041A041A();
            int iM316041A041A041A2 = ((m316041A041A041A() + m317041A041A()) * m316041A041A041A()) % m315041A041A041A();
            m314041A041A041A041A();
            m314041A041A041A041A();
            return c0042;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM316041A041A041A = m316041A041A041A();
            int iM316041A041A041A2 = ((m316041A041A041A() + m317041A041A()) * m316041A041A041A()) % m315041A041A041A();
            m314041A041A041A041A();
            int iM317041A041A = (iM316041A041A041A * (m317041A041A() + iM316041A041A041A)) % m315041A041A041A();
            return m318040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f211042704270427;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM316041A041A041A = ((m316041A041A041A() + m317041A041A()) * m316041A041A041A()) % m315041A041A041A();
                m314041A041A041A041A();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            ϕΰΰΰϕϕΰ.ФФ04240424042404240424(this.f214042704270427);
            αίαίίίί r3 = MMEController.access$getDelegate(this.f2080427042704270427);
            String str = this.f21704270427;
            byte[] bArr = this.f212042704270427;
            String str2 = this.f215042704270427;
            String str3 = this.f2090427042704270427;
            Map<String, String> map = this.f216042704270427;
            String str4 = this.f2100427042704270427;
            String str5 = this.f2130427042704270427;
            this.f211042704270427 = 1;
            Object obj2 = r3.ќќ045Cќќќќ(str, bArr, str2, str3, map, str4, str5, this);
            int iM316041A041A041A2 = m316041A041A041A();
            int iM317041A041A = (iM316041A041A041A2 * (m317041A041A() + iM316041A041A041A2)) % m315041A041A041A();
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЀЀ0400ЀЀ04000400, reason: contains not printable characters */
        public final Object m318040004000400(Continuation<? super Map<String, ?>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθπθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$authenticate$1", f = "MMEController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0043 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ч0427Ч04270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.PromptInfo f219042704270427;

        /* JADX INFO: renamed from: ЧЧ042704270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.AuthenticationCallback f220042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч0427ЧЧ, reason: contains not printable characters */
        public int f22104270427;

        /* JADX INFO: renamed from: ЧЧЧ04270427ЧЧ, reason: contains not printable characters */
        public final /* synthetic */ FragmentActivity f22204270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0043(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback, Continuation<? super C0043> continuation) {
            super(1, continuation);
            this.f22204270427 = fragmentActivity;
            this.f219042704270427 = promptInfo;
            this.f220042704270427 = authenticationCallback;
        }

        /* JADX INFO: renamed from: К041A041A041AК041AК, reason: contains not printable characters */
        public static int m319041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041A041AК, reason: contains not printable characters */
        public static int m320041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AК041AК, reason: contains not printable characters */
        public static int m321041A041A041A() {
            return 36;
        }

        /* JADX INFO: renamed from: КККК041A041AК, reason: contains not printable characters */
        public static int m322041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0043 c0043 = MMEController.this.new C0043(this.f22204270427, this.f219042704270427, this.f220042704270427, continuation);
            int iM321041A041A041A = ((m321041A041A041A() + m322041A041A()) * m321041A041A041A()) % m320041A041A041A();
            m319041A041A041A041A();
            return c0043;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM321041A041A041A = m321041A041A041A();
            if ((iM321041A041A041A * (m322041A041A() + iM321041A041A041A)) % m320041A041A041A() != 0) {
                int iM321041A041A041A2 = m321041A041A041A();
                int iM322041A041A = (iM321041A041A041A2 * (m322041A041A() + iM321041A041A041A2)) % m320041A041A041A();
            }
            return m3230400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f22104270427 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
            FragmentActivity fragmentActivity = this.f22204270427;
            int iM321041A041A041A = (m321041A041A041A() + m322041A041A()) * m321041A041A041A();
            int iM320041A041A041A = m320041A041A041A();
            int iM321041A041A041A2 = ((m321041A041A041A() + m322041A041A()) * m321041A041A041A()) % m320041A041A041A();
            m319041A041A041A041A();
            int i = iM321041A041A041A % iM320041A041A041A;
            m319041A041A041A041A();
            r6.ЩЩ0429042904290429Щ(fragmentActivity, this.f219042704270427, this.f220042704270427);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЀЀ040004000400Ѐ0400, reason: contains not printable characters */
        public final Object m3230400040004000400(Continuation<? super Unit> continuation) {
            C0043 c0043Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM321041A041A041A = ((m321041A041A041A() + m322041A041A()) * m321041A041A041A()) % m320041A041A041A();
            m319041A041A041A041A();
            return c0043Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθπθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxCreateItem$1", f = "MMEController.kt", i = {}, l = {862}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0044 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: Ѵ0474047404740474ѴѴ, reason: contains not printable characters */
        public int f2230474047404740474;

        /* JADX INFO: renamed from: Ѵ04740474ѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f224047404740474;

        /* JADX INFO: renamed from: Ѵ0474ѴѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f22504740474;

        /* JADX INFO: renamed from: ѴѴ0474ѴѴ0474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ byte[] f22604740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0044(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0044> continuation) {
            super(1, continuation);
            this.f22504740474 = str;
            this.f22604740474 = bArr;
            this.f224047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041DН041D041DН, reason: contains not printable characters */
        public static int m324041D041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DНН041D041DН, reason: contains not printable characters */
        public static int m325041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DН041D041DН, reason: contains not printable characters */
        public static int m326041D041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НННН041D041DН, reason: contains not printable characters */
        public static int m327041D041D() {
            return 37;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0044 c0044 = MMEController.this.new C0044(this.f22504740474, this.f22604740474, this.f224047404740474, continuation);
            int iM327041D041D = m327041D041D();
            int iM326041D041D041D = (iM327041D041D * (m326041D041D041D() + iM327041D041D)) % m324041D041D041D041D();
            int iM327041D041D2 = ((m327041D041D() + m326041D041D041D()) * m327041D041D()) % m324041D041D041D041D();
            m325041D041D041D();
            return c0044;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM327041D041D = ((m327041D041D() + m326041D041D041D()) * m327041D041D()) % m324041D041D041D041D();
            m325041D041D041D();
            int iM327041D041D2 = ((m327041D041D() + m326041D041D041D()) * m327041D041D()) % m324041D041D041D041D();
            m325041D041D041D();
            return m32804000400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2230474047404740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return MMEConstants.STORAGE_TYPE_SSE;
            }
            ResultKt.throwOnFailure(obj);
            int iM327041D041D = ((m327041D041D() + m326041D041D041D()) * m327041D041D()) % m324041D041D041D041D();
            m325041D041D041D();
            ψψψψψψξ r7 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f22504740474;
            byte[] bArr = this.f22604740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f224047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f2230474047404740474 = 1;
            return r7.ѫ046B046Bѫѫѫѫ(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended ? coroutine_suspended : MMEConstants.STORAGE_TYPE_SSE;
        }

        /* JADX INFO: renamed from: ЀЀ04000400040004000400, reason: contains not printable characters */
        public final Object m32804000400040004000400(Continuation<? super String> continuation) {
            C0044 c0044Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m327041D041D() + m326041D041D041D()) * m327041D041D()) % m324041D041D041D041D() != m325041D041D041D()) {
                int iM327041D041D = ((m327041D041D() + m326041D041D041D()) * m327041D041D()) % m324041D041D041D041D();
                m325041D041D041D();
            }
            return c0044Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπθππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getMalwareDetectionState$1", f = "MMEController.kt", i = {}, l = {838}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0045 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: Ч0427ЧЧЧ04270427, reason: contains not printable characters */
        public int f228042704270427;

        public C0045(Continuation<? super C0045> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: К041A041A041AК041A041A, reason: contains not printable characters */
        public static int m329041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКК041A041A041A, reason: contains not printable characters */
        public static int m330041A041A041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041AК041A041A, reason: contains not printable characters */
        public static int m331041A041A041A041A() {
            return 52;
        }

        /* JADX INFO: renamed from: КККК041A041A041A, reason: contains not printable characters */
        public static int m332041A041A041A() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0045 c0045 = MMEController.this.new C0045(continuation);
            int iM331041A041A041A041A = ((m331041A041A041A041A() + m332041A041A041A()) * m331041A041A041A041A()) % m330041A041A041A041A();
            m329041A041A041A041A041A();
            return c0045;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM331041A041A041A041A = ((m331041A041A041A041A() + m332041A041A041A()) * m331041A041A041A041A()) % m330041A041A041A041A();
            m329041A041A041A041A041A();
            return m3330400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f228042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM331041A041A041A041A = ((m331041A041A041A041A() + m332041A041A041A()) * m331041A041A041A041A()) % m330041A041A041A041A();
                m329041A041A041A041A041A();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MMEController mMEController = MMEController.this;
            int iM331041A041A041A041A2 = ((m331041A041A041A041A() + m332041A041A041A()) * m331041A041A041A041A()) % m330041A041A041A041A();
            m329041A041A041A041A041A();
            ψψψψψψξ r5 = MMEController.access$getApiCore(mMEController);
            this.f228042704270427 = 1;
            Object obj2 = r5.Щ0429042904290429Щ0429(this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЀЀ04000400Ѐ04000400, reason: contains not printable characters */
        public final Object m3330400040004000400(Continuation<? super MalwareLog> continuation) {
            int iM331041A041A041A041A = m331041A041A041A041A();
            int iM332041A041A041A = (iM331041A041A041A041A * (m332041A041A041A() + iM331041A041A041A041A)) % m330041A041A041A041A();
            int iM331041A041A041A041A2 = m331041A041A041A041A();
            int iM332041A041A041A2 = (iM331041A041A041A041A2 * (m332041A041A041A() + iM331041A041A041A041A2)) % m330041A041A041A041A();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππθθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$unregister$1", f = "MMEController.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0046 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: ѴѴ0474Ѵ0474ѴѴ, reason: contains not printable characters */
        public final /* synthetic */ String f23104740474;

        /* JADX INFO: renamed from: ѴѴѴѴ0474ѴѴ, reason: contains not printable characters */
        public int f2320474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0046(String str, Continuation<? super C0046> continuation) {
            super(1, continuation);
            this.f23104740474 = str;
        }

        /* JADX INFO: renamed from: Н041D041DНН041DН, reason: contains not printable characters */
        public static int m334041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DННН041DН, reason: contains not printable characters */
        public static int m335041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041DНН041DН, reason: contains not printable characters */
        public static int m336041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: ННННН041DН, reason: contains not printable characters */
        public static int m337041D() {
            return 74;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((m337041D() + m335041D041D()) * m337041D()) % m336041D041D() != m334041D041D041D()) {
                int iM337041D = m337041D();
                int iM335041D041D = (iM337041D * (m335041D041D() + iM337041D)) % m336041D041D();
            }
            return MMEController.this.new C0046(this.f23104740474, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m337041D() + m335041D041D()) * m337041D()) % m336041D041D() != m334041D041D041D()) {
                int iM337041D = m337041D();
                int iM335041D041D = (iM337041D * (m335041D041D() + iM337041D)) % m336041D041D();
            }
            return m3380400040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            int iM337041D = m337041D();
            int iM335041D041D = (iM337041D * (m335041D041D() + iM337041D)) % m336041D041D();
            int iM337041D2 = ((m337041D() + m335041D041D()) * m337041D()) % m336041D041D();
            m334041D041D041D();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2320474;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                αίαίίίί r4 = MMEController.access$getDelegate(MMEController.this);
                String str = this.f23104740474;
                this.f2320474 = 1;
                if (r4.ќ045Cќќ045Cќќ(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return MapsKt.emptyMap();
        }

        /* JADX INFO: renamed from: ЀЀЀ0400040004000400, reason: contains not printable characters */
        public final Object m3380400040004000400(Continuation<? super Map<String, Object>> continuation) {
            C0046 c0046Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m337041D() + m335041D041D()) * m337041D()) % m336041D041D() != m334041D041D041D()) {
                int iM337041D = ((m337041D() + m335041D041D()) * m337041D()) % m336041D041D();
                m334041D041D041D();
            }
            return c0046Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππθπθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010$\u0010\u0000\u001aD\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u0001 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$doSendLogs$1", f = "MMEController.kt", i = {}, l = {508}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0047 extends SuspendLambda implements Function1<Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: Ч042704270427ЧЧ0427, reason: contains not printable characters */
        public final /* synthetic */ String f2330427042704270427;

        /* JADX INFO: renamed from: Ч04270427Ч0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ String f2340427042704270427;

        /* JADX INFO: renamed from: Ч0427Ч04270427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f2350427042704270427;

        /* JADX INFO: renamed from: Ч0427ЧЧ0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ List<String> f236042704270427;

        /* JADX INFO: renamed from: ЧЧ04270427ЧЧ0427, reason: contains not printable characters */
        public int f237042704270427;

        /* JADX INFO: renamed from: ЧЧ0427Ч0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f238042704270427;

        /* JADX INFO: renamed from: ЧЧЧ04270427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f239042704270427;

        /* JADX INFO: renamed from: ЧЧЧЧ0427Ч0427, reason: contains not printable characters */
        public final /* synthetic */ MMEController f24004270427;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0047(String str, MMEController mMEController, List<String> list, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0047> continuation) {
            super(1, continuation);
            this.f2330427042704270427 = str;
            this.f24004270427 = mMEController;
            this.f236042704270427 = list;
            this.f238042704270427 = map;
            this.f2340427042704270427 = str2;
            this.f239042704270427 = map2;
            this.f2350427042704270427 = mLEventType;
        }

        /* JADX INFO: renamed from: К041A041A041A041AК041A, reason: contains not printable characters */
        public static int m339041A041A041A041A041A() {
            return 1;
        }

        /* JADX INFO: renamed from: К041AККК041A041A, reason: contains not printable characters */
        public static int m340041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: КК041A041A041AК041A, reason: contains not printable characters */
        public static int m341041A041A041A041A() {
            return 76;
        }

        /* JADX INFO: renamed from: ККККК041A041A, reason: contains not printable characters */
        public static int m342041A041A() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0047 c0047 = new C0047(this.f2330427042704270427, this.f24004270427, this.f236042704270427, this.f238042704270427, this.f2340427042704270427, this.f239042704270427, this.f2350427042704270427, continuation);
            int iM341041A041A041A041A = m341041A041A041A041A();
            if ((iM341041A041A041A041A * (m339041A041A041A041A041A() + iM341041A041A041A041A)) % m342041A041A() != 0) {
                int iM341041A041A041A041A2 = m341041A041A041A041A();
                int iM339041A041A041A041A041A = (iM341041A041A041A041A2 * (m339041A041A041A041A041A() + iM341041A041A041A041A2)) % m342041A041A();
            }
            return c0047;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m341041A041A041A041A() + m339041A041A041A041A041A()) * m341041A041A041A041A()) % m342041A041A() != m340041A041A041A()) {
                int iM341041A041A041A041A = ((m341041A041A041A041A() + m339041A041A041A041A041A()) * m341041A041A041A041A()) % m342041A041A();
                m340041A041A041A();
            }
            return m343040004000400((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f237042704270427;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.f2330427042704270427;
            if (str == null || str.length() == 0) {
                throw new InvalidParameterException(MMEConstants.MISSING_PARAMETER_SERVER_URL, "ServerURL parameter is null or empty");
            }
            if (ππππππζ.ѲѲѲ04720472Ѳ0472() != null) {
                synchronized (MMEController.INSTANCE.getLockUba$sse_stNormalRelease()) {
                    try {
                        Uba uba = ππππππζ.ѲѲѲ04720472Ѳ0472();
                        if (uba != null) {
                            uba.upload();
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Exception unused) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
            αίαίίίί r3 = MMEController.access$getDelegate(this.f24004270427);
            List<String> listEmptyList = this.f236042704270427;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Map<String, String> map = this.f238042704270427;
            String str2 = this.f2340427042704270427;
            String str3 = this.f2330427042704270427;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f239042704270427;
            MMEConstants.MLEventType mLEventType = this.f2350427042704270427;
            this.f237042704270427 = 1;
            Object obj2 = r3.ќќќќ045Cќќ(listEmptyList, map, str2, str3, map2, mLEventType, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЀЀЀ0400Ѐ04000400, reason: contains not printable characters */
        public final Object m343040004000400(Continuation<? super Map<String, Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπππθθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/MMECommon;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0048 extends Lambda implements Function0<αίαίίίί> {

        /* JADX INFO: renamed from: ЧЧЧЧЧ0427Ч, reason: contains not printable characters */
        public static final C0048 f2410427;

        static {
            if (((m346041A041A041A041A() + m347041A()) * m346041A041A041A041A()) % m345041A041A() != m344041A041A041A041A041A()) {
                int iM346041A041A041A041A = ((m346041A041A041A041A() + m347041A()) * m346041A041A041A041A()) % m345041A041A();
                m344041A041A041A041A041A();
            }
            f2410427 = new C0048();
        }

        public C0048() {
            super(0);
        }

        /* JADX INFO: renamed from: К041A041A041A041A041AК, reason: contains not printable characters */
        public static int m344041A041A041A041A041A() {
            return 0;
        }

        /* JADX INFO: renamed from: К041AКККК041A, reason: contains not printable characters */
        public static int m345041A041A() {
            return 2;
        }

        /* JADX INFO: renamed from: КК041A041A041A041AК, reason: contains not printable characters */
        public static int m346041A041A041A041A() {
            return 62;
        }

        /* JADX INFO: renamed from: КККККК041A, reason: contains not printable characters */
        public static int m347041A() {
            return 1;
        }

        /* JADX INFO: renamed from: ЀЀЀЀЀ04000400, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final αίαίίίί invoke() {
            ψψψψξξψ.ψψξψξξψ r2 = ψψψψξξψ.ъъ044Aъ044A044A044A;
            if (((m346041A041A041A041A() + m347041A()) * m346041A041A041A041A()) % m345041A041A() != m344041A041A041A041A041A()) {
                int iM346041A041A041A041A = ((m346041A041A041A041A() + m347041A()) * m346041A041A041A041A()) % m345041A041A();
                m344041A041A041A041A041A();
            }
            return r2.Ї0407ЇЇЇ04070407().Щ0429ЩЩЩЩЩ();
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θπππθππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$whiteBoxReadItem$1", f = "MMEController.kt", i = {}, l = {886}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0049 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ѵ04740474Ѵ04740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f2420474047404740474;

        /* JADX INFO: renamed from: ѴѴ0474Ѵ04740474Ѵ, reason: contains not printable characters */
        public final /* synthetic */ String f244047404740474;

        /* JADX INFO: renamed from: ѴѴѴѴ04740474Ѵ, reason: contains not printable characters */
        public int f24504740474;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0049(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0049> continuation) {
            super(1, continuation);
            this.f244047404740474 = str;
            this.f2420474047404740474 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Н041D041DННН041D, reason: contains not printable characters */
        public static int m349041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: Н041DНННН041D, reason: contains not printable characters */
        public static int m350041D041D() {
            return 1;
        }

        /* JADX INFO: renamed from: НН041DННН041D, reason: contains not printable characters */
        public static int m351041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: НННННН041D, reason: contains not printable characters */
        public static int m352041D() {
            return 73;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0049 c0049 = MMEController.this.new C0049(this.f244047404740474, this.f2420474047404740474, continuation);
            int iM352041D = m352041D();
            int iM350041D041D = (iM352041D * (m350041D041D() + iM352041D)) % m351041D041D();
            return c0049;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM352041D = m352041D();
            int iM350041D041D = (iM352041D * (m350041D041D() + iM352041D)) % m351041D041D();
            Object objM3530408 = m3530408((Continuation) obj);
            int iM352041D2 = m352041D();
            int iM350041D041D2 = (iM352041D2 * (m350041D041D() + iM352041D2)) % m351041D041D();
            return objM3530408;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f24504740474;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM352041D = m352041D();
                int iM350041D041D = (iM352041D * (m350041D041D() + iM352041D)) % m351041D041D();
                int iM352041D2 = m352041D();
                int iM350041D041D2 = (iM352041D2 * (m350041D041D() + iM352041D2)) % m351041D041D();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ψψψψψψξ r6 = MMEController.access$getApiCore(MMEController.this);
            String str = this.f244047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr = this.f2420474047404740474;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            this.f24504740474 = 1;
            Object obj2 = r6.ѫ046Bѫ046Bѫѫѫ(str, whiteboxPolicyArr2, this);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        }

        /* JADX INFO: renamed from: ЈЈ0408ЈЈЈЈ, reason: contains not printable characters */
        public final Object m3530408(Continuation<? super byte[]> continuation) {
            C0049 c0049Create = create(continuation);
            int iM352041D = ((m352041D() + m350041D041D()) * m352041D()) % m351041D041D();
            int iM352041D2 = ((m352041D() + m350041D041D()) * m352041D()) % m351041D041D();
            m349041D041D041D();
            m349041D041D041D();
            return c0049Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.inmobile.MMEController$θππππθπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.MMEController$getUbaInstanceInternal$1$1", f = "MMEController.kt", i = {}, l = {InMobileRootLogCallback.f1904420442}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0050 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ЧЧ04270427Ч04270427, reason: contains not printable characters */
        public int f2460427042704270427;

        public C0050(Continuation<? super C0050> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: КК041A041A041A041A041A, reason: contains not printable characters */
        public static int m354041A041A041A041A041A() {
            return 56;
        }

        /* JADX INFO: renamed from: Н041D041DНННН, reason: contains not printable characters */
        public static int m355041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: Н041DННННН, reason: contains not printable characters */
        public static int m356041D() {
            return 0;
        }

        /* JADX INFO: renamed from: НН041DНННН, reason: contains not printable characters */
        public static int m357041D() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM354041A041A041A041A041A = ((m354041A041A041A041A041A() + m357041D()) * m354041A041A041A041A041A()) % m355041D041D();
            m356041D();
            C0050 c0050 = new C0050(continuation);
            int iM354041A041A041A041A041A2 = m354041A041A041A041A041A();
            int iM357041D = (iM354041A041A041A041A041A2 * (m357041D() + iM354041A041A041A041A041A2)) % m355041D041D();
            return c0050;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM358040004000400 = m358040004000400((CoroutineScope) obj, (Continuation) obj2);
            int iM354041A041A041A041A041A = m354041A041A041A041A041A();
            if ((iM354041A041A041A041A041A * (m357041D() + iM354041A041A041A041A041A)) % m355041D041D() != 0) {
                int iM354041A041A041A041A041A2 = m354041A041A041A041A041A();
                int iM357041D = (iM354041A041A041A041A041A2 * (m357041D() + iM354041A041A041A041A041A2)) % m355041D041D();
            }
            return objM358040004000400;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f2460427042704270427;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ϕΰϕΰΰϕΰ r4 = ϕΰϕΰΰϕΰ.ОООООО041E;
                this.f2460427042704270427 = 1;
                if (r4.Ѓ0403Ѓ0403ЃЃЃ("a_apiStatsMMEControllerGetUbaInstance", this) == coroutine_suspended) {
                    int iM354041A041A041A041A041A = m354041A041A041A041A041A();
                    int iM357041D = (iM354041A041A041A041A041A * (m357041D() + iM354041A041A041A041A041A)) % m355041D041D();
                    int iM354041A041A041A041A041A2 = ((m354041A041A041A041A041A() + m357041D()) * m354041A041A041A041A041A()) % m355041D041D();
                    m356041D();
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

        /* JADX INFO: renamed from: ЀЀЀЀ040004000400, reason: contains not printable characters */
        public final Object m358040004000400(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM354041A041A041A041A041A = ((m354041A041A041A041A041A() + m357041D()) * m354041A041A041A041A041A()) % m355041D041D();
            m356041D();
            int iM354041A041A041A041A041A2 = ((m354041A041A041A041A041A() + m357041D()) * m354041A041A041A041A041A()) % m355041D041D();
            m356041D();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 16;
        }
        Object obj = new Object();
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        lockUba = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MMEController() {
        CoroutineScope coroutineScope = null;
        this(coroutineScope, 1, coroutineScope);
    }

    public MMEController(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        this.scope = coroutineScope;
        this.context = LazyKt.lazy(C0038.f1970427042704270427);
        this.apiCore = LazyKt.lazy(C0033.f17504270427);
        this.delegate = LazyKt.lazy(C0048.f2410427);
    }

    public /* synthetic */ MMEController(CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : coroutineScope);
    }

    public static final /* synthetic */ ψψψψψψξ access$getApiCore(MMEController mMEController) {
        ψψψψψψξ apiCore = mMEController.getApiCore();
        int i = f1560476047604760476;
        int iM243041A = i * (m243041A() + i);
        int iM241041A041A = m241041A041A();
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = 97;
        }
        if (iM243041A % iM241041A041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = 40;
        }
        return apiCore;
    }

    public static final /* synthetic */ αίαίίίί access$getDelegate(MMEController mMEController) {
        if (((m242041A() + f15504760476047604760476) * m242041A()) % f154041A != m24404760476047604760476()) {
            int i = f1560476047604760476;
            if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
                f1560476047604760476 = m242041A();
                f153041A041A = m242041A();
            }
            f1560476047604760476 = m242041A();
            f153041A041A = 38;
        }
        return mMEController.getDelegate();
    }

    public static final /* synthetic */ Object access$getLockUba$cp() {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        Object obj = lockUba;
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % m241041A041A() != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        return obj;
    }

    private final void doGetPendingMessagesFromServer(String uID, String serverURL, InMobileCallback<List<InAuthenticateMessage>> callback) {
        CoroutineScope coroutineScope = this.scope;
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 70;
            f153041A041A = m242041A();
        }
        C0031 c0031 = new C0031(uID, serverURL, null);
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % m241041A041A() != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "3008", "MMEController:getPendingMessagesFromServer:", callback, c0031);
    }

    public static /* synthetic */ void doGetPendingMessagesFromServer$default(MMEController mMEController, String str, String str2, InMobileCallback inMobileCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        int i3 = f1560476047604760476;
        if (((f15504760476047604760476 + i3) * i3) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        mMEController.doGetPendingMessagesFromServer(str, str2, inMobileCallback);
    }

    private final void doInitiate(Application application, String accountGUID, String advertisingID, String applicationID, Map<String, String> customMap, String deviceToken, byte[] serverKeysMessage, String serverUrl, InMobileCallback<Map<String, Object>> callback) {
        String str;
        CoroutineScope coroutineScope = this.scope;
        if (advertisingID == null || customMap == null || deviceToken == null) {
            if (((m242041A() + f15504760476047604760476) * m242041A()) % f154041A != f153041A041A) {
                f1560476047604760476 = 8;
                f153041A041A = 1;
            }
            str = "a_apiStatsInitiateOverloads";
        } else {
            str = "a_apiStatsInitiate";
        }
        C0042 c0042 = new C0042(application, this, accountGUID, serverKeysMessage, applicationID, advertisingID, customMap, serverUrl, deviceToken, null);
        int i = f1560476047604760476;
        if ((i * (m243041A() + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "7000", str, callback, c0042);
    }

    private final void doSendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        CoroutineScope coroutineScope = this.scope;
        String str = transactionId == null ? "a_apiStatsSendLogsCustomOverloads" : "a_apiStatsMmeControllerSendCustomLogs";
        C0037 c0037 = new C0037(serverURL, customLogMap, this, transactionId, disclosureMap, eventType, null);
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = 54;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "7003", str, callback, c0037);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doSendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        int i2 = i & 8;
        int i3 = f1560476047604760476;
        if ((i3 * (m243041A() + i3)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        if (i2 != 0) {
            map2 = null;
        }
        int i4 = i & 16;
        int i5 = f1560476047604760476;
        if (((f15504760476047604760476 + i5) * i5) % f154041A != m24404760476047604760476()) {
            f1560476047604760476 = m242041A();
            f153041A041A = 79;
        }
        if (i4 != 0) {
            mLEventType = null;
        }
        mMEController.doSendCustomLog(map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    private final void doSendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        CoroutineScope coroutineScope = this.scope;
        String str = (logSelectionList == null || customMap == null || transactionId == null) ? "a_apiStatsSendLogsOverloads" : "a_apiStatsMmeControllerSendLogs";
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 65;
            f153041A041A = 71;
        }
        C0047 c0047 = new C0047(serverURL, this, logSelectionList, customMap, transactionId, disclosureMap, eventType, null);
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % m241041A041A() != f153041A041A) {
            f1560476047604760476 = 31;
            f153041A041A = 44;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "7002", str, callback, c0047);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doSendLogs$default(MMEController mMEController, List list, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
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
            str2 = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            mLEventType = null;
        }
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != m24404760476047604760476()) {
            f1560476047604760476 = 78;
            f153041A041A = m242041A();
            int i3 = f1560476047604760476;
            if ((i3 * (m243041A() + i3)) % f154041A != 0) {
                f1560476047604760476 = 0;
                f153041A041A = m242041A();
            }
        }
        mMEController.doSendLogs(list, map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    private final ψψψψψψξ getApiCore() {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 4;
            f153041A041A = 20;
        }
        return (ψψψψψψξ) this.apiCore.getValue();
    }

    private final Context getContext() {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f15504760476047604760476 = 59;
        }
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != m24404760476047604760476()) {
            f1560476047604760476 = 56;
            f15504760476047604760476 = 30;
        }
        return (Context) this.context.getValue();
    }

    private final αίαίίίί getDelegate() {
        αίαίίίί r2 = (αίαίίίί) this.delegate.getValue();
        if (((m242041A() + f15504760476047604760476) * m242041A()) % f154041A != m24404760476047604760476()) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        return r2;
    }

    public static final MMEController getInstance() {
        MMEController companion = INSTANCE.getInstance();
        int i = f1560476047604760476;
        int i2 = f15504760476047604760476;
        int i3 = f154041A;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f153041A041A;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1560476047604760476 = 52;
                f153041A041A = 37;
            }
            f1560476047604760476 = m242041A();
            f153041A041A = 63;
        }
        return companion;
    }

    @JvmStatic
    public static final Uba getUbaInstance() throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
        Uba ubaInstance = INSTANCE.getUbaInstance();
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 89;
        }
        return ubaInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        int i2 = i & 1;
        int i3 = f1560476047604760476;
        if ((i3 * (f15504760476047604760476 + i3)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        if (i2 != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        int i4 = f1560476047604760476;
        if (((f15504760476047604760476 + i4) * i4) % f154041A != m24404760476047604760476()) {
            f1560476047604760476 = 52;
            f153041A041A = m242041A();
        }
        mMEController.sendCustomLog(map, str, str2, map2, inMobileStringObjectMapCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendCustomLog$default(MMEController mMEController, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            mLEventType = null;
        }
        int i3 = f1560476047604760476;
        if (((f15504760476047604760476 + i3) * i3) % f154041A != f153041A041A) {
            f1560476047604760476 = 71;
            f153041A041A = m242041A();
        }
        mMEController.sendCustomLog(map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendLogs$default(MMEController mMEController, List list, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, InMobileStringObjectMapCallback inMobileStringObjectMapCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            mLEventType = null;
        }
        int i2 = f1560476047604760476;
        int i3 = f15504760476047604760476;
        int i4 = f154041A;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = f153041A041A;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                f1560476047604760476 = m242041A();
                f153041A041A = m242041A();
            }
            f1560476047604760476 = 48;
            f153041A041A = 58;
        }
        mMEController.sendLogs(list, map, str, str2, map2, mLEventType, inMobileStringObjectMapCallback);
    }

    /* JADX INFO: renamed from: К041AК041AККК, reason: contains not printable characters */
    public static int m241041A041A() {
        return 2;
    }

    /* JADX INFO: renamed from: КК041AКККК, reason: contains not printable characters */
    public static int m242041A() {
        return 28;
    }

    /* JADX INFO: renamed from: ККК041AККК, reason: contains not printable characters */
    public static int m243041A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѷ0476Ѷ0476047604760476, reason: contains not printable characters */
    public static int m24404760476047604760476() {
        return 0;
    }

    public final void authenticate(Application application, FragmentActivity activity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback callback) throws InMobileException {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 29;
            f153041A041A = 87;
        }
        ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("7018", "a_apiStatsMMEControllerauthenticate", new C0043(activity, promptInfo, callback, null));
    }

    public final void getLocalModelState(InMobileLocalModelLogCallback callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 80;
            f153041A041A = 55;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((m242041A() + f15504760476047604760476) * m242041A()) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 63;
        }
        getLocalModelState(callback);
    }

    public final void getLocalModelState(MMEConstants.MLEventType eventType, InMobileLocalModelLogCallback callback) {
        Intrinsics.checkNotNullParameter(eventType, AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE);
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % m241041A041A() != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = 89;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "6027", "a_apiStatsGetLocalModelState", callback, new C0035(eventType, null));
    }

    public final void getMalwareDetectionState(InMobileMalwareLogCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 91;
            f153041A041A = 1;
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(this.scope, "7008", "a_apiStatsMmeControllerGetMalwareDetection", callback, new C0045(null));
    }

    public final void getPendingMessagesFromServer(String serverURL, InMobileCallback<List<InAuthenticateMessage>> callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        int i = f1560476047604760476;
        int i2 = f15504760476047604760476;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        if (i3 % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGetPendingMessagesFromServer(null, serverURL, callback);
    }

    public final void getPendingMessagesFromServer(String uID, String serverURL, InMobileCallback<List<InAuthenticateMessage>> callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 76;
        }
        Intrinsics.checkNotNullParameter(uID, "uID");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        doGetPendingMessagesFromServer(uID, serverURL, callback);
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
    }

    public final void getRootDetectionState(InMobileRootLogCallback callback) {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            int iM242041A = m242041A();
            f153041A041A = iM242041A;
            int i2 = f1560476047604760476;
            if (((f15504760476047604760476 + i2) * i2) % f154041A != iM242041A) {
                f1560476047604760476 = 36;
                f153041A041A = 3;
            }
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        getRootDetectionState(false, callback);
    }

    public final void getRootDetectionState(boolean findHiddenBinaries, InMobileRootLogCallback callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != m24404760476047604760476()) {
            f1560476047604760476 = 25;
            f153041A041A = m242041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(this.scope, "7007", "a_apiStatsgetRootDetectionState", callback, new C0040(findHiddenBinaries, null));
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
    }

    public final Uba getUbaInstanceInternal$sse_stNormalRelease() {
        if (ππππππζ.ѲѲѲ04720472Ѳ0472() == null) {
            synchronized (lockUba) {
                try {
                    BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C0050(null), 3, (Object) null);
                    if (ππππππζ.ѲѲѲ04720472Ѳ0472() == null) {
                        ππππππζ.П041FП041F041F041FП.Ѳ0472Ѳ04720472Ѳ0472(getContext());
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ππππππζ.ѲѲѲ04720472Ѳ0472();
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((f1560476047604760476 + m243041A()) * f1560476047604760476) % m241041A041A() != f153041A041A) {
            f1560476047604760476 = 86;
            f153041A041A = m242041A();
        }
        doInitiate(application, accountGUID, null, applicationID, null, null, serverKeysMessage, serverURL, callback);
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, String serverURL, String deviceToken, InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            int iM242041A = m242041A();
            f1560476047604760476 = iM242041A;
            if ((iM242041A * (f15504760476047604760476 + iM242041A)) % f154041A != 0) {
                f1560476047604760476 = 19;
                f153041A041A = 11;
            }
            f153041A041A = m242041A();
        }
        doInitiate(application, accountGUID, advertisingID, applicationID, null, deviceToken, serverKeysMessage, serverURL, callback);
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, Map<String, String> customMap, String serverURL, InMobileStringObjectMapCallback callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 94;
        }
        if (((f1560476047604760476 + m243041A()) * f1560476047604760476) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 91;
        }
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        doInitiate(application, accountGUID, advertisingID, applicationID, customMap, null, serverKeysMessage, serverURL, callback);
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, String advertisingID, Map<String, String> customMap, String serverURL, String deviceToken, InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 96;
            f153041A041A = m242041A();
        }
        doInitiate(application, accountGUID, advertisingID, applicationID, customMap, deviceToken, serverKeysMessage, serverURL, callback);
    }

    public final void initiate(Application application, String accountGUID, byte[] serverKeysMessage, String applicationID, Map<String, String> customMap, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(accountGUID, "accountGUID");
        Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        int i2 = f15504760476047604760476;
        int i3 = ((i + i2) * i) % f154041A;
        if (((i2 + i) * i) % m241041A041A() != m24404760476047604760476()) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        if (i3 != f153041A041A) {
            f1560476047604760476 = 6;
            f153041A041A = m242041A();
        }
        doInitiate(application, accountGUID, null, applicationID, customMap, null, serverKeysMessage, serverURL, callback);
    }

    public final void requestListUpdate(List<String> requestSelectionList, String serverURL, InMobileStringObjectMapCallback callback) {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = 68;
        }
        Intrinsics.checkNotNullParameter(requestSelectionList, "requestSelectionList");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        if (((m242041A() + f15504760476047604760476) * m242041A()) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestListUpdate(requestSelectionList, null, serverURL, callback);
    }

    public final void requestListUpdate(List<String> requestSelectionList, String deltaVersion, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(requestSelectionList, "requestSelectionList");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % m241041A041A() != 0) {
            f1560476047604760476 = 46;
            f153041A041A = 78;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        String str = deltaVersion == null ? "a_apiStatsrequestListUpdateOverloads" : "a_apiStatsMmeControllerRequestListUpdate";
        C0030 c0030 = new C0030(requestSelectionList, deltaVersion, serverURL, null);
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % m241041A041A() != 0) {
            f1560476047604760476 = 36;
            f153041A041A = m242041A();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "7005", str, callback, c0030);
    }

    public final String requestListVersion(String signatureFile) throws InMobileException {
        Intrinsics.checkNotNullParameter(signatureFile, "signatureFile");
        C0041 c0041 = new C0041(signatureFile, null);
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 21;
        }
        return (String) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("7004", "a_apiStatsMmeControllerRequestListVersion", c0041);
    }

    public final void sendCustomLog(Map<String, String> customLogMap, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 34;
        }
        doSendCustomLog$default(this, customLogMap, null, serverURL, null, null, callback, 26, null);
    }

    public final void sendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        int i2 = f15504760476047604760476;
        int i3 = (i + i2) * i;
        int i4 = f154041A;
        if (i3 % i4 != f153041A041A) {
            f1560476047604760476 = 25;
            f153041A041A = 81;
            if (((i2 + 25) * 25) % i4 != 81) {
                f1560476047604760476 = 41;
                f153041A041A = m242041A();
            }
        }
        doSendCustomLog$default(this, customLogMap, transactionId, serverURL, null, null, callback, 24, null);
    }

    public final void sendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 11;
            f153041A041A = 40;
        }
        doSendCustomLog$default(this, customLogMap, transactionId, serverURL, disclosureMap, null, callback, 16, null);
    }

    public final void sendCustomLog(Map<String, String> customLogMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 68;
        }
        if (((f1560476047604760476 + m243041A()) * f1560476047604760476) % f154041A != f153041A041A) {
            f1560476047604760476 = 22;
            f153041A041A = m242041A();
        }
        doSendCustomLog(customLogMap, transactionId, serverURL, disclosureMap, eventType, callback);
    }

    public final void sendCustomerResponse(String response, InAuthenticateMessage inAuthenticateMessage, String serverURL, InMobileCallback<Map<String, Object>> callback) {
        if (((f1560476047604760476 + m243041A()) * f1560476047604760476) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        sendCustomerResponse(response, inAuthenticateMessage, serverURL, null, null, callback);
    }

    public final void sendCustomerResponse(String response, InAuthenticateMessage inAuthenticateMessage, String serverURL, String eventId, String priority, InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        C0036 c0036 = new C0036(response, inAuthenticateMessage, serverURL, eventId, priority, null);
        int iM243041A = f1560476047604760476 + m243041A();
        int i = f1560476047604760476;
        int i2 = f154041A;
        int i3 = (iM243041A * i) % i2;
        int i4 = f153041A041A;
        if (i3 != i4) {
            if (((f15504760476047604760476 + i) * i) % i2 != i4) {
                f1560476047604760476 = 35;
                f153041A041A = 9;
            }
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "3001", "MMEController:sendCustomerResponse:", callback, c0036);
    }

    public final void sendCustomerResponse(String response, InAuthenticateMessage inAuthenticateMessage, String serverURL, Map<String, String> customMap, String eventId, String priority, InMobileCallback<Map<String, Object>> callback) {
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(inAuthenticateMessage, "inAuthenticateMessage");
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 27;
        }
        sendCustomerResponse(response, inAuthenticateMessage, serverURL, eventId, priority, callback);
    }

    public final void sendLogs(String serverURL, InMobileStringObjectMapCallback callback) {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % m241041A041A() != 0) {
            f1560476047604760476 = 52;
            f153041A041A = m242041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        doSendLogs$default(this, null, null, null, serverURL, null, null, callback, 55, null);
    }

    public final void sendLogs(String transactionId, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = 53;
            f153041A041A = m242041A();
        }
        doSendLogs$default(this, null, null, transactionId, serverURL, null, null, callback, 51, null);
        if (((m242041A() + f15504760476047604760476) * m242041A()) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
    }

    public final void sendLogs(List<String> logSelectionList, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % m241041A041A() != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 82;
        }
        int i2 = f1560476047604760476;
        if (((f15504760476047604760476 + i2) * i2) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 92;
        }
        doSendLogs$default(this, logSelectionList, null, null, serverURL, null, null, callback, 54, null);
    }

    public final void sendLogs(List<String> logSelectionList, String transactionId, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 62;
            f153041A041A = 92;
            if (((m242041A() + f15504760476047604760476) * m242041A()) % f154041A != f153041A041A) {
                f1560476047604760476 = m242041A();
                f153041A041A = m242041A();
            }
        }
        doSendLogs$default(this, logSelectionList, null, transactionId, serverURL, null, null, callback, 50, null);
    }

    public final void sendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iM242041A = m242041A();
        if ((iM242041A * (f15504760476047604760476 + iM242041A)) % f154041A != 0) {
            f1560476047604760476 = 31;
            f153041A041A = m242041A();
        }
        doSendLogs$default(this, logSelectionList, customMap, transactionId, serverURL, null, null, callback, 48, null);
    }

    public final void sendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 99;
            f153041A041A = m242041A();
        }
        doSendLogs$default(this, logSelectionList, customMap, transactionId, serverURL, disclosureMap, null, callback, 32, null);
    }

    public final void sendLogs(List<String> logSelectionList, Map<String, String> customMap, String transactionId, String serverURL, Map<MMEConstants.DISCLOSURES, Boolean> disclosureMap, MMEConstants.MLEventType eventType, InMobileStringObjectMapCallback callback) {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        doSendLogs(logSelectionList, customMap, transactionId, serverURL, disclosureMap, eventType, callback);
    }

    public final void unregister(Context context, String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        if (((f1560476047604760476 + m243041A()) * f1560476047604760476) % f154041A != f153041A041A) {
            f1560476047604760476 = m242041A();
            f153041A041A = 66;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 71;
            f153041A041A = m242041A();
        }
        ϕΰΰΰϕϕΰ.ФФ04240424042404240424(context);
        unregister(serverURL, callback);
    }

    @Deprecated(message = "Prefer the overload providing Context", replaceWith = @ReplaceWith(expression = "unregister(context, callback)", imports = {}))
    public final void unregister(String serverURL, InMobileStringObjectMapCallback callback) {
        Intrinsics.checkNotNullParameter(serverURL, "serverURL");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        if (((m242041A() + f15504760476047604760476) * m242041A()) % f154041A != m24404760476047604760476()) {
            f1560476047604760476 = m242041A();
            f153041A041A = m242041A();
        }
        C0046 c0046 = new C0046(serverURL, null);
        if (((m242041A() + m243041A()) * m242041A()) % f154041A != f153041A041A) {
            f1560476047604760476 = 90;
            f153041A041A = m242041A();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "7001", "a_apiStatsMMEControllerUnregister", callback, c0046);
    }

    public final void updateDeviceToken(String deviceToken, String serverURL, InMobileCallback<Map<String, Object>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineScope coroutineScope = this.scope;
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            f1560476047604760476 = 13;
            f153041A041A = m242041A();
        }
        ϕΰΰΰϕϕΰ.ФФ0424Ф042404240424(coroutineScope, "3008", "MMEController:updateDeviceToken:", callback, new C0034(deviceToken, serverURL, null));
    }

    public final String whiteBoxCreateItem(String filename, byte[] data, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, EventKeys.DATA);
        Intrinsics.checkNotNullParameter(policies, "policies");
        C0044 c0044 = new C0044(filename, data, policies, null);
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % f154041A != f153041A041A) {
            int iM242041A = m242041A();
            f1560476047604760476 = iM242041A;
            f153041A041A = 80;
            if ((iM242041A * (f15504760476047604760476 + iM242041A)) % f154041A != 0) {
                f1560476047604760476 = m242041A();
                f153041A041A = m242041A();
            }
        }
        return (String) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("7011", "a_apiStatsMMEControllerwhiteBoxCreateItem", c0044);
    }

    public final String whiteBoxDestroyItem(String filename, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(policies, "policies");
        return (String) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("7014", "a_apiStatsMMEControllerwhiteBoxDestroyItem", new C0039(filename, policies, null));
    }

    public final byte[] whiteBoxReadItem(String filename, WhiteboxPolicy... policies) throws InMobileException {
        int i = f1560476047604760476;
        if ((i * (f15504760476047604760476 + i)) % f154041A != 0) {
            f1560476047604760476 = m242041A();
            f153041A041A = 18;
        }
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(policies, "policies");
        byte[] bArr = (byte[]) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("7012", "a_apiStatsMMEControllerwhiteBoxReadItem", new C0049(filename, policies, null));
        int i2 = f1560476047604760476;
        if ((i2 * (f15504760476047604760476 + i2)) % f154041A != 0) {
            f1560476047604760476 = 6;
            f153041A041A = m242041A();
        }
        return bArr;
    }

    public final String whiteBoxUpdateItem(String filename, byte[] data, WhiteboxPolicy... policies) throws InMobileException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, EventKeys.DATA);
        Intrinsics.checkNotNullParameter(policies, "policies");
        int i = f1560476047604760476;
        if (((f15504760476047604760476 + i) * i) % m241041A041A() != f153041A041A) {
            f1560476047604760476 = 83;
            f153041A041A = 12;
        }
        return (String) ϕΰΰΰϕϕΰ.Ф0424ФФ042404240424("7013", "a_apiStatsMMEControllerwhiteBoxUpdateItem", new C0032(filename, data, policies, null));
    }
}
