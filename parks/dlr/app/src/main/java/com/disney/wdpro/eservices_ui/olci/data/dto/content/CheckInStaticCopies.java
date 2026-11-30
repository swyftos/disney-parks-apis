package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopies;", "", "strings", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInAllCopies;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInAllCopies;)V", "getStrings", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInAllCopies;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInStaticCopies {
    public static final int $stable = 8;

    @Nullable
    private final CheckInAllCopies strings;

    public CheckInStaticCopies(@Nullable CheckInAllCopies checkInAllCopies) {
        this.strings = checkInAllCopies;
    }

    public static /* synthetic */ CheckInStaticCopies copy$default(CheckInStaticCopies checkInStaticCopies, CheckInAllCopies checkInAllCopies, int i, Object obj) {
        if ((i & 1) != 0) {
            checkInAllCopies = checkInStaticCopies.strings;
        }
        return checkInStaticCopies.copy(checkInAllCopies);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CheckInAllCopies getStrings() {
        return this.strings;
    }

    @NotNull
    public final CheckInStaticCopies copy(@Nullable CheckInAllCopies strings) {
        return new CheckInStaticCopies(strings);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckInStaticCopies) && Intrinsics.areEqual(this.strings, ((CheckInStaticCopies) other).strings);
    }

    @Nullable
    public final CheckInAllCopies getStrings() {
        return this.strings;
    }

    public int hashCode() {
        CheckInAllCopies checkInAllCopies = this.strings;
        if (checkInAllCopies == null) {
            return 0;
        }
        return checkInAllCopies.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckInStaticCopies(strings=" + this.strings + ")";
    }
}
