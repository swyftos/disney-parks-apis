package yv;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver.LinkBandReceiver;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.magicbands.k;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ms.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0001\u001fB\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!¨\u0006#"}, d2 = {"Lyv/f;", "Lyv/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lms/l;", "assetCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "hawkeyeProduct", "Lvr/a;", "content", "Lyv/i;", "magicBandsCtaListener", "", "isReassignFlowAllowed", "Lyv/a$b$a;", "f", "(Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;Lvr/a;Lyv/i;Z)Lyv/a$b$a;", "", LinkBandReceiver.DISPLAY_NAME, "", "index", "total", "k", "(Ljava/lang/String;IILvr/a;)Ljava/lang/String;", "j", "(Ljava/lang/String;)Ljava/lang/String;", "screenContent", "Lyv/a$a;", "dataScreenFactoryModel", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "a", "(Lvr/a;Lyv/a$a;)Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandsUIModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandsUIModelFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/factory/HawkeyeMagicBandsUIModelFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,238:1\n774#2:239\n865#2,2:240\n1573#2:242\n1604#2,4:243\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandsUIModelFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/factory/HawkeyeMagicBandsUIModelFactoryImpl\n*L\n108#1:239\n108#1:240,2\n111#1:242\n111#1:243,4\n*E\n"})
public final class f implements a {

    @NotNull
    private static final String INDEX = "{index}";

    @NotNull
    public static final String PEPTASIA_CODE_PASS = "passIcon";

    @NotNull
    public static final String PEPTASIA_CODE_SPECIAL_EVENT = "specialEventIcon";

    @NotNull
    public static final String PEPTASIA_CODE_TICKET = "ticketIcon";

    @NotNull
    public static final String PEPTASIA_CODE_UNDEFINED = "unavailableIcon";

    @NotNull
    public static final String PEPTASIA_ICON_HEX_CODE_NO_REASSIGN = "#00233C";

    @NotNull
    private static final String TITLE = "{title}";

    @NotNull
    private static final String TOTAL = "{total}";

