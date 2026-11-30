package p001qg0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l2.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.h;

/* JADX INFO: renamed from: qg0.k, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001b\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b\u001f\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b#\u0010.¨\u0006/"}, d2 = {"Lqg0/k;", "", "Ll2/d;", "painter", "Landroidx/compose/ui/e;", "modifier", "", "contentDescription", "Lb2/e;", "alignment", "Lx2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "<init>", "(Ll2/d;Landroidx/compose/ui/e;Ljava/lang/String;Lb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ll2/d;", "g", "()Ll2/d;", "b", "Landroidx/compose/ui/e;", "f", "()Landroidx/compose/ui/e;", "c", "Ljava/lang/String;", "d", "Lb2/e;", "()Lb2/e;", "e", "Lx2/h;", "()Lx2/h;", "F", "()F", "Landroidx/compose/ui/graphics/j0;", "()Landroidx/compose/ui/graphics/j0;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ImageData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final d painter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final e modifier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final String contentDescription;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final b2.e alignment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final h contentScale;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final float alpha;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final j0 colorFilter;

    public ImageData(@NotNull d dVar, @NotNull e eVar, @Nullable String str, @NotNull b2.e eVar2, @NotNull h hVar, float f, @Nullable j0 j0Var) {
        Intrinsics.checkNotNullParameter(dVar, "painter");
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        Intrinsics.checkNotNullParameter(eVar2, "alignment");
        Intrinsics.checkNotNullParameter(hVar, "contentScale");
        this.painter = dVar;
        this.modifier = eVar;
        this.contentDescription = str;
        this.alignment = eVar2;
        this.contentScale = hVar;
        this.alpha = f;
        this.colorFilter = j0Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final b2.e getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final j0 getColorFilter() {
        return this.colorFilter;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final h getContentScale() {
        return this.contentScale;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageData)) {
            return false;
        }
        ImageData imageData = (ImageData) other;
        return Intrinsics.areEqual(this.painter, imageData.painter) && Intrinsics.areEqual(this.modifier, imageData.modifier) && Intrinsics.areEqual(this.contentDescription, imageData.contentDescription) && Intrinsics.areEqual(this.alignment, imageData.alignment) && Intrinsics.areEqual(this.contentScale, imageData.contentScale) && Float.compare(this.alpha, imageData.alpha) == 0 && Intrinsics.areEqual(this.colorFilter, imageData.colorFilter);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final e getModifier() {
        return this.modifier;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final d getPainter() {
        return this.painter;
    }

    public int hashCode() {
        int iHashCode = ((this.painter.hashCode() * 31) + this.modifier.hashCode()) * 31;
        String str = this.contentDescription;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        j0 j0Var = this.colorFilter;
        return iHashCode2 + (j0Var != null ? j0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageData(painter=" + this.painter + ", modifier=" + this.modifier + ", contentDescription=" + this.contentDescription + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ")";
    }

    public /* synthetic */ ImageData(d dVar, e eVar, String str, b2.e eVar2, h hVar, float f, j0 j0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, (i & 2) != 0 ? i3.h(e.a, 0.0f, 1, (Object) null) : eVar, (i & 4) != 0 ? "Image" : str, (i & 8) != 0 ? b2.e.a.h() : eVar2, (i & 16) != 0 ? h.a.e() : hVar, (i & 32) != 0 ? 1.0f : f, (i & 64) != 0 ? null : j0Var);
    }
}
