package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003J]\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/disney/hkdlcore/data/model/Collectible;", C4Constants.LogDomain.DEFAULT, "name", C4Constants.LogDomain.DEFAULT, "type", "displayStartDateTime", "Ljava/util/Date;", "displayEndDateTime", "collectStartDateTime", "collectEndDateTime", "metadata", "Lcom/disney/hkdlcore/data/model/CollectibleMetadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Lcom/disney/hkdlcore/data/model/CollectibleMetadata;)V", "getName", "()Ljava/lang/String;", "getType", "getDisplayStartDateTime", "()Ljava/util/Date;", "getDisplayEndDateTime", "getCollectStartDateTime", "getCollectEndDateTime", "getMetadata", "()Lcom/disney/hkdlcore/data/model/CollectibleMetadata;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Collectible {
    public static final int $stable = 8;
    private final Date collectEndDateTime;
    private final Date collectStartDateTime;
    private final Date displayEndDateTime;
    private final Date displayStartDateTime;
    private final CollectibleMetadata metadata;
    private final String name;
    private final String type;

    public Collectible(String str, String str2, Date date, Date date2, Date date3, Date date4, CollectibleMetadata collectibleMetadata) {
        this.name = str;
        this.type = str2;
        this.displayStartDateTime = date;
        this.displayEndDateTime = date2;
        this.collectStartDateTime = date3;
        this.collectEndDateTime = date4;
        this.metadata = collectibleMetadata;
    }

    public static /* synthetic */ Collectible copy$default(Collectible collectible, String str, String str2, Date date, Date date2, Date date3, Date date4, CollectibleMetadata collectibleMetadata, int i, Object obj) {
        if ((i & 1) != 0) {
            str = collectible.name;
        }
        if ((i & 2) != 0) {
            str2 = collectible.type;
        }
        if ((i & 4) != 0) {
            date = collectible.displayStartDateTime;
        }
        if ((i & 8) != 0) {
            date2 = collectible.displayEndDateTime;
        }
        if ((i & 16) != 0) {
            date3 = collectible.collectStartDateTime;
        }
        if ((i & 32) != 0) {
            date4 = collectible.collectEndDateTime;
        }
        if ((i & 64) != 0) {
            collectibleMetadata = collectible.metadata;
        }
        Date date5 = date4;
        CollectibleMetadata collectibleMetadata2 = collectibleMetadata;
        Date date6 = date3;
        Date date7 = date;
        return collectible.copy(str, str2, date7, date2, date6, date5, collectibleMetadata2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getDisplayStartDateTime() {
        return this.displayStartDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getDisplayEndDateTime() {
        return this.displayEndDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getCollectStartDateTime() {
        return this.collectStartDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getCollectEndDateTime() {
        return this.collectEndDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CollectibleMetadata getMetadata() {
        return this.metadata;
    }

    public final Collectible copy(String name, String type, Date displayStartDateTime, Date displayEndDateTime, Date collectStartDateTime, Date collectEndDateTime, CollectibleMetadata metadata) {
        return new Collectible(name, type, displayStartDateTime, displayEndDateTime, collectStartDateTime, collectEndDateTime, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Collectible)) {
            return false;
        }
        Collectible collectible = (Collectible) other;
        return Intrinsics.areEqual(this.name, collectible.name) && Intrinsics.areEqual(this.type, collectible.type) && Intrinsics.areEqual(this.displayStartDateTime, collectible.displayStartDateTime) && Intrinsics.areEqual(this.displayEndDateTime, collectible.displayEndDateTime) && Intrinsics.areEqual(this.collectStartDateTime, collectible.collectStartDateTime) && Intrinsics.areEqual(this.collectEndDateTime, collectible.collectEndDateTime) && Intrinsics.areEqual(this.metadata, collectible.metadata);
    }

    public final Date getCollectEndDateTime() {
        return this.collectEndDateTime;
    }

    public final Date getCollectStartDateTime() {
        return this.collectStartDateTime;
    }

    public final Date getDisplayEndDateTime() {
        return this.displayEndDateTime;
    }

    public final Date getDisplayStartDateTime() {
        return this.displayStartDateTime;
    }

    public final CollectibleMetadata getMetadata() {
        return this.metadata;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Date date = this.displayStartDateTime;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.displayEndDateTime;
        int iHashCode4 = (iHashCode3 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.collectStartDateTime;
        int iHashCode5 = (iHashCode4 + (date3 == null ? 0 : date3.hashCode())) * 31;
        Date date4 = this.collectEndDateTime;
        int iHashCode6 = (iHashCode5 + (date4 == null ? 0 : date4.hashCode())) * 31;
        CollectibleMetadata collectibleMetadata = this.metadata;
        return iHashCode6 + (collectibleMetadata != null ? collectibleMetadata.hashCode() : 0);
    }

    public String toString() {
        return "Collectible(name=" + this.name + ", type=" + this.type + ", displayStartDateTime=" + this.displayStartDateTime + ", displayEndDateTime=" + this.displayEndDateTime + ", collectStartDateTime=" + this.collectStartDateTime + ", collectEndDateTime=" + this.collectEndDateTime + ", metadata=" + this.metadata + ")";
    }
}
