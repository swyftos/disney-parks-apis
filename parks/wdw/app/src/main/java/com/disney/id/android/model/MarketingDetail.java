package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003Jh\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/id/android/model/MarketingDetail;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "displayCheckbox", C4Constants.LogDomain.DEFAULT, "checked", "softOptIn", "text", "textId", "links", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/PlainTextLink;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getDisplayCheckbox", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getChecked", "getSoftOptIn", "getText", "getTextId", "getLinks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/disney/id/android/model/MarketingDetail;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MarketingDetail {
    public static final int $stable = 8;

    @SerializedName("checked")
    @Nullable
    private final Boolean checked;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    @Nullable
    private final String code;

    @SerializedName("displayCheckbox")
    @Nullable
    private final Boolean displayCheckbox;

    @SerializedName("links")
    @Nullable
    private final List<PlainTextLink> links;

    @SerializedName("softOptIn")
    @Nullable
    private final Boolean softOptIn;

    @SerializedName("test")
    @Nullable
    private final String text;

    @SerializedName("testId")
    @Nullable
    private final String textId;

    public MarketingDetail(@Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String str2, @Nullable String str3, @Nullable List<PlainTextLink> list) {
        this.code = str;
        this.displayCheckbox = bool;
        this.checked = bool2;
        this.softOptIn = bool3;
        this.text = str2;
        this.textId = str3;
        this.links = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarketingDetail copy$default(MarketingDetail marketingDetail, String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = marketingDetail.code;
        }
        if ((i & 2) != 0) {
            bool = marketingDetail.displayCheckbox;
        }
        if ((i & 4) != 0) {
            bool2 = marketingDetail.checked;
        }
        if ((i & 8) != 0) {
            bool3 = marketingDetail.softOptIn;
        }
        if ((i & 16) != 0) {
            str2 = marketingDetail.text;
        }
        if ((i & 32) != 0) {
            str3 = marketingDetail.textId;
        }
        if ((i & 64) != 0) {
            list = marketingDetail.links;
        }
        String str4 = str3;
        List list2 = list;
        String str5 = str2;
        Boolean bool4 = bool2;
        return marketingDetail.copy(str, bool, bool4, bool3, str5, str4, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getDisplayCheckbox() {
        return this.displayCheckbox;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getChecked() {
        return this.checked;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSoftOptIn() {
        return this.softOptIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextId() {
        return this.textId;
    }

    @Nullable
    public final List<PlainTextLink> component7() {
        return this.links;
    }

    @NotNull
    public final MarketingDetail copy(@Nullable String code, @Nullable Boolean displayCheckbox, @Nullable Boolean checked, @Nullable Boolean softOptIn, @Nullable String text, @Nullable String textId, @Nullable List<PlainTextLink> links) {
        return new MarketingDetail(code, displayCheckbox, checked, softOptIn, text, textId, links);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketingDetail)) {
            return false;
        }
        MarketingDetail marketingDetail = (MarketingDetail) other;
        return Intrinsics.areEqual(this.code, marketingDetail.code) && Intrinsics.areEqual(this.displayCheckbox, marketingDetail.displayCheckbox) && Intrinsics.areEqual(this.checked, marketingDetail.checked) && Intrinsics.areEqual(this.softOptIn, marketingDetail.softOptIn) && Intrinsics.areEqual(this.text, marketingDetail.text) && Intrinsics.areEqual(this.textId, marketingDetail.textId) && Intrinsics.areEqual(this.links, marketingDetail.links);
    }

    @Nullable
    public final Boolean getChecked() {
        return this.checked;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final Boolean getDisplayCheckbox() {
        return this.displayCheckbox;
    }

    @Nullable
    public final List<PlainTextLink> getLinks() {
        return this.links;
    }

    @Nullable
    public final Boolean getSoftOptIn() {
        return this.softOptIn;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextId() {
        return this.textId;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.displayCheckbox;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.checked;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.softOptIn;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<PlainTextLink> list = this.links;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MarketingDetail(code=" + this.code + ", displayCheckbox=" + this.displayCheckbox + ", checked=" + this.checked + ", softOptIn=" + this.softOptIn + ", text=" + this.text + ", textId=" + this.textId + ", links=" + this.links + ")";
    }
}
