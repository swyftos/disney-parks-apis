package yc;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.WrapperType;
import com.adobe.marketing.mobile.internal.eventhub.EventHubPlaceholderExtension;
import com.apptentive.android.sdk.Version;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u0096\u00012\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0014\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010!\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001a2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010#\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020(2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\u0003J\u0017\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0006¢\u0006\u0004\b5\u0010\u0003J\r\u00106\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u0003J\u0015\u00107\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b7\u0010\bJ7\u0010;\u001a\u00020\u00062\u0014\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t082\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010:H\u0007¢\u0006\u0004\b;\u0010<JF\u0010=\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010H\u0007¢\u0006\u0004\b=\u0010\u0015J+\u0010C\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u00042\u0006\u0010@\u001a\u00020?2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040A¢\u0006\u0004\bC\u0010DJ+\u0010H\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00182\u0006\u0010F\u001a\u00020\u00182\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040G¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020JH\u0000¢\u0006\u0004\bL\u0010MJ?\u0010N\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bN\u0010\u001eJ)\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bP\u0010QJ9\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010R\u001a\u00020\u001c2\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bV\u0010WJ!\u0010X\u001a\u0004\u0018\u00010%2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\tH\u0001¢\u0006\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\\\u001a\u0004\bb\u0010cR \u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020%0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR&\u0010p\u001a\b\u0012\u0004\u0012\u00020j0i8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bk\u0010l\u0012\u0004\bo\u0010\u0003\u001a\u0004\bm\u0010nR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020J0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010lR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR \u0010x\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001f0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010gR\u0016\u0010{\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00040|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u001e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R,\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u0095\u0001\u001a\u00030\u008c\u00012\b\u0010\u0090\u0001\u001a\u00030\u008c\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u0097\u0001"}, d2 = {"Lyc/q;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "", "G", "(Lcom/adobe/marketing/mobile/Event;)V", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "extensionClass", "Lyc/v;", "error", "K", "(Ljava/lang/Class;Lyc/v;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "completion", "p0", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)V", "Lyc/h0;", "sharedStateType", "", "extensionName", "", "state", "", "D", "(Lyc/h0;Ljava/lang/String;Ljava/util/Map;Lcom/adobe/marketing/mobile/Event;)Z", "", Version.TYPE, "j0", "(Lyc/h0;Ljava/lang/String;Ljava/util/Map;I)V", "N", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/Integer;", "Lyc/b0;", "O", "(Ljava/lang/String;)Lyc/b0;", "Lyc/g0;", "U", "(Lyc/h0;Ljava/lang/String;)Lyc/g0;", "sharedStateManager", "l0", "(Lyc/g0;Lcom/adobe/marketing/mobile/Event;)I", "H", "(Lyc/h0;Ljava/lang/String;)V", "m0", "Ljava/lang/Runnable;", "runnable", "I", "(Ljava/lang/Runnable;)V", "W", "n0", "E", "", "extensions", "Lkotlin/Function0;", "c0", "(Ljava/util/Set;Lkotlin/jvm/functions/Function0;)V", "Y", "triggerEvent", "", "timeoutMS", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "listener", "g0", "(Lcom/adobe/marketing/mobile/Event;JLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "eventType", "eventSource", "Lcom/adobe/marketing/mobile/AdobeCallback;", "d0", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "Lyc/y;", "eventPreprocessor", "X", "(Lyc/y;)V", "B", "Lcom/adobe/marketing/mobile/SharedStateResolver;", "y", "(Lyc/h0;Ljava/lang/String;Lcom/adobe/marketing/mobile/Event;)Lcom/adobe/marketing/mobile/SharedStateResolver;", "barrier", "Lcom/adobe/marketing/mobile/SharedStateResolution;", "resolution", "Lcom/adobe/marketing/mobile/SharedStateResult;", "S", "(Lyc/h0;Ljava/lang/String;Lcom/adobe/marketing/mobile/Event;ZLcom/adobe/marketing/mobile/SharedStateResolution;)Lcom/adobe/marketing/mobile/SharedStateResult;", "P", "(Ljava/lang/Class;)Lyc/b0;", "Ljava/util/concurrent/ScheduledExecutorService;", "a", "Lkotlin/Lazy;", "R", "()Ljava/util/concurrent/ScheduledExecutorService;", "scheduledExecutor", "Ljava/util/concurrent/ExecutorService;", "b", "M", "()Ljava/util/concurrent/ExecutorService;", "eventHubExecutor", "Ljava/util/concurrent/ConcurrentHashMap;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "registeredExtensions", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lyc/e0;", "d", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Q", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "getResponseEventListeners$core_phoneRelease$annotations", "responseEventListeners", "e", "eventPreprocessors", "Ljava/util/concurrent/atomic/AtomicInteger;", "f", "Ljava/util/concurrent/atomic/AtomicInteger;", "lastEventNumber", "g", "eventNumberMap", "h", "Z", "hubStarted", "Lae/j$c;", "i", "Lae/j$c;", "dispatchJob", "Lae/j;", "j", "Lae/j;", "eventDispatcher", "Lzc/f;", "k", "Lzc/f;", "L", "()Lzc/f;", "setEventHistory", "(Lzc/f;)V", "eventHistory", "Lcom/adobe/marketing/mobile/WrapperType;", "l", "Lcom/adobe/marketing/mobile/WrapperType;", "_wrapperType", "value", "V", "()Lcom/adobe/marketing/mobile/WrapperType;", "setWrapperType", "(Lcom/adobe/marketing/mobile/WrapperType;)V", "wrapperType", "m", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventHub.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,935:1\n1855#2,2:936\n288#2,2:939\n1855#2,2:941\n1#3:938\n215#4,2:943\n*S KotlinDebug\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub\n*L\n306#1:936,2\n799#1:939,2\n874#1:941,2\n754#1:943,2\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static q n = new q();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Lazy scheduledExecutor = LazyKt.lazy(h.l);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Lazy eventHubExecutor = LazyKt.lazy(d.l);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ConcurrentHashMap<String, b0> registeredExtensions = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final ConcurrentLinkedQueue<e0> responseEventListeners = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final ConcurrentLinkedQueue<y> eventPreprocessors = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final AtomicInteger lastEventNumber = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final ConcurrentHashMap<String, Integer> eventNumberMap = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean hubStarted;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final ae.j.c<Event> dispatchJob;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final ae.j<Event> eventDispatcher;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private zc.f eventHistory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private WrapperType _wrapperType;

    /* JADX INFO: renamed from: yc.q$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lyc/q$a;", "", "<init>", "()V", "Lyc/q;", "shared", "Lyc/q;", "a", "()Lyc/q;", "setShared", "(Lyc/q;)V", "", "LOG_TAG", "Ljava/lang/String;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final q a() {
            return q.n;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SharedStateResolution.values().length];
            try {
                iArr[SharedStateResolution.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SharedStateResolution.LAST_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nEventHub.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub$dispatchJob$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,935:1\n1855#2,2:936\n1855#2,2:938\n*S KotlinDebug\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub$dispatchJob$1\n*L\n130#1:936,2\n123#1:938,2\n*E\n"})
    static final class c implements ae.j.c<Event> {

        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"yc/q$c$a", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "result", "", "c", "(Z)V", "Lcom/adobe/marketing/mobile/AdobeError;", "error", "a", "(Lcom/adobe/marketing/mobile/AdobeError;)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class a implements AdobeCallbackWithError<Boolean> {
            final /* synthetic */ Ref.ObjectRef<Event> a;

            a(Ref.ObjectRef<Event> objectRef) {
                this.a = objectRef;
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void a(@NotNull AdobeError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                ld.t.a("MobileCore", "EventHub", "Failed to insert Event(" + ((Event) this.a.element).x() + ") into EventHistory database with error " + error.a(), new Object[0]);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public /* bridge */ /* synthetic */ void b(Object obj) {
                c(((Boolean) obj).booleanValue());
            }

            public void c(boolean result) {
                if (result) {
                    return;
                }
                ld.t.a("MobileCore", "EventHub", "Failed to insert Event(" + ((Event) this.a.element).x() + ") into EventHistory database", new Object[0]);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lyc/e0;", "kotlin.jvm.PlatformType", "listener", "", "a", "(Lyc/e0;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 5, 1})
        static final class b extends Lambda implements Function1<e0, Boolean> {
            final /* synthetic */ Ref.ObjectRef<Event> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Ref.ObjectRef<Event> objectRef) {
                super(1);
                this.l = objectRef;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(e0 e0Var) {
                boolean z = false;
                if (e0Var.d((Event) this.l.element)) {
                    ScheduledFuture<Unit> scheduledFutureA = e0Var.a();
                    if (scheduledFutureA != null) {
                        scheduledFutureA.cancel(false);
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(Collection collection, Ref.ObjectRef objectRef) {
            Intrinsics.checkNotNullParameter(collection, "$matchingResponseListeners");
            Intrinsics.checkNotNullParameter(objectRef, "$processedEvent");
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((e0) it.next()).c((Event) objectRef.element);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ae.j.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final boolean a(@NotNull Event event) {
            zc.f eventHistory;
            Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = event;
            Iterator it = q.this.eventPreprocessors.iterator();
            while (it.hasNext()) {
                objectRef.element = ((y) it.next()).a((Event) objectRef.element);
            }
            if (((Event) objectRef.element).s() != null) {
                final Collection collectionB = w.b(q.this.Q(), new b(objectRef));
                q.this.I(new Runnable() { // from class: yc.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.c.d(collectionB, objectRef);
                    }
                });
            }
            Collection collectionValues = q.this.registeredExtensions.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "registeredExtensions.values");
            Iterator it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                ((b0) it2.next()).q().o(objectRef.element);
            }
            if (ld.t.c().compareTo(LoggingMode.DEBUG) >= 0) {
                ld.t.a("MobileCore", "EventHub", "Dispatched Event #" + q.this.N(event) + " to extensions after processing rules - (" + objectRef.element + ')', new Object[0]);
            }
            if (((Event) objectRef.element).p() == null || (eventHistory = q.this.getEventHistory()) == null) {
                return true;
            }
            eventHistory.b((Event) objectRef.element, new a(objectRef));
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "f", "()Ljava/util/concurrent/ExecutorService;"}, k = 3, mv = {1, 5, 1})
    static final class d extends Lambda implements Function0<ExecutorService> {
        public static final d l = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lyc/v;", "error", "", "c", "(Lyc/v;)V"}, k = 3, mv = {1, 5, 1})
    @SourceDebugExtension({"SMAP\nEventHub.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub$registerExtension$1$container$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,935:1\n1#2:936\n*E\n"})
    static final class e extends Lambda implements Function1<v, Unit> {
        final /* synthetic */ Function1<v, Unit> p;
        final /* synthetic */ Class<? extends Extension> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super v, Unit> function1, Class<? extends Extension> cls) {
            super(1);
            this.p = function1;
            this.q = cls;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(final Function1 function1, q qVar, Class cls, final v vVar) {
            Intrinsics.checkNotNullParameter(qVar, "this$0");
            Intrinsics.checkNotNullParameter(cls, "$extensionClass");
            Intrinsics.checkNotNullParameter(vVar, "$error");
            if (function1 != null) {
                qVar.I(new Runnable() { // from class: yc.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.e.e(function1, vVar);
                    }
                });
            }
            qVar.K(cls, vVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Function1 function1, v vVar) {
            Intrinsics.checkNotNullParameter(function1, "$it");
            Intrinsics.checkNotNullParameter(vVar, "$error");
            function1.invoke(vVar);
        }

        public final void c(@NotNull final v vVar) {
            Intrinsics.checkNotNullParameter(vVar, "error");
            ExecutorService executorServiceM = q.this.M();
            final Function1<v, Unit> function1 = this.p;
            final q qVar = q.this;
            final Class<? extends Extension> cls = this.q;
            executorServiceM.submit(new Runnable() { // from class: yc.s
                @Override // java.lang.Runnable
                public final void run() {
                    q.e.d(function1, qVar, cls, vVar);
                }
            });
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            c((v) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lyc/v;", "it", "", "b", "(Lyc/v;)V"}, k = 3, mv = {1, 5, 1})
    @SourceDebugExtension({"SMAP\nEventHub.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub$registerExtensions$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,935:1\n1#2:936\n*E\n"})
    static final class f extends Lambda implements Function1<v, Unit> {
        final /* synthetic */ AtomicInteger l;
        final /* synthetic */ Set<Class<? extends Extension>> p;
        final /* synthetic */ q q;
        final /* synthetic */ Function0<Unit> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(AtomicInteger atomicInteger, Set<? extends Class<? extends Extension>> set, q qVar, Function0<Unit> function0) {
            super(1);
            this.l = atomicInteger;
            this.p = set;
            this.q = qVar;
            this.r = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "$it");
            function0.invoke();
        }

        public final void b(@NotNull v vVar) {
            Intrinsics.checkNotNullParameter(vVar, "it");
            if (this.l.incrementAndGet() == this.p.size()) {
                this.q.n0();
                final Function0<Unit> function0 = this.r;
                if (function0 != null) {
                    this.q.I(new Runnable() { // from class: yc.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            q.f.c(function0);
                        }
                    });
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((v) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lyc/e0;", "kotlin.jvm.PlatformType", "it", "", "a", "(Lyc/e0;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 5, 1})
    static final class g extends Lambda implements Function1<e0, Boolean> {
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str) {
            super(1);
            this.l = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(e0 e0Var) {
            return Boolean.valueOf(Intrinsics.areEqual(e0Var.getTriggerEventId(), this.l));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "f", "()Ljava/util/concurrent/ScheduledExecutorService;"}, k = 3, mv = {1, 5, 1})
    static final class h extends Lambda implements Function0<ScheduledExecutorService> {
        public static final h l = new h();

        h() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            return Executors.newSingleThreadScheduledExecutor();
        }
    }

    public q() {
        c cVar = new c();
        this.dispatchJob = cVar;
        this.eventDispatcher = new ae.j<>("EventHub", cVar);
        Z(this, EventHubPlaceholderExtension.class, null, 2, null);
        this._wrapperType = WrapperType.NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(q qVar, h0 h0Var, String str, int i, Map map) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(h0Var, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        qVar.j0(h0Var, str, map, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean C(q qVar, h0 h0Var, String str, Map map, Event event) {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(h0Var, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        return Boolean.valueOf(qVar.D(h0Var, str, map, event));
    }

    private final boolean D(h0 sharedStateType, String extensionName, Map<String, Object> state, Event event) {
        g0 g0VarU = U(sharedStateType, extensionName);
        if (g0VarU == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Create ");
            sb2.append(sharedStateType);
            sb2.append(" shared state for extension \"");
            sb2.append(extensionName);
            sb2.append("\" for event ");
            sb2.append(event != null ? event.x() : null);
            sb2.append(" failed - SharedStateManager is null");
            ld.t.f("MobileCore", "EventHub", sb2.toString(), new Object[0]);
            return false;
        }
        int iL0 = l0(g0VarU, event);
        boolean zF = g0VarU.f(iL0, state);
        if (!zF) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Create ");
            sb3.append(sharedStateType);
            sb3.append(" shared state for extension \"");
            sb3.append(extensionName);
            sb3.append("\" for event ");
            sb3.append(event != null ? event.x() : null);
            sb3.append(" failed - SharedStateManager failed");
            ld.t.f("MobileCore", "EventHub", sb3.toString(), new Object[0]);
            return zF;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Created ");
        sb4.append(sharedStateType);
        sb4.append(" shared state for extension \"");
        sb4.append(extensionName);
        sb4.append("\" with version ");
        sb4.append(iL0);
        sb4.append(" and data ");
        sb4.append(state != null ? com.adobe.marketing.mobile.internal.util.j.g(state) : null);
        ld.t.a("MobileCore", "EventHub", sb4.toString(), new Object[0]);
        H(sharedStateType, extensionName);
        return zF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(q qVar, Event event) {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        qVar.G(event);
    }

    private final void G(Event event) {
        int iIncrementAndGet = this.lastEventNumber.incrementAndGet();
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.eventNumberMap;
        String strX = event.x();
        Intrinsics.checkNotNullExpressionValue(strX, "event.uniqueIdentifier");
        concurrentHashMap.put(strX, Integer.valueOf(iIncrementAndGet));
        if (!this.eventDispatcher.o(event)) {
            ld.t.f("MobileCore", "EventHub", "Failed to dispatch event #" + iIncrementAndGet + " - (" + event + ')', new Object[0]);
        }
        if (ld.t.c().compareTo(LoggingMode.DEBUG) >= 0) {
            ld.t.a("MobileCore", "EventHub", "Dispatching Event #" + iIncrementAndGet + " - (" + event + ')', new Object[0]);
        }
    }

    private final void H(h0 sharedStateType, String extensionName) {
        Event eventA = new Event.Builder(sharedStateType == h0.STANDARD ? "Shared state change" : "Shared state change (XDM)", "com.adobe.eventType.hub", "com.adobe.eventSource.sharedState").d(MapsKt.mapOf(TuplesKt.to("stateowner", extensionName))).a();
        Intrinsics.checkNotNullExpressionValue(eventA, TextModalViewModel.CODE_POINT_EVENT);
        G(eventA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(final Runnable runnable) {
        R().submit(new Runnable() { // from class: yc.k
            @Override // java.lang.Runnable
            public final void run() {
                q.J(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        try {
            runnable.run();
        } catch (Exception e2) {
            ld.t.a("MobileCore", "EventHub", "Exception thrown from callback - " + e2, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(Class<? extends Extension> extensionClass, v error) {
        if (error == v.None) {
            ld.t.e("MobileCore", "EventHub", "Extension " + extensionClass + " registered successfully", new Object[0]);
            m0();
            return;
        }
        ld.t.f("MobileCore", "EventHub", "Extension " + extensionClass + " registration failed with error " + error, new Object[0]);
        q0(this, extensionClass, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService M() {
        Object value = this.eventHubExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-eventHubExecutor>(...)");
        return (ExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer N(Event event) {
        if (event == null) {
            return null;
        }
        return this.eventNumberMap.get(event.x());
    }

    private final b0 O(String extensionName) {
        Object next;
        String strW;
        Set<Map.Entry<String, b0>> setEntrySet = this.registeredExtensions.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "registeredExtensions.entries");
        Iterator<T> it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            strW = ((b0) ((Map.Entry) next).getValue()).getSharedStateName();
        } while (!(strW != null ? StringsKt.equals(strW, extensionName, true) : false));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (b0) entry.getValue();
        }
        return null;
    }

    private final ScheduledExecutorService R() {
        Object value = this.scheduledExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-scheduledExecutor>(...)");
        return (ScheduledExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final SharedStateResult T(q qVar, String str, h0 h0Var, Event event, SharedStateResolution sharedStateResolution, boolean z) throws NoWhenBranchMatchedException {
        SharedStateResult sharedStateResultB;
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        Intrinsics.checkNotNullParameter(h0Var, "$sharedStateType");
        Intrinsics.checkNotNullParameter(sharedStateResolution, "$resolution");
        b0 b0VarO = qVar.O(str);
        if (b0VarO == null) {
            ld.t.a("MobileCore", "EventHub", "Unable to retrieve " + h0Var + " shared state for \"" + str + "\". No such extension is registered.", new Object[0]);
            return null;
        }
        g0 g0VarU = qVar.U(h0Var, str);
        if (g0VarU == null) {
            ld.t.f("MobileCore", "EventHub", "Unable to retrieve " + h0Var + " shared state for \"" + str + "\". SharedStateManager is null", new Object[0]);
            return null;
        }
        Integer numN = qVar.N(event);
        int iIntValue = numN != null ? numN.intValue() : Integer.MAX_VALUE;
        int i = b.a[sharedStateResolution.ordinal()];
        if (i == 1) {
            sharedStateResultB = g0VarU.b(iIntValue);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            sharedStateResultB = g0VarU.c(iIntValue);
        }
        Integer numN2 = qVar.N(b0VarO.getLastProcessedEvent());
        return (z && !(event == null || (numN2 != null ? numN2.intValue() : 0) > iIntValue - 1) && sharedStateResultB.a() == SharedStateStatus.SET) ? new SharedStateResult(SharedStateStatus.PENDING, sharedStateResultB.b()) : sharedStateResultB;
    }

    private final g0 U(h0 sharedStateType, String extensionName) {
        g0 g0VarV;
        b0 b0VarO = O(extensionName);
        if (b0VarO == null || (g0VarV = b0VarO.v(sharedStateType)) == null) {
            return null;
        }
        return g0VarV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Z(q qVar, Class cls, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        qVar.Y(cls, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(Class cls, q qVar, final Function1 function1) {
        Intrinsics.checkNotNullParameter(cls, "$extensionClass");
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        String strD = c0.d(cls);
        if (qVar.registeredExtensions.containsKey(strD)) {
            if (function1 != null) {
                qVar.I(new Runnable() { // from class: yc.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.b0(function1);
                    }
                });
            }
        } else {
            b0 b0Var = new b0(cls, qVar.new e(function1, cls));
            ConcurrentHashMap<String, b0> concurrentHashMap = qVar.registeredExtensions;
            Intrinsics.checkNotNullExpressionValue(strD, "extensionTypeName");
            concurrentHashMap.put(strD, b0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "$it");
        function1.invoke(v.DuplicateExtensionName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(q qVar, String str, String str2, final AdobeCallback adobeCallback) {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$eventType");
        Intrinsics.checkNotNullParameter(str2, "$eventSource");
        Intrinsics.checkNotNullParameter(adobeCallback, "$listener");
        b0 b0VarP = qVar.P(EventHubPlaceholderExtension.class);
        if (b0VarP != null) {
            b0VarP.j(str, str2, new ExtensionEventListener() { // from class: yc.c
                @Override // com.adobe.marketing.mobile.ExtensionEventListener
                public final void a(Event event) {
                    q.f0(adobeCallback, event);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(AdobeCallback adobeCallback, Event event) {
        Intrinsics.checkNotNullParameter(adobeCallback, "$listener");
        Intrinsics.checkNotNullParameter(event, "it");
        adobeCallback.b(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(Event event, long j, final q qVar, final AdobeCallbackWithError adobeCallbackWithError) {
        Intrinsics.checkNotNullParameter(event, "$triggerEvent");
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "$listener");
        final String strX = event.x();
        if (j == Long.MAX_VALUE) {
            ConcurrentLinkedQueue<e0> concurrentLinkedQueue = qVar.responseEventListeners;
            Intrinsics.checkNotNullExpressionValue(strX, "triggerEventId");
            concurrentLinkedQueue.add(new e0(strX, null, adobeCallbackWithError));
        } else {
            ScheduledFuture scheduledFutureSchedule = qVar.R().schedule(new Callable() { // from class: yc.p
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return q.i0(this.a, adobeCallbackWithError, strX);
                }
            }, j, TimeUnit.MILLISECONDS);
            ConcurrentLinkedQueue<e0> concurrentLinkedQueue2 = qVar.responseEventListeners;
            Intrinsics.checkNotNullExpressionValue(strX, "triggerEventId");
            concurrentLinkedQueue2.add(new e0(strX, scheduledFutureSchedule, adobeCallbackWithError));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(q qVar, AdobeCallbackWithError adobeCallbackWithError, String str) {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "$listener");
        w.b(qVar.responseEventListeners, new g(str));
        try {
            adobeCallbackWithError.a(AdobeError.d);
        } catch (Exception e2) {
            ld.t.a("MobileCore", "EventHub", "Exception thrown from ResponseListener - " + e2, new Object[0]);
        }
        return Unit.INSTANCE;
    }

    private final void j0(final h0 sharedStateType, final String extensionName, Map<String, Object> state, final int version) throws ExecutionException, InterruptedException {
        Map<String, Object> mapG;
        try {
            mapG = ae.e.g(state);
        } catch (Exception e2) {
            ld.t.f("MobileCore", "EventHub", "Resolving pending " + sharedStateType + " shared state for extension \"" + extensionName + "\" and version " + version + " with null - Clone failed with exception " + e2, new Object[0]);
            mapG = null;
        }
        final Map<String, Object> map = mapG;
        M().submit(new Callable() { // from class: yc.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return q.k0(this.a, sharedStateType, extensionName, version, map);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(q qVar, h0 h0Var, String str, int i, Map map) {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(h0Var, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        g0 g0VarU = qVar.U(h0Var, str);
        if (g0VarU == null) {
            ld.t.f("MobileCore", "EventHub", "Resolve pending " + h0Var + " shared state for extension \"" + str + "\" and version " + i + " failed - SharedStateManager is null", new Object[0]);
            return Unit.INSTANCE;
        }
        if (!g0VarU.g(i, map)) {
            ld.t.f("MobileCore", "EventHub", "Resolve pending " + h0Var + " shared state for extension \"" + str + "\" and version " + i + " failed - SharedStateManager failed", new Object[0]);
            return Unit.INSTANCE;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Resolved pending ");
        sb2.append(h0Var);
        sb2.append(" shared state for \"");
        sb2.append(str);
        sb2.append("\" and version ");
        sb2.append(i);
        sb2.append(" with data ");
        sb2.append(map != null ? com.adobe.marketing.mobile.internal.util.j.g(map) : null);
        ld.t.a("MobileCore", "EventHub", sb2.toString(), new Object[0]);
        qVar.H(h0Var, str);
        return Unit.INSTANCE;
    }

    private final int l0(g0 sharedStateManager, Event event) {
        if (event == null) {
            if (sharedStateManager.a()) {
                return 0;
            }
            return this.lastEventNumber.incrementAndGet();
        }
        Integer numN = N(event);
        if (numN != null) {
            return numN.intValue();
        }
        return 0;
    }

    private final void m0() {
        if (this.hubStarted) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Collection<b0> collectionValues = this.registeredExtensions.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "registeredExtensions.values");
            for (b0 b0Var : collectionValues) {
                String strW = b0Var.getSharedStateName();
                if (strW != null && !Intrinsics.areEqual(strW, "com.adobe.module.eventhub")) {
                    Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("friendlyName", b0Var.getFriendlyName()), TuplesKt.to(Version.TYPE, b0Var.getVersion())});
                    Map<String, String> mapU = b0Var.u();
                    if (mapU != null) {
                        mapMutableMapOf.put("metadata", mapU);
                    }
                    linkedHashMap.put(strW, mapMutableMapOf);
                }
            }
            D(h0.STANDARD, "com.adobe.module.eventhub", ae.e.g(MapsKt.mapOf(new Pair[]{TuplesKt.to(Version.TYPE, "3.5.0"), TuplesKt.to("wrapper", MapsKt.mapOf(new Pair[]{TuplesKt.to("type", this._wrapperType.getWrapperTag()), TuplesKt.to("friendlyName", this._wrapperType.getFriendlyName())})), TuplesKt.to("extensions", linkedHashMap)})), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        qVar.hubStarted = true;
        qVar.eventDispatcher.x();
        qVar.m0();
        ld.t.e("MobileCore", "EventHub", "EventHub started. Will begin processing events", new Object[0]);
    }

    private final void p0(Class<? extends Extension> extensionClass, final Function1<? super v, Unit> completion) {
        final v vVar;
        b0 b0VarRemove = this.registeredExtensions.remove(c0.d(extensionClass));
        if (b0VarRemove != null) {
            b0VarRemove.A();
            m0();
            ld.t.e("MobileCore", "EventHub", "Extension " + extensionClass + " unregistered successfully", new Object[0]);
            vVar = v.None;
        } else {
            ld.t.f("MobileCore", "EventHub", "Extension " + extensionClass + " unregistration failed as extension was not registered", new Object[0]);
            vVar = v.ExtensionNotRegistered;
        }
        I(new Runnable() { // from class: yc.d
            @Override // java.lang.Runnable
            public final void run() {
                q.r0(completion, vVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WrapperType q(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        return qVar._wrapperType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void q0(q qVar, Class cls, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        qVar.p0(cls, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(Function1 function1, v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "$error");
        if (function1 != null) {
            function1.invoke(vVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedStateResolver z(final q qVar, final h0 h0Var, final String str, Event event) {
        Intrinsics.checkNotNullParameter(qVar, "this$0");
        Intrinsics.checkNotNullParameter(h0Var, "$sharedStateType");
        Intrinsics.checkNotNullParameter(str, "$extensionName");
        g0 g0VarU = qVar.U(h0Var, str);
        if (g0VarU == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Create pending ");
            sb2.append(h0Var);
            sb2.append(" shared state for extension \"");
            sb2.append(str);
            sb2.append("\" for event ");
            sb2.append(event != null ? event.x() : null);
            sb2.append(" failed - SharedStateManager is null");
            ld.t.f("MobileCore", "EventHub", sb2.toString(), new Object[0]);
            return null;
        }
        final int iL0 = qVar.l0(g0VarU, event);
        if (g0VarU.e(iL0)) {
            ld.t.a("MobileCore", "EventHub", "Created pending " + h0Var + " shared state for extension \"" + str + "\" with version " + iL0, new Object[0]);
            return new SharedStateResolver() { // from class: yc.f
                @Override // com.adobe.marketing.mobile.SharedStateResolver
                public final void a(Map map) throws ExecutionException, InterruptedException {
                    q.A(this.a, h0Var, str, iL0, map);
                }
            };
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Create pending ");
        sb3.append(h0Var);
        sb3.append(" shared state for extension \"");
        sb3.append(str);
        sb3.append("\" for event ");
        sb3.append(event != null ? event.x() : null);
        sb3.append(" failed - SharedStateManager failed");
        ld.t.f("MobileCore", "EventHub", sb3.toString(), new Object[0]);
        return null;
    }

    public final boolean B(@NotNull final h0 sharedStateType, @NotNull final String extensionName, @Nullable Map<String, Object> state, @Nullable final Event event) throws ExecutionException, InterruptedException, ae.a {
        final Map<String, Object> mapG;
        Intrinsics.checkNotNullParameter(sharedStateType, "sharedStateType");
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        try {
            mapG = ae.e.g(state);
        } catch (Exception e2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Creating ");
            sb2.append(sharedStateType);
            sb2.append(" shared state for extension ");
            sb2.append(extensionName);
            sb2.append(" at event ");
            sb2.append(event != null ? event.x() : null);
            sb2.append(" with null - Cloning state failed with exception ");
            sb2.append(e2);
            ld.t.f("MobileCore", "EventHub", sb2.toString(), new Object[0]);
            mapG = null;
        }
        Object obj = M().submit(new Callable() { // from class: yc.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return q.C(this.a, sharedStateType, extensionName, mapG, event);
            }
        }).get();
        Intrinsics.checkNotNullExpressionValue(obj, "eventHubExecutor.submit(callable).get()");
        return ((Boolean) obj).booleanValue();
    }

    public final void E(@NotNull final Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        M().submit(new Runnable() { // from class: yc.h
            @Override // java.lang.Runnable
            public final void run() {
                q.F(this.a, event);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: L, reason: from getter */
    public final zc.f getEventHistory() {
        return this.eventHistory;
    }

    @Nullable
    public final b0 P(@NotNull Class<? extends Extension> extensionClass) {
        Intrinsics.checkNotNullParameter(extensionClass, "extensionClass");
        return this.registeredExtensions.get(c0.d(extensionClass));
    }

    @NotNull
    public final ConcurrentLinkedQueue<e0> Q() {
        return this.responseEventListeners;
    }

    @Nullable
    public final SharedStateResult S(@NotNull final h0 sharedStateType, @NotNull final String extensionName, @Nullable final Event event, final boolean barrier, @NotNull final SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(sharedStateType, "sharedStateType");
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return (SharedStateResult) M().submit(new Callable() { // from class: yc.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return q.T(this.a, extensionName, sharedStateType, event, resolution, barrier);
            }
        }).get();
    }

    @NotNull
    public final WrapperType V() {
        Object obj = M().submit(new Callable() { // from class: yc.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return q.q(this.a);
            }
        }).get();
        Intrinsics.checkNotNullExpressionValue(obj, "eventHubExecutor.submit(…    }\n            ).get()");
        return (WrapperType) obj;
    }

    public final void W() {
        zc.c cVar;
        if (this.eventHistory != null) {
            ld.t.f("MobileCore", "EventHub", "Event history is already initialized", new Object[0]);
            return;
        }
        try {
            cVar = new zc.c();
        } catch (Exception e2) {
            ld.t.f("MobileCore", "EventHub", "Event history initialization failed with exception " + e2.getMessage(), new Object[0]);
            cVar = null;
        }
        this.eventHistory = cVar;
    }

    public final void X(@NotNull y eventPreprocessor) {
        Intrinsics.checkNotNullParameter(eventPreprocessor, "eventPreprocessor");
        if (this.eventPreprocessors.contains(eventPreprocessor)) {
            return;
        }
        this.eventPreprocessors.add(eventPreprocessor);
    }

    @JvmOverloads
    public final void Y(@NotNull final Class<? extends Extension> extensionClass, @Nullable final Function1<? super v, Unit> completion) {
        Intrinsics.checkNotNullParameter(extensionClass, "extensionClass");
        M().submit(new Runnable() { // from class: yc.i
            @Override // java.lang.Runnable
            public final void run() {
                q.a0(extensionClass, this, completion);
            }
        });
    }

    @JvmOverloads
    public final void c0(@NotNull Set<? extends Class<? extends Extension>> extensions, @Nullable Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator<T> it = extensions.iterator();
        while (it.hasNext()) {
            Y((Class) it.next(), new f(atomicInteger, extensions, this, completion));
        }
    }

    public final void d0(@NotNull final String eventType, @NotNull final String eventSource, @NotNull final AdobeCallback<Event> listener) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(listener, "listener");
        M().submit(new Runnable() { // from class: yc.b
            @Override // java.lang.Runnable
            public final void run() {
                q.e0(this.a, eventType, eventSource, listener);
            }
        });
    }

    public final void g0(@NotNull final Event triggerEvent, final long timeoutMS, @NotNull final AdobeCallbackWithError<Event> listener) {
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        M().submit(new Runnable() { // from class: yc.a
            @Override // java.lang.Runnable
            public final void run() {
                q.h0(triggerEvent, timeoutMS, this, listener);
            }
        });
    }

    public final void n0() {
        M().submit(new Runnable() { // from class: yc.n
            @Override // java.lang.Runnable
            public final void run() {
                q.o0(this.a);
            }
        });
    }

    @Nullable
    public final SharedStateResolver y(@NotNull final h0 sharedStateType, @NotNull final String extensionName, @Nullable final Event event) {
        Intrinsics.checkNotNullParameter(sharedStateType, "sharedStateType");
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        return (SharedStateResolver) M().submit(new Callable() { // from class: yc.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return q.z(this.a, sharedStateType, extensionName, event);
            }
        }).get();
    }
}
