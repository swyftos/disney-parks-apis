package com.disney.wdpro.opp.dine.mvvm.wasabi.domain;

import android.util.DisplayMetrics;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.google.zxing.a;
import com.google.zxing.g;
import com.google.zxing.l;
import com.google.zxing.qrcode.decoder.f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/WasabiQRDensity;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "MIN_WIDTH_RATIO", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "DEFAULT_WIDTH_RATIO", "MAX_WIDTH_RATIO", "QUIET_ZONE_MODULES", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "PRODUCTION_TARGET_MIL", "FALLBACK_MIL_PER_POINT", "validate", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/WasabiQRDensity$Result;", "moduleCount", "widthRatio", "deviceLogicalWidthDp", "milPerPoint", "resolvedModuleCount", "content", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Ljava/lang/String;)Ljava/lang/Integer;", "displayMetrics", "Landroid/util/DisplayMetrics;", "resolveBarcodeWidthRatio", "Result", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WasabiQRDensity {
    public static final int $stable = 0;
    public static final double DEFAULT_WIDTH_RATIO = 0.75d;
    private static final double FALLBACK_MIL_PER_POINT = 6.15d;

    @NotNull
    public static final WasabiQRDensity INSTANCE = new WasabiQRDensity();
    public static final double MAX_WIDTH_RATIO = 0.9d;
    public static final double MIN_WIDTH_RATIO = 0.65d;
    public static final double PRODUCTION_TARGET_MIL = 12.7d;
    public static final int QUIET_ZONE_MODULES = 4;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/WasabiQRDensity$Result;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "moduleCount", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "widthRatio", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modulePt", "moduleMil", "<init>", "(IDDD)V", "getModuleCount", "()I", "getWidthRatio", "()D", "getModulePt", "getModuleMil", "meetsProductionTarget", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMeetsProductionTarget", "()Z", "breachesDensityFloor", "getBreachesDensityFloor", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 0;
        private final int moduleCount;
        private final double moduleMil;
        private final double modulePt;
        private final double widthRatio;

        public Result(int i, double d, double d2, double d3) {
            this.moduleCount = i;
            this.widthRatio = d;
            this.modulePt = d2;
            this.moduleMil = d3;
        }

        public static /* synthetic */ Result copy$default(Result result, int i, double d, double d2, double d3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = result.moduleCount;
            }
            if ((i2 & 2) != 0) {
                d = result.widthRatio;
            }
            if ((i2 & 4) != 0) {
                d2 = result.modulePt;
            }
            if ((i2 & 8) != 0) {
                d3 = result.moduleMil;
            }
            double d4 = d3;
            return result.copy(i, d, d2, d4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getModuleCount() {
            return this.moduleCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getWidthRatio() {
            return this.widthRatio;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getModulePt() {
            return this.modulePt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getModuleMil() {
            return this.moduleMil;
        }

        @NotNull
        public final Result copy(int moduleCount, double widthRatio, double modulePt, double moduleMil) {
            return new Result(moduleCount, widthRatio, modulePt, moduleMil);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.moduleCount == result.moduleCount && Double.compare(this.widthRatio, result.widthRatio) == 0 && Double.compare(this.modulePt, result.modulePt) == 0 && Double.compare(this.moduleMil, result.moduleMil) == 0;
        }

        public final boolean getBreachesDensityFloor() {
            return !getMeetsProductionTarget();
        }

        public final boolean getMeetsProductionTarget() {
            return this.moduleMil >= 12.7d;
        }

        public final int getModuleCount() {
            return this.moduleCount;
        }

        public final double getModuleMil() {
            return this.moduleMil;
        }

        public final double getModulePt() {
            return this.modulePt;
        }

        public final double getWidthRatio() {
            return this.widthRatio;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.moduleCount) * 31) + Double.hashCode(this.widthRatio)) * 31) + Double.hashCode(this.modulePt)) * 31) + Double.hashCode(this.moduleMil);
        }

        @NotNull
        public String toString() {
            return "Result(moduleCount=" + this.moduleCount + ", widthRatio=" + this.widthRatio + ", modulePt=" + this.modulePt + ", moduleMil=" + this.moduleMil + ")";
        }
    }

    private WasabiQRDensity() {
    }

    public static /* synthetic */ double resolveBarcodeWidthRatio$default(WasabiQRDensity wasabiQRDensity, String str, double d, double d2, int i, Object obj) {
        if ((i & 4) != 0) {
            d2 = FALLBACK_MIL_PER_POINT;
        }
        return wasabiQRDensity.resolveBarcodeWidthRatio(str, d, d2);
    }

    public final double milPerPoint(@NotNull DisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
        float f = displayMetrics.xdpi;
        float f2 = displayMetrics.density;
        return (f <= 0.0f || f2 <= 0.0f) ? FALLBACK_MIL_PER_POINT : (((double) f2) * 1000.0d) / ((double) f);
    }

    public final double resolveBarcodeWidthRatio(@NotNull String content, double deviceLogicalWidthDp, double milPerPoint) {
        Intrinsics.checkNotNullParameter(content, "content");
        Integer numResolvedModuleCount = resolvedModuleCount(content);
        if (numResolvedModuleCount == null) {
            return 0.75d;
        }
        int iIntValue = numResolvedModuleCount.intValue();
        if (!validate(iIntValue, 0.75d, deviceLogicalWidthDp, milPerPoint).getBreachesDensityFloor()) {
            return RangesKt.coerceIn(0.75d, 0.65d, 0.9d);
        }
        Result resultValidate = validate(iIntValue, 0.9d, deviceLogicalWidthDp, milPerPoint);
        return resultValidate.getMeetsProductionTarget() ? RangesKt.coerceIn(resultValidate.getWidthRatio(), 0.65d, 0.9d) : RangesKt.coerceIn(0.9d, 0.65d, 0.9d);
    }

    @Nullable
    public final Integer resolvedModuleCount(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            return Integer.valueOf(new l().a(content, a.QR_CODE, 1, 1, MapsKt.mapOf(new Pair[]{TuplesKt.to(g.ERROR_CORRECTION, f.H), TuplesKt.to(g.MARGIN, 0)})).m());
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final Result validate(int moduleCount, double widthRatio, double deviceLogicalWidthDp, double milPerPoint) {
        int i = moduleCount + 8;
        double d = i > 0 ? (deviceLogicalWidthDp * widthRatio) / ((double) i) : 0.0d;
        return new Result(moduleCount, widthRatio, d, d * milPerPoint);
    }
}
