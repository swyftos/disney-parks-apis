package no0;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lno0/e;", "", "a", "b", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class e {

    @JvmField
    public static final no0.a b = new b("TEXT", true);

    @JvmField
    public static final no0.a c = new b("CODE_LINE", true);

    @JvmField
    public static final no0.a d = new b("BLOCK_QUOTE", true);

    @JvmField
    public static final no0.a e = new b("HTML_BLOCK_CONTENT", true);

    @JvmField
    public static final no0.a f = new b("'", true);

    @JvmField
    public static final no0.a g = new b("\"", true);

    @JvmField
    public static final no0.a h = new b("(", true);

    @JvmField
    public static final no0.a i = new b(")", true);

    @JvmField
    public static final no0.a j = new b("[", true);

    @JvmField
    public static final no0.a k = new b("]", true);

    @JvmField
    public static final no0.a l = new b("<", true);

    @JvmField
    public static final no0.a m = new b(">", true);

    @JvmField
    public static final no0.a n = new b(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, true);

    @JvmField
    public static final no0.a o = new b("!", true);

    @JvmField
    public static final no0.a p = new b("BR", true);

    @JvmField
    public static final no0.a q = new b("EOL", true);

    @JvmField
    public static final no0.a r = new b("LINK_ID", true);

    @JvmField
    public static final no0.a s = new b("ATX_HEADER", true);

    @JvmField
    public static final no0.a t = new b("ATX_CONTENT", true);

    @JvmField
    public static final no0.a u = new b("SETEXT_1", true);

    @JvmField
    public static final no0.a v = new b("SETEXT_2", true);

    @JvmField
    public static final no0.a w = new b("SETEXT_CONTENT", true);

    @JvmField
    public static final no0.a x = new b("EMPH", true);

    @JvmField
    public static final no0.a y = new b("BACKTICK", true);

    @JvmField
    public static final no0.a z = new b("ESCAPED_BACKTICKS", true);

    @JvmField
    public static final no0.a A = new b("LIST_BULLET", true);

    @JvmField
    public static final no0.a B = new b("URL", true);

    @JvmField
    public static final no0.a C = new b("HORIZONTAL_RULE", true);

    @JvmField
    public static final no0.a D = new b("LIST_NUMBER", true);

    @JvmField
    public static final no0.a E = new b("FENCE_LANG", true);

    @JvmField
    public static final no0.a F = new b("CODE_FENCE_START", true);

    @JvmField
    public static final no0.a G = new b("CODE_FENCE_CONTENT", true);

    @JvmField
    public static final no0.a H = new b("CODE_FENCE_END", true);

    @JvmField
    public static final no0.a I = new b("LINK_TITLE", true);

    @JvmField
    public static final no0.a J = new b("AUTOLINK", true);

    @JvmField
    public static final no0.a K = new b("EMAIL_AUTOLINK", true);

    @JvmField
    public static final no0.a L = new b("HTML_TAG", true);

    @JvmField
    public static final no0.a M = new b("BAD_CHARACTER", true);

    @JvmField
    public static final no0.a N = new a();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"no0/e$a", "Lno0/b;", "", "toString", "()Ljava/lang/String;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a extends b {
        a() {
            super("WHITE_SPACE", true);
        }

        @Override // no0.b, no0.a
        public String toString() {
            return "WHITE_SPACE";
        }
    }
}
