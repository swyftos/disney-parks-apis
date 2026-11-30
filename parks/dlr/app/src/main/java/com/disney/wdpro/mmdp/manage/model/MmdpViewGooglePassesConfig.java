package com.disney.wdpro.mmdp.manage.model;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpViewGooglePassesCtaContent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/model/MmdpViewGooglePassesConfig;", "", "content", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;", "navigationAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;Lkotlin/jvm/functions/Function1;)V", "getContent", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;", "getNavigationAction", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpViewGooglePassesConfig {

    @NotNull
    private final MmdpViewGooglePassesCtaContent content;

    @NotNull
    private final Function1<IntentNavigationEntry, Unit> navigationAction;

    public MmdpViewGooglePassesConfig(@NotNull MmdpViewGooglePassesCtaContent mmdpViewGooglePassesCtaContent, @NotNull Function1<? super IntentNavigationEntry, Unit> function1) {
        Intrinsics.checkNotNullParameter(mmdpViewGooglePassesCtaContent, "content");
        Intrinsics.checkNotNullParameter(function1, "navigationAction");
        this.content = mmdpViewGooglePassesCtaContent;
        this.navigationAction = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpViewGooglePassesConfig copy$default(MmdpViewGooglePassesConfig mmdpViewGooglePassesConfig, MmdpViewGooglePassesCtaContent mmdpViewGooglePassesCtaContent, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpViewGooglePassesCtaContent = mmdpViewGooglePassesConfig.content;
        }
        if ((i & 2) != 0) {
            function1 = mmdpViewGooglePassesConfig.navigationAction;
        }
        return mmdpViewGooglePassesConfig.copy(mmdpViewGooglePassesCtaContent, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpViewGooglePassesCtaContent getContent() {
        return this.content;
    }

    @NotNull
    public final Function1<IntentNavigationEntry, Unit> component2() {
        return this.navigationAction;
    }

    @NotNull
    public final MmdpViewGooglePassesConfig copy(@NotNull MmdpViewGooglePassesCtaContent content, @NotNull Function1<? super IntentNavigationEntry, Unit> navigationAction) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(navigationAction, "navigationAction");
        return new MmdpViewGooglePassesConfig(content, navigationAction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpViewGooglePassesConfig)) {
            return false;
        }
        MmdpViewGooglePassesConfig mmdpViewGooglePassesConfig = (MmdpViewGooglePassesConfig) other;
        return Intrinsics.areEqual(this.content, mmdpViewGooglePassesConfig.content) && Intrinsics.areEqual(this.navigationAction, mmdpViewGooglePassesConfig.navigationAction);
    }

    @NotNull
    public final MmdpViewGooglePassesCtaContent getContent() {
        return this.content;
    }

    @NotNull
    public final Function1<IntentNavigationEntry, Unit> getNavigationAction() {
        return this.navigationAction;
    }

    public int hashCode() {
        return (this.content.hashCode() * 31) + this.navigationAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpViewGooglePassesConfig(content=" + this.content + ", navigationAction=" + this.navigationAction + ")";
    }
}
