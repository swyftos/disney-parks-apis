package gj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lgj/m;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "number", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Ljava/lang/String;)V", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "Lgj/o;", "operator", "d", "(Lgj/m;Lgj/o;)I", "a", "Ljava/lang/String;", "b", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class m {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static p<m> c = new p<>();

    @NotNull
    private static final j<m> d = new j() { // from class: gj.l
        @Override // gj.j
        public final Object create() {
            return m.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private String number;

    /* JADX INFO: renamed from: gj.m$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lgj/m$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "n", "Lgj/m;", "a", "(Ljava/lang/String;)Lgj/m;", "number", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lgj/m;)V", "Lgj/j;", "numberWithPatternInstanceCreator", "Lgj/j;", "Lgj/p;", "recycler", "Lgj/p;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final m a(String n) {
            m mVar = (m) m.c.a(m.d);
            mVar.f(n);
            return mVar;
        }

        public final void b(m number) {
            Intrinsics.checkNotNullParameter(number, "number");
            m.c.b(number);
        }

        private Companion() {
        }
    }

    private m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m e() {
        return new m();
    }

    public final int d(m other, o operator) {
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(operator, "operator");
        if (Intrinsics.areEqual(this.number, "*") || Intrinsics.areEqual(other.number, "*")) {
            return 0;
        }
        String str = this.number;
        if (str == null && other.number == null) {
            return 0;
        }
        if (str == null) {
            str = (operator == o.LTE || operator == o.LT) ? "0" : "99999999999";
        }
        String str2 = other.number;
        String str3 = str2 != null ? str2 : "0";
        try {
            return Intrinsics.compare(Integer.parseInt(str), Integer.parseInt(str3));
        } catch (NumberFormatException unused) {
            return str.compareTo(str3);
        }
    }

    public boolean equals(Object other) {
        if (!(other instanceof m)) {
            return false;
        }
        m mVar = (m) other;
        if (Intrinsics.areEqual(mVar.number, this.number)) {
            return true;
        }
        return (Intrinsics.areEqual(mVar.number, "*") && this.number != null) || (Intrinsics.areEqual(this.number, "*") && mVar.number != null);
    }

    public final void f(String number) {
        this.number = number;
    }

    public int hashCode() {
        String str = this.number;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
