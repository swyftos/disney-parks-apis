package com.disney.wdpro.dinecheckin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dinecheckin.dine.KParcelable;
import com.disney.wdpro.dinecheckin.services.checkin.model.Option;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "Lcom/disney/wdpro/dinecheckin/dine/KParcelable;", "option", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Option;", "isSelected", "", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/Option;Z)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getOption", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/Option;", "()Z", "setSelected", "(Z)V", "writeToParcel", "", "flags", "", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectableOptionWrapper implements KParcelable {
    private boolean isSelected;

    @NotNull
    private final Option option;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<SelectableOptionWrapper> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public SelectableOptionWrapper createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SelectableOptionWrapper(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public SelectableOptionWrapper[] newArray(int size) {
            return new SelectableOptionWrapper[size];
        }
    }

    public SelectableOptionWrapper(@NotNull Option option, boolean z) {
        Intrinsics.checkNotNullParameter(option, "option");
        this.option = option;
        this.isSelected = z;
    }

    @NotNull
    public final Option getOption() {
        return this.option;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    @Override // com.disney.wdpro.dinecheckin.dine.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.option);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ SelectableOptionWrapper(Option option, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(option, (i & 2) != 0 ? false : z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SelectableOptionWrapper(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.services.checkin.model.Option");
        this((Option) serializable, parcel.readByte() != 0);
    }
}
