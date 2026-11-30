package zc;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.internal.util.k;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0017\u001a\u00020\n2\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00122\u0006\u0010\u0015\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00120\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR#\u0010!\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lzc/c;", "Lzc/f;", "<init>", "()V", "T", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "handler", "value", "", "dbError", "", "g", "(Lcom/adobe/marketing/mobile/AdobeCallbackWithError;Ljava/lang/Object;Z)V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "callback", "b", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "eventHistoryRequests", "enforceOrder", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "a", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "Lzc/d;", "Lzc/d;", "androidEventHistoryDatabase", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Lkotlin/Lazy;", "f", "()Ljava/util/concurrent/ExecutorService;", "executor", "c", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidEventHistory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidEventHistory.kt\ncom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistory\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,174:1\n13644#2,3:175\n12990#2,3:180\n37#3,2:178\n*S KotlinDebug\n*F\n+ 1 AndroidEventHistory.kt\ncom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistory\n*L\n88#1:175,3\n134#1:180,3\n116#1:178,2\n*E\n"})
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d androidEventHistoryDatabase = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Lazy executor = LazyKt.lazy(b.l);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "f", "()Ljava/util/concurrent/ExecutorService;"}, k = 3, mv = {1, 5, 1})
    static final class b extends Lambda implements Function0<ExecutorService> {
        public static final b l = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(EventHistoryRequest[] eventHistoryRequestArr, c cVar, AdobeCallbackWithError adobeCallbackWithError, boolean z) {
        Intrinsics.checkNotNullParameter(eventHistoryRequestArr, "$eventHistoryRequests");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "$callback");
        ArrayList arrayList = new ArrayList();
        Long l = null;
        boolean z2 = false;
        int i = 0;
        for (EventHistoryRequest eventHistoryRequest : eventHistoryRequestArr) {
            i++;
            long jB = eventHistoryRequest.b();
            long jC = z ? e.c(eventHistoryRequest, l) : eventHistoryRequest.a();
            EventHistoryResult eventHistoryResultE = cVar.androidEventHistoryDatabase.e(jB, jC, e.d(eventHistoryRequest));
            t.e("MobileCore", "AndroidEventHistory", "EventHistoryRequest[%d] - (%d of %d) for hash(%d) from %d to %d with enforceOrder (%s) returned %d events", Integer.valueOf(eventHistoryRequestArr.hashCode()), Integer.valueOf(i), Integer.valueOf(eventHistoryRequestArr.length), Long.valueOf(jB), Long.valueOf(jC), Long.valueOf(e.d(eventHistoryRequest)), z ? "true" : "false", Integer.valueOf(eventHistoryResultE.count));
            if (z) {
                if (eventHistoryResultE.count == -1) {
                    z2 = true;
                }
                l = eventHistoryResultE.oldestOccurrence;
            }
            arrayList.add(eventHistoryResultE);
        }
        cVar.g(adobeCallbackWithError, arrayList.toArray(new EventHistoryResult[0]), z2);
    }

    private final ExecutorService f() {
        return (ExecutorService) this.executor.getValue();
    }

    private final <T> void g(AdobeCallbackWithError<T> handler, T value, boolean dbError) {
        try {
            if (dbError) {
                if (handler != null) {
                    handler.a(AdobeError.j);
                }
            } else if (handler != null) {
                handler.b(value);
            }
        } catch (Exception e) {
            t.a("MobileCore", "AndroidEventHistory", "Exception executing event history AdobeCallbackWithError " + e, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Event event, c cVar, AdobeCallbackWithError adobeCallbackWithError) {
        Intrinsics.checkNotNullParameter(event, "$event");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        long jA = k.a(event.o(), event.p());
        t.a("MobileCore", "AndroidEventHistory", "%s hash(" + jA + ") for Event(" + event.x() + ')', jA == 0 ? "Not Recording" : "Recording");
        boolean zB = jA != 0 ? cVar.androidEventHistoryDatabase.b(jA, event.u()) : false;
        cVar.g(adobeCallbackWithError, Boolean.valueOf(zB), !zB);
    }

    @Override // zc.f
    public void a(@NotNull final EventHistoryRequest[] eventHistoryRequests, final boolean enforceOrder, @NotNull final AdobeCallbackWithError<EventHistoryResult[]> callback) {
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "eventHistoryRequests");
        Intrinsics.checkNotNullParameter(callback, "callback");
        f().submit(new Runnable() { // from class: zc.a
            @Override // java.lang.Runnable
            public final void run() {
                c.e(eventHistoryRequests, this, callback, enforceOrder);
            }
        });
    }

    @Override // zc.f
    public void b(@NotNull final Event event, @Nullable final AdobeCallbackWithError<Boolean> callback) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        f().submit(new Runnable() { // from class: zc.b
            @Override // java.lang.Runnable
            public final void run() {
                c.h(event, this, callback);
            }
        });
    }
}
