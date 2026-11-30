package com.disney.wdpro.mstemplate.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.databinding.DialogBaseToastBinding;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0003J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\b\u0010\u001c\u001a\u00020\u0017H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00030\u00030\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/mstemplate/dialog/ToastDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "themeResId", "", "message", "", "icon", "delayMillis", "", "<init>", "(Landroid/content/Context;ILjava/lang/String;IJ)V", "contextRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "binding", "Lcom/disney/wdpro/mstemplate/databinding/DialogBaseToastBinding;", "getBinding", "()Lcom/disney/wdpro/mstemplate/databinding/DialogBaseToastBinding;", "binding$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "initViews", "initViewsListener", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToastDialog extends Dialog {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final Lazy binding;
    private final WeakReference<Context> contextRef;
    private final long delayMillis;
    private final int icon;
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToastDialog(Context context, int i, String message, int i2, long j) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.icon = i2;
        this.delayMillis = j;
        this.contextRef = new WeakReference<>(context);
        this.binding = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.dialog.ToastDialog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ToastDialog.binding_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ ToastDialog(Context context, int i, String str, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? R.style.dialog_DimEnabled : i, str, (i3 & 8) != 0 ? R.drawable.dialog_toast_icon : i2, (i3 & 16) != 0 ? 2000L : j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogBaseToastBinding binding_delegate$lambda$0(ToastDialog toastDialog) {
        DialogBaseToastBinding dialogBaseToastBindingInflate = DialogBaseToastBinding.inflate(toastDialog.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(dialogBaseToastBindingInflate, "inflate(...)");
        return dialogBaseToastBindingInflate;
    }

    private final DialogBaseToastBinding getBinding() {
        return (DialogBaseToastBinding) this.binding.getValue();
    }

    private final void initData() {
        getBinding().dialogToastIcon.setImageResource(this.icon);
        getBinding().dialogToastMessage.setText(this.message);
    }

    private final void initViews() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    private final void initViewsListener() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.mstemplate.dialog.ToastDialog$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ToastDialog.initViewsListener$lambda$3(this.f$0, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViewsListener$lambda$3(ToastDialog toastDialog, DialogInterface dialogInterface) {
        LifecycleOwner lifecycleOwner = (Context) toastDialog.contextRef.get();
        if (lifecycleOwner instanceof LifecycleOwner) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), Dispatchers.getMain(), null, new ToastDialog$initViewsListener$1$1(toastDialog, lifecycleOwner, null), 2, null);
            return;
        }
        final CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, null, null, new ToastDialog$initViewsListener$1$2(toastDialog, null), 3, null);
        toastDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.mstemplate.dialog.ToastDialog$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface2) {
                CoroutineScopeKt.cancel$default(coroutineScopeMainScope, null, 1, null);
            }
        });
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getBinding().getRoot());
        setCanceledOnTouchOutside(false);
        initViews();
        initData();
        initViewsListener();
    }
}
