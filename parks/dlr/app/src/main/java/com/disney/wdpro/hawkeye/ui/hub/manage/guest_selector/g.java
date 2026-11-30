package com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeAvatar;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeSimpleGuest;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.HawkeyeGuestSelectorItem;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u00010B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\"0*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130*8F¢\u0006\u0006\u001a\u0004\b.\u0010,¨\u00061"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g;", "Landroidx/lifecycle/r1;", "Ltq/b;", "Lir/a;", "contentRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lnv/d;", "analyticsHelper", "<init>", "(Ltq/b;Lcom/disney/wdpro/analytics/o;Lnv/d;)V", "", "guestPosition", "", "isPrimary", "", "w", "(IZ)V", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "Ltv/a;", "u", "(Ljava/util/List;)Ljava/util/List;", "", "defaultSelectedGuestId", "t", "(Ljava/lang/String;Ljava/util/List;)V", "v", "(I)V", "Ltq/b;", "Lcom/disney/wdpro/analytics/o;", "Lnv/d;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a;", "_guestSelectorState", "Landroidx/lifecycle/r0;", "_guestSelectionsLiveData", "Ljava/util/List;", "uiItems", "screenContent", "Lir/a;", "Landroidx/lifecycle/m0;", "s", "()Landroidx/lifecycle/m0;", "guestSelectorState", "r", "guestSelectionsLiveData", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageGuestSelectorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageGuestSelectorViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n295#2,2:86\n360#2,7:88\n295#2,2:95\n1573#2:97\n1604#2,4:98\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageGuestSelectorViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/HawkeyeManageGuestSelectorViewModel\n*L\n46#1:86,2\n50#1:88,7\n59#1:95,2\n74#1:97\n74#1:98,4\n*E\n"})
public final class g extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<HawkeyeHubGuest> _guestSelectionsLiveData;

    @NotNull
    private final r0<a> _guestSelectorState;

    @NotNull
    private final nv.d analyticsHelper;

    @NotNull
    private final tq.b<ir.a> contentRepository;

    @NotNull
    private final o crashHelper;

    @NotNull
    private List<HawkeyeHubGuest> guestList;

    @Nullable
    private ir.a screenContent;

    @NotNull
    private List<HawkeyeGuestSelectorItem> uiItems;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a;", "", "<init>", "()V", "b", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0054a extends a {
            public static final int $stable = 0;

            @NotNull
            public static final C0054a INSTANCE = new C0054a();

            private C0054a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.g$a$b, reason: from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/guest_selector/g$a;", "", "startingGuestPosition", "", "Ltv/a;", "guestItems", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Initialized extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<HawkeyeGuestSelectorItem> guestItems;
            private final int startingGuestPosition;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Initialized(int i, @NotNull List<HawkeyeGuestSelectorItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "guestItems");
                this.startingGuestPosition = i;
                this.guestItems = list;
            }

            @NotNull
            public final List<HawkeyeGuestSelectorItem> a() {
                return this.guestItems;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getStartingGuestPosition() {
                return this.startingGuestPosition;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Initialized)) {
                    return false;
                }
                Initialized initialized = (Initialized) other;
                return this.startingGuestPosition == initialized.startingGuestPosition && Intrinsics.areEqual(this.guestItems, initialized.guestItems);
            }

            public int hashCode() {
                return (Integer.hashCode(this.startingGuestPosition) * 31) + this.guestItems.hashCode();
            }

            @NotNull
            public String toString() {
                return "Initialized(startingGuestPosition=" + this.startingGuestPosition + ", guestItems=" + this.guestItems + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Inject
    public g(@NotNull tq.b<ir.a> bVar, @NotNull o oVar, @NotNull nv.d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dVar, "analyticsHelper");
        this.contentRepository = bVar;
        this.crashHelper = oVar;
        this.analyticsHelper = dVar;
        this._guestSelectorState = new r0<>();
        this._guestSelectionsLiveData = new r0<>();
        this.guestList = CollectionsKt.emptyList();
        this.uiItems = CollectionsKt.emptyList();
    }

    private final List<HawkeyeGuestSelectorItem> u(List<HawkeyeHubGuest> guestList) {
        String strC;
        List<HawkeyeHubGuest> list = guestList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HawkeyeSimpleGuest hawkeyeSimpleGuestD = ((HawkeyeHubGuest) obj).d();
            String strB = hawkeyeSimpleGuestD.b();
            String strC2 = hawkeyeSimpleGuestD.c();
            ir.a aVar = this.screenContent;
            if (aVar == null || (strC = aVar.a(hawkeyeSimpleGuestD.c(), i2, guestList.size())) == null) {
                strC = hawkeyeSimpleGuestD.c();
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(strC2, strC);
            HawkeyeAvatar hawkeyeAvatarA = hawkeyeSimpleGuestD.a();
            arrayList.add(new HawkeyeGuestSelectorItem(strB, textWithAccessibility, hawkeyeAvatarA != null ? hawkeyeAvatarA.a() : null));
            i = i2;
        }
        return arrayList;
    }

    private final void w(int guestPosition, boolean isPrimary) {
        this.analyticsHelper.b(new HawkeyeSettingsModalAnalyticsData(this.guestList.size(), guestPosition, null, 4, null), isPrimary);
    }

    @NotNull
    public final m0<HawkeyeHubGuest> r() {
        return this._guestSelectionsLiveData;
    }

    @NotNull
    public final m0<a> s() {
        return this._guestSelectorState;
    }

    public final void t(@NotNull String defaultSelectedGuestId, @NotNull List<HawkeyeHubGuest> guestList) {
        Object initialized;
        Object next;
        Intrinsics.checkNotNullParameter(defaultSelectedGuestId, "defaultSelectedGuestId");
        Intrinsics.checkNotNullParameter(guestList, "guestList");
        this.screenContent = (ir.a) ResultKt.getDataOrReportCrashAndNull(this.contentRepository.getContent(), this.crashHelper);
        r0<a> r0Var = this._guestSelectorState;
        if (guestList.isEmpty()) {
            initialized = a.C0054a.INSTANCE;
        } else {
            this.guestList = guestList;
            Iterator<T> it = guestList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((HawkeyeHubGuest) next).d().b(), defaultSelectedGuestId));
            HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) next;
            if (hawkeyeHubGuest == null) {
                hawkeyeHubGuest = (HawkeyeHubGuest) CollectionsKt.first(guestList);
            }
            this._guestSelectionsLiveData.setValue(hawkeyeHubGuest);
            List<HawkeyeGuestSelectorItem> listU = u(guestList);
            this.uiItems = listU;
            Iterator<HawkeyeGuestSelectorItem> it2 = listU.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it2.next().getId(), hawkeyeHubGuest.d().b())) {
                    break;
                } else {
                    i++;
                }
            }
            initialized = new a.Initialized(i, this.uiItems);
        }
        r0Var.setValue(initialized);
    }

    public final void v(int guestPosition) {
        Object next;
        Iterator<T> it = this.guestList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(this.uiItems.get(guestPosition).getId(), ((HawkeyeHubGuest) next).d().b()));
        HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) next;
        if (hawkeyeHubGuest == null || Intrinsics.areEqual(this._guestSelectionsLiveData.getValue(), hawkeyeHubGuest)) {
            return;
        }
        w(guestPosition, hawkeyeHubGuest.e());
        this._guestSelectionsLiveData.setValue(hawkeyeHubGuest);
    }
}
