package ak;

import android.app.Application;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nWebViewTagDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewTagDownloader.kt\ncom/contentsquare/android/internal/features/webviewbridge/WebViewTagDownloader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
public final class dc {

    @NotNull
    public final bj.a a;

    @NotNull
    public final gj.b b;

    @Nullable
    public final String c;

    @NotNull
    public final kotlinx.coroutines.p0 d;

    @NotNull
    public final cj.c e;

    public dc() {
        Application applicationB;
        File filesDir;
        bj.a aVar = new bj.a();
        gj.b bVar = new gj.b();
        wj.b bVarI = wj.b.i();
        String path = (bVarI == null || (applicationB = bVarI.b()) == null || (filesDir = applicationB.getFilesDir()) == null) ? null : filesDir.getPath();
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(bVar, "buildConfig");
        Intrinsics.checkNotNullParameter(l0VarB, "ioDispatcher");
        this.a = aVar;
        this.b = bVar;
        this.c = path;
        this.d = kotlinx.coroutines.q0.j(kotlinx.coroutines.q0.a(l0VarB), new kotlinx.coroutines.o0("WebViewTagDownloader"));
        this.e = new cj.c("WebViewTagDownloader");
    }
}
