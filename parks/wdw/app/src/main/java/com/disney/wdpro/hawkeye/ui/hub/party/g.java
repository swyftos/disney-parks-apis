package com.disney.wdpro.hawkeye.ui.hub.party;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.guest.usecase.i;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.analytics.HawkeyeMediaTypeMenuAnalyticsData;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002TUBG\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00062\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00182\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u00020\u00182\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b0\u0010\u001dJ%\u00104\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020%¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b6\u0010/J\u0017\u00107\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b7\u0010/J\u0017\u00108\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u00182\u0006\u0010-\u001a\u00020:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0018¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010?R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010@R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010AR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010JR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020G0P8F¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/g;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;", "getGuests", "Lhr/b;", "Lqr/a;", "contentRepository", "Lay/e;", "viewItemFactory", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "screenNavigator", "Lyx/a;", "analyticsHelper", "Luy/a;", "deepLinkNavigator", "Lmr/c;", "externalDeeplinkCache", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;Lhr/b;Lay/e;Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;Lyx/a;Luy/a;Lmr/c;)V", "content", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "", "E", "(Lqr/a;Ljava/util/List;)V", "contentResult", "L", "(Ljava/util/List;)V", "", "C", "(Ljava/util/List;)I", "B", "(Lqr/a;)V", "", uy.c.GUEST_ID, "", "G", "(Ljava/lang/String;)Z", "Lcv/b;", "productType", "J", "(Lcv/b;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;", MMEConstants.ML_MODEL, "K", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;)V", "F", ParkReservationModuleDTO.GUEST_KEY, "productTypeId", "isLinked", "H", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcv/b;Z)V", "o", "e", "f", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;", "I", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;)V", "onBackPressed", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;", "Lhr/b;", "Lay/e;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lyx/a;", "Luy/a;", "Lmr/c;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$b;", "_viewContentLiveData", "Landroidx/lifecycle/r0;", "Ljava/util/List;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "existingViewTypes", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Landroidx/lifecycle/m0;", "D", "()Landroidx/lifecycle/m0;", "viewContentLiveData", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePartyScreenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePartyScreenViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/party/HawkeyePartyScreenViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1788#2,4:235\n295#2,2:239\n1761#2,3:241\n295#2,2:244\n*S KotlinDebug\n*F\n+ 1 HawkeyePartyScreenViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/party/HawkeyePartyScreenViewModel\n*L\n92#1:235,4\n151#1:239,2\n169#1:241,3\n178#1:244,2\n*E\n"})
public final class g extends r1 implements com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b {
    public static final int $stable = 8;

    @NotNull
    private final r0<ViewContent> _viewContentLiveData;

    @NotNull
    private final yx.a analyticsHelper;

    @NotNull
    private final hr.b<qr.a> contentRepository;

    @NotNull
    private final uy.a deepLinkNavigator;

    @NotNull
    private List<? extends MADiffUtilAdapterItem> existingViewTypes;

    @NotNull
    private final mr.c externalDeeplinkCache;

    @NotNull
    private final i getGuests;

    @Nullable
    private List<HawkeyeHubGuest> guestList;

    @NotNull
    private final HawkeyeScreenNavigator screenNavigator;

    @NotNull
    private TextWithAccessibility title;

    @NotNull
    private final ay.e viewItemFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a;", "", "<init>", "()V", "b", "c", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.party.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0077a extends a {
            public static final int $stable = 0;

            @NotNull
            public static final C0077a INSTANCE = new C0077a();

