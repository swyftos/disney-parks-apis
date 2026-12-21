package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Name;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResProfileEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ResProfileEntity;", "", AnalyticsConstants.EVENT_ID, "", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lcom/go/disney/disneycruise/athome/model/reservation/Name;", "avatar", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/AvatarEntity;", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/Name;Lcom/go/disney/disneycruise/athome/database/reservations/entities/AvatarEntity;)V", "getId", "()Ljava/lang/String;", "getName", "()Lcom/go/disney/disneycruise/athome/model/reservation/Name;", "getAvatar", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/AvatarEntity;", "toResProfile", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final /* data */ class ResProfileEntity {
    private final AvatarEntity avatar;
    private final String id;
    private final Name name;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ ResProfileEntity copy$default(ResProfileEntity resProfileEntity, String str, Name name, AvatarEntity avatarEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resProfileEntity.id;
        }
        if ((i & 2) != 0) {
            name = resProfileEntity.name;
        }
        if ((i & 4) != 0) {
            avatarEntity = resProfileEntity.avatar;
        }
        return resProfileEntity.copy(str, name, avatarEntity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Name getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AvatarEntity getAvatar() {
        return this.avatar;
    }

    public final ResProfileEntity copy(String id, Name name, AvatarEntity avatar) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        return new ResProfileEntity(id, name, avatar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResProfileEntity)) {
            return false;
        }
        ResProfileEntity resProfileEntity = (ResProfileEntity) other;
        return Intrinsics.areEqual(this.id, resProfileEntity.id) && Intrinsics.areEqual(this.name, resProfileEntity.name) && Intrinsics.areEqual(this.avatar, resProfileEntity.avatar);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Name name = this.name;
        int iHashCode2 = (iHashCode + (name == null ? 0 : name.hashCode())) * 31;
        AvatarEntity avatarEntity = this.avatar;
        return iHashCode2 + (avatarEntity != null ? avatarEntity.hashCode() : 0);
    }

    public String toString() {
        return "ResProfileEntity(id=" + this.id + ", name=" + this.name + ", avatar=" + this.avatar + ")";
    }

    public ResProfileEntity(String str, Name name, AvatarEntity avatarEntity) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
        this.id = str;
        this.name = name;
        this.avatar = avatarEntity;
    }

    public final String getId() {
        return this.id;
    }

    public final Name getName() {
        return this.name;
    }

    public final AvatarEntity getAvatar() {
        return this.avatar;
    }

    public final ResProfile toResProfile() {
        Gson gson = new Gson();
        Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, this), ResProfile.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (ResProfile) objFromJson;
    }

    /* JADX INFO: compiled from: ResProfileEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ResProfileEntity$Companion;", "", "<init>", "()V", "fromResProfile", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ResProfileEntity;", "resProfile", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ResProfileEntity fromResProfile(ResProfile resProfile) {
            Intrinsics.checkNotNullParameter(resProfile, "resProfile");
            Gson gson = new Gson();
            Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, resProfile), ResProfileEntity.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (ResProfileEntity) objFromJson;
        }
    }
}
