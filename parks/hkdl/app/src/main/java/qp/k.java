package qp;

import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "", "sectionId", "c", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Ljava/lang/String;)Ljava/lang/String;", "d", "b", "a", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)Ljava/lang/String;", "", "e", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)Z", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSummaryBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SummaryBuilders.kt\ncom/disney/wdpro/dinecheckin/checkin/SummaryBuildersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n774#2:72\n865#2,2:73\n1869#2,2:75\n808#2,11:77\n774#2:88\n865#2,2:89\n1869#2:91\n774#2:92\n865#2,2:93\n1869#2,2:95\n1870#2:97\n774#2:98\n865#2,2:99\n1869#2,2:101\n774#2:104\n865#2,2:105\n1056#2:107\n1869#2,2:108\n1#3:103\n*S KotlinDebug\n*F\n+ 1 SummaryBuilders.kt\ncom/disney/wdpro/dinecheckin/checkin/SummaryBuildersKt\n*L\n14#1:72\n14#1:73,2\n15#1:75,2\n17#1:77,11\n18#1:88\n18#1:89,2\n20#1:91\n21#1:92\n21#1:93,2\n22#1:95,2\n20#1:97\n27#1:98\n27#1:99,2\n28#1:101,2\n32#1:104\n32#1:105,2\n33#1:107\n34#1:108,2\n*E\n"})
public final class k {
    public static final String a(CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        return checkInSession.getFirstName() + " " + checkInSession.getLastName();
    }

    public static final String b(CheckInSession checkInSession, String str) {
        String selectedId;
        SingleSelectionWrapper singleSelectionWrapper;
        List<wq.f> listA;
        Object next;
        String text;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(str, "sectionId");
        SingleSelectionWrapper singleSelectionWrapper2 = checkInSession.m().get(str);
        if (singleSelectionWrapper2 != null && (selectedId = singleSelectionWrapper2.getSelectedId()) != null && (singleSelectionWrapper = checkInSession.m().get(str)) != null && (listA = singleSelectionWrapper.a()) != null) {
            Iterator<T> it = listA.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((wq.f) next).getValue(), selectedId));
            wq.f fVar = (wq.f) next;
            if (fVar != null && (text = fVar.getText()) != null) {
                return text;
            }
        }
        return "";
    }

    public static final String c(CheckInSession checkInSession, String str) {
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA2;
        Collection<StepperOptionWrapper> collectionValues2;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(str, "sectionId");
        StringBuilder sb = new StringBuilder();
        StepperOptionsWrapper stepperOptionsWrapper = checkInSession.N().get(str);
        if (stepperOptionsWrapper != null && (linkedHashMapA2 = stepperOptionsWrapper.a()) != null && (collectionValues2 = linkedHashMapA2.values()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues2) {
                if (((StepperOptionWrapper) obj).getQuantity() > 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                gq.k.c(sb, ((StepperOptionWrapper) it.next()).e(), false, 2, null);
            }
        }
        Collection<xq.f> collectionValues3 = checkInSession.o().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectionValues3) {
            if (obj2 instanceof xq.d) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (Intrinsics.areEqual(((xq.d) obj3).getParentStepperSectionId(), str)) {
                arrayList3.add(obj3);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            StepperOptionsWrapper stepperOptionsWrapper2 = checkInSession.N().get(((xq.d) it2.next()).getId());
            if (stepperOptionsWrapper2 != null && (linkedHashMapA = stepperOptionsWrapper2.a()) != null && (collectionValues = linkedHashMapA.values()) != null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : collectionValues) {
                    if (((StepperOptionWrapper) obj4).getQuantity() > 0) {
                        arrayList4.add(obj4);
                    }
                }
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    gq.k.c(sb, ((StepperOptionWrapper) it3.next()).e(), false, 2, null);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String d(CheckInSession checkInSession, String str) {
        String summaryNoOptionsSelected;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
        Collection<StepperOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(str, "sectionId");
        StringBuilder sb = new StringBuilder();
        StepperOptionsWrapper stepperOptionsWrapper = checkInSession.N().get(str);
        if (stepperOptionsWrapper != null && (linkedHashMapA = stepperOptionsWrapper.a()) != null && (collectionValues = linkedHashMapA.values()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((StepperOptionWrapper) obj).getQuantity() > 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                gq.k.c(sb, ((StepperOptionWrapper) it.next()).e(), false, 2, null);
            }
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            xq.f fVar = checkInSession.o().get(str);
            xq.g gVar = fVar instanceof xq.g ? (xq.g) fVar : null;
            if (gVar == null || (summaryNoOptionsSelected = gVar.getSummaryNoOptionsSelected()) == null) {
                summaryNoOptionsSelected = "";
            }
            string = summaryNoOptionsSelected;
        }
        Intrinsics.checkNotNullExpressionValue(string, "ifBlank(...)");
        return string;
    }

    public static final boolean e(CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        if (!checkInSession.O()) {
            return true;
        }
        checkInSession.l();
        checkInSession.J();
        throw null;
    }
}
