package com.disney.wdpro.sag;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.sag.bag.MyBagFragment;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseActivity;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.purchases.PastPurchasesFragment;
import com.disney.wdpro.sag.store_list_uplift.presentation.StoreListUpliftFragment;
import com.disney.wdpro.sag.stores.ScanAndGoStoreListFragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/ScanAndGoActivity;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseActivity;", "<init>", "()V", "scanAndGoCrashHelper", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "getScanAndGoCrashHelper", "()Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "setScanAndGoCrashHelper", "(Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "isStoreListUpliftEnabled", "", "onBackPressed", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoActivity.kt\ncom/disney/wdpro/sag/ScanAndGoActivity\n+ 2 IntentExt.kt\ncom/disney/wdpro/fnb/commons/util/IntentExtKt\n*L\n1#1,156:1\n10#2,4:157\n10#2,4:161\n*S KotlinDebug\n*F\n+ 1 ScanAndGoActivity.kt\ncom/disney/wdpro/sag/ScanAndGoActivity\n*L\n38#1:157,4\n41#1:161,4\n*E\n"})
public final class ScanAndGoActivity extends ScanAndGoBaseActivity {
    public static final int BACK_TO_MY_PURCHASES = 300;

    @NotNull
    private static final String DISPLAY_CART = "DISPLAY_CART";

    @NotNull
    private static final String DISPLAY_PURCHASE_HISTORY = "DISPLAY_PURCHASE_HISTORY";

    @NotNull
    private static final String FACILITY_ID = "FACILITY_ID";

    @NotNull
    private static final String IS_COMING_FROM_PRICE_CHECK = "PRICE_CHECK_ENTRY_POINT";

    @NotNull
    private static final String IS_QR_CODE = "IS_QR_CODE";

    @NotNull
    private static final String SHOW_STORE_LIST_UPLIFT = "SHOW_STORE_LIST_UPLIFT";

    @NotNull
    private static final String SKUS = "SKUS";

    @NotNull
    private static final String STACK_TITLE_KEY = "STACK_TITLE";

    @NotNull
    private static final String STORE_SETTINGS = "STORE_SETTINGS";

    @NotNull
    private static final String URI = "URI";

