package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", StringUtils.EMPTY, "<init>", "()V", "d", "b", "c", "e", "a", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$a;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$b;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$c;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$d;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$e;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class z {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$a;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends z {
        public static final int $stable = 0;

        @NotNull
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R'\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$b;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", StringUtils.EMPTY, "facilityId", "offerId", "startTime", StringUtils.EMPTY, "distanceIconCode", "Lkotlin/Function1;", StringUtils.EMPTY, "distanceIconCtaAction", "distanceText", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "f", "g", "I", "b", "()I", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "d", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends z {
        public static final int $stable = 0;

        @NotNull
        private final String ctaText;
        private final int distanceIconCode;

        @Nullable
        private final Function1<String, Unit> distanceIconCtaAction;

        @NotNull
        private final String distanceText;

        @NotNull
        private final String facilityId;

        @NotNull
        private final String offerId;

        @NotNull
        private final String startTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, @Nullable Function1<? super String, Unit> function1, @NotNull String str4, @NotNull String str5) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(str2, "offerId");
            Intrinsics.checkNotNullParameter(str3, "startTime");
            Intrinsics.checkNotNullParameter(str4, "distanceText");
            Intrinsics.checkNotNullParameter(str5, "ctaText");
            this.facilityId = str;
            this.offerId = str2;
            this.startTime = str3;
            this.distanceIconCode = i;
            this.distanceIconCtaAction = function1;
            this.distanceText = str4;
            this.ctaText = str5;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getDistanceIconCode() {
            return this.distanceIconCode;
        }

        @Nullable
        public final Function1<String, Unit> c() {
            return this.distanceIconCtaAction;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDistanceText() {
            return this.distanceText;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getStartTime() {
            return this.startTime;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$d;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", StringUtils.EMPTY, "facilityId", "offerId", "startTime", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends z {
        public static final int $stable = 0;

        @NotNull
        private final String ctaText;

        @NotNull
        private final String facilityId;

        @NotNull
        private final String offerId;

        @NotNull
        private final String startTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(str2, "offerId");
            Intrinsics.checkNotNullParameter(str3, "startTime");
            Intrinsics.checkNotNullParameter(str4, "ctaText");
            this.facilityId = str;
            this.offerId = str2;
            this.startTime = str3;
            this.ctaText = str4;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getStartTime() {
            return this.startTime;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$e;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", StringUtils.EMPTY, "iconCode", StringUtils.EMPTY, "errorText", "<init>", "(ILjava/lang/String;)V", "I", "b", "()I", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends z {
        public static final int $stable = 0;

        @NotNull
        private final String errorText;
        private final int iconCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "errorText");
            this.iconCode = i;
            this.errorText = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getErrorText() {
            return this.errorText;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIconCode() {
            return this.iconCode;
        }
    }

    public /* synthetic */ z(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private z() {
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR/\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z$c;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", StringUtils.EMPTY, "facilityId", StringUtils.EMPTY, "Lkotlin/Pair;", "arrivalWindows", "selectedOfferId", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "c", "d", "(Ljava/lang/String;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends z {
        public static final int $stable = 8;

        @NotNull
        private final Map<String, Pair<String, String>> arrivalWindows;

        @NotNull
        private final String facilityId;

        @Nullable
        private String selectedOfferId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String str, @NotNull Map<String, Pair<String, String>> map, @Nullable String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "facilityId");
            Intrinsics.checkNotNullParameter(map, "arrivalWindows");
            this.facilityId = str;
            this.arrivalWindows = map;
            this.selectedOfferId = str2;
        }

        @NotNull
        public final Map<String, Pair<String, String>> a() {
            return this.arrivalWindows;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSelectedOfferId() {
            return this.selectedOfferId;
        }

        public final void d(@Nullable String str) {
            this.selectedOfferId = str;
        }

        public /* synthetic */ c(String str, Map map, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map, (i & 4) != 0 ? null : str2);
        }
    }
}
