package com.disney.wdpro.dinecheckin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.monitor.ParcelExtKt;
import com.disney.wdpro.dinecheckin.dine.KParcelable;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B5\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "Lcom/disney/wdpro/dinecheckin/dine/KParcelable;", "options", "Ljava/util/LinkedHashMap;", "", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "Lkotlin/collections/LinkedHashMap;", "optionsShown", "", "<init>", "(Ljava/util/LinkedHashMap;Z)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getOptions", "()Ljava/util/LinkedHashMap;", "getOptionsShown", "()Z", "setOptionsShown", "(Z)V", "writeToParcel", "", "flags", "", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepperOptionWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepperOptionWrapper.kt\ncom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper\n+ 2 ParcelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelExtKt\n*L\n1#1,74:1\n66#2,9:75\n*S KotlinDebug\n*F\n+ 1 StepperOptionWrapper.kt\ncom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper\n*L\n55#1:75,9\n*E\n"})
public final class StepperOptionsWrapper implements KParcelable {

    @NotNull
    private final LinkedHashMap<String, StepperOptionWrapper> options;
    private boolean optionsShown;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<StepperOptionsWrapper> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public StepperOptionsWrapper createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepperOptionsWrapper(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public StepperOptionsWrapper[] newArray(int size) {
            return new StepperOptionsWrapper[size];
        }
    }

    public StepperOptionsWrapper(@NotNull LinkedHashMap<String, StepperOptionWrapper> linkedHashMap, boolean z) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "options");
        this.options = linkedHashMap;
        this.optionsShown = z;
    }

    @NotNull
    public final LinkedHashMap<String, StepperOptionWrapper> getOptions() {
        return this.options;
    }

    public final boolean getOptionsShown() {
        return this.optionsShown;
    }

    public final void setOptionsShown(boolean z) {
        this.optionsShown = z;
    }

    @Override // com.disney.wdpro.dinecheckin.dine.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.optionsShown ? (byte) 1 : (byte) 0);
        ParcelExtKt.writeLinkedHashMap(parcel, this.options, 0);
    }

    public /* synthetic */ StepperOptionsWrapper(LinkedHashMap linkedHashMap, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(linkedHashMap, (i & 2) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StepperOptionsWrapper(@NotNull Parcel parcel) {
        this(new LinkedHashMap(), parcel.readByte() != 0);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMap = this.options;
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            Parcelable parcelable = parcel.readParcelable(StepperOptionWrapper.class.getClassLoader());
            if (string != null && parcelable != null) {
                linkedHashMap.put(string, (StepperOptionWrapper) parcelable);
            }
        }
    }
}
