package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: d9.v, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010#\u001a\u00020\u00168G¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010%\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b$\u0010\"¨\u0006&"}, d2 = {"Ld9/v;", ResidentOffersDataFactory.EMPTY_STRING, "Ld9/u;", "refresh", "prepend", "append", "<init>", "(Ld9/u;Ld9/u;Ld9/u;)V", "Ld9/w;", "loadType", "newState", "i", "(Ld9/w;Ld9/u;)Ld9/v;", "b", "(Ld9/u;Ld9/u;Ld9/u;)Ld9/v;", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Ld9/u;", "f", "()Ld9/u;", "e", "c", "d", "Z", "g", "()Z", "hasError", "h", "isIdle", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class LoadStates {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final LoadStates g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final u refresh;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final u prepend;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final u append;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean hasError;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean isIdle;

    /* JADX INFO: renamed from: d9.v$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ld9/v$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Ld9/v;", "IDLE", "Ld9/v;", "a", "()Ld9/v;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LoadStates a() {
            return LoadStates.g;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: d9.v$b */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    static {
        u.NotLoading.Companion companion = u.NotLoading.INSTANCE;
        g = new LoadStates(companion.b(), companion.b(), companion.b());
    }

    public LoadStates(@NotNull u uVar, @NotNull u uVar2, @NotNull u uVar3) {
        Intrinsics.checkNotNullParameter(uVar, "refresh");
        Intrinsics.checkNotNullParameter(uVar2, "prepend");
        Intrinsics.checkNotNullParameter(uVar3, "append");
        this.refresh = uVar;
        this.prepend = uVar2;
        this.append = uVar3;
        this.hasError = (uVar instanceof u.Error) || (uVar3 instanceof u.Error) || (uVar2 instanceof u.Error);
        this.isIdle = (uVar instanceof u.NotLoading) && (uVar3 instanceof u.NotLoading) && (uVar2 instanceof u.NotLoading);
    }

    public static /* synthetic */ LoadStates c(LoadStates loadStates, u uVar, u uVar2, u uVar3, int i, Object obj) {
        if ((i & 1) != 0) {
            uVar = loadStates.refresh;
        }
        if ((i & 2) != 0) {
            uVar2 = loadStates.prepend;
        }
        if ((i & 4) != 0) {
            uVar3 = loadStates.append;
        }
        return loadStates.b(uVar, uVar2, uVar3);
    }

    @NotNull
    public final LoadStates b(@NotNull u refresh, @NotNull u prepend, @NotNull u append) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        return new LoadStates(refresh, prepend, append);
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final u getAppend() {
        return this.append;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final u getPrepend() {
        return this.prepend;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadStates)) {
            return false;
        }
        LoadStates loadStates = (LoadStates) other;
        return Intrinsics.areEqual(this.refresh, loadStates.refresh) && Intrinsics.areEqual(this.prepend, loadStates.prepend) && Intrinsics.areEqual(this.append, loadStates.append);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final u getRefresh() {
        return this.refresh;
    }

    @JvmName(name = "hasError")
    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsIdle() {
        return this.isIdle;
    }

    public int hashCode() {
        return (((this.refresh.hashCode() * 31) + this.prepend.hashCode()) * 31) + this.append.hashCode();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final LoadStates i(@NotNull w loadType, @NotNull u newState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i = b.a[loadType.ordinal()];
        if (i == 1) {
            return c(this, null, null, newState, 3, null);
        }
        if (i == 2) {
            return c(this, null, newState, null, 5, null);
        }
        if (i == 3) {
            return c(this, newState, null, null, 6, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public String toString() {
        return "LoadStates(refresh=" + this.refresh + ", prepend=" + this.prepend + ", append=" + this.append + ')';
    }
}
