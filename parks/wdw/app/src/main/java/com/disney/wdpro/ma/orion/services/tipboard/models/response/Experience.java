package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import com.disney.wdpro.support.dialog.p;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00017Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0081\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience;", "", "id", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience$Type;", "asset", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceAsset;", "additionalShowTimes", "", "Ljava/time/LocalTime;", "displayAdditionalShowTimes", "standby", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;", "virtualQueue", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue;", "individual", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceIndividualProduct;", "flex", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceFlexProduct;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience$Type;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceAsset;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceIndividualProduct;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceFlexProduct;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience$Type;", "getAsset", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceAsset;", "getAdditionalShowTimes", "()Ljava/util/List;", "getDisplayAdditionalShowTimes", "getStandby", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;", "getVirtualQueue", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceVirtualQueue;", "getIndividual", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceIndividualProduct;", "getFlex", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceFlexProduct;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Experience {

    @Nullable
    private final List<LocalTime> additionalShowTimes;

    @Nullable
    private final ExperienceAsset asset;

    @Nullable
    private final List<String> displayAdditionalShowTimes;

    @Nullable
    private final ExperienceFlexProduct flex;

    @Nullable
    private final String id;

    @Nullable
    private final ExperienceIndividualProduct individual;

    @Nullable
    private final ExperienceStandby standby;

    @Nullable
    private final Type type;

    @Nullable
    private final ExperienceVirtualQueue virtualQueue;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "RESTAURANT", "PARK", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT,
        RESTAURANT,
        PARK,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public Experience(@Nullable String str, @Nullable Type type, @Nullable ExperienceAsset experienceAsset, @Nullable List<LocalTime> list, @Nullable List<String> list2, @Nullable ExperienceStandby experienceStandby, @Nullable ExperienceVirtualQueue experienceVirtualQueue, @Nullable ExperienceIndividualProduct experienceIndividualProduct, @Nullable ExperienceFlexProduct experienceFlexProduct) {
        this.id = str;
        this.type = type;
        this.asset = experienceAsset;
        this.additionalShowTimes = list;
        this.displayAdditionalShowTimes = list2;
        this.standby = experienceStandby;
        this.virtualQueue = experienceVirtualQueue;
        this.individual = experienceIndividualProduct;
        this.flex = experienceFlexProduct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Experience copy$default(Experience experience, String str, Type type, ExperienceAsset experienceAsset, List list, List list2, ExperienceStandby experienceStandby, ExperienceVirtualQueue experienceVirtualQueue, ExperienceIndividualProduct experienceIndividualProduct, ExperienceFlexProduct experienceFlexProduct, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experience.id;
        }
        if ((i & 2) != 0) {
            type = experience.type;
        }
        if ((i & 4) != 0) {
            experienceAsset = experience.asset;
        }
        if ((i & 8) != 0) {
            list = experience.additionalShowTimes;
        }
        if ((i & 16) != 0) {
            list2 = experience.displayAdditionalShowTimes;
        }
        if ((i & 32) != 0) {
            experienceStandby = experience.standby;
        }
        if ((i & 64) != 0) {
            experienceVirtualQueue = experience.virtualQueue;
        }
        if ((i & 128) != 0) {
            experienceIndividualProduct = experience.individual;
        }
        if ((i & 256) != 0) {
            experienceFlexProduct = experience.flex;
        }
        ExperienceIndividualProduct experienceIndividualProduct2 = experienceIndividualProduct;
        ExperienceFlexProduct experienceFlexProduct2 = experienceFlexProduct;
        ExperienceStandby experienceStandby2 = experienceStandby;
        ExperienceVirtualQueue experienceVirtualQueue2 = experienceVirtualQueue;
        List list3 = list2;
        ExperienceAsset experienceAsset2 = experienceAsset;
        return experience.copy(str, type, experienceAsset2, list, list3, experienceStandby2, experienceVirtualQueue2, experienceIndividualProduct2, experienceFlexProduct2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExperienceAsset getAsset() {
        return this.asset;
    }

    @Nullable
    public final List<LocalTime> component4() {
        return this.additionalShowTimes;
    }

    @Nullable
    public final List<String> component5() {
        return this.displayAdditionalShowTimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ExperienceStandby getStandby() {
        return this.standby;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ExperienceVirtualQueue getVirtualQueue() {
        return this.virtualQueue;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ExperienceIndividualProduct getIndividual() {
        return this.individual;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ExperienceFlexProduct getFlex() {
        return this.flex;
    }

    @NotNull
    public final Experience copy(@Nullable String id, @Nullable Type type, @Nullable ExperienceAsset asset, @Nullable List<LocalTime> additionalShowTimes, @Nullable List<String> displayAdditionalShowTimes, @Nullable ExperienceStandby standby, @Nullable ExperienceVirtualQueue virtualQueue, @Nullable ExperienceIndividualProduct individual, @Nullable ExperienceFlexProduct flex) {
        return new Experience(id, type, asset, additionalShowTimes, displayAdditionalShowTimes, standby, virtualQueue, individual, flex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return Intrinsics.areEqual(this.id, experience.id) && this.type == experience.type && Intrinsics.areEqual(this.asset, experience.asset) && Intrinsics.areEqual(this.additionalShowTimes, experience.additionalShowTimes) && Intrinsics.areEqual(this.displayAdditionalShowTimes, experience.displayAdditionalShowTimes) && Intrinsics.areEqual(this.standby, experience.standby) && Intrinsics.areEqual(this.virtualQueue, experience.virtualQueue) && Intrinsics.areEqual(this.individual, experience.individual) && Intrinsics.areEqual(this.flex, experience.flex);
    }

    @Nullable
    public final List<LocalTime> getAdditionalShowTimes() {
        return this.additionalShowTimes;
    }

    @Nullable
    public final ExperienceAsset getAsset() {
        return this.asset;
    }

    @Nullable
    public final List<String> getDisplayAdditionalShowTimes() {
        return this.displayAdditionalShowTimes;
    }

    @Nullable
    public final ExperienceFlexProduct getFlex() {
        return this.flex;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final ExperienceIndividualProduct getIndividual() {
        return this.individual;
    }

    @Nullable
    public final ExperienceStandby getStandby() {
        return this.standby;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final ExperienceVirtualQueue getVirtualQueue() {
        return this.virtualQueue;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type == null ? 0 : type.hashCode())) * 31;
        ExperienceAsset experienceAsset = this.asset;
        int iHashCode3 = (iHashCode2 + (experienceAsset == null ? 0 : experienceAsset.hashCode())) * 31;
        List<LocalTime> list = this.additionalShowTimes;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.displayAdditionalShowTimes;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ExperienceStandby experienceStandby = this.standby;
        int iHashCode6 = (iHashCode5 + (experienceStandby == null ? 0 : experienceStandby.hashCode())) * 31;
        ExperienceVirtualQueue experienceVirtualQueue = this.virtualQueue;
        int iHashCode7 = (iHashCode6 + (experienceVirtualQueue == null ? 0 : experienceVirtualQueue.hashCode())) * 31;
        ExperienceIndividualProduct experienceIndividualProduct = this.individual;
        int iHashCode8 = (iHashCode7 + (experienceIndividualProduct == null ? 0 : experienceIndividualProduct.hashCode())) * 31;
        ExperienceFlexProduct experienceFlexProduct = this.flex;
        return iHashCode8 + (experienceFlexProduct != null ? experienceFlexProduct.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Experience(id=" + this.id + ", type=" + this.type + ", asset=" + this.asset + ", additionalShowTimes=" + this.additionalShowTimes + ", displayAdditionalShowTimes=" + this.displayAdditionalShowTimes + ", standby=" + this.standby + ", virtualQueue=" + this.virtualQueue + ", individual=" + this.individual + ", flex=" + this.flex + ")";
    }
}
