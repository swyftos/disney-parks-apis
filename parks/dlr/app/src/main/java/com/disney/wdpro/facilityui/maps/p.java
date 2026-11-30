package com.disney.wdpro.facilityui.maps;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.s0;
import androidx.lifecycle.u;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.bottombar.e0;
import com.disney.wdpro.support.permissions.a0;
import com.disney.wdpro.support.permissions.z;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class p extends com.disney.wdpro.commons.f implements com.disney.wdpro.support.permissions.l, jm.b, com.disney.wdpro.support.permissions.s {
    private g.c<String[]> _locationPermissionLauncher;
    private g.c<IntentSenderRequest> _locationServiceLauncher;

    @Inject
    y0 facilityConfig;

    @Inject
    @Named("launcherRegistration")
    protected k70.g launcherRegistration;
    private TextView locateMeButton;

    @Inject
    com.disney.wdpro.commons.monitor.l locationMonitor;

    @Inject
    @Named("locationSettingsDefault")
    com.disney.wdpro.support.permissions.m locationSettings;
    private r mapConfiguration;
    private com.disney.wdpro.support.permissions.r permissionsDialogInfo = null;

    @Inject
    public a0 permissionsUtil;

    private void hasLocation() {
        this.permissionsUtil.m();
        locateMeButtonDisplay(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$getLocationPermissionLauncher$0(Map map) {
        z.m(this, z.y(map), z.z(map), this.permissionsDialogInfo, ((com.disney.wdpro.commons.f) this).analyticsHelper, this);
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

    public Context asContext() {
        return requireContext();
    }

    public void denied(jm.f fVar) {
        locateMeButtonDisplay(false);
    }

    public void deniedPermanently(jm.f fVar) {
        locateMeButtonDisplay(false);
    }

    protected TextView getLocateMeButton() {
        return this.locateMeButton;
    }

    public g.c<String[]> getLocationPermissionLauncher() {
        if (this._locationPermissionLauncher == null) {
            this._locationPermissionLauncher = this.launcherRegistration.l(this, this, requireActivity().getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.facilityui.maps.o
                public final Object invoke(Object obj) {
                    return this.a.lambda$getLocationPermissionLauncher$0((Map) obj);
                }
            });
        }
        return this._locationPermissionLauncher;
    }

    public g.c<IntentSenderRequest> getLocationServiceLauncher() {
        if (this._locationServiceLauncher == null) {
            this._locationServiceLauncher = this.launcherRegistration.n(this, this, requireActivity().getActivityResultRegistry(), (Function1) null);
        }
        return this._locationServiceLauncher;
    }

    protected abstract com.disney.wdpro.facilityui.maps.provider.b getMapProvider();

    public void granted(jm.f fVar) {
        hasLocation();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void locateMeButtonDisplay(boolean z) {
        if (z) {
            boolean zE = jm.g.e(requireContext(), jm.f.LOCATION);
            boolean zA = this.locationMonitor.a(this.mapConfiguration.getDestinationPropertyBounds());
            if (zE && !zA) {
                this.locateMeButton.setVisibility(8);
                return;
            }
            int i = !zE ? f2.grey : f2.disney_blue;
            this.locateMeButton.setVisibility(0);
            this.locateMeButton.setTextColor(androidx.core.content.a.getColor(requireActivity(), i));
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mapConfiguration = ((com.disney.wdpro.facilityui.b) requireActivity().getApplication()).m().c();
        getLocationServiceLauncher();
        getLocationPermissionLauncher();
    }

    public void onResume() {
        super.onResume();
        locateMeButtonDisplay(false);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.locateMeButton = (TextView) view.findViewById(j2.imv_locate_me);
        if (getContext() != null) {
            this.locateMeButton.setContentDescription(com.disney.wdpro.commons.utils.m.a(getContext().getString(n2.finder_locate_me_button_content_description)));
        }
        this.locateMeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.maps.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.lambda$onViewCreated$1(view2);
            }
        });
        this.permissionsDialogInfo = this.facilityConfig.getPermissionsDialogs(requireActivity());
        e0.Companion.a(requireActivity()).r().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.maps.n
            public final void onChanged(Object obj) {
                this.a.updateLocateMeButtonMargin(((Integer) obj).intValue());
            }
        });
    }

    public void recenterToGuestLocation() {
        getMapProvider().centerOnUserLocation();
    }
}
