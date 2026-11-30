package com.disney.wdpro.shdr_binding_lib.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.shdr_binding_lib.action.ScanJsonBean;
import com.disney.wdpro.shdr_binding_lib.di.BindingUIComponentProvider;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.R;
import com.google.gson.Gson;
import com.mobile.auth.gatewayauth.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\"\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/activities/ScanActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "fragment", "Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "onBackPressed", "finish", "Companion", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScanActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ScanFragment fragment = new ScanFragment();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tJ1\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/activities/ScanActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "jsonString", "", "entryPoint", ScanFragment.KEY_FEATURE, "countOfScan", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Landroid/content/Intent;", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String jsonString) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            ScanJsonBean scanJsonBean = (ScanJsonBean) new Gson().fromJson(jsonString, ScanJsonBean.class);
            String entryPoint = scanJsonBean.getEntryPoint();
            if (entryPoint == null) {
                entryPoint = "";
            }
            Integer maxCountOfScan = scanJsonBean.getMaxCountOfScan();
            Integer numValueOf = Integer.valueOf(maxCountOfScan != null ? maxCountOfScan.intValue() : 0);
            String feature = scanJsonBean.getFeature();
            return createIntent(context, entryPoint, numValueOf, feature != null ? feature : "");
        }

        public final Intent createIntent(Context context, String entryPoint, Integer countOfScan, String feature) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ScanActivity.class);
            if (entryPoint == null) {
                entryPoint = "";
            }
            Intent intentPutExtra = intent.putExtra("entryPoint", entryPoint).putExtra(ScanFragment.KEY_MAX_COUNT_OF_SCAN, countOfScan != null ? countOfScan.intValue() : 0);
            if (feature == null) {
                feature = "";
            }
            Intent intentPutExtra2 = intentPutExtra.putExtra(ScanFragment.KEY_FEATURE, feature);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
            return intentPutExtra2;
        }

        public final Intent createIntent(Context context, String entryPoint, String feature) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ScanActivity.class);
            if (entryPoint == null) {
                entryPoint = "";
            }
            Intent intentPutExtra = intent.putExtra("entryPoint", entryPoint);
            if (feature == null) {
                feature = "";
            }
            Intent intentPutExtra2 = intentPutExtra.putExtra(ScanFragment.KEY_FEATURE, feature);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
            return intentPutExtra2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.slide_out_to_right);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.fragment.onActivityResult(requestCode, resultCode, data);
    }

    public void onBackPressed() {
        this.fragment.setBackResultWithErrorClickBack();
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getApplication() instanceof BindingUIComponentProvider)) {
            throw new IllegalStateException("Application does not implement BindingUIComponentProvider: " + getApplication().getClass());
        }
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.di.BindingUIComponentProvider");
        ((BindingUIComponentProvider) application).getBindingUIComponent().inject(this);
        setContentView(com.disney.wdpro.shdr_binding_lib.R.layout.activity_scan);
        this.navigator.to(this.fragment).noPush().navigate();
    }
}