            private C0077a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.party.g$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingDescription", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingDescription;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingDescription");
                this.loadingDescription = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getLoadingDescription() {
                return this.loadingDescription;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loadingDescription, ((Loading) other).loadingDescription);
            }

            public int hashCode() {
                return this.loadingDescription.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loadingDescription=" + this.loadingDescription + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.party.g$a$c, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WithGuests extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WithGuests(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                this.items = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.items;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WithGuests) && Intrinsics.areEqual(this.items, ((WithGuests) other).items);
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            @NotNull
            public String toString() {
                return "WithGuests(items=" + this.items + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.party.g$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/g$b;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a;", "contentState", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/party/g$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ViewContent {
        public static final int $stable = 8;

        @NotNull
        private final a contentState;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public ViewContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull a aVar) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(aVar, "contentState");
            this.screenTitle = textWithAccessibility;
            this.contentState = aVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getContentState() {
            return this.contentState;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewContent)) {
                return false;
            }
            ViewContent viewContent = (ViewContent) other;
            return Intrinsics.areEqual(this.screenTitle, viewContent.screenTitle) && Intrinsics.areEqual(this.contentState, viewContent.contentState);
        }

        public int hashCode() {
            return (this.screenTitle.hashCode() * 31) + this.contentState.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewContent(screenTitle=" + this.screenTitle + ", contentState=" + this.contentState + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeHubGuest.e.values().length];
            try {
                iArr[HawkeyeHubGuest.e.MB_PLUS_LINKED_PAIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeHubGuest.e.MB_PLUS_LINKED_NOT_PAIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeHubGuest.e.VIEW_MAGIC_BAND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeHubGuest.e.VIEW_ADMISSION_CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HawkeyeHubGuest.e.NO_MEDIA_LINKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.party.HawkeyePartyScreenViewModel$fetchAndPresentGuestData$1", f = "HawkeyePartyScreenViewModel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ qr.a $content;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<com.disney.wdpro.hawkeye.ui.hub.party.adapter.f.c, Unit> {
            a(Object obj) {
                super(1, obj, g.class, "onInformationCardClicked", "onInformationCardClicked(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/HawkeyeInformationCardDelegateAdapter$Model;)V", 0);
            }

            public final void a(com.disney.wdpro.hawkeye.ui.hub.party.adapter.f.c cVar) {
                Intrinsics.checkNotNullParameter(cVar, "p0");
                ((g) ((CallableReference) this).receiver).I(cVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((com.disney.wdpro.hawkeye.ui.hub.party.adapter.f.c) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(qr.a aVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$content = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new d(this.$content, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:24:0x0070  */
        /* JADX WARN: Code duplicated, block: B:26:0x0091  */
        /* JADX WARN: Code duplicated, block: B:27:0x00af  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List list;
            g gVar;
            qr.a aVar;
            Result.Success successA;
            ViewContent viewContent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (g.this.guestList == null) {
                    i iVar = g.this.getGuests;
                    this.label = 1;
                    obj = iVar.a(true, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                list = g.this.guestList;
                if (list != null) {
                    gVar = g.this;
                    aVar = this.$content;
                    gVar.L(list);
                    r0 r0Var = gVar._viewContentLiveData;
                    successA = gVar.viewItemFactory.a(new ay.e.a.C0004a(aVar, list, gVar, new a(gVar)));
                    if (successA instanceof Result.Success) {
                        gVar.existingViewTypes = (List) successA.getData();
                        viewContent = new ViewContent(aVar.i(), new a.WithGuests(gVar.existingViewTypes));
                    } else {
                        if (successA instanceof Result.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        viewContent = new ViewContent(aVar.i(), a.C0077a.INSTANCE);
                    }
                    r0Var.setValue(viewContent);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result.Success success = (Result) obj;
            if (!(success instanceof Result.Success)) {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                g.this._viewContentLiveData.setValue(new ViewContent(this.$content.i(), a.C0077a.INSTANCE));
                return Unit.INSTANCE;
            }
            g.this.guestList = (List) success.getData();
            list = g.this.guestList;
            if (list != null) {
                gVar = g.this;
                aVar = this.$content;
                gVar.L(list);
                r0 r0Var2 = gVar._viewContentLiveData;
                successA = gVar.viewItemFactory.a(new ay.e.a.C0004a(aVar, list, gVar, new a(gVar)));
                if (successA instanceof Result.Success) {
                    gVar.existingViewTypes = (List) successA.getData();
                    viewContent = new ViewContent(aVar.i(), new a.WithGuests(gVar.existingViewTypes));
                } else {
                    if (successA instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    viewContent = new ViewContent(aVar.i(), a.C0077a.INSTANCE);
                }
                r0Var2.setValue(viewContent);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.party.HawkeyePartyScreenViewModel$onGuestCardClicked$1$1", f = "HawkeyePartyScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $guestId;
        final /* synthetic */ List<HawkeyeHubGuest> $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, List<HawkeyeHubGuest> list, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$guestId = str;
            this.$it = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new e(this.$guestId, this.$it, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            g.this.screenNavigator.a(new HawkeyeScreenNavigator.a.ManageScreenDestination(this.$guestId, this.$it, null, null, null, 28, null));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<cv.b, Unit> {
        f(Object obj) {
            super(1, obj, g.class, "selectedMediaTypeFromMenu", "selectedMediaTypeFromMenu(Lcom/disney/wdpro/hawkeye/ui/common/model/HawkeyeSupportedProductTypeId;)V", 0);
        }

        public final void a(cv.b bVar) {
            ((g) ((CallableReference) this).receiver).J(bVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((cv.b) obj);
            return Unit.INSTANCE;
        }
    }

    @Inject
    public g(@NotNull i iVar, @NotNull hr.b<qr.a> bVar, @NotNull ay.e eVar, @NotNull HawkeyeScreenNavigator hawkeyeScreenNavigator, @NotNull yx.a aVar, @NotNull uy.a aVar2, @NotNull mr.c cVar) {
        Intrinsics.checkNotNullParameter(iVar, "getGuests");
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(eVar, "viewItemFactory");
        Intrinsics.checkNotNullParameter(hawkeyeScreenNavigator, "screenNavigator");
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar2, "deepLinkNavigator");
        Intrinsics.checkNotNullParameter(cVar, "externalDeeplinkCache");
        this.getGuests = iVar;
        this.contentRepository = bVar;
        this.viewItemFactory = eVar;
        this.screenNavigator = hawkeyeScreenNavigator;
        this.analyticsHelper = aVar;
        this.deepLinkNavigator = aVar2;
        this.externalDeeplinkCache = cVar;
        this._viewContentLiveData = new r0<>();
        this.existingViewTypes = CollectionsKt.emptyList();
        this.title = TextWithAccessibility.Companion.empty();
    }

    private final void B(qr.a content) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(content, null), 3, (Object) null);
    }

    private final int C(List<HawkeyeHubGuest> contentResult) {
        List<HawkeyeHubGuest> list = contentResult;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((HawkeyeHubGuest) it.next()).e() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    private final void E(qr.a content, List<HawkeyeHubGuest> guestList) {
        this.title = content.i();
        this._viewContentLiveData.setValue(new ViewContent(content.i(), new a.Loading(content.e())));
        this.guestList = guestList;
        B(content);
    }

    private final boolean G(String guestId) {
        List<HawkeyeHubGuest> list = this.guestList;
        if (list != null) {
            List<HawkeyeHubGuest> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (HawkeyeHubGuest hawkeyeHubGuest : list2) {
                if (Intrinsics.areEqual(guestId, hawkeyeHubGuest.d().b()) && hawkeyeHubGuest.e()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(cv.b productType) {
    }

    private final void K(com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c model) {
        yx.a aVar = this.analyticsHelper;
        List<HawkeyeHubGuest> list = this.guestList;
        aVar.c(list != null ? list.size() : 0, model.getGuestCustomAction().getActionMessage().getText(), G(model.getGuestId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(List<HawkeyeHubGuest> contentResult) {
        this.analyticsHelper.f(contentResult.size(), C(contentResult));
    }

    @NotNull
    public final m0<ViewContent> D() {
        return this._viewContentLiveData;
    }

    public final void F(@Nullable List<HawkeyeHubGuest> guestList) {
        Result.Success content = this.contentRepository.getContent();
        if (content instanceof Result.Success) {
            E((qr.a) content.getData(), guestList);
        } else {
            this._viewContentLiveData.setValue(new ViewContent(TextWithAccessibility.Companion.empty(), a.C0077a.INSTANCE));
        }
    }

    public final void H(@NotNull HawkeyeHubGuest guest, @NotNull cv.b productTypeId, boolean isLinked) {
        Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
        Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
        List<HawkeyeHubGuest> list = this.guestList;
        if (list != null) {
            if (isLinked || cv.b.PIN == productTypeId) {
                this.screenNavigator.a(new HawkeyeScreenNavigator.a.ManageScreenDestination(guest.d().b(), list, productTypeId, null, null, 24, null));
            } else {
                uy.a.b(this.deepLinkNavigator, this.externalDeeplinkCache.a(mr.b.INSTANCE.a()), null, 2, null);
            }
        }
    }

    public final void I(@NotNull com.disney.wdpro.hawkeye.ui.hub.party.adapter.f.c model) {
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        yx.a aVar = this.analyticsHelper;
        List<HawkeyeHubGuest> list = this.guestList;
        int size = list != null ? list.size() : 0;
        List<HawkeyeHubGuest> listEmptyList = this.guestList;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        aVar.d(size, C(listEmptyList), model.getInformationHeader().getText());
        uy.a.b(this.deepLinkNavigator, model.getDeeplinkDestination(), null, 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b
    public void e(@NotNull com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c model) throws NoWhenBranchMatchedException {
        cv.b bVar;
        Object next;
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        List<HawkeyeHubGuest> list = this.guestList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((HawkeyeHubGuest) next).d().b(), model.getGuestId()));
            HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) next;
            if (hawkeyeHubGuest != null) {
                if (hawkeyeHubGuest.b() == HawkeyeHubGuest.e.NO_MEDIA_LINKED) {
                    uy.a.b(this.deepLinkNavigator, this.externalDeeplinkCache.a(mr.b.INSTANCE.a()), null, 2, null);
                } else {
                    int i = c.$EnumSwitchMapping$0[hawkeyeHubGuest.b().ordinal()];
                    if (i == 1 || i == 2) {
                        bVar = cv.b.MAGIC_BAND_PLUS;
                    } else if (i == 3) {
                        bVar = cv.b.MAGIC_BANDS;
                    } else if (i == 4) {
                        bVar = cv.b.MATCHED_ADMISSION;
                    } else if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cv.b bVar2 = bVar;
                    if (bVar2 != null) {
                        this.screenNavigator.a(new HawkeyeScreenNavigator.a.ManageScreenDestination(hawkeyeHubGuest.d().b(), list, bVar2, null, null, 24, null));
                    }
                }
            }
        }
        K(model);
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b
    public void f(@NotNull String guestId) {
        Intrinsics.checkNotNullParameter(guestId, uy.c.GUEST_ID);
        List<HawkeyeHubGuest> list = this.guestList;
        if (list != null) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(guestId, list, null), 3, (Object) null);
        }
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b
    public void o(@NotNull com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c model) {
        Object next;
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        List<HawkeyeHubGuest> list = this.guestList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((HawkeyeHubGuest) next).d().b(), model.getGuestId()));
            HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) next;
            if (hawkeyeHubGuest != null) {
                HawkeyeScreenNavigator hawkeyeScreenNavigator = this.screenNavigator;
                List<HawkeyeHubGuest> list2 = this.guestList;
                hawkeyeScreenNavigator.a(new HawkeyeScreenNavigator.a.MediaTypeMenuDestination(hawkeyeHubGuest, new HawkeyeMediaTypeMenuAnalyticsData(list2 != null ? list2.size() : 1, hawkeyeHubGuest.e()), new f(this)));
            }
        }
        yx.a aVar = this.analyticsHelper;
        List<HawkeyeHubGuest> list3 = this.guestList;
        int size = list3 != null ? list3.size() : 0;
        List<HawkeyeHubGuest> listEmptyList = this.guestList;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        aVar.e(size, C(listEmptyList), G(model.getGuestId()));
    }

    public final void onBackPressed() {
        this.analyticsHelper.b();
    }
}
