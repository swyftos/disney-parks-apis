package com.disney.wdpro.eservices_ui.olci.domain;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.PinInnerItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\t\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\f\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012H\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/Pin;", "Landroid/os/Parcelable;", c.GUEST_ID, "", "pin", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "setGuestId", "(Ljava/lang/String;)V", "getPin", "setPin", "guestSwid", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PinBuilder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Pin implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<Pin> CREATOR = new Creator();

    @Nullable
    private String guestId;

    @Nullable
    private String pin;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Pin> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Pin createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Pin(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Pin[] newArray(int i) {
            return new Pin[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Pin() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ Pin copy$default(Pin pin, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = pin.getGuestId();
        }
        if ((i & 2) != 0) {
            str2 = pin.getPin();
        }
        return pin.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return getGuestId();
    }

    @Nullable
    public final String component2() {
        return getPin();
    }

    @NotNull
    public final Pin copy(@Nullable String guestId, @Nullable String pin) {
        return new Pin(guestId, pin);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pin)) {
            return false;
        }
        Pin pin = (Pin) other;
        return Intrinsics.areEqual(getGuestId(), pin.getGuestId()) && Intrinsics.areEqual(getPin(), pin.getPin());
    }

    @Nullable
    public String getGuestId() {
        return this.guestId;
    }

    @Nullable
    public String getPin() {
        return this.pin;
    }

    public int hashCode() {
        return ((getGuestId() == null ? 0 : getGuestId().hashCode()) * 31) + (getPin() != null ? getPin().hashCode() : 0);
    }

    /* JADX INFO: renamed from: setGuestId, reason: collision with other method in class */
    public void m139setGuestId(@Nullable String str) {
        this.guestId = str;
    }

    /* JADX INFO: renamed from: setPin, reason: collision with other method in class */
    public void m140setPin(@Nullable String str) {
        this.pin = str;
    }

    @NotNull
    public String toString() {
        return "Pin(guestId=" + getGuestId() + ", pin=" + getPin() + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.guestId);
        dest.writeString(this.pin);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\bJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/Pin$PinBuilder;", "", "<init>", "()V", "build", "Lcom/disney/wdpro/eservices_ui/olci/domain/Pin;", "pinInnerItem", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/PinInnerItem;", "", "pinItems", "findLoggedUserPin", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pin.kt\ncom/disney/wdpro/eservices_ui/olci/domain/Pin$PinBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1869#2,2:71\n1869#2,2:73\n*S KotlinDebug\n*F\n+ 1 Pin.kt\ncom/disney/wdpro/eservices_ui/olci/domain/Pin$PinBuilder\n*L\n44#1:71,2\n61#1:73,2\n*E\n"})
    public static final class PinBuilder {
        public static final int $stable = 0;

        private final PinInnerItem findLoggedUserPin(List<PinInnerItem> pinItems) {
            for (PinInnerItem pinInnerItem : pinItems) {
                if (pinInnerItem.getIsLoggedUser()) {
                    return pinInnerItem;
                }
            }
            return null;
        }

        @Nullable
        public final Pin build(@Nullable PinInnerItem pinInnerItem) {
            String str = null;
            if (pinInnerItem != null) {
                return new Pin(str, str, 3, str).setGuestId(pinInnerItem.getGuestId()).setPin(pinInnerItem.getPin());
            }
            return null;
        }

        @NotNull
        public final List<Pin> build(@NotNull List<PinInnerItem> pinItems) {
            Intrinsics.checkNotNullParameter(pinItems, "pinItems");
            ArrayList arrayList = new ArrayList(pinItems.size());
            PinInnerItem pinInnerItemFindLoggedUserPin = findLoggedUserPin(pinItems);
            boolean z = pinInnerItemFindLoggedUserPin != null && pinInnerItemFindLoggedUserPin.getIsUsePinForEveryone();
            for (PinInnerItem pin : pinItems) {
                if (pin.getType() == 0 || (pin.getType() == 1 && pin.getRequiresPin())) {
                    if (z) {
                        pin = pin.setPin(pinInnerItemFindLoggedUserPin != null ? pinInnerItemFindLoggedUserPin.getPin() : null);
                    }
                    arrayList.add(build(pin));
                }
            }
            return arrayList;
        }
    }

    public Pin(@Nullable String str, @Nullable String str2) {
        this.guestId = str;
        this.pin = str2;
    }

    @NotNull
    public Pin setGuestId(@Nullable String guestSwid) {
        m139setGuestId(guestSwid);
        return this;
    }

    @NotNull
    public Pin setPin(@Nullable String pin) {
        m140setPin(pin);
        return this;
    }

    public /* synthetic */ Pin(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
