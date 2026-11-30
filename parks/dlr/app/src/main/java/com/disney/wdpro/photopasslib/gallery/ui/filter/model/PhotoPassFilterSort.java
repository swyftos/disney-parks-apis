package com.disney.wdpro.photopasslib.gallery.ui.filter.model;

import com.disney.wdpro.photopasslib.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort, still in use, count: 1, list:
  (r0v0 com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort) from 0x002c: SPUT (r0v0 com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort) com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort.DEFAULT_VALUE com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;", "", "sortNameRes", "", "<init>", "(Ljava/lang/String;II)V", "getSortNameRes", "()I", "NEWEST_FIRST", "OLDEST_FIRST", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassFilterSort {
    NEWEST_FIRST(R.string.pp_newest_first),
    OLDEST_FIRST(R.string.pp_oldest_first);

    private final int sortNameRes;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final PhotoPassFilterSort DEFAULT_VALUE = new PhotoPassFilterSort(R.string.pp_newest_first);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\n\u0010\u000b\u001a\u00020\n*\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort$Companion;", "", "<init>", "()V", "DEFAULT_VALUE", "Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;", "getDEFAULT_VALUE", "()Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;", "toFilterSortValue", "showNewestFirst", "", "toBoolValue", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotoPassFilterSort getDEFAULT_VALUE() {
            return PhotoPassFilterSort.DEFAULT_VALUE;
        }

        public final boolean toBoolValue(@NotNull PhotoPassFilterSort photoPassFilterSort) {
            Intrinsics.checkNotNullParameter(photoPassFilterSort, "<this>");
            return photoPassFilterSort == PhotoPassFilterSort.NEWEST_FIRST;
        }

        @NotNull
        public final PhotoPassFilterSort toFilterSortValue(boolean showNewestFirst) {
            return showNewestFirst ? PhotoPassFilterSort.NEWEST_FIRST : PhotoPassFilterSort.OLDEST_FIRST;
        }

        private Companion() {
        }
    }

    static {
    }

    private PhotoPassFilterSort(int i) {
        super(str, i);
        this.sortNameRes = i;
    }

    @NotNull
    public static EnumEntries<PhotoPassFilterSort> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPassFilterSort valueOf(String str) {
        return (PhotoPassFilterSort) Enum.valueOf(PhotoPassFilterSort.class, str);
    }

    public static PhotoPassFilterSort[] values() {
        return (PhotoPassFilterSort[]) $VALUES.clone();
    }

    public final int getSortNameRes() {
        return this.sortNameRes;
    }
}
