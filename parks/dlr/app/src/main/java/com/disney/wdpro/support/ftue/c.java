package com.disney.wdpro.support.ftue;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B;\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/ftue/c;", "", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "", "descriptionRichText", "<init>", "(Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/dashboard/Text;", "text", CBSpecialEventsConstants.ICON, "url", "Lcom/disney/wdpro/facility/model/DynamicAnalytics;", "analytics", "(Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/DynamicAnalytics;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "a", "()Lcom/disney/wdpro/support/dashboard/CTA;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final int $stable = 8;

    @NotNull
    private final CTA cta;

    @Nullable
    private final String descriptionRichText;

    public c(@NotNull CTA cta, @Nullable String str) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.cta = cta;
        this.descriptionRichText = str;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescriptionRichText() {
        return this.descriptionRichText;
    }

    public /* synthetic */ c(Text text, String str, String str2, DynamicAnalytics dynamicAnalytics, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(text, str, str2, dynamicAnalytics, (i & 16) != 0 ? null : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Text text, @Nullable String str, @Nullable String str2, @Nullable DynamicAnalytics dynamicAnalytics, @Nullable String str3) {
        this(new CTA(text, new Action.DeepLink(str2 == null ? "" : str2, null, null, 6, null), null, null, str, false, null, null, null, null, null, null, null, null, null, dynamicAnalytics, null, 98284, null), str3);
        Intrinsics.checkNotNullParameter(text, "text");
    }
}
