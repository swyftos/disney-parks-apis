package com.disney.id.android.model;

import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003Jh\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/id/android/model/Detail;", "", SensitiveDataObfuscator.SharedKeys.CODE, "", "displayCheckbox", "", "checked", "softOptIn", "text", "textId", "links", "", "Lcom/disney/id/android/model/TextLink;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getDisplayCheckbox", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getChecked", "getSoftOptIn", "getText", "getTextId", "getLinks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/disney/id/android/model/Detail;", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Detail {
    public static final int $stable = 8;

    @SerializedName("checked")
    private final Boolean checked;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.CODE)
    private final String code;

    @SerializedName("displayCheckbox")
    private final Boolean displayCheckbox;

    @SerializedName("links")
    private final List<TextLink> links;

    @SerializedName("softOptIn")
    private final Boolean softOptIn;

    @SerializedName("test")
    private final String text;

    @SerializedName("testId")
    private final String textId;

    public Detail(String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, List<TextLink> list) {
        this.code = str;
        this.displayCheckbox = bool;
        this.checked = bool2;
        this.softOptIn = bool3;
        this.text = str2;
        this.textId = str3;
        this.links = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Detail copy$default(Detail detail, String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = detail.code;
        }
        if ((i & 2) != 0) {
            bool = detail.displayCheckbox;
        }
        if ((i & 4) != 0) {
            bool2 = detail.checked;
        }
        if ((i & 8) != 0) {
            bool3 = detail.softOptIn;
        }
        if ((i & 16) != 0) {
            str2 = detail.text;
        }
        if ((i & 32) != 0) {
            str3 = detail.textId;
        }
        if ((i & 64) != 0) {
            list = detail.links;
        }
        String str4 = str3;
        List list2 = list;
        String str5 = str2;
        Boolean bool4 = bool2;
        return detail.copy(str, bool, bool4, bool3, str5, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getDisplayCheckbox() {
        return this.displayCheckbox;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSoftOptIn() {
        return this.softOptIn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextId() {
        return this.textId;
    }

    public final List<TextLink> component7() {
        return this.links;
    }

    public final Detail copy(String code, Boolean displayCheckbox, Boolean checked, Boolean softOptIn, String text, String textId, List<TextLink> links) {
        return new Detail(code, displayCheckbox, checked, softOptIn, text, textId, links);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Detail)) {
            return false;
        }
        Detail detail = (Detail) other;
        return Intrinsics.areEqual(this.code, detail.code) && Intrinsics.areEqual(this.displayCheckbox, detail.displayCheckbox) && Intrinsics.areEqual(this.checked, detail.checked) && Intrinsics.areEqual(this.softOptIn, detail.softOptIn) && Intrinsics.areEqual(this.text, detail.text) && Intrinsics.areEqual(this.textId, detail.textId) && Intrinsics.areEqual(this.links, detail.links);
    }

    public final Boolean getChecked() {
        return this.checked;
    }

    public final String getCode() {
        return this.code;
    }

    public final Boolean getDisplayCheckbox() {
        return this.displayCheckbox;
    }

    public final List<TextLink> getLinks() {
        return this.links;
    }

    public final Boolean getSoftOptIn() {
        return this.softOptIn;
    }

    public final String getText() {
        return this.text;
    }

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
        List<TextLink> list = this.links;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "Detail(code=" + this.code + ", displayCheckbox=" + this.displayCheckbox + ", checked=" + this.checked + ", softOptIn=" + this.softOptIn + ", text=" + this.text + ", textId=" + this.textId + ", links=" + this.links + ")";
    }
}
