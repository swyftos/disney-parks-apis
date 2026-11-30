package com.disney.wdpro.hawkeye.domain;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0004,#\u0010)B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u001a\u0010 \u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeSimpleGuest;", "simpleGuest", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;", "mediaLinkStatus", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;", "availableProductTypes", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$d;", StringUtils.EMPTY, "mediaTypeCounter", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeSimpleGuest;Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;Ljava/util/List;Ljava/util/Map;)V", StringUtils.EMPTY, "e", "()Z", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeSimpleGuest;", "d", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeSimpleGuest;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;", "Ljava/util/List;", "a", "()Ljava/util/List;", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "Companion", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeHubGuest implements Parcelable {

    @NotNull
    private final List<c> availableProductTypes;

    @NotNull
    private final e mediaLinkStatus;

    @NotNull
    private final Map<d, Integer> mediaTypeCounter;

    @NotNull
    private final HawkeyeSimpleGuest simpleGuest;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<HawkeyeHubGuest> CREATOR = new b();

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "guestSwid", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HawkeyeHubGuest a(@NotNull String guestSwid) {
            Intrinsics.checkNotNullParameter(guestSwid, "guestSwid");
            return new HawkeyeHubGuest(new HawkeyeSimpleGuest(guestSwid, StringUtils.EMPTY, HawkeyeGuest.b.PRIMARY, null), e.NO_MEDIA_LINKED, CollectionsKt.emptyList(), MapsKt.emptyMap());
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<HawkeyeHubGuest> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeHubGuest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            HawkeyeSimpleGuest hawkeyeSimpleGuestCreateFromParcel = HawkeyeSimpleGuest.CREATOR.createFromParcel(parcel);
            e eVarValueOf = e.valueOf(parcel.readString());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(c.valueOf(parcel.readString()));
            }
            int i3 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashMap.put(d.valueOf(parcel.readString()), Integer.valueOf(parcel.readInt()));
            }
            return new HawkeyeHubGuest(hawkeyeSimpleGuestCreateFromParcel, eVarValueOf, arrayList, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeHubGuest[] newArray(int i) {
            return new HawkeyeHubGuest[i];
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;", StringUtils.EMPTY, StringUtils.EMPTY, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "MAGIC_BAND_PLUS", "MAGIC_BAND", "ADMISSION_CARD", "MAIN_ENTRANCE_PASS", "PIN", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum c {
        MAGIC_BAND_PLUS("BAND_PLUSES"),
        MAGIC_BAND("BANDS"),
        ADMISSION_CARD("ADMISSION_CARDS"),
        MAIN_ENTRANCE_PASS("MAIN_ENTRANCE_CARDS"),
        PIN("PIN");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        c(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$d;", StringUtils.EMPTY, StringUtils.EMPTY, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "MAGIC_BAND_PLUS", "MAGIC_BAND", "ADMISSION_CARD", "MAIN_ENTRANCE_PASS", "UNKNOWN", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum d {
        MAGIC_BAND_PLUS("BAND_PLUS"),
        MAGIC_BAND("BAND"),
        ADMISSION_CARD("CARD"),
        MAIN_ENTRANCE_PASS("CAST_CARD"),
        UNKNOWN("OTHER");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        d(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;", StringUtils.EMPTY, StringUtils.EMPTY, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "NO_MEDIA_LINKED", "MB_PLUS_LINKED_PAIRED", "MB_PLUS_LINKED_NOT_PAIRED", "VIEW_MAGIC_BAND", "VIEW_ADMISSION_CARD", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum e {
        NO_MEDIA_LINKED("LINK"),
        MB_PLUS_LINKED_PAIRED("MB_PLUS_LINKED_PAIRED"),
        MB_PLUS_LINKED_NOT_PAIRED("MB_PLUS_LINKED_NOT_PAIRED"),
        VIEW_MAGIC_BAND("VIEW_MAGICBAND"),
        VIEW_ADMISSION_CARD("VIEW_ADMISSION_CARD");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        e(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HawkeyeHubGuest(@NotNull HawkeyeSimpleGuest hawkeyeSimpleGuest, @NotNull e eVar, @NotNull List<? extends c> list, @NotNull Map<d, Integer> map) {
        Intrinsics.checkNotNullParameter(hawkeyeSimpleGuest, "simpleGuest");
        Intrinsics.checkNotNullParameter(eVar, "mediaLinkStatus");
        Intrinsics.checkNotNullParameter(list, "availableProductTypes");
        Intrinsics.checkNotNullParameter(map, "mediaTypeCounter");
        this.simpleGuest = hawkeyeSimpleGuest;
        this.mediaLinkStatus = eVar;
        this.availableProductTypes = list;
        this.mediaTypeCounter = map;
    }

    @NotNull
    public final List<c> a() {
        return this.availableProductTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getMediaLinkStatus() {
        return this.mediaLinkStatus;
    }

    @NotNull
    public final Map<d, Integer> c() {
        return this.mediaTypeCounter;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeSimpleGuest getSimpleGuest() {
        return this.simpleGuest;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean e() {
        return this.simpleGuest.d();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeHubGuest)) {
            return false;
        }
        HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) other;
        return Intrinsics.areEqual(this.simpleGuest, hawkeyeHubGuest.simpleGuest) && this.mediaLinkStatus == hawkeyeHubGuest.mediaLinkStatus && Intrinsics.areEqual(this.availableProductTypes, hawkeyeHubGuest.availableProductTypes) && Intrinsics.areEqual(this.mediaTypeCounter, hawkeyeHubGuest.mediaTypeCounter);
    }

    public int hashCode() {
        return (((((this.simpleGuest.hashCode() * 31) + this.mediaLinkStatus.hashCode()) * 31) + this.availableProductTypes.hashCode()) * 31) + this.mediaTypeCounter.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeHubGuest(simpleGuest=" + this.simpleGuest + ", mediaLinkStatus=" + this.mediaLinkStatus + ", availableProductTypes=" + this.availableProductTypes + ", mediaTypeCounter=" + this.mediaTypeCounter + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.simpleGuest.writeToParcel(dest, flags);
        dest.writeString(this.mediaLinkStatus.name());
        List<c> list = this.availableProductTypes;
        dest.writeInt(list.size());
        Iterator<c> it = list.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next().name());
        }
        Map<d, Integer> map = this.mediaTypeCounter;
        dest.writeInt(map.size());
        for (Map.Entry<d, Integer> entry : map.entrySet()) {
            dest.writeString(entry.getKey().name());
            dest.writeInt(entry.getValue().intValue());
        }
    }
}
