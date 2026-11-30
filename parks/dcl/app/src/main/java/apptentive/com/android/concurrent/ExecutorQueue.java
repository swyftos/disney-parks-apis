package apptentive.com.android.concurrent;

import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.ExecutorFactory;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.delay.packet.DelayInformation;

/* JADX INFO: compiled from: ExecutorQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\t\u001a\u00020\u00072\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\t\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/concurrent/ExecutorQueue;", "Lapptentive/com/android/concurrent/Executor;", "", "name", "<init>", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "", "task", "execute", "(Lkotlin/jvm/functions/Function0;)V", "", "Lapptentive/com/android/core/TimeInterval;", DelayInformation.ELEMENT, "(DLkotlin/jvm/functions/Function0;)V", "Ljava/lang/String;", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ExecutorQueue implements Executor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final ExecutorQueue mainQueue;
    private final String name;

    public abstract void execute(double delay, Function0<Unit> task);

    public ExecutorQueue(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    @Override // apptentive.com.android.concurrent.Executor
    public void execute(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        execute(FolioConstants.AMOUNT_ZERO, task);
    }

    /* JADX INFO: compiled from: ExecutorQueue.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rR\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/concurrent/ExecutorQueue$Companion;", "", "()V", "executorFactory", "Lapptentive/com/android/core/ExecutorFactory;", "getExecutorFactory", "()Lapptentive/com/android/core/ExecutorFactory;", "mainQueue", "Lapptentive/com/android/concurrent/ExecutorQueue;", "getMainQueue", "()Lapptentive/com/android/concurrent/ExecutorQueue;", "createConcurrentQueue", "name", "", "maxConcurrentTasks", "", "(Ljava/lang/String;Ljava/lang/Integer;)Lapptentive/com/android/concurrent/ExecutorQueue;", "createSerialQueue", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ExecutorFactory getExecutorFactory() throws MissingProviderException {
            Provider<?> provider = DependencyProvider.INSTANCE.getLookup().get(ExecutorFactory.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + ExecutorFactory.class, null, 2, null);
            }
            Object obj = provider.get();
            if (obj != null) {
                return (ExecutorFactory) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.ExecutorFactory");
        }

        public final ExecutorQueue getMainQueue() {
            return ExecutorQueue.mainQueue;
        }

        public final ExecutorQueue createSerialQueue(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return getExecutorFactory().createSerialQueue(name);
        }

        public static /* synthetic */ ExecutorQueue createConcurrentQueue$default(Companion companion, String str, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            return companion.createConcurrentQueue(str, num);
        }

        public final ExecutorQueue createConcurrentQueue(String name, Integer maxConcurrentTasks) {
            Intrinsics.checkNotNullParameter(name, "name");
            return getExecutorFactory().createConcurrentQueue(name, maxConcurrentTasks);
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        mainQueue = companion.getExecutorFactory().createMainQueue();
    }
}
