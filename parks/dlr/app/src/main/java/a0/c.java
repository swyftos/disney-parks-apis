package a0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import i0.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0014\u0010\f\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u000f"}, d2 = {"Luk0/c;", "Luk0/i;", "Li0/s;", "lazyListItem", "<init>", "(Li0/s;)V", "a", "Li0/s;", Utils.Str.EMPTY_STRING, "()I", "index", "b", "offset", "c", "size", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
final class c extends SnapperLayoutItemInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final s lazyListItem;

    public c(@NotNull s lazyListItem) {
        Intrinsics.checkNotNullParameter(lazyListItem, "lazyListItem");
        this.lazyListItem = lazyListItem;
    }

    @Override // a0.SnapperLayoutItemInfo
    public int a() {
        return this.lazyListItem.getIndex();
    }

    @Override // a0.SnapperLayoutItemInfo
    public int b() {
        return this.lazyListItem.getOffset();
    }

    @Override // a0.SnapperLayoutItemInfo
    public int c() {
        return this.lazyListItem.getSize();
    }
}
