package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecialRequestCardEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;", "", "content", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestContentEntity;", "contentAccessibility", "buttons", "", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "image", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ImageModelEntity;", "<init>", "(Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestContentEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestContentEntity;Ljava/util/Map;Lcom/go/disney/disneycruise/athome/database/reservations/entities/ImageModelEntity;)V", "getContent", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestContentEntity;", "getContentAccessibility", "getButtons", "()Ljava/util/Map;", "getImage", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/ImageModelEntity;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class SpecialRequestCardEntity {
    public static final int $stable = 8;
    private final Map<String, AssemblyButtonModel> buttons;
    private final SpecialRequestContentEntity content;
    private final SpecialRequestContentEntity contentAccessibility;
    private final ImageModelEntity image;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpecialRequestCardEntity copy$default(SpecialRequestCardEntity specialRequestCardEntity, SpecialRequestContentEntity specialRequestContentEntity, SpecialRequestContentEntity specialRequestContentEntity2, Map map, ImageModelEntity imageModelEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            specialRequestContentEntity = specialRequestCardEntity.content;
        }
        if ((i & 2) != 0) {
            specialRequestContentEntity2 = specialRequestCardEntity.contentAccessibility;
        }
        if ((i & 4) != 0) {
            map = specialRequestCardEntity.buttons;
        }
        if ((i & 8) != 0) {
            imageModelEntity = specialRequestCardEntity.image;
        }
        return specialRequestCardEntity.copy(specialRequestContentEntity, specialRequestContentEntity2, map, imageModelEntity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpecialRequestContentEntity getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpecialRequestContentEntity getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Map<String, AssemblyButtonModel> component3() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageModelEntity getImage() {
        return this.image;
    }

    public final SpecialRequestCardEntity copy(SpecialRequestContentEntity content, SpecialRequestContentEntity contentAccessibility, Map<String, AssemblyButtonModel> buttons, ImageModelEntity image) {
        return new SpecialRequestCardEntity(content, contentAccessibility, buttons, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecialRequestCardEntity)) {
            return false;
        }
        SpecialRequestCardEntity specialRequestCardEntity = (SpecialRequestCardEntity) other;
        return Intrinsics.areEqual(this.content, specialRequestCardEntity.content) && Intrinsics.areEqual(this.contentAccessibility, specialRequestCardEntity.contentAccessibility) && Intrinsics.areEqual(this.buttons, specialRequestCardEntity.buttons) && Intrinsics.areEqual(this.image, specialRequestCardEntity.image);
    }

    public int hashCode() {
        SpecialRequestContentEntity specialRequestContentEntity = this.content;
        int iHashCode = (specialRequestContentEntity == null ? 0 : specialRequestContentEntity.hashCode()) * 31;
        SpecialRequestContentEntity specialRequestContentEntity2 = this.contentAccessibility;
        int iHashCode2 = (iHashCode + (specialRequestContentEntity2 == null ? 0 : specialRequestContentEntity2.hashCode())) * 31;
        Map<String, AssemblyButtonModel> map = this.buttons;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        ImageModelEntity imageModelEntity = this.image;
        return iHashCode3 + (imageModelEntity != null ? imageModelEntity.hashCode() : 0);
    }

    public String toString() {
        return "SpecialRequestCardEntity(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", buttons=" + this.buttons + ", image=" + this.image + ")";
    }

    public SpecialRequestCardEntity(SpecialRequestContentEntity specialRequestContentEntity, SpecialRequestContentEntity specialRequestContentEntity2, Map<String, AssemblyButtonModel> map, ImageModelEntity imageModelEntity) {
        this.content = specialRequestContentEntity;
        this.contentAccessibility = specialRequestContentEntity2;
        this.buttons = map;
        this.image = imageModelEntity;
    }

    public final SpecialRequestContentEntity getContent() {
        return this.content;
    }

    public final SpecialRequestContentEntity getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Map<String, AssemblyButtonModel> getButtons() {
        return this.buttons;
    }

    public final ImageModelEntity getImage() {
        return this.image;
    }
}
