package rk0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import d9.t;
import d9.u;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: rk0.b, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u0013\u0010\"\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010!R\u0011\u0010%\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lrk0/b;", "", "Ld9/u;", "refreshState", "prependState", "Ld9/t;", "Lnk0/a;", "itemSnapshotList", "<init>", "(Ld9/u;Ld9/u;Ld9/t;)V", "", "entryId", "Lnk0/a$a;", "a", "(Ljava/lang/String;)Lnk0/a$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ld9/u;", "d", "()Ld9/u;", "b", "getPrependState", "c", "Ld9/t;", "()Ld9/t;", "Lok0/a$b;", "()Lok0/a$b;", "midSessionErrorEntry", "e", "()Z", "isMidSessionPreChatRequired", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedPagingState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedPagingState.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ChatFeedPagingState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n360#2,7:37\n360#2,7:45\n295#2,2:52\n1#3:44\n*S KotlinDebug\n*F\n+ 1 ChatFeedPagingState.kt\ncom/salesforce/android/smi/ui/internal/common/domain/ChatFeedPagingState\n*L\n16#1:37,7\n19#1:45,7\n31#1:52,2\n*E\n"})
public final /* data */ class ChatFeedPagingState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final u refreshState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final u prependState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final t<nk0.a> itemSnapshotList;

    public ChatFeedPagingState() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final nk0.a.a a(@NotNull String entryId) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        t<nk0.a> tVar = this.itemSnapshotList;
        Object obj = null;
        if (tVar != null) {
            for (Object obj2 : tVar) {
                nk0.a.a aVar = (nk0.a) obj2;
                nk0.a.a aVar2 = aVar instanceof nk0.a.a ? aVar : null;
                if (Intrinsics.areEqual(aVar2 != null ? aVar2.getEntryId() : null, entryId)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (nk0.a) obj;
        }
        return (nk0.a.a) obj;
    }

    @Nullable
    public final t<nk0.a> b() {
        return this.itemSnapshotList;
    }

    @Nullable
    public final ok0.a.b c() {
        Integer numValueOf;
        Integer numValueOf2;
        t<nk0.a> tVar = this.itemSnapshotList;
        int i = -1;
        boolean z = false;
        nk0.a aVar = null;
        if (tVar != null) {
            Iterator it = tVar.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                ok0.a.b bVar = (nk0.a) it.next();
                ok0.a.b bVar2 = bVar instanceof ok0.a.b ? bVar : null;
                if (bVar2 != null ? bVar2.b() : false) {
                    break;
                }
                i2++;
            }
            numValueOf = Integer.valueOf(i2);
        } else {
            numValueOf = null;
        }
        if (!(numValueOf == null || numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            t<nk0.a> tVar2 = this.itemSnapshotList;
            if (tVar2 != null) {
                Iterator it2 = tVar2.iterator();
                int i3 = 0;
                while (it2.hasNext()) {
                    ok0.a.b bVar3 = (nk0.a) it2.next();
                    ok0.a.b bVar4 = bVar3 instanceof ok0.a.b ? bVar3 : null;
                    if (bVar4 != null && bVar4.b() && (bVar4.getError() instanceof NetworkError.ExpectationFailedError)) {
                        i = i3;
                        break;
                    }
                    i3++;
                }
                numValueOf2 = Integer.valueOf(i);
            } else {
                numValueOf2 = null;
            }
            if (numValueOf2 != null && numValueOf2.intValue() == iIntValue) {
                z = true;
            }
            if (!z) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                int iIntValue2 = numValueOf2.intValue();
                t<nk0.a> tVar3 = this.itemSnapshotList;
                if (tVar3 != null) {
                    aVar = (nk0.a) CollectionsKt.getOrNull(tVar3, iIntValue2);
                }
            }
        }
        return (ok0.a.b) aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final u getRefreshState() {
        return this.refreshState;
    }

    public final boolean e() {
        return c() != null;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatFeedPagingState)) {
            return false;
        }
        ChatFeedPagingState chatFeedPagingState = (ChatFeedPagingState) other;
        return Intrinsics.areEqual(this.refreshState, chatFeedPagingState.refreshState) && Intrinsics.areEqual(this.prependState, chatFeedPagingState.prependState) && Intrinsics.areEqual(this.itemSnapshotList, chatFeedPagingState.itemSnapshotList);
    }

    public int hashCode() {
        int iHashCode = ((this.refreshState.hashCode() * 31) + this.prependState.hashCode()) * 31;
        t<nk0.a> tVar = this.itemSnapshotList;
        return iHashCode + (tVar == null ? 0 : tVar.hashCode());
    }

    @NotNull
    public String toString() {
        return "ChatFeedPagingState(refreshState=" + this.refreshState + ", prependState=" + this.prependState + ", itemSnapshotList=" + this.itemSnapshotList + ")";
    }

    public ChatFeedPagingState(@NotNull u uVar, @NotNull u uVar2, @Nullable t<nk0.a> tVar) {
        Intrinsics.checkNotNullParameter(uVar, "refreshState");
        Intrinsics.checkNotNullParameter(uVar2, "prependState");
        this.refreshState = uVar;
        this.prependState = uVar2;
        this.itemSnapshotList = tVar;
    }

    public /* synthetic */ ChatFeedPagingState(u uVar, u uVar2, t tVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new u.c(false) : uVar, (i & 2) != 0 ? new u.c(false) : uVar2, (i & 4) != 0 ? null : tVar);
    }
}
