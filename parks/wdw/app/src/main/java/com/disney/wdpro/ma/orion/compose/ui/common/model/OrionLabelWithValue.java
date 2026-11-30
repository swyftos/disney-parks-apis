package com.disney.wdpro.ma.orion.compose.ui.common.model;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionLabelWithValue;", "", AnnotatedPrivateKey.LABEL, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionLabelWithValue {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility label;

    @NotNull
    private final String value;

    public OrionLabelWithValue(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(str, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
        this.label = textWithAccessibility;
        this.value = str;
    }

    public static /* synthetic */ OrionLabelWithValue copy$default(OrionLabelWithValue orionLabelWithValue, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionLabelWithValue.label;
        }
        if ((i & 2) != 0) {
            str = orionLabelWithValue.value;
        }
        return orionLabelWithValue.copy(textWithAccessibility, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getLabel() {
        return this.label;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final OrionLabelWithValue copy(@NotNull TextWithAccessibility label, @NotNull String value) {
        Intrinsics.checkNotNullParameter(label, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(value, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
        return new OrionLabelWithValue(label, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionLabelWithValue)) {
            return false;
        }
        OrionLabelWithValue orionLabelWithValue = (OrionLabelWithValue) other;
        return Intrinsics.areEqual(this.label, orionLabelWithValue.label) && Intrinsics.areEqual(this.value, orionLabelWithValue.value);
    }

    @NotNull
    public final TextWithAccessibility getLabel() {
        return this.label;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionLabelWithValue(label=" + this.label + ", value=" + this.value + ")";
    }
}
