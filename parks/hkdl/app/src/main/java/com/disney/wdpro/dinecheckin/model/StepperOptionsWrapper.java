package com.disney.wdpro.dinecheckin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dinecheckin.dine.KParcelable;
import gq.i;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0014B5\u0012\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R3\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "Lcom/disney/wdpro/dinecheckin/dine/KParcelable;", "Ljava/util/LinkedHashMap;", "", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "Lkotlin/collections/LinkedHashMap;", "options", "", "optionsShown", "<init>", "(Ljava/util/LinkedHashMap;Z)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/LinkedHashMap;", "a", "()Ljava/util/LinkedHashMap;", "Z", "b", "()Z", "c", "(Z)V", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepperOptionWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepperOptionWrapper.kt\ncom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper\n+ 2 ParcelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ParcelExtKt\n*L\n1#1,74:1\n66#2,9:75\n*S KotlinDebug\n*F\n+ 1 StepperOptionWrapper.kt\ncom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper\n*L\n55#1:75,9\n*E\n"})
public final class StepperOptionsWrapper implements KParcelable {
    private final LinkedHashMap<String, StepperOptionWrapper> options;
    private boolean optionsShown;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper$a;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "a", "(Landroid/os/Parcel;)Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "", "size", "", "b", "(I)[Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<StepperOptionsWrapper> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StepperOptionsWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepperOptionsWrapper(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StepperOptionsWrapper[] newArray(int size) {
            return new StepperOptionsWrapper[size];
        }

        private Companion() {
        }
    }

    public StepperOptionsWrapper(LinkedHashMap<String, StepperOptionWrapper> linkedHashMap, boolean z) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "options");
        this.options = linkedHashMap;
        this.optionsShown = z;
    }

    public final LinkedHashMap<String, StepperOptionWrapper> a() {
        return this.options;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getOptionsShown() {
        return this.optionsShown;
    }

    public final void c(boolean z) {
        this.optionsShown = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.optionsShown ? (byte) 1 : (byte) 0);
        i.b(parcel, this.options, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StepperOptionsWrapper(Parcel parcel) {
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
