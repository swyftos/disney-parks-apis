package e40;

import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Le40/c;", "Ld40/c;", "", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "items", "Le40/a;", "header", "<init>", "(Ljava/util/List;Le40/a;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "c", "()Ljava/util/List;", "a", "Ljava/util/List;", "getItems", "Le40/a;", "b", "()Le40/a;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeatureMenuSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureMenuSection.kt\ncom/disney/wdpro/park/morescreen/model/FeatureMenuSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n"})
public final class c implements d40.c {
    public static final int $stable = 8;

    @Nullable
    private final FeatureMenuHeader header;

    @NotNull
    private final List<ActionItemWithStringIcon> items;

    public c(@NotNull List<ActionItemWithStringIcon> list, @Nullable FeatureMenuHeader featureMenuHeader) {
        Intrinsics.checkNotNullParameter(list, "items");
        this.items = list;
        this.header = featureMenuHeader;
    }

    private final List<com.disney.wdpro.commons.adapter.g> c() {
        ArrayList arrayList = new ArrayList();
        FeatureMenuHeader featureMenuHeader = this.header;
        if (featureMenuHeader != null) {
            arrayList.add(featureMenuHeader);
        }
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, getItems().size() - 1, 2);
        if (progressionLastElement >= 0) {
            while (true) {
                int i2 = i + 1;
                arrayList.add(new FeatureMenuItem(new Pair(getItems().get(i), i2 < getItems().size() ? getItems().get(i2) : null)));
                if (i == progressionLastElement) {
                    break;
                }
                i += 2;
            }
        }
        return arrayList;
    }

    @Override // d40.c
    @NotNull
    public List<com.disney.wdpro.commons.adapter.g> a() {
        return c();
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final FeatureMenuHeader getHeader() {
        return this.header;
    }

    @Override // d40.c
    @NotNull
    public List<ActionItemWithStringIcon> getItems() {
        return this.items;
    }

    public /* synthetic */ c(List list, FeatureMenuHeader featureMenuHeader, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? null : featureMenuHeader);
    }
}
