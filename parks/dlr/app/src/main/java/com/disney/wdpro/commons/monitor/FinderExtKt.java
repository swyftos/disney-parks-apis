package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lro/x;", "", "getAncestorLandOrEmpty", "(Lro/x;)Ljava/lang/String;", "getAncestorParkOrEmpty", "getAncestorLandAndPark", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "getLocationCoordinates", "(Lro/x;)Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FinderExtKt {
    @NotNull
    public static final String getAncestorLandAndPark(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        if (getAncestorParkOrEmpty(xVar).length() <= 0) {
            return getAncestorLandOrEmpty(xVar);
        }
        return getAncestorLandOrEmpty(xVar) + ", " + getAncestorParkOrEmpty(xVar);
    }

    @NotNull
    public static final String getAncestorLandOrEmpty(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String strIfNullOrEmptyThen = StringExtKt.ifNullOrEmptyThen(xVar.getAncestorLand(), xVar.getAncestorResort());
        return strIfNullOrEmptyThen == null ? "" : strIfNullOrEmptyThen;
    }

    @NotNull
    public static final String getAncestorParkOrEmpty(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        String strIfNullOrEmptyThen = StringExtKt.ifNullOrEmptyThen(xVar.getAncestorThemePark(), xVar.getAncestorEntertainmentVenue());
        return strIfNullOrEmptyThen == null ? "" : strIfNullOrEmptyThen;
    }

    @NotNull
    public static final Coordinates getLocationCoordinates(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        return new Coordinates(xVar.getLatitude(), xVar.getLongitude());
    }
}
