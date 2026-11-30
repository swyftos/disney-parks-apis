package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import fb.m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/receiver/LinkBandReceiver;", "Landroid/content/BroadcastReceiver;", "viewModel", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkBandReceiver extends BroadcastReceiver {

    @NotNull
    public static final String CHARACTER_ID = "characterId";

    @NotNull
    public static final String DISPLAY_NAME = "displayName";

    @NotNull
    public static final String ERROR = "Error";

    @NotNull
    private final SelfEncodeViewModel viewModel;

    public LinkBandReceiver(@NotNull SelfEncodeViewModel selfEncodeViewModel) {
        Intrinsics.checkNotNullParameter(selfEncodeViewModel, "viewModel");
        this.viewModel = selfEncodeViewModel;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("Error");
        if (m.b(stringExtra)) {
            this.viewModel.onDismissBandFlow(stringExtra);
        } else {
            this.viewModel.onLinkedBand(intent.getStringExtra(CHARACTER_ID), intent.getStringExtra(DISPLAY_NAME));
        }
    }
}
