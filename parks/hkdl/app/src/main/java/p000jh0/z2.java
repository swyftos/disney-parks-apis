package p000jh0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.v1;
import com.coroutines.InMobileRootLogCallback;
import g1.u7;
import g2.g;
import g3.h0;
import g3.j2;
import g3.v2;
import k3.d0;
import k3.l;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.i0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n3.e;
import r3.a;
import r3.h;
import r3.k;
import r3.q;
import r3.s;
import r3.u;

/* JADX INFO: renamed from: jh0.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¹\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lg3/z2;", "h1", "h2", "h3", "h4", "h5", "h6", "text", "code", "inlineCode", "quote", "paragraph", "ordered", "bullet", "list", "link", "Lg3/v2;", "textLink", "table", "Lkh0/i0;", "a", "(Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/v2;Lg3/z2;Landroidx/compose/runtime/Composer;III)Lkh0/i0;", "multiplatform-markdown-renderer-m3_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class z2 {
    public static final i0 a(g3.z2 z2Var, g3.z2 z2Var2, g3.z2 z2Var3, g3.z2 z2Var4, g3.z2 z2Var5, g3.z2 z2Var6, g3.z2 z2Var7, g3.z2 z2Var8, g3.z2 z2Var9, g3.z2 z2Var10, g3.z2 z2Var11, g3.z2 z2Var12, g3.z2 z2Var13, g3.z2 z2Var14, g3.z2 z2Var15, v2 v2Var, g3.z2 z2Var16, Composer composer, int i, int i2, int i3) {
        composer.v(-317897474);
        g3.z2 z2VarG = (i3 & 1) != 0 ? u7.a.e(composer, u7.b).g() : z2Var;
        g3.z2 z2VarI = (i3 & 2) != 0 ? u7.a.e(composer, u7.b).i() : z2Var2;
        g3.z2 z2VarK = (i3 & 4) != 0 ? u7.a.e(composer, u7.b).k() : z2Var3;
        g3.z2 z2VarO = (i3 & 8) != 0 ? u7.a.e(composer, u7.b).o() : z2Var4;
        g3.z2 z2VarQ = (i3 & 16) != 0 ? u7.a.e(composer, u7.b).q() : z2Var5;
        g3.z2 z2VarY = (i3 & 32) != 0 ? u7.a.e(composer, u7.b).y() : z2Var6;
        g3.z2 z2VarA = (i3 & 64) != 0 ? u7.a.e(composer, u7.b).a() : z2Var7;
        g3.z2 z2VarC = (i3 & 128) != 0 ? g3.z2.c(u7.a.e(composer, u7.b).c(), 0L, 0L, (d0) null, (y) null, (z) null, l.b.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (g3.i0) null, (h) null, 0, 0, (u) null, 16777183, (Object) null) : z2Var8;
        g3.z2 z2VarC2 = (i3 & 256) != 0 ? g3.z2.c(z2VarA, 0L, 0L, (d0) null, (y) null, (z) null, l.b.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (g3.i0) null, (h) null, 0, 0, (u) null, 16777183, (Object) null) : z2Var9;
        g3.z2 z2VarN = (i3 & 512) != 0 ? u7.a.e(composer, u7.b).c().N(new j2(0L, 0L, (d0) null, y.c(y.b.a()), (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (h0) null, (g) null, 65527, (DefaultConstructorMarker) null)) : z2Var10;
        g3.z2 z2VarA2 = (i3 & 1024) != 0 ? u7.a.e(composer, u7.b).a() : z2Var11;
        g3.z2 z2VarA3 = (i3 & 2048) != 0 ? u7.a.e(composer, u7.b).a() : z2Var12;
        g3.z2 z2VarA4 = (i3 & 4096) != 0 ? u7.a.e(composer, u7.b).a() : z2Var13;
        g3.z2 z2VarA5 = (i3 & 8192) != 0 ? u7.a.e(composer, u7.b).a() : z2Var14;
        g3.z2 z2VarC3 = (i3 & 16384) != 0 ? g3.z2.c(u7.a.e(composer, u7.b).a(), 0L, 0L, d0.b.b(), (y) null, (z) null, (l) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, k.b.d(), (v1) null, (g) null, 0, 0, 0L, (s) null, (g3.i0) null, (h) null, 0, 0, (u) null, 16773115, (Object) null) : z2Var15;
        v2 v2Var2 = (32768 & i3) != 0 ? new v2(z2VarC3.P(), (j2) null, (j2) null, (j2) null, 14, (DefaultConstructorMarker) null) : v2Var;
        g3.z2 z2Var17 = (i3 & 65536) != 0 ? z2VarA : z2Var16;
        if (d.P()) {
            d.Y(-317897474, i, i2, "com.mikepenz.markdown.m3.markdownTypography (MarkdownTypography.kt:35)");
        }
        j jVar = new j(z2VarG, z2VarI, z2VarK, z2VarO, z2VarQ, z2VarY, z2VarA, z2VarC, z2VarC2, z2VarN, z2VarA2, z2VarA3, z2VarA4, z2VarA5, z2VarC3, v2Var2, z2Var17);
        if (d.P()) {
            d.X();
        }
        composer.t();
        return jVar;
    }
}
