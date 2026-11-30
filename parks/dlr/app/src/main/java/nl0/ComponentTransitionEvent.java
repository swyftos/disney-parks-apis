package nl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wl0.NodeInfo;

/* JADX INFO: renamed from: nl0.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ@\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001a"}, d2 = {"Lnl0/c;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "Lwl0/a;", "invisibleToVisible", "visibleToInvisible", "activeContexts", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "a", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lnl0/c;", Utils.Str.EMPTY_STRING, "toString", "()Ljava/lang/String;", Utils.Str.EMPTY_STRING, "hashCode", "()I", "other", Utils.Str.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "d", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final /* data */ class ComponentTransitionEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<NodeInfo> invisibleToVisible;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<NodeInfo> visibleToInvisible;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<NodeInfo> activeContexts;

    public ComponentTransitionEvent(@NotNull List<NodeInfo> invisibleToVisible, @NotNull List<NodeInfo> visibleToInvisible, @NotNull List<NodeInfo> activeContexts) {
        Intrinsics.checkNotNullParameter(invisibleToVisible, "invisibleToVisible");
        Intrinsics.checkNotNullParameter(visibleToInvisible, "visibleToInvisible");
        Intrinsics.checkNotNullParameter(activeContexts, "activeContexts");
        this.invisibleToVisible = invisibleToVisible;
        this.visibleToInvisible = visibleToInvisible;
        this.activeContexts = activeContexts;
    }

    @NotNull
    public final ComponentTransitionEvent a(@NotNull List<NodeInfo> invisibleToVisible, @NotNull List<NodeInfo> visibleToInvisible, @NotNull List<NodeInfo> activeContexts) {
        Intrinsics.checkNotNullParameter(invisibleToVisible, "invisibleToVisible");
        Intrinsics.checkNotNullParameter(visibleToInvisible, "visibleToInvisible");
        Intrinsics.checkNotNullParameter(activeContexts, "activeContexts");
        return new ComponentTransitionEvent(invisibleToVisible, visibleToInvisible, activeContexts);
    }

    @NotNull
    public final List<NodeInfo> b() {
        return this.activeContexts;
    }

    @NotNull
    public final List<NodeInfo> c() {
        return this.invisibleToVisible;
    }

    @NotNull
    public final List<NodeInfo> d() {
        return this.visibleToInvisible;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentTransitionEvent)) {
            return false;
        }
        ComponentTransitionEvent componentTransitionEvent = (ComponentTransitionEvent) other;
        return Intrinsics.areEqual(this.invisibleToVisible, componentTransitionEvent.invisibleToVisible) && Intrinsics.areEqual(this.visibleToInvisible, componentTransitionEvent.visibleToInvisible) && Intrinsics.areEqual(this.activeContexts, componentTransitionEvent.activeContexts);
    }

    public int hashCode() {
        return (((this.invisibleToVisible.hashCode() * 31) + this.visibleToInvisible.hashCode()) * 31) + this.activeContexts.hashCode();
    }

    @NotNull
    public String toString() {
        return "ComponentTransitionEvent(invisibleToVisible=" + this.invisibleToVisible + ", visibleToInvisible=" + this.visibleToInvisible + ", activeContexts=" + this.activeContexts + ')';
    }
}
