package dl;

import androidx.compose.ui.graphics.k0;
import com.couchbase.lite.internal.core.C4Constants;
import gl.ComponentThemes;
import gl.GradientStop;
import gl.NavigationBarTheme;
import gl.NotificationIndicatorTheme;
import gl.SurfaceTheme;
import gl.TabTheme;
import gl.Typography;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ldl/o;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Ldl/d;", "data", "Lgl/e;", "c", "(Ldl/d;)Lgl/e;", C4Constants.LogDomain.DEFAULT, "argb", "Landroidx/compose/ui/graphics/i0;", "a", "(J)J", "Ldl/e;", "Lgl/i;", "d", "(Ldl/e;)Lgl/i;", "Ldl/a;", "bundle", "Lgl/a;", "b", "(Ldl/a;)Lgl/a;", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nThemeResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThemeResponseMapper.kt\ncom/disney/vista_theme_engine/bridge/ThemeResponseMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public final class o {

    @NotNull
    public static final o a = new o();

    private o() {
    }

    private final long a(long argb) {
        return k0.d(argb);
    }

    private final NavigationBarTheme c(NavigationBarTokensData data) {
        Typography typographyD;
        Typography typographyD2;
        Typography typography = new Typography(data.getFontFamily(), (float) data.getFontSize(), (int) data.getFontWeight(), (float) data.getLineHeight(), (float) data.getLetterSpacing());
        TabBarTypographyData selectedTypography = data.getSelectedTypography();
        Typography typography2 = (selectedTypography == null || (typographyD2 = d(selectedTypography)) == null) ? typography : typographyD2;
        TabBarTypographyData unselectedTypography = data.getUnselectedTypography();
        return new NavigationBarTheme((float) data.getContainerPaddingLeft(), (float) data.getContainerPaddingRight(), (float) data.getContainerPaddingTop(), (float) data.getContainerPaddingBottom(), CollectionsKt.listOf(new GradientStop[]{new GradientStop(a(data.getContainerGradientStop1Color()), 0.0f, null), new GradientStop(a(data.getContainerGradientStop2Color()), 1.0f, null)}), new SurfaceTheme(a(data.getContainerBackgroundColor()), (float) data.getContainerBorderRadius(), (float) data.getContainerShadowOffsetX(), (float) data.getContainerShadowOffsetY(), (float) data.getContainerShadowBlurRadius(), (float) data.getContainerShadowSpread(), a(data.getContainerShadowColor()), null), new TabTheme((float) data.getTabWidth(), (float) data.getTabPaddingTop(), (float) data.getTabPaddingBottom(), (float) data.getIconToLabelSpacing(), a(data.getSelectedTextColor()), a(data.getUnselectedTextColor()), (float) data.getIconSize(), typography, typography2, (unselectedTypography == null || (typographyD = d(unselectedTypography)) == null) ? typography : typographyD, null), new NotificationIndicatorTheme(a(data.getNotificationIndicatorAlertBackgroundColor()), (float) data.getNotificationIndicatorXSmallMinWidth(), (float) data.getNotificationIndicatorXSmallMinHeight(), (float) data.getNotificationIndicatorCornerRadius(), null));
    }

    private final Typography d(TabBarTypographyData tabBarTypographyData) {
        return new Typography(tabBarTypographyData.getFontFamily(), (float) tabBarTypographyData.getFontSize(), (int) tabBarTypographyData.getFontWeight(), (float) tabBarTypographyData.getLineHeight(), (float) tabBarTypographyData.getLetterSpacing());
    }

    @NotNull
    public final ComponentThemes b(@NotNull ComponentThemeBundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        NavigationBarTokensData navigationBar = bundle.getNavigationBar();
        return new ComponentThemes(navigationBar != null ? a.c(navigationBar) : null);
    }
}
