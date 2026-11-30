package oj;

import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$AndroidThreadReport;
import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$ThreadReport;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001\u0017B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b(\u0010\"J\u001f\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001dH\u0002¢\u0006\u0004\b.\u0010/J$\u00102\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010\r2\b\b\u0002\u00101\u001a\u00020\u0014H\u0082\u0010¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u0010\u0011R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0017\u00105\u001a\u0004\b6\u00107R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010;R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010=¨\u0006@"}, d2 = {"Loj/f;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "chainedHandler", "Loj/a;", "appData", "Loj/d;", "crashEventReporter", "Lvi/b;", "libraryInterface", "<init>", "(Ljava/lang/Thread$UncaughtExceptionHandler;Loj/a;Loj/d;Lvi/b;)V", "Ljava/lang/Thread;", "thread", ResidentOffersDataFactory.EMPTY_STRING, "throwable", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", ResidentOffersDataFactory.EMPTY_STRING, "appPackage", ResidentOffersDataFactory.EMPTY_STRING, "causeDepth", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$ErrorStacktrace;", "a", "(Ljava/lang/Thread;Ljava/lang/Throwable;Ljava/lang/String;I)Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$ErrorStacktrace;", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/lang/StackTraceElement;", "stackTrace", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$Frame;", "k", "([Ljava/lang/StackTraceElement;)Ljava/util/List;", "list", "m", "(Ljava/util/List;)Ljava/util/List;", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$Thread;", "d", "()Ljava/util/List;", "l", "(Ljava/lang/Thread;)Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$Thread;", "j", "frame", "other", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$Frame;Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$Frame;)Z", "i", "(Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$Frame;)Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$AndroidThreadReport$Frame;", "error", "result", "e", "(Ljava/lang/Throwable;I)I", "uncaughtException", "Ljava/lang/Thread$UncaughtExceptionHandler;", "g", "()Ljava/lang/Thread$UncaughtExceptionHandler;", "b", "Loj/a;", "Loj/d;", "Lvi/b;", "Lcj/c;", "Lcj/c;", "logger", "f", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorAnalysisCrashHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorAnalysisCrashHandler.kt\ncom/contentsquare/android/error/analysis/crash/ErrorAnalysisCrashHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 AndroidThreadReportKt.kt\ncom/contentsquare/proto/mobilestacktrace/v1/AndroidThreadReportKtKt\n*L\n1#1,217:1\n1#2:218\n1#2:240\n1#2:242\n11425#3:219\n11536#3,4:220\n515#4:224\n500#4,6:225\n125#5:231\n152#5,3:232\n1549#6:235\n1620#6,3:236\n783#7:239\n789#7:241\n*S KotlinDebug\n*F\n+ 1 ErrorAnalysisCrashHandler.kt\ncom/contentsquare/android/error/analysis/crash/ErrorAnalysisCrashHandler\n*L\n202#1:240\n203#1:242\n120#1:219\n120#1:220,4\n154#1:224\n154#1:225,6\n155#1:231\n155#1:232,3\n157#1:235\n157#1:236,3\n202#1:239\n203#1:241\n*E\n"})
public final class f implements Thread.UncaughtExceptionHandler {

    @NotNull
    private static final List<String> g = CollectionsKt.listOf("com.facebook.react.common.JavascriptException");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Thread.UncaughtExceptionHandler chainedHandler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final a appData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final d crashEventReporter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final vi.b libraryInterface;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    public f(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, a aVar, d dVar, vi.b bVar) {
        Intrinsics.checkNotNullParameter(aVar, "appData");
        Intrinsics.checkNotNullParameter(dVar, "crashEventReporter");
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
        this.chainedHandler = uncaughtExceptionHandler;
        this.appData = aVar;
        this.crashEventReporter = dVar;
        this.libraryInterface = bVar;
        this.logger = new cj.c("ErrorAnalysisCrashHandler");
    }