    @NotNull
    private final MAAssetCache<l> assetCache;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HawkeyeProduct.HawkeyeProductStatus.values().length];
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.INACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.LOST_OR_STOLEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeProduct.HawkeyeProductStatus.ACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HawkeyeProduct.HawkeyeProductTicketType.values().length];
            try {
                iArr2[HawkeyeProduct.HawkeyeProductTicketType.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[HawkeyeProduct.HawkeyeProductTicketType.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HawkeyeProduct.HawkeyeProductTicketType.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public f(@NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    private final a.HawkeyeProductUiModel.CtaMagicBandPlus f(final HawkeyeProduct hawkeyeProduct, vr.a content, final MagicBandsStateCtaListener magicBandsCtaListener, boolean isReassignFlowAllowed) {
        TextWithAccessibility accessibilityText;
        MAAssetType.MAImageAsset mAImageAssetA;
        int i = b.$EnumSwitchMapping$0[hawkeyeProduct.c().ordinal()];
        if (i == 1 || i == 2) {
            TextWithAccessibility textWithAccessibilityB = content.a().b();
            return new a.HawkeyeProductUiModel.CtaMagicBandPlus(TextWithAccessibility.Companion.toAccessibilityText(textWithAccessibilityB.getText(), j(textWithAccessibilityB.getAccessibilityText())), content.a().a(), new Function0() { // from class: yv.e
                public final Object invoke() {
                    return f.i(magicBandsCtaListener, hawkeyeProduct);
                }
            });
        }
        if (i != 3) {
            return null;
        }
        HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuestA = hawkeyeProduct.a();
        if (hawkeyeProductAssociatedGuestA == null || (accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(hawkeyeProductAssociatedGuestA.a(), j(hawkeyeProductAssociatedGuestA.a()))) == null) {
            accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(content.b().b().getText(), j(content.b().b().getAccessibilityText()));
        }
        String str = isReassignFlowAllowed ? null : PEPTASIA_ICON_HEX_CODE_NO_REASSIGN;
        HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuestA2 = hawkeyeProduct.a();
        if (hawkeyeProductAssociatedGuestA2 != null) {
            int i2 = b.$EnumSwitchMapping$1[hawkeyeProductAssociatedGuestA2.c().ordinal()];
            if (i2 == 1) {
                mAImageAssetA = av.a.b(PEPTASIA_CODE_TICKET, this.assetCache, (String) null, str, 4, (Object) null);
            } else if (i2 != 2) {
                mAImageAssetA = i2 != 3 ? av.a.b(PEPTASIA_CODE_UNDEFINED, this.assetCache, (String) null, str, 4, (Object) null) : av.a.b(PEPTASIA_CODE_SPECIAL_EVENT, this.assetCache, (String) null, str, 4, (Object) null);
            } else {
                mAImageAssetA = av.a.b(PEPTASIA_CODE_PASS, this.assetCache, (String) null, str, 4, (Object) null);
            }
            if (mAImageAssetA == null) {
                mAImageAssetA = content.b().a();
            }
        } else {
            mAImageAssetA = content.b().a();
        }
        if (hawkeyeProduct.a() != null) {
            return new a.HawkeyeProductUiModel.CtaMagicBandPlus(accessibilityText, mAImageAssetA, isReassignFlowAllowed ? new Function0() { // from class: yv.c
                public final Object invoke() {
                    return f.g(magicBandsCtaListener, hawkeyeProduct);
                }
            } : null);
        }
        return new a.HawkeyeProductUiModel.CtaMagicBandPlus(accessibilityText, mAImageAssetA, new Function0() { // from class: yv.d
            public final Object invoke() {
                return f.h(magicBandsCtaListener, hawkeyeProduct);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(MagicBandsStateCtaListener magicBandsStateCtaListener, HawkeyeProduct hawkeyeProduct) {
        Function3<String, String, HawkeyeAssignableGuestsInfo, Unit> function3E;
        if (magicBandsStateCtaListener != null && (function3E = magicBandsStateCtaListener.e()) != null) {
            String strB = hawkeyeProduct.d().b();
            HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuestA = hawkeyeProduct.a();
            function3E.invoke(strB, hawkeyeProductAssociatedGuestA != null ? hawkeyeProductAssociatedGuestA.b() : null, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(MagicBandsStateCtaListener magicBandsStateCtaListener, HawkeyeProduct hawkeyeProduct) {
        Function1<String, Unit> function1C;
        if (magicBandsStateCtaListener != null && (function1C = magicBandsStateCtaListener.c()) != null) {
            function1C.invoke(hawkeyeProduct.d().b());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(MagicBandsStateCtaListener magicBandsStateCtaListener, HawkeyeProduct hawkeyeProduct) {
        Function1<String, Unit> function1A;
        if (magicBandsStateCtaListener != null && (function1A = magicBandsStateCtaListener.a()) != null) {
            function1A.invoke(hawkeyeProduct.e());
        }
        return Unit.INSTANCE;
    }

    private final String j(String displayName) {
        return displayName + ", Button";
    }

    private final String k(String displayName, int index, int total, vr.a content) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(content.c().a(), TITLE, displayName, false, 4, (Object) null), INDEX, String.valueOf(index), false, 4, (Object) null), TOTAL, String.valueOf(total), false, 4, (Object) null) + ", Button";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // yv.a
    @NotNull
    public k.a a(@NotNull vr.a screenContent, @NotNull a.InterfaceC0213a dataScreenFactoryModel) throws NoWhenBranchMatchedException {
        Function0<Unit> function0B;
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(dataScreenFactoryModel, "dataScreenFactoryModel");
        if (dataScreenFactoryModel instanceof a.InterfaceC0213a.C0214a) {
            return new k.a.MagicBandPlusListError(screenContent.e().a().a(), screenContent.e().a().c());
        }
        if (!(dataScreenFactoryModel instanceof a.InterfaceC0213a.ProductListModel)) {
            throw new NoWhenBranchMatchedException();
        }
        a.InterfaceC0213a.ProductListModel productListModel = (a.InterfaceC0213a.ProductListModel) dataScreenFactoryModel;
        List<HawkeyeProduct> listB = productListModel.b();
        if (listB == null) {
            TextWithAccessibility textWithAccessibilityC = screenContent.d().c();
            TextWithAccessibility textWithAccessibilityA = screenContent.d().a();
            MagicBandsStateCtaListener magicBandsCtaListener = productListModel.getMagicBandsCtaListener();
            if (magicBandsCtaListener == null || (function0B = magicBandsCtaListener.b()) == null) {
                function0B = new Function0() { // from class: yv.b
                    public final Object invoke() {
                        return f.l();
                    }
                };
            }
            return new k.a.MagicBandPlusListEmptyState(textWithAccessibilityC, textWithAccessibilityA, function0B, screenContent.f(), screenContent.g(), productListModel.getLearnMoreCtaListener().a());
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (((HawkeyeProduct) obj).c() != HawkeyeProduct.HawkeyeProductStatus.UNKNOWN) {
                arrayList.add(obj);
            }
        }
        int size = productListModel.b().size();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HawkeyeProduct hawkeyeProduct = (HawkeyeProduct) obj2;
            String strE = hawkeyeProduct.e();
            TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(hawkeyeProduct.b().a(), k(hawkeyeProduct.b().a(), i2, size, screenContent));
            a.HawkeyeProductUiModel.CtaMagicBandPlus ctaMagicBandPlusF = f(hawkeyeProduct, screenContent, productListModel.getMagicBandsCtaListener(), productListModel.getIsReassignFlowAllowed());
            int i3 = b.$EnumSwitchMapping$0[hawkeyeProduct.c().ordinal()];
            a.HawkeyeProductUiModel.MbpAssetConfig mbpAssetConfig = new a.HawkeyeProductUiModel.MbpAssetConfig((i3 == 1 || i3 == 2) ? a.HawkeyeProductUiModel.c.ALPHA_50 : a.HawkeyeProductUiModel.c.ALPHA_100, hawkeyeProduct.b().b());
            MagicBandsStateCtaListener magicBandsCtaListener2 = productListModel.getMagicBandsCtaListener();
            arrayList2.add(new a.HawkeyeProductUiModel(strE, accessibilityText, mbpAssetConfig, magicBandsCtaListener2 != null ? magicBandsCtaListener2.d() : null, ctaMagicBandPlusF));
            i = i2;
        }
        return new k.a.MagicBandPlusListWithProducts(arrayList2, screenContent.f(), screenContent.g(), productListModel.getLearnMoreCtaListener().a());
    }
}
