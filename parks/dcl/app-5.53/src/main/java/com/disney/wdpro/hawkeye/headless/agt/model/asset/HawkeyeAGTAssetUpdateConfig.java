package com.disney.wdpro.hawkeye.headless.agt.model.asset;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTAssetUpdateConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "", "", "newVersion", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "typeOfAsset", "", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAsset;", "assets", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNewVersion", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "getTypeOfAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "Ljava/util/List;", "getAssets", "()Ljava/util/List;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HawkeyeAGTAssetUpdateConfig {
    private final List<HawkeyeAGTAsset> assets;
    private final String newVersion;
    private final HawkeyeAGTAssetType typeOfAsset;

    public boolean equals(Object other) {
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

    public String toString() {
        return "HawkeyeAGTAssetUpdateConfig(newVersion=" + this.newVersion + ", typeOfAsset=" + this.typeOfAsset + ", assets=" + this.assets + ')';
    }

    public HawkeyeAGTAssetUpdateConfig(String newVersion, HawkeyeAGTAssetType typeOfAsset, List<HawkeyeAGTAsset> assets) {
        Intrinsics.checkNotNullParameter(newVersion, "newVersion");
        Intrinsics.checkNotNullParameter(typeOfAsset, "typeOfAsset");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.newVersion = newVersion;
        this.typeOfAsset = typeOfAsset;
        this.assets = assets;
    }

    public final String getNewVersion() {
        return this.newVersion;
    }

    public final HawkeyeAGTAssetType getTypeOfAsset() {
        return this.typeOfAsset;
    }

    public final List<HawkeyeAGTAsset> getAssets() {
        return this.assets;
    }
}
