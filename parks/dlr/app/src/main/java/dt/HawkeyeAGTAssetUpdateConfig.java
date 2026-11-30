package dt;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: dt.c, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ldt/c;", StringUtils.EMPTY, StringUtils.EMPTY, "newVersion", "Ldt/b;", "typeOfAsset", StringUtils.EMPTY, "Ldt/a;", "assets", "<init>", "(Ljava/lang/String;Ldt/b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Ldt/b;", "c", "()Ldt/b;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeAGTAssetUpdateConfig {

    @NotNull
    private final List<HawkeyeAGTAsset> assets;

    @NotNull
    private final String newVersion;

    @NotNull
    private final b typeOfAsset;

    public HawkeyeAGTAssetUpdateConfig(@NotNull String str, @NotNull b bVar, @NotNull List<HawkeyeAGTAsset> list) {
        Intrinsics.checkNotNullParameter(str, "newVersion");
        Intrinsics.checkNotNullParameter(bVar, "typeOfAsset");
        Intrinsics.checkNotNullParameter(list, "assets");
        this.newVersion = str;
        this.typeOfAsset = bVar;
        this.assets = list;
    }

    @NotNull
    public final List<HawkeyeAGTAsset> a() {
        return this.assets;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNewVersion() {
        return this.newVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getTypeOfAsset() {
        return this.typeOfAsset;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeAGTAssetUpdateConfig)) {
            return false;
        }
        HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig = (HawkeyeAGTAssetUpdateConfig) other;
        return Intrinsics.areEqual(this.newVersion, hawkeyeAGTAssetUpdateConfig.newVersion) && this.typeOfAsset == hawkeyeAGTAssetUpdateConfig.typeOfAsset && Intrinsics.areEqual(this.assets, hawkeyeAGTAssetUpdateConfig.assets);
    }

    public int hashCode() {
        return (((this.newVersion.hashCode() * 31) + this.typeOfAsset.hashCode()) * 31) + this.assets.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeAGTAssetUpdateConfig(newVersion=" + this.newVersion + ", typeOfAsset=" + this.typeOfAsset + ", assets=" + this.assets + ")";
    }
}
