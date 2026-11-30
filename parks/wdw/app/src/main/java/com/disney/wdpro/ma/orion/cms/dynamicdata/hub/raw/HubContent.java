package com.disney.wdpro.ma.orion.cms.dynamicdata.hub.raw;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/raw/HubContent;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", MessageBundle.TITLE_ENTRY, "", "tipBoardTabLabel", "tipBoardTabLabelAccessibility", "myScheduleTabLabel", "myScheduleTabLabelAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTipBoardTabLabel", "getTipBoardTabLabelAccessibility", "getMyScheduleTabLabel", "getMyScheduleTabLabelAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HubContent implements MagicAccessDocumentValidation {

    @Nullable
    private final String myScheduleTabLabel;

    @Nullable
    private final String myScheduleTabLabelAccessibility;

    @Nullable
    private final String tipBoardTabLabel;

    @Nullable
    private final String tipBoardTabLabelAccessibility;

    @Nullable
    private final String title;

    public HubContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.title = str;
        this.tipBoardTabLabel = str2;
        this.tipBoardTabLabelAccessibility = str3;
        this.myScheduleTabLabel = str4;
        this.myScheduleTabLabelAccessibility = str5;
    }

    public static /* synthetic */ HubContent copy$default(HubContent hubContent, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hubContent.title;
        }
        if ((i & 2) != 0) {
            str2 = hubContent.tipBoardTabLabel;
        }
        if ((i & 4) != 0) {
            str3 = hubContent.tipBoardTabLabelAccessibility;
        }
        if ((i & 8) != 0) {
            str4 = hubContent.myScheduleTabLabel;
        }
        if ((i & 16) != 0) {
            str5 = hubContent.myScheduleTabLabelAccessibility;
        }
        String str6 = str5;
        String str7 = str3;
        return hubContent.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTipBoardTabLabel() {
        return this.tipBoardTabLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTipBoardTabLabelAccessibility() {
        return this.tipBoardTabLabelAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMyScheduleTabLabel() {
        return this.myScheduleTabLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMyScheduleTabLabelAccessibility() {
        return this.myScheduleTabLabelAccessibility;
    }

    @NotNull
    public final HubContent copy(@Nullable String title, @Nullable String tipBoardTabLabel, @Nullable String tipBoardTabLabelAccessibility, @Nullable String myScheduleTabLabel, @Nullable String myScheduleTabLabelAccessibility) {
        return new HubContent(title, tipBoardTabLabel, tipBoardTabLabelAccessibility, myScheduleTabLabel, myScheduleTabLabelAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubContent)) {
            return false;
        }
        HubContent hubContent = (HubContent) other;
        return Intrinsics.areEqual(this.title, hubContent.title) && Intrinsics.areEqual(this.tipBoardTabLabel, hubContent.tipBoardTabLabel) && Intrinsics.areEqual(this.tipBoardTabLabelAccessibility, hubContent.tipBoardTabLabelAccessibility) && Intrinsics.areEqual(this.myScheduleTabLabel, hubContent.myScheduleTabLabel) && Intrinsics.areEqual(this.myScheduleTabLabelAccessibility, hubContent.myScheduleTabLabelAccessibility);
    }

    @Nullable
    public final String getMyScheduleTabLabel() {
        return this.myScheduleTabLabel;
    }

    @Nullable
    public final String getMyScheduleTabLabelAccessibility() {
        return this.myScheduleTabLabelAccessibility;
    }

    @Nullable
    public final String getTipBoardTabLabel() {
        return this.tipBoardTabLabel;
    }

    @Nullable
    public final String getTipBoardTabLabelAccessibility() {
        return this.tipBoardTabLabelAccessibility;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tipBoardTabLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tipBoardTabLabelAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.myScheduleTabLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.myScheduleTabLabelAccessibility;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.tipBoardTabLabel;
        if (str == null || str.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("tipBoardTabLabel");
        }
        String str2 = this.myScheduleTabLabel;
        return (str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("myScheduleTabLabel") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "HubContent(title=" + this.title + ", tipBoardTabLabel=" + this.tipBoardTabLabel + ", tipBoardTabLabelAccessibility=" + this.tipBoardTabLabelAccessibility + ", myScheduleTabLabel=" + this.myScheduleTabLabel + ", myScheduleTabLabelAccessibility=" + this.myScheduleTabLabelAccessibility + ")";
    }
}
