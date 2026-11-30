package p009o0;

import g3.TextStyle;
import k3.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import u3.d;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\"\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00101\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b\u0017\u0010\u000f¨\u00062"}, d2 = {"Lo0/u4;", "", "Lu3/t;", "layoutDirection", "Lu3/d;", "density", "Lk3/l$b;", "fontFamilyResolver", "Lg3/z2;", "resolvedStyle", "typeface", "<init>", "(Lu3/t;Lu3/d;Lk3/l$b;Lg3/z2;Ljava/lang/Object;)V", "Lu3/r;", "a", "()J", "", "c", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "setLayoutDirection", "(Lu3/t;)V", "b", "Lu3/d;", "getDensity", "()Lu3/d;", "setDensity", "(Lu3/d;)V", "Lk3/l$b;", "getFontFamilyResolver", "()Lk3/l$b;", "setFontFamilyResolver", "(Lk3/l$b;)V", "d", "Lg3/z2;", "getResolvedStyle", "()Lg3/z2;", "setResolvedStyle", "(Lg3/z2;)V", "e", "Ljava/lang/Object;", "getTypeface", "()Ljava/lang/Object;", "setTypeface", "(Ljava/lang/Object;)V", "value", "f", "J", "minSize", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private t layoutDirection;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private d density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private l.b fontFamilyResolver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextStyle resolvedStyle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Object typeface;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long minSize = a();

    public u4(t tVar, d dVar, l.b bVar, TextStyle textStyle, Object obj) {
        this.layoutDirection = tVar;
        this.density = dVar;
        this.fontFamilyResolver = bVar;
        this.resolvedStyle = textStyle;
        this.typeface = obj;
    }

    private final long a() {
        return t3.b(this.resolvedStyle, this.density, this.fontFamilyResolver, null, 0, 24, null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getMinSize() {
        return this.minSize;
    }

    public final void c(t layoutDirection, d density, l.b fontFamilyResolver, TextStyle resolvedStyle, Object typeface) {
        if (layoutDirection == this.layoutDirection && Intrinsics.areEqual(density, this.density) && Intrinsics.areEqual(fontFamilyResolver, this.fontFamilyResolver) && Intrinsics.areEqual(resolvedStyle, this.resolvedStyle) && Intrinsics.areEqual(typeface, this.typeface)) {
            return;
        }
        this.layoutDirection = layoutDirection;
        this.density = density;
        this.fontFamilyResolver = fontFamilyResolver;
        this.resolvedStyle = resolvedStyle;
        this.typeface = typeface;
        this.minSize = a();
    }
}
