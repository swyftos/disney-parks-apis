package com.disney.wdpro.hawkeye.headless.nfc;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.nfc.tech.MifareUltralight;
import android.nfc.tech.Ndef;
import android.nfc.tech.NfcA;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rt.NfcDecodedReadResult;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/a;", "Lcom/disney/wdpro/hawkeye/headless/nfc/f;", "<init>", "()V", "Landroid/nfc/Tag;", "tag", StringUtils.EMPTY, StringUtils.EMPTY, "techSortPriority", "Lst/a;", "b", "(Landroid/nfc/Tag;Ljava/util/List;)Lst/a;", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nNfcTagDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NfcTagDecoder.kt\ncom/disney/wdpro/hawkeye/headless/nfc/NfcDefaultTagDecoder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,85:1\n1285#2,2:86\n1299#2,4:88\n6572#3:92\n*S KotlinDebug\n*F\n+ 1 NfcTagDecoder.kt\ncom/disney/wdpro/hawkeye/headless/nfc/NfcDefaultTagDecoder\n*L\n42#1:86,2\n42#1:88,4\n43#1:92\n*E\n"})
public final class a implements f {

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.nfc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 NfcTagDecoder.kt\ncom/disney/wdpro/hawkeye/headless/nfc/NfcDefaultTagDecoder\n*L\n1#1,328:1\n43#2:329\n*E\n"})
    public static final class C0063a<T> implements Comparator {
        final /* synthetic */ Map $sortMap$inlined;

        public C0063a(Map map) {
            this.$sortMap$inlined = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Integer num = (Integer) this.$sortMap$inlined.get((String) t);
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
            Integer num2 = (Integer) this.$sortMap$inlined.get((String) t2);
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.nfc.f
    @NotNull
    public st.a b(@Nullable Tag tag, @NotNull List<String> techSortPriority) {
        st.a pid;
        String id;
        String id2;
        Intrinsics.checkNotNullParameter(techSortPriority, "techSortPriority");
        if (tag != null) {
            List<String> list = techSortPriority;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(obj, Integer.valueOf(techSortPriority.indexOf((String) obj)));
            }
            String[] techList = tag.getTechList();
            Intrinsics.checkNotNullExpressionValue(techList, "getTechList(...)");
            for (String str : ArraysKt.sortedWith(techList, new C0063a(linkedHashMap))) {
                LogInstrumentation.d("NFC", str);
                boolean zAreEqual = Intrinsics.areEqual(str, MifareUltralight.class.getName());
                String str2 = StringUtils.EMPTY;
                if (zAreEqual) {
                    NfcDecodedReadResult nfcDecodedReadResultE = new ut.b().e(tag);
                    if (nfcDecodedReadResultE != null && (id2 = nfcDecodedReadResultE.getId()) != null) {
                        str2 = id2;
                    }
                    pid = new st.a.Pid(str2);
                } else if (Intrinsics.areEqual(str, Ndef.class.getName())) {
                    String strD = new vt.a().d(tag);
                    if (strD != null) {
                        str2 = strD;
                    }
                    pid = new st.a.Vid(str2);
                } else if (Intrinsics.areEqual(str, IsoDep.class.getName())) {
                    NfcDecodedReadResult nfcDecodedReadResultD = new tt.a().d(tag);
                    if (nfcDecodedReadResultD != null && (id = nfcDecodedReadResultD.getId()) != null) {
                        str2 = id;
                    }
                    pid = new st.a.Pid(str2);
                } else {
                    pid = Intrinsics.areEqual(str, NfcA.class.getName()) ? new st.a.Pid(StringUtils.EMPTY) : new st.a.Pid(StringUtils.EMPTY);
                }
                if (pid instanceof st.a.Pid) {
                    if (((st.a.Pid) pid).getPid().length() > 0) {
                        return pid;
                    }
                } else if ((pid instanceof st.a.Vid) && ((st.a.Vid) pid).getVid().length() > 0) {
                    return pid;
                }
            }
        }
        return new st.a.Failure("Tag is null");
    }
}
