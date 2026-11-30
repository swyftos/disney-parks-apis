package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "", "id", "", "name", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getId", "()Ljava/lang/String;", "getName", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-avatar_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MAAvatarDTO {
    private final MAAssetType asset;
    private final String id;
    private final String name;

    public MAAvatarDTO(String str, String str2, MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(mAAssetType, "asset");
        this.id = str;
        this.name = str2;
        this.asset = mAAssetType;
    }

    public static /* synthetic */ MAAvatarDTO copy$default(MAAvatarDTO mAAvatarDTO, String str, String str2, MAAssetType mAAssetType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAAvatarDTO.id;
        }
        if ((i & 2) != 0) {
            str2 = mAAvatarDTO.name;
        }
        if ((i & 4) != 0) {
            mAAssetType = mAAvatarDTO.asset;
        }
        return mAAvatarDTO.copy(str, str2, mAAssetType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getAsset() {
        return this.asset;
    }

    public final MAAvatarDTO copy(String id, String name, MAAssetType asset) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(asset, "asset");
        return new MAAvatarDTO(id, name, asset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAAvatarDTO)) {
            return false;
        }
        MAAvatarDTO mAAvatarDTO = (MAAvatarDTO) other;
        return Intrinsics.areEqual(this.id, mAAvatarDTO.id) && Intrinsics.areEqual(this.name, mAAvatarDTO.name) && Intrinsics.areEqual(this.asset, mAAvatarDTO.asset);
    }

    public final MAAssetType getAsset() {
        return this.asset;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.asset.hashCode();
    }

    public String toString() {
        return "MAAvatarDTO(id=" + this.id + ", name=" + this.name + ", asset=" + this.asset + ")";
    }
}
