package com.disney.wdpro.support.radial_spinner;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.radial_spinner.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/radial_spinner/i;", "", "", "text", "accessibilityText", "", "textColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "a", "()Ljava/lang/String;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "getAccessibilityText", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VistaRadialLoaderTextModel {
    public static final int $stable = 0;

    @Nullable
    private final String accessibilityText;

    @NotNull
    private final String text;

    @Nullable
    private final Integer textColor;

    public VistaRadialLoaderTextModel(@NotNull String str, @Nullable String str2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.accessibilityText = str2;
        this.textColor = num;
    }

    @NotNull
    public final String a() {
        String str = this.accessibilityText;
        return str == null ? this.text : str;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getTextColor() {
        return this.textColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VistaRadialLoaderTextModel)) {
            return false;
        }
        VistaRadialLoaderTextModel vistaRadialLoaderTextModel = (VistaRadialLoaderTextModel) other;
        return Intrinsics.areEqual(this.text, vistaRadialLoaderTextModel.text) && Intrinsics.areEqual(this.accessibilityText, vistaRadialLoaderTextModel.accessibilityText) && Intrinsics.areEqual(this.textColor, vistaRadialLoaderTextModel.textColor);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.accessibilityText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.textColor;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VistaRadialLoaderTextModel(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", textColor=" + this.textColor + ")";
    }

    public /* synthetic */ VistaRadialLoaderTextModel(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num);
    }
}
