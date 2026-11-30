package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import b40.h;
import b50.d0;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.business.APIConstants;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import q40.e;
import s40.a;
import s9.C0145e;
import s9.d;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u001a\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment;", "Li40/b;", "<init>", "()V", "Lm40/b;", "provider", "", "x2", "(Lm40/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onActivityCreated", "(Landroid/os/Bundle;)V", "Ljava/util/Date;", APIConstants.UrlParams.DATE, "", "selectedParkId", "", "E2", "(Ljava/util/Date;Ljava/lang/String;)Z", "selectedDate", "C2", "(Ljava/util/Date;Ljava/lang/String;)V", "Lq40/e;", "parkPeek", "Lq40/e;", "Lb50/d0;", "binding$delegate", "Ly40/d;", "A2", "()Lb50/d0;", "binding", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "setSelectedDate", "(Ljava/util/Date;)V", "Ls40/a;", "facilityManager", "Ls40/a;", "B2", "()Ls40/a;", "setFacilityManager", "(Ls40/a;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,220:1\n295#2,2:221\n404#3:223\n*S KotlinDebug\n*F\n+ 1 ParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment\n*L\n122#1:221,2\n163#1:223\n*E\n"})
public final class ParkSelectorFragment extends i40.b {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final d binding = C0145e.a(this, b.INSTANCE);
    private e parkPeek;
    private Date selectedDate;

    @Inject
    public x time;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ParkSelectorFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ParkSelectorFragmentBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, d0> {
        public static final b INSTANCE = new b();

        b() {
            super(1, d0.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ParkSelectorFragmentBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d0 invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return d0.a(view);
        }
    }

    private final d0 A2() {
        return (d0) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    public static /* synthetic */ void D2(ParkSelectorFragment parkSelectorFragment, Date date, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            date = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        parkSelectorFragment.C2(date, str);
    }

    public final a B2() {
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public final void C2(Date selectedDate, String selectedParkId) {
        h60.a adapter;
        this.selectedDate = selectedDate;
        e eVar = this.parkPeek;
        if (eVar == null || (adapter = eVar.getAdapter()) == null) {
            return;
        }
        adapter.M(selectedDate, selectedParkId, true);
    }

    public final boolean E2(Date date, String selectedParkId) {
        if (selectedParkId == null) {
            A2().parkNotSelected.selectNextParkCardview.setVisibility(0);
            A2().parkSelected.selectParkContainer.setVisibility(4);
            return false;
        }
        if (date == null) {
            date = getTime().o();
        }
        this.selectedDate = date;
        B2();
        Intrinsics.checkNotNull(date);
        throw null;
    }

    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        inflater.inflate(h.park_selector_fragment, container, false);
        v2();
        throw null;
    }

    public void onResume() {
        A2().parkSelected.changeParkCta.requestFocus();
        super/*com.disney.wdpro.commons.f*/.onResume();
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
