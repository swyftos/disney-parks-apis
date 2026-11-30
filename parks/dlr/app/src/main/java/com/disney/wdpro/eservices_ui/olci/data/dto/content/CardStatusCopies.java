package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CardStatusCopies;", "", "complete", "", "incomplete", "optional", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComplete", "()Ljava/lang/String;", "getIncomplete", "getOptional", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CardStatusCopies {
    public static final int $stable = 0;

    @Nullable
    private final String complete;

    @Nullable
    private final String incomplete;

    @Nullable
    private final String optional;

    public CardStatusCopies(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.complete = str;
        this.incomplete = str2;
        this.optional = str3;
    }

    public static /* synthetic */ CardStatusCopies copy$default(CardStatusCopies cardStatusCopies, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cardStatusCopies.complete;
        }
        if ((i & 2) != 0) {
            str2 = cardStatusCopies.incomplete;
        }
        if ((i & 4) != 0) {
            str3 = cardStatusCopies.optional;
        }
        return cardStatusCopies.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComplete() {
        return this.complete;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIncomplete() {
        return this.incomplete;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOptional() {
        return this.optional;
    }

    @NotNull
    public final CardStatusCopies copy(@Nullable String complete, @Nullable String incomplete, @Nullable String optional) {
        return new CardStatusCopies(complete, incomplete, optional);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardStatusCopies)) {
            return false;
        }
        CardStatusCopies cardStatusCopies = (CardStatusCopies) other;
        return Intrinsics.areEqual(this.complete, cardStatusCopies.complete) && Intrinsics.areEqual(this.incomplete, cardStatusCopies.incomplete) && Intrinsics.areEqual(this.optional, cardStatusCopies.optional);
    }

    @Nullable
    public final String getComplete() {
        return this.complete;
    }

    @Nullable
    public final String getIncomplete() {
        return this.incomplete;
    }

    @Nullable
    public final String getOptional() {
        return this.optional;
    }

    public int hashCode() {
        String str = this.complete;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.incomplete;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.optional;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardStatusCopies(complete=" + this.complete + ", incomplete=" + this.incomplete + ", optional=" + this.optional + ")";
    }
}
