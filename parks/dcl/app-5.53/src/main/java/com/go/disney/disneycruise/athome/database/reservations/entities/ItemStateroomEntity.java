package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.ItemStateroom;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemStateroomEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003Jn\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ItemStateroomEntity;", "", "cabinCategory", "", "deck", "location", "modifiable", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "number", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/athome/model/reservation/Media;", "medias", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/MediasEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/Media;Lcom/go/disney/disneycruise/athome/database/reservations/entities/MediasEntity;)V", "getCabinCategory", "()Ljava/lang/String;", "getDeck", "getLocation", "getModifiable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getName", "getNumber", "getMedia", "()Lcom/go/disney/disneycruise/athome/model/reservation/Media;", "getMedias", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/MediasEntity;", "toItemStateroom", "Lcom/go/disney/disneycruise/athome/model/reservation/ItemStateroom;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/Media;Lcom/go/disney/disneycruise/athome/database/reservations/entities/MediasEntity;)Lcom/go/disney/disneycruise/athome/database/reservations/entities/ItemStateroomEntity;", "equals", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final /* data */ class ItemStateroomEntity {
    public static final int $stable = 8;
    private final String cabinCategory;
    private final String deck;
    private final String location;
    private final Media media;
    private final MediasEntity medias;
    private final Boolean modifiable;
    private final String name;
    private final String number;

    public static /* synthetic */ ItemStateroomEntity copy$default(ItemStateroomEntity itemStateroomEntity, String str, String str2, String str3, Boolean bool, String str4, String str5, Media media, MediasEntity mediasEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = itemStateroomEntity.cabinCategory;
        }
        if ((i & 2) != 0) {
            str2 = itemStateroomEntity.deck;
        }
        if ((i & 4) != 0) {
            str3 = itemStateroomEntity.location;
        }
        if ((i & 8) != 0) {
            bool = itemStateroomEntity.modifiable;
        }
        if ((i & 16) != 0) {
            str4 = itemStateroomEntity.name;
        }
        if ((i & 32) != 0) {
            str5 = itemStateroomEntity.number;
        }
        if ((i & 64) != 0) {
            media = itemStateroomEntity.media;
        }
        if ((i & 128) != 0) {
            mediasEntity = itemStateroomEntity.medias;
        }
        Media media2 = media;
        MediasEntity mediasEntity2 = mediasEntity;
        String str6 = str4;
        String str7 = str5;
        return itemStateroomEntity.copy(str, str2, str3, bool, str6, str7, media2, mediasEntity2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCabinCategory() {
        return this.cabinCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeck() {
        return this.deck;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getModifiable() {
        return this.modifiable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MediasEntity getMedias() {
        return this.medias;
    }

    public final ItemStateroomEntity copy(String cabinCategory, String deck, String location, Boolean modifiable, String name, String number, Media media, MediasEntity medias) {
        return new ItemStateroomEntity(cabinCategory, deck, location, modifiable, name, number, media, medias);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemStateroomEntity)) {
            return false;
        }
        ItemStateroomEntity itemStateroomEntity = (ItemStateroomEntity) other;
        return Intrinsics.areEqual(this.cabinCategory, itemStateroomEntity.cabinCategory) && Intrinsics.areEqual(this.deck, itemStateroomEntity.deck) && Intrinsics.areEqual(this.location, itemStateroomEntity.location) && Intrinsics.areEqual(this.modifiable, itemStateroomEntity.modifiable) && Intrinsics.areEqual(this.name, itemStateroomEntity.name) && Intrinsics.areEqual(this.number, itemStateroomEntity.number) && Intrinsics.areEqual(this.media, itemStateroomEntity.media) && Intrinsics.areEqual(this.medias, itemStateroomEntity.medias);
    }

    public int hashCode() {
        String str = this.cabinCategory;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deck;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.location;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.modifiable;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.number;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Media media = this.media;
        int iHashCode7 = (iHashCode6 + (media == null ? 0 : media.hashCode())) * 31;
        MediasEntity mediasEntity = this.medias;
        return iHashCode7 + (mediasEntity != null ? mediasEntity.hashCode() : 0);
    }

    public String toString() {
        return "ItemStateroomEntity(cabinCategory=" + this.cabinCategory + ", deck=" + this.deck + ", location=" + this.location + ", modifiable=" + this.modifiable + ", name=" + this.name + ", number=" + this.number + ", media=" + this.media + ", medias=" + this.medias + ")";
    }

    public ItemStateroomEntity(String str, String str2, String str3, Boolean bool, String str4, String str5, Media media, MediasEntity mediasEntity) {
        this.cabinCategory = str;
        this.deck = str2;
        this.location = str3;
        this.modifiable = bool;
        this.name = str4;
        this.number = str5;
        this.media = media;
        this.medias = mediasEntity;
    }

    public final String getCabinCategory() {
        return this.cabinCategory;
    }

    public final String getDeck() {
        return this.deck;
    }

    public final String getLocation() {
        return this.location;
    }

    public final Boolean getModifiable() {
        return this.modifiable;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNumber() {
        return this.number;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final MediasEntity getMedias() {
        return this.medias;
    }

    public final ItemStateroom toItemStateroom() {
        Gson gson = new Gson();
        Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, this), ItemStateroom.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (ItemStateroom) objFromJson;
    }
}
