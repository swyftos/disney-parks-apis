package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDescriptionDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailFragment;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailTrackingParam;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.media_player_lib.banner.fragment.BannerDialogFragment;
import com.disney.wdpro.media_player_lib.banner.util.FullScreenUtils;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.support.activities.SecondLevelActivity;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.CallToAction;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FinderDetailsActivity extends SecondLevelActivity implements FacilityDescriptionDelegateAdapter.DescriptionWebClickListener, CTASection.CTAListener, FinderDetailNavigatorListener {
    public static final String FACILITY_ID = "facility_id";
    public static final String FACILITY_PARAM = "facility";
    private static final String FACILITY_TYPE = "type";
    public static final String IS_BEST_SELLERS_ENTER = "isBestSellersEnter";
    private static final String MOBILE_ORDER_PARAM = "mobile_order_flow";
    public static final String POI_FACILITY_ID = "poiFacilityId";
    public static final String TRACK_ENTRY_POINT = "entryPoint";
    public static final String TRACK_PREVIOUS_SCREEN_TYPE = "previousScreenType";
    private FinderDetailFragment finderDetailFragment;

    public interface OnBackPressedListener {
        boolean onBackPressed();
    }

    public static Intent createDummyTypeIntentForFacility(Context context, FinderItem finderItem, String str, String str2, String str3, boolean z) {
        Intent intent = new Intent(context, (Class<?>) FinderDetailsActivity.class);
        intent.putExtra("facility", finderItem);
        intent.putExtra("type", str);
        intent.putExtra(TRACK_PREVIOUS_SCREEN_TYPE, str2);
        intent.putExtra("entryPoint", str3);
        intent.putExtra(IS_BEST_SELLERS_ENTER, z);
        return intent;
    }

    public static Intent createFacilityDetailActivityIntent(Context context, String str, String str2, String str3, String str4) {
        Intent intent = new Intent(context, (Class<?>) FinderDetailsActivity.class);
        intent.putExtra("facility_id", str);
        intent.putExtra("type", str2);
        intent.putExtra(TRACK_PREVIOUS_SCREEN_TYPE, str3);
        intent.putExtra("entryPoint", str4);
        intent.putExtra(IS_BEST_SELLERS_ENTER, false);
        return intent;
    }

    public static Intent createPoiFacilityDetailActivityIntent(Context context, String str, String str2, String str3, String str4, String str5) {
        Intent intent = new Intent(context, (Class<?>) FinderDetailsActivity.class);
        intent.putExtra("facility_id", str);
        intent.putExtra("poiFacilityId", str2);
        intent.putExtra("type", str3);
        intent.putExtra(TRACK_PREVIOUS_SCREEN_TYPE, str4);
        intent.putExtra("entryPoint", str5);
        intent.putExtra(IS_BEST_SELLERS_ENTER, false);
        return intent;
    }

    private boolean isHorizontalScree() {
        return 2 == getResources().getConfiguration().orientation;
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener
    public void navigator(NavigationEntry navigationEntry) {
        this.navigator.navigateTo(navigationEntry);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        ShareUIUtils.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        LifecycleOwner lifecycleOwnerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(FinderDetailFragment.TAG);
        if (lifecycleOwnerFindFragmentByTag instanceof OnBackPressedListener) {
            if (((OnBackPressedListener) lifecycleOwnerFindFragmentByTag).onBackPressed()) {
                return;
            }
            super.onBackPressed();
        } else if (lifecycleOwnerFindFragmentByTag instanceof BannerDialogFragment) {
            if (isHorizontalScree()) {
                FullScreenUtils.INSTANCE.setScreenOrientation(this, 1);
            } else {
                ((BannerDialogFragment) lifecycleOwnerFindFragmentByTag).dismiss();
                this.finderDetailFragment.onHotBannerFragmentDismissCallback();
            }
        }
    }

    @Override // com.disney.wdpro.support.views.CTASection.CTAListener
    public void onCallToActionClicked(CallToAction callToAction) {
        if (callToAction != null) {
            try {
                if (callToAction.getNavigation() != null) {
                    this.navigator.navigateTo(callToAction.getNavigation());
                }
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        FinderItem finderItem = (FinderItem) getIntent().getSerializableExtra("facility");
        String stringExtra = getIntent().hasExtra("type") ? getIntent().getStringExtra("type") : "";
        String stringExtra2 = getIntent().hasExtra("facility_id") ? getIntent().getStringExtra("facility_id") : "";
        String stringExtra3 = getIntent().hasExtra("poiFacilityId") ? getIntent().getStringExtra("poiFacilityId") : "";
        String stringExtra4 = getIntent().getStringExtra(TRACK_PREVIOUS_SCREEN_TYPE);
        String stringExtra5 = getIntent().getStringExtra("entryPoint");
        boolean booleanExtra = getIntent().getBooleanExtra(MOBILE_ORDER_PARAM, false);
        boolean booleanExtra2 = getIntent().getBooleanExtra(IS_BEST_SELLERS_ENTER, false);
        if (finderItem == null && TextUtils.isEmpty(stringExtra2)) {
            IllegalStateException illegalStateException = new IllegalStateException("FinderDetailsActivity was called with no Facility and FacilityId!");
            NBSAppInstrumentation.activityCreateEndIns();
            throw illegalStateException;
        }
        if (bundle == null) {
            FinderDetailFragment finderDetailFragmentNewInstance = FinderDetailFragment.newInstance(stringExtra2, stringExtra3, finderItem, stringExtra, booleanExtra, new FinderDetailTrackingParam(booleanExtra2, stringExtra4, stringExtra5));
            this.finderDetailFragment = finderDetailFragmentNewInstance;
            this.navigator.to(finderDetailFragmentNewInstance).withTag(FinderDetailFragment.TAG).noPush().navigate();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityDescriptionDelegateAdapter.DescriptionWebClickListener
    public void onDescriptionClicked(NavigationEntry navigationEntry) {
        if (navigationEntry != null) {
            this.navigator.navigateTo(navigationEntry);
        }
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
