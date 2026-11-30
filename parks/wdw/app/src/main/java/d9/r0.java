package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u000e\u000bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ld9/r0;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "<init>", "()V", "Ld9/w;", "loadType", "Ld9/p0;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "Ld9/r0$b;", "b", "(Ld9/w;Ld9/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/r0$a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class r0<Key, Value> {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ld9/r0$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "LAUNCH_INITIAL_REFRESH", "SKIP_INITIAL_REFRESH", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum a {
        LAUNCH_INITIAL_REFRESH,
        SKIP_INITIAL_REFRESH
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Ld9/r0$b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "a", "b", "Ld9/r0$b$a;", "Ld9/r0$b$b;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Ld9/r0$b$a;", "Ld9/r0$b;", ResidentOffersDataFactory.EMPTY_STRING, "throwable", "<init>", "(Ljava/lang/Throwable;)V", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Throwable th2) {
                super(null);
                Intrinsics.checkNotNullParameter(th2, "throwable");
                this.throwable = th2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }
        }

        /* JADX INFO: renamed from: d9.r0$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Ld9/r0$b$b;", "Ld9/r0$b;", ResidentOffersDataFactory.EMPTY_STRING, "endOfPaginationReached", "<init>", "(Z)V", "a", "Z", "()Z", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0171b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final boolean endOfPaginationReached;

            public C0171b(boolean z) {
                super(null);
                this.endOfPaginationReached = z;
            }

            @JvmName(name = "endOfPaginationReached")
            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getEndOfPaginationReached() {
                return this.endOfPaginationReached;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Nullable
    public abstract Object a(@NotNull Continuation<? super a> continuation);

    @Nullable
    public abstract Object b(@NotNull w wVar, @NotNull PagingState<Key, Value> pagingState, @NotNull Continuation<? super b> continuation);
}
