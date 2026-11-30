package nr;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: nr.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnr/a;", StringUtils.EMPTY, StringUtils.EMPTY, "mapIdentifier", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", StringUtils.EMPTY, "colors", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeLightUpColorTheme {

    @NotNull
    private final List<String> colors;

    @NotNull
    private final String mapIdentifier;

    @NotNull
    private final TextWithAccessibility title;

    public HawkeyeLightUpColorTheme(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "mapIdentifier");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(list, "colors");
        this.mapIdentifier = str;
        this.title = textWithAccessibility;
        this.colors = list;
    }

    @NotNull
    public final List<String> a() {
        return this.colors;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMapIdentifier() {
        return this.mapIdentifier;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeLightUpColorTheme)) {
            return false;
        }
        HawkeyeLightUpColorTheme hawkeyeLightUpColorTheme = (HawkeyeLightUpColorTheme) other;
        return Intrinsics.areEqual(this.mapIdentifier, hawkeyeLightUpColorTheme.mapIdentifier) && Intrinsics.areEqual(this.title, hawkeyeLightUpColorTheme.title) && Intrinsics.areEqual(this.colors, hawkeyeLightUpColorTheme.colors);
    }

    public int hashCode() {
        return (((this.mapIdentifier.hashCode() * 31) + this.title.hashCode()) * 31) + this.colors.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeLightUpColorTheme(mapIdentifier=" + this.mapIdentifier + ", title=" + this.title + ", colors=" + this.colors + ")";
    }
}
