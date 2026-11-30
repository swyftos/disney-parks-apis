package com.bumptech.glide.integration.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.c3;
import androidx.compose.ui.platform.y1;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.i;
import com.bumptech.glide.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u001c*\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010<R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010<¨\u0006>"}, d2 = {"Lcom/bumptech/glide/integration/compose/GlideNodeElement;", "Lw2/z0;", "Lcom/bumptech/glide/integration/compose/d;", "Lcom/bumptech/glide/n;", "Landroid/graphics/drawable/Drawable;", "requestBuilder", "Lu2/h;", "contentScale", "Ly1/e;", "alignment", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Lrg/e;", "requestListener", "", "draw", "Lcom/bumptech/glide/integration/compose/h$a;", "transitionFactory", "Li2/d;", "loadingPlaceholder", "errorPlaceholder", "<init>", "(Lcom/bumptech/glide/n;Lu2/h;Ly1/e;Ljava/lang/Float;Landroidx/compose/ui/graphics/j0;Lrg/e;Ljava/lang/Boolean;Lcom/bumptech/glide/integration/compose/h$a;Li2/d;Li2/d;)V", "p", "()Lcom/bumptech/glide/integration/compose/d;", "node", "", "s", "(Lcom/bumptech/glide/integration/compose/d;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/bumptech/glide/n;", "f", "Lu2/h;", "g", "Ly1/e;", "h", "Ljava/lang/Float;", "i", "Landroidx/compose/ui/graphics/j0;", "j", "Lrg/e;", "k", "Ljava/lang/Boolean;", "l", "Lcom/bumptech/glide/integration/compose/h$a;", "Li2/d;", "n", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class GlideNodeElement extends z0<d> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final n<Drawable> requestBuilder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final u2.h contentScale;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final y1.e alignment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final Float alpha;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final j0 colorFilter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final rg.e requestListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final Boolean draw;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final h.a transitionFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final i2.d loadingPlaceholder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final i2.d errorPlaceholder;

    public GlideNodeElement(n<Drawable> nVar, u2.h hVar, y1.e eVar, Float f, j0 j0Var, rg.e eVar2, Boolean bool, h.a aVar, i2.d dVar, i2.d dVar2) {
        Intrinsics.checkNotNullParameter(nVar, "requestBuilder");
        Intrinsics.checkNotNullParameter(hVar, "contentScale");
        Intrinsics.checkNotNullParameter(eVar, "alignment");
        this.requestBuilder = nVar;
        this.contentScale = hVar;
        this.alignment = eVar;
        this.alpha = f;
        this.colorFilter = j0Var;
        this.requestListener = eVar2;
        this.draw = bool;
        this.transitionFactory = aVar;
        this.loadingPlaceholder = dVar;
        this.errorPlaceholder = dVar2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlideNodeElement)) {
            return false;
        }
        GlideNodeElement glideNodeElement = (GlideNodeElement) other;
        return Intrinsics.areEqual(this.requestBuilder, glideNodeElement.requestBuilder) && Intrinsics.areEqual(this.contentScale, glideNodeElement.contentScale) && Intrinsics.areEqual(this.alignment, glideNodeElement.alignment) && Intrinsics.areEqual(this.alpha, glideNodeElement.alpha) && Intrinsics.areEqual(this.colorFilter, glideNodeElement.colorFilter) && Intrinsics.areEqual(this.requestListener, glideNodeElement.requestListener) && Intrinsics.areEqual(this.draw, glideNodeElement.draw) && Intrinsics.areEqual(this.transitionFactory, glideNodeElement.transitionFactory) && Intrinsics.areEqual(this.loadingPlaceholder, glideNodeElement.loadingPlaceholder) && Intrinsics.areEqual(this.errorPlaceholder, glideNodeElement.errorPlaceholder);
    }

    public int hashCode() {
        int iHashCode = ((((this.requestBuilder.hashCode() * 31) + this.contentScale.hashCode()) * 31) + this.alignment.hashCode()) * 31;
        Float f = this.alpha;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        j0 j0Var = this.colorFilter;
        int iHashCode3 = (iHashCode2 + (j0Var == null ? 0 : j0Var.hashCode())) * 31;
        rg.e eVar = this.requestListener;
        int iHashCode4 = (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Boolean bool = this.draw;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        h.a aVar = this.transitionFactory;
        int iHashCode6 = (iHashCode5 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        i2.d dVar = this.loadingPlaceholder;
        int iHashCode7 = (iHashCode6 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        i2.d dVar2 = this.errorPlaceholder;
        return iHashCode7 + (dVar2 != null ? dVar2.hashCode() : 0);
    }

    public void m(y1 y1Var) {
        String str;
        Intrinsics.checkNotNullParameter(y1Var, "<this>");
        y1Var.d("GlideNode");
        y1Var.b().a("model", i.a(this.requestBuilder));
        c3 c3VarB = y1Var.b();
        Object objC = rg.f.c(this.requestBuilder);
        if (objC == null) {
            objC = "LayoutBased";
        }
        c3VarB.a(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, objC);
        y1Var.b().a("alignment", this.alignment);
        y1Var.b().a("contentScale", this.contentScale);
        y1Var.b().a("colorFilter", this.colorFilter);
        y1Var.b().a("draw", this.draw);
        c3 c3VarB2 = y1Var.b();
        if (this.transitionFactory instanceof a.C0136a) {
            str = "None";
        } else {
            str = "Custom: " + this.transitionFactory;
        }
        c3VarB2.a("transition", str);
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public d i() {
        d dVar = new d();
        o(dVar);
        return dVar;
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(d node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.p3(this.requestBuilder, this.contentScale, this.alignment, this.alpha, this.colorFilter, this.requestListener, this.draw, this.transitionFactory, this.loadingPlaceholder, this.errorPlaceholder);
    }

    public String toString() {
        return "GlideNodeElement(requestBuilder=" + this.requestBuilder + ", contentScale=" + this.contentScale + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ", requestListener=" + this.requestListener + ", draw=" + this.draw + ", transitionFactory=" + this.transitionFactory + ", loadingPlaceholder=" + this.loadingPlaceholder + ", errorPlaceholder=" + this.errorPlaceholder + ')';
    }
}
