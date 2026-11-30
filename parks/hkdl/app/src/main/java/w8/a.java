package w8;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u0011 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u0005J\u0015\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0015¢\u0006\u0004\b \u0010\u0005J\u001f\u0010#\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R&\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010,R\"\u00103\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00064"}, d2 = {"Lw8/a;", "", "Key", "Value", "<init>", "()V", "Lw8/w;", "loadType", "Lw8/u;", "f", "(Lw8/w;)Lw8/u;", "Lw8/v;", "e", "()Lw8/v;", "Lw8/p0;", "pagingState", "", "a", "(Lw8/w;Lw8/p0;)Z", "Lw8/a$a;", "state", "", "j", "(Lw8/w;Lw8/a$a;)V", "h", "()Lw8/p0;", "Lkotlin/Pair;", "g", "()Lkotlin/Pair;", com.baidu.mapsdkplatform.comapi.d.a, "c", "(Lw8/w;)V", "b", "Lw8/u$a;", "errorState", "k", "(Lw8/w;Lw8/u$a;)V", "", "[Lw8/a$a;", "blockStates", "[Lw8/u$a;", "errors", "Lkotlin/collections/ArrayDeque;", "Lw8/a$b;", "Lkotlin/collections/ArrayDeque;", "pendingRequests", "Z", "i", "()Z", "l", "(Z)V", "refreshAllowed", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteMediatorAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/AccessorState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,460:1\n1747#2,3:461\n288#2,2:464\n288#2,2:466\n288#2,2:468\n*S KotlinDebug\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/AccessorState\n*L\n133#1:461,3\n173#1:464,2\n220#1:466,2\n224#1:468,2\n*E\n"})
final class a<Key, Value> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final EnumC0259a[] blockStates;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final u.Error[] errors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayDeque<b<Key, Value>> pendingRequests;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean refreshAllowed;

    /* JADX INFO: renamed from: w8.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lw8/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "UNBLOCKED", "COMPLETED", "REQUIRES_REFRESH", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EnumC0259a {
        UNBLOCKED,
        COMPLETED,
        REQUIRES_REFRESH
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lw8/a$b;", "", "Key", "Value", "Lw8/w;", "loadType", "Lw8/p0;", "pagingState", "<init>", "(Lw8/w;Lw8/p0;)V", "a", "Lw8/w;", "()Lw8/w;", "b", "Lw8/p0;", "()Lw8/p0;", "c", "(Lw8/p0;)V", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b<Key, Value> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final w loadType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private PagingState<Key, Value> pagingState;

        public b(w wVar, PagingState<Key, Value> pagingState) {
            Intrinsics.checkNotNullParameter(wVar, "loadType");
            Intrinsics.checkNotNullParameter(pagingState, "pagingState");
            this.loadType = wVar;
            this.pagingState = pagingState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final w getLoadType() {
            return this.loadType;
        }

        public final PagingState<Key, Value> b() {
            return this.pagingState;
        }

        public final void c(PagingState<Key, Value> pagingState) {
            Intrinsics.checkNotNullParameter(pagingState, "<set-?>");
            this.pagingState = pagingState;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
            int[] iArr2 = new int[EnumC0259a.values().length];
            try {
                iArr2[EnumC0259a.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[EnumC0259a.REQUIRES_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC0259a.UNBLOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a$b;", "it", "", "a", "(Lw8/a$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function1<b<Key, Value>, Boolean> {
        final /* synthetic */ w a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(w wVar) {
            super(1);
            this.a = wVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(b<Key, Value> bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
            return Boolean.valueOf(bVar.getLoadType() == this.a);
        }
    }

    public a() {
        int length = w.values().length;
        EnumC0259a[] enumC0259aArr = new EnumC0259a[length];
        for (int i = 0; i < length; i++) {
            enumC0259aArr[i] = EnumC0259a.UNBLOCKED;
        }
        this.blockStates = enumC0259aArr;
        int length2 = w.values().length;
        u.Error[] errorArr = new u.Error[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            errorArr[i2] = null;
        }
        this.errors = errorArr;
        this.pendingRequests = new ArrayDeque<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final u f(w loadType) throws NoWhenBranchMatchedException {
        EnumC0259a enumC0259a = this.blockStates[loadType.ordinal()];
        ArrayDeque<b<Key, Value>> arrayDeque = this.pendingRequests;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (((b) it.next()).getLoadType() == loadType) {
                    if (enumC0259a == EnumC0259a.REQUIRES_REFRESH) {
                        break;
                    }
                    return u.Loading.b;
                }
            }
        }
        u.Error error = this.errors[loadType.ordinal()];
        if (error != null) {
            return error;
        }
        int i = c.b[enumC0259a.ordinal()];
        if (i == 1) {
            return c.a[loadType.ordinal()] == 1 ? u.NotLoading.INSTANCE.b() : u.NotLoading.INSTANCE.a();
        }
        if (i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return u.NotLoading.INSTANCE.b();
    }

    public final boolean a(w loadType, PagingState<Key, Value> pagingState) {
        Object next;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        Iterator it = this.pendingRequests.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((b) next).getLoadType() != loadType);
        b bVar = (b) next;
        if (bVar != null) {
            bVar.c(pagingState);
            return false;
        }
        EnumC0259a enumC0259a = this.blockStates[loadType.ordinal()];
        if (enumC0259a == EnumC0259a.REQUIRES_REFRESH && loadType != w.REFRESH) {
            this.pendingRequests.add(new b(loadType, pagingState));
            return false;
        }
        if (enumC0259a != EnumC0259a.UNBLOCKED && loadType != w.REFRESH) {
            return false;
        }
        w wVar = w.REFRESH;
        if (loadType == wVar) {
            k(wVar, null);
        }
        if (this.errors[loadType.ordinal()] == null) {
            return this.pendingRequests.add(new b(loadType, pagingState));
        }
        return false;
    }

    public final void b() {
        int length = this.errors.length;
        for (int i = 0; i < length; i++) {
            this.errors[i] = null;
        }
    }

    public final void c(w loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        CollectionsKt.removeAll(this.pendingRequests, new d(loadType));
    }

    public final void d() {
        this.pendingRequests.clear();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final LoadStates e() throws NoWhenBranchMatchedException {
        return new LoadStates(f(w.REFRESH), f(w.PREPEND), f(w.APPEND));
    }

    public final Pair<w, PagingState<Key, Value>> g() {
        Object next;
        Iterator it = this.pendingRequests.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            b bVar = (b) next;
            if (bVar.getLoadType() != w.REFRESH && this.blockStates[bVar.getLoadType().ordinal()] == EnumC0259a.UNBLOCKED) {
                break;
            }
        }
        b bVar2 = (b) next;
        if (bVar2 != null) {
            return TuplesKt.to(bVar2.getLoadType(), bVar2.b());
        }
        return null;
    }

    public final PagingState<Key, Value> h() {
        Object next;
        Iterator it = this.pendingRequests.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((b) next).getLoadType() != w.REFRESH);
        b bVar = (b) next;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getRefreshAllowed() {
        return this.refreshAllowed;
    }

    public final void j(w loadType, EnumC0259a state) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(state, "state");
        this.blockStates[loadType.ordinal()] = state;
    }

    public final void k(w loadType, u.Error errorState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.errors[loadType.ordinal()] = errorState;
    }

    public final void l(boolean z) {
        this.refreshAllowed = z;
    }
}
