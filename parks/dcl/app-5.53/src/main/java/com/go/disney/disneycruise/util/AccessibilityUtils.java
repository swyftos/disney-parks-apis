package com.go.disney.disneycruise.util;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AccessibilityUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/util/AccessibilityUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "textToAnnounce", "", "sendAnnouncementEvent", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/view/View;", "view", "", "delayMillis", "", "importantForAccessibility", "setAccessibilityFocus", "(Landroid/view/View;JZ)V", "(Landroid/view/View;Z)V", "Ljava/math/BigDecimal;", "monetaryValue", "getAccessibilityCompatibleCurrencyText", "(Ljava/math/BigDecimal;)Ljava/lang/String;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AccessibilityUtils {
    public static final AccessibilityUtils INSTANCE = new AccessibilityUtils();

    private AccessibilityUtils() {
    }

    public final void sendAnnouncementEvent(Context context, String textToAnnounce) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textToAnnounce, "textToAnnounce");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(accessibilityEventObtain.getClass().getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            accessibilityEventObtain.getText().add(textToAnnounce);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public static /* synthetic */ void setAccessibilityFocus$default(AccessibilityUtils accessibilityUtils, View view, long j, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        accessibilityUtils.setAccessibilityFocus(view, j, z);
    }

    public final void setAccessibilityFocus(final View view, long delayMillis, final boolean importantForAccessibility) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.util.AccessibilityUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityUtils.setAccessibilityFocus$lambda$1(view, importantForAccessibility);
            }
        }, delayMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAccessibilityFocus$lambda$1(View view, boolean z) {
        INSTANCE.setAccessibilityFocus(view, z);
    }

    public final void setAccessibilityFocus(View view, boolean importantForAccessibility) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.performAccessibilityAction(64, null);
        if (importantForAccessibility) {
            view.setImportantForAccessibility(1);
        }
    }

    public final String getAccessibilityCompatibleCurrencyText(BigDecimal monetaryValue) {
        Intrinsics.checkNotNullParameter(monetaryValue, "monetaryValue");
        if (monetaryValue.signum() < 0) {
            String str = CurrencyFormat.format(monetaryValue);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return "minus " + StringsKt.replace$default(str, "-", "", false, 4, (Object) null);
        }
        String str2 = CurrencyFormat.format(monetaryValue);
        Intrinsics.checkNotNull(str2);
        return str2;
    }
}
