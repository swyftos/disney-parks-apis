package yj;

import android.app.Application;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nWebViewTagDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewTagDownloader.kt\ncom/contentsquare/android/internal/features/webviewbridge/WebViewTagDownloader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
public final class dc {
    public final zi.a a;
    public final ej.b b;
    public final String c;
    public final kotlinx.coroutines.p0 d;
    public final aj.c e;

    public dc() {
        Application applicationB;
        File filesDir;
        zi.a aVar = new zi.a();
        ej.b bVar = new ej.b();
        uj.b bVarI = uj.b.i();
        String path = (bVarI == null || (applicationB = bVarI.b()) == null || (filesDir = applicationB.getFilesDir()) == null) ? null : filesDir.getPath();
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(bVar, "buildConfig");
        Intrinsics.checkNotNullParameter(l0VarB, "ioDispatcher");
        this.a = aVar;
        this.b = bVar;
        this.c = path;
        this.d = kotlinx.coroutines.q0.j(kotlinx.coroutines.q0.a(l0VarB), new kotlinx.coroutines.o0("WebViewTagDownloader"));
        this.e = new aj.c("WebViewTagDownloader");
    }
}
