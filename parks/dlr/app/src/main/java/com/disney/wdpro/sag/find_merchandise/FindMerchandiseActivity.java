package com.disney.wdpro.sag.find_merchandise;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.fnb.commons.hybrid.presentation.e;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseActivity;
import com.disney.wdpro.sag.data.configuration.FindMerchandiseConfiguration;
import com.disney.wdpro.sag.databinding.FindMerchActivityLayoutBinding;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.find_merchandise.presentation.FindMerchandiseFragment;
import com.disney.wdpro.sag.find_merchandise.presentation.FindMerchandiseParameters;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/FindMerchandiseActivity;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseActivity;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/e$b;", "<init>", "()V", "", "navigateToFindMerchFragment", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackNavigation", "onDismissPressed", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/disney/wdpro/sag/databinding/FindMerchActivityLayoutBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/FindMerchActivityLayoutBinding;", "Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;", "findMerchandiseConfiguration", "Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;", "getFindMerchandiseConfiguration", "()Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;", "setFindMerchandiseConfiguration", "(Lcom/disney/wdpro/sag/data/configuration/FindMerchandiseConfiguration;)V", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FindMerchandiseActivity extends ScanAndGoBaseActivity implements e.b {

    @NotNull
    private static final String QUERY = "QUERY";

    @NotNull
    private static final String SKU = "SKU";
    private FindMerchActivityLayoutBinding binding;

    @Inject
    public FindMerchandiseConfiguration findMerchandiseConfiguration;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/FindMerchandiseActivity$Companion;", "", "<init>", "()V", FindMerchandiseActivity.QUERY, "", FindMerchandiseActivity.SKU, "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", ScanAndGoDeepLinks.DEEP_LINK_SEARCH_QUERY_PARAM_KEY, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "createIntent", "Landroid/content/Intent;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent createIntent(Context context, String query, String sku) {
            Intent intent = new Intent(context, (Class<?>) FindMerchandiseActivity.class);
            intent.putExtra(FindMerchandiseActivity.QUERY, query);
            intent.putExtra(FindMerchandiseActivity.SKU, sku);
            intent.setFlags(536870912);
            return intent;
        }

        public static /* synthetic */ IntentNavigationEntry createNavigationEntry$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.createNavigationEntry(context, str, str2);
        }

        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String query, @Nullable String sku) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(createIntent(context, query, sku)).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToFindMerchFragment() {
        ((d) this).navigator.o(FindMerchandiseFragment.INSTANCE.createNavigationEntry(new FindMerchandiseParameters(getIntent().getStringExtra(QUERY), getIntent().getStringExtra(SKU))));
    }

    @NotNull
    public final FindMerchandiseConfiguration getFindMerchandiseConfiguration() {
        FindMerchandiseConfiguration findMerchandiseConfiguration = this.findMerchandiseConfiguration;
        if (findMerchandiseConfiguration != null) {
            return findMerchandiseConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("findMerchandiseConfiguration");
        return null;
    }

    public void onBackNavigation() {
        onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FindMerchActivityLayoutBinding findMerchActivityLayoutBindingInflate = FindMerchActivityLayoutBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(findMerchActivityLayoutBindingInflate, "inflate(...)");
        this.binding = findMerchActivityLayoutBindingInflate;
        if (findMerchActivityLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            findMerchActivityLayoutBindingInflate = null;
        }
        setContentView(findMerchActivityLayoutBindingInflate.getRoot());
        navigateToFindMerchFragment();
    }

    public void onDismissPressed() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        setIntent(intent);
        navigateToFindMerchFragment();
    }

    public final void setFindMerchandiseConfiguration(@NotNull FindMerchandiseConfiguration findMerchandiseConfiguration) {
        Intrinsics.checkNotNullParameter(findMerchandiseConfiguration, "<set-?>");
        this.findMerchandiseConfiguration = findMerchandiseConfiguration;
    }
}
