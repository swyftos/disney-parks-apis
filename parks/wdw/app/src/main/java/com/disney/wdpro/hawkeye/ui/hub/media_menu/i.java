package com.disney.wdpro.hawkeye.ui.hub.media_menu;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.analytics.HawkeyeMediaTypeMenuAnalyticsData;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0002\"#B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8F¢\u0006\u0006\u001a\u0004\b \u0010\u001e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i;", "Landroidx/lifecycle/r1;", "Lhr/b;", "Lls/b;", "contentRepository", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/factory/a;", "itemFactory", "Lwx/a;", "analyticsHelper", "<init>", "(Lhr/b;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/factory/a;Lwx/a;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "analyticsData", "", "u", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;)V", "Lhr/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/factory/a;", "Lwx/a;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a;", "_viewStateLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$b;", "_mediaTypeSelectionLiveData", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Landroidx/lifecycle/m0;", "t", "()Landroidx/lifecycle/m0;", "viewStateLiveData", "s", "mediaTypeSelectionLiveData", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<SelectionData> _mediaTypeSelectionLiveData;

    @NotNull
    private final r0<a> _viewStateLiveData;

    @NotNull
    private final wx.a analyticsHelper;

    @NotNull
    private final hr.b<ls.b> contentRepository;
    private HawkeyeHubGuest guest;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a itemFactory;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a;", "", "<init>", "()V", "b", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.media_menu.i$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0073a extends a {
            public static final int $stable = 0;

            @NotNull
            public static final C0073a INSTANCE = new C0073a();

            private C0073a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.media_menu.i$a$b, reason: from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestName", "", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g;", "items", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "b", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loaded extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility guestName;

            @NotNull
            private final List<HawkeyeMediaTypeMenuItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loaded(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<HawkeyeMediaTypeMenuItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "guestName");
                Intrinsics.checkNotNullParameter(list, "items");
                this.guestName = textWithAccessibility;
                this.items = list;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getGuestName() {
                return this.guestName;
            }

            @NotNull
            public final List<HawkeyeMediaTypeMenuItem> b() {
                return this.items;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loaded)) {
                    return false;
                }
                Loaded loaded = (Loaded) other;
                return Intrinsics.areEqual(this.guestName, loaded.guestName) && Intrinsics.areEqual(this.items, loaded.items);
            }

            public int hashCode() {
                return (this.guestName.hashCode() * 31) + this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loaded(guestName=" + this.guestName + ", items=" + this.items + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.media_menu.i$b, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$b;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcv/b;", "productTypeId", "", "isMediaLinked", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcv/b;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "a", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcv/b;", "b", "()Lcv/b;", "Z", "c", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SelectionData {
        public static final int $stable = 8;

        @NotNull
        private final HawkeyeHubGuest guest;
        private final boolean isMediaLinked;

        @NotNull
        private final cv.b productTypeId;

        public SelectionData(@NotNull HawkeyeHubGuest hawkeyeHubGuest, @NotNull cv.b bVar, boolean z) {
            Intrinsics.checkNotNullParameter(hawkeyeHubGuest, ParkReservationModuleDTO.GUEST_KEY);
            Intrinsics.checkNotNullParameter(bVar, "productTypeId");
            this.guest = hawkeyeHubGuest;
            this.productTypeId = bVar;
            this.isMediaLinked = z;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeHubGuest getGuest() {
            return this.guest;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final cv.b getProductTypeId() {
            return this.productTypeId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsMediaLinked() {
            return this.isMediaLinked;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectionData)) {
                return false;
            }
            SelectionData selectionData = (SelectionData) other;
            return Intrinsics.areEqual(this.guest, selectionData.guest) && this.productTypeId == selectionData.productTypeId && this.isMediaLinked == selectionData.isMediaLinked;
        }

        public int hashCode() {
            return (((this.guest.hashCode() * 31) + this.productTypeId.hashCode()) * 31) + Boolean.hashCode(this.isMediaLinked);
        }

        @NotNull
        public String toString() {
            return "SelectionData(guest=" + this.guest + ", productTypeId=" + this.productTypeId + ", isMediaLinked=" + this.isMediaLinked + ")";
        }
    }

    @Inject
    public i(@NotNull hr.b<ls.b> bVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a aVar, @NotNull wx.a aVar2) {
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(aVar, "itemFactory");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsHelper");
        this.contentRepository = bVar;
        this.itemFactory = aVar;
        this.analyticsHelper = aVar2;
        this._viewStateLiveData = new r0<>();
        this._mediaTypeSelectionLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(i iVar, HawkeyeMediaTypeMenuAnalyticsData hawkeyeMediaTypeMenuAnalyticsData, HawkeyeHubGuest hawkeyeHubGuest, cv.b bVar, com.disney.wdpro.hawkeye.ui.hub.media_menu.a aVar, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "productTypeId");
        Intrinsics.checkNotNullParameter(aVar, uy.c.MEDIA_TYPE);
        iVar.analyticsHelper.c(bVar, aVar, hawkeyeMediaTypeMenuAnalyticsData);
        iVar._mediaTypeSelectionLiveData.setValue(new SelectionData(hawkeyeHubGuest, bVar, z));
        return Unit.INSTANCE;
    }

    @NotNull
    public final m0<SelectionData> s() {
        return this._mediaTypeSelectionLiveData;
    }

    @NotNull
    public final m0<a> t() {
        return this._viewStateLiveData;
    }

    public final void u(@NotNull final HawkeyeHubGuest guest, @NotNull final HawkeyeMediaTypeMenuAnalyticsData analyticsData) {
        Object loaded;
        Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        this.guest = guest;
        r0<a> r0Var = this._viewStateLiveData;
        Result.Success content = this.contentRepository.getContent();
        if (content instanceof Result.Success) {
            Result.Success success = content;
            loaded = new a.Loaded(new TextWithAccessibility(guest.d().c(), ((ls.b) success.getData()).a(guest.d().c())), this.itemFactory.a(guest.c(), guest.a(), (ls.b) success.getData(), new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.media_menu.h
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i.v(this.a, analyticsData, guest, (cv.b) obj, (a) obj2, ((Boolean) obj3).booleanValue());
                }
            }));
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            loaded = a.C0073a.INSTANCE;
        }
        r0Var.setValue(loaded);
    }
}
