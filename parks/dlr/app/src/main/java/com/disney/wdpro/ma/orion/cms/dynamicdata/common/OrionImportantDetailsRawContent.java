package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "", "accessibilityText", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibilityText", "()Ljava/lang/String;", "getText", "getLink", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionImportantDetailsRawContent {

    @Nullable
    private final String accessibilityText;

    @Nullable
    private final String link;

    @Nullable
    private final String text;

    public OrionImportantDetailsRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.accessibilityText = str;
        this.text = str2;
        this.link = str3;
    }

    public static /* synthetic */ OrionImportantDetailsRawContent copy$default(OrionImportantDetailsRawContent orionImportantDetailsRawContent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionImportantDetailsRawContent.accessibilityText;
        }
        if ((i & 2) != 0) {
            str2 = orionImportantDetailsRawContent.text;
        }
        if ((i & 4) != 0) {
            str3 = orionImportantDetailsRawContent.link;
        }
        return orionImportantDetailsRawContent.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final OrionImportantDetailsRawContent copy(@Nullable String accessibilityText, @Nullable String text, @Nullable String link) {
        return new OrionImportantDetailsRawContent(accessibilityText, text, link);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionImportantDetailsRawContent)) {
            return false;
        }
        OrionImportantDetailsRawContent orionImportantDetailsRawContent = (OrionImportantDetailsRawContent) other;
        return Intrinsics.areEqual(this.accessibilityText, orionImportantDetailsRawContent.accessibilityText) && Intrinsics.areEqual(this.text, orionImportantDetailsRawContent.text) && Intrinsics.areEqual(this.link, orionImportantDetailsRawContent.link);
    }

    @Nullable
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.accessibilityText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionImportantDetailsRawContent(accessibilityText=" + this.accessibilityText + ", text=" + this.text + ", link=" + this.link + ")";
    }
}
