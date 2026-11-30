package com.disney.wdpro.photopasslib.vpw;

import android.view.View;
import com.disney.wdpro.photopasslib.databinding.PpVpwSelectPhotosConfirmationDialogBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PhotoPassVPWConfirmationDialog$binding$2 extends FunctionReferenceImpl implements Function1<View, PpVpwSelectPhotosConfirmationDialogBinding> {
    public static final PhotoPassVPWConfirmationDialog$binding$2 INSTANCE = new PhotoPassVPWConfirmationDialog$binding$2();

    PhotoPassVPWConfirmationDialog$binding$2() {
        super(1, PpVpwSelectPhotosConfirmationDialogBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/photopasslib/databinding/PpVpwSelectPhotosConfirmationDialogBinding;", 0);
    }

    public final PpVpwSelectPhotosConfirmationDialogBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return PpVpwSelectPhotosConfirmationDialogBinding.bind(view);
    }
}
