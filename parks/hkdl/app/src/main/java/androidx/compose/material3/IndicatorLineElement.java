package androidx.compose.material3;

import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p005g1.he;
import p005g1.n7;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b\u0005\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u00108¨\u0006;"}, d2 = {"Landroidx/compose/material3/IndicatorLineElement;", "Lw2/z0;", "Lg1/n7;", "", "enabled", "isError", "Le0/k;", "interactionSource", "Lg1/he;", "colors", "Landroidx/compose/ui/graphics/x1;", "textFieldShape", "Lu3/h;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "<init>", "(ZZLe0/k;Lg1/he;Landroidx/compose/ui/graphics/x1;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "p", "()Lg1/n7;", "node", "", "s", "(Lg1/n7;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Z", "getEnabled", "()Z", "f", "g", "Le0/k;", "getInteractionSource", "()Le0/k;", "h", "Lg1/he;", "getColors", "()Lg1/he;", "i", "Landroidx/compose/ui/graphics/x1;", "getTextFieldShape", "()Landroidx/compose/ui/graphics/x1;", "j", "F", "getFocusedIndicatorLineThickness-D9Ej5fM", "()F", "k", "getUnfocusedIndicatorLineThickness-D9Ej5fM", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IndicatorLineElement extends z0<n7> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean enabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isError;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final e0.k interactionSource;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final he colors;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final x1 textFieldShape;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final float focusedIndicatorLineThickness;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final float unfocusedIndicatorLineThickness;

    public /* synthetic */ IndicatorLineElement(boolean z6, boolean z7, e0.k kVar, he heVar, x1 x1Var, float f6, float f7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7, kVar, heVar, x1Var, f6, f7);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndicatorLineElement)) {
            return false;
        }
        IndicatorLineElement indicatorLineElement = (IndicatorLineElement) other;
        return this.enabled == indicatorLineElement.enabled && this.isError == indicatorLineElement.isError && Intrinsics.areEqual(this.interactionSource, indicatorLineElement.interactionSource) && Intrinsics.areEqual(this.colors, indicatorLineElement.colors) && Intrinsics.areEqual(this.textFieldShape, indicatorLineElement.textFieldShape) && u3.h.l(this.focusedIndicatorLineThickness, indicatorLineElement.focusedIndicatorLineThickness) && u3.h.l(this.unfocusedIndicatorLineThickness, indicatorLineElement.unfocusedIndicatorLineThickness);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.enabled) * 31) + Boolean.hashCode(this.isError)) * 31) + this.interactionSource.hashCode()) * 31;
        he heVar = this.colors;
        int iHashCode2 = (iHashCode + (heVar == null ? 0 : heVar.hashCode())) * 31;
        x1 x1Var = this.textFieldShape;
        return ((((iHashCode2 + (x1Var != null ? x1Var.hashCode() : 0)) * 31) + u3.h.m(this.focusedIndicatorLineThickness)) * 31) + u3.h.m(this.unfocusedIndicatorLineThickness);
    }

    @Override // w2.z0
    public void m(y1 y1Var) {
        y1Var.d("indicatorLine");
        y1Var.getProperties().a("enabled", Boolean.valueOf(this.enabled));
        y1Var.getProperties().a("isError", Boolean.valueOf(this.isError));
        y1Var.getProperties().a("interactionSource", this.interactionSource);
        y1Var.getProperties().a("colors", this.colors);
        y1Var.getProperties().a("textFieldShape", this.textFieldShape);
        y1Var.getProperties().a("focusedIndicatorLineThickness", u3.h.e(this.focusedIndicatorLineThickness));
        y1Var.getProperties().a("unfocusedIndicatorLineThickness", u3.h.e(this.unfocusedIndicatorLineThickness));
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public n7 i() {
        return new n7(this.enabled, this.isError, this.interactionSource, this.colors, this.textFieldShape, this.focusedIndicatorLineThickness, this.unfocusedIndicatorLineThickness, null);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(n7 node) {
        node.m3(this.enabled, this.isError, this.interactionSource, this.colors, this.textFieldShape, this.focusedIndicatorLineThickness, this.unfocusedIndicatorLineThickness);
    }

    public String toString() {
        return "IndicatorLineElement(enabled=" + this.enabled + ", isError=" + this.isError + ", interactionSource=" + this.interactionSource + ", colors=" + this.colors + ", textFieldShape=" + this.textFieldShape + ", focusedIndicatorLineThickness=" + ((Object) u3.h.n(this.focusedIndicatorLineThickness)) + ", unfocusedIndicatorLineThickness=" + ((Object) u3.h.n(this.unfocusedIndicatorLineThickness)) + ')';
    }

    private IndicatorLineElement(boolean z6, boolean z7, e0.k kVar, he heVar, x1 x1Var, float f6, float f7) {
        this.enabled = z6;
        this.isError = z7;
        this.interactionSource = kVar;
        this.colors = heVar;
        this.textFieldShape = x1Var;
        this.focusedIndicatorLineThickness = f6;
        this.unfocusedIndicatorLineThickness = f7;
    }
}
