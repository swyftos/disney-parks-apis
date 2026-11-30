package bm0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lbm0/c;", "Lam0/a$a;", "Lbm0/c$a;", "mode", "<init>", "(Lbm0/c$a;)V", "Lkotlin/Function0;", Utils.Str.EMPTY_STRING, "block", "c", "(Lkotlin/jvm/functions/Function0;)V", "a", "()V", "Lbm0/c$a;", "Ljava/util/concurrent/ExecutorService;", "b", "Lkotlin/Lazy;", "e", "()Ljava/util/concurrent/ExecutorService;", "asyncExecutor", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class c implements am0.a.InterfaceC0000a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final a mode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Lazy asyncExecutor;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lbm0/c$a;", Utils.Str.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "ASYNCHRONOUS", "SYNCHRONOUS", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public enum a {
        ASYNCHRONOUS,
        SYNCHRONOUS
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.ASYNCHRONOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.SYNCHRONOUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: bm0.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "f", "()Ljava/util/concurrent/ExecutorService;"}, k = 3, mv = {1, 8, 0})
    static final class C0001c extends Lambda implements Function0<ExecutorService> {
        public static final C0001c l = new C0001c();

        C0001c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    public c(@NotNull a mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
        am0.a.a.a(this);
        this.asyncExecutor = LazyKt.lazy(C0001c.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "$block");
        try {
            am0.b.a.getClass();
            if (am0.a.a.c()) {
                return;
            }
            block.invoke();
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }

    private final ExecutorService e() {
        Object value = this.asyncExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-asyncExecutor>(...)");
        return (ExecutorService) value;
    }

    @Override // am0.a.InterfaceC0000a
    public void a() {
        if (this.mode == a.ASYNCHRONOUS) {
            synchronized (e()) {
                e().shutdown();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void c(@NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        int i = b.a[this.mode.ordinal()];
        if (i != 1) {
            if (i == 2 && !am0.a.a.c()) {
                block.invoke();
                return;
            }
            return;
        }
        synchronized (e()) {
            try {
                if (!e().isShutdown()) {
                    e().execute(new Runnable() { // from class: bm0.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            c.d(block);
                        }
                    });
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ c(a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? a.ASYNCHRONOUS : aVar);
    }
}
