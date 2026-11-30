package com.disney.wdpro.photopasslib.domain;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\u0006\u0010+\u001a\u00020)J\u0006\u0010,\u001a\u00020)J\u0006\u0010-\u001a\u00020)J\u0006\u0010.\u001a\u00020)J\u0006\u0010/\u001a\u00020)J\u0006\u00100\u001a\u00020)J\u0006\u00101\u001a\u00020)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u00063"}, d2 = {"Lcom/disney/wdpro/photopasslib/domain/EntitlementType;", "", "typeName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "NONE", "MEMORY_MAKER", "PHOTO_PASS_PLUS", "MEMORY_MAKER_DAY_PASS", "UK_MEMORY_MAKER", "UK_SEVEN_DAY_MEMORY_MAKER", "UK_FOURTEEN_DAY_MEMORY_MAKER", "UK_TWENTY_ONE_DAY_MEMORY_MAKER", "DLR_1_DAY_MEMORY_MAKER", "DLR_1_DAY_ONSITE_MEMORY_MAKER", "DLR_ANDROID_PP_1_DAY", "DLR_IOS_PP_1_DAY", "DLR_VACATION_MEMORY_MAKER", "DLR_VACATION_ONSITE_MEMORY_MAKER", "DLR_AP_365_MEMORY_MAKER", "DLR_DVC_365_MEMORY_MAKER", "DLR_AP_INCLUSIVE_MEMORY_MAKER", "WDW_1_DAY_MEMORY_MAKER", "WDW_WEB_1_DAY_MEMORY_MAKER", "WDW_IOS_1_DAY_MEMORY_MAKER", "WDW_DRC_1_DAY_MEMORY_MAKER", "WDW_AP_365_MEMORY_MAKER", "WDW_DVC_365_MEMORY_MAKER", "WDW_AP_INCLUSIVE_MEMORY_MAKER", "PRE_ARRIVAL_MEMORY_MAKER", "PREARRIVAL_MY_MEMORY_MAKER", "ONSITE_MY_MEMORY_MAKER", "ONSITE_MEMORY_MAKER", "DVC_DIAMOND", "IOSAPP30DAYMM", "WDW_IOS_MEMORY_MAKER", "WDW_WEB_MEMORY_MAKER", "WDWDPXMM30DAY", "AUL_VACATION_ONSITE_MEMORY_MAKER", "isMemoryMaker", "", "isPreArrivalMemoryMaker", "isOneDayWDWMemoryMaker", "isOneWeekDLRMemoryMaker", "isOneDayDLRMemoryMaker", "isAulaniMemoryMaker", "isSupported", "isDLR", "isWDW", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum EntitlementType {
    NONE(AnalyticsConstants.MEMBERSHIPS_AND_PASSES_NONE_DATA),
    MEMORY_MAKER("memory_maker"),
    PHOTO_PASS_PLUS("photo_pass_plus"),
    MEMORY_MAKER_DAY_PASS("Memory Maker Day Pass"),
    UK_MEMORY_MAKER("UK_MEMORY_MAKER"),
    UK_SEVEN_DAY_MEMORY_MAKER("UK 7 Day Park ticket w/MM"),
    UK_FOURTEEN_DAY_MEMORY_MAKER("UK 14 Day Park ticket w/MM"),
    UK_TWENTY_ONE_DAY_MEMORY_MAKER("UK 21 Day Park ticket w/MM"),
    DLR_1_DAY_MEMORY_MAKER("DLR_1_DAY_MEMORY_MAKER"),
    DLR_1_DAY_ONSITE_MEMORY_MAKER("DLR_1_DAY_ONSITE_MEMORY_MAKER"),
    DLR_ANDROID_PP_1_DAY("DLR_ANDROID_PP_1_DAY"),
    DLR_IOS_PP_1_DAY("DLR_IOS_PP_1_DAY"),
    DLR_VACATION_MEMORY_MAKER("DLR_VACATION_MEMORY_MAKER"),
    DLR_VACATION_ONSITE_MEMORY_MAKER("DLR_VACATION_ONSITE_MEMORY_MAKER"),
    DLR_AP_365_MEMORY_MAKER("DLR_AP_365_MEMORY_MAKER"),
    DLR_DVC_365_MEMORY_MAKER("DLR_DVC_365_MEMORY_MAKER"),
    DLR_AP_INCLUSIVE_MEMORY_MAKER("DLR_AP_INCLUSIVE_MEMORY_MAKER"),
    WDW_1_DAY_MEMORY_MAKER("WDW_1_DAY_MEMORY_MAKER"),
    WDW_WEB_1_DAY_MEMORY_MAKER("WDW_WEB_1_DAY_MEMORY_MAKER"),
    WDW_IOS_1_DAY_MEMORY_MAKER("WDW_IOS_1_DAY_MEMORY_MAKER"),
    WDW_DRC_1_DAY_MEMORY_MAKER("WDW_DRC_1_DAY_MEMORY_MAKER"),
    WDW_AP_365_MEMORY_MAKER("WDW_AP_365_MEMORY_MAKER"),
    WDW_DVC_365_MEMORY_MAKER("WDW_DVC_365_MEMORY_MAKER"),
    WDW_AP_INCLUSIVE_MEMORY_MAKER("WDW_AP_INCLUSIVE_MEMORY_MAKER"),
    PRE_ARRIVAL_MEMORY_MAKER("Pre-arrival Memory Maker"),
    PREARRIVAL_MY_MEMORY_MAKER("Prearrival My Memory Maker"),
    ONSITE_MY_MEMORY_MAKER("Onsite My Memory Maker"),
    ONSITE_MEMORY_MAKER("Onsite Memory Maker"),
    DVC_DIAMOND("DVC_DIAMOND"),
    IOSAPP30DAYMM("IOSAPP30DAYMM"),
    WDW_IOS_MEMORY_MAKER("WDW_IOS_MEMORY_MAKER"),
    WDW_WEB_MEMORY_MAKER("WDW_WEB_MEMORY_MAKER"),
    WDWDPXMM30DAY("WDWDPXMM30DAY"),
    AUL_VACATION_ONSITE_MEMORY_MAKER("AUL_VACATION_ONSITE_MEMORY_MAKER");


    @NotNull
    private final String typeName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/domain/EntitlementType$Companion;", "", "<init>", "()V", "getType", "Lcom/disney/wdpro/photopasslib/domain/EntitlementType;", "name", "", "isValidType", "", "entitlementType", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EntitlementType getType(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (EntitlementType entitlementType : EntitlementType.values()) {
                if (StringsKt.equals(entitlementType.typeName, name, true)) {
                    return entitlementType;
                }
            }
            return EntitlementType.NONE;
        }

        public final boolean isValidType(@NotNull EntitlementType entitlementType) {
            Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
            return entitlementType != EntitlementType.NONE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementType.values().length];
            try {
                iArr[EntitlementType.ONSITE_MY_MEMORY_MAKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementType.ONSITE_MEMORY_MAKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntitlementType.IOSAPP30DAYMM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntitlementType.WDW_IOS_MEMORY_MAKER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntitlementType.WDW_WEB_MEMORY_MAKER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntitlementType.WDWDPXMM30DAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EntitlementType.PRE_ARRIVAL_MEMORY_MAKER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EntitlementType.PREARRIVAL_MY_MEMORY_MAKER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EntitlementType.DVC_DIAMOND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EntitlementType.UK_FOURTEEN_DAY_MEMORY_MAKER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EntitlementType.UK_SEVEN_DAY_MEMORY_MAKER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EntitlementType.UK_TWENTY_ONE_DAY_MEMORY_MAKER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EntitlementType.UK_MEMORY_MAKER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EntitlementType.WDW_WEB_1_DAY_MEMORY_MAKER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EntitlementType.WDW_1_DAY_MEMORY_MAKER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EntitlementType.WDW_IOS_1_DAY_MEMORY_MAKER.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EntitlementType.WDW_DRC_1_DAY_MEMORY_MAKER.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EntitlementType.MEMORY_MAKER_DAY_PASS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EntitlementType.DLR_VACATION_MEMORY_MAKER.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EntitlementType.DLR_VACATION_ONSITE_MEMORY_MAKER.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EntitlementType.DLR_ANDROID_PP_1_DAY.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EntitlementType.DLR_IOS_PP_1_DAY.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EntitlementType.DLR_1_DAY_MEMORY_MAKER.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EntitlementType.DLR_1_DAY_ONSITE_MEMORY_MAKER.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    EntitlementType(String str) {
        this.typeName = str;
    }

    @NotNull
    public static EnumEntries<EntitlementType> getEntries() {
        return $ENTRIES;
    }

    public final boolean isAulaniMemoryMaker() {
        return this == AUL_VACATION_ONSITE_MEMORY_MAKER;
    }

    public final boolean isDLR() {
        return isOneWeekDLRMemoryMaker() || isOneDayDLRMemoryMaker();
    }

    public final boolean isMemoryMaker() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case RecyclerViewConstants.VIEW_MEMBERSHIPS_AND_PASSES_LINK_MEP_TYPE /* 11 */:
            case RecyclerViewConstants.VIEW_AVATAR_SELECTOR_TYPE /* 12 */:
            case 13:
                return true;
            default:
                return false;
        }
    }

    public final boolean isOneDayDLRMemoryMaker() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 21:
            case 22:
            case 23:
            case 24:
                return true;
            default:
                return false;
        }
    }

    public final boolean isOneDayWDWMemoryMaker() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                return true;
            default:
                return false;
        }
    }

    public final boolean isOneWeekDLRMemoryMaker() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        return i == 19 || i == 20;
    }

    public final boolean isPreArrivalMemoryMaker() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        return i == 7 || i == 8;
    }

    public final boolean isSupported() {
        return isMemoryMaker() || isOneDayWDWMemoryMaker() || isOneWeekDLRMemoryMaker() || isOneDayDLRMemoryMaker();
    }

    public final boolean isWDW() {
        return isMemoryMaker() || isOneDayWDWMemoryMaker();
    }
}
