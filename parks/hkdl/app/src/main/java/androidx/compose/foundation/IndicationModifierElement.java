package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/IndicationModifierElement;", "Lw2/z0;", "Landroidx/compose/foundation/j1;", "Le0/k;", "interactionSource", "Landroidx/compose/foundation/k1;", "indication", "<init>", "(Le0/k;Landroidx/compose/foundation/k1;)V", "p", "()Landroidx/compose/foundation/j1;", "Landroidx/compose/ui/platform/y1;", "", "m", "(Landroidx/compose/ui/platform/y1;)V", "node", "s", "(Landroidx/compose/foundation/j1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Le0/k;", "f", "Landroidx/compose/foundation/k1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class IndicationModifierElement extends w2.z0<j1> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e0.k interactionSource;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final k1 indication;

    public IndicationModifierElement(e0.k kVar, k1 k1Var) {
        this.interactionSource = kVar;
        this.indication = k1Var;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) other;
        return Intrinsics.areEqual(this.interactionSource, indicationModifierElement.interactionSource) && Intrinsics.areEqual(this.indication, indicationModifierElement.indication);
    }

    public int hashCode() {
        return (this.interactionSource.hashCode() * 31) + this.indication.hashCode();
    }

    @Override // w2.z0
    public void m(androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("indication");
        y1Var.getProperties().a("interactionSource", this.interactionSource);
        y1Var.getProperties().a("indication", this.indication);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public j1 i() {
        return new j1(this.indication.a(this.interactionSource));
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(j1 node) {
        node.S2(this.indication.a(this.interactionSource));
    }
}
