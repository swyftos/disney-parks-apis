package b1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: b1.h1, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001\u0018B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u001eR\u0014\u0010*\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010)R\u0014\u0010-\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010,R\u0014\u0010/\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010,R\u0014\u00101\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010,¨\u00062"}, d2 = {"Lb1/h1;", "Lb1/s0;", "", "isStartHandle", "", "startSlot", "endSlot", "Lb1/a0;", "previousSelection", "Lb1/y;", "info", "<init>", "(ZIILb1/a0;Lb1/y;)V", "Lkotlin/Function1;", "", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "other", "j", "(Lb1/s0;)Z", "", "toString", "()Ljava/lang/String;", "a", "Z", "()Z", "b", "I", "g", "()I", "c", "i", "d", "Lb1/a0;", "()Lb1/a0;", "e", "Lb1/y;", "getSize", "size", "Lb1/m;", "()Lb1/m;", "crossStatus", "f", "()Lb1/y;", "startInfo", "endInfo", "currentInfo", "h", "firstInfo", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class SingleSelectionLayout implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isStartHandle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int startSlot;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int endSlot;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Selection previousSelection;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final y info;

    public SingleSelectionLayout(boolean z5, int i6, int i7, @Nullable Selection selection, @NotNull y yVar) {
        this.isStartHandle = z5;
        this.startSlot = i6;
        this.endSlot = i7;
        this.previousSelection = selection;
        this.info = yVar;
    }

    @Override // b1.s0
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsStartHandle() {
        return this.isStartHandle;
    }

    @Override // b1.s0
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public y getInfo() {
        return this.info;
    }

    @Override // b1.s0
    @NotNull
    public m c() {
        if (getStartSlot() < getEndSlot()) {
            return m.NOT_CROSSED;
        }
        return getStartSlot() > getEndSlot() ? m.CROSSED : this.info.d();
    }

    @Override // b1.s0
    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public Selection getPreviousSelection() {
        return this.previousSelection;
    }

    @Override // b1.s0
    @NotNull
    public y e() {
        return this.info;
    }

    @Override // b1.s0
    @NotNull
    public y f() {
        return this.info;
    }

    @Override // b1.s0
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getStartSlot() {
        return this.startSlot;
    }

    @Override // b1.s0
    public int getSize() {
        return 1;
    }

    @Override // b1.s0
    @NotNull
    public y h() {
        return this.info;
    }

    @Override // b1.s0
    /* JADX INFO: renamed from: i, reason: from getter */
    public int getEndSlot() {
        return this.endSlot;
    }

    @Override // b1.s0
    public boolean j(@Nullable s0 other) {
        if (getPreviousSelection() == null || other == null || !(other instanceof SingleSelectionLayout)) {
            return true;
        }
        SingleSelectionLayout singleSelectionLayout = (SingleSelectionLayout) other;
        return (getStartSlot() == singleSelectionLayout.getStartSlot() && getEndSlot() == singleSelectionLayout.getEndSlot() && getIsStartHandle() == singleSelectionLayout.getIsStartHandle() && !this.info.m(singleSelectionLayout.info)) ? false : true;
    }

    @Override // b1.s0
    public void k(@NotNull Function1<? super y, Unit> block) {
    }

    @NotNull
    public String toString() {
        return "SingleSelectionLayout(isStartHandle=" + getIsStartHandle() + ", crossed=" + c() + ", info=\n\t" + this.info + ')';
    }
}
