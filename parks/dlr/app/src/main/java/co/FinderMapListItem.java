package co;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: co.d, reason: from toString */
/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0087\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\u0012\b\u0002\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00182\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b(\u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b+\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b,\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b-\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b.\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b3\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b4\u00101R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b5\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b6\u00101R$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010)\u001a\u0004\b7\u0010'\"\u0004\b8\u00109R$\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010/\u001a\u0004\b:\u00101\"\u0004\b;\u0010<R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010=\u001a\u0004\bB\u0010?R,\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010)\u001a\u0004\bH\u0010'R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010I\u001a\u0004\bJ\u0010KR\"\u0010\u001a\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010)\u001a\u0004\bL\u0010'\"\u0004\bM\u00109R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010)\u001a\u0004\bN\u0010'R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\bO\u0010'¨\u0006P"}, d2 = {"Lco/d;", "Lco/k;", "Ljava/io/Serializable;", "", "id", "name", "icon", "thumbnailUrl", "location", "", "status", "accessibleStatusString", "waitTime", "partySize", "facilityIcon", "facetStatus", "fastPassIcon", "fastPassLabel", "Lco/l;", "primaryCta", "secondaryCta", "Lkotlin/Lazy;", "moduleCta", "spot", "", "isInMultipleParks", "sortingKey", "facilityType", "waitTimeFacility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/CharSequence;Lco/l;Lco/l;Lkotlin/Lazy;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "hashCode", "Ljava/lang/String;", "getId", "getName", "j", "q", "k", "Ljava/lang/CharSequence;", TtmlNode.TAG_P, "()Ljava/lang/CharSequence;", "d", "r", "l", "f", "e", "h", "v", "(Ljava/lang/String;)V", "i", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "(Ljava/lang/CharSequence;)V", "Lco/l;", "b", "()Lco/l;", "c", "(Lco/l;)V", "m", "Lkotlin/Lazy;", "a", "()Lkotlin/Lazy;", "x", "(Lkotlin/Lazy;)V", "o", "Z", "t", "()Z", "n", "setSortingKey", "g", "s", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FinderMapListItem extends k implements Serializable {

    @Nullable
    private final CharSequence accessibleStatusString;

    @Nullable
    private final CharSequence facetStatus;

    @Nullable
    private final CharSequence facilityIcon;

    @Nullable
    private final String facilityType;

    @Nullable
    private String fastPassIcon;

    @Nullable
    private CharSequence fastPassLabel;

    @Nullable
    private final String icon;

    @Nullable
    private final String id;
    private final boolean isInMultipleParks;

    @Nullable
    private final String location;

    @Nullable
    private Lazy<MapPinCTA> moduleCta;

    @Nullable
    private final String name;

    @Nullable
    private final CharSequence partySize;

    @Nullable
    private MapPinCTA primaryCta;

    @Nullable
    private final MapPinCTA secondaryCta;

    @NotNull
    private String sortingKey;

    @Nullable
    private final String spot;

    @Nullable
    private final CharSequence status;

    @Nullable
    private final String thumbnailUrl;

    @Nullable
    private final CharSequence waitTime;

    @Nullable
    private final String waitTimeFacility;

    public FinderMapListItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 2097151, null);
    }

    @Override // co.k
    @Nullable
    public Lazy<MapPinCTA> a() {
        return this.moduleCta;
    }

    @Override // co.k
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public MapPinCTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // co.k
    public void c(@Nullable MapPinCTA mapPinCTA) {
        this.primaryCta = mapPinCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CharSequence getAccessibleStatusString() {
        return this.accessibleStatusString;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final CharSequence getFacetStatus() {
        return this.facetStatus;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderMapListItem)) {
            return false;
        }
        FinderMapListItem finderMapListItem = (FinderMapListItem) other;
        if (!Intrinsics.areEqual(getId(), finderMapListItem.getId()) || !Intrinsics.areEqual(this.name, finderMapListItem.name) || !Intrinsics.areEqual(this.icon, finderMapListItem.icon) || !Intrinsics.areEqual(this.thumbnailUrl, finderMapListItem.thumbnailUrl) || !Intrinsics.areEqual(this.location, finderMapListItem.location) || !Intrinsics.areEqual(this.status, finderMapListItem.status) || !Intrinsics.areEqual(this.accessibleStatusString, finderMapListItem.accessibleStatusString) || !Intrinsics.areEqual(this.waitTime, finderMapListItem.waitTime) || !Intrinsics.areEqual(this.partySize, finderMapListItem.partySize) || !Intrinsics.areEqual(this.facilityIcon, finderMapListItem.facilityIcon) || !Intrinsics.areEqual(this.facetStatus, finderMapListItem.facetStatus) || !Intrinsics.areEqual(this.fastPassIcon, finderMapListItem.fastPassIcon) || !Intrinsics.areEqual(this.fastPassLabel, finderMapListItem.fastPassLabel) || !Intrinsics.areEqual(getPrimaryCta(), finderMapListItem.getPrimaryCta()) || !Intrinsics.areEqual(getSecondaryCta(), finderMapListItem.getSecondaryCta())) {
            return false;
        }
        Lazy<MapPinCTA> lazyA = a();
        MapPinCTA mapPinCTA = lazyA != null ? (MapPinCTA) lazyA.getValue() : null;
        Lazy<MapPinCTA> lazyA2 = finderMapListItem.a();
        return Intrinsics.areEqual(mapPinCTA, lazyA2 != null ? (MapPinCTA) lazyA2.getValue() : null) && Intrinsics.areEqual(this.spot, finderMapListItem.spot) && this.isInMultipleParks == finderMapListItem.isInMultipleParks && Intrinsics.areEqual(getSortingKey(), finderMapListItem.getSortingKey()) && Intrinsics.areEqual(this.facilityType, finderMapListItem.facilityType) && Intrinsics.areEqual(this.waitTimeFacility, finderMapListItem.waitTimeFacility);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final CharSequence getFacilityIcon() {
        return this.facilityIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    @Override // co.k
    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public int getViewType() {
        return 1;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getFastPassIcon() {
        return this.fastPassIcon;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thumbnailUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.location;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CharSequence charSequence = this.status;
        int iHashCode6 = (iHashCode5 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.accessibleStatusString;
        int iHashCode7 = (iHashCode6 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.waitTime;
        int iHashCode8 = (iHashCode7 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        CharSequence charSequence4 = this.partySize;
        int iHashCode9 = (iHashCode8 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
        CharSequence charSequence5 = this.facilityIcon;
        int iHashCode10 = (iHashCode9 + (charSequence5 == null ? 0 : charSequence5.hashCode())) * 31;
        CharSequence charSequence6 = this.facetStatus;
        int iHashCode11 = (iHashCode10 + (charSequence6 == null ? 0 : charSequence6.hashCode())) * 31;
        String str6 = this.fastPassIcon;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        CharSequence charSequence7 = this.fastPassLabel;
        int iHashCode13 = (iHashCode12 + (charSequence7 == null ? 0 : charSequence7.hashCode())) * 31;
        MapPinCTA mapPinCTA = this.primaryCta;
        int iHashCode14 = (iHashCode13 + (mapPinCTA == null ? 0 : mapPinCTA.hashCode())) * 31;
        MapPinCTA mapPinCTA2 = this.secondaryCta;
        int iHashCode15 = (iHashCode14 + (mapPinCTA2 == null ? 0 : mapPinCTA2.hashCode())) * 31;
        Lazy<MapPinCTA> lazy = this.moduleCta;
        int iHashCode16 = (iHashCode15 + (lazy == null ? 0 : lazy.hashCode())) * 31;
        String str7 = this.spot;
        int iHashCode17 = (((((iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.isInMultipleParks)) * 31) + this.sortingKey.hashCode()) * 31;
        String str8 = this.facilityType;
        int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.waitTimeFacility;
        return iHashCode18 + (str9 != null ? str9.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final CharSequence getFastPassLabel() {
        return this.fastPassLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final CharSequence getPartySize() {
        return this.partySize;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public MapPinCTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public String getSortingKey() {
        return this.sortingKey;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSpot() {
        return this.spot;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final CharSequence getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final CharSequence getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getWaitTimeFacility() {
        return this.waitTimeFacility;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsInMultipleParks() {
        return this.isInMultipleParks;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.icon;
        String str4 = this.thumbnailUrl;
        String str5 = this.location;
        CharSequence charSequence = this.status;
        CharSequence charSequence2 = this.accessibleStatusString;
        CharSequence charSequence3 = this.waitTime;
        CharSequence charSequence4 = this.partySize;
        CharSequence charSequence5 = this.facilityIcon;
        CharSequence charSequence6 = this.facetStatus;
        String str6 = this.fastPassIcon;
        CharSequence charSequence7 = this.fastPassLabel;
        return "FinderMapListItem(id=" + str + ", name=" + str2 + ", icon=" + str3 + ", thumbnailUrl=" + str4 + ", location=" + str5 + ", status=" + ((Object) charSequence) + ", accessibleStatusString=" + ((Object) charSequence2) + ", waitTime=" + ((Object) charSequence3) + ", partySize=" + ((Object) charSequence4) + ", facilityIcon=" + ((Object) charSequence5) + ", facetStatus=" + ((Object) charSequence6) + ", fastPassIcon=" + str6 + ", fastPassLabel=" + ((Object) charSequence7) + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", spot=" + this.spot + ", isInMultipleParks=" + this.isInMultipleParks + ", sortingKey=" + this.sortingKey + ", facilityType=" + this.facilityType + ", waitTimeFacility=" + this.waitTimeFacility + ")";
    }

    public final void v(@Nullable String str) {
        this.fastPassIcon = str;
    }

    public final void w(@Nullable CharSequence charSequence) {
        this.fastPassLabel = charSequence;
    }

    public void x(@Nullable Lazy<MapPinCTA> lazy) {
        this.moduleCta = lazy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMapListItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3, @Nullable CharSequence charSequence4, @Nullable CharSequence charSequence5, @Nullable CharSequence charSequence6, @Nullable String str6, @Nullable CharSequence charSequence7, @Nullable MapPinCTA mapPinCTA, @Nullable MapPinCTA mapPinCTA2, @Nullable Lazy<MapPinCTA> lazy, @Nullable String str7, boolean z, @NotNull String str8, @Nullable String str9, @Nullable String str10) {
        super(null);
        Intrinsics.checkNotNullParameter(str8, "sortingKey");
        this.id = str;
        this.name = str2;
        this.icon = str3;
        this.thumbnailUrl = str4;
        this.location = str5;
        this.status = charSequence;
        this.accessibleStatusString = charSequence2;
        this.waitTime = charSequence3;
        this.partySize = charSequence4;
        this.facilityIcon = charSequence5;
        this.facetStatus = charSequence6;
        this.fastPassIcon = str6;
        this.fastPassLabel = charSequence7;
        this.primaryCta = mapPinCTA;
        this.secondaryCta = mapPinCTA2;
        this.moduleCta = lazy;
        this.spot = str7;
        this.isInMultipleParks = z;
        this.sortingKey = str8;
        this.facilityType = str9;
        this.waitTimeFacility = str10;
    }

    public /* synthetic */ FinderMapListItem(String str, String str2, String str3, String str4, String str5, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, CharSequence charSequence6, String str6, CharSequence charSequence7, MapPinCTA mapPinCTA, MapPinCTA mapPinCTA2, Lazy lazy, String str7, boolean z, String str8, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : charSequence, (i & 64) != 0 ? null : charSequence2, (i & 128) != 0 ? null : charSequence3, (i & 256) != 0 ? null : charSequence4, (i & 512) != 0 ? null : charSequence5, (i & 1024) != 0 ? null : charSequence6, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : charSequence7, (i & 8192) != 0 ? null : mapPinCTA, (i & 16384) != 0 ? null : mapPinCTA2, (i & 32768) != 0 ? null : lazy, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str7, (i & 131072) != 0 ? false : z, (i & 262144) != 0 ? "" : str8, (i & 524288) != 0 ? null : str9, (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : str10);
    }
}
