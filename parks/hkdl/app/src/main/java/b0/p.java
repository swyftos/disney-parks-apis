package b0;

import com.baidu.location.LocationConst;
import g3.TextStyle;
import k3.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0016\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010$\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0017\u0010\fR\u0017\u0010&\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b%\u0010\fR\u0017\u0010'\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b\u001a\u0010\fR\u0017\u0010(\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0011\u0010\fR\u0017\u0010*\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010\u000b\u001a\u0004\b\u0014\u0010\fR\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u00109\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/R\u0017\u0010<\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\b;\u0010/¨\u0006="}, d2 = {"Lb0/p;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "color", "Lg3/z2;", "l", "(J)Lg3/z2;", "Lu3/h;", "b", "F", "()F", "ContainerWidthMin", "c", "a", "ContainerWidthMax", "d", "i", "ListItemHeight", "e", "j", "MenuContainerElevation", "f", "CornerRadius", "Ly1/e$c;", "g", "Ly1/e$c;", "h", "()Ly1/e$c;", "LabelVerticalTextAlignment", "Lr3/j;", "I", "getLabelHorizontalTextAlignment-e0LSkKk", "()I", "LabelHorizontalTextAlignment", "HorizontalPadding", "k", "VerticalPadding", "IconSize", "DividerHeight", "m", "DividerVerticalPadding", "Lu3/v;", "n", "J", "getFontSize-XSAIIZE", "()J", "FontSize", "Lk3/d0;", "o", "Lk3/d0;", "getFontWeight", "()Lk3/d0;", "FontWeight", "p", "getLineHeight-XSAIIZE", "LineHeight", "q", "getLetterSpacing-XSAIIZE", "LetterSpacing", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuSpec\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,443:1\n113#2:444\n113#2:445\n113#2:446\n113#2:447\n113#2:448\n113#2:449\n113#2:450\n113#2:451\n113#2:452\n113#2:453\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuSpec\n*L\n71#1:444\n72#1:445\n73#1:446\n74#1:447\n75#1:448\n78#1:449\n79#1:450\n80#1:451\n81#1:452\n82#1:453\n*E\n"})
public final class p {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float VerticalPadding;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float DividerVerticalPadding;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f8910a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerWidthMin = u3.h.h(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerWidthMax = u3.h.h(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemHeight = u3.h.h(48);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float MenuContainerElevation = u3.h.h(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float CornerRadius = u3.h.h(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final y1.e.c LabelVerticalTextAlignment = y1.e.INSTANCE.i();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final int LabelHorizontalTextAlignment = r3.j.INSTANCE.f();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float HorizontalPadding = u3.h.h(12);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize = u3.h.h(24);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final float DividerHeight = u3.h.h(1);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final long FontSize = u3.w.f(14);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final FontWeight FontWeight = FontWeight.INSTANCE.e();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final long LineHeight = u3.w.f(20);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final long LetterSpacing = u3.w.e(0.1f);

    static {
        float f6 = 8;
        VerticalPadding = u3.h.h(f6);
        DividerVerticalPadding = u3.h.h(f6);
    }

    private p() {
    }

    public final float a() {
        return ContainerWidthMax;
    }

    public final float b() {
        return ContainerWidthMin;
    }

    public final float c() {
        return CornerRadius;
    }

    public final float d() {
        return DividerHeight;
    }

    public final float e() {
        return DividerVerticalPadding;
    }

    public final float f() {
        return HorizontalPadding;
    }

    public final float g() {
        return IconSize;
    }

    public final y1.e.c h() {
        return LabelVerticalTextAlignment;
    }

    public final float i() {
        return ListItemHeight;
    }

    public final float j() {
        return MenuContainerElevation;
    }

    public final float k() {
        return VerticalPadding;
    }

    public final TextStyle l(long color) {
        int i6 = LabelHorizontalTextAlignment;
        return new TextStyle(color, FontSize, FontWeight, null, null, null, null, LetterSpacing, null, null, null, 0L, null, null, null, i6, 0, LineHeight, null, null, null, 0, 0, null, 16613240, null);
    }
}