    @Inject
    public ScanAndGoCrashHelper scanAndGoCrashHelper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J}\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00162\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/sag/ScanAndGoActivity$Companion;", "", "<init>", "()V", "STACK_TITLE_KEY", "", ScanAndGoActivity.DISPLAY_CART, ScanAndGoActivity.DISPLAY_PURCHASE_HISTORY, ScanAndGoActivity.SHOW_STORE_LIST_UPLIFT, ScanAndGoActivity.FACILITY_ID, ScanAndGoActivity.URI, ScanAndGoActivity.IS_QR_CODE, ScanAndGoActivity.SKUS, ScanAndGoActivity.STORE_SETTINGS, "IS_COMING_FROM_PRICE_CHECK", "BACK_TO_MY_PURCHASES", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "displayCart", "", "displayPurchaseHistory", "showStoreListUplift", "facilityId", "uri", "Landroid/net/Uri;", "isQRcode", "externalSkus", "", "storeSettings", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "isComingFromPriceCheck", "(Landroid/content/Context;ZZZLjava/lang/String;Landroid/net/Uri;ZLjava/util/List;Lcom/disney/wdpro/sag/data/service/model/StoreSettings;Ljava/lang/Boolean;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IntentNavigationEntry createNavigationEntry$default(Companion companion, Context context, boolean z, boolean z2, boolean z3, String str, Uri uri, boolean z4, List list, StoreSettings storeSettings, Boolean bool, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            if ((i & 8) != 0) {
                z3 = false;
            }
            if ((i & 16) != 0) {
                str = null;
            }
            if ((i & 32) != 0) {
                uri = null;
            }
            if ((i & 64) != 0) {
                z4 = false;
            }
            if ((i & 128) != 0) {
                list = null;
            }
            if ((i & 256) != 0) {
                storeSettings = null;
            }
            if ((i & 512) != 0) {
                bool = Boolean.FALSE;
            }
            return companion.createNavigationEntry(context, z, z2, z3, str, uri, z4, list, storeSettings, bool);
        }

        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, boolean displayCart, boolean displayPurchaseHistory, boolean showStoreListUplift, @Nullable String facilityId, @Nullable Uri uri, boolean isQRcode, @Nullable List<String> externalSkus, @Nullable StoreSettings storeSettings, @Nullable Boolean isComingFromPriceCheck) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ScanAndGoActivity.class);
            intent.putExtra(ScanAndGoActivity.STACK_TITLE_KEY, context.getString(R.string.scanngo_store_selection_screen_title));
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.putExtra(ScanAndGoActivity.DISPLAY_CART, displayCart);
            intent.putExtra(ScanAndGoActivity.DISPLAY_PURCHASE_HISTORY, displayPurchaseHistory);
            intent.putExtra(ScanAndGoActivity.SHOW_STORE_LIST_UPLIFT, showStoreListUplift);
            intent.putExtra(ScanAndGoActivity.FACILITY_ID, facilityId);
            intent.putExtra(ScanAndGoActivity.URI, uri);
            intent.putExtra(ScanAndGoActivity.IS_QR_CODE, isQRcode);
            intent.putExtra(ScanAndGoActivity.IS_COMING_FROM_PRICE_CHECK, isComingFromPriceCheck);
            if (externalSkus != null) {
                intent.putStringArrayListExtra(ScanAndGoActivity.SKUS, new ArrayList<>(externalSkus));
            }
            if (storeSettings != null) {
                intent.putExtra(ScanAndGoActivity.STORE_SETTINGS, storeSettings);
            }
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isStoreListUpliftEnabled() {
        return getFeatureToggles().isStoreListUpliftEnabled() || getIntent().getBooleanExtra(SHOW_STORE_LIST_UPLIFT, false);
    }

    @NotNull
    public final ScanAndGoCrashHelper getScanAndGoCrashHelper() {
        ScanAndGoCrashHelper scanAndGoCrashHelper = this.scanAndGoCrashHelper;
        if (scanAndGoCrashHelper != null) {
            return scanAndGoCrashHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanAndGoCrashHelper");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseActivity
    public void onBackPressed() {
        OnBackButtonPressedListener topFragment = ViewExtensionsKt.getTopFragment(this);
        if (topFragment instanceof OnBackButtonPressedListener) {
            topFragment.onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        Parcelable parcelable2;
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            boolean booleanExtra = getIntent().getBooleanExtra(DISPLAY_CART, false);
            boolean booleanExtra2 = getIntent().getBooleanExtra(DISPLAY_PURCHASE_HISTORY, false);
            String stringExtra = getIntent().getStringExtra(FACILITY_ID);
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                parcelable = (Parcelable) intent.getParcelableExtra(URI, Uri.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra(URI);
                if (!(parcelableExtra instanceof Uri)) {
                    parcelableExtra = null;
                }
                parcelable = (Uri) parcelableExtra;
            }
            Uri uri = (Uri) parcelable;
            boolean booleanExtra3 = getIntent().getBooleanExtra(IS_QR_CODE, false);
            ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(SKUS);
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            if (i >= 33) {
                parcelable2 = (Parcelable) intent2.getParcelableExtra(STORE_SETTINGS, StoreSettings.class);
            } else {
                Parcelable parcelableExtra2 = intent2.getParcelableExtra(STORE_SETTINGS);
                parcelable2 = (StoreSettings) (parcelableExtra2 instanceof StoreSettings ? parcelableExtra2 : null);
            }
            StoreSettings storeSettings = (StoreSettings) parcelable2;
            boolean booleanExtra4 = getIntent().getBooleanExtra(IS_COMING_FROM_PRICE_CHECK, false);
            if (booleanExtra2) {
                navigate(PastPurchasesFragment.INSTANCE.createNavigationEntry(false), true);
                return;
            }
            if (!booleanExtra) {
                if (isStoreListUpliftEnabled()) {
                    ((com.disney.wdpro.commons.d) this).navigator.o(StoreListUpliftFragment.INSTANCE.createNavigationEntry());
                    return;
                } else {
                    ((com.disney.wdpro.commons.d) this).navigator.o(ScanAndGoStoreListFragment.INSTANCE.createNavigationEntry());
                    return;
                }
            }
            if (stringExtra != null && stringExtra.length() != 0) {
                ((com.disney.wdpro.commons.d) this).navigator.o(MyBagFragment.Companion.createNavigationEntry$default(MyBagFragment.INSTANCE, false, stringExtra, false, booleanExtra3, stringArrayListExtra, storeSettings, booleanExtra4, false, 133, null));
            } else {
                getScanAndGoCrashHelper().recordBrokenDeepLinkError(uri);
                finish();
            }
        }
    }

    public final void setScanAndGoCrashHelper(@NotNull ScanAndGoCrashHelper scanAndGoCrashHelper) {
        Intrinsics.checkNotNullParameter(scanAndGoCrashHelper, "<set-?>");
        this.scanAndGoCrashHelper = scanAndGoCrashHelper;
    }
}
