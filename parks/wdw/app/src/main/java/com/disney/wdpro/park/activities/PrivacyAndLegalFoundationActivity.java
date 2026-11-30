package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.park.fragments.h2;
import com.disney.wdpro.park.model.About;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/park/activities/PrivacyAndLegalFoundationActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/park/fragments/h2$b;", "<init>", "()V", "Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item;", "privacyAndLegalItem", "", "h1", "(Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "K0", "onDestroy", "Lcom/disney/wdpro/park/onetrust/e;", "oneTrustManager", "Lcom/disney/wdpro/park/onetrust/e;", "g1", "()Lcom/disney/wdpro/park/onetrust/e;", "setOneTrustManager", "(Lcom/disney/wdpro/park/onetrust/e;)V", "Lcom/disney/wdpro/park/tutorial/e;", "genericMapPrivacyPermissionHandler", "Lcom/disney/wdpro/park/tutorial/e;", "getGenericMapPrivacyPermissionHandler", "()Lcom/disney/wdpro/park/tutorial/e;", "setGenericMapPrivacyPermissionHandler", "(Lcom/disney/wdpro/park/tutorial/e;)V", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "f1", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "googleMapIntentNavigationEntry", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrivacyAndLegalFoundationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyAndLegalFoundationActivity.kt\ncom/disney/wdpro/park/activities/PrivacyAndLegalFoundationActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,93:1\n29#2:94\n*S KotlinDebug\n*F\n+ 1 PrivacyAndLegalFoundationActivity.kt\ncom/disney/wdpro/park/activities/PrivacyAndLegalFoundationActivity\n*L\n53#1:94\n*E\n"})
public final class PrivacyAndLegalFoundationActivity extends com.disney.wdpro.support.activities.f implements h2.b {

    @NotNull
    private static final String MAP_SETTINGS_ID = "maps_settings";

    @NotNull
    private static final String MY_PERSONAL_INFORMATION_ID = "do_not_sell_info";

    @NotNull
    private static final String QUERY_PARAMETER_ID = "id";

    @Inject
    public com.disney.wdpro.park.tutorial.e genericMapPrivacyPermissionHandler;

    @Inject
    public com.disney.wdpro.park.onetrust.e oneTrustManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.activities.PrivacyAndLegalFoundationActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/activities/PrivacyAndLegalFoundationActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "MY_PERSONAL_INFORMATION_ID", "Ljava/lang/String;", "MAP_SETTINGS_ID", "QUERY_PARAMETER_ID", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) PrivacyAndLegalFoundationActivity.class);
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final IntentNavigationEntry f1() {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MapPermissionActivity.INSTANCE.a(this)).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final void h1(About.PrivacyAndLegal.Item privacyAndLegalItem) {
        About.PrivacyAndLegal.Item.Analytics analytics = privacyAndLegalItem.getAnalytics();
        String action = analytics != null ? analytics.getAction() : null;
        if (action == null || action.length() == 0) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).analyticsHelper.b(action, privacyAndLegalItem.getAnalytics().getData());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.park.fragments.h2.b
    public void K0(@NotNull About.PrivacyAndLegal.Item privacyAndLegalItem) {
        Intrinsics.checkNotNullParameter(privacyAndLegalItem, "privacyAndLegalItem");
        if (Intrinsics.areEqual(privacyAndLegalItem.getId(), MY_PERSONAL_INFORMATION_ID) && g1().d()) {
            g1().f(this);
        } else if (Intrinsics.areEqual(privacyAndLegalItem.getId(), MAP_SETTINGS_ID)) {
            ((com.disney.wdpro.commons.d) this).navigator.o(f1());
        } else {
            String url = privacyAndLegalItem.getUrl();
            Intent intent = new Intent("android.intent.action.VIEW", url != null ? Uri.parse(url) : null);
            if (intent.resolveActivity(getPackageManager()) != null) {
                ((com.disney.wdpro.commons.d) this).navigator.w(intent).navigate();
            }
        }
        h1(privacyAndLegalItem);
    }

    @NotNull
    public final com.disney.wdpro.park.onetrust.e g1() {
        com.disney.wdpro.park.onetrust.e eVar = this.oneTrustManager;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneTrustManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Uri data;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (Intrinsics.areEqual((intent == null || (data = intent.getData()) == null) ? null : data.getQueryParameter(QUERY_PARAMETER_ID), MAP_SETTINGS_ID)) {
            ((com.disney.wdpro.commons.d) this).navigator.o(f1());
            finish();
        } else {
            if (savedInstanceState == null) {
                ((com.disney.wdpro.commons.d) this).navigator.v(h2.INSTANCE.a()).m().navigate();
            }
            g1().c(this, "C0004");
        }
    }

    protected void onDestroy() {
        g1().g(this);
        super/*androidx.appcompat.app.d*/.onDestroy();
    }
}
