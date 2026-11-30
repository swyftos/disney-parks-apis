package yo;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yo.j0, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b!\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\"\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b#\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b$\u0010 R\u001d\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b(\u0010\u0013R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lyo/j0;", "", "", ResortConfigurationModel.MB_DESC_KEY, "iconOrWaitTimeNumber", "minutesWaitText", "", "isTextBold", "diningMiddleDescription", "deeplink", "subtitle", "isSubtitleBold", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "analyticsActionName", "identifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "e", "g", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "d", "b", "i", "j", "Lcom/disney/wdpro/aligator/NavigationEntry;", "h", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "a", "f", "l", "(Ljava/lang/String;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TipBoardDataItem {

    @Nullable
    private final String analyticsActionName;

    @Nullable
    private final String deeplink;

    @NotNull
    private final String description;

    @Nullable
    private final String diningMiddleDescription;

    @NotNull
    private final String iconOrWaitTimeNumber;

    @Nullable
    private String identifier;

    @Nullable
    private final Boolean isSubtitleBold;

    @Nullable
    private final Boolean isTextBold;

    @Nullable
    private final String minutesWaitText;

    @Nullable
    private final NavigationEntry<?> navigationEntry;

    @Nullable
    private final String subtitle;

    public TipBoardDataItem(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool2, @Nullable NavigationEntry<?> navigationEntry, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(str, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str2, "iconOrWaitTimeNumber");
        this.description = str;
        this.iconOrWaitTimeNumber = str2;
        this.minutesWaitText = str3;
        this.isTextBold = bool;
        this.diningMiddleDescription = str4;
        this.deeplink = str5;
        this.subtitle = str6;
        this.isSubtitleBold = bool2;
        this.navigationEntry = navigationEntry;
        this.analyticsActionName = str7;
        this.identifier = str8;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsActionName() {
        return this.analyticsActionName;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDiningMiddleDescription() {
        return this.diningMiddleDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIconOrWaitTimeNumber() {
        return this.iconOrWaitTimeNumber;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipBoardDataItem)) {
            return false;
        }
        TipBoardDataItem tipBoardDataItem = (TipBoardDataItem) other;
        return Intrinsics.areEqual(this.description, tipBoardDataItem.description) && Intrinsics.areEqual(this.iconOrWaitTimeNumber, tipBoardDataItem.iconOrWaitTimeNumber) && Intrinsics.areEqual(this.minutesWaitText, tipBoardDataItem.minutesWaitText) && Intrinsics.areEqual(this.isTextBold, tipBoardDataItem.isTextBold) && Intrinsics.areEqual(this.diningMiddleDescription, tipBoardDataItem.diningMiddleDescription) && Intrinsics.areEqual(this.deeplink, tipBoardDataItem.deeplink) && Intrinsics.areEqual(this.subtitle, tipBoardDataItem.subtitle) && Intrinsics.areEqual(this.isSubtitleBold, tipBoardDataItem.isSubtitleBold) && Intrinsics.areEqual(this.navigationEntry, tipBoardDataItem.navigationEntry) && Intrinsics.areEqual(this.analyticsActionName, tipBoardDataItem.analyticsActionName) && Intrinsics.areEqual(this.identifier, tipBoardDataItem.identifier);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMinutesWaitText() {
        return this.minutesWaitText;
    }

    @Nullable
    public final NavigationEntry<?> h() {
        return this.navigationEntry;
    }

    public int hashCode() {
        int iHashCode = ((this.description.hashCode() * 31) + this.iconOrWaitTimeNumber.hashCode()) * 31;
        String str = this.minutesWaitText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isTextBold;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.diningMiddleDescription;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deeplink;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.isSubtitleBold;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        NavigationEntry<?> navigationEntry = this.navigationEntry;
        int iHashCode8 = (iHashCode7 + (navigationEntry == null ? 0 : navigationEntry.hashCode())) * 31;
        String str5 = this.analyticsActionName;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.identifier;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getIsSubtitleBold() {
        return this.isSubtitleBold;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getIsTextBold() {
        return this.isTextBold;
    }

    public final void l(@Nullable String str) {
        this.identifier = str;
    }

    @NotNull
    public String toString() {
        return "TipBoardDataItem(description=" + this.description + ", iconOrWaitTimeNumber=" + this.iconOrWaitTimeNumber + ", minutesWaitText=" + this.minutesWaitText + ", isTextBold=" + this.isTextBold + ", diningMiddleDescription=" + this.diningMiddleDescription + ", deeplink=" + this.deeplink + ", subtitle=" + this.subtitle + ", isSubtitleBold=" + this.isSubtitleBold + ", navigationEntry=" + this.navigationEntry + ", analyticsActionName=" + this.analyticsActionName + ", identifier=" + this.identifier + ")";
    }

    public /* synthetic */ TipBoardDataItem(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, Boolean bool2, NavigationEntry navigationEntry, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : bool2, (i & 256) != 0 ? null : navigationEntry, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8);
    }
}
