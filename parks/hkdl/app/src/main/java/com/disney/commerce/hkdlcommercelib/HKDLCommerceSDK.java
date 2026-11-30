package com.disney.commerce.hkdlcommercelib;

import android.content.Context;
import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.features.collectable.CollectableActivity;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseActivity;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/HKDLCommerceSDK;", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCommerceSDK {
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/HKDLCommerceSDK$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "createCommerceIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", OnePlatformActivity.KEY_SUB_FEATURE, C4Constants.LogDomain.DEFAULT, "params", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createCommerceIntent(Context context, String subFeature, Map<String, String> params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OnePlatformActivity.class);
            if (subFeature != null) {
                if (Intrinsics.areEqual(subFeature, "mypurchase")) {
                    return new Intent(context, (Class<?>) MyPurchaseActivity.class);
                }
                if (Intrinsics.areEqual(subFeature, "collectible")) {
                    return new Intent(context, (Class<?>) CollectableActivity.class);
                }
                if (params != null) {
                    if (!params.isEmpty() && params.containsKey("type")) {
                        intent.putExtra(OnePlatformActivity.KEY_SUB_FEATURE, subFeature + ".type");
                        Intrinsics.checkNotNull(intent.putExtra(OnePlatformActivity.KEY_PARAMS_VALUE, params.get("type")));
                    } else if (params.isEmpty() || !params.containsKey(CommerceConstants.DEEPLINK_PARAM_POI)) {
                        Intrinsics.checkNotNull(intent.putExtra(OnePlatformActivity.KEY_SUB_FEATURE, subFeature));
                    } else {
                        intent.putExtra(OnePlatformActivity.KEY_SUB_FEATURE, subFeature + ".poi");
                        intent.putExtra(OnePlatformActivity.KEY_PARAMS_VALUE, params.get(CommerceConstants.DEEPLINK_PARAM_POI));
                        if (params.containsKey("fulfillmentLocation")) {
                            intent.putExtra("fulfillmentLocation", params.get("fulfillmentLocation"));
                        }
                    }
                    String str = params.get(CommerceConstants.DEEPLINK_PARAM_POI);
                    if (str != null) {
                        intent.putExtra(OnePlatformActivity.KEY_POI_DEEPLINK, str);
                    }
                }
            }
            return intent;
        }

        private Companion() {
        }
    }

    public HKDLCommerceSDK(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }
}
