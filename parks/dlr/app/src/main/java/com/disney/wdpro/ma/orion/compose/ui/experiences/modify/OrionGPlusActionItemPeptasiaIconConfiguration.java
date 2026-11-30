package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemPeptasiaIconConfiguration;", "", "peptasiaText", "", "size", "", "<init>", "(Ljava/lang/String;F)V", "getPeptasiaText", "()Ljava/lang/String;", "getSize", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGPlusActionItemPeptasiaIconConfiguration {
    public static final int $stable = 0;

    @NotNull
    private final String peptasiaText;
    private final float size;

    public OrionGPlusActionItemPeptasiaIconConfiguration(@NotNull String str, float f) {
        Intrinsics.checkNotNullParameter(str, "peptasiaText");
        this.peptasiaText = str;
        this.size = f;
    }

    public static /* synthetic */ OrionGPlusActionItemPeptasiaIconConfiguration copy$default(OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGPlusActionItemPeptasiaIconConfiguration.peptasiaText;
        }
        if ((i & 2) != 0) {
            f = orionGPlusActionItemPeptasiaIconConfiguration.size;
        }
        return orionGPlusActionItemPeptasiaIconConfiguration.copy(str, f);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPeptasiaText() {
        return this.peptasiaText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getSize() {
        return this.size;
    }

    @NotNull
    public final OrionGPlusActionItemPeptasiaIconConfiguration copy(@NotNull String peptasiaText, float size) {
        Intrinsics.checkNotNullParameter(peptasiaText, "peptasiaText");
        return new OrionGPlusActionItemPeptasiaIconConfiguration(peptasiaText, size);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGPlusActionItemPeptasiaIconConfiguration)) {
            return false;
        }
        OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration = (OrionGPlusActionItemPeptasiaIconConfiguration) other;
        return Intrinsics.areEqual(this.peptasiaText, orionGPlusActionItemPeptasiaIconConfiguration.peptasiaText) && Float.compare(this.size, orionGPlusActionItemPeptasiaIconConfiguration.size) == 0;
    }

    @NotNull
    public final String getPeptasiaText() {
        return this.peptasiaText;
    }

    public final float getSize() {
        return this.size;
    }

    public int hashCode() {
        return (this.peptasiaText.hashCode() * 31) + Float.hashCode(this.size);
    }

    @NotNull
    public String toString() {
        return "OrionGPlusActionItemPeptasiaIconConfiguration(peptasiaText=" + this.peptasiaText + ", size=" + this.size + ")";
    }

    public /* synthetic */ OrionGPlusActionItemPeptasiaIconConfiguration(String str, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? 16.0f : f);
    }
}
