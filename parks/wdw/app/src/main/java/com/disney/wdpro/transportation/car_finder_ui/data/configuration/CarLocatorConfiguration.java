package com.disney.wdpro.transportation.car_finder_ui.data.configuration;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u0000 \u000b2\u00020\u0001:\u0002\n\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration;", "", "builder", "Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration$Builder;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration$Builder;)V", "defaultDataFile", "", "getDefaultDataFile", "()Ljava/lang/String;", "Builder", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public class CarLocatorConfiguration {

    @NotNull
    public static final String DLR_DATA_MODEL_RESOURCE_FILE = "dlr_static_data_model.json";

    @NotNull
    public static final String WDW_DATA_MODEL_RESOURCE_FILE = "assets/wdw_static_data_model.json";

    @NotNull
    private final String defaultDataFile;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration$Builder;", "", "<init>", "()V", "value", "", "defaultDataFile", "getDefaultDataFile", "()Ljava/lang/String;", "withDefaultDataFile", "dataFile", "build", "Lcom/disney/wdpro/transportation/car_finder_ui/data/configuration/CarLocatorConfiguration;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final class Builder {

        @NotNull
        private String defaultDataFile = "";

        @NotNull
        public final CarLocatorConfiguration build() {
            return new CarLocatorConfiguration(this, null);
        }

        @NotNull
        public final String getDefaultDataFile() {
            return this.defaultDataFile;
        }

        @NotNull
        public final Builder withDefaultDataFile(@NotNull String dataFile) {
            Intrinsics.checkNotNullParameter(dataFile, "dataFile");
            this.defaultDataFile = dataFile;
            return this;
        }
    }

    public /* synthetic */ CarLocatorConfiguration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @NotNull
    public String getDefaultDataFile() {
        return this.defaultDataFile;
    }

    private CarLocatorConfiguration(Builder builder) {
        this.defaultDataFile = builder.getDefaultDataFile();
    }
}
