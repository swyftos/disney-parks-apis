package com.disney.wdpro.ma.support.core.common;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", MMEConstants.EMPTY, "text", MMEConstants.EMPTY, "accessibilityText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getAccessibilityText", "component1", "component2", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "Companion", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class TextWithAccessibility {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String accessibilityText;
    private final String text;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility$Companion;", MMEConstants.EMPTY, "<init>", "()V", "toAccessibilityText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", MMEConstants.EMPTY, "accessibilityText", "empty", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextWithAccessibility empty() {
            return new TextWithAccessibility(MMEConstants.EMPTY, MMEConstants.EMPTY);
        }

        public final TextWithAccessibility toAccessibilityText(String text, String accessibilityText) {
            if (text == null) {
                text = MMEConstants.EMPTY;
            }
            if (accessibilityText == null || accessibilityText.length() == 0) {
                accessibilityText = text;
            }
            return new TextWithAccessibility(text, accessibilityText);
        }

        private Companion() {
        }
    }

    public TextWithAccessibility(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "accessibilityText");
        this.text = str;
        this.accessibilityText = str2;
    }

    public static /* synthetic */ TextWithAccessibility copy$default(TextWithAccessibility textWithAccessibility, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = textWithAccessibility.text;
        }
        if ((i & 2) != 0) {
            str2 = textWithAccessibility.accessibilityText;
        }
        return textWithAccessibility.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    public final TextWithAccessibility copy(String text, String accessibilityText) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        return new TextWithAccessibility(text, accessibilityText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextWithAccessibility)) {
            return false;
        }
        TextWithAccessibility textWithAccessibility = (TextWithAccessibility) other;
        return Intrinsics.areEqual(this.text, textWithAccessibility.text) && Intrinsics.areEqual(this.accessibilityText, textWithAccessibility.accessibilityText);
    }

    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.accessibilityText.hashCode();
    }

    public String toString() {
        return "TextWithAccessibility(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ")";
    }

    public /* synthetic */ TextWithAccessibility(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? str : str2);
    }
}
