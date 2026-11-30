package z2;

import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "distance", "", "isInLayer", "isInExpandedBounds", "Lz2/r;", "a", "(FZZ)J", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long a(float f6, boolean z5, boolean z6) {
        return r.b((((z5 ? 1L : 0L) | (z6 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f6)) << 32));
    }

    static /* synthetic */ long b(float f6, boolean z5, boolean z6, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        return a(f6, z5, z6);
    }
}
