package n3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: n3.s0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R \u0010\u000b\u001a\u00020\n8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u0012\u0004\b#\u0010$\u001a\u0004\b\u0018\u0010\u0014¨\u0006%"}, d2 = {"Ln3/s0;", "Ln3/l;", "", "resId", "Ln3/e0;", "weight", "Ln3/z;", "style", "Ln3/d0;", "variationSettings", "Ln3/x;", "loadingStrategy", "<init>", "(ILn3/e0;ILn3/d0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "I", "d", "c", "Ln3/e0;", "a", "()Ln3/e0;", "e", "Ln3/d0;", "()Ln3/d0;", "f", "getLoadingStrategy-PKNRLFQ$annotations", "()V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ResourceFont implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int resId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final FontWeight weight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int style;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d0 variationSettings;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int loadingStrategy;

    public /* synthetic */ ResourceFont(int i6, FontWeight fontWeight, int i7, d0 d0Var, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, fontWeight, i7, d0Var, i8);
    }

    @Override // n3.l
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public FontWeight getWeight() {
        return this.weight;
    }

    @Override // n3.l
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getLoadingStrategy() {
        return this.loadingStrategy;
    }

    @Override // n3.l
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getResId() {
        return this.resId;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final d0 getVariationSettings() {
        return this.variationSettings;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceFont)) {
            return false;
        }
        ResourceFont resourceFont = (ResourceFont) other;
        return this.resId == resourceFont.resId && Intrinsics.areEqual(getWeight(), resourceFont.getWeight()) && z.f(getStyle(), resourceFont.getStyle()) && Intrinsics.areEqual(this.variationSettings, resourceFont.variationSettings) && x.e(getLoadingStrategy(), resourceFont.getLoadingStrategy());
    }

    public int hashCode() {
        return (((((((this.resId * 31) + getWeight().getWeight()) * 31) + z.g(getStyle())) * 31) + x.f(getLoadingStrategy())) * 31) + this.variationSettings.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResourceFont(resId=" + this.resId + ", weight=" + getWeight() + ", style=" + ((Object) z.h(getStyle())) + ", loadingStrategy=" + ((Object) x.g(getLoadingStrategy())) + ')';
    }

    private ResourceFont(int i6, FontWeight fontWeight, int i7, d0 d0Var, int i8) {
        this.resId = i6;
        this.weight = fontWeight;
        this.style = i7;
        this.variationSettings = d0Var;
        this.loadingStrategy = i8;
    }
}
