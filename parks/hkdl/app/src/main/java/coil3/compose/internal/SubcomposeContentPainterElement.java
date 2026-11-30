package coil3.compose.internal;

import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.y1;
import cb.i;
import e2.k;
import i2.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import u2.h;
import w2.d2;
import w2.h0;
import w2.u;
import w2.z0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0016*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcoil3/compose/internal/SubcomposeContentPainterElement;", "Lw2/z0;", "Lcb/i;", "Li2/d;", "painter", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "", "clipToBounds", "", "contentDescription", "<init>", "(Li2/d;Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;ZLjava/lang/String;)V", "p", "()Lcb/i;", "node", "", "s", "(Lcb/i;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Li2/d;", "f", "Ly1/e;", "g", "Lu2/h;", "h", "F", "i", "Landroidx/compose/ui/graphics/j0;", "j", "Z", "k", "Ljava/lang/String;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SubcomposeContentPainterElement extends z0<i> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final d painter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final e alignment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final h contentScale;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final float alpha;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final j0 colorFilter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final boolean clipToBounds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final String contentDescription;

    public SubcomposeContentPainterElement(d dVar, e eVar, h hVar, float f, j0 j0Var, boolean z, String str) {
        this.painter = dVar;
        this.alignment = eVar;
        this.contentScale = hVar;
        this.alpha = f;
        this.colorFilter = j0Var;
        this.clipToBounds = z;
        this.contentDescription = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubcomposeContentPainterElement)) {
            return false;
        }
        SubcomposeContentPainterElement subcomposeContentPainterElement = (SubcomposeContentPainterElement) other;
        return Intrinsics.areEqual(this.painter, subcomposeContentPainterElement.painter) && Intrinsics.areEqual(this.alignment, subcomposeContentPainterElement.alignment) && Intrinsics.areEqual(this.contentScale, subcomposeContentPainterElement.contentScale) && Float.compare(this.alpha, subcomposeContentPainterElement.alpha) == 0 && Intrinsics.areEqual(this.colorFilter, subcomposeContentPainterElement.colorFilter) && this.clipToBounds == subcomposeContentPainterElement.clipToBounds && Intrinsics.areEqual(this.contentDescription, subcomposeContentPainterElement.contentDescription);
    }

    public int hashCode() {
        int iHashCode = ((((((this.painter.hashCode() * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        j0 j0Var = this.colorFilter;
        int iHashCode2 = (((iHashCode + (j0Var == null ? 0 : j0Var.hashCode())) * 31) + Boolean.hashCode(this.clipToBounds)) * 31;
        String str = this.contentDescription;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public void m(y1 y1Var) {
        y1Var.d("content");
        y1Var.b().a("painter", this.painter);
        y1Var.b().a("alignment", this.alignment);
        y1Var.b().a("contentScale", this.contentScale);
        y1Var.b().a("alpha", Float.valueOf(this.alpha));
        y1Var.b().a("colorFilter", this.colorFilter);
        y1Var.b().a("clipToBounds", Boolean.valueOf(this.clipToBounds));
        y1Var.b().a("contentDescription", this.contentDescription);
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public i i() {
        return new i(this.painter, this.alignment, this.contentScale, this.alpha, this.colorFilter, this.clipToBounds, this.contentDescription);
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(i node) {
        boolean zF = k.f(node.getPainter().k(), this.painter.k());
        node.Y2(this.painter);
        node.T2(this.alignment);
        node.X2(this.contentScale);
        node.c(this.alpha);
        node.f(this.colorFilter);
        node.U2(this.clipToBounds);
        if (!Intrinsics.areEqual(node.getContentDescription(), this.contentDescription)) {
            node.W2(this.contentDescription);
            d2.b(node);
        }
        if (!zF) {
            h0.b(node);
        }
        u.a(node);
    }

    public String toString() {
        return "SubcomposeContentPainterElement(painter=" + this.painter + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ", clipToBounds=" + this.clipToBounds + ", contentDescription=" + this.contentDescription + ")";
    }
}
