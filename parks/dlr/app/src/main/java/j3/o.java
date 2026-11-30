package j3;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.FontWeight;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001(\u001a1\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0010\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a?\u0010\u0017\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010\"\u001a\u00020\u001e*\u00020!H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b&\u0010'\"\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010)¨\u0006+"}, d2 = {"Lj3/e$c;", "", "htmlString", "Lj3/c3;", "linkStyles", "Lj3/q;", "linkInteractionListener", "Lj3/e;", "c", "(Lj3/e$c;Ljava/lang/String;Lj3/c3;Lj3/q;)Lj3/e;", "Landroid/text/Spanned;", "f", "(Landroid/text/Spanned;Lj3/c3;Lj3/q;)Lj3/e;", "Lj3/e$b;", "spanned", "", "b", "(Lj3/e$b;Landroid/text/Spanned;Lj3/c3;Lj3/q;)V", "", "span", "", "start", "end", "a", "(Lj3/e$b;Ljava/lang/Object;IILj3/c3;Lj3/q;)V", "Landroid/text/style/AlignmentSpan;", "Lj3/h0;", "g", "(Landroid/text/style/AlignmentSpan;)Lj3/h0;", "Landroid/text/style/StyleSpan;", "Lj3/p2;", "h", "(Landroid/text/style/StyleSpan;)Lj3/p2;", "Landroid/text/style/TypefaceSpan;", "i", "(Landroid/text/style/TypefaceSpan;)Lj3/p2;", "familyName", "Ln3/m;", "e", "(Ljava/lang/String;)Ln3/m;", "j3/o$a", "Lj3/o$a;", "TagHandler", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHtml.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/Html_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n*L\n1#1,378:1\n1#2:379\n13409#3,2:380\n173#4,2:382\n*S KotlinDebug\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/Html_androidKt\n*L\n115#1:380,2\n145#1:382,2\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final a f17032a = new a();

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"j3/o$a", "Landroid/text/Html$TagHandler;", "", "opening", "", "tag", "Landroid/text/Editable;", "output", "Lorg/xml/sax/XMLReader;", "xmlReader", "", "handleTag", "(ZLjava/lang/String;Landroid/text/Editable;Lorg/xml/sax/XMLReader;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Html.TagHandler {
        a() {
        }

        @Override // android.text.Html.TagHandler
        public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
            if (xmlReader == null || output == null || !opening || !Intrinsics.areEqual(tag, "ContentHandlerReplacementTag")) {
                return;
            }
            xmlReader.setContentHandler(new h(xmlReader.getContentHandler(), output));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17033a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17033a = iArr;
        }
    }

    private static final void a(e.b bVar, Object obj, int i6, int i7, c3 c3Var, q qVar) {
        String url;
        if (obj instanceof AbsoluteSizeSpan) {
            return;
        }
        if (obj instanceof AlignmentSpan) {
            bVar.e(g((AlignmentSpan) obj), i6, i7);
            return;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            bVar.d(iVar.getKey(), iVar.getValue(), i6, i7);
            return;
        }
        if (obj instanceof BackgroundColorSpan) {
            bVar.f(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, androidx.compose.ui.graphics.k0.b(((BackgroundColorSpan) obj).getBackgroundColor()), null, null, null, null, 63487, null), i6, i7);
            return;
        }
        if (obj instanceof BulletSpanWithLevel) {
            long jB = Bullet.INSTANCE.b();
            BulletSpanWithLevel bulletSpanWithLevel = (BulletSpanWithLevel) obj;
            int indentationLevel = bulletSpanWithLevel.getIndentationLevel();
            x3.w.b(jB);
            bVar.a(bulletSpanWithLevel.getBullet(), x3.w.k(x3.v.f(jB), x3.v.h(jB) * indentationLevel), i6, i7);
            return;
        }
        if (obj instanceof ForegroundColorSpan) {
            bVar.f(new SpanStyle(androidx.compose.ui.graphics.k0.b(((ForegroundColorSpan) obj).getForegroundColor()), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null), i6, i7);
            return;
        }
        if (obj instanceof RelativeSizeSpan) {
            bVar.f(new SpanStyle(0L, x3.w.e(((RelativeSizeSpan) obj).getSizeChange()), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65533, null), i6, i7);
            return;
        }
        if (obj instanceof StrikethroughSpan) {
            bVar.f(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, u3.k.INSTANCE.b(), null, null, null, 61439, null), i6, i7);
            return;
        }
        if (obj instanceof StyleSpan) {
            SpanStyle spanStyleH = h((StyleSpan) obj);
            if (spanStyleH != null) {
                bVar.f(spanStyleH, i6, i7);
                return;
            }
            return;
        }
        if (obj instanceof SubscriptSpan) {
            bVar.f(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, u3.a.d(u3.a.INSTANCE.b()), null, null, 0L, null, null, null, null, 65279, null), i6, i7);
            return;
        }
        if (obj instanceof SuperscriptSpan) {
            bVar.f(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, u3.a.d(u3.a.INSTANCE.c()), null, null, 0L, null, null, null, null, 65279, null), i6, i7);
            return;
        }
        if (obj instanceof TypefaceSpan) {
            bVar.f(i((TypefaceSpan) obj), i6, i7);
            return;
        }
        if (obj instanceof UnderlineSpan) {
            bVar.f(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, u3.k.INSTANCE.d(), null, null, null, 61439, null), i6, i7);
        } else {
            if (!(obj instanceof URLSpan) || (url = ((URLSpan) obj).getURL()) == null) {
                return;
            }
            bVar.c(new p.b(url, c3Var, qVar), i6, i7);
        }
    }

    private static final void b(e.b bVar, Spanned spanned, c3 c3Var, q qVar) {
        for (Object obj : spanned.getSpans(0, bVar.p(), Object.class)) {
            long jB = f3.b(spanned.getSpanStart(obj), spanned.getSpanEnd(obj));
            a(bVar, obj, e3.n(jB), e3.i(jB), c3Var, qVar);
        }
    }

    @NotNull
    public static final e c(@NotNull e.Companion companion, @NotNull String str, @Nullable c3 c3Var, @Nullable q qVar) {
        return f(v4.b.b("<ContentHandlerReplacementTag />" + str, 63, null, f17032a), c3Var, qVar);
    }

    public static /* synthetic */ e d(e.Companion companion, String str, c3 c3Var, q qVar, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            c3Var = null;
        }
        if ((i6 & 4) != 0) {
            qVar = null;
        }
        return c(companion, str, c3Var, qVar);
    }

    private static final n3.m e(String str) {
        if (str != null && str.length() != 0) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typeface = Typeface.DEFAULT;
            if (Intrinsics.areEqual(typefaceCreate, typeface) || Intrinsics.areEqual(typefaceCreate, Typeface.create(typeface, 0))) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null) {
                return n3.g.a(typefaceCreate);
            }
        }
        return null;
    }

    @NotNull
    public static final e f(@NotNull Spanned spanned, @Nullable c3 c3Var, @Nullable q qVar) {
        e.b bVarAppend = new e.b(spanned.length()).append(spanned);
        b(bVarAppend, spanned, c3Var, qVar);
        return bVarAppend.x();
    }

    private static final ParagraphStyle g(AlignmentSpan alignmentSpan) {
        int iF;
        Layout.Alignment alignment = alignmentSpan.getAlignment();
        int i6 = alignment == null ? -1 : b.f17033a[alignment.ordinal()];
        if (i6 == 1) {
            iF = u3.j.INSTANCE.f();
        } else if (i6 != 2) {
            iF = i6 != 3 ? u3.j.INSTANCE.g() : u3.j.INSTANCE.b();
        } else {
            iF = u3.j.INSTANCE.a();
        }
        return new ParagraphStyle(iF, 0, 0L, null, null, null, 0, 0, null, 510, null);
    }

    private static final SpanStyle h(StyleSpan styleSpan) {
        int style = styleSpan.getStyle();
        if (style == 1) {
            return new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null);
        }
        if (style == 2) {
            return new SpanStyle(0L, 0L, null, n3.z.c(n3.z.INSTANCE.a()), null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65527, null);
        }
        if (style != 3) {
            return null;
        }
        return new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), n3.z.c(n3.z.INSTANCE.a()), null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65523, null);
    }

    private static final SpanStyle i(TypefaceSpan typefaceSpan) {
        n3.m mVarE;
        String family = typefaceSpan.getFamily();
        n3.m.Companion companion = n3.m.INSTANCE;
        if (Intrinsics.areEqual(family, companion.a().getName())) {
            mVarE = companion.a();
        } else if (Intrinsics.areEqual(family, companion.c().getName())) {
            mVarE = companion.c();
        } else if (Intrinsics.areEqual(family, companion.d().getName())) {
            mVarE = companion.d();
        } else {
            mVarE = Intrinsics.areEqual(family, companion.e().getName()) ? companion.e() : e(typefaceSpan.getFamily());
        }
        return new SpanStyle(0L, 0L, null, null, null, mVarE, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null);
    }
}
