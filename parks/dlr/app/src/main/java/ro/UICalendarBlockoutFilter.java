package ro;

import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ro.c0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, d2 = {"Lro/c0;", "Lcom/disney/wdpro/facilityui/views/ParkHoursHeader$b;", "", "filterBlockoutType", "filterDisplayName", "filterWebViewLink", "filterWebViewTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "p1", "K", "W1", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFilterBlockoutType", "getFilterDisplayName", "getFilterWebViewLink", "getFilterWebViewTitle", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UICalendarBlockoutFilter implements ParkHoursHeader.b {

    @NotNull
    private final String filterBlockoutType;

    @NotNull
    private final String filterDisplayName;

    @Nullable
    private final String filterWebViewLink;

    @Nullable
    private final String filterWebViewTitle;

    public UICalendarBlockoutFilter(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "filterBlockoutType");
        Intrinsics.checkNotNullParameter(str2, "filterDisplayName");
        this.filterBlockoutType = str;
        this.filterDisplayName = str2;
        this.filterWebViewLink = str3;
        this.filterWebViewTitle = str4;
    }

    @Override // com.disney.wdpro.facilityui.views.ParkHoursHeader.b
    @Nullable
    /* JADX INFO: renamed from: K, reason: from getter */
    public String getFilterWebViewTitle() {
        return this.filterWebViewTitle;
    }

    @Override // com.disney.wdpro.facilityui.views.ParkHoursHeader.b
    @NotNull
    /* JADX INFO: renamed from: W1, reason: from getter */
    public String getFilterBlockoutType() {
        return this.filterBlockoutType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UICalendarBlockoutFilter)) {
            return false;
        }
        UICalendarBlockoutFilter uICalendarBlockoutFilter = (UICalendarBlockoutFilter) other;
        return Intrinsics.areEqual(this.filterBlockoutType, uICalendarBlockoutFilter.filterBlockoutType) && Intrinsics.areEqual(this.filterDisplayName, uICalendarBlockoutFilter.filterDisplayName) && Intrinsics.areEqual(this.filterWebViewLink, uICalendarBlockoutFilter.filterWebViewLink) && Intrinsics.areEqual(this.filterWebViewTitle, uICalendarBlockoutFilter.filterWebViewTitle);
    }

    @Override // com.disney.wdpro.facilityui.views.ParkHoursHeader.b
    @NotNull
    /* JADX INFO: renamed from: getDisplayName, reason: from getter */
    public String getFilterDisplayName() {
        return this.filterDisplayName;
    }

    public int hashCode() {
        int iHashCode = ((this.filterBlockoutType.hashCode() * 31) + this.filterDisplayName.hashCode()) * 31;
        String str = this.filterWebViewLink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.filterWebViewTitle;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.disney.wdpro.facilityui.views.ParkHoursHeader.b
    @Nullable
    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getFilterWebViewLink() {
        return this.filterWebViewLink;
    }

    @NotNull
    public String toString() {
        return "UICalendarBlockoutFilter(filterBlockoutType=" + this.filterBlockoutType + ", filterDisplayName=" + this.filterDisplayName + ", filterWebViewLink=" + this.filterWebViewLink + ", filterWebViewTitle=" + this.filterWebViewTitle + ")";
    }
}
