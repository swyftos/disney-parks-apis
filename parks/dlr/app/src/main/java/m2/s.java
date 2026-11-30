package m2;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.z1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B\u009b\u0001\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u0010/R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b5\u00102R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u00101\u001a\u0004\b6\u00102R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b7\u0010!R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b8\u0010!R\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b9\u00102R\u0017\u0010\u0015\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b7\u00101\u001a\u0004\b:\u00102R\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b;\u00102R\u0017\u0010\u0017\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b<\u00101\u001a\u0004\b=\u00102¨\u0006>"}, d2 = {"Lm2/s;", "Lm2/p;", "", "name", "", "Lm2/h;", "pathData", "Landroidx/compose/ui/graphics/m1;", "pathFillType", "Landroidx/compose/ui/graphics/a0;", "fill", "", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "Landroidx/compose/ui/graphics/z1;", "strokeLineCap", "Landroidx/compose/ui/graphics/a2;", "strokeLineJoin", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "<init>", "(Ljava/lang/String;Ljava/util/List;ILandroidx/compose/ui/graphics/a0;FLandroidx/compose/ui/graphics/a0;FFIIFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "b", "Ljava/util/List;", "h", "()Ljava/util/List;", "c", "I", "i", "d", "Landroidx/compose/ui/graphics/a0;", "()Landroidx/compose/ui/graphics/a0;", "e", "F", "()F", "f", "j", "k", "p", "l", "m", "o", "s", "q", "n", "r", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<h> pathData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int pathFillType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final a0 fill;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float fillAlpha;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final a0 stroke;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float strokeAlpha;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final float strokeLineWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int strokeLineCap;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final int strokeLineJoin;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final float strokeLineMiter;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final float trimPathStart;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final float trimPathEnd;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final float trimPathOffset;

    public /* synthetic */ s(String str, List list, int i6, a0 a0Var, float f6, a0 a0Var2, float f7, float f8, int i7, int i8, float f9, float f10, float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, i6, a0Var, f6, a0Var2, f7, f8, i7, i8, f9, f10, f11, f12);
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final a0 getFill() {
        return this.fill;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getFillAlpha() {
        return this.fillAlpha;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && s.class == other.getClass()) {
            s sVar = (s) other;
            return Intrinsics.areEqual(this.name, sVar.name) && Intrinsics.areEqual(this.fill, sVar.fill) && this.fillAlpha == sVar.fillAlpha && Intrinsics.areEqual(this.stroke, sVar.stroke) && this.strokeAlpha == sVar.strokeAlpha && this.strokeLineWidth == sVar.strokeLineWidth && z1.e(this.strokeLineCap, sVar.strokeLineCap) && a2.e(this.strokeLineJoin, sVar.strokeLineJoin) && this.strokeLineMiter == sVar.strokeLineMiter && this.trimPathStart == sVar.trimPathStart && this.trimPathEnd == sVar.trimPathEnd && this.trimPathOffset == sVar.trimPathOffset && m1.d(this.pathFillType, sVar.pathFillType) && Intrinsics.areEqual(this.pathData, sVar.pathData);
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<h> h() {
        return this.pathData;
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.pathData.hashCode()) * 31;
        a0 a0Var = this.fill;
        int iHashCode2 = (((iHashCode + (a0Var != null ? a0Var.hashCode() : 0)) * 31) + Float.hashCode(this.fillAlpha)) * 31;
        a0 a0Var2 = this.stroke;
        return ((((((((((((((((((iHashCode2 + (a0Var2 != null ? a0Var2.hashCode() : 0)) * 31) + Float.hashCode(this.strokeAlpha)) * 31) + Float.hashCode(this.strokeLineWidth)) * 31) + z1.f(this.strokeLineCap)) * 31) + a2.f(this.strokeLineJoin)) * 31) + Float.hashCode(this.strokeLineMiter)) * 31) + Float.hashCode(this.trimPathStart)) * 31) + Float.hashCode(this.trimPathEnd)) * 31) + Float.hashCode(this.trimPathOffset)) * 31) + m1.e(this.pathFillType);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getPathFillType() {
        return this.pathFillType;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final a0 getStroke() {
        return this.stroke;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final float getStrokeAlpha() {
        return this.strokeAlpha;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getStrokeLineCap() {
        return this.strokeLineCap;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getStrokeLineJoin() {
        return this.strokeLineJoin;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final float getStrokeLineMiter() {
        return this.strokeLineMiter;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final float getStrokeLineWidth() {
        return this.strokeLineWidth;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final float getTrimPathEnd() {
        return this.trimPathEnd;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final float getTrimPathOffset() {
        return this.trimPathOffset;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final float getTrimPathStart() {
        return this.trimPathStart;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private s(String str, List<? extends h> list, int i6, a0 a0Var, float f6, a0 a0Var2, float f7, float f8, int i7, int i8, float f9, float f10, float f11, float f12) {
        super(null);
        this.name = str;
        this.pathData = list;
        this.pathFillType = i6;
        this.fill = a0Var;
        this.fillAlpha = f6;
        this.stroke = a0Var2;
        this.strokeAlpha = f7;
        this.strokeLineWidth = f8;
        this.strokeLineCap = i7;
        this.strokeLineJoin = i8;
        this.strokeLineMiter = f9;
        this.trimPathStart = f10;
        this.trimPathEnd = f11;
        this.trimPathOffset = f12;
    }
}
