package com.disney.commerce.hkdlcommercelib.features.collectable.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\t\u0010<\u001a\u00020\nHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\nHÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\nHÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J¹\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\bHÆ\u0001J\u0006\u0010H\u001a\u00020\bJ\u0013\u0010I\u001a\u00020\n2\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020\bHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001J\u0016\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010!R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010!R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0013\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010 \"\u0004\b+\u0010,R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001b\"\u0004\b.\u0010/R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010!\"\u0004\b0\u00101R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010/R\u001a\u0010\u0017\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010 \"\u0004\b5\u0010,¨\u0006S"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "Landroid/os/Parcelable;", "title", C4Constants.LogDomain.DEFAULT, "cardImageUrl", "detailImageUrl", "description", "displayOrder", C4Constants.LogDomain.DEFAULT, "isVisible", C4Constants.LogDomain.DEFAULT, "isAvailable", "scope", "actionLink", "requestLogin", "maxNumberOfCollectablesShown", "collectables", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableItem;", "achieved", "percentage", "isFinished", "playButtonText", "index", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;ZILjava/util/List;ILjava/lang/String;ZLjava/lang/String;I)V", "getTitle", "()Ljava/lang/String;", "getCardImageUrl", "getDetailImageUrl", "getDescription", "getDisplayOrder", "()I", "()Z", "getScope", "getActionLink", "getRequestLogin", "getMaxNumberOfCollectablesShown", "getCollectables", "()Ljava/util/List;", "setCollectables", "(Ljava/util/List;)V", "getAchieved", "setAchieved", "(I)V", "getPercentage", "setPercentage", "(Ljava/lang/String;)V", "setFinished", "(Z)V", "getPlayButtonText", "setPlayButtonText", "getIndex", "setIndex", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "describeContents", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CollectableListItem implements Parcelable {
    private int achieved;
    private final String actionLink;
    private final String cardImageUrl;
    private List<CollectableItem> collectables;
    private final String description;
    private final String detailImageUrl;
    private final int displayOrder;
    private int index;
    private final boolean isAvailable;
    private boolean isFinished;
    private final boolean isVisible;
    private final int maxNumberOfCollectablesShown;
    private String percentage;
    private String playButtonText;
    private final boolean requestLogin;
    private final String scope;
    private final String title;
    public static final Parcelable.Creator<CollectableListItem> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<CollectableListItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CollectableListItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            boolean z2 = parcel.readInt() != 0;
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            boolean z3 = parcel.readInt() != 0 ? z : false;
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(CollectableItem.CREATOR.createFromParcel(parcel));
            }
            return new CollectableListItem(string, string2, string3, string4, i, z, z2, string5, string6, z3, i2, arrayList, parcel.readInt(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CollectableListItem[] newArray(int i) {
            return new CollectableListItem[i];
        }
    }

    public CollectableListItem(String str, String str2, String str3, String str4, int i, boolean z, boolean z2, String str5, String str6, boolean z3, int i2, List<CollectableItem> list, int i3, String str7, boolean z4, String str8, int i4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "cardImageUrl");
        Intrinsics.checkNotNullParameter(str3, "detailImageUrl");
        Intrinsics.checkNotNullParameter(str4, "description");
        Intrinsics.checkNotNullParameter(str5, "scope");
        Intrinsics.checkNotNullParameter(str6, "actionLink");
        Intrinsics.checkNotNullParameter(list, "collectables");
        Intrinsics.checkNotNullParameter(str7, "percentage");
        Intrinsics.checkNotNullParameter(str8, "playButtonText");
        this.title = str;
        this.cardImageUrl = str2;
        this.detailImageUrl = str3;
        this.description = str4;
        this.displayOrder = i;
        this.isVisible = z;
        this.isAvailable = z2;
        this.scope = str5;
        this.actionLink = str6;
        this.requestLogin = z3;
        this.maxNumberOfCollectablesShown = i2;
        this.collectables = list;
        this.achieved = i3;
        this.percentage = str7;
        this.isFinished = z4;
        this.playButtonText = str8;
        this.index = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectableListItem copy$default(CollectableListItem collectableListItem, String str, String str2, String str3, String str4, int i, boolean z, boolean z2, String str5, String str6, boolean z3, int i2, List list, int i3, String str7, boolean z4, String str8, int i4, int i5, Object obj) {
        int i6;
        String str9;
        String str10 = (i5 & 1) != 0 ? collectableListItem.title : str;
        String str11 = (i5 & 2) != 0 ? collectableListItem.cardImageUrl : str2;
        String str12 = (i5 & 4) != 0 ? collectableListItem.detailImageUrl : str3;
        String str13 = (i5 & 8) != 0 ? collectableListItem.description : str4;
        int i7 = (i5 & 16) != 0 ? collectableListItem.displayOrder : i;
        boolean z5 = (i5 & 32) != 0 ? collectableListItem.isVisible : z;
        boolean z6 = (i5 & 64) != 0 ? collectableListItem.isAvailable : z2;
        String str14 = (i5 & 128) != 0 ? collectableListItem.scope : str5;
        String str15 = (i5 & 256) != 0 ? collectableListItem.actionLink : str6;
        boolean z7 = (i5 & 512) != 0 ? collectableListItem.requestLogin : z3;
        int i8 = (i5 & 1024) != 0 ? collectableListItem.maxNumberOfCollectablesShown : i2;
        List list2 = (i5 & 2048) != 0 ? collectableListItem.collectables : list;
        int i9 = (i5 & C4Constants.DocumentFlags.EXISTS) != 0 ? collectableListItem.achieved : i3;
        String str16 = (i5 & 8192) != 0 ? collectableListItem.percentage : str7;
        String str17 = str10;
        boolean z8 = (i5 & 16384) != 0 ? collectableListItem.isFinished : z4;
        String str18 = (i5 & 32768) != 0 ? collectableListItem.playButtonText : str8;
        if ((i5 & 65536) != 0) {
            str9 = str18;
            i6 = collectableListItem.index;
        } else {
            i6 = i4;
            str9 = str18;
        }
        return collectableListItem.copy(str17, str11, str12, str13, i7, z5, z6, str14, str15, z7, i8, list2, i9, str16, z8, str9, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getRequestLogin() {
        return this.requestLogin;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getMaxNumberOfCollectablesShown() {
        return this.maxNumberOfCollectablesShown;
    }

    public final List<CollectableItem> component12() {
        return this.collectables;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getAchieved() {
        return this.achieved;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsFinished() {
        return this.isFinished;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPlayButtonText() {
        return this.playButtonText;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardImageUrl() {
        return this.cardImageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetailImageUrl() {
        return this.detailImageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActionLink() {
        return this.actionLink;
    }

    public final CollectableListItem copy(String title, String cardImageUrl, String detailImageUrl, String description, int displayOrder, boolean isVisible, boolean isAvailable, String scope, String actionLink, boolean requestLogin, int maxNumberOfCollectablesShown, List<CollectableItem> collectables, int achieved, String percentage, boolean isFinished, String playButtonText, int index) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cardImageUrl, "cardImageUrl");
        Intrinsics.checkNotNullParameter(detailImageUrl, "detailImageUrl");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(actionLink, "actionLink");
        Intrinsics.checkNotNullParameter(collectables, "collectables");
        Intrinsics.checkNotNullParameter(percentage, "percentage");
        Intrinsics.checkNotNullParameter(playButtonText, "playButtonText");
        return new CollectableListItem(title, cardImageUrl, detailImageUrl, description, displayOrder, isVisible, isAvailable, scope, actionLink, requestLogin, maxNumberOfCollectablesShown, collectables, achieved, percentage, isFinished, playButtonText, index);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectableListItem)) {
            return false;
        }
        CollectableListItem collectableListItem = (CollectableListItem) other;
        return Intrinsics.areEqual(this.title, collectableListItem.title) && Intrinsics.areEqual(this.cardImageUrl, collectableListItem.cardImageUrl) && Intrinsics.areEqual(this.detailImageUrl, collectableListItem.detailImageUrl) && Intrinsics.areEqual(this.description, collectableListItem.description) && this.displayOrder == collectableListItem.displayOrder && this.isVisible == collectableListItem.isVisible && this.isAvailable == collectableListItem.isAvailable && Intrinsics.areEqual(this.scope, collectableListItem.scope) && Intrinsics.areEqual(this.actionLink, collectableListItem.actionLink) && this.requestLogin == collectableListItem.requestLogin && this.maxNumberOfCollectablesShown == collectableListItem.maxNumberOfCollectablesShown && Intrinsics.areEqual(this.collectables, collectableListItem.collectables) && this.achieved == collectableListItem.achieved && Intrinsics.areEqual(this.percentage, collectableListItem.percentage) && this.isFinished == collectableListItem.isFinished && Intrinsics.areEqual(this.playButtonText, collectableListItem.playButtonText) && this.index == collectableListItem.index;
    }

    public final int getAchieved() {
        return this.achieved;
    }

    public final String getActionLink() {
        return this.actionLink;
    }

    public final String getCardImageUrl() {
        return this.cardImageUrl;
    }

    public final List<CollectableItem> getCollectables() {
        return this.collectables;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDetailImageUrl() {
        return this.detailImageUrl;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getMaxNumberOfCollectablesShown() {
        return this.maxNumberOfCollectablesShown;
    }

    public final String getPercentage() {
        return this.percentage;
    }

    public final String getPlayButtonText() {
        return this.playButtonText;
    }

    public final boolean getRequestLogin() {
        return this.requestLogin;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.title.hashCode() * 31) + this.cardImageUrl.hashCode()) * 31) + this.detailImageUrl.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Boolean.hashCode(this.isVisible)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + this.scope.hashCode()) * 31) + this.actionLink.hashCode()) * 31) + Boolean.hashCode(this.requestLogin)) * 31) + Integer.hashCode(this.maxNumberOfCollectablesShown)) * 31) + this.collectables.hashCode()) * 31) + Integer.hashCode(this.achieved)) * 31) + this.percentage.hashCode()) * 31) + Boolean.hashCode(this.isFinished)) * 31) + this.playButtonText.hashCode()) * 31) + Integer.hashCode(this.index);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isFinished() {
        return this.isFinished;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setAchieved(int i) {
        this.achieved = i;
    }

    public final void setCollectables(List<CollectableItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.collectables = list;
    }

    public final void setFinished(boolean z) {
        this.isFinished = z;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setPercentage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.percentage = str;
    }

    public final void setPlayButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playButtonText = str;
    }

    public String toString() {
        return "CollectableListItem(title=" + this.title + ", cardImageUrl=" + this.cardImageUrl + ", detailImageUrl=" + this.detailImageUrl + ", description=" + this.description + ", displayOrder=" + this.displayOrder + ", isVisible=" + this.isVisible + ", isAvailable=" + this.isAvailable + ", scope=" + this.scope + ", actionLink=" + this.actionLink + ", requestLogin=" + this.requestLogin + ", maxNumberOfCollectablesShown=" + this.maxNumberOfCollectablesShown + ", collectables=" + this.collectables + ", achieved=" + this.achieved + ", percentage=" + this.percentage + ", isFinished=" + this.isFinished + ", playButtonText=" + this.playButtonText + ", index=" + this.index + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.cardImageUrl);
        dest.writeString(this.detailImageUrl);
        dest.writeString(this.description);
        dest.writeInt(this.displayOrder);
        dest.writeInt(this.isVisible ? 1 : 0);
        dest.writeInt(this.isAvailable ? 1 : 0);
        dest.writeString(this.scope);
        dest.writeString(this.actionLink);
        dest.writeInt(this.requestLogin ? 1 : 0);
        dest.writeInt(this.maxNumberOfCollectablesShown);
        List<CollectableItem> list = this.collectables;
        dest.writeInt(list.size());
        Iterator<CollectableItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.achieved);
        dest.writeString(this.percentage);
        dest.writeInt(this.isFinished ? 1 : 0);
        dest.writeString(this.playButtonText);
        dest.writeInt(this.index);
    }

    public /* synthetic */ CollectableListItem(String str, String str2, String str3, String str4, int i, boolean z, boolean z2, String str5, String str6, boolean z3, int i2, List list, int i3, String str7, boolean z4, String str8, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i, z, z2, str5, str6, z3, i2, (i5 & 2048) != 0 ? CollectionsKt.emptyList() : list, (i5 & C4Constants.DocumentFlags.EXISTS) != 0 ? 0 : i3, (i5 & 8192) != 0 ? "0%" : str7, (i5 & 16384) != 0 ? false : z4, (32768 & i5) != 0 ? C4Constants.LogDomain.DEFAULT : str8, (i5 & 65536) != 0 ? -1 : i4);
    }
}
