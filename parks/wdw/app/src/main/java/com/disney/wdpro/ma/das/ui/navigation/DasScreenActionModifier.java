package com.disney.wdpro.ma.das.ui.navigation;

import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "ReduceParty", "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier$ReduceParty;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DasScreenActionModifier {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier$ReduceParty;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", "partyMembers", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "<init>", "(Ljava/util/List;)V", "getPartyMembers", "()Ljava/util/List;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReduceParty extends DasScreenActionModifier {
        public static final int $stable = 8;

        @NotNull
        private final List<DasGuestModel> partyMembers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReduceParty(@NotNull List<DasGuestModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "partyMembers");
            this.partyMembers = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReduceParty copy$default(ReduceParty reduceParty, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = reduceParty.partyMembers;
            }
            return reduceParty.copy(list);
        }

        @NotNull
        public final List<DasGuestModel> component1() {
            return this.partyMembers;
        }

        @NotNull
        public final ReduceParty copy(@NotNull List<DasGuestModel> partyMembers) {
            Intrinsics.checkNotNullParameter(partyMembers, "partyMembers");
            return new ReduceParty(partyMembers);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReduceParty) && Intrinsics.areEqual(this.partyMembers, ((ReduceParty) other).partyMembers);
        }

        @NotNull
        public final List<DasGuestModel> getPartyMembers() {
            return this.partyMembers;
        }

        public int hashCode() {
            return this.partyMembers.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReduceParty(partyMembers=" + this.partyMembers + ")";
        }
    }

    public /* synthetic */ DasScreenActionModifier(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DasScreenActionModifier() {
    }
}
