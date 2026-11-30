package e40;

import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\tH\u0016¢\u0006\u0004\b\u000e\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Le40/h;", "Ld40/c;", "", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "items", "Le40/f;", "header", "<init>", "(Ljava/util/List;Le40/f;)V", "", "Le40/g;", "c", "()Ljava/util/List;", "Lcom/disney/wdpro/commons/adapter/g;", "a", "Ljava/util/List;", "getItems", "Le40/f;", "b", "()Le40/f;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreMenuSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreMenuSection.kt\ncom/disney/wdpro/park/morescreen/model/MoreMenuSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1#2:25\n1573#3:26\n1604#3,4:27\n*S KotlinDebug\n*F\n+ 1 MoreMenuSection.kt\ncom/disney/wdpro/park/morescreen/model/MoreMenuSection\n*L\n22#1:26\n22#1:27,4\n*E\n"})
public final class h implements d40.c {
    public static final int $stable = 8;

    @Nullable
    private final MoreMenuHeader header;

    @NotNull
    private final List<ActionItemWithStringIcon> items;

    @JvmOverloads
    public h(@NotNull List<ActionItemWithStringIcon> list, @Nullable MoreMenuHeader moreMenuHeader) {
        Intrinsics.checkNotNullParameter(list, "items");
        this.items = list;
        this.header = moreMenuHeader;
    }

    private final List<MoreMenuItem> c() {
        List<ActionItemWithStringIcon> items = getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new MoreMenuItem((ActionItemWithStringIcon) obj, i == CollectionsKt.getLastIndex(getItems())));
            i = i2;
        }
        return arrayList;
    }

    @Override // d40.c
    @NotNull
    public List<com.disney.wdpro.commons.adapter.g> a() {
        ArrayList arrayList = new ArrayList();
        MoreMenuHeader moreMenuHeader = this.header;
        if (moreMenuHeader != null) {
            arrayList.add(moreMenuHeader);
        }
        arrayList.addAll(c());
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MoreMenuHeader getHeader() {
        return this.header;
    }

    @Override // d40.c
    @NotNull
    public List<ActionItemWithStringIcon> getItems() {
        return this.items;
    }

    public /* synthetic */ h(List list, MoreMenuHeader moreMenuHeader, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? null : moreMenuHeader);
    }
}
