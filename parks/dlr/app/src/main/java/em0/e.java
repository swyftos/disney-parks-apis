package em0;

import android.os.Handler;
import android.os.Looper;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.venuenext.vncoredata.utils.Utils;
import io.heap.core.common.proto.EnvironmentStateProtos$EnvironmentState;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ul0.HeapJsSettings;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00180\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lem0/e;", Utils.Str.EMPTY_STRING, "<init>", "()V", "T", "Lkotlin/Function0;", "block", "f", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lul0/a;", "settings", "Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;", StorageUtil.StorageKeyNames.ENVIRONMENT, "Ljava/util/Date;", "timestamp", "Landroid/webkit/ValueCallback;", Utils.Str.EMPTY_STRING, "callback", Utils.Str.EMPTY_STRING, "d", "(Lul0/a;Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;Ljava/util/Date;Landroid/webkit/ValueCallback;)V", "i", "(Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;Ljava/util/Date;Landroid/webkit/ValueCallback;)V", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "h", "()Ljava/util/Map;", "Ljava/util/concurrent/locks/ReentrantLock;", "a", "Ljava/util/concurrent/locks/ReentrantLock;", "fairLock", Utils.Str.EMPTY_STRING, "b", "Ljava/util/Map;", "heapJsSettings", Utils.Str.EMPTY_STRING, "g", "()Ljava/util/Set;", "currentHeapJsSettings", "c", "webview-heapjs_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class e {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<Handler> d = LazyKt.lazy(b.l);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ReentrantLock fairLock = new ReentrantLock(true);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<HeapJsSettings, Integer> heapJsSettings = new LinkedHashMap();

    /* JADX INFO: renamed from: em0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u001a\u0010\u0018\u001a\u0016\u0012\b\u0012\u00060\u0016j\u0002`\u0017\u0012\b\u0012\u00060\u0016j\u0002`\u00170\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00132\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lem0/e$a;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "cookieString", "Lul0/a;", "settings", "Landroid/webkit/ValueCallback;", Utils.Str.EMPTY_STRING, "callback", Utils.Str.EMPTY_STRING, "i", "(Ljava/lang/String;Lul0/a;Landroid/webkit/ValueCallback;)V", "environmentId", "c", "(Ljava/lang/String;)Ljava/lang/String;", "e", "(Lul0/a;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Date;", "expirationDate", "Lkotlin/Function1;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "valueAppender", "b", "(Lul0/a;Ljava/lang/String;Ljava/util/Date;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;", StorageUtil.StorageKeyNames.ENVIRONMENT, "timestamp", "k", "(Lul0/a;Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;Ljava/util/Date;Landroid/webkit/ValueCallback;)V", "h", "(Lul0/a;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "d", "(Lul0/a;)Ljava/lang/String;", "f", "(Lul0/a;Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;Ljava/util/Date;)Ljava/lang/String;", "Landroid/os/Handler;", "mainLoopHandler$delegate", "Lkotlin/Lazy;", "g", "()Landroid/os/Handler;", "mainLoopHandler", "webview-heapjs_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {

        /* JADX INFO: renamed from: em0.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "it", "a", "(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;"}, k = 3, mv = {1, 8, 0})
        static final class C0019a extends Lambda implements Function1<StringBuilder, StringBuilder> {
            public static final C0019a l = new C0019a();

            C0019a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StringBuilder invoke(@NotNull StringBuilder it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }

        /* JADX INFO: renamed from: em0.e$a$b */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "it", "a", "(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;"}, k = 3, mv = {1, 8, 0})
        static final class b extends Lambda implements Function1<StringBuilder, StringBuilder> {
            final /* synthetic */ EnvironmentStateProtos$EnvironmentState l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(EnvironmentStateProtos$EnvironmentState environmentStateProtos$EnvironmentState) {
                super(1);
                this.l = environmentStateProtos$EnvironmentState;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StringBuilder invoke(@NotNull StringBuilder it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return a.a(it, this.l);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String b(HeapJsSettings settings, String environmentId, Date expirationDate, Function1<? super StringBuilder, StringBuilder> valueAppender) {
            StringBuilder sb = new StringBuilder();
            sb.append(c(environmentId) + '=');
            valueAppender.invoke(sb);
            sb.append("; Domain=");
            sb.append(settings.getDomain());
            sb.append("; Path=");
            sb.append(settings.getPath());
            if (settings.getIsSecure()) {
                sb.append("; SameSite=None; Secure");
            } else {
                sb.append("; SameSite=Lax");
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            sb.append("; Expires=");
            sb.append(simpleDateFormat.format(expirationDate));
            sb.append(" GMT");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
            return string;
        }

        private final String c(String environmentId) {
            return "_hp2_wv_id." + environmentId;
        }

        private final String e(HeapJsSettings settings, String environmentId) {
            return b(settings, environmentId, new Date(0L), C0019a.l);
        }

        private final Handler g() {
            return (Handler) e.d.getValue();
        }

        private final void i(final String cookieString, HeapJsSettings settings, final ValueCallback<Boolean> callback) {
            final CookieManager cookieManager = CookieManager.getInstance();
            if (cookieString != null && cookieManager != null) {
                final String strD = d(settings);
                g().post(new Runnable() { // from class: em0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.Companion.j(cookieManager, strD, cookieString, callback);
                    }
                });
            } else if (callback != null) {
                callback.onReceiveValue(Boolean.FALSE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j(CookieManager cookieManager, String url, String str, ValueCallback valueCallback) {
            Intrinsics.checkNotNullParameter(url, "$url");
            cookieManager.setCookie(url, str, valueCallback);
        }

        @NotNull
        public final String d(@NotNull HeapJsSettings settings) {
            String str;
            Intrinsics.checkNotNullParameter(settings, "settings");
            String domain = settings.getDomain();
            if (settings.getIsSecure()) {
                str = StringsKt.startsWith$default(domain, ".", false, 2, (Object) null) ? "https://www" : "https://";
            } else {
                str = StringsKt.startsWith$default(domain, ".", false, 2, (Object) null) ? "http://www" : "http://";
            }
            return str + domain + settings.getPath();
        }

        @Nullable
        public final String f(@NotNull HeapJsSettings settings, @NotNull EnvironmentStateProtos$EnvironmentState environment, @NotNull Date timestamp) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(timestamp, "timestamp");
            if (!environment.g() || environment.e() < timestamp.getTime()) {
                return null;
            }
            Date dateA = bm0.a.a(timestamp, 31536000000L);
            String strC = environment.c();
            Intrinsics.checkNotNullExpressionValue(strC, "environment.envId");
            return b(settings, strC, dateA, new b(environment));
        }

        public final void h(@NotNull HeapJsSettings settings, @NotNull String environmentId, @Nullable ValueCallback<Boolean> callback) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(environmentId, "environmentId");
            i(e(settings, environmentId), settings, callback);
        }

        public final void k(@NotNull HeapJsSettings settings, @NotNull EnvironmentStateProtos$EnvironmentState environment, @NotNull Date timestamp, @Nullable ValueCallback<Boolean> callback) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(timestamp, "timestamp");
            i(f(settings, environment, timestamp), settings, callback);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/os/Handler;", "f", "()Landroid/os/Handler;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function0<Handler> {
        public static final b l = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", Utils.Str.EMPTY_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ HeapJsSettings p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(HeapJsSettings heapJsSettings) {
            super(0);
            this.p = heapJsSettings;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer num = (Integer) e.this.heapJsSettings.get(this.p);
            e.this.heapJsSettings.put(this.p, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {Utils.Str.EMPTY_STRING, "Lul0/a;", "f", "()Ljava/util/Set;"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function0<Set<? extends HeapJsSettings>> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Set<HeapJsSettings> invoke() {
            return CollectionsKt.toSet(e.this.heapJsSettings.keySet());
        }
    }

    /* JADX INFO: renamed from: em0.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {Utils.Str.EMPTY_STRING, "Lul0/a;", Utils.Str.EMPTY_STRING, "invoke", "()Ljava/util/Map;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    static final class C0020e extends Lambda implements Function0<Map<HeapJsSettings, ? extends Integer>> {
        C0020e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Map<HeapJsSettings, ? extends Integer> invoke() {
            Map<HeapJsSettings, ? extends Integer> map = MapsKt.toMap(e.this.heapJsSettings);
            e.this.heapJsSettings.clear();
            return map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(e eVar, HeapJsSettings heapJsSettings, EnvironmentStateProtos$EnvironmentState environmentStateProtos$EnvironmentState, Date date, ValueCallback valueCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            valueCallback = null;
        }
        eVar.d(heapJsSettings, environmentStateProtos$EnvironmentState, date, valueCallback);
    }

    private final <T> T f(Function0<? extends T> block) {
        this.fairLock.lock();
        try {
            return block.invoke();
        } finally {
            this.fairLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final void j(Ref.BooleanRef success, Ref.IntRef remaining, ValueCallback valueCallback, Boolean it) {
        boolean z;
        Intrinsics.checkNotNullParameter(success, "$success");
        Intrinsics.checkNotNullParameter(remaining, "$remaining");
        if (success.element) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (it.booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        success.element = z;
        int i = remaining.element - 1;
        remaining.element = i;
        if (i != 0 || valueCallback == null) {
            return;
        }
        valueCallback.onReceiveValue(Boolean.valueOf(z));
    }

    public final void d(@NotNull HeapJsSettings settings, @Nullable EnvironmentStateProtos$EnvironmentState environment, @NotNull Date timestamp, @Nullable ValueCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        f(new c(settings));
        if (environment != null) {
            INSTANCE.k(settings, environment, timestamp, callback);
        } else if (callback != null) {
            callback.onReceiveValue(Boolean.FALSE);
        }
    }

    @NotNull
    public final Set<HeapJsSettings> g() {
        return (Set) f(new d());
    }

    @NotNull
    public final Map<HeapJsSettings, Integer> h() {
        return (Map) f(new C0020e());
    }

    public final void i(@NotNull EnvironmentStateProtos$EnvironmentState environment, @NotNull Date timestamp, @Nullable final ValueCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Set<HeapJsSettings> setG = g();
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = setG.size();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Iterator<HeapJsSettings> it = setG.iterator();
        while (it.hasNext()) {
            INSTANCE.k(it.next(), environment, timestamp, new ValueCallback() { // from class: em0.c
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    e.j(booleanRef, intRef, callback, (Boolean) obj);
                }
            });
        }
    }
}
