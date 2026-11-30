package com.disney.wdpro.dinecheckin.partymix;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pq.l;
import qp.k;
import xq.e;
import xq.f;
import xq.g;
import xq.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 A2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001BJ\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\tJ!\u0010\u0012\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0013J\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u001cJ\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u001cJ\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u001cJ\u001f\u0010'\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u0017J\u0011\u0010(\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010\u001cJ\u001f\u0010+\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\u001cJ\u0017\u0010-\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u001cR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R<\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020605j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000206`78\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u0010\f\u001a\u0004\b:\u0010;R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u0002020=8F¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/b;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "Lpq/l;", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;", "Landroid/os/Bundle;", "bundle", "", "L", "(Landroid/os/Bundle;)V", "M", "I", "()V", "H", "", "targetId", "Lpp/b;", "action", "N", "(Ljava/lang/String;Lpp/b;)V", "sectionId", "subtitle", "R", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "G", "(Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "u", "(Ljava/lang/String;)V", "t", "F", "(Ljava/lang/String;)Ljava/lang/String;", "J", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "B", "url", "x", "q", "optionId", "j", "E", "()Ljava/lang/String;", "K", "Q", "S", "P", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Laq/a;", "Lcom/disney/wdpro/dinecheckin/partymix/a;", "state", "Laq/a;", "Ljava/util/LinkedHashMap;", "Lcom/disney/wdpro/dinecheckin/partymix/c;", "Lkotlin/collections/LinkedHashMap;", "sectionsStates", "Ljava/util/LinkedHashMap;", "getSectionsStates", "()Ljava/util/LinkedHashMap;", "getSectionsStates$annotations", "Landroidx/lifecycle/m0;", "getStateLiveData", "()Landroidx/lifecycle/m0;", "stateLiveData", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionnaireViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionnaireViewModel.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,567:1\n1878#2,3:568\n774#2:571\n865#2,2:572\n1869#2,2:574\n295#2,2:576\n1617#2,9:578\n1869#2:587\n295#2,2:588\n1870#2:591\n1626#2:592\n1056#2:593\n1563#2:594\n1634#2,3:595\n1869#2,2:602\n230#2,2:604\n230#2,2:606\n230#2,2:608\n230#2,2:610\n1761#2,3:612\n1869#2:615\n1870#2:619\n1#3:590\n1#3:618\n37#4,2:598\n37#4,2:616\n216#5,2:600\n*S KotlinDebug\n*F\n+ 1 QuestionnaireViewModel.kt\ncom/disney/wdpro/dinecheckin/partymix/QuestionnaireViewModel\n*L\n99#1:568,3\n103#1:571\n103#1:572,2\n103#1:574,2\n134#1:576,2\n197#1:578,9\n197#1:587\n243#1:588,2\n197#1:591\n197#1:592\n251#1:593\n251#1:594\n251#1:595,3\n302#1:602,2\n317#1:604,2\n318#1:606,2\n329#1:608,2\n377#1:610,2\n414#1:612,3\n455#1:615\n455#1:619\n197#1:590\n251#1:598,2\n464#1:616,2\n290#1:600,2\n*E\n"})
public final class b extends r1 implements CheckInCollapsibleSectionHeader.b, l, QuestionnaireStepperNumberPicker.a {
    private final CheckInSession checkInSession;
    private final LinkedHashMap<String, c> sectionsStates;
    private final aq.a<a> state;
    public static final int $stable = 8;

