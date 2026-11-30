package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.x0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/x0;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "", "isEnabled", "Lkotlin/Function0;", "", "onClickListener", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Z", "c", "()Z", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMediaDetailsSectionRowCtaConfiguration {
    public static final int $stable = 8;
    private final boolean isEnabled;

    @NotNull
    private final Function0<Unit> onClickListener;

    @NotNull
    private final TextWithAccessibility text;

    public HawkeyeMediaDetailsSectionRowCtaConfiguration(@NotNull TextWithAccessibility textWithAccessibility, boolean z, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
        Intrinsics.checkNotNullParameter(function0, "onClickListener");
        this.text = textWithAccessibility;
        this.isEnabled = z;
        this.onClickListener = function0;
    }

    @NotNull
    public final Function0<Unit> a() {
        return this.onClickListener;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMediaDetailsSectionRowCtaConfiguration)) {
            return false;
        }
        HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration = (HawkeyeMediaDetailsSectionRowCtaConfiguration) other;
        return Intrinsics.areEqual(this.text, hawkeyeMediaDetailsSectionRowCtaConfiguration.text) && this.isEnabled == hawkeyeMediaDetailsSectionRowCtaConfiguration.isEnabled && Intrinsics.areEqual(this.onClickListener, hawkeyeMediaDetailsSectionRowCtaConfiguration.onClickListener);
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + Boolean.hashCode(this.isEnabled)) * 31) + this.onClickListener.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeMediaDetailsSectionRowCtaConfiguration(text=" + this.text + ", isEnabled=" + this.isEnabled + ", onClickListener=" + this.onClickListener + ")";
    }
}
