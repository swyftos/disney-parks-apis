package com.disney.wdpro.ma.orion.compose.models.jam.pamModel;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u000bHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestItemComposableConfig;", "", "guestList", "", "Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestComposableConfig;", "guestBtnText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestBtn", "Lkotlin/Function0;", "", "enabled", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Z)V", "getGuestList", "()Ljava/util/List;", "getGuestBtnText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGuestBtn", "()Lkotlin/jvm/functions/Function0;", "getEnabled", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JamGuestItemComposableConfig {
    public static final int $stable = 8;
    private final boolean enabled;

    @NotNull
    private final Function0<Unit> guestBtn;

    @NotNull
    private final TextWithAccessibility guestBtnText;

    @Nullable
    private final List<JamGuestComposableConfig> guestList;

    public JamGuestItemComposableConfig(@Nullable List<JamGuestComposableConfig> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0, boolean z) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "guestBtnText");
        Intrinsics.checkNotNullParameter(function0, "guestBtn");
        this.guestList = list;
        this.guestBtnText = textWithAccessibility;
        this.guestBtn = function0;
        this.enabled = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JamGuestItemComposableConfig copy$default(JamGuestItemComposableConfig jamGuestItemComposableConfig, List list, TextWithAccessibility textWithAccessibility, Function0 function0, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = jamGuestItemComposableConfig.guestList;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = jamGuestItemComposableConfig.guestBtnText;
        }
        if ((i & 4) != 0) {
            function0 = jamGuestItemComposableConfig.guestBtn;
        }
        if ((i & 8) != 0) {
            z = jamGuestItemComposableConfig.enabled;
        }
        return jamGuestItemComposableConfig.copy(list, textWithAccessibility, function0, z);
    }

    @Nullable
    public final List<JamGuestComposableConfig> component1() {
        return this.guestList;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getGuestBtnText() {
        return this.guestBtnText;
    }

    @NotNull
    public final Function0<Unit> component3() {
        return this.guestBtn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final JamGuestItemComposableConfig copy(@Nullable List<JamGuestComposableConfig> guestList, @NotNull TextWithAccessibility guestBtnText, @NotNull Function0<Unit> guestBtn, boolean enabled) {
        Intrinsics.checkNotNullParameter(guestBtnText, "guestBtnText");
        Intrinsics.checkNotNullParameter(guestBtn, "guestBtn");
        return new JamGuestItemComposableConfig(guestList, guestBtnText, guestBtn, enabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JamGuestItemComposableConfig)) {
            return false;
        }
        JamGuestItemComposableConfig jamGuestItemComposableConfig = (JamGuestItemComposableConfig) other;
        return Intrinsics.areEqual(this.guestList, jamGuestItemComposableConfig.guestList) && Intrinsics.areEqual(this.guestBtnText, jamGuestItemComposableConfig.guestBtnText) && Intrinsics.areEqual(this.guestBtn, jamGuestItemComposableConfig.guestBtn) && this.enabled == jamGuestItemComposableConfig.enabled;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final Function0<Unit> getGuestBtn() {
        return this.guestBtn;
    }

    @NotNull
    public final TextWithAccessibility getGuestBtnText() {
        return this.guestBtnText;
    }

    @Nullable
    public final List<JamGuestComposableConfig> getGuestList() {
        return this.guestList;
    }

    public int hashCode() {
        List<JamGuestComposableConfig> list = this.guestList;
        return ((((((list == null ? 0 : list.hashCode()) * 31) + this.guestBtnText.hashCode()) * 31) + this.guestBtn.hashCode()) * 31) + Boolean.hashCode(this.enabled);
    }

    @NotNull
    public String toString() {
        return "JamGuestItemComposableConfig(guestList=" + this.guestList + ", guestBtnText=" + this.guestBtnText + ", guestBtn=" + this.guestBtn + ", enabled=" + this.enabled + ")";
    }

    public /* synthetic */ JamGuestItemComposableConfig(List list, TextWithAccessibility textWithAccessibility, Function0 function0, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, textWithAccessibility, (i & 4) != 0 ? new Function0() { // from class: kz.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 8) != 0 ? true : z);
    }
}
