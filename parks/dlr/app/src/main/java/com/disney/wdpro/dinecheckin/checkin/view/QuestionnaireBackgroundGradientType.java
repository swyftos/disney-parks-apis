package com.disney.wdpro.dinecheckin.checkin.view;

import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.service.business.DestinationCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "", "gradientResource", "", "<init>", "(Ljava/lang/String;II)V", "getGradientResource", "()I", "MK", "AK", "HS", "EPCOT", "WDW_RESORT", "DISNEY_SPRINGS", "DISNEYLAND_PARK", "DCA", "DOWNTOWN_DISNEY", "DLR_RESORT", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum QuestionnaireBackgroundGradientType {
    MK(R.drawable.dine_wait_time_magic_kingdom_gradient),
    AK(R.drawable.dine_wait_time_animal_kingdom_gradient),
    HS(R.drawable.dine_wait_time_hollywood_studios_gradient),
    EPCOT(R.drawable.dine_wait_time_epcot_gradient),
    WDW_RESORT(R.drawable.dine_wait_time_resorts_gradient),
    DISNEY_SPRINGS(R.drawable.dine_wait_time_disney_springs_gradient),
    DISNEYLAND_PARK(R.drawable.dine_wait_time_dlr_gradient),
    DCA(R.drawable.dine_wait_time_dca_gradient),
    DOWNTOWN_DISNEY(R.drawable.dine_wait_time_downtown_disney_gradient),
    DLR_RESORT(R.drawable.dine_wait_time_dlr_resorts_gradient);

    private final int gradientResource;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType$Companion;", "", "<init>", "()V", "Lro/x;", "finderItem", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "getWdwGradient", "(Lro/x;)Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "getDlrGradient", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "fromFinderItem", "(Lcom/disney/wdpro/service/business/DestinationCode;Lro/x;)Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DestinationCode.values().length];
                try {
                    iArr[DestinationCode.WDW.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DestinationCode.DLR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final QuestionnaireBackgroundGradientType getDlrGradient(x finderItem) {
            if (Intrinsics.areEqual(finderItem.getAncestorEntertainmentVenue(), "Downtown Disney District")) {
                return QuestionnaireBackgroundGradientType.DOWNTOWN_DISNEY;
            }
            String ancestorThemePark = finderItem.getAncestorThemePark();
            if (Intrinsics.areEqual(ancestorThemePark, "Disneyland Park")) {
                return QuestionnaireBackgroundGradientType.DISNEYLAND_PARK;
            }
            return Intrinsics.areEqual(ancestorThemePark, "Disney California Adventure Park") ? QuestionnaireBackgroundGradientType.DCA : QuestionnaireBackgroundGradientType.DLR_RESORT;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private final QuestionnaireBackgroundGradientType getWdwGradient(x finderItem) {
            String ancestorThemePark = finderItem.getAncestorThemePark();
            if (ancestorThemePark != null) {
                switch (ancestorThemePark.hashCode()) {
                    case -1620255174:
                        if (ancestorThemePark.equals("Disney Springs")) {
                            return QuestionnaireBackgroundGradientType.DISNEY_SPRINGS;
                        }
                        break;
                    case -1481308014:
                        if (ancestorThemePark.equals("Magic Kingdom Park")) {
                            return QuestionnaireBackgroundGradientType.MK;
                        }
                        break;
                    case 67158237:
                        if (ancestorThemePark.equals("Epcot")) {
                            return QuestionnaireBackgroundGradientType.EPCOT;
                        }
                        break;
                    case 398377018:
                        if (ancestorThemePark.equals("Disney's Animal Kingdom Theme Park")) {
                            return QuestionnaireBackgroundGradientType.AK;
                        }
                        break;
                    case 1724668604:
                        if (ancestorThemePark.equals("Disney's Hollywood Studios")) {
                            return QuestionnaireBackgroundGradientType.HS;
                        }
                        break;
                }
            }
            return QuestionnaireBackgroundGradientType.WDW_RESORT;
        }

        @NotNull
        public final QuestionnaireBackgroundGradientType fromFinderItem(@NotNull DestinationCode destinationCode, @NotNull x finderItem) {
            Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
            Intrinsics.checkNotNullParameter(finderItem, "finderItem");
            int i = WhenMappings.$EnumSwitchMapping$0[destinationCode.ordinal()];
            if (i != 1) {
                return i != 2 ? QuestionnaireBackgroundGradientType.WDW_RESORT : getDlrGradient(finderItem);
            }
            return getWdwGradient(finderItem);
        }

        private Companion() {
        }
    }

    QuestionnaireBackgroundGradientType(int i) {
        this.gradientResource = i;
    }

    @NotNull
    public static EnumEntries<QuestionnaireBackgroundGradientType> getEntries() {
        return $ENTRIES;
    }

    public final int getGradientResource() {
        return this.gradientResource;
    }
}
