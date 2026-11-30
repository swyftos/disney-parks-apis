package com.microblink.blinkcard.entities.util;

import android.content.Intent;
import android.os.Parcel;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.intent.BaseIntentTransferable;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract class IntentTransferableEntity<E extends Entity> extends BaseIntentTransferable<IntentTransferableEntity<E>> {
    private Entity IlIllIlIIl;

    public IntentTransferableEntity(E e) {
        if (e == null) {
            throw new IllegalArgumentException("Entity must not be null!");
        }
        this.IlIllIlIIl = e;
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable
    protected final void llIIlIlIIl(BaseIntentTransferable baseIntentTransferable) {
        IntentTransferableEntity intentTransferableEntity = (IntentTransferableEntity) baseIntentTransferable;
        Entity entity = this.IlIllIlIIl;
        if (entity == null) {
            this.IlIllIlIIl = intentTransferableEntity.IlIllIlIIl;
        } else {
            entity.consumeResultFrom(intentTransferableEntity.IlIllIlIIl);
        }
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable, com.microblink.blinkcard.intent.MBIntentTransferable
    public void saveToIntent(Intent intent) {
        if (this.IlIllIlIIl == null) {
            throw new IllegalStateException("Unable to save wrapper without entity!");
        }
        super.saveToIntent(intent);
    }

    @Override // com.microblink.blinkcard.intent.BaseIntentTransferable, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Entity entity = this.IlIllIlIIl;
        if (entity == null) {
            throw new IllegalStateException("Unable to parcelize wrapper without entity!");
        }
        parcel.writeParcelable(entity, i);
        super.writeToParcel(parcel, i);
    }
}
