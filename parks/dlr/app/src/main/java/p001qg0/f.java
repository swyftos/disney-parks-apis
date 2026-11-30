package p001qg0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0003\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\f\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lqg0/f;", "Lqg0/v;", "Lx3/h;", "dividerThickness", "codeBackgroundCornerSize", "blockQuoteThickness", "tableMaxWidth", "tableCellWidth", "tableCellPadding", "tableCornerSize", "<init>", "(FFFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "F", "b", "()F", "g", "c", "d", "e", "f", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class f implements v {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float dividerThickness;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float codeBackgroundCornerSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float blockQuoteThickness;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float tableMaxWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float tableCellWidth;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float tableCellPadding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float tableCornerSize;

    public /* synthetic */ f(float f, float f2, float f3, float f4, float f5, float f6, float f7, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5, f6, f7);
    }

    @Override // p001qg0.v
    /* JADX INFO: renamed from: a, reason: from getter */
    public float getTableCellWidth() {
        return this.tableCellWidth;
    }

    @Override // p001qg0.v
    /* JADX INFO: renamed from: b, reason: from getter */
    public float getDividerThickness() {
        return this.dividerThickness;
    }

    @Override // p001qg0.v
    /* JADX INFO: renamed from: c, reason: from getter */
    public float getTableCellPadding() {
        return this.tableCellPadding;
    }

    @Override // p001qg0.v
    /* JADX INFO: renamed from: d, reason: from getter */
    public float getBlockQuoteThickness() {
        return this.blockQuoteThickness;
    }

    @Override // p001qg0.v
    /* JADX INFO: renamed from: e, reason: from getter */
    public float getTableMaxWidth() {
        return this.tableMaxWidth;
    }

    @Override // p001qg0.v
    /* JADX INFO: renamed from: f, reason: from getter */
    public float getTableCornerSize() {
        return this.tableCornerSize;
    }

    @Override // p001qg0.v
    /* JADX INFO: renamed from: g, reason: from getter */
    public float getCodeBackgroundCornerSize() {
        return this.codeBackgroundCornerSize;
    }

    private f(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.dividerThickness = f;
        this.codeBackgroundCornerSize = f2;
        this.blockQuoteThickness = f3;
        this.tableMaxWidth = f4;
        this.tableCellWidth = f5;
        this.tableCellPadding = f6;
        this.tableCornerSize = f7;
    }
}
