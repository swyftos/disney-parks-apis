package com.disney.wdpro.eservices_ui.resort.self_encode.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.resort.self_encode.di.SelfEncodeModule;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseActivity;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/di/SelfEncodeModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "resortConfiguration", "Lcom/disney/wdpro/commons/deeplink/c0;", "provideSelfEncodeLink", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;)Lcom/disney/wdpro/commons/deeplink/c0;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelfEncodeModule {

    @NotNull
    private static final String LINK = "/selfencode/encoder";

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideSelfEncodeLink$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(SelfEncodeBaseActivity.INSTANCE.createIntentForSelfEncodeQr(context, uri)).withLoginCheck().m();
    }

    @Singleton
    @NotNull
    public final c0 provideSelfEncodeLink(@NotNull final Context context, @NotNull ResortConfiguration resortConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortConfiguration, "resortConfiguration");
        b bVar = new b();
        if (resortConfiguration.getDestinationCode() != null) {
            DestinationCode destinationCode = resortConfiguration.getDestinationCode();
            Intrinsics.checkNotNull(destinationCode);
            if (StringsKt.equals(destinationCode.getDestinationCode(), DestinationCode.WDW.getDestinationCode(), true)) {
                bVar.register(LINK, new Function1() { // from class: eo.a
                    public final Object invoke(Object obj) {
                        return SelfEncodeModule.provideSelfEncodeLink$lambda$0(context, (Uri) obj);
                    }
                });
            }
        }
        return bVar;
    }
}
