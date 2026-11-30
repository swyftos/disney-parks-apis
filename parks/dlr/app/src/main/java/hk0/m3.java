package hk0;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m3 {
    public final String a;
    public final jf b;

    public m3(String tag, jf mediaTransaction) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        this.a = tag;
        this.b = mediaTransaction;
        String str = "[" + mediaTransaction.c() + "][" + mediaTransaction.d() + "][" + tag + ']';
        String strB = mediaTransaction.b();
        if (strB != null && strB.length() != 0) {
            str = str + '[' + mediaTransaction.b() + ']';
        }
        e2.a(n.c.a(str));
    }

    public static void b(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(Arrays.copyOf(args, args.length), "args");
    }

    public static void c(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(Arrays.copyOf(args, args.length), "args");
    }

    public final String a() {
        return this.a;
    }
}