    private final MobileStacktrace$AndroidThreadReport.ErrorStacktrace a(Thread thread, Throwable throwable, String appPackage, int causeDepth) {
        Throwable cause;
        MobileStacktrace$AndroidThreadReport.ErrorStacktrace errorStacktraceA = (causeDepth >= 8 || (cause = throwable.getCause()) == null) ? null : a(thread, cause, appPackage, causeDepth + 1);
        int iF = 0;
        if (errorStacktraceA == null && throwable.getCause() != null) {
            iF = f(this, throwable, 0, 2, null);
        }
        MobileStacktrace$AndroidThreadReport.ErrorStacktrace.a aVarX = MobileStacktrace$AndroidThreadReport.ErrorStacktrace.i().y((int) thread.getId()).x(iF);
        MobileStacktrace$AndroidThreadReport.ErrorStacktrace.Throwable.a aVarD = MobileStacktrace$AndroidThreadReport.ErrorStacktrace.Throwable.d();
        String message = throwable.getMessage();
        if (message == null) {
            message = ResidentOffersDataFactory.EMPTY_STRING;
        }
        MobileStacktrace$AndroidThreadReport.ErrorStacktrace.a aVarW = aVarX.w((MobileStacktrace$AndroidThreadReport.ErrorStacktrace.Throwable) aVarD.v(message).u(throwable.getClass().getName()).f());
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "throwable.stackTrace");
        MobileStacktrace$AndroidThreadReport.ErrorStacktrace.a aVarU = aVarW.u(k(stackTrace));
        if (errorStacktraceA != null) {
            aVarU.v(errorStacktraceA);
        }
        GeneratedMessageLite generatedMessageLiteF = aVarU.f();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "builder.build()");
        return (MobileStacktrace$AndroidThreadReport.ErrorStacktrace) generatedMessageLiteF;
    }

    public static /* synthetic */ MobileStacktrace$AndroidThreadReport.ErrorStacktrace b(f fVar, Thread thread, Throwable th2, String str, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return fVar.a(thread, th2, str, i);
    }

    private final boolean c(MobileStacktrace$AndroidThreadReport.Frame frame, MobileStacktrace$AndroidThreadReport.Frame other) {
        return Intrinsics.areEqual(frame.c().j(), other.c().j()) && Intrinsics.areEqual(frame.c().h(), other.c().h()) && Intrinsics.areEqual(frame.c().l(), other.c().l()) && frame.c().k() == other.c().k();
    }

    private final List<MobileStacktrace$AndroidThreadReport.Thread> d() {
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        Intrinsics.checkNotNullExpressionValue(allStackTraces, "getAllStackTraces()");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
            StackTraceElement[] value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "stackTrace.value");
            if (value.length != 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((Thread) ((Map.Entry) it.next()).getKey());
        }
        List<Thread> listTake = CollectionsKt.take(arrayList, 64);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (Thread thread : listTake) {
            Intrinsics.checkNotNullExpressionValue(thread, "it");
            arrayList2.add(l(thread));
        }
        return arrayList2;
    }

    private final int e(Throwable error, int result) {
        while (true) {
            if ((error != null ? error.getCause() : null) == null) {
                return result;
            }
            error = error.getCause();
            result++;
        }
    }

    public static /* synthetic */ int f(f fVar, Throwable th2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return fVar.e(th2, i);
    }

    private final void h(Thread thread, Throwable throwable) {
        try {
            if (g.contains(throwable.getClass().getName())) {
                this.logger.f("Discarding crash of type ".concat(throwable.getClass().getName()));
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            b bVar = b.a;
            vi.b bVar2 = this.libraryInterface;
            GeneratedMessageLite generatedMessageLiteF = MobileStacktrace$ThreadReport.d().u((MobileStacktrace$AndroidThreadReport) MobileStacktrace$AndroidThreadReport.i().y(this.appData.getPackageName()).v(this.appData.getVersionName()).x(this.appData.getNativeMappingVersion()).w(b(this, thread, throwable, this.appData.getPackageName(), 0, 8, null)).u(d()).f()).f();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "newBuilder().setAndroid(…                ).build()");
            this.crashEventReporter.f(new wi.a(jCurrentTimeMillis, bVar.a(bVar2, (MobileStacktrace$ThreadReport) generatedMessageLiteF, "native", jCurrentTimeMillis)));
        } catch (Throwable th2) {
            this.logger.i(th2, "Failed to deal with crash");
        }
    }

    private final MobileStacktrace$AndroidThreadReport.Frame i(MobileStacktrace$AndroidThreadReport.Frame frame) {
        int iM = frame.c().m() + 1;
        com.contentsquare.proto.mobilestacktrace.v1.a.Companion companion = com.contentsquare.proto.mobilestacktrace.v1.a.INSTANCE;
        GeneratedMessageLite.a builder = frame.toBuilder();
        Intrinsics.checkNotNullExpressionValue(builder, "this.toBuilder()");
        com.contentsquare.proto.mobilestacktrace.v1.a aVarA = companion.a((MobileStacktrace$AndroidThreadReport.Frame.a) builder);
        MobileStacktrace$AndroidThreadReport.JavaFrame javaFrameC = frame.c();
        Intrinsics.checkNotNullExpressionValue(javaFrameC, "frame.javaFrame");
        com.contentsquare.proto.mobilestacktrace.v1.b.Companion companion2 = com.contentsquare.proto.mobilestacktrace.v1.b.INSTANCE;
        GeneratedMessageLite.a builder2 = javaFrameC.toBuilder();
        Intrinsics.checkNotNullExpressionValue(builder2, "this.toBuilder()");
        com.contentsquare.proto.mobilestacktrace.v1.b bVarA = companion2.a((MobileStacktrace$AndroidThreadReport.JavaFrame.a) builder2);
        bVarA.b(iM);
        aVarA.b(bVarA.a());
        return aVarA.a();
    }

    private final List<MobileStacktrace$AndroidThreadReport.Frame> j(List<MobileStacktrace$AndroidThreadReport.Frame> list) {
        if (list.size() <= 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        MobileStacktrace$AndroidThreadReport.Frame frameI = list.get(0);
        int size = list.size();
        for (int i = 1; i < size; i++) {
            MobileStacktrace$AndroidThreadReport.Frame frame = list.get(i);
            if (c(frameI, frame)) {
                frameI = i(frameI);
            } else {
                arrayList.add(frameI);
                frameI = frame;
            }
        }
        arrayList.add(frameI);
        return arrayList;
    }

    private final List<MobileStacktrace$AndroidThreadReport.Frame> k(StackTraceElement[] stackTrace) {
        ArrayList arrayList = new ArrayList(stackTrace.length);
        int length = stackTrace.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            StackTraceElement stackTraceElement = stackTrace[i];
            int i3 = i2 + 1;
            MobileStacktrace$AndroidThreadReport.JavaFrame.a aVarW = MobileStacktrace$AndroidThreadReport.JavaFrame.n().w(i2);
            String fileName = stackTraceElement.getFileName();
            String str = ResidentOffersDataFactory.EMPTY_STRING;
            if (fileName == null) {
                fileName = ResidentOffersDataFactory.EMPTY_STRING;
            }
            MobileStacktrace$AndroidThreadReport.JavaFrame.a aVarV = aVarW.v(fileName);
            String className = stackTraceElement.getClassName();
            if (className == null) {
                className = ResidentOffersDataFactory.EMPTY_STRING;
            }
            MobileStacktrace$AndroidThreadReport.JavaFrame.a aVarU = aVarV.u(className);
            String methodName = stackTraceElement.getMethodName();
            if (methodName != null) {
                str = methodName;
            }
            arrayList.add((MobileStacktrace$AndroidThreadReport.Frame) MobileStacktrace$AndroidThreadReport.Frame.d().u((MobileStacktrace$AndroidThreadReport.JavaFrame) aVarU.y(str).x(stackTraceElement.getLineNumber()).z(0).f()).f());
            i++;
            i2 = i3;
        }
        return m(j(arrayList));
    }

    private final MobileStacktrace$AndroidThreadReport.Thread l(Thread thread) {
        MobileStacktrace$AndroidThreadReport.Thread.a aVarW = MobileStacktrace$AndroidThreadReport.Thread.g().v((int) thread.getId()).w(thread.getName());
        StackTraceElement[] stackTrace = thread.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "thread.stackTrace");
        GeneratedMessageLite generatedMessageLiteF = aVarW.u(k(stackTrace)).f();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteF, "newBuilder()\n           …ce))\n            .build()");
        return (MobileStacktrace$AndroidThreadReport.Thread) generatedMessageLiteF;
    }

    private final List<MobileStacktrace$AndroidThreadReport.Frame> m(List<MobileStacktrace$AndroidThreadReport.Frame> list) {
        return list.size() <= 30 ? list : CollectionsKt.plus(CollectionsKt.take(list, 15), CollectionsKt.takeLast(list, 15));
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Thread.UncaughtExceptionHandler getChainedHandler() {
        return this.chainedHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable error) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(error, "error");
        h(thread, error);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.chainedHandler;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, error);
        }
    }
}
