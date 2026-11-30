package com.disney.wdpro.ma.orion.ui.common.deeplinks;

import android.text.TextUtils;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkFactory;", "", "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "config", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionVQDeepLinkFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVQDeepLinkFactory.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkFactory\n+ 2 String.kt\nandroidx/core/text/StringKt\n*L\n1#1,70:1\n28#2:71\n28#2:72\n28#2:73\n28#2:74\n28#2:75\n28#2:76\n28#2:77\n*S KotlinDebug\n*F\n+ 1 OrionVQDeepLinkFactory.kt\ncom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionVQDeepLinkFactory\n*L\n20#1:71\n21#1:72\n22#1:73\n29#1:74\n30#1:75\n37#1:76\n38#1:77\n*E\n"})
public final class OrionVQDeepLinkFactory {
    public static final int $stable = 0;

    @Inject
    public OrionVQDeepLinkFactory() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final NavigationEntry<?> createNavigationEntry(@NotNull OrionVQDeepLinkConfig config) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof OrionVQDeepLinkConfig.JoinSingleVQ) {
            OrionVQDeepLinkConfig.JoinSingleVQ joinSingleVQ = (OrionVQDeepLinkConfig.JoinSingleVQ) config;
            return new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(joinSingleVQ.getDeepLinkTemplate(), TuplesKt.to(TextUtils.htmlEncode("{primaryGroupingIdentifier}"), joinSingleVQ.getQueueId()), TuplesKt.to(TextUtils.htmlEncode("{completionDeepLink}"), joinSingleVQ.getCompletionDeepLink()), TuplesKt.to(TextUtils.htmlEncode("{isPlanningPartyPreselectionEnabled}"), joinSingleVQ.getPlanningPartyPreselection()))).k();
        }
        if (config instanceof OrionVQDeepLinkConfig.JoinMultipleVQ) {
            OrionVQDeepLinkConfig.JoinMultipleVQ joinMultipleVQ = (OrionVQDeepLinkConfig.JoinMultipleVQ) config;
            return new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(joinMultipleVQ.getDeepLinkTemplate(), TuplesKt.to(TextUtils.htmlEncode("{primaryGroupingIdentifier}"), joinMultipleVQ.getParkId()), TuplesKt.to(TextUtils.htmlEncode("{completionDeepLink}"), joinMultipleVQ.getCompletionDeepLink()))).k();
        }
        if (!(config instanceof OrionVQDeepLinkConfig.JoinHubVQ)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionVQDeepLinkConfig.JoinHubVQ joinHubVQ = (OrionVQDeepLinkConfig.JoinHubVQ) config;
        return new DeepLinkNavigationEntry.b(OrionDeepLinkCommonUtilsKt.replace(joinHubVQ.getDeepLinkTemplate(), TuplesKt.to(TextUtils.htmlEncode("{primaryGroupingIdentifier}"), joinHubVQ.getHubId()), TuplesKt.to(TextUtils.htmlEncode("{completionDeepLink}"), joinHubVQ.getCompletionDeepLink()))).k();
    }
}
