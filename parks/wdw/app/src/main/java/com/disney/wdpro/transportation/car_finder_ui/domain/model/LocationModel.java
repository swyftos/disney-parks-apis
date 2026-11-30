package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.ChangeTicketDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000e2\u00020\u0001:\u0005\n\u000b\f\r\u000eB\u001d\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\u0003H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "", "locationId", "", "park", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPark", "()Ljava/lang/String;", "toString", ChangeTicketDelegate.THEME_PARK_ENTITLEMENT_TYPE, "Garage", "WaterPark", "Empty", "Companion", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel$Empty;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel$Garage;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel$ThemePark;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel$WaterPark;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public abstract class LocationModel {

    @NotNull
    public static final String CAR_FINDER_ID = "car_finder";

    @NotNull
    public static final String DELIMITER = "-";
    public static final int GARAGE = 4;
    public static final int GARAGE_INDEX = 1;
    public static final int LEVEL_INDEX = 2;
    public static final int LOT_INDEX = 1;
    public static final int PARK_INDEX = 0;
    public static final int SECTION_GARAGE_INDEX = 3;
    public static final int SECTION_INDEX = 2;
    public static final int SECTION_WATER_INDEX = 1;
    public static final int THEME_PARK = 3;
    public static final int WATER_PARK = 2;

    @Nullable
    private final String locationId;

    @NotNull
    private final String park;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel$Empty;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "locationId", "", "<init>", "(Ljava/lang/String;)V", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static class Empty extends LocationModel {
        public Empty(@Nullable String str) {
            super(str, "", null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel$Garage;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "locationId", "", "documentName", "garage", "level", "section", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGarage", "()Ljava/lang/String;", "getLevel", "getSection", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static class Garage extends LocationModel {

        @NotNull
        private final String garage;

        @NotNull
        private final String level;

        @NotNull
        private final String section;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Garage(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            super(str, str2, null);
            Intrinsics.checkNotNullParameter(str2, "documentName");
            Intrinsics.checkNotNullParameter(str3, "garage");
            Intrinsics.checkNotNullParameter(str4, "level");
            Intrinsics.checkNotNullParameter(str5, "section");
            this.garage = str3;
            this.level = str4;
            this.section = str5;
        }

        @NotNull
        public String getGarage() {
            return this.garage;
        }

        @NotNull
        public String getLevel() {
            return this.level;
        }

        @NotNull
        public String getSection() {
            return this.section;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel$ThemePark;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "locationId", "", "documentName", "lot", "section", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLot", "()Ljava/lang/String;", "getSection", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static class ThemePark extends LocationModel {

        @NotNull
        private final String lot;

        @NotNull
        private final String section;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThemePark(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            super(str, str2, null);
            Intrinsics.checkNotNullParameter(str2, "documentName");
            Intrinsics.checkNotNullParameter(str3, "lot");
            Intrinsics.checkNotNullParameter(str4, "section");
            this.lot = str3;
            this.section = str4;
        }

        @NotNull
        public String getLot() {
            return this.lot;
        }

        @NotNull
        public String getSection() {
            return this.section;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel$WaterPark;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "locationId", "", "documentName", "section", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSection", "()Ljava/lang/String;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static class WaterPark extends LocationModel {

        @NotNull
        private final String section;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WaterPark(@Nullable String str, @NotNull String str2, @NotNull String str3) {
            super(str, str2, null);
            Intrinsics.checkNotNullParameter(str2, "documentName");
            Intrinsics.checkNotNullParameter(str3, "section");
            this.section = str3;
        }

        @NotNull
        public String getSection() {
            return this.section;
        }
    }

    public /* synthetic */ LocationModel(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @NotNull
    public String getPark() {
        return this.park;
    }

    @NotNull
    public String toString() {
        String str = this.locationId;
        return str == null ? "" : str;
    }

    private LocationModel(String str, String str2) {
        this.locationId = str;
        this.park = str2;
    }

    public /* synthetic */ LocationModel(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2, null);
    }
}
