package t2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z2.DpTouchBoundsExpansion;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lt2/s0;", "Lt2/g;", "Lt2/v;", "icon", "", "overrideDescendants", "Lz2/s;", "touchBoundsExpansion", "<init>", "(Lt2/v;ZLz2/s;)V", "Lt2/o0;", "pointerType", "W2", "(I)Z", "", "O2", "(Lt2/v;)V", "", "e", "Ljava/lang/String;", "c3", "()Ljava/lang/String;", "traverseKey", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s0 extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String traverseKey;

    public s0(@NotNull v vVar, boolean z5, @Nullable DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        super(vVar, z5, dpTouchBoundsExpansion);
        this.traverseKey = "androidx.compose.ui.input.pointer.StylusHoverIcon";
    }

    @Override // t2.g
    public void O2(@Nullable v icon) {
        x xVarV2 = V2();
        if (xVarV2 != null) {
            xVarV2.a(icon);
        }
    }

    @Override // t2.g
    public boolean W2(int pointerType) {
        o0.Companion companion = o0.INSTANCE;
        return o0.g(pointerType, companion.c()) || o0.g(pointerType, companion.a());
    }

    @Override // z2.k2
    @NotNull
    /* JADX INFO: renamed from: c3, reason: from getter */
    public String getTraverseKey() {
        return this.traverseKey;
    }
}
