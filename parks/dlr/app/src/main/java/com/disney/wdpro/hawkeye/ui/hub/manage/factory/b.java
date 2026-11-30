package com.disney.wdpro.hawkeye.ui.hub.manage.factory;

import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import gu.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ww.HawkeyeMediaTypeTab;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/factory/a;", "<init>", "()V", "Lir/a;", "content", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;", "availableProductTypes", "Lww/e;", "a", "(Lir/a;Ljava/util/List;)Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeSupportedMediaTypeScreenFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSupportedMediaTypeScreenFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/factory/HawkeyeSupportedMediaTypeScreenFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1563#2:88\n1634#2,3:89\n11879#3,9:92\n13805#3:101\n13806#3:103\n11888#3:104\n1#4:102\n*S KotlinDebug\n*F\n+ 1 HawkeyeSupportedMediaTypeScreenFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/factory/HawkeyeSupportedMediaTypeScreenFactoryImpl\n*L\n29#1:88\n29#1:89,3\n47#1:92,9\n47#1:101\n47#1:103\n47#1:104\n47#1:102\n*E\n"})
public final class b implements com.disney.wdpro.hawkeye.ui.hub.manage.factory.a {
    public static final int $stable = 0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    @Inject
    public b() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.factory.a
    @NotNull
    public List<HawkeyeMediaTypeTab> a(@NotNull ir.a content, @NotNull List<? extends HawkeyeHubGuest.c> availableProductTypes) throws NoWhenBranchMatchedException {
        ir.a.b bVar;
        pu.b bVar2;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(availableProductTypes, "availableProductTypes");
        Map mapB = content.b();
        List<? extends HawkeyeHubGuest.c> list = availableProductTypes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                List listListOf = CollectionsKt.listOf(new pu.b[]{pu.b.MAGIC_BAND_PLUS, pu.b.MAGIC_BANDS, pu.b.MATCHED_ADMISSION, pu.b.MEP, pu.b.PIN});
                pu.b[] bVarArrValues = pu.b.values();
                ArrayList arrayList2 = new ArrayList();
                int length = bVarArrValues.length;
                int i2 = 0;
                while (i2 < length) {
                    pu.b bVar3 = bVarArrValues[i2];
                    MAAssetType.MALottieAsset.MALocalLottieAsset hawkeyeMediaTypeTab = null;
                    if (listListOf.contains(bVar3) && (bVar = (ir.a.b) mapB.get(bVar3.getValue())) != null) {
                        String value = bVar3.getValue();
                        switch (value.hashCode()) {
                            case 79221:
                                if (value.equals("PIN")) {
                                    hawkeyeMediaTypeTab = new MAAssetType.MALottieAsset.MALocalLottieAsset(o.hawkeye_pin, MAAssetType.MAVideoLoopMode.ONCE);
                                }
                                break;
                            case 620568898:
                                if (value.equals("MAGICBAND")) {
                                    hawkeyeMediaTypeTab = new MAAssetType.MALottieAsset.MALocalLottieAsset(o.hawkeye_magicband, MAAssetType.MAVideoLoopMode.ONCE);
                                }
                                break;
                            case 923768439:
                                if (value.equals("MAGICBAND_PLUS")) {
                                    hawkeyeMediaTypeTab = new MAAssetType.MALottieAsset.MALocalLottieAsset(o.hawkeye_magicband_plus, MAAssetType.MAVideoLoopMode.ONCE);
                                }
                                break;
                            case 1014599078:
                                if (value.equals("ADMISSION_CARD")) {
                                    hawkeyeMediaTypeTab = new MAAssetType.MALottieAsset.MALocalLottieAsset(o.hawkeye_admission_card, MAAssetType.MAVideoLoopMode.ONCE);
                                }
                                break;
                            case 2065740788:
                                if (value.equals("MAIN_ENTRANCE_PASS")) {
                                    hawkeyeMediaTypeTab = new MAAssetType.MALottieAsset.MALocalLottieAsset(o.hawkeye_main_entrance_pass, MAAssetType.MAVideoLoopMode.ONCE);
                                }
                                break;
                        }
                        hawkeyeMediaTypeTab = new HawkeyeMediaTypeTab(bVar3, hawkeyeMediaTypeTab, new TextWithAccessibility(bVar.a(), content.e(bVar.b(), bVar3.ordinal() + i, mapB.size())), arrayList.contains(bVar3));
                    }
                    if (hawkeyeMediaTypeTab != null) {
                        arrayList2.add(hawkeyeMediaTypeTab);
                    }
                    i2++;
                    i = 1;
                }
                return arrayList2;
            }
            int i3 = a.$EnumSwitchMapping$0[((HawkeyeHubGuest.c) it.next()).ordinal()];
            if (i3 == 1) {
                bVar2 = pu.b.MAGIC_BAND_PLUS;
            } else if (i3 == 2) {
                bVar2 = pu.b.MAGIC_BANDS;
            } else if (i3 == 3) {
                bVar2 = pu.b.MATCHED_ADMISSION;
            } else if (i3 == 4) {
                bVar2 = pu.b.MEP;
            } else {
                if (i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar2 = pu.b.PIN;
            }
            arrayList.add(bVar2);
        }
    }
}
