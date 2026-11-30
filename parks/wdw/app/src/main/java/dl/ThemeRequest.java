package dl;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: dl.n, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0003\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0004\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Ldl/n;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "isDarkMode", "isHighContrast", C4Constants.LogDomain.DEFAULT, "viewportWidth", "Ldl/m;", "themeName", "<init>", "(ZZDLdl/m;)V", C4Constants.LogDomain.DEFAULT, "a", "()Ljava/util/List;", "other", "equals", "(Ljava/lang/Object;)Z", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", "Z", "()Z", "b", "c", "D", "getViewportWidth", "()D", "d", "Ldl/m;", "getThemeName", "()Ldl/m;", "e", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ThemeRequest {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isDarkMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean isHighContrast;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final double viewportWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final m themeName;

    /* JADX INFO: renamed from: dl.n$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ldl/n$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "pigeonVar_list", "Ldl/n;", "a", "(Ljava/util/List;)Ldl/n;", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ThemeRequest a(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            Object obj3 = pigeonVar_list.get(2);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj3).doubleValue();
            Object obj4 = pigeonVar_list.get(3);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.disney.vista_theme_engine.bridge.ThemeName");
            return new ThemeRequest(zBooleanValue, zBooleanValue2, dDoubleValue, (m) obj4);
        }

        private Companion() {
        }
    }

    public ThemeRequest(boolean z, boolean z2, double d, @NotNull m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "themeName");
        this.isDarkMode = z;
        this.isHighContrast = z2;
        this.viewportWidth = d;
        this.themeName = mVar;
    }

    @NotNull
    public final List<Object> a() {
        return CollectionsKt.listOf(new Object[]{Boolean.valueOf(this.isDarkMode), Boolean.valueOf(this.isHighContrast), Double.valueOf(this.viewportWidth), this.themeName});
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof ThemeRequest)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return g.a.a(a(), ((ThemeRequest) other).a());
    }

    public int hashCode() {
        return a().hashCode();
    }

    @NotNull
    public String toString() {
        return "ThemeRequest(isDarkMode=" + this.isDarkMode + ", isHighContrast=" + this.isHighContrast + ", viewportWidth=" + this.viewportWidth + ", themeName=" + this.themeName + ")";
    }
}
