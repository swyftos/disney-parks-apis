package com.disney.wdpro.ma.support.core.common;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextWithAccessibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "", "text", "accessibilityText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getAccessibilityText", "Companion", "ma-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TextWithAccessibility {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String accessibilityText;
    private final String text;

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

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.accessibilityText.hashCode();
    }

    public String toString() {
        return "TextWithAccessibility(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ")";
    }

    public TextWithAccessibility(String text, String accessibilityText) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        this.text = text;
        this.accessibilityText = accessibilityText;
    }

    public /* synthetic */ TextWithAccessibility(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? str : str2);
    }

    public final String getText() {
        return this.text;
    }

    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    /* JADX INFO: compiled from: TextWithAccessibility.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility$Companion;", "", "()V", "empty", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "toAccessibilityText", "text", "", "accessibilityText", "ma-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TextWithAccessibility toAccessibilityText(String text, String accessibilityText) {
            if (text == null) {
                text = "";
            }
            if (accessibilityText == null) {
                accessibilityText = text;
            }
            return new TextWithAccessibility(text, accessibilityText);
        }

        public final TextWithAccessibility empty() {
            return new TextWithAccessibility("", "");
        }
    }
}
