package hu;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import nv.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lhu/c;", "", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: hu.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\n2\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ;\u0010\"\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b)\u0010\u000f¨\u0006*"}, d2 = {"Lhu/c$a;", "", "<init>", "()V", "", "link", "", "keepSpaces", "c", "(Ljava/lang/String;Z)Ljava/lang/String;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "magicBandPlusDevices", "Lnv/m;", "i", "(Ljava/util/List;)Ljava/util/List;", "vid", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "magicBand", "j", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;)Lnv/m;", "isPrimary", "k", "(Z)Ljava/lang/String;", "mbProducts", "Lhu/f$b$a;", "productName", "m", "(ZLjava/util/List;Lhu/f$b$a;)Ljava/lang/String;", "productId", "Lhu/f$a;", "bandStatus", "", "units", "l", "(Ljava/lang/String;ZLhu/f$a;Lhu/f$b$a;I)Ljava/lang/String;", "e", "(ZLjava/lang/Integer;)Ljava/lang/String;", "g", "(Ljava/util/List;)Ljava/lang/String;", "products", "q", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/wdpro/hawkeye/ui/analytics/AnalyticsUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1563#2:159\n1634#2,3:160\n1563#2:163\n1634#2,3:164\n1563#2:167\n1634#2,2:168\n1788#2,4:170\n1636#2:174\n1669#2,8:175\n*S KotlinDebug\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/wdpro/hawkeye/ui/analytics/AnalyticsUtils$Companion\n*L\n35#1:159\n35#1:160,3\n55#1:163\n55#1:164,3\n141#1:167\n141#1:168,2\n145#1:170,4\n141#1:174\n152#1:175,8\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String d(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.c(str, z);
        }

        public static /* synthetic */ String f(Companion companion, boolean z, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            return companion.e(z, num);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence h(m mVar) {
            Intrinsics.checkNotNullParameter(mVar, "it");
            return mVar.a().getAmount() + ":" + mVar.a().getBandStatus().getPrimaryStatus() + ":" + mVar.a().getBandStatus().getSecondaryStatus();
        }

        public static /* synthetic */ String n(Companion companion, String str, boolean z, f.BandStatus bandStatus, f.b.a aVar, int i, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                aVar = f.b.a.MAGIC_BAND_PLUS;
            }
            f.b.a aVar2 = aVar;
            if ((i2 & 16) != 0) {
                i = 1;
            }
            return companion.l(str, z, bandStatus, aVar2, i);
        }

        public static /* synthetic */ String o(Companion companion, boolean z, List list, f.b.a aVar, int i, Object obj) {
            if ((i & 4) != 0) {
                aVar = f.b.a.MAGIC_BAND_PLUS;
            }
            return companion.m(z, list, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence p(boolean z, f.b.a aVar, m mVar) {
            Intrinsics.checkNotNullParameter(mVar, "it");
            return c.INSTANCE.l(mVar.b(), z, mVar.a().getBandStatus(), aVar, mVar.a().getAmount());
        }

        @NotNull
        public final String c(@NotNull String link, boolean keepSpaces) {
            Intrinsics.checkNotNullParameter(link, "link");
            String strReplace = new Regex("[^A-Za-z0-9 ]").replace(StringsKt.replace$default(link, CheckoutConstants.PLUS_SIGN, "Plus", false, 4, (Object) null), "");
            return !keepSpaces ? StringsKt.replace$default(strReplace, " ", "", false, 4, (Object) null) : strReplace;
        }

        @NotNull
        public final String e(boolean isPrimary, @Nullable Integer units) {
            ArrayList arrayList = new ArrayList();
            if (isPrimary) {
                arrayList.add("event140");
            }
            if (units != null) {
                arrayList.add("event193");
            }
            return CollectionsKt.joinToString$default(arrayList, CheckoutConstants.PRODUCT_STRING_JOINER_COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        @NotNull
        public final String g(@NotNull List<m> mbProducts) {
            Intrinsics.checkNotNullParameter(mbProducts, "mbProducts");
            return !mbProducts.isEmpty() ? CollectionsKt.joinToString$default(mbProducts, CheckoutConstants.PRODUCT_STRING_JOINER_COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: hu.a
                public final Object invoke(Object obj) {
                    return c.Companion.h((m) obj);
                }
            }, 30, (Object) null) : "";
        }

        @NotNull
        public final List<m> i(@NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> magicBandPlusDevices) {
            Intrinsics.checkNotNullParameter(magicBandPlusDevices, "magicBandPlusDevices");
            List<HawkeyeMbpBaseInfoWithPhysicalDevice> list = magicBandPlusDevices;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice : list) {
                arrayList.add(new m(hawkeyeMbpBaseInfoWithPhysicalDevice.c().g(), new g(1, new f.BandStatus(hawkeyeMbpBaseInfoWithPhysicalDevice.c().c() == bs.c.ACTIVATED ? f.BandStatus.EnumC0007a.ACTIVATED : f.BandStatus.EnumC0007a.DEACTIVATED, hawkeyeMbpBaseInfoWithPhysicalDevice.d() != null ? f.BandStatus.b.PAIRED : f.BandStatus.b.LINKED))));
            }
            return arrayList;
        }

        @NotNull
        public final m j(@NotNull String vid, @NotNull HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo magicBand) {
            Intrinsics.checkNotNullParameter(vid, "vid");
            Intrinsics.checkNotNullParameter(magicBand, "magicBand");
            return new m(vid, new g(1, new f.BandStatus(f.BandStatus.EnumC0007a.ACTIVATED, magicBand.b() ? f.BandStatus.b.PAIRED : f.BandStatus.b.LINKED)));
        }

        @NotNull
        public final String k(boolean isPrimary) {
            return isPrimary ? "Primary" : "FnF";
        }

        @NotNull
        public final String l(@NotNull String productId, boolean isPrimary, @Nullable f.BandStatus bandStatus, @NotNull f.b.a productName, int units) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productName, "productName");
            return f.INSTANCE.h(new f.b(productName, productId), units, Boolean.valueOf(isPrimary), bandStatus == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(bandStatus));
        }

        @NotNull
        public final String m(final boolean isPrimary, @NotNull List<m> mbProducts, @NotNull final f.b.a productName) {
            Intrinsics.checkNotNullParameter(mbProducts, "mbProducts");
            Intrinsics.checkNotNullParameter(productName, "productName");
            return CollectionsKt.joinToString$default(mbProducts, CheckoutConstants.PRODUCT_STRING_JOINER_COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: hu.b
                public final Object invoke(Object obj) {
                    return c.Companion.p(isPrimary, productName, (m) obj);
                }
            }, 30, (Object) null);
        }

        @NotNull
        public final List<m> q(@NotNull List<m> products) {
            Intrinsics.checkNotNullParameter(products, "products");
            List<m> list = products;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (m mVar : list) {
                String strB = mVar.b();
                int i = 0;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (m mVar2 : list) {
                        if (mVar.a().getBandStatus().getPrimaryStatus() == mVar2.a().getBandStatus().getPrimaryStatus() && mVar.a().getBandStatus().getSecondaryStatus() == mVar2.a().getBandStatus().getSecondaryStatus() && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                arrayList.add(new m(strB, new g(i, mVar.a().getBandStatus())));
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add(((m) obj).a().getBandStatus().toString())) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }

        private Companion() {
        }
    }
}
