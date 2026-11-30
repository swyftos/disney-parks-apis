package kotlin;

import androidx.core.app.NotificationCompat;
import j3.TextStyle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n3.FontWeight;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.w;

/* JADX INFO: renamed from: c1.qa, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u0095\u0001\b\u0016\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\"R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b)\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b+\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b%\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b4\u0010\"¨\u00065"}, d2 = {"Lc1/qa;", "", "Lj3/g3;", "h1", "h2", "h3", "h4", "h5", "h6", "subtitle1", "subtitle2", "body1", "body2", "button", "caption", "overline", "<init>", "(Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;)V", "Ln3/m;", "defaultFontFamily", "(Ln3/m;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;Lj3/g3;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lj3/g3;", "getH1", "()Lj3/g3;", "b", "getH2", "c", "getH3", "d", "getH4", "e", "getH5", "f", "g", "h", "getSubtitle2", "i", "j", "k", "l", "m", "getOverline", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Typography {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle h1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle h2;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle h3;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle h4;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle h5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle h6;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle subtitle1;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle subtitle2;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle body1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle body2;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle button;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle caption;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TextStyle overline;

    public Typography(@NotNull TextStyle textStyle, @NotNull TextStyle textStyle2, @NotNull TextStyle textStyle3, @NotNull TextStyle textStyle4, @NotNull TextStyle textStyle5, @NotNull TextStyle textStyle6, @NotNull TextStyle textStyle7, @NotNull TextStyle textStyle8, @NotNull TextStyle textStyle9, @NotNull TextStyle textStyle10, @NotNull TextStyle textStyle11, @NotNull TextStyle textStyle12, @NotNull TextStyle textStyle13) {
        this.h1 = textStyle;
        this.h2 = textStyle2;
        this.h3 = textStyle3;
        this.h4 = textStyle4;
        this.h5 = textStyle5;
        this.h6 = textStyle6;
        this.subtitle1 = textStyle7;
        this.subtitle2 = textStyle8;
        this.body1 = textStyle9;
        this.body2 = textStyle10;
        this.button = textStyle11;
        this.caption = textStyle12;
        this.overline = textStyle13;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextStyle getBody1() {
        return this.body1;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextStyle getBody2() {
        return this.body2;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextStyle getButton() {
        return this.button;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextStyle getCaption() {
        return this.caption;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextStyle getH6() {
        return this.h6;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) other;
        return Intrinsics.areEqual(this.h1, typography.h1) && Intrinsics.areEqual(this.h2, typography.h2) && Intrinsics.areEqual(this.h3, typography.h3) && Intrinsics.areEqual(this.h4, typography.h4) && Intrinsics.areEqual(this.h5, typography.h5) && Intrinsics.areEqual(this.h6, typography.h6) && Intrinsics.areEqual(this.subtitle1, typography.subtitle1) && Intrinsics.areEqual(this.subtitle2, typography.subtitle2) && Intrinsics.areEqual(this.body1, typography.body1) && Intrinsics.areEqual(this.body2, typography.body2) && Intrinsics.areEqual(this.button, typography.button) && Intrinsics.areEqual(this.caption, typography.caption) && Intrinsics.areEqual(this.overline, typography.overline);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextStyle getSubtitle1() {
        return this.subtitle1;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.h1.hashCode() * 31) + this.h2.hashCode()) * 31) + this.h3.hashCode()) * 31) + this.h4.hashCode()) * 31) + this.h5.hashCode()) * 31) + this.h6.hashCode()) * 31) + this.subtitle1.hashCode()) * 31) + this.subtitle2.hashCode()) * 31) + this.body1.hashCode()) * 31) + this.body2.hashCode()) * 31) + this.button.hashCode()) * 31) + this.caption.hashCode()) * 31) + this.overline.hashCode();
    }

    @NotNull
    public String toString() {
        return "Typography(h1=" + this.h1 + ", h2=" + this.h2 + ", h3=" + this.h3 + ", h4=" + this.h4 + ", h5=" + this.h5 + ", h6=" + this.h6 + ", subtitle1=" + this.subtitle1 + ", subtitle2=" + this.subtitle2 + ", body1=" + this.body1 + ", body2=" + this.body2 + ", button=" + this.button + ", caption=" + this.caption + ", overline=" + this.overline + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Typography(m mVar, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        TextStyle textStyleC;
        TextStyle textStyleC2;
        TextStyle textStyleC3;
        TextStyle textStyleC4;
        TextStyle textStyleC5;
        TextStyle textStyleC6;
        TextStyle textStyleC7;
        TextStyle textStyleC8;
        TextStyle textStyleC9;
        TextStyle textStyleC10;
        TextStyle textStyleC11;
        TextStyle textStyleC12;
        TextStyle textStyleC13;
        m mVarB = (i6 & 1) != 0 ? m.INSTANCE.b() : mVar;
        if ((i6 & 2) != 0) {
            textStyleC = TextStyle.c(sa.d(), 0L, w.i(96), FontWeight.INSTANCE.d(), null, null, null, null, w.g(-1.5d), null, null, null, 0L, null, null, null, 0, 0, w.i(112), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC = textStyle;
        }
        if ((i6 & 4) != 0) {
            textStyleC2 = TextStyle.c(sa.d(), 0L, w.i(60), FontWeight.INSTANCE.d(), null, null, null, null, w.g(-0.5d), null, null, null, 0L, null, null, null, 0, 0, w.i(72), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC2 = textStyle2;
        }
        if ((i6 & 8) != 0) {
            textStyleC3 = TextStyle.c(sa.d(), 0L, w.i(48), FontWeight.INSTANCE.f(), null, null, null, null, w.i(0), null, null, null, 0L, null, null, null, 0, 0, w.i(56), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC3 = textStyle3;
        }
        if ((i6 & 16) != 0) {
            textStyleC4 = TextStyle.c(sa.d(), 0L, w.i(34), FontWeight.INSTANCE.f(), null, null, null, null, w.g(0.25d), null, null, null, 0L, null, null, null, 0, 0, w.i(36), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC4 = textStyle4;
        }
        if ((i6 & 32) != 0) {
            textStyleC5 = TextStyle.c(sa.d(), 0L, w.i(24), FontWeight.INSTANCE.f(), null, null, null, null, w.i(0), null, null, null, 0L, null, null, null, 0, 0, w.i(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC5 = textStyle5;
        }
        if ((i6 & 64) != 0) {
            textStyleC6 = TextStyle.c(sa.d(), 0L, w.i(20), FontWeight.INSTANCE.e(), null, null, null, null, w.g(0.15d), null, null, null, 0L, null, null, null, 0, 0, w.i(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC6 = textStyle6;
        }
        if ((i6 & 128) != 0) {
            textStyleC7 = TextStyle.c(sa.d(), 0L, w.i(16), FontWeight.INSTANCE.f(), null, null, null, null, w.g(0.15d), null, null, null, 0L, null, null, null, 0, 0, w.i(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC7 = textStyle7;
        }
        if ((i6 & 256) != 0) {
            textStyleC8 = TextStyle.c(sa.d(), 0L, w.i(14), FontWeight.INSTANCE.e(), null, null, null, null, w.g(0.1d), null, null, null, 0L, null, null, null, 0, 0, w.i(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC8 = textStyle8;
        }
        if ((i6 & 512) != 0) {
            textStyleC9 = TextStyle.c(sa.d(), 0L, w.i(16), FontWeight.INSTANCE.f(), null, null, null, null, w.g(0.5d), null, null, null, 0L, null, null, null, 0, 0, w.i(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC9 = textStyle9;
        }
        if ((i6 & 1024) != 0) {
            textStyleC10 = TextStyle.c(sa.d(), 0L, w.i(14), FontWeight.INSTANCE.f(), null, null, null, null, w.g(0.25d), null, null, null, 0L, null, null, null, 0, 0, w.i(20), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC10 = textStyle10;
        }
        if ((i6 & 2048) != 0) {
            textStyleC11 = TextStyle.c(sa.d(), 0L, w.i(14), FontWeight.INSTANCE.e(), null, null, null, null, w.g(1.25d), null, null, null, 0L, null, null, null, 0, 0, w.i(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC11 = textStyle11;
        }
        if ((i6 & NotificationCompat.FLAG_BUBBLE) != 0) {
            textStyleC12 = TextStyle.c(sa.d(), 0L, w.i(12), FontWeight.INSTANCE.f(), null, null, null, null, w.g(0.4d), null, null, null, 0L, null, null, null, 0, 0, w.i(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC12 = textStyle12;
        }
        if ((i6 & 8192) != 0) {
            textStyleC13 = TextStyle.c(sa.d(), 0L, w.i(10), FontWeight.INSTANCE.f(), null, null, null, null, w.g(1.5d), null, null, null, 0L, null, null, null, 0, 0, w.i(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC13 = textStyle13;
        }
        this(mVarB, textStyleC, textStyleC2, textStyleC3, textStyleC4, textStyleC5, textStyleC6, textStyleC7, textStyleC8, textStyleC9, textStyleC10, textStyleC11, textStyleC12, textStyleC13);
    }

    public Typography(@NotNull m mVar, @NotNull TextStyle textStyle, @NotNull TextStyle textStyle2, @NotNull TextStyle textStyle3, @NotNull TextStyle textStyle4, @NotNull TextStyle textStyle5, @NotNull TextStyle textStyle6, @NotNull TextStyle textStyle7, @NotNull TextStyle textStyle8, @NotNull TextStyle textStyle9, @NotNull TextStyle textStyle10, @NotNull TextStyle textStyle11, @NotNull TextStyle textStyle12, @NotNull TextStyle textStyle13) {
        this(sa.f(textStyle, mVar), sa.f(textStyle2, mVar), sa.f(textStyle3, mVar), sa.f(textStyle4, mVar), sa.f(textStyle5, mVar), sa.f(textStyle6, mVar), sa.f(textStyle7, mVar), sa.f(textStyle8, mVar), sa.f(textStyle9, mVar), sa.f(textStyle10, mVar), sa.f(textStyle11, mVar), sa.f(textStyle12, mVar), sa.f(textStyle13, mVar));
    }
}
