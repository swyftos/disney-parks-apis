package uo;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: uo.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001'BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001a\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b!\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b%\u0010\u0016¨\u0006("}, d2 = {"Luo/a;", "Luo/c;", "", "icon", "", "emphasizedText", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navEntry", "stringIcon", "", "isSearchButton", "id", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;ZLjava/lang/String;)V", "getViewType", "()I", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)Ljava/lang/CharSequence;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Ljava/lang/String;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "f", "Z", "h", "()Z", "e", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SAYTCell extends c {
    public static final int VIEW_TYPE = 1102;

    @Nullable
    private final String emphasizedText;

    @Nullable
    private final Integer icon;

    @Nullable
    private final String id;
    private final boolean isSearchButton;

    @Nullable
    private final NavigationEntry<?> navEntry;

    @Nullable
    private final String stringIcon;

    public SAYTCell(@Nullable Integer num, @Nullable String str, @Nullable NavigationEntry<?> navigationEntry, @Nullable String str2, boolean z, @Nullable String str3) {
        super(navigationEntry, str, str, str3);
        this.icon = num;
        this.emphasizedText = str;
        this.navEntry = navigationEntry;
        this.stringIcon = str2;
        this.isSearchButton = z;
        this.id = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public String getId() {
        return this.id;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SAYTCell)) {
            return false;
        }
        SAYTCell sAYTCell = (SAYTCell) other;
        return Intrinsics.areEqual(this.icon, sAYTCell.icon) && Intrinsics.areEqual(this.emphasizedText, sAYTCell.emphasizedText) && Intrinsics.areEqual(this.navEntry, sAYTCell.navEntry) && Intrinsics.areEqual(this.stringIcon, sAYTCell.stringIcon) && this.isSearchButton == sAYTCell.isSearchButton && Intrinsics.areEqual(this.id, sAYTCell.id);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getStringIcon() {
        return this.stringIcon;
    }

    @NotNull
    public final CharSequence g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Spanned spannedFromHtml = Html.fromHtml("&zwj;" + getText(), 0, null, new com.disney.wdpro.facilityui.search.b(context));
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }

    public int getViewType() {
        return VIEW_TYPE;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsSearchButton() {
        return this.isSearchButton;
    }

    public int hashCode() {
        Integer num = this.icon;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.emphasizedText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        NavigationEntry<?> navigationEntry = this.navEntry;
        int iHashCode3 = (iHashCode2 + (navigationEntry == null ? 0 : navigationEntry.hashCode())) * 31;
        String str2 = this.stringIcon;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isSearchButton)) * 31;
        String str3 = this.id;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SAYTCell(icon=" + this.icon + ", emphasizedText=" + this.emphasizedText + ", navEntry=" + this.navEntry + ", stringIcon=" + this.stringIcon + ", isSearchButton=" + this.isSearchButton + ", id=" + this.id + ")";
    }

    public /* synthetic */ SAYTCell(Integer num, String str, NavigationEntry navigationEntry, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, (i & 4) != 0 ? null : navigationEntry, str2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str3);
    }
}
