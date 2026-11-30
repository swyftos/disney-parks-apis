package com.disney.wdpro.ma.orion.compose.ui;

import j3.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration;", "", "<init>", "()V", "", "getStandByText", "()Ljava/lang/String;", "standByText", "Lj3/e;", "getTimeInfoText", "()Lj3/e;", "timeInfoText", "getContentDescription", "contentDescription", "Enabled", "Disabled", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration$Disabled;", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration$Enabled;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionExperienceStandByContentConfiguration {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration$Disabled;", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration;", "", "standByText", "Lj3/e;", "timeInfoText", "contentDescription", "<init>", "(Ljava/lang/String;Lj3/e;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lj3/e;", "component3", "copy", "(Ljava/lang/String;Lj3/e;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration$Disabled;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStandByText", "Lj3/e;", "getTimeInfoText", "getContentDescription", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disabled extends OrionExperienceStandByContentConfiguration {
        public static final int $stable = 0;

        @NotNull
        private final String contentDescription;

        @NotNull
        private final String standByText;

        @NotNull
        private final e timeInfoText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disabled(@NotNull String str, @NotNull e eVar, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "standByText");
            Intrinsics.checkNotNullParameter(eVar, "timeInfoText");
            Intrinsics.checkNotNullParameter(str2, "contentDescription");
            this.standByText = str;
            this.timeInfoText = eVar;
            this.contentDescription = str2;
        }

        public static /* synthetic */ Disabled copy$default(Disabled disabled, String str, e eVar, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = disabled.standByText;
            }
            if ((i & 2) != 0) {
                eVar = disabled.timeInfoText;
            }
            if ((i & 4) != 0) {
                str2 = disabled.contentDescription;
            }
            return disabled.copy(str, eVar, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStandByText() {
            return this.standByText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final e getTimeInfoText() {
            return this.timeInfoText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Disabled copy(@NotNull String standByText, @NotNull e timeInfoText, @NotNull String contentDescription) {
            Intrinsics.checkNotNullParameter(standByText, "standByText");
            Intrinsics.checkNotNullParameter(timeInfoText, "timeInfoText");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            return new Disabled(standByText, timeInfoText, contentDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disabled)) {
                return false;
            }
            Disabled disabled = (Disabled) other;
            return Intrinsics.areEqual(this.standByText, disabled.standByText) && Intrinsics.areEqual(this.timeInfoText, disabled.timeInfoText) && Intrinsics.areEqual(this.contentDescription, disabled.contentDescription);
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceStandByContentConfiguration
        @NotNull
        public String getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceStandByContentConfiguration
        @NotNull
        public String getStandByText() {
            return this.standByText;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceStandByContentConfiguration
        @NotNull
        public e getTimeInfoText() {
            return this.timeInfoText;
        }

        public int hashCode() {
            return (((this.standByText.hashCode() * 31) + this.timeInfoText.hashCode()) * 31) + this.contentDescription.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disabled(standByText=" + this.standByText + ", timeInfoText=" + this.timeInfoText + ", contentDescription=" + this.contentDescription + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJJ\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b'\u0010\u000e¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration$Enabled;", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration;", "", "standByText", "Lj3/e;", "timeInfoText", "contentDescription", "Lkotlin/Function0;", "", "clickHandler", "ctaText", "<init>", "(Ljava/lang/String;Lj3/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lj3/e;", "component3", "component4", "()Lkotlin/jvm/functions/Function0;", "component5", "copy", "(Ljava/lang/String;Lj3/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration$Enabled;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStandByText", "Lj3/e;", "getTimeInfoText", "getContentDescription", "Lkotlin/jvm/functions/Function0;", "getClickHandler", "getCtaText", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Enabled extends OrionExperienceStandByContentConfiguration {
        public static final int $stable = 0;

        @NotNull
        private final Function0<Unit> clickHandler;

        @NotNull
        private final String contentDescription;

        @Nullable
        private final String ctaText;

        @NotNull
        private final String standByText;

        @NotNull
        private final e timeInfoText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Enabled(@NotNull String str, @NotNull e eVar, @NotNull String str2, @NotNull Function0<Unit> function0, @Nullable String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "standByText");
            Intrinsics.checkNotNullParameter(eVar, "timeInfoText");
            Intrinsics.checkNotNullParameter(str2, "contentDescription");
            Intrinsics.checkNotNullParameter(function0, "clickHandler");
            this.standByText = str;
            this.timeInfoText = eVar;
            this.contentDescription = str2;
            this.clickHandler = function0;
            this.ctaText = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Enabled copy$default(Enabled enabled, String str, e eVar, String str2, Function0 function0, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = enabled.standByText;
            }
            if ((i & 2) != 0) {
                eVar = enabled.timeInfoText;
            }
            if ((i & 4) != 0) {
                str2 = enabled.contentDescription;
            }
            if ((i & 8) != 0) {
                function0 = enabled.clickHandler;
            }
            if ((i & 16) != 0) {
                str3 = enabled.ctaText;
            }
            String str4 = str3;
            String str5 = str2;
            return enabled.copy(str, eVar, str5, function0, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStandByText() {
            return this.standByText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final e getTimeInfoText() {
            return this.timeInfoText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Function0<Unit> component4() {
            return this.clickHandler;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final Enabled copy(@NotNull String standByText, @NotNull e timeInfoText, @NotNull String contentDescription, @NotNull Function0<Unit> clickHandler, @Nullable String ctaText) {
            Intrinsics.checkNotNullParameter(standByText, "standByText");
            Intrinsics.checkNotNullParameter(timeInfoText, "timeInfoText");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
            return new Enabled(standByText, timeInfoText, contentDescription, clickHandler, ctaText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Enabled)) {
                return false;
            }
            Enabled enabled = (Enabled) other;
            return Intrinsics.areEqual(this.standByText, enabled.standByText) && Intrinsics.areEqual(this.timeInfoText, enabled.timeInfoText) && Intrinsics.areEqual(this.contentDescription, enabled.contentDescription) && Intrinsics.areEqual(this.clickHandler, enabled.clickHandler) && Intrinsics.areEqual(this.ctaText, enabled.ctaText);
        }

        @NotNull
        public final Function0<Unit> getClickHandler() {
            return this.clickHandler;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceStandByContentConfiguration
        @NotNull
        public String getContentDescription() {
            return this.contentDescription;
        }

        @Nullable
        public final String getCtaText() {
            return this.ctaText;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceStandByContentConfiguration
        @NotNull
        public String getStandByText() {
            return this.standByText;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceStandByContentConfiguration
        @NotNull
        public e getTimeInfoText() {
            return this.timeInfoText;
        }

        public int hashCode() {
            int iHashCode = ((((((this.standByText.hashCode() * 31) + this.timeInfoText.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.clickHandler.hashCode()) * 31;
            String str = this.ctaText;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Enabled(standByText=" + this.standByText + ", timeInfoText=" + this.timeInfoText + ", contentDescription=" + this.contentDescription + ", clickHandler=" + this.clickHandler + ", ctaText=" + this.ctaText + ")";
        }
    }

    public /* synthetic */ OrionExperienceStandByContentConfiguration(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getContentDescription();

    @NotNull
    public abstract String getStandByText();

    @NotNull
    public abstract e getTimeInfoText();

    private OrionExperienceStandByContentConfiguration() {
    }
}
