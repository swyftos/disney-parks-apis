package bd;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.ExtensionApi;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "requests", "", "searchType", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "b", "(Ljava/util/List;Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionApi;)I", "", "enforceOrder", "", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "eventHistoryResult", "a", "(Z[Lcom/adobe/marketing/mobile/EventHistoryResult;)I", "c", "(Ljava/util/List;Lcom/adobe/marketing/mobile/ExtensionApi;)I", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoricalEventsQuerying.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoricalEventsQuerying.kt\ncom/adobe/marketing/mobile/launch/rulesengine/HistoricalEventsQueryingKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,195:1\n37#2,2:196\n37#2,2:198\n*S KotlinDebug\n*F\n+ 1 HistoricalEventsQuerying.kt\ncom/adobe/marketing/mobile/launch/rulesengine/HistoricalEventsQueryingKt\n*L\n59#1:196,2\n151#1:198,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: bd.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"bd/a$a", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "results", "", "c", "([Lcom/adobe/marketing/mobile/EventHistoryResult;)V", "Lcom/adobe/marketing/mobile/AdobeError;", "error", "a", "(Lcom/adobe/marketing/mobile/AdobeError;)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class C0012a implements AdobeCallbackWithError<EventHistoryResult[]> {
        final /* synthetic */ Ref.IntRef a;
        final /* synthetic */ String b;
        final /* synthetic */ CountDownLatch c;

        C0012a(Ref.IntRef intRef, String str, CountDownLatch countDownLatch) {
            this.a = intRef;
            this.b = str;
            this.c = countDownLatch;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(@NotNull AdobeError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            t.f("LaunchRulesEngine", "historicalEventsQuerying", "Unable to retrieve historical events, caused by the error: " + error.a(), new Object[0]);
            this.a.element = -1;
            this.c.countDown();
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(@NotNull EventHistoryResult[] results) {
            Intrinsics.checkNotNullParameter(results, "results");
            this.a.element = a.a(Intrinsics.areEqual(this.b, "ordered"), results);
            this.c.countDown();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"bd/a$b", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "results", "", "c", "([Lcom/adobe/marketing/mobile/EventHistoryResult;)V", "Lcom/adobe/marketing/mobile/AdobeError;", "error", "a", "(Lcom/adobe/marketing/mobile/AdobeError;)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class b implements AdobeCallbackWithError<EventHistoryResult[]> {
        final /* synthetic */ Ref.IntRef a;
        final /* synthetic */ Ref.LongRef b;
        final /* synthetic */ CountDownLatch c;

        b(Ref.IntRef intRef, Ref.LongRef longRef, CountDownLatch countDownLatch) {
            this.a = intRef;
            this.b = longRef;
            this.c = countDownLatch;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(@NotNull AdobeError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            t.f("LaunchRulesEngine", "historicalEventsQuerying", "Unable to retrieve most recent historical event, caused by the error: " + error.a(), new Object[0]);
            this.c.countDown();
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(@NotNull EventHistoryResult[] results) {
            Intrinsics.checkNotNullParameter(results, "results");
            int length = results.length;
            for (int i = 0; i < length; i++) {
                EventHistoryResult eventHistoryResult = results[i];
                if (eventHistoryResult.count == -1) {
                    this.a.element = -1;
                    break;
                }
                Long l = eventHistoryResult.newestOccurrence;
                if (l != null) {
                    long jLongValue = l.longValue();
                    Ref.LongRef longRef = this.b;
                    if (jLongValue > longRef.element) {
                        longRef.element = eventHistoryResult.newestOccurrence.longValue();
                        this.a.element = i;
                    }
                }
            }
            this.c.countDown();
        }
    }

    public static final /* synthetic */ int a(boolean z, EventHistoryResult[] eventHistoryResultArr) {
        Intrinsics.checkNotNullParameter(eventHistoryResultArr, "eventHistoryResult");
        if (!z) {
            int i = 0;
            for (EventHistoryResult eventHistoryResult : eventHistoryResultArr) {
                int i2 = eventHistoryResult.count;
                if (i2 == -1) {
                    return -1;
                }
                i += i2;
            }
            return i;
        }
        for (EventHistoryResult eventHistoryResult2 : eventHistoryResultArr) {
            int i3 = eventHistoryResult2.count;
            if (i3 == -1) {
                return -1;
            }
            if (i3 == 0) {
                return 0;
            }
        }
        return 1;
    }

    public static final /* synthetic */ int b(List list, String str, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(list, "requests");
        Intrinsics.checkNotNullParameter(str, "searchType");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        if (Intrinsics.areEqual(str, "mostRecent")) {
            t.f("LaunchRulesEngine", "historicalEventsQuerying", "Unable to retrieve historical events, unsupported EventHistorySearchType 'mostRecent'", new Object[0]);
            return -1;
        }
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.IntRef intRef = new Ref.IntRef();
            extensionApi.f((EventHistoryRequest[]) list.toArray(new EventHistoryRequest[0]), Intrinsics.areEqual(str, "ordered"), new C0012a(intRef, str, countDownLatch));
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            return intRef.element;
        } catch (Exception e) {
            t.f("LaunchRulesEngine", "historicalEventsQuerying", "Unable to retrieve historical events, caused by the exception: " + e.getLocalizedMessage(), new Object[0]);
            return -1;
        }
    }

    public static final /* synthetic */ int c(List list, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(list, "requests");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = Long.MIN_VALUE;
            extensionApi.f((EventHistoryRequest[]) list.toArray(new EventHistoryRequest[0]), false, new b(intRef, longRef, countDownLatch));
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            return intRef.element;
        } catch (Exception e) {
            t.f("LaunchRulesEngine", "historicalEventsQuerying", "Unable to retrieve most recent historical event, caused by the exception: " + e.getLocalizedMessage(), new Object[0]);
            return -1;
        }
    }
}
