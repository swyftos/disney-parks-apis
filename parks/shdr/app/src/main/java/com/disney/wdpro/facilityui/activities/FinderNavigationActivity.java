package com.disney.wdpro.facilityui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.fragments.navigation.NavigationMapFragment;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\r\u001a\u00020\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderNavigationActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "navigationMapFragment", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationMapFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "newNavigationMapFragment", "onBackPressed", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class FinderNavigationActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String FINDER_NAVIGATION_PARAM = "finder_navigation_param";
    private FinderItem finderItem;
    private NavigationMapFragment navigationMapFragment;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderNavigationActivity$Companion;", "", "<init>", "()V", "FINDER_NAVIGATION_PARAM", "", "getFINDER_NAVIGATION_PARAM", "()Ljava/lang/String;", "setFINDER_NAVIGATION_PARAM", "(Ljava/lang/String;)V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, FinderItem finderItem) {
            Intent intent = new Intent(context, (Class<?>) FinderNavigationActivity.class);
            intent.putExtra(getFINDER_NAVIGATION_PARAM(), finderItem);
            return intent;
        }

        public final String getFINDER_NAVIGATION_PARAM() {
            return FinderNavigationActivity.FINDER_NAVIGATION_PARAM;
        }

        public final void setFINDER_NAVIGATION_PARAM(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            FinderNavigationActivity.FINDER_NAVIGATION_PARAM = str;
        }
    }

    public static final Intent createIntent(Context context, FinderItem finderItem) {
        return INSTANCE.createIntent(context, finderItem);
    }

    private final NavigationMapFragment newNavigationMapFragment(FinderItem finderItem) {
        return NavigationMapFragment.INSTANCE.newInstance(finderItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        NavigationMapFragment navigationMapFragment = this.navigationMapFragment;
        if (navigationMapFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationMapFragment");
            navigationMapFragment = null;
        }
        if (navigationMapFragment.onBackPressed()) {
            return;
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) application).getFacilityUiComponent().inject(this);
        if (getIntent() != null) {
            FinderItem finderItem = (FinderItem) getIntent().getSerializableExtra(FINDER_NAVIGATION_PARAM);
            this.finderItem = finderItem;
            NavigationMapFragment navigationMapFragmentNewNavigationMapFragment = newNavigationMapFragment(finderItem);
            this.navigationMapFragment = navigationMapFragmentNewNavigationMapFragment;
            Navigator navigator = this.navigator;
            if (navigationMapFragmentNewNavigationMapFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigationMapFragment");
                navigationMapFragmentNewNavigationMapFragment = null;
            }
            navigator.to(navigationMapFragmentNewNavigationMapFragment).noPush().navigate();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super/*android.app.Activity*/.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
