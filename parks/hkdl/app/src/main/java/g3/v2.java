package g3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lg3/v2;", "", "Lg3/j2;", "style", "focusedStyle", "hoveredStyle", "pressedStyle", "<init>", "(Lg3/j2;Lg3/j2;Lg3/j2;Lg3/j2;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lg3/j2;", "d", "()Lg3/j2;", "b", "c", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle style;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle focusedStyle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle hoveredStyle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle pressedStyle;

    public v2() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SpanStyle getFocusedStyle() {
        return this.focusedStyle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SpanStyle getHoveredStyle() {
        return this.hoveredStyle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SpanStyle getPressedStyle() {
        return this.pressedStyle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SpanStyle getStyle() {
        return this.style;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) other;
        return Intrinsics.areEqual(this.style, v2Var.style) && Intrinsics.areEqual(this.focusedStyle, v2Var.focusedStyle) && Intrinsics.areEqual(this.hoveredStyle, v2Var.hoveredStyle) && Intrinsics.areEqual(this.pressedStyle, v2Var.pressedStyle);
    }

    public int hashCode() {
        SpanStyle j2Var = this.style;
        int iHashCode = (j2Var != null ? j2Var.hashCode() : 0) * 31;
        SpanStyle j2Var2 = this.focusedStyle;
        int iHashCode2 = (iHashCode + (j2Var2 != null ? j2Var2.hashCode() : 0)) * 31;
        SpanStyle j2Var3 = this.hoveredStyle;
        int iHashCode3 = (iHashCode2 + (j2Var3 != null ? j2Var3.hashCode() : 0)) * 31;
        SpanStyle j2Var4 = this.pressedStyle;
        return iHashCode3 + (j2Var4 != null ? j2Var4.hashCode() : 0);
    }

    public v2(SpanStyle j2Var, SpanStyle j2Var2, SpanStyle j2Var3, SpanStyle j2Var4) {
        this.style = j2Var;
        this.focusedStyle = j2Var2;
        this.hoveredStyle = j2Var3;
        this.pressedStyle = j2Var4;
    }

    public /* synthetic */ v2(SpanStyle j2Var, SpanStyle j2Var2, SpanStyle j2Var3, SpanStyle j2Var4, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : j2Var, (i6 & 2) != 0 ? null : j2Var2, (i6 & 4) != 0 ? null : j2Var3, (i6 & 8) != 0 ? null : j2Var4);
    }
}
