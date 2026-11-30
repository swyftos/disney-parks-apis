package com.disney.wdpro.commerce_hybrid_ui.dine.utils;

import android.content.Context;
import com.disney.wdpro.commons.monitor.h;
import com.google.common.base.y;
import com.google.common.collect.e1;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0003\n\u000b\fB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper;", "", "context", "Landroid/content/Context;", "originalDeviceLocale", "Ljava/util/Locale;", "<init>", "(Landroid/content/Context;Ljava/util/Locale;)V", "getDeviceLocation", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper$Location;", "CountryCode", "Companion", "Location", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ForbiddenCountriesHelper {

    @NotNull
    public static final String DISNEYWORLD_EU_URL = "www.disneyworld.eu";

    @NotNull
    public static final String DISNEYWORLD_UK_URL = "www.disneyworld.co.uk";

    @NotNull
    public static final String DISNEYWORLD_US_URL = "disneyworld.disney.go.com";

    @NotNull
    private static final Set<String> EU_COUNTRIES;

    @NotNull
    private static final Set<String> UK_COUNTRIES;

    @NotNull
    private final Context context;

    @Nullable
    private final Locale originalDeviceLocale;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bb\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper$CountryCode;", "", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private interface CountryCode {

        @NotNull
        public static final String AT = "AT";

        @NotNull
        public static final String BE = "BE";

        @NotNull
        public static final String BG = "BG";

        @NotNull
        public static final String CY = "CY";

        @NotNull
        public static final String CZ = "CZ";

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @NotNull
        public static final String DE = "DE";

        @NotNull
        public static final String DK = "DK";

        @NotNull
        public static final String EE = "EE";

        @NotNull
        public static final String ES = "ES";

        @NotNull
        public static final String FI = "FI";

        @NotNull
        public static final String FR = "FR";

        @NotNull
        public static final String GB = "GB";

        @NotNull
        public static final String GBR = "GBR";

        @NotNull
        public static final String GR = "GR";

        @NotNull
        public static final String HR = "HR";

        @NotNull
        public static final String HU = "HU";

        @NotNull
        public static final String IE = "IE";

        @NotNull
        public static final String IRL = "IRL";

        @NotNull
        public static final String IT = "IT";

        @NotNull
        public static final String LT = "LT";

        @NotNull
        public static final String LU = "LU";

        @NotNull
        public static final String LV = "LV";

        @NotNull
        public static final String MT = "MT";

        @NotNull
        public static final String NIR = "NIR";

        @NotNull
        public static final String NL = "NL";

        @NotNull
        public static final String PL = "PL";

        @NotNull
        public static final String PT = "PT";

        @NotNull
        public static final String RO = "RO";

        @NotNull
        public static final String SCT = "SCT";

        @NotNull
        public static final String SE = "SE";

        @NotNull
        public static final String SI = "SI";

        @NotNull
        public static final String SK = "SK";

        @NotNull
        public static final String WLS = "WLS";

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b!\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper$CountryCode$Companion;", "", "<init>", "()V", "GBR", "", "WLS", "SCT", "NIR", "IRL", "AT", "BE", "BG", "HR", "CY", "CZ", "DK", "EE", "FI", "FR", "DE", "GR", "HU", "IT", "LV", "LT", "LU", "MT", "NL", "PL", "PT", "RO", "SK", "SI", "ES", "SE", "IE", "GB", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            @NotNull
            public static final String AT = "AT";

            @NotNull
            public static final String BE = "BE";

            @NotNull
            public static final String BG = "BG";

            @NotNull
            public static final String CY = "CY";

            @NotNull
            public static final String CZ = "CZ";

            @NotNull
            public static final String DE = "DE";

            @NotNull
            public static final String DK = "DK";

            @NotNull
            public static final String EE = "EE";

            @NotNull
            public static final String ES = "ES";

            @NotNull
            public static final String FI = "FI";

            @NotNull
            public static final String FR = "FR";

            @NotNull
            public static final String GB = "GB";

            @NotNull
            public static final String GBR = "GBR";

            @NotNull
            public static final String GR = "GR";

            @NotNull
            public static final String HR = "HR";

            @NotNull
            public static final String HU = "HU";

            @NotNull
            public static final String IE = "IE";

            @NotNull
            public static final String IRL = "IRL";

            @NotNull
            public static final String IT = "IT";

            @NotNull
            public static final String LT = "LT";

            @NotNull
            public static final String LU = "LU";

            @NotNull
            public static final String LV = "LV";

            @NotNull
            public static final String MT = "MT";

            @NotNull
            public static final String NIR = "NIR";

            @NotNull
            public static final String NL = "NL";

            @NotNull
            public static final String PL = "PL";

            @NotNull
            public static final String PT = "PT";

            @NotNull
            public static final String RO = "RO";

            @NotNull
            public static final String SCT = "SCT";

            @NotNull
            public static final String SE = "SE";

            @NotNull
            public static final String SI = "SI";

            @NotNull
            public static final String SK = "SK";

            @NotNull
            public static final String WLS = "WLS";

            private Companion() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper$Location;", "", "<init>", "(Ljava/lang/String;I)V", "NON_UK_EU", "UK", "EU", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Location {
        NON_UK_EU,
        UK,
        EU;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Location> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        e1 e1VarD = e1.D("GB", "GBR", "NIR", "SCT", "WLS");
        Intrinsics.checkNotNullExpressionValue(e1VarD, "of(...)");
        UK_COUNTRIES = e1VarD;
        e1 e1VarE = e1.E("AT", "BE", "BG", "HR", "CY", "CZ", new String[]{"DK", "EE", "FI", "FR", "DE", "GR", "HU", "IT", "LV", "LT", "LU", "MT", "NL", "PL", "PT", "RO", "SK", "SI", "ES", "SE", "IE", "IRL"});
        Intrinsics.checkNotNullExpressionValue(e1VarE, "of(...)");
        EU_COUNTRIES = e1VarE;
    }

    @Inject
    public ForbiddenCountriesHelper(@NotNull Context context, @Nullable Locale locale) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.originalDeviceLocale = locale;
    }

    @NotNull
    public final Location getDeviceLocation() {
        Location location;
        String strC = h.c(this.context);
        if (!y.b(strC)) {
            if (UK_COUNTRIES.contains(strC)) {
                return Location.UK;
            }
            return EU_COUNTRIES.contains(strC) ? Location.EU : Location.NON_UK_EU;
        }
        Locale locale = this.originalDeviceLocale;
        if (locale != null) {
            try {
                if (UK_COUNTRIES.contains(locale.getCountry())) {
                    location = Location.UK;
                } else {
                    location = EU_COUNTRIES.contains(locale.getCountry()) ? Location.EU : Location.NON_UK_EU;
                }
            } catch (MissingResourceException unused) {
                location = Location.NON_UK_EU;
            }
            if (location != null) {
                return location;
            }
        }
        return Location.NON_UK_EU;
    }
}