    private final String E() {
        for (Pair pair : MapsKt.toList(this.sectionsStates)) {
            if (((c) pair.getSecond()).getIsActive()) {
                String str = (String) pair.component1();
                if (((c) pair.component2()) != c.INCOMPLETE) {
                    return str;
                }
                return null;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final void K(String sectionId) {
        this.sectionsStates.put(sectionId, c.INCOMPLETE);
    }

    public static /* synthetic */ void O(b bVar, String str, pp.b bVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        bVar.N(str, bVar2);
    }

    private final void P(String sectionId) {
        StepperOptionWrapper stepperOptionWrapper;
        StepperOptionWrapper stepperOptionWrapper2;
        if (!Intrinsics.areEqual(sectionId, "partyMix")) {
            if (this.checkInSession.M(sectionId) <= 0) {
                throw null;
            }
            throw null;
        }
        StepperOptionsWrapper stepperOptionsWrapper = this.checkInSession.N().get("partyMix");
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA = stepperOptionsWrapper != null ? stepperOptionsWrapper.a() : null;
        int quantity = 0;
        if (((linkedHashMapA == null || (stepperOptionWrapper2 = linkedHashMapA.get("Adults")) == null) ? 0 : stepperOptionWrapper2.getQuantity()) <= 0) {
            if (linkedHashMapA != null && (stepperOptionWrapper = linkedHashMapA.get("Guests")) != null) {
                quantity = stepperOptionWrapper.getQuantity();
            }
            if (quantity <= 0) {
                throw null;
            }
        }
        throw null;
    }

    private final void Q(String sectionId, String optionId) {
        List<hq.a> list = this.checkInSession.L().get(sectionId);
        if (list != null) {
            for (hq.a aVar : list) {
                CheckInSession checkInSession = this.checkInSession;
                List<String> listA = aVar.a();
                if (listA == null || listA.isEmpty()) {
                    if (checkInSession.q0(aVar.getSectionId(), checkInSession.y(aVar.getSectionId(), Intrinsics.areEqual(sectionId, "partyMix") ? optionId : null))) {
                        K(aVar.getSectionId());
                    }
                } else if (aVar.a().contains(optionId)) {
                    String[] strArr = (String[]) aVar.a().toArray(new String[0]);
                    Integer numI = checkInSession.I(sectionId, (String[]) Arrays.copyOf(strArr, strArr.length));
                    if (numI != null) {
                        checkInSession.q0(aVar.getSectionId(), numI.intValue());
                    }
                }
                this.state.setValue(new a.i(aVar.getIsNested() ? sectionId : aVar.getSectionId()));
            }
        }
    }

    private final void S(String sectionId) {
        if (Intrinsics.areEqual(sectionId, "partyMix")) {
            if (k.e(this.checkInSession)) {
                this.state.setValue(new a.f("partyMix"));
            } else {
                this.state.setValue(new a.b("partyMix"));
            }
        }
    }

    @Override // pq.l
    public void B(String sectionId) {
        Collection<SelectableOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        HashMap<String, SelectableOptionWrapper> map = this.checkInSession.C().get(sectionId);
        boolean z = false;
        if (map != null && (collectionValues = map.values()) != null) {
            Collection<SelectableOptionWrapper> collection = collectionValues;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    if (((SelectableOptionWrapper) it.next()).getIsSelected()) {
                        z = true;
                        break;
                    }
                }
            }
        }
        if (!z) {
            throw null;
        }
        throw null;
    }

    public final String F(String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        if (Intrinsics.areEqual(sectionId, "contact")) {
            return k.a(this.checkInSession);
        }
        f fVar = this.checkInSession.o().get(sectionId);
        if ((fVar instanceof xq.b) || (fVar instanceof xq.c)) {
            throw null;
        }
        if (fVar instanceof xq.a) {
            return J(sectionId, k.b(this.checkInSession, sectionId));
        }
        if (fVar instanceof g) {
            return J(sectionId, k.d(this.checkInSession, sectionId));
        }
        if (fVar instanceof e) {
            return J(sectionId, k.c(this.checkInSession, sectionId));
        }
        if (fVar instanceof h) {
            throw null;
        }
        return "";
    }

    public final CheckInCollapsibleSectionHeader.SummaryModel G(String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.areEqual(sectionId, "contact");
        return null;
    }

    public final void H(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        ArrayList<String> arrayList = new ArrayList<>();
        int[] iArr = new int[this.sectionsStates.size()];
        int i = 0;
        for (Map.Entry<String, c> entry : this.sectionsStates.entrySet()) {
            String key = entry.getKey();
            c value = entry.getValue();
            arrayList.add(key);
            iArr[i] = nq.k.a(value);
            i++;
        }
        bundle.putStringArrayList("SECTION_STATE_KEYS_KEY", arrayList);
        bundle.putIntArray("SECTION_STATE_VALUES_KEY", iArr);
        bundle.putParcelable("CONTACT_COLLAPSIBLE_HEADER_KEY", null);
    }

    public final void I() {
        Collection<f> collectionValues = this.checkInSession.o().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Object objFirst = CollectionsKt.first(collectionValues);
        Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
        this.sectionsStates.put(((f) objFirst).getId(), c.INCOMPLETE_ACTIVE);
    }

    public final String J(String sectionId, String subtitle) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return subtitle;
    }

    public final void L(Bundle bundle) {
        this.checkInSession.w();
        throw null;
    }

    public final void M(Bundle bundle) {
        bundle.getClass();
    }

    public final void N(String targetId, pp.b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (targetId != null) {
            for (Pair pair : MapsKt.toList(this.sectionsStates)) {
                if (((c) pair.getSecond()).getIsActive()) {
                    String str = (String) pair.component1();
                    c cVar = (c) pair.component2();
                    this.sectionsStates.put(targetId, c.COMPLETE_ACTIVE);
                    if (cVar == c.INCOMPLETE_ACTIVE) {
                        this.sectionsStates.put(str, c.INCOMPLETE);
                        this.state.setValue(new a.g(str, targetId, true, true));
                        throw null;
                    }
                    this.sectionsStates.put(str, c.COMPLETE);
                    this.state.setValue(new a.g(str, targetId, true, false, 8, null));
                    throw null;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        for (Pair pair2 : MapsKt.toList(this.sectionsStates)) {
            if (((c) pair2.getSecond()).getIsActive()) {
                String str2 = (String) pair2.getFirst();
                for (Pair pair3 : MapsKt.toList(this.sectionsStates)) {
                    if (pair3.getSecond() == c.INCOMPLETE) {
                        String str3 = (String) pair3.getFirst();
                        this.sectionsStates.put(str2, c.COMPLETE);
                        this.sectionsStates.put(str3, c.INCOMPLETE_ACTIVE);
                        this.state.setValue(new a.g(str2, str3, false, false, 8, null));
                        throw null;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void R(String sectionId, String subtitle) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        CheckInCollapsibleSectionHeader.SummaryModel summaryModelG = G(sectionId);
        if (summaryModelG != null) {
            summaryModelG.m(subtitle);
        }
        this.state.setValue(new a.j(sectionId, subtitle));
    }

    public final m0<a> getStateLiveData() {
        return this.state;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker.a
    public void j(String sectionId, String optionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        CheckInSession checkInSession = this.checkInSession;
        checkInSession.r0(sectionId, checkInSession.y(sectionId, optionId), optionId);
        this.state.setValue(new a.i(sectionId));
        Q(sectionId, optionId);
        S(sectionId);
        P(sectionId);
    }

    @Override // pq.l
    public void q(String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
    }

    @Override // pq.l
    public void t(String sectionId, pp.b action) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(action, "action");
        O(this, null, action, 1, null);
        this.state.setValue(new a.j(sectionId, F(sectionId)));
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader.b
    public void u(String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        String strE = E();
        if (strE != null) {
            this.state.setValue(new a.j(strE, F(strE)));
        }
        N(sectionId, pp.b.Edit);
    }

    @Override // pq.l
    public void x(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.state.setValue(new a.d(url));
    }
}
