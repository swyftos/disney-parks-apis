package com.disney.wdpro.photopasslib.domain;

import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/domain/EntitlementStatus;", "", "statusName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "NONE", "CREATED", "RESERVED", "ACTIVE", "CONSUMED", "CANCELLED", "unRedeemedEntitlements", "", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum EntitlementStatus {
    NONE(AnalyticsConstants.MEMBERSHIPS_AND_PASSES_NONE_DATA),
    CREATED("Created"),
    RESERVED("Reserved"),
    ACTIVE("Active"),
    CONSUMED("Consumed"),
    CANCELLED(PhotoPassNewRelic.DownloadStatus.CANCELLED);


    @NotNull
    private final String statusName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/domain/EntitlementStatus$Companion;", "", "<init>", "()V", "getStatus", "Lcom/disney/wdpro/photopasslib/domain/EntitlementStatus;", "name", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EntitlementStatus getStatus(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (EntitlementStatus entitlementStatus : EntitlementStatus.values()) {
                if (StringsKt.equals(entitlementStatus.statusName, name, true)) {
                    return entitlementStatus;
                }
            }
            return EntitlementStatus.NONE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementStatus.values().length];
            try {
                iArr[EntitlementStatus.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementStatus.RESERVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EntitlementStatus(String str) {
        this.statusName = str;
    }

    @NotNull
    public static EnumEntries<EntitlementStatus> getEntries() {
        return $ENTRIES;
    }

    public final boolean unRedeemedEntitlements() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        return i == 1 || i == 2;
    }
}
