package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J>\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0013¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerStyledSpan;", "", "", "text", "", "sizeSp", "Ln3/e0;", "fontWeight", "Ln3/z;", "fontStyle", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ln3/e0;Ln3/z;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Float;", "component3", "()Ln3/e0;", "component4-4Lr2A7w", "()Ln3/z;", "component4", "copy-_wPmdTE", "(Ljava/lang/String;Ljava/lang/Float;Ln3/e0;Ln3/z;)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerStyledSpan;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Ljava/lang/Float;", "getSizeSp", "Ln3/e0;", "getFontWeight", "Ln3/z;", "getFontStyle-4Lr2A7w", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AdBannerStyledSpan {
    public static final int $stable = 0;

    @Nullable
    private final z fontStyle;

    @Nullable
    private final e0 fontWeight;

    @Nullable
    private final Float sizeSp;

    @NotNull
    private final String text;

    public /* synthetic */ AdBannerStyledSpan(String str, Float f, e0 e0Var, z zVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, e0Var, zVar);
    }

    /* JADX INFO: renamed from: copy-_wPmdTE$default, reason: not valid java name */
    public static /* synthetic */ AdBannerStyledSpan m381copy_wPmdTE$default(AdBannerStyledSpan adBannerStyledSpan, String str, Float f, e0 e0Var, z zVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adBannerStyledSpan.text;
        }
        if ((i & 2) != 0) {
            f = adBannerStyledSpan.sizeSp;
        }
        if ((i & 4) != 0) {
            e0Var = adBannerStyledSpan.fontWeight;
        }
        if ((i & 8) != 0) {
            zVar = adBannerStyledSpan.fontStyle;
        }
        return adBannerStyledSpan.m383copy_wPmdTE(str, f, e0Var, zVar);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getSizeSp() {
        return this.sizeSp;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final e0 getFontWeight() {
        return this.fontWeight;
    }

    @Nullable
    /* JADX INFO: renamed from: component4-4Lr2A7w, reason: not valid java name and from getter */
    public final z getFontStyle() {
        return this.fontStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-_wPmdTE, reason: not valid java name */
    public final AdBannerStyledSpan m383copy_wPmdTE(@NotNull String text, @Nullable Float sizeSp, @Nullable e0 fontWeight, @Nullable z fontStyle) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new AdBannerStyledSpan(text, sizeSp, fontWeight, fontStyle, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdBannerStyledSpan)) {
            return false;
        }
        AdBannerStyledSpan adBannerStyledSpan = (AdBannerStyledSpan) other;
        return Intrinsics.areEqual(this.text, adBannerStyledSpan.text) && Intrinsics.areEqual(this.sizeSp, adBannerStyledSpan.sizeSp) && Intrinsics.areEqual(this.fontWeight, adBannerStyledSpan.fontWeight) && Intrinsics.areEqual(this.fontStyle, adBannerStyledSpan.fontStyle);
    }

    @Nullable
    /* JADX INFO: renamed from: getFontStyle-4Lr2A7w, reason: not valid java name */
    public final z m384getFontStyle4Lr2A7w() {
        return this.fontStyle;
    }

    @Nullable
    public final e0 getFontWeight() {
        return this.fontWeight;
    }

    @Nullable
    public final Float getSizeSp() {
        return this.sizeSp;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        Float f = this.sizeSp;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        e0 e0Var = this.fontWeight;
        int iHashCode3 = (iHashCode2 + (e0Var == null ? 0 : e0Var.hashCode())) * 31;
        z zVar = this.fontStyle;
        return iHashCode3 + (zVar != null ? z.g(zVar.i()) : 0);
    }

    @NotNull
    public String toString() {
        return "AdBannerStyledSpan(text=" + this.text + ", sizeSp=" + this.sizeSp + ", fontWeight=" + this.fontWeight + ", fontStyle=" + this.fontStyle + ")";
    }

    private AdBannerStyledSpan(String str, Float f, e0 e0Var, z zVar) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.sizeSp = f;
        this.fontWeight = e0Var;
        this.fontStyle = zVar;
    }
}
