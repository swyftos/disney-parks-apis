package com.disney.wdpro.wayfindingui.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class d0 extends com.disney.wdpro.commons.f implements GestureDetector.OnGestureListener, com.disney.wdpro.wayfindingui.ui.adapters.b.c {

    @Inject
    com.disney.wdpro.facilityui.business.u facilityLocationRule;

    @Inject
    com.disney.wdpro.facilityui.business.v facilityStatusRule;

    @Inject
    com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @Inject
    com.disney.wdpro.facilityui.manager.p facilityUIManager;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private GestureDetector mDetector;
    private String searchId;
    private com.disney.wdpro.wayfindingui.ui.adapters.b suggestionAdapter;
    private a suggestionsListener;

    @Inject
    com.disney.wdpro.commons.x time;

    @Inject
    com.disney.wdpro.wayfindingui.manager.c wayfindingUIManager;

    public interface a extends com.disney.wdpro.wayfindingui.ui.activities.b {
        void r(Facility facility);

        void t(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean m0(View view, MotionEvent motionEvent) {
        return this.mDetector.onTouchEvent(motionEvent);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.adapters.b.c
    public void N(Facility facility, int i) {
        this.suggestionsListener.r(facility);
        this.facilityUIManager.g(this.searchId, facility.getId(), facility.getName(), i);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.adapters.b.c
    public boolean W() {
        a aVar = this.suggestionsListener;
        return (aVar == null || !aVar.isOnProperty() || this.suggestionsListener.p0()) ? false : true;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void j0(com.disney.wdpro.wayfindingui.manager.c.C0003c c0003c, boolean z) {
        k0(c0003c, z, false);
    }

    public void k0(com.disney.wdpro.wayfindingui.manager.c.C0003c c0003c, boolean z, boolean z2) {
        d0 d0Var;
        this.searchId = c0003c.c();
        if (this.suggestionAdapter == null) {
            d0Var = this;
            d0Var.suggestionAdapter = new com.disney.wdpro.wayfindingui.ui.adapters.b(getContext(), d0Var, this.time, this.facilityStatusRule, this.facilityLocationRule, this.facilityTypeContainer, this.glueTextUtil);
        } else {
            d0Var = this;
        }
        d0Var.suggestionAdapter.g0(c0003c, z, z2);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.adapters.b.c
    public void l(String str, int i) {
        this.wayfindingUIManager.a(str, i);
    }

    public void l0(boolean z) {
        d0 d0Var;
        if (this.suggestionAdapter == null) {
            d0Var = this;
            d0Var.suggestionAdapter = new com.disney.wdpro.wayfindingui.ui.adapters.b(getContext(), d0Var, this.time, this.facilityStatusRule, this.facilityLocationRule, this.facilityTypeContainer, this.glueTextUtil);
        } else {
            d0Var = this;
        }
        d0Var.suggestionAdapter.h0(z);
    }

    @Subscribe
    public void o0(com.disney.wdpro.wayfindingui.manager.c.g gVar) {
        if (gVar.b()) {
            Facility facility = (Facility) gVar.a().getFirst();
            int iIntValue = ((Integer) gVar.a().getSecond()).intValue();
            if (facility != null) {
                this.suggestionsListener.r(facility);
                this.facilityUIManager.g(this.searchId, facility.getId(), facility.getName(), iIntValue);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.suggestionsListener = (a) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.getClass().toString() + " must implement OnSuggestionsListener");
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(r90.h.fragment_suggestions, viewGroup, false);
        this.suggestionAdapter = new com.disney.wdpro.wayfindingui.ui.adapters.b(getContext(), this, this.time, this.facilityStatusRule, this.facilityLocationRule, this.facilityTypeContainer, this.glueTextUtil);
        this.mDetector = new GestureDetector(getContext(), this);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(r90.f.suggestions_recycler);
        recyclerViewFindViewById.setHasFixedSize(true);
        recyclerViewFindViewById.addItemDecoration(new com.disney.wdpro.support.widget.i(requireActivity()));
        recyclerViewFindViewById.setAdapter(this.suggestionAdapter);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(requireActivity()));
        recyclerViewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.c0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.m0(view, motionEvent);
            }
        });
        return viewInflate;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.suggestionsListener = null;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (f2 > BitmapDescriptorFactory.HUE_RED) {
            this.suggestionsListener.t(false);
        } else if (f2 < BitmapDescriptorFactory.HUE_RED) {
            this.suggestionsListener.t(true);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public void p0(boolean z) {
        d0 d0Var;
        if (this.suggestionAdapter == null) {
            d0Var = this;
            d0Var.suggestionAdapter = new com.disney.wdpro.wayfindingui.ui.adapters.b(getContext(), d0Var, this.time, this.facilityStatusRule, this.facilityLocationRule, this.facilityTypeContainer, this.glueTextUtil);
        } else {
            d0Var = this;
        }
        d0Var.suggestionAdapter.n0(z);
    }
}
