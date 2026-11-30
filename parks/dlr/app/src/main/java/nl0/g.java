package nl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wl0.NodeInfo;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0013\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\"\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lnl0/g;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "hashCode", "()I", "other", Utils.Str.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "h", "()Z", "isVisible", "e", "userVisibleHint", "f", "isDialogFragment", "g", "isDialogShowing", "b", "()Ljava/lang/Object;", "fragment", "Lwl0/a;", "c", "()Lwl0/a;", "nodeInfo", Utils.Str.EMPTY_STRING, "d", "()Ljava/lang/String;", "tag", "Lnl0/g$a;", "a", "()Lnl0/g$a;", "componentData", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public abstract class g {

    /* JADX INFO: renamed from: nl0.g$a, reason: from toString */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001c"}, d2 = {"Lnl0/g$a;", Utils.Str.EMPTY_STRING, "Lwl0/a;", "nodeInfo", Utils.Str.EMPTY_STRING, "tag", Utils.Str.EMPTY_STRING, "fragmentHash", "<init>", "(Lwl0/a;Ljava/lang/String;I)V", "a", "(Lwl0/a;Ljava/lang/String;I)Lnl0/g$a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", Utils.Str.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Lwl0/a;", "c", "()Lwl0/a;", "b", "Ljava/lang/String;", "d", "I", "getFragmentHash", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final /* data */ class ComponentData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final NodeInfo nodeInfo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        private final String tag;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final int fragmentHash;

        public ComponentData(@NotNull NodeInfo nodeInfo, @Nullable String str, int i) {
            Intrinsics.checkNotNullParameter(nodeInfo, "nodeInfo");
            this.nodeInfo = nodeInfo;
            this.tag = str;
            this.fragmentHash = i;
        }

        public static /* synthetic */ ComponentData b(ComponentData componentData, NodeInfo nodeInfo, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nodeInfo = componentData.nodeInfo;
            }
            if ((i2 & 2) != 0) {
                str = componentData.tag;
            }
            if ((i2 & 4) != 0) {
                i = componentData.fragmentHash;
            }
            return componentData.a(nodeInfo, str, i);
        }

        @NotNull
        public final ComponentData a(@NotNull NodeInfo nodeInfo, @Nullable String tag, int fragmentHash) {
            Intrinsics.checkNotNullParameter(nodeInfo, "nodeInfo");
            return new ComponentData(nodeInfo, tag, fragmentHash);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final NodeInfo getNodeInfo() {
            return this.nodeInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ComponentData)) {
                return false;
            }
            ComponentData componentData = (ComponentData) other;
            return Intrinsics.areEqual(this.nodeInfo, componentData.nodeInfo) && Intrinsics.areEqual(this.tag, componentData.tag) && this.fragmentHash == componentData.fragmentHash;
        }

        public int hashCode() {
            int iHashCode = this.nodeInfo.hashCode() * 31;
            String str = this.tag;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.fragmentHash);
        }

        @NotNull
        public String toString() {
            return "ComponentData(nodeInfo=" + this.nodeInfo + ", tag=" + this.tag + ", fragmentHash=" + this.fragmentHash + ')';
        }
    }

    @NotNull
    public final ComponentData a() {
        NodeInfo nodeInfoC = c();
        String strD = d();
        Object objB = b();
        return new ComponentData(nodeInfoC, strD, objB != null ? objB.hashCode() : 0);
    }

    @Nullable
    public abstract Object b();

    @NotNull
    public abstract NodeInfo c();

    @Nullable
    public abstract String d();

    public abstract boolean e();

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        g gVar = other instanceof g ? (g) other : null;
        if (gVar != null) {
            return Intrinsics.areEqual(b(), gVar.b());
        }
        return false;
    }

    public abstract boolean f();

    public abstract boolean g();

    public abstract boolean h();

    public int hashCode() {
        Object objB = b();
        if (objB != null) {
            return objB.hashCode();
        }
        return 0;
    }
}
