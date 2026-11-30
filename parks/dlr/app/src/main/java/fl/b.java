package fl;

import androidx.compose.ui.graphics.k0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0017"}, d2 = {"Lfl/b;", "", "<init>", "()V", "", "isDarkMode", "Lfl/e;", "c", "(Z)Lfl/e;", "Lfl/a;", "a", "(Z)Lfl/a;", "Lfl/i;", "b", "Lfl/i;", "e", "()Lfl/i;", "defaultTypography", "getDefaultSelectedTypography", "defaultSelectedTypography", "d", "getDefaultUnselectedTypography", "defaultUnselectedTypography", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Typography defaultTypography = new Typography("InspireTWDC", 10.0f, 600, 14.0f, 0.2f);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Typography defaultSelectedTypography = new Typography("InspireTWDC", 10.0f, RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM, 14.0f, 0.2f);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Typography defaultUnselectedTypography = new Typography("InspireTWDC", 10.0f, 600, 14.0f, 0.2f);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lfl/b$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "b", "J", "f", "()J", "surfaceBackground", "c", "a", "gradientStop1", "d", "gradientStop2", "e", "shadow", "selectedText", "g", "unselectedText", "h", "notificationAlert", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class a {

        @NotNull
        public static final a a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final long surfaceBackground = k0.d(4294967295L);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final long gradientStop1 = k0.b(16317183);

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final long gradientStop2 = k0.d(3774413567L);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final long shadow = k0.b(692344194);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final long selectedText = k0.d(4279772489L);

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final long unselectedText = k0.d(4284839329L);

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private static final long notificationAlert = k0.d(4292035138L);

        private a() {
        }

        public final long a() {
            return gradientStop1;
        }

        public final long b() {
            return gradientStop2;
        }

        public final long c() {
            return notificationAlert;
        }

        public final long d() {
            return selectedText;
        }

        public final long e() {
            return shadow;
        }

        public final long f() {
            return surfaceBackground;
        }

        public final long g() {
            return unselectedText;
        }
    }

    private b() {
    }

    public static /* synthetic */ ComponentThemes b(b bVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return bVar.a(z);
    }

    public static /* synthetic */ NavigationBarTheme d(b bVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return bVar.c(z);
    }

    @NotNull
    public final ComponentThemes a(boolean isDarkMode) {
        return new ComponentThemes(c(isDarkMode));
    }

    @NotNull
    public final NavigationBarTheme c(boolean isDarkMode) {
        a aVar = a.a;
        List listListOf = CollectionsKt.listOf(new GradientStop[]{new GradientStop(aVar.a(), 0.0f, null), new GradientStop(aVar.b(), 1.0f, null)});
        SurfaceTheme surfaceTheme = new SurfaceTheme(aVar.f(), 999.0f, 0.0f, 8.0f, 24.0f, 0.0f, aVar.e(), null);
        long jD = aVar.d();
        long jG = aVar.g();
        Typography typography = defaultUnselectedTypography;
        return new NavigationBarTheme(8.0f, 8.0f, 4.0f, 4.0f, listListOf, surfaceTheme, new TabTheme(68.0f, 6.0f, 2.0f, 6.0f, jD, jG, 20.0f, typography, defaultSelectedTypography, typography, null), new NotificationIndicatorTheme(aVar.c(), 8.0f, 8.0f, 999.0f, null));
    }

    @NotNull
    public final Typography e() {
        return defaultTypography;
    }
}
