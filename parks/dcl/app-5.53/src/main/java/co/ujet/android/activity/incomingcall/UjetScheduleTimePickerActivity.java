package co.ujet.android.activity.incomingcall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.activity.BackEventCompat;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/activity/incomingcall/UjetScheduleTimePickerActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetScheduleTimePickerActivity extends UjetBaseActivity implements FragmentManager.OnBackStackChangedListener {
    public static final /* synthetic */ int g = 0;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/activity/incomingcall/UjetScheduleTimePickerActivity$Companion;", "", "", "ARGS_DEFLECTION_TYPE", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static void a(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) UjetScheduleTimePickerActivity.class);
            intent.putExtra("schedule_call_deflection_type", str);
            intent.addFlags(268435456);
            intent.addFlags(131072);
            context.startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void finish() {
        ActivityHelper.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
        if (WebViewUtil.b(getApplicationContext())) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(getApplicationContext());
        }
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super.onBackStackChangeCancelled();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super.onBackStackChangeCommitted(fragment, z);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(BackEventCompat backEventCompat) {
        super.onBackStackChangeProgressed(backEventCompat);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super.onBackStackChangeStarted(fragment, z);
    }

    public final void onBackStackChanged() {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(getSupportFragmentManager().getBackStackEntryCount() > 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        setContentView(R.layout.ujet_activity_main);
        Toolbar toolbarFindViewById = findViewById(R.id.toolbar);
        toolbarFindViewById.setBackgroundColor(i2().getColorPrimary());
        setSupportActionBar(toolbarFindViewById);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            String string = getString(R.string.ujet_common_support);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_support)");
            String upperCase = string.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            supportActionBar.setTitle(upperCase);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        getWindow().setStatusBarColor(i2().getColorPrimary());
        if (getSupportFragmentManager().findFragmentByTag("ScheduleTimePickerFragment") == null) {
            Intent intent = getIntent();
            String string2 = null;
            if (intent != null && (extras = intent.getExtras()) != null) {
                string2 = extras.getString("schedule_call_deflection_type", null);
            }
            int i = ScheduleTimePickerFragment.m;
            Bundle bundle2 = new Bundle();
            bundle2.putString("schedule_call_deflection_type", string2);
            ScheduleTimePickerFragment scheduleTimePickerFragment = new ScheduleTimePickerFragment();
            scheduleTimePickerFragment.setArguments(bundle2);
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, scheduleTimePickerFragment, "ScheduleTimePickerFragment").setTransition(4097).commit();
        }
        getSupportFragmentManager().addOnBackStackChangedListener(this);
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onDestroy() {
        getSupportFragmentManager().removeOnBackStackChangedListener(this);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "item");
        if (menuItem.getItemId() != R.id.ujet_menu_item_exit && menuItem.getItemId() != 16908332) {
            return super/*android.app.Activity*/.onOptionsItemSelected(menuItem);
        }
        ActivityHelper.a(this);
        return true;
    }
}
