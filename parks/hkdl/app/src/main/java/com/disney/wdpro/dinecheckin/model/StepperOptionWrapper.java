package com.disney.wdpro.dinecheckin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dinecheckin.dine.KParcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wq.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u0019B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "Lcom/disney/wdpro/dinecheckin/dine/KParcelable;", "Lwq/f;", "option", "", "quantity", "maxQuantity", "minQuantity", "<init>", "(Lwq/f;III)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lwq/f;", "c", "()Lwq/f;", "I", "d", "()I", "h", "(I)V", "a", "g", "b", "setMinQuantity", "", "e", "()Ljava/lang/String;", "quantityString", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepperOptionWrapper implements KParcelable {
    private int maxQuantity;
    private int minQuantity;
    private final f option;
    private int quantity;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.model.StepperOptionWrapper$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper$a;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "a", "(Landroid/os/Parcel;)Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "", "size", "", "b", "(I)[Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<StepperOptionWrapper> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StepperOptionWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepperOptionWrapper(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StepperOptionWrapper[] newArray(int size) {
            return new StepperOptionWrapper[size];
        }

        private Companion() {
        }
    }

    public StepperOptionWrapper(f fVar, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(fVar, "option");
        this.option = fVar;
        this.quantity = i;
        this.maxQuantity = i2;
        this.minQuantity = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getMaxQuantity() {
        return this.maxQuantity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMinQuantity() {
        return this.minQuantity;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final f getOption() {
        return this.option;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    public final String e() {
        int i = this.quantity;
        f fVar = this.option;
        return i + " " + (i == 1 ? fVar.getSingularText() : fVar.getPluralText());
    }

    public final void g(int i) {
        this.maxQuantity = i;
    }

    public final void h(int i) {
        this.quantity = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.option);
        parcel.writeInt(this.quantity);
        parcel.writeInt(this.maxQuantity);
        parcel.writeInt(this.minQuantity);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StepperOptionWrapper(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.Option");
        this((f) serializable, parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
