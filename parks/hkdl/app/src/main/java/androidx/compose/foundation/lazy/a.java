package androidx.compose.foundation.lazy;

import androidx.compose.ui.Modifier;
import h0.h;
import kotlin.Metadata;
import p008k1.h3;
import p008k1.m1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/a;", "Lh0/h;", "<init>", "()V", "", "width", "height", "", "e", "(II)V", "Landroidx/compose/ui/Modifier;", "", "fraction", "d", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "c", "Lk1/m1;", "a", "Lk1/m1;", "maxWidthState", "b", "maxHeightState", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private m1 maxWidthState = h3.a(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private m1 maxHeightState = h3.a(Integer.MAX_VALUE);

    @Override // h0.h
    public Modifier c(Modifier modifier, float f6) {
        return modifier.then(new ParentSizeElement(f6, null, this.maxHeightState, "fillParentMaxHeight", 2, null));
    }

    @Override // h0.h
    public Modifier d(Modifier modifier, float f6) {
        return modifier.then(new ParentSizeElement(f6, this.maxWidthState, null, "fillParentMaxWidth", 4, null));
    }

    public final void e(int width, int height) {
        this.maxWidthState.g(width);
        this.maxHeightState.g(height);
    }
}
