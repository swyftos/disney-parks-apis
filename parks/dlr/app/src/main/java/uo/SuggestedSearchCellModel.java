package uo;

import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: uo.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u001e"}, d2 = {"Luo/b;", "Luo/c;", "", "cellText", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navEntry", "", "isHeader", "cellKeyword", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry;ZLjava/lang/String;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Z", "d", "()Z", "setHeader", "(Z)V", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SuggestedSearchCellModel extends c {
    public static final int VIEW_TYPE = 1101;

    @Nullable
    private final String cellKeyword;

    @NotNull
    private final String cellText;
    private boolean isHeader;

    @Nullable
    private final NavigationEntry<?> navEntry;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SuggestedSearchCellModel(@NotNull String str, @Nullable NavigationEntry<?> navigationEntry, boolean z, @Nullable String str2) {
        super(navigationEntry, str, str2, null, 8, null);
        Intrinsics.checkNotNullParameter(str, "cellText");
        this.cellText = str;
        this.navEntry = navigationEntry;
        this.isHeader = z;
        this.cellKeyword = str2;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsHeader() {
        return this.isHeader;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestedSearchCellModel)) {
            return false;
        }
        SuggestedSearchCellModel suggestedSearchCellModel = (SuggestedSearchCellModel) other;
        return Intrinsics.areEqual(this.cellText, suggestedSearchCellModel.cellText) && Intrinsics.areEqual(this.navEntry, suggestedSearchCellModel.navEntry) && this.isHeader == suggestedSearchCellModel.isHeader && Intrinsics.areEqual(this.cellKeyword, suggestedSearchCellModel.cellKeyword);
    }

    public int getViewType() {
        return VIEW_TYPE;
    }

    public int hashCode() {
        int iHashCode = this.cellText.hashCode() * 31;
        NavigationEntry<?> navigationEntry = this.navEntry;
        int iHashCode2 = (((iHashCode + (navigationEntry == null ? 0 : navigationEntry.hashCode())) * 31) + Boolean.hashCode(this.isHeader)) * 31;
        String str = this.cellKeyword;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SuggestedSearchCellModel(cellText=" + this.cellText + ", navEntry=" + this.navEntry + ", isHeader=" + this.isHeader + ", cellKeyword=" + this.cellKeyword + ")";
    }
}
