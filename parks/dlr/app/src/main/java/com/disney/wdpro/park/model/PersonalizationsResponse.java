package com.disney.wdpro.park.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0003\u0017\u0018\u0019B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/model/PersonalizationsResponse;", "Ljava/io/Serializable;", "offers", "", "Lcom/disney/wdpro/park/model/PersonalizationsResponse$LobOffer;", "errors", "Lcom/disney/wdpro/park/model/PersonalizationsResponse$Error;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getOffers", "()Ljava/util/List;", "getErrors", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "LobOffer", "Error", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PersonalizationsResponse implements Serializable {
    private static final long serialVersionUID = 8540244892432092L;

    @Nullable
    private final List<Error> errors;

    @Nullable
    private final List<LobOffer> offers;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/model/PersonalizationsResponse$Error;", "Ljava/io/Serializable;", "field", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getField", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error implements Serializable {
        public static final int $stable = 0;
        private static final long serialVersionUID = 2445126437952950L;

        @Nullable
        private final String field;

        @Nullable
        private final String message;

        public Error(@Nullable String str, @Nullable String str2) {
            this.field = str;
            this.message = str2;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.field;
            }
            if ((i & 2) != 0) {
                str2 = error.message;
            }
            return error.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getField() {
            return this.field;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final Error copy(@Nullable String field, @Nullable String message) {
            return new Error(field, message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.field, error.field) && Intrinsics.areEqual(this.message, error.message);
        }

        @Nullable
        public final String getField() {
            return this.field;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.field;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Error(field=" + this.field + ", message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/model/PersonalizationsResponse$LobOffer;", "Ljava/io/Serializable;", "offerId", "", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOfferId", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LobOffer implements Serializable {
        public static final int $stable = 0;
        private static final long serialVersionUID = 6745057035102673L;

        @NotNull
        private final String id;

        @NotNull
        private final String offerId;

        public LobOffer(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "offerId");
            Intrinsics.checkNotNullParameter(str2, "id");
            this.offerId = str;
            this.id = str2;
        }

        public static /* synthetic */ LobOffer copy$default(LobOffer lobOffer, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lobOffer.offerId;
            }
            if ((i & 2) != 0) {
                str2 = lobOffer.id;
            }
            return lobOffer.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final LobOffer copy(@NotNull String offerId, @NotNull String id) {
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(id, "id");
            return new LobOffer(offerId, id);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LobOffer)) {
                return false;
            }
            LobOffer lobOffer = (LobOffer) other;
            return Intrinsics.areEqual(this.offerId, lobOffer.offerId) && Intrinsics.areEqual(this.id, lobOffer.id);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getOfferId() {
            return this.offerId;
        }

        public int hashCode() {
            return (this.offerId.hashCode() * 31) + this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "LobOffer(offerId=" + this.offerId + ", id=" + this.id + ")";
        }
    }

    public PersonalizationsResponse(@Nullable List<LobOffer> list, @Nullable List<Error> list2) {
        this.offers = list;
        this.errors = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonalizationsResponse copy$default(PersonalizationsResponse personalizationsResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = personalizationsResponse.offers;
        }
        if ((i & 2) != 0) {
            list2 = personalizationsResponse.errors;
        }
        return personalizationsResponse.copy(list, list2);
    }

    @Nullable
    public final List<LobOffer> component1() {
        return this.offers;
    }

    @Nullable
    public final List<Error> component2() {
        return this.errors;
    }

    @NotNull
    public final PersonalizationsResponse copy(@Nullable List<LobOffer> offers, @Nullable List<Error> errors) {
        return new PersonalizationsResponse(offers, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalizationsResponse)) {
            return false;
        }
        PersonalizationsResponse personalizationsResponse = (PersonalizationsResponse) other;
        return Intrinsics.areEqual(this.offers, personalizationsResponse.offers) && Intrinsics.areEqual(this.errors, personalizationsResponse.errors);
    }

    @Nullable
    public final List<Error> getErrors() {
        return this.errors;
    }

    @Nullable
    public final List<LobOffer> getOffers() {
        return this.offers;
    }

    public int hashCode() {
        List<LobOffer> list = this.offers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Error> list2 = this.errors;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PersonalizationsResponse(offers=" + this.offers + ", errors=" + this.errors + ")";
    }
}
