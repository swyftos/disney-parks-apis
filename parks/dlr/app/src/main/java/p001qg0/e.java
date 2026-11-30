package p001qg0;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u000f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u0012\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0016\u0010\u0011R \u0010\u0006\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u000f\u0012\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u001c\u0010\u0011R \u0010\n\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u000f\u0012\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u000e\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Lqg0/e;", "Lqg0/u;", "Landroidx/compose/ui/graphics/i0;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "codeText", "inlineCodeText", "linkText", "codeBackground", "inlineCodeBackground", "dividerColor", "tableText", "tableBackground", "<init>", "(JJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "g", "()J", "b", "c", "getCodeText-0d7_KjU$annotations", "()V", "e", "getInlineCodeText-0d7_KjU$annotations", "d", "getLinkText-0d7_KjU", "getLinkText-0d7_KjU$annotations", "f", "h", "getTableText-0d7_KjU$annotations", "i", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long codeText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long inlineCodeText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long linkText;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long codeBackground;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long inlineCodeBackground;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long dividerColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long tableText;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long tableBackground;

    public /* synthetic */ e(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9);
    }

    @Override // p001qg0.u
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getTableText() {
        return this.tableText;
    }

    @Override // p001qg0.u
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getTableBackground() {
        return this.tableBackground;
    }

    @Override // p001qg0.u
    /* JADX INFO: renamed from: c, reason: from getter */
    public long getCodeText() {
        return this.codeText;
    }

    @Override // p001qg0.u
    /* JADX INFO: renamed from: d, reason: from getter */
    public long getCodeBackground() {
        return this.codeBackground;
    }

    @Override // p001qg0.u
    /* JADX INFO: renamed from: e, reason: from getter */
    public long getInlineCodeText() {
        return this.inlineCodeText;
    }

    @Override // p001qg0.u
    /* JADX INFO: renamed from: f, reason: from getter */
    public long getInlineCodeBackground() {
        return this.inlineCodeBackground;
    }

    @Override // p001qg0.u
    /* JADX INFO: renamed from: g, reason: from getter */
    public long getText() {
        return this.text;
    }

    @Override // p001qg0.u
    /* JADX INFO: renamed from: h, reason: from getter */
    public long getDividerColor() {
        return this.dividerColor;
    }

    private e(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        this.text = j;
        this.codeText = j2;
        this.inlineCodeText = j3;
        this.linkText = j4;
        this.codeBackground = j5;
        this.inlineCodeBackground = j6;
        this.dividerColor = j7;
        this.tableText = j8;
        this.tableBackground = j9;
    }
}
