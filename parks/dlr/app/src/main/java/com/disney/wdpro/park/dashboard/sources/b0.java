package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.CardMedia;
import com.disney.wdpro.facility.model.CardTitle;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.SignInModule;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Inline2ButtonCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/b0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lyn/f;", "dashboardRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lyn/f;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/facility/model/CardTitle;", "cardTitle", "Lcom/disney/wdpro/support/dashboard/Text;", "c", "(Lcom/disney/wdpro/facility/model/CardTitle;)Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/facility/model/CardMedia;", "cardMedia", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "b", "(Lcom/disney/wdpro/facility/model/CardMedia;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/facility/model/CTA;", "modelCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "a", "(Lcom/disney/wdpro/facility/model/CTA;)Lcom/disney/wdpro/support/dashboard/CTA;", "", "", "d", "(Lcom/disney/wdpro/facility/model/CTA;)Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lyn/f;", "Lcom/disney/wdpro/commons/utils/a;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final yn.f dashboardRepository;

    @Inject
    public b0(@NotNull yn.f fVar, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(fVar, "dashboardRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.dashboardRepository = fVar;
        this.appVersionUtils = aVar;
    }

    private final CTA a(com.disney.wdpro.facility.model.CTA modelCta) {
        String deeplink = modelCta != null ? modelCta.getDeeplink() : null;
        if (deeplink != null && !StringsKt.isBlank(deeplink)) {
            String text = modelCta != null ? modelCta.getText() : null;
            if (text != null && !StringsKt.isBlank(text)) {
                Intrinsics.checkNotNull(modelCta);
                String text2 = modelCta.getText();
                Intrinsics.checkNotNull(text2);
                Text text3 = new Text(text2, modelCta.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
                String deeplink2 = modelCta.getDeeplink();
                Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
                return new CTA(text3, new Action.DeepLink(deeplink2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), d(modelCta), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
            }
        }
        return null;
    }

    private final ImageDefinition b(CardMedia cardMedia) {
        String url;
        if (cardMedia == null || (url = cardMedia.getUrl()) == null) {
            return null;
        }
        return new ImageDefinition(url, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, cardMedia.getAccessibility(), (String) null, 0, (Bitmap) null, (String) null, 3966, (DefaultConstructorMarker) null);
    }

    private final Text c(CardTitle cardTitle) {
        String text;
        if (cardTitle == null || (text = cardTitle.getText()) == null) {
            return null;
        }
        String accessibility = cardTitle.getAccessibility();
        return new Text(text, (accessibility == null || StringsKt.isBlank(accessibility)) ? text : cardTitle.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
    }

    private final Map<String, String> d(com.disney.wdpro.facility.model.CTA modelCta) {
        String action;
        DynamicAnalytics analytics = modelCta.getAnalytics();
        if (analytics == null || (action = analytics.getAction()) == null) {
            return null;
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("action", action)});
        Map data = modelCta.getAnalytics().getData();
        if (data == null) {
            data = MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(data);
        return MapsKt.toMap(mapMutableMapOf);
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        newConstraints.getAuthenticated();
        if (newConstraints.getAuthenticated()) {
            writer.delete(CardItem.Module.LOGIN);
            return;
        }
        com.disney.wdpro.dash.g gVarA = this.dashboardRepository.a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "getSignInModule(...)");
        SignInModule signInModule = (SignInModule) CollectionsKt.firstOrNull(gVarA);
        if (signInModule != null) {
            signInModule.getMinAppVersion();
        }
        Objects.toString(signInModule);
        if (signInModule == null || !this.appVersionUtils.b(signInModule.getMinAppVersion(), false)) {
            writer.delete(CardItem.Module.LOGIN);
            return;
        }
        writer.upsert(new Inline2ButtonCardItem(CardItem.Module.LOGIN, (String) null, (String) null, (Text) null, (CardItem.Feature) null, signInModule.getAnalyticsListValue(), b(signInModule.getMedia()), c(signInModule.getTitle()), a(signInModule.getPrimaryCTA()), a(signInModule.getSecondaryCTA()), 30, (DefaultConstructorMarker) null));
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
