package p50;

import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import i50.m;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m60.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lp50/b;", "Lm60/b;", "Li50/m;", FriendsAndFamilyApiClientImpl.SEG_GUEST, "Li50/c;", "conflictType", "<init>", "(Li50/m;Li50/c;)V", "", "getViewType", "()I", "Li50/m;", "a", "()Li50/m;", "setGuest", "(Li50/m;)V", "Li50/c;", "getConflictType", "()Li50/c;", "setConflictType", "(Li50/c;)V", "", "isInConflict", "Z", "()Z", "b", "(Z)V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends m60.b {
    private i50.c conflictType;
    private m guest;
    private boolean isInConflict;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: p50.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lp50/b$a;", "", "<init>", "()V", "Ljava/util/Comparator;", "Lp50/b;", "Lkotlin/Comparator;", "c", "()Ljava/util/Comparator;", "sortComparator", "", "VIEW_TYPE", "I", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int b(b bVar, b bVar2) {
            return e.INSTANCE.b().compare(bVar.getGuest(), bVar2.getGuest());
        }

        public final Comparator<b> c() {
            return new Comparator() { // from class: p50.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return b.Companion.b((b) obj, (b) obj2);
                }
            };
        }

        private Companion() {
        }
    }

    public b(m mVar, i50.c cVar) {
        Intrinsics.checkNotNullParameter(mVar, FriendsAndFamilyApiClientImpl.SEG_GUEST);
        this.guest = mVar;
        this.conflictType = cVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final m getGuest() {
        return this.guest;
    }

    public final void b(boolean z) {
        this.isInConflict = z;
    }

    public int getViewType() {
        return 10042;
    }
}
