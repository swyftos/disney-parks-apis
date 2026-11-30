package t2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lt2/u;", "Lt2/g;", "Lt2/v;", "icon", "", "overrideDescendants", "<init>", "(Lt2/v;Z)V", "Lt2/o0;", "pointerType", "W2", "(I)Z", "", "O2", "(Lt2/v;)V", "", "e", "Ljava/lang/String;", "c3", "()Ljava/lang/String;", "traverseKey", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String traverseKey;

    public u(@NotNull v vVar, boolean z5) {
        super(vVar, z5, null, 4, null);
        this.traverseKey = "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // t2.g
    public void O2(@Nullable v icon) {
        x xVarV2 = V2();
        if (xVarV2 != null) {
            xVarV2.c(icon);
        }
    }

    @Override // t2.g
    public boolean W2(int pointerType) {
        o0.Companion companion = o0.INSTANCE;
        return (o0.g(pointerType, companion.c()) || o0.g(pointerType, companion.a())) ? false : true;
    }

    @Override // z2.k2
    @NotNull
    /* JADX INFO: renamed from: c3, reason: from getter */
    public String getTraverseKey() {
        return this.traverseKey;
    }
}
