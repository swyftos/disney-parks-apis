package rc;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.apptentive.android.sdk.Version;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 f2\u00020\u0001:\u0001'B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u000fJ/\u0010$\u001a\u00020\u00072\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010(J3\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010)\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b/\u00100J/\u00101\u001a\u00020\u00072\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b1\u0010%J\u001b\u00102\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b2\u0010(J3\u00103\u001a\u0004\u0018\u00010.2\u0006\u0010)\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b3\u00100J;\u0010:\u001a\u00020\u00072\u000e\u00106\u001a\n\u0012\u0006\b\u0001\u0012\u000205042\u0006\u00107\u001a\u00020*2\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090408H\u0016¢\u0006\u0004\b:\u0010;J%\u0010<\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020*08H\u0016¢\u0006\u0004\b<\u0010=R\u001c\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010>R(\u0010B\u001a\u0004\u0018\u00010\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010@\u001a\u0004\bA\u0010\rR(\u0010D\u001a\u0004\u0018\u00010\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010@\u001a\u0004\bC\u0010\rR(\u0010F\u001a\u0004\u0018\u00010\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010@\u001a\u0004\bE\u0010\rR@\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010G2\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010G8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010H\u001a\u0004\bI\u0010JR(\u0010O\u001a\u0004\u0018\u00010\u001b2\b\u0010?\u001a\u0004\u0018\u00010\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b:\u0010L\u001a\u0004\bM\u0010NR(\u0010S\u001a\u0004\u0018\u00010\u00032\b\u0010?\u001a\u0004\u0018\u00010\u00038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010P\u001a\u0004\bQ\u0010RR$\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010HR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010WR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001b0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010ZR\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010]R\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010]R\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020\u001b0`8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lrc/b0;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "extensionClass", "Lkotlin/Function1;", "Lrc/v;", "", "callback", "<init>", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)V", "", "x", "()Ljava/lang/String;", "A", "()V", "Lrc/h0;", "type", "Lrc/g0;", "v", "(Lrc/h0;)Lrc/g0;", "eventType", "eventSource", "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "eventListener", "j", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionEventListener;)V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "e", "(Lcom/adobe/marketing/mobile/Event;)V", "k", "l", "", "", "state", "c", "(Ljava/util/Map;Lcom/adobe/marketing/mobile/Event;)V", "Lcom/adobe/marketing/mobile/SharedStateResolver;", "a", "(Lcom/adobe/marketing/mobile/Event;)Lcom/adobe/marketing/mobile/SharedStateResolver;", "extensionName", "", "barrier", "Lcom/adobe/marketing/mobile/SharedStateResolution;", "resolution", "Lcom/adobe/marketing/mobile/SharedStateResult;", "g", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/Event;ZLcom/adobe/marketing/mobile/SharedStateResolution;)Lcom/adobe/marketing/mobile/SharedStateResult;", "d", "b", "h", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "eventHistoryRequests", "enforceOrder", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "f", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "i", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "Ljava/lang/Class;", "<set-?>", "Ljava/lang/String;", "w", "sharedStateName", "s", "friendlyName", "y", Version.TYPE, "", "Ljava/util/Map;", "u", "()Ljava/util/Map;", "metadata", "Lcom/adobe/marketing/mobile/Event;", "t", "()Lcom/adobe/marketing/mobile/Event;", "lastProcessedEvent", "Lcom/adobe/marketing/mobile/Extension;", "r", "()Lcom/adobe/marketing/mobile/Extension;", "extension", "sharedStateManagers", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lrc/d0;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "eventListeners", "Ltd/j$c;", "Ltd/j$c;", "dispatchJob", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "initJob", "teardownJob", "Ltd/j;", "m", "Ltd/j;", "q", "()Ltd/j;", "eventProcessor", "n", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class b0 extends ExtensionApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Class<? extends Extension> extensionClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String sharedStateName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String friendlyName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String version;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Map<String, String> metadata;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Event lastProcessedEvent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Extension extension;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Map<h0, g0> sharedStateManagers;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ConcurrentLinkedQueue<d0> eventListeners;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final td.j.c<Event> dispatchJob;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Runnable initJob;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Runnable teardownJob;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final td.j<Event> eventProcessor;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nExtensionContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionContainer.kt\ncom/adobe/marketing/mobile/internal/eventhub/ExtensionContainer$dispatchJob$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,317:1\n1855#2,2:318\n*S KotlinDebug\n*F\n+ 1 ExtensionContainer.kt\ncom/adobe/marketing/mobile/internal/eventhub/ExtensionContainer$dispatchJob$1\n*L\n73#1:318,2\n*E\n"})
    static final class b implements td.j.c<Event> {
        b() {
        }

        @Override // td.j.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final boolean a(Event event) {
            Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
            Extension extension = b0.this.getExtension();
            if (extension == null || !extension.i(event)) {
                return false;
            }
            for (d0 d0Var : b0.this.eventListeners) {
                if (d0Var.b(event)) {
                    d0Var.a(event);
                }
            }
            b0.this.lastProcessedEvent = event;
            return true;
        }
    }

    public b0(Class<? extends Extension> cls, final Function1<? super v, Unit> function1) {
        Intrinsics.checkNotNullParameter(cls, "extensionClass");
        Intrinsics.checkNotNullParameter(function1, "callback");
        this.extensionClass = cls;
        this.eventListeners = new ConcurrentLinkedQueue<>();
        b bVar = new b();
        this.dispatchJob = bVar;
        Runnable runnable = new Runnable() { // from class: rc.z
            @Override // java.lang.Runnable
            public final void run() {
                b0.z(this.a, function1);
            }
        };
        this.initJob = runnable;
        Runnable runnable2 = new Runnable() { // from class: rc.a0
            @Override // java.lang.Runnable
            public final void run() {
                b0.B(this.a);
            }
        };
        this.teardownJob = runnable2;
        String strD = c0.d(cls);
        Intrinsics.checkNotNullExpressionValue(strD, "extensionClass.extensionTypeName");
        td.j<Event> jVar = new td.j<>(strD, bVar);
        this.eventProcessor = jVar;
        jVar.v(runnable);
        jVar.u(runnable2);
        jVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "this$0");
        Extension extension = b0Var.extension;
        if (extension != null) {
            c0.h(extension);
        }
        ed.t.a("MobileCore", b0Var.x(), "Extension unregistered", new Object[0]);
    }

    private final String x() {
        if (this.extension == null) {
            return "ExtensionContainer";
        }
        return "ExtensionContainer[" + this.sharedStateName + '(' + this.version + ")]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(b0 b0Var, Function1 function1) {
        Intrinsics.checkNotNullParameter(b0Var, "this$0");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        Extension extensionF = c0.f(b0Var.extensionClass, b0Var);
        if (extensionF == null) {
            function1.invoke(v.ExtensionInitializationFailure);
            return;
        }
        String strC = c0.c(extensionF);
        if (strC == null || StringsKt.isBlank(strC)) {
            function1.invoke(v.InvalidExtensionName);
            return;
        }
        b0Var.extension = extensionF;
        b0Var.sharedStateName = strC;
        b0Var.friendlyName = c0.a(extensionF);
        b0Var.version = c0.e(extensionF);
        b0Var.metadata = c0.b(extensionF);
        b0Var.sharedStateManagers = MapsKt.mapOf(new Pair[]{TuplesKt.to(h0.XDM, new g0(strC)), TuplesKt.to(h0.STANDARD, new g0(strC))});
        ed.t.a("MobileCore", b0Var.x(), "Extension registered", new Object[0]);
        function1.invoke(v.None);
        c0.g(extensionF);
    }

    public final void A() {
        this.eventProcessor.w();
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public SharedStateResolver a(Event event) {
        String str = this.sharedStateName;
        if (str != null) {
            return q.INSTANCE.a().y(h0.STANDARD, str, event);
        }
        ed.t.f("MobileCore", x(), "ExtensionContainer is not fully initialized. createPendingSharedState should not be called from 'Extension' constructor", new Object[0]);
        return null;
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public SharedStateResolver b(Event event) {
        String str = this.sharedStateName;
        if (str != null) {
            return q.INSTANCE.a().y(h0.XDM, str, event);
        }
        ed.t.f("MobileCore", x(), "ExtensionContainer is not fully initialized. createPendingXDMSharedState should not be called from 'Extension' constructor", new Object[0]);
        return null;
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void c(Map<String, Object> state, Event event) throws ExecutionException, td.a, InterruptedException {
        Intrinsics.checkNotNullParameter(state, "state");
        String str = this.sharedStateName;
        if (str == null) {
            ed.t.f("MobileCore", x(), "ExtensionContainer is not fully initialized. createSharedState should not be called from Extension constructor", new Object[0]);
        } else {
            q.INSTANCE.a().B(h0.STANDARD, str, state, event);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void d(Map<String, Object> state, Event event) throws ExecutionException, td.a, InterruptedException {
        Intrinsics.checkNotNullParameter(state, "state");
        String str = this.sharedStateName;
        if (str == null) {
            ed.t.f("MobileCore", x(), "ExtensionContainer is not fully initialized. createXDMSharedState should not be called from Extension constructor", new Object[0]);
        } else {
            q.INSTANCE.a().B(h0.XDM, str, state, event);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void e(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        q.INSTANCE.a().E(event);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void f(EventHistoryRequest[] eventHistoryRequests, boolean enforceOrder, AdobeCallbackWithError<EventHistoryResult[]> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "eventHistoryRequests");
        Intrinsics.checkNotNullParameter(callback, "callback");
        sc.f eventHistory = q.INSTANCE.a().getEventHistory();
        if (eventHistory != null) {
            eventHistory.a(eventHistoryRequests, enforceOrder, callback);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            callback.a(AdobeError.c);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public SharedStateResult g(String extensionName, Event event, boolean barrier, SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return q.INSTANCE.a().S(h0.STANDARD, extensionName, event, barrier, resolution);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public SharedStateResult h(String extensionName, Event event, boolean barrier, SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return q.INSTANCE.a().S(h0.XDM, extensionName, event, barrier, resolution);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void i(Event event, AdobeCallbackWithError<Boolean> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(callback, "callback");
        sc.f eventHistory = q.INSTANCE.a().getEventHistory();
        if (eventHistory != null) {
            eventHistory.b(event, callback);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            callback.a(AdobeError.c);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void j(String eventType, String eventSource, ExtensionEventListener eventListener) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.eventListeners.add(new d0(eventType, eventSource, eventListener));
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void k() {
        this.eventProcessor.t();
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public void l() {
        this.eventProcessor.p();
    }

    public final td.j<Event> q() {
        return this.eventProcessor;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Extension getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getFriendlyName() {
        return this.friendlyName;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Event getLastProcessedEvent() {
        return this.lastProcessedEvent;
    }

    public final Map<String, String> u() {
        return this.metadata;
    }

    public final g0 v(h0 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Map<h0, g0> map = this.sharedStateManagers;
        if (map != null) {
            return map.get(type);
        }
        return null;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getSharedStateName() {
        return this.sharedStateName;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getVersion() {
        return this.version;
    }
}
