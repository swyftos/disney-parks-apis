package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class jf {

    @NotNull
    public final a a = new a();

    public static final class a extends androidx.collection.d0<String, Boolean> {
        public a() {
            super(131072);
        }

        public final int sizeOf(Object obj, Object obj2) {
            String str = (String) obj;
            ((Boolean) obj2).getClass();
            Intrinsics.checkNotNullParameter(str, "key");
            return (str.length() * 2) + 16;
        }
    }
}
