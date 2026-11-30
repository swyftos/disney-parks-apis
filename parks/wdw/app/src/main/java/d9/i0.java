package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 \u001a*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0013BE\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c¨\u0006\u001d"}, d2 = {"Ld9/i0;", ResidentOffersDataFactory.EMPTY_STRING, "T", "Lpo0/i;", "Ld9/a0;", "flow", "Ld9/f1;", "uiReceiver", "Ld9/r;", "hintReceiver", "Lkotlin/Function0;", "Ld9/a0$b;", "cachedPageEvent", "<init>", "(Lpo0/i;Ld9/f1;Ld9/r;Lkotlin/jvm/functions/Function0;)V", "c", "()Ld9/a0$b;", "a", "Lpo0/i;", "d", "()Lpo0/i;", "b", "Ld9/f1;", "f", "()Ld9/f1;", "Ld9/r;", "e", "()Ld9/r;", "Lkotlin/jvm/functions/Function0;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i0<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final f1 f = new c();

    @NotNull
    private static final r g = new b();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final po0.i<a0<T>> flow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final f1 uiReceiver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final r hintReceiver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Function0<a0.b<T>> cachedPageEvent;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", ResidentOffersDataFactory.EMPTY_STRING, "f", "()Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0 {
        public static final a l = new a();

        a() {
            super(0);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"d9/i0$b", "Ld9/r;", "Ld9/h1;", "viewportHint", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/h1;)V", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b implements r {
        b() {
        }

        @Override // d9.r
        public void a(@NotNull h1 viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"d9/i0$c", "Ld9/f1;", ResidentOffersDataFactory.EMPTY_STRING, "retry", "()V", "refresh", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c implements f1 {
        c() {
        }

        @Override // d9.f1
        public void refresh() {
        }

        @Override // d9.f1
        public void retry() {
        }
    }

    /* JADX INFO: renamed from: d9.i0$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ld9/i0$d;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "T", ResidentOffersDataFactory.EMPTY_STRING, "data", "Ld9/i0;", "a", "(Ljava/util/List;)Ld9/i0;", "Ld9/f1;", "NOOP_UI_RECEIVER", "Ld9/f1;", "c", "()Ld9/f1;", "Ld9/r;", "NOOP_HINT_RECEIVER", "Ld9/r;", "b", "()Ld9/r;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: d9.i0$d$a */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Ld9/a0$b;", "f", "()Ld9/a0$b;"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function0<a0.b<T>> {
            final /* synthetic */ List<T> l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(List<? extends T> list) {
                super(0);
                this.l = list;
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final a0.b<T> invoke() {
                return a0.b.INSTANCE.c(CollectionsKt.listOf(new TransformablePage(0, this.l)), 0, 0, LoadStates.INSTANCE.a(), null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <T> i0<T> a(@NotNull List<? extends T> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new i0<>(po0.k.M(new a0.d(data, null, null)), c(), b(), new a(data));
        }

        @NotNull
        public final r b() {
            return i0.g;
        }

        @NotNull
        public final f1 c() {
            return i0.f;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i0(@NotNull po0.i<? extends a0<T>> iVar, @NotNull f1 f1Var, @NotNull r rVar, @NotNull Function0<a0.b<T>> function0) {
        Intrinsics.checkNotNullParameter(iVar, "flow");
        Intrinsics.checkNotNullParameter(f1Var, "uiReceiver");
        Intrinsics.checkNotNullParameter(rVar, "hintReceiver");
        Intrinsics.checkNotNullParameter(function0, "cachedPageEvent");
        this.flow = iVar;
        this.uiReceiver = f1Var;
        this.hintReceiver = rVar;
        this.cachedPageEvent = function0;
    }

    @Nullable
    public final a0.b<T> c() {
        return (a0.b) this.cachedPageEvent.invoke();
    }

    @NotNull
    public final po0.i<a0<T>> d() {
        return this.flow;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final r getHintReceiver() {
        return this.hintReceiver;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final f1 getUiReceiver() {
        return this.uiReceiver;
    }

    public /* synthetic */ i0(po0.i iVar, f1 f1Var, r rVar, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, f1Var, rVar, (i & 8) != 0 ? a.l : function0);
    }
}
