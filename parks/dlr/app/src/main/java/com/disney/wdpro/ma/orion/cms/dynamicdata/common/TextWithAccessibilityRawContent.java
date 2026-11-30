package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/TextWithAccessibilityRawContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TextWithAccessibilityRawContent {

    @Nullable
    private final String text;

    @Nullable
    private final String textAccessibility;

    public TextWithAccessibilityRawContent(@Nullable String str, @Nullable String str2) {
        this.text = str;
        this.textAccessibility = str2;
    }

    public static /* synthetic */ TextWithAccessibilityRawContent copy$default(TextWithAccessibilityRawContent textWithAccessibilityRawContent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = textWithAccessibilityRawContent.text;
        }
        if ((i & 2) != 0) {
            str2 = textWithAccessibilityRawContent.textAccessibility;
        }
        return textWithAccessibilityRawContent.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    @NotNull
    public final TextWithAccessibilityRawContent copy(@Nullable String text, @Nullable String textAccessibility) {
        return new TextWithAccessibilityRawContent(text, textAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextWithAccessibilityRawContent)) {
            return false;
        }
        TextWithAccessibilityRawContent textWithAccessibilityRawContent = (TextWithAccessibilityRawContent) other;
        return Intrinsics.areEqual(this.text, textWithAccessibilityRawContent.text) && Intrinsics.areEqual(this.textAccessibility, textWithAccessibilityRawContent.textAccessibility);
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextAccessibility() {
        return this.textAccessibility;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textAccessibility;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextWithAccessibilityRawContent(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
    }
}
