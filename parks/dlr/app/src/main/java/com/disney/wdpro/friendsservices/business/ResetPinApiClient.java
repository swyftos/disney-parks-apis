package com.disney.wdpro.friendsservices.business;

import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H'J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H'¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "updatePin", StringUtils.EMPTY, Constants.FRIEND, "Lcom/disney/wdpro/friendsservices/model/Friend;", "pin", StringUtils.EMPTY, "createChargeAccountIdWithPin", Constants.GUEST, "getChargeAccountPinStatusByGuid", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus;", GuestIdentifier.ID_TYPE_GUID, "getChargeAccountPinStatusBySwid", "swid", "ChargeAccountPinStatus", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResetPinApiClient extends CacheContextModifier<ResetPinApiClient> {
    boolean createChargeAccountIdWithPin(@NotNull Friend guest, @NotNull String pin) throws IOException;

    @CacheEvict
    @NotNull
    ChargeAccountPinStatus getChargeAccountPinStatusByGuid(@NotNull String guid) throws IOException;

    @CacheEvict
    @NotNull
    ChargeAccountPinStatus getChargeAccountPinStatusBySwid(@NotNull String swid) throws IOException;

    boolean updatePin(@NotNull Friend friend, @NotNull String pin) throws IOException;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u000bHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus;", StringUtils.EMPTY, "chargeAccountIdentifier", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ChargeAccountIdentifier;", "isChargeAccountAvailable", StringUtils.EMPTY, "isPinAvailable", "<init>", "(Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ChargeAccountIdentifier;ZZ)V", "()Z", "chargeAccountId", StringUtils.EMPTY, "getChargeAccountId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", StringUtils.EMPTY, "toString", "ChargeAccountIdentifier", "ExternalReference", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ChargeAccountPinStatus {

        @NotNull
        private final ChargeAccountIdentifier chargeAccountIdentifier;

        @SerializedName("chrgAcctAvailable")
        private final boolean isChargeAccountAvailable;

        @SerializedName("pinAvailable")
        private final boolean isPinAvailable;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ExternalReference;", StringUtils.EMPTY, "referenceName", StringUtils.EMPTY, "referenceValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReferenceName", "()Ljava/lang/String;", "getReferenceValue", "component1", "component2", "copy", "equals", StringUtils.EMPTY, "other", "hashCode", StringUtils.EMPTY, "toString", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExternalReference {

            @NotNull
            private final String referenceName;

            @NotNull
            private final String referenceValue;

            public ExternalReference(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "referenceName");
                Intrinsics.checkNotNullParameter(str2, "referenceValue");
                this.referenceName = str;
                this.referenceValue = str2;
            }

            public static /* synthetic */ ExternalReference copy$default(ExternalReference externalReference, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = externalReference.referenceName;
                }
                if ((i & 2) != 0) {
                    str2 = externalReference.referenceValue;
                }
                return externalReference.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReferenceName() {
                return this.referenceName;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getReferenceValue() {
                return this.referenceValue;
            }

            @NotNull
            public final ExternalReference copy(@NotNull String referenceName, @NotNull String referenceValue) {
                Intrinsics.checkNotNullParameter(referenceName, "referenceName");
                Intrinsics.checkNotNullParameter(referenceValue, "referenceValue");
                return new ExternalReference(referenceName, referenceValue);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExternalReference)) {
                    return false;
                }
                ExternalReference externalReference = (ExternalReference) other;
                return Intrinsics.areEqual(this.referenceName, externalReference.referenceName) && Intrinsics.areEqual(this.referenceValue, externalReference.referenceValue);
            }

            @NotNull
            public final String getReferenceName() {
                return this.referenceName;
            }

            @NotNull
            public final String getReferenceValue() {
                return this.referenceValue;
            }

            public int hashCode() {
                return (this.referenceName.hashCode() * 31) + this.referenceValue.hashCode();
            }

            @NotNull
            public String toString() {
                return "ExternalReference(referenceName=" + this.referenceName + ", referenceValue=" + this.referenceValue + ")";
            }
        }

        public ChargeAccountPinStatus(@NotNull ChargeAccountIdentifier chargeAccountIdentifier, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(chargeAccountIdentifier, "chargeAccountIdentifier");
            this.chargeAccountIdentifier = chargeAccountIdentifier;
            this.isChargeAccountAvailable = z;
            this.isPinAvailable = z2;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final ChargeAccountIdentifier getChargeAccountIdentifier() {
            return this.chargeAccountIdentifier;
        }

        public static /* synthetic */ ChargeAccountPinStatus copy$default(ChargeAccountPinStatus chargeAccountPinStatus, ChargeAccountIdentifier chargeAccountIdentifier, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                chargeAccountIdentifier = chargeAccountPinStatus.chargeAccountIdentifier;
            }
            if ((i & 2) != 0) {
                z = chargeAccountPinStatus.isChargeAccountAvailable;
            }
            if ((i & 4) != 0) {
                z2 = chargeAccountPinStatus.isPinAvailable;
            }
            return chargeAccountPinStatus.copy(chargeAccountIdentifier, z, z2);
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsChargeAccountAvailable() {
            return this.isChargeAccountAvailable;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsPinAvailable() {
            return this.isPinAvailable;
        }

        @NotNull
        public final ChargeAccountPinStatus copy(@NotNull ChargeAccountIdentifier chargeAccountIdentifier, boolean isChargeAccountAvailable, boolean isPinAvailable) {
            Intrinsics.checkNotNullParameter(chargeAccountIdentifier, "chargeAccountIdentifier");
            return new ChargeAccountPinStatus(chargeAccountIdentifier, isChargeAccountAvailable, isPinAvailable);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChargeAccountPinStatus)) {
                return false;
            }
            ChargeAccountPinStatus chargeAccountPinStatus = (ChargeAccountPinStatus) other;
            return Intrinsics.areEqual(this.chargeAccountIdentifier, chargeAccountPinStatus.chargeAccountIdentifier) && this.isChargeAccountAvailable == chargeAccountPinStatus.isChargeAccountAvailable && this.isPinAvailable == chargeAccountPinStatus.isPinAvailable;
        }

        @Nullable
        public final String getChargeAccountId() {
            Long l;
            p<Long> chargeAccountId = this.chargeAccountIdentifier.getChargeAccountId();
            if (chargeAccountId == null || (l = (Long) chargeAccountId.h()) == null) {
                return null;
            }
            return String.valueOf(l.longValue());
        }

        public int hashCode() {
            return (((this.chargeAccountIdentifier.hashCode() * 31) + Boolean.hashCode(this.isChargeAccountAvailable)) * 31) + Boolean.hashCode(this.isPinAvailable);
        }

        public final boolean isChargeAccountAvailable() {
            return this.isChargeAccountAvailable;
        }

        public final boolean isPinAvailable() {
            return this.isPinAvailable;
        }

        @NotNull
        public String toString() {
            return "ChargeAccountPinStatus(chargeAccountIdentifier=" + this.chargeAccountIdentifier + ", isChargeAccountAvailable=" + this.isChargeAccountAvailable + ", isPinAvailable=" + this.isPinAvailable + ")";
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ChargeAccountIdentifier;", StringUtils.EMPTY, "Lcom/google/common/base/p;", StringUtils.EMPTY, "chargeAccountId", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ExternalReference;", "guestExternalReference", "<init>", "(Lcom/google/common/base/p;Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ExternalReference;)V", "component1", "()Lcom/google/common/base/p;", "component2", "()Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ExternalReference;", "copy", "(Lcom/google/common/base/p;Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ExternalReference;)Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ChargeAccountIdentifier;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/google/common/base/p;", "getChargeAccountId", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus$ExternalReference;", "getGuestExternalReference", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ChargeAccountIdentifier {

            @Nullable
            private final p<Long> chargeAccountId;

            @NotNull
            private final ExternalReference guestExternalReference;

            public ChargeAccountIdentifier(@Nullable p<Long> pVar, @NotNull ExternalReference externalReference) {
                Intrinsics.checkNotNullParameter(externalReference, "guestExternalReference");
                this.chargeAccountId = pVar;
                this.guestExternalReference = externalReference;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ChargeAccountIdentifier copy$default(ChargeAccountIdentifier chargeAccountIdentifier, p pVar, ExternalReference externalReference, int i, Object obj) {
                if ((i & 1) != 0) {
                    pVar = chargeAccountIdentifier.chargeAccountId;
                }
                if ((i & 2) != 0) {
                    externalReference = chargeAccountIdentifier.guestExternalReference;
                }
                return chargeAccountIdentifier.copy(pVar, externalReference);
            }

            @Nullable
            public final p<Long> component1() {
                return this.chargeAccountId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ExternalReference getGuestExternalReference() {
                return this.guestExternalReference;
            }

            @NotNull
            public final ChargeAccountIdentifier copy(@Nullable p<Long> chargeAccountId, @NotNull ExternalReference guestExternalReference) {
                Intrinsics.checkNotNullParameter(guestExternalReference, "guestExternalReference");
                return new ChargeAccountIdentifier(chargeAccountId, guestExternalReference);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ChargeAccountIdentifier)) {
                    return false;
                }
                ChargeAccountIdentifier chargeAccountIdentifier = (ChargeAccountIdentifier) other;
                return Intrinsics.areEqual(this.chargeAccountId, chargeAccountIdentifier.chargeAccountId) && Intrinsics.areEqual(this.guestExternalReference, chargeAccountIdentifier.guestExternalReference);
            }

            @Nullable
            public final p<Long> getChargeAccountId() {
                return this.chargeAccountId;
            }

            @NotNull
            public final ExternalReference getGuestExternalReference() {
                return this.guestExternalReference;
            }

            public int hashCode() {
                p<Long> pVar = this.chargeAccountId;
                return ((pVar == null ? 0 : pVar.hashCode()) * 31) + this.guestExternalReference.hashCode();
            }

            @NotNull
            public String toString() {
                return "ChargeAccountIdentifier(chargeAccountId=" + this.chargeAccountId + ", guestExternalReference=" + this.guestExternalReference + ")";
            }

            public /* synthetic */ ChargeAccountIdentifier(p pVar, ExternalReference externalReference, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? p.a() : pVar, externalReference);
            }
        }

        public /* synthetic */ ChargeAccountPinStatus(ChargeAccountIdentifier chargeAccountIdentifier, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(chargeAccountIdentifier, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
        }
    }
}
