package ac0;

import kotlin.KotlinVersion;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    public static String a() {
        try {
            return KotlinVersion.CURRENT.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
