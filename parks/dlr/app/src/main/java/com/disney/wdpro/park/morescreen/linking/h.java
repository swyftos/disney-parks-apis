package com.disney.wdpro.park.morescreen.linking;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.LinkToAccount;
import com.disney.wdpro.facility.model.LinkToAccountHeader;
import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.y;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R&\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t0\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010+R \u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/park/morescreen/linking/h;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/park/morescreen/linking/g;", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lyn/y;", "linkToAccountRepository", "<init>", "(Lcom/disney/wdpro/commons/utils/a;Lyn/y;)V", "", "Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;", "rows", "Lcom/disney/wdpro/support/dashboard/CTA;", "t", "(Ljava/util/List;)Ljava/util/List;", "linkToAccountRowItem", "r", "(Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;)Lcom/disney/wdpro/support/dashboard/CTA;", "", "", "s", "(Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;)Ljava/util/Map;", "item", "", "h", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "Lcom/disney/wdpro/commons/utils/a;", "Lyn/y;", "Landroidx/lifecycle/r0;", "itemsImpl", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "navigateImpl", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/facility/model/LinkToAccountHeader;", "linkToAccountHeader", "Lcom/disney/wdpro/facility/model/LinkToAccountHeader;", "j", "()Lcom/disney/wdpro/facility/model/LinkToAccountHeader;", "w", "(Lcom/disney/wdpro/facility/model/LinkToAccountHeader;)V", "items", "u", "()Landroidx/lifecycle/r0;", "navigate", "v", "()Lcom/disney/wdpro/commons/livedata/b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nviewmodel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 viewmodel.kt\ncom/disney/wdpro/park/morescreen/linking/MoreLinkingViewModelImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1869#2,2:101\n*S KotlinDebug\n*F\n+ 1 viewmodel.kt\ncom/disney/wdpro/park/morescreen/linking/MoreLinkingViewModelImpl\n*L\n74#1:101,2\n*E\n"})
public final class h extends r1 implements g {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final r0<List<CTA>> items;

    @NotNull
    private final r0<List<CTA>> itemsImpl;

    @Nullable
    private LinkToAccountHeader linkToAccountHeader;

    @NotNull
    private final y linkToAccountRepository;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<CTA> navigate;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<CTA> navigateImpl;

    @Inject
    public h(@NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull y yVar) {
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(yVar, "linkToAccountRepository");
        this.appVersionUtils = aVar;
        this.linkToAccountRepository = yVar;
        r0<List<CTA>> r0Var = new r0<>();
        this.itemsImpl = r0Var;
        com.disney.wdpro.commons.livedata.b<CTA> bVar = new com.disney.wdpro.commons.livedata.b<>();
        this.navigateImpl = bVar;
        LinkToAccount linkToAccountA = yVar.a();
        w(linkToAccountA.getHeader());
        r0Var.setValue(t(linkToAccountA.getRows()));
        this.items = r0Var;
        this.navigate = bVar;
    }

    private final CTA r(LinkToAccountRowItem linkToAccountRowItem) {
        String text = linkToAccountRowItem.getTitle().getText();
        Intrinsics.checkNotNull(text);
        Text text2 = new Text(text, linkToAccountRowItem.getTitle().getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
        Map<String, String> mapS = s(linkToAccountRowItem);
        String url = linkToAccountRowItem.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        return new CTA(text2, new Action.DeepLink(url, (String) null, Boolean.valueOf(linkToAccountRowItem.getNeedsLogin()), 2, (DefaultConstructorMarker) null), mapS, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final Map<String, String> s(LinkToAccountRowItem linkToAccountRowItem) {
        String action;
        DynamicAnalytics analytics = linkToAccountRowItem.getAnalytics();
        Map mapMapOf = (analytics == null || (action = analytics.getAction()) == null) ? null : MapsKt.mapOf(TuplesKt.to("action", action));
        if (mapMapOf == null) {
            mapMapOf = MapsKt.emptyMap();
        }
        DynamicAnalytics analytics2 = linkToAccountRowItem.getAnalytics();
        Map data = analytics2 != null ? analytics2.getData() : null;
        if (data == null) {
            data = MapsKt.emptyMap();
        }
        return MapsKt.plus(mapMapOf, data);
    }

    private final List<CTA> t(List<? extends LinkToAccountRowItem> rows) {
        String text;
        String url;
        ArrayList arrayList = new ArrayList();
        if (rows != null) {
            for (LinkToAccountRowItem linkToAccountRowItem : rows) {
                if (this.appVersionUtils.b(linkToAccountRowItem.getMinAppVersion(), false) && linkToAccountRowItem.getTitle() != null && (text = linkToAccountRowItem.getTitle().getText()) != null && text.length() != 0 && (url = linkToAccountRowItem.getUrl()) != null && url.length() != 0) {
                    arrayList.add(r(linkToAccountRowItem));
                }
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.park.morescreen.linking.g
    public void h(@NotNull CTA item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.navigateImpl.setValue(item);
    }

    @Override // com.disney.wdpro.park.morescreen.linking.g
    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public LinkToAccountHeader getLinkToAccountHeader() {
        return this.linkToAccountHeader;
    }

    @Override // com.disney.wdpro.park.morescreen.linking.g
    @NotNull
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public r0<List<CTA>> getItems() {
        return this.items;
    }

    @Override // com.disney.wdpro.park.morescreen.linking.g
    @NotNull
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.livedata.b<CTA> m() {
        return this.navigate;
    }

    public void w(@Nullable LinkToAccountHeader linkToAccountHeader) {
        this.linkToAccountHeader = linkToAccountHeader;
    }
}
