package com.disney.wdpro.hawkeye.ui.hub.manage;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ww.HawkeyeMediaTypeTab;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/a;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/a;", "mediaTypeTabsFactory", "Ltq/b;", "Lir/a;", "contentRepository", "Lnv/d;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/a;Ltq/b;Lnv/d;)V", "Lpu/b;", "selectedProductType", "", "s", "(Lpu/b;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guest", "typeId", "t", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lpu/b;)V", "u", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;)V", "v", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/a;", "Ltq/b;", "Lnv/d;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a;", "_mediaTabsState", "Landroidx/lifecycle/r0;", "screenContent", "Lir/a;", "selectedProductTab", "Lpu/b;", "Landroidx/lifecycle/m0;", "r", "()Landroidx/lifecycle/m0;", "mediaTabsState", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGuestMediaTypesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGuestMediaTypesViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeGuestMediaTypesViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n360#2,7:79\n*S KotlinDebug\n*F\n+ 1 HawkeyeGuestMediaTypesViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/HawkeyeGuestMediaTypesViewModel\n*L\n67#1:79,7\n*E\n"})
public final class a extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<AbstractC0046a> _mediaTabsState;

    @NotNull
    private final nv.d analyticsHelper;

    @NotNull
    private final tq.b<ir.a> contentRepository;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.factory.a mediaTypeTabsFactory;

    @Nullable
    private ir.a screenContent;

    @Nullable
    private pu.b selectedProductTab;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a;", "", "<init>", "()V", "b", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0046a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0047a extends AbstractC0046a {
            public static final int $stable = 0;

            @NotNull
            public static final C0047a INSTANCE = new C0047a();

            private C0047a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.a$a$b */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/a$a;", "", "Lww/e;", "mediaTypeTabs", "", "selectedMediaTabIndex", "<init>", "(Ljava/util/List;I)V", "Ljava/util/List;", "a", "()Ljava/util/List;", "I", "b", "()I", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends AbstractC0046a {
            public static final int $stable = 8;

            @NotNull
            private final List<HawkeyeMediaTypeTab> mediaTypeTabs;
            private final int selectedMediaTabIndex;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull List<HawkeyeMediaTypeTab> list, int i) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "mediaTypeTabs");
                this.mediaTypeTabs = list;
                this.selectedMediaTabIndex = i;
            }

            @NotNull
            public final List<HawkeyeMediaTypeTab> a() {
                return this.mediaTypeTabs;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getSelectedMediaTabIndex() {
                return this.selectedMediaTabIndex;
            }
        }

        public /* synthetic */ AbstractC0046a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0046a() {
        }
    }

    @Inject
    public a(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.factory.a aVar, @NotNull tq.b<ir.a> bVar, @NotNull nv.d dVar) {
        Intrinsics.checkNotNullParameter(aVar, "mediaTypeTabsFactory");
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(dVar, "analyticsHelper");
        this.mediaTypeTabsFactory = aVar;
        this.contentRepository = bVar;
        this.analyticsHelper = dVar;
        this._mediaTabsState = new r0<>();
    }

    @NotNull
    public final m0<AbstractC0046a> r() {
        return this._mediaTabsState;
    }

    public final void s(@NotNull pu.b selectedProductType) {
        Intrinsics.checkNotNullParameter(selectedProductType, "selectedProductType");
        Result.Success content = this.contentRepository.getContent();
        if (content instanceof Result.Success) {
            this.selectedProductTab = selectedProductType;
            this.screenContent = (ir.a) content.getData();
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC0046a.C0047a c0047a = AbstractC0046a.C0047a.INSTANCE;
        }
    }

    public final void t(@NotNull HawkeyeSettingsModalAnalyticsData analyticsData, @NotNull HawkeyeHubGuest guest, @Nullable pu.b typeId) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        Intrinsics.checkNotNullParameter(guest, "guest");
        this.analyticsHelper.d(analyticsData, guest.e(), analyticsData.getProductsString(), this.selectedProductTab, typeId);
        this.selectedProductTab = typeId;
    }

    public final void u(@NotNull HawkeyeHubGuest guest) {
        AbstractC0046a.b bVar;
        Intrinsics.checkNotNullParameter(guest, "guest");
        r0<AbstractC0046a> r0Var = this._mediaTabsState;
        ir.a aVar = this.screenContent;
        if (aVar != null) {
            List<HawkeyeMediaTypeTab> listA = this.mediaTypeTabsFactory.a(aVar, guest.a());
            int i = 0;
            if (this.selectedProductTab != null) {
                Iterator<HawkeyeMediaTypeTab> it = listA.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (it.next().getId() == this.selectedProductTab) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            bVar = new AbstractC0046a.b(listA, i);
        } else {
            bVar = null;
        }
        r0Var.setValue(bVar);
    }

    public final void v() {
        pu.b bVar = this.selectedProductTab;
        if (bVar != null) {
            this.analyticsHelper.c(bVar);
        }
    }
}
