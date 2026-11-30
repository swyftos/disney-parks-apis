package p001qg0;

import h2.k;
import j3.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: qg0.k0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001d"}, d2 = {"Lqg0/k0;", "", "Lh2/k;", "size", "Lj3/k0;", "verticalAlign", "", "animate", "<init>", "(JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "I", "c", "Z", "()Z", "getAnimate$annotations", "()V", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PlaceholderConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int verticalAlign;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean animate;

    public /* synthetic */ PlaceholderConfig(long j, int i, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, z);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAnimate() {
        return this.animate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getVerticalAlign() {
        return this.verticalAlign;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceholderConfig)) {
            return false;
        }
        PlaceholderConfig placeholderConfig = (PlaceholderConfig) other;
        return k.h(this.size, placeholderConfig.size) && k0.i(this.verticalAlign, placeholderConfig.verticalAlign) && this.animate == placeholderConfig.animate;
    }

    public int hashCode() {
        return (((k.l(this.size) * 31) + k0.j(this.verticalAlign)) * 31) + Boolean.hashCode(this.animate);
    }

    @NotNull
    public String toString() {
        return "PlaceholderConfig(size=" + k.n(this.size) + ", verticalAlign=" + k0.k(this.verticalAlign) + ", animate=" + this.animate + ")";
    }

    private PlaceholderConfig(long j, int i, boolean z) {
        this.size = j;
        this.verticalAlign = i;
        this.animate = z;
    }

    public /* synthetic */ PlaceholderConfig(long j, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? k0.a.b() : i, (i2 & 4) != 0 ? true : z, null);
    }
}
