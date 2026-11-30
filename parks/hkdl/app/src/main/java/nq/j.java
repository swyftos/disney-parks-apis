package nq;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR3\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001f0\u001ej\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001f` 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R#\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R?\u0010.\u001a*\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,`-0%8\u0006¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*R#\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002000%8\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u0010*R\u0017\u00103\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\u0004\u001a\u0004\b4\u0010\u0006R\u0017\u00105\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006R\u0017\u00108\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010<\u001a\u0002078\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;¨\u0006>"}, d2 = {"Lnq/j;", "", "", "facilityName", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "facilityLocation", "f", "Lhq/b;", "questionnaireType", "Lhq/b;", "k", "()Lhq/b;", "time", "o", "subtitle", "n", "Ltp/l;", "questionnaireBackgroundGradientType", "Ltp/l;", "j", "()Ltp/l;", "activeSectionId", "a", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "contactSummary", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "c", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "Ljava/util/LinkedHashMap;", "Lnq/l;", "Lkotlin/collections/LinkedHashMap;", "dynamicSections", "Ljava/util/LinkedHashMap;", "e", "()Ljava/util/LinkedHashMap;", "", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "stepperOptions", "Ljava/util/Map;", "m", "()Ljava/util/Map;", "Ljava/util/HashMap;", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "Lkotlin/collections/HashMap;", "selectableDynamicSectionOptions", "l", "Lcom/disney/wdpro/dinecheckin/model/SingleSelectionWrapper;", "dropDownSelections", "d", "additionalGuestsText", "b", "gratuityWarning", "h", "", "gratuityWarningInitialVisibility", "Z", "i", "()Z", "waitTimesInformationEnabled", "p", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j {
    public final String a() {
        throw null;
    }

    public final String b() {
        throw null;
    }

    public final CheckInCollapsibleSectionHeader.SummaryModel c() {
        throw null;
    }

    public final Map<String, SingleSelectionWrapper> d() {
        throw null;
    }

    public final LinkedHashMap<String, l> e() {
        throw null;
    }

    public final String f() {
        throw null;
    }

    public final String g() {
        throw null;
    }

    public final String h() {
        throw null;
    }

    public final boolean i() {
        throw null;
    }

    public final tp.l j() {
        throw null;
    }

    public final hq.b k() {
        throw null;
    }

    public final Map<String, HashMap<String, SelectableOptionWrapper>> l() {
        throw null;
    }

    public final Map<String, StepperOptionsWrapper> m() {
        throw null;
    }

    public final String n() {
        throw null;
    }

    public final String o() {
        throw null;
    }

    public final boolean p() {
        throw null;
    }
}
