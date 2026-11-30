package gq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lgq0/e;", "", "a", "b", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class e {

    @JvmField
    @NotNull
    public static final gq0.a b = new b("TEXT", true);

    @JvmField
    @NotNull
    public static final gq0.a c = new b("CODE_LINE", true);

    @JvmField
    @NotNull
    public static final gq0.a d = new b("BLOCK_QUOTE", true);

    @JvmField
    @NotNull
    public static final gq0.a e = new b("HTML_BLOCK_CONTENT", true);

    @JvmField
    @NotNull
    public static final gq0.a f = new b("'", true);

    @JvmField
    @NotNull
    public static final gq0.a g = new b("\"", true);

    @JvmField
    @NotNull
    public static final gq0.a h = new b("(", true);

    @JvmField
    @NotNull
    public static final gq0.a i = new b(")", true);

    @JvmField
    @NotNull
    public static final gq0.a j = new b(EADetailsManagerImpl.OPENING_TOKEN, true);

    @JvmField
    @NotNull
    public static final gq0.a k = new b(EADetailsManagerImpl.CLOSING_TOKEN, true);

    @JvmField
    @NotNull
    public static final gq0.a l = new b("<", true);

    @JvmField
    @NotNull
    public static final gq0.a m = new b(">", true);

    @JvmField
    @NotNull
    public static final gq0.a n = new b(MyPlansAnalytics.COLON_SEPARATOR, true);

    @JvmField
    @NotNull
    public static final gq0.a o = new b("!", true);

    @JvmField
    @NotNull
    public static final gq0.a p = new b("BR", true);

    @JvmField
    @NotNull
    public static final gq0.a q = new b("EOL", true);

    @JvmField
    @NotNull
    public static final gq0.a r = new b("LINK_ID", true);

    @JvmField
    @NotNull
    public static final gq0.a s = new b("ATX_HEADER", true);

    @JvmField
    @NotNull
    public static final gq0.a t = new b("ATX_CONTENT", true);

    @JvmField
    @NotNull
    public static final gq0.a u = new b("SETEXT_1", true);

    @JvmField
    @NotNull
    public static final gq0.a v = new b("SETEXT_2", true);

    @JvmField
    @NotNull
    public static final gq0.a w = new b("SETEXT_CONTENT", true);

    @JvmField
    @NotNull
    public static final gq0.a x = new b("EMPH", true);

    @JvmField
    @NotNull
    public static final gq0.a y = new b("BACKTICK", true);

    @JvmField
    @NotNull
    public static final gq0.a z = new b("ESCAPED_BACKTICKS", true);

    @JvmField
    @NotNull
    public static final gq0.a A = new b("LIST_BULLET", true);

    @JvmField
    @NotNull
    public static final gq0.a B = new b("URL", true);

    @JvmField
    @NotNull
    public static final gq0.a C = new b("HORIZONTAL_RULE", true);

    @JvmField
    @NotNull
    public static final gq0.a D = new b("LIST_NUMBER", true);

    @JvmField
    @NotNull
    public static final gq0.a E = new b("FENCE_LANG", true);

    @JvmField
    @NotNull
    public static final gq0.a F = new b("CODE_FENCE_START", true);

    @JvmField
    @NotNull
    public static final gq0.a G = new b("CODE_FENCE_CONTENT", true);

    @JvmField
    @NotNull
    public static final gq0.a H = new b("CODE_FENCE_END", true);

    @JvmField
    @NotNull
    public static final gq0.a I = new b("LINK_TITLE", true);

    @JvmField
    @NotNull
    public static final gq0.a J = new b("AUTOLINK", true);

    @JvmField
    @NotNull
    public static final gq0.a K = new b("EMAIL_AUTOLINK", true);

    @JvmField
    @NotNull
    public static final gq0.a L = new b("HTML_TAG", true);

    @JvmField
    @NotNull
    public static final gq0.a M = new b("BAD_CHARACTER", true);

    @JvmField
    @NotNull
    public static final gq0.a N = new a();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"gq0/e$a", "Lgq0/b;", "", "toString", "()Ljava/lang/String;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a extends b {
        a() {
            super("WHITE_SPACE", true);
        }

        @Override // gq0.b, gq0.a
        public String toString() {
            return "WHITE_SPACE";
        }
    }
}
