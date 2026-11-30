package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: d9.i, reason: from toString */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010 \u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010#\u001a\u00020\f8G¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!¨\u0006$"}, d2 = {"Ld9/i;", ResidentOffersDataFactory.EMPTY_STRING, "Ld9/u;", "refresh", "prepend", "append", "Ld9/v;", "source", "mediator", "<init>", "(Ld9/u;Ld9/u;Ld9/u;Ld9/v;Ld9/v;)V", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "a", "Ld9/u;", "d", "()Ld9/u;", "b", "c", "Ld9/v;", "e", "()Ld9/v;", "f", "Z", "isIdle", "()Z", "g", "hasError", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCombinedLoadStates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinedLoadStates.kt\nandroidx/paging/CombinedLoadStates\n+ 2 LoadStates.kt\nandroidx/paging/LoadStates\n*L\n1#1,161:1\n36#2,4:162\n36#2,4:166\n*S KotlinDebug\n*F\n+ 1 CombinedLoadStates.kt\nandroidx/paging/CombinedLoadStates\n*L\n110#1:162,4\n113#1:166,4\n*E\n"})
public final class CombinedLoadStates {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final u refresh;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final u prepend;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final u append;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final LoadStates source;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final LoadStates mediator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isIdle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean hasError;

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    public CombinedLoadStates(@NotNull u uVar, @NotNull u uVar2, @NotNull u uVar3, @NotNull LoadStates loadStates, @Nullable LoadStates loadStates2) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(uVar, "refresh");
        Intrinsics.checkNotNullParameter(uVar2, "prepend");
        Intrinsics.checkNotNullParameter(uVar3, "append");
        Intrinsics.checkNotNullParameter(loadStates, "source");
        this.refresh = uVar;
        this.prepend = uVar2;
        this.append = uVar3;
        this.source = loadStates;
        this.mediator = loadStates2;
        if (loadStates.getIsIdle()) {
            if (loadStates2 != null ? loadStates2.getIsIdle() : true) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.isIdle = z;
        if (!loadStates.getHasError()) {
            z2 = loadStates2 != null ? loadStates2.getHasError() : false;
        }
        this.hasError = z2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final u getAppend() {
        return this.append;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final LoadStates getMediator() {
        return this.mediator;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final u getPrepend() {
        return this.prepend;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final u getRefresh() {
        return this.refresh;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final LoadStates getSource() {
        return this.source;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || CombinedLoadStates.class != other.getClass()) {
            return false;
        }
        CombinedLoadStates combinedLoadStates = (CombinedLoadStates) other;
        return Intrinsics.areEqual(this.refresh, combinedLoadStates.refresh) && Intrinsics.areEqual(this.prepend, combinedLoadStates.prepend) && Intrinsics.areEqual(this.append, combinedLoadStates.append) && Intrinsics.areEqual(this.source, combinedLoadStates.source) && Intrinsics.areEqual(this.mediator, combinedLoadStates.mediator);
    }

    public int hashCode() {
        int iHashCode = ((((((this.refresh.hashCode() * 31) + this.prepend.hashCode()) * 31) + this.append.hashCode()) * 31) + this.source.hashCode()) * 31;
        LoadStates loadStates = this.mediator;
        return iHashCode + (loadStates != null ? loadStates.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CombinedLoadStates(refresh=" + this.refresh + ", prepend=" + this.prepend + ", append=" + this.append + ", source=" + this.source + ", mediator=" + this.mediator + ')';
    }

    public /* synthetic */ CombinedLoadStates(u uVar, u uVar2, u uVar3, LoadStates loadStates, LoadStates loadStates2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uVar, uVar2, uVar3, loadStates, (i & 16) != 0 ? null : loadStates2);
    }
}
