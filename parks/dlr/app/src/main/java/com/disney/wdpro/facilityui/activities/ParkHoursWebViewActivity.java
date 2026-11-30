package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.facilityui.fragments.o3;
import com.disney.wdpro.facilityui.n2;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/ParkHoursWebViewActivity;", "Lcom/disney/wdpro/support/activities/k;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkHoursWebViewActivity extends com.disney.wdpro.support.activities.k {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String WEB_VIEW_TITLE_EXTRA = "webViewTitleExtra";

    @NotNull
    private static final String WEB_VIEW_URL_EXTRA = "webViewUrlExtra";

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.ParkHoursWebViewActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/ParkHoursWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "title", ImagesContract.URL, "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "WEB_VIEW_TITLE_EXTRA", "Ljava/lang/String;", "WEB_VIEW_URL_EXTRA", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context, @NotNull String title, @NotNull String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(url, ImagesContract.URL);
            Intent intent = new Intent(context, (Class<?>) ParkHoursWebViewActivity.class);
            intent.putExtra(ParkHoursWebViewActivity.WEB_VIEW_TITLE_EXTRA, title);
            intent.putExtra(ParkHoursWebViewActivity.WEB_VIEW_URL_EXTRA, url);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent a0(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return INSTANCE.a(context, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            Bundle extras = getIntent().getExtras();
            String string = extras != null ? extras.getString(WEB_VIEW_TITLE_EXTRA) : null;
            Bundle extras2 = getIntent().getExtras();
            String string2 = extras2 != null ? extras2.getString(WEB_VIEW_URL_EXTRA) : null;
            if (string != null) {
                com.disney.wdpro.commons.utils.l.a aVar = com.disney.wdpro.commons.utils.l.Companion;
                String string3 = getString(n2.accessibility_park_hours_web_view_title);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                setTitleAndContentDescription(string, aVar.b(string3, new Object[]{string}));
            }
            if (string2 != null) {
                ((com.disney.wdpro.commons.d) this).navigator.o(new FragmentNavigationEntry.b(o3.INSTANCE.a(string2)).m().k());
            }
        }
    }
}
