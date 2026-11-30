package qo0;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b>\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0006R\u0014\u0010!\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0006R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0006R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0006R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0006R\u0014\u0010)\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0006R\u0014\u0010+\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0006R\u0014\u0010-\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0006R\u0014\u0010/\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0006R\u0014\u00101\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0006R\u0014\u00103\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0006R\u0014\u00105\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0006R\u0014\u00107\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0006R\u0014\u00109\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0006R\u0014\u0010;\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0006R\u0014\u0010=\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0006R\u0014\u0010?\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0006R\u0014\u0010A\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u0010\u0006¨\u0006B"}, d2 = {"Lqo0/c;", "", "<init>", "()V", "Lqo0/a;", "b", "Lqo0/a;", "MARKDOWN_FILE", "c", "UNORDERED_LIST", "d", "ORDERED_LIST", "e", "LIST_ITEM", "f", "BLOCK_QUOTE", "g", "CODE_FENCE", "h", "CODE_BLOCK", "i", "CODE_SPAN", "j", "HTML_BLOCK", "k", "PARAGRAPH", "l", "EMPH", "m", "STRONG", "n", "LINK_DEFINITION", "o", "LINK_LABEL", "p", "LINK_DESTINATION", "q", "LINK_TITLE", "r", "LINK_TEXT", "s", "INLINE_LINK", "t", "FULL_REFERENCE_LINK", "u", "SHORT_REFERENCE_LINK", "v", "IMAGE", "w", "AUTOLINK", "x", "SETEXT_1", "y", "SETEXT_2", "z", "ATX_1", "A", "ATX_2", "B", "ATX_3", "C", "ATX_4", "D", "ATX_5", "E", "ATX_6", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class c {

    @NotNull
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a MARKDOWN_FILE = new b("MARKDOWN_FILE", false, 2, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a UNORDERED_LIST = new b("UNORDERED_LIST", false, 2, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a ORDERED_LIST = new b("ORDERED_LIST", false, 2, null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a LIST_ITEM = new b("LIST_ITEM", false, 2, null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a BLOCK_QUOTE = new b("BLOCK_QUOTE", false, 2, null);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a CODE_FENCE = new b("CODE_FENCE", false, 2, null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a CODE_BLOCK = new b("CODE_BLOCK", false, 2, null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a CODE_SPAN = new b("CODE_SPAN", false, 2, null);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a HTML_BLOCK = new b("HTML_BLOCK", false, 2, null);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a PARAGRAPH = new b("PARAGRAPH", true);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a EMPH = new b("EMPH", false, 2, null);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a STRONG = new b("STRONG", false, 2, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a LINK_DEFINITION = new b("LINK_DEFINITION", false, 2, null);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a LINK_LABEL = new b("LINK_LABEL", true);

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a LINK_DESTINATION = new b("LINK_DESTINATION", true);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a LINK_TITLE = new b("LINK_TITLE", true);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a LINK_TEXT = new b("LINK_TEXT", true);

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a INLINE_LINK = new b("INLINE_LINK", false, 2, null);

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a FULL_REFERENCE_LINK = new b("FULL_REFERENCE_LINK", false, 2, null);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a SHORT_REFERENCE_LINK = new b("SHORT_REFERENCE_LINK", false, 2, null);

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a IMAGE = new b("IMAGE", false, 2, null);

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a AUTOLINK = new b("AUTOLINK", false, 2, null);

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a SETEXT_1 = new b("SETEXT_1", false, 2, null);

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a SETEXT_2 = new b("SETEXT_2", false, 2, null);

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a ATX_1 = new b("ATX_1", false, 2, null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a ATX_2 = new b("ATX_2", false, 2, null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a ATX_3 = new b("ATX_3", false, 2, null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a ATX_4 = new b("ATX_4", false, 2, null);

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a ATX_5 = new b("ATX_5", false, 2, null);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public static final a ATX_6 = new b("ATX_6", false, 2, null);

    private c() {
    }
}
