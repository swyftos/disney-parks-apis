package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.eservices_ui.commons.base.ViewModelFoundationActivity;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.di.SelfEncodeComponentProvider;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeActivity;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/base/SelfEncodeBaseActivity;", "Lcom/disney/wdpro/eservices_ui/commons/base/ViewModelFoundationActivity;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;", "", "injectThis", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SelfEncodeBaseActivity extends ViewModelFoundationActivity<SelfEncodeViewModel> {

    @NotNull
    private static final String COMES_FROM_DEEPLINK = "comes_from_deeplink";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String RESERVATION_PARAM = "reservation_id";

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/base/SelfEncodeBaseActivity$Companion;", "", "<init>", "()V", "RESERVATION_PARAM", "", "COMES_FROM_DEEPLINK", "createIntentForReservation", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "reservationNumber", "comesFromDeeplink", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/content/Intent;", "createIntentForSelfEncodeQr", "uri", "Landroid/net/Uri;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForReservation(@NotNull Context context, @Nullable String reservationNumber, @Nullable Boolean comesFromDeeplink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) SelfEncodeActivity.class);
            intent.putExtra("reservation_id", (reservationNumber == null || reservationNumber.length() == 0) ? null : (String) StringsKt.split$default(reservationNumber, new String[]{";"}, false, 0, 6, (Object) null).get(0));
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.putExtra("comes_from_deeplink", comesFromDeeplink != null ? comesFromDeeplink.booleanValue() : false);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForSelfEncodeQr(@NotNull Context context, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            return createIntentForReservation(context, DeepLinkUriParserUtils.getReservationNumberFromUri(uri), Boolean.TRUE);
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForReservation(@NotNull Context context, @Nullable String str, @Nullable Boolean bool) {
        return INSTANCE.createIntentForReservation(context, str, bool);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForSelfEncodeQr(@NotNull Context context, @NotNull Uri uri) {
        return INSTANCE.createIntentForSelfEncodeQr(context, uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectThis() {
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.self_encode.di.SelfEncodeComponentProvider");
        ((SelfEncodeComponentProvider) applicationContext).getResortSelfEncodeComponent().inject(this);
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public SelfEncodeViewModel m359getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (SelfEncodeViewModel) v1.f(this, factory).a(SelfEncodeViewModel.class);
    }
}
