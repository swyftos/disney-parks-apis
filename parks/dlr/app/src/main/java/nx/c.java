package nx;

import android.content.Context;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.hawkeye.domain.HawkeyeAvatar;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.party.adapter.f;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJN\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$0\u001fH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J3\u00103\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b01j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b`22\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00104R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010\u0003\u001a\n 9*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010;¨\u0006<"}, d2 = {"Lnx/c;", "Lnx/e;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "defaultGuestColor", "Ltq/b;", "Lcr/a;", "contentRepository", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Ltq/b;)V", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guestList", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "guestCardActionsListener", "content", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "e", "(Ljava/util/List;Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;Lcr/a;)Ljava/util/List;", "guest", "Lkotlin/Function0;", "", "getGuestNameAccessibility", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;", "d", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;Lcr/a;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "learnMoreTitle", "Lcr/a$c;", "learnMoreItems", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "model", "", "informationCardListener", "h", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;", "mediaLinkStatus", "Lcr/a$b;", "actionSuggestions", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$a;", "i", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;Lcr/a$b;)Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$a;", "Lnx/e$a;", DineCrashHelper.DINE_RESERVATION_TYPE, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lnx/e$a;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Ltq/b;", "", "defaultColorInt", "I", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "Lcr/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePartyScreenItemFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePartyScreenItemFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/party/item/HawkeyeGuestSelectionAdapterViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n3301#2,10:176\n1573#2:186\n1604#2,4:187\n1563#2:191\n1634#2,3:192\n*S KotlinDebug\n*F\n+ 1 HawkeyePartyScreenItemFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/party/item/HawkeyeGuestSelectionAdapterViewTypeFactory\n*L\n91#1:176,10\n105#1:186\n105#1:187,4\n142#1:191\n142#1:192,3\n*E\n"})
public final class c implements e {
    public static final int $stable = 8;

    @Nullable
    private final cr.a content;

    @NotNull
    private final tq.b<cr.a> contentRepository;
    private final Context context;
    private final int defaultColorInt;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeHubGuest.e.values().length];
            try {
                iArr[HawkeyeHubGuest.e.NO_MEDIA_LINKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeHubGuest.e.MB_PLUS_LINKED_PAIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeHubGuest.e.MB_PLUS_LINKED_NOT_PAIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeHubGuest.e.VIEW_MAGIC_BAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HawkeyeHubGuest.e.VIEW_ADMISSION_CARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Inject
    public c(@NotNull Context context, @NotNull MAColorType mAColorType, @NotNull tq.b<cr.a> bVar) throws NoWhenBranchMatchedException {
        cr.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAColorType, "defaultGuestColor");
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        this.contentRepository = bVar;
        Result.Success colorInt = mAColorType.toColorInt(context);
        this.defaultColorInt = colorInt instanceof Result.Success ? ((Number) colorInt.getData()).intValue() : -7829368;
        this.context = context.getApplicationContext();
        Result.Success content = bVar.getContent();
        if (content instanceof Result.Success) {
            aVar = (cr.a) content.getData();
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = null;
        }
        this.content = aVar;
    }

    private final com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c d(HawkeyeHubGuest guest, com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b guestCardActionsListener, cr.a content, Function0<String> getGuestNameAccessibility) {
        String strB = guest.d().b();
        HawkeyeAvatar hawkeyeAvatarA = guest.d().a();
        return new com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c(strB, hawkeyeAvatarA != null ? hawkeyeAvatarA.a() : null, new TextWithAccessibility(guest.d().c(), (String) getGuestNameAccessibility.invoke()), i(guest.b(), content.a()), content.g(guest.d().c()), content.h(), guestCardActionsListener);
    }

    private final List<MADiffUtilAdapterItem> e(List<HawkeyeHubGuest> guestList, com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.b guestCardActionsListener, final cr.a content) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : guestList) {
            if (((HawkeyeHubGuest) obj).e()) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        final HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) CollectionsKt.firstOrNull(list);
        if (hawkeyeHubGuest != null) {
            arrayList.add(d(hawkeyeHubGuest, guestCardActionsListener, content, new Function0() { // from class: nx.a
                public final Object invoke() {
                    return c.f(content, hawkeyeHubGuest);
                }
            }));
        }
        if (!list2.isEmpty()) {
            final int size = list2.size();
            arrayList.add(new com.disney.wdpro.hawkeye.ui.common.adapter.b.b(content.f(size)));
            List list3 = list2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            int i = 0;
            for (Object obj2 : list3) {
                final int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final HawkeyeHubGuest hawkeyeHubGuest2 = (HawkeyeHubGuest) obj2;
                arrayList4.add(d(hawkeyeHubGuest2, guestCardActionsListener, content, new Function0() { // from class: nx.b
                    public final Object invoke() {
                        return c.g(content, hawkeyeHubGuest2, i2, size);
                    }
                }));
                i = i2;
            }
            CollectionsKt.addAll(arrayList, arrayList4);
        }
        return CollectionsKt.toList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(cr.a aVar, HawkeyeHubGuest hawkeyeHubGuest) {
        return aVar.b(hawkeyeHubGuest.d().c(), 1, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(cr.a aVar, HawkeyeHubGuest hawkeyeHubGuest, int i, int i2) {
        return aVar.b(hawkeyeHubGuest.d().c(), i, i2);
    }

    private final List<MADiffUtilAdapterItem> h(TextWithAccessibility learnMoreTitle, List<cr.a.c> learnMoreItems, Function1<? super f.c, Unit> informationCardListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.disney.wdpro.hawkeye.ui.common.adapter.b.b(learnMoreTitle));
        List<cr.a.c> list = learnMoreItems;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (cr.a.c cVar : list) {
            arrayList2.add(new f.c(cVar.d(), cVar.c(), cVar.e(), cVar.b(), cVar.a(), informationCardListener));
        }
        arrayList.addAll(arrayList2);
        return CollectionsKt.toList(arrayList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.GuestActionSuggestion i(HawkeyeHubGuest.e mediaLinkStatus, cr.a.b actionSuggestions) throws NoWhenBranchMatchedException {
        wq.e eVarD;
        int i = a.$EnumSwitchMapping$0[mediaLinkStatus.ordinal()];
        if (i == 1) {
            eVarD = actionSuggestions.d();
        } else if (i == 2) {
            eVarD = actionSuggestions.b();
        } else if (i == 3) {
            eVarD = actionSuggestions.c();
        } else if (i == 4) {
            eVarD = actionSuggestions.e();
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            eVarD = actionSuggestions.a();
        }
        return new com.disney.wdpro.hawkeye.ui.hub.party.adapter.a.c.GuestActionSuggestion(eVarD.d(), eVarD.c());
    }

    @Override // nx.e
    @NotNull
    public Result<List<MADiffUtilAdapterItem>> a(@NotNull e.a type) {
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        if (this.content == null) {
            return new Result.Failure(new IllegalStateException("No CMS content was found"));
        }
        ArrayList arrayList = new ArrayList();
        if (type instanceof e.a.C0140a) {
            e.a.C0140a c0140a = (e.a.C0140a) type;
            arrayList.addAll(e(c0140a.c(), c0140a.getGuestCardActionsListener(), this.content));
            if (!type.getGuestSelectionScreenContent().c().isEmpty()) {
                arrayList.addAll(h(type.getGuestSelectionScreenContent().d(), type.getGuestSelectionScreenContent().c(), c0140a.d()));
            }
        }
        return new Result.Success(CollectionsKt.toList(arrayList));
    }
}
