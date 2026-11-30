package com.disney.wdpro.guestphotolib.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.disney.wdpro.guestphotolib.databinding.DspPhotoLayoutBinding;
import com.disney.wdpro.support.R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.picasso.OkHttp3Downloader;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/guestphotolib/dialog/PhotoDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "interceptor", "Lokhttp3/Interceptor;", "photoUrl", "", "ticketNumberEnd", "<init>", "(Landroid/content/Context;Lokhttp3/Interceptor;Ljava/lang/String;Ljava/lang/String;)V", "binding", "Lcom/disney/wdpro/guestphotolib/databinding/DspPhotoLayoutBinding;", "newClient", "Lokhttp3/OkHttpClient;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Builder", "guest-photo-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PhotoDialog extends Dialog {
    private DspPhotoLayoutBinding binding;
    private final OkHttpClient newClient;
    private final String photoUrl;
    private String ticketNumberEnd;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/guestphotolib/dialog/PhotoDialog$Builder;", "", "context", "Landroid/content/Context;", "interceptor", "Lokhttp3/Interceptor;", "<init>", "(Landroid/content/Context;Lokhttp3/Interceptor;)V", "photoUrl", "", "getPhotoUrl", "()Ljava/lang/String;", "setPhotoUrl", "(Ljava/lang/String;)V", "ticketNumberEnd", "getTicketNumberEnd", "setTicketNumberEnd", "build", "Lcom/disney/wdpro/guestphotolib/dialog/PhotoDialog;", "guest-photo-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private final Context context;
        private final Interceptor interceptor;
        private String photoUrl;
        private String ticketNumberEnd;

        public Builder(Context context, Interceptor interceptor) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.context = context;
            this.interceptor = interceptor;
        }

        public final PhotoDialog build() {
            return new PhotoDialog(this.context, this.interceptor, this.photoUrl, this.ticketNumberEnd, null);
        }

        public final String getPhotoUrl() {
            return this.photoUrl;
        }

        public final String getTicketNumberEnd() {
            return this.ticketNumberEnd;
        }

        public final void setPhotoUrl(String str) {
            this.photoUrl = str;
        }

        public final void setTicketNumberEnd(String str) {
            this.ticketNumberEnd = str;
        }
    }

    private PhotoDialog(Context context, Interceptor interceptor, String str, String str2) {
        super(context);
        this.photoUrl = str;
        this.ticketNumberEnd = str2;
        OkHttpClient.Builder builderNewBuilder = NBSOkHttp3Instrumentation.init().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builderNewBuilder.connectTimeout(15L, timeUnit).readTimeout(20L, timeUnit).addInterceptor(interceptor);
        this.newClient = builderAddInterceptor == null ? builderAddInterceptor.build() : NBSOkHttp3Instrumentation.builderInit(builderAddInterceptor);
    }

    /* synthetic */ PhotoDialog(Context context, Interceptor interceptor, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, interceptor, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    public /* synthetic */ PhotoDialog(Context context, Interceptor interceptor, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, interceptor, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreate$lambda$0(PhotoDialog photoDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        photoDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DspPhotoLayoutBinding dspPhotoLayoutBindingInflate = DspPhotoLayoutBinding.inflate(getLayoutInflater());
        this.binding = dspPhotoLayoutBindingInflate;
        DspPhotoLayoutBinding dspPhotoLayoutBinding = null;
        if (dspPhotoLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dspPhotoLayoutBindingInflate = null;
        }
        setContentView(dspPhotoLayoutBindingInflate.getRoot());
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        if (!TextUtils.isEmpty(this.photoUrl)) {
            DspPhotoLayoutBinding dspPhotoLayoutBinding2 = this.binding;
            if (dspPhotoLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dspPhotoLayoutBinding2 = null;
            }
            dspPhotoLayoutBinding2.photoImage.setType(1).setCornerRadius(8);
            Picasso.get().setLoggingEnabled(true);
            Picasso.Builder builder = new Picasso.Builder(getContext());
            OkHttpClient okHttpClient = this.newClient;
            Intrinsics.checkNotNull(okHttpClient, "null cannot be cast to non-null type okhttp3.Call.Factory");
            RequestCreator requestCreatorError = builder.downloader(new OkHttp3Downloader((Call.Factory) okHttpClient)).build().load(this.photoUrl).noPlaceholder().error(com.disney.wdpro.guestphotolib.R.drawable.error_photo_not_found_icon);
            DspPhotoLayoutBinding dspPhotoLayoutBinding3 = this.binding;
            if (dspPhotoLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dspPhotoLayoutBinding3 = null;
            }
            requestCreatorError.into(dspPhotoLayoutBinding3.photoImage);
        }
        DspPhotoLayoutBinding dspPhotoLayoutBinding4 = this.binding;
        if (dspPhotoLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dspPhotoLayoutBinding4 = null;
        }
        dspPhotoLayoutBinding4.ticketNumberTv.setText(this.ticketNumberEnd);
        DspPhotoLayoutBinding dspPhotoLayoutBinding5 = this.binding;
        if (dspPhotoLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dspPhotoLayoutBinding = dspPhotoLayoutBinding5;
        }
        dspPhotoLayoutBinding.backTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.guestphotolib.dialog.PhotoDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoDialog.onCreate$lambda$0(this.f$0, view);
            }
        });
    }
}
