package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.park.dashboard.manager.LobOfferModel;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TitleAndIconCardItem;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/z;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/park/dashboard/manager/c;", "lobOffersManager", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "<init>", "(Lcom/disney/wdpro/park/dashboard/manager/c;Lcom/disney/wdpro/park/util/t;)V", "Lcom/disney/wdpro/park/dashboard/manager/b;", "model", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "module", "Lcom/disney/wdpro/support/dashboard/CardItem;", "a", "(Lcom/disney/wdpro/park/dashboard/manager/b;Lcom/disney/wdpro/support/dashboard/CardItem$Module;)Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/park/dashboard/manager/c;", "Lcom/disney/wdpro/park/util/t;", "", "moduleIds", "Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLobOffersSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LobOffersSource.kt\ncom/disney/wdpro/park/dashboard/sources/LobOffersSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1878#2,3:84\n1869#2,2:87\n*S KotlinDebug\n*F\n+ 1 LobOffersSource.kt\ncom/disney/wdpro/park/dashboard/sources/LobOffersSource\n*L\n36#1:84,3\n46#1:87,2\n*E\n"})
public final class z implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.dashboard.manager.c lobOffersManager;

    @NotNull
    private final List<CardItem.Module> moduleIds;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.t performanceTrackingUtil;

    @Inject
    public z(@NotNull com.disney.wdpro.park.dashboard.manager.c cVar, @NotNull com.disney.wdpro.dash.couchbase.t tVar) {
        Intrinsics.checkNotNullParameter(cVar, "lobOffersManager");
        Intrinsics.checkNotNullParameter(tVar, "performanceTrackingUtil");
        this.lobOffersManager = cVar;
        this.performanceTrackingUtil = tVar;
        this.moduleIds = CollectionsKt.listOf(new CardItem.Module[]{CardItem.Module.OFFER_LOB_1, CardItem.Module.OFFER_LOB_2});
    }

    private final CardItem a(LobOfferModel model, CardItem.Module module) {
        if (model != null) {
            String templateType = model.getTemplateType();
            if (Intrinsics.areEqual(templateType, CardItem.Template.SHOWCASE.getId())) {
                Text moduleName = model.getModuleName();
                Text title = model.getTitle();
                String analyticsListValue = model.getAnalyticsListValue();
                return new ShowcaseBaseCardItem(module, (String) null, (String) null, moduleName, analyticsListValue == null ? com.disney.wdpro.park.analytics.a.UNDEFINED : analyticsListValue, model.getPrimaryCta(), model.getSecondaryCta(), model.getModuleCta(), model.getImage(), title, model.getSubtitle(), (Text) null, (ImageOrientation) null, model.d(), (CardItem.Feature) null, 22534, (DefaultConstructorMarker) null);
            }
            if (Intrinsics.areEqual(templateType, CardItem.Template.TITLE_AND_ICON.getId())) {
                Text moduleName2 = model.getModuleName();
                Text title2 = model.getTitle();
                String analyticsListValue2 = model.getAnalyticsListValue();
                String str = analyticsListValue2 == null ? com.disney.wdpro.park.analytics.a.UNDEFINED : analyticsListValue2;
                ImageDefinition image = model.getImage();
                CTA primaryCta = model.getPrimaryCta();
                CTA secondaryCta = model.getSecondaryCta();
                CTA moduleCta = model.getModuleCta();
                ImageDefinition backgroundImage = model.getBackgroundImage();
                return new TitleAndIconCardItem(module, (String) null, (String) null, moduleName2, 0L, str, primaryCta, secondaryCta, moduleCta, title2, image, backgroundImage == null ? new ImageDefinition("", (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null) : backgroundImage, model.d(), (CardItem.Feature) null, 8214, (DefaultConstructorMarker) null);
            }
        }
        return null;
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        if (newConstraints.isFromBackground()) {
            return;
        }
        try {
            List<LobOfferModel> listC = this.lobOffersManager.c();
            if (listC.isEmpty()) {
                Iterator<T> it = this.moduleIds.iterator();
                while (it.hasNext()) {
                    writer.delete((CardItem.Module) it.next());
                }
                return;
            }
            int i = 0;
            for (Object obj : CollectionsKt.take(this.moduleIds, listC.size())) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CardItem.Module module = (CardItem.Module) obj;
                if (listC.get(i) != null) {
                    CardItem cardItemA = a((LobOfferModel) CollectionsKt.getOrNull(listC, i), module);
                    if (cardItemA != null) {
                        writer.upsert(cardItemA);
                        this.performanceTrackingUtil.x();
                    } else {
                        writer.delete(module);
                    }
                } else {
                    writer.delete(module);
                }
                this.performanceTrackingUtil.e();
                i = i2;
            }
        } catch (IOException e) {
            e.toString();
        }
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
