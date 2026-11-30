package cj;

import androidx.recyclerview.widget.l;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import gj.g;
import gj.h;
import gj.t;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000 02\u00020\u0001:\u0001\u001dBA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0016\u0010%\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0*8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u0010\u001c\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcj/a;", ResidentOffersDataFactory.EMPTY_STRING, "Lgj/h;", "fileStorageUtil", "Lgj/t;", "systemInstantiable", "Lkotlinx/coroutines/p0;", "coroutineScope", ResidentOffersDataFactory.EMPTY_STRING, "logBatchSize", "storedLinesLimit", ResidentOffersDataFactory.EMPTY_STRING, "appFilesDir", "<init>", "(Lgj/h;Lgj/t;Lkotlinx/coroutines/p0;IILjava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "logs", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Ljava/util/List;)V", "level", "tag", "msg", ResidentOffersDataFactory.EMPTY_STRING, "tr", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "d", "()V", "a", "Lgj/h;", "Lgj/t;", "c", "Lkotlinx/coroutines/p0;", "I", "f", "Ljava/lang/String;", "filePath", "Ljava/text/SimpleDateFormat;", "g", "Ljava/text/SimpleDateFormat;", "formatter", ResidentOffersDataFactory.EMPTY_STRING, "h", "Ljava/util/List;", "getLogs$core_release", "()Ljava/util/List;", "getLogs$core_release$annotations", "i", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final h fileStorageUtil;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final t systemInstantiable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final p0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int logBatchSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int storedLinesLimit;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private String filePath;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final SimpleDateFormat formatter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final List<String> logs;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.contentsquare.android.core.features.logging.DebugLogWriter$add$1", f = "DebugLogWriter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ List<String> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = list;
        }

        @NotNull
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.q, continuation);
        }

        @Nullable
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            a.this.e(this.q);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(h hVar, t tVar, p0 p0Var, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(hVar, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        Intrinsics.checkNotNullParameter(str, "appFilesDir");
        this.fileStorageUtil = hVar;
        this.systemInstantiable = tVar;
        this.coroutineScope = p0Var;
        this.logBatchSize = i;
        this.storedLinesLimit = i2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        this.formatter = simpleDateFormat;
        this.logs = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("cs");
        sb.append(str2);
        sb.append("debug-logs");
        String string = sb.toString();
        hVar.o(string);
        this.filePath = string + str2 + "cs-debug-logs.log";
        new c("DebugLogStorage").j("A DebugLogStorage has been created. Debug logs will be stored to disk and can be send to Contentsquare through CS InApp menu.");
    }

    public static /* synthetic */ void c(a aVar, String str, String str2, String str3, Throwable th2, int i, Object obj) {
        if ((i & 8) != 0) {
            th2 = null;
        }
        aVar.b(str, str2, str3, th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(List<String> logs) {
        this.fileStorageUtil.t(this.filePath, CollectionsKt.joinToString$default(logs, "\n", "\n", (CharSequence) null, 0, (CharSequence) null, (Function1) null, 60, (Object) null), true);
        int size = this.fileStorageUtil.q(this.filePath).size() - this.storedLinesLimit;
        if (size > 0) {
            this.fileStorageUtil.t(this.filePath, CollectionsKt.joinToString$default(CollectionsKt.drop(this.fileStorageUtil.q(this.filePath), size), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), false);
        }
    }

    public final synchronized void b(String level, String tag, String msg, Throwable tr) {
        String strB;
        try {
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            String str = this.formatter.format(new Date(this.systemInstantiable.a()));
            Intrinsics.checkNotNullExpressionValue(str, "formatter.format(Date(sy…ble.currentTimeMillis()))");
            List<String> list = this.logs;
            StringBuilder sb = new StringBuilder("[");
            sb.append(str);
            sb.append("] ");
            sb.append(level);
            sb.append(' ');
            sb.append(tag);
            sb.append(" [");
            sb.append(Thread.currentThread().getName());
            sb.append("]: ");
            sb.append(msg);
            if (tr == null || (strB = g.b(tr, 0, 1, null)) == null) {
                strB = ResidentOffersDataFactory.EMPTY_STRING;
            }
            sb.append(strB);
            list.add(sb.toString());
            if (this.logs.size() > this.logBatchSize) {
                List list2 = CollectionsKt.toList(this.logs);
                this.logs.clear();
                i.d(this.coroutineScope, (CoroutineContext) null, (r0) null, new b(list2, null), 3, (Object) null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void d() {
        List list = CollectionsKt.toList(this.logs);
        this.logs.clear();
        this.fileStorageUtil.t(this.filePath, CollectionsKt.joinToString$default(list, "\n", "\n", (CharSequence) null, 0, (CharSequence) null, (Function1) null, 60, (Object) null), true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(h hVar, t tVar, p0 p0Var, int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        hVar = (i3 & 1) != 0 ? new h() : hVar;
        tVar = (i3 & 2) != 0 ? new t() : tVar;
        if ((i3 & 4) != 0) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
            p0Var = q0.a(v1.c(executorServiceNewSingleThreadExecutor));
        }
        this(hVar, tVar, p0Var, (i3 & 8) != 0 ? l.e.DEFAULT_DRAG_ANIMATION_DURATION : i, (i3 & 16) != 0 ? 10000 : i2, str);
    }
}
