package gh0;

import androidx.compose.runtime.Composer;
import com.coroutines.InMobileRootLogCallback;
import g3.z2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class a {
    public static final a a = new a();
    private static Function5<String, String, z2, Composer, Integer, Unit> b = s1.v.c(-449689539, false, C0066a.a);
    private static Function5<String, String, z2, Composer, Integer, Unit> c = s1.v.c(591785369, false, b.a);

    /* JADX INFO: renamed from: gh0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class C0066a implements Function5<String, String, z2, Composer, Integer, Unit> {
        public static final C0066a a = new C0066a();

        C0066a() {
        }

        public final void a(String str, String str2, z2 z2Var, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(z2Var, "style");
            if ((i & 6) == 0) {
                i2 = (composer.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 384) == 0) {
                i2 |= composer.changed(z2Var) ? 256 : 128;
            }
            if ((i2 & 1155) == 1154 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-449689539, i2, -1, "com.mikepenz.markdown.compose.elements.ComposableSingletons$MarkdownCodeKt.lambda$-449689539.<anonymous> (MarkdownCode.kt:62)");
            }
            l.f(str, z2Var, composer, ((i2 >> 3) & 112) | (i2 & 14), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((String) obj, (String) obj2, (z2) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class b implements Function5<String, String, z2, Composer, Integer, Unit> {
        public static final b a = new b();

        b() {
        }

        public final void a(String str, String str2, z2 z2Var, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(z2Var, "style");
            if ((i & 6) == 0) {
                i2 = (composer.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 384) == 0) {
                i2 |= composer.changed(z2Var) ? 256 : 128;
            }
            if ((i2 & 1155) == 1154 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(591785369, i2, -1, "com.mikepenz.markdown.compose.elements.ComposableSingletons$MarkdownCodeKt.lambda$591785369.<anonymous> (MarkdownCode.kt:85)");
            }
            l.f(str, z2Var, composer, ((i2 >> 3) & 112) | (i2 & 14), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((String) obj, (String) obj2, (z2) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function5<String, String, z2, Composer, Integer, Unit> a() {
        return b;
    }

    public final Function5<String, String, z2, Composer, Integer, Unit> b() {
        return c;
    }
}
