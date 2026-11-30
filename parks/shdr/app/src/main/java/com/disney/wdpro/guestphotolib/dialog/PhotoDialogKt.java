package com.disney.wdpro.guestphotolib.dialog;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Landroid/content/Context;", "context", "Lokhttp3/Interceptor;", "interceptor", "Lkotlin/Function1;", "Lcom/disney/wdpro/guestphotolib/dialog/PhotoDialog$Builder;", "", "block", "Lcom/disney/wdpro/guestphotolib/dialog/PhotoDialog;", "buildPhotoDialog", "(Landroid/content/Context;Lokhttp3/Interceptor;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/guestphotolib/dialog/PhotoDialog;", "", "CONNECT_TIME_OUT", "J", "READ_TIME_OUT", "guest-photo-ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PhotoDialogKt {
    private static final long CONNECT_TIME_OUT = 15;
    private static final long READ_TIME_OUT = 20;

    public static final PhotoDialog buildPhotoDialog(Context context, Interceptor interceptor, Function1 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(block, "block");
        PhotoDialog.Builder builder = new PhotoDialog.Builder(context, interceptor);
        block.invoke(builder);
        return builder.build();
    }
}
