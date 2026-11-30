package ss;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ss.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lss/a;", StringUtils.EMPTY, StringUtils.EMPTY, "categoryId", StringUtils.EMPTY, "Lss/a$a;", "themeAssets", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMbpThemeCategory {

    @NotNull
    private final String categoryId;

    @NotNull
    private final List<HawkeyeMbpThemeAsset> themeAssets;

    /* JADX INFO: renamed from: ss.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lss/a$a;", StringUtils.EMPTY, StringUtils.EMPTY, "id", StringUtils.EMPTY, "lightSequence", "<init>", "(Ljava/lang/String;[B)V", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", StringUtils.EMPTY, "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "a", "[B", "b", "()[B", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpThemeAsset {

        @NotNull
        private final String id;

        @NotNull
        private final byte[] lightSequence;

        public HawkeyeMbpThemeAsset(@NotNull String str, @NotNull byte[] bArr) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(bArr, "lightSequence");
            this.id = str;
            this.lightSequence = bArr;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final byte[] getLightSequence() {
            return this.lightSequence;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(HawkeyeMbpThemeAsset.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.domain.theme.model.HawkeyeMbpThemeCategory.HawkeyeMbpThemeAsset");
            HawkeyeMbpThemeAsset hawkeyeMbpThemeAsset = (HawkeyeMbpThemeAsset) other;
            return Intrinsics.areEqual(this.id, hawkeyeMbpThemeAsset.id) && Arrays.equals(this.lightSequence, hawkeyeMbpThemeAsset.lightSequence);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + Arrays.hashCode(this.lightSequence);
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpThemeAsset(id=" + this.id + ", lightSequence=" + Arrays.toString(this.lightSequence) + ")";
        }
    }

    public HawkeyeMbpThemeCategory(@NotNull String str, @NotNull List<HawkeyeMbpThemeAsset> list) {
        Intrinsics.checkNotNullParameter(str, "categoryId");
        Intrinsics.checkNotNullParameter(list, "themeAssets");
        this.categoryId = str;
        this.themeAssets = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final List<HawkeyeMbpThemeAsset> b() {
        return this.themeAssets;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpThemeCategory)) {
            return false;
        }
        HawkeyeMbpThemeCategory hawkeyeMbpThemeCategory = (HawkeyeMbpThemeCategory) other;
        return Intrinsics.areEqual(this.categoryId, hawkeyeMbpThemeCategory.categoryId) && Intrinsics.areEqual(this.themeAssets, hawkeyeMbpThemeCategory.themeAssets);
    }

    public int hashCode() {
        return (this.categoryId.hashCode() * 31) + this.themeAssets.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeMbpThemeCategory(categoryId=" + this.categoryId + ", themeAssets=" + this.themeAssets + ")";
    }
}
