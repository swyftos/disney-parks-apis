package yi0;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR#\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Lyi0/h;", "", "<init>", "()V", "", "query", "", "a", "(Ljava/lang/String;)Lkotlin/Unit;", "", "index", "c", "(I)V", "Lzm0/d0;", "", "Lzm0/d0;", "_recentQueries", "Lkotlinx/coroutines/flow/StateFlow;", "b", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "recentQueries", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentSearchHistoryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentSearchHistoryRepository.kt\ncom/salesforce/android/smi/ui/internal/common/domain/RecentSearchHistoryRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,29:1\n1#2:30\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d0<List<String>> _recentQueries;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<String>> recentQueries;

    /* JADX INFO: renamed from: yi0.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lyi0/h$a;", "Lzg0/h;", "Lyi0/h;", "", "<init>", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends zg0.h<h, Unit> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h l(Unit unit) {
            Intrinsics.checkNotNullParameter(unit, "it");
            return new h(null);
        }

        private Companion() {
            super(new Function1() { // from class: yi0.g
                public final Object invoke(Object obj) {
                    return h.Companion.l((Unit) obj);
                }
            }, (Function1) null, (Function2) null, 6, (DefaultConstructorMarker) null);
        }
    }

    public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public final Unit a(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        if (StringsKt.isBlank(query)) {
            query = null;
        }
        if (query == null) {
            return null;
        }
        this._recentQueries.setValue(CollectionsKt.plus((List) this._recentQueries.getValue(), query));
        return Unit.INSTANCE;
    }

    @NotNull
    public final StateFlow<List<String>> b() {
        return this.recentQueries;
    }

    public final void c(int index) {
        List mutableList = CollectionsKt.toMutableList((Collection) this._recentQueries.getValue());
        if (index < 0 || index >= mutableList.size()) {
            return;
        }
        d0<List<String>> d0Var = this._recentQueries;
        mutableList.remove(index);
        d0Var.setValue(mutableList);
    }

    private h() {
        d0<List<String>> d0VarA = s0.a(CollectionsKt.emptyList());
        this._recentQueries = d0VarA;
        this.recentQueries = k.c(d0VarA);
    }
}
