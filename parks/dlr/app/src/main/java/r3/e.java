package r3;

import android.graphics.Typeface;
import j3.Placeholder;
import j3.SpanStyle;
import j3.TextStyle;
import j3.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.FontWeight;
import n3.a0;
import n3.a1;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\u00020.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010/\u001a\u0004\b$\u00100R\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b)\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010B\u001a\u00020>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b3\u0010AR\u0014\u0010E\u001a\u00020C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010DR\u0014\u0010F\u001a\u00020C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010DR\u0014\u0010H\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010G¨\u0006I"}, d2 = {"Lr3/e;", "Lj3/e0;", "", "text", "Lj3/g3;", "style", "", "Lj3/e$d;", "Lj3/e$a;", "annotations", "Lj3/j0;", "placeholders", "Ln3/m$b;", "fontFamilyResolver", "Lx3/d;", "density", "<init>", "(Ljava/lang/String;Lj3/g3;Ljava/util/List;Ljava/util/List;Ln3/m$b;Lx3/d;)V", "a", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "b", "Lj3/g3;", "h", "()Lj3/g3;", "c", "Ljava/util/List;", "getAnnotations", "()Ljava/util/List;", "d", "getPlaceholders", "e", "Ln3/m$b;", "getFontFamilyResolver", "()Ln3/m$b;", "f", "Lx3/d;", "getDensity", "()Lx3/d;", "Lr3/k;", "g", "Lr3/k;", "j", "()Lr3/k;", "textPaint", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "charSequence", "Lk3/t;", "i", "Lk3/t;", "()Lk3/t;", "layoutIntrinsics", "Lr3/x;", "Lr3/x;", "resolvedTypefaces", "", "k", "Z", "emojiCompatProcessed", "", "l", "I", "()I", "textDirectionHeuristic", "", "()F", "maxIntrinsicWidth", "minIntrinsicWidth", "()Z", "hasStaleResolvedFonts", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidParagraphIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,205:1\n118#2:206\n35#2,5:207\n119#2:212\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphIntrinsics.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphIntrinsics\n*L\n111#1:206\n111#1:207,5\n111#1:212\n*E\n"})
public final class e implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<j3.e.Range<? extends j3.e.a>> annotations;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<j3.e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n3.m.b fontFamilyResolver;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.d density;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k textPaint;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final CharSequence charSequence;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k3.t layoutIntrinsics;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x resolvedTypefaces;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean emojiCompatProcessed;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final int textDirectionHeuristic;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List, java.util.List<? extends j3.e$d<? extends j3.e$a>>, java.util.List<j3.e$d<? extends j3.e$a>>] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List<j3.e$d<? extends j3.e$a>>] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    public e(@NotNull String str, @NotNull TextStyle textStyle, @NotNull List<? extends j3.e.Range<? extends j3.e.a>> list, @NotNull List<j3.e.Range<Placeholder>> list2, @NotNull n3.m.b bVar, @NotNull x3.d dVar) throws NoWhenBranchMatchedException {
        Object obj;
        ?? arrayList;
        this.text = str;
        this.style = textStyle;
        this.annotations = list;
        this.placeholders = list2;
        this.fontFamilyResolver = bVar;
        this.density = dVar;
        k kVar = new k(1, dVar.getDensity());
        this.textPaint = kVar;
        this.emojiCompatProcessed = !f.c(textStyle) ? false : s.f21480a.a().getValue().booleanValue();
        this.textDirectionHeuristic = f.d(textStyle.C(), textStyle.u());
        Function4 function4 = new Function4() { // from class: r3.d
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                return e.e(this.f21449a, (n3.m) obj2, (FontWeight) obj3, (z) obj4, (a0) obj5);
            }
        };
        s3.e.e(kVar, textStyle.F());
        SpanStyle spanStyle = textStyle.getSpanStyle();
        int size = ((Collection) list).size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i6);
            if (((j3.e.Range) obj).g() instanceof SpanStyle) {
                break;
            } else {
                i6++;
            }
        }
        SpanStyle spanStyleA = s3.e.a(kVar, spanStyle, function4, dVar, obj != null);
        if (spanStyleA != null) {
            int size2 = this.annotations.size() + 1;
            arrayList = new ArrayList(size2);
            int i7 = 0;
            while (i7 < size2) {
                arrayList.add(i7 == 0 ? new j3.e.Range<>(spanStyleA, 0, this.text.length()) : this.annotations.get(i7 - 1));
                i7++;
            }
        } else {
            arrayList = this.annotations;
        }
        CharSequence charSequenceA = c.a(this.text, this.textPaint.getTextSize(), this.style, arrayList, this.placeholders, this.density, function4, this.emojiCompatProcessed);
        this.charSequence = charSequenceA;
        this.layoutIntrinsics = new k3.t(charSequenceA, this.textPaint, this.textDirectionHeuristic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface e(e eVar, n3.m mVar, FontWeight fontWeight, z zVar, a0 a0Var) {
        v4<Object> v4VarA = eVar.fontFamilyResolver.a(mVar, fontWeight, zVar.getValue(), a0Var.getValue());
        if (v4VarA instanceof a1.b) {
            Object value = ((a1.b) v4VarA).getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) value;
        }
        x xVar = new x(v4VarA, eVar.resolvedTypefaces);
        eVar.resolvedTypefaces = xVar;
        return xVar.a();
    }

    @Override // j3.e0
    public float a() {
        return this.layoutIntrinsics.j();
    }

    @Override // j3.e0
    public float b() {
        return this.layoutIntrinsics.i();
    }

    @Override // j3.e0
    public boolean c() {
        x xVar = this.resolvedTypefaces;
        if (xVar != null ? xVar.b() : false) {
            return true;
        }
        return !this.emojiCompatProcessed && f.c(this.style) && s.f21480a.a().getValue().booleanValue();
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final CharSequence getCharSequence() {
        return this.charSequence;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final k3.t getLayoutIntrinsics() {
        return this.layoutIntrinsics;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getTextDirectionHeuristic() {
        return this.textDirectionHeuristic;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final k getTextPaint() {
        return this.textPaint;
    }
}
