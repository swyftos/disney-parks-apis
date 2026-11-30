package com.disney.wdpro.facilityui.maps;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.s0;
import androidx.lifecycle.u;
import com.disney.wdpro.facilityui.fragments.y0;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.jvm.functions.Function1;
import ls.f2;
import ls.j2;
import ls.n2;
import q80.a0;
import q80.z;
import s70.e0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class p extends com.disney.wdpro.commons.f implements q80.l, wo.b, q80.s {
    private g.b<String[]> _locationPermissionLauncher;
    private g.b<IntentSenderRequest> _locationServiceLauncher;

    @Inject
    y0 facilityConfig;

    @Inject
    @Named("launcherRegistration")
    protected n70.g launcherRegistration;
    private TextView locateMeButton;

    @Inject
    com.disney.wdpro.commons.monitor.l locationMonitor;

    @Inject
    @Named("locationSettingsDefault")
    q80.m locationSettings;
    private r mapConfiguration;
    private q80.r permissionsDialogInfo = null;

    @Inject
    public a0 permissionsUtil;

    private void hasLocation() {
        this.permissionsUtil.m();
        locateMeButtonDisplay(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$getLocationPermissionLauncher$0(Map map) {
        z.l(this, z.x(map), z.y(map), this.permissionsDialogInfo, this.analyticsHelper, this);
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(View view) {
        if (getLifecycle().b().isAtLeast(u.b.STARTED) && requestLocationPermission()) {
            getMapProvider().centerOnUserLocation();
        }
    }

    private boolean requestLocationPermission() {
        return !this.locationSettings.m(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLocateMeButtonMargin(int i) {
        TextView textView = this.locateMeButton;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = i;
                this.locateMeButton.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // wo.h
    public Context asContext() {
        return requireContext();
    }

    public void denied(wo.f fVar) {
        locateMeButtonDisplay(false);
    }

    public void deniedPermanently(wo.f fVar) {
        locateMeButtonDisplay(false);
    }

    protected TextView getLocateMeButton() {
        return this.locateMeButton;
    }

    @Override // wo.b
    public g.b<String[]> getLocationPermissionLauncher() {
        if (this._locationPermissionLauncher == null) {
            this._locationPermissionLauncher = this.launcherRegistration.l(this, this, requireActivity().getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.facilityui.maps.o
                public final Object invoke(Object obj) {
                    return this.a.lambda$getLocationPermissionLauncher$0((Map) obj);
                }
            });
        }
        return this._locationPermissionLauncher;
    }

    public g.b<IntentSenderRequest> getLocationServiceLauncher() {
        if (this._locationServiceLauncher == null) {
            this._locationServiceLauncher = this.launcherRegistration.n(this, this, requireActivity().getActivityResultRegistry(), (Function1) null);
        }
        return this._locationServiceLauncher;
    }

    protected abstract wt.b getMapProvider();

    public void granted(wo.f fVar) {
        hasLocation();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void locateMeButtonDisplay(boolean z) {
        if (z) {
            boolean zC = wo.g.c(requireContext(), wo.f.LOCATION);
            boolean zD = this.locationMonitor.d(this.mapConfiguration.m());
            if (zC && !zD) {
                this.locateMeButton.setVisibility(8);
                return;
            }
            int i = !zC ? f2.grey : f2.disney_blue;
            this.locateMeButton.setVisibility(0);
            this.locateMeButton.setTextColor(androidx.core.content.a.getColor(requireActivity(), i));
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mapConfiguration = ((ls.b) requireActivity().getApplication()).k().g();
        getLocationServiceLauncher();
        getLocationPermissionLauncher();
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        locateMeButtonDisplay(false);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.locateMeButton = (TextView) view.findViewById(j2.imv_locate_me);
        if (getContext() != null) {
            this.locateMeButton.setContentDescription(bp.m.a(getContext().getString(n2.finder_locate_me_button_content_description)));
        }
        this.locateMeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.maps.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.lambda$onViewCreated$1(view2);
            }
        });
        this.permissionsDialogInfo = this.facilityConfig.i(requireActivity());
        e0.Companion.a(requireActivity()).E().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.maps.n
            public final void onChanged(Object obj) {
                this.a.updateLocateMeButtonMargin(((Integer) obj).intValue());
            }
        });
    }

    public void recenterToGuestLocation() {
        getMapProvider().centerOnUserLocation();
    }
}
