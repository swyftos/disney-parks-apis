package com.disney.wdpro.fnb.commons.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lro/x;", "", "a", "(Lro/x;)Ljava/lang/String;", "c", "b", "EMPTY_SPACE", "Ljava/lang/String;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class q {

    @NotNull
    private static final String EMPTY_SPACE = "";

    @NotNull
    public static final String a(@Nullable ro.x xVar) {
        String ancestorWaterParkId;
        if (xVar != null) {
            String ancestorThemeParkId = xVar.getAncestorThemeParkId();
            if (ancestorThemeParkId == null || ancestorThemeParkId.length() == 0) {
                String ancestorResortId = xVar.getAncestorResortId();
                if (ancestorResortId == null || ancestorResortId.length() == 0) {
                    String ancestorEntertainmentVenueId = xVar.getAncestorEntertainmentVenueId();
                    if (ancestorEntertainmentVenueId == null || ancestorEntertainmentVenueId.length() == 0) {
                        String ancestorWaterParkId2 = xVar.getAncestorWaterParkId();
                        ancestorWaterParkId = (ancestorWaterParkId2 == null || ancestorWaterParkId2.length() == 0) ? "" : xVar.getAncestorWaterParkId();
                    } else {
                        ancestorWaterParkId = xVar.getAncestorEntertainmentVenueId();
                    }
                } else {
                    ancestorWaterParkId = xVar.getAncestorResortId();
                }
            } else {
                ancestorWaterParkId = xVar.getAncestorThemeParkId();
            }
            if (ancestorWaterParkId != null) {
                return ancestorWaterParkId;
            }
        }
        return "";
    }

    @NotNull
    public static final String b(@Nullable ro.x xVar) {
        String ancestorResort;
        if (xVar == null) {
            return "";
        }
        if (xVar.getAncestorLand() != null) {
            ancestorResort = xVar.getAncestorLand();
        } else {
            ancestorResort = xVar.getAncestorResort() != null ? xVar.getAncestorResort() : c(xVar);
        }
        return ancestorResort == null ? "" : ancestorResort;
    }

    @NotNull
    public static final String c(@Nullable ro.x xVar) {
        String ancestorWaterPark;
        if (xVar != null) {
            String ancestorThemePark = xVar.getAncestorThemePark();
            if (ancestorThemePark == null || ancestorThemePark.length() == 0) {
                String ancestorResort = xVar.getAncestorResort();
                if (ancestorResort == null || ancestorResort.length() == 0) {
                    String ancestorEntertainmentVenue = xVar.getAncestorEntertainmentVenue();
                    if (ancestorEntertainmentVenue == null || ancestorEntertainmentVenue.length() == 0) {
                        String ancestorWaterPark2 = xVar.getAncestorWaterPark();
                        ancestorWaterPark = (ancestorWaterPark2 == null || ancestorWaterPark2.length() == 0) ? "" : xVar.getAncestorWaterPark();
                    } else {
                        ancestorWaterPark = xVar.getAncestorEntertainmentVenue();
                    }
                } else {
                    ancestorWaterPark = xVar.getAncestorResort();
                }
            } else {
                ancestorWaterPark = xVar.getAncestorThemePark();
            }
            if (ancestorWaterPark != null) {
                return ancestorWaterPark;
            }
        }
        return "";
    }
}
