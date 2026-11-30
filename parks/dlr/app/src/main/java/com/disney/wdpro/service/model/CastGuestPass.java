package com.disney.wdpro.service.model;

import java.io.Serializable;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/CastGuestPass;", "Ljava/io/Serializable;", "<init>", "()V", "mepSerialNo", "", "getMepSerialNo", "()Ljava/lang/String;", "setMepSerialNo", "(Ljava/lang/String;)V", "xbandId", "getXbandId", "setXbandId", "entitlementId", "getEntitlementId", "setEntitlementId", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastGuestPass implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String entitlementId;

    @Nullable
    private String mepSerialNo;

    @Nullable
    private String xbandId;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/model/CastGuestPass$Companion;", "", "<init>", "()V", "castGuestPassComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/service/model/CastGuestPass;", "Lkotlin/Comparator;", "getCastGuestPassComparator$annotations", "getCastGuestPassComparator", "()Ljava/util/Comparator;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int _get_castGuestPassComparator_$lambda$0(CastGuestPass castGuestPass, CastGuestPass castGuestPass2) {
            Intrinsics.checkNotNullParameter(castGuestPass, "lhs");
            Intrinsics.checkNotNullParameter(castGuestPass2, "rhs");
            String mepSerialNo = castGuestPass.getMepSerialNo();
            String mepSerialNo2 = castGuestPass2.getMepSerialNo();
            if (Intrinsics.areEqual(mepSerialNo, mepSerialNo2)) {
                return 0;
            }
            if (mepSerialNo == null) {
                return -1;
            }
            if (mepSerialNo2 == null) {
                return 1;
            }
            return mepSerialNo.compareTo(mepSerialNo2);
        }

        @JvmStatic
        public static /* synthetic */ void getCastGuestPassComparator$annotations() {
        }

        @NotNull
        public final Comparator<CastGuestPass> getCastGuestPassComparator() {
            return new Comparator() { // from class: com.disney.wdpro.service.model.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return CastGuestPass.Companion._get_castGuestPassComparator_$lambda$0((CastGuestPass) obj, (CastGuestPass) obj2);
                }
            };
        }

        private Companion() {
        }
    }

    @NotNull
    public static final Comparator<CastGuestPass> getCastGuestPassComparator() {
        return INSTANCE.getCastGuestPassComparator();
    }

    @Nullable
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @Nullable
    public final String getMepSerialNo() {
        return this.mepSerialNo;
    }

    @Nullable
    public final String getXbandId() {
        return this.xbandId;
    }

    public final void setEntitlementId(@Nullable String str) {
        this.entitlementId = str;
    }

    public final void setMepSerialNo(@Nullable String str) {
        this.mepSerialNo = str;
    }

    public final void setXbandId(@Nullable String str) {
        this.xbandId = str;
    }
}
