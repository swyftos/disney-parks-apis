package j60;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0004\u001b\u000f\u001c\u001dB-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lj60/c;", "Lj60/b$a;", "Lj60/c$a;", "categoryAdapterPosition", "Lj60/c$c;", "menuCategoryChangeListener", "", "minimumItemAdapterPosition", "Lj60/c$d;", "menuValidCategoryListener", "<init>", "(Lj60/c$a;Lj60/c$c;ILj60/c$d;)V", "itemAdapterPosition", "lastVisibleItem", "", "a", "(II)V", "Lj60/c$a;", "Lj60/c$c;", "I", "Lj60/c$d;", "lastItemAdapterPosition", "lastCategoryTabPosition", "", "isDetectionEnabled", "Z", "Companion", "b", "c", "d", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements b.a {
    private final a categoryAdapterPosition;
    private boolean isDetectionEnabled;
    private int lastCategoryTabPosition;
    private int lastItemAdapterPosition;
    private final InterfaceC0031c menuCategoryChangeListener;
    private final d menuValidCategoryListener;
    private final int minimumItemAdapterPosition;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lj60/c$a;", "", "", "itemAdapterPosition", "z", "(I)I", "", "w", "()Z", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        boolean w();

        int z(int itemAdapterPosition);
    }

    /* JADX INFO: renamed from: j60.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lj60/c$c;", "", "", "prevCategoryTabPosition", "newCategoryTabPosition", "", "Z1", "(II)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface InterfaceC0031c {
        void Z1(int prevCategoryTabPosition, int newCategoryTabPosition);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lj60/c$d;", "", "", "categoryTabPosition", "", "a1", "(I)V", "T", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface d {
        void T();

        void a1(int categoryTabPosition);
    }

    public c(a aVar, InterfaceC0031c interfaceC0031c, int i, d dVar) {
        Intrinsics.checkNotNullParameter(aVar, "categoryAdapterPosition");
        Intrinsics.checkNotNullParameter(interfaceC0031c, "menuCategoryChangeListener");
        this.categoryAdapterPosition = aVar;
        this.menuCategoryChangeListener = interfaceC0031c;
        this.minimumItemAdapterPosition = i;
        this.menuValidCategoryListener = dVar;
        this.lastItemAdapterPosition = -1;
        this.lastCategoryTabPosition = -1;
        this.isDetectionEnabled = true;
    }

    @Override // j60.b.a
    public void a(int itemAdapterPosition, int lastVisibleItem) {
        d dVar;
        d dVar2;
        int i = this.lastCategoryTabPosition;
        int i2 = this.minimumItemAdapterPosition;
        if (i2 > -1 && itemAdapterPosition <= i2) {
            itemAdapterPosition = 0;
        }
        if (this.categoryAdapterPosition.w()) {
            int iZ = this.categoryAdapterPosition.z(lastVisibleItem);
            this.lastCategoryTabPosition = iZ;
            this.lastItemAdapterPosition = itemAdapterPosition;
            this.menuCategoryChangeListener.Z1(i, iZ);
            return;
        }
        if (this.lastItemAdapterPosition == itemAdapterPosition) {
            return;
        }
        int iZ2 = this.categoryAdapterPosition.z(itemAdapterPosition);
        int i3 = this.lastCategoryTabPosition;
        if (i3 == iZ2) {
            this.lastItemAdapterPosition = itemAdapterPosition;
            return;
        }
        if (iZ2 == -2 && i3 != -2 && (dVar2 = this.menuValidCategoryListener) != null) {
            dVar2.T();
        }
        if (this.lastCategoryTabPosition <= -1 && -1 < iZ2 && (dVar = this.menuValidCategoryListener) != null) {
            dVar.a1(iZ2);
        }
        int i4 = this.lastCategoryTabPosition;
        this.lastCategoryTabPosition = iZ2;
        this.lastItemAdapterPosition = itemAdapterPosition;
        if (!this.isDetectionEnabled || iZ2 < 0) {
            return;
        }
        this.menuCategoryChangeListener.Z1(i4, iZ2);
    }

    public /* synthetic */ c(a aVar, InterfaceC0031c interfaceC0031c, int i, d dVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, interfaceC0031c, (i2 & 4) != 0 ? -1 : i, (i2 & 8) != 0 ? null : dVar);
    }
}
