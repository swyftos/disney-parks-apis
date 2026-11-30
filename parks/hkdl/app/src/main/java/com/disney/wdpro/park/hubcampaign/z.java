package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.p0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import com.couchbase.lite.Query;
import com.disney.wdpro.commons.deeplink.h0;
import com.disney.wdpro.facility.flex.BackgroundDTO;
import com.disney.wdpro.facility.flex.CampaignDTO;
import com.disney.wdpro.facility.flex.ColorsDTO;
import com.disney.wdpro.facility.flex.DynamicAnalytics;
import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.ErrorScreenDTO;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.adapter.AdapterConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.AnimatedImageCardItem;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.TabColors;
import com.disney.wdpro.support.dashboard.TabView;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.BackgroundColors;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.flex.ErrorScreen;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0004¡\u0001¢\u0001B[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001dH\u0002¢\u0006\u0004\b#\u0010 J\u001a\u0010&\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b&\u0010'J5\u0010+\u001a\b\u0012\u0004\u0012\u00020)0!2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010!H\u0002¢\u0006\u0004\b+\u0010,J%\u0010.\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020)2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b.\u0010/J>\u00105\u001a\b\u0012\u0004\u0012\u0002040!2\b\u00100\u001a\u0004\u0018\u00010\"2\u001c\u00103\u001a\u0018\u0012\u0004\u0012\u000202\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010!\u0018\u000101H\u0082@¢\u0006\u0004\b5\u00106J6\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u0001070!2\b\u00100\u001a\u0004\u0018\u00010\"2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010!H\u0082@¢\u0006\u0004\b8\u00109J-\u0010=\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020$2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0!H\u0002¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u001e¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001aH\u0014¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\"¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0\u001d¢\u0006\u0004\bG\u0010 J\u0015\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0\u001d¢\u0006\u0004\bI\u0010 J\u0013\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\u001d¢\u0006\u0004\bK\u0010 J\u0013\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L¢\u0006\u0004\bN\u0010OJ\u0019\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040!0L¢\u0006\u0004\bP\u0010OJ\u001f\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u0001070!0L¢\u0006\u0004\bQ\u0010OJ\u0013\u0010R\u001a\b\u0012\u0004\u0012\u00020$0\u001d¢\u0006\u0004\bR\u0010 J\u0013\u0010U\u001a\b\u0012\u0004\u0012\u00020T0S¢\u0006\u0004\bU\u0010VJ\u001d\u0010X\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010W\u001a\u00020\u001e¢\u0006\u0004\bX\u0010YJ+\u0010\\\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020Z2\u0014\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u000101¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020\u001a¢\u0006\u0004\b`\u0010BJ\u0013\u0010b\u001a\b\u0012\u0004\u0012\u00020\"0a¢\u0006\u0004\bb\u0010cJ%\u0010f\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010d\u001a\u00020$2\u0006\u0010e\u001a\u00020$¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\bh\u0010_J\r\u0010i\u001a\u00020\u001a¢\u0006\u0004\bi\u0010BJ\r\u0010j\u001a\u00020\u001a¢\u0006\u0004\bj\u0010BJ%\u0010m\u001a\u00020\u001a2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010l\u001a\u0004\u0018\u00010$¢\u0006\u0004\bm\u0010nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010oR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010pR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010qR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010rR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010sR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010tR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010uR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010vR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010wR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010xR\u0016\u0010y\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR+\u0010{\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001e\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R.\u0010\u0085\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010!0!0\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010C\u001a\b\u0012\u0004\u0012\u00020\"0S8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010\u0087\u0001R\u001d\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020T0S8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0087\u0001R\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020$0S8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u0087\u0001R\u001d\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\"0a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008c\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001f\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001e\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0091\u0001R\u001e\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010L8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001f\u0010\u0097\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0091\u0001R\u001f\u0010\u0098\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0L8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0096\u0001R\u001d\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020J0\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0091\u0001R2\u0010\u009b\u0001\u001a\u001d\u0012\u0019\u0012\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0012\u0006\u0012\u0004\u0018\u0001020\u009a\u00010L8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0096\u0001R\u001d\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0096\u0001RP\u0010\u009e\u0001\u001a;\u00127\u00125\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010!\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u000202\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010!\u0018\u0001010\u009d\u00010L8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0096\u0001R#\u0010\u009f\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040!0L8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0096\u0001R'\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u0001070!0L8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010\u0096\u0001¨\u0006£\u0001"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/z;", "Landroidx/lifecycle/r1;", "Lbp/a;", "appVersionUtils", "Lqm/j;", "analyticsHelper", "Le20/p;", "segmentationHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/park/hubcampaign/d;", "hubCampaignAuxiliaryDataProvider", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lc20/e;", "flexMapper", "Ljp/b;", "arcFlow", "Lqm/n;", "crashHelper", "Landroid/content/Context;", "context", "<init>", "(Lbp/a;Lqm/j;Le20/p;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/park/hubcampaign/d;Lkotlinx/coroutines/l0;Lc20/e;Ljp/b;Lqm/n;Landroid/content/Context;)V", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "action", "", "J0", "(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", "Landroidx/lifecycle/m0;", "", "O0", "()Landroidx/lifecycle/m0;", "", "", "w0", "", "tabPosition", "E0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "brazeSegmentationIds", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "modules", "A0", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "module", "R0", "(Lcom/disney/wdpro/facility/flex/ModuleDTO;Ljava/util/List;)Z", "color", "", "Lcom/disney/wdpro/facility/flex/CampaignDTO;", "filteredData", "Lcom/disney/wdpro/support/dashboard/TabView;", "m1", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "l1", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "cardItem", "index", "z0", "(Lcom/disney/wdpro/support/dashboard/CardItem;ILjava/util/List;)Lcom/disney/wdpro/support/dashboard/CardItem;", "Q0", "()Z", "onCleared", "()V", "campaignId", "a1", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/support/flex/BackgroundColors;", "u0", "Lcom/disney/wdpro/support/dashboard/TabColors;", "c1", "Lcom/disney/wdpro/support/flex/ErrorScreen;", "o1", "Landroidx/lifecycle/p0;", "Lcom/disney/wdpro/support/dashboard/AnimatedImageCardItem;", "K0", "()Landroidx/lifecycle/p0;", "f1", "S0", "e1", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/park/hubcampaign/f0;", "Z0", "()Landroidx/lifecycle/r0;", "isSmoothScroll", "n1", "(IZ)V", "Lcom/disney/wdpro/support/dashboard/Action;", "analytics", "I0", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "k1", "(I)V", "j1", "Lto/b;", "U0", "()Lto/b;", "firstVisiblePosition", "lastVisiblePosition", "y0", "(III)V", "i1", "h1", "Y0", "tabID", "position", "G0", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Lbp/a;", "Lqm/j;", "Le20/p;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/park/hubcampaign/d;", "Lkotlinx/coroutines/l0;", "Lc20/e;", "Ljp/b;", "Lqm/n;", "Landroid/content/Context;", "campaign", "Lcom/disney/wdpro/facility/flex/CampaignDTO;", "tabViews", "Ljava/util/List;", "F0", "()Ljava/util/List;", "b1", "(Ljava/util/List;)V", "Lkn0/g;", "awaitChannel", "Lkn0/g;", "Ljava/util/concurrent/atomic/AtomicReference;", "filteredTabs", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/lifecycle/r0;", "scrollToTopTrigger", "navigateWithDeepLink", "Lto/b;", "trackModulesImpressionOrder", "Ljava/lang/String;", "impressionContentList", "isErrorScreenAnalyticsSent", "Z", "hubCampaignLiveQuery", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/hubcampaign/a;", "auxiliaryHubCampaignData", "Lcom/disney/wdpro/park/hubcampaign/z$b;", "pageContent", "Landroidx/lifecycle/p0;", "background", "tabColors", "unauthorizedUserContent", "Lkotlin/Pair;", "authorizedUserContent", "header", "Lkotlin/Triple;", "filteredDataModules", "tabs", "Companion", "a", "b", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,645:1\n1#2:646\n126#3:647\n153#3,3:648\n1573#4:651\n1604#4,4:652\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel\n*L\n569#1:647\n569#1:648,3\n589#1:651\n589#1:652,4\n*E\n"})
public final class z extends r1 {
    private final qm.j analyticsHelper;
    private final bp.a appVersionUtils;
    private final jp.b arcFlow;
    private final AuthenticationManager authenticationManager;
    private final p0<Pair<List<String>, CampaignDTO>> authorizedUserContent;
    private final m0<AuxiliaryHubCampaignData> auxiliaryHubCampaignData;
    private final kn0.g<Unit> awaitChannel;
    private final m0<BackgroundColors> background;
    private CampaignDTO campaign;
    private final r0<String> campaignId;
    private final Context context;
    private final l0 coroutineDispatcher;
    private final qm.n crashHelper;
    private final p0<Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>>> filteredDataModules;
    private AtomicReference<List<List<ModuleDTO>>> filteredTabs;
    private final c20.e flexMapper;
    private final p0<AnimatedImageCardItem> header;
    private final com.disney.wdpro.park.hubcampaign.d hubCampaignAuxiliaryDataProvider;
    private final m0<CampaignDTO> hubCampaignLiveQuery;
    private String impressionContentList;
    private boolean isErrorScreenAnalyticsSent;
    private final p0<List<CardViewItem<?>>> modules;
    private final to.b<String> navigateWithDeepLink;
    private final p0<PageContent> pageContent;
    private final r0<ScrollTabAction> scrollToTopTrigger;
    private final e20.p segmentationHelper;
    private final p0<TabColors> tabColors;
    private final r0<Integer> tabPosition;
    private List<TabView> tabViews;
    private final p0<List<TabView>> tabs;
    private String trackModulesImpressionOrder;
    private final m0<ErrorScreen> unauthorizedUserContent;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.hubcampaign.z$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJF\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/z$b;", "", "Lcom/disney/wdpro/facility/flex/CampaignDTO;", "campaign", "", "", "brazeSegmentationIds", "", "isAuthorized", "Lcom/disney/wdpro/park/hubcampaign/a;", "auxiliaryCampaignData", "<init>", "(Lcom/disney/wdpro/facility/flex/CampaignDTO;Ljava/util/List;Ljava/lang/Boolean;Lcom/disney/wdpro/park/hubcampaign/a;)V", "a", "(Lcom/disney/wdpro/facility/flex/CampaignDTO;Ljava/util/List;Ljava/lang/Boolean;Lcom/disney/wdpro/park/hubcampaign/a;)Lcom/disney/wdpro/park/hubcampaign/z$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/flex/CampaignDTO;", "d", "()Lcom/disney/wdpro/facility/flex/CampaignDTO;", "Ljava/util/List;", "c", "()Ljava/util/List;", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/park/hubcampaign/a;", "getAuxiliaryCampaignData", "()Lcom/disney/wdpro/park/hubcampaign/a;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PageContent {
        private final AuxiliaryHubCampaignData auxiliaryCampaignData;
        private final List<String> brazeSegmentationIds;
        private final CampaignDTO campaign;
        private final Boolean isAuthorized;

        public PageContent() {
            this(null, null, null, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PageContent b(PageContent pageContent, CampaignDTO campaignDTO, List list, Boolean bool, AuxiliaryHubCampaignData auxiliaryHubCampaignData, int i, Object obj) {
            if ((i & 1) != 0) {
                campaignDTO = pageContent.campaign;
            }
            if ((i & 2) != 0) {
                list = pageContent.brazeSegmentationIds;
            }
            if ((i & 4) != 0) {
                bool = pageContent.isAuthorized;
            }
            if ((i & 8) != 0) {
                auxiliaryHubCampaignData = pageContent.auxiliaryCampaignData;
            }
            return pageContent.a(campaignDTO, list, bool, auxiliaryHubCampaignData);
        }

        public final PageContent a(CampaignDTO campaign, List<String> brazeSegmentationIds, Boolean isAuthorized, AuxiliaryHubCampaignData auxiliaryCampaignData) {
            return new PageContent(campaign, brazeSegmentationIds, isAuthorized, auxiliaryCampaignData);
        }

        public final List<String> c() {
            return this.brazeSegmentationIds;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final CampaignDTO getCampaign() {
            return this.campaign;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Boolean getIsAuthorized() {
            return this.isAuthorized;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageContent)) {
                return false;
            }
            PageContent pageContent = (PageContent) other;
            return Intrinsics.areEqual(this.campaign, pageContent.campaign) && Intrinsics.areEqual(this.brazeSegmentationIds, pageContent.brazeSegmentationIds) && Intrinsics.areEqual(this.isAuthorized, pageContent.isAuthorized) && Intrinsics.areEqual(this.auxiliaryCampaignData, pageContent.auxiliaryCampaignData);
        }

        public int hashCode() {
            CampaignDTO campaignDTO = this.campaign;
            int iHashCode = (campaignDTO == null ? 0 : campaignDTO.hashCode()) * 31;
            List<String> list = this.brazeSegmentationIds;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            Boolean bool = this.isAuthorized;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            AuxiliaryHubCampaignData auxiliaryHubCampaignData = this.auxiliaryCampaignData;
            return iHashCode3 + (auxiliaryHubCampaignData != null ? auxiliaryHubCampaignData.hashCode() : 0);
        }

        public String toString() {
            return "PageContent(campaign=" + this.campaign + ", brazeSegmentationIds=" + this.brazeSegmentationIds + ", isAuthorized=" + this.isAuthorized + ", auxiliaryCampaignData=" + this.auxiliaryCampaignData + ")";
        }

        public PageContent(CampaignDTO campaignDTO, List<String> list, Boolean bool, AuxiliaryHubCampaignData auxiliaryHubCampaignData) {
            this.campaign = campaignDTO;
            this.brazeSegmentationIds = list;
            this.isAuthorized = bool;
            this.auxiliaryCampaignData = auxiliaryHubCampaignData;
        }

        public /* synthetic */ PageContent(CampaignDTO campaignDTO, List list, Boolean bool, AuxiliaryHubCampaignData auxiliaryHubCampaignData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : campaignDTO, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : auxiliaryHubCampaignData);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/support/flex/BackgroundColors;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$background$1$1", f = "HubCampaignViewModel.kt", i = {0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {132, 133}, m = "invokeSuspend", n = {"$this$liveData", "$this$liveData", "backgroundUI"}, s = {"L$0", "L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class c extends SuspendLambda implements Function2<n0<BackgroundColors>, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageContent $it;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/flex/BackgroundColors;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/support/flex/BackgroundColors;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$background$1$1$backgroundUI$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super BackgroundColors>, Object> {
            final /* synthetic */ PageContent $it;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(PageContent pageContent, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$it = pageContent;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$it, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                CampaignDTO campaign;
                BackgroundDTO background;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PageContent pageContent = this.$it;
                if (pageContent == null || (campaign = pageContent.getCampaign()) == null || (background = campaign.getBackground()) == null) {
                    return null;
                }
                return v80.i.f(background);
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super BackgroundColors> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PageContent pageContent, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$it = pageContent;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<BackgroundColors> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = z.this.new c(this.$it, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
        
            if (r0.emit(r8, r7) == r1) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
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
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0Var = z.this.coroutineDispatcher;
            a aVar = new a(this.$it, null);
            this.L$0 = n0Var;
            this.label = 1;
            obj = kotlinx.coroutines.i.g(l0Var, aVar, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            BackgroundColors backgroundColors = (BackgroundColors) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(backgroundColors);
            this.label = 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/n0;", "", "", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$brazeSegmentationIds$1$1", f = "HubCampaignViewModel.kt", i = {0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {444, 447}, m = "invokeSuspend", n = {"$this$liveData", "$this$liveData", "brazeSegmentationIds"}, s = {"L$0", "L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class d extends SuspendLambda implements Function2<n0<List<? extends String>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$brazeSegmentationIds$1$1$brazeSegmentationIds$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super List<? extends String>>, Object> {
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z zVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = zVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.segmentationHelper.b(e20.p.a.BRAZE_HUB);
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super List<String>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<List<String>> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = z.this.new d(continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
        
            if (r0.emit(r8, r7) == r1) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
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
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0Var = z.this.coroutineDispatcher;
            a aVar = new a(z.this, null);
            this.L$0 = n0Var;
            this.label = 1;
            obj = kotlinx.coroutines.i.g(l0Var, aVar, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            List list = (List) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
            this.label = 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$buildCardsImpressionOrder$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$buildCardsImpressionOrder$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $firstVisiblePosition;
        final /* synthetic */ int $lastVisiblePosition;
        final /* synthetic */ int $tabPosition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, int i2, int i3, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$tabPosition = i;
            this.$firstVisiblePosition = i2;
            this.$lastVisiblePosition = i3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new e(this.$tabPosition, this.$firstVisiblePosition, this.$lastVisiblePosition, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0082  */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = z.this.filteredTabs.get();
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            List list = (List) CollectionsKt.getOrNull((List) obj2, this.$tabPosition);
            if (list != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    int i = this.$firstVisiblePosition;
                    int i2 = this.$lastVisiblePosition;
                    z zVar = z.this;
                    if (i <= i2) {
                        while (true) {
                            ModuleDTO moduleDTO = (ModuleDTO) CollectionsKt.getOrNull(list, i);
                            if (moduleDTO != null) {
                                String analyticsListValue = moduleDTO.getAnalyticsListValue();
                                if (analyticsListValue == null) {
                                    analyticsListValue = "Undefined:Undefined:Undefined";
                                }
                                String string = zVar.trackModulesImpressionOrder;
                                if (string == null) {
                                    StringBuilder sb = new StringBuilder();
                                    StringsKt.append(sb, new Object[]{Boxing.boxInt(i + 1), Boxing.boxChar(':'), analyticsListValue});
                                    string = sb.toString();
                                } else {
                                    if (!StringsKt.contains$default(string, analyticsListValue, false, 2, (Object) null) || Intrinsics.areEqual(string, "Undefined:Undefined:Undefined")) {
                                        StringBuilder sb2 = new StringBuilder();
                                        StringsKt.append(sb2, new Object[]{string, Boxing.boxChar(','), Boxing.boxInt(i + 1), Boxing.boxChar(':'), analyticsListValue});
                                        string = sb2.toString();
                                    }
                                    if (string == null) {
                                        StringBuilder sb3 = new StringBuilder();
                                        StringsKt.append(sb3, new Object[]{Boxing.boxInt(i + 1), Boxing.boxChar(':'), analyticsListValue});
                                        string = sb3.toString();
                                    }
                                }
                                zVar.trackModulesImpressionOrder = string;
                            }
                            if (i == i2) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$filteredDataModules$1$1$1", f = "HubCampaignViewModel.kt", i = {0, 0, 0, 0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {251, 271}, m = "invokeSuspend", n = {"$this$launch", "filteredCampaignModules", "filteredCampaignTabs", "filteredCampaignTabsModules", "$this$launch", "filteredCampaignModules", "filteredCampaignTabs", "filteredCampaignTabsModules", "emit", "tabsAreNotEmpty"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CampaignDTO $flex;
        final /* synthetic */ List<String> $segmentation;
        final /* synthetic */ p0<Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>>> $this_apply;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ z this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$filteredDataModules$1$1$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$filteredDataModules$1$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<List<ModuleDTO>> $filteredCampaignModules;
            final /* synthetic */ List<String> $segmentation;
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z zVar, Ref.ObjectRef<List<ModuleDTO>> objectRef, List<String> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = zVar;
                this.$filteredCampaignModules = objectRef;
                this.$segmentation = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$filteredCampaignModules, this.$segmentation, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CampaignDTO campaignDTO = this.this$0.campaign;
                if (campaignDTO == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("campaign");
                    campaignDTO = null;
                }
                if (!this.this$0.appVersionUtils.c(campaignDTO.getMinAppVersion(), campaignDTO.getMaxAppVersion())) {
                    campaignDTO = null;
                }
                List modules = campaignDTO != null ? campaignDTO.getModules() : null;
                if (modules == null) {
                    modules = CollectionsKt.emptyList();
                }
                this.$filteredCampaignModules.element = CollectionsKt.toMutableList(this.this$0.A0(this.$segmentation, modules));
                this.this$0.filteredTabs.set(CollectionsKt.listOf(this.$filteredCampaignModules.element));
                this.this$0.hubCampaignAuxiliaryDataProvider.f((List) this.$filteredCampaignModules.element);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$filteredDataModules$1$1$1$2", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$filteredDataModules$1$1$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,645:1\n1#2:646\n1222#3,2:647\n1252#3,4:649\n1563#3:660\n1634#3,3:661\n488#4,7:653\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$filteredDataModules$1$1$1$2\n*L\n240#1:647,2\n240#1:649,4\n244#1:660\n244#1:661,3\n241#1:653,7\n*E\n"})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<Map<CampaignDTO, List<ModuleDTO>>> $filteredCampaignTabs;
            final /* synthetic */ Ref.ObjectRef<List<List<ModuleDTO>>> $filteredCampaignTabsModules;
            final /* synthetic */ CampaignDTO $flex;
            final /* synthetic */ List<String> $segmentation;
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Ref.ObjectRef<Map<CampaignDTO, List<ModuleDTO>>> objectRef, CampaignDTO campaignDTO, Ref.ObjectRef<List<List<ModuleDTO>>> objectRef2, z zVar, List<String> list, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$filteredCampaignTabs = objectRef;
                this.$flex = campaignDTO;
                this.$filteredCampaignTabsModules = objectRef2;
                this.this$0 = zVar;
                this.$segmentation = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$filteredCampaignTabs, this.$flex, this.$filteredCampaignTabsModules, this.this$0, this.$segmentation, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                CampaignDTO campaignDTO;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<Map<CampaignDTO, List<ModuleDTO>>> objectRef = this.$filteredCampaignTabs;
                List tabOrder = this.$flex.getTabOrder();
                z zVar = this.this$0;
                bp.a aVar = zVar.appVersionUtils;
                CampaignDTO campaignDTO2 = zVar.campaign;
                if (campaignDTO2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("campaign");
                    campaignDTO2 = null;
                }
                String minAppVersion = campaignDTO2.getMinAppVersion();
                CampaignDTO campaignDTO3 = zVar.campaign;
                if (campaignDTO3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("campaign");
                    campaignDTO3 = null;
                }
                if (!aVar.c(minAppVersion, campaignDTO3.getMaxAppVersion())) {
                    tabOrder = null;
                }
                if (tabOrder == null) {
                    tabOrder = CollectionsKt.emptyList();
                }
                List<String> listFilterNotNull = CollectionsKt.filterNotNull(tabOrder);
                CampaignDTO campaignDTO4 = this.$flex;
                z zVar2 = this.this$0;
                List<String> list = this.$segmentation;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10)), 16));
                for (String str : listFilterNotNull) {
                    Map tabs = campaignDTO4.getTabs();
                    CampaignDTO campaignDTO5 = tabs != null ? (CampaignDTO) tabs.get(str) : null;
                    Map tabs2 = campaignDTO4.getTabs();
                    linkedHashMap.put(campaignDTO5, zVar2.A0(list, (tabs2 == null || (campaignDTO = (CampaignDTO) tabs2.get(str)) == null) ? null : campaignDTO.getModules()));
                }
                z zVar3 = this.this$0;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    CampaignDTO campaignDTO6 = (CampaignDTO) entry.getKey();
                    if (campaignDTO6 != null && zVar3.appVersionUtils.c(campaignDTO6.getMinAppVersion(), campaignDTO6.getMaxAppVersion())) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                objectRef.element = linkedHashMap2;
                Ref.ObjectRef<List<List<ModuleDTO>>> objectRef2 = this.$filteredCampaignTabsModules;
                Collection<List<ModuleDTO>> collectionValues = ((Map) this.$filteredCampaignTabs.element).values();
                z zVar4 = this.this$0;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
                for (List<ModuleDTO> list2 : collectionValues) {
                    zVar4.hubCampaignAuxiliaryDataProvider.f(list2);
                    arrayList.add(list2);
                }
                this.this$0.filteredTabs.set(arrayList);
                objectRef2.element = arrayList;
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$filteredDataModules$1$1$1$3", f = "HubCampaignViewModel.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>> $emit;
            final /* synthetic */ p0<Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>>> $this_apply;
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(z zVar, p0<Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>>> p0Var, Triple<String, ? extends List<ModuleDTO>, ? extends Map<CampaignDTO, ? extends List<ModuleDTO>>> triple, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = zVar;
                this.$this_apply = p0Var;
                this.$emit = triple;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, this.$this_apply, this.$emit, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kn0.g gVar = this.this$0.awaitChannel;
                    Unit unit = Unit.INSTANCE;
                    this.label = 1;
                    if (gVar.o(unit, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$this_apply.setValue(this.$emit);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(CampaignDTO campaignDTO, z zVar, List<String> list, p0<Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>>> p0Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$flex = campaignDTO;
            this.this$0 = zVar;
            this.$segmentation = list;
            this.$this_apply = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.$flex, this.this$0, this.$segmentation, this.$this_apply, continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00d2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:20:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:22:0x00de  */
        /* JADX WARN: Code duplicated, block: B:23:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:26:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:28:0x010c  */
        /* JADX WARN: Code duplicated, block: B:30:0x0116  */
        /* JADX WARN: Code duplicated, block: B:32:0x0120  */
        /* JADX WARN: Code duplicated, block: B:33:0x0125  */
        /* JADX WARN: Code duplicated, block: B:35:0x0131  */
        /* JADX WARN: Code duplicated, block: B:37:0x013b  */
        /* JADX WARN: Code duplicated, block: B:38:0x0140  */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0181, code lost:
        
            if (kotlinx.coroutines.i.g(r9, r11, r20) == r1) goto L42;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Ref.ObjectRef objectRef3;
            boolean zIsEmpty;
            int i;
            Triple triple;
            BackgroundDTO background;
            String shadowColor;
            BackgroundDTO background2;
            String shadowColor2;
            BackgroundDTO background3;
            String shadowColor3;
            CampaignDTO campaignDTO;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    objectRef3 = (Ref.ObjectRef) this.L$3;
                    objectRef2 = (Ref.ObjectRef) this.L$2;
                    objectRef = (Ref.ObjectRef) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    zIsEmpty = ((Collection) objectRef3.element).isEmpty();
                    i = !zIsEmpty ? 1 : 0;
                    if (((Collection) objectRef.element).isEmpty() || !zIsEmpty) {
                        if (zIsEmpty) {
                            background3 = this.$flex.getBackground();
                            if (background3 != null) {
                                shadowColor3 = background3.getShadowColor();
                            } else {
                                shadowColor3 = null;
                            }
                            ArrayList arrayList = new ArrayList();
                            campaignDTO = this.this$0.campaign;
                            if (campaignDTO == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("campaign");
                                campaignDTO = null;
                            }
                            triple = new Triple(shadowColor3, arrayList, MapsKt.mapOf(TuplesKt.to(campaignDTO, new ArrayList((Collection) objectRef.element))));
                        } else if (((Map) objectRef2.element).size() == 1) {
                            background2 = this.$flex.getBackground();
                            if (background2 != null) {
                                shadowColor2 = background2.getShadowColor();
                            } else {
                                shadowColor2 = null;
                            }
                            triple = new Triple(shadowColor2, new ArrayList(), objectRef2.element);
                        } else {
                            background = this.$flex.getBackground();
                            if (background != null) {
                                shadowColor = background.getShadowColor();
                            } else {
                                shadowColor = null;
                            }
                            triple = new Triple(shadowColor, objectRef.element, objectRef2.element);
                        }
                        CoroutineContext coroutineContext = s1.a(this.this$0).getCoroutineContext();
                        c cVar = new c(this.this$0, this.$this_apply, triple, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(triple);
                        this.I$0 = i;
                        this.label = 2;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$flex != null) {
                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                objectRef4.element = new ArrayList();
                Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                objectRef5.element = MapsKt.emptyMap();
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                objectRef6.element = CollectionsKt.emptyList();
                List listListOf = CollectionsKt.listOf(new w0[]{kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(this.this$0, objectRef4, this.$segmentation, null), 3, (Object) null), kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(objectRef5, this.$flex, objectRef6, this.this$0, this.$segmentation, null), 3, (Object) null)});
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = objectRef4;
                this.L$2 = objectRef5;
                this.L$3 = objectRef6;
                this.label = 1;
                if (kotlinx.coroutines.f.a(listListOf, this) != coroutine_suspended) {
                    objectRef = objectRef4;
                    objectRef2 = objectRef5;
                    objectRef3 = objectRef6;
                    zIsEmpty = ((Collection) objectRef3.element).isEmpty();
                    i = !zIsEmpty ? 1 : 0;
                    if (((Collection) objectRef.element).isEmpty()) {
                        if (zIsEmpty) {
                            background3 = this.$flex.getBackground();
                            if (background3 != null) {
                                shadowColor3 = background3.getShadowColor();
                            } else {
                                shadowColor3 = null;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            campaignDTO = this.this$0.campaign;
                            if (campaignDTO == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("campaign");
                                campaignDTO = null;
                            }
                            triple = new Triple(shadowColor3, arrayList2, MapsKt.mapOf(TuplesKt.to(campaignDTO, new ArrayList((Collection) objectRef.element))));
                        } else if (((Map) objectRef2.element).size() == 1) {
                            background2 = this.$flex.getBackground();
                            if (background2 != null) {
                                shadowColor2 = background2.getShadowColor();
                            } else {
                                shadowColor2 = null;
                            }
                            triple = new Triple(shadowColor2, new ArrayList(), objectRef2.element);
                        } else {
                            background = this.$flex.getBackground();
                            if (background != null) {
                                shadowColor = background.getShadowColor();
                            } else {
                                shadowColor = null;
                            }
                            triple = new Triple(shadowColor, objectRef.element, objectRef2.element);
                        }
                        CoroutineContext coroutineContext2 = s1.a(this.this$0).getCoroutineContext();
                        c cVar2 = new c(this.this$0, this.$this_apply, triple, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(triple);
                        this.I$0 = i;
                        this.label = 2;
                    } else {
                        if (zIsEmpty) {
                            background3 = this.$flex.getBackground();
                            if (background3 != null) {
                                shadowColor3 = background3.getShadowColor();
                            } else {
                                shadowColor3 = null;
                            }
                            ArrayList arrayList3 = new ArrayList();
                            campaignDTO = this.this$0.campaign;
                            if (campaignDTO == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("campaign");
                                campaignDTO = null;
                            }
                            triple = new Triple(shadowColor3, arrayList3, MapsKt.mapOf(TuplesKt.to(campaignDTO, new ArrayList((Collection) objectRef.element))));
                        } else if (((Map) objectRef2.element).size() == 1) {
                            background2 = this.$flex.getBackground();
                            if (background2 != null) {
                                shadowColor2 = background2.getShadowColor();
                            } else {
                                shadowColor2 = null;
                            }
                            triple = new Triple(shadowColor2, new ArrayList(), objectRef2.element);
                        } else {
                            background = this.$flex.getBackground();
                            if (background != null) {
                                shadowColor = background.getShadowColor();
                            } else {
                                shadowColor = null;
                            }
                            triple = new Triple(shadowColor, objectRef.element, objectRef2.element);
                        }
                        CoroutineContext coroutineContext3 = s1.a(this.this$0).getCoroutineContext();
                        c cVar3 = new c(this.this$0, this.$this_apply, triple, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(triple);
                        this.I$0 = i;
                        this.label = 2;
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$getHubListContent$2", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$getHubListContent$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,645:1\n1#2:646\n1878#3,3:647\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$getHubListContent$2\n*L\n539#1:647,3\n*E\n"})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
        final /* synthetic */ int $tabPosition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$tabPosition = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new g(this.$tabPosition, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object obj2 = z.this.filteredTabs.get();
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            List list = (List) CollectionsKt.getOrNull((List) obj2, this.$tabPosition);
            if (list != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    int i = 0;
                    for (Object obj3 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String analyticsListValue = ((ModuleDTO) obj3).getAnalyticsListValue();
                        if (analyticsListValue == null) {
                            analyticsListValue = "Undefined:Undefined:Undefined";
                        }
                        String str = i2 + ":" + analyticsListValue;
                        String string = (String) objectRef.element;
                        if (string != null) {
                            if (!StringsKt.contains$default(string, str, false, 2, (Object) null)) {
                                StringBuilder sb = new StringBuilder();
                                StringsKt.append(sb, new Object[]{string, Boxing.boxChar(','), str});
                                string = sb.toString();
                            }
                            if (string != null) {
                                str = string;
                            }
                        }
                        objectRef.element = str;
                        i = i2;
                    }
                }
            }
            return objectRef.element;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$goToTabBy$1", f = "HubCampaignViewModel.kt", i = {0, 0, 0}, l = {612}, m = "invokeSuspend", n = {"tabOrder", "tabIndex", "size"}, s = {"L$0", "I$0", "I$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$goToTabBy$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,645:1\n360#2,7:646\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$goToTabBy$1\n*L\n609#1:646,7\n*E\n"})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $position;
        final /* synthetic */ String $tabID;
        int I$0;
        int I$1;
        Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$goToTabBy$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $tabIndex;
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z zVar, int i, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = zVar;
                this.$tabIndex = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$tabIndex, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.tabPosition.setValue(Boxing.boxInt(this.$tabIndex));
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Integer num, String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$position = num;
            this.$tabID = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new h(this.$position, this.$tabID, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0041 A[PHI: r3
  0x0041: PHI (r3v7 java.lang.Integer) = (r3v0 java.lang.Integer), (r3v2 java.lang.Integer) binds: [B:16:0x003f, B:29:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CampaignDTO campaignDTO = z.this.campaign;
                if (campaignDTO == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("campaign");
                    campaignDTO = null;
                }
                List tabOrder = campaignDTO.getTabOrder();
                List listFilterNotNull = tabOrder != null ? CollectionsKt.filterNotNull(tabOrder) : null;
                Integer numBoxInt = this.$position;
                if (numBoxInt == null) {
                    if (listFilterNotNull != null) {
                        String str = this.$tabID;
                        Iterator it = listFilterNotNull.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = -1;
                                break;
                            }
                            if (Intrinsics.areEqual((String) it.next(), str)) {
                                break;
                            }
                            i2++;
                        }
                        numBoxInt = Boxing.boxInt(i2);
                    } else {
                        numBoxInt = null;
                    }
                    if (numBoxInt != null) {
                        iIntValue = numBoxInt.intValue();
                    } else {
                        iIntValue = -1;
                    }
                } else {
                    iIntValue = numBoxInt.intValue();
                }
                int size = listFilterNotNull != null ? listFilterNotNull.size() : -1;
                if (iIntValue >= 0 && iIntValue < size) {
                    CoroutineContext coroutineContext = s1.a(z.this).getCoroutineContext();
                    a aVar = new a(z.this, iIntValue, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(listFilterNotNull);
                    this.I$0 = iIntValue;
                    this.I$1 = size;
                    this.label = 1;
                    if (kotlinx.coroutines.i.g(coroutineContext, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$handleAction$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$handleAction$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,645:1\n1#2:646\n561#3:647\n546#3,6:648\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$handleAction$1\n*L\n350#1:647\n350#1:648,6\n*E\n"})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $analytics;
        int label;
        final /* synthetic */ z this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Map<String, String> map, z zVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$analytics = map;
            this.this$0 = zVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.$analytics, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map<String, String> map = this.$analytics;
            if (map != null) {
                String str = map.get("action");
                if (str == null || StringsKt.isBlank(str)) {
                    map = null;
                }
                if (map != null) {
                    z zVar = this.this$0;
                    Map<String, String> map2 = this.$analytics;
                    qm.j jVar = zVar.analyticsHelper;
                    String str2 = map2.get("action");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "action")) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    jVar.b(str2, linkedHashMap);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$handleActionDeeplink$1", f = "HubCampaignViewModel.kt", i = {0}, l = {374}, m = "invokeSuspend", n = {"uriLink"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$handleActionDeeplink$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,645:1\n29#2:646\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$handleActionDeeplink$1\n*L\n363#1:646\n*E\n"})
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.DeepLink $action;
        Object L$0;
        int label;
        final /* synthetic */ z this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$handleActionDeeplink$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Action.DeepLink $action;
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z zVar, Action.DeepLink deepLink, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = zVar;
                this.$action = deepLink;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$action, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.navigateWithDeepLink.setValue(this.$action.getUrl());
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Action.DeepLink deepLink, z zVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$action = deepLink;
            this.this$0 = zVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.$action, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Uri uri = Uri.parse(this.$action.getUrl());
                bp.x.n(this.this$0.context, "hubvideosource", Intrinsics.areEqual(uri.getHost(), h0.FULLSCREEN.getLink()));
                CoroutineContext coroutineContext = s1.a(this.this$0).getCoroutineContext();
                a aVar = new a(this.this$0, this.$action, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$header$1$1$1", f = "HubCampaignViewModel.kt", i = {MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, 2}, l = {203, AdapterConstants.MMDP_CALLOUT_VIEW_TYPE, AdapterConstants.MMDP_CALLOUT_VIEW_TYPE}, m = "invokeSuspend", n = {"header", "header"}, s = {"L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$header$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CampaignDTO $campaignDTO;
        final /* synthetic */ p0<AnimatedImageCardItem> $this_apply;
        Object L$0;
        Object L$1;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$header$1$1$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ AnimatedImageCardItem $header;
            final /* synthetic */ p0<AnimatedImageCardItem> $this_apply;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p0<AnimatedImageCardItem> p0Var, AnimatedImageCardItem animatedImageCardItem, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$this_apply = p0Var;
                this.$header = animatedImageCardItem;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$this_apply, this.$header, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$this_apply.setValue(this.$header);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(CampaignDTO campaignDTO, p0<AnimatedImageCardItem> p0Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.$campaignDTO = campaignDTO;
            this.$this_apply = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new k(this.$campaignDTO, this.$this_apply, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0063  */
        /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r2, r7) == r0) goto L42;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            AnimatedImageCardItem animatedImageCardItem;
            ModuleDTO header;
            AnimatedImageCardItem animatedImageCardItem2;
            ModuleDTO header2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kn0.g gVar = z.this.awaitChannel;
                    this.label = 1;
                    if (gVar.m(this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                CampaignDTO campaignDTO = this.$campaignDTO;
                if (campaignDTO == null || (header2 = campaignDTO.getHeader()) == null) {
                    animatedImageCardItem2 = null;
                } else {
                    CardItem cardItemU = z.this.flexMapper.u(header2);
                    if (cardItemU instanceof AnimatedImageCardItem) {
                        animatedImageCardItem2 = (AnimatedImageCardItem) cardItemU;
                    } else {
                        animatedImageCardItem2 = null;
                    }
                }
                CoroutineContext coroutineContext = s1.a(z.this).getCoroutineContext();
                a aVar = new a(this.$this_apply, animatedImageCardItem2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(animatedImageCardItem2);
                this.label = 2;
            } catch (Throwable th2) {
                CampaignDTO campaignDTO2 = this.$campaignDTO;
                if (campaignDTO2 == null || (header = campaignDTO2.getHeader()) == null) {
                    animatedImageCardItem = null;
                } else {
                    CardItem cardItemU2 = z.this.flexMapper.u(header);
                    if (cardItemU2 instanceof AnimatedImageCardItem) {
                        animatedImageCardItem = (AnimatedImageCardItem) cardItemU2;
                    } else {
                        animatedImageCardItem = null;
                    }
                }
                CoroutineContext coroutineContext2 = s1.a(z.this).getCoroutineContext();
                a aVar2 = new a(this.$this_apply, animatedImageCardItem, null);
                this.L$0 = th2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(animatedImageCardItem);
                this.label = 3;
                if (kotlinx.coroutines.i.g(coroutineContext2, aVar2, this) != coroutine_suspended) {
                    throw th2;
                }
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/facility/flex/CampaignDTO;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$hubCampaignLiveQuery$1$1", f = "HubCampaignViewModel.kt", i = {0}, l = {88}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class l extends SuspendLambda implements Function2<n0<CampaignDTO>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<CampaignDTO> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = z.this.new l(this.$id, continuation);
            lVar.L$0 = obj;
            return lVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z.this.crashHelper.trackTimedActionStart("hubLoadTime", MapsKt.emptyMap());
                m0 m0VarC = androidx.lifecycle.q.c(jp.b.H(z.this.arcFlow, Reflection.getOrCreateKotlinClass(CampaignDTO.class), "HUB", this.$id, (Query) null, 8, (Object) null), (CoroutineContext) null, 0L, 3, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (n0Var.a(m0VarC, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$isAuthorizedUser$1$1", f = "HubCampaignViewModel.kt", i = {0}, l = {430}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class m extends SuspendLambda implements Function2<n0<Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CampaignDTO $it;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$isAuthorizedUser$1$1$1", f = "HubCampaignViewModel.kt", i = {0, 0}, l = {434}, m = "invokeSuspend", n = {"it", "$i$a$-also-HubCampaignViewModel$isAuthorizedUser$1$1$1$2"}, s = {"Z$0", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ n0<Boolean> $$this$liveData;
            final /* synthetic */ CampaignDTO $it;
            int I$0;
            Object L$0;
            boolean Z$0;
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(CampaignDTO campaignDTO, z zVar, n0<Boolean> n0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$it = campaignDTO;
                this.this$0 = zVar;
                this.$$this$liveData = n0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$it, this.this$0, this.$$this$liveData, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                String segmentationId;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CampaignDTO campaignDTO = this.$it;
                    Boolean boolBoxBoolean = Boxing.boxBoolean((campaignDTO == null || (segmentationId = campaignDTO.getSegmentationId()) == null) ? true : this.this$0.segmentationHelper.b(e20.p.a.PROFILE_AFFILIATIONS).contains(segmentationId));
                    n0<Boolean> n0Var = this.$$this$liveData;
                    boolean zBooleanValue = boolBoxBoolean.booleanValue();
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(zBooleanValue);
                    this.L$0 = boolBoxBoolean;
                    this.Z$0 = zBooleanValue;
                    this.I$0 = 0;
                    this.label = 1;
                    if (n0Var.emit(boolBoxBoolean2, this) == coroutine_suspended) {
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

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(CampaignDTO campaignDTO, Continuation<? super m> continuation) {
            super(2, continuation);
            this.$it = campaignDTO;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<Boolean> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m mVar = z.this.new m(this.$it, continuation);
            mVar.L$0 = obj;
            return mVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0Var = z.this.coroutineDispatcher;
                a aVar = new a(this.$it, z.this, n0Var, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0Var, aVar, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$modules$1$1$1", f = "HubCampaignViewModel.kt", i = {0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {312, 313}, m = "invokeSuspend", n = {"list", "list", "modules"}, s = {"L$0", "L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$modules$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n295#2,2:646\n1#3:648\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$modules$1$1$1\n*L\n309#1:646,2\n*E\n"})
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>> $it;
        final /* synthetic */ p0<List<CardViewItem<?>>> $this_apply;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ z this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$modules$1$1$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<CardViewItem<?>> $modules;
            final /* synthetic */ p0<List<CardViewItem<?>>> $this_apply;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p0<List<CardViewItem<?>>> p0Var, List<? extends CardViewItem<?>> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$this_apply = p0Var;
                this.$modules = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$this_apply, this.$modules, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$this_apply.setValue(this.$modules);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(Triple<String, ? extends List<ModuleDTO>, ? extends Map<CampaignDTO, ? extends List<ModuleDTO>>> triple, z zVar, p0<List<CardViewItem<?>>> p0Var, Continuation<? super n> continuation) {
            super(2, continuation);
            this.$it = triple;
            this.this$0 = zVar;
            this.$this_apply = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.$it, this.this$0, this.$this_apply, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x006f  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b5, code lost:
        
            if (kotlinx.coroutines.i.g(r3, r5, r7) == r0) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List listEmptyList;
            List list;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    List list2 = (List) obj;
                    CoroutineContext coroutineContext = s1.a(this.this$0).getCoroutineContext();
                    a aVar = new a(this.$this_apply, list2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list2);
                    this.label = 2;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$it.getSecond() != null) {
                List list3 = (List) this.$it.getSecond();
                if (list3 != null) {
                    Iterator it = list3.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ModuleDTO) next).getTemplateId(), CardItem.Template.HUB_COPY.getId()));
                    ModuleDTO moduleDTO = (ModuleDTO) next;
                    if (moduleDTO != null) {
                        listEmptyList = CollectionsKt.listOf(moduleDTO);
                    } else {
                        listEmptyList = null;
                    }
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                list = listEmptyList;
                z zVar = this.this$0;
                String str = (String) this.$it.getFirst();
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                this.label = 1;
                obj = zVar.l1(str, list, this);
                if (obj != coroutine_suspended) {
                    List list4 = (List) obj;
                    CoroutineContext coroutineContext2 = s1.a(this.this$0).getCoroutineContext();
                    a aVar2 = new a(this.$this_apply, list4, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list4);
                    this.label = 2;
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class o implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        o(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$tabColors$1$1$1", f = "HubCampaignViewModel.kt", i = {0, 0, 0, 0, 0}, l = {152}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "activeColors", "inactiveColors", "colors", "$i$a$-apply-HubCampaignViewModel$tabColors$1$1$1$1"}, s = {"L$1", "L$2", "L$3", "L$4", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class p extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageContent $pageContent;
        final /* synthetic */ p0<TabColors> $this_apply;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ z this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$tabColors$1$1$1$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ TabColors $colors;
            final /* synthetic */ p0<TabColors> $this_apply;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p0<TabColors> p0Var, TabColors tabColors, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$this_apply = p0Var;
                this.$colors = tabColors;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$this_apply, this.$colors, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$this_apply.setValue(this.$colors);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(PageContent pageContent, z zVar, p0<TabColors> p0Var, Continuation<? super p> continuation) {
            super(2, continuation);
            this.$pageContent = pageContent;
            this.this$0 = zVar;
            this.$this_apply = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.$pageContent, this.this$0, this.$this_apply, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CampaignDTO campaign = this.$pageContent.getCampaign();
                if (campaign != null) {
                    z zVar = this.this$0;
                    p0<TabColors> p0Var = this.$this_apply;
                    ColorsDTO tabActive = campaign.getTabActive();
                    ColorsDTO tabInactive = campaign.getTabInactive();
                    TabColors tabColors = new TabColors(tabActive != null ? tabActive.getBackgroundColor() : null, tabInactive != null ? tabInactive.getBackgroundColor() : null, tabActive != null ? tabActive.getDividerColor() : null, tabInactive != null ? tabInactive.getDividerColor() : null, tabActive != null ? tabActive.getTextColor() : null, tabInactive != null ? tabInactive.getTextColor() : null);
                    CoroutineContext coroutineContext = s1.a(zVar).getCoroutineContext();
                    a aVar = new a(p0Var, tabColors, null);
                    this.L$0 = campaign;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(campaign);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(tabActive);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(tabInactive);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(tabColors);
                    this.I$0 = 0;
                    this.label = 1;
                    if (kotlinx.coroutines.i.g(coroutineContext, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$tabs$1$1$1", f = "HubCampaignViewModel.kt", i = {0}, l = {292}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class q extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>> $it;
        final /* synthetic */ p0<List<TabView>> $this_apply;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$tabs$1$1$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z zVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = zVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.crashHelper.trackTimedActionEnd("hubLoadTime");
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/support/dashboard/TabView;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$tabs$1$1$1$tabViews$1", f = "HubCampaignViewModel.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$tabs$1$1$1$tabViews$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super List<? extends TabView>>, Object> {
            final /* synthetic */ Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>> $it;
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(z zVar, Triple<String, ? extends List<ModuleDTO>, ? extends Map<CampaignDTO, ? extends List<ModuleDTO>>> triple, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = zVar;
                this.$it = triple;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$it, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    z zVar = this.this$0;
                    String str = (String) this.$it.getFirst();
                    Map map = (Map) this.$it.getThird();
                    this.label = 1;
                    obj = zVar.m1(str, map, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.b1((List) obj);
                return obj;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super List<TabView>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        q(p0<List<TabView>> p0Var, Triple<String, ? extends List<ModuleDTO>, ? extends Map<CampaignDTO, ? extends List<ModuleDTO>>> triple, Continuation<? super q> continuation) {
            super(2, continuation);
            this.$this_apply = p0Var;
            this.$it = triple;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            q qVar = z.this.new q(this.$this_apply, this.$it, continuation);
            qVar.L$0 = obj;
            return qVar;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0Var = z.this.coroutineDispatcher;
                b bVar = new b(z.this, this.$it, null);
                this.L$0 = p0Var;
                this.label = 1;
                obj = kotlinx.coroutines.i.g(l0Var, bVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$this_apply.setValue((List) obj);
            kotlinx.coroutines.i.d(p0Var, z.this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new a(z.this, null), 2, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$trackErrorScreenState$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$trackErrorScreenState$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
    static final class r extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        r(Continuation<? super r> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new r(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            DynamicAnalyticsDTO analytics;
            DynamicAnalytics dynamicAnalyticsE;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!z.this.isErrorScreenAnalyticsSent) {
                CampaignDTO campaignDTO = z.this.campaign;
                if (campaignDTO == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("campaign");
                    campaignDTO = null;
                }
                ErrorScreenDTO errorScreen = campaignDTO.getErrorScreen();
                if (errorScreen != null && (analytics = errorScreen.getAnalytics()) != null && (dynamicAnalyticsE = v80.i.e(analytics)) != null) {
                    z zVar = z.this;
                    String state = dynamicAnalyticsE.getState();
                    String str = StringsKt.isBlank(state) ? null : state;
                    qm.j jVar = zVar.analyticsHelper;
                    String simpleName = zVar.getClass().getSimpleName();
                    Map data = dynamicAnalyticsE.getData();
                    if (data == null) {
                        data = MapsKt.emptyMap();
                    }
                    jVar.d(str, simpleName, data);
                    zVar.isErrorScreenAnalyticsSent = true;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$trackHubState$1", f = "HubCampaignViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {498}, m = "invokeSuspend", n = {"analytics", "tabName", "tabDto", "tabKey", "state", "stateToSend", "$i$a$-let-HubCampaignViewModel$trackHubState$1$1"}, s = {"L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$trackHubState$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
    static final class s extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $tabPosition;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(int i, Continuation<? super s> continuation) {
            super(2, continuation);
            this.$tabPosition = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new s(this.$tabPosition, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0087  */
        /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
        public final Object invokeSuspend(Object obj) {
            DynamicAnalytics dynamicAnalyticsE;
            CampaignDTO campaignDTO;
            String text;
            TextDTO title;
            String strReplace;
            DynamicAnalytics dynamicAnalytics;
            String str;
            z zVar;
            DynamicAnalyticsDTO analytics;
            DynamicAnalytics dynamicAnalyticsE2;
            Map data;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CampaignDTO campaignDTO2 = z.this.campaign;
                String str2 = null;
                if (campaignDTO2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("campaign");
                    campaignDTO2 = null;
                }
                DynamicAnalyticsDTO analytics2 = campaignDTO2.getAnalytics();
                if (analytics2 != null && (dynamicAnalyticsE = v80.i.e(analytics2)) != null) {
                    z zVar2 = z.this;
                    int i2 = this.$tabPosition;
                    CampaignDTO campaignDTO3 = zVar2.campaign;
                    if (campaignDTO3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("campaign");
                        campaignDTO3 = null;
                    }
                    List tabOrder = campaignDTO3.getTabOrder();
                    String str3 = tabOrder != null ? (String) tabOrder.get(i2) : null;
                    if (str3 == null) {
                        campaignDTO = null;
                    } else {
                        CampaignDTO campaignDTO4 = zVar2.campaign;
                        if (campaignDTO4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("campaign");
                            campaignDTO4 = null;
                        }
                        Map tabs = campaignDTO4.getTabs();
                        if (tabs != null) {
                            campaignDTO = (CampaignDTO) tabs.get(str3);
                        } else {
                            campaignDTO = null;
                        }
                    }
                    if (campaignDTO == null || (analytics = campaignDTO.getAnalytics()) == null || (dynamicAnalyticsE2 = v80.i.e(analytics)) == null || (data = dynamicAnalyticsE2.getData()) == null || (text = (String) data.get("page.detailname")) == null) {
                        text = (campaignDTO == null || (title = campaignDTO.getTitle()) == null) ? null : title.getText();
                    }
                    if (text != null) {
                        String lowerCase = text.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (lowerCase != null) {
                            strReplace = new Regex("\\s+").replace(lowerCase, "");
                        } else {
                            strReplace = null;
                        }
                    } else {
                        strReplace = null;
                    }
                    if (strReplace == null || StringsKt.isBlank(strReplace)) {
                        strReplace = null;
                    }
                    if (strReplace != null) {
                        str2 = "/" + strReplace;
                    }
                    String str4 = str2 != null ? str2 : "";
                    String str5 = dynamicAnalyticsE.getState() + str4;
                    this.L$0 = zVar2;
                    this.L$1 = dynamicAnalyticsE;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(text);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(campaignDTO);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(str4);
                    this.L$6 = str5;
                    this.I$0 = 0;
                    this.label = 1;
                    Object objE0 = zVar2.E0(i2, this);
                    if (objE0 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dynamicAnalytics = dynamicAnalyticsE;
                    str = str5;
                    obj = objE0;
                    zVar = zVar2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$6;
            dynamicAnalytics = (DynamicAnalytics) this.L$1;
            zVar = (z) this.L$0;
            ResultKt.throwOnFailure(obj);
            String str6 = (String) obj;
            if (!Intrinsics.areEqual(zVar.impressionContentList, str6)) {
                zVar.impressionContentList = str6;
                Map mutableMap = MapsKt.toMutableMap(dynamicAnalytics.getData());
                mutableMap.put("s.list1", String.valueOf(zVar.impressionContentList));
                zVar.analyticsHelper.d(str, zVar.getClass().getSimpleName(), mutableMap);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$trackImpressionAnalyticsAction$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$trackImpressionAnalyticsAction$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
    static final class t extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new t(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            DynamicAnalytics dynamicAnalyticsE;
            Map mutableMap;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CampaignDTO campaignDTO = z.this.campaign;
            if (campaignDTO == null) {
                Intrinsics.throwUninitializedPropertyAccessException("campaign");
                campaignDTO = null;
            }
            DynamicAnalyticsDTO analytics = campaignDTO.getAnalytics();
            if (analytics != null && (dynamicAnalyticsE = v80.i.e(analytics)) != null) {
                z zVar = z.this;
                String impressionAction = dynamicAnalyticsE.getImpressionAction();
                if (StringsKt.isBlank(impressionAction)) {
                    impressionAction = null;
                }
                if (impressionAction != null) {
                    Map data = dynamicAnalyticsE.getData();
                    if (data.isEmpty()) {
                        data = null;
                    }
                    if (data != null && (mutableMap = MapsKt.toMutableMap(data)) != null && (str = zVar.trackModulesImpressionOrder) != null) {
                        mutableMap.put("s.list1", str);
                        zVar.analyticsHelper.b(impressionAction, mutableMap);
                        zVar.trackModulesImpressionOrder = null;
                    }
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$trackTabClickAnalytics$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$trackTabClickAnalytics$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,645:1\n1#2:646\n561#3:647\n546#3,6:648\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$trackTabClickAnalytics$1\n*L\n399#1:647\n399#1:648,6\n*E\n"})
    static final class u extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $tabPosition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(int i, Continuation<? super u> continuation) {
            super(2, continuation);
            this.$tabPosition = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new u(this.$tabPosition, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0059  */
        /* JADX WARN: Code duplicated, block: B:31:0x0065  */
        public final Object invokeSuspend(Object obj) {
            CampaignDTO campaignDTO;
            DynamicAnalyticsDTO analytics;
            DynamicAnalytics dynamicAnalyticsE;
            String str;
            List listFilterNotNull;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CampaignDTO campaignDTO2 = z.this.campaign;
            if (campaignDTO2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("campaign");
                campaignDTO2 = null;
            }
            Map tabs = campaignDTO2.getTabs();
            if (tabs == null) {
                campaignDTO = null;
            } else {
                if (tabs.isEmpty()) {
                    tabs = null;
                }
                if (tabs != null) {
                    CampaignDTO campaignDTO3 = z.this.campaign;
                    if (campaignDTO3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("campaign");
                        campaignDTO3 = null;
                    }
                    List tabOrder = campaignDTO3.getTabOrder();
                    if (tabOrder == null || (listFilterNotNull = CollectionsKt.filterNotNull(tabOrder)) == null) {
                        str = null;
                    } else {
                        if (listFilterNotNull.isEmpty()) {
                            listFilterNotNull = null;
                        }
                        if (listFilterNotNull != null) {
                            str = (String) listFilterNotNull.get(this.$tabPosition);
                        } else {
                            str = null;
                        }
                    }
                    if (str == null) {
                        str = "";
                    }
                    campaignDTO = (CampaignDTO) tabs.get(str);
                } else {
                    campaignDTO = null;
                }
            }
            if (campaignDTO != null && (analytics = campaignDTO.getAnalytics()) != null && (dynamicAnalyticsE = v80.i.e(analytics)) != null) {
                z zVar = z.this;
                String action = dynamicAnalyticsE.getAction();
                String str2 = StringsKt.isBlank(action) ? null : action;
                if (str2 != null) {
                    qm.j jVar = zVar.analyticsHelper;
                    Map data = dynamicAnalyticsE.getData();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : data.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "action")) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    jVar.b(str2, linkedHashMap);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel", f = "HubCampaignViewModel.kt", i = {0, 0}, l = {595}, m = "transformFilteredModulesCardItem", n = {"color", "filteredData"}, s = {"L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class v extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        v(Continuation<? super v> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return z.this.l1(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/support/dashboard/CardViewItem;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$transformFilteredModulesCardItem$2$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class w extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super CardViewItem<?>>, Object> {
        final /* synthetic */ String $color;
        final /* synthetic */ List<ModuleDTO> $filteredData;
        final /* synthetic */ int $index;
        final /* synthetic */ ModuleDTO $moduleDTO;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(int i, ModuleDTO moduleDTO, String str, List<ModuleDTO> list, Continuation<? super w> continuation) {
            super(2, continuation);
            this.$index = i;
            this.$moduleDTO = moduleDTO;
            this.$color = str;
            this.$filteredData = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new w(this.$index, this.$moduleDTO, this.$color, this.$filteredData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CardItem cardItemA = z.this.flexMapper.A(this.$index + 1, this.$moduleDTO, this.$color);
            if (cardItemA == null) {
                return null;
            }
            return CardViewItem.Companion.newInstance(z.this.z0(cardItemA, this.$index, this.$filteredData));
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super CardViewItem<?>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel", f = "HubCampaignViewModel.kt", i = {0, 0}, l = {585}, m = "transformFilteredModulesToTabViews", n = {"color", "filteredData"}, s = {"L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class x extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        x(Continuation<? super x> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return z.this.m1(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/dashboard/TabView;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/support/dashboard/TabView;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$transformFilteredModulesToTabViews$2$1", f = "HubCampaignViewModel.kt", i = {}, l = {579}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$transformFilteredModulesToTabViews$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,645:1\n1573#2:646\n1604#2,4:647\n*S KotlinDebug\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$transformFilteredModulesToTabViews$2$1\n*L\n572#1:646\n572#1:647,4\n*E\n"})
    static final class y extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super TabView>, Object> {
        final /* synthetic */ String $color;
        final /* synthetic */ Map.Entry<CampaignDTO, List<ModuleDTO>> $entry;
        int label;
        final /* synthetic */ z this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/support/dashboard/CardViewItem;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$transformFilteredModulesToTabViews$2$1$cardViewItems$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super CardViewItem<?>>, Object> {
            final /* synthetic */ String $color;
            final /* synthetic */ Map.Entry<CampaignDTO, List<ModuleDTO>> $entry;
            final /* synthetic */ int $index;
            final /* synthetic */ ModuleDTO $moduleDTO;
            int label;
            final /* synthetic */ z this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(z zVar, int i, ModuleDTO moduleDTO, String str, Map.Entry<CampaignDTO, ? extends List<ModuleDTO>> entry, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = zVar;
                this.$index = i;
                this.$moduleDTO = moduleDTO;
                this.$color = str;
                this.$entry = entry;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$index, this.$moduleDTO, this.$color, this.$entry, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CardItem cardItemA = this.this$0.flexMapper.A(this.$index + 1, this.$moduleDTO, this.$color);
                if (cardItemA == null) {
                    return null;
                }
                z zVar = this.this$0;
                int i = this.$index;
                Map.Entry<CampaignDTO, List<ModuleDTO>> entry = this.$entry;
                CardViewItem.Companion companion = CardViewItem.Companion;
                List<ModuleDTO> value = entry.getValue();
                Intrinsics.checkNotNull(value);
                return companion.newInstance(zVar.z0(cardItemA, i, value));
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super CardViewItem<?>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        y(Map.Entry<CampaignDTO, ? extends List<ModuleDTO>> entry, z zVar, String str, Continuation<? super y> continuation) {
            super(2, continuation);
            this.$entry = entry;
            this.this$0 = zVar;
            this.$color = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new y(this.$entry, this.this$0, this.$color, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0086  */
        /* JADX WARN: Code duplicated, block: B:25:0x0089  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
        public final Object invokeSuspend(Object obj) {
            Object objA;
            List listEmptyList;
            String text;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<ModuleDTO> value = this.$entry.getValue();
                if (value != null) {
                    List<ModuleDTO> list = value;
                    z zVar = this.this$0;
                    String str = this.$color;
                    Map.Entry<CampaignDTO, List<ModuleDTO>> entry = this.$entry;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    int i2 = 0;
                    for (Object obj2 : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        arrayList.add(kotlinx.coroutines.i.b(s1.a(zVar), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(zVar, i2, (ModuleDTO) obj2, str, entry, null), 3, (Object) null));
                        i2 = i3;
                    }
                    this.label = 1;
                    objA = kotlinx.coroutines.f.a(arrayList, this);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List list2 = listEmptyList;
                TextDTO title = this.$entry.getKey().getTitle();
                text = title != null ? title.getText() : null;
                if (text == null) {
                    text = "";
                }
                return new TabView(new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), (Map) null, list2, 2, (DefaultConstructorMarker) null);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
            List list3 = (List) objA;
            if (list3 != null) {
                listEmptyList = CollectionsKt.filterNotNull(list3);
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list4 = listEmptyList;
            TextDTO title2 = this.$entry.getKey().getTitle();
            if (title2 != null) {
            }
            if (text == null) {
                text = "";
            }
            return new TabView(new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), (Map) null, list4, 2, (DefaultConstructorMarker) null);
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super TabView> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.hubcampaign.z$z, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/support/flex/ErrorScreen;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$unauthorizedUserContent$1$1", f = "HubCampaignViewModel.kt", i = {0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {170, 175}, m = "invokeSuspend", n = {"$this$liveData", "$this$liveData", "it", "$i$a$-also-HubCampaignViewModel$unauthorizedUserContent$1$1$2"}, s = {"L$0", "L$0", "L$2", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C0025z extends SuspendLambda implements Function2<n0<ErrorScreen>, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageContent $it;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.park.hubcampaign.z$z$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/flex/ErrorScreen;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/support/flex/ErrorScreen;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignViewModel$unauthorizedUserContent$1$1$1", f = "HubCampaignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        @SourceDebugExtension({"SMAP\nHubCampaignViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignViewModel.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignViewModel$unauthorizedUserContent$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super ErrorScreen>, Object> {
            final /* synthetic */ PageContent $it;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(PageContent pageContent, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$it = pageContent;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$it, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                CampaignDTO campaign;
                ErrorScreenDTO errorScreen;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Boolean isAuthorized = this.$it.getIsAuthorized();
                if (isAuthorized != null) {
                    if (isAuthorized.booleanValue()) {
                        isAuthorized = null;
                    }
                    if (isAuthorized != null && (campaign = this.$it.getCampaign()) != null && (errorScreen = campaign.getErrorScreen()) != null) {
                        return v80.i.k(errorScreen);
                    }
                }
                return null;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super ErrorScreen> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0025z(PageContent pageContent, Continuation<? super C0025z> continuation) {
            super(2, continuation);
            this.$it = pageContent;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<ErrorScreen> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0025z c0025z = z.this.new C0025z(this.$it, continuation);
            c0025z.L$0 = obj;
            return c0025z;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r0.emit(r8, r7) == r1) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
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
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0Var = z.this.coroutineDispatcher;
            a aVar = new a(this.$it, null);
            this.L$0 = n0Var;
            this.label = 1;
            obj = kotlinx.coroutines.i.g(l0Var, aVar, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            ErrorScreen errorScreen = (ErrorScreen) obj;
            if (errorScreen != null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.L$1 = errorScreen;
                this.L$2 = SpillingKt.nullOutSpilledVariable(errorScreen);
                this.I$0 = 0;
                this.label = 2;
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public z(bp.a aVar, qm.j jVar, e20.p pVar, AuthenticationManager authenticationManager, com.disney.wdpro.park.hubcampaign.d dVar, @Named("ioDispatcher") l0 l0Var, c20.e eVar, jp.b bVar, qm.n nVar, Context context) {
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(pVar, "segmentationHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dVar, "hubCampaignAuxiliaryDataProvider");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(eVar, "flexMapper");
        Intrinsics.checkNotNullParameter(bVar, "arcFlow");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.appVersionUtils = aVar;
        this.analyticsHelper = jVar;
        this.segmentationHelper = pVar;
        this.authenticationManager = authenticationManager;
        this.hubCampaignAuxiliaryDataProvider = dVar;
        this.coroutineDispatcher = l0Var;
        this.flexMapper = eVar;
        this.arcFlow = bVar;
        this.crashHelper = nVar;
        this.context = context;
        this.awaitChannel = kn0.j.b(0, (kn0.a) null, (Function1) null, 7, (Object) null);
        this.filteredTabs = new AtomicReference<>(CollectionsKt.listOf((Object) null));
        r0<String> r0Var = new r0<>();
        this.campaignId = r0Var;
        this.scrollToTopTrigger = new r0<>();
        this.tabPosition = new r0<>();
        this.navigateWithDeepLink = new to.b<>();
        m0<CampaignDTO> m0VarI = q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.park.hubcampaign.j
            public final Object invoke(Object obj) {
                return z.N0(this.a, (String) obj);
            }
        });
        this.hubCampaignLiveQuery = m0VarI;
        m0<AuxiliaryHubCampaignData> m0VarC = dVar.c();
        this.auxiliaryHubCampaignData = m0VarC;
        final p0<PageContent> p0Var = new p0<>();
        p0Var.addSource(m0VarI, new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.t
            public final Object invoke(Object obj) {
                return z.V0(p0Var, this, (CampaignDTO) obj);
            }
        }));
        p0Var.addSource(O0(), new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.u
            public final Object invoke(Object obj) {
                return z.W0(p0Var, (Boolean) obj);
            }
        }));
        p0Var.addSource(w0(), new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.v
            public final Object invoke(Object obj) {
                return z.X0(p0Var, (List) obj);
            }
        }));
        this.pageContent = p0Var;
        this.background = q1.i(p0Var, new Function1() { // from class: com.disney.wdpro.park.hubcampaign.w
            public final Object invoke(Object obj) {
                return z.v0(this.a, (z.PageContent) obj);
            }
        });
        final p0<TabColors> p0Var2 = new p0<>();
        p0Var2.addSource(p0Var, new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.x
            public final Object invoke(Object obj) {
                return z.d1(this.a, p0Var2, (z.PageContent) obj);
            }
        }));
        this.tabColors = p0Var2;
        this.unauthorizedUserContent = q1.i(p0Var, new Function1() { // from class: com.disney.wdpro.park.hubcampaign.y
            public final Object invoke(Object obj) {
                return z.p1(this.a, (z.PageContent) obj);
            }
        });
        final p0<Pair<List<String>, CampaignDTO>> p0Var3 = new p0<>();
        p0Var3.addSource(p0Var, new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.k
            public final Object invoke(Object obj) {
                return z.t0(p0Var3, (z.PageContent) obj);
            }
        }));
        this.authorizedUserContent = p0Var3;
        final p0<AnimatedImageCardItem> p0Var4 = new p0<>();
        p0Var4.addSource(p0Var3, new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.l
            public final Object invoke(Object obj) {
                return z.M0(this.a, p0Var4, (Pair) obj);
            }
        }));
        this.header = p0Var4;
        final p0<Triple<String, List<ModuleDTO>, Map<CampaignDTO, List<ModuleDTO>>>> p0Var5 = new p0<>();
        p0Var5.addSource(p0Var3, new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.m
            public final Object invoke(Object obj) {
                return z.C0(this.a, p0Var5, (Pair) obj);
            }
        }));
        p0Var5.addSource(m0VarC, new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.q
            public final Object invoke(Object obj) {
                return z.D0(this.a, p0Var5, (AuxiliaryHubCampaignData) obj);
            }
        }));
        this.filteredDataModules = p0Var5;
        final p0<List<TabView>> p0Var6 = new p0<>();
        p0Var6.addSource(p0Var5, new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.r
            public final Object invoke(Object obj) {
                return z.g1(this.a, p0Var6, (Triple) obj);
            }
        }));
        this.tabs = p0Var6;
        final p0<List<CardViewItem<?>>> p0Var7 = new p0<>();
        p0Var7.addSource(p0Var5, new o(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.s
            public final Object invoke(Object obj) {
                return z.T0(this.a, p0Var7, (Triple) obj);
            }
        }));
        this.modules = p0Var7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ModuleDTO> A0(final List<String> brazeSegmentationIds, List<ModuleDTO> modules) {
        Sequence sequenceAsSequence;
        Sequence sequenceFilterNotNull;
        Sequence sequenceFilter;
        List<ModuleDTO> list = (modules == null || (sequenceAsSequence = CollectionsKt.asSequence(modules)) == null || (sequenceFilterNotNull = SequencesKt.filterNotNull(sequenceAsSequence)) == null || (sequenceFilter = SequencesKt.filter(sequenceFilterNotNull, new Function1() { // from class: com.disney.wdpro.park.hubcampaign.n
            public final Object invoke(Object obj) {
                return Boolean.valueOf(z.B0(this.a, brazeSegmentationIds, (ModuleDTO) obj));
            }
        })) == null) ? null : SequencesKt.toList(sequenceFilter);
        return list == null ? CollectionsKt.emptyList() : list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B0(z zVar, List list, ModuleDTO moduleDTO) {
        Intrinsics.checkNotNullParameter(moduleDTO, "it");
        return zVar.R0(moduleDTO, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C0(z zVar, p0 p0Var, Pair pair) {
        List list = (List) pair.component1();
        kotlinx.coroutines.i.d(s1.a(zVar), zVar.coroutineDispatcher, (kotlinx.coroutines.r0) null, new f((CampaignDTO) pair.component2(), zVar, list, p0Var, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(z zVar, p0 p0Var, AuxiliaryHubCampaignData auxiliaryHubCampaignData) {
        c20.e eVar = zVar.flexMapper;
        Intrinsics.checkNotNull(auxiliaryHubCampaignData);
        eVar.z(auxiliaryHubCampaignData);
        Triple triple = (Triple) p0Var.getValue();
        if (triple != null) {
            p0Var.setValue(new Triple(triple.getFirst(), triple.getSecond(), triple.getThird()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object E0(int i2, Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(this.coroutineDispatcher, new g(i2, null), continuation);
    }

    public static /* synthetic */ void H0(z zVar, String str, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        zVar.G0(str, num);
    }

    private final void J0(Action.DeepLink action) {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new j(action, this, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(z zVar, p0 p0Var, Pair pair) {
        kotlinx.coroutines.i.d(s1.a(zVar), zVar.coroutineDispatcher, (kotlinx.coroutines.r0) null, zVar.new k((CampaignDTO) pair.component2(), p0Var, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 N0(z zVar, String str) {
        return androidx.lifecycle.i.c(zVar.coroutineDispatcher, 0L, zVar.new l(str, null), 2, (Object) null);
    }

    private final m0<Boolean> O0() {
        return q1.i(this.hubCampaignLiveQuery, new Function1() { // from class: com.disney.wdpro.park.hubcampaign.o
            public final Object invoke(Object obj) {
                return z.P0(this.a, (CampaignDTO) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 P0(z zVar, CampaignDTO campaignDTO) {
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, zVar.new m(campaignDTO, null), 3, (Object) null);
    }

    private final boolean R0(ModuleDTO module, List<String> brazeSegmentationIds) {
        if (!this.appVersionUtils.c(module.getMinAppVersion(), module.getMaxAppVersion())) {
            return false;
        }
        String segmentationId = module.getSegmentationId();
        if (segmentationId != null ? brazeSegmentationIds.contains(segmentationId) : true) {
            return !Intrinsics.areEqual(module.isLoggedIn(), Boolean.TRUE) || this.authenticationManager.isUserAuthenticated();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T0(z zVar, p0 p0Var, Triple triple) {
        kotlinx.coroutines.i.d(s1.a(zVar), zVar.coroutineDispatcher, (kotlinx.coroutines.r0) null, new n(triple, zVar, p0Var, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V0(p0 p0Var, z zVar, CampaignDTO campaignDTO) {
        PageContent pageContent;
        if (campaignDTO != null) {
            zVar.campaign = campaignDTO;
            PageContent pageContent2 = (PageContent) p0Var.getValue();
            if (pageContent2 == null || (pageContentB = PageContent.b(pageContent2, campaignDTO, null, null, null, 14, null)) == null) {
                CampaignDTO campaignDTO2 = zVar.campaign;
                if (campaignDTO2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("campaign");
                    campaignDTO2 = null;
                }
                pageContent = new PageContent(campaignDTO2, null, null, null, 14, null);
            }
            p0Var.setValue(pageContentB);
            return Unit.INSTANCE;
        }
        pageContent = new PageContent(null, null, null, null, 15, null);
        PageContent pageContentB = pageContent;
        p0Var.setValue(pageContentB);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W0(p0 p0Var, Boolean bool) {
        Boolean bool2;
        PageContent pageContent;
        PageContent pageContent2 = (PageContent) p0Var.getValue();
        if (pageContent2 != null) {
            pageContent = PageContent.b(pageContent2, null, null, bool, null, 11, null);
            bool2 = bool;
            if (pageContent == null) {
            }
            p0Var.setValue(pageContent);
            return Unit.INSTANCE;
        }
        bool2 = bool;
        pageContent = new PageContent(null, null, bool2, null, 11, null);
        p0Var.setValue(pageContent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X0(p0 p0Var, List list) {
        List list2;
        PageContent pageContent;
        PageContent pageContent2 = (PageContent) p0Var.getValue();
        if (pageContent2 != null) {
            pageContent = PageContent.b(pageContent2, null, list, null, null, 13, null);
            list2 = list;
            if (pageContent == null) {
            }
            p0Var.setValue(pageContent);
            return Unit.INSTANCE;
        }
        list2 = list;
        pageContent = new PageContent(null, list2, null, null, 13, null);
        p0Var.setValue(pageContent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d1(z zVar, p0 p0Var, PageContent pageContent) {
        kotlinx.coroutines.i.d(s1.a(zVar), zVar.coroutineDispatcher, (kotlinx.coroutines.r0) null, new p(pageContent, zVar, p0Var, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g1(z zVar, p0 p0Var, Triple triple) {
        kotlinx.coroutines.i.d(s1.a(zVar), (CoroutineContext) null, (kotlinx.coroutines.r0) null, zVar.new q(p0Var, triple, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l1(String str, List<ModuleDTO> list, Continuation<? super List<? extends CardViewItem<?>>> continuation) {
        v vVar;
        z zVar;
        List list2;
        if (continuation instanceof v) {
            vVar = (v) continuation;
            int i2 = vVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vVar.label = i2 - Integer.MIN_VALUE;
                zVar = this;
            } else {
                zVar = this;
                vVar = zVar.new v(continuation);
            }
        } else {
            zVar = this;
            vVar = zVar.new v(continuation);
        }
        Object objA = vVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = vVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (list != null) {
                List<ModuleDTO> list3 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                int i4 = 0;
                for (Object obj : list3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(kotlinx.coroutines.i.b(s1.a(zVar), (CoroutineContext) null, (kotlinx.coroutines.r0) null, zVar.new w(i4, (ModuleDTO) obj, str, list, null), 3, (Object) null));
                    zVar = this;
                    i4 = i5;
                }
                vVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
                vVar.L$1 = SpillingKt.nullOutSpilledVariable(list);
                vVar.label = 1;
                objA = kotlinx.coroutines.f.a(arrayList, vVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                list2 = null;
            }
            if (list2 == null) {
                return CollectionsKt.emptyList();
            }
            return list2;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        list2 = (List) objA;
        if (list2 == null) {
            return CollectionsKt.emptyList();
        }
        return list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m1(String str, Map<CampaignDTO, ? extends List<ModuleDTO>> map, Continuation<? super List<TabView>> continuation) {
        x xVar;
        List list;
        if (continuation instanceof x) {
            xVar = (x) continuation;
            int i2 = xVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xVar.label = i2 - Integer.MIN_VALUE;
            } else {
                xVar = new x(continuation);
            }
        } else {
            xVar = new x(continuation);
        }
        Object objA = xVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = xVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            list = null;
            if (map != null) {
                ArrayList arrayList = new ArrayList(map.size());
                Iterator<Map.Entry<CampaignDTO, ? extends List<ModuleDTO>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(kotlinx.coroutines.i.b(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new y(it.next(), this, str, null), 3, (Object) null));
                }
                xVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
                xVar.L$1 = SpillingKt.nullOutSpilledVariable(map);
                xVar.label = 1;
                objA = kotlinx.coroutines.f.a(arrayList, xVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        list = (List) objA;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 p1(z zVar, PageContent pageContent) {
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, zVar.new C0025z(pageContent, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(p0 p0Var, PageContent pageContent) {
        List<String> listC;
        if (Intrinsics.areEqual(pageContent.getIsAuthorized(), Boolean.TRUE) && (listC = pageContent.c()) != null) {
            p0Var.setValue(new Pair(listC, pageContent.getCampaign()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 v0(z zVar, PageContent pageContent) {
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, zVar.new c(pageContent, null), 3, (Object) null);
    }

    private final m0<List<String>> w0() {
        return q1.i(this.campaignId, new Function1() { // from class: com.disney.wdpro.park.hubcampaign.p
            public final Object invoke(Object obj) {
                return z.x0(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 x0(z zVar, String str) {
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, zVar.new d(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CardItem z0(CardItem cardItem, int index, List<ModuleDTO> modules) {
        Boolean boolValueOf;
        Boolean bottomGrout;
        Boolean bottomGrout2;
        if (index <= 0) {
            boolValueOf = Boolean.FALSE;
        } else {
            ModuleDTO moduleDTO = (ModuleDTO) CollectionsKt.getOrNull(modules, index - 1);
            boolValueOf = Boolean.valueOf((moduleDTO == null || (bottomGrout = moduleDTO.getBottomGrout()) == null) ? true : bottomGrout.booleanValue());
        }
        cardItem.setTopGrout(boolValueOf);
        ModuleDTO moduleDTO2 = (ModuleDTO) CollectionsKt.getOrNull(modules, index);
        if (moduleDTO2 == null || (bottomGrout2 = moduleDTO2.getBottomGrout()) == null) {
            bottomGrout2 = Boolean.TRUE;
        }
        cardItem.setBottomGrout(bottomGrout2);
        return cardItem;
    }

    public final List<TabView> F0() {
        return this.tabViews;
    }

    public final void G0(String tabID, Integer position) {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new h(position, tabID, null), 2, (Object) null);
    }

    public final void I0(Action action, Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof Action.DeepLink) {
            J0((Action.DeepLink) action);
        } else if (action instanceof Action.MethodCall) {
            ((Action.MethodCall) action).getMethod().invoke();
        }
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new i(analytics, this, null), 2, (Object) null);
    }

    public final p0<AnimatedImageCardItem> K0() {
        return this.header;
    }

    public final boolean Q0() {
        return this.campaign != null;
    }

    public final p0<List<CardViewItem<?>>> S0() {
        return this.modules;
    }

    public final to.b<String> U0() {
        return this.navigateWithDeepLink;
    }

    public final void Y0() {
        this.impressionContentList = null;
        this.isErrorScreenAnalyticsSent = false;
    }

    public final r0<ScrollTabAction> Z0() {
        return this.scrollToTopTrigger;
    }

    public final void a1(String campaignId) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        this.campaignId.setValue(campaignId);
    }

    public final void b1(List<TabView> list) {
        this.tabViews = list;
    }

    public final m0<TabColors> c1() {
        return this.tabColors;
    }

    public final m0<Integer> e1() {
        return this.tabPosition;
    }

    public final p0<List<TabView>> f1() {
        return this.tabs;
    }

    public final void h1() {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new r(null), 2, (Object) null);
    }

    public final void i1(int tabPosition) {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new s(tabPosition, null), 2, (Object) null);
    }

    public final void j1() {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new t(null), 2, (Object) null);
    }

    public final void k1(int tabPosition) {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new u(tabPosition, null), 2, (Object) null);
    }

    public final void n1(int tabPosition, boolean isSmoothScroll) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(tabPosition), Long.valueOf(System.currentTimeMillis())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.scrollToTopTrigger.setValue(new ScrollTabAction(str, isSmoothScroll));
    }

    public final m0<ErrorScreen> o1() {
        return this.unauthorizedUserContent;
    }

    protected void onCleared() {
        this.hubCampaignAuxiliaryDataProvider.g();
        this.arcFlow.D();
        super.onCleared();
    }

    public final m0<BackgroundColors> u0() {
        return this.background;
    }

    public final void y0(int tabPosition, int firstVisiblePosition, int lastVisiblePosition) {
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new e(tabPosition, firstVisiblePosition, lastVisiblePosition, null), 2, (Object) null);
    }
}
