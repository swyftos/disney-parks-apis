package com.disney.wdpro.eservices_ui.resort.self_encode.data.local;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u0000 \u000b2\u00020\u0001:\u0002\n\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration;", "", "builder", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration$Builder;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration$Builder;)V", "defaultDataFile", "", "getDefaultDataFile", "()Ljava/lang/String;", "Builder", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SelfEncodeConfiguration {

    @NotNull
    public static final String WDW_SELF_ENCODE_DATA_MODEL_RESOURCE_FILE = "self_encode_config.json";

    @NotNull
    private final String defaultDataFile;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration$Builder;", "", "<init>", "()V", "value", "", "defaultDataFile", "getDefaultDataFile", "()Ljava/lang/String;", "withDefaultDataFile", "dataFile", "build", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/local/SelfEncodeConfiguration;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private String defaultDataFile = "";

        @NotNull
        public final SelfEncodeConfiguration build() {
            return new SelfEncodeConfiguration(this, null);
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

    public /* synthetic */ SelfEncodeConfiguration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @NotNull
    public String getDefaultDataFile() {
        return this.defaultDataFile;
    }

    private SelfEncodeConfiguration(Builder builder) {
        this.defaultDataFile = builder.getDefaultDataFile();
    }
}
