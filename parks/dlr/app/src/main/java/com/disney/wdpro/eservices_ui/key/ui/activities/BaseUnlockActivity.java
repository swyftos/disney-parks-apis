package com.disney.wdpro.eservices_ui.key.ui.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.nfc.NfcAdapter;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.deeplink.i0;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.eservices_ui.commons.domain.Room;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.key.jobs.ActivationService;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.facilityui.fragments.detail.n;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import java.util.List;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class BaseUnlockActivity extends f implements NavigationHandler, CTASection.c, View.OnClickListener, ResortKeyFragment.NavigationIconHandler {
    private static final int ALPHA_NOT_VISIBLE = 0;
    private static final int ALPHA_VISIBLE = 255;
    public static final String EXTRA_RESERVATION_NUMBER = "extra_reservation_number";
    public static final String EXTRA_RESORT_ITEM = "extra_resort_item";
    public static final String EXTRA_ROOMS_LIST = "extra_rooms_list";
    private static final int MINIMUM_DELAY = 1;
    private static final int NO_DELAY = 0;
    private boolean navigatingToOlci;
    private NfcAdapter nfcAdapter;

    public static Intent createIntentForDigitalKey(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) UnlockActivity.class);
        intent.putExtra("extra_reservation_number", str);
        intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void disableReaderMode() {
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            nfcAdapter.enableReaderMode(this, null, 143, null);
        }
    }

    private void hideToolBar() {
        getStackComponent().hideToolbarBackground();
        getStackComponent().getToolbar().getDividerView().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDismissIconAnimation$0(ValueAnimator valueAnimator) {
        SnowballHeader toolbar = getStackComponent().getToolbar();
        if (toolbar.getToolbar() == null || toolbar.getToolbar().getNavigationIcon() == null) {
            return;
        }
        toolbar.getToolbar().getNavigationIcon().setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    private void setDismissIconAnimation(int i, int i2, long j, long j2, final boolean z) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.setStartDelay(j2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.eservices_ui.key.ui.activities.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$setDismissIconAnimation$0(valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.eservices_ui.key.ui.activities.BaseUnlockActivity.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (z) {
                    return;
                }
                BaseUnlockActivity.this.getStackComponent().hideDismissNavigation();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseUnlockActivity.this.setDismissNavigationIconColor();
            }
        });
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDismissNavigationIconColor() {
        getStackComponent().showDismissNavigation();
        getStackComponent().getToolbar().setNavigationIconColor(getResources().getColor(R.color.dk_transparent_white));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        if (this.navigatingToOlci) {
            overridePendingTransition(h70.a.pull_up_from_bottom, h70.a.do_nothing);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment.NavigationIconHandler
    public void hideDismissButton(long j) {
        setDismissIconAnimation(ALPHA_VISIBLE, 0, j, 0L, false);
    }

    @Override // com.disney.wdpro.eservices_ui.key.ui.activities.NavigationHandler
    public void navigateToFacility(x xVar) {
        ((com.disney.wdpro.commons.d) this).navigator.v(n.F0(xVar)).p(n.TAG).o(R.id.fragment_container).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigateToMagicBandReminder() {
        ((com.disney.wdpro.commons.d) this).navigator.w(new Intent((Context) this, (Class<?>) MagicBandReminderActivity.class).putExtra("aligator_extra_activity_type", (Serializable) d.STACK)).withAnimations(new com.disney.wdpro.support.anim.d()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigateToMultiRoom(List<Room> list) {
        ((com.disney.wdpro.commons.d) this).navigator.w(new Intent((Context) this, (Class<?>) MultiRoomActivity.class).putExtra(EXTRA_ROOMS_LIST, (Serializable) list).putExtra("aligator_extra_activity_type", (Serializable) d.STACK)).withAnimations(new e()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.key.ui.activities.NavigationHandler
    public void navigateToOlciFlow() {
        ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(o0.c(o0.a(getApplicationContext(), new Uri.Builder().appendEncodedPath(i0.CHECK_IN.getLink()).appendQueryParameter(ActivationService.TRAVEL_PLAN_SEGMENT_ID, getIntent().getStringExtra("extra_reservation_number")).build().toString()))).m());
        this.navigatingToOlci = true;
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCallToActionClicked(j jVar) {
        FragmentNavigationEntry navigationEntry = jVar.getNavigationEntry();
        if (navigationEntry instanceof FragmentNavigationEntry) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new FragmentNavigationEntry.b(navigationEntry).o(R.id.fragment_container).k());
        } else if (navigationEntry instanceof DeepLinkNavigationEntry) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(o0.c(o0.a(this, ((Uri) ((DeepLinkNavigationEntry) navigationEntry).getTarget()).toString()))).m());
            finish();
        } else if ((navigationEntry instanceof IntentNavigationEntry) || (navigationEntry instanceof DialogFragmentNavigationEntry)) {
            ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ResortKeyFragment resortKeyFragmentO0 = getSupportFragmentManager().o0(ResortKeyFragment.class.getSimpleName());
        if (resortKeyFragmentO0 != null && (resortKeyFragmentO0 instanceof ResortKeyFragment)) {
            resortKeyFragmentO0.onDismissButtonPressed();
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_unlock);
        if (bundle == null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(ResortKeyFragment.newInstance()).m().o(R.id.fragment_container).navigate();
        }
        hideToolBar();
        this.nfcAdapter = NfcAdapter.getDefaultAdapter(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            nfcAdapter.disableForegroundDispatch(this);
        }
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        disableReaderMode();
    }

    @Override // com.disney.wdpro.eservices_ui.key.ui.activities.NavigationHandler
    public void openDialog(NavigationEntry navigationEntry) {
        ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
    }

    public boolean overlapToolbar() {
        return true;
    }

    @Override // com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment.NavigationIconHandler
    public void showDismissButton(long j, long j2) {
        setDismissIconAnimation(0, ALPHA_VISIBLE, j2, j, true);
    }

    @Override // com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment.NavigationIconHandler
    public void showDismissButtonWithoutDelay() {
        showDismissButton(1L, 0L);
    }

    public static Intent createIntentForDigitalKey(Context context, Uri uri) {
        Intent intent = new Intent(context, (Class<?>) UnlockActivity.class);
        intent.putExtra("extra_reservation_number", DeepLinkUriParserUtils.getReservationNumberFromUri(uri));
        intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
        return intent;
    }
}
