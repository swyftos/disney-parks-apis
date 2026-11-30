package rl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wl0.NodeInfo;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lrl0/c;", "Lpl0/a;", "Lwl0/a;", "<init>", "()V", "obfuscated", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "classMap", "b", "(Lwl0/a;Ljava/util/Map;)Lwl0/a;", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class c implements pl0.a<NodeInfo> {
    @Override // pl0.a
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NodeInfo a(@NotNull NodeInfo obfuscated, @NotNull Map<String, String> classMap) {
        Intrinsics.checkNotNullParameter(obfuscated, "obfuscated");
        Intrinsics.checkNotNullParameter(classMap, "classMap");
        String str = classMap.get(obfuscated.getNodeName());
        return str != null ? NodeInfo.b(obfuscated, str, null, null, null, null, null, null, null, n36.LENSSTUDIO_MATERIALNODE_FAVORITE_FIELD_NUMBER, null) : obfuscated;
    }
}
