package com.disney.wdpro.hawkeye.ui.hub.media_menu.factory;

import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.HawkeyeMediaTypeMenuItem;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ_\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u001e\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/factory/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/factory/a;", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;", "availableProductType", "Lpu/b;", "b", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;)Lpu/b;", "supportedProduct", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$d;", "c", "(Lpu/b;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$d;", "", "", "guestMediaCount", "", "availableProductTypes", "Lxr/b;", "menuScreenContent", "Lkotlin/Function3;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/a;", "", "", "menuActionListener", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g;", "a", "(Ljava/util/Map;Ljava/util/List;Lxr/b;Lkotlin/jvm/functions/Function3;)Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMediaTypeMenuItemFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMediaTypeMenuItemFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/media_menu/factory/HawkeyeMediaTypeMenuItemFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1563#2:108\n1634#2,3:109\n1617#2,9:112\n1869#2:121\n1870#2:123\n1626#2:124\n1#3:122\n*S KotlinDebug\n*F\n+ 1 HawkeyeMediaTypeMenuItemFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/media_menu/factory/HawkeyeMediaTypeMenuItemFactoryImpl\n*L\n49#1:108\n49#1:109,3\n50#1:112,9\n50#1:121\n50#1:123\n50#1:124\n50#1:122\n*E\n"})
public final class b implements com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a {
    public static final int $stable = 0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HawkeyeHubGuest.c.values().length];
            try {
                iArr[HawkeyeHubGuest.c.MAGIC_BAND_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeHubGuest.c.MAGIC_BAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeHubGuest.c.ADMISSION_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeHubGuest.c.MAIN_ENTRANCE_PASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HawkeyeHubGuest.c.PIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[pu.b.values().length];
            try {
                iArr2[pu.b.MAGIC_BAND_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[pu.b.MAGIC_BANDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[pu.b.MATCHED_ADMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[pu.b.MEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[pu.b.PIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public b() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final pu.b b(HawkeyeHubGuest.c availableProductType) throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$0[availableProductType.ordinal()];
        if (i == 1) {
            return pu.b.MAGIC_BAND_PLUS;
        }
        if (i == 2) {
            return pu.b.MAGIC_BANDS;
        }
        if (i == 3) {
            return pu.b.MATCHED_ADMISSION;
        }
        if (i == 4) {
            return pu.b.MEP;
        }
        if (i == 5) {
            return pu.b.PIN;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final HawkeyeHubGuest.d c(pu.b supportedProduct) throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$1[supportedProduct.ordinal()];
        if (i == 1) {
            return HawkeyeHubGuest.d.MAGIC_BAND_PLUS;
        }
        if (i == 2) {
            return HawkeyeHubGuest.d.MAGIC_BAND;
        }
        if (i == 3) {
            return HawkeyeHubGuest.d.ADMISSION_CARD;
        }
        if (i == 4) {
            return HawkeyeHubGuest.d.MAIN_ENTRANCE_PASS;
        }
        if (i == 5) {
            return HawkeyeHubGuest.d.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0113  */
    /* JADX WARN: Code duplicated, block: B:40:0x0116 A[SYNTHETIC] */
    @Override // com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a
    @NotNull
    public List<HawkeyeMediaTypeMenuItem> a(@NotNull Map<HawkeyeHubGuest.d, Integer> guestMediaCount, @NotNull List<? extends HawkeyeHubGuest.c> availableProductTypes, @NotNull xr.b menuScreenContent, @NotNull Function3<? super pu.b, ? super com.disney.wdpro.hawkeye.ui.hub.media_menu.a, ? super Boolean, Unit> menuActionListener) {
        HawkeyeMediaTypeMenuItem hawkeyeMediaTypeMenuItem;
        xr.b.c cVarA;
        HawkeyeMediaTypeMenuItem hawkeyeMediaTypeMenuItem2;
        b bVar = this;
        Intrinsics.checkNotNullParameter(guestMediaCount, "guestMediaCount");
        Intrinsics.checkNotNullParameter(availableProductTypes, "availableProductTypes");
        Intrinsics.checkNotNullParameter(menuScreenContent, "menuScreenContent");
        Intrinsics.checkNotNullParameter(menuActionListener, "menuActionListener");
        List<? extends HawkeyeHubGuest.c> list = availableProductTypes;
        ArrayList<pu.b> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(bVar.b((HawkeyeHubGuest.c) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (pu.b bVar2 : arrayList) {
            pu.b bVar3 = pu.b.PIN;
            if (bVar2 == bVar3) {
                hawkeyeMediaTypeMenuItem2 = new HawkeyeMediaTypeMenuItem(bVar3, menuScreenContent.c().a(), menuScreenContent.c().c(), "", menuScreenContent.c().c().getAccessibilityText(), new HawkeyeMediaTypeMenuItem.ActionCtaConfig(com.disney.wdpro.hawkeye.ui.hub.media_menu.a.RESET, menuScreenContent.c().b(), menuActionListener), false, 64, null);
            } else {
                String value = bVar2.getValue();
                Integer num = guestMediaCount.get(bVar.c(bVar2));
                int iIntValue = num != null ? num.intValue() : 0;
                boolean z = iIntValue > 0;
                com.disney.wdpro.hawkeye.ui.hub.media_menu.a aVar = z ? com.disney.wdpro.hawkeye.ui.hub.media_menu.a.MANAGE : com.disney.wdpro.hawkeye.ui.hub.media_menu.a.SET_UP;
                xr.b.b bVarB = menuScreenContent.b(value);
                hawkeyeMediaTypeMenuItem = null;
                if (bVarB != null && (cVarA = bVarB.a(z)) != null) {
                    TextWithAccessibility textWithAccessibilityC = z ? cVarA.c(iIntValue) : TextWithAccessibility.Companion.empty();
                    TextWithAccessibility textWithAccessibility = textWithAccessibilityC;
                    hawkeyeMediaTypeMenuItem2 = new HawkeyeMediaTypeMenuItem(bVar2, cVarA.a(), bVarB.b(), textWithAccessibility.getText(), bVarB.b().getAccessibilityText() + textWithAccessibility.getAccessibilityText(), new HawkeyeMediaTypeMenuItem.ActionCtaConfig(aVar, cVarA.b(), menuActionListener), z);
                }
                if (hawkeyeMediaTypeMenuItem != null) {
                    arrayList2.add(hawkeyeMediaTypeMenuItem);
                }
                bVar = this;
            }
            hawkeyeMediaTypeMenuItem = hawkeyeMediaTypeMenuItem2;
            if (hawkeyeMediaTypeMenuItem != null) {
                arrayList2.add(hawkeyeMediaTypeMenuItem);
            }
            bVar = this;
        }
        return arrayList2;
    }
}
