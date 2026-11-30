package kotlin;

import com.baidu.location.LocationConst;
import g3.TextStyle;
import k3.FontWeight;
import k3.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import u3.w;

/* JADX INFO: renamed from: b1.z5, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u0095\u0001\b\u0016\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\"R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010 \u001a\u0004\b%\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b4\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010 \u001a\u0004\b6\u0010\"¨\u00067"}, d2 = {"Lb1/z5;", "", "Lg3/z2;", "h1", "h2", "h3", "h4", "h5", "h6", "subtitle1", "subtitle2", "body1", "body2", "button", "caption", "overline", "<init>", "(Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;)V", "Lk3/l;", "defaultFontFamily", "(Lk3/l;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;Lg3/z2;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lg3/z2;", "getH1", "()Lg3/z2;", "b", "getH2", "c", "getH3", "d", "getH4", "e", "getH5", "f", "getH6", "g", "h", "getSubtitle2", "i", "j", "k", "l", "getCaption", "m", "getOverline", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Typography {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h2;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h3;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h4;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h6;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle subtitle1;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle subtitle2;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle body1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle body2;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle button;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle caption;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle overline;

    public Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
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

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextStyle getBody1() {
        return this.body1;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextStyle getBody2() {
        return this.body2;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextStyle getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextStyle getSubtitle1() {
        return this.subtitle1;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) other;
        return Intrinsics.areEqual(this.h1, typography.h1) && Intrinsics.areEqual(this.h2, typography.h2) && Intrinsics.areEqual(this.h3, typography.h3) && Intrinsics.areEqual(this.h4, typography.h4) && Intrinsics.areEqual(this.h5, typography.h5) && Intrinsics.areEqual(this.h6, typography.h6) && Intrinsics.areEqual(this.subtitle1, typography.subtitle1) && Intrinsics.areEqual(this.subtitle2, typography.subtitle2) && Intrinsics.areEqual(this.body1, typography.body1) && Intrinsics.areEqual(this.body2, typography.body2) && Intrinsics.areEqual(this.button, typography.button) && Intrinsics.areEqual(this.caption, typography.caption) && Intrinsics.areEqual(this.overline, typography.overline);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.h1.hashCode() * 31) + this.h2.hashCode()) * 31) + this.h3.hashCode()) * 31) + this.h4.hashCode()) * 31) + this.h5.hashCode()) * 31) + this.h6.hashCode()) * 31) + this.subtitle1.hashCode()) * 31) + this.subtitle2.hashCode()) * 31) + this.body1.hashCode()) * 31) + this.body2.hashCode()) * 31) + this.button.hashCode()) * 31) + this.caption.hashCode()) * 31) + this.overline.hashCode();
    }

    public String toString() {
        return "Typography(h1=" + this.h1 + ", h2=" + this.h2 + ", h3=" + this.h3 + ", h4=" + this.h4 + ", h5=" + this.h5 + ", h6=" + this.h6 + ", subtitle1=" + this.subtitle1 + ", subtitle2=" + this.subtitle2 + ", body1=" + this.body1 + ", body2=" + this.body2 + ", button=" + this.button + ", caption=" + this.caption + ", overline=" + this.overline + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Typography(l lVar, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, int i6, DefaultConstructorMarker defaultConstructorMarker) {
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
        l lVarB = (i6 & 1) != 0 ? l.INSTANCE.b() : lVar;
        if ((i6 & 2) != 0) {
            textStyleC = TextStyle.c(b6.d(), 0L, w.f(96), FontWeight.INSTANCE.d(), null, null, null, null, w.d(-1.5d), null, null, null, 0L, null, null, null, 0, 0, w.f(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC = textStyle;
        }
        if ((i6 & 4) != 0) {
            textStyleC2 = TextStyle.c(b6.d(), 0L, w.f(60), FontWeight.INSTANCE.d(), null, null, null, null, w.d(-0.5d), null, null, null, 0L, null, null, null, 0, 0, w.f(72), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC2 = textStyle2;
        }
        if ((i6 & 8) != 0) {
            textStyleC3 = TextStyle.c(b6.d(), 0L, w.f(48), FontWeight.INSTANCE.f(), null, null, null, null, w.f(0), null, null, null, 0L, null, null, null, 0, 0, w.f(56), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC3 = textStyle3;
        }
        if ((i6 & 16) != 0) {
            textStyleC4 = TextStyle.c(b6.d(), 0L, w.f(34), FontWeight.INSTANCE.f(), null, null, null, null, w.d(0.25d), null, null, null, 0L, null, null, null, 0, 0, w.f(36), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC4 = textStyle4;
        }
        if ((i6 & 32) != 0) {
            textStyleC5 = TextStyle.c(b6.d(), 0L, w.f(24), FontWeight.INSTANCE.f(), null, null, null, null, w.f(0), null, null, null, 0L, null, null, null, 0, 0, w.f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC5 = textStyle5;
        }
        if ((i6 & 64) != 0) {
            textStyleC6 = TextStyle.c(b6.d(), 0L, w.f(20), FontWeight.INSTANCE.e(), null, null, null, null, w.d(0.15d), null, null, null, 0L, null, null, null, 0, 0, w.f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC6 = textStyle6;
        }
        if ((i6 & 128) != 0) {
            textStyleC7 = TextStyle.c(b6.d(), 0L, w.f(16), FontWeight.INSTANCE.f(), null, null, null, null, w.d(0.15d), null, null, null, 0L, null, null, null, 0, 0, w.f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC7 = textStyle7;
        }
        if ((i6 & 256) != 0) {
            textStyleC8 = TextStyle.c(b6.d(), 0L, w.f(14), FontWeight.INSTANCE.e(), null, null, null, null, w.d(0.1d), null, null, null, 0L, null, null, null, 0, 0, w.f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC8 = textStyle8;
        }
        if ((i6 & 512) != 0) {
            textStyleC9 = TextStyle.c(b6.d(), 0L, w.f(16), FontWeight.INSTANCE.f(), null, null, null, null, w.d(0.5d), null, null, null, 0L, null, null, null, 0, 0, w.f(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC9 = textStyle9;
        }
        if ((i6 & 1024) != 0) {
            textStyleC10 = TextStyle.c(b6.d(), 0L, w.f(14), FontWeight.INSTANCE.f(), null, null, null, null, w.d(0.25d), null, null, null, 0L, null, null, null, 0, 0, w.f(20), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC10 = textStyle10;
        }
        if ((i6 & 2048) != 0) {
            textStyleC11 = TextStyle.c(b6.d(), 0L, w.f(14), FontWeight.INSTANCE.e(), null, null, null, null, w.d(1.25d), null, null, null, 0L, null, null, null, 0, 0, w.f(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC11 = textStyle11;
        }
        if ((i6 & 4096) != 0) {
            textStyleC12 = TextStyle.c(b6.d(), 0L, w.f(12), FontWeight.INSTANCE.f(), null, null, null, null, w.d(0.4d), null, null, null, 0L, null, null, null, 0, 0, w.f(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC12 = textStyle12;
        }
        if ((i6 & 8192) != 0) {
            textStyleC13 = TextStyle.c(b6.d(), 0L, w.f(10), FontWeight.INSTANCE.f(), null, null, null, null, w.d(1.5d), null, null, null, 0L, null, null, null, 0, 0, w.f(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC13 = textStyle13;
        }
        this(lVarB, textStyleC, textStyleC2, textStyleC3, textStyleC4, textStyleC5, textStyleC6, textStyleC7, textStyleC8, textStyleC9, textStyleC10, textStyleC11, textStyleC12, textStyleC13);
    }

    public Typography(l lVar, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
        this(b6.f(textStyle, lVar), b6.f(textStyle2, lVar), b6.f(textStyle3, lVar), b6.f(textStyle4, lVar), b6.f(textStyle5, lVar), b6.f(textStyle6, lVar), b6.f(textStyle7, lVar), b6.f(textStyle8, lVar), b6.f(textStyle9, lVar), b6.f(textStyle10, lVar), b6.f(textStyle11, lVar), b6.f(textStyle12, lVar), b6.f(textStyle13, lVar));
    }
}
