package g3;

import androidx.compose.ui.graphics.Shadow;
import k3.FontWeight;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.LocaleList;
import r3.LineHeightStyle;
import r3.TextGeometricTransform;
import r3.TextIndent;

/* JADX INFO: renamed from: g3.z2, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b,\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001SB%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nB\u0087\u0002\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b\b\u00102B\u0097\u0002\b\u0016\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010/\u001a\u00020.\u0012\b\b\u0002\u00101\u001a\u000200\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b\b\u00107J\u000f\u00108\u001a\u00020\u0002H\u0007¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0007¢\u0006\u0004\b:\u0010;J\u001b\u0010=\u001a\u00020\u00002\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b=\u0010>J\u009d\u0002\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00104\u001a\u0004\u0018\u0001032\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0007¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u0002H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u0004H\u0007¢\u0006\u0004\bC\u0010DJ\u0018\u0010E\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u0002H\u0087\u0002¢\u0006\u0004\bE\u0010BJ\u009b\u0002\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00104\u001a\u0004\u0018\u0001032\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\bF\u0010GJ\u001a\u0010I\u001a\u00020H2\b\u0010<\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020H2\u0006\u0010<\u001a\u00020\u0000¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020H2\u0006\u0010<\u001a\u00020\u0000¢\u0006\u0004\bM\u0010LJ\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0017H\u0016¢\u0006\u0004\bQ\u0010RR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u00109R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010V\u001a\u0004\bW\u0010;R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0013\u0010_\u001a\u0004\u0018\u00010\\8F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0011\u0010\f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0011\u0010e\u001a\u00020b8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bf\u0010aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\bo\u0010RR\u0011\u0010\u0019\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bp\u0010aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0011\u0010 \u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bw\u0010aR\u0013\u0010\"\u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0013\u0010$\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0013\u00104\u001a\u0004\u0018\u0001038F¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0011\u0010&\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b~\u0010PR \u0010\u0083\u0001\u001a\u0004\u0018\u00010%8GX\u0087\u0004¢\u0006\u000f\u0012\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0012\u0010(\u001a\u00020'8F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010PR\u0012\u0010)\u001a\u00020\r8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010aR\u0015\u0010+\u001a\u0004\u0018\u00010*8F¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0015\u0010-\u001a\u0004\u0018\u00010,8F¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0012\u00101\u001a\u0002008F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010PR\u0012\u0010/\u001a\u00020.8F¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010PR\u0015\u00106\u001a\u0004\u0018\u0001058F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u008e\u0001"}, d2 = {"Lg3/z2;", "", "Lg3/j2;", "spanStyle", "Lg3/c0;", "paragraphStyle", "Lg3/i0;", "platformStyle", "<init>", "(Lg3/j2;Lg3/c0;Lg3/i0;)V", "(Lg3/j2;Lg3/c0;)V", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/v;", "fontSize", "Lk3/d0;", "fontWeight", "Lk3/y;", "fontStyle", "Lk3/z;", "fontSynthesis", "Lk3/l;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Lr3/a;", "baselineShift", "Lr3/q;", "textGeometricTransform", "Ln3/e;", "localeList", "background", "Lr3/k;", "textDecoration", "Landroidx/compose/ui/graphics/v1;", "shadow", "Lr3/j;", "textAlign", "Lr3/l;", "textDirection", "lineHeight", "Lr3/s;", "textIndent", "Lr3/h;", "lineHeightStyle", "Lr3/f;", "lineBreak", "Lr3/e;", "hyphens", "(JJLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lr3/j;Lr3/l;JLr3/s;Lg3/i0;Lr3/h;Lr3/f;Lr3/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lg2/g;", "drawStyle", "Lr3/u;", "textMotion", "(JJLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lg2/g;IIJLr3/s;Lg3/i0;Lr3/h;IILr3/u;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "P", "()Lg3/j2;", "O", "()Lg3/c0;", "other", "K", "(Lg3/z2;)Lg3/z2;", "L", "(JJLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lg2/g;IIJLr3/s;Lr3/h;IILg3/i0;Lr3/u;)Lg3/z2;", "J", "(Lg3/j2;)Lg3/z2;", "I", "(Lg3/c0;)Lg3/z2;", "N", "b", "(JJLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lg2/g;IIJLr3/s;Lg3/i0;Lr3/h;IILr3/u;)Lg3/z2;", "", "equals", "(Ljava/lang/Object;)Z", "H", "(Lg3/z2;)Z", "G", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Lg3/j2;", "y", "Lg3/c0;", "v", "c", "Lg3/i0;", "w", "()Lg3/i0;", "Landroidx/compose/ui/graphics/a0;", "g", "()Landroidx/compose/ui/graphics/a0;", "brush", "h", "()J", "", "d", "()F", "alpha", "l", "o", "()Lk3/d0;", "m", "()Lk3/y;", "n", "()Lk3/z;", "j", "()Lk3/l;", "k", "q", "f", "()Lr3/a;", "D", "()Lr3/q;", "u", "()Ln3/e;", "e", "B", "()Lr3/k;", "x", "()Landroidx/compose/ui/graphics/v1;", "i", "()Lg2/g;", "A", "z", "()Lr3/j;", "getTextAlign-buA522U$annotations", "()V", "deprecated_boxing_textAlign", "C", "s", "E", "()Lr3/s;", "t", "()Lr3/h;", "p", "r", "F", "()Lr3/u;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextStyle {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final TextStyle f15865e = new TextStyle(0, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777215, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle spanStyle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ParagraphStyle paragraphStyle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final PlatformTextStyle platformStyle;

    /* JADX INFO: renamed from: g3.z2$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lg3/z2$a;", "", "<init>", "()V", "Lg3/z2;", "Default", "Lg3/z2;", "a", "()Lg3/z2;", "getDefault$annotations", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextStyle a() {
            return TextStyle.f15865e;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TextStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow v1Var, g2.g gVar, int i6, int i7, long j10, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i8, int i9, r3.u uVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, fontWeight, yVar, zVar, lVar, str, j8, aVar, textGeometricTransform, localeList, j9, kVar, v1Var, gVar, i6, i7, j10, textIndent, platformTextStyle, lineHeightStyle, i8, i9, uVar);
    }

    public static /* synthetic */ TextStyle c(TextStyle textStyle, long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow v1Var, g2.g gVar, int i6, int i7, long j10, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i8, int i9, r3.u uVar, int i10, Object obj) {
        r3.u uVarK;
        int i11;
        long jG = (i10 & 1) != 0 ? textStyle.spanStyle.g() : j6;
        long jK = (i10 & 2) != 0 ? textStyle.spanStyle.getFontSize() : j7;
        FontWeight fontWeightN = (i10 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : fontWeight;
        k3.y yVarL = (i10 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : yVar;
        k3.z zVarM = (i10 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : zVar;
        k3.l lVarI = (i10 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : lVar;
        String strJ = (i10 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : str;
        long jO = (i10 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : j8;
        r3.a aVarE = (i10 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : aVar;
        TextGeometricTransform textGeometricTransformU = (i10 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : textGeometricTransform;
        LocaleList localeListP = (i10 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : localeList;
        long j11 = jG;
        long jD = (i10 & 2048) != 0 ? textStyle.spanStyle.getBackground() : j9;
        r3.k kVarS = (i10 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : kVar;
        Shadow v1VarR = (i10 & 8192) != 0 ? textStyle.spanStyle.getShadow() : v1Var;
        r3.k kVar2 = kVarS;
        g2.g gVarH = (i10 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : gVar;
        int iH = (i10 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : i6;
        int i12 = (i10 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : i7;
        long jE = (i10 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : j10;
        TextIndent textIndentJ = (i10 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : textIndent;
        PlatformTextStyle platformTextStyle2 = (i10 & 524288) != 0 ? textStyle.platformStyle : platformTextStyle;
        LineHeightStyle lineHeightStyleF = (i10 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : lineHeightStyle;
        int iD = (i10 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : i8;
        int iC = (i10 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : i9;
        if ((i10 & 8388608) != 0) {
            i11 = iC;
            uVarK = textStyle.paragraphStyle.getTextMotion();
        } else {
            uVarK = uVar;
            i11 = iC;
        }
        return textStyle.b(j11, jK, fontWeightN, yVarL, zVarM, lVarI, strJ, jO, aVarE, textGeometricTransformU, localeListP, jD, kVar2, v1VarR, gVarH, iH, i12, jE, textIndentJ, platformTextStyle2, lineHeightStyleF, iD, i11, uVarK);
    }

    public final int A() {
        return this.paragraphStyle.getTextAlign();
    }

    public final r3.k B() {
        return this.spanStyle.getTextDecoration();
    }

    public final int C() {
        return this.paragraphStyle.getTextDirection();
    }

    public final TextGeometricTransform D() {
        return this.spanStyle.getTextGeometricTransform();
    }

    public final TextIndent E() {
        return this.paragraphStyle.getTextIndent();
    }

    public final r3.u F() {
        return this.paragraphStyle.getTextMotion();
    }

    public final boolean G(TextStyle other) {
        return this == other || this.spanStyle.w(other.spanStyle);
    }

    public final boolean H(TextStyle other) {
        if (this != other) {
            return Intrinsics.areEqual(this.paragraphStyle, other.paragraphStyle) && this.spanStyle.v(other.spanStyle);
        }
        return true;
    }

    public final TextStyle I(ParagraphStyle other) {
        return new TextStyle(getSpanStyle(), getParagraphStyle().l(other));
    }

    public final TextStyle J(SpanStyle other) {
        return new TextStyle(getSpanStyle().x(other), getParagraphStyle());
    }

    public final TextStyle K(TextStyle other) {
        return (other == null || Intrinsics.areEqual(other, f15865e)) ? this : new TextStyle(getSpanStyle().x(other.getSpanStyle()), getParagraphStyle().l(other.getParagraphStyle()));
    }

    public final TextStyle L(long color, long fontSize, FontWeight fontWeight, k3.y fontStyle, k3.z fontSynthesis, k3.l fontFamily, String fontFeatureSettings, long letterSpacing, r3.a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, r3.k textDecoration, Shadow shadow, g2.g drawStyle, int textAlign, int textDirection, long lineHeight, TextIndent textIndent, LineHeightStyle lineHeightStyle, int lineBreak, int hyphens, PlatformTextStyle platformStyle, r3.u textMotion) {
        SpanStyle j2VarB = l2.b(this.spanStyle, color, null, Float.NaN, fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle != null ? platformStyle.getSpanStyle() : null, drawStyle);
        ParagraphStyle c0VarA = d0.a(this.paragraphStyle, textAlign, textDirection, lineHeight, textIndent, platformStyle != null ? platformStyle.getParagraphSyle() : null, lineHeightStyle, lineBreak, hyphens, textMotion);
        return (this.spanStyle == j2VarB && this.paragraphStyle == c0VarA) ? this : new TextStyle(j2VarB, c0VarA);
    }

    public final TextStyle N(SpanStyle other) {
        return J(other);
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final ParagraphStyle getParagraphStyle() {
        return this.paragraphStyle;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final SpanStyle getSpanStyle() {
        return this.spanStyle;
    }

    public final TextStyle b(long color, long fontSize, FontWeight fontWeight, k3.y fontStyle, k3.z fontSynthesis, k3.l fontFamily, String fontFeatureSettings, long letterSpacing, r3.a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, r3.k textDecoration, Shadow shadow, g2.g drawStyle, int textAlign, int textDirection, long lineHeight, TextIndent textIndent, PlatformTextStyle platformStyle, LineHeightStyle lineHeightStyle, int lineBreak, int hyphens, r3.u textMotion) {
        return new TextStyle(new SpanStyle(androidx.compose.ui.graphics.i0.r(color, this.spanStyle.g()) ? this.spanStyle.getTextForegroundStyle() : r3.p.INSTANCE.b(color), fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle != null ? platformStyle.getSpanStyle() : null, drawStyle, (DefaultConstructorMarker) null), new ParagraphStyle(textAlign, textDirection, lineHeight, textIndent, platformStyle != null ? platformStyle.getParagraphSyle() : null, lineHeightStyle, lineBreak, hyphens, textMotion, null), platformStyle);
    }

    public final float d() {
        return this.spanStyle.c();
    }

    public final long e() {
        return this.spanStyle.getBackground();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) other;
        return Intrinsics.areEqual(this.spanStyle, textStyle.spanStyle) && Intrinsics.areEqual(this.paragraphStyle, textStyle.paragraphStyle) && Intrinsics.areEqual(this.platformStyle, textStyle.platformStyle);
    }

    public final r3.a f() {
        return this.spanStyle.getBaselineShift();
    }

    public final androidx.compose.ui.graphics.a0 g() {
        return this.spanStyle.f();
    }

    public final long h() {
        return this.spanStyle.g();
    }

    public int hashCode() {
        int iHashCode = ((this.spanStyle.hashCode() * 31) + this.paragraphStyle.hashCode()) * 31;
        PlatformTextStyle platformTextStyle = this.platformStyle;
        return iHashCode + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
    }

    public final g2.g i() {
        return this.spanStyle.getDrawStyle();
    }

    public final k3.l j() {
        return this.spanStyle.getFontFamily();
    }

    public final String k() {
        return this.spanStyle.getFontFeatureSettings();
    }

    public final long l() {
        return this.spanStyle.getFontSize();
    }

    public final k3.y m() {
        return this.spanStyle.getFontStyle();
    }

    public final k3.z n() {
        return this.spanStyle.getFontSynthesis();
    }

    public final FontWeight o() {
        return this.spanStyle.getFontWeight();
    }

    public final int p() {
        return this.paragraphStyle.getHyphens();
    }

    public final long q() {
        return this.spanStyle.getLetterSpacing();
    }

    public final int r() {
        return this.paragraphStyle.getLineBreak();
    }

    public final long s() {
        return this.paragraphStyle.getLineHeight();
    }

    public final LineHeightStyle t() {
        return this.paragraphStyle.getLineHeightStyle();
    }

    public String toString() {
        return "TextStyle(color=" + ((Object) androidx.compose.ui.graphics.i0.y(h())) + ", brush=" + g() + ", alpha=" + d() + ", fontSize=" + ((Object) u3.v.k(l())) + ", fontWeight=" + o() + ", fontStyle=" + m() + ", fontSynthesis=" + n() + ", fontFamily=" + j() + ", fontFeatureSettings=" + k() + ", letterSpacing=" + ((Object) u3.v.k(q())) + ", baselineShift=" + f() + ", textGeometricTransform=" + D() + ", localeList=" + u() + ", background=" + ((Object) androidx.compose.ui.graphics.i0.y(e())) + ", textDecoration=" + B() + ", shadow=" + x() + ", drawStyle=" + i() + ", textAlign=" + ((Object) r3.j.m(A())) + ", textDirection=" + ((Object) r3.l.l(C())) + ", lineHeight=" + ((Object) u3.v.k(s())) + ", textIndent=" + E() + ", platformStyle=" + this.platformStyle + ", lineHeightStyle=" + t() + ", lineBreak=" + ((Object) r3.f.k(r())) + ", hyphens=" + ((Object) r3.e.i(p())) + ", textMotion=" + F() + ')';
    }

    public final LocaleList u() {
        return this.spanStyle.getLocaleList();
    }

    public final ParagraphStyle v() {
        return this.paragraphStyle;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final PlatformTextStyle getPlatformStyle() {
        return this.platformStyle;
    }

    public final Shadow x() {
        return this.spanStyle.getShadow();
    }

    public final SpanStyle y() {
        return this.spanStyle;
    }

    @JvmName(name = "getTextAlign-buA522U")
    public final r3.j z() {
        return r3.j.h(A());
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like TextMotion are deprecated. Please use the new stable constructor.")
    public /* synthetic */ TextStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow v1Var, r3.j jVar, r3.l lVar2, long j10, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, r3.f fVar, r3.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, fontWeight, yVar, zVar, lVar, str, j8, aVar, textGeometricTransform, localeList, j9, kVar, v1Var, jVar, lVar2, j10, textIndent, platformTextStyle, lineHeightStyle, fVar, eVar);
    }

    public TextStyle(SpanStyle j2Var, ParagraphStyle c0Var, PlatformTextStyle platformTextStyle) {
        this.spanStyle = j2Var;
        this.paragraphStyle = c0Var;
        this.platformStyle = platformTextStyle;
    }

    public TextStyle(SpanStyle j2Var, ParagraphStyle c0Var) {
        this(j2Var, c0Var, a3.b(j2Var.getPlatformStyle(), c0Var.getPlatformStyle()));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow v1Var, r3.j jVar, r3.l lVar2, long j10, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, r3.f fVar, r3.e eVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        long jI = (i6 & 1) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.i() : j6;
        long jA = (i6 & 2) != 0 ? u3.v.INSTANCE.a() : j7;
        FontWeight fontWeight2 = (i6 & 4) != 0 ? null : fontWeight;
        k3.y yVar2 = (i6 & 8) != 0 ? null : yVar;
        k3.z zVar2 = (i6 & 16) != 0 ? null : zVar;
        k3.l lVar3 = (i6 & 32) != 0 ? null : lVar;
        String str2 = (i6 & 64) != 0 ? null : str;
        long jA2 = (i6 & 128) != 0 ? u3.v.INSTANCE.a() : j8;
        r3.a aVar2 = (i6 & 256) != 0 ? null : aVar;
        TextGeometricTransform textGeometricTransform2 = (i6 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i6 & 1024) != 0 ? null : localeList;
        long jI2 = (i6 & 2048) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.i() : j9;
        r3.k kVar2 = (i6 & 4096) != 0 ? null : kVar;
        long j11 = jI;
        Shadow v1Var2 = (i6 & 8192) != 0 ? null : v1Var;
        r3.j jVar2 = (i6 & 16384) != 0 ? null : jVar;
        r3.l lVar4 = (i6 & 32768) != 0 ? null : lVar2;
        long jA3 = (i6 & 65536) != 0 ? u3.v.INSTANCE.a() : j10;
        TextIndent textIndent2 = (i6 & 131072) != 0 ? null : textIndent;
        PlatformTextStyle platformTextStyle2 = (i6 & 262144) != 0 ? null : platformTextStyle;
        LineHeightStyle lineHeightStyle2 = (i6 & 524288) != 0 ? null : lineHeightStyle;
        r3.f fVar2 = (i6 & 1048576) != 0 ? null : fVar;
        long j12 = jA;
        FontWeight fontWeight3 = fontWeight2;
        r3.k kVar3 = kVar2;
        k3.y yVar3 = yVar2;
        k3.z zVar3 = zVar2;
        k3.l lVar5 = lVar3;
        String str3 = str2;
        long j13 = jA2;
        r3.a aVar3 = aVar2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j14 = jI2;
        this(j11, j12, fontWeight3, yVar3, zVar3, lVar5, str3, j13, aVar3, textGeometricTransform3, localeList3, j14, kVar3, v1Var2, jVar2, lVar4, jA3, textIndent2, platformTextStyle2, lineHeightStyle2, fVar2, (i6 & 2097152) != 0 ? null : eVar, null);
    }

    private TextStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow v1Var, r3.j jVar, r3.l lVar2, long j10, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, r3.f fVar, r3.e eVar) {
        SpanStyle j2Var = new SpanStyle(j6, j7, fontWeight, yVar, zVar, lVar, str, j8, aVar, textGeometricTransform, localeList, j9, kVar, v1Var, platformTextStyle != null ? platformTextStyle.getSpanStyle() : null, null, 32768, null);
        int value = jVar != null ? jVar.getValue() : r3.j.INSTANCE.g();
        int value2 = lVar2 != null ? lVar2.getValue() : r3.l.INSTANCE.f();
        PlatformParagraphStyle paragraphSyle = platformTextStyle != null ? platformTextStyle.getParagraphSyle() : null;
        this(j2Var, new ParagraphStyle(value, value2, j10, textIndent, paragraphSyle, lineHeightStyle, fVar != null ? fVar.getMask() : r3.f.INSTANCE.b(), eVar != null ? eVar.getValue() : r3.e.INSTANCE.c(), null, 256, null), platformTextStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow v1Var, g2.g gVar, int i6, int i7, long j10, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i8, int i9, r3.u uVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jI = (i10 & 1) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.i() : j6;
        long jA = (i10 & 2) != 0 ? u3.v.INSTANCE.a() : j7;
        FontWeight fontWeight2 = (i10 & 4) != 0 ? null : fontWeight;
        k3.y yVar2 = (i10 & 8) != 0 ? null : yVar;
        k3.z zVar2 = (i10 & 16) != 0 ? null : zVar;
        k3.l lVar2 = (i10 & 32) != 0 ? null : lVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        long jA2 = (i10 & 128) != 0 ? u3.v.INSTANCE.a() : j8;
        r3.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        TextGeometricTransform textGeometricTransform2 = (i10 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i10 & 1024) != 0 ? null : localeList;
        long jI2 = (i10 & 2048) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.i() : j9;
        r3.k kVar2 = (i10 & 4096) != 0 ? null : kVar;
        long j11 = jI;
        Shadow v1Var2 = (i10 & 8192) != 0 ? null : v1Var;
        g2.g gVar2 = (i10 & 16384) != 0 ? null : gVar;
        int iG = (i10 & 32768) != 0 ? r3.j.INSTANCE.g() : i6;
        int iF = (i10 & 65536) != 0 ? r3.l.INSTANCE.f() : i7;
        long jA3 = (i10 & 131072) != 0 ? u3.v.INSTANCE.a() : j10;
        TextIndent textIndent2 = (i10 & 262144) != 0 ? null : textIndent;
        PlatformTextStyle platformTextStyle2 = (i10 & 524288) != 0 ? null : platformTextStyle;
        LineHeightStyle lineHeightStyle2 = (i10 & 1048576) != 0 ? null : lineHeightStyle;
        int iB = (i10 & 2097152) != 0 ? r3.f.INSTANCE.b() : i8;
        int iC = (i10 & 4194304) != 0 ? r3.e.INSTANCE.c() : i9;
        long j12 = jA;
        FontWeight fontWeight3 = fontWeight2;
        r3.k kVar3 = kVar2;
        k3.y yVar3 = yVar2;
        k3.z zVar3 = zVar2;
        k3.l lVar3 = lVar2;
        String str3 = str2;
        long j13 = jA2;
        r3.a aVar3 = aVar2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j14 = jI2;
        this(j11, j12, fontWeight3, yVar3, zVar3, lVar3, str3, j13, aVar3, textGeometricTransform3, localeList3, j14, kVar3, v1Var2, gVar2, iG, iF, jA3, textIndent2, platformTextStyle2, lineHeightStyle2, iB, iC, (i10 & 8388608) != 0 ? null : uVar, null);
    }

    private TextStyle(long j6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow v1Var, g2.g gVar, int i6, int i7, long j10, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i8, int i9, r3.u uVar) {
        this(new SpanStyle(j6, j7, fontWeight, yVar, zVar, lVar, str, j8, aVar, textGeometricTransform, localeList, j9, kVar, v1Var, platformTextStyle != null ? platformTextStyle.getSpanStyle() : null, gVar, (DefaultConstructorMarker) null), new ParagraphStyle(i6, i7, j10, textIndent, platformTextStyle != null ? platformTextStyle.getParagraphSyle() : null, lineHeightStyle, i8, i9, uVar, null), platformTextStyle);
    }
}
