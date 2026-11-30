package a1;

import j3.TextStyle;
import j3.g0;
import j3.h3;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0001\u0018\u0000 %2\u00020\u0001:\u0001\u0012B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\"¨\u0006&"}, d2 = {"La1/d;", "", "Lx3/t;", "layoutDirection", "Lj3/g3;", "inputTextStyle", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "<init>", "(Lx3/t;Lj3/g3;Lx3/d;Ln3/m$b;)V", "Lx3/b;", "inConstraints", "", "minLines", "c", "(JI)J", "a", "Lx3/t;", "g", "()Lx3/t;", "b", "Lj3/g3;", "f", "()Lj3/g3;", "Lx3/d;", "d", "()Lx3/d;", "Ln3/m$b;", "e", "()Ln3/m$b;", "resolvedStyle", "", "F", "lineHeightCache", "oneLineHeightCache", "h", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMinLinesConstrainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,151:1\n26#2:152\n*S KotlinDebug\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer\n*L\n133#1:152\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f492i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private static d f493j;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.t layoutDirection;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final TextStyle inputTextStyle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.d density;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n3.m.b fontFamilyResolver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final TextStyle resolvedStyle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float lineHeightCache = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float oneLineHeightCache = Float.NaN;

    /* JADX INFO: renamed from: a1.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"La1/d$a;", "", "<init>", "()V", "La1/d;", "minMaxUtil", "Lx3/t;", "layoutDirection", "Lj3/g3;", "paramStyle", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "a", "(La1/d;Lx3/t;Lj3/g3;Lx3/d;Ln3/m$b;)La1/d;", "last", "La1/d;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMinLinesConstrainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a(@Nullable d minMaxUtil, @NotNull x3.t layoutDirection, @NotNull TextStyle paramStyle, @NotNull x3.d density, @NotNull n3.m.b fontFamilyResolver) {
            if (minMaxUtil != null && layoutDirection == minMaxUtil.getLayoutDirection() && Intrinsics.areEqual(h3.d(paramStyle, layoutDirection), minMaxUtil.getInputTextStyle()) && density.getDensity() == minMaxUtil.getDensity().getDensity() && fontFamilyResolver == minMaxUtil.getFontFamilyResolver()) {
                return minMaxUtil;
            }
            d dVar = d.f493j;
            if (dVar != null && layoutDirection == dVar.getLayoutDirection() && Intrinsics.areEqual(h3.d(paramStyle, layoutDirection), dVar.getInputTextStyle()) && density.getDensity() == dVar.getDensity().getDensity() && fontFamilyResolver == dVar.getFontFamilyResolver()) {
                return dVar;
            }
            d dVar2 = new d(layoutDirection, h3.d(paramStyle, layoutDirection), x3.f.a(density.getDensity(), density.getFontScale()), fontFamilyResolver);
            d.f493j = dVar2;
            return dVar2;
        }

        private Companion() {
        }
    }

    public d(@NotNull x3.t tVar, @NotNull TextStyle textStyle, @NotNull x3.d dVar, @NotNull n3.m.b bVar) {
        this.layoutDirection = tVar;
        this.inputTextStyle = textStyle;
        this.density = dVar;
        this.fontFamilyResolver = bVar;
        this.resolvedStyle = h3.d(textStyle, tVar);
    }

    public final long c(long inConstraints, int minLines) {
        float f6 = this.oneLineHeightCache;
        float f7 = this.lineHeightCache;
        if (Float.isNaN(f6) || Float.isNaN(f7)) {
            String str = e.f501a;
            TextStyle textStyle = this.resolvedStyle;
            long jB = x3.c.b(0, 0, 0, 0, 15, null);
            x3.d dVar = this.density;
            n3.m.b bVar = this.fontFamilyResolver;
            u3.v.Companion companion = u3.v.INSTANCE;
            float height = g0.a(str, textStyle, jB, dVar, bVar, (64 & 32) != 0 ? CollectionsKt.emptyList() : null, (64 & 64) != 0 ? CollectionsKt.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 1, (64 & 256) != 0 ? u3.v.INSTANCE.a() : companion.a()).getHeight();
            float height2 = g0.a(e.f502b, this.resolvedStyle, x3.c.b(0, 0, 0, 0, 15, null), this.density, this.fontFamilyResolver, (64 & 32) != 0 ? CollectionsKt.emptyList() : null, (64 & 64) != 0 ? CollectionsKt.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 2, (64 & 256) != 0 ? u3.v.INSTANCE.a() : companion.a()).getHeight() - height;
            this.oneLineHeightCache = height;
            this.lineHeightCache = height2;
            f7 = height2;
            f6 = height;
        }
        return x3.c.a(x3.b.n(inConstraints), x3.b.l(inConstraints), minLines != 1 ? RangesKt.coerceAtMost(RangesKt.coerceAtLeast(Math.round(f6 + (f7 * (minLines - 1))), 0), x3.b.k(inConstraints)) : x3.b.m(inConstraints), x3.b.k(inConstraints));
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final x3.d getDensity() {
        return this.density;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final n3.m.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextStyle getInputTextStyle() {
        return this.inputTextStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final x3.t getLayoutDirection() {
        return this.layoutDirection;
    }
}
