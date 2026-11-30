package p40;

import a50.ValidatePartyAttempt;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import i50.V3LinkedGuest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 s2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u0002:\u0001tB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0005J)\u0010-\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0005J\u0019\u00101\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b3\u00102R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010Q\u001a\u00020N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010P\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u001c\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010WR\u0016\u0010[\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010PR\u0016\u0010\\\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010PR\u0016\u0010]\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010PR\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r¨\u0006u"}, d2 = {"Lp40/h;", "Li40/b;", "", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", "J2", "()Ljava/lang/String;", "", "M2", "", "Li50/m;", "linkedGuests", "K2", "(Ljava/util/List;)V", "La50/e;", "La50/o;", "event", "L2", "(La50/e;)V", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Lb50/h;", "binding$delegate", "Ly40/d;", "F2", "()Lb50/h;", "binding", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "", "needsRefresh", "Z", "awaitingValidatePartyResponse", "getAwaitingValidatePartyResponse", "()Z", "setAwaitingValidatePartyResponse", "(Z)V", "selectedGuests", "Ljava/util/List;", "unselectedGuests", "Li50/g0;", "ineligibleGuests", "hasLinkedTicketAttempt", "hasProcessedLinkedGuests", "hasProcessedIneligibleGuests", "Ls40/b;", "recommenderManager", "Ls40/b;", "I2", "()Ls40/b;", "setRecommenderManager", "(Ls40/b;)V", "Lm60/e;", "linkedGuestUtils", "Lm60/e;", "H2", "()Lm60/e;", "setLinkedGuestUtils", "(Lm60/e;)V", "Ll40/a;", "createPartyAnalytics", "Ll40/a;", "G2", "()Ll40/a;", "setCreatePartyAnalytics", "(Ll40/a;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreatePartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreatePartyFragment.kt\ncom/disney/wdpro/recommender/core/fragments/CreatePartyFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,603:1\n295#2,2:604\n1869#2,2:606\n295#2,2:608\n774#2:610\n865#2,2:611\n1563#2:613\n1634#2,3:614\n774#2:617\n865#2,2:618\n774#2:620\n865#2,2:621\n1788#2,4:624\n774#2:629\n865#2,2:630\n13805#3:623\n13806#3:628\n*S KotlinDebug\n*F\n+ 1 CreatePartyFragment.kt\ncom/disney/wdpro/recommender/core/fragments/CreatePartyFragment\n*L\n322#1:604,2\n327#1:606,2\n363#1:608,2\n422#1:610\n422#1:611,2\n438#1:613\n438#1:614,3\n494#1:617\n494#1:618,2\n495#1:620\n495#1:621,2\n519#1:624,4\n554#1:629\n554#1:630,2\n517#1:623\n517#1:628\n*E\n"})
public final class h extends i40.b implements ErrorBannerFragment.d {
    private boolean awaitingValidatePartyResponse;
    private boolean hasLinkedTicketAttempt;
    private boolean hasProcessedIneligibleGuests;
    private boolean hasProcessedLinkedGuests;
    private VistaRadialLoader inlineLoader;
    private boolean needsRefresh;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(h.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentCreatePartyBinding;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private List<? extends i50.m> selectedGuests = CollectionsKt.emptyList();
    private List<? extends i50.m> unselectedGuests = CollectionsKt.emptyList();
    private List<V3LinkedGuest> ineligibleGuests = CollectionsKt.emptyList();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.h> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.h.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentCreatePartyBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.h invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.h.a(view);
        }
    }

    private final b50.h F2() {
        return (b50.h) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final String J2() {
        List<? extends i50.m> list = this.selectedGuests;
        new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            r2();
            throw null;
        }
        H2();
        throw null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void K2(List<? extends i50.m> linkedGuests) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Long> r0VarY1;
        int i;
        F2().continueButton.setAlpha(1.0f);
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        F2().spinnerAnimationView.setVisibility(8);
        ConstraintLayout constraintLayout = this.inlineLoader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        List<? extends i50.m> list = linkedGuests;
        if (list.isEmpty() && this.ineligibleGuests.isEmpty()) {
            this.selectedGuests = CollectionsKt.emptyList();
            this.unselectedGuests = CollectionsKt.emptyList();
            this.ineligibleGuests = CollectionsKt.emptyList();
            F2().getRoot().setVisibility(0);
            u1 prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.hideLoader();
            }
            F2().continueButton.setEnabled(false);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("numGuests", Integer.valueOf(linkedGuests.size()));
            s9.g gVar = s9.g.INSTANCE;
            qm.n nVar = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(nVar, "crashHelper");
            RecyclerView recyclerView = F2().rvContent;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "rvContent");
            gVar.b(nVar, "ChoosePartyScreen", recyclerView, linkedHashMap);
            List<? extends i50.m> list2 = linkedGuests;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((i50.m) obj).getSelected()) {
                    arrayList.add(obj);
                }
            }
            this.selectedGuests = arrayList;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (!((i50.m) obj2).getSelected()) {
                    arrayList2.add(obj2);
                }
            }
            this.unselectedGuests = arrayList2;
            F2().getRoot().setVisibility(0);
            u1 prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.hideLoader();
            }
            F2().continueButton.setEnabled(!this.selectedGuests.isEmpty());
        }
        z40.a aVar = this.viewModel;
        if (aVar == null || !aVar.getIsLinkedGuestsAttempted()) {
            return;
        }
        list.size();
        this.ineligibleGuests.size();
        List list3 = (List) aVar.f1().getValue();
        Integer numValueOf = list3 != null ? Integer.valueOf(list3.size()) : null;
        ArrayList arrayList3 = new ArrayList();
        for (i50.o oVar : i50.o.values()) {
            String str = oVar.getValue() + ":";
            List<V3LinkedGuest> list4 = this.ineligibleGuests;
            if ((list4 instanceof Collection) && list4.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list4.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((V3LinkedGuest) it.next()).getMissingEntitlement() == oVar && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i > 0) {
                arrayList3.add(str + i);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        int size = this.ineligibleGuests.size();
        StringBuilder sb = new StringBuilder();
        sb.append("Eligible:");
        sb.append(numValueOf);
        sb.append(",Ineligible:");
        sb.append(size);
        StringsKt.isBlank(strJoinToString$default);
        G2();
        Intrinsics.checkNotNullExpressionValue(h.class.getSimpleName(), "getSimpleName(...)");
        this.selectedGuests.size();
        J2();
        com.disney.wdpro.commons.x time = getTime();
        z40.a aVar2 = this.viewModel;
        s9.b.d(time, (aVar2 == null || (r0VarY1 = aVar2.y1()) == null) ? null : (Long) r0VarY1.getValue());
        throw null;
    }

    private final void L2(a50.e<ValidatePartyAttempt> event) {
        androidx.lifecycle.r0<m40.c> r0VarL1;
        androidx.lifecycle.r0<List<V3LinkedGuest>> r0VarY0;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        List list;
        androidx.lifecycle.r0<List<i50.m>> r0VarU0;
        if (this.awaitingValidatePartyResponse) {
            this.awaitingValidatePartyResponse = false;
            ValidatePartyAttempt validatePartyAttemptB = event.b();
            Object[] objArr = (Object[]) validatePartyAttemptB.a().getValue();
            List<? extends i50.m> list2 = null;
            if (objArr != null && objArr.length != 0) {
                F2().getRoot().setVisibility(4);
                u1 prePlanningFragment = getPrePlanningFragment();
                if (prePlanningFragment != null) {
                    z40.a aVar = this.viewModel;
                    if (aVar != null && (r0VarU0 = aVar.U0()) != null) {
                        list2 = (List) r0VarU0.getValue();
                    }
                    prePlanningFragment.o3(list2, (i50.a[]) validatePartyAttemptB.a().getValue());
                    return;
                }
                return;
            }
            F2().getRoot().setVisibility(0);
            z40.a aVar2 = this.viewModel;
            if (aVar2 != null) {
                aVar2.N1(this.selectedGuests);
            }
            z40.a aVar3 = this.viewModel;
            if (aVar3 != null && (r0VarF1 = aVar3.f1()) != null && (list = (List) r0VarF1.getValue()) != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!this.selectedGuests.contains((i50.m) obj)) {
                        arrayList.add(obj);
                    }
                }
                this.unselectedGuests = arrayList;
                F2().continueButton.setEnabled(!this.selectedGuests.isEmpty());
            }
            z40.a aVar4 = this.viewModel;
            if (aVar4 != null && (r0VarY0 = aVar4.Y0()) != null) {
            }
            if (validatePartyAttemptB.b().getValue() == null) {
                if (validatePartyAttemptB.a().getValue() == null) {
                    u1 prePlanningFragment2 = getPrePlanningFragment();
                    if (prePlanningFragment2 != null) {
                        prePlanningFragment2.hideLoader();
                    }
                    u1 prePlanningFragment3 = getPrePlanningFragment();
                    if (prePlanningFragment3 != null) {
                        u1.J2(prePlanningFragment3, null, 1, null);
                    }
                    v2();
                    x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                    throw null;
                }
                return;
            }
            u1 prePlanningFragment4 = getPrePlanningFragment();
            if (prePlanningFragment4 != null) {
                prePlanningFragment4.hideLoader();
            }
            z40.a aVar5 = this.viewModel;
            if (((aVar5 == null || (r0VarL1 = aVar5.l1()) == null) ? null : (m40.c) r0VarL1.getValue()) == m40.c.Onboarding_ParkHopper) {
                u1 prePlanningFragment5 = getPrePlanningFragment();
                if (prePlanningFragment5 != null) {
                    u1.c3(prePlanningFragment5, false, 1, null);
                    return;
                }
                return;
            }
            u1 prePlanningFragment6 = getPrePlanningFragment();
            if (prePlanningFragment6 != null) {
                u1.c3(prePlanningFragment6, false, 1, null);
            }
        }
    }

    private final void M2() {
        androidx.lifecycle.m0<a50.e<ValidatePartyAttempt>> m0VarR0;
        androidx.lifecycle.r0<w40.g> r0VarR1;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        androidx.lifecycle.r0<List<V3LinkedGuest>> r0VarY0;
        androidx.lifecycle.r0<i50.a[]> r0VarB0;
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarB0 = aVar.b0()) != null) {
            r0VarB0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.c
                public final Object invoke(Object obj) {
                    return h.N2(this.a, (i50.a[]) obj);
                }
            }));
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null && (r0VarY0 = aVar2.Y0()) != null) {
            r0VarY0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.d
                public final Object invoke(Object obj) {
                    return h.O2(this.a, (List) obj);
                }
            }));
        }
        z40.a aVar3 = this.viewModel;
        if (aVar3 != null && (r0VarF1 = aVar3.f1()) != null) {
            r0VarF1.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.e
                public final Object invoke(Object obj) {
                    return h.P2(this.a, (List) obj);
                }
            }));
        }
        z40.a aVar4 = this.viewModel;
        if (aVar4 != null && (r0VarR1 = aVar4.r1()) != null) {
            r0VarR1.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.f
                public final Object invoke(Object obj) {
                    return h.Q2(this.a, (w40.g) obj);
                }
            }));
        }
        z40.a aVar5 = this.viewModel;
        if (aVar5 == null || (m0VarR0 = aVar5.R0()) == null) {
            return;
        }
        m0VarR0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.g
            public final Object invoke(Object obj) {
                return h.R2(this.a, (a50.e) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(h hVar, i50.a[] aVarArr) {
        if (aVarArr != null && aVarArr.length != 0) {
            hVar.F2().getRoot().setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit O2(h hVar, List list) throws NoWhenBranchMatchedException {
        z40.a aVar;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        List<? extends i50.m> list2;
        if (list != null) {
            hVar.ineligibleGuests = list;
        }
        hVar.hasProcessedIneligibleGuests = true;
        if (hVar.hasProcessedLinkedGuests && (aVar = hVar.viewModel) != null && (r0VarF1 = aVar.f1()) != null && (list2 = (List) r0VarF1.getValue()) != null) {
            hVar.K2(list2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit P2(h hVar, List list) throws NoWhenBranchMatchedException {
        hVar.hasProcessedLinkedGuests = true;
        if (list != null && hVar.hasProcessedIneligibleGuests) {
            hVar.K2(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(h hVar, w40.g gVar) {
        if (gVar == null) {
            hVar.F2().getRoot().setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R2(h hVar, a50.e eVar) {
        u1 prePlanningFragment = hVar.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.a3(hVar)) {
            Intrinsics.checkNotNull(eVar);
            hVar.L2(eVar);
        }
        return Unit.INSTANCE;
    }

    public final l40.a G2() {
        Intrinsics.throwUninitializedPropertyAccessException("createPartyAnalytics");
        return null;
    }

    public final m60.e H2() {
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    public final s40.b I2() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderManager");
        return null;
    }

    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == -1 && this.needsRefresh) {
            I2();
            throw null;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (z40.a) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.a.class);
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(b40.h.fragment_create_party, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onDestroyView() throws NoWhenBranchMatchedException {
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        this.inlineLoader = null;
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) throws NoWhenBranchMatchedException {
        F2().continueButton.setAlpha(0.0f);
        F2().continueButton.setEnabled(false);
        F2().spinnerAnimationView.setVisibility(0);
        ConstraintLayout constraintLayout = this.inlineLoader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.B();
        }
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        if (this.hasLinkedTicketAttempt) {
            this.hasLinkedTicketAttempt = false;
            u1 prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.H2();
                return;
            }
            return;
        }
        if (this.needsRefresh) {
            F2().getRoot().setVisibility(4);
            u1 prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                u1.L2(prePlanningFragment2, null, 1, null);
            }
            if (getPrePlanningFragment() != null) {
                v2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            }
            G2();
            Intrinsics.checkNotNullExpressionValue(h.class.getSimpleName(), "getSimpleName(...)");
            throw null;
        }
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        M2();
        v2();
        throw null;
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
