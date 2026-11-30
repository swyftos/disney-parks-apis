package t20;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.LinkToAccount;
import com.disney.wdpro.facility.model.LinkToAccountHeader;
import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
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
import js.z;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R&\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t0\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010+R \u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lt20/h;", "Landroidx/lifecycle/r1;", "Lt20/g;", "Lbp/a;", "appVersionUtils", "Ljs/z;", "linkToAccountRepository", "<init>", "(Lbp/a;Ljs/z;)V", "", "Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;", "rows", "Lcom/disney/wdpro/support/dashboard/CTA;", "G", "(Ljava/util/List;)Ljava/util/List;", "linkToAccountRowItem", "E", "(Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;)Lcom/disney/wdpro/support/dashboard/CTA;", "", "", "F", "(Lcom/disney/wdpro/facility/model/LinkToAccountRowItem;)Ljava/util/Map;", "item", "", "h", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "Lbp/a;", "Ljs/z;", "Landroidx/lifecycle/r0;", "itemsImpl", "Landroidx/lifecycle/r0;", "Lto/b;", "navigateImpl", "Lto/b;", "Lcom/disney/wdpro/facility/model/LinkToAccountHeader;", "linkToAccountHeader", "Lcom/disney/wdpro/facility/model/LinkToAccountHeader;", "k", "()Lcom/disney/wdpro/facility/model/LinkToAccountHeader;", "J", "(Lcom/disney/wdpro/facility/model/LinkToAccountHeader;)V", "items", "H", "()Landroidx/lifecycle/r0;", "navigate", "I", "()Lto/b;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nviewmodel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 viewmodel.kt\ncom/disney/wdpro/park/morescreen/linking/MoreLinkingViewModelImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1869#2,2:101\n*S KotlinDebug\n*F\n+ 1 viewmodel.kt\ncom/disney/wdpro/park/morescreen/linking/MoreLinkingViewModelImpl\n*L\n74#1:101,2\n*E\n"})
public final class h extends r1 implements g {
    private final bp.a appVersionUtils;
    private final r0<List<CTA>> items;
    private final r0<List<CTA>> itemsImpl;
    private LinkToAccountHeader linkToAccountHeader;
    private final z linkToAccountRepository;
    private final to.b<CTA> navigate;
    private final to.b<CTA> navigateImpl;

    @Inject
    public h(bp.a aVar, z zVar) {
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(zVar, "linkToAccountRepository");
        this.appVersionUtils = aVar;
        this.linkToAccountRepository = zVar;
        r0<List<CTA>> r0Var = new r0<>();
        this.itemsImpl = r0Var;
        to.b<CTA> bVar = new to.b<>();
        this.navigateImpl = bVar;
        LinkToAccount linkToAccountA = zVar.a();
        J(linkToAccountA.getHeader());
        r0Var.setValue(G(linkToAccountA.getRows()));
        this.items = r0Var;
        this.navigate = bVar;
    }

    private final CTA E(LinkToAccountRowItem linkToAccountRowItem) {
        String text = linkToAccountRowItem.getTitle().getText();
        Intrinsics.checkNotNull(text);
        Text text2 = new Text(text, linkToAccountRowItem.getTitle().getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
        Map<String, String> mapF = F(linkToAccountRowItem);
        String url = linkToAccountRowItem.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        return new CTA(text2, new Action.DeepLink(url, (String) null, Boolean.valueOf(linkToAccountRowItem.getNeedsLogin()), 2, (DefaultConstructorMarker) null), mapF, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final Map<String, String> F(LinkToAccountRowItem linkToAccountRowItem) {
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

    private final List<CTA> G(List<? extends LinkToAccountRowItem> rows) {
        String text;
        String url;
        ArrayList arrayList = new ArrayList();
        if (rows != null) {
            for (LinkToAccountRowItem linkToAccountRowItem : rows) {
                if (this.appVersionUtils.b(linkToAccountRowItem.getMinAppVersion(), false) && linkToAccountRowItem.getTitle() != null && (text = linkToAccountRowItem.getTitle().getText()) != null && text.length() != 0 && (url = linkToAccountRowItem.getUrl()) != null && url.length() != 0) {
                    arrayList.add(E(linkToAccountRowItem));
                }
            }
        }
        return arrayList;
    }

    @Override // t20.g
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public r0<List<CTA>> getItems() {
        return this.items;
    }

    @Override // t20.g
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public to.b<CTA> r() {
        return this.navigate;
    }

    public void J(LinkToAccountHeader linkToAccountHeader) {
        this.linkToAccountHeader = linkToAccountHeader;
    }

    @Override // t20.g
    public void h(CTA item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.navigateImpl.setValue(item);
    }

    @Override // t20.g
    /* JADX INFO: renamed from: k, reason: from getter */
    public LinkToAccountHeader getLinkToAccountHeader() {
        return this.linkToAccountHeader;
    }
}
