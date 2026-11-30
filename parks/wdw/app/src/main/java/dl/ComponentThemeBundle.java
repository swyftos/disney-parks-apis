package dl;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: dl.a, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00072\u00020\u0001:\u0001\u0013B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Ldl/a;", C4Constants.LogDomain.DEFAULT, "Ldl/d;", "navigationBar", "<init>", "(Ldl/d;)V", C4Constants.LogDomain.DEFAULT, "b", "()Ljava/util/List;", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", "a", "Ldl/d;", "()Ldl/d;", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ComponentThemeBundle {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    private final NavigationBarTokensData navigationBar;

    /* JADX INFO: renamed from: dl.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ldl/a$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "pigeonVar_list", "Ldl/a;", "a", "(Ljava/util/List;)Ldl/a;", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ComponentThemeBundle a(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            return new ComponentThemeBundle((NavigationBarTokensData) pigeonVar_list.get(0));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ComponentThemeBundle() {
        NavigationBarTokensData navigationBarTokensData = null;
        this(navigationBarTokensData, 1, navigationBarTokensData);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final NavigationBarTokensData getNavigationBar() {
        return this.navigationBar;
    }

    @NotNull
    public final List<Object> b() {
        return CollectionsKt.listOf(this.navigationBar);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof ComponentThemeBundle)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return g.a.a(b(), ((ComponentThemeBundle) other).b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    @NotNull
    public String toString() {
        return "ComponentThemeBundle(navigationBar=" + this.navigationBar + ")";
    }

    public ComponentThemeBundle(@Nullable NavigationBarTokensData navigationBarTokensData) {
        this.navigationBar = navigationBarTokensData;
    }

    public /* synthetic */ ComponentThemeBundle(NavigationBarTokensData navigationBarTokensData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : navigationBarTokensData);
    }
}
