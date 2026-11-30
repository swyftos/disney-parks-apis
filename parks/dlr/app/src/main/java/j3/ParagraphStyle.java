package j3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.LineHeightStyle;
import u3.TextIndent;

/* JADX INFO: renamed from: j3.h0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018Jo\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b&\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u00101\u001a\u0004\b2\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b-\u0010!R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b)\u0010!R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b(\u00107\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lj3/h0;", "Lj3/e$a;", "Lu3/j;", "textAlign", "Lu3/l;", "textDirection", "Lx3/v;", "lineHeight", "Lu3/s;", "textIndent", "Lj3/l0;", "platformStyle", "Lu3/h;", "lineHeightStyle", "Lu3/f;", "lineBreak", "Lu3/e;", "hyphens", "Lu3/u;", "textMotion", "<init>", "(IIJLu3/s;Lj3/l0;Lu3/h;IILu3/u;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "l", "(Lj3/h0;)Lj3/h0;", "a", "(IIJLu3/s;Lj3/l0;Lu3/h;IILu3/u;)Lj3/h0;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "h", "b", "i", "c", "J", "e", "()J", "d", "Lu3/s;", "j", "()Lu3/s;", "Lj3/l0;", "g", "()Lj3/l0;", "f", "Lu3/h;", "()Lu3/h;", "Lu3/u;", "k", "()Lu3/u;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParagraphStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyle\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,531:1\n81#2,4:532\n*S KotlinDebug\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyle\n*L\n208#1:532,4\n*E\n"})
public final class ParagraphStyle implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int textAlign;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int textDirection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long lineHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final TextIndent textIndent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final PlatformParagraphStyle platformStyle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final LineHeightStyle lineHeightStyle;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final int lineBreak;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final int hyphens;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final u3.u textMotion;

    public /* synthetic */ ParagraphStyle(int i6, int i7, long j6, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i8, int i9, u3.u uVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, i7, j6, textIndent, platformParagraphStyle, lineHeightStyle, i8, i9, uVar);
    }

    public static /* synthetic */ ParagraphStyle b(ParagraphStyle paragraphStyle, int i6, int i7, long j6, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i8, int i9, u3.u uVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = paragraphStyle.textAlign;
        }
        if ((i10 & 2) != 0) {
            i7 = paragraphStyle.textDirection;
        }
        if ((i10 & 4) != 0) {
            j6 = paragraphStyle.lineHeight;
        }
        if ((i10 & 8) != 0) {
            textIndent = paragraphStyle.textIndent;
        }
        if ((i10 & 16) != 0) {
            platformParagraphStyle = paragraphStyle.platformStyle;
        }
        if ((i10 & 32) != 0) {
            lineHeightStyle = paragraphStyle.lineHeightStyle;
        }
        if ((i10 & 64) != 0) {
            i8 = paragraphStyle.lineBreak;
        }
        if ((i10 & 128) != 0) {
            i9 = paragraphStyle.hyphens;
        }
        if ((i10 & 256) != 0) {
            uVar = paragraphStyle.textMotion;
        }
        int i11 = i9;
        u3.u uVar2 = uVar;
        long j7 = j6;
        return paragraphStyle.a(i6, i7, j7, textIndent, platformParagraphStyle, lineHeightStyle, i8, i11, uVar2);
    }

    @NotNull
    public final ParagraphStyle a(int textAlign, int textDirection, long lineHeight, @Nullable TextIndent textIndent, @Nullable PlatformParagraphStyle platformStyle, @Nullable LineHeightStyle lineHeightStyle, int lineBreak, int hyphens, @Nullable u3.u textMotion) {
        return new ParagraphStyle(textAlign, textDirection, lineHeight, textIndent, platformStyle, lineHeightStyle, lineBreak, hyphens, textMotion, null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getHyphens() {
        return this.hyphens;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getLineBreak() {
        return this.lineBreak;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLineHeight() {
        return this.lineHeight;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParagraphStyle)) {
            return false;
        }
        ParagraphStyle paragraphStyle = (ParagraphStyle) other;
        return u3.j.k(this.textAlign, paragraphStyle.textAlign) && u3.l.j(this.textDirection, paragraphStyle.textDirection) && x3.v.e(this.lineHeight, paragraphStyle.lineHeight) && Intrinsics.areEqual(this.textIndent, paragraphStyle.textIndent) && Intrinsics.areEqual(this.platformStyle, paragraphStyle.platformStyle) && Intrinsics.areEqual(this.lineHeightStyle, paragraphStyle.lineHeightStyle) && u3.f.f(this.lineBreak, paragraphStyle.lineBreak) && u3.e.g(this.hyphens, paragraphStyle.hyphens) && Intrinsics.areEqual(this.textMotion, paragraphStyle.textMotion);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final LineHeightStyle getLineHeightStyle() {
        return this.lineHeightStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final PlatformParagraphStyle getPlatformStyle() {
        return this.platformStyle;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getTextAlign() {
        return this.textAlign;
    }

    public int hashCode() {
        int iL = ((((u3.j.l(this.textAlign) * 31) + u3.l.k(this.textDirection)) * 31) + x3.v.i(this.lineHeight)) * 31;
        TextIndent textIndent = this.textIndent;
        int iHashCode = (iL + (textIndent != null ? textIndent.hashCode() : 0)) * 31;
        PlatformParagraphStyle platformParagraphStyle = this.platformStyle;
        int iHashCode2 = (iHashCode + (platformParagraphStyle != null ? platformParagraphStyle.hashCode() : 0)) * 31;
        LineHeightStyle lineHeightStyle = this.lineHeightStyle;
        int iHashCode3 = (((((iHashCode2 + (lineHeightStyle != null ? lineHeightStyle.hashCode() : 0)) * 31) + u3.f.j(this.lineBreak)) * 31) + u3.e.h(this.hyphens)) * 31;
        u3.u uVar = this.textMotion;
        return iHashCode3 + (uVar != null ? uVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getTextDirection() {
        return this.textDirection;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextIndent getTextIndent() {
        return this.textIndent;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final u3.u getTextMotion() {
        return this.textMotion;
    }

    @NotNull
    public final ParagraphStyle l(@Nullable ParagraphStyle other) {
        return other == null ? this : i0.a(this, other.textAlign, other.textDirection, other.lineHeight, other.textIndent, other.platformStyle, other.lineHeightStyle, other.lineBreak, other.hyphens, other.textMotion);
    }

    @NotNull
    public String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) u3.j.m(this.textAlign)) + ", textDirection=" + ((Object) u3.l.l(this.textDirection)) + ", lineHeight=" + ((Object) x3.v.k(this.lineHeight)) + ", textIndent=" + this.textIndent + ", platformStyle=" + this.platformStyle + ", lineHeightStyle=" + this.lineHeightStyle + ", lineBreak=" + ((Object) u3.f.k(this.lineBreak)) + ", hyphens=" + ((Object) u3.e.i(this.hyphens)) + ", textMotion=" + this.textMotion + ')';
    }

    private ParagraphStyle(int i6, int i7, long j6, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i8, int i9, u3.u uVar) {
        this.textAlign = i6;
        this.textDirection = i7;
        this.lineHeight = j6;
        this.textIndent = textIndent;
        this.platformStyle = platformParagraphStyle;
        this.lineHeightStyle = lineHeightStyle;
        this.lineBreak = i8;
        this.hyphens = i9;
        this.textMotion = uVar;
        if (x3.v.e(j6, x3.v.INSTANCE.a())) {
            return;
        }
        if (x3.v.h(j6) >= 0.0f) {
            return;
        }
        p3.a.c("lineHeight can't be negative (" + x3.v.h(j6) + ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ParagraphStyle(int i6, int i7, long j6, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i8, int i9, u3.u uVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        int iG = (i10 & 1) != 0 ? u3.j.INSTANCE.g() : i6;
        int iF = (i10 & 2) != 0 ? u3.l.INSTANCE.f() : i7;
        long jA = (i10 & 4) != 0 ? x3.v.INSTANCE.a() : j6;
        TextIndent textIndent2 = (i10 & 8) != 0 ? null : textIndent;
        PlatformParagraphStyle platformParagraphStyle2 = (i10 & 16) != 0 ? null : platformParagraphStyle;
        LineHeightStyle lineHeightStyle2 = (i10 & 32) != 0 ? null : lineHeightStyle;
        int iB = (i10 & 64) != 0 ? u3.f.INSTANCE.b() : i8;
        int iC = (i10 & 128) != 0 ? u3.e.INSTANCE.c() : i9;
        this(iG, iF, jA, textIndent2, platformParagraphStyle2, lineHeightStyle2, iB, iC, (i10 & 256) == 0 ? uVar : null, null);
    }
}
