package p004i1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o0.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: i1.tc, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BY\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fB;\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b \u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0018\u0010\u001b¨\u0006\""}, d2 = {"Li1/tc;", "", "Lo0/a;", "extraSmall", "small", "medium", "large", "extraLarge", "largeIncreased", "extraLargeIncreased", "extraExtraLarge", "<init>", "(Lo0/a;Lo0/a;Lo0/a;Lo0/a;Lo0/a;Lo0/a;Lo0/a;Lo0/a;)V", "(Lo0/a;Lo0/a;Lo0/a;Lo0/a;Lo0/a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lo0/a;", "d", "()Lo0/a;", "b", "h", "c", "g", "e", "f", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Shapes {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final a extraSmall;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final a small;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final a medium;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final a large;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final a extraLarge;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final a largeIncreased;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final a extralargeIncreased;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final a extraExtraLarge;

    public Shapes() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getExtraExtraLarge() {
        return this.extraExtraLarge;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getExtraLarge() {
        return this.extraLarge;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getExtralargeIncreased() {
        return this.extralargeIncreased;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getExtraSmall() {
        return this.extraSmall;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final a getLarge() {
        return this.large;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Shapes)) {
            return false;
        }
        Shapes shapes = (Shapes) other;
        return Intrinsics.areEqual(this.extraSmall, shapes.extraSmall) && Intrinsics.areEqual(this.small, shapes.small) && Intrinsics.areEqual(this.medium, shapes.medium) && Intrinsics.areEqual(this.large, shapes.large) && Intrinsics.areEqual(this.extraLarge, shapes.extraLarge) && Intrinsics.areEqual(this.largeIncreased, shapes.largeIncreased) && Intrinsics.areEqual(this.extralargeIncreased, shapes.extralargeIncreased) && Intrinsics.areEqual(this.extraExtraLarge, shapes.extraExtraLarge);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final a getLargeIncreased() {
        return this.largeIncreased;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final a getMedium() {
        return this.medium;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final a getSmall() {
        return this.small;
    }

    public int hashCode() {
        return (((((((((((((this.extraSmall.hashCode() * 31) + this.small.hashCode()) * 31) + this.medium.hashCode()) * 31) + this.large.hashCode()) * 31) + this.extraLarge.hashCode()) * 31) + this.largeIncreased.hashCode()) * 31) + this.extralargeIncreased.hashCode()) * 31) + this.extraExtraLarge.hashCode();
    }

    @NotNull
    public String toString() {
        return "Shapes(extraSmall=" + this.extraSmall + ", small=" + this.small + ", medium=" + this.medium + ", large=" + this.large + ", largeIncreased=" + this.largeIncreased + ", extraLarge=" + this.extraLarge + ", extralargeIncreased=" + this.extralargeIncreased + ", extraExtraLarge=" + this.extraExtraLarge + ')';
    }

    public Shapes(@NotNull a aVar, @NotNull a aVar2, @NotNull a aVar3, @NotNull a aVar4, @NotNull a aVar5, @NotNull a aVar6, @NotNull a aVar7, @NotNull a aVar8) {
        this.extraSmall = aVar;
        this.small = aVar2;
        this.medium = aVar3;
        this.large = aVar4;
        this.extraLarge = aVar5;
        this.largeIncreased = aVar6;
        this.extralargeIncreased = aVar7;
        this.extraExtraLarge = aVar8;
    }

    public /* synthetic */ Shapes(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? sc.f15020a.e() : aVar, (i6 & 2) != 0 ? sc.f15020a.i() : aVar2, (i6 & 4) != 0 ? sc.f15020a.h() : aVar3, (i6 & 8) != 0 ? sc.f15020a.f() : aVar4, (i6 & 16) != 0 ? sc.f15020a.c() : aVar5, (i6 & 32) != 0 ? sc.f15020a.g() : aVar6, (i6 & 64) != 0 ? sc.f15020a.d() : aVar7, (i6 & 128) != 0 ? sc.f15020a.b() : aVar8);
    }

    public /* synthetic */ Shapes(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? sc.f15020a.e() : aVar, (i6 & 2) != 0 ? sc.f15020a.i() : aVar2, (i6 & 4) != 0 ? sc.f15020a.h() : aVar3, (i6 & 8) != 0 ? sc.f15020a.f() : aVar4, (i6 & 16) != 0 ? sc.f15020a.c() : aVar5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Shapes(@NotNull a aVar, @NotNull a aVar2, @NotNull a aVar3, @NotNull a aVar4, @NotNull a aVar5) {
        sc scVar = sc.f15020a;
        this(aVar, aVar2, aVar3, aVar4, aVar5, scVar.g(), scVar.d(), scVar.b());
    }
}
