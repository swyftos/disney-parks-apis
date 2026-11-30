package qv;

import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeThemeView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: qv.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lqv/a;", "", "", "id", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "categoryName", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeThemeView$a;", "themes", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "c", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeUiThemeCategory {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility categoryName;

    @NotNull
    private final String id;

    @NotNull
    private final List<HawkeyeThemeView.HawkeyeThemeUiModel> themes;

    public HawkeyeUiThemeCategory(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<HawkeyeThemeView.HawkeyeThemeUiModel> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "categoryName");
        Intrinsics.checkNotNullParameter(list, "themes");
        this.id = str;
        this.categoryName = textWithAccessibility;
        this.themes = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<HawkeyeThemeView.HawkeyeThemeUiModel> c() {
        return this.themes;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeUiThemeCategory)) {
            return false;
        }
        HawkeyeUiThemeCategory hawkeyeUiThemeCategory = (HawkeyeUiThemeCategory) other;
        return Intrinsics.areEqual(this.id, hawkeyeUiThemeCategory.id) && Intrinsics.areEqual(this.categoryName, hawkeyeUiThemeCategory.categoryName) && Intrinsics.areEqual(this.themes, hawkeyeUiThemeCategory.themes);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.categoryName.hashCode()) * 31) + this.themes.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeUiThemeCategory(id=" + this.id + ", categoryName=" + this.categoryName + ", themes=" + this.themes + ")";
    }
}
