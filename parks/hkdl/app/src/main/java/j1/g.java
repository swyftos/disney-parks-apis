package j1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0005\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\n\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\r\u0010\u001dR\u0017\u0010 \u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018R\u0017\u0010\"\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006#"}, d2 = {"Lj1/g;", "", "<init>", "()V", "Lj1/n;", "b", "Lj1/n;", "a", "()Lj1/n;", "Color", "c", "getLargeColor", "LargeColor", "d", "getLargeLabelTextColor", "LargeLabelTextColor", "Lj1/y0;", "e", "Lj1/y0;", "()Lj1/y0;", "LargeLabelTextFont", "Lj1/m0;", "f", "Lj1/m0;", "()Lj1/m0;", "LargeShape", "Lu3/h;", "g", "F", "()F", "LargeSize", "h", "Shape", "i", "Size", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadgeTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadgeTokens.kt\nandroidx/compose/material3/tokens/BadgeTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,33:1\n118#2:34\n118#2:35\n*S KotlinDebug\n*F\n+ 1 BadgeTokens.kt\nandroidx/compose/material3/tokens/BadgeTokens\n*L\n29#1:34\n31#1:35\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f17748a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final n Color;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final n LargeColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final n LargeLabelTextColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final y0 LargeLabelTextFont;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final m0 LargeShape;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float LargeSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final m0 Shape;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float Size;

    static {
        n nVar = n.Error;
        Color = nVar;
        LargeColor = nVar;
        LargeLabelTextColor = n.OnError;
        LargeLabelTextFont = y0.LabelSmall;
        m0 m0Var = m0.CornerFull;
        LargeShape = m0Var;
        LargeSize = u3.h.h((float) 16.0d);
        Shape = m0Var;
        Size = u3.h.h((float) 6.0d);
    }

    private g() {
    }

    public final n a() {
        return Color;
    }

    public final y0 b() {
        return LargeLabelTextFont;
    }

    public final m0 c() {
        return LargeShape;
    }

    public final float d() {
        return LargeSize;
    }

    public final m0 e() {
        return Shape;
    }

    public final float f() {
        return Size;
    }
}
