package com.disney.wdpro.eservices_ui.resort.config;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannels;", "", "destination", "Lcom/disney/wdpro/eservices_ui/resort/config/CouchbaseConfig$Destination;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/config/CouchbaseConfig$Destination;)V", "finder", "Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannel;", "getFinder", "()Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannel;", "countdownChannel", "getCountdownChannel", "selfEncodingChannel", "getSelfEncodingChannel", "getOlciCopiesChannel", "getGetOlciCopiesChannel", "configurations", "getConfigurations", "Builder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CouchBaseChannels {

    @NotNull
    private final CouchBaseChannel configurations;

    @NotNull
    private final CouchBaseChannel countdownChannel;

    @NotNull
    private final CouchbaseConfig.Destination destination;

    @NotNull
    private final CouchBaseChannel finder;

    @NotNull
    private final CouchBaseChannel getOlciCopiesChannel;

    @NotNull
    private final CouchBaseChannel selfEncodingChannel;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannels$Builder;", "", "destination", "Lcom/disney/wdpro/eservices_ui/resort/config/CouchbaseConfig$Destination;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/config/CouchbaseConfig$Destination;)V", "getDestination", "()Lcom/disney/wdpro/eservices_ui/resort/config/CouchbaseConfig$Destination;", "setDestination", "build", "Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannels;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DLRCouchBaseChannels", "WDWCouchBaseChannels", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Builder {

        @NotNull
        private CouchbaseConfig.Destination destination;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannels$Builder$DLRCouchBaseChannels;", "Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannels;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class DLRCouchBaseChannels extends CouchBaseChannels {

            @NotNull
            public static final DLRCouchBaseChannels INSTANCE = new DLRCouchBaseChannels();

            private DLRCouchBaseChannels() {
                super(CouchbaseConfig.Destination.DLR);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannels$Builder$WDWCouchBaseChannels;", "Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannels;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class WDWCouchBaseChannels extends CouchBaseChannels {

            @NotNull
            public static final WDWCouchBaseChannels INSTANCE = new WDWCouchBaseChannels();

            private WDWCouchBaseChannels() {
                super(CouchbaseConfig.Destination.WDW);
            }
        }

        public Builder(@NotNull CouchbaseConfig.Destination destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.destination = destination;
        }

        public static /* synthetic */ Builder copy$default(Builder builder, CouchbaseConfig.Destination destination, int i, Object obj) {
            if ((i & 1) != 0) {
                destination = builder.destination;
            }
            return builder.copy(destination);
        }

        @NotNull
        public final CouchBaseChannels build() {
            return this.destination == CouchbaseConfig.Destination.DLR ? DLRCouchBaseChannels.INSTANCE : WDWCouchBaseChannels.INSTANCE;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CouchbaseConfig.Destination getDestination() {
            return this.destination;
        }

        @NotNull
        public final Builder copy(@NotNull CouchbaseConfig.Destination destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return new Builder(destination);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Builder) && this.destination == ((Builder) other).destination;
        }

        @NotNull
        public final CouchbaseConfig.Destination getDestination() {
            return this.destination;
        }

        public int hashCode() {
            return this.destination.hashCode();
        }

        public final void setDestination(@NotNull CouchbaseConfig.Destination destination) {
            Intrinsics.checkNotNullParameter(destination, "<set-?>");
            this.destination = destination;
        }

        @NotNull
        public String toString() {
            return "Builder(destination=" + this.destination + ")";
        }
    }

    public CouchBaseChannels(@NotNull CouchbaseConfig.Destination destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.destination = destination;
        this.finder = new CouchBaseChannel("FINDER", "finder.1_0", false, 4, null);
        String string = destination.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.countdownChannel = new CouchBaseChannel("COUNTDOWN", lowerCase + ".e-services.1_0", true);
        String lowerCase2 = destination.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        this.selfEncodingChannel = new CouchBaseChannel("SELF-ENCODING", lowerCase2 + ".e-services.1_0", true);
        String lowerCase3 = destination.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        this.getOlciCopiesChannel = new CouchBaseChannel("OLCI-CONFIG", lowerCase3 + ".e-services.1_0", true);
        String lowerCase4 = destination.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        this.configurations = new CouchBaseChannel("CONFIGURATIONS", lowerCase4 + ".configurations.1_0", false);
    }

    @NotNull
    public final CouchBaseChannel getConfigurations() {
        return this.configurations;
    }

    @NotNull
    public final CouchBaseChannel getCountdownChannel() {
        return this.countdownChannel;
    }

    @NotNull
    public final CouchBaseChannel getFinder() {
        return this.finder;
    }

    @NotNull
    public final CouchBaseChannel getGetOlciCopiesChannel() {
        return this.getOlciCopiesChannel;
    }

    @NotNull
    public final CouchBaseChannel getSelfEncodingChannel() {
        return this.selfEncodingChannel;
    }
}
