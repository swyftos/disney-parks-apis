package nx;

import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.party.adapter.f;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0001\bJ3\u0010\b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lnx/e;", "", "Lnx/e$a;", DineCrashHelper.DINE_RESERVATION_TYPE, "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lnx/e$a;)Lcom/disney/wdpro/ma/support/core/result/Result;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface e {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lnx/e$a;", "", "Lcr/a;", "guestSelectionScreenContent", "<init>", "(Lcr/a;)V", "Lcr/a;", "a", "()Lcr/a;", "Lnx/e$a$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 8;

        @NotNull
        private final cr.a guestSelectionScreenContent;

        /* JADX INFO: renamed from: nx.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BH\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R2\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnx/e$a$a;", "Lnx/e$a;", "Lcr/a;", "guestSelectionScreenContent", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "guestCardActionsListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "model", "", "informationCardListener", "<init>", "(Lcr/a;Ljava/util/List;Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;Lkotlin/jvm/functions/Function1;)V", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "b", "()Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0140a extends a {
            public static final int $stable = 8;

            @NotNull
            private final com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b guestCardActionsListener;

            @NotNull
            private final List<HawkeyeHubGuest> guestList;

            @NotNull
            private final Function1<f.c, Unit> informationCardListener;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0140a(@NotNull cr.a aVar, @NotNull List<HawkeyeHubGuest> list, @NotNull com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b bVar, @NotNull Function1<? super f.c, Unit> function1) {
                super(aVar, null);
                Intrinsics.checkNotNullParameter(aVar, "guestSelectionScreenContent");
                Intrinsics.checkNotNullParameter(list, "guestList");
                Intrinsics.checkNotNullParameter(bVar, "guestCardActionsListener");
                Intrinsics.checkNotNullParameter(function1, "informationCardListener");
                this.guestList = list;
                this.guestCardActionsListener = bVar;
                this.informationCardListener = function1;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b getGuestCardActionsListener() {
                return this.guestCardActionsListener;
            }

            @NotNull
            public final List<HawkeyeHubGuest> c() {
                return this.guestList;
            }

            @NotNull
            public final Function1<f.c, Unit> d() {
                return this.informationCardListener;
            }
        }

        public /* synthetic */ a(cr.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final cr.a getGuestSelectionScreenContent() {
            return this.guestSelectionScreenContent;
        }

        private a(cr.a aVar) {
            this.guestSelectionScreenContent = aVar;
        }
    }

    @NotNull
    Result<List<MADiffUtilAdapterItem>> a(@NotNull a type);
}
