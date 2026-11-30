package rrdmyaixwdidvtq;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/inmobile/sse/utilities/ACHelper;", "", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class r0 {

    @NotNull
    public static final a a = new a(null);
    private static Context b = null;
    public static int c = 59;
    public static int d = 0;
    public static int e = 1;
    public static int f = 2;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/utilities/ACHelper$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", "setContext", "(Landroid/content/Context;)V", "sContext", "Landroid/content/Context;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public static int a = 31;
        public static int b = 2;
        public static int c = 1;

        private a() {
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 1;
        }

        @JvmStatic
        public final void c(@NotNull Context context) {
            int i = a;
            if ((i * (b() + i)) % b != 0) {
                a = a();
                b = a();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            r0.b = context;
            int i2 = a;
            if ((i2 * (c + i2)) % b != 0) {
                a = a();
                c = 79;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = c;
        if ((i * (e + i)) % f != 0) {
            c = a();
            d = a();
            if (((a() + e) * a()) % f != d) {
                c = a();
                d = 95;
            }
        }
    }

    public static int a() {
        return 85;
    }
}
