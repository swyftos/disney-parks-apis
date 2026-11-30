package vr;

import bp.m;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lvr/a;", "", "<init>", "()V", "", "key", "a", "(Ljava/lang/String;)Ljava/lang/String;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final a INSTANCE = new a();

    private a() {
    }

    @JvmStatic
    public static final String a(String key) {
        String strB = key != null ? m.b(key, yo.b.INSTANCE.b()) : null;
        return strB == null ? "" : strB;
    }
}
