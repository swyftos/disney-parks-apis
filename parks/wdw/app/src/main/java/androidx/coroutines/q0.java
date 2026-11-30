package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/room/q0;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "sql", "Lkotlin/Function1;", "Lq9/d;", ResidentOffersDataFactory.EMPTY_STRING, "onBindStatement", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "c", "()Lkotlin/jvm/functions/Function1;", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function1;", "bindingFunction", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String sql;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function1<d, Unit> bindingFunction;

    @JvmOverloads
    public q0(@NotNull String str, @NotNull final Function1<? super d, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "sql");
        Intrinsics.checkNotNullParameter(function1, "onBindStatement");
        this.sql = str;
        this.bindingFunction = new Function1() { // from class: androidx.room.p0
            public final Object invoke(Object obj) {
                return q0.b(function1, (d) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(Function1 function1, d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        function1.invoke(new c(dVar));
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function1<d, Unit> c() {
        return this.bindingFunction;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSql() {
        return this.sql;
    }
}
