package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsMediaFont;", "", "type", "", "hexCharacter", "fontName", "htmlCharacter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getHexCharacter", "getFontName", "getHtmlCharacter", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class LexVASPoliciesConditionsMediaFont {

    @NotNull
    private final String fontName;

    @NotNull
    private final String hexCharacter;

    @NotNull
    private final String htmlCharacter;

    @NotNull
    private final String type;

    public LexVASPoliciesConditionsMediaFont(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "hexCharacter");
        Intrinsics.checkNotNullParameter(str3, "fontName");
        Intrinsics.checkNotNullParameter(str4, "htmlCharacter");
        this.type = str;
        this.hexCharacter = str2;
        this.fontName = str3;
        this.htmlCharacter = str4;
    }

    public static /* synthetic */ LexVASPoliciesConditionsMediaFont copy$default(LexVASPoliciesConditionsMediaFont lexVASPoliciesConditionsMediaFont, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lexVASPoliciesConditionsMediaFont.type;
        }
        if ((i & 2) != 0) {
            str2 = lexVASPoliciesConditionsMediaFont.hexCharacter;
        }
        if ((i & 4) != 0) {
            str3 = lexVASPoliciesConditionsMediaFont.fontName;
        }
        if ((i & 8) != 0) {
            str4 = lexVASPoliciesConditionsMediaFont.htmlCharacter;
        }
        return lexVASPoliciesConditionsMediaFont.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFontName() {
        return this.fontName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHtmlCharacter() {
        return this.htmlCharacter;
    }

    @NotNull
    public final LexVASPoliciesConditionsMediaFont copy(@NotNull String type, @NotNull String hexCharacter, @NotNull String fontName, @NotNull String htmlCharacter) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(hexCharacter, "hexCharacter");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(htmlCharacter, "htmlCharacter");
        return new LexVASPoliciesConditionsMediaFont(type, hexCharacter, fontName, htmlCharacter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LexVASPoliciesConditionsMediaFont)) {
            return false;
        }
        LexVASPoliciesConditionsMediaFont lexVASPoliciesConditionsMediaFont = (LexVASPoliciesConditionsMediaFont) other;
        return Intrinsics.areEqual(this.type, lexVASPoliciesConditionsMediaFont.type) && Intrinsics.areEqual(this.hexCharacter, lexVASPoliciesConditionsMediaFont.hexCharacter) && Intrinsics.areEqual(this.fontName, lexVASPoliciesConditionsMediaFont.fontName) && Intrinsics.areEqual(this.htmlCharacter, lexVASPoliciesConditionsMediaFont.htmlCharacter);
    }

    @NotNull
    public final String getFontName() {
        return this.fontName;
    }

    @NotNull
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    @NotNull
    public final String getHtmlCharacter() {
        return this.htmlCharacter;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.type.hashCode() * 31) + this.hexCharacter.hashCode()) * 31) + this.fontName.hashCode()) * 31) + this.htmlCharacter.hashCode();
    }

    @NotNull
    public String toString() {
        return "LexVASPoliciesConditionsMediaFont(type=" + this.type + ", hexCharacter=" + this.hexCharacter + ", fontName=" + this.fontName + ", htmlCharacter=" + this.htmlCharacter + ")";
    }
}
