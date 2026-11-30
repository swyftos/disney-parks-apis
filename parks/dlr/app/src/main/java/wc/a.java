package wc;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import ld.k0;
import ld.v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Lwc/a;", "", "<init>", "()V", "", "a", "()I", "b", "I", "smallIconResourceID", "c", "largeIconResourceID", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static volatile int smallIconResourceID = -1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static volatile int largeIconResourceID = -1;

    private a() {
    }

    @JvmName(name = "getSmallIconResourceID")
    public final int a() {
        v vVarA;
        if (smallIconResourceID == -1 && (vVarA = k0.f().d().a("ADOBE_MOBILE_APP_STATE")) != null) {
            smallIconResourceID = vVarA.getInt("SMALL_ICON_RESOURCE_ID", -1);
        }
        return smallIconResourceID;
    }
}
