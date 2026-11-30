package hu;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0013\u0010\u0012J9\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, d2 = {"Lhu/f;", "", "<init>", "()V", "Lhu/f$b;", "hawkeyeAnalyticsProduct", "", "units", "", "isPrimary", "", "Lhu/f$a;", "bandStatusList", "", "productPrefix", "d", "(Lhu/f$b;ILjava/lang/Boolean;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "g", "(Lhu/f$b;ILjava/lang/Boolean;Ljava/util/List;)Ljava/lang/String;", "c", "h", "MB_PREFIX", "Ljava/lang/String;", "TIX_PREFIX", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {
    public static final int $stable = 0;

    @NotNull
    public static final f INSTANCE = new f();

    @NotNull
    public static final String MB_PREFIX = "MB";

    @NotNull
    public static final String TIX_PREFIX = "tix";

    /* JADX INFO: renamed from: hu.f$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0013\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lhu/f$a;", "", "Lhu/f$a$a;", "primaryStatus", "Lhu/f$a$b;", "secondaryStatus", "<init>", "(Lhu/f$a$a;Lhu/f$a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lhu/f$a$a;", "a", "()Lhu/f$a$a;", "Lhu/f$a$b;", "b", "()Lhu/f$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BandStatus {
        public static final int $stable = 0;

        @NotNull
        private final EnumC0007a primaryStatus;

        @NotNull
        private final b secondaryStatus;

        /* JADX INFO: renamed from: hu.f$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lhu/f$a$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "ACTIVATED", "DEACTIVATED", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum EnumC0007a {
            ACTIVATED("Activated"),
            DEACTIVATED("Deactivated");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            private final String value;

            EnumC0007a(String str) {
                this.value = str;
            }

            @NotNull
            public static EnumEntries<EnumC0007a> getEntries() {
                return $ENTRIES;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        /* JADX INFO: renamed from: hu.f$a$b */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lhu/f$a$b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "LINKED", "PAIRED", "LOST", "NONE", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum b {
            LINKED("Linked"),
            PAIRED("Paired"),
            LOST("Lost"),
            NONE("None");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            private final String value;

            b(String str) {
                this.value = str;
            }

            @NotNull
            public static EnumEntries<b> getEntries() {
                return $ENTRIES;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public BandStatus(@NotNull EnumC0007a enumC0007a, @NotNull b bVar) {
            Intrinsics.checkNotNullParameter(enumC0007a, "primaryStatus");
            Intrinsics.checkNotNullParameter(bVar, "secondaryStatus");
            this.primaryStatus = enumC0007a;
            this.secondaryStatus = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final EnumC0007a getPrimaryStatus() {
            return this.primaryStatus;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getSecondaryStatus() {
            return this.secondaryStatus;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BandStatus)) {
                return false;
            }
            BandStatus bandStatus = (BandStatus) other;
            return this.primaryStatus == bandStatus.primaryStatus && this.secondaryStatus == bandStatus.secondaryStatus;
        }

        public int hashCode() {
            return (this.primaryStatus.hashCode() * 31) + this.secondaryStatus.hashCode();
        }

        @NotNull
        public String toString() {
            return "BandStatus(primaryStatus=" + this.primaryStatus + ", secondaryStatus=" + this.secondaryStatus + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0014"}, d2 = {"Lhu/f$b;", "", "Lhu/f$b$a;", "analyticsProductName", "", "productId", "<init>", "(Lhu/f$b$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lhu/f$b$a;", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class b {
        public static final int $stable = 0;

        @NotNull
        private final a analyticsProductName;

        @NotNull
        private final String productId;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lhu/f$b$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "MAGIC_BAND_PLUS", "MAGIC_BAND", "ADMISSION_CARD", "MEP", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum a {
            MAGIC_BAND_PLUS("MagicBandPlus"),
            MAGIC_BAND("MagicBand"),
            ADMISSION_CARD("AdmissionCard"),
            MEP("MEP");

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            private final String value;

            a(String str) {
                this.value = str;
            }

            @NotNull
            public static EnumEntries<a> getEntries() {
                return $ENTRIES;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        public b(@NotNull a aVar, @NotNull String str) {
            Intrinsics.checkNotNullParameter(aVar, "analyticsProductName");
            Intrinsics.checkNotNullParameter(str, "productId");
            this.analyticsProductName = aVar;
            this.productId = str;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return this.analyticsProductName == bVar.analyticsProductName && Intrinsics.areEqual(this.productId, bVar.productId);
        }

        public int hashCode() {
            return (this.analyticsProductName.hashCode() * 31) + this.productId.hashCode();
        }

        @NotNull
        public String toString() {
            return this.analyticsProductName.getValue() + ":" + this.productId;
        }
    }

    private f() {
    }

    private final String d(b hawkeyeAnalyticsProduct, final int units, final Boolean isPrimary, final List<BandStatus> bandStatusList, String productPrefix) {
        return MAAnalyticsProductString.Companion.createProductString(productPrefix, hawkeyeAnalyticsProduct.toString(), units, "0.00", new Function1() { // from class: hu.d
            public final Object invoke(Object obj) {
                return f.e(isPrimary, units, bandStatusList, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Boolean bool, int i, List list, MAAnalyticsProductString.Builder builder) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (bool != null && bool.booleanValue()) {
            builder.addEvent("event140=1");
        }
        builder.addEvent("event193=" + i);
        if (list.isEmpty()) {
            str = "";
        } else {
            str = "evar103=" + CollectionsKt.joinToString$default(list, CheckoutConstants.PRODUCT_STRING_JOINER_COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: hu.e
                public final Object invoke(Object obj) {
                    return f.f((f.BandStatus) obj);
                }
            }, 30, (Object) null);
        }
        builder.addConversionVar(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence f(BandStatus bandStatus) {
        Intrinsics.checkNotNullParameter(bandStatus, "it");
        return bandStatus.getPrimaryStatus().getValue() + ":" + bandStatus.getSecondaryStatus().getValue();
    }

    @NotNull
    public final String c(@NotNull b hawkeyeAnalyticsProduct, int units, @Nullable Boolean isPrimary, @NotNull List<BandStatus> bandStatusList) {
        Intrinsics.checkNotNullParameter(hawkeyeAnalyticsProduct, "hawkeyeAnalyticsProduct");
        Intrinsics.checkNotNullParameter(bandStatusList, "bandStatusList");
        return d(hawkeyeAnalyticsProduct, units, isPrimary, bandStatusList, TIX_PREFIX);
    }

    @NotNull
    public final String g(@NotNull b hawkeyeAnalyticsProduct, int units, @Nullable Boolean isPrimary, @NotNull List<BandStatus> bandStatusList) {
        Intrinsics.checkNotNullParameter(hawkeyeAnalyticsProduct, "hawkeyeAnalyticsProduct");
        Intrinsics.checkNotNullParameter(bandStatusList, "bandStatusList");
        return d(hawkeyeAnalyticsProduct, units, isPrimary, bandStatusList, TIX_PREFIX);
    }

    @NotNull
    public final String h(@NotNull b hawkeyeAnalyticsProduct, int units, @Nullable Boolean isPrimary, @NotNull List<BandStatus> bandStatusList) {
        Intrinsics.checkNotNullParameter(hawkeyeAnalyticsProduct, "hawkeyeAnalyticsProduct");
        Intrinsics.checkNotNullParameter(bandStatusList, "bandStatusList");
        return d(hawkeyeAnalyticsProduct, units, isPrimary, bandStatusList, MB_PREFIX);
    }
}
