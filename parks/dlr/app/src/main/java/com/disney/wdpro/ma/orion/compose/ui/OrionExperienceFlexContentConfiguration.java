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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006\u0082\u0001\u0002\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration;", "", "<init>", "()V", "", "getFlexText", "()Ljava/lang/String;", "flexText", "getPeptasiaText", "peptasiaText", "Lj3/e;", "getTimeInfoText", "()Lj3/e;", "timeInfoText", "", "isPreexisting", "()Z", "getContentDescription", "contentDescription", "Enabled", "Disabled", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration$Disabled;", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration$Enabled;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionExperienceFlexContentConfiguration {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b\b\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b$\u0010\r¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration$Disabled;", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration;", "", "flexText", "peptasiaText", "Lj3/e;", "timeInfoText", "", "isPreexisting", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lj3/e;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lj3/e;", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lj3/e;ZLjava/lang/String;)Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration$Disabled;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFlexText", "getPeptasiaText", "Lj3/e;", "getTimeInfoText", "Z", "getContentDescription", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disabled extends OrionExperienceFlexContentConfiguration {
        public static final int $stable = 0;

        @NotNull
        private final String contentDescription;

        @NotNull
        private final String flexText;
        private final boolean isPreexisting;

        @NotNull
        private final String peptasiaText;

        @NotNull
        private final e timeInfoText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disabled(@NotNull String str, @NotNull String str2, @NotNull e eVar, boolean z, @NotNull String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "flexText");
            Intrinsics.checkNotNullParameter(str2, "peptasiaText");
            Intrinsics.checkNotNullParameter(eVar, "timeInfoText");
            Intrinsics.checkNotNullParameter(str3, "contentDescription");
            this.flexText = str;
            this.peptasiaText = str2;
            this.timeInfoText = eVar;
            this.isPreexisting = z;
            this.contentDescription = str3;
        }

        public static /* synthetic */ Disabled copy$default(Disabled disabled, String str, String str2, e eVar, boolean z, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = disabled.flexText;
            }
            if ((i & 2) != 0) {
                str2 = disabled.peptasiaText;
            }
            if ((i & 4) != 0) {
                eVar = disabled.timeInfoText;
            }
            if ((i & 8) != 0) {
                z = disabled.isPreexisting;
            }
            if ((i & 16) != 0) {
                str3 = disabled.contentDescription;
            }
            String str4 = str3;
            e eVar2 = eVar;
            return disabled.copy(str, str2, eVar2, z, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFlexText() {
            return this.flexText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPeptasiaText() {
            return this.peptasiaText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final e getTimeInfoText() {
            return this.timeInfoText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsPreexisting() {
            return this.isPreexisting;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Disabled copy(@NotNull String flexText, @NotNull String peptasiaText, @NotNull e timeInfoText, boolean isPreexisting, @NotNull String contentDescription) {
            Intrinsics.checkNotNullParameter(flexText, "flexText");
            Intrinsics.checkNotNullParameter(peptasiaText, "peptasiaText");
            Intrinsics.checkNotNullParameter(timeInfoText, "timeInfoText");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            return new Disabled(flexText, peptasiaText, timeInfoText, isPreexisting, contentDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disabled)) {
                return false;
            }
            Disabled disabled = (Disabled) other;
            return Intrinsics.areEqual(this.flexText, disabled.flexText) && Intrinsics.areEqual(this.peptasiaText, disabled.peptasiaText) && Intrinsics.areEqual(this.timeInfoText, disabled.timeInfoText) && this.isPreexisting == disabled.isPreexisting && Intrinsics.areEqual(this.contentDescription, disabled.contentDescription);
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        @NotNull
        public String getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        @NotNull
        public String getFlexText() {
            return this.flexText;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        @NotNull
        public String getPeptasiaText() {
            return this.peptasiaText;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        @NotNull
        public e getTimeInfoText() {
            return this.timeInfoText;
        }

        public int hashCode() {
            return (((((((this.flexText.hashCode() * 31) + this.peptasiaText.hashCode()) * 31) + this.timeInfoText.hashCode()) * 31) + Boolean.hashCode(this.isPreexisting)) * 31) + this.contentDescription.hashCode();
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        public boolean isPreexisting() {
            return this.isPreexisting;
        }

        @NotNull
        public String toString() {
            return "Disabled(flexText=" + this.flexText + ", peptasiaText=" + this.peptasiaText + ", timeInfoText=" + this.timeInfoText + ", isPreexisting=" + this.isPreexisting + ", contentDescription=" + this.contentDescription + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011J^\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b\b\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b+\u0010\u0011R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b.\u0010\u0011¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration$Enabled;", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration;", "", "flexText", "peptasiaText", "Lj3/e;", "timeInfoText", "", "isPreexisting", "contentDescription", "Lkotlin/Function0;", "", "clickHandler", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lj3/e;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lj3/e;", "component4", "()Z", "component5", "component6", "()Lkotlin/jvm/functions/Function0;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Lj3/e;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration$Enabled;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFlexText", "getPeptasiaText", "Lj3/e;", "getTimeInfoText", "Z", "getContentDescription", "Lkotlin/jvm/functions/Function0;", "getClickHandler", "getCtaText", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Enabled extends OrionExperienceFlexContentConfiguration {
        public static final int $stable = 0;

        @NotNull
        private final Function0<Unit> clickHandler;

        @NotNull
        private final String contentDescription;

        @Nullable
        private final String ctaText;

        @NotNull
        private final String flexText;
        private final boolean isPreexisting;

        @NotNull
        private final String peptasiaText;

        @NotNull
        private final e timeInfoText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Enabled(@NotNull String str, @NotNull String str2, @NotNull e eVar, boolean z, @NotNull String str3, @NotNull Function0<Unit> function0, @Nullable String str4) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "flexText");
            Intrinsics.checkNotNullParameter(str2, "peptasiaText");
            Intrinsics.checkNotNullParameter(eVar, "timeInfoText");
            Intrinsics.checkNotNullParameter(str3, "contentDescription");
            Intrinsics.checkNotNullParameter(function0, "clickHandler");
            this.flexText = str;
            this.peptasiaText = str2;
            this.timeInfoText = eVar;
            this.isPreexisting = z;
            this.contentDescription = str3;
            this.clickHandler = function0;
            this.ctaText = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Enabled copy$default(Enabled enabled, String str, String str2, e eVar, boolean z, String str3, Function0 function0, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = enabled.flexText;
            }
            if ((i & 2) != 0) {
                str2 = enabled.peptasiaText;
            }
            if ((i & 4) != 0) {
                eVar = enabled.timeInfoText;
            }
            if ((i & 8) != 0) {
                z = enabled.isPreexisting;
            }
            if ((i & 16) != 0) {
                str3 = enabled.contentDescription;
            }
            if ((i & 32) != 0) {
                function0 = enabled.clickHandler;
            }
            if ((i & 64) != 0) {
                str4 = enabled.ctaText;
            }
            Function0 function1 = function0;
            String str5 = str4;
            String str6 = str3;
            e eVar2 = eVar;
            return enabled.copy(str, str2, eVar2, z, str6, function1, str5);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFlexText() {
            return this.flexText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPeptasiaText() {
            return this.peptasiaText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final e getTimeInfoText() {
            return this.timeInfoText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsPreexisting() {
            return this.isPreexisting;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final Function0<Unit> component6() {
            return this.clickHandler;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final Enabled copy(@NotNull String flexText, @NotNull String peptasiaText, @NotNull e timeInfoText, boolean isPreexisting, @NotNull String contentDescription, @NotNull Function0<Unit> clickHandler, @Nullable String ctaText) {
            Intrinsics.checkNotNullParameter(flexText, "flexText");
            Intrinsics.checkNotNullParameter(peptasiaText, "peptasiaText");
            Intrinsics.checkNotNullParameter(timeInfoText, "timeInfoText");
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
            return new Enabled(flexText, peptasiaText, timeInfoText, isPreexisting, contentDescription, clickHandler, ctaText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Enabled)) {
                return false;
            }
            Enabled enabled = (Enabled) other;
            return Intrinsics.areEqual(this.flexText, enabled.flexText) && Intrinsics.areEqual(this.peptasiaText, enabled.peptasiaText) && Intrinsics.areEqual(this.timeInfoText, enabled.timeInfoText) && this.isPreexisting == enabled.isPreexisting && Intrinsics.areEqual(this.contentDescription, enabled.contentDescription) && Intrinsics.areEqual(this.clickHandler, enabled.clickHandler) && Intrinsics.areEqual(this.ctaText, enabled.ctaText);
        }

        @NotNull
        public final Function0<Unit> getClickHandler() {
            return this.clickHandler;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        @NotNull
        public String getContentDescription() {
            return this.contentDescription;
        }

        @Nullable
        public final String getCtaText() {
            return this.ctaText;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        @NotNull
        public String getFlexText() {
            return this.flexText;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        @NotNull
        public String getPeptasiaText() {
            return this.peptasiaText;
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        @NotNull
        public e getTimeInfoText() {
            return this.timeInfoText;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.flexText.hashCode() * 31) + this.peptasiaText.hashCode()) * 31) + this.timeInfoText.hashCode()) * 31) + Boolean.hashCode(this.isPreexisting)) * 31) + this.contentDescription.hashCode()) * 31) + this.clickHandler.hashCode()) * 31;
            String str = this.ctaText;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @Override // com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration
        public boolean isPreexisting() {
            return this.isPreexisting;
        }

        @NotNull
        public String toString() {
            return "Enabled(flexText=" + this.flexText + ", peptasiaText=" + this.peptasiaText + ", timeInfoText=" + this.timeInfoText + ", isPreexisting=" + this.isPreexisting + ", contentDescription=" + this.contentDescription + ", clickHandler=" + this.clickHandler + ", ctaText=" + this.ctaText + ")";
        }
    }

    public /* synthetic */ OrionExperienceFlexContentConfiguration(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getContentDescription();

    @NotNull
    public abstract String getFlexText();

    @NotNull
    public abstract String getPeptasiaText();

    @NotNull
    public abstract e getTimeInfoText();

    public abstract boolean isPreexisting();

    private OrionExperienceFlexContentConfiguration() {
    }
}
