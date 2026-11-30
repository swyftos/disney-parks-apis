package kotlin;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import e2.k;
import g3.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: kh0.k0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001d"}, d2 = {"Lkh0/k0;", MMEConstants.EMPTY, "Le2/k;", "size", "Lg3/f0;", "verticalAlign", MMEConstants.EMPTY, "animate", "<init>", "(JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", MMEConstants.EMPTY, "toString", "()Ljava/lang/String;", MMEConstants.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "I", "c", "Z", "()Z", "getAnimate$annotations", "()V", "multiplatform-markdown-renderer_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceholderConfig)) {
            return false;
        }
        PlaceholderConfig placeholderConfig = (PlaceholderConfig) other;
        return k.f(this.size, placeholderConfig.size) && f0.i(this.verticalAlign, placeholderConfig.verticalAlign) && this.animate == placeholderConfig.animate;
    }

    public int hashCode() {
        return (((k.j(this.size) * 31) + f0.j(this.verticalAlign)) * 31) + Boolean.hashCode(this.animate);
    }

    public String toString() {
        return "PlaceholderConfig(size=" + k.l(this.size) + ", verticalAlign=" + f0.k(this.verticalAlign) + ", animate=" + this.animate + ")";
    }

    private PlaceholderConfig(long j, int i, boolean z) {
        this.size = j;
        this.verticalAlign = i;
        this.animate = z;
    }

    public /* synthetic */ PlaceholderConfig(long j, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? f0.a.b() : i, (i2 & 4) != 0 ? true : z, null);
    }
}
