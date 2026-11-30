package fu;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.l, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0010%J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001d¨\u0006&"}, d2 = {"Lfu/l;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "d", "displayName", "b", "favoriteCharacterId", "c", "Lfu/l$b;", "status", "Lfu/l$b;", "f", "()Lfu/l$b;", StringUtils.EMPTY, "Lfu/x;", "products", "Ljava/util/List;", "getProducts", "()Ljava/util/List;", StringUtils.EMPTY, "mediaCount", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "Lfu/l$a;", "displayCategories", "a", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Guest {

    @Nullable
    private final List<a> displayCategories;

    @Nullable
    private final String displayName;

    @Nullable
    private final String favoriteCharacterId;

    @Nullable
    private final String id;

    @Nullable
    private final Map<String, Integer> mediaCount;

    @Nullable
    private final List<Product> products;

    @Nullable
    private final b status;

    /* JADX INFO: renamed from: fu.l$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lfu/l$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "BAND_PLUSES", "BANDS", "ADMISSION_CARDS", "MAIN_ENTRANCE_CARDS", "PIN", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        BAND_PLUSES,
        BANDS,
        ADMISSION_CARDS,
        MAIN_ENTRANCE_CARDS,
        PIN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: fu.l$b */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lfu/l$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "LINK", "VIEW_MAGICBAND_PLUS", "VIEW_MAGICBAND", "VIEW_ADMISSION_CARD", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        LINK,
        VIEW_MAGICBAND_PLUS,
        VIEW_MAGICBAND,
        VIEW_ADMISSION_CARD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Nullable
    public final List<a> a() {
        return this.displayCategories;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFavoriteCharacterId() {
        return this.favoriteCharacterId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Map<String, Integer> e() {
        return this.mediaCount;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guest)) {
            return false;
        }
        Guest guest = (Guest) other;
        return Intrinsics.areEqual(this.id, guest.id) && Intrinsics.areEqual(this.displayName, guest.displayName) && Intrinsics.areEqual(this.favoriteCharacterId, guest.favoriteCharacterId) && this.status == guest.status && Intrinsics.areEqual(this.products, guest.products) && Intrinsics.areEqual(this.mediaCount, guest.mediaCount) && Intrinsics.areEqual(this.displayCategories, guest.displayCategories);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final b getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.favoriteCharacterId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        b bVar = this.status;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        List<Product> list = this.products;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Integer> map = this.mediaCount;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        List<a> list2 = this.displayCategories;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Guest(id=" + this.id + ", displayName=" + this.displayName + ", favoriteCharacterId=" + this.favoriteCharacterId + ", status=" + this.status + ", products=" + this.products + ", mediaCount=" + this.mediaCount + ", displayCategories=" + this.displayCategories + ")";
    }
}
