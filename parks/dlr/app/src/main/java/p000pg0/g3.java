package p000pg0;

import androidx.compose.ui.graphics.v1;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import i1.z7;
import j2.g;
import j3.c3;
import j3.m0;
import j3.o0;
import j3.p2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n1.m;
import n1.w;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qg0.i0;
import p001qg0.j;
import q3.e;
import u3.a;
import u3.h;
import u3.k;
import u3.q;
import u3.s;
import u3.u;

/* JADX INFO: renamed from: pg0.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¹\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lj3/g3;", "h1", "h2", "h3", "h4", "h5", "h6", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "code", "inlineCode", "quote", "paragraph", "ordered", "bullet", "list", "link", "Lj3/c3;", "textLink", "table", "Lqg0/i0;", "a", "(Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/c3;Lj3/g3;Ln1/m;III)Lqg0/i0;", "multiplatform-markdown-renderer-m3_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g3 {
    @NotNull
    public static final i0 a(@Nullable j3.g3 g3Var, @Nullable j3.g3 g3Var2, @Nullable j3.g3 g3Var3, @Nullable j3.g3 g3Var4, @Nullable j3.g3 g3Var5, @Nullable j3.g3 g3Var6, @Nullable j3.g3 g3Var7, @Nullable j3.g3 g3Var8, @Nullable j3.g3 g3Var9, @Nullable j3.g3 g3Var10, @Nullable j3.g3 g3Var11, @Nullable j3.g3 g3Var12, @Nullable j3.g3 g3Var13, @Nullable j3.g3 g3Var14, @Nullable j3.g3 g3Var15, @Nullable c3 c3Var, @Nullable j3.g3 g3Var16, @Nullable m mVar, int i, int i2, int i3) {
        mVar.s(-317897474);
        j3.g3 g3VarI = (i3 & 1) != 0 ? z7.a.e(mVar, z7.b).i() : g3Var;
        j3.g3 g3VarK = (i3 & 2) != 0 ? z7.a.e(mVar, z7.b).k() : g3Var2;
        j3.g3 g3VarM = (i3 & 4) != 0 ? z7.a.e(mVar, z7.b).m() : g3Var3;
        j3.g3 g3VarQ = (i3 & 8) != 0 ? z7.a.e(mVar, z7.b).q() : g3Var4;
        j3.g3 g3VarS = (i3 & 16) != 0 ? z7.a.e(mVar, z7.b).s() : g3Var5;
        j3.g3 g3VarA = (i3 & 32) != 0 ? z7.a.e(mVar, z7.b).A() : g3Var6;
        j3.g3 g3VarC = (i3 & 64) != 0 ? z7.a.e(mVar, z7.b).c() : g3Var7;
        j3.g3 g3VarC2 = (i3 & Gestures.TYPE_LONG_PRESS) != 0 ? j3.g3.c(z7.a.e(mVar, z7.b).e(), 0L, 0L, (e0) null, (z) null, (a0) null, n3.m.b.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777183, (Object) null) : g3Var8;
        j3.g3 g3VarC3 = (i3 & 256) != 0 ? j3.g3.c(g3VarC, 0L, 0L, (e0) null, (z) null, (a0) null, n3.m.b.c(), (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16777183, (Object) null) : g3Var9;
        j3.g3 g3VarN = (i3 & 512) != 0 ? z7.a.e(mVar, z7.b).e().N(new p2(0L, 0L, (e0) null, z.c(z.b.a()), (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, (k) null, (v1) null, (m0) null, (g) null, 65527, (DefaultConstructorMarker) null)) : g3Var10;
        j3.g3 g3VarC4 = (i3 & Defaults.RESPONSE_BODY_LIMIT) != 0 ? z7.a.e(mVar, z7.b).c() : g3Var11;
        j3.g3 g3VarC5 = (i3 & 2048) != 0 ? z7.a.e(mVar, z7.b).c() : g3Var12;
        j3.g3 g3VarC6 = (i3 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? z7.a.e(mVar, z7.b).c() : g3Var13;
        j3.g3 g3VarC7 = (i3 & 8192) != 0 ? z7.a.e(mVar, z7.b).c() : g3Var14;
        j3.g3 g3VarC8 = (i3 & 16384) != 0 ? j3.g3.c(z7.a.e(mVar, z7.b).c(), 0L, 0L, e0.b.b(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (e) null, 0L, k.b.d(), (v1) null, (g) null, 0, 0, 0L, (s) null, (o0) null, (h) null, 0, 0, (u) null, 16773115, (Object) null) : g3Var15;
        c3 c3Var2 = (32768 & i3) != 0 ? new c3(g3VarC8.P(), (p2) null, (p2) null, (p2) null, 14, (DefaultConstructorMarker) null) : c3Var;
        j3.g3 g3Var17 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? g3VarC : g3Var16;
        if (w.P()) {
            w.Y(-317897474, i, i2, "com.mikepenz.markdown.m3.markdownTypography (MarkdownTypography.kt:35)");
        }
        j jVar = new j(g3VarI, g3VarK, g3VarM, g3VarQ, g3VarS, g3VarA, g3VarC, g3VarC2, g3VarC3, g3VarN, g3VarC4, g3VarC5, g3VarC6, g3VarC7, g3VarC8, c3Var2, g3Var17);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return jVar;
    }
}
