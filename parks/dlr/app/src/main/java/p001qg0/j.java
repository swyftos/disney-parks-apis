package p001qg0;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j3.c3;
import j3.g3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b%\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b&\u0010\u001aR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u001aR \u0010\u0011\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b*\u0010\u0018\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001aR\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b$\u00100R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u00062"}, d2 = {"Lqg0/j;", "Lqg0/i0;", "Lj3/g3;", "h1", "h2", "h3", "h4", "h5", "h6", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "code", "inlineCode", "quote", "paragraph", "ordered", "bullet", "list", "link", "Lj3/c3;", "textLink", "table", "<init>", "(Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/c3;Lj3/g3;)V", "a", "Lj3/g3;", "k", "()Lj3/g3;", "b", "j", "c", "l", "d", "e", "f", "g", "getText", "h", "i", "m", "getOrdered", "n", "getList", "o", "getLink", "getLink$annotations", "()V", "p", "Lj3/c3;", "()Lj3/c3;", "q", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j implements i0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g3 h1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final g3 h2;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final g3 h3;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final g3 h4;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final g3 h5;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final g3 h6;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final g3 text;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final g3 code;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final g3 inlineCode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final g3 quote;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final g3 paragraph;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final g3 ordered;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final g3 bullet;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final g3 list;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final g3 link;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final c3 textLink;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private final g3 table;

    public j(@NotNull g3 g3Var, @NotNull g3 g3Var2, @NotNull g3 g3Var3, @NotNull g3 g3Var4, @NotNull g3 g3Var5, @NotNull g3 g3Var6, @NotNull g3 g3Var7, @NotNull g3 g3Var8, @NotNull g3 g3Var9, @NotNull g3 g3Var10, @NotNull g3 g3Var11, @NotNull g3 g3Var12, @NotNull g3 g3Var13, @NotNull g3 g3Var14, @NotNull g3 g3Var15, @NotNull c3 c3Var, @NotNull g3 g3Var16) {
        Intrinsics.checkNotNullParameter(g3Var, "h1");
        Intrinsics.checkNotNullParameter(g3Var2, "h2");
        Intrinsics.checkNotNullParameter(g3Var3, "h3");
        Intrinsics.checkNotNullParameter(g3Var4, "h4");
        Intrinsics.checkNotNullParameter(g3Var5, "h5");
        Intrinsics.checkNotNullParameter(g3Var6, "h6");
        Intrinsics.checkNotNullParameter(g3Var7, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(g3Var8, "code");
        Intrinsics.checkNotNullParameter(g3Var9, "inlineCode");
        Intrinsics.checkNotNullParameter(g3Var10, "quote");
        Intrinsics.checkNotNullParameter(g3Var11, "paragraph");
        Intrinsics.checkNotNullParameter(g3Var12, "ordered");
        Intrinsics.checkNotNullParameter(g3Var13, "bullet");
        Intrinsics.checkNotNullParameter(g3Var14, "list");
        Intrinsics.checkNotNullParameter(g3Var15, "link");
        Intrinsics.checkNotNullParameter(c3Var, "textLink");
        Intrinsics.checkNotNullParameter(g3Var16, "table");
        this.h1 = g3Var;
        this.h2 = g3Var2;
        this.h3 = g3Var3;
        this.h4 = g3Var4;
        this.h5 = g3Var5;
        this.h6 = g3Var6;
        this.text = g3Var7;
        this.code = g3Var8;
        this.inlineCode = g3Var9;
        this.quote = g3Var10;
        this.paragraph = g3Var11;
        this.ordered = g3Var12;
        this.bullet = g3Var13;
        this.list = g3Var14;
        this.link = g3Var15;
        this.textLink = c3Var;
        this.table = g3Var16;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public g3 getTable() {
        return this.table;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public g3 getCode() {
        return this.code;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public g3 getBullet() {
        return this.bullet;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public g3 getParagraph() {
        return this.paragraph;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public g3 getH4() {
        return this.h4;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public g3 getH5() {
        return this.h5;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public g3 getH6() {
        return this.h6;
    }

    @Override // p001qg0.i0
    @NotNull
    public g3 getOrdered() {
        return this.ordered;
    }

    @Override // p001qg0.i0
    @NotNull
    public g3 getText() {
        return this.text;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public c3 getTextLink() {
        return this.textLink;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public g3 getInlineCode() {
        return this.inlineCode;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public g3 getH2() {
        return this.h2;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public g3 getH1() {
        return this.h1;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public g3 getH3() {
        return this.h3;
    }

    @Override // p001qg0.i0
    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public g3 getQuote() {
        return this.quote;
    }
}
