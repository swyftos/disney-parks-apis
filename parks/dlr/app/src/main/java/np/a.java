package np;

import com.disney.wdpro.analytics.k;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0006\u0012\u001a\t\f\u001b\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lnp/a;", "Ljp/a;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lnp/a$e;", "params", StringUtils.EMPTY, "f", "(Lnp/a$e;)V", "Lnp/a$c;", "d", "(Lnp/a$c;)V", "Lnp/a$f;", "g", "(Lnp/a$f;)V", "Lnp/a$d;", "e", "(Lnp/a$d;)V", StringUtils.EMPTY, "tag", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "Companion", "c", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends jp.a {

    @NotNull
    private static final String ACTION_CREDIT_CARD_SELECTED = "CreditCardSelected";

    @NotNull
    private static final String ACTION_DVIC_LIMIT_ALERT = "DvicLimitAlert";

    @NotNull
    private static final String ACTION_DVIC_SELECTED = "DvicSelected";

    @NotNull
    private static final String ACTION_SAVE_TO_PROFILE_CHECK = "SaveDvicToProfileCheck";

    @NotNull
    private static final String ACTION_SAVE_TP_PROFILE_UNCHECK = "SaveDvicToProfileUncheck";

    @NotNull
    private final String tag;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnp/a$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "OPPReview", "ShopInStore", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        OPPReview,
        ShopInStore;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: np.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnp/a$c;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "oneSourceId", "Lnp/a$b;", "linkCategory", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnp/a$b;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "Lnp/a$b;", "a", "()Lnp/a$b;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionCreditCardSelectedParams {
        public static final int $stable = 0;

        @NotNull
        private final b linkCategory;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        public TrackActionCreditCardSelectedParams(@NotNull String str, @NotNull String str2, @NotNull b bVar) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(bVar, "linkCategory");
            this.pageDetailName = str;
            this.oneSourceId = str2;
            this.linkCategory = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getLinkCategory() {
            return this.linkCategory;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionCreditCardSelectedParams)) {
                return false;
            }
            TrackActionCreditCardSelectedParams trackActionCreditCardSelectedParams = (TrackActionCreditCardSelectedParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackActionCreditCardSelectedParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackActionCreditCardSelectedParams.oneSourceId) && this.linkCategory == trackActionCreditCardSelectedParams.linkCategory;
        }

        public int hashCode() {
            return (((this.pageDetailName.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + this.linkCategory.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionCreditCardSelectedParams(pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", linkCategory=" + this.linkCategory + ")";
        }
    }

    /* JADX INFO: renamed from: np.a$d, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lnp/a$d;", StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, "context", "pageDetailName", "oneSourceId", "Lnp/a$b;", "linkCategory", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lnp/a$b;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "Ljava/lang/String;", "d", "c", "Lnp/a$b;", "b", "()Lnp/a$b;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionDvicLimitAlertParams {
        public static final int $stable = 8;

        @NotNull
        private final Map<String, String> context;

        @NotNull
        private final b linkCategory;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        public TrackActionDvicLimitAlertParams(@NotNull Map<String, String> map, @NotNull String str, @NotNull String str2, @NotNull b bVar) {
            Intrinsics.checkNotNullParameter(map, "context");
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(bVar, "linkCategory");
            this.context = map;
            this.pageDetailName = str;
            this.oneSourceId = str2;
            this.linkCategory = bVar;
        }

        @NotNull
        public final Map<String, String> a() {
            return this.context;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getLinkCategory() {
            return this.linkCategory;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionDvicLimitAlertParams)) {
                return false;
            }
            TrackActionDvicLimitAlertParams trackActionDvicLimitAlertParams = (TrackActionDvicLimitAlertParams) other;
            return Intrinsics.areEqual(this.context, trackActionDvicLimitAlertParams.context) && Intrinsics.areEqual(this.pageDetailName, trackActionDvicLimitAlertParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackActionDvicLimitAlertParams.oneSourceId) && this.linkCategory == trackActionDvicLimitAlertParams.linkCategory;
        }

        public int hashCode() {
            return (((((this.context.hashCode() * 31) + this.pageDetailName.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.linkCategory.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionDvicLimitAlertParams(context=" + this.context + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", linkCategory=" + this.linkCategory + ")";
        }
    }

    /* JADX INFO: renamed from: np.a$e, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnp/a$e;", StringUtils.EMPTY, StringUtils.EMPTY, "pageDetailName", "oneSourceId", "Lnp/a$b;", "linkCategory", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnp/a$b;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "Lnp/a$b;", "a", "()Lnp/a$b;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionDvicSelectedParams {
        public static final int $stable = 0;

        @NotNull
        private final b linkCategory;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;

        public TrackActionDvicSelectedParams(@NotNull String str, @NotNull String str2, @NotNull b bVar) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(bVar, "linkCategory");
            this.pageDetailName = str;
            this.oneSourceId = str2;
            this.linkCategory = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getLinkCategory() {
            return this.linkCategory;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionDvicSelectedParams)) {
                return false;
            }
            TrackActionDvicSelectedParams trackActionDvicSelectedParams = (TrackActionDvicSelectedParams) other;
            return Intrinsics.areEqual(this.pageDetailName, trackActionDvicSelectedParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackActionDvicSelectedParams.oneSourceId) && this.linkCategory == trackActionDvicSelectedParams.linkCategory;
        }

        public int hashCode() {
            return (((this.pageDetailName.hashCode() * 31) + this.oneSourceId.hashCode()) * 31) + this.linkCategory.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionDvicSelectedParams(pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", linkCategory=" + this.linkCategory + ")";
        }
    }

    /* JADX INFO: renamed from: np.a$f, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lnp/a$f;", StringUtils.EMPTY, StringUtils.EMPTY, "saveToProfile", StringUtils.EMPTY, "pageDetailName", "oneSourceId", "Lnp/a$b;", "linkCategory", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lnp/a$b;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "Ljava/lang/String;", "c", "b", "Lnp/a$b;", "a", "()Lnp/a$b;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackActionSaveToProfileParams {
        public static final int $stable = 0;

        @NotNull
        private final b linkCategory;

        @NotNull
        private final String oneSourceId;

        @NotNull
        private final String pageDetailName;
        private final boolean saveToProfile;

        public TrackActionSaveToProfileParams(boolean z, @NotNull String str, @NotNull String str2, @NotNull b bVar) {
            Intrinsics.checkNotNullParameter(str, "pageDetailName");
            Intrinsics.checkNotNullParameter(str2, "oneSourceId");
            Intrinsics.checkNotNullParameter(bVar, "linkCategory");
            this.saveToProfile = z;
            this.pageDetailName = str;
            this.oneSourceId = str2;
            this.linkCategory = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getLinkCategory() {
            return this.linkCategory;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPageDetailName() {
            return this.pageDetailName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getSaveToProfile() {
            return this.saveToProfile;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackActionSaveToProfileParams)) {
                return false;
            }
            TrackActionSaveToProfileParams trackActionSaveToProfileParams = (TrackActionSaveToProfileParams) other;
            return this.saveToProfile == trackActionSaveToProfileParams.saveToProfile && Intrinsics.areEqual(this.pageDetailName, trackActionSaveToProfileParams.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, trackActionSaveToProfileParams.oneSourceId) && this.linkCategory == trackActionSaveToProfileParams.linkCategory;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.saveToProfile) * 31) + this.pageDetailName.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.linkCategory.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackActionSaveToProfileParams(saveToProfile=" + this.saveToProfile + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", linkCategory=" + this.linkCategory + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(@NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        String simpleName = Reflection.getOrCreateKotlinClass(a.class).getSimpleName();
        this.tag = simpleName == null ? StringUtils.EMPTY : simpleName;
    }

    @Override // jp.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getTag() {
        return this.tag;
    }

    public final void d(@NotNull TrackActionCreditCardSelectedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", params.getLinkCategory().name());
        map.put("page.detailname", params.getPageDetailName());
        map.put("onesourceid", params.getOneSourceId());
        b(ACTION_CREDIT_CARD_SELECTED, map);
    }

    public final void e(@NotNull TrackActionDvicLimitAlertParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", params.getLinkCategory().name());
        map.put("page.detailname", params.getPageDetailName());
        map.put("onesourceid", params.getOneSourceId());
        map.putAll(params.a());
        b(ACTION_DVIC_LIMIT_ALERT, map);
    }

    public final void f(@NotNull TrackActionDvicSelectedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", params.getLinkCategory().name());
        map.put("page.detailname", params.getPageDetailName());
        map.put("onesourceid", params.getOneSourceId());
        b(ACTION_DVIC_SELECTED, map);
    }

    public final void g(@NotNull TrackActionSaveToProfileParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("link.category", params.getLinkCategory().name());
        map.put("page.detailname", params.getPageDetailName());
        map.put("onesourceid", params.getOneSourceId());
        b(params.getSaveToProfile() ? ACTION_SAVE_TO_PROFILE_CHECK : ACTION_SAVE_TP_PROFILE_UNCHECK, map);
    }
}
