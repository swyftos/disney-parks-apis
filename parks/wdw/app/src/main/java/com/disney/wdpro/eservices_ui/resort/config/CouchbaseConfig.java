package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/CouchbaseConfig;", "", "<init>", "()V", "Destination", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CouchbaseConfig {

    @NotNull
    public static final String DESTINATION_DLR = "dlr";

    @NotNull
    public static final String DESTINATION_WDW = "wdw";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/CouchbaseConfig$Destination;", "", "key", "", ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getDescription", "DLR", "WDW", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Destination {
        DLR(CouchbaseConfig.DESTINATION_DLR, "DLR - Disneyland"),
        WDW(CouchbaseConfig.DESTINATION_WDW, "WDW - Disney World");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String description;

        @NotNull
        private final String key;

        Destination(String str, String str2) {
            this.key = str;
            this.description = str2;
        }

        @NotNull
        public static EnumEntries<Destination> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }
}
