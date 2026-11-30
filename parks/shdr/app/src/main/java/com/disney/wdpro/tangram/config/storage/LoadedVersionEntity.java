package com.disney.wdpro.tangram.config.storage;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/tangram/config/storage/LoadedVersionEntity;", "", "rawKey", "", "code", "", "md5", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawKey", "()Ljava/lang/String;", "getCode", "()I", "getMd5", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LoadedVersionEntity {
    private final int code;
    private final String md5;
    private final String rawKey;

    public LoadedVersionEntity() {
        this(null, 0, null, 7, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadedVersionEntity(String rawKey) {
        this(rawKey, 0, null, 6, null);
        Intrinsics.checkNotNullParameter(rawKey, "rawKey");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadedVersionEntity(String rawKey, int i) {
        this(rawKey, i, null, 4, null);
        Intrinsics.checkNotNullParameter(rawKey, "rawKey");
    }

    public LoadedVersionEntity(String rawKey, int i, String md5) {
        Intrinsics.checkNotNullParameter(rawKey, "rawKey");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.rawKey = rawKey;
        this.code = i;
        this.md5 = md5;
    }

    public /* synthetic */ LoadedVersionEntity(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2);
    }

    public static /* synthetic */ LoadedVersionEntity copy$default(LoadedVersionEntity loadedVersionEntity, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = loadedVersionEntity.rawKey;
        }
        if ((i2 & 2) != 0) {
            i = loadedVersionEntity.code;
        }
        if ((i2 & 4) != 0) {
            str2 = loadedVersionEntity.md5;
        }
        return loadedVersionEntity.copy(str, i, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRawKey() {
        return this.rawKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    public final LoadedVersionEntity copy(String rawKey, int code, String md5) {
        Intrinsics.checkNotNullParameter(rawKey, "rawKey");
        Intrinsics.checkNotNullParameter(md5, "md5");
        return new LoadedVersionEntity(rawKey, code, md5);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadedVersionEntity)) {
            return false;
        }
        LoadedVersionEntity loadedVersionEntity = (LoadedVersionEntity) other;
        return Intrinsics.areEqual(this.rawKey, loadedVersionEntity.rawKey) && this.code == loadedVersionEntity.code && Intrinsics.areEqual(this.md5, loadedVersionEntity.md5);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getRawKey() {
        return this.rawKey;
    }

    public int hashCode() {
        return (((this.rawKey.hashCode() * 31) + Integer.hashCode(this.code)) * 31) + this.md5.hashCode();
    }

    public String toString() {
        return "LoadedVersionEntity(rawKey=" + this.rawKey + ", code=" + this.code + ", md5=" + this.md5 + ")";
    }
}
