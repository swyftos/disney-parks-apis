package coil3.compose.internal;

import ab.s;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.platform.y1;
import cb.d;
import e2.k;
import k1.c;
import k1.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rb.ImageRequest;
import sb.j;
import u2.h;
import w2.d2;
import w2.h0;
import w2.u;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\u00020\f*\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010@R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010ER\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcoil3/compose/internal/ContentPainterElement;", "Lw2/z0;", "Lcb/d;", "Lrb/f;", "request", "Lab/s;", "imageLoader", "Lbb/c;", "modelEqualityDelegate", "Lkotlin/Function1;", "Lbb/e$c;", "transform", "", "onState", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "", "clipToBounds", "Lbb/h;", "previewHandler", "", "contentDescription", "<init>", "(Lrb/f;Lab/s;Lbb/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILy1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;ZLbb/h;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "p", "()Lcb/d;", "node", "s", "(Lcb/d;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Lrb/f;", "f", "Lab/s;", "g", "Lbb/c;", "h", "Lkotlin/jvm/functions/Function1;", "i", "j", "I", "k", "Ly1/e;", "l", "Lu2/h;", "F", "n", "Landroidx/compose/ui/graphics/j0;", "o", "Z", "Lbb/h;", "q", "Ljava/lang/String;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContentPainterElement extends z0<d> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final ImageRequest request;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final s imageLoader;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final c modelEqualityDelegate;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final Function1<e.c, e.c> transform;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final Function1<e.c, Unit> onState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final int filterQuality;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final y1.e alignment;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final h contentScale;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final float alpha;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final j0 colorFilter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final boolean clipToBounds;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final k1.h previewHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final String contentDescription;

    public /* synthetic */ ContentPainterElement(ImageRequest imageRequest, s sVar, c cVar, Function1 function1, Function1 function2, int i, y1.e eVar, h hVar, float f, j0 j0Var, boolean z, k1.h hVar2, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageRequest, sVar, cVar, function1, function2, i, eVar, hVar, f, j0Var, z, hVar2, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentPainterElement)) {
            return false;
        }
        ContentPainterElement contentPainterElement = (ContentPainterElement) other;
        return Intrinsics.areEqual(this.request, contentPainterElement.request) && Intrinsics.areEqual(this.imageLoader, contentPainterElement.imageLoader) && Intrinsics.areEqual(this.modelEqualityDelegate, contentPainterElement.modelEqualityDelegate) && Intrinsics.areEqual(this.transform, contentPainterElement.transform) && Intrinsics.areEqual(this.onState, contentPainterElement.onState) && t0.f(this.filterQuality, contentPainterElement.filterQuality) && Intrinsics.areEqual(this.alignment, contentPainterElement.alignment) && Intrinsics.areEqual(this.contentScale, contentPainterElement.contentScale) && Float.compare(this.alpha, contentPainterElement.alpha) == 0 && Intrinsics.areEqual(this.colorFilter, contentPainterElement.colorFilter) && this.clipToBounds == contentPainterElement.clipToBounds && Intrinsics.areEqual(this.previewHandler, contentPainterElement.previewHandler) && Intrinsics.areEqual(this.contentDescription, contentPainterElement.contentDescription);
    }

    public int hashCode() {
        int iHashCode = ((((((this.request.hashCode() * 31) + this.imageLoader.hashCode()) * 31) + this.modelEqualityDelegate.hashCode()) * 31) + this.transform.hashCode()) * 31;
        Function1<e.c, Unit> function1 = this.onState;
        int iHashCode2 = (((((((((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + t0.g(this.filterQuality)) * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        j0 j0Var = this.colorFilter;
        int iHashCode3 = (((iHashCode2 + (j0Var == null ? 0 : j0Var.hashCode())) * 31) + Boolean.hashCode(this.clipToBounds)) * 31;
        k1.h hVar = this.previewHandler;
        int iHashCode4 = (iHashCode3 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str = this.contentDescription;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public void m(y1 y1Var) {
        y1Var.d("content");
        y1Var.b().a("request", this.request);
        y1Var.b().a("imageLoader", this.imageLoader);
        y1Var.b().a("modelEqualityDelegate", this.modelEqualityDelegate);
        y1Var.b().a("transform", this.transform);
        y1Var.b().a("onState", this.onState);
        y1Var.b().a("filterQuality", t0.c(this.filterQuality));
        y1Var.b().a("alignment", this.alignment);
        y1Var.b().a("contentScale", this.contentScale);
        y1Var.b().a("alpha", Float.valueOf(this.alpha));
        y1Var.b().a("colorFilter", this.colorFilter);
        y1Var.b().a("clipToBounds", Boolean.valueOf(this.clipToBounds));
        y1Var.b().a("previewHandler", this.previewHandler);
        y1Var.b().a("contentDescription", this.contentDescription);
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public d i() {
        e.Input input = new e.Input(this.imageLoader, this.request, this.modelEqualityDelegate);
        e eVar = new e(input);
        eVar.J(this.transform);
        eVar.E(this.onState);
        eVar.B(this.contentScale);
        eVar.D(this.filterQuality);
        eVar.G(this.previewHandler);
        eVar.K(input);
        j sizeResolver = this.request.getSizeResolver();
        return new d(eVar, this.alignment, this.contentScale, this.alpha, this.colorFilter, this.clipToBounds, this.contentDescription, sizeResolver instanceof k1.j ? (k1.j) sizeResolver : null);
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(d node) {
        long jK = node.getPainter().k();
        k1.j constraintSizeResolver = node.getConstraintSizeResolver();
        e.Input input = new e.Input(this.imageLoader, this.request, this.modelEqualityDelegate);
        e painter = node.getPainter();
        painter.J(this.transform);
        painter.E(this.onState);
        painter.B(this.contentScale);
        painter.D(this.filterQuality);
        painter.G(this.previewHandler);
        painter.K(input);
        boolean zF = k.f(jK, painter.k());
        node.T2(this.alignment);
        j sizeResolver = this.request.getSizeResolver();
        node.V2(sizeResolver instanceof k1.j ? (k1.j) sizeResolver : null);
        node.X2(this.contentScale);
        node.c(this.alpha);
        node.f(this.colorFilter);
        node.U2(this.clipToBounds);
        if (!Intrinsics.areEqual(node.getContentDescription(), this.contentDescription)) {
            node.W2(this.contentDescription);
            d2.b(node);
        }
        boolean zAreEqual = Intrinsics.areEqual(constraintSizeResolver, node.getConstraintSizeResolver());
        if (!zF || !zAreEqual) {
            h0.b(node);
        }
        u.a(node);
    }

    public String toString() {
        return "ContentPainterElement(request=" + this.request + ", imageLoader=" + this.imageLoader + ", modelEqualityDelegate=" + this.modelEqualityDelegate + ", transform=" + this.transform + ", onState=" + this.onState + ", filterQuality=" + t0.h(this.filterQuality) + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ", clipToBounds=" + this.clipToBounds + ", previewHandler=" + this.previewHandler + ", contentDescription=" + this.contentDescription + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ContentPainterElement(ImageRequest imageRequest, s sVar, c cVar, Function1<? super e.c, ? extends e.c> function1, Function1<? super e.c, Unit> function2, int i, y1.e eVar, h hVar, float f, j0 j0Var, boolean z, k1.h hVar2, String str) {
        this.request = imageRequest;
        this.imageLoader = sVar;
        this.modelEqualityDelegate = cVar;
        this.transform = function1;
        this.onState = function2;
        this.filterQuality = i;
        this.alignment = eVar;
        this.contentScale = hVar;
        this.alpha = f;
        this.colorFilter = j0Var;
        this.clipToBounds = z;
        this.previewHandler = hVar2;
        this.contentDescription = str;
    }
}
